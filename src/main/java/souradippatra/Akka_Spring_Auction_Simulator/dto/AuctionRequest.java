package souradippatra.Akka_Spring_Auction_Simulator.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuctionRequest {
    @NotBlank(message = "Item name is required")
    private String itemName;
}

