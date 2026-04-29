package com.bun.miitmdid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.bun.miitmdid.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5619w extends IInterface {

    /* renamed from: com.bun.miitmdid.w$a */
    public static abstract class a extends Binder implements InterfaceC5619w {
        /* renamed from: a */
        public static native InterfaceC5619w m18469a(IBinder iBinder);

        /* renamed from: b */
        public static native InterfaceC5619w m18470b();

        /* renamed from: com.bun.miitmdid.w$a$a, reason: collision with other inner class name */
        public static class C42053a implements InterfaceC5619w {

            /* renamed from: a */
            public static InterfaceC5619w f16673a;

            /* renamed from: b */
            public IBinder f16674b;

            @Override // com.bun.miitmdid.InterfaceC5619w
            /* renamed from: a */
            public native boolean mo18468a();

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.bun.miitmdid.InterfaceC5619w
            public native String getAAID();

            @Override // com.bun.miitmdid.InterfaceC5619w
            public native String getOAID();

            @Override // com.bun.miitmdid.InterfaceC5619w
            public native String getVAID();

            @Override // com.bun.miitmdid.InterfaceC5619w
            public native boolean isSupported();

            public C42053a(IBinder iBinder) {
                this.f16674b = iBinder;
            }
        }
    }

    /* renamed from: a */
    boolean mo18468a();

    String getAAID();

    String getOAID();

    String getVAID();

    boolean isSupported();
}
