package by.babanin.scc.controller.converter;

import by.babanin.scc.controller.form.UserForm;
import by.babanin.scc.domain.SupportCurrency;
import by.babanin.scc.domain.User;

public class UserConverter implements FormEntityConverter<UserForm, User> {
    @Override
    public User convertForm(UserForm userForm) {
        return User.builder()
                .id(userForm.getId())
                .firstName(userForm.getFirstName())
                .lastName(userForm.getLastName())
                .username(userForm.getUsername())
                .email(userForm.getEmail())
                .password(userForm.getPassword())
                .currency(userForm.getCurrency() != null ? userForm.getCurrency().get() : null)
                .build();
    }

    @Override
    public UserForm convertEntity(User user) {
        return UserForm.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .username(user.getUsername())
                .email(user.getEmail())
                .currency(SupportCurrency.find(user.getCurrency()))
                .build();
    }
}
