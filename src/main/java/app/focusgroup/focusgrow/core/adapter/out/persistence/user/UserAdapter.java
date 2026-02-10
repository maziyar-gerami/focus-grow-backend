package app.focusgroup.focusgrow.core.adapter.out.persistence.user;

import app.focusgroup.focusgrow.core.application.domain.User;
import app.focusgroup.focusgrow.core.application.port.out.userprofile.LoadUserPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserAdapter implements LoadUserPort {

    private final UserJapaRepository repository;

    @Override
    public Optional<User> loadUser(long id) {
        return repository.findById(id)
                .map(UserJpaEntity::toDomainModel);
    }
}
