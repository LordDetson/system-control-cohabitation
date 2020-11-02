package by.babanin.scc.controller.form;

import by.babanin.scc.domain.SupportCurrency;
import lombok.*;

import java.util.StringJoiner;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserForm {
    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String password;
    private String passwordConfirm;
    private String oldPassword;
    private SupportCurrency currency;

    public String getFullName() {
        return new StringJoiner(" ")
                .add(firstName)
                .add(lastName)
                .toString();
    }
}
