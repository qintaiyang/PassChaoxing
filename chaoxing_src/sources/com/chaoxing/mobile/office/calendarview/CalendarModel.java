package com.chaoxing.mobile.office.calendarview;

import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import p888qk.C39298f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class CalendarModel implements Serializable {
    private int day;
    private String gregorianFestival;
    private boolean isCurMonth;
    private boolean isLeapMonth;
    private boolean isLeapYear;
    private boolean isPress;
    private boolean isSelect;
    private boolean isToady;
    private boolean isWeekend;
    private String lunar;
    private int month;
    private SchemeModel schemeModel = null;
    private String solarTerm;
    private String traditionFestival;
    private int week;
    private int year;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SchemeModel implements Serializable {
        private boolean isSignSymbol;
        private boolean isSignText;
        private String key;
        private int result;
        private int signSymbolColor;
        private String signText;

        public void setSignText(boolean signText) {
            this.isSignText = signText;
        }

        public String getKey() {
            return this.key;
        }

        public int getResult() {
            return this.result;
        }

        public int getSignSymbolColor() {
            return this.signSymbolColor;
        }

        public String getSignText() {
            return this.signText;
        }

        public boolean isSignSymbol() {
            return this.isSignSymbol;
        }

        public boolean isSignText() {
            return this.isSignText;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public void setResult(int result) {
            this.result = result;
        }

        public void setSignSymbol(boolean signSymbol) {
            this.isSignSymbol = signSymbol;
        }

        public void setSignSymbolColor(int signSymbolColor) {
            this.signSymbolColor = signSymbolColor;
        }

        public void setSignText(String signText) {
            this.signText = signText;
        }
    }

    public boolean equals(Object o11) {
        if (o11 instanceof CalendarModel) {
            CalendarModel calendarModel = (CalendarModel) o11;
            if (calendarModel.getYear() == this.year && calendarModel.getMonth() == this.month && calendarModel.getDay() == this.day) {
                return true;
            }
        }
        return super.equals(o11);
    }

    public int getDay() {
        return this.day;
    }

    public String getGregorianFestival() {
        return this.gregorianFestival;
    }

    public String getKey() {
        Object objValueOf;
        Object objValueOf2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.year);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        int i11 = this.month;
        if (i11 < 10) {
            objValueOf = "0" + this.month;
        } else {
            objValueOf = Integer.valueOf(i11);
        }
        sb2.append(objValueOf);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        int i12 = this.day;
        if (i12 < 10) {
            objValueOf2 = "0" + this.day;
        } else {
            objValueOf2 = Integer.valueOf(i12);
        }
        sb2.append(objValueOf2);
        return sb2.toString();
    }

    public String getLunar() {
        return this.lunar;
    }

    public int getMonth() {
        return this.month;
    }

    public SchemeModel getSchemeModel() {
        return this.schemeModel;
    }

    public String getSolarTerm() {
        return this.solarTerm;
    }

    public String getTraditionFestival() {
        return this.traditionFestival;
    }

    public int getWeek() {
        return this.week;
    }

    public int getYear() {
        return this.year;
    }

    public boolean isBefore() throws NumberFormatException {
        String strValueOf = String.valueOf(this.month);
        if (strValueOf.length() == 1) {
            strValueOf = "0" + strValueOf;
        }
        String strValueOf2 = String.valueOf(this.day);
        if (strValueOf2.length() == 1) {
            strValueOf2 = "0" + strValueOf2;
        }
        int i11 = Integer.parseInt(String.valueOf(this.year) + strValueOf + strValueOf2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C39298f.m159929S());
        sb2.append(C39298f.m159912B());
        sb2.append(C39298f.m159964p());
        return i11 <= Integer.parseInt(sb2.toString());
    }

    public boolean isCurMonth() {
        return this.isCurMonth;
    }

    public boolean isEqual(int years, int months, int days) {
        if (years != this.year || months != this.month || days != this.day) {
            return false;
        }
        this.isSelect = true;
        return true;
    }

    public boolean isLeapMonth() {
        return this.isLeapMonth;
    }

    public boolean isLeapYear() {
        return this.isLeapYear;
    }

    public boolean isPress() {
        return this.isPress;
    }

    public boolean isSchemes() {
        SchemeModel schemeModel = this.schemeModel;
        if (schemeModel != null) {
            return schemeModel.isSignSymbol() || this.schemeModel.isSignText();
        }
        return false;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public boolean isToady() {
        return this.isToady;
    }

    public boolean isWeekend() {
        return this.isWeekend;
    }

    public void setCurMonth(boolean curMonth) {
        this.isCurMonth = curMonth;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public void setGregorianFestival(String gregorianFestival) {
        this.gregorianFestival = gregorianFestival;
    }

    public void setLeapMonth(boolean leapMonth) {
        this.isLeapMonth = leapMonth;
    }

    public void setLeapYear(boolean leapYear) {
        this.isLeapYear = leapYear;
    }

    public void setLunar(String lunar) {
        this.lunar = lunar;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public void setPress(boolean press) {
        this.isPress = press;
    }

    public void setSchemeModel(SchemeModel schemeModel) {
        this.schemeModel = schemeModel;
    }

    public void setSelect(boolean select) {
        this.isSelect = select;
    }

    public void setSolarTerm(String solarTerm) {
        this.solarTerm = solarTerm;
    }

    public void setToady(boolean toady) {
        this.isToady = toady;
    }

    public void setTraditionFestival(String traditionFestival) {
        this.traditionFestival = traditionFestival;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    public void setWeekend(boolean weekend) {
        this.isWeekend = weekend;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String toString() {
        Object objValueOf;
        Object objValueOf2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.year);
        sb2.append("");
        int i11 = this.month;
        if (i11 < 10) {
            objValueOf = "0" + this.month;
        } else {
            objValueOf = Integer.valueOf(i11);
        }
        sb2.append(objValueOf);
        sb2.append("");
        int i12 = this.day;
        if (i12 < 10) {
            objValueOf2 = "0" + this.day;
        } else {
            objValueOf2 = Integer.valueOf(i12);
        }
        sb2.append(objValueOf2);
        return sb2.toString();
    }

    public boolean isFuture() {
        return C39298f.m159933W(this);
    }
}
