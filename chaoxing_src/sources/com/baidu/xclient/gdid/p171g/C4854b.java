package com.baidu.xclient.gdid.p171g;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p122b.p128f.C4521d;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.xclient.gdid.C4848d;
import com.baidu.xclient.gdid.C4852f;
import com.baidu.xclient.gdid.p173j.C4860d;

/* renamed from: com.baidu.xclient.gdid.g.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4854b {

    /* renamed from: a */
    public static String f13755a;

    /* renamed from: b */
    public String f13756b = C4852f.f13751a;

    /* renamed from: a */
    public static synchronized C4854b m13813a(Context context) {
        return new C4854b(context);
    }

    /* renamed from: a */
    public final String m13814a() {
        if (TextUtils.isEmpty(f13755a)) {
            m13818b();
        }
        return f13755a;
    }

    /* renamed from: b */
    public final void m13818b() {
        try {
            f13755a = new String(C4521d.m12053a(Base64.decode(this.f13756b, 0), C4518a.m12044a(16)));
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    public C4854b(Context context) {
    }

    /* renamed from: a */
    public String m13815a(String str, String str2) {
        String str3 = C4848d.f13731c;
        String str4 = C4848d.f13732d;
        String strM13816a = "";
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder();
        try {
            strM13816a = m13816a(str3, str4, jCurrentTimeMillis);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        sb.append(m13814a());
        sb.append(str);
        sb.append(250);
        sb.append("/");
        sb.append(str3);
        sb.append("/");
        sb.append(jCurrentTimeMillis);
        sb.append("/");
        sb.append(strM13816a);
        sb.append("?skey=");
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: a */
    public String m13816a(String str, String str2, long j9) {
        try {
            return C4522e.m12059a(str + j9 + str2);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }

    /* renamed from: a */
    public byte[] m13817a(byte[] bArr, String str) {
        byte[] bArrM11985a;
        try {
            bArrM11985a = AbstractC4504c.m11985a(str.getBytes("utf-8"));
        } catch (Throwable th) {
            C4860d.m13849a(th);
            bArrM11985a = null;
        }
        return C4521d.m12054b(bArrM11985a, bArr);
    }
}
