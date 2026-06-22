const apiFetch = async (url, options) => {
    try {
        return await fetch(url, options);
    } catch (err) {
        if (err.name === 'TypeError' && err.message === 'Failed to fetch') {
            throw new Error('Unable to connect to server. Please wait for it to start.');
        }
        throw err;
    }
};

const API_URL = 'http://127.0.0.1:8080/api';

const api = {
    // Auth
    login: async (email, password) => {
        try {
            const response = await apiFetch(`${API_URL}/auth/login`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ email, password })
            });
            if (!response.ok) throw new Error('Login failed');
            const data = await response.json();
            localStorage.setItem('token', data.token);
            localStorage.setItem('user', JSON.stringify(data));
            return data;
        } catch (error) {
            throw error;
        }
    },
    
    register: async (name, email, password) => {
        try {
            const response = await apiFetch(`${API_URL}/auth/register`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ name, email, password })
            });
            if (!response.ok) {
                let errMsg = 'Registration failed';
                try {
                    const errData = await response.json();
                    if (errData.message) errMsg = errData.message;
                } catch (e) {}
                throw new Error(errMsg);
            }
            return await response.json();
        } catch (error) {
            throw error;
        }
    },

    logout: () => {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        window.location.href = 'index.html';
    },

    getToken: () => localStorage.getItem('token'),
    getUser: () => JSON.parse(localStorage.getItem('user') || 'null'),
    isAuthenticated: () => !!localStorage.getItem('token'),

    // Products
    getProducts: async () => {
        const response = await apiFetch(`${API_URL}/products`);
        return response.json();
    },

    getProductsByCategory: async (category) => {
        const response = await apiFetch(`${API_URL}/products/category/${category}`);
        return response.json();
    },

    getProductById: async (id) => {
        const response = await apiFetch(`${API_URL}/products/${id}`);
        return response.json();
    },

    searchProducts: async (query) => {
        const response = await apiFetch(`${API_URL}/products/search?q=${encodeURIComponent(query)}`);
        return response.json();
    },

    // Cart
    getCart: async () => {
        const token = api.getToken();
        if (!token) return [];
        const response = await apiFetch(`${API_URL}/cart`, {
            headers: { 'Authorization': `Bearer ${token}` }
        });
        return response.json();
    },

    addToCart: async (productId, quantity) => {
        const token = api.getToken();
        if (!token) {
            alert("Please login first!");
            window.location.href = 'login.html';
            return;
        }
        const response = await apiFetch(`${API_URL}/cart`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify({ productId, quantity })
        });
        
        if (response.ok) {
            showToast('Product added to cart');
            const badge = document.getElementById('navCartBadge');
            if (badge) {
                badge.innerText = parseInt(badge.innerText || 0) + quantity;
            }
        }
        
        return response.json();
    },
    
    removeFromCart: async (id) => {
        const token = api.getToken();
        await apiFetch(`${API_URL}/cart/${id}`, {
            method: 'DELETE',
            headers: { 'Authorization': `Bearer ${token}` }
        });
    },

    toggleSaveForLater: async (id) => {
        const token = api.getToken();
        const response = await apiFetch(`${API_URL}/cart/${id}/save-for-later`, {
            method: 'PUT',
            headers: { 'Authorization': `Bearer ${token}` }
        });
        if (!response.ok) throw new Error('Failed to toggle save for later');
        return response.json();
    },

    // Wishlist
    getWishlist: async () => {
        const token = api.getToken();
        if (!token) return [];
        const response = await apiFetch(`${API_URL}/wishlist`, {
            headers: { 'Authorization': `Bearer ${token}` }
        });
        if (!response.ok) {
            if (response.status === 401) {
                api.logout();
                window.location.href = 'login.html';
            }
            throw new Error('Failed to load wishlist');
        }
        return response.json();
    },

    addToWishlist: async (productId) => {
        const token = api.getToken();
        if (!token) {
            alert("Please login first!");
            window.location.href = 'login.html';
            return;
        }
        const response = await apiFetch(`${API_URL}/wishlist/${productId}`, {
            method: 'POST',
            headers: { 'Authorization': `Bearer ${token}` }
        });
        if (response.ok) {
            showToast('Added to wishlist');
        } else {
            const data = await response.json();
            showToast(data.message || 'Error adding to wishlist');
        }
        return response;
    },

    removeFromWishlist: async (productId) => {
        const token = api.getToken();
        const response = await apiFetch(`${API_URL}/wishlist/${productId}`, {
            method: 'DELETE',
            headers: { 'Authorization': `Bearer ${token}` }
        });
        if (response.ok) {
            showToast('Removed from wishlist');
        }
        return response;
    },

    // Orders
    placeOrder: async (address) => {
        const token = api.getToken();
        const response = await apiFetch(`${API_URL}/orders`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`
            },
            body: JSON.stringify({ address })
        });
        if (!response.ok) throw new Error('Failed to place order');
        return response.json();
    },

    getOrders: async () => {
        const token = api.getToken();
        if (!token) return [];
        const response = await apiFetch(`${API_URL}/orders`, {
            headers: { 'Authorization': `Bearer ${token}` }
        });
        if (!response.ok) throw new Error('Failed to load orders');
        return response.json();
    }
};

// UI Helpers
function updateNavigation() {
    const user = api.getUser();
    const navActions = document.getElementById('navActions');
    
    const navLinks = document.querySelector('.nav-links');
    const isAuthPage = window.location.pathname.includes('register.html') || window.location.pathname.includes('login.html') || window.location.pathname.includes('index.html') || window.location.pathname === '/' || window.location.pathname.endsWith('/frontend/');
    if (navLinks && !document.getElementById('navSearchForm') && !isAuthPage) {
        const li = document.createElement('li');
        li.innerHTML = `
            <form id="navSearchForm" class="search-container" onsubmit="event.preventDefault(); window.location.href='products.html?search='+encodeURIComponent(document.getElementById('searchInput').value)">
                <input type="text" id="searchInput" placeholder="Search products..." autocomplete="off">
                <button type="submit" class="btn btn-primary">Search</button>
                <div id="searchSuggestions" class="suggestions-box" style="display: none;"></div>
            </form>
        `;
        navLinks.appendChild(li);

        const searchInput = document.getElementById('searchInput');
        const searchSuggestions = document.getElementById('searchSuggestions');
        let timeout = null;

        searchInput.addEventListener('input', (e) => {
            clearTimeout(timeout);
            const query = e.target.value.trim();
            if (!query) {
                searchSuggestions.style.display = 'none';
                return;
            }
            timeout = setTimeout(async () => {
                try {
                    const results = await api.searchProducts(query);
                    if (results.length > 0) {
                        searchSuggestions.innerHTML = results.slice(0, 5).map(p => 
                            `<div class="suggestion-item" onclick="window.location.href='products.html?search='+encodeURIComponent('${p.name}')">
                                <img src="${p.imageUrl || 'https://via.placeholder.com/30'}" alt="${p.name}">
                                <span>${p.name}</span>
                            </div>`
                        ).join('');
                        searchSuggestions.style.display = 'block';
                    } else {
                        searchSuggestions.innerHTML = '<div style="padding: 0.5rem; color: #888;">No results found</div>';
                        searchSuggestions.style.display = 'block';
                    }
                } catch(err) {
                    console.error(err);
                }
            }, 300);
        });

        document.addEventListener('click', (e) => {
            if (!e.target.closest('.search-container')) {
                searchSuggestions.style.display = 'none';
            }
        });
    }

    if (navActions) {
        if (user) {
            navActions.innerHTML = `
                <a href="wishlist.html" class="cart-nav-link" title="Wishlist">
                    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                        <path d="M20.84 4.61a5.5 5.5 0 0 0-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 0 0-7.78 7.78l1.06 1.06L12 21.23l7.78-7.78 1.06-1.06a5.5 5.5 0 0 0 0-7.78z"></path>
                    </svg>
                    Wishlist
                </a>
                <a href="cart.html" class="cart-nav-link">
                    <svg viewBox="0 0 24 24">
                        <path d="M7 18c-1.1 0-1.99.9-1.99 2S5.9 22 7 22s2-.9 2-2-.9-2-2-2zM1 2v2h2l3.6 7.59-1.35 2.45c-.16.28-.25.61-.25.96 0 1.1.9 2 2 2h12v-2H7.42c-.14 0-.25-.11-.25-.25l.03-.12.9-1.63h7.45c.75 0 1.41-.41 1.75-1.03l3.58-6.49c.08-.14.12-.31.12-.48 0-.55-.45-1-1-1H5.21l-.94-2H1zm16 16c-1.1 0-1.99.9-1.99 2s.89 2 1.99 2 2-.9 2-2-.9-2-2-2z"/>
                    </svg>
                    <span class="cart-badge" id="navCartBadge">0</span>
                    Cart
                </a>
                <a href="orders.html" class="cart-nav-link" style="margin-right: 1rem;">Orders</a>
                ${user.role === 'ROLE_ADMIN' ? '<a href="admin.html">Admin</a>' : ''}
                <a href="#" onclick="api.logout()">Logout (${user.name})</a>
            `;
            // Hide auth-only-guest buttons
            document.querySelectorAll('.auth-only-guest').forEach(el => el.style.display = 'none');
            
            // Fetch initial cart count
            api.getCart().then(cartItems => {
                const badge = document.getElementById('navCartBadge');
                if (badge && Array.isArray(cartItems)) {
                    badge.innerText = cartItems.reduce((acc, item) => acc + item.quantity, 0);
                }
            }).catch(console.error);
        } else {
            navActions.innerHTML = `
                <a href="index.html" class="btn btn-secondary">Login</a>
                <a href="index.html" class="btn btn-primary">Register</a>
            `;
        }
    }
}

document.addEventListener('DOMContentLoaded', updateNavigation);

// Toast Notification Helper
function showToast(message) {
    let toast = document.getElementById('toastNotification');
    if (!toast) {
        toast = document.createElement('div');
        toast.id = 'toastNotification';
        toast.className = 'toast';
        toast.innerHTML = `
            <span class="toast-icon">✓</span>
            <span class="toast-message"></span>
        `;
        document.body.appendChild(toast);
    }
    toast.querySelector('.toast-message').innerText = message;
    
    // Reset animation by removing and re-adding class
    toast.classList.remove('show');
    void toast.offsetWidth; // Trigger reflow
    toast.classList.add('show');
    
    // Clear any existing timeout
    if (toast.hideTimeout) clearTimeout(toast.hideTimeout);
    
    toast.hideTimeout = setTimeout(() => {
        toast.classList.remove('show');
    }, 3000);
}
