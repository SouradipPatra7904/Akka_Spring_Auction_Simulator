package souradippatra.Akka_Spring_Auction_Simulator.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import akka.actor.typed.ActorSystem;
import souradippatra.Akka_Spring_Auction_Simulator.actor.*;;

@Configuration
public class AkkaConfiguration {
    @Bean
    public ActorSystem<AuctionActor.Command> actorSystem() {
        return ActorSystem.create(AuctionActor.create(), "AuctionSystem");
    }
}
