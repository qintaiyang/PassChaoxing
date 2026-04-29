package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.C3522l6;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.TimeZone;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3746t {
    /* renamed from: b */
    public static LocalDateTime m7930b(char c10, char c11, char c12, char c13, char c14, char c15, char c16, char c17, char c18, char c19, char c20, char c21, char c22, char c23, char c24, char c25, char c26, char c27, char c28, char c29, char c30, char c31, char c32) {
        if (c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i9 = ((c10 - '0') * 1000) + ((c11 - '0') * 100) + ((c12 - '0') * 10) + (c13 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i10 = ((c14 - '0') * 10) + (c15 - '0');
                if (c16 >= '0' && c16 <= '9' && c17 >= '0' && c17 <= '9') {
                    int i11 = ((c16 - '0') * 10) + (c17 - '0');
                    if (c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9') {
                        int i12 = ((c18 - '0') * 10) + (c19 - '0');
                        if (c20 >= '0' && c20 <= '9' && c21 >= '0' && c21 <= '9') {
                            int i13 = ((c20 - '0') * 10) + (c21 - '0');
                            if (c22 >= '0' && c22 <= '9' && c23 >= '0' && c23 <= '9') {
                                int i14 = ((c22 - '0') * 10) + (c23 - '0');
                                if (c24 >= '0' && c24 <= '9' && c25 >= '0' && c25 <= '9' && c26 >= '0' && c26 <= '9' && c27 >= '0' && c27 <= '9' && c28 >= '0' && c28 <= '9' && c29 >= '0' && c29 <= '9' && c30 >= '0' && c30 <= '9' && c31 >= '0' && c31 <= '9' && c32 >= '0' && c32 <= '9') {
                                    return LocalDateTime.of(i9, i10, i11, i12, i13, i14, ((c24 - '0') * 100000000) + ((c25 - '0') * 10000000) + ((c26 - '0') * 1000000) + ((c27 - '0') * 100000) + ((c28 - '0') * 10000) + ((c29 - '0') * 1000) + ((c30 - '0') * 100) + ((c31 - '0') * 10) + (c32 - '0'));
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date m7932d(String str) throws NumberFormatException {
        int length;
        long epochSecond;
        if (str == null || (length = str.length()) == 0 || "null".equals(str)) {
            return null;
        }
        if (length > 2) {
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(length - 1);
            if (cCharAt == '\"' && cCharAt2 == '\"') {
                JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
                try {
                    Date date = (Date) C3522l6.f6639o.mo6470e(jSONReaderM6709A1, null, null, 0L);
                    if (jSONReaderM6709A1 != null) {
                        jSONReaderM6709A1.close();
                    }
                    return date;
                } finally {
                }
            }
        }
        if (length == 19) {
            epochSecond = m7951w(str, 0, C3755z.f7254f);
        } else if (length > 19) {
            epochSecond = m7950v(str, 0, length, C3755z.f7254f).toInstant().toEpochMilli();
        } else if (C3755z.m7983k(str)) {
            long j9 = Long.parseLong(str);
            if (length != 8 || j9 < 19700101 || j9 > 21000101) {
                epochSecond = j9;
            } else {
                int i9 = (int) j9;
                int i10 = i9 / 10000;
                int i11 = (i9 % 10000) / 100;
                int i12 = i9 % 100;
                if (i11 >= 1 && i11 <= 12) {
                    if (i12 <= (i11 != 2 ? (i11 == 4 || i11 == 6 || i11 == 9 || i11 == 11) ? 30 : 31 : ((i10 & 3) != 0 || (i10 % 100 == 0 && i10 % 400 != 0)) ? 28 : 29)) {
                        epochSecond = ZonedDateTime.ofLocal(LocalDateTime.of(i10, i11, i12, 0, 0, 0), C3755z.f7254f, null).toEpochSecond() * 1000;
                    }
                }
            }
        } else {
            ZoneId zoneId = str.charAt(length + (-1)) == 'Z' ? ZoneOffset.UTC : C3755z.f7254f;
            LocalDateTime localDateTimeM7940l = m7940l(str, 0, length);
            if (localDateTimeM7940l == null && "0000-00-00".equals(str)) {
                localDateTimeM7940l = LocalDateTime.of(1970, 1, 1, 0, 0, 0);
            }
            long epochSecond2 = ZonedDateTime.ofLocal(localDateTimeM7940l, zoneId, null).toEpochSecond();
            epochSecond = (epochSecond2 >= 0 || localDateTimeM7940l.getNano() <= 0) ? (r13 / 1000000) + (epochSecond2 * 1000) : (((epochSecond2 + 1) * 1000) + (r13 / 1000000)) - 1000;
        }
        return new Date(epochSecond);
    }

    /* renamed from: f */
    public static LocalDate m7934f(String str, int i9, int i10) {
        if (str == null || i10 == 0) {
            return null;
        }
        int i11 = i9 + i10;
        if (i11 > str.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        switch (i10) {
            case 8:
                return m7937i(str, i9);
            case 9:
                return m7938j(str, i9);
            case 10:
                return m7935g(str, i9);
            case 11:
                return m7936h(str, i9);
            default:
                String strSubstring2 = str.substring(i9, i11);
                if ("null".equals(strSubstring2)) {
                    return null;
                }
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
        }
    }

    /* renamed from: l */
    public static LocalDateTime m7940l(String str, int i9, int i10) {
        if (str == null || i10 == 0) {
            return null;
        }
        switch (i10) {
            case 4:
                if (str.regionMatches(0, "null", i9, i10)) {
                    return null;
                }
                String strSubstring = str.substring(i9, i10);
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
            case 5:
            case 6:
            case 7:
            case 13:
            case 15:
            default:
                return m7947s(str, i9, i10);
            case 8:
                LocalDate localDateM7937i = m7937i(str, i9);
                if (localDateM7937i == null) {
                    return null;
                }
                return LocalDateTime.of(localDateM7937i, LocalTime.MIN);
            case 9:
                LocalDate localDateM7938j = m7938j(str, i9);
                if (localDateM7938j == null) {
                    return null;
                }
                return LocalDateTime.of(localDateM7938j, LocalTime.MIN);
            case 10:
                LocalDate localDateM7935g = m7935g(str, i9);
                if (localDateM7935g == null) {
                    return null;
                }
                return LocalDateTime.of(localDateM7935g, LocalTime.MIN);
            case 11:
                return LocalDateTime.of(m7936h(str, i9), LocalTime.MIN);
            case 12:
                return m7941m(str, i9);
            case 14:
                return m7942n(str, i9);
            case 16:
                return m7943o(str, i9);
            case 17:
                return m7944p(str, i9);
            case 18:
                return m7945q(str, i9);
            case 19:
                return m7946r(str, i9);
        }
    }

    /* renamed from: u */
    public static ZonedDateTime m7949u(String str, int i9, int i10) {
        return m7950v(str, i9, i10, null);
    }

    /* renamed from: a */
    public static ZoneId m7929a(String str, ZoneId zoneId) {
        int iIndexOf;
        if (str == null) {
            return zoneId != null ? zoneId : C3755z.f7254f;
        }
        if ("000".equals(str)) {
            return ZoneOffset.UTC;
        }
        int iIndexOf2 = str.indexOf(91);
        return (iIndexOf2 <= 0 || (iIndexOf = str.indexOf(93, iIndexOf2)) <= 0) ? ZoneId.of(str) : ZoneId.of(str.substring(iIndexOf2 + 1, iIndexOf));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m7931c(ZoneId zoneId, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        if (zoneId == null) {
            zoneId = C3755z.f7254f;
        }
        if (zoneId != C3755z.f7256h && zoneId.getRules() != C3755z.f7257i) {
            if (zoneId == ZoneOffset.UTC || "UTC".equals(zoneId.getId())) {
                return (m7954z(i9, i10, i11, i12, i13, i14) * 1000) + (i15 / 1000000);
            }
            long epochSecond = ZonedDateTime.ofLocal(LocalDateTime.of(LocalDate.of(i9, i10, i11), LocalTime.of(i12, i13, i14, i15)), zoneId, null).toEpochSecond();
            return (epochSecond >= 0 || i15 <= 0) ? (epochSecond * 1000) + (i15 / 1000000) : (((epochSecond + 1) * 1000) + (i15 / 1000000)) - 1000;
        }
        long jM7954z = m7954z(i9, i10, i11, i12, i13, i14);
        int i16 = C3755z.f7253e;
        if (jM7954z < 684900000) {
            if (jM7954z < 671598000) {
                if (jM7954z < 653450400) {
                    if (jM7954z < 640148400) {
                        if (jM7954z < 622000800) {
                            if (jM7954z < 608698800) {
                                if (jM7954z < 589946400) {
                                    if (jM7954z < 577249200) {
                                        if (jM7954z < 558496800) {
                                            if (jM7954z < 545194800) {
                                                if (jM7954z < 527047200) {
                                                    if (jM7954z < 515559600) {
                                                        if (jM7954z < -649987200) {
                                                            if (jM7954z < -652316400) {
                                                                if (jM7954z < -670636800) {
                                                                    if (jM7954z < -683852400) {
                                                                        if (jM7954z < -699580800) {
                                                                            if (jM7954z < -716857200) {
                                                                                if (jM7954z < -733795200) {
                                                                                    if (jM7954z < -745801200) {
                                                                                        if (jM7954z < -767836800) {
                                                                                            if (jM7954z < -881017200) {
                                                                                                if (jM7954z < -888796800) {
                                                                                                    if (jM7954z < -908838000) {
                                                                                                        if (jM7954z < -922060800) {
                                                                                                            if (jM7954z < -933634800) {
                                                                                                                if (jM7954z < -1585872000) {
                                                                                                                    if (jM7954z >= -1600642800) {
                                                                                                                        i16 = 32400;
                                                                                                                    } else if (jM7954z < -2177452800L) {
                                                                                                                        i16 = 29143;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return ((jM7954z - i16) * 1000) + (i15 / 1000000);
    }

    /* renamed from: e */
    public static LocalDate m7933e(String str) {
        if (str == null) {
            return null;
        }
        return m7934f(str, 0, str.length());
    }

    /* renamed from: g */
    public static LocalDate m7935g(String str, int i9) {
        char c10;
        int i10 = i9 + 10;
        if (i10 > str.length()) {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9), 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        if ((cCharAt5 == '-' && cCharAt8 == '-') || (cCharAt5 == '/' && cCharAt8 == '/')) {
            cCharAt5 = cCharAt7;
            cCharAt8 = cCharAt9;
            cCharAt9 = cCharAt10;
            c10 = '0';
        } else if ((cCharAt3 == '.' && cCharAt6 == '.') || (cCharAt3 == '-' && cCharAt6 == '-')) {
            cCharAt6 = cCharAt4;
            cCharAt3 = cCharAt9;
            cCharAt4 = cCharAt10;
            c10 = '0';
            cCharAt9 = cCharAt2;
            cCharAt2 = cCharAt8;
            cCharAt8 = cCharAt;
            cCharAt = cCharAt7;
        } else if ((cCharAt5 == 24180 && cCharAt7 == 26376 && cCharAt10 == 26085) || (cCharAt5 == 45380 && cCharAt7 == 50900 && cCharAt10 == 51068)) {
            cCharAt5 = cCharAt6;
            c10 = '0';
            cCharAt6 = '0';
        } else {
            if ((cCharAt5 != 24180 || cCharAt8 != 26376 || cCharAt10 != 26085) && (cCharAt5 != 45380 || cCharAt8 != 50900 || cCharAt10 != 51068)) {
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input", str.substring(i9, i10), 0);
            }
            cCharAt5 = cCharAt7;
            c10 = '0';
            cCharAt8 = '0';
        }
        if (cCharAt < c10 || cCharAt > '9' || cCharAt2 < c10 || cCharAt2 > '9' || cCharAt3 < c10 || cCharAt3 > '9' || cCharAt4 < c10 || cCharAt4 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i10), 0);
        }
        int i11 = ((cCharAt - c10) * 1000) + ((cCharAt2 - c10) * 100) + ((cCharAt3 - c10) * 10) + (cCharAt4 - c10);
        if (cCharAt6 < c10 || cCharAt6 > '9' || cCharAt5 < c10 || cCharAt5 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i10), 0);
        }
        int i12 = ((cCharAt6 - c10) * 10) + (cCharAt5 - c10);
        if (cCharAt8 < c10 || cCharAt8 > '9' || cCharAt9 < c10 || cCharAt9 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i10), 0);
        }
        int i13 = ((cCharAt8 - c10) * 10) + (cCharAt9 - c10);
        if (i11 == 0 && i12 == 0 && i13 == 0) {
            return null;
        }
        return LocalDate.of(i11, i12, i13);
    }

    /* renamed from: h */
    public static LocalDate m7936h(String str, int i9) {
        int i10 = i9 + 11;
        if (i10 > str.length()) {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9), 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        char cCharAt11 = str.charAt(i9 + 10);
        if ((cCharAt5 != 24180 || cCharAt8 != 26376 || cCharAt11 != 26085) && (cCharAt5 != 45380 || cCharAt8 != 50900 || cCharAt11 != 51068)) {
            String strSubstring = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            String strSubstring2 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        int i11 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            String strSubstring3 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i12 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
            String strSubstring4 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        int i13 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
        if (i11 == 0 && i12 == 0 && i13 == 0) {
            return null;
        }
        return LocalDate.of(i11, i12, i13);
    }

    /* renamed from: i */
    public static LocalDate m7937i(String str, int i9) {
        int i10 = i9 + 8;
        if (i10 > str.length()) {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9), 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        if (cCharAt5 == '-' && cCharAt7 == '-') {
            cCharAt5 = '0';
            cCharAt7 = '0';
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            String strSubstring = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        int i11 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9') {
            String strSubstring2 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        int i12 = ((cCharAt5 - '0') * 10) + (cCharAt6 - '0');
        if (cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
            String strSubstring3 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i13 = ((cCharAt7 - '0') * 10) + (cCharAt8 - '0');
        if (i11 == 0 && i12 == 0 && i13 == 0) {
            return null;
        }
        return LocalDate.of(i11, i12, i13);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDate m7938j(String str, int i9) {
        int i10 = i9 + 9;
        if (i10 > str.length()) {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9), 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        if (cCharAt5 == '-' && cCharAt8 == '-') {
            cCharAt8 = '0';
        } else if (cCharAt5 != '-' || cCharAt7 != '-') {
            if (cCharAt5 != '/' || cCharAt8 != '/') {
                if (cCharAt5 == '/' && cCharAt7 == '/') {
                    cCharAt7 = cCharAt6;
                } else if (cCharAt2 != '.' || cCharAt5 != '.') {
                    if (cCharAt3 != '.' || cCharAt5 != '.') {
                        if (cCharAt2 == '-' && cCharAt5 == '-') {
                            cCharAt2 = cCharAt7;
                            cCharAt7 = cCharAt4;
                            cCharAt4 = cCharAt9;
                            cCharAt9 = cCharAt;
                            cCharAt = cCharAt6;
                            cCharAt6 = cCharAt3;
                            cCharAt3 = cCharAt8;
                        } else if (cCharAt3 != '-' || cCharAt5 != '-') {
                            if ((cCharAt5 != 24180 || cCharAt7 != 26376 || cCharAt9 != 26085) && (cCharAt5 != 45380 || cCharAt7 != 50900 || cCharAt9 != 51068)) {
                                String strSubstring = str.substring(i9, i10);
                                C3736o.m7888a();
                                throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
                            }
                            cCharAt7 = cCharAt6;
                            cCharAt9 = cCharAt8;
                            cCharAt6 = '0';
                        }
                    }
                    cCharAt9 = cCharAt2;
                    cCharAt2 = cCharAt7;
                    cCharAt7 = cCharAt4;
                    cCharAt4 = cCharAt9;
                    cCharAt3 = cCharAt8;
                    cCharAt8 = cCharAt;
                    cCharAt = cCharAt6;
                }
                cCharAt6 = '0';
            }
            cCharAt8 = '0';
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            String strSubstring2 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        int i11 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            String strSubstring3 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i12 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if (cCharAt8 < '0' || cCharAt8 > '9' || cCharAt9 < '0' || cCharAt9 > '9') {
            String strSubstring4 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        int i13 = ((cCharAt8 - '0') * 10) + (cCharAt9 - '0');
        if (i11 == 0 && i12 == 0 && i13 == 0) {
            return null;
        }
        return LocalDate.of(i11, i12, i13);
    }

    /* renamed from: k */
    public static LocalDateTime m7939k(String str) {
        if (str == null) {
            return null;
        }
        return m7940l(str, 0, str.length());
    }

    /* renamed from: m */
    public static LocalDateTime m7941m(String str, int i9) {
        String str2 = str;
        int i10 = i9 + 12;
        if (i10 > str2.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str2.charAt(i9 + 1);
        char cCharAt3 = str2.charAt(i9 + 2);
        char cCharAt4 = str2.charAt(i9 + 3);
        char cCharAt5 = str2.charAt(i9 + 4);
        char cCharAt6 = str2.charAt(i9 + 5);
        char cCharAt7 = str2.charAt(i9 + 6);
        char cCharAt8 = str2.charAt(i9 + 7);
        char cCharAt9 = str2.charAt(i9 + 8);
        char cCharAt10 = str2.charAt(i9 + 9);
        char cCharAt11 = str2.charAt(i9 + 10);
        char cCharAt12 = str2.charAt(i9 + 11);
        if (cCharAt >= '0') {
            if (cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i11 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9') {
                    String strSubstring2 = str.substring(i9, i10);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
                }
                int i12 = ((cCharAt5 - '0') * 10) + (cCharAt6 - '0');
                if (cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
                    String strSubstring3 = str.substring(i9, i10);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
                }
                int i13 = ((cCharAt7 - '0') * 10) + (cCharAt8 - '0');
                if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
                    String strSubstring4 = str.substring(i9, i10);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
                }
                int i14 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
                if (cCharAt11 < '0' || cCharAt11 > '9' || cCharAt12 < '0' || cCharAt12 > '9') {
                    String strSubstring5 = str.substring(i9, i10);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring5, strSubstring5, 0);
                }
                int i15 = ((cCharAt11 - '0') * 10) + (cCharAt12 - '0');
                if (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0 && i15 == 0) {
                    return null;
                }
                return LocalDateTime.of(i11, i12, i13, i14, i15, 0);
            }
            str2 = str;
        }
        String strSubstring6 = str2.substring(i9, i10);
        C3736o.m7888a();
        throw C3734n.m7886a("illegal input " + strSubstring6, strSubstring6, 0);
    }

    /* renamed from: n */
    public static LocalDateTime m7942n(String str, int i9) {
        String str2;
        int i10;
        String str3;
        int i11 = i9 + 14;
        if (i11 > str.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        char cCharAt11 = str.charAt(i9 + 10);
        char cCharAt12 = str.charAt(i9 + 11);
        char cCharAt13 = str.charAt(i9 + 12);
        char cCharAt14 = str.charAt(i9 + 13);
        if (cCharAt < '0') {
            str2 = str;
            i10 = i9;
            str3 = "illegal input ";
        } else {
            if (cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i12 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9') {
                    String strSubstring2 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
                }
                int i13 = ((cCharAt5 - '0') * 10) + (cCharAt6 - '0');
                if (cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
                    String strSubstring3 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
                }
                int i14 = ((cCharAt7 - '0') * 10) + (cCharAt8 - '0');
                if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
                    String strSubstring4 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
                }
                int i15 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
                if (cCharAt11 < '0' || cCharAt11 > '9' || cCharAt12 < '0' || cCharAt12 > '9') {
                    String strSubstring5 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring5, strSubstring5, 0);
                }
                int i16 = ((cCharAt11 - '0') * 10) + (cCharAt12 - '0');
                if (cCharAt13 >= '0' && cCharAt13 <= '9' && cCharAt14 >= '0' && cCharAt14 <= '9') {
                    return LocalDateTime.of(i12, i13, i14, i15, i16, ((cCharAt13 - '0') * 10) + (cCharAt14 - '0'));
                }
                String strSubstring6 = str.substring(i9, i11);
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input " + strSubstring6, strSubstring6, 0);
            }
            str2 = str;
            i10 = i9;
            str3 = "illegal input ";
            i11 = i11;
        }
        String strSubstring7 = str2.substring(i10, i11);
        C3736o.m7888a();
        throw C3734n.m7886a(str3 + strSubstring7, strSubstring7, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0207  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime m7943o(String str, int i9) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        String str2;
        int i10;
        int i11 = i9 + 16;
        if (i11 > str.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        char cCharAt11 = str.charAt(i9 + 10);
        char cCharAt12 = str.charAt(i9 + 11);
        char cCharAt13 = str.charAt(i9 + 12);
        char cCharAt14 = str.charAt(i9 + 13);
        char cCharAt15 = str.charAt(i9 + 14);
        char cCharAt16 = str.charAt(i9 + 15);
        if (cCharAt5 == '-' && cCharAt8 == '-') {
            c10 = 'T';
            if ((cCharAt11 == 'T' || cCharAt11 == ' ') && cCharAt14 == ':') {
                cCharAt11 = cCharAt13;
                c15 = cCharAt15;
                c12 = cCharAt9;
                c11 = cCharAt12;
                cCharAt5 = cCharAt6;
                c13 = cCharAt7;
                cCharAt8 = cCharAt10;
                c17 = '0';
                c16 = '0';
                c14 = '0';
            }
            if (cCharAt >= c16) {
                str2 = str;
                i10 = i9;
            } else {
                if (cCharAt <= '9' && cCharAt2 >= c16 && cCharAt2 <= '9' && cCharAt3 >= c16 && cCharAt3 <= '9' && cCharAt4 >= c16 && cCharAt4 <= '9') {
                    int i12 = ((cCharAt - c16) * 1000) + ((cCharAt2 - c16) * 100) + ((cCharAt3 - c16) * 10) + (cCharAt4 - c16);
                    if (cCharAt5 < c16 || cCharAt5 > '9' || c13 < c16 || c13 > '9') {
                        String strSubstring2 = str.substring(i9, i11);
                        C3736o.m7888a();
                        throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
                    }
                    int i13 = ((cCharAt5 - c16) * 10) + (c13 - c16);
                    if (c12 < c16 || c12 > '9' || cCharAt8 < c16 || cCharAt8 > '9') {
                        String strSubstring3 = str.substring(i9, i11);
                        C3736o.m7888a();
                        throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
                    }
                    int i14 = ((c12 - c16) * 10) + (cCharAt8 - c16);
                    if (c11 < c16 || c11 > '9' || cCharAt11 < c16 || cCharAt11 > '9') {
                        String strSubstring4 = str.substring(i9, i11);
                        C3736o.m7888a();
                        throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
                    }
                    int i15 = ((c11 - c16) * 10) + (cCharAt11 - c16);
                    if (c15 < c16 || c15 > '9' || cCharAt16 < c16 || cCharAt16 > '9') {
                        String strSubstring5 = str.substring(i9, i11);
                        C3736o.m7888a();
                        throw C3734n.m7886a("illegal input " + strSubstring5, strSubstring5, 0);
                    }
                    int i16 = ((c15 - c16) * 10) + (cCharAt16 - c16);
                    if (c17 >= c16 && c17 <= '9' && c14 >= c16 && c14 <= '9') {
                        return LocalDateTime.of(i12, i13, i14, i15, i16, ((c17 - c16) * 10) + (c14 - c16));
                    }
                    String strSubstring6 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring6, strSubstring6, 0);
                }
                str2 = str;
                i10 = i9;
                i11 = i11;
            }
            String strSubstring7 = str2.substring(i10, i11);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring7, strSubstring7, 0);
        }
        c10 = 'T';
        if (cCharAt9 == c10 && cCharAt16 == 'Z') {
            cCharAt16 = cCharAt13;
            c17 = cCharAt14;
            c14 = cCharAt15;
            c15 = cCharAt12;
            c13 = cCharAt6;
            c12 = cCharAt7;
            c11 = cCharAt10;
            c16 = '0';
        } else {
            if (cCharAt5 != '-' || cCharAt8 != '-' || ((cCharAt11 != c10 && cCharAt11 != ' ') || cCharAt13 != ':' || cCharAt15 != ':')) {
                String strSubstring8 = str.substring(i9, i11);
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input " + strSubstring8, strSubstring8, 0);
            }
            c12 = cCharAt9;
            c14 = cCharAt16;
            cCharAt11 = cCharAt12;
            cCharAt5 = cCharAt6;
            cCharAt8 = cCharAt10;
            c17 = '0';
            c16 = '0';
            c15 = '0';
            c11 = '0';
            cCharAt16 = cCharAt14;
            c13 = cCharAt7;
        }
        if (cCharAt >= c16) {
        }
        String strSubstring72 = str2.substring(i10, i11);
        C3736o.m7888a();
        throw C3734n.m7886a("illegal input " + strSubstring72, strSubstring72, 0);
    }

    /* renamed from: p */
    public static LocalDateTime m7944p(String str, int i9) {
        char c10;
        char c11;
        char c12;
        char c13;
        String str2;
        int i10;
        int i11 = i9 + 17;
        if (i11 > str.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        char cCharAt11 = str.charAt(i9 + 10);
        char cCharAt12 = str.charAt(i9 + 11);
        char cCharAt13 = str.charAt(i9 + 12);
        char cCharAt14 = str.charAt(i9 + 13);
        char cCharAt15 = str.charAt(i9 + 14);
        char cCharAt16 = str.charAt(i9 + 15);
        char cCharAt17 = str.charAt(i9 + 16);
        if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == 'T' || cCharAt11 == ' ') && cCharAt14 == ':' && cCharAt17 == 'Z')) {
            c13 = cCharAt6;
            cCharAt11 = cCharAt13;
            cCharAt8 = cCharAt10;
            c11 = cCharAt16;
            c10 = '0';
            c12 = '0';
        } else {
            if (cCharAt5 != '-' || cCharAt7 != '-' || ((cCharAt9 != ' ' && cCharAt9 != 'T') || cCharAt12 != ':' || cCharAt15 != ':')) {
                String strSubstring2 = str.substring(i9, i11);
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
            }
            c10 = cCharAt17;
            c11 = cCharAt14;
            cCharAt7 = cCharAt6;
            cCharAt15 = cCharAt13;
            cCharAt12 = cCharAt10;
            c12 = cCharAt16;
            c13 = '0';
            cCharAt9 = '0';
        }
        if (cCharAt < '0') {
            str2 = str;
            i10 = i9;
        } else {
            if (cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i12 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (c13 < '0' || c13 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
                    String strSubstring3 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
                }
                int i13 = ((c13 - '0') * 10) + (cCharAt7 - '0');
                if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
                    String strSubstring4 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
                }
                int i14 = ((cCharAt9 - '0') * 10) + (cCharAt8 - '0');
                if (cCharAt12 < '0' || cCharAt12 > '9' || cCharAt11 < '0' || cCharAt11 > '9') {
                    String strSubstring5 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring5, strSubstring5, 0);
                }
                int i15 = ((cCharAt12 - '0') * 10) + (cCharAt11 - '0');
                if (cCharAt15 < '0' || cCharAt15 > '9' || c11 < '0' || c11 > '9') {
                    String strSubstring6 = str.substring(i9, i11);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring6, strSubstring6, 0);
                }
                int i16 = ((cCharAt15 - '0') * 10) + (c11 - '0');
                if (c12 >= '0' && c12 <= '9' && c10 >= '0' && c10 <= '9') {
                    return LocalDateTime.of(i12, i13, i14, i15, i16, ((c12 - '0') * 10) + (c10 - '0'));
                }
                String strSubstring7 = str.substring(i9, i11);
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input " + strSubstring7, strSubstring7, 0);
            }
            str2 = str;
            i10 = i9;
            i11 = i11;
        }
        String strSubstring8 = str2.substring(i10, i11);
        C3736o.m7888a();
        throw C3734n.m7886a("illegal input " + strSubstring8, strSubstring8, 0);
    }

    /* renamed from: q */
    public static LocalDateTime m7945q(String str, int i9) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        int i10 = i9 + 18;
        if (i10 > str.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        char cCharAt11 = str.charAt(i9 + 10);
        char cCharAt12 = str.charAt(i9 + 11);
        char cCharAt13 = str.charAt(i9 + 12);
        char cCharAt14 = str.charAt(i9 + 13);
        char cCharAt15 = str.charAt(i9 + 14);
        char cCharAt16 = str.charAt(i9 + 15);
        char cCharAt17 = str.charAt(i9 + 16);
        char cCharAt18 = str.charAt(i9 + 17);
        if (cCharAt5 == '-' && cCharAt7 == '-' && ((cCharAt10 == ' ' || cCharAt10 == 'T') && cCharAt13 == ':' && cCharAt16 == ':')) {
            c13 = cCharAt14;
            cCharAt13 = cCharAt12;
            cCharAt7 = cCharAt6;
            c11 = cCharAt9;
            c10 = cCharAt15;
            c14 = '0';
            c12 = '0';
        } else if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt10 == ' ' || cCharAt10 == 'T') && cCharAt13 == ':' && cCharAt16 == ':')) {
            c13 = cCharAt14;
            cCharAt13 = cCharAt12;
            c12 = cCharAt6;
            c11 = cCharAt9;
            c10 = cCharAt15;
            c14 = '0';
            cCharAt8 = '0';
        } else if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == ' ' || cCharAt11 == 'T') && cCharAt13 == ':' && cCharAt16 == ':')) {
            c13 = cCharAt14;
            c11 = cCharAt10;
            cCharAt13 = cCharAt12;
            c12 = cCharAt6;
            cCharAt8 = cCharAt9;
            c10 = cCharAt15;
            c14 = '0';
            cCharAt11 = '0';
        } else {
            if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == ' ' || cCharAt11 == 'T') && cCharAt14 == ':' && cCharAt16 == ':')) {
                c11 = cCharAt10;
                cCharAt11 = cCharAt12;
                c12 = cCharAt6;
                cCharAt8 = cCharAt9;
                c10 = cCharAt15;
                c13 = '0';
            } else {
                if (cCharAt5 != '-' || cCharAt8 != '-' || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':')) {
                    String strSubstring2 = str.substring(i9, i10);
                    C3736o.m7888a();
                    throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
                }
                c10 = cCharAt16;
                c11 = cCharAt10;
                cCharAt11 = cCharAt12;
                c12 = cCharAt6;
                cCharAt8 = cCharAt9;
                c13 = cCharAt15;
                cCharAt17 = '0';
            }
            c14 = '0';
        }
        if (cCharAt < c14 || cCharAt > '9' || cCharAt2 < c14 || cCharAt2 > '9' || cCharAt3 < c14 || cCharAt3 > '9' || cCharAt4 < c14 || cCharAt4 > '9') {
            String strSubstring3 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i11 = ((cCharAt - c14) * 1000) + ((cCharAt2 - c14) * 100) + ((cCharAt3 - c14) * 10) + (cCharAt4 - c14);
        if (c12 < c14 || c12 > '9' || cCharAt7 < c14 || cCharAt7 > '9') {
            String strSubstring4 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        int i12 = ((c12 - c14) * 10) + (cCharAt7 - c14);
        if (cCharAt8 < c14 || cCharAt8 > '9' || c11 < c14 || c11 > '9') {
            String strSubstring5 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring5, strSubstring5, 0);
        }
        int i13 = ((cCharAt8 - c14) * 10) + (c11 - c14);
        if (cCharAt11 < c14 || cCharAt11 > '9' || cCharAt13 < c14 || cCharAt13 > '9') {
            String strSubstring6 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring6, strSubstring6, 0);
        }
        int i14 = ((cCharAt11 - c14) * 10) + (cCharAt13 - c14);
        if (c13 < c14 || c13 > '9' || c10 < c14 || c10 > '9') {
            String strSubstring7 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring7, strSubstring7, 0);
        }
        int i15 = ((c13 - c14) * 10) + (c10 - c14);
        if (cCharAt17 >= c14 && cCharAt17 <= '9' && cCharAt18 >= c14 && cCharAt18 <= '9') {
            return LocalDateTime.of(i11, i12, i13, i14, i15, ((cCharAt17 - c14) * 10) + (cCharAt18 - c14));
        }
        String strSubstring8 = str.substring(i9, i10);
        C3736o.m7888a();
        throw C3734n.m7886a("illegal input " + strSubstring8, strSubstring8, 0);
    }

    /* renamed from: r */
    public static LocalDateTime m7946r(String str, int i9) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        int i10 = i9 + 19;
        if (i10 > str.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        char cCharAt11 = str.charAt(i9 + 10);
        char cCharAt12 = str.charAt(i9 + 11);
        char cCharAt13 = str.charAt(i9 + 12);
        char cCharAt14 = str.charAt(i9 + 13);
        char c16 = cCharAt;
        char cCharAt15 = str.charAt(i9 + 14);
        char cCharAt16 = str.charAt(i9 + 15);
        char cCharAt17 = str.charAt(i9 + 16);
        char c17 = cCharAt2;
        char cCharAt18 = str.charAt(i9 + 17);
        char cCharAt19 = str.charAt(i9 + 18);
        if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == ' ' || cCharAt11 == 'T') && cCharAt14 == ':' && cCharAt17 == ':')) {
            c12 = cCharAt3;
            c13 = cCharAt4;
            c10 = cCharAt6;
            c11 = cCharAt7;
            c14 = cCharAt9;
            c15 = cCharAt10;
        } else {
            char c18 = '/';
            if (cCharAt5 == '/' && cCharAt8 == '/') {
                if ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':') {
                    c18 = '/';
                }
                c12 = cCharAt3;
                c13 = cCharAt4;
                c10 = cCharAt6;
                c11 = cCharAt7;
                c14 = cCharAt9;
                c15 = cCharAt10;
            }
            if (cCharAt3 != c18 || cCharAt6 != c18 || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':')) {
                String strSubstring2 = str.substring(i9, i10);
                C3736o.m7888a();
                throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
            }
            c10 = cCharAt4;
            c11 = cCharAt5;
            c12 = cCharAt9;
            c13 = cCharAt10;
            c14 = c16;
            c15 = c17;
            c16 = cCharAt7;
            c17 = cCharAt8;
        }
        LocalDateTime localDateTimeM7930b = m7930b(c16, c17, c12, c13, c10, c11, c14, c15, cCharAt12, cCharAt13, cCharAt15, cCharAt16, cCharAt18, cCharAt19, '0', '0', '0', '0', '0', '0', '0', '0', '0');
        if (localDateTimeM7930b != null) {
            return localDateTimeM7930b;
        }
        String strSubstring3 = str.substring(i9, i10);
        C3736o.m7888a();
        throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
    }

    /* renamed from: s */
    public static LocalDateTime m7947s(String str, int i9, int i10) {
        char cCharAt;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        char cCharAt7;
        char cCharAt8;
        char cCharAt9;
        char c18;
        char cCharAt10;
        char cCharAt11;
        if (str == null || i10 == 0) {
            return null;
        }
        if (i10 < 21 || i10 > 29) {
            String strSubstring = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt12 = str.charAt(i9);
        char cCharAt13 = str.charAt(i9 + 1);
        char cCharAt14 = str.charAt(i9 + 2);
        char cCharAt15 = str.charAt(i9 + 3);
        char cCharAt16 = str.charAt(i9 + 4);
        char cCharAt17 = str.charAt(i9 + 5);
        char cCharAt18 = str.charAt(i9 + 6);
        char cCharAt19 = str.charAt(i9 + 7);
        char cCharAt20 = str.charAt(i9 + 8);
        char cCharAt21 = str.charAt(i9 + 9);
        char cCharAt22 = str.charAt(i9 + 10);
        char cCharAt23 = str.charAt(i9 + 11);
        char cCharAt24 = str.charAt(i9 + 12);
        char cCharAt25 = str.charAt(i9 + 13);
        char cCharAt26 = str.charAt(i9 + 14);
        char cCharAt27 = str.charAt(i9 + 15);
        char cCharAt28 = str.charAt(i9 + 16);
        char cCharAt29 = str.charAt(i9 + 17);
        char cCharAt30 = str.charAt(i9 + 18);
        char cCharAt31 = str.charAt(i9 + 19);
        char cCharAt32 = '0';
        switch (i10) {
            case 21:
                cCharAt = str.charAt(i9 + 20);
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c13 = cCharAt12;
                c14 = cCharAt26;
                c15 = cCharAt29;
                c16 = cCharAt30;
                c17 = cCharAt14;
                cCharAt2 = '0';
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                break;
            case 22:
                char cCharAt33 = str.charAt(i9 + 20);
                cCharAt32 = str.charAt(i9 + 21);
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c13 = cCharAt12;
                c14 = cCharAt26;
                c15 = cCharAt29;
                c16 = cCharAt30;
                c17 = cCharAt14;
                cCharAt = cCharAt33;
                cCharAt2 = '0';
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                break;
            case 23:
                cCharAt9 = str.charAt(i9 + 20);
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c13 = cCharAt12;
                c14 = cCharAt26;
                c15 = cCharAt29;
                c16 = cCharAt30;
                c17 = cCharAt14;
                cCharAt32 = str.charAt(i9 + 21);
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt2 = str.charAt(i9 + 22);
                cCharAt = cCharAt9;
                cCharAt5 = '0';
                break;
            case 24:
                cCharAt9 = str.charAt(i9 + 20);
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c13 = cCharAt12;
                c14 = cCharAt26;
                c15 = cCharAt29;
                c16 = cCharAt30;
                c17 = cCharAt14;
                cCharAt32 = str.charAt(i9 + 21);
                cCharAt2 = str.charAt(i9 + 22);
                cCharAt4 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt3 = str.charAt(i9 + 23);
                cCharAt = cCharAt9;
                cCharAt5 = '0';
                break;
            case 25:
                char cCharAt34 = str.charAt(i9 + 20);
                char cCharAt35 = str.charAt(i9 + 21);
                char cCharAt36 = str.charAt(i9 + 22);
                char cCharAt37 = str.charAt(i9 + 23);
                cCharAt8 = str.charAt(i9 + 24);
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c13 = cCharAt12;
                c14 = cCharAt26;
                c15 = cCharAt29;
                c16 = cCharAt30;
                cCharAt = cCharAt34;
                cCharAt32 = cCharAt35;
                cCharAt2 = cCharAt36;
                cCharAt3 = cCharAt37;
                cCharAt5 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                c17 = cCharAt14;
                cCharAt4 = '0';
                break;
            case 26:
                cCharAt9 = str.charAt(i9 + 20);
                char cCharAt38 = str.charAt(i9 + 21);
                char cCharAt39 = str.charAt(i9 + 22);
                char cCharAt40 = str.charAt(i9 + 23);
                cCharAt8 = str.charAt(i9 + 24);
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c13 = cCharAt12;
                c14 = cCharAt26;
                c15 = cCharAt29;
                c16 = cCharAt30;
                cCharAt32 = cCharAt38;
                cCharAt2 = cCharAt39;
                cCharAt3 = cCharAt40;
                cCharAt6 = '0';
                cCharAt7 = '0';
                c17 = cCharAt14;
                cCharAt4 = str.charAt(i9 + 25);
                cCharAt = cCharAt9;
                cCharAt5 = '0';
                break;
            case 27:
                c18 = cCharAt14;
                char cCharAt41 = str.charAt(i9 + 20);
                char cCharAt42 = str.charAt(i9 + 21);
                cCharAt10 = str.charAt(i9 + 22);
                char cCharAt43 = str.charAt(i9 + 23);
                cCharAt8 = str.charAt(i9 + 24);
                cCharAt11 = str.charAt(i9 + 25);
                cCharAt5 = str.charAt(i9 + 26);
                cCharAt = cCharAt41;
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c14 = cCharAt26;
                c16 = cCharAt30;
                cCharAt32 = cCharAt42;
                cCharAt3 = cCharAt43;
                cCharAt6 = '0';
                c17 = c18;
                cCharAt4 = cCharAt11;
                c13 = cCharAt12;
                c15 = cCharAt29;
                cCharAt2 = cCharAt10;
                cCharAt7 = '0';
                break;
            case 28:
                c18 = cCharAt14;
                char cCharAt44 = str.charAt(i9 + 20);
                char cCharAt45 = str.charAt(i9 + 21);
                cCharAt10 = str.charAt(i9 + 22);
                char cCharAt46 = str.charAt(i9 + 23);
                cCharAt8 = str.charAt(i9 + 24);
                cCharAt11 = str.charAt(i9 + 25);
                char cCharAt47 = str.charAt(i9 + 26);
                cCharAt32 = cCharAt45;
                cCharAt6 = str.charAt(i9 + 27);
                cCharAt = cCharAt44;
                cCharAt5 = cCharAt47;
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c14 = cCharAt26;
                c16 = cCharAt30;
                cCharAt3 = cCharAt46;
                c17 = c18;
                cCharAt4 = cCharAt11;
                c13 = cCharAt12;
                c15 = cCharAt29;
                cCharAt2 = cCharAt10;
                cCharAt7 = '0';
                break;
            default:
                char cCharAt48 = str.charAt(i9 + 20);
                char cCharAt49 = str.charAt(i9 + 21);
                char cCharAt50 = str.charAt(i9 + 22);
                char cCharAt51 = str.charAt(i9 + 23);
                char cCharAt52 = str.charAt(i9 + 24);
                char cCharAt53 = str.charAt(i9 + 25);
                char cCharAt54 = str.charAt(i9 + 26);
                char cCharAt55 = str.charAt(i9 + 27);
                cCharAt7 = str.charAt(i9 + 28);
                cCharAt = cCharAt48;
                cCharAt32 = cCharAt49;
                cCharAt5 = cCharAt54;
                c13 = cCharAt12;
                c15 = cCharAt29;
                cCharAt2 = cCharAt50;
                cCharAt6 = cCharAt55;
                c10 = cCharAt20;
                c11 = cCharAt21;
                c12 = cCharAt23;
                c14 = cCharAt26;
                c16 = cCharAt30;
                cCharAt3 = cCharAt51;
                c17 = cCharAt14;
                cCharAt4 = cCharAt53;
                cCharAt8 = cCharAt52;
                break;
        }
        if (cCharAt16 != '-' || cCharAt19 != '-' || ((cCharAt22 != ' ' && cCharAt22 != 'T') || cCharAt25 != ':' || cCharAt28 != ':' || cCharAt31 != '.')) {
            String strSubstring2 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, i9);
        }
        char c19 = cCharAt;
        LocalDateTime localDateTimeM7930b = m7930b(c13, cCharAt13, c17, cCharAt15, cCharAt17, cCharAt18, c10, c11, c12, cCharAt24, c14, cCharAt27, c15, c16, c19, cCharAt32, cCharAt2, cCharAt3, cCharAt8, cCharAt4, cCharAt5, cCharAt6, cCharAt7);
        if (localDateTimeM7930b != null) {
            return localDateTimeM7930b;
        }
        String strSubstring3 = str.substring(i9, i10);
        C3736o.m7888a();
        throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, i9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x055c, code lost:
    
        if (r12 != 'Z') goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x05c4, code lost:
    
        if (r14 != 'Z') goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0617, code lost:
    
        if (r15 != 'Z') goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0680, code lost:
    
        if (r0 != 'Z') goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x06f0, code lost:
    
        if (r2 != 'Z') goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0769, code lost:
    
        if (r0 != 'Z') goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x07c2, code lost:
    
        if (r2 != 'Z') goto L327;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04d8 A[PHI: r0
  0x04d8: PHI (r0v7 char) = (r0v6 char), (r0v6 char), (r0v127 char) binds: [B:91:0x0474, B:92:0x0476, B:98:0x0483] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x04da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x052c A[PHI: r0
  0x052c: PHI (r0v8 char) = (r0v7 char), (r0v7 char), (r0v113 char) binds: [B:118:0x04d8, B:119:0x04da, B:125:0x04e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x052e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0594 A[PHI: r0
  0x0594: PHI (r0v9 char) = (r0v8 char), (r0v8 char), (r0v104 char) binds: [B:136:0x052c, B:137:0x052e, B:143:0x053b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0596 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0647 A[PHI: r0
  0x0647: PHI (r0v11 char) = (r0v10 char), (r0v10 char), (r0v70 char) binds: [B:196:0x05e7, B:197:0x05e9, B:203:0x05f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0649 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0422  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZonedDateTime m7950v(String str, int i9, int i10, ZoneId zoneId) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        char cCharAt7;
        char cCharAt8;
        char cCharAt9;
        char cCharAt10;
        char cCharAt11;
        char cCharAt12;
        char cCharAt13;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c20;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25;
        char c26;
        char c27;
        int i11;
        boolean z9;
        char c28;
        char c29;
        char c30;
        char c31;
        char c32;
        char c33;
        char c34;
        char c35;
        char c36;
        char c37;
        char c38;
        char c39;
        char c40;
        char c41;
        char c42;
        char c43;
        char c44;
        char c45;
        char c46;
        char c47;
        char c48;
        char c49;
        char c50;
        String strSubstring;
        ZoneId zoneId2;
        ZoneId zoneIdM7929a;
        if (str == null || i10 == 0) {
            return null;
        }
        if (i10 < 19) {
            String strSubstring2 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        char cCharAt14 = str.charAt(i9);
        char cCharAt15 = str.charAt(i9 + 1);
        char cCharAt16 = str.charAt(i9 + 2);
        char cCharAt17 = str.charAt(i9 + 3);
        char cCharAt18 = str.charAt(i9 + 4);
        char cCharAt19 = str.charAt(i9 + 5);
        char cCharAt20 = str.charAt(i9 + 6);
        char cCharAt21 = str.charAt(i9 + 7);
        char cCharAt22 = str.charAt(i9 + 8);
        char cCharAt23 = str.charAt(i9 + 9);
        char cCharAt24 = str.charAt(i9 + 10);
        char cCharAt25 = str.charAt(i9 + 11);
        char cCharAt26 = str.charAt(i9 + 12);
        char cCharAt27 = str.charAt(i9 + 13);
        char cCharAt28 = str.charAt(i9 + 14);
        char cCharAt29 = str.charAt(i9 + 15);
        char cCharAt30 = str.charAt(i9 + 16);
        char cCharAt31 = str.charAt(i9 + 17);
        char cCharAt32 = str.charAt(i9 + 18);
        char cCharAt33 = i10 == 19 ? ' ' : str.charAt(i9 + 19);
        char c51 = '0';
        switch (i10) {
            case 19:
            case 20:
                c10 = cCharAt32;
                c11 = cCharAt19;
                c12 = cCharAt20;
                c13 = cCharAt22;
                c14 = cCharAt23;
                cCharAt = '0';
                cCharAt2 = '0';
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt6 = 0;
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                break;
            case 21:
                c10 = cCharAt32;
                cCharAt6 = str.charAt(i9 + 20);
                c11 = cCharAt19;
                c12 = cCharAt20;
                c13 = cCharAt22;
                c14 = cCharAt23;
                cCharAt = '0';
                cCharAt2 = '0';
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                break;
            case 22:
                c10 = cCharAt32;
                char cCharAt34 = str.charAt(i9 + 20);
                cCharAt = str.charAt(i9 + 21);
                c12 = cCharAt20;
                c13 = cCharAt22;
                c14 = cCharAt23;
                cCharAt6 = cCharAt34;
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c11 = cCharAt19;
                cCharAt2 = '0';
                break;
            case 23:
                c10 = cCharAt32;
                char cCharAt35 = str.charAt(i9 + 20);
                char cCharAt36 = str.charAt(i9 + 21);
                c13 = cCharAt22;
                c14 = cCharAt23;
                cCharAt6 = cCharAt35;
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c11 = cCharAt19;
                cCharAt2 = str.charAt(i9 + 22);
                cCharAt = cCharAt36;
                c12 = cCharAt20;
                cCharAt3 = '0';
                break;
            case 24:
                c10 = cCharAt32;
                char cCharAt37 = str.charAt(i9 + 20);
                char cCharAt38 = str.charAt(i9 + 21);
                char cCharAt39 = str.charAt(i9 + 22);
                cCharAt3 = str.charAt(i9 + 23);
                cCharAt = cCharAt38;
                c12 = cCharAt20;
                c14 = cCharAt23;
                cCharAt6 = cCharAt37;
                cCharAt5 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c11 = cCharAt19;
                cCharAt2 = cCharAt39;
                c13 = cCharAt22;
                cCharAt4 = '0';
                break;
            case 25:
                c10 = cCharAt32;
                char cCharAt40 = str.charAt(i9 + 20);
                char cCharAt41 = str.charAt(i9 + 21);
                char cCharAt42 = str.charAt(i9 + 22);
                char cCharAt43 = str.charAt(i9 + 23);
                cCharAt6 = cCharAt40;
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c11 = cCharAt19;
                cCharAt2 = cCharAt42;
                c13 = cCharAt22;
                cCharAt4 = str.charAt(i9 + 24);
                cCharAt = cCharAt41;
                c12 = cCharAt20;
                cCharAt3 = cCharAt43;
                c14 = cCharAt23;
                cCharAt5 = '0';
                break;
            case 26:
                c10 = cCharAt32;
                char cCharAt44 = str.charAt(i9 + 20);
                char cCharAt45 = str.charAt(i9 + 21);
                char cCharAt46 = str.charAt(i9 + 22);
                char cCharAt47 = str.charAt(i9 + 23);
                char cCharAt48 = str.charAt(i9 + 24);
                cCharAt5 = str.charAt(i9 + 25);
                cCharAt = cCharAt45;
                c12 = cCharAt20;
                cCharAt3 = cCharAt47;
                c14 = cCharAt23;
                c11 = cCharAt19;
                cCharAt2 = cCharAt46;
                c13 = cCharAt22;
                cCharAt4 = cCharAt48;
                cCharAt6 = cCharAt44;
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                break;
            case 27:
                c10 = cCharAt32;
                char cCharAt49 = str.charAt(i9 + 20);
                char cCharAt50 = str.charAt(i9 + 21);
                char cCharAt51 = str.charAt(i9 + 22);
                char cCharAt52 = str.charAt(i9 + 23);
                char cCharAt53 = str.charAt(i9 + 24);
                char cCharAt54 = str.charAt(i9 + 25);
                cCharAt7 = str.charAt(i9 + 26);
                cCharAt = cCharAt50;
                c12 = cCharAt20;
                cCharAt3 = cCharAt52;
                c14 = cCharAt23;
                cCharAt5 = cCharAt54;
                c11 = cCharAt19;
                cCharAt2 = cCharAt51;
                c13 = cCharAt22;
                cCharAt4 = cCharAt53;
                cCharAt6 = cCharAt49;
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                break;
            case 28:
                c10 = cCharAt32;
                char cCharAt55 = str.charAt(i9 + 20);
                char cCharAt56 = str.charAt(i9 + 21);
                char cCharAt57 = str.charAt(i9 + 22);
                cCharAt11 = str.charAt(i9 + 23);
                char cCharAt58 = str.charAt(i9 + 24);
                cCharAt12 = str.charAt(i9 + 25);
                cCharAt13 = str.charAt(i9 + 26);
                c11 = cCharAt19;
                cCharAt2 = cCharAt57;
                c13 = cCharAt22;
                cCharAt4 = cCharAt58;
                cCharAt6 = cCharAt55;
                cCharAt8 = str.charAt(i9 + 27);
                cCharAt = cCharAt56;
                cCharAt9 = '0';
                cCharAt10 = 0;
                c12 = cCharAt20;
                cCharAt3 = cCharAt11;
                c14 = cCharAt23;
                cCharAt5 = cCharAt12;
                cCharAt7 = cCharAt13;
                break;
            case 29:
                c10 = cCharAt32;
                char cCharAt59 = str.charAt(i9 + 20);
                char cCharAt60 = str.charAt(i9 + 21);
                char cCharAt61 = str.charAt(i9 + 22);
                cCharAt11 = str.charAt(i9 + 23);
                char cCharAt62 = str.charAt(i9 + 24);
                cCharAt12 = str.charAt(i9 + 25);
                cCharAt13 = str.charAt(i9 + 26);
                char cCharAt63 = str.charAt(i9 + 27);
                c11 = cCharAt19;
                cCharAt2 = cCharAt61;
                c13 = cCharAt22;
                cCharAt4 = cCharAt62;
                cCharAt6 = cCharAt59;
                cCharAt9 = str.charAt(i9 + 28);
                cCharAt = cCharAt60;
                cCharAt8 = cCharAt63;
                cCharAt10 = 0;
                c12 = cCharAt20;
                cCharAt3 = cCharAt11;
                c14 = cCharAt23;
                cCharAt5 = cCharAt12;
                cCharAt7 = cCharAt13;
                break;
            default:
                c10 = cCharAt32;
                char cCharAt64 = str.charAt(i9 + 20);
                char cCharAt65 = str.charAt(i9 + 21);
                char cCharAt66 = str.charAt(i9 + 22);
                cCharAt11 = str.charAt(i9 + 23);
                char cCharAt67 = str.charAt(i9 + 24);
                cCharAt12 = str.charAt(i9 + 25);
                cCharAt13 = str.charAt(i9 + 26);
                char cCharAt68 = str.charAt(i9 + 27);
                char cCharAt69 = str.charAt(i9 + 28);
                c11 = cCharAt19;
                cCharAt2 = cCharAt66;
                c13 = cCharAt22;
                cCharAt4 = cCharAt67;
                cCharAt6 = cCharAt64;
                cCharAt10 = str.charAt(i9 + 29);
                cCharAt = cCharAt65;
                cCharAt8 = cCharAt68;
                cCharAt9 = cCharAt69;
                c12 = cCharAt20;
                cCharAt3 = cCharAt11;
                c14 = cCharAt23;
                cCharAt5 = cCharAt12;
                cCharAt7 = cCharAt13;
                break;
        }
        char c52 = '-';
        if (cCharAt18 == '-' && cCharAt21 == '-') {
            if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && (cCharAt33 == '[' || cCharAt33 == 'Z' || cCharAt33 == '+' || cCharAt33 == '-' || cCharAt33 == ' ')) {
                c36 = cCharAt25;
                c22 = cCharAt28;
                c32 = cCharAt26;
                c27 = cCharAt14;
                c26 = cCharAt15;
                c33 = cCharAt29;
                c38 = cCharAt17;
                c21 = c10;
                c25 = c11;
                c40 = c12;
                c24 = c13;
                c23 = c14;
                z9 = false;
                i11 = 19;
                c35 = '0';
                c39 = '0';
                c30 = '0';
                c31 = '0';
                c41 = '0';
                c20 = '0';
                c28 = '0';
                c29 = cCharAt31;
                c34 = cCharAt16;
                c37 = '0';
            } else {
                c52 = '-';
                if (cCharAt18 != c52) {
                    if (cCharAt18 != '-') {
                    }
                    c15 = '-';
                    if (cCharAt18 == '-') {
                        if (cCharAt18 == c15) {
                        }
                    }
                }
            }
        } else if (cCharAt18 != c52 && cCharAt21 == c52 && cCharAt24 == ' ' && cCharAt25 == ' ' && cCharAt28 == ':' && cCharAt31 == ':' && i10 == 20) {
            c32 = cCharAt27;
            c36 = cCharAt26;
            c27 = cCharAt14;
            c22 = cCharAt29;
            c34 = cCharAt16;
            c38 = cCharAt17;
            c29 = c10;
            c25 = c11;
            c40 = c12;
            c24 = c13;
            c23 = c14;
            z9 = false;
            i11 = 20;
            c35 = '0';
            c37 = '0';
            c39 = '0';
            c30 = '0';
            c31 = '0';
            c41 = '0';
            c20 = '0';
            c28 = '0';
            c33 = cCharAt30;
            c26 = cCharAt15;
            c21 = cCharAt33;
        } else if (cCharAt18 != '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.' && (i10 == 21 || cCharAt == '[' || cCharAt == '+' || cCharAt == '-' || cCharAt == 'Z'))) {
            z9 = cCharAt == '|';
            c36 = cCharAt25;
            c22 = cCharAt28;
            c32 = cCharAt26;
            c27 = cCharAt14;
            c26 = cCharAt15;
            c33 = cCharAt29;
            c38 = cCharAt17;
            c21 = c10;
            c25 = c11;
            c40 = c12;
            c24 = c13;
            c23 = c14;
            c35 = cCharAt6;
            i11 = 21;
            c39 = '0';
            c30 = '0';
            c31 = '0';
            c41 = '0';
            c20 = '0';
            c28 = '0';
            c29 = cCharAt31;
            c34 = cCharAt16;
            c37 = '0';
        } else {
            c15 = '-';
            if (cCharAt18 == '-' || cCharAt21 != '-') {
                if (cCharAt18 == c15 && cCharAt21 == c15) {
                    if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == 'Z' && cCharAt31 == '[' && i10 == 22 && cCharAt == ']') {
                        i11 = 17;
                        c36 = cCharAt25;
                        c22 = cCharAt28;
                        c32 = cCharAt26;
                        c27 = cCharAt14;
                        c26 = cCharAt15;
                        c33 = cCharAt29;
                        c34 = cCharAt16;
                        c38 = cCharAt17;
                        c25 = c11;
                        c40 = c12;
                        c24 = c13;
                        c23 = c14;
                        z9 = true;
                        c29 = '0';
                        c21 = '0';
                        c35 = '0';
                        c37 = '0';
                        c39 = '0';
                        c30 = '0';
                        c31 = '0';
                        c41 = '0';
                        c20 = '0';
                        c28 = '0';
                    } else {
                        c15 = '-';
                        if (cCharAt18 == c15) {
                            if (cCharAt18 == c15) {
                            }
                            if (cCharAt18 != c15) {
                            }
                        }
                    }
                } else if (cCharAt18 == c15 && cCharAt21 == c15) {
                    if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.') {
                        if (i10 == 23 || cCharAt3 == '[') {
                            c50 = '|';
                            z9 = cCharAt3 != c50;
                            c36 = cCharAt25;
                            c22 = cCharAt28;
                            c32 = cCharAt26;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c33 = cCharAt29;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            c35 = cCharAt6;
                            i11 = 23;
                            c30 = '0';
                            c31 = '0';
                            c20 = '0';
                            c28 = '0';
                            c29 = cCharAt31;
                            c34 = cCharAt16;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = '0';
                        } else {
                            c50 = '|';
                            if (cCharAt3 != '|') {
                                if (cCharAt3 != '+') {
                                    if (cCharAt3 != '-') {
                                    }
                                }
                                c50 = '|';
                            }
                            if (cCharAt3 != c50) {
                            }
                            c36 = cCharAt25;
                            c22 = cCharAt28;
                            c32 = cCharAt26;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c33 = cCharAt29;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            c35 = cCharAt6;
                            i11 = 23;
                            c30 = '0';
                            c31 = '0';
                            c20 = '0';
                            c28 = '0';
                            c29 = cCharAt31;
                            c34 = cCharAt16;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = '0';
                        }
                    }
                    c15 = '-';
                    if (cCharAt18 == c15) {
                        if (cCharAt24 != ' ') {
                            if (i10 == 24) {
                                c49 = '|';
                                if (cCharAt4 == c49) {
                                }
                                c36 = cCharAt25;
                                c22 = cCharAt28;
                                c51 = cCharAt3;
                                c32 = cCharAt26;
                                c27 = cCharAt14;
                                c26 = cCharAt15;
                                c33 = cCharAt29;
                                c21 = c10;
                                c25 = c11;
                                c24 = c13;
                                c23 = c14;
                                c35 = cCharAt6;
                                i11 = 24;
                                c30 = '0';
                                c31 = '0';
                                c20 = '0';
                                c28 = '0';
                                c29 = cCharAt31;
                                c34 = cCharAt16;
                                c37 = cCharAt;
                                c38 = cCharAt17;
                                c39 = cCharAt2;
                                c40 = c12;
                                c41 = '0';
                            }
                        } else if (i10 == 24) {
                        }
                    }
                    if (cCharAt18 != c15) {
                        if (cCharAt18 == c15) {
                        }
                    }
                } else {
                    if (cCharAt18 == c15 && cCharAt21 == c15) {
                        if ((cCharAt24 != ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.') {
                            if (i10 == 24 || cCharAt4 == '[') {
                                c49 = '|';
                                z9 = cCharAt4 == c49;
                                c36 = cCharAt25;
                                c22 = cCharAt28;
                                c51 = cCharAt3;
                                c32 = cCharAt26;
                                c27 = cCharAt14;
                                c26 = cCharAt15;
                                c33 = cCharAt29;
                                c21 = c10;
                                c25 = c11;
                                c24 = c13;
                                c23 = c14;
                                c35 = cCharAt6;
                                i11 = 24;
                                c30 = '0';
                                c31 = '0';
                                c20 = '0';
                                c28 = '0';
                                c29 = cCharAt31;
                                c34 = cCharAt16;
                                c37 = cCharAt;
                                c38 = cCharAt17;
                                c39 = cCharAt2;
                                c40 = c12;
                                c41 = '0';
                            } else {
                                c49 = '|';
                                if (cCharAt4 != '|') {
                                    if (cCharAt4 != '+') {
                                        if (cCharAt4 != '-') {
                                        }
                                    }
                                    c49 = '|';
                                }
                                if (cCharAt4 == c49) {
                                }
                                c36 = cCharAt25;
                                c22 = cCharAt28;
                                c51 = cCharAt3;
                                c32 = cCharAt26;
                                c27 = cCharAt14;
                                c26 = cCharAt15;
                                c33 = cCharAt29;
                                c21 = c10;
                                c25 = c11;
                                c24 = c13;
                                c23 = c14;
                                c35 = cCharAt6;
                                i11 = 24;
                                c30 = '0';
                                c31 = '0';
                                c20 = '0';
                                c28 = '0';
                                c29 = cCharAt31;
                                c34 = cCharAt16;
                                c37 = cCharAt;
                                c38 = cCharAt17;
                                c39 = cCharAt2;
                                c40 = c12;
                                c41 = '0';
                            }
                        }
                        c15 = '-';
                    }
                    if (cCharAt18 != c15 || cCharAt21 != c15) {
                        if (cCharAt18 == c15 && cCharAt21 == c15 && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            if (i10 != 26) {
                                c16 = cCharAt7;
                                c17 = cCharAt25;
                                if (c16 != '[') {
                                    c47 = '|';
                                    if (c16 != '|') {
                                        if (c16 != '+') {
                                            if (c16 != '-') {
                                            }
                                        }
                                    }
                                    z9 = c16 != c47;
                                    c22 = cCharAt28;
                                    c51 = cCharAt3;
                                    c27 = cCharAt14;
                                    c26 = cCharAt15;
                                    c21 = c10;
                                    c25 = c11;
                                    c24 = c13;
                                    c23 = c14;
                                    i11 = 26;
                                    c20 = '0';
                                    c28 = '0';
                                    c29 = cCharAt31;
                                    c30 = cCharAt4;
                                    c31 = cCharAt5;
                                    c32 = cCharAt26;
                                    c33 = cCharAt29;
                                    c34 = cCharAt16;
                                    c35 = cCharAt6;
                                    c36 = c17;
                                    c37 = cCharAt;
                                    c38 = cCharAt17;
                                    c39 = cCharAt2;
                                    c40 = c12;
                                    c41 = '0';
                                }
                            } else {
                                c16 = cCharAt7;
                                c17 = cCharAt25;
                            }
                            c47 = '|';
                            if (c16 != c47) {
                            }
                            c22 = cCharAt28;
                            c51 = cCharAt3;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            i11 = 26;
                            c20 = '0';
                            c28 = '0';
                            c29 = cCharAt31;
                            c30 = cCharAt4;
                            c31 = cCharAt5;
                            c32 = cCharAt26;
                            c33 = cCharAt29;
                            c34 = cCharAt16;
                            c35 = cCharAt6;
                            c36 = c17;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = '0';
                        } else {
                            c16 = cCharAt7;
                            c17 = cCharAt25;
                        }
                        if (cCharAt18 != '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            if (i10 != 27) {
                                c18 = cCharAt8;
                                c19 = c16;
                                if (c18 != '[') {
                                    c46 = '|';
                                    if (c18 != '|') {
                                        if (c18 != '+') {
                                            if (c18 != '-') {
                                            }
                                        }
                                    }
                                    z9 = c18 != c46;
                                    c22 = cCharAt28;
                                    c51 = cCharAt3;
                                    c27 = cCharAt14;
                                    c26 = cCharAt15;
                                    c21 = c10;
                                    c25 = c11;
                                    c24 = c13;
                                    c23 = c14;
                                    i11 = 27;
                                    c20 = '0';
                                    c28 = '0';
                                    c29 = cCharAt31;
                                    c30 = cCharAt4;
                                    c31 = cCharAt5;
                                    c32 = cCharAt26;
                                    c33 = cCharAt29;
                                    c34 = cCharAt16;
                                    c35 = cCharAt6;
                                    c36 = c17;
                                    c37 = cCharAt;
                                    c38 = cCharAt17;
                                    c39 = cCharAt2;
                                    c40 = c12;
                                    c41 = c19;
                                }
                            } else {
                                c18 = cCharAt8;
                                c19 = c16;
                            }
                            c46 = '|';
                            if (c18 != c46) {
                            }
                            c22 = cCharAt28;
                            c51 = cCharAt3;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            i11 = 27;
                            c20 = '0';
                            c28 = '0';
                            c29 = cCharAt31;
                            c30 = cCharAt4;
                            c31 = cCharAt5;
                            c32 = cCharAt26;
                            c33 = cCharAt29;
                            c34 = cCharAt16;
                            c35 = cCharAt6;
                            c36 = c17;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = c19;
                        } else {
                            c18 = cCharAt8;
                            c19 = c16;
                        }
                        if (cCharAt18 != '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            if (i10 != 28) {
                                c42 = cCharAt9;
                                c43 = c18;
                                if (c42 != '[') {
                                    c45 = '|';
                                    if (c42 != '|') {
                                        if (c42 != '+') {
                                            if (c42 != '-') {
                                            }
                                        }
                                    }
                                    z9 = c42 != c45;
                                    c22 = cCharAt28;
                                    c51 = cCharAt3;
                                    c27 = cCharAt14;
                                    c26 = cCharAt15;
                                    c21 = c10;
                                    c25 = c11;
                                    c24 = c13;
                                    c23 = c14;
                                    c20 = c43;
                                    i11 = 28;
                                    c28 = '0';
                                    c29 = cCharAt31;
                                    c30 = cCharAt4;
                                    c31 = cCharAt5;
                                    c32 = cCharAt26;
                                    c33 = cCharAt29;
                                    c34 = cCharAt16;
                                    c35 = cCharAt6;
                                    c36 = c17;
                                    c37 = cCharAt;
                                    c38 = cCharAt17;
                                    c39 = cCharAt2;
                                    c40 = c12;
                                    c41 = c19;
                                }
                            } else {
                                c42 = cCharAt9;
                                c43 = c18;
                            }
                            c45 = '|';
                            if (c42 != c45) {
                            }
                            c22 = cCharAt28;
                            c51 = cCharAt3;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            c20 = c43;
                            i11 = 28;
                            c28 = '0';
                            c29 = cCharAt31;
                            c30 = cCharAt4;
                            c31 = cCharAt5;
                            c32 = cCharAt26;
                            c33 = cCharAt29;
                            c34 = cCharAt16;
                            c35 = cCharAt6;
                            c36 = c17;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = c19;
                        } else {
                            c42 = cCharAt9;
                            c43 = c18;
                        }
                        if (cCharAt18 == '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            i11 = 29;
                            char c53 = cCharAt10;
                            if (i10 != 29 || c53 == '[') {
                                c44 = '|';
                            } else {
                                c44 = '|';
                                if (c53 != '|') {
                                    if (c53 != '+') {
                                        if (c53 != '-') {
                                        }
                                    }
                                }
                            }
                            c22 = cCharAt28;
                            c51 = cCharAt3;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            c20 = c43;
                            c28 = c42;
                            z9 = c53 != c44;
                            c29 = cCharAt31;
                            c30 = cCharAt4;
                            c31 = cCharAt5;
                            c32 = cCharAt26;
                            c33 = cCharAt29;
                            c34 = cCharAt16;
                            c35 = cCharAt6;
                            c36 = c17;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = c19;
                        }
                        String strSubstring3 = str.substring(i9, i10);
                        C3736o.m7888a();
                        throw C3734n.m7886a("illegal input " + strSubstring3, strSubstring3, 0);
                    }
                    if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.') {
                        if (i10 == 25 || cCharAt5 == '[') {
                            c48 = '|';
                            z9 = cCharAt5 != c48;
                            c22 = cCharAt28;
                            c51 = cCharAt3;
                            c32 = cCharAt26;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c33 = cCharAt29;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            c35 = cCharAt6;
                            i11 = 25;
                            c31 = '0';
                            c20 = '0';
                            c28 = '0';
                            c29 = cCharAt31;
                            c30 = cCharAt4;
                            c34 = cCharAt16;
                            c36 = cCharAt25;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = '0';
                        } else {
                            c48 = '|';
                            if (cCharAt5 != '|') {
                                if (cCharAt5 != '+') {
                                    if (cCharAt5 != '-') {
                                    }
                                }
                                c48 = '|';
                            }
                            if (cCharAt5 != c48) {
                            }
                            c22 = cCharAt28;
                            c51 = cCharAt3;
                            c32 = cCharAt26;
                            c27 = cCharAt14;
                            c26 = cCharAt15;
                            c33 = cCharAt29;
                            c21 = c10;
                            c25 = c11;
                            c24 = c13;
                            c23 = c14;
                            c35 = cCharAt6;
                            i11 = 25;
                            c31 = '0';
                            c20 = '0';
                            c28 = '0';
                            c29 = cCharAt31;
                            c30 = cCharAt4;
                            c34 = cCharAt16;
                            c36 = cCharAt25;
                            c37 = cCharAt;
                            c38 = cCharAt17;
                            c39 = cCharAt2;
                            c40 = c12;
                            c41 = '0';
                        }
                    }
                    c15 = '-';
                    if (cCharAt18 == c15) {
                        c16 = cCharAt7;
                        c17 = cCharAt25;
                        if (cCharAt18 != '-') {
                            c18 = cCharAt8;
                            c19 = c16;
                            if (cCharAt18 != '-') {
                                c42 = cCharAt9;
                                c43 = c18;
                                if (cCharAt18 == '-') {
                                    i11 = 29;
                                    char c532 = cCharAt10;
                                    if (i10 != 29) {
                                        c44 = '|';
                                        c22 = cCharAt28;
                                        c51 = cCharAt3;
                                        c27 = cCharAt14;
                                        c26 = cCharAt15;
                                        c21 = c10;
                                        c25 = c11;
                                        c24 = c13;
                                        c23 = c14;
                                        c20 = c43;
                                        c28 = c42;
                                        z9 = c532 != c44;
                                        c29 = cCharAt31;
                                        c30 = cCharAt4;
                                        c31 = cCharAt5;
                                        c32 = cCharAt26;
                                        c33 = cCharAt29;
                                        c34 = cCharAt16;
                                        c35 = cCharAt6;
                                        c36 = c17;
                                        c37 = cCharAt;
                                        c38 = cCharAt17;
                                        c39 = cCharAt2;
                                        c40 = c12;
                                        c41 = c19;
                                    }
                                }
                                String strSubstring32 = str.substring(i9, i10);
                                C3736o.m7888a();
                                throw C3734n.m7886a("illegal input " + strSubstring32, strSubstring32, 0);
                            }
                        }
                    }
                }
            } else if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.' && (i10 == 22 || cCharAt2 == '[' || cCharAt2 == '+' || cCharAt2 == '-' || cCharAt2 == 'Z')) {
                z9 = cCharAt2 == '|';
                c36 = cCharAt25;
                c22 = cCharAt28;
                c32 = cCharAt26;
                c27 = cCharAt14;
                c26 = cCharAt15;
                c33 = cCharAt29;
                c21 = c10;
                c25 = c11;
                c40 = c12;
                c24 = c13;
                c23 = c14;
                c35 = cCharAt6;
                i11 = 22;
                c30 = '0';
                c31 = '0';
                c41 = '0';
                c20 = '0';
                c28 = '0';
                c29 = cCharAt31;
                c34 = cCharAt16;
                c37 = cCharAt;
                c38 = cCharAt17;
                c39 = '0';
            } else {
                c15 = '-';
                if (cCharAt18 == c15) {
                    if (cCharAt18 == c15) {
                    }
                }
            }
        }
        LocalDateTime localDateTimeM7930b = m7930b(c27, c26, c34, c38, c25, c40, c24, c23, c36, c32, c22, c33, c29, c21, c35, c37, c39, c51, c30, c31, c41, c20, c28);
        if (localDateTimeM7930b == null) {
            String strSubstring4 = str.substring(i9, i10);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        if (z9) {
            String strSubstring5 = str.substring(i9 + i11, i9 + i10);
            strSubstring5.getClass();
            zoneIdM7929a = (strSubstring5.equals("UTC") || strSubstring5.equals("[UTC]")) ? ZoneOffset.UTC : TimeZone.getTimeZone(strSubstring5).toZoneId();
        } else if (i11 == i10) {
            zoneIdM7929a = C3755z.f7254f;
        } else {
            int i12 = i9 + i11;
            char cCharAt70 = str.charAt(i12);
            if (cCharAt70 == 'Z') {
                zoneIdM7929a = ZoneOffset.UTC;
            } else {
                if (cCharAt70 == '+' || cCharAt70 == '-') {
                    strSubstring = str.substring(i12, i9 + i10);
                } else if (cCharAt70 == ' ') {
                    strSubstring = str.substring(i12 + 1, i9 + i10);
                } else if (i11 < i10) {
                    strSubstring = str.substring(i12 + 1, (i9 + i10) - 1);
                } else {
                    zoneId2 = zoneId;
                    strSubstring = null;
                    zoneIdM7929a = m7929a(strSubstring, zoneId2);
                }
                zoneId2 = zoneId;
                zoneIdM7929a = m7929a(strSubstring, zoneId2);
            }
        }
        return ZonedDateTime.ofLocal(localDateTimeM7930b, zoneIdM7929a, null);
    }

    /* renamed from: w */
    public static long m7951w(String str, int i9, ZoneId zoneId) {
        int i10;
        int i11;
        int i12;
        str.getClass();
        int i13 = i9 + 19;
        if (i13 > str.length()) {
            String strSubstring = str.substring(i9);
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i9);
        char cCharAt2 = str.charAt(i9 + 1);
        char cCharAt3 = str.charAt(i9 + 2);
        char cCharAt4 = str.charAt(i9 + 3);
        char cCharAt5 = str.charAt(i9 + 4);
        char cCharAt6 = str.charAt(i9 + 5);
        char cCharAt7 = str.charAt(i9 + 6);
        char cCharAt8 = str.charAt(i9 + 7);
        char cCharAt9 = str.charAt(i9 + 8);
        char cCharAt10 = str.charAt(i9 + 9);
        char cCharAt11 = str.charAt(i9 + 10);
        char cCharAt12 = str.charAt(i9 + 11);
        char cCharAt13 = str.charAt(i9 + 12);
        char cCharAt14 = str.charAt(i9 + 13);
        char cCharAt15 = str.charAt(i9 + 14);
        char cCharAt16 = str.charAt(i9 + 15);
        char cCharAt17 = str.charAt(i9 + 16);
        char cCharAt18 = str.charAt(i9 + 17);
        char cCharAt19 = str.charAt(i9 + 18);
        if ((cCharAt5 != '-' || cCharAt8 != '-' || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':')) && (cCharAt5 != '/' || cCharAt8 != '/' || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':'))) {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        int i14 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        int i15 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if ((i15 == 0 && i14 != 0) || i15 >= 12) {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        int i16 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
        int i17 = i15 != 2 ? (i15 == 4 || i15 == 6 || i15 == 9 || i15 == 11) ? 30 : 31 : ((i14 & 3) != 0 || (i14 % 100 == 0 && i14 % 400 != 0)) ? 28 : 29;
        if ((i16 == 0 && i14 != 0) || i16 > i17) {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        if (cCharAt12 < '0' || cCharAt12 > '9' || cCharAt13 < '0' || cCharAt13 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        int i18 = ((cCharAt12 - '0') * 10) + (cCharAt13 - '0');
        if (cCharAt15 < '0' || cCharAt15 > '9' || cCharAt16 < '0' || cCharAt16 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        int i19 = ((cCharAt15 - '0') * 10) + (cCharAt16 - '0');
        if (cCharAt18 < '0' || cCharAt18 > '9' || cCharAt19 < '0' || cCharAt19 > '9') {
            C3736o.m7888a();
            throw C3734n.m7886a("illegal input", str.substring(i9, i13), 0);
        }
        int i20 = ((cCharAt18 - '0') * 10) + (cCharAt19 - '0');
        if (i14 == 0 && i15 == 0 && i16 == 0) {
            i10 = 1970;
            i11 = 1;
            i12 = 1;
        } else {
            i10 = i14;
            i11 = i15;
            i12 = i16;
        }
        return m7931c(zoneId, i10, i11, i12, i18, i19, i20, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ed  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m7952x(long j9, boolean z9, ZoneId zoneId) {
        long j10;
        int i9;
        long jM7894a = C3742r.m7894a(j9, 1000L);
        int iM7982j = (zoneId == C3755z.f7256h || zoneId.getRules() == C3755z.f7257i) ? C3755z.m7982j(jM7894a) : zoneId.getRules().getOffset(Instant.ofEpochMilli(j9)).getTotalSeconds();
        long j11 = jM7894a + iM7982j;
        long jM7894a2 = C3742r.m7894a(j11, 86400L);
        int iM7896a = (int) C3744s.m7896a(j11, 86400L);
        long j12 = 719468 + jM7894a2;
        if (j12 < 0) {
            long j13 = ((jM7894a2 + 719469) / 146097) - 1;
            j10 = j13 * 400;
            j12 += (-j13) * 146097;
        } else {
            j10 = 0;
        }
        long j14 = ((j12 * 400) + 591) / 146097;
        long j15 = j12 - ((((j14 * 365) + (j14 / 4)) - (j14 / 100)) + (j14 / 400));
        if (j15 < 0) {
            j14--;
            j15 = j12 - ((((365 * j14) + (j14 / 4)) - (j14 / 100)) + (j14 / 400));
        }
        int i10 = (int) j15;
        int i11 = ((i10 * 5) + 2) / InterfaceC5687r.f17488G0;
        int i12 = ((i11 + 2) % 12) + 1;
        int i13 = (i10 - (((i11 * 306) + 5) / 10)) + 1;
        long j16 = j14 + j10 + (i11 / 10);
        if (j16 < -999999999 || j16 > 999999999) {
            C3740q.m7892a();
            throw C3738p.m7890a("Invalid year " + j16);
        }
        int i14 = (int) j16;
        long j17 = iM7896a;
        if (j17 < 0 || j17 > 86399) {
            C3740q.m7892a();
            throw C3738p.m7890a("Invalid secondOfDay " + j17);
        }
        int i15 = (int) (j17 / 3600);
        long j18 = j17 - (i15 * 3600);
        int i16 = (int) (j18 / 60);
        int i17 = (int) (j18 - (i16 * 60));
        int iM7896a2 = (int) C3744s.m7896a(j9, 1000L);
        if (iM7896a2 == 0) {
            i9 = 0;
        } else if (iM7896a2 >= 10) {
            i9 = iM7896a2 % 100 == 0 ? 2 : iM7896a2 % 10 == 0 ? 3 : 4;
        }
        int i18 = i9 + 19;
        int i19 = (z9 ? iM7982j == 0 ? 1 : 6 : 0) + i18;
        byte[] bArr = new byte[i19];
        bArr[0] = (byte) ((i14 / 1000) + 48);
        bArr[1] = (byte) (((i14 / 100) % 10) + 48);
        bArr[2] = (byte) (((i14 / 10) % 10) + 48);
        bArr[3] = (byte) ((i14 % 10) + 48);
        bArr[4] = 45;
        bArr[5] = (byte) ((i12 / 10) + 48);
        bArr[6] = (byte) ((i12 % 10) + 48);
        bArr[7] = 45;
        bArr[8] = (byte) ((i13 / 10) + 48);
        bArr[9] = (byte) ((i13 % 10) + 48);
        bArr[10] = 32;
        bArr[11] = (byte) ((i15 / 10) + 48);
        bArr[12] = (byte) ((i15 % 10) + 48);
        bArr[13] = 58;
        bArr[14] = (byte) ((i16 / 10) + 48);
        bArr[15] = (byte) ((i16 % 10) + 48);
        bArr[16] = 58;
        bArr[17] = (byte) ((i17 / 10) + 48);
        bArr[18] = (byte) ((i17 % 10) + 48);
        if (i9 > 0) {
            bArr[19] = 46;
            for (int i20 = 20; i20 < i19; i20++) {
                bArr[i20] = InterfaceC3351j.a.f6099d0;
            }
            if (iM7896a2 < 10) {
                C3755z.m7978f(iM7896a2, i18, bArr);
            } else if (iM7896a2 % 100 == 0) {
                C3755z.m7978f(iM7896a2 / 100, i18, bArr);
            } else if (iM7896a2 % 10 == 0) {
                C3755z.m7978f(iM7896a2 / 10, i18, bArr);
            } else {
                C3755z.m7978f(iM7896a2, i18, bArr);
            }
        }
        if (z9) {
            int i21 = iM7982j / 3600;
            if (iM7982j == 0) {
                bArr[i18] = 90;
            } else {
                int iAbs = Math.abs(i21);
                if (i21 >= 0) {
                    bArr[i18] = 43;
                } else {
                    bArr[i18] = 45;
                }
                bArr[i9 + 20] = InterfaceC3351j.a.f6099d0;
                int i22 = i9 + 22;
                C3755z.m7978f(iAbs, i22, bArr);
                bArr[i22] = 58;
                bArr[i9 + 23] = InterfaceC3351j.a.f6099d0;
                int i23 = (iM7982j - (i21 * 3600)) / 60;
                if (i23 < 0) {
                    i23 = -i23;
                }
                C3755z.m7978f(i23, i19, bArr);
            }
        }
        return new String(bArr, 0, i19, StandardCharsets.ISO_8859_1);
    }

    /* renamed from: z */
    public static long m7954z(int i9, int i10, int i11, int i12, int i13, int i14) {
        long j9 = (i9 * 365) + (((i9 + 3) / 4) - ((i9 + 99) / 100)) + ((i9 + 399) / 400) + (((i10 * 367) - 362) / 12) + (i11 - 1);
        if (i10 > 2) {
            j9 = ((i9 & 3) != 0 || (i9 % 100 == 0 && i9 % 400 != 0)) ? j9 - 2 : j9 - 1;
        }
        return ((j9 - 719528) * 86400) + (i12 * 3600) + (i13 * 60) + i14;
    }

    /* renamed from: t */
    public static ZonedDateTime m7948t(String str) {
        return m7950v(str, 0, str.length(), null);
    }

    /* renamed from: y */
    public static String m7953y(Date date) {
        return m7952x(date.getTime(), false, C3755z.f7254f);
    }
}
