package domain;

import java.math.BigDecimal;

public class Money {

	private final BigDecimal value;
	
	public Money(
			final BigDecimal value) {
		if(value.signum() <= 0)
			throw new IllegalArgumentException("Amount must be positive");
		this.value = value;
	}
	
	public BigDecimal getValue() {
		return value;
	}
	
}
