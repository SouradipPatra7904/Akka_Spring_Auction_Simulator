package souradippatra.Akka_Spring_Auction_Simulator.service;

import akka.actor.typed.ActorSystem;
import jakarta.transaction.Transactional;
import souradippatra.Akka_Spring_Auction_Simulator.Entity.AuctionEntity;
import souradippatra.Akka_Spring_Auction_Simulator.Entity.BidEntity;
import souradippatra.Akka_Spring_Auction_Simulator.actor.AuctionActor;
import souradippatra.Akka_Spring_Auction_Simulator.dto.AuctionRequest;
import souradippatra.Akka_Spring_Auction_Simulator.dto.AuctionResponse;
import souradippatra.Akka_Spring_Auction_Simulator.dto.BidRequest;
import souradippatra.Akka_Spring_Auction_Simulator.repository.AuctionRepository;
import souradippatra.Akka_Spring_Auction_Simulator.repository.BidRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuctionService {

    private final ActorSystem<AuctionActor.Command> actorSystem;
    private final AuctionRepository auctionRepository;
    private final BidRepository bidRepository;

    @Transactional
    public AuctionResponse startAuction(AuctionRequest request) {
        AuctionEntity auction = AuctionEntity.builder()
                .itemName(request.getItemName())
                .active(true)
                .build();
        auctionRepository.save(auction);
        actorSystem.tell(new AuctionActor.StartAuction(request.getItemName()));

        return AuctionResponse.builder()
                .id(auction.getId())
                .itemName(auction.getItemName())
                .active(auction.isActive())
                .build();
    }

    @Transactional
    public AuctionResponse placeBid(Long auctionId, BidRequest request) {
        AuctionEntity auction = auctionRepository.findById(auctionId)
                .orElseThrow(() -> new RuntimeException("Auction not found"));

        if (!auction.isActive())
            throw new RuntimeException("Auction not active");

        BidEntity bid = BidEntity.builder()
                .bidderName(request.getBidderName())
                .amount(request.getAmount())
                .auction(auction)
                .build();
        bidRepository.save(bid);

        actorSystem.tell(new AuctionActor.Bid(request.getBidderName(), request.getAmount()));

        if (request.getAmount() > auction.getHighestBid()) {
            auction.setHighestBid(request.getAmount());
            auction.setHighestBidder(request.getBidderName());
            auctionRepository.save(auction);
        }

        return AuctionResponse.builder()
                .id(auction.getId())
                .itemName(auction.getItemName())
                .active(auction.isActive())
                .highestBid(auction.getHighestBid())
                .highestBidder(auction.getHighestBidder())
                .build();
    }

    @Transactional
    public AuctionResponse endAuction(Long id) {
        AuctionEntity auction = auctionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Auction not found"));
        auction.setActive(false);
        auctionRepository.save(auction);
        actorSystem.tell(new AuctionActor.EndAuction());

        return AuctionResponse.builder()
                .id(auction.getId())
                .itemName(auction.getItemName())
                .active(auction.isActive())
                .highestBid(auction.getHighestBid())
                .highestBidder(auction.getHighestBidder())
                .build();
    }
}
