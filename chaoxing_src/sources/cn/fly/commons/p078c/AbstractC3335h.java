package cn.fly.commons.p078c;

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
import cn.fly.tools.utils.C3479DH;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: cn.fly.commons.c.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractC3335h {

    /* renamed from: a */
    protected final Context f4917a;

    /* renamed from: b */
    protected final String f4918b;

    /* renamed from: c */
    private boolean f4919c = false;

    /* renamed from: d */
    private String f4920d = null;

    /* renamed from: e */
    private int f4921e = 0;

    /* renamed from: cn.fly.commons.c.h$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        boolean f4922a;

        /* renamed from: c */
        private final BlockingQueue<IBinder> f4924c;

        private a() {
            this.f4922a = false;
            this.f4924c = new LinkedBlockingQueue();
        }

        /* renamed from: a */
        public IBinder m6619a(long j11) throws InterruptedException {
            if (this.f4922a) {
                throw new IllegalStateException();
            }
            this.f4922a = true;
            BlockingQueue<IBinder> blockingQueue = this.f4924c;
            if (j11 <= 0) {
                j11 = 1500;
            }
            return blockingQueue.poll(j11, TimeUnit.MILLISECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f4924c.put(iBinder);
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
        String f4925a;
    }

    /* renamed from: e */
    private synchronized void m6613e() {
        try {
            if (this.f4919c) {
                return;
            }
            if (m6612a(mo6595a()) || this.f4921e >= 4) {
                this.f4919c = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public Intent mo6595a() {
        return null;
    }

    /* renamed from: b */
    public b mo6597b() {
        return null;
    }

    /* renamed from: d */
    public synchronized String mo6618d() {
        m6613e();
        return this.f4920d;
    }

    /* renamed from: a */
    public b mo6596a(IBinder iBinder) {
        return null;
    }

    /* renamed from: c */
    public long mo6617c() {
        return (((this.f4921e - 1) * 2) + 2) * 1000;
    }

    public AbstractC3335h(Context context) {
        this.f4917a = context;
        this.f4918b = context.getPackageName();
    }

    /* renamed from: a */
    public synchronized void m6616a(String str) {
        if (str != null) {
            if (!Pattern.compile("^[0fF\\-]+").matcher(str).matches()) {
                this.f4920d = str;
            }
        }
    }

    /* renamed from: a */
    private synchronized boolean m6612a(Intent intent) {
        boolean z11;
        b bVarMo6597b;
        z11 = true;
        this.f4921e++;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            bVarMo6597b = mo6597b();
            if (bVarMo6597b == null) {
                bVarMo6597b = m6611a(this.f4917a, intent);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
        if (bVarMo6597b != null) {
            this.f4920d = bVarMo6597b.f4925a;
        } else {
            z11 = false;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        FlyLog.getInstance().m7919d("oa use time: " + jElapsedRealtime2, new Object[0]);
        return z11;
    }

    /* renamed from: a */
    public String m6615a(String str, IBinder iBinder, String str2, int i11, String... strArr) {
        Parcel parcelObtain;
        Parcel parcelObtain2;
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2 = Parcel.obtain();
            } catch (Throwable th2) {
                th = th2;
                parcelObtain2 = null;
            }
        } catch (Throwable th3) {
            th = th3;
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
            iBinder.transact(i11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            try {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            } catch (Throwable unused) {
            }
            return string;
        } catch (Throwable th4) {
            th = th4;
            try {
                FlyLog.getInstance().m7919d("getStringValue: " + str + " failed! " + th.getMessage(), new Object[0]);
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
    public int m6614a(String str, IBinder iBinder, String str2, int i11) throws Throwable {
        Parcel parcelObtain;
        Parcel parcel;
        Parcel parcelObtain2 = null;
        try {
            parcelObtain = Parcel.obtain();
            try {
                parcelObtain2 = Parcel.obtain();
                parcelObtain.writeInterfaceToken(str2);
                iBinder.transact(i11, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                int i12 = parcelObtain2.readInt();
                try {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable unused) {
                }
                return i12;
            } catch (RemoteException unused2) {
                parcel = parcelObtain2;
                parcelObtain2 = parcelObtain;
                try {
                    FlyLog.getInstance().m7919d("getIntValue: " + str + " failed! (remoteException)", new Object[0]);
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
                } catch (Throwable th2) {
                    th = th2;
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
            } catch (Throwable th3) {
                th = th3;
                if (parcelObtain2 != null) {
                }
                if (parcelObtain != null) {
                }
                throw th;
            }
        } catch (RemoteException unused5) {
            parcel = null;
        } catch (Throwable th4) {
            th = th4;
            parcelObtain = null;
        }
    }

    /* renamed from: a */
    private b m6611a(Context context, Intent intent) throws Throwable {
        boolean zBindService;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a aVar = new a();
            try {
                if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 34) {
                    zBindService = context.bindService(intent, aVar, 513);
                } else {
                    zBindService = context.bindService(intent, aVar, 1);
                }
                if (intent == null || !zBindService) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("bind service ");
                    sb2.append(intent == null ? "null" : intent.getComponent());
                    sb2.append(" failed!");
                    throw new Throwable(sb2.toString());
                }
                long jMo6617c = mo6617c();
                FlyLog.getInstance().m7919d("wte " + jMo6617c, new Object[0]);
                IBinder iBinderM6619a = aVar.m6619a(mo6617c());
                if (iBinderM6619a == null) {
                    throw new Throwable("get binder " + intent.getComponent() + " failed!");
                }
                b bVarMo6596a = mo6596a(iBinderM6619a);
                try {
                    context.unbindService(aVar);
                    return bVarMo6596a;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                    return bVarMo6596a;
                }
            } catch (Throwable th3) {
                try {
                    context.unbindService(aVar);
                } catch (Throwable th4) {
                    FlyLog.getInstance().m7920d(th4);
                }
                throw th3;
            }
        }
        throw new Throwable("unable to invoke in main thread!");
    }
}
