package p933rx.internal.schedulers;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.util.C39916i;
import p933rx.internal.util.C39919l;
import p933rx.internal.util.RxThreadFactory;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39871g extends AbstractC39672h.a implements InterfaceC39924m {

    /* renamed from: d */
    public static final String f145443d = "rx.scheduler.jdk6.purge-force";

    /* renamed from: e */
    public static final String f145444e = "RxSchedulerPurge-";

    /* renamed from: f */
    public static final boolean f145445f;

    /* renamed from: j */
    public static volatile Object f145449j;

    /* renamed from: a */
    public final ScheduledExecutorService f145451a;

    /* renamed from: b */
    public volatile boolean f145452b;

    /* renamed from: k */
    public static final Object f145450k = new Object();

    /* renamed from: h */
    public static final ConcurrentHashMap<ScheduledThreadPoolExecutor, ScheduledThreadPoolExecutor> f145447h = new ConcurrentHashMap<>();

    /* renamed from: i */
    public static final AtomicReference<ScheduledExecutorService> f145448i = new AtomicReference<>();

    /* renamed from: c */
    public static final String f145442c = "rx.scheduler.jdk6.purge-frequency-millis";

    /* renamed from: g */
    public static final int f145446g = Integer.getInteger(f145442c, 1000).intValue();

    @Override // p933rx.AbstractC39672h.a
    public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
        return schedule(interfaceC39645a, 0L, null);
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        this.f145452b = true;
        this.f145451a.shutdownNow();
        m162085g(this.f145451a);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.g$a */
    public static class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39871g.m162082D();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    static {
        boolean z11 = Boolean.getBoolean(f145443d);
        int iM162209a = C39916i.m162209a();
        f145445f = !z11 && (iM162209a == 0 || iM162209a >= 21);
    }

    /* renamed from: D */
    public static void m162082D() {
        try {
            Iterator<ScheduledThreadPoolExecutor> it = f145447h.keySet().iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor next = it.next();
                if (next.isShutdown()) {
                    it.remove();
                } else {
                    next.purge();
                }
            }
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            C33015c.m134136I(th2);
        }
    }

    /* renamed from: E */
    public static void m162083E(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f145448i;
            if (atomicReference.get() != null) {
                break;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory(f145444e));
            if (C0959k.m1530a(atomicReference, null, scheduledExecutorServiceNewScheduledThreadPool)) {
                a aVar = new a();
                int i11 = f145446g;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(aVar, i11, i11, TimeUnit.MILLISECONDS);
                break;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
        f145447h.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    /* renamed from: S */
    public static boolean m162084S(ScheduledExecutorService scheduledExecutorService) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method methodM162086l;
        if (f145445f) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = f145449j;
                Object obj2 = f145450k;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodM162086l = m162086l(scheduledExecutorService);
                    if (methodM162086l != null) {
                        obj2 = methodM162086l;
                    }
                    f145449j = obj2;
                } else {
                    methodM162086l = (Method) obj;
                }
            } else {
                methodM162086l = m162086l(scheduledExecutorService);
            }
            if (methodM162086l != null) {
                try {
                    methodM162086l.invoke(scheduledExecutorService, Boolean.TRUE);
                    return true;
                } catch (IllegalAccessException e11) {
                    C33015c.m134136I(e11);
                } catch (IllegalArgumentException e12) {
                    C33015c.m134136I(e12);
                } catch (InvocationTargetException e13) {
                    C33015c.m134136I(e13);
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public static void m162085g(ScheduledExecutorService scheduledExecutorService) {
        f145447h.remove(scheduledExecutorService);
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145452b;
    }

    @Override // p933rx.AbstractC39672h.a
    public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
        return this.f145452b ? C39950e.m162414e() : m162087J(interfaceC39645a, j11, timeUnit);
    }

    public C39871g(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!m162084S(scheduledExecutorServiceNewScheduledThreadPool) && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            m162083E((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f145451a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    /* renamed from: l */
    public static Method m162086l(ScheduledExecutorService scheduledExecutorService) throws SecurityException {
        for (Method method : scheduledExecutorService.getClass().getMethods()) {
            if (method.getName().equals("setRemoveOnCancelPolicy")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Boolean.TYPE) {
                    return method;
                }
            }
        }
        return null;
    }

    /* renamed from: J */
    public ScheduledAction m162087J(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        ScheduledAction scheduledAction = new ScheduledAction(C33015c.m134143P(interfaceC39645a));
        if (j11 <= 0) {
            futureSchedule = this.f145451a.submit(scheduledAction);
        } else {
            futureSchedule = this.f145451a.schedule(scheduledAction, j11, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }

    /* renamed from: K */
    public ScheduledAction m162088K(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit, C39919l c39919l) {
        Future<?> futureSchedule;
        ScheduledAction scheduledAction = new ScheduledAction(C33015c.m134143P(interfaceC39645a), c39919l);
        c39919l.m162238a(scheduledAction);
        if (j11 <= 0) {
            futureSchedule = this.f145451a.submit(scheduledAction);
        } else {
            futureSchedule = this.f145451a.schedule(scheduledAction, j11, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }

    /* renamed from: Q */
    public ScheduledAction m162089Q(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit, C39947b c39947b) {
        Future<?> futureSchedule;
        ScheduledAction scheduledAction = new ScheduledAction(C33015c.m134143P(interfaceC39645a), c39947b);
        c39947b.m162401a(scheduledAction);
        if (j11 <= 0) {
            futureSchedule = this.f145451a.submit(scheduledAction);
        } else {
            futureSchedule = this.f145451a.schedule(scheduledAction, j11, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }
}
