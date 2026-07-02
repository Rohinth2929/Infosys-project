// Coffee Management System - Main JavaScript

// API Base URL
const API_BASE_URL = window.location.protocol === 'file:' ? 'http://localhost:8080/api' : '/api';

// Auth Token Management
const Auth = {
    getToken: () => localStorage.getItem('coffee_shop_token'),
    
    setToken: (token) => localStorage.setItem('coffee_shop_token', token),
    
    removeToken: () => localStorage.removeItem('coffee_shop_token'),
    
    getUser: () => {
        const user = localStorage.getItem('coffee_shop_user');
        return user ? JSON.parse(user) : null;
    },
    
    setUser: (user) => localStorage.setItem('coffee_shop_user', JSON.stringify(user)),
    
    removeUser: () => localStorage.removeItem('coffee_shop_user'),
    
    isAuthenticated: () => !!localStorage.getItem('coffee_shop_token'),
    
    logout: () => {
        localStorage.removeItem('coffee_shop_token');
        localStorage.removeItem('coffee_shop_user');
        window.location.href = 'index.html';
    }
};

// API Helper Functions
const API = {
    async request(endpoint, options = {}) {
        const token = Auth.getToken();
        const headers = {
            'Content-Type': 'application/json',
            ...(token && { 'Authorization': `Bearer ${token}` }),
            ...options.headers
        };

        try {
            const response = await fetch(`${API_BASE_URL}${endpoint}`, {
                ...options,
                headers
            });

            const data = await response.json();

            if (!response.ok) {
                throw new Error(data.message || 'Something went wrong');
            }

            return data;
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    },

    get: (endpoint) => API.request(endpoint, { method: 'GET' }),
    
    post: (endpoint, data) => API.request(endpoint, { 
        method: 'POST',
        body: JSON.stringify(data)
    }),
    
    put: (endpoint, data) => API.request(endpoint, { 
        method: 'PUT',
        body: JSON.stringify(data)
    }),
    
    delete: (endpoint) => API.request(endpoint, { method: 'DELETE' })
};

// Toast Notifications
const Toast = {
    show: (message, type = 'success') => {
        const toast = document.createElement('div');
        toast.className = `toast ${type}`;
        toast.textContent = message;
        document.body.appendChild(toast);
        
        setTimeout(() => {
            toast.remove();
        }, 3000);
    }
};

// Loading Spinner
const Loader = {
    show: () => {
        const loader = document.createElement('div');
        loader.className = 'page-loader';
        loader.id = 'page-loader';
        loader.innerHTML = `
            <div class="spinner-container">
                <div class="spinner"></div>
                <p>Loading...</p>
            </div>
        `;
        document.body.appendChild(loader);
    },
    
    hide: () => {
        const loader = document.getElementById('page-loader');
        if (loader) loader.remove();
    }
};

// Authentication Functions
const AuthService = {
    async login(email, password) {
        const data = await API.post('/auth/login', { email, password });
        Auth.setToken(data.token);
        Auth.setUser(data);
        return data;
    },

    async register(name, email, password, phone, role = 'CUSTOMER') {
        const data = await API.post('/auth/register', { name, email, password, phone, role });
        Auth.setToken(data.token);
        Auth.setUser(data);
        return data;
    },

    redirectBasedOnRole(role) {
        const roleDashboards = {
            'ADMIN': 'admin-dashboard.html',
            'CUSTOMER': 'customer-dashboard.html',
            'WAITER': 'waiter-dashboard.html',
            'CHEF': 'chef-dashboard.html'
        };
        
        window.location.href = roleDashboards[role] || 'index.html';
    }
};

// Menu Functions
const MenuService = {
    async getAllMenuItems() {
        return API.get('/menu');
    },

    async getAvailableMenuItems() {
        return API.get('/menu/available');
    },

    async getMenuItemsByCategory(category) {
        return API.get(`/menu/category/${category}`);
    }
};

// Order Functions
const OrderService = {
    async createOrder(orderData) {
        return API.post('/orders', orderData);
    },

    async getAllOrders() {
        return API.get('/orders');
    },

    async getOrdersByUser(userId) {
        return API.get(`/orders/user/${userId}`);
    },

    async getActiveOrders() {
        return API.get('/orders/active');
    },

    async updateOrderStatus(orderId, status) {
        return API.put(`/orders/${orderId}/status`, { status });
    }
};

// Booking Functions
const BookingService = {
    async createBooking(bookingData) {
        return API.post('/bookings', bookingData);
    },

    async getAllBookings() {
        return API.get('/bookings');
    },

    async getBookingsByUser(userId) {
        return API.get(`/bookings/user/${userId}`);
    },

    async getAvailableTables() {
        return API.get('/bookings/tables/available');
    }
};

// Analytics Functions
const AnalyticsService = {
    async getSummary() {
        return API.get('/analytics/summary');
    },

    async getOrdersPerDay() {
        return API.get('/analytics/orders-per-day');
    },

    async getRevenue() {
        return API.get('/analytics/revenue');
    },

    async getCategoryDistribution() {
        return API.get('/analytics/category-distribution');
    }
};

// Payment Functions
const PaymentService = {
    async createPaymentLink(orderId, upiId) {
        return API.post('/payments/create-link', { orderId, upiId });
    },

    async verifyPayment(razorpayOrderId, razorpayPaymentId, razorpaySignature) {
        return API.post('/payments/verify', { 
            razorpay_order_id: razorpayOrderId,
            razorpay_payment_id: razorpayPaymentId,
            razorpay_signature: razorpaySignature
        });
    }
};

// Razorpay Integration
const Razorpay = {
    init: (options) => {
        return new Promise((resolve, reject) => {
            const script = document.createElement('script');
            script.src = 'https://checkout.razorpay.com/v1/checkout.js';
            script.onload = () => {
                const rzp = new Razorpay(options);
                resolve(rzp);
            };
            script.onerror = () => {
                reject(new Error('Failed to load Razorpay SDK'));
            };
            document.head.appendChild(script);
        });
    }
};

// Chart Initialization
const Charts = {
    initBarChart: (canvasId, labels, data, label = 'Orders') => {
        const ctx = document.getElementById(canvasId).getContext('2d');
        return new Chart(ctx, {
            type: 'bar',
            data: {
                labels: labels,
                datasets: [{
                    label: label,
                    data: data,
                    backgroundColor: 'rgba(201, 169, 98, 0.8)',
                    borderColor: 'rgba(201, 169, 98, 1)',
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        display: false
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true
                    }
                }
            }
        });
    },

    initPieChart: (canvasId, labels, data, colors) => {
        const ctx = document.getElementById(canvasId).getContext('2d');
        return new Chart(ctx, {
            type: 'doughnut',
            data: {
                labels: labels,
                datasets: [{
                    data: data,
                    backgroundColor: colors || [
                        'rgba(201, 169, 98, 0.8)',
                        'rgba(44, 24, 16, 0.8)',
                        'rgba(139, 90, 43, 0.8)',
                        'rgba(212, 165, 116, 0.8)',
                        'rgba(76, 175, 80, 0.8)',
                        'rgba(33, 150, 243, 0.8)'
                    ]
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'bottom'
                    }
                }
            }
        });
    },

    initLineChart: (canvasId, labels, data, label = 'Revenue') => {
        const ctx = document.getElementById(canvasId).getContext('2d');
        return new Chart(ctx, {
            type: 'line',
            data: {
                labels: labels,
                datasets: [{
                    label: label,
                    data: data,
                    borderColor: 'rgba(201, 169, 98, 1)',
                    backgroundColor: 'rgba(201, 169, 98, 0.1)',
                    fill: true,
                    tension: 0.4
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        display: false
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true
                    }
                }
            }
        });
    }
};

// Initialize Charts on Dashboard
async function initDashboardCharts() {
    if (!Auth.isAuthenticated()) {
        window.location.href = 'login.html';
        return;
    }

    const user = Auth.getUser();
    if (user.role !== 'ADMIN') {
        Auth.redirectBasedOnRole(user.role);
        return;
    }

    try {
        // Summary Stats
        const summary = await AnalyticsService.getSummary();
        document.getElementById('totalUsers').textContent = summary.totalUsers;
        document.getElementById('totalOrders').textContent = summary.totalOrders;
        document.getElementById('totalMenuItems').textContent = summary.totalMenuItems;
        document.getElementById('activeTables').textContent = summary.activeTables;

        // Orders per day chart
        const ordersData = await AnalyticsService.getOrdersPerDay();
        const orderLabels = ordersData.map(o => o.date);
        const orderCounts = ordersData.map(o => o.count);
        
        if (orderLabels.length > 0) {
            Charts.initBarChart('ordersChart', orderLabels, orderCounts, 'Orders per Day');
        }

        // Category distribution
        const categoryData = await AnalyticsService.getCategoryDistribution();
        const categoryLabels = categoryData.map(c => c.category);
        const categoryCounts = categoryData.map(c => c.count);
        
        if (categoryLabels.length > 0) {
            Charts.initPieChart('categoryChart', categoryLabels, categoryCounts);
        }

        // Revenue
        const revenueData = await AnalyticsService.getRevenue();
        document.getElementById('totalRevenue').textContent = `$${revenueData.totalRevenue.toFixed(2)}`;
        
    } catch (error) {
        console.error('Error loading dashboard:', error);
    }
}

// Format Currency
function formatCurrency(amount) {
    return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD'
    }).format(amount);
}

