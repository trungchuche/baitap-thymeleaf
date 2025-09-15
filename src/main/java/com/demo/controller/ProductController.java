package com.demo.controller;

import com.demo.model.Product;
import com.demo.service.IProductService;
import com.demo.service.ProductServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/products")
public class ProductController {
    private final IProductService productService = new ProductServiceImpl();

    @GetMapping("")
    public String index(Model model) {
        List<Product> productList = productService.getAllProducts();
        model.addAttribute("products", productList);
        return "index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product", new Product());
        return "create";
    }

    @PostMapping("/save")
    public String save(Product product, RedirectAttributes redirect) {
        product.setId((long) (Math.random() * 10000));
        productService.createProduct(product);
        redirect.addFlashAttribute("success", "Saved product successfully!");
        return "redirect:/products";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable long id, Model model, RedirectAttributes redirect) {
        Product product = productService.getProductById(id);
        if (product == null) {
            redirect.addFlashAttribute("error", "Product not found!");
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        return "update";
    }

    @PostMapping("/update")
    public String update(Product product, RedirectAttributes redirect) {
        productService.updateProduct(product);
        redirect.addFlashAttribute("success", "Updated product successfully!");
        return "redirect:/products";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        return "/delete";
    }
    @PostMapping("/delete")
    public String delete(Product product, RedirectAttributes redirect) {
        productService.deleteProduct(product.getId());
        redirect.addFlashAttribute("success", "Deleted product successfully!");
        return "redirect:/products";
    }

    @GetMapping("/{id}/view")
    public String view(@PathVariable long id, Model model, RedirectAttributes redirect) {
        Product product = productService.getProductById(id);
        if (product == null) {
            redirect.addFlashAttribute("error", "Product not found!");
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        return "view";
    }

    @PostMapping("/view")
    public String postView(Product product, RedirectAttributes redirect) {
        return "redirect:/products/" + product.getId() + "/view";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        List<Product> productList = productService.searchProducts(keyword);
        model.addAttribute("products", productList);
        model.addAttribute("keyword", keyword);
        return "index";
    }
}
