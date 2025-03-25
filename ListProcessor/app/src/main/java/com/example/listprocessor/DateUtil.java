package com.example.listprocessor;
import java.util.*;

public class DateUtil
{
    public static int get_current_year()
    {
        // This method uses Java's built-in Calendar class to determine the current year.

        Calendar cal = Calendar.getInstance(TimeZone.getDefault());

        return cal.get(Calendar.YEAR);

    } // get_current_year

} // end DateUtil
