package app.focusgroup.focusgrow.core.test.fixture.application;

import app.focusgroup.focusgrow.core.application.domain.User;

import java.util.function.Consumer;

public class UserMother {

    public static  User createUser(Consumer<User.UserBuilder> changer) {
        var builder = builder();
        changer.accept(builder);
        return builder().build();
    }

    private static User.UserBuilder builder() {
        return User.builder()
                .id(12L)
                .firstName("Maziyar")
                .lastName("Gerami")
                .email("contact@maziyar-gerami.ir")
                .linkedIn("https://www.linkedin.com/in/maziyar-gerami/")
                .phoneNumber("+989396919921")
                .telegram("https://t.me/maziyar_gerami")
                .website("www.maziyar-gerami.ir");
    }
}
