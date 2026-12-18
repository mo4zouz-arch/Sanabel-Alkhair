package com.sanabel.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void fullWorkflowProductsCustomersSalesDashboardReports() throws Exception {
		// 1. Create Product
		MvcResult productRes = mockMvc.perform(post("/api/products")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"name\":\"Abamectin 1.8%\",\"price\":150.00,\"quantity\":10}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Abamectin 1.8%"))
				.andReturn();

		long productId = objectMapper.readTree(productRes.getResponse().getContentAsString()).get("id").asLong();

		// 2. Create Customer
		MvcResult customerRes = mockMvc.perform(post("/api/customers")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"name\":\"Ahmed Ali\",\"phone\":\"01012345678\"}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Ahmed Ali"))
				.andReturn();

		long customerId = objectMapper.readTree(customerRes.getResponse().getContentAsString()).get("id").asLong();

		// 3. Create Sale (buys 6 units -> remaining stock = 4 -> low stock <= 5)
		String salePayload = String.format(
				"{\"customerId\":%d,\"saleItems\":[{\"productId\":%d,\"quantity\":6}]}",
				customerId, productId
		);

		mockMvc.perform(post("/api/sales")
						.contentType(MediaType.APPLICATION_JSON)
						.content(salePayload))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.totalPrice").value(900.00));

		// 4. Verify stock updated
		mockMvc.perform(get("/api/products/" + productId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.quantity").value(4));

		// 5. Verify customer purchase history
		mockMvc.perform(get("/api/customers/" + customerId + "/history"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(1));

		// 6. Verify dashboard
		mockMvc.perform(get("/api/dashboard"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.totalProducts").value(1))
				.andExpect(jsonPath("$.totalCustomers").value(1))
				.andExpect(jsonPath("$.lowStockProducts").value(1));

		// 7. Verify reports
		mockMvc.perform(get("/api/reports/total"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.numberOfSales").value(1));

		// 8. Verify insufficient stock returns 400 Bad Request
		String overStockPayload = String.format(
				"{\"customer\":{\"id\":%d},\"saleItems\":[{\"product\":{\"id\":%d},\"quantity\":50}]}",
				customerId, productId
		);
		mockMvc.perform(post("/api/sales")
						.contentType(MediaType.APPLICATION_JSON)
						.content(overStockPayload))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").exists());
	}
}
