package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4453b;
import com.baidu.mapsdkplatform.comapi.map.C4459b;
import com.baidu.mapsdkplatform.comapi.map.C4476s;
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
class C4685k implements SurfaceRenderer {

    /* renamed from: a */
    public static boolean f13435a;

    /* renamed from: d */
    private InterfaceC4696v f13438d;

    /* renamed from: e */
    private WeakReference<MapSurfaceView> f13439e;

    /* renamed from: f */
    private WeakReference<MapTextureView> f13440f;

    /* renamed from: g */
    private InterfaceC4662c f13441g;

    /* renamed from: i */
    private int f13443i;

    /* renamed from: j */
    private int f13444j;

    /* renamed from: k */
    private int f13445k;

    /* renamed from: l */
    private int f13446l;

    /* renamed from: m */
    private Bitmap.Config f13447m;

    /* renamed from: n */
    private InterfaceC4679e f13448n;

    /* renamed from: o */
    private boolean f13449o;

    /* renamed from: p */
    private int f13450p;

    /* renamed from: q */
    private int f13451q;

    /* renamed from: r */
    private int f13452r;

    /* renamed from: v */
    public int f13456v;

    /* renamed from: w */
    public int f13457w;

    /* renamed from: b */
    private AppBaseMap f13436b = null;

    /* renamed from: c */
    private boolean f13437c = false;

    /* renamed from: h */
    private volatile boolean f13442h = false;

    /* renamed from: s */
    private long f13453s = 0;

    /* renamed from: t */
    private boolean f13454t = false;

    /* renamed from: u */
    private volatile boolean f13455u = false;

