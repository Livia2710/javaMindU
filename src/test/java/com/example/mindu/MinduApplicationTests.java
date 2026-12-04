package com.example.mindu;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.mail.host=localhost",
        "spring.mail.username=test",
        "spring.mail.password=test",
        "SMTP_FROM=test@example.invalid",
        "MINDU_RESET_PASSWORD_URL=http://localhost:5173/redefinir-senha"
})
class MinduApplicationTests {

	@Test
	void contextLoads() {
	}

}
