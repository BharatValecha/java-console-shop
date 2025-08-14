<<<<<<< HEAD
**E-Commerce System (Java Project)**

**Description**

This is a Java-based project designed to manage and display product details on an e-commerce platform. The system supports user authentication, product management, shopping cart functionality, and discount application using coupon codes.

The project demonstrates the use of **OOP concepts** like abstract classes, inheritance, and encapsulation.

**Features**

- **User Authentication:** Supports Customer and Admin roles
- **Product Management:** Handles clothing (male/female) and electronics
- **Shopping Cart:** Add items, view cart, and calculate total price
- **Discount System:** Apply valid coupon codes to get discounts
- **Object-Oriented Design:** Abstract classes, inheritance, and polymorphism

**User Credentials**

| **Role** | **ID** | **Password** |
| --- | --- | --- |
| Customer | customer | cust123 |
| Admin | admin | admin123 |

**Discounts**

| **Coupon** | **Discount** |
| --- | --- |
| ISSE | 10% |
| Ritsumeikan | 20% |

**Classes Overview**

**1\. Product (Abstract)**

Represents a general product on the platform.  
**Attributes:** name, price, id, productCount, category  
**Methods:** getName(), getPrice(), getId(), getCategory(), getProductCount(), getDescription()

**2\. Clothing (Abstract)**

Extends Product. Represents clothing products.  
**Attributes:** brand, size  
**Methods:** getBrand(), getSize(), getDescription()

**3\. MaleClothing**

Represents clothing for males. Extends Clothing.  
**Attributes:** material  
**Methods:** getMaterial(), getDescription()

**4\. FemaleClothing**

Represents clothing for females. Extends Clothing.  
**Attributes:** pattern  
**Methods:** getPattern(), getDescription()

**5\. Electronics**

Represents electronic products. Extends Product.  
**Attributes:** brand  
**Methods:** getBrand(), getDescription()

**6\. Cart**

Manages products added to a shopping cart.  
**Methods:** addItem(), getTotalPrice(), viewCart()

**7\. CartItem**

Represents an item in the cart.  
**Attributes:** product, quantity  
**Methods:** getTotalPrice(), toString()

**8\. User**

Represents a system user with credentials and role.  
**Attributes:** username, password, role  
**Methods:** getUsername(), getPassword(), getRole()

**9\. UserManager**

Manages registered users and authentication.  
**Methods:** register(), authenticate()

**10\. DiscountSystem**

Handles discounts using coupon codes.  
**Methods:** applyDiscount()

**Future Improvements**

- Allow product search by category
- Add option to remove items from the cart
- Implement a GUI interface for easier usage
=======
# E-Commerce-System
>>>>>>> 017b75b05a5da16dcb7ff3a91a5f9e26fa33aa20
