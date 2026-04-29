package p933rx.internal.schedulers;

import androidx.camera.view.C0959k;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39868d implements InterfaceC39873i {

    /* renamed from: b */
    public static final ScheduledExecutorService[] f145433b = new ScheduledExecutorService[0];

    /* renamed from: c */
    public static final ScheduledExecutorService f145434c;

    /* renamed from: d */
    public static final C39868d f145435d;

    /* renamed from: e */
    public static int f145436e;

    /* renamed from: a */
    public final AtomicReference<ScheduledExecutorService[]> f145437a = new AtomicReference<>(f145433b);

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f145434c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f145435d = new C39868d();
    }

    /* renamed from: a */
    public static ScheduledExecutorService m162081a() {
        ScheduledExecutorService[] scheduledExecutorServiceArr = f145435d.f145437a.get();
        if (scheduledExecutorServiceArr == f145433b) {
            return f145434c;
        }
        int i11 = f145436e + 1;
        if (i11 >= scheduledExecutorServiceArr.length) {
            i11 = 0;
        }
        f145436e = i11;
        return scheduledExecutorServiceArr[i11];
    }

    @Override // p933rx.internal.schedulers.InterfaceC39873i
    public void shutdown() {
        ScheduledExecutorService[] scheduledExecutorServiceArr;
        ScheduledExecutorService[] scheduledExecutorServiceArr2;
        do {
            scheduledExecutorServiceArr = this.f145437a.get();
            scheduledExecutorServiceArr2 = f145433b;
            if (scheduledExecutorServiceArr == scheduledExecutorServiceArr2) {
                return;
            }
        } while (!C0959k.m1530a(this.f145437a, scheduledExecutorServiceArr, scheduledExecutorServiceArr2));
        for (ScheduledExecutorService scheduledExecutorService : scheduledExecutorServiceArr) {
            C39871g.m162085g(scheduledExecutorService);
            scheduledExecutorService.shutdownNow();
        }
    }

    public C39868d() {
        start();
    }

    @Override // p933rx.internal.schedulers.InterfaceC39873i
    public void start() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors > 4) {
            iAvailableProcessors /= 2;
        }
        if (iAvailableProcessors > 8) {
            iAvailableProcessors = 8;
        }
        ScheduledExecutorService[] scheduledExecutorServiceArr = new ScheduledExecutorService[iAvailableProcessors];
        int i11 = 0;
        for (int i12 = 0; i12 < iAvailableProcessors; i12++) {
            scheduledExecutorServiceArr[i12] = GenericScheduledExecutorServiceFactory.create();
        }
        if (C0959k.m1530a(this.f145437a, f145433b, scheduledExecutorServiceArr)) {
            while (i11 < iAvailableProcessors) {
                ScheduledExecutorService scheduledExecutorService = scheduledExecutorServiceArr[i11];
                if (!C39871g.m162084S(scheduledExecutorService) && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
                    C39871g.m162083E((ScheduledThreadPoolExecutor) scheduledExecutorService);
                }
                i11++;
            }
            return;
        }
        while (i11 < iAvailableProcessors) {
            scheduledExecutorServiceArr[i11].shutdownNow();
            i11++;
        }
    }
}
