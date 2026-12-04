package com.pluralsight;

import java.time.LocalDate;

public class AgeVerification {

    public static boolean isLegalAge(LocalDate birthDate){
        LocalDate minBirthDate = LocalDate.now().minusYears(21);
        if(!birthDate.isAfter(minBirthDate)){
            return true;
        } else {
            return false;
        }
    }
}
