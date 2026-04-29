package com.hihonor.cloudservice.oaid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.hihonor.cloudservice.oaid.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC27134b extends IInterface {

    /* renamed from: com.hihonor.cloudservice.oaid.b$a */
    public static abstract class a extends Binder implements InterfaceC27134b {

        /* renamed from: a */
        public static final /* synthetic */ int f102220a = 0;

        /* renamed from: com.hihonor.cloudservice.oaid.b$a$a, reason: collision with other inner class name */
        public static class C42209a implements InterfaceC27134b {

            /* renamed from: a */
            public IBinder f102221a;

            @Override // com.hihonor.cloudservice.oaid.InterfaceC27134b
            /* renamed from: a */
            public native void mo109254a(InterfaceC27133a interfaceC27133a);

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.hihonor.cloudservice.oaid.InterfaceC27134b
            /* renamed from: b */
            public native void mo109255b(InterfaceC27133a interfaceC27133a);

            public C42209a(IBinder iBinder) {
                this.f102221a = iBinder;
            }
        }
    }

    /* renamed from: a */
    void mo109254a(InterfaceC27133a interfaceC27133a);

    /* renamed from: b */
    void mo109255b(InterfaceC27133a interfaceC27133a);
}
