package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.C5409e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.data.InterfaceC5423d;
import com.bumptech.glide.load.data.InterfaceC5424e;
import com.bumptech.glide.load.engine.C5466g;
import com.bumptech.glide.load.engine.InterfaceC5462e;
import com.bumptech.glide.load.resource.bitmap.C5539v;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p058c4.C3110h;
import p504d4.AbstractC32388c;
import p504d4.C32386a;
import p504d4.C32387b;
import p758m3.C37614d;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37617g;
import p758m3.InterfaceC37618h;
import p800o3.InterfaceC38072a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DecodeJob<R> implements InterfaceC5462e.a, Runnable, Comparable<DecodeJob<?>>, C32386a.f {
    private static final String TAG = "DecodeJob";
    private InterfaceC5435b<R> callback;
    private InterfaceC37612b currentAttemptingKey;
    private Object currentData;
    private DataSource currentDataSource;
    private InterfaceC5423d<?> currentFetcher;
    private volatile InterfaceC5462e currentGenerator;
    private InterfaceC37612b currentSourceKey;
    private Thread currentThread;
    private final InterfaceC5438e diskCacheProvider;
    private AbstractC5467h diskCacheStrategy;
    private C5409e glideContext;
    private int height;
    private volatile boolean isCallbackNotified;
    private volatile boolean isCancelled;
    private boolean isLoadingFromAlternateCacheKey;
    private C5471l loadKey;
    private Object model;
    private boolean onlyRetrieveFromCache;
    private C37615e options;
    private int order;
    private final Pools.Pool<DecodeJob<?>> pool;
    private Priority priority;
    private RunReason runReason;
    private InterfaceC37612b signature;
    private Stage stage;
    private long startFetchTime;
    private int width;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final C5465f<R> decodeHelper = new C5465f<>();
    private final List<Throwable> throwables = new ArrayList();
    private final AbstractC32388c stateVerifier = AbstractC32388c.m131957a();
    private final C5437d<?> deferredEncodeManager = new C5437d<>();
    private final C5439f releaseManager = new C5439f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$b */
    public interface InterfaceC5435b<R> {
        /* renamed from: b */
        void mo17664b(GlideException glideException);

        /* renamed from: c */
        void mo17665c(InterfaceC5482s<R> interfaceC5482s, DataSource dataSource, boolean z11);

        /* renamed from: d */
        void mo17666d(DecodeJob<?> decodeJob);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$c */
    public final class C5436c<Z> implements C5466g.a<Z> {

        /* renamed from: a */
        public final DataSource f15848a;

        public C5436c(DataSource dataSource) {
            this.f15848a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.C5466g.a
        @NonNull
        /* renamed from: a */
        public InterfaceC5482s<Z> mo17667a(@NonNull InterfaceC5482s<Z> interfaceC5482s) {
            return DecodeJob.this.onResourceDecoded(this.f15848a, interfaceC5482s);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$d */
    public static class C5437d<Z> {

        /* renamed from: a */
        public InterfaceC37612b f15850a;

        /* renamed from: b */
        public InterfaceC37617g<Z> f15851b;

        /* renamed from: c */
        public C5481r<Z> f15852c;

        /* renamed from: a */
        public void m17668a() {
            this.f15850a = null;
            this.f15851b = null;
            this.f15852c = null;
        }

        /* renamed from: b */
        public void m17669b(InterfaceC5438e interfaceC5438e, C37615e c37615e) {
            C32387b.m131949a("DecodeJob.encode");
            try {
                interfaceC5438e.mo17672a().mo156775b(this.f15850a, new C5461d(this.f15851b, this.f15852c, c37615e));
            } finally {
                this.f15852c.m17911e();
                C32387b.m131954f();
            }
        }

        /* renamed from: c */
        public boolean m17670c() {
            return this.f15852c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public <X> void m17671d(InterfaceC37612b interfaceC37612b, InterfaceC37617g<X> interfaceC37617g, C5481r<X> c5481r) {
            this.f15850a = interfaceC37612b;
            this.f15851b = interfaceC37617g;
            this.f15852c = c5481r;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$e */
    public interface InterfaceC5438e {
        /* renamed from: a */
        InterfaceC38072a mo17672a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$f */
    public static class C5439f {

        /* renamed from: a */
        public boolean f15853a;

        /* renamed from: b */
        public boolean f15854b;

        /* renamed from: c */
        public boolean f15855c;

        /* renamed from: b */
        public synchronized boolean m17674b() {
            this.f15854b = true;
            return m17673a(false);
        }

        /* renamed from: c */
        public synchronized boolean m17675c() {
            this.f15855c = true;
            return m17673a(false);
        }

        /* renamed from: d */
        public synchronized boolean m17676d(boolean z11) {
            this.f15853a = true;
            return m17673a(z11);
        }

        /* renamed from: e */
        public synchronized void m17677e() {
            this.f15854b = false;
            this.f15853a = false;
            this.f15855c = false;
        }

        /* renamed from: a */
        public final boolean m17673a(boolean z11) {
            return (this.f15855c || z11 || this.f15854b) && this.f15853a;
        }
    }

    private void logWithTimeAndKey(String str, long j11) {
        logWithTimeAndKey(str, j11, null);
    }

    private void reschedule(RunReason runReason) {
        this.runReason = runReason;
        this.callback.mo17666d(this);
    }

    public void cancel() {
        this.isCancelled = true;
        InterfaceC5462e interfaceC5462e = this.currentGenerator;
        if (interfaceC5462e != null) {
            interfaceC5462e.cancel();
        }
    }

    public DecodeJob<R> init(C5409e c5409e, Object obj, C5471l c5471l, InterfaceC37612b interfaceC37612b, int i11, int i12, Class<?> cls, Class<R> cls2, Priority priority, AbstractC5467h abstractC5467h, Map<Class<?>, InterfaceC37618h<?>> map, boolean z11, boolean z12, boolean z13, C37615e c37615e, InterfaceC5435b<R> interfaceC5435b, int i13) {
        this.decodeHelper.m17825v(c5409e, obj, interfaceC37612b, i11, i12, abstractC5467h, cls, cls2, priority, c37615e, map, z11, z12, this.diskCacheProvider);
        this.glideContext = c5409e;
        this.signature = interfaceC37612b;
        this.priority = priority;
        this.loadKey = c5471l;
        this.width = i11;
        this.height = i12;
        this.diskCacheStrategy = abstractC5467h;
        this.onlyRetrieveFromCache = z13;
        this.options = c37615e;
        this.callback = interfaceC5435b;
        this.order = i13;
        this.runReason = RunReason.INITIALIZE;
        this.model = obj;
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$a */
    public static /* synthetic */ class C5434a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15845a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f15846b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f15847c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f15847c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15847c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f15846b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15846b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15846b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15846b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15846b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f15845a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15845a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15845a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public DecodeJob(InterfaceC5438e interfaceC5438e, Pools.Pool<DecodeJob<?>> pool) {
        this.diskCacheProvider = interfaceC5438e;
        this.pool = pool;
    }

    private <Data> InterfaceC5482s<R> decodeFromData(InterfaceC5423d<?> interfaceC5423d, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            interfaceC5423d.mo17633b();
            return null;
        }
        try {
            long jM5062b = C3110h.m5062b();
            InterfaceC5482s<R> interfaceC5482sDecodeFromFetcher = decodeFromFetcher(data, dataSource);
            if (Log.isLoggable(TAG, 2)) {
                logWithTimeAndKey("Decoded result " + interfaceC5482sDecodeFromFetcher, jM5062b);
            }
            return interfaceC5482sDecodeFromFetcher;
        } finally {
            interfaceC5423d.mo17633b();
        }
    }

    private <Data> InterfaceC5482s<R> decodeFromFetcher(Data data, DataSource dataSource) throws GlideException {
        return runLoadPath(data, dataSource, this.decodeHelper.m17811h(data.getClass()));
    }

    private void decodeFromRetrievedData() {
        InterfaceC5482s<R> interfaceC5482sDecodeFromData;
        if (Log.isLoggable(TAG, 2)) {
            logWithTimeAndKey("Retrieved data", this.startFetchTime, "data: " + this.currentData + ", cache key: " + this.currentSourceKey + ", fetcher: " + this.currentFetcher);
        }
        try {
            interfaceC5482sDecodeFromData = decodeFromData(this.currentFetcher, this.currentData, this.currentDataSource);
        } catch (GlideException e11) {
            e11.setLoggingDetails(this.currentAttemptingKey, this.currentDataSource);
            this.throwables.add(e11);
            interfaceC5482sDecodeFromData = null;
        }
        if (interfaceC5482sDecodeFromData != null) {
            notifyEncodeAndRelease(interfaceC5482sDecodeFromData, this.currentDataSource, this.isLoadingFromAlternateCacheKey);
        } else {
            runGenerators();
        }
    }

    private InterfaceC5462e getNextGenerator() {
        int i11 = C5434a.f15846b[this.stage.ordinal()];
        if (i11 == 1) {
            return new C5483t(this.decodeHelper, this);
        }
        if (i11 == 2) {
            return new C5442b(this.decodeHelper, this);
        }
        if (i11 == 3) {
            return new C5486w(this.decodeHelper, this);
        }
        if (i11 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.stage);
    }

    private Stage getNextStage(Stage stage) {
        int i11 = C5434a.f15846b[stage.ordinal()];
        if (i11 == 1) {
            return this.diskCacheStrategy.mo17832a() ? Stage.DATA_CACHE : getNextStage(Stage.DATA_CACHE);
        }
        if (i11 == 2) {
            return this.onlyRetrieveFromCache ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i11 == 3 || i11 == 4) {
            return Stage.FINISHED;
        }
        if (i11 == 5) {
            return this.diskCacheStrategy.mo17833b() ? Stage.RESOURCE_CACHE : getNextStage(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    @NonNull
    private C37615e getOptionsWithHardwareConfig(DataSource dataSource) {
        C37615e c37615e = this.options;
        if (Build.VERSION.SDK_INT < 26) {
            return c37615e;
        }
        boolean z11 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.decodeHelper.m17827x();
        C37614d<Boolean> c37614d = C5539v.f16298k;
        Boolean bool = (Boolean) c37615e.m154617c(c37614d);
        if (bool != null && (!bool.booleanValue() || z11)) {
            return c37615e;
        }
        C37615e c37615e2 = new C37615e();
        c37615e2.m154618d(this.options);
        c37615e2.m154619e(c37614d, Boolean.valueOf(z11));
        return c37615e2;
    }

    private int getPriority() {
        return this.priority.ordinal();
    }

    private void logWithTimeAndKey(String str, long j11, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(C3110h.m5061a(j11));
        sb2.append(", load key: ");
        sb2.append(this.loadKey);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v(TAG, sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void notifyEncodeAndRelease(InterfaceC5482s<R> interfaceC5482s, DataSource dataSource, boolean z11) {
        C5481r c5481r;
        C32387b.m131949a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (interfaceC5482s instanceof InterfaceC5474o) {
                ((InterfaceC5474o) interfaceC5482s).initialize();
            }
            if (this.deferredEncodeManager.m17670c()) {
                interfaceC5482s = C5481r.m17908c(interfaceC5482s);
                c5481r = interfaceC5482s;
            } else {
                c5481r = 0;
            }
            notifyComplete(interfaceC5482s, dataSource, z11);
            this.stage = Stage.ENCODE;
            try {
                if (this.deferredEncodeManager.m17670c()) {
                    this.deferredEncodeManager.m17669b(this.diskCacheProvider, this.options);
                }
                onEncodeComplete();
                C32387b.m131954f();
            } finally {
                if (c5481r != 0) {
                    c5481r.m17911e();
                }
            }
        } catch (Throwable th2) {
            C32387b.m131954f();
            throw th2;
        }
    }

    private void onEncodeComplete() {
        if (this.releaseManager.m17674b()) {
            releaseInternal();
        }
    }

    private void onLoadFailed() {
        if (this.releaseManager.m17675c()) {
            releaseInternal();
        }
    }

    private void releaseInternal() {
        this.releaseManager.m17677e();
        this.deferredEncodeManager.m17668a();
        this.decodeHelper.m17804a();
        this.isCallbackNotified = false;
        this.glideContext = null;
        this.signature = null;
        this.options = null;
        this.priority = null;
        this.loadKey = null;
        this.callback = null;
        this.stage = null;
        this.currentGenerator = null;
        this.currentThread = null;
        this.currentSourceKey = null;
        this.currentData = null;
        this.currentDataSource = null;
        this.currentFetcher = null;
        this.startFetchTime = 0L;
        this.isCancelled = false;
        this.model = null;
        this.throwables.clear();
        this.pool.release(this);
    }

    private void runWrapped() {
        int i11 = C5434a.f15845a[this.runReason.ordinal()];
        if (i11 == 1) {
            this.stage = getNextStage(Stage.INITIALIZE);
            this.currentGenerator = getNextGenerator();
            runGenerators();
        } else if (i11 == 2) {
            runGenerators();
        } else {
            if (i11 == 3) {
                decodeFromRetrievedData();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.runReason);
        }
    }

    private void setNotifiedOrThrow() {
        Throwable th2;
        this.stateVerifier.mo131959c();
        if (!this.isCallbackNotified) {
            this.isCallbackNotified = true;
            return;
        }
        if (this.throwables.isEmpty()) {
            th2 = null;
        } else {
            List<Throwable> list = this.throwables;
            th2 = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th2);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull DecodeJob<?> decodeJob) {
        int priority = getPriority() - decodeJob.getPriority();
        return priority == 0 ? this.order - decodeJob.order : priority;
    }

    @Override // p504d4.C32386a.f
    @NonNull
    public AbstractC32388c getVerifier() {
        return this.stateVerifier;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e.a
    public void onDataFetcherReady(InterfaceC37612b interfaceC37612b, Object obj, InterfaceC5423d<?> interfaceC5423d, DataSource dataSource, InterfaceC37612b interfaceC37612b2) {
        this.currentSourceKey = interfaceC37612b;
        this.currentData = obj;
        this.currentFetcher = interfaceC5423d;
        this.currentDataSource = dataSource;
        this.currentAttemptingKey = interfaceC37612b2;
        this.isLoadingFromAlternateCacheKey = interfaceC37612b != this.decodeHelper.m17806c().get(0);
        if (Thread.currentThread() != this.currentThread) {
            reschedule(RunReason.DECODE_DATA);
            return;
        }
        C32387b.m131949a("DecodeJob.decodeFromRetrievedData");
        try {
            decodeFromRetrievedData();
        } finally {
            C32387b.m131954f();
        }
    }

    public void release(boolean z11) {
        if (this.releaseManager.m17676d(z11)) {
            releaseInternal();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32387b.m131952d("DecodeJob#run(reason=%s, model=%s)", this.runReason, this.model);
        InterfaceC5423d<?> interfaceC5423d = this.currentFetcher;
        try {
            try {
                try {
                    if (this.isCancelled) {
                        notifyFailed();
                        if (interfaceC5423d != null) {
                            interfaceC5423d.mo17633b();
                        }
                        C32387b.m131954f();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    runWrapped();
                    if (interfaceC5423d != null) {
                        interfaceC5423d.mo17633b();
                    }
                    C32387b.m131954f();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                    if (Log.isLoggable(TAG, 3)) {
                        Log.d(TAG, "DecodeJob threw unexpectedly, isCancelled: " + this.isCancelled + ", stage: " + this.stage, th2);
                    }
                    if (this.stage != Stage.ENCODE) {
                        this.throwables.add(th2);
                        notifyFailed();
                    }
                    if (this.isCancelled) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            } catch (CallbackException e11) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw e11;
            }
        } catch (Throwable th3) {
            if (interfaceC5423d != null) {
                interfaceC5423d.mo17633b();
            }
            C32387b.m131954f();
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th3;
        }
    }

    public boolean willDecodeFromCache() {
        Stage nextStage = getNextStage(Stage.INITIALIZE);
        return nextStage == Stage.RESOURCE_CACHE || nextStage == Stage.DATA_CACHE;
    }

    private void notifyComplete(InterfaceC5482s<R> interfaceC5482s, DataSource dataSource, boolean z11) {
        setNotifiedOrThrow();
        this.callback.mo17665c(interfaceC5482s, dataSource, z11);
    }

    private void notifyFailed() {
        setNotifiedOrThrow();
        this.callback.mo17664b(new GlideException("Failed to load resource", new ArrayList(this.throwables)));
        onLoadFailed();
    }

    private void runGenerators() {
        this.currentThread = Thread.currentThread();
        this.startFetchTime = C3110h.m5062b();
        boolean zMo17689a = false;
        while (!this.isCancelled && this.currentGenerator != null && !(zMo17689a = this.currentGenerator.mo17689a())) {
            this.stage = getNextStage(this.stage);
            this.currentGenerator = getNextGenerator();
            if (this.stage == Stage.SOURCE) {
                reschedule(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.stage == Stage.FINISHED || this.isCancelled) && !zMo17689a) {
            notifyFailed();
        }
    }

    private <Data, ResourceType> InterfaceC5482s<R> runLoadPath(Data data, DataSource dataSource, C5480q<Data, ResourceType, R> c5480q) throws GlideException {
        C37615e optionsWithHardwareConfig = getOptionsWithHardwareConfig(dataSource);
        InterfaceC5424e<Data> interfaceC5424eM17332l = this.glideContext.m17484i().m17332l(data);
        try {
            return c5480q.m17906b(interfaceC5424eM17332l, optionsWithHardwareConfig, this.width, this.height, new C5436c(dataSource));
        } finally {
            interfaceC5424eM17332l.mo17623b();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e.a
    public void onDataFetcherFailed(InterfaceC37612b interfaceC37612b, Exception exc, InterfaceC5423d<?> interfaceC5423d, DataSource dataSource) {
        interfaceC5423d.mo17633b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(interfaceC37612b, dataSource, interfaceC5423d.mo17628a());
        this.throwables.add(glideException);
        if (Thread.currentThread() != this.currentThread) {
            reschedule(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            runGenerators();
        }
    }

    @NonNull
    public <Z> InterfaceC5482s<Z> onResourceDecoded(DataSource dataSource, @NonNull InterfaceC5482s<Z> interfaceC5482s) {
        InterfaceC5482s<Z> interfaceC5482sMo17987a;
        InterfaceC37618h<Z> interfaceC37618h;
        EncodeStrategy encodeStrategyMo17966b;
        InterfaceC37612b c5460c;
        Class<?> cls = interfaceC5482s.get().getClass();
        InterfaceC37617g<Z> interfaceC37617gM17817n = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            InterfaceC37618h<Z> interfaceC37618hM17822s = this.decodeHelper.m17822s(cls);
            interfaceC37618h = interfaceC37618hM17822s;
            interfaceC5482sMo17987a = interfaceC37618hM17822s.mo17987a(this.glideContext, interfaceC5482s, this.width, this.height);
        } else {
            interfaceC5482sMo17987a = interfaceC5482s;
            interfaceC37618h = null;
        }
        if (!interfaceC5482s.equals(interfaceC5482sMo17987a)) {
            interfaceC5482s.recycle();
        }
        if (this.decodeHelper.m17826w(interfaceC5482sMo17987a)) {
            interfaceC37617gM17817n = this.decodeHelper.m17817n(interfaceC5482sMo17987a);
            encodeStrategyMo17966b = interfaceC37617gM17817n.mo17966b(this.options);
        } else {
            encodeStrategyMo17966b = EncodeStrategy.NONE;
        }
        InterfaceC37617g interfaceC37617g = interfaceC37617gM17817n;
        if (this.diskCacheStrategy.mo17835d(!this.decodeHelper.m17828y(this.currentSourceKey), dataSource, encodeStrategyMo17966b)) {
            if (interfaceC37617g != null) {
                int i11 = C5434a.f15847c[encodeStrategyMo17966b.ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        c5460c = new C5484u(this.decodeHelper.m17805b(), this.currentSourceKey, this.signature, this.width, this.height, interfaceC37618h, cls, this.options);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyMo17966b);
                    }
                } else {
                    c5460c = new C5460c(this.currentSourceKey, this.signature);
                }
                C5481r c5481rM17908c = C5481r.m17908c(interfaceC5482sMo17987a);
                this.deferredEncodeManager.m17671d(c5460c, interfaceC37617g, c5481rM17908c);
                return c5481rM17908c;
            }
            throw new Registry.NoResultEncoderAvailableException(interfaceC5482sMo17987a.get().getClass());
        }
        return interfaceC5482sMo17987a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e.a
    public void reschedule() {
        reschedule(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }
}
