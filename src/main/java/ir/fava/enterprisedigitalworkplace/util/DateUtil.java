package ir.fava.enterprisedigitalworkplace.util;

import com.ibm.icu.text.NumberFormat;
import com.ibm.icu.text.SimpleDateFormat;
import com.ibm.icu.util.ULocale;

import java.sql.Timestamp;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class DateUtil {

    public static String formatDate(String format, Date date) {

        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        dateFormat.setNumberFormat(NumberFormat.getInstance());
        return dateFormat.format(date);
    }

    public static String getPersianDateString(String format, Date date) {

        ULocale locale = new ULocale("fa_IR@calendar=persian");
        SimpleDateFormat dateFormat = new SimpleDateFormat(format, locale);
        dateFormat.setNumberFormat(NumberFormat.getInstance());
        return dateFormat.format(date);
    }

    public static String getPersianDateString(String format, LocalDateTime date) {
        Date out = Date.from(date.atZone(ZoneId.systemDefault()).toInstant());
        ULocale locale = new ULocale("fa_IR@calendar=persian");
        SimpleDateFormat dateFormat = new SimpleDateFormat(format, locale);
        dateFormat.setNumberFormat(NumberFormat.getInstance());
        return dateFormat.format(out);
    }

    public static String getPersianDateString(Date date) {

        return getPersianDateString("yyyy/MM/dd", date);
    }

    public static String getPersianDateTimeString(Date date) {

        return getPersianDateString("yyyy/MM/dd HH:mm", date);
    }

    public static Date parsePersian(String format, String date) throws ParseException {

        ULocale locale = new ULocale("fa_IR@calendar=persian");
        SimpleDateFormat dateFormat = new SimpleDateFormat(format, locale);
        dateFormat.setNumberFormat(NumberFormat.getInstance());
        return dateFormat.parse(date);
    }

    public static Date parse(String format, String date) throws ParseException {

        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        dateFormat.setNumberFormat(NumberFormat.getInstance());
        return dateFormat.parse(date);
    }

    public static LocalDateTime parseToLocalDateTime(String format, String date) throws ParseException {
//        ULocale locale = new ULocale("fa_IR@calendar=persian");
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        dateFormat.setNumberFormat(NumberFormat.getInstance());
        Date temp = dateFormat.parse(date);
        return LocalDateTime.ofInstant(temp.toInstant(), ZoneId.systemDefault());
    }

    public static LocalDateTime parsePersianToLocalDateTime(String format, String date) throws ParseException {
        return toLocalDateTime(parsePersian(format, date));
    }

    public static LocalDateTime toLocalDateTime(Date date) {
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    public static Date atStartOfPersianMonth(Date date) {

        ULocale locale = new ULocale("fa_IR@calendar=persian");
        com.ibm.icu.util.Calendar calendar = com.ibm.icu.util.Calendar.getInstance(locale);
        calendar.setTime(date);
        calendar.set(com.ibm.icu.util.Calendar.DAY_OF_MONTH, 1);
        calendar.set(com.ibm.icu.util.Calendar.HOUR_OF_DAY, 0);
        calendar.set(com.ibm.icu.util.Calendar.MINUTE, 0);
        calendar.set(com.ibm.icu.util.Calendar.SECOND, 0);
        calendar.set(com.ibm.icu.util.Calendar.MILLISECOND, 0);

        return calendar.getTime();
    }

    public static Date atEndOfPersianMonth(Date date) {

        ULocale locale = new ULocale("fa_IR@calendar=persian");
        com.ibm.icu.util.Calendar calendar = com.ibm.icu.util.Calendar.getInstance(locale);
        calendar.setTime(date);
        calendar.add(com.ibm.icu.util.Calendar.MONTH, 1);
        calendar.set(com.ibm.icu.util.Calendar.DAY_OF_MONTH, 1);
        calendar.set(com.ibm.icu.util.Calendar.HOUR_OF_DAY, 23);
        calendar.set(com.ibm.icu.util.Calendar.MINUTE, 59);
        calendar.set(com.ibm.icu.util.Calendar.SECOND, 0);
        calendar.set(com.ibm.icu.util.Calendar.MILLISECOND, 0);
        calendar.add(com.ibm.icu.util.Calendar.DAY_OF_MONTH, -1);

        return calendar.getTime();
    }

    public static Date atEndOfDay(Date date) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTime();
    }

    public static Date atStartOfDay(Date date) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public static Date atStartOfMonth(Date date) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public static Date atEndOfMonth(Date date) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.MONTH, 1);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        return calendar.getTime();
    }

    public static int getYearsDiff(Date first, Date last) {

        Calendar a = getCalendar(first);
        Calendar b = getCalendar(last);
        int diff = b.get(Calendar.YEAR) - a.get(Calendar.YEAR);
        if (a.get(Calendar.MONTH) > b.get(Calendar.MONTH) ||
                (a.get(Calendar.MONTH) == b.get(Calendar.MONTH) && a.get(Calendar.DATE) > b.get(Calendar.DATE))) {
            diff--;
        }
        return diff;
    }

    public static int getDaysDiff(Date first, Date last) {

        long diffInMillies = Math.abs(last.getTime() - first.getTime());
        return (int) TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
    }

    public static int getMinuteDiff(Date first, Date last) {

        long diffInMillies = Math.abs(last.getTime() - first.getTime());
        return (int) TimeUnit.MINUTES.convert(diffInMillies, TimeUnit.MILLISECONDS);
    }

    public static Calendar getCalendar(Date date) {

        Calendar cal = Calendar.getInstance(Locale.US);
        cal.setTime(date);
        return cal;
    }

    public static Date convertToDateViaInstant(LocalDateTime dateToConvert) {
        return Date.from(dateToConvert.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static void main(String[] args) {

        System.out.println(getPersianDateString("YYYY/MM/dd", new Date()));

        System.out.println(new Date().getTime());
        System.out.println(new Timestamp(new Date().getTime()));
    }

    public static Date toDate(LocalDateTime registerDate) {
        return Date.from(registerDate.atZone(ZoneId.systemDefault()).toInstant());
    }

}
