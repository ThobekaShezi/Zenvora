```java
package com.zenvora.exception;

public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(String reference) {
        super("Booking not found with reference: " + reference);
    }
}
```
