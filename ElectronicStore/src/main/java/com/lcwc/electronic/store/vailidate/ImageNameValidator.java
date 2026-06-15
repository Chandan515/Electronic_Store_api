package com.lcwc.electronic.store.vailidate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;



public class ImageNameValidator implements ConstraintValidator<ImageNameValid,String> {

    private Logger logger = LoggerFactory.getLogger(ImageNameValidator.class);
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        logger.info("Message from inValid: {}");
        //logic
        if (value == null || value.trim().isEmpty()){
            return false;

        }else {
            return true;
        }


    }
}
