package by.babanin.scc.controller;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.domain.dto.UserDto;
import by.babanin.scc.domain.User;
import by.babanin.scc.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private final UserService userService;
    private final FormEntityConverter<UserDto, User> userConverter;

    public UserController(UserService userService, FormEntityConverter<UserDto, User> userConverter) {
        this.userService = userService;
        this.userConverter = userConverter;
    }

    @GetMapping("/registration")
    public String beginRegister(Model model) {
        addEmptyUserForm(model);
        return "registration";
    }

    private void addEmptyUserForm(Model model) {
        model.addAttribute("user", new UserDto());
    }

    @PostMapping("/registration")
    public String commitRegister(
            @ModelAttribute UserDto userDto,
            Model model
    ) {
        if(!userDto.getPassword().equals(userDto.getPasswordConfirm())) {
            return ControllerUtils.revertWithMessage(userDto, model, "Password not confirmed", "registration");
        }
        User user = userConverter.convertToEntity(userDto);
        if(!userService.add(user)) {
            return ControllerUtils.revertWithMessage(userDto, model, userDto.getUsername() + " username exist!", "registration");
        }
        return "redirect:/login";
    }

    @GetMapping("/profile/{id}")
    public String getProfile(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        User user = userService.get(id);
        model.addAttribute("actionEnable", currentUser.equalsId(id) || currentUser.isAdmin());
        model.addAttribute("user", userConverter.convertToDto(user));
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
            User user = userService.get(id);
            model.addAttribute("user", userConverter.convertToDto(user));
        }
        return "editUser";
    }

    @PostMapping("/profile/{id}/edit")
    public String commitEdit(
            @PathVariable Long id,
            @ModelAttribute UserDto userDto,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        if(validateAccess(id, currentUser)) {
            return ControllerUtils.accessDenied(model);
        }
        if(!userService.updateWithoutPasswordAndRole(userConverter.convertToEntity(userDto))) {
            return ControllerUtils.revertWithMessage(userDto, model, userDto.getUsername() + " username exist!", "editUser");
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
        User user = userService.get(id);
        model.addAttribute("user", userConverter.convertToDto(user));
        model.addAttribute("type", currentUser.isAdmin() ? UpdatePasswordType.ADMIN : UpdatePasswordType.USER);
        return "passwordForm";
    }

    @PostMapping("/profile/{id}/update-password")
    public String commitUpdatePassword(
            @PathVariable Long id,
            @ModelAttribute UserDto userDto,
            @AuthenticationPrincipal User currentUser,
            Model model
    ) {
        String result = validatePasswordUpdate(id, userDto, currentUser, model);
        if(result != null) {
            model.addAttribute("type", currentUser.isAdmin() ? UpdatePasswordType.ADMIN : UpdatePasswordType.USER);
            return result;
        }
        userService.updatePassword(id, userDto.getPassword());
        return "redirect:/profile/" + id;
    }

    private boolean validateAccess(Long id, User currentUser) {
        return !(currentUser.equalsId(id) || currentUser.isAdmin());
    }

    private String validatePasswordUpdate(Long id, UserDto userDto, User currentUser, Model model) {
        if(validateAccess(id, currentUser)) {
            return ControllerUtils.accessDenied(model);
        }
        if(!userDto.getPassword().equals(userDto.getPasswordConfirm())) {
            return ControllerUtils.revertWithMessage(userDto, model, "Password not confirmed", "passwordForm");
        }
        if(!currentUser.isAdmin() && !userService.matchesPassword(userDto.getOldPassword(), id)) {
            return ControllerUtils.revertWithMessage(userDto, model, "Old password isn't correct", "passwordForm");
        }
        return null;
    }

    private enum UpdatePasswordType {
        USER, ADMIN
    }
}
