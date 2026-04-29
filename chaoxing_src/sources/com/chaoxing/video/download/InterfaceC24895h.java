package com.chaoxing.video.download;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.download.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC24895h extends IInterface {

    /* renamed from: o0 */
    public static final String f94648o0 = "com.chaoxing.video.download.IFileDownloaderBinder";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.h$a */
    public static class a implements InterfaceC24895h {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.download.h$b */
    public static abstract class b extends Binder implements InterfaceC24895h {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.video.download.h$b$a */
        public static class a implements InterfaceC24895h {

            /* renamed from: a */
            public IBinder f94649a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f94649a;
            }

            /* renamed from: g */
            public String m101754g() {
                return InterfaceC24895h.f94648o0;
            }

            public a(IBinder remote) {
                this.f94649a = remote;
            }
        }

        /* renamed from: g */
        public static InterfaceC24895h m101753g(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(InterfaceC24895h.f94648o0);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC24895h)) ? new a(obj) : (InterfaceC24895h) iInterfaceQueryLocalInterface;
        }

        public b() {
            attachInterface(this, InterfaceC24895h.f94648o0);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1598968902) {
                reply.writeString(InterfaceC24895h.f94648o0);
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
