package application;

import java.time.Clock;

import domain.Authorization;
import domain.AuthorizationId;

public class ApprovedAuthorizationUseCase {

	private final AuthorizationRepository repository;
	private final Clock clock;
	
	public ApprovedAuthorizationUseCase(
			final AuthorizationRepository repository,
			final Clock clock) {
		this.repository = repository;
		this.clock = clock;
	}
	
	public void execute(
			final AuthorizationId id) {
		Authorization authorization = repository.findById(id);
		authorization.approved(clock);
		repository.save(authorization);
	}
	
}
