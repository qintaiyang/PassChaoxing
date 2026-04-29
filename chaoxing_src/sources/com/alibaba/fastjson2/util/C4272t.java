package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.C4048l6;
import com.huawei.hms.framework.common.ExceptionCode;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import io.noties.markwon.ext.latex.C34207e;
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
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4272t {
    /* renamed from: b */
    public static LocalDateTime m11212b(char c11, char c12, char c13, char c14, char c15, char c16, char c17, char c18, char c19, char c21, char c22, char c23, char c24, char c25, char c26, char c27, char c28, char c29, char c31, char c32, char c33, char c34, char c35) {
        if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
            int i11 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i12 = ((c15 - '0') * 10) + (c16 - '0');
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                    int i13 = ((c17 - '0') * 10) + (c18 - '0');
                    if (c19 >= '0' && c19 <= '9' && c21 >= '0' && c21 <= '9') {
                        int i14 = ((c19 - '0') * 10) + (c21 - '0');
                        if (c22 >= '0' && c22 <= '9' && c23 >= '0' && c23 <= '9') {
                            int i15 = ((c22 - '0') * 10) + (c23 - '0');
                            if (c24 >= '0' && c24 <= '9' && c25 >= '0' && c25 <= '9') {
                                int i16 = ((c24 - '0') * 10) + (c25 - '0');
                                if (c26 >= '0' && c26 <= '9' && c27 >= '0' && c27 <= '9' && c28 >= '0' && c28 <= '9' && c29 >= '0' && c29 <= '9' && c31 >= '0' && c31 <= '9' && c32 >= '0' && c32 <= '9' && c33 >= '0' && c33 <= '9' && c34 >= '0' && c34 <= '9' && c35 >= '0' && c35 <= '9') {
                                    return LocalDateTime.of(i11, i12, i13, i14, i15, i16, ((c26 - '0') * 100000000) + ((c27 - '0') * ExceptionCode.CRASH_EXCEPTION) + ((c28 - '0') * 1000000) + ((c29 - '0') * 100000) + ((c31 - '0') * 10000) + ((c32 - '0') * 1000) + ((c33 - '0') * 100) + ((c34 - '0') * 10) + (c35 - '0'));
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
    public static Date m11214d(String str) throws NumberFormatException {
        int length;
        long epochSecond;
        if (str == null || (length = str.length()) == 0 || "null".equals(str)) {
            return null;
        }
        if (length > 2) {
            char cCharAt = str.charAt(0);
            char cCharAt2 = str.charAt(length - 1);
            if (cCharAt == '\"' && cCharAt2 == '\"') {
                JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
                try {
                    Date date = (Date) C4048l6.f8366o.mo9758e(jSONReaderM9991A1, null, null, 0L);
                    if (jSONReaderM9991A1 != null) {
                        jSONReaderM9991A1.close();
                    }
                    return date;
                } finally {
                }
            }
        }
        if (length == 19) {
            epochSecond = m11233w(str, 0, C4281z.f8981f);
        } else if (length > 19) {
            epochSecond = m11232v(str, 0, length, C4281z.f8981f).toInstant().toEpochMilli();
        } else if (C4281z.m11265k(str)) {
            long j11 = Long.parseLong(str);
            if (length != 8 || j11 < 19700101 || j11 > 21000101) {
                epochSecond = j11;
            } else {
                int i11 = (int) j11;
                int i12 = i11 / 10000;
                int i13 = (i11 % 10000) / 100;
                int i14 = i11 % 100;
                if (i13 >= 1 && i13 <= 12) {
                    if (i14 <= (i13 != 2 ? (i13 == 4 || i13 == 6 || i13 == 9 || i13 == 11) ? 30 : 31 : ((i12 & 3) != 0 || (i12 % 100 == 0 && i12 % 400 != 0)) ? 28 : 29)) {
                        epochSecond = ZonedDateTime.ofLocal(LocalDateTime.of(i12, i13, i14, 0, 0, 0), C4281z.f8981f, null).toEpochSecond() * 1000;
                    }
                }
            }
        } else {
            ZoneId zoneId = str.charAt(length + (-1)) == 'Z' ? ZoneOffset.UTC : C4281z.f8981f;
            LocalDateTime localDateTimeM11222l = m11222l(str, 0, length);
            if (localDateTimeM11222l == null && "0000-00-00".equals(str)) {
                localDateTimeM11222l = LocalDateTime.of(1970, 1, 1, 0, 0, 0);
            }
            long epochSecond2 = ZonedDateTime.ofLocal(localDateTimeM11222l, zoneId, null).toEpochSecond();
            epochSecond = (epochSecond2 >= 0 || localDateTimeM11222l.getNano() <= 0) ? (r13 / 1000000) + (epochSecond2 * 1000) : (((epochSecond2 + 1) * 1000) + (r13 / 1000000)) - 1000;
        }
        return new Date(epochSecond);
    }

    /* renamed from: f */
    public static LocalDate m11216f(String str, int i11, int i12) {
        if (str == null || i12 == 0) {
            return null;
        }
        int i13 = i11 + i12;
        if (i13 > str.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        switch (i12) {
            case 8:
                return m11219i(str, i11);
            case 9:
                return m11220j(str, i11);
            case 10:
                return m11217g(str, i11);
            case 11:
                return m11218h(str, i11);
            default:
                String strSubstring2 = str.substring(i11, i13);
                if ("null".equals(strSubstring2)) {
                    return null;
                }
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
        }
    }

    /* renamed from: l */
    public static LocalDateTime m11222l(String str, int i11, int i12) {
        if (str == null || i12 == 0) {
            return null;
        }
        switch (i12) {
            case 4:
                if (str.regionMatches(0, "null", i11, i12)) {
                    return null;
                }
                String strSubstring = str.substring(i11, i12);
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
            case 5:
            case 6:
            case 7:
            case 13:
            case 15:
            default:
                return m11229s(str, i11, i12);
            case 8:
                LocalDate localDateM11219i = m11219i(str, i11);
                if (localDateM11219i == null) {
                    return null;
                }
                return LocalDateTime.of(localDateM11219i, LocalTime.MIN);
            case 9:
                LocalDate localDateM11220j = m11220j(str, i11);
                if (localDateM11220j == null) {
                    return null;
                }
                return LocalDateTime.of(localDateM11220j, LocalTime.MIN);
            case 10:
                LocalDate localDateM11217g = m11217g(str, i11);
                if (localDateM11217g == null) {
                    return null;
                }
                return LocalDateTime.of(localDateM11217g, LocalTime.MIN);
            case 11:
                return LocalDateTime.of(m11218h(str, i11), LocalTime.MIN);
            case 12:
                return m11223m(str, i11);
            case 14:
                return m11224n(str, i11);
            case 16:
                return m11225o(str, i11);
            case 17:
                return m11226p(str, i11);
            case 18:
                return m11227q(str, i11);
            case 19:
                return m11228r(str, i11);
        }
    }

    /* renamed from: u */
    public static ZonedDateTime m11231u(String str, int i11, int i12) {
        return m11232v(str, i11, i12, null);
    }

    /* renamed from: a */
    public static ZoneId m11211a(String str, ZoneId zoneId) {
        int iIndexOf;
        if (str == null) {
            return zoneId != null ? zoneId : C4281z.f8981f;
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
    public static long m11213c(ZoneId zoneId, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (zoneId == null) {
            zoneId = C4281z.f8981f;
        }
        if (zoneId != C4281z.f8983h && zoneId.getRules() != C4281z.f8984i) {
            if (zoneId == ZoneOffset.UTC || C41784a.f151568a.equals(zoneId.getId())) {
                return (m11236z(i11, i12, i13, i14, i15, i16) * 1000) + (i17 / 1000000);
            }
            long epochSecond = ZonedDateTime.ofLocal(LocalDateTime.of(LocalDate.of(i11, i12, i13), LocalTime.of(i14, i15, i16, i17)), zoneId, null).toEpochSecond();
            return (epochSecond >= 0 || i17 <= 0) ? (epochSecond * 1000) + (i17 / 1000000) : (((epochSecond + 1) * 1000) + (i17 / 1000000)) - 1000;
        }
        long jM11236z = m11236z(i11, i12, i13, i14, i15, i16);
        int i18 = C4281z.f8980e;
        if (jM11236z < 684900000) {
            if (jM11236z < 671598000) {
                if (jM11236z < 653450400) {
                    if (jM11236z < 640148400) {
                        if (jM11236z < 622000800) {
                            if (jM11236z < 608698800) {
                                if (jM11236z < 589946400) {
                                    if (jM11236z < 577249200) {
                                        if (jM11236z < 558496800) {
                                            if (jM11236z < 545194800) {
                                                if (jM11236z < 527047200) {
                                                    if (jM11236z < 515559600) {
                                                        if (jM11236z < -649987200) {
                                                            if (jM11236z < -652316400) {
                                                                if (jM11236z < -670636800) {
                                                                    if (jM11236z < -683852400) {
                                                                        if (jM11236z < -699580800) {
                                                                            if (jM11236z < -716857200) {
                                                                                if (jM11236z < -733795200) {
                                                                                    if (jM11236z < -745801200) {
                                                                                        if (jM11236z < -767836800) {
                                                                                            if (jM11236z < -881017200) {
                                                                                                if (jM11236z < -888796800) {
                                                                                                    if (jM11236z < -908838000) {
                                                                                                        if (jM11236z < -922060800) {
                                                                                                            if (jM11236z < -933634800) {
                                                                                                                if (jM11236z < -1585872000) {
                                                                                                                    if (jM11236z >= -1600642800) {
                                                                                                                        i18 = 32400;
                                                                                                                    } else if (jM11236z < -2177452800L) {
                                                                                                                        i18 = 29143;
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
        return ((jM11236z - i18) * 1000) + (i17 / 1000000);
    }

    /* renamed from: e */
    public static LocalDate m11215e(String str) {
        if (str == null) {
            return null;
        }
        return m11216f(str, 0, str.length());
    }

    /* renamed from: g */
    public static LocalDate m11217g(String str, int i11) {
        char c11;
        int i12 = i11 + 10;
        if (i12 > str.length()) {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11), 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        if ((cCharAt5 == '-' && cCharAt8 == '-') || (cCharAt5 == '/' && cCharAt8 == '/')) {
            cCharAt5 = cCharAt7;
            cCharAt8 = cCharAt9;
            cCharAt9 = cCharAt10;
            c11 = '0';
        } else if ((cCharAt3 == '.' && cCharAt6 == '.') || (cCharAt3 == '-' && cCharAt6 == '-')) {
            cCharAt6 = cCharAt4;
            cCharAt3 = cCharAt9;
            cCharAt4 = cCharAt10;
            c11 = '0';
            cCharAt9 = cCharAt2;
            cCharAt2 = cCharAt8;
            cCharAt8 = cCharAt;
            cCharAt = cCharAt7;
        } else if ((cCharAt5 == 24180 && cCharAt7 == 26376 && cCharAt10 == 26085) || (cCharAt5 == 45380 && cCharAt7 == 50900 && cCharAt10 == 51068)) {
            cCharAt5 = cCharAt6;
            c11 = '0';
            cCharAt6 = '0';
        } else {
            if ((cCharAt5 != 24180 || cCharAt8 != 26376 || cCharAt10 != 26085) && (cCharAt5 != 45380 || cCharAt8 != 50900 || cCharAt10 != 51068)) {
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input", str.substring(i11, i12), 0);
            }
            cCharAt5 = cCharAt7;
            c11 = '0';
            cCharAt8 = '0';
        }
        if (cCharAt < c11 || cCharAt > '9' || cCharAt2 < c11 || cCharAt2 > '9' || cCharAt3 < c11 || cCharAt3 > '9' || cCharAt4 < c11 || cCharAt4 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i12), 0);
        }
        int i13 = ((cCharAt - c11) * 1000) + ((cCharAt2 - c11) * 100) + ((cCharAt3 - c11) * 10) + (cCharAt4 - c11);
        if (cCharAt6 < c11 || cCharAt6 > '9' || cCharAt5 < c11 || cCharAt5 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i12), 0);
        }
        int i14 = ((cCharAt6 - c11) * 10) + (cCharAt5 - c11);
        if (cCharAt8 < c11 || cCharAt8 > '9' || cCharAt9 < c11 || cCharAt9 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i12), 0);
        }
        int i15 = ((cCharAt8 - c11) * 10) + (cCharAt9 - c11);
        if (i13 == 0 && i14 == 0 && i15 == 0) {
            return null;
        }
        return LocalDate.of(i13, i14, i15);
    }

    /* renamed from: h */
    public static LocalDate m11218h(String str, int i11) {
        int i12 = i11 + 11;
        if (i12 > str.length()) {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11), 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        char cCharAt11 = str.charAt(i11 + 10);
        if ((cCharAt5 != 24180 || cCharAt8 != 26376 || cCharAt11 != 26085) && (cCharAt5 != 45380 || cCharAt8 != 50900 || cCharAt11 != 51068)) {
            String strSubstring = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            String strSubstring2 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        int i13 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            String strSubstring3 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i14 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
            String strSubstring4 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        int i15 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
        if (i13 == 0 && i14 == 0 && i15 == 0) {
            return null;
        }
        return LocalDate.of(i13, i14, i15);
    }

    /* renamed from: i */
    public static LocalDate m11219i(String str, int i11) {
        int i12 = i11 + 8;
        if (i12 > str.length()) {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11), 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        if (cCharAt5 == '-' && cCharAt7 == '-') {
            cCharAt5 = '0';
            cCharAt7 = '0';
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            String strSubstring = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        int i13 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9') {
            String strSubstring2 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        int i14 = ((cCharAt5 - '0') * 10) + (cCharAt6 - '0');
        if (cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
            String strSubstring3 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i15 = ((cCharAt7 - '0') * 10) + (cCharAt8 - '0');
        if (i13 == 0 && i14 == 0 && i15 == 0) {
            return null;
        }
        return LocalDate.of(i13, i14, i15);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDate m11220j(String str, int i11) {
        int i12 = i11 + 9;
        if (i12 > str.length()) {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11), 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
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
                                String strSubstring = str.substring(i11, i12);
                                C4262o.m11170a();
                                throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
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
            String strSubstring2 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        int i13 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            String strSubstring3 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i14 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if (cCharAt8 < '0' || cCharAt8 > '9' || cCharAt9 < '0' || cCharAt9 > '9') {
            String strSubstring4 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        int i15 = ((cCharAt8 - '0') * 10) + (cCharAt9 - '0');
        if (i13 == 0 && i14 == 0 && i15 == 0) {
            return null;
        }
        return LocalDate.of(i13, i14, i15);
    }

    /* renamed from: k */
    public static LocalDateTime m11221k(String str) {
        if (str == null) {
            return null;
        }
        return m11222l(str, 0, str.length());
    }

    /* renamed from: m */
    public static LocalDateTime m11223m(String str, int i11) {
        String str2 = str;
        int i12 = i11 + 12;
        if (i12 > str2.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str2.charAt(i11 + 1);
        char cCharAt3 = str2.charAt(i11 + 2);
        char cCharAt4 = str2.charAt(i11 + 3);
        char cCharAt5 = str2.charAt(i11 + 4);
        char cCharAt6 = str2.charAt(i11 + 5);
        char cCharAt7 = str2.charAt(i11 + 6);
        char cCharAt8 = str2.charAt(i11 + 7);
        char cCharAt9 = str2.charAt(i11 + 8);
        char cCharAt10 = str2.charAt(i11 + 9);
        char cCharAt11 = str2.charAt(i11 + 10);
        char cCharAt12 = str2.charAt(i11 + 11);
        if (cCharAt >= '0') {
            if (cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i13 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9') {
                    String strSubstring2 = str.substring(i11, i12);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
                }
                int i14 = ((cCharAt5 - '0') * 10) + (cCharAt6 - '0');
                if (cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
                    String strSubstring3 = str.substring(i11, i12);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
                }
                int i15 = ((cCharAt7 - '0') * 10) + (cCharAt8 - '0');
                if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
                    String strSubstring4 = str.substring(i11, i12);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
                }
                int i16 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
                if (cCharAt11 < '0' || cCharAt11 > '9' || cCharAt12 < '0' || cCharAt12 > '9') {
                    String strSubstring5 = str.substring(i11, i12);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring5, strSubstring5, 0);
                }
                int i17 = ((cCharAt11 - '0') * 10) + (cCharAt12 - '0');
                if (i13 == 0 && i14 == 0 && i15 == 0 && i16 == 0 && i17 == 0) {
                    return null;
                }
                return LocalDateTime.of(i13, i14, i15, i16, i17, 0);
            }
            str2 = str;
        }
        String strSubstring6 = str2.substring(i11, i12);
        C4262o.m11170a();
        throw C4260n.m11168a("illegal input " + strSubstring6, strSubstring6, 0);
    }

    /* renamed from: n */
    public static LocalDateTime m11224n(String str, int i11) {
        String str2;
        int i12;
        String str3;
        int i13 = i11 + 14;
        if (i13 > str.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        char cCharAt11 = str.charAt(i11 + 10);
        char cCharAt12 = str.charAt(i11 + 11);
        char cCharAt13 = str.charAt(i11 + 12);
        char cCharAt14 = str.charAt(i11 + 13);
        if (cCharAt < '0') {
            str2 = str;
            i12 = i11;
            str3 = "illegal input ";
        } else {
            if (cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i14 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9') {
                    String strSubstring2 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
                }
                int i15 = ((cCharAt5 - '0') * 10) + (cCharAt6 - '0');
                if (cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
                    String strSubstring3 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
                }
                int i16 = ((cCharAt7 - '0') * 10) + (cCharAt8 - '0');
                if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
                    String strSubstring4 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
                }
                int i17 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
                if (cCharAt11 < '0' || cCharAt11 > '9' || cCharAt12 < '0' || cCharAt12 > '9') {
                    String strSubstring5 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring5, strSubstring5, 0);
                }
                int i18 = ((cCharAt11 - '0') * 10) + (cCharAt12 - '0');
                if (cCharAt13 >= '0' && cCharAt13 <= '9' && cCharAt14 >= '0' && cCharAt14 <= '9') {
                    return LocalDateTime.of(i14, i15, i16, i17, i18, ((cCharAt13 - '0') * 10) + (cCharAt14 - '0'));
                }
                String strSubstring6 = str.substring(i11, i13);
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input " + strSubstring6, strSubstring6, 0);
            }
            str2 = str;
            i12 = i11;
            str3 = "illegal input ";
            i13 = i13;
        }
        String strSubstring7 = str2.substring(i12, i13);
        C4262o.m11170a();
        throw C4260n.m11168a(str3 + strSubstring7, strSubstring7, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0207  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime m11225o(String str, int i11) {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        String str2;
        int i12;
        int i13 = i11 + 16;
        if (i13 > str.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        char cCharAt11 = str.charAt(i11 + 10);
        char cCharAt12 = str.charAt(i11 + 11);
        char cCharAt13 = str.charAt(i11 + 12);
        char cCharAt14 = str.charAt(i11 + 13);
        char cCharAt15 = str.charAt(i11 + 14);
        char cCharAt16 = str.charAt(i11 + 15);
        if (cCharAt5 == '-' && cCharAt8 == '-') {
            c11 = 'T';
            if ((cCharAt11 == 'T' || cCharAt11 == ' ') && cCharAt14 == ':') {
                cCharAt11 = cCharAt13;
                c16 = cCharAt15;
                c13 = cCharAt9;
                c12 = cCharAt12;
                cCharAt5 = cCharAt6;
                c14 = cCharAt7;
                cCharAt8 = cCharAt10;
                c18 = '0';
                c17 = '0';
                c15 = '0';
            }
            if (cCharAt >= c17) {
                str2 = str;
                i12 = i11;
            } else {
                if (cCharAt <= '9' && cCharAt2 >= c17 && cCharAt2 <= '9' && cCharAt3 >= c17 && cCharAt3 <= '9' && cCharAt4 >= c17 && cCharAt4 <= '9') {
                    int i14 = ((cCharAt - c17) * 1000) + ((cCharAt2 - c17) * 100) + ((cCharAt3 - c17) * 10) + (cCharAt4 - c17);
                    if (cCharAt5 < c17 || cCharAt5 > '9' || c14 < c17 || c14 > '9') {
                        String strSubstring2 = str.substring(i11, i13);
                        C4262o.m11170a();
                        throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
                    }
                    int i15 = ((cCharAt5 - c17) * 10) + (c14 - c17);
                    if (c13 < c17 || c13 > '9' || cCharAt8 < c17 || cCharAt8 > '9') {
                        String strSubstring3 = str.substring(i11, i13);
                        C4262o.m11170a();
                        throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
                    }
                    int i16 = ((c13 - c17) * 10) + (cCharAt8 - c17);
                    if (c12 < c17 || c12 > '9' || cCharAt11 < c17 || cCharAt11 > '9') {
                        String strSubstring4 = str.substring(i11, i13);
                        C4262o.m11170a();
                        throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
                    }
                    int i17 = ((c12 - c17) * 10) + (cCharAt11 - c17);
                    if (c16 < c17 || c16 > '9' || cCharAt16 < c17 || cCharAt16 > '9') {
                        String strSubstring5 = str.substring(i11, i13);
                        C4262o.m11170a();
                        throw C4260n.m11168a("illegal input " + strSubstring5, strSubstring5, 0);
                    }
                    int i18 = ((c16 - c17) * 10) + (cCharAt16 - c17);
                    if (c18 >= c17 && c18 <= '9' && c15 >= c17 && c15 <= '9') {
                        return LocalDateTime.of(i14, i15, i16, i17, i18, ((c18 - c17) * 10) + (c15 - c17));
                    }
                    String strSubstring6 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring6, strSubstring6, 0);
                }
                str2 = str;
                i12 = i11;
                i13 = i13;
            }
            String strSubstring7 = str2.substring(i12, i13);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring7, strSubstring7, 0);
        }
        c11 = 'T';
        if (cCharAt9 == c11 && cCharAt16 == 'Z') {
            cCharAt16 = cCharAt13;
            c18 = cCharAt14;
            c15 = cCharAt15;
            c16 = cCharAt12;
            c14 = cCharAt6;
            c13 = cCharAt7;
            c12 = cCharAt10;
            c17 = '0';
        } else {
            if (cCharAt5 != '-' || cCharAt8 != '-' || ((cCharAt11 != c11 && cCharAt11 != ' ') || cCharAt13 != ':' || cCharAt15 != ':')) {
                String strSubstring8 = str.substring(i11, i13);
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input " + strSubstring8, strSubstring8, 0);
            }
            c13 = cCharAt9;
            c15 = cCharAt16;
            cCharAt11 = cCharAt12;
            cCharAt5 = cCharAt6;
            cCharAt8 = cCharAt10;
            c18 = '0';
            c17 = '0';
            c16 = '0';
            c12 = '0';
            cCharAt16 = cCharAt14;
            c14 = cCharAt7;
        }
        if (cCharAt >= c17) {
        }
        String strSubstring72 = str2.substring(i12, i13);
        C4262o.m11170a();
        throw C4260n.m11168a("illegal input " + strSubstring72, strSubstring72, 0);
    }

    /* renamed from: p */
    public static LocalDateTime m11226p(String str, int i11) {
        char c11;
        char c12;
        char c13;
        char c14;
        String str2;
        int i12;
        int i13 = i11 + 17;
        if (i13 > str.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        char cCharAt11 = str.charAt(i11 + 10);
        char cCharAt12 = str.charAt(i11 + 11);
        char cCharAt13 = str.charAt(i11 + 12);
        char cCharAt14 = str.charAt(i11 + 13);
        char cCharAt15 = str.charAt(i11 + 14);
        char cCharAt16 = str.charAt(i11 + 15);
        char cCharAt17 = str.charAt(i11 + 16);
        if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == 'T' || cCharAt11 == ' ') && cCharAt14 == ':' && cCharAt17 == 'Z')) {
            c14 = cCharAt6;
            cCharAt11 = cCharAt13;
            cCharAt8 = cCharAt10;
            c12 = cCharAt16;
            c11 = '0';
            c13 = '0';
        } else {
            if (cCharAt5 != '-' || cCharAt7 != '-' || ((cCharAt9 != ' ' && cCharAt9 != 'T') || cCharAt12 != ':' || cCharAt15 != ':')) {
                String strSubstring2 = str.substring(i11, i13);
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
            }
            c11 = cCharAt17;
            c12 = cCharAt14;
            cCharAt7 = cCharAt6;
            cCharAt15 = cCharAt13;
            cCharAt12 = cCharAt10;
            c13 = cCharAt16;
            c14 = '0';
            cCharAt9 = '0';
        }
        if (cCharAt < '0') {
            str2 = str;
            i12 = i11;
        } else {
            if (cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i14 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (c14 < '0' || c14 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
                    String strSubstring3 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
                }
                int i15 = ((c14 - '0') * 10) + (cCharAt7 - '0');
                if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
                    String strSubstring4 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
                }
                int i16 = ((cCharAt9 - '0') * 10) + (cCharAt8 - '0');
                if (cCharAt12 < '0' || cCharAt12 > '9' || cCharAt11 < '0' || cCharAt11 > '9') {
                    String strSubstring5 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring5, strSubstring5, 0);
                }
                int i17 = ((cCharAt12 - '0') * 10) + (cCharAt11 - '0');
                if (cCharAt15 < '0' || cCharAt15 > '9' || c12 < '0' || c12 > '9') {
                    String strSubstring6 = str.substring(i11, i13);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring6, strSubstring6, 0);
                }
                int i18 = ((cCharAt15 - '0') * 10) + (c12 - '0');
                if (c13 >= '0' && c13 <= '9' && c11 >= '0' && c11 <= '9') {
                    return LocalDateTime.of(i14, i15, i16, i17, i18, ((c13 - '0') * 10) + (c11 - '0'));
                }
                String strSubstring7 = str.substring(i11, i13);
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input " + strSubstring7, strSubstring7, 0);
            }
            str2 = str;
            i12 = i11;
            i13 = i13;
        }
        String strSubstring8 = str2.substring(i12, i13);
        C4262o.m11170a();
        throw C4260n.m11168a("illegal input " + strSubstring8, strSubstring8, 0);
    }

    /* renamed from: q */
    public static LocalDateTime m11227q(String str, int i11) {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        int i12 = i11 + 18;
        if (i12 > str.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        char cCharAt11 = str.charAt(i11 + 10);
        char cCharAt12 = str.charAt(i11 + 11);
        char cCharAt13 = str.charAt(i11 + 12);
        char cCharAt14 = str.charAt(i11 + 13);
        char cCharAt15 = str.charAt(i11 + 14);
        char cCharAt16 = str.charAt(i11 + 15);
        char cCharAt17 = str.charAt(i11 + 16);
        char cCharAt18 = str.charAt(i11 + 17);
        if (cCharAt5 == '-' && cCharAt7 == '-' && ((cCharAt10 == ' ' || cCharAt10 == 'T') && cCharAt13 == ':' && cCharAt16 == ':')) {
            c14 = cCharAt14;
            cCharAt13 = cCharAt12;
            cCharAt7 = cCharAt6;
            c12 = cCharAt9;
            c11 = cCharAt15;
            c15 = '0';
            c13 = '0';
        } else if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt10 == ' ' || cCharAt10 == 'T') && cCharAt13 == ':' && cCharAt16 == ':')) {
            c14 = cCharAt14;
            cCharAt13 = cCharAt12;
            c13 = cCharAt6;
            c12 = cCharAt9;
            c11 = cCharAt15;
            c15 = '0';
            cCharAt8 = '0';
        } else if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == ' ' || cCharAt11 == 'T') && cCharAt13 == ':' && cCharAt16 == ':')) {
            c14 = cCharAt14;
            c12 = cCharAt10;
            cCharAt13 = cCharAt12;
            c13 = cCharAt6;
            cCharAt8 = cCharAt9;
            c11 = cCharAt15;
            c15 = '0';
            cCharAt11 = '0';
        } else {
            if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == ' ' || cCharAt11 == 'T') && cCharAt14 == ':' && cCharAt16 == ':')) {
                c12 = cCharAt10;
                cCharAt11 = cCharAt12;
                c13 = cCharAt6;
                cCharAt8 = cCharAt9;
                c11 = cCharAt15;
                c14 = '0';
            } else {
                if (cCharAt5 != '-' || cCharAt8 != '-' || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':')) {
                    String strSubstring2 = str.substring(i11, i12);
                    C4262o.m11170a();
                    throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
                }
                c11 = cCharAt16;
                c12 = cCharAt10;
                cCharAt11 = cCharAt12;
                c13 = cCharAt6;
                cCharAt8 = cCharAt9;
                c14 = cCharAt15;
                cCharAt17 = '0';
            }
            c15 = '0';
        }
        if (cCharAt < c15 || cCharAt > '9' || cCharAt2 < c15 || cCharAt2 > '9' || cCharAt3 < c15 || cCharAt3 > '9' || cCharAt4 < c15 || cCharAt4 > '9') {
            String strSubstring3 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
        }
        int i13 = ((cCharAt - c15) * 1000) + ((cCharAt2 - c15) * 100) + ((cCharAt3 - c15) * 10) + (cCharAt4 - c15);
        if (c13 < c15 || c13 > '9' || cCharAt7 < c15 || cCharAt7 > '9') {
            String strSubstring4 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        int i14 = ((c13 - c15) * 10) + (cCharAt7 - c15);
        if (cCharAt8 < c15 || cCharAt8 > '9' || c12 < c15 || c12 > '9') {
            String strSubstring5 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring5, strSubstring5, 0);
        }
        int i15 = ((cCharAt8 - c15) * 10) + (c12 - c15);
        if (cCharAt11 < c15 || cCharAt11 > '9' || cCharAt13 < c15 || cCharAt13 > '9') {
            String strSubstring6 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring6, strSubstring6, 0);
        }
        int i16 = ((cCharAt11 - c15) * 10) + (cCharAt13 - c15);
        if (c14 < c15 || c14 > '9' || c11 < c15 || c11 > '9') {
            String strSubstring7 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring7, strSubstring7, 0);
        }
        int i17 = ((c14 - c15) * 10) + (c11 - c15);
        if (cCharAt17 >= c15 && cCharAt17 <= '9' && cCharAt18 >= c15 && cCharAt18 <= '9') {
            return LocalDateTime.of(i13, i14, i15, i16, i17, ((cCharAt17 - c15) * 10) + (cCharAt18 - c15));
        }
        String strSubstring8 = str.substring(i11, i12);
        C4262o.m11170a();
        throw C4260n.m11168a("illegal input " + strSubstring8, strSubstring8, 0);
    }

    /* renamed from: r */
    public static LocalDateTime m11228r(String str, int i11) {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        int i12 = i11 + 19;
        if (i12 > str.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        char cCharAt11 = str.charAt(i11 + 10);
        char cCharAt12 = str.charAt(i11 + 11);
        char cCharAt13 = str.charAt(i11 + 12);
        char cCharAt14 = str.charAt(i11 + 13);
        char c17 = cCharAt;
        char cCharAt15 = str.charAt(i11 + 14);
        char cCharAt16 = str.charAt(i11 + 15);
        char cCharAt17 = str.charAt(i11 + 16);
        char c18 = cCharAt2;
        char cCharAt18 = str.charAt(i11 + 17);
        char cCharAt19 = str.charAt(i11 + 18);
        if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == ' ' || cCharAt11 == 'T') && cCharAt14 == ':' && cCharAt17 == ':')) {
            c13 = cCharAt3;
            c14 = cCharAt4;
            c11 = cCharAt6;
            c12 = cCharAt7;
            c15 = cCharAt9;
            c16 = cCharAt10;
        } else {
            char c19 = '/';
            if (cCharAt5 == '/' && cCharAt8 == '/') {
                if ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':') {
                    c19 = '/';
                }
                c13 = cCharAt3;
                c14 = cCharAt4;
                c11 = cCharAt6;
                c12 = cCharAt7;
                c15 = cCharAt9;
                c16 = cCharAt10;
            }
            if (cCharAt3 != c19 || cCharAt6 != c19 || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':')) {
                String strSubstring2 = str.substring(i11, i12);
                C4262o.m11170a();
                throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
            }
            c11 = cCharAt4;
            c12 = cCharAt5;
            c13 = cCharAt9;
            c14 = cCharAt10;
            c15 = c17;
            c16 = c18;
            c17 = cCharAt7;
            c18 = cCharAt8;
        }
        LocalDateTime localDateTimeM11212b = m11212b(c17, c18, c13, c14, c11, c12, c15, c16, cCharAt12, cCharAt13, cCharAt15, cCharAt16, cCharAt18, cCharAt19, '0', '0', '0', '0', '0', '0', '0', '0', '0');
        if (localDateTimeM11212b != null) {
            return localDateTimeM11212b;
        }
        String strSubstring3 = str.substring(i11, i12);
        C4262o.m11170a();
        throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
    }

    /* renamed from: s */
    public static LocalDateTime m11229s(String str, int i11, int i12) {
        char cCharAt;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        char cCharAt7;
        char cCharAt8;
        char cCharAt9;
        char c19;
        char cCharAt10;
        char cCharAt11;
        if (str == null || i12 == 0) {
            return null;
        }
        if (i12 < 21 || i12 > 29) {
            String strSubstring = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt12 = str.charAt(i11);
        char cCharAt13 = str.charAt(i11 + 1);
        char cCharAt14 = str.charAt(i11 + 2);
        char cCharAt15 = str.charAt(i11 + 3);
        char cCharAt16 = str.charAt(i11 + 4);
        char cCharAt17 = str.charAt(i11 + 5);
        char cCharAt18 = str.charAt(i11 + 6);
        char cCharAt19 = str.charAt(i11 + 7);
        char cCharAt20 = str.charAt(i11 + 8);
        char cCharAt21 = str.charAt(i11 + 9);
        char cCharAt22 = str.charAt(i11 + 10);
        char cCharAt23 = str.charAt(i11 + 11);
        char cCharAt24 = str.charAt(i11 + 12);
        char cCharAt25 = str.charAt(i11 + 13);
        char cCharAt26 = str.charAt(i11 + 14);
        char cCharAt27 = str.charAt(i11 + 15);
        char cCharAt28 = str.charAt(i11 + 16);
        char cCharAt29 = str.charAt(i11 + 17);
        char cCharAt30 = str.charAt(i11 + 18);
        char cCharAt31 = str.charAt(i11 + 19);
        char cCharAt32 = '0';
        switch (i12) {
            case 21:
                cCharAt = str.charAt(i11 + 20);
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c14 = cCharAt12;
                c15 = cCharAt26;
                c16 = cCharAt29;
                c17 = cCharAt30;
                c18 = cCharAt14;
                cCharAt2 = '0';
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                break;
            case 22:
                char cCharAt33 = str.charAt(i11 + 20);
                cCharAt32 = str.charAt(i11 + 21);
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c14 = cCharAt12;
                c15 = cCharAt26;
                c16 = cCharAt29;
                c17 = cCharAt30;
                c18 = cCharAt14;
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
                cCharAt9 = str.charAt(i11 + 20);
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c14 = cCharAt12;
                c15 = cCharAt26;
                c16 = cCharAt29;
                c17 = cCharAt30;
                c18 = cCharAt14;
                cCharAt32 = str.charAt(i11 + 21);
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt2 = str.charAt(i11 + 22);
                cCharAt = cCharAt9;
                cCharAt5 = '0';
                break;
            case 24:
                cCharAt9 = str.charAt(i11 + 20);
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c14 = cCharAt12;
                c15 = cCharAt26;
                c16 = cCharAt29;
                c17 = cCharAt30;
                c18 = cCharAt14;
                cCharAt32 = str.charAt(i11 + 21);
                cCharAt2 = str.charAt(i11 + 22);
                cCharAt4 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt3 = str.charAt(i11 + 23);
                cCharAt = cCharAt9;
                cCharAt5 = '0';
                break;
            case 25:
                char cCharAt34 = str.charAt(i11 + 20);
                char cCharAt35 = str.charAt(i11 + 21);
                char cCharAt36 = str.charAt(i11 + 22);
                char cCharAt37 = str.charAt(i11 + 23);
                cCharAt8 = str.charAt(i11 + 24);
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c14 = cCharAt12;
                c15 = cCharAt26;
                c16 = cCharAt29;
                c17 = cCharAt30;
                cCharAt = cCharAt34;
                cCharAt32 = cCharAt35;
                cCharAt2 = cCharAt36;
                cCharAt3 = cCharAt37;
                cCharAt5 = '0';
                cCharAt6 = '0';
                cCharAt7 = '0';
                c18 = cCharAt14;
                cCharAt4 = '0';
                break;
            case 26:
                cCharAt9 = str.charAt(i11 + 20);
                char cCharAt38 = str.charAt(i11 + 21);
                char cCharAt39 = str.charAt(i11 + 22);
                char cCharAt40 = str.charAt(i11 + 23);
                cCharAt8 = str.charAt(i11 + 24);
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c14 = cCharAt12;
                c15 = cCharAt26;
                c16 = cCharAt29;
                c17 = cCharAt30;
                cCharAt32 = cCharAt38;
                cCharAt2 = cCharAt39;
                cCharAt3 = cCharAt40;
                cCharAt6 = '0';
                cCharAt7 = '0';
                c18 = cCharAt14;
                cCharAt4 = str.charAt(i11 + 25);
                cCharAt = cCharAt9;
                cCharAt5 = '0';
                break;
            case 27:
                c19 = cCharAt14;
                char cCharAt41 = str.charAt(i11 + 20);
                char cCharAt42 = str.charAt(i11 + 21);
                cCharAt10 = str.charAt(i11 + 22);
                char cCharAt43 = str.charAt(i11 + 23);
                cCharAt8 = str.charAt(i11 + 24);
                cCharAt11 = str.charAt(i11 + 25);
                cCharAt5 = str.charAt(i11 + 26);
                cCharAt = cCharAt41;
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c15 = cCharAt26;
                c17 = cCharAt30;
                cCharAt32 = cCharAt42;
                cCharAt3 = cCharAt43;
                cCharAt6 = '0';
                c18 = c19;
                cCharAt4 = cCharAt11;
                c14 = cCharAt12;
                c16 = cCharAt29;
                cCharAt2 = cCharAt10;
                cCharAt7 = '0';
                break;
            case 28:
                c19 = cCharAt14;
                char cCharAt44 = str.charAt(i11 + 20);
                char cCharAt45 = str.charAt(i11 + 21);
                cCharAt10 = str.charAt(i11 + 22);
                char cCharAt46 = str.charAt(i11 + 23);
                cCharAt8 = str.charAt(i11 + 24);
                cCharAt11 = str.charAt(i11 + 25);
                char cCharAt47 = str.charAt(i11 + 26);
                cCharAt32 = cCharAt45;
                cCharAt6 = str.charAt(i11 + 27);
                cCharAt = cCharAt44;
                cCharAt5 = cCharAt47;
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c15 = cCharAt26;
                c17 = cCharAt30;
                cCharAt3 = cCharAt46;
                c18 = c19;
                cCharAt4 = cCharAt11;
                c14 = cCharAt12;
                c16 = cCharAt29;
                cCharAt2 = cCharAt10;
                cCharAt7 = '0';
                break;
            default:
                char cCharAt48 = str.charAt(i11 + 20);
                char cCharAt49 = str.charAt(i11 + 21);
                char cCharAt50 = str.charAt(i11 + 22);
                char cCharAt51 = str.charAt(i11 + 23);
                char cCharAt52 = str.charAt(i11 + 24);
                char cCharAt53 = str.charAt(i11 + 25);
                char cCharAt54 = str.charAt(i11 + 26);
                char cCharAt55 = str.charAt(i11 + 27);
                cCharAt7 = str.charAt(i11 + 28);
                cCharAt = cCharAt48;
                cCharAt32 = cCharAt49;
                cCharAt5 = cCharAt54;
                c14 = cCharAt12;
                c16 = cCharAt29;
                cCharAt2 = cCharAt50;
                cCharAt6 = cCharAt55;
                c11 = cCharAt20;
                c12 = cCharAt21;
                c13 = cCharAt23;
                c15 = cCharAt26;
                c17 = cCharAt30;
                cCharAt3 = cCharAt51;
                c18 = cCharAt14;
                cCharAt4 = cCharAt53;
                cCharAt8 = cCharAt52;
                break;
        }
        if (cCharAt16 != '-' || cCharAt19 != '-' || ((cCharAt22 != ' ' && cCharAt22 != 'T') || cCharAt25 != ':' || cCharAt28 != ':' || cCharAt31 != '.')) {
            String strSubstring2 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, i11);
        }
        char c21 = cCharAt;
        LocalDateTime localDateTimeM11212b = m11212b(c14, cCharAt13, c18, cCharAt15, cCharAt17, cCharAt18, c11, c12, c13, cCharAt24, c15, cCharAt27, c16, c17, c21, cCharAt32, cCharAt2, cCharAt3, cCharAt8, cCharAt4, cCharAt5, cCharAt6, cCharAt7);
        if (localDateTimeM11212b != null) {
            return localDateTimeM11212b;
        }
        String strSubstring3 = str.substring(i11, i12);
        C4262o.m11170a();
        throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, i11);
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
    public static ZonedDateTime m11232v(String str, int i11, int i12, ZoneId zoneId) {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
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
        char c16;
        char c17;
        char c18;
        char c19;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25;
        char c26;
        char c27;
        char c28;
        char c29;
        int i13;
        boolean z11;
        char c31;
        char c32;
        char c33;
        char c34;
        char c35;
        char c36;
        char c37;
        char c38;
        char c39;
        char c41;
        char c42;
        char c43;
        char c44;
        char c45;
        char c46;
        char c47;
        char c48;
        char c49;
        char c51;
        char c52;
        char c53;
        char c54;
        char c55;
        String strSubstring;
        ZoneId zoneId2;
        ZoneId zoneIdM11211a;
        if (str == null || i12 == 0) {
            return null;
        }
        if (i12 < 19) {
            String strSubstring2 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring2, strSubstring2, 0);
        }
        char cCharAt14 = str.charAt(i11);
        char cCharAt15 = str.charAt(i11 + 1);
        char cCharAt16 = str.charAt(i11 + 2);
        char cCharAt17 = str.charAt(i11 + 3);
        char cCharAt18 = str.charAt(i11 + 4);
        char cCharAt19 = str.charAt(i11 + 5);
        char cCharAt20 = str.charAt(i11 + 6);
        char cCharAt21 = str.charAt(i11 + 7);
        char cCharAt22 = str.charAt(i11 + 8);
        char cCharAt23 = str.charAt(i11 + 9);
        char cCharAt24 = str.charAt(i11 + 10);
        char cCharAt25 = str.charAt(i11 + 11);
        char cCharAt26 = str.charAt(i11 + 12);
        char cCharAt27 = str.charAt(i11 + 13);
        char cCharAt28 = str.charAt(i11 + 14);
        char cCharAt29 = str.charAt(i11 + 15);
        char cCharAt30 = str.charAt(i11 + 16);
        char cCharAt31 = str.charAt(i11 + 17);
        char cCharAt32 = str.charAt(i11 + 18);
        char cCharAt33 = i12 == 19 ? C34207e.f129636e : str.charAt(i11 + 19);
        char c56 = '0';
        switch (i12) {
            case 19:
            case 20:
                c11 = cCharAt32;
                c12 = cCharAt19;
                c13 = cCharAt20;
                c14 = cCharAt22;
                c15 = cCharAt23;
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
                c11 = cCharAt32;
                cCharAt6 = str.charAt(i11 + 20);
                c12 = cCharAt19;
                c13 = cCharAt20;
                c14 = cCharAt22;
                c15 = cCharAt23;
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
                c11 = cCharAt32;
                char cCharAt34 = str.charAt(i11 + 20);
                cCharAt = str.charAt(i11 + 21);
                c13 = cCharAt20;
                c14 = cCharAt22;
                c15 = cCharAt23;
                cCharAt6 = cCharAt34;
                cCharAt3 = '0';
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c12 = cCharAt19;
                cCharAt2 = '0';
                break;
            case 23:
                c11 = cCharAt32;
                char cCharAt35 = str.charAt(i11 + 20);
                char cCharAt36 = str.charAt(i11 + 21);
                c14 = cCharAt22;
                c15 = cCharAt23;
                cCharAt6 = cCharAt35;
                cCharAt4 = '0';
                cCharAt5 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c12 = cCharAt19;
                cCharAt2 = str.charAt(i11 + 22);
                cCharAt = cCharAt36;
                c13 = cCharAt20;
                cCharAt3 = '0';
                break;
            case 24:
                c11 = cCharAt32;
                char cCharAt37 = str.charAt(i11 + 20);
                char cCharAt38 = str.charAt(i11 + 21);
                char cCharAt39 = str.charAt(i11 + 22);
                cCharAt3 = str.charAt(i11 + 23);
                cCharAt = cCharAt38;
                c13 = cCharAt20;
                c15 = cCharAt23;
                cCharAt6 = cCharAt37;
                cCharAt5 = '0';
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c12 = cCharAt19;
                cCharAt2 = cCharAt39;
                c14 = cCharAt22;
                cCharAt4 = '0';
                break;
            case 25:
                c11 = cCharAt32;
                char cCharAt40 = str.charAt(i11 + 20);
                char cCharAt41 = str.charAt(i11 + 21);
                char cCharAt42 = str.charAt(i11 + 22);
                char cCharAt43 = str.charAt(i11 + 23);
                cCharAt6 = cCharAt40;
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                c12 = cCharAt19;
                cCharAt2 = cCharAt42;
                c14 = cCharAt22;
                cCharAt4 = str.charAt(i11 + 24);
                cCharAt = cCharAt41;
                c13 = cCharAt20;
                cCharAt3 = cCharAt43;
                c15 = cCharAt23;
                cCharAt5 = '0';
                break;
            case 26:
                c11 = cCharAt32;
                char cCharAt44 = str.charAt(i11 + 20);
                char cCharAt45 = str.charAt(i11 + 21);
                char cCharAt46 = str.charAt(i11 + 22);
                char cCharAt47 = str.charAt(i11 + 23);
                char cCharAt48 = str.charAt(i11 + 24);
                cCharAt5 = str.charAt(i11 + 25);
                cCharAt = cCharAt45;
                c13 = cCharAt20;
                cCharAt3 = cCharAt47;
                c15 = cCharAt23;
                c12 = cCharAt19;
                cCharAt2 = cCharAt46;
                c14 = cCharAt22;
                cCharAt4 = cCharAt48;
                cCharAt6 = cCharAt44;
                cCharAt7 = '0';
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                break;
            case 27:
                c11 = cCharAt32;
                char cCharAt49 = str.charAt(i11 + 20);
                char cCharAt50 = str.charAt(i11 + 21);
                char cCharAt51 = str.charAt(i11 + 22);
                char cCharAt52 = str.charAt(i11 + 23);
                char cCharAt53 = str.charAt(i11 + 24);
                char cCharAt54 = str.charAt(i11 + 25);
                cCharAt7 = str.charAt(i11 + 26);
                cCharAt = cCharAt50;
                c13 = cCharAt20;
                cCharAt3 = cCharAt52;
                c15 = cCharAt23;
                cCharAt5 = cCharAt54;
                c12 = cCharAt19;
                cCharAt2 = cCharAt51;
                c14 = cCharAt22;
                cCharAt4 = cCharAt53;
                cCharAt6 = cCharAt49;
                cCharAt8 = '0';
                cCharAt9 = '0';
                cCharAt10 = 0;
                break;
            case 28:
                c11 = cCharAt32;
                char cCharAt55 = str.charAt(i11 + 20);
                char cCharAt56 = str.charAt(i11 + 21);
                char cCharAt57 = str.charAt(i11 + 22);
                cCharAt11 = str.charAt(i11 + 23);
                char cCharAt58 = str.charAt(i11 + 24);
                cCharAt12 = str.charAt(i11 + 25);
                cCharAt13 = str.charAt(i11 + 26);
                c12 = cCharAt19;
                cCharAt2 = cCharAt57;
                c14 = cCharAt22;
                cCharAt4 = cCharAt58;
                cCharAt6 = cCharAt55;
                cCharAt8 = str.charAt(i11 + 27);
                cCharAt = cCharAt56;
                cCharAt9 = '0';
                cCharAt10 = 0;
                c13 = cCharAt20;
                cCharAt3 = cCharAt11;
                c15 = cCharAt23;
                cCharAt5 = cCharAt12;
                cCharAt7 = cCharAt13;
                break;
            case 29:
                c11 = cCharAt32;
                char cCharAt59 = str.charAt(i11 + 20);
                char cCharAt60 = str.charAt(i11 + 21);
                char cCharAt61 = str.charAt(i11 + 22);
                cCharAt11 = str.charAt(i11 + 23);
                char cCharAt62 = str.charAt(i11 + 24);
                cCharAt12 = str.charAt(i11 + 25);
                cCharAt13 = str.charAt(i11 + 26);
                char cCharAt63 = str.charAt(i11 + 27);
                c12 = cCharAt19;
                cCharAt2 = cCharAt61;
                c14 = cCharAt22;
                cCharAt4 = cCharAt62;
                cCharAt6 = cCharAt59;
                cCharAt9 = str.charAt(i11 + 28);
                cCharAt = cCharAt60;
                cCharAt8 = cCharAt63;
                cCharAt10 = 0;
                c13 = cCharAt20;
                cCharAt3 = cCharAt11;
                c15 = cCharAt23;
                cCharAt5 = cCharAt12;
                cCharAt7 = cCharAt13;
                break;
            default:
                c11 = cCharAt32;
                char cCharAt64 = str.charAt(i11 + 20);
                char cCharAt65 = str.charAt(i11 + 21);
                char cCharAt66 = str.charAt(i11 + 22);
                cCharAt11 = str.charAt(i11 + 23);
                char cCharAt67 = str.charAt(i11 + 24);
                cCharAt12 = str.charAt(i11 + 25);
                cCharAt13 = str.charAt(i11 + 26);
                char cCharAt68 = str.charAt(i11 + 27);
                char cCharAt69 = str.charAt(i11 + 28);
                c12 = cCharAt19;
                cCharAt2 = cCharAt66;
                c14 = cCharAt22;
                cCharAt4 = cCharAt67;
                cCharAt6 = cCharAt64;
                cCharAt10 = str.charAt(i11 + 29);
                cCharAt = cCharAt65;
                cCharAt8 = cCharAt68;
                cCharAt9 = cCharAt69;
                c13 = cCharAt20;
                cCharAt3 = cCharAt11;
                c15 = cCharAt23;
                cCharAt5 = cCharAt12;
                cCharAt7 = cCharAt13;
                break;
        }
        char c57 = '-';
        if (cCharAt18 == '-' && cCharAt21 == '-') {
            if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && (cCharAt33 == '[' || cCharAt33 == 'Z' || cCharAt33 == '+' || cCharAt33 == '-' || cCharAt33 == ' ')) {
                c39 = cCharAt25;
                c24 = cCharAt28;
                c35 = cCharAt26;
                c29 = cCharAt14;
                c28 = cCharAt15;
                c36 = cCharAt29;
                c42 = cCharAt17;
                c23 = c11;
                c27 = c12;
                c44 = c13;
                c26 = c14;
                c25 = c15;
                z11 = false;
                i13 = 19;
                c38 = '0';
                c43 = '0';
                c33 = '0';
                c34 = '0';
                c45 = '0';
                c22 = '0';
                c31 = '0';
                c32 = cCharAt31;
                c37 = cCharAt16;
                c41 = '0';
            } else {
                c57 = '-';
                if (cCharAt18 != c57) {
                    if (cCharAt18 != '-') {
                    }
                    c16 = '-';
                    if (cCharAt18 == '-') {
                        if (cCharAt18 == c16) {
                        }
                    }
                }
            }
        } else if (cCharAt18 != c57 && cCharAt21 == c57 && cCharAt24 == ' ' && cCharAt25 == ' ' && cCharAt28 == ':' && cCharAt31 == ':' && i12 == 20) {
            c35 = cCharAt27;
            c39 = cCharAt26;
            c29 = cCharAt14;
            c24 = cCharAt29;
            c37 = cCharAt16;
            c42 = cCharAt17;
            c32 = c11;
            c27 = c12;
            c44 = c13;
            c26 = c14;
            c25 = c15;
            z11 = false;
            i13 = 20;
            c38 = '0';
            c41 = '0';
            c43 = '0';
            c33 = '0';
            c34 = '0';
            c45 = '0';
            c22 = '0';
            c31 = '0';
            c36 = cCharAt30;
            c28 = cCharAt15;
            c23 = cCharAt33;
        } else if (cCharAt18 != '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.' && (i12 == 21 || cCharAt == '[' || cCharAt == '+' || cCharAt == '-' || cCharAt == 'Z'))) {
            z11 = cCharAt == '|';
            c39 = cCharAt25;
            c24 = cCharAt28;
            c35 = cCharAt26;
            c29 = cCharAt14;
            c28 = cCharAt15;
            c36 = cCharAt29;
            c42 = cCharAt17;
            c23 = c11;
            c27 = c12;
            c44 = c13;
            c26 = c14;
            c25 = c15;
            c38 = cCharAt6;
            i13 = 21;
            c43 = '0';
            c33 = '0';
            c34 = '0';
            c45 = '0';
            c22 = '0';
            c31 = '0';
            c32 = cCharAt31;
            c37 = cCharAt16;
            c41 = '0';
        } else {
            c16 = '-';
            if (cCharAt18 == '-' || cCharAt21 != '-') {
                if (cCharAt18 == c16 && cCharAt21 == c16) {
                    if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == 'Z' && cCharAt31 == '[' && i12 == 22 && cCharAt == ']') {
                        i13 = 17;
                        c39 = cCharAt25;
                        c24 = cCharAt28;
                        c35 = cCharAt26;
                        c29 = cCharAt14;
                        c28 = cCharAt15;
                        c36 = cCharAt29;
                        c37 = cCharAt16;
                        c42 = cCharAt17;
                        c27 = c12;
                        c44 = c13;
                        c26 = c14;
                        c25 = c15;
                        z11 = true;
                        c32 = '0';
                        c23 = '0';
                        c38 = '0';
                        c41 = '0';
                        c43 = '0';
                        c33 = '0';
                        c34 = '0';
                        c45 = '0';
                        c22 = '0';
                        c31 = '0';
                    } else {
                        c16 = '-';
                        if (cCharAt18 == c16) {
                            if (cCharAt18 == c16) {
                            }
                            if (cCharAt18 != c16) {
                            }
                        }
                    }
                } else if (cCharAt18 == c16 && cCharAt21 == c16) {
                    if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.') {
                        if (i12 == 23 || cCharAt3 == '[') {
                            c55 = '|';
                            z11 = cCharAt3 != c55;
                            c39 = cCharAt25;
                            c24 = cCharAt28;
                            c35 = cCharAt26;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c36 = cCharAt29;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            c38 = cCharAt6;
                            i13 = 23;
                            c33 = '0';
                            c34 = '0';
                            c22 = '0';
                            c31 = '0';
                            c32 = cCharAt31;
                            c37 = cCharAt16;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = '0';
                        } else {
                            c55 = '|';
                            if (cCharAt3 != '|') {
                                if (cCharAt3 != '+') {
                                    if (cCharAt3 != '-') {
                                    }
                                }
                                c55 = '|';
                            }
                            if (cCharAt3 != c55) {
                            }
                            c39 = cCharAt25;
                            c24 = cCharAt28;
                            c35 = cCharAt26;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c36 = cCharAt29;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            c38 = cCharAt6;
                            i13 = 23;
                            c33 = '0';
                            c34 = '0';
                            c22 = '0';
                            c31 = '0';
                            c32 = cCharAt31;
                            c37 = cCharAt16;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = '0';
                        }
                    }
                    c16 = '-';
                    if (cCharAt18 == c16) {
                        if (cCharAt24 != ' ') {
                            if (i12 == 24) {
                                c54 = '|';
                                if (cCharAt4 == c54) {
                                }
                                c39 = cCharAt25;
                                c24 = cCharAt28;
                                c56 = cCharAt3;
                                c35 = cCharAt26;
                                c29 = cCharAt14;
                                c28 = cCharAt15;
                                c36 = cCharAt29;
                                c23 = c11;
                                c27 = c12;
                                c26 = c14;
                                c25 = c15;
                                c38 = cCharAt6;
                                i13 = 24;
                                c33 = '0';
                                c34 = '0';
                                c22 = '0';
                                c31 = '0';
                                c32 = cCharAt31;
                                c37 = cCharAt16;
                                c41 = cCharAt;
                                c42 = cCharAt17;
                                c43 = cCharAt2;
                                c44 = c13;
                                c45 = '0';
                            }
                        } else if (i12 == 24) {
                        }
                    }
                    if (cCharAt18 != c16) {
                        if (cCharAt18 == c16) {
                        }
                    }
                } else {
                    if (cCharAt18 == c16 && cCharAt21 == c16) {
                        if ((cCharAt24 != ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.') {
                            if (i12 == 24 || cCharAt4 == '[') {
                                c54 = '|';
                                z11 = cCharAt4 == c54;
                                c39 = cCharAt25;
                                c24 = cCharAt28;
                                c56 = cCharAt3;
                                c35 = cCharAt26;
                                c29 = cCharAt14;
                                c28 = cCharAt15;
                                c36 = cCharAt29;
                                c23 = c11;
                                c27 = c12;
                                c26 = c14;
                                c25 = c15;
                                c38 = cCharAt6;
                                i13 = 24;
                                c33 = '0';
                                c34 = '0';
                                c22 = '0';
                                c31 = '0';
                                c32 = cCharAt31;
                                c37 = cCharAt16;
                                c41 = cCharAt;
                                c42 = cCharAt17;
                                c43 = cCharAt2;
                                c44 = c13;
                                c45 = '0';
                            } else {
                                c54 = '|';
                                if (cCharAt4 != '|') {
                                    if (cCharAt4 != '+') {
                                        if (cCharAt4 != '-') {
                                        }
                                    }
                                    c54 = '|';
                                }
                                if (cCharAt4 == c54) {
                                }
                                c39 = cCharAt25;
                                c24 = cCharAt28;
                                c56 = cCharAt3;
                                c35 = cCharAt26;
                                c29 = cCharAt14;
                                c28 = cCharAt15;
                                c36 = cCharAt29;
                                c23 = c11;
                                c27 = c12;
                                c26 = c14;
                                c25 = c15;
                                c38 = cCharAt6;
                                i13 = 24;
                                c33 = '0';
                                c34 = '0';
                                c22 = '0';
                                c31 = '0';
                                c32 = cCharAt31;
                                c37 = cCharAt16;
                                c41 = cCharAt;
                                c42 = cCharAt17;
                                c43 = cCharAt2;
                                c44 = c13;
                                c45 = '0';
                            }
                        }
                        c16 = '-';
                    }
                    if (cCharAt18 != c16 || cCharAt21 != c16) {
                        if (cCharAt18 == c16 && cCharAt21 == c16 && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            if (i12 != 26) {
                                c17 = cCharAt7;
                                c18 = cCharAt25;
                                if (c17 != '[') {
                                    c52 = '|';
                                    if (c17 != '|') {
                                        if (c17 != '+') {
                                            if (c17 != '-') {
                                            }
                                        }
                                    }
                                    z11 = c17 != c52;
                                    c24 = cCharAt28;
                                    c56 = cCharAt3;
                                    c29 = cCharAt14;
                                    c28 = cCharAt15;
                                    c23 = c11;
                                    c27 = c12;
                                    c26 = c14;
                                    c25 = c15;
                                    i13 = 26;
                                    c22 = '0';
                                    c31 = '0';
                                    c32 = cCharAt31;
                                    c33 = cCharAt4;
                                    c34 = cCharAt5;
                                    c35 = cCharAt26;
                                    c36 = cCharAt29;
                                    c37 = cCharAt16;
                                    c38 = cCharAt6;
                                    c39 = c18;
                                    c41 = cCharAt;
                                    c42 = cCharAt17;
                                    c43 = cCharAt2;
                                    c44 = c13;
                                    c45 = '0';
                                }
                            } else {
                                c17 = cCharAt7;
                                c18 = cCharAt25;
                            }
                            c52 = '|';
                            if (c17 != c52) {
                            }
                            c24 = cCharAt28;
                            c56 = cCharAt3;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            i13 = 26;
                            c22 = '0';
                            c31 = '0';
                            c32 = cCharAt31;
                            c33 = cCharAt4;
                            c34 = cCharAt5;
                            c35 = cCharAt26;
                            c36 = cCharAt29;
                            c37 = cCharAt16;
                            c38 = cCharAt6;
                            c39 = c18;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = '0';
                        } else {
                            c17 = cCharAt7;
                            c18 = cCharAt25;
                        }
                        if (cCharAt18 != '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            if (i12 != 27) {
                                c19 = cCharAt8;
                                c21 = c17;
                                if (c19 != '[') {
                                    c51 = '|';
                                    if (c19 != '|') {
                                        if (c19 != '+') {
                                            if (c19 != '-') {
                                            }
                                        }
                                    }
                                    z11 = c19 != c51;
                                    c24 = cCharAt28;
                                    c56 = cCharAt3;
                                    c29 = cCharAt14;
                                    c28 = cCharAt15;
                                    c23 = c11;
                                    c27 = c12;
                                    c26 = c14;
                                    c25 = c15;
                                    i13 = 27;
                                    c22 = '0';
                                    c31 = '0';
                                    c32 = cCharAt31;
                                    c33 = cCharAt4;
                                    c34 = cCharAt5;
                                    c35 = cCharAt26;
                                    c36 = cCharAt29;
                                    c37 = cCharAt16;
                                    c38 = cCharAt6;
                                    c39 = c18;
                                    c41 = cCharAt;
                                    c42 = cCharAt17;
                                    c43 = cCharAt2;
                                    c44 = c13;
                                    c45 = c21;
                                }
                            } else {
                                c19 = cCharAt8;
                                c21 = c17;
                            }
                            c51 = '|';
                            if (c19 != c51) {
                            }
                            c24 = cCharAt28;
                            c56 = cCharAt3;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            i13 = 27;
                            c22 = '0';
                            c31 = '0';
                            c32 = cCharAt31;
                            c33 = cCharAt4;
                            c34 = cCharAt5;
                            c35 = cCharAt26;
                            c36 = cCharAt29;
                            c37 = cCharAt16;
                            c38 = cCharAt6;
                            c39 = c18;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = c21;
                        } else {
                            c19 = cCharAt8;
                            c21 = c17;
                        }
                        if (cCharAt18 != '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            if (i12 != 28) {
                                c46 = cCharAt9;
                                c47 = c19;
                                if (c46 != '[') {
                                    c49 = '|';
                                    if (c46 != '|') {
                                        if (c46 != '+') {
                                            if (c46 != '-') {
                                            }
                                        }
                                    }
                                    z11 = c46 != c49;
                                    c24 = cCharAt28;
                                    c56 = cCharAt3;
                                    c29 = cCharAt14;
                                    c28 = cCharAt15;
                                    c23 = c11;
                                    c27 = c12;
                                    c26 = c14;
                                    c25 = c15;
                                    c22 = c47;
                                    i13 = 28;
                                    c31 = '0';
                                    c32 = cCharAt31;
                                    c33 = cCharAt4;
                                    c34 = cCharAt5;
                                    c35 = cCharAt26;
                                    c36 = cCharAt29;
                                    c37 = cCharAt16;
                                    c38 = cCharAt6;
                                    c39 = c18;
                                    c41 = cCharAt;
                                    c42 = cCharAt17;
                                    c43 = cCharAt2;
                                    c44 = c13;
                                    c45 = c21;
                                }
                            } else {
                                c46 = cCharAt9;
                                c47 = c19;
                            }
                            c49 = '|';
                            if (c46 != c49) {
                            }
                            c24 = cCharAt28;
                            c56 = cCharAt3;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            c22 = c47;
                            i13 = 28;
                            c31 = '0';
                            c32 = cCharAt31;
                            c33 = cCharAt4;
                            c34 = cCharAt5;
                            c35 = cCharAt26;
                            c36 = cCharAt29;
                            c37 = cCharAt16;
                            c38 = cCharAt6;
                            c39 = c18;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = c21;
                        } else {
                            c46 = cCharAt9;
                            c47 = c19;
                        }
                        if (cCharAt18 == '-' && cCharAt21 == '-' && ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.')) {
                            i13 = 29;
                            char c58 = cCharAt10;
                            if (i12 != 29 || c58 == '[') {
                                c48 = '|';
                            } else {
                                c48 = '|';
                                if (c58 != '|') {
                                    if (c58 != '+') {
                                        if (c58 != '-') {
                                        }
                                    }
                                }
                            }
                            c24 = cCharAt28;
                            c56 = cCharAt3;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            c22 = c47;
                            c31 = c46;
                            z11 = c58 != c48;
                            c32 = cCharAt31;
                            c33 = cCharAt4;
                            c34 = cCharAt5;
                            c35 = cCharAt26;
                            c36 = cCharAt29;
                            c37 = cCharAt16;
                            c38 = cCharAt6;
                            c39 = c18;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = c21;
                        }
                        String strSubstring3 = str.substring(i11, i12);
                        C4262o.m11170a();
                        throw C4260n.m11168a("illegal input " + strSubstring3, strSubstring3, 0);
                    }
                    if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.') {
                        if (i12 == 25 || cCharAt5 == '[') {
                            c53 = '|';
                            z11 = cCharAt5 != c53;
                            c24 = cCharAt28;
                            c56 = cCharAt3;
                            c35 = cCharAt26;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c36 = cCharAt29;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            c38 = cCharAt6;
                            i13 = 25;
                            c34 = '0';
                            c22 = '0';
                            c31 = '0';
                            c32 = cCharAt31;
                            c33 = cCharAt4;
                            c37 = cCharAt16;
                            c39 = cCharAt25;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = '0';
                        } else {
                            c53 = '|';
                            if (cCharAt5 != '|') {
                                if (cCharAt5 != '+') {
                                    if (cCharAt5 != '-') {
                                    }
                                }
                                c53 = '|';
                            }
                            if (cCharAt5 != c53) {
                            }
                            c24 = cCharAt28;
                            c56 = cCharAt3;
                            c35 = cCharAt26;
                            c29 = cCharAt14;
                            c28 = cCharAt15;
                            c36 = cCharAt29;
                            c23 = c11;
                            c27 = c12;
                            c26 = c14;
                            c25 = c15;
                            c38 = cCharAt6;
                            i13 = 25;
                            c34 = '0';
                            c22 = '0';
                            c31 = '0';
                            c32 = cCharAt31;
                            c33 = cCharAt4;
                            c37 = cCharAt16;
                            c39 = cCharAt25;
                            c41 = cCharAt;
                            c42 = cCharAt17;
                            c43 = cCharAt2;
                            c44 = c13;
                            c45 = '0';
                        }
                    }
                    c16 = '-';
                    if (cCharAt18 == c16) {
                        c17 = cCharAt7;
                        c18 = cCharAt25;
                        if (cCharAt18 != '-') {
                            c19 = cCharAt8;
                            c21 = c17;
                            if (cCharAt18 != '-') {
                                c46 = cCharAt9;
                                c47 = c19;
                                if (cCharAt18 == '-') {
                                    i13 = 29;
                                    char c582 = cCharAt10;
                                    if (i12 != 29) {
                                        c48 = '|';
                                        c24 = cCharAt28;
                                        c56 = cCharAt3;
                                        c29 = cCharAt14;
                                        c28 = cCharAt15;
                                        c23 = c11;
                                        c27 = c12;
                                        c26 = c14;
                                        c25 = c15;
                                        c22 = c47;
                                        c31 = c46;
                                        z11 = c582 != c48;
                                        c32 = cCharAt31;
                                        c33 = cCharAt4;
                                        c34 = cCharAt5;
                                        c35 = cCharAt26;
                                        c36 = cCharAt29;
                                        c37 = cCharAt16;
                                        c38 = cCharAt6;
                                        c39 = c18;
                                        c41 = cCharAt;
                                        c42 = cCharAt17;
                                        c43 = cCharAt2;
                                        c44 = c13;
                                        c45 = c21;
                                    }
                                }
                                String strSubstring32 = str.substring(i11, i12);
                                C4262o.m11170a();
                                throw C4260n.m11168a("illegal input " + strSubstring32, strSubstring32, 0);
                            }
                        }
                    }
                }
            } else if ((cCharAt24 == ' ' || cCharAt24 == 'T') && cCharAt27 == ':' && cCharAt30 == ':' && cCharAt33 == '.' && (i12 == 22 || cCharAt2 == '[' || cCharAt2 == '+' || cCharAt2 == '-' || cCharAt2 == 'Z')) {
                z11 = cCharAt2 == '|';
                c39 = cCharAt25;
                c24 = cCharAt28;
                c35 = cCharAt26;
                c29 = cCharAt14;
                c28 = cCharAt15;
                c36 = cCharAt29;
                c23 = c11;
                c27 = c12;
                c44 = c13;
                c26 = c14;
                c25 = c15;
                c38 = cCharAt6;
                i13 = 22;
                c33 = '0';
                c34 = '0';
                c45 = '0';
                c22 = '0';
                c31 = '0';
                c32 = cCharAt31;
                c37 = cCharAt16;
                c41 = cCharAt;
                c42 = cCharAt17;
                c43 = '0';
            } else {
                c16 = '-';
                if (cCharAt18 == c16) {
                    if (cCharAt18 == c16) {
                    }
                }
            }
        }
        LocalDateTime localDateTimeM11212b = m11212b(c29, c28, c37, c42, c27, c44, c26, c25, c39, c35, c24, c36, c32, c23, c38, c41, c43, c56, c33, c34, c45, c22, c31);
        if (localDateTimeM11212b == null) {
            String strSubstring4 = str.substring(i11, i12);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring4, strSubstring4, 0);
        }
        if (z11) {
            String strSubstring5 = str.substring(i11 + i13, i11 + i12);
            strSubstring5.getClass();
            zoneIdM11211a = (strSubstring5.equals(C41784a.f151568a) || strSubstring5.equals("[UTC]")) ? ZoneOffset.UTC : TimeZone.getTimeZone(strSubstring5).toZoneId();
        } else if (i13 == i12) {
            zoneIdM11211a = C4281z.f8981f;
        } else {
            int i14 = i11 + i13;
            char cCharAt70 = str.charAt(i14);
            if (cCharAt70 == 'Z') {
                zoneIdM11211a = ZoneOffset.UTC;
            } else {
                if (cCharAt70 == '+' || cCharAt70 == '-') {
                    strSubstring = str.substring(i14, i11 + i12);
                } else if (cCharAt70 == ' ') {
                    strSubstring = str.substring(i14 + 1, i11 + i12);
                } else if (i13 < i12) {
                    strSubstring = str.substring(i14 + 1, (i11 + i12) - 1);
                } else {
                    zoneId2 = zoneId;
                    strSubstring = null;
                    zoneIdM11211a = m11211a(strSubstring, zoneId2);
                }
                zoneId2 = zoneId;
                zoneIdM11211a = m11211a(strSubstring, zoneId2);
            }
        }
        return ZonedDateTime.ofLocal(localDateTimeM11212b, zoneIdM11211a, null);
    }

    /* renamed from: w */
    public static long m11233w(String str, int i11, ZoneId zoneId) {
        int i12;
        int i13;
        int i14;
        str.getClass();
        int i15 = i11 + 19;
        if (i15 > str.length()) {
            String strSubstring = str.substring(i11);
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input " + strSubstring, strSubstring, 0);
        }
        char cCharAt = str.charAt(i11);
        char cCharAt2 = str.charAt(i11 + 1);
        char cCharAt3 = str.charAt(i11 + 2);
        char cCharAt4 = str.charAt(i11 + 3);
        char cCharAt5 = str.charAt(i11 + 4);
        char cCharAt6 = str.charAt(i11 + 5);
        char cCharAt7 = str.charAt(i11 + 6);
        char cCharAt8 = str.charAt(i11 + 7);
        char cCharAt9 = str.charAt(i11 + 8);
        char cCharAt10 = str.charAt(i11 + 9);
        char cCharAt11 = str.charAt(i11 + 10);
        char cCharAt12 = str.charAt(i11 + 11);
        char cCharAt13 = str.charAt(i11 + 12);
        char cCharAt14 = str.charAt(i11 + 13);
        char cCharAt15 = str.charAt(i11 + 14);
        char cCharAt16 = str.charAt(i11 + 15);
        char cCharAt17 = str.charAt(i11 + 16);
        char cCharAt18 = str.charAt(i11 + 17);
        char cCharAt19 = str.charAt(i11 + 18);
        if ((cCharAt5 != '-' || cCharAt8 != '-' || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':')) && (cCharAt5 != '/' || cCharAt8 != '/' || ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':'))) {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        int i16 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        int i17 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if ((i17 == 0 && i16 != 0) || i17 >= 12) {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        int i18 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
        int i19 = i17 != 2 ? (i17 == 4 || i17 == 6 || i17 == 9 || i17 == 11) ? 30 : 31 : ((i16 & 3) != 0 || (i16 % 100 == 0 && i16 % 400 != 0)) ? 28 : 29;
        if ((i18 == 0 && i16 != 0) || i18 > i19) {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        if (cCharAt12 < '0' || cCharAt12 > '9' || cCharAt13 < '0' || cCharAt13 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        int i21 = ((cCharAt12 - '0') * 10) + (cCharAt13 - '0');
        if (cCharAt15 < '0' || cCharAt15 > '9' || cCharAt16 < '0' || cCharAt16 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        int i22 = ((cCharAt15 - '0') * 10) + (cCharAt16 - '0');
        if (cCharAt18 < '0' || cCharAt18 > '9' || cCharAt19 < '0' || cCharAt19 > '9') {
            C4262o.m11170a();
            throw C4260n.m11168a("illegal input", str.substring(i11, i15), 0);
        }
        int i23 = ((cCharAt18 - '0') * 10) + (cCharAt19 - '0');
        if (i16 == 0 && i17 == 0 && i18 == 0) {
            i12 = 1970;
            i13 = 1;
            i14 = 1;
        } else {
            i12 = i16;
            i13 = i17;
            i14 = i18;
        }
        return m11213c(zoneId, i12, i13, i14, i21, i22, i23, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ed  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m11234x(long j11, boolean z11, ZoneId zoneId) {
        long j12;
        int i11;
        long jM11176a = C4268r.m11176a(j11, 1000L);
        int iM11264j = (zoneId == C4281z.f8983h || zoneId.getRules() == C4281z.f8984i) ? C4281z.m11264j(jM11176a) : zoneId.getRules().getOffset(Instant.ofEpochMilli(j11)).getTotalSeconds();
        long j13 = jM11176a + iM11264j;
        long jM11176a2 = C4268r.m11176a(j13, 86400L);
        int iM11178a = (int) C4270s.m11178a(j13, 86400L);
        long j14 = 719468 + jM11176a2;
        if (j14 < 0) {
            long j15 = ((jM11176a2 + 719469) / 146097) - 1;
            j12 = j15 * 400;
            j14 += (-j15) * 146097;
        } else {
            j12 = 0;
        }
        long j16 = ((j14 * 400) + 591) / 146097;
        long j17 = j14 - ((((j16 * 365) + (j16 / 4)) - (j16 / 100)) + (j16 / 400));
        if (j17 < 0) {
            j16--;
            j17 = j14 - ((((365 * j16) + (j16 / 4)) - (j16 / 100)) + (j16 / 400));
        }
        int i12 = (int) j17;
        int i13 = ((i12 * 5) + 2) / 153;
        int i14 = ((i13 + 2) % 12) + 1;
        int i15 = (i12 - (((i13 * 306) + 5) / 10)) + 1;
        long j18 = j16 + j12 + (i13 / 10);
        if (j18 < -999999999 || j18 > 999999999) {
            C4266q.m11174a();
            throw C4264p.m11172a("Invalid year " + j18);
        }
        int i16 = (int) j18;
        long j19 = iM11178a;
        if (j19 < 0 || j19 > 86399) {
            C4266q.m11174a();
            throw C4264p.m11172a("Invalid secondOfDay " + j19);
        }
        int i17 = (int) (j19 / 3600);
        long j21 = j19 - (i17 * 3600);
        int i18 = (int) (j21 / 60);
        int i19 = (int) (j21 - (i18 * 60));
        int iM11178a2 = (int) C4270s.m11178a(j11, 1000L);
        if (iM11178a2 == 0) {
            i11 = 0;
        } else if (iM11178a2 >= 10) {
            i11 = iM11178a2 % 100 == 0 ? 2 : iM11178a2 % 10 == 0 ? 3 : 4;
        }
        int i21 = i11 + 19;
        int i22 = (z11 ? iM11264j == 0 ? 1 : 6 : 0) + i21;
        byte[] bArr = new byte[i22];
        bArr[0] = (byte) ((i16 / 1000) + 48);
        bArr[1] = (byte) (((i16 / 100) % 10) + 48);
        bArr[2] = (byte) (((i16 / 10) % 10) + 48);
        bArr[3] = (byte) ((i16 % 10) + 48);
        bArr[4] = 45;
        bArr[5] = (byte) ((i14 / 10) + 48);
        bArr[6] = (byte) ((i14 % 10) + 48);
        bArr[7] = 45;
        bArr[8] = (byte) ((i15 / 10) + 48);
        bArr[9] = (byte) ((i15 % 10) + 48);
        bArr[10] = ISO7816.INS_VERIFY_20;
        bArr[11] = (byte) ((i17 / 10) + 48);
        bArr[12] = (byte) ((i17 % 10) + 48);
        bArr[13] = 58;
        bArr[14] = (byte) ((i18 / 10) + 48);
        bArr[15] = (byte) ((i18 % 10) + 48);
        bArr[16] = 58;
        bArr[17] = (byte) ((i19 / 10) + 48);
        bArr[18] = (byte) ((i19 % 10) + 48);
        if (i11 > 0) {
            bArr[19] = 46;
            for (int i23 = 20; i23 < i22; i23++) {
                bArr[i23] = 48;
            }
            if (iM11178a2 < 10) {
                C4281z.m11260f(iM11178a2, i21, bArr);
            } else if (iM11178a2 % 100 == 0) {
                C4281z.m11260f(iM11178a2 / 100, i21, bArr);
            } else if (iM11178a2 % 10 == 0) {
                C4281z.m11260f(iM11178a2 / 10, i21, bArr);
            } else {
                C4281z.m11260f(iM11178a2, i21, bArr);
            }
        }
        if (z11) {
            int i24 = iM11264j / 3600;
            if (iM11264j == 0) {
                bArr[i21] = 90;
            } else {
                int iAbs = Math.abs(i24);
                if (i24 >= 0) {
                    bArr[i21] = 43;
                } else {
                    bArr[i21] = 45;
                }
                bArr[i11 + 20] = 48;
                int i25 = i11 + 22;
                C4281z.m11260f(iAbs, i25, bArr);
                bArr[i25] = 58;
                bArr[i11 + 23] = 48;
                int i26 = (iM11264j - (i24 * 3600)) / 60;
                if (i26 < 0) {
                    i26 = -i26;
                }
                C4281z.m11260f(i26, i22, bArr);
            }
        }
        return new String(bArr, 0, i22, StandardCharsets.ISO_8859_1);
    }

    /* renamed from: z */
    public static long m11236z(int i11, int i12, int i13, int i14, int i15, int i16) {
        long j11 = (i11 * 365) + (((i11 + 3) / 4) - ((i11 + 99) / 100)) + ((i11 + 399) / 400) + (((i12 * 367) - 362) / 12) + (i13 - 1);
        if (i12 > 2) {
            j11 = ((i11 & 3) != 0 || (i11 % 100 == 0 && i11 % 400 != 0)) ? j11 - 2 : j11 - 1;
        }
        return ((j11 - 719528) * 86400) + (i14 * 3600) + (i15 * 60) + i16;
    }

    /* renamed from: t */
    public static ZonedDateTime m11230t(String str) {
        return m11232v(str, 0, str.length(), null);
    }

    /* renamed from: y */
    public static String m11235y(Date date) {
        return m11234x(date.getTime(), false, C4281z.f8981f);
    }
}
