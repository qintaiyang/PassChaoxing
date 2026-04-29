package cn.fly.apc.p042a;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import cn.fly.apc.APCException;
import cn.fly.apc.C2774a;
import cn.fly.apc.C2781b;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.utils.C2963DH;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.apc.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ServiceConnectionC2776b implements ServiceConnection {

    /* renamed from: a */
    private static final String[] f2918a = {"cn.fly.FlyACService", C2797l.m3050a("020d*elegemegelggemidelgggefefm3g(ekeeej1dg")};

    /* renamed from: b */
    private static final ThreadPoolExecutor f2919b;

    /* renamed from: c */
    private final ConcurrentHashMap<String, AbstractBinderC2778d> f2920c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private final ConcurrentHashMap<String, byte[]> f2921d = new ConcurrentHashMap<>();

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            String packageName = componentName.getPackageName();
            C2780f.m2902a().m2905b("[AIDLMessager][onServiceConnected] pkg: %s", packageName);
            this.f2920c.put(packageName, AbstractBinderC2778d.m2898a(iBinder));
            byte[] bArrRemove = this.f2921d.remove(packageName);
            if (bArrRemove != null) {
                synchronized (bArrRemove) {
                    bArrRemove.notifyAll();
                }
            }
        } catch (Throwable th) {
            C2780f.m2902a().m2905b("[AIDLMessager][onServiceConnected] exception: %s", th.getMessage());
            C2780f.m2902a().m2904a(th);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        try {
            String packageName = componentName.getPackageName();
            C2780f.m2902a().m2905b("[AIDLMessager][onServiceDisconnected] pkg: %s", packageName);
            this.f2920c.remove(packageName);
        } catch (Throwable th) {
            C2780f.m2902a().m2904a(th);
            C2780f.m2902a().m2905b("[AIDLMessager][onServiceDisconnected] exception: %s", th.getMessage());
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        f2919b = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public C2774a m2887a(String str, String str2, C2774a c2774a, long j9) throws Throwable {
        C2779e c2779eTake;
        C2780f.m2902a().m2905b("[SDMG] pkg: %s, businessID: %s, apcMessage: %s, timeout: %s", str, str2, c2774a, Long.valueOf(j9));
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        try {
            Runnable runnableM2884a = m2884a(str, new C2779e(c2774a, str2, j9), j9, linkedBlockingQueue);
            if (j9 <= 0) {
                c2779eTake = linkedBlockingQueue.take();
            } else {
                C2779e c2779ePoll = linkedBlockingQueue.poll(j9, TimeUnit.MILLISECONDS);
                if (c2779ePoll == null) {
                    f2919b.remove(runnableM2884a);
                }
                c2779eTake = c2779ePoll;
            }
            if (c2779eTake != null) {
                C2774a c2774a2 = c2779eTake.f2941a;
                if (c2774a2 != null) {
                    return c2774a2;
                }
                APCException aPCException = c2779eTake.f2944d;
                if (aPCException != null) {
                    throw aPCException;
                }
            }
            throw new APCException("[SDMG] callback is null or timeout.");
        } catch (Throwable th) {
            C2780f.m2902a().m2905b("[SDMG] exception: %s", th.getMessage());
            throw new APCException(th);
        }
    }

    /* renamed from: a */
    private Runnable m2884a(final String str, final C2779e c2779e, final long j9, final BlockingQueue<C2779e> blockingQueue) {
        Runnable runnable = new Runnable() { // from class: cn.fly.apc.a.b.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    try {
                        ServiceConnectionC2776b.this.m2886a(str, c2779e);
                        blockingQueue.offer(ServiceConnectionC2776b.this.m2883a(str, c2779e, j9));
                    } catch (Throwable th) {
                        C2779e c2779e2 = null;
                        try {
                            C2779e c2779e3 = new C2779e(null, c2779e.f2942b, j9);
                            try {
                                if (th instanceof APCException) {
                                    c2779e3.f2944d = th;
                                }
                                blockingQueue.offer(c2779e3);
                            } catch (Throwable th2) {
                                th = th2;
                                c2779e2 = c2779e3;
                                blockingQueue.offer(c2779e2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (Throwable th4) {
                    C2780f.m2902a().m2904a(th4);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        f2919b.execute(runnable);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2779e m2883a(String str, C2779e c2779e, long j9) throws Throwable {
        boolean zMo2915a;
        C2780f.m2902a().m2905b("[SDMG] pkg: %s, InnerMessage: %s, timeout: %s", str, c2779e, Long.valueOf(j9));
        AbstractBinderC2778d abstractBinderC2778d = this.f2920c.get(str);
        if (abstractBinderC2778d != null) {
            try {
                if (abstractBinderC2778d.isBinderAlive()) {
                    C2780f.m2902a().m2905b("[SDMG] serverBinder %s is alive.", str);
                    return abstractBinderC2778d.mo2881a(c2779e);
                }
            } catch (RemoteException e10) {
                C2780f.m2902a().m2905b("[SDMG] serverBinder send error: %s %s", str, e10.getMessage());
                C2780f.m2902a().m2904a(e10);
            }
        }
        Intent intent = new Intent();
        boolean zBindService = false;
        for (String str2 : f2918a) {
            intent.setClassName(str, str2);
            try {
                C2780f.m2902a().m2903a("[SDMG] chk alv: " + str, new Object[0]);
                C2781b.b bVarM2897b = C2777c.m2888a().m2897b();
                if (bVarM2897b != null) {
                    zMo2915a = bVarM2897b.mo2915a(str);
                } else {
                    C2780f.m2902a().m2903a("[SDMG] WARNING: mgsRequestListener null, can not chk alv", new Object[0]);
                    zMo2915a = false;
                }
                C2780f.m2902a().m2903a("[SDMG] is [" + str + "] alv: " + zMo2915a, new Object[0]);
                if (zMo2915a) {
                    C2780f.m2902a().m2903a("[SDMG] bnd to " + intent, new Object[0]);
                    if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 34) {
                        zBindService = C2781b.m2906a().bindService(intent, this, 513);
                    } else {
                        zBindService = C2781b.m2906a().bindService(intent, this, 1);
                    }
                } else {
                    C2780f.m2902a().m2903a("[SDMG] can not bnd to " + intent, new Object[0]);
                }
                if (zBindService) {
                    break;
                }
            } catch (Throwable th) {
                throw new APCException(1002, "[SDMG] svc bnd exception: " + th.getMessage());
            }
        }
        if (zBindService) {
            C2780f.m2902a().m2905b("[SDMG] bnd to %s: s", str);
            try {
                byte[] bArr = this.f2921d.get(str);
                if (bArr == null) {
                    bArr = new byte[0];
                    this.f2921d.put(str, bArr);
                }
                byte[] bArr2 = bArr;
                synchronized (bArr2) {
                    bArr2.wait(j9);
                }
                AbstractBinderC2778d abstractBinderC2778d2 = this.f2920c.get(str);
                C2780f.m2902a().m2905b("[SDMG] svr bndr: %s %s", str, abstractBinderC2778d2);
                if (abstractBinderC2778d2 != null) {
                    try {
                        return abstractBinderC2778d2.mo2881a(c2779e);
                    } catch (RemoteException e11) {
                        throw new APCException(1004, String.format("[SDMG] snd to %s RemoteException: %s", str, e11.getMessage()));
                    }
                }
                throw new APCException(1001, String.format("svr bndr %s is null or timeout", str));
            } catch (Throwable th2) {
                C2780f.m2902a().m2905b("[SDMG] snd to %s exception: %s", str, th2.getMessage());
                throw new APCException(th2);
            }
        }
        throw new APCException(1003, String.format("[SDMG] bnd to %s: f", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2886a(String str, C2779e c2779e) {
        C2774a c2774a;
        if (c2779e == null || (c2774a = c2779e.f2941a) == null) {
            return;
        }
        C2781b.b bVarM2897b = C2777c.m2888a().m2897b();
        int i9 = c2774a.f2908a;
        C2780f.m2902a().m2903a("APCMessageType: " + i9, new Object[0]);
        if (i9 != 1 && i9 != 2) {
            if (i9 == 1001) {
                C2780f.m2902a().m2903a("Need GD. busType: 1", new Object[0]);
                if (bVarM2897b != null) {
                    bVarM2897b.mo2914a(1, str);
                    return;
                }
                return;
            }
            if (i9 != 1003) {
                if (i9 != 9004) {
                    return;
                }
                C2780f.m2902a().m2903a("Need GD. busType: 2", new Object[0]);
                if (bVarM2897b != null) {
                    bVarM2897b.mo2914a(2, str);
                    return;
                }
                return;
            }
        }
        C2780f.m2902a().m2903a("No need to call GD.", new Object[0]);
    }
}
