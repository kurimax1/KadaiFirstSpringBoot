package com.techacademy;

import java.util.Calendar;

import org.springframework.web.bind.annotation.*;

@RestController
public class KadaiFirstController {

    // 仕様1：指定日の曜日を算定する
    @GetMapping("/dayofweek/{date}")
    public String dispDayOfWeek(@PathVariable String date) {
        try {
            int year = Integer.parseInt(date.substring(0, 4));
            int month = Integer.parseInt(date.substring(4, 6)) - 1; // Calendarは0始まり
            int day = Integer.parseInt(date.substring(6, 8));

            Calendar cal = Calendar.getInstance();
            cal.set(year, month, day);

            int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
            String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
            return days[dayOfWeek - 1];
        } catch (Exception e) {
            return "Invalid date format. Use yyyymmdd.";
        }
    }

    // 仕様2：四則演算を行なう
    @GetMapping("/plus/{a}/{b}")
    public int calcPlus(@PathVariable int a, @PathVariable int b) {
        return a + b;
    }

    @GetMapping("/minus/{a}/{b}")
    public int calcMinus(@PathVariable int a, @PathVariable int b) {
        return a - b;
    }

    @GetMapping("/times/{a}/{b}")
    public int calcTimes(@PathVariable int a, @PathVariable int b) {
        return a * b;
    }

    @GetMapping("/divide/{a}/{b}")
    public String calcDivide(@PathVariable int a, @PathVariable int b) {
        if (b == 0) return "Cannot divide by zero.";
        return String.valueOf(a / b);
    }
}
