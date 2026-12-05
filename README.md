# Java Console Shop

A command-line shopping simulator written in Java for a programming course. It runs in a terminal and uses Java's standard library.

## What you can do

- **Customer** — browse products by category, add available items to your cart, view the total, and try a discount coupon.
- **Admin** — browse the catalog and add products with a price and stock count.

The catalog, demo accounts, and cart live in memory for each run. The project demonstrates abstraction and inheritance through the product hierarchy, with separate classes for the cart, users, and discounts.

## Build and run

Install a JDK, then run these commands from the repository root.

```sh
javac -d out src/*.java
java -cp out ECommerce
```

## Try the demo

| Role | Username | Demo password |
| --- | --- | --- |
| Customer | `customer` | `cust123` |
| Admin | `admin` | `admin123` |

Sign in as the customer, choose **Add to Cart**, enter product ID `1` and quantity `2`, then choose **Apply Discount** and enter `ISSE` for 10% off. The `Ritsumeikan` coupon gives 20% off.

The built-in accounts are sample logins for the local demo.
