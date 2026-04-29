package com.baidu.mshield.p155b.p159d;

import android.content.Context;
import android.os.Handler;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5041a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5037a {

    /* renamed from: a */
    public C5038b f14274a;

    /* renamed from: b */
    public Context f14275b;

    /* renamed from: a */
    public String m15293a() {
        return this.f14274a.m15296a();
    }

    /* renamed from: a */
    public String m15294a(String str, byte[] bArr) throws Throwable {
        if (str != null) {
            return !C5041a.m15321d(this.f14275b) ? "" : this.f14274a.m15299a(str, bArr);
        }
        throw new IllegalArgumentException("postToServerForm request null");
    }

    public C5037a(Context context, Handler handler) {
        try {
            this.f14275b = context;
            this.f14274a = new C5038b(context, handler);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
        }
    }
}
