package blood_bank;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"app.admin.username=test-admin",
		"app.admin.password=test-password",
		"spring.datasource.url=jdbc:h2:mem:bloodbanktest;MODE=MySQL;DB_CLOSE_DELAY=-1",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.datasource.driver-class-name=org.h2.Driver"
})
class BloodBankApplicationTests {

	@Test
	void contextLoads() {
	}

}
