package com.umeng.commonsdk.statistics.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.umeng.commonsdk.utils.C30963b;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.common.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30929a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$a */
    public static final class a {

        /* renamed from: a */
        private final String f119190a;

        /* renamed from: b */
        private final boolean f119191b;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m126200b() {
            return this.f119190a;
        }

        /* renamed from: a */
        public boolean m126201a() {
            return this.f119191b;
        }

        public a(String str, boolean z11) {
            this.f119190a = str;
            this.f119191b = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$b */
    public static final class b implements ServiceConnection {

        /* renamed from: a */
        boolean f119192a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f119193b;

        private b() {
            this.f119192a = false;
            this.f119193b = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder m126202a() throws InterruptedException {
            if (this.f119192a) {
                throw new IllegalStateException();
            }
            this.f119192a = true;
            return this.f119193b.take();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                this.f119193b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$c */
    public static final class c implements IInterface {

        /* renamed from: a */
        private IBinder f119194a;

        /* renamed from: a */
        public String m126203a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f119194a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f119194a;
        }

        public c(IBinder iBinder) {
            this.f119194a = iBinder;
        }

        /* renamed from: a */
        public boolean m126204a(boolean z11) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z11 ? 1 : 0);
                this.f119194a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* renamed from: a */
    public static String m126196a(Context context) {
        try {
            a aVarM126198c = m126198c(context);
            if (aVarM126198c != null && !aVarM126198c.m126201a()) {
                return aVarM126198c.m126200b();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m126197b(Context context) {
        try {
            a aVarM126198c = m126198c(context);
            if (aVarM126198c == null) {
                return null;
            }
            return aVarM126198c.m126200b();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static a m126198c(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper() || C30963b.m126493a().m126494a(context, "com.android.vending", 0) == null) {
            return null;
        }
        b bVar = new b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (context.bindService(intent, bVar, 1)) {
            try {
                try {
                    c cVar = new c(bVar.m126202a());
                    boolean zM126204a = cVar.m126204a(true);
                    String strM126203a = "";
                    if (!zM126204a) {
                        strM126203a = cVar.m126203a();
                    }
                    a aVar = new a(strM126203a, zM126204a);
                    context.unbindService(bVar);
                    return aVar;
                } catch (Exception e11) {
                    throw e11;
                }
            } catch (Throwable th2) {
                context.unbindService(bVar);
                throw th2;
            }
        }
        throw new IOException("Google Play connection failed");
    }
}
