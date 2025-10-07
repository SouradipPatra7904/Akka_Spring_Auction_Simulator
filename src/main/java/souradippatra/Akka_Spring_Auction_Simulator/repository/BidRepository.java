package souradippatra.Akka_Spring_Auction_Simulator.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import souradippatra.Akka_Spring_Auction_Simulator.Entity.BidEntity;

public interface BidRepository extends JpaRepository<BidEntity, Long> {}

