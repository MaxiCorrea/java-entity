package domain;

import java.time.Clock;
import java.time.LocalDate;
import java.util.Objects;

public class Authorization {

	private final AuthorizationId id;
	private AuthorizationStatus status;
	private final Money amount;
	private final LocalDate requestedAt;
	private LocalDate approvedAt;
	
	public Authorization(
			final AuthorizationId id,
			final Money amount,
			final LocalDate requestedAt) {
		this.id = id;
		this.amount = amount;
		this.requestedAt = requestedAt;
		this.status = AuthorizationStatus.PENDING;
	}

	// Identity based equality
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass()) return false;
		Authorization other = (Authorization) obj;
		return Objects.equals(id, other.id);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	public void approved(
			final Clock clock) {
		if(status != AuthorizationStatus.PENDING) {
			String message = "Only pending authorization can be approved";
			throw new IllegalStateException(message);
		}
		this.status = AuthorizationStatus.APPROVED;
		this.approvedAt = LocalDate.now(clock);
	}
	
	public void reject() {
		if(status == AuthorizationStatus.APPROVED) {
			String message = "Approved authorization cannot be rejected";
			throw new IllegalStateException(message);
		}
		this.status = AuthorizationStatus.REJECTED;
	}
	
	public boolean isApproved() {
		return this.status == AuthorizationStatus.APPROVED;
	}
	
	public Money getAmount() {
		return amount;
	}
	
	public LocalDate getApprovedAt() {
		return approvedAt;
	}
	
	public LocalDate getRequestedAt() {
		return requestedAt;
	}
	
}
