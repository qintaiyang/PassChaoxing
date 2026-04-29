package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.sec.privacy.p196b.C5323b;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.jni.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5389a {
    /* renamed from: a */
    public static Pair<Integer, Integer> m17147a(int i11, int i12, int i13) {
        if (i12 <= i11 || i11 == 0) {
            i11 = 1;
        }
        return new Pair<>(Integer.valueOf(i11), Integer.valueOf(i13));
    }

    /* renamed from: a */
    public static boolean m17148a(int i11, int i12) {
        String binaryString = Integer.toBinaryString(i12);
        return i11 <= binaryString.length() && binaryString.charAt(i11 - 1) == '1';
    }

    /* renamed from: a */
    public static boolean m17149a(Context context, JSONObject jSONObject, String str, int i11, int i12, int i13) {
        if (C5323b.m16782a(context).mo16780a() || m17148a(i12, i13)) {
            return TextUtils.isEmpty(str) || jSONObject.optInt(str, i11) == 1;
        }
        return false;
    }

    /* renamed from: a */
    public static String[] m17150a(String str) {
        String[] strArrSplit;
        String str2;
        String[] strArr = new String[2];
        try {
            String[] strArrSplit2 = str.split("\n");
            if (strArrSplit2 != null) {
                for (String str3 : strArrSplit2) {
                    if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.trim().split(Constants.COLON_SEPARATOR)) != null && strArrSplit.length == 2 && (str2 = strArrSplit[0]) != null && strArrSplit[1] != null) {
                        String strTrim = str2.trim();
                        if (strTrim.equals("Hardware") || strTrim.equals("model name")) {
                            strArr[0] = strArrSplit[1].trim();
                        } else if (strTrim.equals("vendor_id") || strTrim.equals("Processor")) {
                            strArr[1] = strArrSplit[1].trim();
                        }
                    }
                }
            }
            return strArr;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return strArr;
        }
    }
}
