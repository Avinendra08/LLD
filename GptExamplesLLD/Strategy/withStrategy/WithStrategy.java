package GptExamplesLLD.Strategy.withStrategy;

public class WithStrategy {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor(new CreditCardPayment());
        processor.pay(100);

        // Change strategy at runtime
        processor.setStrategy(new PayPalPayment());
        processor.pay(200);

        processor.setStrategy(new CashPayment());
        processor.pay(50);
    }
}


/*
Strategy Pattern Example - Payment Example
-------------------------------------------

1️⃣ PaymentStrategy Interface:
   - Ye ek interface hai jisme ek method pay(double amount) define hai.
   - Saare concrete payment methods is interface ko implement karenge.
   - Purpose: Common contract for all payment types.

   File: PaymentStrategy.java
   interface PaymentStrategy {
       void pay(double amount);
   }

-----------------------------------------------------------

2️⃣ Concrete Strategies:
   - Ye classes PaymentStrategy ko implement karte hai.
   - Har ek ka apna logic hai pay karne ka.
   - Humne 3 types banaye: CreditCardPayment, PayPalPayment, CashPayment

   File: CreditCardPayment.java
   class CreditCardPayment implements PaymentStrategy {
       public void pay(double amount) {
           System.out.println("Paying " + amount + " using Credit Card");
       }
   }

  similarly other two also....

-----------------------------------------------------------

3️⃣ Context Class - PaymentProcessor
   - Ye class ek reference rakhti hai PaymentStrategy ka.
   - Constructor se ya setStrategy() method se hum strategy ko set karte hai.
   - pay(amount) call karne pe jo strategy currently set hai, uska pay method call hota hai.

   File: PaymentProcessor.java

-----------------------------------------------------------

4️⃣ Client / Main Class - WithStrategy
   - Ye class decide karta hai kaunsa payment method use karna hai.
   - Humne PaymentProcessor ka object banaya aur usme ek strategy pass ki.
   - Runtime pe strategy change kar sakte hai using setStrategy().

   File: WithStrategy.java

-----------------------------------------------------------

💡 Flow Summary (End-to-End):

1. Client (main) PaymentProcessor ka object banata hai.
2. PaymentProcessor ke constructor me ek PaymentStrategy pass hoti hai (e.g., CreditCardPayment).
3. PaymentProcessor ke andar ek reference store hota hai current strategy ka.
4. Jab processor.pay(amount) call hota hai, to ye internally **current strategy** ka pay() method call karta hai.
5. Agar hume runtime pe strategy change karni hai, to processor.setStrategy(new AnotherStrategy()) use karte hai.
6. Ab se jo bhi pay(amount) call hoga, wo **nayi strategy** ke according execute hoga.
7. Client ko har payment method ke liye alag logic likhne ki zarurat nahi; Strategy Pattern ye responsibility distribute kar deta hai.
8. Agar future me koi new payment type add karna ho (e.g., UPIPayment), to **existing code change nahi karna**, sirf new class implement karna, Open/Closed Principle follow hota hai.


The components of the Strategy pattern demonstrate encapsulation in practice:
Context: This class maintains a reference to a Strategy object and delegates tasks to it.
         The context encapsulates the logic that determines which algorithm to use, but it doesn't know the specific implementation details.

Strategy (Interface): This defines the common interface for all concrete algorithms, 
        representing the abstraction of the behavior. This interface encapsulates what the algorithm does, but not how it does it.

Concrete Strategies: These are separate classes that implement the Strategy interface.
         Each concrete strategy encapsulates a specific algorithm and its unique implementation. 
        The client can switch between these different algorithms by changing the concrete strategy object held by the context. 
-----------------------------------------------------------
1️⃣ Problem in earlier approach (Without Strategy)
Humne pehle PaymentProcessor class me saare payment methods ka logic hardcoded rakha tha (if-else statements: credit, paypal, cash).
Agar naya payment method add karna ho (UPI, Crypto…), hume existing class ko modify karna padta — ye Open/Closed Principle violate karta hai.
Code tightly coupled hai, maintenance mushkil ho jata hai, aur runtime pe flexibility nahi hai.

2️⃣ Idea of Strategy Pattern
Problem solve karne ke liye humne Strategy Pattern use kiya.
Core idea: Behavior ko encapsulate karo alag classes me, aur runtime pe choose karo.
Humne ek PaymentStrategy interface banaya jisme pay(amount) method defined hai.
Har payment method ab apni Concrete Strategy class me implement hota hai: CreditCardPayment, PayPalPayment, CashPayment.

3️⃣ How Context (PaymentProcessor) Works
PaymentProcessor class ke paas ek reference hota hai PaymentStrategy ka.
Constructor me ya setStrategy() method se hum strategy assign kar sakte hain.
Jab processor.pay(amount) call hota hai, to internally current strategy ka pay() method call hota hai.

4️⃣ Runtime flexibility / Dynamic behavior
Client (main method) decide karta hai kaunsa payment method use karna hai.
Agar runtime me strategy change karni ho, to processor.setStrategy(new PayPalPayment()) call karke behavior change ho jata hai.
Ab se processor.pay(amount) nayi strategy ke according execute hota hai.
Isse client ko har payment type ke liye alag logic likhne ki zarurat nahi.

5️⃣ Benefits / Problems Solved
Open/Closed Principle: Naye payment methods add karne ke liye existing code change karne ki zarurat nahi.
Runtime flexibility: Strategy switch easily possible hai.
Cleaner, modular code: Payment logic alag classes me distribute ho gaya.
Maintenance easy: Bugs aur enhancements easily manage hote hain.
Reusability: Har concrete strategy independent hai, kisi aur context me bhi reuse ho sakta hai.

*/
