package org.example.miniproject.config;

import org.example.miniproject.model.GameItem;
import org.example.miniproject.model.Rarity;
import org.example.miniproject.repository.GameItemRepository;
import org.example.miniproject.repository.RarityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RarityRepository rarityRepository;
    private final GameItemRepository gameItemRepository;

    public DataSeeder(RarityRepository rarityRepository, GameItemRepository gameItemRepository) {
        this.rarityRepository = rarityRepository;
        this.gameItemRepository = gameItemRepository;
    }

    @Override
    public void run(String... args) {
        if (rarityRepository.count() == 0){
            Rarity r1 = new Rarity(); r1.setName("Immortal"); r1.setDropRate(0.5);
            Rarity r2 = new Rarity();r2.setName("Legendary");r2.setDropRate(2.5);
            Rarity r3 = new Rarity(); r3.setName("Covert"); r3.setDropRate(5.0);

            rarityRepository.save(r1);
            rarityRepository.save(r2);
            rarityRepository.save(r3);

            GameItem item = new GameItem();
            item.setItemName("AK-47 Redline Skin");
            item.setGameTitle("Counter-Strike 2");
            item.setMarketPrice(45.0);
            item.setDropRate(LocalDate.now().minusDays(5));
            item.setRarity(r1);
            gameItemRepository.save(item);
        }
    }
}
