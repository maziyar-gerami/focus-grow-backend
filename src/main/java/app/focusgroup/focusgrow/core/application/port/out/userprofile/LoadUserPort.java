package app.focusgroup.focusgrow.core.application.port.out.userprofile;

import app.focusgroup.focusgrow.core.application.domain.User;

import java.util.Optional;

public interface LoadUserPort {

    Optional<User> loadUser(long id);
}
