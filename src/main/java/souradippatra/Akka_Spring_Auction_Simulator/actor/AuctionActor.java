package souradippatra.Akka_Spring_Auction_Simulator.actor;

import akka.actor.typed.Behavior;
import akka.actor.typed.javadsl.*;

public class AuctionActor extends AbstractBehavior<AuctionActor.Command> {

    // ----- Message Protocol -----
    public interface Command {}

    public record StartAuction(String item) implements Command {}
    public record Bid(String bidder, double amount) implements Command {}
    public record EndAuction() implements Command {}

    private boolean auctionActive = false;
    private String currentItem;
    private double highestBid = 0;
    private String highestBidder = "None";

    private AuctionActor(ActorContext<Command> context) {
        super(context);
    }

    public static Behavior<Command> create() {
        return Behaviors.setup(AuctionActor::new);
    }

    @Override
    public Receive<Command> createReceive() {
        return newReceiveBuilder()
                .onMessage(StartAuction.class, this::onStart)
                .onMessage(Bid.class, this::onBid)
                .onMessage(EndAuction.class, this::onEnd)
                .build();
    }

    private Behavior<Command> onStart(StartAuction msg) {
        if (!auctionActive) {
            auctionActive = true;
            currentItem = msg.item();
            getContext().getLog().info("Auction started for item: {}", currentItem);
        } else {
            getContext().getLog().info("Auction already running for {}", currentItem);
        }
        return this;
    }

    private Behavior<Command> onBid(Bid msg) {
        if (!auctionActive) {
            getContext().getLog().info("Bid ignored — no active auction.");
            return this;
        }
        if (msg.amount() > highestBid) {
            highestBid = msg.amount();
            highestBidder = msg.bidder();
            getContext().getLog().info("New highest bid: {} by {}", highestBid, highestBidder);
        } else {
            getContext().getLog().info("Bid of {} by {} too low.", msg.amount(), msg.bidder());
        }
        return this;
    }

    private Behavior<Command> onEnd(EndAuction msg) {
        if (auctionActive) {
            getContext().getLog().info("Auction ended. Winner: {} with bid {}",
                    highestBidder, highestBid);
            auctionActive = false;
        } else {
            getContext().getLog().info("No auction to end.");
        }
        return this;
    }
}
