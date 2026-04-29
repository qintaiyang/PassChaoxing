package com.alipay.android.phone.mrpc.core;

import android.text.format.Time;
import bb.C2937b;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4448k {

    /* renamed from: a */
    public static final Pattern f9534a = Pattern.compile(C2937b.f2988a);

    /* renamed from: b */
    public static final Pattern f9535b = Pattern.compile(C2937b.f2989b);

    /* renamed from: c */
    public static int m11821c(String str) {
        int lowerCase = ((Character.toLowerCase(str.charAt(0)) + Character.toLowerCase(str.charAt(1))) + Character.toLowerCase(str.charAt(2))) - 291;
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

    /* renamed from: e */
    public static a m11823e(String str) {
        int iCharAt = str.charAt(0) - '0';
        int i11 = 1;
        if (str.charAt(1) != ':') {
            iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            i11 = 2;
        }
        return new a(iCharAt, ((str.charAt(i11 + 1) - '0') * 10) + (str.charAt(i11 + 2) - '0'), ((str.charAt(i11 + 4) - '0') * 10) + (str.charAt(i11 + 5) - '0'));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.android.phone.mrpc.core.k$a */
    public static class a {

        /* renamed from: a */
        public int f9536a;

        /* renamed from: b */
        public int f9537b;

        /* renamed from: c */
        public int f9538c;

        public a(int i11, int i12, int i13) {
            this.f9536a = i11;
            this.f9537b = i12;
            this.f9538c = i13;
        }
    }

    /* renamed from: a */
    public static long m11819a(String str) {
        int iM11821c;
        int iM11822d;
        int iM11820b;
        a aVarM11823e;
        int i11;
        int i12;
        int i13;
        Matcher matcher = f9534a.matcher(str);
        if (matcher.find()) {
            iM11820b = m11820b(matcher.group(1));
            iM11821c = m11821c(matcher.group(2));
            iM11822d = m11822d(matcher.group(3));
            aVarM11823e = m11823e(matcher.group(4));
        } else {
            Matcher matcher2 = f9535b.matcher(str);
            if (!matcher2.find()) {
                throw new IllegalArgumentException();
            }
            iM11821c = m11821c(matcher2.group(1));
            int iM11820b2 = m11820b(matcher2.group(2));
            a aVarM11823e2 = m11823e(matcher2.group(3));
            iM11822d = m11822d(matcher2.group(4));
            iM11820b = iM11820b2;
            aVarM11823e = aVarM11823e2;
        }
        if (iM11822d >= 2038) {
            i11 = 1;
            i12 = 0;
            i13 = 2038;
        } else {
            i11 = iM11820b;
            i12 = iM11821c;
            i13 = iM11822d;
        }
        Time time = new Time(C41784a.f151568a);
        time.set(aVarM11823e.f9538c, aVarM11823e.f9537b, aVarM11823e.f9536a, i11, i12, i13);
        return time.toMillis(false);
    }

    /* renamed from: b */
    public static int m11820b(String str) {
        if (str.length() == 2) {
            return ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
        }
        return str.charAt(0) - '0';
    }

    /* renamed from: d */
    public static int m11822d(String str) {
        if (str.length() == 2) {
            int iCharAt = ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
            if (iCharAt >= 70) {
                return iCharAt + 1900;
            }
            return iCharAt + 2000;
        }
        if (str.length() == 3) {
            return ((str.charAt(0) - '0') * 100) + ((str.charAt(1) - '0') * 10) + (str.charAt(2) - '0') + 1900;
        }
        if (str.length() == 4) {
            return ((str.charAt(0) - '0') * 1000) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0');
        }
        return 1970;
    }
}
