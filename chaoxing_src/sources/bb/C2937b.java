package bb;

import android.text.format.Time;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bb.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2937b {

    /* renamed from: a */
    public static final String f2988a = "([0-9]{1,2})[- ]([A-Za-z]{3,9})[- ]([0-9]{2,4})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])";

    /* renamed from: c */
    public static final Pattern f2990c = Pattern.compile(f2988a);

    /* renamed from: b */
    public static final String f2989b = "[ ]([A-Za-z]{3,9})[ ]+([0-9]{1,2})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])[ ]([0-9]{2,4})";

    /* renamed from: d */
    public static final Pattern f2991d = Pattern.compile(f2989b);

    /* renamed from: b */
    public static int m4186b(String monthString) {
        int lowerCase = ((Character.toLowerCase(monthString.charAt(0)) + Character.toLowerCase(monthString.charAt(1))) + Character.toLowerCase(monthString.charAt(2))) - 291;
        if (lowerCase == 9) {
            return 11;
        }
        if (lowerCase == 10) {
            return 1;
        }
        if (lowerCase == 22) {
            return 0;
        }
        if (lowerCase == 26) {
            return 7;
        }
        if (lowerCase == 29) {
            return 2;
        }
        if (lowerCase == 32) {
            return 3;
        }
        if (lowerCase == 40) {
            return 6;
        }
        if (lowerCase == 42) {
            return 5;
        }
        if (lowerCase == 48) {
            return 10;
        }
        switch (lowerCase) {
            case 35:
                return 9;
            case 36:
                return 4;
            case 37:
                return 8;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public static a m4187c(String timeString) {
        int iCharAt = timeString.charAt(0) - '0';
        int i11 = 1;
        if (timeString.charAt(1) != ':') {
            iCharAt = (iCharAt * 10) + (timeString.charAt(1) - '0');
            i11 = 2;
        }
        return new a(iCharAt, ((timeString.charAt(i11 + 1) - '0') * 10) + (timeString.charAt(i11 + 2) - '0'), ((timeString.charAt(i11 + 4) - '0') * 10) + (timeString.charAt(i11 + 5) - '0'));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bb.b$a */
    public static class a {

        /* renamed from: a */
        public int f2992a;

        /* renamed from: b */
        public int f2993b;

        /* renamed from: c */
        public int f2994c;

        public a(int h11, int m11, int s11) {
            this.f2992a = h11;
            this.f2993b = m11;
            this.f2994c = s11;
        }
    }

    /* renamed from: e */
    public static long m4189e(String timeString) throws IllegalArgumentException {
        int iM4186b;
        int iM4188d;
        int iM4185a;
        a aVarM4187c;
        int i11;
        int i12;
        int i13;
        Matcher matcher = f2990c.matcher(timeString);
        if (matcher.find()) {
            iM4185a = m4185a(matcher.group(1));
            iM4186b = m4186b(matcher.group(2));
            iM4188d = m4188d(matcher.group(3));
            aVarM4187c = m4187c(matcher.group(4));
        } else {
            Matcher matcher2 = f2991d.matcher(timeString);
            if (!matcher2.find()) {
                throw new IllegalArgumentException();
            }
            iM4186b = m4186b(matcher2.group(1));
            int iM4185a2 = m4185a(matcher2.group(2));
            a aVarM4187c2 = m4187c(matcher2.group(3));
            iM4188d = m4188d(matcher2.group(4));
            iM4185a = iM4185a2;
            aVarM4187c = aVarM4187c2;
        }
        if (iM4188d >= 2038) {
            i11 = 1;
            i12 = 0;
            i13 = 2038;
        } else {
            i11 = iM4185a;
            i12 = iM4186b;
            i13 = iM4188d;
        }
        Time time = new Time(C41784a.f151568a);
        time.set(aVarM4187c.f2994c, aVarM4187c.f2993b, aVarM4187c.f2992a, i11, i12, i13);
        return time.toMillis(false);
    }

    /* renamed from: a */
    public static int m4185a(String dateString) {
        if (dateString.length() == 2) {
            return ((dateString.charAt(0) - '0') * 10) + (dateString.charAt(1) - '0');
        }
        return dateString.charAt(0) - '0';
    }

    /* renamed from: d */
    public static int m4188d(String yearString) {
        if (yearString.length() == 2) {
            int iCharAt = ((yearString.charAt(0) - '0') * 10) + (yearString.charAt(1) - '0');
            if (iCharAt >= 70) {
                return iCharAt + 1900;
            }
            return iCharAt + 2000;
        }
        if (yearString.length() == 3) {
            return ((yearString.charAt(0) - '0') * 100) + ((yearString.charAt(1) - '0') * 10) + (yearString.charAt(2) - '0') + 1900;
        }
        if (yearString.length() == 4) {
            return ((yearString.charAt(0) - '0') * 1000) + ((yearString.charAt(1) - '0') * 100) + ((yearString.charAt(2) - '0') * 10) + (yearString.charAt(3) - '0');
        }
        return 1970;
    }
}
