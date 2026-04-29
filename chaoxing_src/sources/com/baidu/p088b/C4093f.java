package com.baidu.p088b;

import android.text.TextUtils;
import com.baidu.p088b.p091c.p092a.C4069c;
import com.baidu.p088b.p091c.p092a.C4073g;
import com.baidu.p088b.p096d.C4088a;
import com.baidu.p088b.p098f.C4096c;
import com.baidu.speech.utils.cuid.util.DeviceId;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4093f {

    /* renamed from: a */
    public String f8421a;

    /* renamed from: b */
    public String f8422b;

    /* renamed from: c */
    public int f8423c = 2;

    /* renamed from: d */
    private int f8424d = 0;

    /* renamed from: a */
    public static C4093f m9287a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C4093f c4093f = new C4093f();
        c4093f.f8421a = str;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        c4093f.f8424d = length;
        if (length < 14) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            c4093f.f8422b = str2;
        }
        return c4093f;
    }

    /* renamed from: b */
    public static C4093f m9290b(String str) {
        return m9291c(m9293e(str));
    }

    /* renamed from: c */
    private static C4093f m9291c(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            String str2 = "0";
            String strOptString = "0";
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!m9292d("ZGV2aWNlaWQ=").equals(next) && !m9292d("dmVy").equals(next)) {
                    strOptString = jSONObject.optString(next, "0");
                }
            }
            String string = jSONObject.getString(m9292d("ZGV2aWNlaWQ="));
            int i9 = jSONObject.getInt(m9292d("dmVy"));
            int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
            if (!TextUtils.isEmpty(string)) {
                C4093f c4093f = new C4093f();
                c4093f.f8421a = string;
                c4093f.f8423c = i9;
                c4093f.f8424d = length;
                if (length < 14) {
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    c4093f.f8422b = str2;
                }
                c4093f.m9296c();
                return c4093f;
            }
        } catch (JSONException e10) {
            C4096c.m9301a(e10);
        }
        return null;
    }

    /* renamed from: d */
    private static String m9292d(String str) {
        return new String(C4088a.m9266a(str.getBytes()));
    }

    /* renamed from: a */
    public boolean m9294a() {
        return m9289a(this.f8422b);
    }

    /* renamed from: b */
    public boolean m9295b() {
        return m9288a(this.f8424d);
    }

    /* renamed from: c */
    public boolean m9296c() {
        String str;
        if (m9295b()) {
            str = DeviceId.CUIDInfo.I_FIXED;
        } else {
            if (!m9294a()) {
                return false;
            }
            str = "0";
        }
        this.f8422b = str;
        return true;
    }

    /* renamed from: a */
    public static boolean m9288a(int i9) {
        return i9 >= 14;
    }

    /* renamed from: e */
    private static String m9293e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrM9213a = C4073g.m9213a();
            return new String(C4069c.m9197a(bArrM9213a, bArrM9213a, C4088a.m9266a(str.getBytes())));
        } catch (Exception e10) {
            C4096c.m9301a(e10);
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m9289a(String str) {
        return TextUtils.isEmpty(str);
    }
}
