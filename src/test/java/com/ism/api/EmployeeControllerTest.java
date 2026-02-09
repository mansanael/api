package com.ism.api;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
public void testGetEmployees() throws Exception {
    MvcResult result = mockMvc.perform(get("/employees"))
        .andExpect(status().isOk())
        .andReturn();
    
    String response = result.getResponse().getContentAsString();
    System.out.println("Full Response: " + response);
    
    // Try different JSON paths
    try {
        // Check if it's an array
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response);
        
        if (root.isArray()) {
            System.out.println("Response is an array with " + root.size() + " elements");
            if (root.size() > 0) {
                System.out.println("First element: " + root.get(0));
            }
        } else {
            System.out.println("Response is an object with fields: " + root.fieldNames());
            while (root.fieldNames().hasNext()) {
                String field = root.fieldNames().next();
                System.out.println("Field: " + field + ", Value: " + root.get(field));
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

}