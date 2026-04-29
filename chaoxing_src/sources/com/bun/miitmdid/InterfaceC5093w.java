package com.bun.miitmdid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.bun.miitmdid.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5093w extends IInterface {

    /* renamed from: com.bun.miitmdid.w$a */
    public static abstract class a extends Binder implements InterfaceC5093w {
        /* renamed from: a */
        public static native InterfaceC5093w m15199a(IBinder iBinder);

        /* renamed from: b */
        public static native InterfaceC5093w m15200b();

        /* renamed from: com.bun.miitmdid.w$a$a, reason: collision with other inner class name */
        public static class C7986a implements InterfaceC5093w {

            /* renamed from: a */
            public static InterfaceC5093w f14946a;

            /* renamed from: b */
            public IBinder f14947b;

            @Override // com.bun.miitmdid.InterfaceC5093w
            /* renamed from: a */
            public native boolean mo15198a();

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.bun.miitmdid.InterfaceC5093w
            public native String getAAID();

            @Override // com.bun.miitmdid.InterfaceC5093w
            public native String getOAID();

            @Override // com.bun.miitmdid.InterfaceC5093w
            public native String getVAID();

            @Override // com.bun.miitmdid.InterfaceC5093w
            public native boolean isSupported();

            public C7986a(IBinder iBinder) {
                this.f14947b = iBinder;
            }
        }
    }

    /* renamed from: a */
    boolean mo15198a();

    String getAAID();

    String getOAID();

    String getVAID();

    boolean isSupported();
}
