package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comapi.map.C4985b;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.List;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C5211k implements SurfaceRenderer {

    /* renamed from: a */
    public static boolean f15162a;

    /* renamed from: d */
    private InterfaceC5222v f15165d;

    /* renamed from: e */
    private WeakReference<MapSurfaceView> f15166e;

    /* renamed from: f */
    private WeakReference<MapTextureView> f15167f;

    /* renamed from: g */
    private InterfaceC5188c f15168g;

    /* renamed from: i */
    private int f15170i;

    /* renamed from: j */
    private int f15171j;

    /* renamed from: k */
    private int f15172k;

    /* renamed from: l */
    private int f15173l;

    /* renamed from: m */
    private Bitmap.Config f15174m;

    /* renamed from: n */
    private InterfaceC5205e f15175n;

    /* renamed from: o */
    private boolean f15176o;

    /* renamed from: p */
    private int f15177p;

    /* renamed from: q */
    private int f15178q;

    /* renamed from: r */
    private int f15179r;

    /* renamed from: v */
    public int f15183v;

    /* renamed from: w */
    public int f15184w;

    /* renamed from: b */
    private AppBaseMap f15163b = null;

    /* renamed from: c */
    private boolean f15164c = false;

    /* renamed from: h */
    private volatile boolean f15169h = false;

    /* renamed from: s */
    private long f15180s = 0;

    /* renamed from: t */
    private boolean f15181t = false;

    /* renamed from: u */
    private volatile boolean f15182u = false;

    /* renamed from: x */
    public int f15185x = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.k$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ MapSurfaceView f15186a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(MapSurfaceView mapSurfaceView) {
            this.f15186a = mapSurfaceView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MapSurfaceView mapSurfaceView = this.f15186a;
            if (mapSurfaceView != null) {
                mapSurfaceView.setBackgroundResource(0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.k$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bitmap f15188a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(Bitmap bitmap) {
            this.f15188a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5211k.this.f15168g.mo14295a(this.f15188a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.k$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bitmap f15190a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(Bitmap bitmap) {
            this.f15190a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5211k.this.f15168g.mo14295a(this.f15190a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C5211k(WeakReference<MapSurfaceView> weakReference, InterfaceC5222v interfaceC5222v) {
        this.f15165d = interfaceC5222v;
        this.f15166e = weakReference;
    }

    /* renamed from: b */
    public void m16495b() {
        this.f15182u = true;
    }

    /* renamed from: c */
    public void m16496c() {
        this.f15182u = false;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceCreated(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        this.f15176o = false;
        this.f15177p = 0;
        this.f15179r = 0;
        this.f15178q = 0;
        if (m16488a()) {
            this.f15163b.renderInit(i11, i12, surfaceHolder != null ? surfaceHolder.getSurface() : null, i13);
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("BasicMap onSurfaceCreated ok");
            }
        }
    }

    /* renamed from: a */
    public void m16493a(AppBaseMap appBaseMap) {
        this.f15163b = appBaseMap;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceChanged(int i11, int i12) {
        AppBaseMap appBaseMap = this.f15163b;
        if (appBaseMap != null) {
            appBaseMap.renderResize(i11, i12);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap onSurfaceChanged width = " + i11 + "; height = " + i12);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        Surface surface = surfaceHolder != null ? surfaceHolder.getSurface() : null;
        AppBaseMap appBaseMap = this.f15163b;
        if (appBaseMap != null) {
            appBaseMap.surfaceDestroyed(surface);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap onSurfaceDestroyed");
        }
    }

    /* renamed from: a */
    public void m16494a(boolean z11) {
        this.f15164c = z11;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onDrawFrame(Object obj) {
        C4985b baseMap;
        C4985b baseMap2;
        List<InterfaceC5223w> list;
        List<InterfaceC5223w> list2;
        InterfaceC5205e interfaceC5205e;
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MapSurfaceView mapSurfaceView2;
        if (m16488a()) {
            boolean z11 = true;
            if (!this.f15181t) {
                this.f15181t = true;
                WeakReference<MapSurfaceView> weakReference = this.f15166e;
                if (weakReference != null && (mapSurfaceView2 = weakReference.get()) != null) {
                    try {
                        mapSurfaceView2.post(new a(mapSurfaceView2));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f15162a) {
                f15162a = false;
                return;
            }
            if (!this.f15182u) {
                int iDraw = this.f15163b.Draw();
                WeakReference<MapSurfaceView> weakReference2 = this.f15166e;
                if (weakReference2 != null && (mapSurfaceView = weakReference2.get()) != null) {
                    if (iDraw == 1) {
                        mapSurfaceView.requestRender();
                    } else if (mapSurfaceView.getRenderMode() != 0) {
                        mapSurfaceView.setRenderMode(0);
                    }
                }
                WeakReference<MapTextureView> weakReference3 = this.f15167f;
                if (weakReference3 != null && (mapTextureView = weakReference3.get()) != null) {
                    if (iDraw == 1) {
                        mapTextureView.requestRender();
                    } else if (mapTextureView.getRenderMode() != 0) {
                        mapTextureView.setRenderMode(0);
                    }
                }
                if (this.f15169h) {
                    this.f15169h = false;
                    if (this.f15168g != null) {
                        m16487a(obj);
                    }
                }
                if (!this.f15176o) {
                    int i11 = this.f15177p + 1;
                    this.f15177p = i11;
                    if (i11 == 2 && (interfaceC5205e = this.f15175n) != null) {
                        interfaceC5205e.m16424a();
                        if (OpenLogUtil.isMapLogEnable()) {
                            C4979b.m14854a().m14857a("BasicMap onDrawFirstFrame");
                        }
                    }
                    if (this.f15177p != 2) {
                        z11 = false;
                    }
                    this.f15176o = z11;
                }
                WeakReference<MapSurfaceView> weakReference4 = this.f15166e;
                if (weakReference4 != null && weakReference4.get() != null) {
                    baseMap = this.f15166e.get().getBaseMap();
                } else {
                    baseMap = null;
                }
                if (baseMap != null && (list2 = baseMap.f14038v) != null) {
                    for (InterfaceC5223w interfaceC5223w : list2) {
                        C5002s c5002sM15016m = baseMap.m15016m();
                        if (interfaceC5223w != null) {
                            interfaceC5223w.mo14311a((GL10) null, c5002sM15016m);
                        }
                    }
                }
                WeakReference<MapTextureView> weakReference5 = this.f15167f;
                if (weakReference5 != null && weakReference5.get() != null) {
                    baseMap2 = this.f15167f.get().getBaseMap();
                } else {
                    baseMap2 = null;
                }
                if (baseMap2 != null && (list = baseMap2.f14038v) != null) {
                    for (InterfaceC5223w interfaceC5223w2 : list) {
                        C5002s c5002sM15016m2 = baseMap2.m15016m();
                        if (interfaceC5223w2 != null) {
                            interfaceC5223w2.mo14311a((GL10) null, c5002sM15016m2);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m16488a() {
        return this.f15163b != null && this.f15164c;
    }

    /* renamed from: a */
    private void m16487a(Object obj) {
        Object obj2;
        MapTextureView mapTextureView;
        int i11;
        int i12;
        MapSurfaceView mapSurfaceView;
        int i13;
        int i14;
        if (this.f15168g == null) {
            return;
        }
        WeakReference<MapSurfaceView> weakReference = this.f15166e;
        if (weakReference == null || (mapSurfaceView = weakReference.get()) == null || (i13 = this.f15170i) <= 0 || (i14 = this.f15171j) <= 0) {
            obj2 = obj;
        } else {
            obj2 = obj;
            MapTaskManager.postToMainThread(new b(mapSurfaceView.captureImageFromSurface(this.f15172k, this.f15173l, i13, i14, obj2, this.f15174m)), 0L);
        }
        WeakReference<MapTextureView> weakReference2 = this.f15167f;
        if (weakReference2 == null || (mapTextureView = weakReference2.get()) == null || (i11 = this.f15170i) <= 0 || (i12 = this.f15171j) <= 0) {
            return;
        }
        MapTaskManager.postToMainThread(new c(mapTextureView.captureImageFromSurface(this.f15172k, this.f15173l, i11, i12, obj2, this.f15174m)), 0L);
    }

    public C5211k(MapTextureView mapTextureView, InterfaceC5222v interfaceC5222v) {
        this.f15167f = new WeakReference<>(mapTextureView);
        this.f15165d = interfaceC5222v;
    }

    /* renamed from: a */
    public void m16489a(InterfaceC5188c interfaceC5188c, int i11, int i12) {
        this.f15169h = true;
        this.f15168g = interfaceC5188c;
        this.f15170i = i11;
        this.f15171j = i12;
        this.f15174m = null;
    }

    /* renamed from: a */
    public void m16491a(InterfaceC5188c interfaceC5188c, int i11, int i12, Bitmap.Config config) {
        this.f15169h = true;
        this.f15168g = interfaceC5188c;
        this.f15170i = i11;
        this.f15171j = i12;
        this.f15174m = config;
    }

    /* renamed from: a */
    public void m16490a(InterfaceC5188c interfaceC5188c, int i11, int i12, int i13, int i14, Bitmap.Config config) {
        this.f15169h = true;
        this.f15168g = interfaceC5188c;
        this.f15172k = i11;
        this.f15173l = i12;
        this.f15170i = i13;
        this.f15171j = i14;
        this.f15174m = config;
    }

    /* renamed from: a */
    public void m16492a(InterfaceC5205e interfaceC5205e) {
        this.f15175n = interfaceC5205e;
    }
}
