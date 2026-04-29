package com.baidu.platform.comjni.map.basemap;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import com.baidu.platform.comapi.map.C5210j;
import com.baidu.platform.comapi.map.C5217q;
import com.baidu.platform.comjni.NativeComponent;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NABaseMap extends NativeComponent {

    /* renamed from: b */
    private long f15274b;

    /* renamed from: a */
    private ThreadPoolExecutor f15273a = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    /* renamed from: c */
    private volatile boolean f15275c = false;

    /* renamed from: d */
    private final ReadWriteLock f15276d = new ReentrantReadWriteLock(true);

    /* renamed from: e */
    private final Set<Long> f15277e = new CopyOnWriteArraySet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$a */
    public class RunnableC5242a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle f15278a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5242a(Bundle bundle) {
            this.f15278a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    Bundle bundle = this.f15278a;
                    if (bundle != null) {
                        if (NABaseMap.this.m16596a(bundle.getLong("itemaddr", 0L))) {
                            if (zTryLock) {
                                NABaseMap.this.f15276d.readLock().unlock();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    }
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeRemoveItemData(nABaseMap.f15274b, this.f15278a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$b */
    public class RunnableC5243b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle f15280a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5243b(Bundle bundle) {
            this.f15280a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!NABaseMap.this.m16595a()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeAddOneOverlayItem(nABaseMap.f15274b, this.f15280a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$c */
    public class RunnableC5244c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle[] f15282a;

        /* renamed from: b */
        final /* synthetic */ int f15283b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5244c(Bundle[] bundleArr, int i11) {
            this.f15282a = bundleArr;
            this.f15283b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!NABaseMap.this.m16595a()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeAddOverlayItems(nABaseMap.f15274b, this.f15282a, this.f15283b);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$d */
    public class RunnableC5245d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle f15285a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5245d(Bundle bundle) {
            this.f15285a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!NABaseMap.this.m16595a()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeUpdateOneOverlayItem(nABaseMap.f15274b, this.f15285a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$e */
    public class RunnableC5246e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle f15287a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5246e(Bundle bundle) {
            this.f15287a = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!NABaseMap.this.m16595a()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeRemoveOneOverlayItem(nABaseMap.f15274b, this.f15287a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$f */
    public class RunnableC5247f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle[] f15289a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5247f(Bundle[] bundleArr) {
            this.f15289a = bundleArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            Throwable th2;
            boolean zTryLock;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!NABaseMap.this.m16595a()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = 0;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    try {
                        Bundle[] bundleArr = this.f15289a;
                        int length = bundleArr.length;
                        while (i11 < length) {
                            Bundle bundle = bundleArr[i11];
                            if (NABaseMap.this.f15275c) {
                                break;
                            }
                            NABaseMap nABaseMap = NABaseMap.this;
                            nABaseMap.nativeRemoveOneOverlayItem(nABaseMap.f15274b, bundle);
                            i11++;
                        }
                    } catch (Exception unused) {
                        i11 = zTryLock ? 1 : 0;
                        if (i11 != 0) {
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (zTryLock) {
                            NABaseMap.this.f15276d.readLock().unlock();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            } catch (Exception unused2) {
            } catch (Throwable th4) {
                th2 = th4;
                zTryLock = false;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$g */
    public class RunnableC5248g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15291a;

        /* renamed from: b */
        final /* synthetic */ String f15292b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5248g(String str, String str2) {
            this.f15291a = str;
            this.f15292b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!NABaseMap.this.m16595a()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && NABaseMap.this.f15274b != 0) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeInitCustomStyle(nABaseMap.f15274b, this.f15291a, this.f15292b);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$h */
    public class RunnableC5249h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f15294a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5249h(boolean z11) {
            this.f15294a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!NABaseMap.this.m16595a()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && NABaseMap.this.f15274b != 0) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSetCustomStyleEnable(nABaseMap.f15274b, this.f15294a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$i */
    public class RunnableC5250i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15296a;

        /* renamed from: b */
        final /* synthetic */ boolean f15297b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5250i(long j11, boolean z11) {
            this.f15296a = j11;
            this.f15297b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m16596a(this.f15296a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeShowLayers(nABaseMap.f15274b, this.f15296a, this.f15297b);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$j */
    public class RunnableC5251j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15299a;

        /* renamed from: b */
        final /* synthetic */ boolean f15300b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5251j(long j11, boolean z11) {
            this.f15299a = j11;
            this.f15300b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m16596a(this.f15299a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSetLayersClickable(nABaseMap.f15274b, this.f15299a, this.f15300b);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$k */
    public class RunnableC5252k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15302a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5252k(long j11) {
            this.f15302a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m16596a(this.f15302a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeUpdateLayers(nABaseMap.f15274b, this.f15302a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$l */
    public class RunnableC5253l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15304a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5253l(long j11) {
            this.f15304a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.writeLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap.this.f15277e.add(Long.valueOf(this.f15304a));
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeRemoveLayer(nABaseMap.f15274b, this.f15304a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.writeLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.writeLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$m */
    public class RunnableC5254m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15306a;

        /* renamed from: b */
        final /* synthetic */ long f15307b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5254m(long j11, long j12) {
            this.f15306a = j11;
            this.f15307b = j12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m16596a(this.f15306a) && !NABaseMap.this.m16596a(this.f15307b)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSwitchLayer(nABaseMap.f15274b, this.f15306a, this.f15307b);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$n */
    public class RunnableC5255n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15309a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5255n(long j11) {
            this.f15309a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m16596a(this.f15309a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSyncClearLayer(nABaseMap.f15274b, this.f15309a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$o */
    public class RunnableC5256o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15311a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5256o(long j11) {
            this.f15311a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m16596a(this.f15311a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeClearLayer(nABaseMap.f15274b, this.f15311a);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$p */
    public class RunnableC5257p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ long f15313a;

        /* renamed from: b */
        final /* synthetic */ long f15314b;

        /* renamed from: c */
        final /* synthetic */ boolean f15315c;

        /* renamed from: d */
        final /* synthetic */ Bundle f15316d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5257p(long j11, long j12, boolean z11, Bundle bundle) {
            this.f15313a = j11;
            this.f15314b = j12;
            this.f15315c = z11;
            this.f15316d = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock && !NABaseMap.this.m16596a(this.f15313a)) {
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeSetFocus(nABaseMap.f15274b, this.f15313a, this.f15314b, this.f15315c, this.f15316d);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comjni.map.basemap.NABaseMap$q */
    public class RunnableC5258q implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bundle f15318a;

        /* renamed from: b */
        final /* synthetic */ boolean f15319b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5258q(Bundle bundle, boolean z11) {
            this.f15318a = bundle;
            this.f15319b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zTryLock = false;
            try {
                zTryLock = NABaseMap.this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    Bundle bundle = this.f15318a;
                    if (bundle != null) {
                        if (NABaseMap.this.m16596a(bundle.getLong("itemaddr", 0L))) {
                            if (zTryLock) {
                                NABaseMap.this.f15276d.readLock().unlock();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    }
                    NABaseMap nABaseMap = NABaseMap.this;
                    nABaseMap.nativeAddItemData(nABaseMap.f15274b, this.f15318a, this.f15319b);
                }
            } catch (Exception unused) {
                if (zTryLock) {
                }
            } catch (Throwable th2) {
                if (zTryLock) {
                    NABaseMap.this.f15276d.readLock().unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            if (zTryLock) {
                NABaseMap.this.f15276d.readLock().unlock();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private native void nativeAdd3DModelIDForFilterList(long j11, String str);

    private native boolean nativeAddBmLayerBelow(long j11, long j12, long j13, int i11, int i12);

    private native void nativeAddHexagonMapData(long j11, long j12, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeAddItemData(long j11, Bundle bundle, boolean z11);

    private native long nativeAddLayer(long j11, int i11, int i12, String str);

    private native void nativeAddPopupData(long j11, Bundle bundle);

    private native void nativeAddRtPopData(long j11, Bundle bundle);

    private native void nativeAddStreetCustomMarker(long j11, Bundle bundle, Bitmap bitmap);

    private native void nativeAttachDC(long j11, long j12);

    private native boolean nativeBeginLocationLayerAnimation(long j11);

    private native void nativeCancelPreload(long j11, int i11);

    private native boolean nativeCleanCache(long j11, int i11, boolean z11);

    private native void nativeClearFullscreenMaskColor(long j11);

    private native void nativeClearHeatMapLayerCache(long j11, long j12);

    private native void nativeClearHexagonLayerCache(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeClearLayer(long j11, long j12);

    private native void nativeClearLocationLayerData(long j11, Bundle bundle);

    private native void nativeClearMistmapLayer(long j11);

    private native void nativeClearUniversalLayer(long j11);

    private native boolean nativeCloseCache(long j11);

    private native void nativeCloseParticleEffect(long j11, String str);

    private native void nativeCloseParticleEffectByType(long j11, int i11);

    private native long nativeCreate();

    private native long nativeCreateDuplicate(long j11);

    private native boolean nativeCustomParticleEffectByType(long j11, int i11, Bundle bundle);

    private native int nativeDraw(long j11);

    private native void nativeEnablePOIAnimation(long j11, boolean z11);

    private native void nativeEntrySearchTopic(long j11, int i11, String str, String str2);

    private native void nativeExitSearchTopic(long j11);

    private native void nativeFocusTrafficUGCLabel(long j11);

    private native String nativeGeoPt3ToScrPoint(long j11, int i11, int i12, int i13);

    private native String nativeGeoPtToScrPoint(long j11, int i11, int i12);

    private static native boolean nativeGet3DModelEnable(long j11);

    private native float nativeGetAdapterZoomUnitsEx(long j11);

    private native int nativeGetCacheSize(long j11, int i11);

    private native String nativeGetCityInfoByID(long j11, int i11);

    private static native boolean nativeGetDEMEnable(long j11);

    private native float nativeGetDpiScale(long j11);

    private static native boolean nativeGetDrawHouseHeightEnable(long j11);

    private native Bundle nativeGetDrawingMapStatus(long j11);

    private native float nativeGetFZoomToBoundF(long j11, Bundle bundle, Bundle bundle2);

    private native String nativeGetFocusedBaseIndoorMapInfo(long j11);

    private native int nativeGetFontSizeLevel(long j11);

    private static native long nativeGetLayerIDByTag(long j11, String str);

    private native int nativeGetLayerPos(long j11, long j12);

    private native boolean nativeGetMapBarData(long j11, Bundle bundle);

    private native int nativeGetMapLanguage(long j11);

    private native int nativeGetMapRenderType(long j11);

    private native int nativeGetMapScene(long j11);

    private native int nativeGetMapSceneAttr(long j11);

    private native Bundle nativeGetMapStatus(long j11, boolean z11);

    private static native Bundle nativeGetMapStatusLimits(long j11);

    private native boolean nativeGetMapStatusLimitsLevel(long j11, int[] iArr);

    private native int nativeGetMapTheme(long j11);

    private native String nativeGetNearlyObjID(long j11, long j12, int i11, int i12, int i13);

    private native String nativeGetPoiMarkData(long j11, int i11, int i12, int i13, int i14, boolean z11);

    private static native boolean nativeGetPoiTagEnable(long j11, int i11);

    private static native void nativeGetProjectionMatrix(long j11, float[] fArr);

    private native String nativeGetProjectionPt(long j11, String str);

    private native int nativeGetScaleLevel(long j11, int i11, int i12);

    private static native int nativeGetSkyboxStyle(long j11);

    private native String nativeGetStreetRoadNearPointFromCenter(long j11, double d11, double d12, int i11);

    private native int nativeGetVMPMapCityInfo(long j11, Bundle bundle);

    private static native void nativeGetViewMatrix(long j11, float[] fArr);

    private native float nativeGetZoomToBound(long j11, Bundle bundle, int i11, int i12);

    private native float nativeGetZoomToBoundF(long j11, Bundle bundle);

    private native boolean nativeImportMapTheme(long j11, int i11);

    private native boolean nativeInit(long j11, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z11, boolean z12);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeInitCustomStyle(long j11, String str, String str2);

    private native void nativeInitHeatMapData(long j11, long j12, Bundle bundle);

    private native int nativeInitLayerCallback(long j11);

    private native boolean nativeInitWithBundle(long j11, Bundle bundle, boolean z11);

    private native long nativeInsertLayerAt(long j11, int i11, int i12, int i13, String str);

    private native boolean nativeIsAnimationRunning(long j11);

    private native boolean nativeIsBaseIndoorMapMode(long j11);

    private native boolean nativeIsEnableIndoor3D(long j11);

    private native boolean nativeIsNaviMode(long j11);

    private native boolean nativeIsPointInFocusBarBorder(long j11, double d11, double d12, double d13);

    private native boolean nativeIsPointInFocusIDRBorder(long j11, double d11, double d12);

    private native boolean nativeIsStreetArrowShown(long j11);

    private native boolean nativeIsStreetCustomMarkerShown(long j11);

    private native boolean nativeIsStreetPOIMarkerShown(long j11);

    private native boolean nativeIsStreetRoadClickable(long j11);

    private native boolean nativeLayersIsShow(long j11, long j12);

    private native boolean nativeMoveLayerBelowTo(long j11, long j12, int i11);

    private native void nativeMoveToScrPoint(long j11, int i11, int i12);

    private native void nativeNewSetMapStatus(long j11, Bundle bundle);

    private native void nativeOnBackground(long j11);

    private native void nativeOnForeground(long j11);

    private native String nativeOnHotcityGet(long j11);

    private native void nativeOnPause(long j11);

    private native boolean nativeOnRecordAdd(long j11, int i11);

    private native String nativeOnRecordGetAll(long j11);

    private native String nativeOnRecordGetAt(long j11, int i11);

    private native boolean nativeOnRecordImport(long j11, boolean z11, boolean z12);

    private native boolean nativeOnRecordReload(long j11, int i11, boolean z11);

    private native boolean nativeOnRecordRemove(long j11, int i11, boolean z11);

    private native boolean nativeOnRecordStart(long j11, int i11, boolean z11, int i12);

    private native boolean nativeOnRecordSuspend(long j11, int i11, boolean z11, int i12);

    private native void nativeOnResume(long j11);

    private native String nativeOnSchcityGet(long j11, String str);

    private native boolean nativeOnUsrcityMsgInterval(long j11, int i11);

    private native int nativeOnWifiRecordAdd(long j11, int i11);

    private native boolean nativePerformAction(long j11, String str);

    private native boolean nativePreload(long j11, Bundle bundle, int i11);

    private native int nativeQueryInterface(long j11);

    private native byte[] nativeReadMapResData(long j11, String str);

    private native void nativeRecycleMemory(long j11, int i11);

    private native int nativeRelease(long j11);

    private native void nativeRemove3DModelIDForFilterList(long j11, String str);

    private native boolean nativeRemoveBmLayer(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeRemoveItemData(long j11, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeRemoveLayer(long j11, long j12);

    private native void nativeRemoveStreetAllCustomMarker(long j11);

    private native void nativeRemoveStreetCustomMaker(long j11, String str);

    private static native void nativeRenderClearShaderCache(String str);

    private static native void nativeRenderInit(long j11, int i11, int i12, Surface surface, int i13);

    private native void nativeRenderResize(long j11, int i11, int i12);

    private native void nativeResetImageRes(long j11);

    private native boolean nativeResumeCache(long j11);

    private native boolean nativeSaveCache(long j11);

    private native void nativeSaveScreenToLocal(long j11, String str, String str2);

    private native String nativeScrPtToGeoPoint(long j11, int i11, int i12);

    private static native void nativeSet3DModelEnable(long j11, boolean z11);

    private native void nativeSetAllStreetCustomMarkerVisibility(long j11, boolean z11);

    private native void nativeSetBackgroundColor(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSetCustomStyleEnable(long j11, boolean z11);

    private native void nativeSetCustomVMPDataRoot(long j11, String str);

    private static native void nativeSetDEMEnable(long j11, boolean z11);

    private native void nativeSetDpiScale(long j11, float f11);

    private static native void nativeSetDrawHouseHeightEnable(long j11, boolean z11);

    private native void nativeSetEnableIndoor3D(long j11, boolean z11);

    /* JADX INFO: Access modifiers changed from: private */
    public native String nativeSetFocus(long j11, long j12, long j13, boolean z11, Bundle bundle);

    private native void nativeSetFontSizeLevel(long j11, int i11);

    private native void nativeSetFullscreenMaskColor(long j11, int i11);

    private native void nativeSetGlobalLightEnable(long j11, boolean z11);

    private native void nativeSetHeatMapFrameAnimationIndex(long j11, long j12, int i11);

    private native boolean nativeSetItsPreTime(long j11, int i11, int i12, int i13);

    private native boolean nativeSetLayerSceneMode(long j11, long j12, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSetLayersClickable(long j11, long j12, boolean z11);

    private native void nativeSetLocationLayerData(long j11, Bundle bundle);

    private native void nativeSetMapBackgroundImage(long j11, Bundle bundle);

    private native int nativeSetMapControlMode(long j11, int i11);

    private native void nativeSetMapLanguage(long j11, int i11);

    private native boolean nativeSetMapScene(long j11, int i11);

    private native boolean nativeSetMapSceneAttr(long j11, int i11);

    private native void nativeSetMapStatus(long j11, Bundle bundle);

    private static native void nativeSetMapStatusLimits(long j11, Bundle bundle);

    private native boolean nativeSetMapStatusLimitsLevel(long j11, int i11, int i12);

    private native boolean nativeSetMapTheme(long j11, int i11, Bundle bundle);

    private native boolean nativeSetMapThemeScene(long j11, int i11, int i12, Bundle bundle);

    private static native void nativeSetMaxAndMinZoomLevel(long j11, Bundle bundle);

    private native void nativeSetPoiTagEnable(long j11, int i11, boolean z11);

    private native void nativeSetRecommendPOIScene(long j11, int i11);

    private static native void nativeSetSkyboxStyle(long j11, int i11);

    private native void nativeSetStreetArrowShow(long j11, boolean z11);

    private static native void nativeSetStreetLayerNewDesignFlag(long j11, boolean z11);

    private native void nativeSetStreetMarkerClickable(long j11, String str, boolean z11);

    private native void nativeSetStreetRoadClickable(long j11, boolean z11);

    private native void nativeSetStyleMode(long j11, int i11);

    private native void nativeSetTargetStreetCustomMarkerVisibility(long j11, boolean z11, String str);

    private native boolean nativeSetTestSwitch(long j11, boolean z11);

    private native void nativeSetTrafficUGCData(long j11, String str);

    private native void nativeSetUniversalFilter(long j11, String str);

    private native void nativeSetUseCustomVMP(long j11, boolean z11);

    private native void nativeShowBaseIndoorMap(long j11, boolean z11);

    private native void nativeShowFootMarkGrid(long j11, boolean z11, String str);

    private native void nativeShowHotMap(long j11, boolean z11, int i11);

    private native void nativeShowHotMapWithUid(long j11, boolean z11, int i11, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeShowLayers(long j11, long j12, boolean z11);

    private native void nativeShowMistMap(long j11, boolean z11, String str);

    private native boolean nativeShowParticleEffect(long j11, int i11);

    private native boolean nativeShowParticleEffectByName(long j11, String str, boolean z11);

    private native boolean nativeShowParticleEffectByType(long j11, int i11);

    private native boolean nativeShowParticleEffectByTypeAndPos(long j11, int i11, float f11, float f12, float f13);

    private native boolean nativeShowParticleEffectByTypeAndStyleID(long j11, int i11, int i12);

    private native void nativeShowSatelliteMap(long j11, boolean z11);

    private native void nativeShowStreetPOIMarker(long j11, boolean z11);

    private native void nativeShowStreetPopup(long j11, boolean z11);

    private native void nativeShowStreetRoadMap(long j11, boolean z11);

    private native void nativeShowTrafficMap(long j11, boolean z11);

    private native void nativeShowTrafficUGCMap(long j11, boolean z11);

    private native void nativeShowUniversalLayer(long j11, Bundle bundle);

    private native void nativeStartHeatMapFrameAnimation(long j11, long j12);

    private native void nativeStartIndoorAnimation(long j11);

    private native void nativeStopHeatMapFrameAnimation(long j11, long j12);

    private native void nativeSurfaceDestroyed(long j11, Surface surface);

    private native boolean nativeSwitchBaseIndoorMapFloor(long j11, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeSwitchLayer(long j11, long j12, long j13);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSyncClearLayer(long j11, long j12);

    private native void nativeUnFocusTrafficUGCLabel(long j11);

    private native void nativeUpdateBaseLayers(long j11);

    private native void nativeUpdateDrawFPS(long j11);

    private native void nativeUpdateFootMarkGrid(long j11);

    private native void nativeUpdateHeatMapData(long j11, long j12, Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeUpdateLayers(long j11, long j12);

    private native String nativeworldPointToScreenPoint(long j11, float f11, float f12, float f13);

    public float getZoomToBound(Bundle bundle, int i11, int i12) {
        return nativeGetZoomToBound(this.f15274b, bundle, i11, i12);
    }

    public boolean layersIsShow(long j11) throws Throwable {
        boolean zTryLock;
        boolean z11 = false;
        try {
            zTryLock = this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
            if (!zTryLock) {
                if (zTryLock) {
                    this.f15276d.readLock().unlock();
                }
                return false;
            }
            try {
                if (m16596a(j11)) {
                    if (zTryLock) {
                        this.f15276d.readLock().unlock();
                    }
                    return false;
                }
                boolean zNativeLayersIsShow = nativeLayersIsShow(this.f15274b, j11);
                if (zTryLock) {
                    this.f15276d.readLock().unlock();
                }
                return zNativeLayersIsShow;
            } catch (Exception unused) {
                if (zTryLock) {
                    this.f15276d.readLock().unlock();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                z11 = zTryLock;
                if (z11) {
                    this.f15276d.readLock().unlock();
                }
                throw th;
            }
        } catch (Exception unused2) {
            zTryLock = false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public native void nativeAddOneOverlayItem(long j11, Bundle bundle);

    public native void nativeAddOverlayItems(long j11, Bundle[] bundleArr, int i11);

    public native boolean nativeAddTileOverlay(long j11, Bundle bundle);

    public native boolean nativeCleanSDKTileDataCache(long j11, long j12);

    public native void nativeRemoveOneOverlayItem(long j11, Bundle bundle);

    public native void nativeUpdateOneOverlayItem(long j11, Bundle bundle);

    public native boolean nativeUpdateSDKTile(long j11, Bundle bundle);

    public void showHotMap(boolean z11, int i11) {
        nativeShowHotMap(this.f15274b, z11, i11);
    }

    public void add3DModelIDForFilterList(String str) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeAdd3DModelIDForFilterList(j11, str);
        }
    }

    public boolean addBmLayerBelow(long j11, long j12, int i11, int i12) {
        return nativeAddBmLayerBelow(this.f15274b, j11, j12, i11, i12);
    }

    public void addHexagonMapData(long j11, Bundle bundle) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeAddHexagonMapData(j12, j11, bundle);
        }
    }

    public long addLayer(int i11, int i12, String str) {
        long jNativeAddLayer = nativeAddLayer(this.f15274b, i11, i12, str);
        this.f15277e.remove(Long.valueOf(jNativeAddLayer));
        return jNativeAddLayer;
    }

    public void addPopupData(Bundle bundle) {
        nativeAddPopupData(this.f15274b, bundle);
    }

    public void addRtPopData(Bundle bundle) {
        nativeAddRtPopData(this.f15274b, bundle);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeAddStreetCustomMarker(j11, bundle, bitmap);
        }
    }

    public void beginLocationLayerAnimation() {
        nativeBeginLocationLayerAnimation(this.f15274b);
    }

    public void cancelPreload(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeCancelPreload(j11, i11);
        }
    }

    public boolean cleanCache(int i11, boolean z11) {
        return nativeCleanCache(this.f15274b, i11, z11);
    }

    public void clearFullscreenMaskColor() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeClearFullscreenMaskColor(j11);
        }
    }

    public void clearHeatMapLayerCache(long j11) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeClearHeatMapLayerCache(j12, j11);
        }
    }

    public void clearHexagonLayerCache(long j11) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeClearHexagonLayerCache(j12, j11);
        }
    }

    public void clearLocationLayerData(Bundle bundle) {
        nativeClearLocationLayerData(this.f15274b, bundle);
    }

    public void clearMistmapLayer() {
        nativeClearMistmapLayer(this.f15274b);
    }

    public void clearUniversalLayer() {
        nativeClearUniversalLayer(this.f15274b);
    }

    public boolean closeCache() {
        return nativeCloseCache(this.f15274b);
    }

    public void closeParticleEffect(String str) {
        nativeCloseParticleEffect(this.f15274b, str);
    }

    public void closeParticleEffectByType(int i11) {
        nativeCloseParticleEffectByType(this.f15274b, i11);
    }

    public long createDuplicate() {
        return nativeCreateDuplicate(this.f15274b);
    }

    public boolean customParticleEffectByType(int i11, Bundle bundle) {
        return nativeCustomParticleEffectByType(this.f15274b, i11, bundle);
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() throws InterruptedException {
        if (this.f15274b == 0) {
            return 0;
        }
        this.f15275c = true;
        m16601b();
        int iNativeRelease = nativeRelease(this.f15274b);
        this.f15274b = 0L;
        return iNativeRelease;
    }

    public int draw() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeDraw(j11);
        }
        return 0;
    }

    public void enablePOIAnimation(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeEnablePOIAnimation(j11, z11);
        }
    }

    public void entrySearchTopic(int i11, String str, String str2) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeEntrySearchTopic(j11, i11, str, str2);
        }
    }

    public void exitSearchTopic() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeExitSearchTopic(j11);
        }
    }

    public void focusTrafficUGCLabel() {
        nativeFocusTrafficUGCLabel(this.f15274b);
    }

    public String geoPt3ToScrPoint(int i11, int i12, int i13) {
        return nativeGeoPt3ToScrPoint(this.f15274b, i11, i12, i13);
    }

    public String geoPtToScrPoint(int i11, int i12) {
        return nativeGeoPtToScrPoint(this.f15274b, i11, i12);
    }

    public boolean get3DModelEnable() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGet3DModelEnable(j11);
        }
        return false;
    }

    public float getAdapterZoomUnitsEx() {
        return nativeGetAdapterZoomUnitsEx(this.f15274b);
    }

    public int getCacheSize(int i11) {
        return nativeGetCacheSize(this.f15274b, i11);
    }

    public String getCityInfoByID(int i11) {
        return nativeGetCityInfoByID(this.f15274b, i11);
    }

    public boolean getDEMEnable() {
        long j11 = this.f15274b;
        if (j11 == 0) {
            return false;
        }
        nativeGetDEMEnable(j11);
        return false;
    }

    public float getDpiScale() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetDpiScale(j11);
        }
        return 1.0f;
    }

    public boolean getDrawHouseHeightEnable() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetDrawHouseHeightEnable(j11);
        }
        return false;
    }

    public Bundle getDrawingMapStatus() {
        return nativeGetDrawingMapStatus(this.f15274b);
    }

    public float getFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return nativeGetFZoomToBoundF(this.f15274b, bundle, bundle2);
    }

    public String getFocusedBaseIndoorMapInfo() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetFocusedBaseIndoorMapInfo(j11);
        }
        return null;
    }

    public int getFontSizeLevel() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetFontSizeLevel(j11);
        }
        return 1;
    }

    public long getLayerIDByTag(String str) {
        if (this.f15274b == 0 || TextUtils.isEmpty(str)) {
            return 0L;
        }
        return nativeGetLayerIDByTag(this.f15274b, str);
    }

    public boolean getMapBarData(Bundle bundle) {
        return nativeGetMapBarData(this.f15274b, bundle);
    }

    public int getMapLanguage() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetMapLanguage(j11);
        }
        return 0;
    }

    public int getMapRenderType() {
        return nativeGetMapRenderType(this.f15274b);
    }

    public int getMapScene() {
        return nativeGetMapScene(this.f15274b);
    }

    public int getMapSceneAttr() {
        return nativeGetMapSceneAttr(this.f15274b);
    }

    public Bundle getMapStatus(boolean z11) {
        return nativeGetMapStatus(this.f15274b, z11);
    }

    public Bundle getMapStatusLimits() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetMapStatusLimits(j11);
        }
        return null;
    }

    public boolean getMapStatusLimitsLevel(int[] iArr) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetMapStatusLimitsLevel(j11, iArr);
        }
        return false;
    }

    public int getMapTheme() {
        return nativeGetMapTheme(this.f15274b);
    }

    public long getNativeMapPointer() {
        return this.f15274b;
    }

    public String getNearlyObjID(long j11, int i11, int i12, int i13) throws Throwable {
        NABaseMap nABaseMap;
        boolean zTryLock = false;
        try {
            zTryLock = this.f15276d.readLock().tryLock(C23470c.f86893b, TimeUnit.MILLISECONDS);
            if (!zTryLock) {
                if (zTryLock) {
                    this.f15276d.readLock().unlock();
                }
                return "";
            }
            if (m16596a(j11)) {
                if (zTryLock) {
                    this.f15276d.readLock().unlock();
                }
                return "";
            }
            nABaseMap = this;
            try {
                String strNativeGetNearlyObjID = nABaseMap.nativeGetNearlyObjID(this.f15274b, j11, i11, i12, i13);
                if (zTryLock) {
                    nABaseMap.f15276d.readLock().unlock();
                }
                return strNativeGetNearlyObjID;
            } catch (Exception unused) {
                if (zTryLock) {
                    nABaseMap.f15276d.readLock().unlock();
                }
                return "";
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                if (!zTryLock) {
                    throw th3;
                }
                nABaseMap.f15276d.readLock().unlock();
                throw th3;
            }
        } catch (Exception unused2) {
            nABaseMap = this;
        } catch (Throwable th4) {
            th = th4;
            nABaseMap = this;
        }
    }

    public String getPoiMarkData(int i11, int i12, int i13, int i14, boolean z11) {
        return nativeGetPoiMarkData(this.f15274b, i11, i12, i13, i14, z11);
    }

    public boolean getPoiTagEnable(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetPoiTagEnable(j11, i11);
        }
        return false;
    }

    public void getProjectMatrix(float[] fArr) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeGetProjectionMatrix(j11, fArr);
        }
    }

    public String getProjectionPt(String str) {
        return nativeGetProjectionPt(this.f15274b, str);
    }

    public int getScaleLevel(int i11, int i12) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetScaleLevel(j11, i11, i12);
        }
        return -1;
    }

    public int getSkyboxStyle() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeGetSkyboxStyle(j11);
        }
        return 0;
    }

    public String getStreetRoadNearPointFromCenter(double d11, double d12, int i11) {
        return nativeGetStreetRoadNearPointFromCenter(this.f15274b, d11, d12, i11);
    }

    public int getVMPMapCityInfo(Bundle bundle) {
        return nativeGetVMPMapCityInfo(this.f15274b, bundle);
    }

    public void getViewMatrix(float[] fArr) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeGetViewMatrix(j11, fArr);
        }
    }

    public float getZoomToBound(long j11, Bundle bundle, int i11, int i12) {
        return nativeGetZoomToBound(j11, bundle, i11, i12);
    }

    public float getZoomToBoundF(Bundle bundle) {
        return nativeGetZoomToBoundF(this.f15274b, bundle);
    }

    public boolean importMapTheme(int i11) {
        return nativeImportMapTheme(this.f15274b, i11);
    }

    public boolean init(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z11, boolean z12) {
        long j11 = this.f15274b;
        return j11 != 0 && nativeInit(j11, str, str2, str3, str4, str5, str6, str7, i11, i12, i13, i14, i15, i16, i17, z11, z12);
    }

    public void initHeatMapData(long j11, Bundle bundle) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeInitHeatMapData(j12, j11, bundle);
        }
    }

    public boolean initWithOptions(Bundle bundle, boolean z11) {
        long j11 = this.f15274b;
        return j11 != 0 && nativeInitWithBundle(j11, bundle, z11);
    }

    public boolean isAnimationRunning() {
        return nativeIsAnimationRunning(this.f15274b);
    }

    public boolean isBaseIndoorMapMode() {
        long j11 = this.f15274b;
        return j11 != 0 && nativeIsBaseIndoorMapMode(j11);
    }

    public boolean isEnableIndoor3D() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeIsEnableIndoor3D(j11);
        }
        return true;
    }

    public boolean isNaviMode() {
        return nativeIsNaviMode(this.f15274b);
    }

    public boolean isPointInFocusBarBorder(double d11, double d12, double d13) {
        long j11 = this.f15274b;
        return j11 != 0 && nativeIsPointInFocusBarBorder(j11, d11, d12, d13);
    }

    public boolean isPointInFocusIDRBorder(double d11, double d12) {
        long j11 = this.f15274b;
        return j11 != 0 && nativeIsPointInFocusIDRBorder(j11, d11, d12);
    }

    public boolean isStreetArrowShown() {
        return nativeIsStreetArrowShown(this.f15274b);
    }

    public boolean isStreetCustomMarkerShown() {
        return nativeIsStreetCustomMarkerShown(this.f15274b);
    }

    public boolean isStreetPOIMarkerShown() {
        long j11 = this.f15274b;
        return j11 != 0 && nativeIsStreetPOIMarkerShown(j11);
    }

    public boolean isStreetRoadClickable() {
        return nativeIsStreetRoadClickable(this.f15274b);
    }

    public boolean moveLayerBelowTo(long j11, int i11) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            return nativeMoveLayerBelowTo(j12, j11, i11);
        }
        return false;
    }

    public void moveToScrPoint(int i11, int i12) {
        nativeMoveToScrPoint(this.f15274b, i11, i12);
    }

    public void onBackground() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeOnBackground(j11);
        }
    }

    public void onForeground() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeOnForeground(j11);
        }
    }

    public String onHotcityGet() {
        return nativeOnHotcityGet(this.f15274b);
    }

    public void onPause() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeOnPause(j11);
        }
    }

    public boolean onRecordAdd(int i11) {
        return nativeOnRecordAdd(this.f15274b, i11);
    }

    public String onRecordGetAll() {
        return nativeOnRecordGetAll(this.f15274b);
    }

    public String onRecordGetAt(int i11) {
        return nativeOnRecordGetAt(this.f15274b, i11);
    }

    public boolean onRecordImport(boolean z11, boolean z12) {
        return nativeOnRecordImport(this.f15274b, z11, z12);
    }

    public boolean onRecordReload(int i11, boolean z11) {
        return nativeOnRecordReload(this.f15274b, i11, z11);
    }

    public boolean onRecordRemove(int i11, boolean z11) {
        return nativeOnRecordRemove(this.f15274b, i11, z11);
    }

    public boolean onRecordStart(int i11, boolean z11, int i12) {
        return nativeOnRecordStart(this.f15274b, i11, z11, i12);
    }

    public boolean onRecordSuspend(int i11, boolean z11, int i12) {
        return nativeOnRecordSuspend(this.f15274b, i11, z11, i12);
    }

    public void onResume() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeOnResume(j11);
        }
    }

    public String onSchcityGet(String str) {
        return nativeOnSchcityGet(this.f15274b, str);
    }

    public boolean onUsrcityMsgInterval(int i11) {
        return nativeOnUsrcityMsgInterval(this.f15274b, i11);
    }

    public int onWifiRecordAdd(int i11) {
        return nativeOnWifiRecordAdd(this.f15274b, i11);
    }

    public boolean performAction(String str) {
        return nativePerformAction(this.f15274b, str);
    }

    public boolean preLoad(int i11, List<C5210j> list) {
        if (this.f15274b != 0 && list != null && list.size() > 0) {
            Bundle bundle = new Bundle();
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < list.size(); i12++) {
                C5210j c5210j = list.get(i12);
                ParcelItem parcelItem = new ParcelItem();
                Bundle bundle2 = new Bundle();
                bundle2.putDouble("x", c5210j.f15159d);
                bundle2.putDouble("y", c5210j.f15160e);
                bundle2.putDouble("z", c5210j.f15161f);
                bundle2.putFloat("level", c5210j.f15156a);
                bundle2.putInt("rotation", c5210j.f15157b);
                bundle2.putInt("overlooking", c5210j.f15158c);
                parcelItem.setBundle(bundle2);
                arrayList.add(parcelItem);
            }
            if (arrayList.size() > 0) {
                ParcelItem[] parcelItemArr = new ParcelItem[arrayList.size()];
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    parcelItemArr[i13] = (ParcelItem) arrayList.get(i13);
                }
                bundle.putParcelableArray("points", parcelItemArr);
                return nativePreload(this.f15274b, bundle, i11);
            }
        }
        return false;
    }

    public byte[] readMapResData(String str) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeReadMapResData(j11, str);
        }
        return null;
    }

    public void recycleMemory(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeRecycleMemory(j11, i11);
        }
    }

    public void remove3DModelIDForFilterList(String str) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeRemove3DModelIDForFilterList(j11, str);
        }
    }

    public void removeBmLayer(long j11) {
        nativeRemoveBmLayer(this.f15274b, j11);
    }

    public void removeOneOverlayItems(Bundle[] bundleArr) {
        if (bundleArr == null || !m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5247f(bundleArr));
    }

    public void removeStreetAllCustomMarker() {
        nativeRemoveStreetAllCustomMarker(this.f15274b);
    }

    public void removeStreetCustomMaker(String str) {
        nativeRemoveStreetCustomMaker(this.f15274b, str);
    }

    public void renderInit(int i11, int i12, Surface surface, int i13) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeRenderInit(j11, i11, i12, surface, i13);
        }
    }

    @Deprecated
    public int renderRender() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeDraw(j11);
        }
        return 0;
    }

    public void renderResize(int i11, int i12) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeRenderResize(j11, i11, i12);
        }
    }

    public void resetImageRes() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeResetImageRes(j11);
        }
    }

    public boolean resumeCache() {
        return nativeResumeCache(this.f15274b);
    }

    public boolean saveCache() {
        try {
            return nativeSaveCache(this.f15274b);
        } catch (Throwable unused) {
            return false;
        }
    }

    public void saveScreenToLocal(String str, String str2) {
        nativeSaveScreenToLocal(this.f15274b, str, str2);
    }

    public String scrPtToGeoPoint(int i11, int i12) {
        return nativeScrPtToGeoPoint(this.f15274b, i11, i12);
    }

    public void set3DModelEnable(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSet3DModelEnable(j11, z11);
        }
    }

    public void setAllStreetCustomMarkerVisibility(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetAllStreetCustomMarkerVisibility(j11, z11);
        }
    }

    public void setBackgroundColor(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetBackgroundColor(j11, i11);
        }
    }

    public void setCallback(C5217q c5217q) {
        BaseMapCallback.setMapCallback(this.f15274b, c5217q);
    }

    public void setDEMEnable(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetDEMEnable(j11, z11);
        }
    }

    public void setDpiScale(float f11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetDpiScale(j11, f11);
        }
    }

    public void setDrawHouseHeightEnable(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetDrawHouseHeightEnable(j11, z11);
        }
    }

    public void setEnableIndoor3D(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetEnableIndoor3D(j11, z11);
        }
    }

    public void setFontSizeLevel(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetFontSizeLevel(j11, i11);
        }
    }

    public void setFullscreenMaskColor(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetFullscreenMaskColor(j11, i11);
        }
    }

    public void setGlobalLightEnable(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetGlobalLightEnable(j11, z11);
        }
    }

    public void setHeatMapFrameAnimationIndex(long j11, int i11) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeSetHeatMapFrameAnimationIndex(j12, j11, i11);
        }
    }

    public boolean setItsPreTime(int i11, int i12, int i13) {
        return nativeSetItsPreTime(this.f15274b, i11, i12, i13);
    }

    public boolean setLayerSceneMode(long j11, int i11) {
        return nativeSetLayerSceneMode(this.f15274b, j11, i11);
    }

    public void setLocationLayerData(Bundle bundle) {
        nativeSetLocationLayerData(this.f15274b, bundle);
    }

    public void setMapBackgroundImage(Bundle bundle) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetMapBackgroundImage(j11, bundle);
        }
    }

    public int setMapControlMode(int i11) {
        return nativeSetMapControlMode(this.f15274b, i11);
    }

    public void setMapLanguage(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetMapLanguage(j11, i11);
        }
    }

    public void setMapScene(int i11) {
        nativeSetMapScene(this.f15274b, i11);
    }

    public boolean setMapSceneAttr(int i11) {
        return nativeSetMapSceneAttr(this.f15274b, i11);
    }

    public void setMapStatus(Bundle bundle) {
        nativeSetMapStatus(this.f15274b, bundle);
    }

    public void setMapStatusLimits(Bundle bundle) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetMapStatusLimits(j11, bundle);
        }
    }

    public boolean setMapStatusLimitsLevel(int i11, int i12) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            return nativeSetMapStatusLimitsLevel(j11, i11, i12);
        }
        return false;
    }

    public boolean setMapTheme(int i11, Bundle bundle) {
        return nativeSetMapTheme(this.f15274b, i11, bundle);
    }

    public boolean setMapThemeScene(int i11, int i12, Bundle bundle) {
        return nativeSetMapThemeScene(this.f15274b, i11, i12, bundle);
    }

    public void setMaxAndMinZoomLevel(Bundle bundle) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetMaxAndMinZoomLevel(j11, bundle);
        }
    }

    public void setNewMapStatus(Bundle bundle) {
        nativeNewSetMapStatus(this.f15274b, bundle);
    }

    public void setPoiTagEnable(int i11, boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetPoiTagEnable(j11, i11, z11);
        }
    }

    public void setRecommendPOIScene(int i11) {
        nativeSetRecommendPOIScene(this.f15274b, i11);
    }

    public void setSkyboxStyle(int i11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetSkyboxStyle(j11, i11);
        }
    }

    public void setStreetArrowShow(boolean z11) {
        nativeSetStreetArrowShow(this.f15274b, z11);
    }

    public void setStreetLayerNewDesignFlag(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetStreetLayerNewDesignFlag(j11, z11);
        }
    }

    public void setStreetMarkerClickable(String str, boolean z11) {
        nativeSetStreetMarkerClickable(this.f15274b, str, z11);
    }

    public void setStreetRoadClickable(boolean z11) {
        nativeSetStreetRoadClickable(this.f15274b, z11);
    }

    public void setStyleMode(int i11) {
        nativeSetStyleMode(this.f15274b, i11);
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z11, String str) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSetTargetStreetCustomMarkerVisibility(j11, z11, str);
        }
    }

    public boolean setTestSwitch(boolean z11) {
        return nativeSetTestSwitch(this.f15274b, z11);
    }

    public void setTrafficUGCData(String str) {
        nativeSetTrafficUGCData(this.f15274b, str);
    }

    public void setUniversalFilter(String str) {
        nativeSetUniversalFilter(this.f15274b, str);
    }

    public void showBaseIndoorMap(boolean z11) {
        nativeShowBaseIndoorMap(this.f15274b, z11);
    }

    public void showFootMarkGrid(boolean z11, String str) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeShowFootMarkGrid(j11, z11, str);
        }
    }

    public void showHotMap(boolean z11, int i11, String str) {
        nativeShowHotMapWithUid(this.f15274b, z11, i11, str);
    }

    public void showMistMap(boolean z11, String str) {
        nativeShowMistMap(this.f15274b, z11, str);
    }

    public boolean showParticleEffect(int i11) {
        return nativeShowParticleEffect(this.f15274b, i11);
    }

    public boolean showParticleEffectByName(String str, boolean z11) {
        return nativeShowParticleEffectByName(this.f15274b, str, z11);
    }

    public boolean showParticleEffectByType(int i11) {
        return nativeShowParticleEffectByType(this.f15274b, i11);
    }

    public boolean showParticleEffectByTypeAndPos(int i11, float f11, float f12, float f13) {
        return nativeShowParticleEffectByTypeAndPos(this.f15274b, i11, f11, f12, f13);
    }

    public boolean showParticleEffectByTypeAndStyleID(int i11, int i12) {
        return nativeShowParticleEffectByTypeAndStyleID(this.f15274b, i11, i12);
    }

    public void showSatelliteMap(boolean z11) {
        nativeShowSatelliteMap(this.f15274b, z11);
    }

    public void showStreetPOIMarker(boolean z11) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeShowStreetPOIMarker(j11, z11);
        }
    }

    public void showStreetPopup(boolean z11) {
        nativeShowStreetPopup(this.f15274b, z11);
    }

    public void showStreetRoadMap(boolean z11) {
        nativeShowStreetRoadMap(this.f15274b, z11);
    }

    public void showTrafficMap(boolean z11) {
        nativeShowTrafficMap(this.f15274b, z11);
    }

    public void showTrafficUGCMap(boolean z11) {
        nativeShowTrafficUGCMap(this.f15274b, z11);
    }

    public void showUniversalLayer(Bundle bundle) {
        nativeShowUniversalLayer(this.f15274b, bundle);
    }

    public void startHeatMapFrameAnimation(long j11) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeStartHeatMapFrameAnimation(j12, j11);
        }
    }

    public void startIndoorAnimation() {
        nativeStartIndoorAnimation(this.f15274b);
    }

    public void stopHeatMapFrameAnimation(long j11) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeStopHeatMapFrameAnimation(j12, j11);
        }
    }

    public void surfaceDestroyed(Surface surface) {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeSurfaceDestroyed(j11, surface);
        }
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        return nativeSwitchBaseIndoorMapFloor(this.f15274b, str, str2);
    }

    public void unFocusTrafficUGCLabel() {
        nativeUnFocusTrafficUGCLabel(this.f15274b);
    }

    public void updateBaseLayers() {
        nativeUpdateBaseLayers(this.f15274b);
    }

    public void updateDrawFPS() {
        long j11 = this.f15274b;
        if (j11 != 0) {
            nativeUpdateDrawFPS(j11);
        }
    }

    public void updateFootMarkGrid() {
        nativeUpdateFootMarkGrid(this.f15274b);
    }

    public void updateHeatMapData(long j11, Bundle bundle) {
        long j12 = this.f15274b;
        if (j12 != 0) {
            nativeUpdateHeatMapData(j12, j11, bundle);
        }
    }

    public String worldPointToScreenPoint(float f11, float f12, float f13) {
        return nativeworldPointToScreenPoint(this.f15274b, f11, f12, f13);
    }

    public static void renderClearShaderCache(String str) {
        nativeRenderClearShaderCache(str);
    }

    public void addItemData(Bundle bundle, boolean z11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5258q(bundle, z11));
    }

    public void addOneOverlayItem(Bundle bundle) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5243b(bundle));
    }

    public void addOverlayItems(Bundle[] bundleArr, int i11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5244c(bundleArr, i11));
    }

    public void clearLayer(long j11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5256o(j11));
    }

    public void clearSDKLayer(long j11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5255n(j11));
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        long jNativeCreate = nativeCreate();
        this.f15274b = jNativeCreate;
        nativeInitLayerCallback(jNativeCreate);
        return this.f15274b;
    }

    public long createByDuplicate(long j11) {
        long jNativeCreateDuplicate = nativeCreateDuplicate(j11);
        this.f15274b = jNativeCreateDuplicate;
        if (jNativeCreateDuplicate != 0) {
            nativeInitLayerCallback(jNativeCreateDuplicate);
        }
        return this.f15274b;
    }

    public boolean initCustomStyle(String str, String str2) {
        if (!m16595a()) {
            return false;
        }
        this.f15273a.submit(new RunnableC5248g(str, str2));
        return true;
    }

    public boolean removeItemData(Bundle bundle) {
        if (!m16595a()) {
            return false;
        }
        this.f15273a.submit(new RunnableC5242a(bundle));
        return true;
    }

    public void removeLayer(long j11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5253l(j11));
    }

    public void removeOneOverlayItem(Bundle bundle) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5246e(bundle));
    }

    public void setCustomStyleEnable(boolean z11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5249h(z11));
    }

    public void setFocus(long j11, long j12, boolean z11, Bundle bundle) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5257p(j11, j12, z11, bundle));
    }

    public void setLayersClickable(long j11, boolean z11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5251j(j11, z11));
    }

    public void showLayers(long j11, boolean z11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5250i(j11, z11));
    }

    public boolean switchLayer(long j11, long j12) {
        if (!m16595a()) {
            return false;
        }
        this.f15273a.submit(new RunnableC5254m(j11, j12));
        return true;
    }

    public void updateLayers(long j11) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5252k(j11));
    }

    public void updateOneOverlayItem(Bundle bundle) {
        if (!m16595a()) {
            return;
        }
        this.f15273a.submit(new RunnableC5245d(bundle));
    }

    /* renamed from: b */
    private void m16601b() throws InterruptedException {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.f15273a;
            if (threadPoolExecutor != null) {
                if (threadPoolExecutor.getQueue() != null) {
                    this.f15273a.getQueue().clear();
                }
                this.f15273a.shutdown();
                this.f15273a.awaitTermination(100L, TimeUnit.MILLISECONDS);
                this.f15273a.shutdownNow();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m16596a(long j11) {
        return this.f15277e.contains(Long.valueOf(j11)) && j11 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m16595a() {
        return (this.f15273a.isShutdown() || this.f15273a.isTerminated()) ? false : true;
    }

    @Deprecated
    public void renderDone() {
    }
}
