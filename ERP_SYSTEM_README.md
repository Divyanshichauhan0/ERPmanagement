# ERP Management System

A comprehensive Enterprise Resource Planning (ERP) system built with Spring Boot and Thymeleaf, featuring role-based access control and multiple business modules.

## 🚀 Features

### Core Modules
- **Employee Management** - Complete employee lifecycle management
- **Procurement** - Purchase request and approval system
- **Sales Management** - Sales tracking and customer management
- **Order Management** - Order processing and delivery tracking
- **HR Dashboard** - Human resources analytics and reporting
- **Payroll System** - Salary management and payroll reports

### Key Features
- ✅ Role-based access control (Manager/Employee)
- ✅ Responsive web design with modern UI
- ✅ Pagination and search functionality
- ✅ Real-time dashboard with statistics
- ✅ Form validation and error handling
- ✅ Clean, maintainable code structure

## 🏗️ System Architecture

### Technology Stack
- **Backend**: Spring Boot 3.x
- **Frontend**: Thymeleaf templates with custom CSS
- **Database**: JPA/Hibernate with H2 (in-memory)
- **Security**: Session-based authentication
- **Build Tool**: Maven

### Project Structure
```
src/main/java/com/example/sales/
├── Employee/          # Employee management
├── User/             # Authentication & user management
├── Procurement/      # Purchase requests & orders
├── Sales/           # Sales management
├── Order/           # Order processing
├── HR/              # Human resources
├── Payroll/         # Payroll management
└── DashboardController.java

src/main/resources/templates/
├── login.html           # Landing page
├── dashboard.html       # Main dashboard
├── employee-*.html      # Employee templates
├── purchase-request-*.html # Procurement templates
├── sales-*.html        # Sales templates
├── order-*.html        # Order templates
├── hr-dashboard.html   # HR dashboard
└── payroll-dashboard.html # Payroll dashboard
```

## 🔐 User Roles & Permissions

### Manager Role
- Full access to all modules
- Can create, edit, delete records
- Access to HR and Payroll dashboards
- Can approve/reject purchase requests
- Can manage order statuses

### Employee Role
- View-only access to most modules
- Can create purchase requests
- Can add sales and orders
- Limited access to sensitive information

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Installation
1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Open your browser and go to `http://localhost:8080`

### Demo Credentials
- **Manager**: `admin` / `admin123`
- **Employee**: `user` / `user123`

## 📱 Module Details

### Employee Management
- Add, edit, delete employee records
- Search and filter employees
- Department-wise organization
- Salary and position tracking

### Procurement System
- Create purchase requests
- Manager approval workflow
- Status tracking (Pending/Approved/Rejected)
- Department-wise request management

### Sales Management
- Track sales transactions
- Customer information management
- Product and quantity tracking
- Revenue analytics

### Order Management
- Order creation and processing
- Status workflow (Pending → Confirmed → Shipped → Delivered)
- Customer and shipping details
- Order tracking and management

### HR Dashboard
- Employee statistics and analytics
- Department distribution
- Active vs former employee tracking
- HR reports and insights

### Payroll System
- Salary management
- Department-wise payroll analysis
- Total payroll calculations
- Employee compensation tracking

## 🎨 UI/UX Features

- **Modern Design**: Clean, professional interface
- **Responsive Layout**: Works on desktop, tablet, and mobile
- **Color-coded Status**: Easy visual identification
- **Interactive Elements**: Hover effects and smooth transitions
- **Form Validation**: Client and server-side validation
- **Search & Filter**: Advanced filtering capabilities

## 🔧 Customization

### Adding New Modules
1. Create entity class in appropriate package
2. Create repository interface extending JpaRepository
3. Create controller with CRUD operations
4. Create Thymeleaf templates for UI
5. Update dashboard with new module links

### Styling
- All styles are inline in HTML templates
- Uses modern CSS Grid and Flexbox
- Gradient backgrounds and shadows
- Responsive design principles

## 📊 Database Schema

The system uses JPA entities with the following main tables:
- `users` - User authentication
- `employees` - Employee information
- `purchase_requests` - Procurement requests
- `sales` - Sales transactions
- `orders` - Order management

## 🚀 Future Enhancements

- Database integration (MySQL/PostgreSQL)
- Email notifications
- File upload capabilities
- Advanced reporting and analytics
- API endpoints for mobile apps
- Multi-language support
- Audit logging

## 📝 License

This project is created for educational and demonstration purposes.

## 🤝 Contributing

Feel free to fork the project and submit pull requests for improvements.

---

**Note**: This is a demonstration ERP system. For production use, additional security measures, database configuration, and testing would be required.
