package cn.fly.apc.p027a;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import cn.fly.apc.APCException;
import cn.fly.apc.C2691a;
import cn.fly.apc.C2698b;
import cn.fly.commons.p028a.C2714l;
import cn.fly.tools.utils.DH;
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
public class ServiceConnectionC2693b implements ServiceConnection {

    /* renamed from: a */
    private static final String[] f2676a = {"cn.fly.FlyACService", C2714l.m2750a("020d*elegemegelggemidelgggefefm3g(ekeeej1dg")};

    /* renamed from: b */
    private static final ThreadPoolExecutor f2677b;

    /* renamed from: c */
    private final ConcurrentHashMap<String, AbstractBinderC2695d> f2678c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private final ConcurrentHashMap<String, byte[]> f2679d = new ConcurrentHashMap<>();

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            String packageName = componentName.getPackageName();
            C2697f.m2597a().m2600b("[AIDLMessager][onServiceConnected] pkg: %s", packageName);
            this.f2678c.put(packageName, AbstractBinderC2695d.m2593a(iBinder));
            byte[] bArrRemove = this.f2679d.remove(packageName);
            if (bArrRemove != null) {
                synchronized (bArrRemove) {
                    bArrRemove.notifyAll();
                }
            }
        } catch (Throwable th) {
            C2697f.m2597a().m2600b("[AIDLMessager][onServiceConnected] exception: %s", th.getMessage());
            C2697f.m2597a().m2599a(th);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        try {
            String packageName = componentName.getPackageName();
            C2697f.m2597a().m2600b("[AIDLMessager][onServiceDisconnected] pkg: %s", packageName);
            this.f2678c.remove(packageName);
        } catch (Throwable th) {
            C2697f.m2597a().m2599a(th);
            C2697f.m2597a().m2600b("[AIDLMessager][onServiceDisconnected] exception: %s", th.getMessage());
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        f2677b = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public C2691a m2582a(String str, String str2, C2691a c2691a, long j2) throws Throwable {
        C2696e c2696eTake;
        C2697f.m2597a().m2600b("[SDMG] pkg: %s, businessID: %s, apcMessage: %s, timeout: %s", str, str2, c2691a, Long.valueOf(j2));
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        try {
            Runnable runnableM2579a = m2579a(str, new C2696e(c2691a, str2, j2), j2, linkedBlockingQueue);
            if (j2 <= 0) {
                c2696eTake = linkedBlockingQueue.take();
            } else {
                C2696e c2696ePoll = linkedBlockingQueue.poll(j2, TimeUnit.MILLISECONDS);
                if (c2696ePoll == null) {
                    f2677b.remove(runnableM2579a);
                }
                c2696eTake = c2696ePoll;
            }
            if (c2696eTake != null) {
                C2691a c2691a2 = c2696eTake.f2699a;
                if (c2691a2 != null) {
                    return c2691a2;
                }
                APCException aPCException = c2696eTake.f2702d;
                if (aPCException != null) {
                    throw aPCException;
                }
            }
            throw new APCException("[SDMG] callback is null or timeout.");
        } catch (Throwable th) {
            C2697f.m2597a().m2600b("[SDMG] exception: %s", th.getMessage());
            throw new APCException(th);
        }
    }

    /* renamed from: a */
    private Runnable m2579a(final String str, final C2696e c2696e, final long j2, final BlockingQueue<C2696e> blockingQueue) {
        Runnable runnable = new Runnable() { // from class: cn.fly.apc.a.b.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    try {
                        ServiceConnectionC2693b.this.m2581a(str, c2696e);
                        blockingQueue.offer(ServiceConnectionC2693b.this.m2578a(str, c2696e, j2));
                    } catch (Throwable th) {
                        C2696e c2696e2 = null;
                        try {
                            C2696e c2696e3 = new C2696e(null, c2696e.f2700b, j2);
                            try {
                                if (th instanceof APCException) {
                                    c2696e3.f2702d = th;
                                }
                                blockingQueue.offer(c2696e3);
                            } catch (Throwable th2) {
                                th = th2;
                                c2696e2 = c2696e3;
                                blockingQueue.offer(c2696e2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (Throwable th4) {
                    C2697f.m2597a().m2599a(th4);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        f2677b.execute(runnable);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2696e m2578a(String str, C2696e c2696e, long j2) throws Throwable {
        boolean zMo2610a;
        C2697f.m2597a().m2600b("[SDMG] pkg: %s, InnerMessage: %s, timeout: %s", str, c2696e, Long.valueOf(j2));
        AbstractBinderC2695d abstractBinderC2695d = this.f2678c.get(str);
        if (abstractBinderC2695d != null) {
            try {
                if (abstractBinderC2695d.isBinderAlive()) {
                    C2697f.m2597a().m2600b("[SDMG] serverBinder %s is alive.", str);
                    return abstractBinderC2695d.mo2576a(c2696e);
                }
            } catch (RemoteException e2) {
                C2697f.m2597a().m2600b("[SDMG] serverBinder send error: %s %s", str, e2.getMessage());
                C2697f.m2597a().m2599a(e2);
            }
        }
        Intent intent = new Intent();
        boolean zBindService = false;
        for (String str2 : f2676a) {
            intent.setClassName(str, str2);
            try {
                C2697f.m2597a().m2598a("[SDMG] chk alv: " + str, new Object[0]);
                C2698b.b bVarM2592b = C2694c.m2583a().m2592b();
                if (bVarM2592b != null) {
                    zMo2610a = bVarM2592b.mo2610a(str);
                } else {
                    C2697f.m2597a().m2598a("[SDMG] WARNING: mgsRequestListener null, can not chk alv", new Object[0]);
                    zMo2610a = false;
                }
                C2697f.m2597a().m2598a("[SDMG] is [" + str + "] alv: " + zMo2610a, new Object[0]);
                if (zMo2610a) {
                    C2697f.m2597a().m2598a("[SDMG] bnd to " + intent, new Object[0]);
                    if (DH.SyncMtd.getOSVersionIntForFly() >= 34) {
                        zBindService = C2698b.m2601a().bindService(intent, this, InputDeviceCompat.SOURCE_DPAD);
                    } else {
                        zBindService = C2698b.m2601a().bindService(intent, this, 1);
                    }
                } else {
                    C2697f.m2597a().m2598a("[SDMG] can not bnd to " + intent, new Object[0]);
                }
                if (zBindService) {
                    break;
                }
            } catch (Throwable th) {
                throw new APCException(PointerIconCompat.TYPE_HAND, "[SDMG] svc bnd exception: " + th.getMessage());
            }
        }
        if (zBindService) {
            C2697f.m2597a().m2600b("[SDMG] bnd to %s: s", str);
            try {
                byte[] bArr = this.f2679d.get(str);
                if (bArr == null) {
                    bArr = new byte[0];
                    this.f2679d.put(str, bArr);
                }
                byte[] bArr2 = bArr;
                synchronized (bArr2) {
                    bArr2.wait(j2);
                }
                AbstractBinderC2695d abstractBinderC2695d2 = this.f2678c.get(str);
                C2697f.m2597a().m2600b("[SDMG] svr bndr: %s %s", str, abstractBinderC2695d2);
                if (abstractBinderC2695d2 != null) {
                    try {
                        return abstractBinderC2695d2.mo2576a(c2696e);
                    } catch (RemoteException e3) {
                        throw new APCException(PointerIconCompat.TYPE_WAIT, String.format("[SDMG] snd to %s RemoteException: %s", str, e3.getMessage()));
                    }
                }
                throw new APCException(PointerIconCompat.TYPE_CONTEXT_MENU, String.format("svr bndr %s is null or timeout", str));
            } catch (Throwable th2) {
                C2697f.m2597a().m2600b("[SDMG] snd to %s exception: %s", str, th2.getMessage());
                throw new APCException(th2);
            }
        }
        throw new APCException(PointerIconCompat.TYPE_HELP, String.format("[SDMG] bnd to %s: f", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2581a(String str, C2696e c2696e) {
        C2691a c2691a;
        if (c2696e == null || (c2691a = c2696e.f2699a) == null) {
            return;
        }
        C2698b.b bVarM2592b = C2694c.m2583a().m2592b();
        int i2 = c2691a.f2666a;
        C2697f.m2597a().m2598a("APCMessageType: " + i2, new Object[0]);
        if (i2 != 1 && i2 != 2) {
            if (i2 == 1001) {
                C2697f.m2597a().m2598a("Need GD. busType: 1", new Object[0]);
                if (bVarM2592b != null) {
                    bVarM2592b.mo2609a(1, str);
                    return;
                }
                return;
            }
            if (i2 != 1003) {
                if (i2 != 9004) {
                    return;
                }
                C2697f.m2597a().m2598a("Need GD. busType: 2", new Object[0]);
                if (bVarM2592b != null) {
                    bVarM2592b.mo2609a(2, str);
                    return;
                }
                return;
            }
        }
        C2697f.m2597a().m2598a("No need to call GD.", new Object[0]);
    }
}
