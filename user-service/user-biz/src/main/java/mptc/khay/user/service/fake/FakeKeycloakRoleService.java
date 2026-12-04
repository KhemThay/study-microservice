package mptc.khay.user.service.fake;

import lombok.extern.slf4j.Slf4j;
import mptc.khay.user.service.KeycloakRoleService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

// DEV ONLY: no-op role assignment, active with the "fake-keycloak" profile.
@Slf4j
@Service
@Profile("fake-keycloak")
public class FakeKeycloakRoleService implements KeycloakRoleService {

    @Override
    public void assignRoles(String userId, String roleNameWithDelimiter) {
        log.warn("[FAKE KEYCLOAK] skipped assigning roles '{}' to user {}", roleNameWithDelimiter, userId);
    }
}
