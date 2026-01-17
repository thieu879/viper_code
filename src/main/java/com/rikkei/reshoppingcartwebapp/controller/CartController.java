package com.rikkei.reshoppingcartwebapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.rikkei.reshoppingcartwebapp.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/{cartId}/add/{productId}")
    public String addProductToCart(@PathVariable Integer cartId, @PathVariable Integer productId) {
        cartService.addProductToCart(cartId, productId);
        return "redirect:/";
    }

    @PostMapping("/item/{cartItemId}/increase")
    public String increaseQuantity(@PathVariable Integer cartItemId) {
        cartService.increaseProductQuantity(cartItemId);
        return "redirect:/";
    }

    @PostMapping("/item/{cartItemId}/decrease")
    public String decreaseQuantity(@PathVariable Integer cartItemId) {
        cartService.decreaseProductQuantity(cartItemId);
        return "redirect:/";
    }

    @PostMapping("/item/{cartItemId}/remove")
    public String removeItem(@PathVariable Integer cartItemId) {
        cartService.removeProductFromCart(cartItemId);
        return "redirect:/";
    }

    @PostMapping("/{cartId}/clear")
    public String clearCart(@PathVariable Integer cartId) {
        cartService.clearCart(cartId);
        return "redirect:/";
    }
}
