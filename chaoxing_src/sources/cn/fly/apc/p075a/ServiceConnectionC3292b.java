package cn.fly.apc.p075a;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import cn.fly.apc.APCException;
import cn.fly.apc.C3290a;
import cn.fly.apc.C3297b;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.utils.C3479DH;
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
public class ServiceConnectionC3292b implements ServiceConnection {

    /* renamed from: a */
    private static final String[] f4625a = {"cn.fly.FlyACService", C3313l.m6341a("020d*elegemegelggemidelgggefefm3g(ekeeej1dg")};

    /* renamed from: b */
    private static final ThreadPoolExecutor f4626b;

    /* renamed from: c */
    private final ConcurrentHashMap<String, AbstractBinderC3294d> f4627c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private final ConcurrentHashMap<String, byte[]> f4628d = new ConcurrentHashMap<>();

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            String packageName = componentName.getPackageName();
            C3296f.m6193a().m6196b("[AIDLMessager][onServiceConnected] pkg: %s", packageName);
            this.f4627c.put(packageName, AbstractBinderC3294d.m6189a(iBinder));
            byte[] bArrRemove = this.f4628d.remove(packageName);
            if (bArrRemove != null) {
                synchronized (bArrRemove) {
                    bArrRemove.notifyAll();
                }
            }
        } catch (Throwable th2) {
            C3296f.m6193a().m6196b("[AIDLMessager][onServiceConnected] exception: %s", th2.getMessage());
            C3296f.m6193a().m6195a(th2);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        try {
            String packageName = componentName.getPackageName();
            C3296f.m6193a().m6196b("[AIDLMessager][onServiceDisconnected] pkg: %s", packageName);
            this.f4627c.remove(packageName);
        } catch (Throwable th2) {
            C3296f.m6193a().m6195a(th2);
            C3296f.m6193a().m6196b("[AIDLMessager][onServiceDisconnected] exception: %s", th2.getMessage());
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        f4626b = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public C3290a m6178a(String str, String str2, C3290a c3290a, long j11) throws Throwable {
        C3295e c3295eTake;
        C3296f.m6193a().m6196b("[SDMG] pkg: %s, businessID: %s, apcMessage: %s, timeout: %s", str, str2, c3290a, Long.valueOf(j11));
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        try {
            Runnable runnableM6175a = m6175a(str, new C3295e(c3290a, str2, j11), j11, linkedBlockingQueue);
            if (j11 <= 0) {
                c3295eTake = linkedBlockingQueue.take();
            } else {
                C3295e c3295ePoll = linkedBlockingQueue.poll(j11, TimeUnit.MILLISECONDS);
                if (c3295ePoll == null) {
                    f4626b.remove(runnableM6175a);
                }
                c3295eTake = c3295ePoll;
            }
            if (c3295eTake != null) {
                C3290a c3290a2 = c3295eTake.f4648a;
                if (c3290a2 != null) {
                    return c3290a2;
                }
                APCException aPCException = c3295eTake.f4651d;
                if (aPCException != null) {
                    throw aPCException;
                }
            }
            throw new APCException("[SDMG] callback is null or timeout.");
        } catch (Throwable th2) {
            C3296f.m6193a().m6196b("[SDMG] exception: %s", th2.getMessage());
            throw new APCException(th2);
        }
    }

    /* renamed from: a */
    private Runnable m6175a(final String str, final C3295e c3295e, final long j11, final BlockingQueue<C3295e> blockingQueue) {
        Runnable runnable = new Runnable() { // from class: cn.fly.apc.a.b.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    try {
                        ServiceConnectionC3292b.this.m6177a(str, c3295e);
                        blockingQueue.offer(ServiceConnectionC3292b.this.m6174a(str, c3295e, j11));
                    } catch (Throwable th2) {
                        C3295e c3295e2 = null;
                        try {
                            C3295e c3295e3 = new C3295e(null, c3295e.f4649b, j11);
                            try {
                                if (th2 instanceof APCException) {
                                    c3295e3.f4651d = th2;
                                }
                                blockingQueue.offer(c3295e3);
                            } catch (Throwable th3) {
                                th = th3;
                                c3295e2 = c3295e3;
                                blockingQueue.offer(c3295e2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                } catch (Throwable th5) {
                    C3296f.m6193a().m6195a(th5);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        f4626b.execute(runnable);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C3295e m6174a(String str, C3295e c3295e, long j11) throws Throwable {
        boolean zMo6206a;
        C3296f.m6193a().m6196b("[SDMG] pkg: %s, InnerMessage: %s, timeout: %s", str, c3295e, Long.valueOf(j11));
        AbstractBinderC3294d abstractBinderC3294d = this.f4627c.get(str);
        if (abstractBinderC3294d != null) {
            try {
                if (abstractBinderC3294d.isBinderAlive()) {
                    C3296f.m6193a().m6196b("[SDMG] serverBinder %s is alive.", str);
                    return abstractBinderC3294d.mo6172a(c3295e);
                }
            } catch (RemoteException e11) {
                C3296f.m6193a().m6196b("[SDMG] serverBinder send error: %s %s", str, e11.getMessage());
                C3296f.m6193a().m6195a(e11);
            }
        }
        Intent intent = new Intent();
        boolean zBindService = false;
        for (String str2 : f4625a) {
            intent.setClassName(str, str2);
            try {
                C3296f.m6193a().m6194a("[SDMG] chk alv: " + str, new Object[0]);
                C3297b.b bVarM6188b = C3293c.m6179a().m6188b();
                if (bVarM6188b != null) {
                    zMo6206a = bVarM6188b.mo6206a(str);
                } else {
                    C3296f.m6193a().m6194a("[SDMG] WARNING: mgsRequestListener null, can not chk alv", new Object[0]);
                    zMo6206a = false;
                }
                C3296f.m6193a().m6194a("[SDMG] is [" + str + "] alv: " + zMo6206a, new Object[0]);
                if (zMo6206a) {
                    C3296f.m6193a().m6194a("[SDMG] bnd to " + intent, new Object[0]);
                    if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 34) {
                        zBindService = C3297b.m6197a().bindService(intent, this, 513);
                    } else {
                        zBindService = C3297b.m6197a().bindService(intent, this, 1);
                    }
                } else {
                    C3296f.m6193a().m6194a("[SDMG] can not bnd to " + intent, new Object[0]);
                }
                if (zBindService) {
                    break;
                }
            } catch (Throwable th2) {
                throw new APCException(1002, "[SDMG] svc bnd exception: " + th2.getMessage());
            }
        }
        if (zBindService) {
            C3296f.m6193a().m6196b("[SDMG] bnd to %s: s", str);
            try {
                byte[] bArr = this.f4628d.get(str);
                if (bArr == null) {
                    bArr = new byte[0];
                    this.f4628d.put(str, bArr);
                }
                byte[] bArr2 = bArr;
                synchronized (bArr2) {
                    bArr2.wait(j11);
                }
                AbstractBinderC3294d abstractBinderC3294d2 = this.f4627c.get(str);
                C3296f.m6193a().m6196b("[SDMG] svr bndr: %s %s", str, abstractBinderC3294d2);
                if (abstractBinderC3294d2 != null) {
                    try {
                        return abstractBinderC3294d2.mo6172a(c3295e);
                    } catch (RemoteException e12) {
                        throw new APCException(1004, String.format("[SDMG] snd to %s RemoteException: %s", str, e12.getMessage()));
                    }
                }
                throw new APCException(1001, String.format("svr bndr %s is null or timeout", str));
            } catch (Throwable th3) {
                C3296f.m6193a().m6196b("[SDMG] snd to %s exception: %s", str, th3.getMessage());
                throw new APCException(th3);
            }
        }
        throw new APCException(1003, String.format("[SDMG] bnd to %s: f", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6177a(String str, C3295e c3295e) {
        C3290a c3290a;
        if (c3295e == null || (c3290a = c3295e.f4648a) == null) {
            return;
        }
        C3297b.b bVarM6188b = C3293c.m6179a().m6188b();
        int i11 = c3290a.f4615a;
        C3296f.m6193a().m6194a("APCMessageType: " + i11, new Object[0]);
        if (i11 != 1 && i11 != 2) {
            if (i11 == 1001) {
                C3296f.m6193a().m6194a("Need GD. busType: 1", new Object[0]);
                if (bVarM6188b != null) {
                    bVarM6188b.mo6205a(1, str);
                    return;
                }
                return;
            }
            if (i11 != 1003) {
                if (i11 != 9004) {
                    return;
                }
                C3296f.m6193a().m6194a("Need GD. busType: 2", new Object[0]);
                if (bVarM6188b != null) {
                    bVarM6188b.mo6205a(2, str);
                    return;
                }
                return;
            }
        }
        C3296f.m6193a().m6194a("No need to call GD.", new Object[0]);
    }
}
