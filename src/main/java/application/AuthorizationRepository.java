package application;

import domain.Authorization;
import domain.AuthorizationId;

public interface AuthorizationRepository {

	Authorization findById(AuthorizationId id);

	void save(Authorization authorization);
	
}
