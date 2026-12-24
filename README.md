Campus Cafe Inventory

Simple Java console app (org.airtribe) to track up to 10 cafe products in a Product[10] array.

Menu options

• 1 - Add a product (needs count < 10, price > 0, quantity > 0)
• 2 - Show stored products (1 to count)
• 3 - Total stock value (price * quantity summed up)
• 4 - Average price (to 2 decimals, plus rounded down with (int))
• 5 - Restock a product by number (1 to count, positive amount only)
• 6 - Duplicate a product and append " (copy)" to the name
• 0 - Exit and print Product.totalProducts


Deliverables

1. Why use count instead of products.length?
products.length stays 10 the whole time. count tells me how many items are actually added so loops don't hit null slots.
2. Why use products[num - 1]?
The menu lists products starting at 1, while Java arrays start at 0.
3. Why keep average as a double before casting to int?
If I cast to int right away, the decimals are gone. Keeping it double lets me print 2 decimal places first, then (int) gives the rounded-down number.
4. Why is totalProducts static?
So there is one shared counter across every Product object created, including copies.
