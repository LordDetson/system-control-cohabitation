package by.babanin.scc.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.controller.form.UserForm;
import by.babanin.scc.domain.User;
import by.babanin.scc.service.UserService;

@Controller
public class UserController {

    private final UserService userService;
    private final FormEntityConverter<UserForm, User> userConverter;

    public UserController(UserService userService, FormEntityConverter<UserForm, User> userConverter) {
        this.userService = userService;
        this.userConverter = userConverter;
    }

    @GetMapping("/registration")
    public String beginRegister(Model model) {
        addEmptyUserForm(model);
        return "registration";
    }

    private void addEmptyUserForm(Model model) {
        model.addAttribute("userForm", new UserForm());
    }

    @PostMapping("/registration")
    public String commitRegister(
            @ModelAttribute UserForm userForm,
            Model model
    ) {
        if(!userForm.getPassword().equals(userForm.getPasswordConfirm())) {
            return ControllerUtils.revertWithMessage(userForm, model, "Password not confirmed", "registration");
        }
        User user = userConverter.convertForm(userForm);
        if(!userService.add(user)) {
            return ControllerUtils.revertWithMessage(userForm, model, userForm.getUsername() + " username exist!", "registration");
        }
        return "redirect:/login";
    }

    @GetMapping("/profile/{id}")
    public String getProfile(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        model.addAttribute("actionEnable", currentUser.equalsId(id) || currentUser.isAdmin());
        ControllerUtils.addUserForm(model, userConverter, userService.get(id));
        return "profile";
    }

    @GetMapping("/profile/{id}/edit")
    public String beginEdit(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        if(validateAccess(id, currentUser)) {
            return ControllerUtils.accessDenied(model);
        } else {
            ControllerUtils.addUserForm(model, userConverter, userService.get(id));
        }
        return "editUser";
    }

    @PostMapping("/profile/{id}/edit")
    public String commitEdit(
            @PathVariable Long id,
            @ModelAttribute UserForm userForm,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        if(validateAccess(id, currentUser)) {
            return ControllerUtils.accessDenied(model);
        }
        if(!userService.updateWithoutPasswordAndRole(userConverter.convertForm(userForm))) {
            return ControllerUtils.revertWithMessage(userForm, model, userForm.getUsername() + " username exist!", "editUser");
        }
        return "redirect:/profile/" + id;
    }

    @GetMapping("/profile/{id}/update-password")
    public String beginUpdatePassword(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        if(validateAccess(id, currentUser)) {
            return ControllerUtils.accessDenied(model);
        }
        ControllerUtils.addUserForm(model, userConverter, userService.get(id));
        model.addAttribute("type", currentUser.isAdmin() ? UpdatePasswordType.ADMIN : UpdatePasswordType.USER);
        return "passwordForm";
    }

    @PostMapping("/profile/{id}/update-password")
    public String commitUpdatePassword(
            @PathVariable Long id,
            @ModelAttribute UserForm userForm,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        String result = validatePasswordUpdate(id, userForm, currentUser, model);
        if(result != null) {
            model.addAttribute("type", currentUser.isAdmin() ? UpdatePasswordType.ADMIN : UpdatePasswordType.USER);
            return result;
        }
        userService.updatePassword(id, userForm.getPassword());
        return "redirect:/profile/" + id;
    }

    private boolean validateAccess(Long id, User currentUser) {
        return !(currentUser.equalsId(id) || currentUser.isAdmin());
    }

    private String validatePasswordUpdate(Long id, UserForm userForm, User currentUser, Model model) {
        if(validateAccess(id, currentUser)) {
            return ControllerUtils.accessDenied(model);
        }
        if(!userForm.getPassword().equals(userForm.getPasswordConfirm())) {
            return ControllerUtils.revertWithMessage(userForm, model, "Password not confirmed", "passwordForm");
        }
        if(!currentUser.isAdmin() && !userService.matchesPassword(userForm.getOldPassword(), id)) {
            return ControllerUtils.revertWithMessage(userForm, model, "Old password isn't correct", "passwordForm");
        }
        return null;
    }

    private enum UpdatePasswordType {
        USER, ADMIN
    }
}
