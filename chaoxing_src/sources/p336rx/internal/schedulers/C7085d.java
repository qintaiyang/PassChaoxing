package p336rx.internal.schedulers;

import androidx.camera.view.C0764k;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7085d implements InterfaceC7090i {

    /* renamed from: b */
    public static final ScheduledExecutorService[] f22209b = new ScheduledExecutorService[0];

    /* renamed from: c */
    public static final ScheduledExecutorService f22210c;

    /* renamed from: d */
    public static final C7085d f22211d;

    /* renamed from: e */
    public static int f22212e;

    /* renamed from: a */
    public final AtomicReference<ScheduledExecutorService[]> f22213a = new AtomicReference<>(f22209b);

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f22210c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f22211d = new C7085d();
    }

    /* renamed from: a */
    public static ScheduledExecutorService m23635a() {
        ScheduledExecutorService[] scheduledExecutorServiceArr = f22211d.f22213a.get();
        if (scheduledExecutorServiceArr == f22209b) {
            return f22210c;
        }
        int i9 = f22212e + 1;
        if (i9 >= scheduledExecutorServiceArr.length) {
            i9 = 0;
        }
        f22212e = i9;
        return scheduledExecutorServiceArr[i9];
    }

    @Override // p336rx.internal.schedulers.InterfaceC7090i
    public void shutdown() {
        ScheduledExecutorService[] scheduledExecutorServiceArr;
        ScheduledExecutorService[] scheduledExecutorServiceArr2;
        do {
            scheduledExecutorServiceArr = this.f22213a.get();
            scheduledExecutorServiceArr2 = f22209b;
            if (scheduledExecutorServiceArr == scheduledExecutorServiceArr2) {
                return;
            }
        } while (!C0764k.m594a(this.f22213a, scheduledExecutorServiceArr, scheduledExecutorServiceArr2));
        for (ScheduledExecutorService scheduledExecutorService : scheduledExecutorServiceArr) {
            C7088g.m23639g(scheduledExecutorService);
            scheduledExecutorService.shutdownNow();
        }
    }

    public C7085d() {
        start();
    }

    @Override // p336rx.internal.schedulers.InterfaceC7090i
    public void start() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors > 4) {
            iAvailableProcessors /= 2;
        }
        if (iAvailableProcessors > 8) {
            iAvailableProcessors = 8;
        }
        ScheduledExecutorService[] scheduledExecutorServiceArr = new ScheduledExecutorService[iAvailableProcessors];
        int i9 = 0;
        for (int i10 = 0; i10 < iAvailableProcessors; i10++) {
            scheduledExecutorServiceArr[i10] = GenericScheduledExecutorServiceFactory.create();
        }
        if (C0764k.m594a(this.f22213a, f22209b, scheduledExecutorServiceArr)) {
            while (i9 < iAvailableProcessors) {
                ScheduledExecutorService scheduledExecutorService = scheduledExecutorServiceArr[i9];
                if (!C7088g.m23638S(scheduledExecutorService) && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
                    C7088g.m23637E((ScheduledThreadPoolExecutor) scheduledExecutorService);
                }
                i9++;
            }
            return;
        }
        while (i9 < iAvailableProcessors) {
            scheduledExecutorServiceArr[i9].shutdownNow();
            i9++;
        }
    }
}
