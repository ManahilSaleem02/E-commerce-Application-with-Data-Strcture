/* ============================================================
   app.js  -  all the browser-side JavaScript for the project.

   Each page includes this file and then calls ONE init function
   (for example initDashboard() or initProducts()) at the bottom
   of its HTML. The functions talk to the Java backend using
   fetch() and the /api/... endpoints defined in ApiController.
   ============================================================ */

// Small helper: GET data from the backend and return JSON.
async function getJSON(url) {
    const response = await fetch(url);
    return response.json();
}

// Small helper: POST JSON data to the backend and return JSON.
async function postJSON(url, data) {
    const response = await fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });
    return response.json();
}

/* ============================================================
   DASHBOARD PAGE
   Loads the summary cards and the three sections.
   ============================================================ */
async function initDashboard() {
    const data = await getJSON("/api/dashboard");

    // Fill the three summary cards.
    document.getElementById("totalProducts").textContent = data.totalProducts;
    document.getElementById("totalOrders").textContent = data.totalOrders;
    document.getElementById("totalCategories").textContent = data.totalCategories;

    // Recent (pending) orders.
    const ordersBody = document.getElementById("recentOrders");
    ordersBody.innerHTML = "";
    data.recentOrders.forEach(o => {
        ordersBody.innerHTML +=
            `<tr><td>${o.orderId}</td><td>${o.productName}</td><td>${o.quantity}</td><td>${o.status}</td></tr>`;
    });

    // Recently viewed products (from the Stack).
    const viewedBody = document.getElementById("recentlyViewed");
    viewedBody.innerHTML = "";
    if (data.recentlyViewed.length === 0) {
        viewedBody.innerHTML = `<tr><td colspan="2" class="text-muted">No products viewed yet. Open the Products page and click "View".</td></tr>`;
    }
    data.recentlyViewed.forEach(p => {
        viewedBody.innerHTML += `<tr><td>${p.id}</td><td>${p.name}</td></tr>`;
    });

    // Top selling products (from the Max Heap).
    const topBody = document.getElementById("topSellers");
    topBody.innerHTML = "";
    data.topSellers.forEach(p => {
        topBody.innerHTML +=
            `<tr><td>${p.name}</td><td>${p.category}</td><td>${p.salesCount}</td></tr>`;
    });
}

/* ============================================================
   PRODUCTS PAGE  (Hash Table)
   ============================================================ */
async function initProducts() {
    await loadProducts();
}

// Load and show the full product table.
async function loadProducts() {
    const products = await getJSON("/api/products");
    const body = document.getElementById("productTable");
    body.innerHTML = "";
    products.forEach(p => {
        body.innerHTML = body.innerHTML +
            `<tr>
                <td>${p.id}</td>
                <td>${p.name}</td>
                <td>${p.category}</td>
                <td>${p.price}</td>
                <td>${p.salesCount}</td>
                <td>
                    <button class="btn btn-sm btn-outline-secondary" onclick="viewProduct(${p.id})">View</button>
                    <button class="btn btn-sm btn-outline-danger" onclick="deleteProduct(${p.id})">Delete</button>
                </td>
            </tr>`;
    });
}

// Add a new product using the form values.
async function addProduct() {
    const product = {
        id: parseInt(document.getElementById("pId").value),
        name: document.getElementById("pName").value,
        category: document.getElementById("pCategory").value,
        price: parseFloat(document.getElementById("pPrice").value),
        salesCount: parseInt(document.getElementById("pSales").value || "0")
    };
    if (!product.id || !product.name) {
        alert("Please enter at least a Product ID and Name.");
        return;
    }
    await postJSON("/api/products", product);
    document.getElementById("productForm").reset();
    await loadProducts();
}

// Search for a product by id and show the result.
async function searchProduct() {
    const id = document.getElementById("searchId").value;
    if (!id) { return; }
    const product = await getJSON("/api/products/search/" + id);
    const result = document.getElementById("searchResult");
    if (product) {
        result.innerHTML =
            `<div class="alert alert-success">Found: <b>${product.name}</b> (${product.category}) - Price ${product.price}, Sales ${product.salesCount}</div>`;
    } else {
        result.innerHTML = `<div class="alert alert-warning">No product found with ID ${id}.</div>`;
    }
}

// Delete a product by id.
async function deleteProduct(id) {
    await fetch("/api/products/" + id, { method: "DELETE" });
    await loadProducts();
}

// View a product (pushes it onto the browsing-history stack).
async function viewProduct(id) {
    const product = await getJSON("/api/products/view/" + id);
    if (product) {
        alert("Viewing " + product.name + ". It was added to your browsing history (Stack).");
    }
}

/* ============================================================
   CATEGORIES PAGE  (BST)
   ============================================================ */
async function initCategories() {
    await loadCategories();
}

async function loadCategories() {
    const categories = await getJSON("/api/categories"); // already sorted by BST
    const list = document.getElementById("categoryList");
    list.innerHTML = "";
    categories.forEach(c => {
        list.innerHTML += `<li class="list-group-item">${c}</li>`;
    });
}

async function addCategory() {
    const name = document.getElementById("categoryName").value;
    if (!name) { return; }
    await postJSON("/api/categories", { name: name });
    document.getElementById("categoryName").value = "";
    await loadCategories();
}

/* ============================================================
   ORDERS PAGE  (Queue)
   ============================================================ */
async function initOrders() {
    await loadOrders();
}

async function loadOrders() {
    const orders = await getJSON("/api/orders");
    const body = document.getElementById("orderTable");
    body.innerHTML = "";
    if (orders.length === 0) {
        body.innerHTML = `<tr><td colspan="4" class="text-muted">The order queue is empty.</td></tr>`;
    }
    orders.forEach(o => {
        body.innerHTML +=
            `<tr><td>${o.orderId}</td><td>${o.productName}</td><td>${o.quantity}</td><td>${o.status}</td></tr>`;
    });
}

async function placeOrder() {
    const productName = document.getElementById("orderProduct").value;
    const quantity = parseInt(document.getElementById("orderQty").value || "1");
    if (!productName) {
        alert("Please enter a product name.");
        return;
    }
    await postJSON("/api/orders", { productName: productName, quantity: quantity });
    document.getElementById("orderProduct").value = "";
    document.getElementById("orderQty").value = "";
    await loadOrders();
}

async function processNextOrder() {
    const order = await postJSON("/api/orders/process", {});
    if (order) {
        alert("Processed order #" + order.orderId + " (" + order.productName + ").");
    } else {
        alert("No pending orders to process.");
    }
    await loadOrders();
}

/* ============================================================
   RECOMMENDATIONS PAGE  (Graph)
   ============================================================ */
async function initRecommendations() {
    // Fill the product dropdown with current product names.
    const products = await getJSON("/api/products");
    const select = document.getElementById("recProduct");
    select.innerHTML = "";
    products.forEach(p => {
        select.innerHTML += `<option value="${p.name}">${p.name}</option>`;
    });
}

async function getRecommendations() {
    const name = document.getElementById("recProduct").value;
    const recs = await getJSON("/api/recommendations/" + encodeURIComponent(name));
    const list = document.getElementById("recList");
    list.innerHTML = "";
    if (recs.length === 0) {
        list.innerHTML = `<li class="list-group-item text-muted">No related products found for ${name}.</li>`;
        return;
    }
    recs.forEach(r => {
        list.innerHTML += `<li class="list-group-item">${r}</li>`;
    });
}
