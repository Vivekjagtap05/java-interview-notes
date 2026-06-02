<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.Product" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Products - ERP System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="dashboard-container">
        <!-- Sidebar -->
        <%@ include file="sidebar.jsp" %>
        
        <!-- Main Content -->
        <div class="main-content">
            <!-- Top Bar -->
            <%@ include file="topbar.jsp" %>
            
            <!-- Page Content -->
            <div class="page-content">
                <div class="page-header">
                    <h1>Inventory Management</h1>
                    <button class="btn btn-primary" onclick="location.href='product-form.jsp'">
                        + Add Product
                    </button>
                </div>
                
                <!-- Search Bar -->
                <div class="search-container">
                    <form action="ProductServlet" method="get">
                        <input type="hidden" name="action" value="search">
                        <div class="search-bar">
                            <input type="text" name="keyword" 
                                   placeholder="Search products..." 
                                   value="<%= request.getAttribute("keyword") != null ? request.getAttribute("keyword") : "" %>">
                            <button type="submit" class="btn btn-secondary">Search</button>
                        </div>
                    </form>
                </div>
                
                <!-- Products Table -->
                <div class="card">
                    <div class="table-responsive">
                        <table class="data-table">
                            <thead>
                                <tr>
                                    <th>SKU</th>
                                    <th>Product Name</th>
                                    <th>Category</th>
                                    <th>Stock</th>
                                    <th>Price</th>
                                    <th>Status</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% 
                                List<Product> products = (List<Product>) request.getAttribute("products");
                                if (products != null && !products.isEmpty()) {
                                    for (Product product : products) {
                                        String stockClass = "";
                                        String stockStatus = product.getStockStatus();
                                        
                                        if (stockStatus.equals("Critical")) {
                                            stockClass = "badge-danger";
                                        } else if (stockStatus.equals("Low")) {
                                            stockClass = "badge-warning";
                                        } else {
                                            stockClass = "badge-success";
                                        }
                                %>
                                <tr>
                                    <td><strong><%= product.getSku() %></strong></td>
                                    <td><%= product.getName() %></td>
                                    <td><%= product.getCategory() %></td>
                                    <td>
                                        <span class="badge <%= stockClass %>">
                                            <%= product.getStockQuantity() %> (<%= stockStatus %>)
                                        </span>
                                    </td>
                                    <td><strong>$<%= product.getPrice() %></strong></td>
                                    <td>
                                        <span class="badge badge-success"><%= product.getStatus() %></span>
                                    </td>
                                    <td>
                                        <div class="action-buttons">
                                            <a href="ProductServlet?action=edit&id=<%= product.getProductId() %>" 
                                               class="btn btn-sm btn-info" title="Edit">
                                                ✏️
                                            </a>
                                            <a href="ProductServlet?action=delete&id=<%= product.getProductId() %>" 
                                               class="btn btn-sm btn-danger" 
                                               onclick="return confirm('Delete this product?')" 
                                               title="Delete">
                                                🗑️
                                            </a>
                                        </div>
                                    </td>
                                </tr>
                                <% 
                                    }
                                } else {
                                %>
                                <tr>
                                    <td colspan="7" class="text-center">No products found</td>
                                </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="js/script.js"></script>
</body>
</html>