// Format Date
function formatDate(dateString) {
    return new Date(dateString).toLocaleDateString('en-US', {
        year: 'numeric',
        month: 'short',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

// Check Auth on Protected Pages
function requireAuth() {
    if (!Auth.isAuthenticated()) {
        window.location.href = 'login.html';
        return false;
    }
    return true;
}

// Check Role
function requireRole(allowedRoles) {
    if (!requireAuth()) return false;
    
    const user = Auth.getUser();
    if (!allowedRoles.includes(user.role)) {
        Auth.redirectBasedOnRole(user.role);
        return false;
    }
    return true;
}

// Logout Handler
function handleLogout() {
    Auth.logout();
}

// Initialize on DOM Ready
document.addEventListener('DOMContentLoaded', () => {
    // Check if on dashboard page
    if (window.location.pathname.includes('dashboard')) {
        initDashboardCharts();
    }
});

// Export for use in other scripts
window.CoffeeShop = {
    Auth,
    API,
    Toast,
    Loader,
    AuthService,
    MenuService,
    OrderService,
    BookingService,
    AnalyticsService,
    PaymentService,
    Charts,
    formatCurrency,
    formatDate,
    requireAuth,
    requireRole,
    handleLogout
};

// Razorpay Key (Replace with your actual key)
window.RAZORPAY_KEY_ID = 'rzp_test_your_key_id';

