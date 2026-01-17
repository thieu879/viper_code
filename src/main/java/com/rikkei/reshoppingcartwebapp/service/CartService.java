package com.rikkei.reshoppingcartwebapp.service;

import org.springframework.stereotype.Service;

import com.rikkei.reshoppingcartwebapp.model.CartItem;
import com.rikkei.reshoppingcartwebapp.model.Product;
import com.rikkei.reshoppingcartwebapp.model.Cart;
import com.rikkei.reshoppingcartwebapp.repository.CartItemRepository;
import com.rikkei.reshoppingcartwebapp.repository.CartRepository;
import com.rikkei.reshoppingcartwebapp.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public List<CartItem> getCartItems(Integer cartId) {
        var items = cartItemRepository.findByCartId(cartId);
        return items != null ? items : List.of();
    }

    public void addProductToCart(Integer cartId, Integer productId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();

        CartItem item = cartItemRepository.findByCartIdAndProductId(cartId, productId).orElse(null);

        if (item != null) {
            item.setQuantity(item.getQuantity() + 1);
        } else {
            item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(1);
        }

        cartItemRepository.save(item);
    }

    public void increaseProductQuantity(Integer cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId).orElseThrow();
        item.setQuantity(item.getQuantity() + 1);
        cartItemRepository.save(item);
    }

    public void decreaseProductQuantity(Integer cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId).orElseThrow();
        if (item.getQuantity() > 1) {
            item.setQuantity(item.getQuantity() - 1);
            cartItemRepository.save(item);
        } else {
            cartItemRepository.delete(item);
        }
    }

    public void removeProductFromCart(Integer cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    public void clearCart(Integer cartId) {
        cartItemRepository.deleteByCartId(cartId);
    }

    public BigDecimal calculateTotal(Integer cartId) {
        return getCartItems(cartId)
                .stream()
                .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
