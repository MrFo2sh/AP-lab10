package org.example.service;

import org.example.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private List<Product> products;

    public List<Product> getAllProducts(){
        products = new ArrayList<>();

        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );
        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );
        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );
        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );
        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );
        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );
        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );
        products.add(
                new Product("Cappuccino", "With Chocolate", "https://lh3.googleusercontent.com/aida-public/AB6AXuClLHo9pJTZpnuf0DFibiKUTZGiM1QZJylQo0kqEBexRUPLlD-8FqJQMgdX6w1FiyeMXYk_VHw8XlFzV7uJy9idEIgoZbcwukjfiP3QL2xJvFYrGaCAhBFWPhWTXlRb_2xRE3NcS5utjHLudMzord0oDw41BNgaupMHudZxLVkmP_NT2mpqkyGQWcwYrXnoymhxH9Y3Auht56BmuJNTtgiedgU0AxqaO8O-UXZXJdK-LKXvS6-O8dfV6KgvFK5KIQhIA2IAL6abPWQ", 4.8, 4.45)
        );

        return products;
    }
}
