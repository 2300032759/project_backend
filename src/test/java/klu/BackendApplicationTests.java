package klu;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootTest
class BackendApplicationTests {

	@Test
	void contextLoads() {
	}
	public class TestController {

	    @GetMapping
	    public String testConnection() {
	        return "Backend is working!";
	    }
	}

}
