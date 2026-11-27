package by.babanin.scc.controller;

import by.babanin.scc.domain.dto.UserDto;
import org.springframework.ui.Model;

public class ControllerUtils {

    public static String revertWithMessage(UserDto userDto, Model model, String message, String view) {
        if(userDto != null) {
            model.addAttribute("user", userDto);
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
}
