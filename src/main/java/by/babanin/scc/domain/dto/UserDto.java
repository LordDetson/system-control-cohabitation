package by.babanin.scc.domain.dto;

import by.babanin.scc.domain.SupportCurrency;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.StringJoiner;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor(force = true)
@RequiredArgsConstructor
public class UserDto {

    Long id;

    @NonNull
    String firstName;

    @NonNull
    String lastName;

    @NonNull
    String username;

    @NonNull
    String email;

    String password;

    String passwordConfirm;

    String oldPassword;

    @NonNull
    SupportCurrency currency;

    public String getFullName() {
        return new StringJoiner(" ")
                .add(firstName)
                .add(lastName)
                .toString();
    }
}
