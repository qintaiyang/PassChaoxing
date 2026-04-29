package com.baidu.mshield.p122b.p126d;

import android.content.Context;
import android.os.Handler;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4515a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4511a {

    /* renamed from: a */
    public C4512b f12547a;

    /* renamed from: b */
    public Context f12548b;

    /* renamed from: a */
    public String m12012a() {
        return this.f12547a.m12015a();
    }

    /* renamed from: a */
    public String m12013a(String str, byte[] bArr) throws Throwable {
        if (str != null) {
            return !C4515a.m12040d(this.f12548b) ? "" : this.f12547a.m12018a(str, bArr);
        }
        throw new IllegalArgumentException("postToServerForm request null");
    }

    public C4511a(Context context, Handler handler) {
        try {
            this.f12548b = context;
            this.f12547a = new C4512b(context, handler);
        } catch (Throwable th) {
            C4510a.m12009a(th);
        }
    }
}
