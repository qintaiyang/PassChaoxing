package com.huawei.secure.android.common.anonymization;

import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Anonymizer {

    /* renamed from: a */
    private static final String f105175a = "Anonymizer";

    public static String maskAccountId(String str) {
        return (str == null || str.length() <= 0) ? "" : str.length() <= 1 ? "*" : str.length() < 8 ? maskCommonString(str, 0, 1) : maskCommonString(str, 0, 4);
    }

    public static String maskBankAccount(String str) {
        return (str == null || str.length() <= 0) ? "" : str.length() <= 2 ? C27862a.m112634a(str, '*') : (str.length() < 11 || str.length() >= 20) ? maskCommonString(str, 6, 4) : maskCommonString(str, 4, 4);
    }

    public static String maskBirthday(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 4) {
            return C27862a.m112634a(str, '*');
        }
        String[] strArrM112638a = C27862a.m112638a(str, 4);
        return C27862a.m112636a("", C27862a.m112637a(strArrM112638a, 0), C27862a.m112635a(C27862a.m112637a(strArrM112638a, 1), "0123456789", "*"));
    }

    public static String maskCommonString(String str, int i11, int i12) {
        int length;
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (str.length() <= i11 + i12) {
            length = str.length() - 1;
            i11 = 1;
        } else {
            length = str.length() - i12;
        }
        String[] strArrM112639a = C27862a.m112639a(str, i11, length);
        return C27862a.m112636a("", C27862a.m112637a(strArrM112639a, 0), C27862a.m112634a(C27862a.m112637a(strArrM112639a, 1), '*'), C27862a.m112637a(strArrM112639a, 2));
    }

    public static String maskEmail(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 1) {
            return "*";
        }
        int iIndexOf = str.indexOf(64);
        if (iIndexOf < 0) {
            String[] strArrM112638a = C27862a.m112638a(str, 1);
            return C27862a.m112636a("", C27862a.m112637a(strArrM112638a, 0), C27862a.m112634a(C27862a.m112637a(strArrM112638a, 1), '*'));
        }
        String[] strArrM112640a = C27862a.m112640a(str, iIndexOf, iIndexOf + 1, str.lastIndexOf(46));
        return C27862a.m112636a("", C27862a.m112634a(C27862a.m112637a(strArrM112640a, 0), '*'), C27862a.m112637a(strArrM112640a, 1), C27862a.m112634a(C27862a.m112637a(strArrM112640a, 2), '*'), C27862a.m112637a(strArrM112640a, 3));
    }

    public static String maskId(String str) {
        return (str == null || str.length() <= 0) ? "" : maskCommonString(str, str.length() - 12, 0);
    }

    public static String maskImeiImsi(String str) {
        return (str == null || str.length() <= 0) ? "" : maskCommonString(str, str.length() - 4, 0);
    }

    public static String maskIpV4(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return C27862a.m112634a(str, '*');
        }
        String[] strArrM112638a = C27862a.m112638a(str, iLastIndexOf + 1);
        return C27862a.m112636a("", C27862a.m112637a(strArrM112638a, 0), C27862a.m112634a(C27862a.m112637a(strArrM112638a, 1), '*'));
    }

    public static String maskIpV6(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        String[] strArrM112644b = C27862a.m112644b(str, ':');
        if (strArrM112644b.length <= 1) {
            return C27862a.m112634a(str, '*');
        }
        if (strArrM112644b.length != 8) {
            String[] strArrM112638a = C27862a.m112638a(str, str.indexOf(58) + 1);
            return C27862a.m112636a("", C27862a.m112637a(strArrM112638a, 0), C27862a.m112635a(C27862a.m112637a(strArrM112638a, 1), "0123456789ABCDEFabcdef", "*"));
        }
        strArrM112644b[2] = maskLower8Bit(strArrM112644b[2]);
        for (int i11 = 3; i11 < strArrM112644b.length; i11++) {
            strArrM112644b[i11] = C27862a.m112634a(strArrM112644b[i11], '*');
        }
        return C27862a.m112636a(Constants.COLON_SEPARATOR, strArrM112644b);
    }

    public static String maskMac(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        int iM112633a = C27862a.m112633a(str, '-', 2);
        if (iM112633a < 0) {
            return C27862a.m112635a(str, "0123456789ABCDEFabcdef", "*");
        }
        String[] strArrM112638a = C27862a.m112638a(str, iM112633a);
        return C27862a.m112636a("", C27862a.m112637a(strArrM112638a, 0), C27862a.m112635a(C27862a.m112637a(strArrM112638a, 1), "0123456789ABCDEFabcdef", "*"));
    }

    public static String maskName(String str) {
        return (str == null || str.length() <= 0) ? "" : str.length() <= 1 ? "*" : maskCommonString(str, 1, 0);
    }

    public static String maskPhone(String str) {
        return (str == null || str.length() <= 0) ? "" : str.length() <= 2 ? C27862a.m112634a(str, '*') : (str.length() < 8 || str.length() >= 11) ? maskCommonString(str, 3, 4) : maskCommonString(str, 2, 2);
    }

    public static String maskLower8Bit(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(f105175a, "maskLower8Bit: s is null");
            return "";
        }
        if (str.length() <= 2) {
            return C27862a.m112634a(str, '*');
        }
        String[] strArrM112638a = C27862a.m112638a(str, str.length() - 2);
        return C27862a.m112636a("", C27862a.m112637a(strArrM112638a, 0), C27862a.m112634a(C27862a.m112637a(strArrM112638a, 1), '*'));
    }
}
