package p1136yw;

import com.xiaomi.mipush.sdk.Constants;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C41784a {

    /* renamed from: a */
    public static final String f151568a = "UTC";

    /* renamed from: b */
    public static final TimeZone f151569b = TimeZone.getTimeZone(f151568a);

    /* renamed from: b */
    public static String m169041b(Date date) {
        return m169043d(date, false, f151569b);
    }

    /* renamed from: c */
    public static String m169042c(Date date, boolean z11) {
        return m169043d(date, z11, f151569b);
    }

    /* renamed from: d */
    public static String m169043d(Date date, boolean z11, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb2 = new StringBuilder(19 + (z11 ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        m169045f(sb2, gregorianCalendar.get(1), 4);
        sb2.append('-');
        m169045f(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append('-');
        m169045f(sb2, gregorianCalendar.get(5), 2);
        sb2.append('T');
        m169045f(sb2, gregorianCalendar.get(11), 2);
        sb2.append(':');
        m169045f(sb2, gregorianCalendar.get(12), 2);
        sb2.append(':');
        m169045f(sb2, gregorianCalendar.get(13), 2);
        if (z11) {
            sb2.append('.');
            m169045f(sb2, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i11 = offset / 60000;
            int iAbs = Math.abs(i11 / 60);
            int iAbs2 = Math.abs(i11 % 60);
            sb2.append(offset >= 0 ? '+' : '-');
            m169045f(sb2, iAbs, 2);
            sb2.append(':');
            m169045f(sb2, iAbs2, 2);
        } else {
            sb2.append('Z');
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2 A[Catch: IllegalArgumentException -> 0x004e, NumberFormatException -> 0x0051, IndexOutOfBoundsException -> 0x0054, TryCatch #2 {IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:23:0x005e, B:25:0x006e, B:26:0x0070, B:28:0x007c, B:29:0x007f, B:31:0x0085, B:35:0x008f, B:40:0x009f, B:42:0x00a7, B:53:0x00dc, B:55:0x00e2, B:57:0x00e8, B:81:0x019f, B:61:0x00f2, B:62:0x010f, B:63:0x0110, B:67:0x012d, B:69:0x013b, B:72:0x0145, B:74:0x0165, B:77:0x0176, B:78:0x019a, B:80:0x019d, B:66:0x011b, B:83:0x01d0, B:84:0x01d8, B:46:0x00bf, B:47:0x00c2), top: B:95:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d0 A[Catch: IllegalArgumentException -> 0x004e, NumberFormatException -> 0x0051, IndexOutOfBoundsException -> 0x0054, TryCatch #2 {IndexOutOfBoundsException -> 0x0054, NumberFormatException -> 0x0051, IllegalArgumentException -> 0x004e, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:23:0x005e, B:25:0x006e, B:26:0x0070, B:28:0x007c, B:29:0x007f, B:31:0x0085, B:35:0x008f, B:40:0x009f, B:42:0x00a7, B:53:0x00dc, B:55:0x00e2, B:57:0x00e8, B:81:0x019f, B:61:0x00f2, B:62:0x010f, B:63:0x0110, B:67:0x012d, B:69:0x013b, B:72:0x0145, B:74:0x0165, B:77:0x0176, B:78:0x019a, B:80:0x019d, B:66:0x011b, B:83:0x01d0, B:84:0x01d8, B:46:0x00bf, B:47:0x00c2), top: B:95:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fd  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date m169046g(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        String message;
        int i11;
        int i12;
        int i13;
        int iM169047h;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i14 = index + 4;
            int iM169047h2 = m169047h(str, index, i14);
            if (m169040a(str, i14, '-')) {
                i14 = index + 5;
            }
            int i15 = i14 + 2;
            int iM169047h3 = m169047h(str, i14, i15);
            if (m169040a(str, i15, '-')) {
                i15 = i14 + 3;
            }
            int i16 = i15 + 2;
            int iM169047h4 = m169047h(str, i15, i16);
            boolean zM169040a = m169040a(str, i16, 'T');
            if (!zM169040a && str.length() <= i16) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iM169047h2, iM169047h3 - 1, iM169047h4);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i16);
                return gregorianCalendar.getTime();
            }
            if (zM169040a) {
                int i17 = i15 + 5;
                int iM169047h5 = m169047h(str, i15 + 3, i17);
                if (m169040a(str, i17, ':')) {
                    i17 = i15 + 6;
                }
                int i18 = i17 + 2;
                int iM169047h6 = m169047h(str, i17, i18);
                if (m169040a(str, i18, ':')) {
                    i18 = i17 + 3;
                }
                if (str.length() > i18 && (cCharAt = str.charAt(i18)) != 'Z' && cCharAt != '+' && cCharAt != '-') {
                    int i19 = i18 + 2;
                    iM169047h = m169047h(str, i18, i19);
                    if (iM169047h > 59 && iM169047h < 63) {
                        iM169047h = 59;
                    }
                    if (m169040a(str, i19, '.')) {
                        int i21 = i18 + 3;
                        int iM169044e = m169044e(str, i18 + 4);
                        int iMin = Math.min(iM169044e, i18 + 6);
                        int iM169047h7 = m169047h(str, i21, iMin);
                        int i22 = iMin - i21;
                        if (i22 == 1) {
                            iM169047h7 *= 100;
                        } else if (i22 == 2) {
                            iM169047h7 *= 10;
                        }
                        i11 = iM169047h5;
                        i16 = iM169044e;
                        i12 = iM169047h6;
                        i13 = iM169047h7;
                    } else {
                        i11 = iM169047h5;
                        i16 = i19;
                        i12 = iM169047h6;
                        i13 = 0;
                    }
                    if (str.length() > i16) {
                        throw new IllegalArgumentException("No time zone indicator");
                    }
                    char cCharAt2 = str.charAt(i16);
                    if (cCharAt2 == 'Z') {
                        timeZone = f151569b;
                        length = i16 + 1;
                    } else {
                        if (cCharAt2 != '+' && cCharAt2 != '-') {
                            throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                        }
                        String strSubstring = str.substring(i16);
                        if (strSubstring.length() < 5) {
                            strSubstring = strSubstring + "00";
                        }
                        length = i16 + strSubstring.length();
                        if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                            timeZone = f151569b;
                        } else {
                            String str3 = "GMT" + strSubstring;
                            TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                            String id2 = timeZone2.getID();
                            if (!id2.equals(str3) && !id2.replace(Constants.COLON_SEPARATOR, "").equals(str3)) {
                                throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                            }
                            timeZone = timeZone2;
                        }
                    }
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                    gregorianCalendar2.setLenient(false);
                    gregorianCalendar2.set(1, iM169047h2);
                    gregorianCalendar2.set(2, iM169047h3 - 1);
                    gregorianCalendar2.set(5, iM169047h4);
                    gregorianCalendar2.set(11, i11);
                    gregorianCalendar2.set(12, i12);
                    gregorianCalendar2.set(13, iM169047h);
                    gregorianCalendar2.set(14, i13);
                    parsePosition.setIndex(length);
                    return gregorianCalendar2.getTime();
                }
                i16 = i18;
                i11 = iM169047h5;
                i12 = iM169047h6;
            } else {
                i11 = 0;
                i12 = 0;
            }
            i13 = 0;
            iM169047h = 0;
            if (str.length() > i16) {
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            if (str == null) {
                str2 = null;
            } else {
                str2 = C36700v0.f136558b + str + C36700v0.f136558b;
            }
            message = e.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (NumberFormatException e12) {
            e = e12;
            if (str == null) {
            }
            message = e.getMessage();
            if (message == null) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException2 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (IllegalArgumentException e13) {
            e = e13;
            if (str == null) {
            }
            message = e.getMessage();
            if (message == null) {
            }
            ParseException parseException22 = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException22.initCause(e);
            throw parseException22;
        }
    }

    /* renamed from: h */
    public static int m169047h(String str, int i11, int i12) throws NumberFormatException {
        int i13;
        int i14;
        if (i11 < 0 || i12 > str.length() || i11 > i12) {
            throw new NumberFormatException(str);
        }
        if (i11 < i12) {
            i14 = i11 + 1;
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i11, i12));
            }
            i13 = -iDigit;
        } else {
            i13 = 0;
            i14 = i11;
        }
        while (i14 < i12) {
            int i15 = i14 + 1;
            int iDigit2 = Character.digit(str.charAt(i14), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i11, i12));
            }
            i13 = (i13 * 10) - iDigit2;
            i14 = i15;
        }
        return -i13;
    }

    /* renamed from: a */
    public static boolean m169040a(String str, int i11, char c11) {
        if (i11 < str.length() && str.charAt(i11) == c11) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static int m169044e(String str, int i11) {
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= '0' && cCharAt <= '9') {
                i11++;
            } else {
                return i11;
            }
        }
        return str.length();
    }

    /* renamed from: f */
    public static void m169045f(StringBuilder sb2, int i11, int i12) {
        String string = Integer.toString(i11);
        for (int length = i12 - string.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(string);
    }
}
