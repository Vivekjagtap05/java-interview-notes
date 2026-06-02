package com.Servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Product;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ProductDAO productDAO;

    @Override
    public void init() {
        productDAO = new ProductDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                listProducts(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteProduct(request, response);
                break;
            case "search":
                searchProducts(request, response);
                break;
            default:
                listProducts(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                addProduct(request, response);
                break;
            case "update":
                updateProduct(request, response);
                break;
            default:
                listProducts(request, response);
                break;
        }
    }

    // List all products
    private void listProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Product> products = productDAO.getAllProducts();
        request.setAttribute("products", products);
        request.getRequestDispatcher("products.jsp").forward(request, response);
    }

    // Show edit form
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("id"));
        Product product = productDAO.getProductById(productId);
        request.setAttribute("product", product);
        request.getRequestDispatcher("product-form.jsp").forward(request, response);
    }

    // Add new product
    private void addProduct(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            String sku = request.getParameter("sku");
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String category = request.getParameter("category");
            BigDecimal price = new BigDecimal(request.getParameter("price"));
            int stockQuantity = Integer.parseInt(request.getParameter("stockQuantity"));
            int reorderLevel = Integer.parseInt(request.getParameter("reorderLevel"));
            int supplierId = Integer.parseInt(request.getParameter("supplierId"));
            String status = request.getParameter("status");

            Product product = new Product(sku, name, description, category, price, 
                                           stockQuantity, reorderLevel, supplierId, status);
            
            boolean success = productDAO.addProduct(product);
            
            if (success) {
                request.getSession().setAttribute("message", "Product added successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to add product!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error adding product: " + e.getMessage());
        }
        
        response.sendRedirect("ProductServlet?action=list");
    }

    // Update product
    private void updateProduct(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int productId = Integer.parseInt(request.getParameter("productId"));
            String sku = request.getParameter("sku");
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String category = request.getParameter("category");
            BigDecimal price = new BigDecimal(request.getParameter("price"));
            int stockQuantity = Integer.parseInt(request.getParameter("stockQuantity"));
            int reorderLevel = Integer.parseInt(request.getParameter("reorderLevel"));
            int supplierId = Integer.parseInt(request.getParameter("supplierId"));
            String status = request.getParameter("status");

            Product product = new Product(sku, name, description, category, price, 
                                           stockQuantity, reorderLevel, supplierId, status);
            product.setProductId(productId);
            
            boolean success = productDAO.updateProduct(product);
            
            if (success) {
                request.getSession().setAttribute("message", "Product updated successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to update product!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error updating product: " + e.getMessage());
        }
        
        response.sendRedirect("ProductServlet?action=list");
    }

    // Delete product
    private void deleteProduct(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int productId = Integer.parseInt(request.getParameter("id"));
            boolean success = productDAO.deleteProduct(productId);
            
            if (success) {
                request.getSession().setAttribute("message", "Product deleted successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to delete product!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.getSession().setAttribute("error", "Error deleting product: " + e.getMessage());
        }
        
        response.sendRedirect("ProductServlet?action=list");
    }

    // Search products
    private void searchProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            String keyword = request.getParameter("keyword");
            List<Product> products;
            
            if (keyword != null && !keyword.trim().isEmpty()) {
                products = productDAO.searchProducts(keyword);
                request.setAttribute("keyword", keyword);
            } else {
                products = productDAO.getAllProducts();
            }
            
            request.setAttribute("products", products);
            request.getRequestDispatcher("products.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error searching products: " + e.getMessage());
            listProducts(request, response);
        }
    }
}