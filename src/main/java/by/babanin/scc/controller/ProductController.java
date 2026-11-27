package by.babanin.scc.controller;

import by.babanin.scc.domain.dto.ProductDto;
import by.babanin.scc.domain.Product;
import by.babanin.scc.domain.User;
import by.babanin.scc.repository.ProductRepository;
import org.javamoney.moneta.Money;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@SessionAttributes(types = User.class)
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping("/products/add")
    public String add(
            @ModelAttribute ProductDto productDto,
            @AuthenticationPrincipal User user
    ) {
        Product product = Product.builder()
                .name(productDto.getName())
                .quantity(productDto.getQuantity())
                .cost(Money.of(productDto.getDCost(), user.getCurrency()))
                .build();
        productRepository.save(product);
        return "redirect:/products";
    }

    @GetMapping("/products")
    public String getAll(
            @AuthenticationPrincipal User user,
            Model model
    ) {
        model.addAttribute("id", user.getId());
        model.addAttribute("fullName", user.getFullName());
        model.addAttribute("productForm", new ProductDto());
        model.addAttribute("products", productRepository.findAll());
        return "products";
    }
}
