1. What is the difference between extends and implements?
extends makes the class inherit from the parent class

implement makes the class promise the provide certain methods

2. Why is Invoice not a subclass of Product? Why can both Book and Invoice implement Printable?
Invoice is not a product and it doesnt share products fields, book and invoice can implement printable becasue printable requires the object to be a able to produce a string

3. Why does Java reject first.calculatePrice() when first is declared as Printable?
java rejects it at first because it only sees one method getdisplaytext()

4. How does the loop in DisplayService select the correct method for each object?
during compile when displayservice hits book it calls books version of getdisplaytext, when it hits invoice it calls invoices version of getdisplaytext

5. What error did you observe when you removed the interface method from Invoice, and why?
"Invoice is not abstract and does not override abstract method getDisplayText() in Printable"
if a class says implement printable it must provide a body for every method in the interface, and at this point it didnt

6. Why could you add Customer without modifying DisplayService?
displayservice works with the interface not with specific class, it just call getdispaytext on whichever printable object it holds.
