package by.babanin.scc.controller.form;

import by.babanin.scc.domain.SupportCurrency;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserForm {
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String password;
    private String passwordConfirm;
    private SupportCurrency currency;
}
