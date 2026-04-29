package com.hihonor.ads.identifier;

import android.content.Context;
import android.os.Bundle;
import com.hihonor.ads.identifier.AdvertisingIdClient;
import com.hihonor.cloudservice.oaid.InterfaceC27133a;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.hihonor.ads.identifier.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27130a {

    /* renamed from: a */
    public AdvertisingIdClient.Info f102208a;

    /* renamed from: b */
    public Context f102209b;

    /* renamed from: c */
    public final a f102210c = new a();

    /* renamed from: d */
    public final b f102211d = new b();

    /* renamed from: e */
    public final CountDownLatch f102212e = new CountDownLatch(2);

    /* renamed from: com.hihonor.ads.identifier.a$a */
    public class a extends InterfaceC27133a.a {
        @Override // com.hihonor.cloudservice.oaid.InterfaceC27133a
        /* renamed from: a */
        public native void mo109249a(int i11, long j11, boolean z11, float f11, double d11, String str);

        @Override // com.hihonor.cloudservice.oaid.InterfaceC27133a
        /* renamed from: a */
        public native void mo109250a(int i11, Bundle bundle);

        public a() {
        }
    }

    /* renamed from: com.hihonor.ads.identifier.a$b */
    public class b extends InterfaceC27133a.a {
        @Override // com.hihonor.cloudservice.oaid.InterfaceC27133a
        /* renamed from: a */
        public native void mo109249a(int i11, long j11, boolean z11, float f11, double d11, String str);

        @Override // com.hihonor.cloudservice.oaid.InterfaceC27133a
        /* renamed from: a */
        public native void mo109250a(int i11, Bundle bundle);

        public b() {
        }
    }

    /* renamed from: a */
    public static native void m109246a(C27130a c27130a);

    /* renamed from: a */
    public final native void m109247a();

    /* renamed from: a */
    public native boolean m109248a(Context context);
}
