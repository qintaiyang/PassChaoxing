package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27416e1 {
    /* renamed from: a */
    public static String m110185a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str2)) {
            return m110188a(str, str2, str3) ? str2 : str4;
        }
        C27460v.m110479f("hmsSdk", "checkStrParameter() Parameter verification failure! Parameter:" + str);
        return str4;
    }

    /* renamed from: a */
    public static boolean m110186a(String str) {
        return !m110187a(C27108b.f102104k, str, 256);
    }

    /* renamed from: a */
    public static boolean m110187a(String str, String str2, int i11) {
        StringBuilder sb2;
        String str3;
        if (TextUtils.isEmpty(str2)) {
            sb2 = new StringBuilder();
            str3 = "checkString() Parameter is empty : ";
        } else {
            if (str2.length() <= i11) {
                return true;
            }
            sb2 = new StringBuilder();
            str3 = "checkString() Failure of parameter length check! Parameter:";
        }
        sb2.append(str3);
        sb2.append(str);
        C27460v.m110479f("hmsSdk", sb2.toString());
        return false;
    }

    /* renamed from: a */
    public static boolean m110188a(String str, String str2, String str3) {
        StringBuilder sb2;
        String str4;
        if (TextUtils.isEmpty(str2)) {
            sb2 = new StringBuilder();
            str4 = "checkString() Parameter is null! Parameter:";
        } else {
            if (Pattern.compile(str3).matcher(str2).matches()) {
                return true;
            }
            sb2 = new StringBuilder();
            str4 = "checkString() Parameter verification failure! Parameter:";
        }
        sb2.append(str4);
        sb2.append(str);
        C27460v.m110479f("hmsSdk", sb2.toString());
        return false;
    }

    /* renamed from: a */
    public static boolean m110189a(Map<String, String> map) {
        String str;
        if (map == null || map.size() == 0) {
            str = "onEvent() mapValue has not data.so,The data will be empty";
        } else if (map.size() == 1 && (map.get("constants") != null || map.get("_constants") != null)) {
            str = "checkMap() the key can't be constants or _constants";
        } else {
            if (map.size() <= 2048 && map.toString().length() <= 204800) {
                return true;
            }
            str = "checkMap Map data is too big! size: " + map.size() + " length: " + map.toString().length();
        }
        C27460v.m110479f("hmsSdk", str);
        return false;
    }
}
