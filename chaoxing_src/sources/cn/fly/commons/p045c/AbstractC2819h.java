package cn.fly.commons.p045c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: cn.fly.commons.c.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractC2819h {

    /* renamed from: a */
    protected final Context f3210a;

    /* renamed from: b */
    protected final String f3211b;

    /* renamed from: c */
    private boolean f3212c = false;

    /* renamed from: d */
    private String f3213d = null;

    /* renamed from: e */
    private int f3214e = 0;

    /* renamed from: cn.fly.commons.c.h$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        boolean f3215a;

        /* renamed from: c */
        private final BlockingQueue<IBinder> f3217c;

        private a() {
            this.f3215a = false;
            this.f3217c = new LinkedBlockingQueue();
        }

        /* renamed from: a */
        public IBinder m3328a(long j9) throws InterruptedException {
            if (this.f3215a) {
                throw new IllegalStateException();
            }
            this.f3215a = true;
            BlockingQueue<IBinder> blockingQueue = this.f3217c;
            if (j9 <= 0) {
                j9 = 1500;
            }
            return blockingQueue.poll(j9, TimeUnit.MILLISECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f3217c.put(iBinder);
            } catch (Throwable unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: cn.fly.commons.c.h$b */
    public static class b {

        /* renamed from: a */
        String f3218a;
    }

    /* renamed from: e */
    private synchronized void m3322e() {
        try {
            if (this.f3212c) {
                return;
            }
            if (m3321a(mo3304a()) || this.f3214e >= 4) {
                this.f3212c = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public Intent mo3304a() {
        return null;
    }

    /* renamed from: b */
    public b mo3306b() {
        return null;
    }

    /* renamed from: d */
    public synchronized String mo3327d() {
        m3322e();
        return this.f3213d;
    }

    /* renamed from: a */
    public b mo3305a(IBinder iBinder) {
        return null;
    }

    /* renamed from: c */
    public long mo3326c() {
        return (((this.f3214e - 1) * 2) + 2) * 1000;
    }

    public AbstractC2819h(Context context) {
        this.f3210a = context;
        this.f3211b = context.getPackageName();
    }

    /* renamed from: a */
    public synchronized void m3325a(String str) {
        if (str != null) {
            if (!Pattern.compile("^[0fF\\-]+").matcher(str).matches()) {
                this.f3213d = str;
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m3321a(Intent intent) {
        boolean z9;
        b bVarMo3306b;
        z9 = true;
        this.f3214e++;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            bVarMo3306b = mo3306b();
            if (bVarMo3306b == null) {
                bVarMo3306b = m3320a(this.f3210a, intent);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
        if (bVarMo3306b != null) {
            this.f3213d = bVarMo3306b.f3218a;
        } else {
            z9 = false;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        FlyLog.getInstance().m4628d("oa use time: " + jElapsedRealtime2, new Object[0]);
        return z9;
    }

    /* renamed from: a */
    public String m3324a(String str, IBinder iBinder, String str2, int i9, String... strArr) {
        Parcel parcelObtain;
        Parcel parcelObtain2;
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2 = Parcel.obtain();
            } catch (Throwable th) {
                th = th;
                parcelObtain2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            parcelObtain = null;
            parcelObtain2 = null;
        }
        try {
            parcelObtain.writeInterfaceToken(str2);
            if (strArr != null && strArr.length > 0) {
                for (String str3 : strArr) {
                    parcelObtain.writeString(str3);
                }
            }
            iBinder.transact(i9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            try {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            } catch (Throwable unused) {
            }
            return string;
        } catch (Throwable th3) {
            th = th3;
            try {
                FlyLog.getInstance().m4628d("getStringValue: " + str + " failed! " + th.getMessage(), new Object[0]);
                if (parcelObtain2 != null) {
                    try {
                        parcelObtain2.recycle();
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
                return null;
            } finally {
                if (parcelObtain2 != null) {
                    try {
                        parcelObtain2.recycle();
                    } catch (Throwable unused3) {
                    }
                }
                if (parcelObtain != null) {
                    parcelObtain.recycle();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:22:0x0058, B:24:0x005d), top: B:29:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m3323a(String str, IBinder iBinder, String str2, int i9) throws Throwable {
        Parcel parcelObtain;
        Parcel parcel;
        Parcel parcelObtain2 = null;
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2 = Parcel.obtain();
                parcelObtain.writeInterfaceToken(str2);
                iBinder.transact(i9, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                int i10 = parcelObtain2.readInt();
                try {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable unused) {
                }
                return i10;
            } catch (RemoteException unused2) {
                parcel = parcelObtain2;
                parcelObtain2 = parcelObtain;
                try {
                    FlyLog.getInstance().m4628d("getIntValue: " + str + " failed! (remoteException)", new Object[0]);
                    if (parcel != null) {
                        try {
                            parcel.recycle();
                        } catch (Throwable unused3) {
                            return 0;
                        }
                    }
                    if (parcelObtain2 != null) {
                        parcelObtain2.recycle();
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    parcelObtain = parcelObtain2;
                    parcelObtain2 = parcel;
                    if (parcelObtain2 != null) {
                        try {
                            parcelObtain2.recycle();
                        } catch (Throwable unused4) {
                            throw th;
                        }
                    }
                    if (parcelObtain != null) {
                        parcelObtain.recycle();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (parcelObtain2 != null) {
                }
                if (parcelObtain != null) {
                }
                throw th;
            }
        } catch (RemoteException unused5) {
            parcel = null;
        } catch (Throwable th3) {
            th = th3;
            parcelObtain = null;
        }
    }

    /* renamed from: a */
    private b m3320a(Context context, Intent intent) throws Throwable {
        boolean zBindService;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a aVar = new a();
            try {
                if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 34) {
                    zBindService = context.bindService(intent, aVar, 513);
                } else {
                    zBindService = context.bindService(intent, aVar, 1);
                }
                if (intent == null || !zBindService) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("bind service ");
                    sb.append(intent == null ? "null" : intent.getComponent());
                    sb.append(" failed!");
                    throw new Throwable(sb.toString());
                }
                long jMo3326c = mo3326c();
                FlyLog.getInstance().m4628d("wte " + jMo3326c, new Object[0]);
                IBinder iBinderM3328a = aVar.m3328a(mo3326c());
                if (iBinderM3328a == null) {
                    throw new Throwable("get binder " + intent.getComponent() + " failed!");
                }
                b bVarMo3305a = mo3305a(iBinderM3328a);
                try {
                    context.unbindService(aVar);
                    return bVarMo3305a;
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                    return bVarMo3305a;
                }
            } catch (Throwable th2) {
                try {
                    context.unbindService(aVar);
                } catch (Throwable th3) {
                    FlyLog.getInstance().m4629d(th3);
                }
                throw th2;
            }
        }
        throw new Throwable("unable to invoke in main thread!");
    }
}
