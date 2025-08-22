package com.fasttrack.utils;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

public class DateUtils {
    // To make it more secured
    private DateUtils()
    {

    }


    public static Date MIN;

    public static Date MAX;

    static {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            MIN = sdf.parse("1970-01-01");
            MAX = sdf.parse("2100-12-31");
        } catch (ParseException e) {
            MIN = new Date(Long.MIN_VALUE);
            MAX = new Date(Long.MAX_VALUE);
        }
    }

    /**
     * Substitution from date1 to date2 to Date
     *
     * @param date1 Date you want to sub from
     * @param date2 Date you want to sub
     * @see Date
     * @return the date
     */
    @Nullable
    public static Date substitutionDate(Date date1,Date date2)
    {
        if(date1==null||date2==null)
            return null;
        return new Date(
                TimeUnit.DAYS.convert(date1.getTime()-date2.getTime(), TimeUnit.MILLISECONDS)
        );
    }
    /**
     * Substitution from date1 to date2 to Period
     *
     * @param date1 Date you want to sub from
     * @param date2 Date you want to sub
     * @see Duration
     * @return the date
     */
    @Nullable
    public static Duration substitutionDuration(Date date1, Date date2)
    {
        if(date1==null||date2==null)
            return null;
        return Duration.ofMillis(date1.getTime()-date2.getTime());
    }

    public static String substitutionDurationString(Date date1, Date date2)
    {
        Duration out = substitutionDuration(date1,date2);
        if(out==null)
            return null;
        return out.toString();
    }

    public static Long substitutionDurationInteger(Date date1, Date date2)
    {
        Duration out = substitutionDuration(date1,date2);
        if(out==null)
            return null;
        return out.toDays();
    }

    public static String getCurrentYear() {
        return String.valueOf(java.time.Year.now().getValue());
    }

    public static Date hoursFromNow(Integer hours)
    {
        if (hours == null) {
            return new Date();
        }
        long currentTimeInMillis = System.currentTimeMillis();
        long hoursInMillis = TimeUnit.HOURS.toMillis(hours);
        return new Date(currentTimeInMillis + hoursInMillis);
    }

    public static boolean isSameDay(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTime(date1);
        cal2.setTime(date2);
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)
                && cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH)
                && cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH);
    }

    public static Calendar convertTo(Date date){
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal;
    }

    public static boolean isSameDay(Calendar cal1, Calendar cal2) {
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)
                && cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH)
                && cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH);
    }

    public static int getDayOfWeek(Date date)
    {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.DAY_OF_WEEK);
    }

    public static int getHour(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.HOUR_OF_DAY); // return the hour value in 24-hour format
    }

    public static int getMinute(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.MINUTE); // return the minute value
    }

    public static LocalTime getLocalTime(Date date){
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return LocalTime.of(cal.get(Calendar.HOUR_OF_DAY),cal.get(Calendar.MINUTE));
    }

    public static LocalTime getMaxLocalTime(@Nonnull LocalTime time1, LocalTime time2){
        return time1.isAfter(time2)?time1:time2;
    }

    public static LocalTime getMinLocalTime(@Nonnull LocalTime time1, LocalTime time2){
        return time1.isBefore(time2)?time1:time2;
    }

    public static Double getHoursFromDuration(Duration duration)
    {
        if(duration==null) return 0d;
        return Double.valueOf(duration.toMinutes())/60d;
    }

    public static Date getMaxDate(Date date1,Date date2){
        if(date1==null||date2==null) return date1!=null?date1:date2;
        return date1.after(date2)?date1:date2;
    }

    /**
     * Gets month name from month number.
     *
     * @param monthNumber the month number should be between 1 and 12
     * @param formatter   the formatter to change the given month name from java system
     * @return Month name if exists otherwise null
     */
    public static String getMonthName(Integer monthNumber, Function<String,String> formatter)
    {
        if(monthNumber<1||monthNumber>12)
            return null;
        Month month = Month.of(monthNumber);
        return formatter.apply(month.name());
    }

    /**
     * Gets month name from month number.
     *
     * @param monthNumber the month number should be between 1 and 12
     * @return Month name as title case if exists otherwise null
     */
    public static String getMonthName(Integer monthNumber)
    {
        return getMonthName(monthNumber,StringUtils::toTitleCase);
    }

    public static Integer getThisYear()
    {
        return Year.now().getValue();
    }

    public static Integer getThisMonth(){
        return LocalDate.now().getMonthValue();
    }


    public static String getNowString(){
        return getNowString("yyyy-MM-dd HH-mm-ss");
    }

    public static String getNowString(String format){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return now.format(formatter);
    }

    public static String formatStandardDateFormat(Date date){
        if(date==null) return null;
        SimpleDateFormat sdf = new SimpleDateFormat("d-M-yyyy h:mm:ss a");
        return sdf.format(date);
    }

    public static boolean isWithinOneHour(Date dateToCheck) {
        if (dateToCheck == null) return false;

        long oneHourMillis = 60 * 60 * 1000;
        long now = System.currentTimeMillis();

        return (now - dateToCheck.getTime()) <= oneHourMillis;
    }
}
