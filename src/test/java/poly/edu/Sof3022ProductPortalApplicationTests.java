package poly.edu;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class Sof3022ProductPortalApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void testRootRedirect() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/dashboard"));
	}

	@Test
	void testDashboardDefault() throws Exception {
		mockMvc.perform(get("/dashboard"))
				.andExpect(status().isOk())
				.andExpect(view().name("dashboard"))
				.andExpect(model().attributeExists("dashboard"))
				.andExpect(model().attributeExists("products"))
				.andExpect(model().attributeExists("orders"))
				.andExpect(model().attribute("isEmptyMode", false));
	}

	@Test
	void testDashboardEmptyMode() throws Exception {
		mockMvc.perform(get("/dashboard").param("empty", "true"))
				.andExpect(status().isOk())
				.andExpect(view().name("dashboard"))
				.andExpect(model().attributeExists("dashboard"))
				.andExpect(model().attributeExists("products"))
				.andExpect(model().attributeExists("orders"))
				.andExpect(model().attribute("isEmptyMode", true));
	}

	@Test
	void testProductDetail() throws Exception {
		mockMvc.perform(get("/product/detail/SP001"))
				.andExpect(status().isOk())
				.andExpect(view().name("product-detail"))
				.andExpect(model().attribute("productId", "SP001"));
	}

	@Test
	void testProductCategory() throws Exception {
		mockMvc.perform(get("/product/category/LAPTOP"))
				.andExpect(status().isOk())
				.andExpect(view().name("product-category"))
				.andExpect(model().attribute("categoryId", "LAPTOP"));
	}

	@Test
	void testIndexPage() throws Exception {
		mockMvc.perform(get("/home/index"))
				.andExpect(status().isOk())
				.andExpect(view().name("home/index"))
				.andExpect(model().attribute("appName", "Product Portal"));
	}
}
