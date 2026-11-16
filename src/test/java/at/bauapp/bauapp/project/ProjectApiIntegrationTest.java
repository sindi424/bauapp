package at.bauapp.bauapp.project;

import at.bauapp.bauapp.TestcontainersConfiguration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(TestcontainersConfiguration.class)
@SpringBootTest // Starts Spring without it nthg happens
class ProjectApiIntegrationTest {

    @Autowired// spring give me this object
    private WebApplicationContext context; // The container with all the infos of the house

    private MockMvc mockMvc; //fake client

    @BeforeEach
        // Runs before every test/Here it builds the fake browser
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }


    @Test
    void createProject_returns201AndSavedProject() throws Exception {
        String json = """
                {
                  "name": "Testbaustelle",
                  "client": "Testkunde",
                  "status": "PLANNED",
                  "budget": 10000
                }
                """;

        mockMvc.perform(post("/projects")
                        .contentType(MediaType.APPLICATION_JSON) //Type of data is jsom
                        .content(json))// here is the json
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Testbaustelle"));
    }


    @Test
    void createProject_withoutName_returns400() throws Exception {
        String json = """
                { "status": "PLANNED" }
                """;

        mockMvc.perform(post("/projects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists()); //in the answer ($), go into errors, and check that there’s an entry for name//connected to global exeption handler
    }


    @Test
    void getProject_withUnknownId_returns404() throws Exception {
        mockMvc.perform(get("/projects/999999"))
                .andExpect(status().isNotFound());
    }


}
