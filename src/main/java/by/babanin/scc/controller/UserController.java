package by.babanin.scc.controller;

import by.babanin.scc.controller.form.UserForm;
import by.babanin.scc.domain.User;
import by.babanin.scc.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.money.Monetary;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/registration")
    private String getEmptyUser(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "registration";
    }

    @PostMapping("/registration")
    private String register(
            @ModelAttribute @Valid UserForm userForm,
            BindingResult bindingResult,
            HttpServletRequest request,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "registration";
        }
        if (!userForm.getPassword().equals(userForm.getPasswordConfirm())) {
            return revertWithMessage(userForm, model, "Password not confirmed");
        }
        User user = User.builder()
                .firstName(userForm.getFirstName())
                .lastName(userForm.getLastName())
                .username(userForm.getUsername())
                .email(userForm.getEmail())
                .password(userForm.getPassword())
                .currency(userForm.getCurrency().get())
                .build();
        if (!userService.saveUser(user, Monetary.getCurrency(request.getLocale()))) {
            return revertWithMessage(userForm, model, userForm.getUsername() + " username exist!");
        }
        return "redirect:/login";
    }

    private String revertWithMessage(UserForm userForm, Model model, String message) {
        model.addAttribute("userForm", userForm);
        model.addAttribute("message", message);
        return "registration";
    }
}