    /* renamed from: x */
    public int f13458x = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.k$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ MapSurfaceView f13459a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(MapSurfaceView mapSurfaceView) {
            this.f13459a = mapSurfaceView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MapSurfaceView mapSurfaceView = this.f13459a;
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
        final /* synthetic */ Bitmap f13461a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(Bitmap bitmap) {
            this.f13461a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4685k.this.f13441g.mo11014a(this.f13461a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.k$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Bitmap f13463a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(Bitmap bitmap) {
            this.f13463a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4685k.this.f13441g.mo11014a(this.f13463a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C4685k(WeakReference<MapSurfaceView> weakReference, InterfaceC4696v interfaceC4696v) {
        this.f13438d = interfaceC4696v;
        this.f13439e = weakReference;
    }

    /* renamed from: b */
    public void m13214b() {
        this.f13455u = true;
    }

    /* renamed from: c */
    public void m13215c() {
        this.f13455u = false;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceCreated(SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
        this.f13449o = false;
        this.f13450p = 0;
        this.f13452r = 0;
        this.f13451q = 0;
        if (m13207a()) {
            this.f13436b.renderInit(i9, i10, surfaceHolder != null ? surfaceHolder.getSurface() : null, i11);
            if (OpenLogUtil.isMapLogEnable()) {
                C4453b.m11573a().m11576a("BasicMap onSurfaceCreated ok");
            }
        }
    }

    /* renamed from: a */
    public void m13212a(AppBaseMap appBaseMap) {
        this.f13436b = appBaseMap;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceChanged(int i9, int i10) {
        AppBaseMap appBaseMap = this.f13436b;
        if (appBaseMap != null) {
            appBaseMap.renderResize(i9, i10);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4453b.m11573a().m11576a("BasicMap onSurfaceChanged width = " + i9 + "; height = " + i10);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        Surface surface = surfaceHolder != null ? surfaceHolder.getSurface() : null;
        AppBaseMap appBaseMap = this.f13436b;
        if (appBaseMap != null) {
            appBaseMap.surfaceDestroyed(surface);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4453b.m11573a().m11576a("BasicMap onSurfaceDestroyed");
        }
    }

    /* renamed from: a */
    public void m13213a(boolean z9) {
        this.f13437c = z9;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceRenderer
    public void onDrawFrame(Object obj) {
        C4459b baseMap;
        C4459b baseMap2;
        List<InterfaceC4697w> list;
        List<InterfaceC4697w> list2;
        InterfaceC4679e interfaceC4679e;
        MapTextureView mapTextureView;
        MapSurfaceView mapSurfaceView;
        MapSurfaceView mapSurfaceView2;
        if (m13207a()) {
            boolean z9 = true;
            if (!this.f13454t) {
                this.f13454t = true;
                WeakReference<MapSurfaceView> weakReference = this.f13439e;
                if (weakReference != null && (mapSurfaceView2 = weakReference.get()) != null) {
                    try {
                        mapSurfaceView2.post(new a(mapSurfaceView2));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f13435a) {
                f13435a = false;
                return;
            }
            if (!this.f13455u) {
                int iDraw = this.f13436b.Draw();
                WeakReference<MapSurfaceView> weakReference2 = this.f13439e;
                if (weakReference2 != null && (mapSurfaceView = weakReference2.get()) != null) {
                    if (iDraw == 1) {
                        mapSurfaceView.requestRender();
                    } else if (mapSurfaceView.getRenderMode() != 0) {
                        mapSurfaceView.setRenderMode(0);
                    }
                }
                WeakReference<MapTextureView> weakReference3 = this.f13440f;
                if (weakReference3 != null && (mapTextureView = weakReference3.get()) != null) {
                    if (iDraw == 1) {
                        mapTextureView.requestRender();
                    } else if (mapTextureView.getRenderMode() != 0) {
                        mapTextureView.setRenderMode(0);
                    }
                }
                if (this.f13442h) {
                    this.f13442h = false;
                    if (this.f13441g != null) {
                        m13206a(obj);
                    }
                }
                if (!this.f13449o) {
                    int i9 = this.f13450p + 1;
                    this.f13450p = i9;
                    if (i9 == 2 && (interfaceC4679e = this.f13448n) != null) {
                        interfaceC4679e.m13143a();
                        if (OpenLogUtil.isMapLogEnable()) {
                            C4453b.m11573a().m11576a("BasicMap onDrawFirstFrame");
                        }
                    }
                    if (this.f13450p != 2) {
                        z9 = false;
                    }
                    this.f13449o = z9;
                }
                WeakReference<MapSurfaceView> weakReference4 = this.f13439e;
                if (weakReference4 != null && weakReference4.get() != null) {
                    baseMap = this.f13439e.get().getBaseMap();
                } else {
                    baseMap = null;
                }
                if (baseMap != null && (list2 = baseMap.f12311v) != null) {
                    for (InterfaceC4697w interfaceC4697w : list2) {
                        C4476s c4476sM11735m = baseMap.m11735m();
                        if (interfaceC4697w != null) {
                            interfaceC4697w.mo11030a((GL10) null, c4476sM11735m);
                        }
                    }
                }
                WeakReference<MapTextureView> weakReference5 = this.f13440f;
                if (weakReference5 != null && weakReference5.get() != null) {
                    baseMap2 = this.f13440f.get().getBaseMap();
                } else {
                    baseMap2 = null;
                }
                if (baseMap2 != null && (list = baseMap2.f12311v) != null) {
                    for (InterfaceC4697w interfaceC4697w2 : list) {
                        C4476s c4476sM11735m2 = baseMap2.m11735m();
                        if (interfaceC4697w2 != null) {
                            interfaceC4697w2.mo11030a((GL10) null, c4476sM11735m2);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m13207a() {
        return this.f13436b != null && this.f13437c;
    }

    /* renamed from: a */
    private void m13206a(Object obj) {
        Object obj2;
        MapTextureView mapTextureView;
        int i9;
        int i10;
        MapSurfaceView mapSurfaceView;
        int i11;
        int i12;
        if (this.f13441g == null) {
            return;
        }
        WeakReference<MapSurfaceView> weakReference = this.f13439e;
        if (weakReference == null || (mapSurfaceView = weakReference.get()) == null || (i11 = this.f13443i) <= 0 || (i12 = this.f13444j) <= 0) {
            obj2 = obj;
        } else {
            obj2 = obj;
            MapTaskManager.postToMainThread(new b(mapSurfaceView.captureImageFromSurface(this.f13445k, this.f13446l, i11, i12, obj2, this.f13447m)), 0L);
        }
        WeakReference<MapTextureView> weakReference2 = this.f13440f;
        if (weakReference2 == null || (mapTextureView = weakReference2.get()) == null || (i9 = this.f13443i) <= 0 || (i10 = this.f13444j) <= 0) {
            return;
        }
        MapTaskManager.postToMainThread(new c(mapTextureView.captureImageFromSurface(this.f13445k, this.f13446l, i9, i10, obj2, this.f13447m)), 0L);
    }

    public C4685k(MapTextureView mapTextureView, InterfaceC4696v interfaceC4696v) {
        this.f13440f = new WeakReference<>(mapTextureView);
        this.f13438d = interfaceC4696v;
    }

    /* renamed from: a */
    public void m13208a(InterfaceC4662c interfaceC4662c, int i9, int i10) {
        this.f13442h = true;
        this.f13441g = interfaceC4662c;
        this.f13443i = i9;
        this.f13444j = i10;
        this.f13447m = null;
    }

    /* renamed from: a */
    public void m13210a(InterfaceC4662c interfaceC4662c, int i9, int i10, Bitmap.Config config) {
        this.f13442h = true;
        this.f13441g = interfaceC4662c;
        this.f13443i = i9;
        this.f13444j = i10;
        this.f13447m = config;
    }

    /* renamed from: a */
    public void m13209a(InterfaceC4662c interfaceC4662c, int i9, int i10, int i11, int i12, Bitmap.Config config) {
        this.f13442h = true;
        this.f13441g = interfaceC4662c;
        this.f13445k = i9;
        this.f13446l = i10;
        this.f13443i = i11;
        this.f13444j = i12;
        this.f13447m = config;
    }

    /* renamed from: a */
    public void m13211a(InterfaceC4679e interfaceC4679e) {
        this.f13448n = interfaceC4679e;
    }
}
