package cn.fly.commons.p030c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.core.view.InputDeviceCompat;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: cn.fly.commons.c.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractC2736h {

    /* renamed from: a */
    protected final Context f2968a;

    /* renamed from: b */
    protected final String f2969b;

    /* renamed from: c */
    private boolean f2970c = false;

    /* renamed from: d */
    private String f2971d = null;

    /* renamed from: e */
    private int f2972e = 0;

    /* renamed from: cn.fly.commons.c.h$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        boolean f2973a;

        /* renamed from: c */
        private final BlockingQueue<IBinder> f2975c;

        private a() {
            this.f2973a = false;
            this.f2975c = new LinkedBlockingQueue();
        }

        /* renamed from: a */
        public IBinder m3049a(long j2) throws InterruptedException {
            if (this.f2973a) {
                throw new IllegalStateException();
            }
            this.f2973a = true;
            BlockingQueue<IBinder> blockingQueue = this.f2975c;
            if (j2 <= 0) {
                j2 = 1500;
            }
            return blockingQueue.poll(j2, TimeUnit.MILLISECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f2975c.put(iBinder);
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
        String f2976a;
    }

    /* renamed from: e */
    private synchronized void m3043e() {
        try {
            if (this.f2970c) {
                return;
            }
            if (m3042a(mo3024a()) || this.f2972e >= 4) {
                this.f2970c = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public Intent mo3024a() {
        return null;
    }

    /* renamed from: b */
    public b mo3027b() {
        return null;
    }

    /* renamed from: d */
    public synchronized String mo3048d() {
        m3043e();
        return this.f2971d;
    }

    /* renamed from: a */
    public b mo3025a(IBinder iBinder) {
        return null;
    }

    /* renamed from: c */
    public long mo3047c() {
        return (((this.f2972e - 1) * 2) + 2) * 1000;
    }

    public AbstractC2736h(Context context) {
        this.f2968a = context;
        this.f2969b = context.getPackageName();
    }

    /* renamed from: a */
    public synchronized void m3046a(String str) {
        if (str != null) {
            if (!Pattern.compile("^[0fF\\-]+").matcher(str).matches()) {
                this.f2971d = str;
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m3042a(Intent intent) {
        boolean z;
        b bVarMo3027b;
        z = true;
        this.f2972e++;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            bVarMo3027b = mo3027b();
            if (bVarMo3027b == null) {
                bVarMo3027b = m3041a(this.f2968a, intent);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (bVarMo3027b != null) {
            this.f2971d = bVarMo3027b.f2976a;
        } else {
            z = false;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        FlyLog.getInstance().d("oa use time: " + jElapsedRealtime2, new Object[0]);
        return z;
    }

    /* renamed from: a */
    public String m3045a(String str, IBinder iBinder, String str2, int i2, String... strArr) {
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
            iBinder.transact(i2, parcelObtain, parcelObtain2, 0);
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
                FlyLog.getInstance().d("getStringValue: " + str + " failed! " + th.getMessage(), new Object[0]);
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
    public int m3044a(String str, IBinder iBinder, String str2, int i2) throws Throwable {
        Parcel parcelObtain;
        Parcel parcel;
        Parcel parcelObtain2 = null;
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2 = Parcel.obtain();
                parcelObtain.writeInterfaceToken(str2);
                iBinder.transact(i2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                int i3 = parcelObtain2.readInt();
                try {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable unused) {
                }
                return i3;
            } catch (RemoteException unused2) {
                parcel = parcelObtain2;
                parcelObtain2 = parcelObtain;
                try {
                    FlyLog.getInstance().d("getIntValue: " + str + " failed! (remoteException)", new Object[0]);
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
    private b m3041a(Context context, Intent intent) throws Throwable {
        boolean zBindService;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a aVar = new a();
            try {
                if (DH.SyncMtd.getOSVersionIntForFly() >= 34) {
                    zBindService = context.bindService(intent, aVar, InputDeviceCompat.SOURCE_DPAD);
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
                long jMo3047c = mo3047c();
                FlyLog.getInstance().d("wte " + jMo3047c, new Object[0]);
                IBinder iBinderM3049a = aVar.m3049a(mo3047c());
                if (iBinderM3049a == null) {
                    throw new Throwable("get binder " + intent.getComponent() + " failed!");
                }
                b bVarMo3025a = mo3025a(iBinderM3049a);
                try {
                    context.unbindService(aVar);
                    return bVarMo3025a;
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                    return bVarMo3025a;
                }
            } catch (Throwable th2) {
                try {
                    context.unbindService(aVar);
                } catch (Throwable th3) {
                    FlyLog.getInstance().d(th3);
                }
                throw th2;
            }
        }
        throw new Throwable("unable to invoke in main thread!");
    }
}
