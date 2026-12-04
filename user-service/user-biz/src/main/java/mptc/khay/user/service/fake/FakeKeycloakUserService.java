package mptc.khay.user.service.fake;

import lombok.extern.slf4j.Slf4j;
import mptc.khay.user.exception.KeycloakException;
import mptc.khay.user.service.KeycloakUserService;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

// DEV ONLY: in-memory stand-in for Keycloak, active with the "fake-keycloak" profile.
// Same interface as KeycloakUserServiceImpl, so UserServiceImpl doesn't know the difference.
// Data lives in memory: it is lost when user-service restarts (the DB row survives).
@Slf4j
@Service
@Profile("fake-keycloak")
public class FakeKeycloakUserService implements KeycloakUserService {

    private final Map<String, UserRepresentation> users = new ConcurrentHashMap<>();

    @Override
    public void createKeycloakUser(UserRepresentation userRepresentation) {
        userRepresentation.setId(UUID.randomUUID().toString()); // Keycloak generates the id the same way
        users.put(userRepresentation.getId(), userRepresentation);
        log.warn("[FAKE KEYCLOAK] created user {} with id {}", userRepresentation.getUsername(), userRepresentation.getId());
    }

    @Override
    public UserRepresentation getKeycloakUserByUsername(String username) {
        return users.values().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElseThrow(() -> new KeycloakException(HttpStatus.NOT_FOUND, "User in Keycloak not found"));
    }

    @Override
    public void updateKeycloakUser(String id, UserRepresentation userRepresentation) {
        UserRepresentation existing = users.get(id);
        if (existing == null) return;
        if (userRepresentation.getFirstName() != null) existing.setFirstName(userRepresentation.getFirstName());
        if (userRepresentation.getLastName() != null) existing.setLastName(userRepresentation.getLastName());
        if (userRepresentation.getEmail() != null) existing.setEmail(userRepresentation.getEmail());
    }

    @Override
    public UserRepresentation getKeycloakUserById(String id) {
        // Lenient on purpose: after a restart the memory is empty but the DB row still exists,
        // so return a placeholder instead of failing (names will be null).
        return users.computeIfAbsent(id, key -> {
            UserRepresentation placeholder = new UserRepresentation();
            placeholder.setId(key);
            return placeholder;
        });
    }

    @Override
    public Slice<UserRepresentation> getKeycloakUsersByRoleName(String roleName, Pageable pageable) {
        return getKeycloakUsers(pageable); // fake has no roles: every user "has" every role
    }

    @Override
    public Slice<UserRepresentation> getKeycloakUsers(Pageable pageable) {
        List<UserRepresentation> all = List.copyOf(users.values());
        int from = (int) Math.min(pageable.getOffset(), all.size());
        int to = Math.min(from + pageable.getPageSize(), all.size());
        return new SliceImpl<>(all.subList(from, to), pageable, to < all.size());
    }

    @Override
    public void deleteKeycloakUserById(String id) {
        users.remove(id);
    }
}
