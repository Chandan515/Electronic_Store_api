package com.lcwc.electronic.store.vailidate;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ImageNameValidator.class)
public @interface ImageNameValid {

    //error message
    String message() default "Invalid Image ";
//represent group of constrains
    Class<?>[] groups() default {};
//additional informetion about annotesion
    Class<? extends Payload>[] payload() default {};

}
