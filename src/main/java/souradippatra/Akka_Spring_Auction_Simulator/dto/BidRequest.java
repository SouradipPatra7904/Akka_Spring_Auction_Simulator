package souradippatra.Akka_Spring_Auction_Simulator.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BidRequest {
    @NotBlank(message = "Bidder name is required")
    private String bidderName;

    @Min(value = 1, message = "Bid amount must be positive")
    private double amount;
}

