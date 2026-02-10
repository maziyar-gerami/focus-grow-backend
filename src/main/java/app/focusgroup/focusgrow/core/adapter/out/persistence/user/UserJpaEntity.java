package app.focusgroup.focusgrow.core.adapter.out.persistence.user;

import app.focusgroup.focusgrow.core.application.domain.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "cl_user")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class UserJpaEntity {

    @Id
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "linked_in")
    private String linkedIn;

    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;

    @Column(name = "telegram")
    private String telegram;

    @Column(name = "website")
    private String website;

    public User toDomainModel(){
        return User.builder()
                .id(id)
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .linkedIn(linkedIn)
                .phoneNumber(phoneNumber)
                .telegram(telegram)
                .website(website)
                .build();
    }
}
