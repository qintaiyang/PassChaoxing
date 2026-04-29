package com.hihonor.cloudservice.oaid;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.hihonor.cloudservice.oaid.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC27133a extends IInterface {
    /* renamed from: a */
    void mo109249a(int i11, long j11, boolean z11, float f11, double d11, String str);

    /* renamed from: a */
    void mo109250a(int i11, Bundle bundle);

    /* renamed from: com.hihonor.cloudservice.oaid.a$a */
    public static abstract class a extends Binder implements InterfaceC27133a {
        @Override // android.os.IInterface
        public native IBinder asBinder();

        @Override // android.os.Binder
        public native boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12);

        public a() {
            attachInterface(this, "com.hihonor.cloudservice.oaid.IOAIDCallBack");
        }
    }
}
