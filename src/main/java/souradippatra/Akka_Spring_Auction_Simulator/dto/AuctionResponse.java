package souradippatra.Akka_Spring_Auction_Simulator.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuctionResponse {
    private Long id;
    private String itemName;
    private boolean active;
    private String highestBidder;
    private double highestBid;
}

