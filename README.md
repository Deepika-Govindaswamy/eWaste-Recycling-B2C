|     Group Members    |
|----------------------| 
| Deepika Govindaswamy |
|     Beining Guo      |
|      Jialin Li       |
|      Yiming Li       |
|     Wenshan Yan      |
|      Wenhu Yang      |
|     Ziteng Zhao      | 


# How to run the code:

## The online address is:
- User side: https://ewaste.cc
- Administrator side: https://admin.ewaste.cc
- API address: http://api.ewaste.cc:8081 (Not directly accessible, use API connection only)
- API documentation: http://api.ewaste.cc:8081/swagger-ui.html

## For deployment, please refer to the Setup Guide section of the report.

# eWaste Recycling and Data Processing System - Development Plan 
**2025/03/05 JIALIN LI**


## 1. Technology Stack
- **Backend**: Java, Spring Boot, Spring MVC, Spring Security (JWT to be determined)
- **Database**: MySQL, Redis (to be determined), Flyway (to be determined)
- **Frontend**: Vue 3, Axios
- **Payment**: PayPal & Stripe (Sandbox mode)
- **Logging**: Logback
- **API Documentation**: Swagger/Postman
- **Others**: GitLab, Docker (to be determined)

## II. Functional Requirements

### 1. Account Management
- User registration, login (supports email, username)
- Role management (regular user, staff, admin)
- User permission control (Spring Security + JWT)
- Admin functions
  - Account management (ban, upgrade to staff)

### 2. Device Management
- User submits device information (device name, category, status, etc.)
- Device classification:
  - current: Current devices (market popular, sellable)
  - recycle: Recyclable devices (unsellable, only for recycling)
  - rare: Rare devices (may have collectible or second-hand market value)
  - unknown:Unknown devices (requires manual classification by staff)
- Staff review and classification management:
  - Device status management (visible/hidden/category adjustment)
  - Device database maintenance

### 3. Device Recycling & Data Processing
- Data cleaning
  - Optional "data cleaning" feature for devices to ensure data is irrecoverable
  - Cleaning performed by a third party
- Data recovery
  - Users can pay to request data recovery
  - Recovered data is stored in the cloud, with a temporary access link provided (3 months)
  - Additional payment can extend access (3-6 months)
- Device processing
  - Current devices: Recommended third-party trading platforms (e.g., CeX, eBay), with QR codes provided for offline transactions
  - Recyclable devices: Direct recycling option provided
  - Rare devices: May recommend auction or special handling
  - Unknown devices: Marked as pending review

### 4. Transactions & Payments
- User payment for data recovery (PayPal & Stripe)
- System collects referral fees from recycling transactions (paid by third parties)
- Payment record management (admin view)

### 5. Admin & Staff Functions
- User management (upgrade, ban)
- Device database management (add, update, classify)
- Order management (view payments & referral income)
- Data statistics & reports:
  - Number of recycled devices
  - Payment & referral fee statistics
  - Device classification status

## III. Development Phases

### Phase 1: Project Initialization
- Create Git repository, set up basic framework (GitLab)
- Configure Spring Boot + MySQL + Vue
- Define database table structure (users, devices, orders)
- Design basic APIs, draft initial API documentation with Swagger

### Phase 2: Backend Development
1. **Account Management**
   - User registration, login (to be determined: JWT)
   - Role permission control (device owner, staff, admin)
   - Account management (admin role modification)

2. **Device Management**
   - User submits device information
   - Device status flow (current, recycle, rare, unknown)
   - Staff review, edit, classification management

3. **Transactions & Data Recovery**
   - Payment interface (Stripe & PayPal sandbox)
   - Order management (data recovery & referral income)

4. **API Documentation & Logging**
   - Update API documentation with Swagger
   - Configure Logback to log critical operations

### Phase 3: Frontend Development
- Set up Vue3 + other components
- API calls (Axios)
- Device management interface (submit, view, classify)
- Transaction & order management interface
- Admin dashboard (statistics & management)

### Phase 4: Integration & Testing
- Backend API debugging
- Frontend interaction optimization
- Payment & order testing
- Bug fixes & performance optimization