package com.test;

import javax.xml.crypto.Data;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.Date;

/**
 * @author jxy
 * @date 2021/8/2
 * @Description
 */
public class LocalDateTest {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        int dayOfMonth = now.getDayOfMonth();
        int value = now.getDayOfWeek().getValue();
        int dayOfYear = now.getDayOfYear();
        Month month = now.getMonth();
        int monthValue = now.getMonthValue();
        int year = now.getYear();
        System.out.println(dayOfMonth);
        System.out.println(value);
        System.out.println(dayOfYear);
        System.out.println(month);
        System.out.println(monthValue);
        System.out.println(year);

        System.out.println("=================================");

        LocalDate with = now.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate localDate = now.withDayOfMonth(2);
        LocalDate localDate1 = now.withDayOfYear(2);
        LocalDate with1 = now.with(TemporalAdjusters.lastDayOfMonth());
        LocalDate localDate2 = now.plusDays(1);
        LocalDate parse = LocalDate.parse("2021-08-02");
        System.out.println(with);
        System.out.println(localDate);
        System.out.println(localDate1);
        System.out.println(with1);
        System.out.println(localDate2);
        System.out.println(parse);

        System.out.println("======================");

        LocalDate now1 = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日");
        String format = now1.format(formatter);
        System.out.println(format);

        System.out.println("========================");

        LocalDate localDate3 = now.minusDays(1);
        LocalDate localDate4 = now.minusMonths(1);
        LocalDate localDate5 = now.minusWeeks(1);
        LocalDate of = LocalDate.of(2021, 8, 2);
        LocalDate localDate6 = LocalDate.ofYearDay(2021, 1);
        System.out.println(localDate3);
        System.out.println(localDate4);
        System.out.println(localDate5);
        System.out.println(of);
        System.out.println(localDate6);

        System.out.println("=======================");

        LocalDate nowLocalDate = LocalDate.now();
        Date date = Date.from(nowLocalDate.atStartOfDay(ZoneOffset.ofHours(12)).toInstant());
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format1 = dateFormat.format(date);
        System.out.println(format1);

        LocalDateTime localDateTime = LocalDateTime.now();
        Date date1 = Date.from(localDateTime.atZone(ZoneOffset.ofHours(12)).toInstant());
        String format2 = dateFormat.format(date1);
        System.out.println(date1);
        System.out.println(format2);

        Date date2 = new Date();
        LocalDate localDate7 = date2.toInstant().atZone(ZoneOffset.ofHours(8)).toLocalDate();
        LocalDateTime localDateTime1 = date2.toInstant().atZone(ZoneOffset.ofHours(8)).toLocalDateTime();

        long l = now.atStartOfDay(ZoneOffset.ofHours(8)).toInstant().toEpochMilli();

        Timestamp timestamp = new Timestamp(1435845268096L);
        Date date3 = new Date(1435845268096L);
        String format3 = dateFormat.format(date3);
        System.out.println(format3);
        long time = date3.getTime();

        Date date4 = new Date(timestamp.getTime());

    }
}
