package com.wipro;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.jpa.hibernate.ddl-auto=none",
    "spring.datasource.url=jdbc:h2:mem:testdb"
})
@AutoConfigureMockMvc(addFilters = false)
class DoconnectBackendApplicationTests {

    @Test
    void contextLoads() {
    }
}
