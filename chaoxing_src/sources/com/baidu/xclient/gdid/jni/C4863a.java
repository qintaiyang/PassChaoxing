package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.sec.privacy.p163b.C4797b;
import com.baidu.xclient.gdid.p173j.C4860d;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.jni.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4863a {
    /* renamed from: a */
    public static Pair<Integer, Integer> m13866a(int i9, int i10, int i11) {
        if (i10 <= i9 || i9 == 0) {
            i9 = 1;
        }
        return new Pair<>(Integer.valueOf(i9), Integer.valueOf(i11));
    }

    /* renamed from: a */
    public static boolean m13867a(int i9, int i10) {
        String binaryString = Integer.toBinaryString(i10);
        return i9 <= binaryString.length() && binaryString.charAt(i9 - 1) == '1';
    }

    /* renamed from: a */
    public static boolean m13868a(Context context, JSONObject jSONObject, String str, int i9, int i10, int i11) {
        if (C4797b.m13501a(context).mo13499a() || m13867a(i10, i11)) {
            return TextUtils.isEmpty(str) || jSONObject.optInt(str, i9) == 1;
        }
        return false;
    }

    /* renamed from: a */
    public static String[] m13869a(String str) {
        String[] strArrSplit;
        String str2;
        String[] strArr = new String[2];
        try {
            String[] strArrSplit2 = str.split("\n");
            if (strArrSplit2 != null) {
                for (String str3 : strArrSplit2) {
                    if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.trim().split(":")) != null && strArrSplit.length == 2 && (str2 = strArrSplit[0]) != null && strArrSplit[1] != null) {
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
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return strArr;
        }
    }
}
