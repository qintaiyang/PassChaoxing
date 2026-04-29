package com.bun.miitmdid;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.lang.reflect.Method;
import uz.C40592d;

/* renamed from: com.bun.miitmdid.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5620x {

    /* renamed from: a */
    public static int f16675a = 2;

    /* renamed from: b */
    public static int f16676b = 4;

    /* renamed from: c */
    public static int f16677c = 5;

    /* renamed from: d */
    public static int f16678d = 6;

    /* renamed from: e */
    public static int f16679e = 7;

    /* renamed from: f */
    public IBinder f16680f;

    public C5620x() throws ClassNotFoundException {
        Method declaredMethod;
        this.f16680f = null;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            if (!((String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, "ro.build.uiversion", "")).contains("360UI") || (declaredMethod = Class.forName("android.os.ServiceManager").getDeclaredMethod("getService", String.class)) == null) {
                return;
            }
            this.f16680f = (IBinder) declaredMethod.invoke(null, "qikuid");
        } catch (Exception e11) {
            Log.e("QikuIdmanager", "Failure get qikuid service", e11);
        }
    }

    /* renamed from: a */
    public String m18471a() {
        if (this.f16680f == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            this.f16680f.transact(f16678d, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readString();
        } catch (RemoteException e11) {
            e11.printStackTrace();
            return null;
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    /* renamed from: b */
    public String m18472b() {
        if (this.f16680f == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            this.f16680f.transact(f16676b, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readString();
        } catch (RemoteException e11) {
            e11.printStackTrace();
            return null;
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    /* renamed from: c */
    public String m18473c() {
        if (this.f16680f == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            this.f16680f.transact(f16677c, parcelObtain, parcelObtain2, 0);
            return parcelObtain2.readString();
        } catch (RemoteException e11) {
            e11.printStackTrace();
            return null;
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    /* renamed from: d */
    public boolean m18474d() {
        if (this.f16680f != null) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                this.f16680f.transact(9, parcelObtain, parcelObtain2, 0);
                return parcelObtain2.readBoolean();
            } catch (RemoteException e11) {
                e11.printStackTrace();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }
        return false;
    }

    /* renamed from: e */
    public boolean m18475e() {
        if (this.f16680f != null) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                this.f16680f.transact(f16675a, parcelObtain, parcelObtain2, 0);
                return parcelObtain2.readInt() == 1;
            } catch (RemoteException e11) {
                e11.printStackTrace();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m18476f() {
        if (this.f16680f != null) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    this.f16680f.transact(f16679e, parcelObtain, parcelObtain2, 0);
                } catch (RemoteException e11) {
                    e11.printStackTrace();
                }
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }
    }
}
