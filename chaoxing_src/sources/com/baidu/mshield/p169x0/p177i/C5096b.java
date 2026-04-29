package com.baidu.mshield.p169x0.p177i;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p161f.C5047d;
import com.baidu.mshield.p169x0.p171d.C5081d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.i.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5096b {

    /* renamed from: a */
    public Context f14435a;

    /* renamed from: b */
    public String f14436b = "";

    /* renamed from: a */
    public static synchronized C5096b m15680a(Context context) {
        return new C5096b(context);
    }

    /* renamed from: a */
    public final String m15681a() {
        if (!TextUtils.isEmpty(this.f14436b)) {
            return this.f14436b;
        }
        String strM15619l = C5081d.m15619l(this.f14435a);
        if (!TextUtils.isEmpty(strM15619l)) {
            this.f14436b = strM15619l;
        }
        return this.f14436b;
    }

    /* renamed from: b */
    public String m15686b(String str) {
        StringBuilder sb2 = new StringBuilder();
        String strM15605c = C5081d.m15605c();
        sb2.append(m15683a("p/1/r", str));
        sb2.append("&msg_id=" + strM15605c);
        return sb2.toString();
    }

    public C5096b(Context context) {
        this.f14435a = context;
    }

    /* renamed from: a */
    public byte[] m15685a(byte[] bArr, String str) {
        byte[] bArrM15266a = null;
        try {
            bArrM15266a = AbstractC5030c.m15266a(str.getBytes("utf-8"));
            return C5047d.m15335b(bArrM15266a, bArr);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return bArrM15266a;
        }
    }

    /* renamed from: a */
    public String m15682a(String str) {
        return m15683a("s/5/aio", str);
    }

    /* renamed from: a */
    public final String m15684a(String str, String str2, String str3) {
        String strM15583a;
        try {
            String strM15606c = C5081d.m15606c(this.f14435a);
            String strM15608d = C5081d.m15608d(this.f14435a);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strM15583a = C5081d.m15583a(strM15606c, strM15608d, jCurrentTimeMillis);
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
                strM15583a = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(m15681a());
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append("/" + strM15606c);
            stringBuffer.append("/" + jCurrentTimeMillis);
            stringBuffer.append("/" + strM15583a);
            stringBuffer.append("?skey=" + str2);
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("&page=" + str3);
            }
            return stringBuffer.toString();
        } catch (Throwable th3) {
            C5081d.m15594a(th3);
            return "";
        }
    }

    /* renamed from: a */
    public final String m15683a(String str, String str2) {
        return m15684a(str, str2, "");
    }
}
