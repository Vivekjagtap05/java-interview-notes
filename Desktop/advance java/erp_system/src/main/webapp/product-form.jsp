<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Product" %>
<%
    Product product = (Product) request.getAttribute("product");
    boolean isEdit = (product != null);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= isEdit ? "Edit Product" : "Add Product" %> - ERP System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="dashboard-container">
        <%@ include file="sidebar.jsp" %>
        
        <div class="main-content">
            <%@ include file="topbar.jsp" %>
            
            <div class="page-content">
                <div class="page-header">
                    <h1><%= isEdit ? "Edit Product" : "Add New Product" %></h1>
                </div>
                
                <div class="card">
                    <form action="ProductServlet" method="post" class="product-form">
                        <input type="hidden" name="action" value="<%= isEdit ? "update" : "add" %>">
                        <% if (isEdit) { %>
                            <input type="hidden" name="productId" value="<%= product.getProductId() %>">
                        <% } %>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="sku">SKU *</label>
                                <input type="text" id="sku" name="sku" 
                                       value="<%= isEdit ? product.getSku() : "" %>" 
                                       required>
                            </div>
                            
                            <div class="form-group">
                                <label for="name">Product Name *</label>
                                <input type="text" id="name" name="name" 
                                       value="<%= isEdit ? product.getName() : "" %>" 
                                       required>
                            </div>
                        </div>
                        
                        <div class="form-group">
                            <label for="description">Description</label>
                            <textarea id="description" name="description" rows="3"><%= isEdit ? product.getDescription() : "" %></textarea>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="category">Category *</label>
                                <select id="category" name="category" required>
                                    <option value="">Select Category</option>
                                    <option value="Electronics" <%= isEdit && "Electronics".equals(product.getCategory()) ? "selected" : "" %>>Electronics</option>
                                    <option value="Furniture" <%= isEdit && "Furniture".equals(product.getCategory()) ? "selected" : "" %>>Furniture</option>
                                    <option value="Accessories" <%= isEdit && "Accessories".equals(product.getCategory()) ? "selected" : "" %>>Accessories</option>
                                </select>
                            </div>
                            
                            <div class="form-group">
                                <label for="price">Price *</label>
                                <input type="number" id="price" name="price" step="0.01" 
                                       value="<%= isEdit ? product.getPrice() : "" %>" 
                                       required>
                            </div>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="stockQuantity">Stock Quantity *</label>
                                <input type="number" id="stockQuantity" name="stockQuantity" 
                                       value="<%= isEdit ? product.getStockQuantity() : "" %>" 
                                       required>
                            </div>
                            
                            <div class="form-group">
                                <label for="reorderLevel">Reorder Level *</label>
                                <input type="number" id="reorderLevel" name="reorderLevel" 
                                       value="<%= isEdit ? product.getReorderLevel() : "" %>" 
                                       required>
                            </div>
                        </div>
                        
                        <div class="form-row">
                            <div class="form-group">
                                <label for="supplierId">Supplier ID</label>
                                <input type="number" id="supplierId" name="supplierId" 
                                       value="<%= isEdit ? product.getSupplierId() : "1" %>">
                            </div>
                            
                            <div class="form-group">
                                <label for="status">Status *</label>
                                <select id="status" name="status" required>
                                    <option value="Active" <%= isEdit && "Active".equals(product.getStatus()) ? "selected" : "" %>>Active</option>
                                    <option value="Inactive" <%= isEdit && "Inactive".equals(product.getStatus()) ? "selected" : "" %>>Inactive</option>
                                    <option value="Discontinued" <%= isEdit && "Discontinued".equals(product.getStatus()) ? "selected" : "" %>>Discontinued</option>
                                </select>
                            </div>
                        </div>
                        
                        <div class="form-actions">
                            <button type="submit" class="btn btn-primary">
                                <%= isEdit ? "Update Product" : "Add Product" %>
                            </button>
                            <button type="button" class="btn btn-secondary" 
                                    onclick="location.href='ProductServlet?action=list'">
                                Cancel
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>