package com.baidu.mshield.p136x0.p144i;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p128f.C4521d;
import com.baidu.mshield.p136x0.p138d.C4555d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.i.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4570b {

    /* renamed from: a */
    public Context f12708a;

    /* renamed from: b */
    public String f12709b = "";

    /* renamed from: a */
    public static synchronized C4570b m12399a(Context context) {
        return new C4570b(context);
    }

    /* renamed from: a */
    public final String m12400a() {
        if (!TextUtils.isEmpty(this.f12709b)) {
            return this.f12709b;
        }
        String strM12338l = C4555d.m12338l(this.f12708a);
        if (!TextUtils.isEmpty(strM12338l)) {
            this.f12709b = strM12338l;
        }
        return this.f12709b;
    }

    /* renamed from: b */
    public String m12405b(String str) {
        StringBuilder sb = new StringBuilder();
        String strM12324c = C4555d.m12324c();
        sb.append(m12402a("p/1/r", str));
        sb.append("&msg_id=" + strM12324c);
        return sb.toString();
    }

    public C4570b(Context context) {
        this.f12708a = context;
    }

    /* renamed from: a */
    public byte[] m12404a(byte[] bArr, String str) {
        byte[] bArrM11985a = null;
        try {
            bArrM11985a = AbstractC4504c.m11985a(str.getBytes("utf-8"));
            return C4521d.m12054b(bArrM11985a, bArr);
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return bArrM11985a;
        }
    }

    /* renamed from: a */
    public String m12401a(String str) {
        return m12402a("s/5/aio", str);
    }

    /* renamed from: a */
    public final String m12403a(String str, String str2, String str3) {
        String strM12302a;
        try {
            String strM12325c = C4555d.m12325c(this.f12708a);
            String strM12327d = C4555d.m12327d(this.f12708a);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strM12302a = C4555d.m12302a(strM12325c, strM12327d, jCurrentTimeMillis);
            } catch (Throwable th) {
                C4555d.m12313a(th);
                strM12302a = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(m12400a());
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append("/" + strM12325c);
            stringBuffer.append("/" + jCurrentTimeMillis);
            stringBuffer.append("/" + strM12302a);
            stringBuffer.append("?skey=" + str2);
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("&page=" + str3);
            }
            return stringBuffer.toString();
        } catch (Throwable th2) {
            C4555d.m12313a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public final String m12402a(String str, String str2) {
        return m12403a(str, str2, "");
    }
}
