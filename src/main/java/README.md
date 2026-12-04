java programming 45.00 john smith
java programming 45.00 john smith 
john smith

license type changes from null to annual

the 3 original products are still displayed

I added tablet as an extra product 
120 x 0.95 = 114 + 209.50 = 323.5

final price is 323.50 so its correct


1. What is the difference between the reference type and the object type in Product p = new Book(...)?
the reference type is the variable that controls methods you call at compile time, while object type is the real instance in memory that determines which method implementations runs at compile

2. Why does p.getAuthor() fail to compile when p refers to a Book?
p.getauthor fails to compile because java checks the method availability against the variables' declared type

3. Why does product.calculatePrice() return different results for different products in the same loop?
product.caclulateprice() returns different results in the same loop because of polymorphism, the compiler checks actual object time of each time and runs that specific subclasses overridden version of calculateprice()

4. What is the purpose of @Override and how does it help detect mistakes?
 Override tells the compiler to replace a method inherited from the parent, it helps detect a mistake by giving a compile time eror if something doesnt match

5. Why did ProductService not need to change when Electronics was introduced?
 productService does not need to change because of polymorphism, it interacts with the parent time

![img.png](img.png)