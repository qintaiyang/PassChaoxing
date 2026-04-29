package com.alipay.android.phone.mrpc.core;

import android.text.format.Time;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.android.phone.mrpc.core.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3922k {

    /* renamed from: a */
    public static final Pattern f7807a = Pattern.compile("([0-9]{1,2})[- ]([A-Za-z]{3,9})[- ]([0-9]{2,4})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])");

    /* renamed from: b */
    public static final Pattern f7808b = Pattern.compile("[ ]([A-Za-z]{3,9})[ ]+([0-9]{1,2})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])[ ]([0-9]{2,4})");

    /* renamed from: c */
    public static int m8539c(String str) {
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
    public static a m8541e(String str) {
        int iCharAt = str.charAt(0) - '0';
        int i9 = 1;
        if (str.charAt(1) != ':') {
            iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
            i9 = 2;
        }
        return new a(iCharAt, ((str.charAt(i9 + 1) - '0') * 10) + (str.charAt(i9 + 2) - '0'), ((str.charAt(i9 + 4) - '0') * 10) + (str.charAt(i9 + 5) - '0'));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alipay.android.phone.mrpc.core.k$a */
    public static class a {

        /* renamed from: a */
        public int f7809a;

        /* renamed from: b */
        public int f7810b;

        /* renamed from: c */
        public int f7811c;

        public a(int i9, int i10, int i11) {
            this.f7809a = i9;
            this.f7810b = i10;
            this.f7811c = i11;
        }
    }

    /* renamed from: a */
    public static long m8537a(String str) {
        int iM8539c;
        int iM8540d;
        int iM8538b;
        a aVarM8541e;
        int i9;
        int i10;
        int i11;
        Matcher matcher = f7807a.matcher(str);
        if (matcher.find()) {
            iM8538b = m8538b(matcher.group(1));
            iM8539c = m8539c(matcher.group(2));
            iM8540d = m8540d(matcher.group(3));
            aVarM8541e = m8541e(matcher.group(4));
        } else {
            Matcher matcher2 = f7808b.matcher(str);
            if (!matcher2.find()) {
                throw new IllegalArgumentException();
            }
            iM8539c = m8539c(matcher2.group(1));
            int iM8538b2 = m8538b(matcher2.group(2));
            a aVarM8541e2 = m8541e(matcher2.group(3));
            iM8540d = m8540d(matcher2.group(4));
            iM8538b = iM8538b2;
            aVarM8541e = aVarM8541e2;
        }
        if (iM8540d >= 2038) {
            i9 = 1;
            i10 = 0;
            i11 = 2038;
        } else {
            i9 = iM8538b;
            i10 = iM8539c;
            i11 = iM8540d;
        }
        Time time = new Time("UTC");
        time.set(aVarM8541e.f7811c, aVarM8541e.f7810b, aVarM8541e.f7809a, i9, i10, i11);
        return time.toMillis(false);
    }

    /* renamed from: b */
    public static int m8538b(String str) {
        if (str.length() == 2) {
            return ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
        }
        return str.charAt(0) - '0';
    }

    /* renamed from: d */
    public static int m8540d(String str) {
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
