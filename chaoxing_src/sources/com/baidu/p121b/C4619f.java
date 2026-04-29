package com.baidu.p121b;

import android.text.TextUtils;
import com.baidu.p121b.p124c.p125a.C4595c;
import com.baidu.p121b.p124c.p125a.C4599g;
import com.baidu.p121b.p129d.C4614a;
import com.baidu.p121b.p131f.C4622c;
import com.baidu.speech.utils.cuid.util.DeviceId;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4619f {

    /* renamed from: a */
    public String f10148a;

    /* renamed from: b */
    public String f10149b;

    /* renamed from: c */
    public int f10150c = 2;

    /* renamed from: d */
    private int f10151d = 0;

    /* renamed from: a */
    public static C4619f m12568a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C4619f c4619f = new C4619f();
        c4619f.f10148a = str;
        int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
        c4619f.f10151d = length;
        if (length < 14) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            c4619f.f10149b = str2;
        }
        return c4619f;
    }

    /* renamed from: b */
    public static C4619f m12571b(String str) {
        return m12572c(m12574e(str));
    }

    /* renamed from: c */
    private static C4619f m12572c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator itKeys = jSONObject.keys();
            String str2 = "0";
            String strOptString = "0";
            while (itKeys.hasNext()) {
                String str3 = (String) itKeys.next();
                if (!m12573d("ZGV2aWNlaWQ=").equals(str3) && !m12573d("dmVy").equals(str3)) {
                    strOptString = jSONObject.optString(str3, "0");
                }
            }
            String string = jSONObject.getString(m12573d("ZGV2aWNlaWQ="));
            int i11 = jSONObject.getInt(m12573d("dmVy"));
            int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
            if (!TextUtils.isEmpty(string)) {
                C4619f c4619f = new C4619f();
                c4619f.f10148a = string;
                c4619f.f10150c = i11;
                c4619f.f10151d = length;
                if (length < 14) {
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    c4619f.f10149b = str2;
                }
                c4619f.m12577c();
                return c4619f;
            }
        } catch (JSONException e11) {
            C4622c.m12582a(e11);
        }
        return null;
    }

    /* renamed from: d */
    private static String m12573d(String str) {
        return new String(C4614a.m12547a(str.getBytes()));
    }

    /* renamed from: a */
    public boolean m12575a() {
        return m12570a(this.f10149b);
    }

    /* renamed from: b */
    public boolean m12576b() {
        return m12569a(this.f10151d);
    }

    /* renamed from: c */
    public boolean m12577c() {
        String str;
        if (m12576b()) {
            str = DeviceId.CUIDInfo.I_FIXED;
        } else {
            if (!m12575a()) {
                return false;
            }
            str = "0";
        }
        this.f10149b = str;
        return true;
    }

    /* renamed from: a */
    public static boolean m12569a(int i11) {
        return i11 >= 14;
    }

    /* renamed from: e */
    private static String m12574e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrM12494a = C4599g.m12494a();
            return new String(C4595c.m12478a(bArrM12494a, bArrM12494a, C4614a.m12547a(str.getBytes())));
        } catch (Exception e11) {
            C4622c.m12582a(e11);
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m12570a(String str) {
        return TextUtils.isEmpty(str);
    }
}
