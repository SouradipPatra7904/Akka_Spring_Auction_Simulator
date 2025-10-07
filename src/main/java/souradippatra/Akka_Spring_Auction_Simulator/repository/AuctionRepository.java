package souradippatra.Akka_Spring_Auction_Simulator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import souradippatra.Akka_Spring_Auction_Simulator.Entity.AuctionEntity;

public interface AuctionRepository extends JpaRepository<AuctionEntity, Long> {}
