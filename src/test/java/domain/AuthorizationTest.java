package domain;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.Test;

class AuthorizationTest {

	@Test
	void approvesPendingAuthorization() {
		Authorization authorization = new Authorization(
				new AuthorizationId(UUID.randomUUID()), 
				new Money(new BigDecimal("199")), 
				LocalDate.now());	
		authorization.approved(Clock.systemUTC());
		assertTrue(authorization.isApproved());
	}

	@Test
	void cannotApproveTwice() {
		Authorization authorization = new Authorization(
				new AuthorizationId(UUID.randomUUID()), 
				new Money(new BigDecimal("199")), 
				LocalDate.now());	
		authorization.approved(Clock.systemUTC());
		assertThrows(IllegalStateException.class, () -> {
			authorization.approved(Clock.systemUTC());
		});
	}
	
}
