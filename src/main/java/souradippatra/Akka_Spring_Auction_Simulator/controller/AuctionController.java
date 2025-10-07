package souradippatra.Akka_Spring_Auction_Simulator.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import souradippatra.Akka_Spring_Auction_Simulator.dto.*;
import souradippatra.Akka_Spring_Auction_Simulator.service.AuctionService;

@RestController
@RequestMapping("/api/auctions")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService auctionService;

    @PostMapping("/start")
    public ResponseEntity<AuctionResponse> startAuction(@Valid @RequestBody AuctionRequest request) {
        return ResponseEntity.ok(auctionService.startAuction(request));
    }

    @PostMapping("/{auctionId}/bid")
    public ResponseEntity<AuctionResponse> placeBid(@PathVariable Long auctionId,
                                                    @Valid @RequestBody BidRequest request) {
        return ResponseEntity.ok(auctionService.placeBid(auctionId, request));
    }

    @PostMapping("/{auctionId}/end")
    public ResponseEntity<AuctionResponse> endAuction(@PathVariable Long auctionId) {
        return ResponseEntity.ok(auctionService.endAuction(auctionId));
    }
}

