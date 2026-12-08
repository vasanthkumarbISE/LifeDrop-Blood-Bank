package blood_bank;

import blood_bank.entity.BloodStock;
import blood_bank.repository.BloodStockRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class BloodStockInitializer implements CommandLineRunner {

    private static final List<String> BLOOD_GROUPS = List.of(
            "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");

    private final BloodStockRepository bloodStockRepository;

    public BloodStockInitializer(BloodStockRepository bloodStockRepository) {
        this.bloodStockRepository = bloodStockRepository;
    }

    @Override
    public void run(String... args) {
        Set<String> existingGroups = bloodStockRepository.findAll().stream()
                .map(BloodStock::getBloodGroup)
                .collect(Collectors.toSet());

        List<BloodStock> missingGroups = BLOOD_GROUPS.stream()
                .filter(group -> !existingGroups.contains(group))
                .map(group -> {
                    BloodStock stock = new BloodStock();
                    stock.setBloodGroup(group);
                    stock.setUnitsAvailable(0);
                    return stock;
                })
                .toList();

        if (!missingGroups.isEmpty()) {
            bloodStockRepository.saveAll(missingGroups);
        }
    }
}
