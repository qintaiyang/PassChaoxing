package com.baidu.xclient.gdid.p204g;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p155b.p161f.C5047d;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.xclient.gdid.C5374d;
import com.baidu.xclient.gdid.C5378f;
import com.baidu.xclient.gdid.p206j.C5386d;

/* renamed from: com.baidu.xclient.gdid.g.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5380b {

    /* renamed from: a */
    public static String f15482a;

    /* renamed from: b */
    public String f15483b = C5378f.f15478a;

    /* renamed from: a */
    public static synchronized C5380b m17094a(Context context) {
        return new C5380b(context);
    }

    /* renamed from: a */
    public final String m17095a() {
        if (TextUtils.isEmpty(f15482a)) {
            m17099b();
        }
        return f15482a;
    }

    /* renamed from: b */
    public final void m17099b() {
        try {
            f15482a = new String(C5047d.m15334a(Base64.decode(this.f15483b, 0), C5044a.m15325a(16)));
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    public C5380b(Context context) {
    }

    /* renamed from: a */
    public String m17096a(String str, String str2) {
        String str3 = C5374d.f15458c;
        String str4 = C5374d.f15459d;
        String strM17097a = "";
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb2 = new StringBuilder();
        try {
            strM17097a = m17097a(str3, str4, jCurrentTimeMillis);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        sb2.append(m17095a());
        sb2.append(str);
        sb2.append(250);
        sb2.append("/");
        sb2.append(str3);
        sb2.append("/");
        sb2.append(jCurrentTimeMillis);
        sb2.append("/");
        sb2.append(strM17097a);
        sb2.append("?skey=");
        sb2.append(str2);
        return sb2.toString();
    }

    /* renamed from: a */
    public String m17097a(String str, String str2, long j11) {
        try {
            return C5048e.m15340a(str + j11 + str2);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public byte[] m17098a(byte[] bArr, String str) {
        byte[] bArrM15266a;
        try {
            bArrM15266a = AbstractC5030c.m15266a(str.getBytes("utf-8"));
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            bArrM15266a = null;
        }
        return C5047d.m15335b(bArrM15266a, bArr);
    }
}
