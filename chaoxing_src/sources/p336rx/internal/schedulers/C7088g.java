package p336rx.internal.schedulers;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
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
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.util.C7133i;
import p336rx.internal.util.C7136l;
import p336rx.internal.util.RxThreadFactory;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7088g extends AbstractC6889h.a implements InterfaceC7141m {

    /* renamed from: d */
    public static final String f22219d = "rx.scheduler.jdk6.purge-force";

    /* renamed from: e */
    public static final String f22220e = "RxSchedulerPurge-";

    /* renamed from: f */
    public static final boolean f22221f;

    /* renamed from: j */
    public static volatile Object f22225j;

    /* renamed from: a */
    public final ScheduledExecutorService f22227a;

    /* renamed from: b */
    public volatile boolean f22228b;

    /* renamed from: k */
    public static final Object f22226k = new Object();

    /* renamed from: h */
    public static final ConcurrentHashMap<ScheduledThreadPoolExecutor, ScheduledThreadPoolExecutor> f22223h = new ConcurrentHashMap<>();

    /* renamed from: i */
    public static final AtomicReference<ScheduledExecutorService> f22224i = new AtomicReference<>();

    /* renamed from: c */
    public static final String f22218c = "rx.scheduler.jdk6.purge-frequency-millis";

    /* renamed from: g */
    public static final int f22222g = Integer.getInteger(f22218c, 1000).intValue();

    @Override // p336rx.AbstractC6889h.a
    public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
        return schedule(interfaceC6862a, 0L, null);
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        this.f22228b = true;
        this.f22227a.shutdownNow();
        m23639g(this.f22227a);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.g$a */
    public static class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7088g.m23636D();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    static {
        boolean z9 = Boolean.getBoolean(f22219d);
        int iM23763a = C7133i.m23763a();
        f22221f = !z9 && (iM23763a == 0 || iM23763a >= 21);
    }

    /* renamed from: D */
    public static void m23636D() {
        try {
            Iterator<ScheduledThreadPoolExecutor> it = f22223h.keySet().iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor next = it.next();
                if (next.isShutdown()) {
                    it.remove();
                } else {
                    next.purge();
                }
            }
        } catch (Throwable th) {
            C6847a.m22956e(th);
            C5874c.m19755I(th);
        }
    }

    /* renamed from: E */
    public static void m23637E(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f22224i;
            if (atomicReference.get() != null) {
                break;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory(f22220e));
            if (C0764k.m594a(atomicReference, null, scheduledExecutorServiceNewScheduledThreadPool)) {
                a aVar = new a();
                int i9 = f22222g;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(aVar, i9, i9, TimeUnit.MILLISECONDS);
                break;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
        f22223h.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    /* renamed from: S */
    public static boolean m23638S(ScheduledExecutorService scheduledExecutorService) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method methodM23640l;
        if (f22221f) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = f22225j;
                Object obj2 = f22226k;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodM23640l = m23640l(scheduledExecutorService);
                    if (methodM23640l != null) {
                        obj2 = methodM23640l;
                    }
                    f22225j = obj2;
                } else {
                    methodM23640l = (Method) obj;
                }
            } else {
                methodM23640l = m23640l(scheduledExecutorService);
            }
            if (methodM23640l != null) {
                try {
                    methodM23640l.invoke(scheduledExecutorService, Boolean.TRUE);
                    return true;
                } catch (IllegalAccessException e10) {
                    C5874c.m19755I(e10);
                } catch (IllegalArgumentException e11) {
                    C5874c.m19755I(e11);
                } catch (InvocationTargetException e12) {
                    C5874c.m19755I(e12);
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public static void m23639g(ScheduledExecutorService scheduledExecutorService) {
        f22223h.remove(scheduledExecutorService);
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22228b;
    }

    @Override // p336rx.AbstractC6889h.a
    public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
        return this.f22228b ? C7167e.m23968e() : m23641J(interfaceC6862a, j9, timeUnit);
    }

    public C7088g(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!m23638S(scheduledExecutorServiceNewScheduledThreadPool) && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            m23637E((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f22227a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    /* renamed from: l */
    public static Method m23640l(ScheduledExecutorService scheduledExecutorService) throws SecurityException {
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
    public ScheduledAction m23641J(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        ScheduledAction scheduledAction = new ScheduledAction(C5874c.m19762P(interfaceC6862a));
        if (j9 <= 0) {
            futureSchedule = this.f22227a.submit(scheduledAction);
        } else {
            futureSchedule = this.f22227a.schedule(scheduledAction, j9, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }

    /* renamed from: K */
    public ScheduledAction m23642K(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit, C7136l c7136l) {
        Future<?> futureSchedule;
        ScheduledAction scheduledAction = new ScheduledAction(C5874c.m19762P(interfaceC6862a), c7136l);
        c7136l.m23792a(scheduledAction);
        if (j9 <= 0) {
            futureSchedule = this.f22227a.submit(scheduledAction);
        } else {
            futureSchedule = this.f22227a.schedule(scheduledAction, j9, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }

    /* renamed from: Q */
    public ScheduledAction m23643Q(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit, C7164b c7164b) {
        Future<?> futureSchedule;
        ScheduledAction scheduledAction = new ScheduledAction(C5874c.m19762P(interfaceC6862a), c7164b);
        c7164b.m23955a(scheduledAction);
        if (j9 <= 0) {
            futureSchedule = this.f22227a.submit(scheduledAction);
        } else {
            futureSchedule = this.f22227a.schedule(scheduledAction, j9, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }
}
