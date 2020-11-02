package by.babanin.scc.controller;

import org.springframework.ui.Model;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.controller.form.UserForm;
import by.babanin.scc.domain.User;

public class ControllerUtils {

    public static String revertWithMessage(Model model, String message, String view) {
        return revertWithMessage(null, model, message, view);
    }

    public static String revertWithMessage(UserForm userForm, Model model, String message, String view) {
        if(userForm != null) {
            model.addAttribute("userForm", userForm);
        }
        model.addAttribute("message", message);
        return view;
    }

    public static String accessDenied(Model model) {
        return errorPage(model, "Access denied");
    }

    public static String errorPage(Model model, String message) {
        model.addAttribute("message", message);
        return "error";
    }

    public static void addUserForm(Model model, FormEntityConverter<UserForm, User> converter, User user) {
        model.addAttribute("userForm", converter.convertEntity(user));
    }
}
