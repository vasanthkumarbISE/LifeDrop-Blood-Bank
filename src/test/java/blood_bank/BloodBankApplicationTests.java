package blood_bank;

import blood_bank.entity.BloodStock;
import blood_bank.repository.BloodStockRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
		"app.admin.username=test-admin",
		"app.admin.password=test-password",
		"spring.datasource.url=jdbc:h2:mem:bloodbanktest;MODE=MySQL;DB_CLOSE_DELAY=-1",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.datasource.driver-class-name=org.h2.Driver"
})
class BloodBankApplicationTests {

	@Autowired
	private WebApplicationContext applicationContext;

	@Autowired
	private BloodStockRepository bloodStockRepository;

	@Autowired
	private BloodStockInitializer bloodStockInitializer;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = webAppContextSetup(applicationContext).build();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void homePageRendersWithTheSharedDesign() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("One small act.")))
				.andExpect(content().string(containsString("/css/lifedrop.css")));
	}

	@Test
	void donorRegistrationPageRendersWithTheSharedDesign() throws Exception {
		mockMvc.perform(get("/register"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Donor details")))
				.andExpect(content().string(containsString("/api/donors")));
	}

	@Test
	void sharedStylesheetIsPubliclyAvailable() throws Exception {
		mockMvc.perform(get("/css/lifedrop.css"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString(".home-hero")));
	}

	@Test
	void bloodStockDropdownContainsAllBloodGroups() throws Exception {
		mockMvc.perform(get("/blood-stock"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("<option value=\"A+\">A+</option>")))
				.andExpect(content().string(containsString("<option value=\"O-\">O-</option>")));
	}

	@Test
	void initializesAllBloodGroupsWithoutResettingExistingStock() {
		assertEquals(8, bloodStockRepository.count());

		BloodStock aPositive = bloodStockRepository.findById("A+").orElseThrow();
		aPositive.setUnitsAvailable(7);
		bloodStockRepository.save(aPositive);

		bloodStockInitializer.run();

		assertEquals(7, bloodStockRepository.findById("A+").orElseThrow().getUnitsAvailable());
	}
}
