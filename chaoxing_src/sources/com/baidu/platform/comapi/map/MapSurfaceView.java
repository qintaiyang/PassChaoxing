package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comapi.map.C4985b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.MapBound;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.map.C5206f;
import com.baidu.platform.comapi.map.C5220t;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.heytap.mcssdk.constant.MessageConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MapSurfaceView extends SurfaceHolderCallback2C5221u implements View.OnKeyListener, MapViewInterface, MapRenderModeChangeListener, InterfaceC5222v {

    /* renamed from: b */
    private static int f14909b;

    /* renamed from: c */
    private static final ExecutorService f14910c = Executors.newSingleThreadExecutor();

    /* renamed from: A */
    protected C4985b f14911A;

    /* renamed from: B */
    private int f14912B;

    /* renamed from: C */
    private int f14913C;

    /* renamed from: D */
    private int f14914D;

    /* renamed from: d */
    private volatile boolean f14915d;

    /* renamed from: e */
    private volatile boolean f14916e;

    /* renamed from: f */
    private volatile boolean f14917f;

    /* renamed from: g */
    private volatile boolean f14918g;

    /* renamed from: h */
    private boolean f14919h;

    /* renamed from: i */
    private boolean f14920i;

    /* renamed from: j */
    protected MapController f14921j;

    /* renamed from: k */
    protected C5217q f14922k;

    /* renamed from: l */
    protected C5209i f14923l;

    /* renamed from: m */
    protected C5211k f14924m;

    /* renamed from: n */
    private LocationOverlay f14925n;

    /* renamed from: o */
    protected volatile boolean f14926o;

    /* renamed from: p */
    private boolean f14927p;

    /* renamed from: q */
    private List<BmLayer> f14928q;

    /* renamed from: r */
    private List<Overlay> f14929r;

    /* renamed from: s */
    private int f14930s;

    /* renamed from: t */
    private int f14931t;

    /* renamed from: u */
    private HashSet<InterfaceC5214n> f14932u;

    /* renamed from: v */
    protected boolean f14933v;

    /* renamed from: w */
    protected C5225y f14934w;

    /* renamed from: x */
    protected GestureDetector f14935x;

    /* renamed from: y */
    protected InterfaceC5215o f14936y;

    /* renamed from: z */
    private boolean f14937z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.MapSurfaceView$a */
    public class RunnableC5172a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5172a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            NBSRunnableInstrumentation.preRunMethod(this);
            MapController mapController = MapSurfaceView.this.f14921j;
            if (mapController != null && (baseMap = mapController.getBaseMap()) != null) {
                baseMap.ShowSatelliteMap(MapSurfaceView.this.f14916e);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.MapSurfaceView$b */
    public class RunnableC5173b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5173b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            NBSRunnableInstrumentation.preRunMethod(this);
            MapController mapController = MapSurfaceView.this.f14921j;
            if (mapController != null && (baseMap = mapController.getBaseMap()) != null) {
                baseMap.ShowTrafficMap(MapSurfaceView.this.f14915d);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.MapSurfaceView$c */
    public class RunnableC5174c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5174c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            NBSRunnableInstrumentation.preRunMethod(this);
            MapController mapController = MapSurfaceView.this.f14921j;
            if (mapController != null && (baseMap = mapController.getBaseMap()) != null) {
                baseMap.ShowTrafficMap(MapSurfaceView.this.f14915d);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.MapSurfaceView$d */
    public class RunnableC5175d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5175d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            NBSRunnableInstrumentation.preRunMethod(this);
            MapController mapController = MapSurfaceView.this.f14921j;
            if (mapController != null && (baseMap = mapController.getBaseMap()) != null) {
                baseMap.ShowStreetRoadMap(MapSurfaceView.this.f14917f);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.map.MapSurfaceView$e */
    public class RunnableC5176e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f14942a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5176e(boolean z11) {
            this.f14942a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppBaseMap baseMap;
            NBSRunnableInstrumentation.preRunMethod(this);
            MapController mapController = MapSurfaceView.this.f14921j;
            if (mapController != null && (baseMap = mapController.getBaseMap()) != null) {
                baseMap.ShowBaseIndoorMap(this.f14942a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.MapSurfaceView$f */
    public class C5177f implements C5206f.g {

        /* renamed from: a */
        private int f14944a;

        private C5177f() {
            this.f14944a = 12440;
        }

        /* renamed from: a */
        public String m16354a(String str, int i11) {
            return str + " failed: " + m16352a(i11);
        }

        /* renamed from: b */
        public void m16355b(String str, int i11) {
            throw new RuntimeException(m16354a(str, i11));
        }

        /* renamed from: a */
        private String m16352a(int i11) {
            switch (i11) {
                case MessageConstant.CommandId.COMMAND_BASE /* 12288 */:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case MessageConstant.CommandId.COMMAND_UNREGISTER /* 12290 */:
                    return "EGL_BAD_ACCESS";
                case MessageConstant.CommandId.COMMAND_STATISTIC /* 12291 */:
                    return "EGL_BAD_ALLOC";
                case MessageConstant.CommandId.COMMAND_SET_ALIAS /* 12292 */:
                    return "EGL_BAD_ATTRIBUTE";
                case 12293:
                    return "EGL_BAD_CONFIG";
                case 12294:
                    return "EGL_BAD_CONTEXT";
                case 12295:
                    return "EGL_BAD_CURRENT_SURFACE";
                case 12296:
                    return "EGL_BAD_DISPLAY";
                case 12297:
                    return "EGL_BAD_MATCH";
                case MessageConstant.CommandId.COMMAND_SET_PUSH_TIME /* 12298 */:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case MessageConstant.CommandId.COMMAND_PAUSE_PUSH /* 12299 */:
                    return "EGL_BAD_NATIVE_WINDOW";
                case MessageConstant.CommandId.COMMAND_RESUME_PUSH /* 12300 */:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return m16353b(i11);
            }
        }

        @Override // com.baidu.platform.comapi.map.C5206f.g
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{this.f14944a, 2, 12344});
        }

        @Override // com.baidu.platform.comapi.map.C5206f.g
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (eGLContext != null && eGLDisplay != null) {
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
                if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                    Log.e("MapContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                    m16355b("eglDestroyContex", egl10.eglGetError());
                }
            }
            MapSurfaceView.this.onRecycle();
        }

        public /* synthetic */ C5177f(MapSurfaceView mapSurfaceView, RunnableC5172a runnableC5172a) {
            this();
        }

        /* renamed from: b */
        private String m16353b(int i11) {
            return "0x" + Integer.toHexString(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.MapSurfaceView$g */
    public class C5178g extends GestureDetector.SimpleOnGestureListener {
        private C5178g() {
        }

        public /* synthetic */ C5178g(MapSurfaceView mapSurfaceView, RunnableC5172a runnableC5172a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            BmDrawItem bmDrawItemM16138a;
            List<InterfaceC5223w> list;
            super.onLongPress(motionEvent);
            MapController mapController = MapSurfaceView.this.f14921j;
            if (mapController != null && mapController.getBaseMap() != null) {
                MapController mapController2 = MapSurfaceView.this.f14921j;
                if (mapController2.mIsMapLoadFinish) {
                    String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), MapSurfaceView.this.f14921j.nearlyRadius);
                    GeoPoint geoPointFromPixels = null;
                    if (strGetNearlyObjID != null && !strGetNearlyObjID.equals("")) {
                        MapSurfaceView mapSurfaceView = MapSurfaceView.this;
                        if (mapSurfaceView.f14921j.mListeners != null) {
                            if (mapSurfaceView.getProjection() != null) {
                                geoPointFromPixels = MapSurfaceView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                            }
                            for (InterfaceC5223w interfaceC5223w : MapSurfaceView.this.f14921j.mListeners) {
                                if (interfaceC5223w != null) {
                                    if (interfaceC5223w.mo14318a(strGetNearlyObjID)) {
                                        MapSurfaceView.this.f14921j.mHasMapObjDraging = true;
                                    } else if (geoPointFromPixels != null) {
                                        interfaceC5223w.mo14331e(geoPointFromPixels);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (OverlayUtil.isOverlayUpgrade() && MapSurfaceView.this.f14928q != null && !MapSurfaceView.this.f14928q.isEmpty() && (bmDrawItemM16138a = ((BmLayer) MapSurfaceView.this.f14928q.get(0)).m16138a((int) motionEvent.getX(), (int) motionEvent.getY(), MapSurfaceView.this.f14921j.nearlyRadius)) != null && (list = MapSurfaceView.this.f14921j.mListeners) != null) {
                        for (InterfaceC5223w interfaceC5223w2 : list) {
                            if (interfaceC5223w2 != null && interfaceC5223w2.mo14317a(bmDrawItemM16138a)) {
                                MapSurfaceView.this.f14921j.mHasBmDrawItemDraging = true;
                            }
                        }
                    }
                    MapSurfaceView mapSurfaceView2 = MapSurfaceView.this;
                    if (mapSurfaceView2.f14921j.mListeners != null) {
                        if (mapSurfaceView2.getProjection() != null) {
                            geoPointFromPixels = MapSurfaceView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                        }
                        if (geoPointFromPixels != null) {
                            for (InterfaceC5223w interfaceC5223w3 : MapSurfaceView.this.f14921j.mListeners) {
                                if (interfaceC5223w3 != null) {
                                    interfaceC5223w3.mo14331e(geoPointFromPixels);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public MapSurfaceView(Context context) {
        super(context);
        this.f14915d = false;
        this.f14916e = false;
        this.f14917f = false;
        this.f14918g = true;
        this.f14919h = true;
        this.f14920i = true;
        this.f14921j = null;
        this.f14922k = null;
        this.f14923l = null;
        this.f14926o = false;
        this.f14927p = true;
        this.f14928q = new ArrayList();
        this.f14929r = new ArrayList();
        this.f14930s = 0;
        this.f14931t = 0;
        this.f14932u = new HashSet<>();
        this.f14933v = true;
        this.f14937z = true;
        this.f14912B = 0;
        this.f14913C = 0;
        this.f14914D = 0;
        f14909b++;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayerBelow(Overlay overlay, BmLayer bmLayer) {
        return overlay != null ? addBmLayerBelow(overlay.mLayerID, bmLayer) : addBmLayerBelow(0L, bmLayer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean addOverlay(Overlay overlay) {
        MapController mapController;
        if (overlay != null) {
            try {
                mapController = this.f14921j;
            } finally {
            }
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                if (overlay instanceof InnerOverlay) {
                    InnerOverlay innerOverlay = (InnerOverlay) overlay;
                    if (innerOverlay.mBaseMap == null) {
                        innerOverlay.mBaseMap = getController().getBaseMap();
                    }
                    if (!innerOverlay.addedToMapView()) {
                        return false;
                    }
                    synchronized (this) {
                        this.f14929r.add(overlay);
                        this.f14922k.m16504a((InnerOverlay) overlay);
                    }
                    return true;
                }
                if (!(overlay instanceof ItemizedOverlay)) {
                    return false;
                }
                ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
                long jAddLayer = baseMap.AddLayer(itemizedOverlay.getUpdateType(), 0, MapController.ITEM_LAYER_TAG);
                overlay.mLayerID = jAddLayer;
                if (jAddLayer == 0) {
                    return false;
                }
                synchronized (this) {
                    this.f14929r.add(overlay);
                    itemizedOverlay.m16317c();
                    baseMap.SetLayersClickable(overlay.mLayerID, true);
                    baseMap.ShowLayers(overlay.mLayerID, true);
                    baseMap.UpdateLayers(overlay.mLayerID);
                }
                return true;
            }
        }
        return false;
    }

    public void animateTo(MapStatus mapStatus, int i11) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i11);
        }
    }

    public void doCaptureMapView(InterfaceC5188c interfaceC5188c, int i11, int i12) {
        this.f14924m.m16489a(interfaceC5188c, i11, i12);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean enable3D() {
        return true;
    }

    public synchronized Overlay getOverlay(int i11) {
        if (i11 == 21) {
            return null;
        }
        for (Overlay overlay : this.f14929r) {
            if (overlay.mType == i11) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound) {
        SysOSUtil sysOSUtil = SysOSUtil.getInstance();
        return getZoomToBound(mapBound, sysOSUtil.getScreenWidth(), sysOSUtil.getScreenHeight());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound, int i11, int i12) {
        if (this.f14921j == null) {
            return 0.0f;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(StudyStatistics.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt(StudyStatistics.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f14921j.getZoomToBoundF(bundle);
    }

    public boolean inRangeOfView(float f11, float f12) {
        float f13 = 0;
        return f11 >= f13 && f11 <= ((float) this.f14930s) && f12 >= f13 && f12 <= ((float) this.f14931t);
    }

    public synchronized boolean insertOverlay(Overlay overlay, int i11) {
        MapController mapController;
        try {
            if ((overlay instanceof InnerOverlay) && (mapController = this.f14921j) != null) {
                InnerOverlay innerOverlay = (InnerOverlay) overlay;
                if (innerOverlay.mBaseMap == null) {
                    innerOverlay.mBaseMap = mapController.getBaseMap();
                }
                this.f14929r.add(overlay);
                this.f14922k.m16504a(innerOverlay);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return false;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (this != view || keyEvent.getAction() != 0) {
            return false;
        }
        switch (i11) {
            case 19:
                this.f14921j.scrollBy(0, -50);
                break;
            case 20:
                this.f14921j.scrollBy(0, 50);
                break;
            case 21:
                this.f14921j.scrollBy(-50, 0);
                break;
            case 22:
                this.f14921j.scrollBy(50, 0);
                break;
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onMapRenderModeChange(int i11) {
        InterfaceC5215o interfaceC5215o;
        if (i11 == 1) {
            requestRender();
            return;
        }
        if (i11 == 0) {
            if (getRenderMode() != 0) {
                setRenderMode(0);
            }
        } else {
            if (i11 != 2 || (interfaceC5215o = this.f14936y) == null) {
                return;
            }
            interfaceC5215o.m16501a();
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeBmLayer(BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f14921j;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.removeBmLayer(bmLayer.getNativeInstance());
                synchronized (this) {
                    this.f14928q.remove(bmLayer);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeOverlay(Overlay overlay) {
        if (overlay != null) {
            MapController mapController = this.f14921j;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.ClearLayer(overlay.mLayerID);
                baseMap.ShowLayers(overlay.mLayerID, false);
                baseMap.UpdateLayers(overlay.mLayerID);
                baseMap.RemoveLayer(overlay.mLayerID);
                synchronized (this) {
                    try {
                        if (overlay instanceof ItemizedOverlay) {
                            this.f14929r.remove(overlay);
                        } else if (overlay instanceof InnerOverlay) {
                            this.f14929r.remove(overlay);
                            this.f14922k.m16505a(overlay);
                        }
                        overlay.mLayerID = 0L;
                    } finally {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void saveScreenToLocal(String str) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.saveScreenToLocal(str);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(float f11) {
        if (this.f14921j == null) {
            return;
        }
        getController().getFocusedBaseIndoorMapInfo();
        if (f11 < 4.0f) {
            f11 = 4.0f;
        } else {
            float f12 = 22;
            if (f11 > f12) {
                f11 = f12;
            }
        }
        MapStatus mapStatus = getMapStatus();
        if (mapStatus != null) {
            mapStatus.level = f11;
            animateTo(mapStatus, 300);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean switchOverlay(Overlay overlay, Overlay overlay2) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || overlay2 == null || (mapController = this.f14921j) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        return baseMap.SwitchLayer(overlay.mLayerID, overlay2.mLayerID);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    /* renamed from: a */
    public InterfaceSurfaceHolderCallback2C5219s mo16348a(C5220t.a aVar, boolean z11, Context context) {
        InterfaceSurfaceHolderCallback2C5219s interfaceSurfaceHolderCallback2C5219sMo16348a = super.mo16348a(aVar, z11, context);
        if (interfaceSurfaceHolderCallback2C5219sMo16348a instanceof C5206f) {
            C5206f c5206f = (C5206f) interfaceSurfaceHolderCallback2C5219sMo16348a;
            if (this.f14937z) {
                c5206f.m16439a(new C5177f(this, null));
            }
        }
        return interfaceSurfaceHolderCallback2C5219sMo16348a;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayer(BmLayer bmLayer) {
        return addBmLayerBelow(0L, bmLayer);
    }

    public void addSimpleOnGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.f14934w.m16514a(simpleOnGestureListener);
    }

    public void addStateListener(InterfaceC5214n interfaceC5214n) {
        if (interfaceC5214n != null) {
            this.f14932u.add(interfaceC5214n);
        }
    }

    /* renamed from: b */
    public void m16351b() {
        MapController mapController = this.f14921j;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        m16349a();
    }

    public void beginLocationLayerAnimation() {
        LocationOverlay locationOverlay = this.f14925n;
        if (locationOverlay != null) {
            locationOverlay.beginLocationLayerAnimation();
        }
    }

    public void clearDefaultLocationLayerData(Bundle bundle) {
        this.f14925n.clearLocationLayerData(bundle);
    }

    public void doCaptureMapView(InterfaceC5188c interfaceC5188c, int i11, int i12, Bitmap.Config config) {
        this.f14924m.m16491a(interfaceC5188c, i11, i12, config);
    }

    public void forceSetTraffic(boolean z11) {
        if (this.f14921j != null) {
            this.f14915d = z11;
        }
        f14910c.submit(new RunnableC5173b());
    }

    public C4985b getBaseMap() {
        return this.f14911A;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<BmLayer> getBmlayers() {
        return this.f14928q;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapController getController() {
        return this.f14921j;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getCurrentMapStatus() {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            return mapController.getCurrentMapStatus();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getCurrentZoomLevel() {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            return mapController.getCurrentZoomLevel();
        }
        return 0.0f;
    }

    public LocationOverlay getDefaultLocationLay() {
        return this.f14925n;
    }

    public int getFPS() {
        return this.f15202a.getFPS();
    }

    public float getFZoomToBoundF(MapBound mapBound, MapBound mapBound2) {
        if (this.f14921j == null) {
            return 0.0f;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(StudyStatistics.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt(StudyStatistics.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        Bundle bundle2 = new Bundle();
        bundle2.putInt(StudyStatistics.LEFT, mapBound2.leftBottomPt.getIntX());
        bundle2.putInt("bottom", mapBound2.leftBottomPt.getIntY());
        bundle2.putInt(StudyStatistics.RIGHT, mapBound2.rightTopPt.getIntX());
        bundle2.putInt("top", mapBound2.rightTopPt.getIntY());
        return this.f14921j.GetFZoomToBoundF(bundle, bundle2);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.GeoBound getGeoRound() {
        MapController mapController = this.f14921j;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().geoRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public GeoPoint getMapCenter() {
        MapController mapController = this.f14921j;
        if (mapController == null) {
            return null;
        }
        MapStatus mapStatus = mapController.getMapStatus();
        return new GeoPoint(mapStatus.centerPtY, mapStatus.centerPtX);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getMapRotation() {
        MapController mapController = this.f14921j;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().rotation;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getMapStatus() {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            return mapController.getMapStatus();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            return mapController.getMapViewListener();
        }
        return null;
    }

    public OnLongPressListener getOnLongPressListener() {
        return this.f14934w.m16513a();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<Overlay> getOverlays() {
        return this.f14929r;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getOverlooking() {
        MapController mapController = this.f14921j;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().overlooking;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public Projection getProjection() {
        return this.f14923l;
    }

    public ExecutorService getSingleThreadPool() {
        return f14910c;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.WinRound getWinRound() {
        MapController mapController = this.f14921j;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().winRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomLevel() {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            return mapController.getZoomLevel();
        }
        return 0.0f;
    }

    public double getZoomUnitsInMeter() {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            return mapController.getZoomUnitsInMeter();
        }
        return 0.0d;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isBaseIndoorMap() {
        return this.f14918g;
    }

    public boolean isPredictTraffic() {
        return this.f14912B > 0 || this.f14913C > 0 || this.f14914D > 0;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isSatellite() {
        return this.f14916e;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isStreetRoad() {
        return this.f14917f;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isTraffic() {
        return this.f14915d;
    }

    public void onBackground() {
        if (this.f14920i) {
            return;
        }
        MapController mapController = this.f14921j;
        if (mapController != null && mapController.getBaseMap() != null) {
            this.f14921j.getBaseMap().OnBackground();
        }
        this.f14920i = true;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.onDetachedFromWindow();
    }

    public void onForeground() {
        if (this.f14920i) {
            MapController mapController = this.f14921j;
            if (mapController != null && mapController.getBaseMap() != null) {
                this.f14921j.getBaseMap().OnForeground();
            }
            this.f14920i = false;
            if (this.f15202a.getViewType() == C5220t.a.VULKAN) {
                C5211k c5211k = this.f14924m;
                if (c5211k != null) {
                    c5211k.m16496c();
                }
                super.onResume();
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public void onPause() {
        if (this.f14919h) {
            return;
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap onPause");
        }
        C5211k c5211k = this.f14924m;
        if (c5211k != null) {
            c5211k.m16495b();
        }
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.onPause();
        }
        Iterator<InterfaceC5214n> it = this.f14932u.iterator();
        while (it.hasNext()) {
            it.next().m16500b(this);
        }
        super.onPause();
        this.f14919h = true;
    }

    public void onRecycle() {
        MapController mapController = this.f14921j;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f14921j.getBaseMap().ResetImageRes();
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public void onResume() {
        if (this.f14919h) {
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("BasicMap onResume isInited = " + this.f14926o);
            }
            if (this.f14926o) {
                C5211k c5211k = this.f14924m;
                if (c5211k != null) {
                    c5211k.m16496c();
                }
                MapController mapController = this.f14921j;
                if (mapController != null) {
                    mapController.onResume();
                }
                Iterator<InterfaceC5214n> it = this.f14932u.iterator();
                while (it.hasNext()) {
                    it.next().m16499a(this);
                }
                setRenderMode(1);
                super.onResume();
                this.f14919h = false;
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void refresh(Overlay overlay) {
        if (overlay == null || this.f14921j == null) {
            return;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            if (itemizedOverlay.m16316b()) {
                if (itemizedOverlay.getAllItem().size() <= 0) {
                    this.f14921j.getBaseMap().ClearLayer(overlay.mLayerID);
                    this.f14921j.getBaseMap().ShowLayers(overlay.mLayerID, false);
                    this.f14921j.getBaseMap().UpdateLayers(overlay.mLayerID);
                } else {
                    this.f14921j.getBaseMap().ShowLayers(overlay.mLayerID, true);
                    this.f14921j.getBaseMap().UpdateLayers(overlay.mLayerID);
                }
                itemizedOverlay.m16315b(false);
            }
        }
        MapController mapController = this.f14921j;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f14921j.getBaseMap().UpdateLayers(overlay.mLayerID);
    }

    public void removeSimpleOnGestureListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        this.f14934w.m16517b(simpleOnGestureListener);
    }

    public void removeStateListener(InterfaceC5214n interfaceC5214n) {
        if (interfaceC5214n != null) {
            this.f14932u.remove(interfaceC5214n);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setBaseIndoorMap(boolean z11) {
        if (this.f14921j != null) {
            this.f14918g = z11;
        }
        f14910c.submit(new RunnableC5176e(z11));
    }

    public void setBaseMap(C4985b c4985b) {
        this.f14911A = c4985b;
    }

    public void setDefaultLocationLayerData(List<OverlayLocationData> list) {
        this.f14925n.setLocationLayerData(list);
    }

    public void setFPS(int i11) {
        this.f15202a.setFPS(i11);
    }

    public void setFirstFrameListener(InterfaceC5205e interfaceC5205e) {
        C5211k c5211k = this.f14924m;
        if (c5211k != null) {
            c5211k.m16492a(interfaceC5205e);
        }
    }

    public void setGestureDetector(GestureDetector gestureDetector) {
        this.f14935x = gestureDetector;
    }

    public boolean setItsPreTime(int i11, int i12, int i13) {
        AppBaseMap baseMap;
        if (this.f14912B == i11 && this.f14913C == i12 && this.f14914D == i13) {
            return true;
        }
        MapController mapController = this.f14921j;
        if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        this.f14912B = i11;
        this.f14913C = i12;
        this.f14914D = i13;
        return baseMap.SetItsPreTime(i11, i12, i13);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapCenter(GeoPoint geoPoint) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            this.f14921j.setMapStatus(mapStatus);
        }
    }

    public void setMapController(MapController mapController) {
        if (this.f14921j != null) {
            return;
        }
        this.f14921j = mapController;
        this.f14924m.m16493a(mapController.getBaseMap());
        this.f14924m.m16494a(true);
        C5217q c5217q = new C5217q(this.f14921j.getBaseMap());
        this.f14922k = c5217q;
        this.f14921j.setOverlayMapCallBack(c5217q);
        this.f14921j.setMapViewInterface(this);
        m16351b();
        this.f14921j.setMapRenderModeChangeListener(this);
        this.f14926o = true;
        this.f14923l = new C5209i(this.f14921j);
        this.f14934w.m16515a(this.f14921j);
    }

    public void setMapRenderStableListener(InterfaceC5215o interfaceC5215o) {
        this.f14936y = interfaceC5215o;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapStatus(MapStatus mapStatus) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.setMapStatus(mapStatus);
        }
    }

    public void setOnLongPressListener(OnLongPressListener onLongPressListener) {
        this.f14934w.m16516a(onLongPressListener);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setOverlooking(int i11) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.overlooking = i11;
            this.f14921j.setMapStatus(mapStatus);
        }
    }

    public void setPixelFormatTransparent(boolean z11) {
        if (z11) {
            getHolder().setFormat(-3);
        } else {
            getHolder().setFormat(-1);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setRotation(int i11) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.rotation = i11;
            this.f14921j.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setSatellite(boolean z11) {
        if (this.f14921j != null) {
            this.f14916e = z11;
        }
        f14910c.submit(new RunnableC5172a());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setStreetRoad(boolean z11) {
        if (this.f14921j != null) {
            this.f14917f = z11;
        }
        f14910c.submit(new RunnableC5175d());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setTraffic(boolean z11) {
        if (this.f14915d == z11) {
            return;
        }
        if (this.f14921j != null) {
            this.f14915d = z11;
        }
        f14910c.submit(new RunnableC5174c());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setWinRound(MapStatus.WinRound winRound) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.winRound = winRound;
            this.f14921j.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        C5211k c5211k = this.f14924m;
        if (c5211k != null) {
            c5211k.f15183v = i12;
            c5211k.f15184w = i13;
            c5211k.f15185x = 0;
        }
        this.f14930s = i12;
        this.f14931t = i13;
        super.surfaceChanged(surfaceHolder, i11, i12, i13);
        if (this.f14921j != null) {
            MapStatus mapStatus = getMapStatus();
            if (mapStatus != null) {
                MapStatus.WinRound winRound = mapStatus.winRound;
                winRound.left = 0;
                winRound.f152660top = 0;
                winRound.bottom = i13;
                winRound.right = i12;
                if (this.f14927p) {
                    this.f14927p = false;
                    this.f14921j.setMapStatusWithAnimation(mapStatus, 4, 0);
                } else {
                    this.f14921j.setMapStatus(mapStatus, false);
                }
                if (this.f14921j.getMapViewSurfaceListener() != null) {
                    this.f14921j.getMapViewSurfaceListener().onSurfaceChanged(i12, i13);
                }
            }
            MapStatus mapStatus2 = getMapStatus();
            MapStatus.WinRound winRound2 = mapStatus2.winRound;
            int iAbs = Math.abs(winRound2.right - winRound2.left);
            MapStatus.WinRound winRound3 = mapStatus2.winRound;
            int iAbs2 = Math.abs(winRound3.bottom - winRound3.f152660top);
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("MapSurfaceView winRoundWidth = " + iAbs + ";winRoundHeight = " + iAbs2 + ";mWidth = " + this.f14930s + ";mHeight = " + this.f14931t);
            }
            if (iAbs > 0 && iAbs2 > 0) {
                this.f14930s = iAbs;
                this.f14931t = iAbs2;
            }
            this.f14921j.setScreenSize(this.f14930s, this.f14931t);
            if (this.f14921j.isNaviMode() && this.f14921j.getNaviMapViewListener() != null) {
                this.f14921j.getNaviMapViewListener().resizeScreen(i12, i13);
            }
        }
        C4985b c4985b = this.f14911A;
        if (c4985b != null) {
            c4985b.m14977b(this.f14930s, this.f14931t);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.surfaceCreated(surfaceHolder);
        if (surfaceHolder == null || surfaceHolder.getSurface().isValid()) {
            return;
        }
        surfaceDestroyed(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
        super.surfaceDestroyed(surfaceHolder);
    }

    public void unInit() {
        C4985b c4985b = this.f14911A;
        if (c4985b != null) {
            List<InterfaceC5223w> list = c4985b.f14038v;
            if (list != null) {
                for (InterfaceC5223w interfaceC5223w : list) {
                    if (interfaceC5223w != null) {
                        interfaceC5223w.mo14307a();
                    }
                }
            }
            this.f14911A.m15002h();
            this.f14911A = null;
        }
        this.f14921j.unInit();
        this.f14921j = null;
        this.f14922k.m16503a();
        this.f14922k = null;
        this.f14923l = null;
        this.f14924m = null;
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap surfaceView unInit");
        }
    }

    public synchronized boolean addBmLayerBelow(long j11, BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f14921j;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                synchronized (this) {
                    if (this.f14928q.contains(bmLayer)) {
                        return false;
                    }
                    this.f14928q.add(bmLayer);
                    return baseMap.addBmLayerBelow(j11, bmLayer.getNativeInstance(), 1, 0);
                }
            }
        }
        return false;
    }

    public void animateTo(MapStatus mapStatus, int i11, int i12) {
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i11, i12);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ Bitmap captureImageFromSurface(int i11, int i12, int i13, int i14, Object obj, Bitmap.Config config) {
        return super.captureImageFromSurface(i11, i12, i13, i14, obj, config);
    }

    public void doCaptureMapView(InterfaceC5188c interfaceC5188c, Rect rect, Bitmap.Config config) {
        if (rect != null) {
            int i11 = rect.left;
            int i12 = this.f14931t;
            int i13 = rect.bottom;
            int i14 = i12 < i13 ? 0 : i12 - i13;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i11 < 0 || i14 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.f14930s) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.f14930s);
            }
            int i15 = iWidth;
            if (iHeight > this.f14931t) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.f14931t);
            }
            int i16 = iHeight;
            if (i11 > com.baidu.mapapi.common.SysOSUtil.getScreenSizeX() || i14 > com.baidu.mapapi.common.SysOSUtil.getScreenSizeY()) {
                return;
            }
            this.f14924m.m16490a(interfaceC5188c, i11, i14, i15, i16, config);
            requestRender();
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ int getDebugFlags() {
        return super.getDebugFlags();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getLatitudeSpan() {
        MapStatus mapStatus = getMapStatus();
        C5209i c5209i = (C5209i) getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = c5209i.fromPixels(winRound.left, winRound.f152660top);
        MapStatus.WinRound winRound2 = mapStatus.winRound;
        return (int) Math.abs(geoPointFromPixels.getLatitude() - c5209i.fromPixels(winRound2.right - 1, winRound2.bottom - 1).getLatitude());
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getLongitudeSpan() {
        MapStatus mapStatus = getMapStatus();
        C5209i c5209i = (C5209i) getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = c5209i.fromPixels(winRound.left, winRound.f152660top);
        MapStatus.WinRound winRound2 = mapStatus.winRound;
        return (int) Math.abs(c5209i.fromPixels(winRound2.right - 1, winRound2.bottom - 1).getLongitude() - geoPointFromPixels.getLongitude());
    }

    public synchronized Overlay getOverlay(Class<?> cls) {
        for (Overlay overlay : this.f14929r) {
            if (overlay.getClass() == cls) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ InterfaceSurfaceHolderCallback2C5219s getRenderControl() {
        return super.getRenderControl();
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ int getRenderMode() {
        return super.getRenderMode();
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ C5220t.a getViewType() {
        return super.getViewType();
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u, android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MapController mapController = this.f14921j;
        if (mapController != null) {
            mapController.updateDrawFPS();
        }
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onRequestRender() {
        requestRender();
    }

    @Override // android.view.View, com.baidu.platform.comapi.map.MapViewInterface
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MapStatus mapStatus = getMapStatus();
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int x11 = (int) motionEvent.getX(i11);
            int y11 = (int) motionEvent.getY(i11);
            if (mapStatus != null) {
                MapStatus.WinRound winRound = mapStatus.winRound;
                if (x11 >= winRound.left && x11 <= winRound.right && y11 >= winRound.f152660top && y11 <= winRound.bottom) {
                }
            }
            return false;
        }
        try {
            GestureDetector gestureDetector = this.f14935x;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            MapController mapController = this.f14921j;
            if (mapController != null) {
                if (mapController.handleTouchEvent(motionEvent)) {
                    return true;
                }
            }
            return super.onTouchEvent(motionEvent);
        } catch (Exception unused) {
            return super.onTouchEvent(motionEvent);
        }
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ void queueEvent(Runnable runnable) {
        super.queueEvent(runnable);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ void requestRender() {
        super.requestRender();
    }

    public void saveScreenToLocal(String str, Rect rect) {
        C4985b c4985b = this.f14911A;
        if (c4985b == null || c4985b.m15004i() == null) {
            return;
        }
        String string = null;
        if (rect != null) {
            int i11 = rect.left;
            int i12 = this.f14931t;
            int i13 = rect.bottom;
            int i14 = i12 < i13 ? 0 : i12 - i13;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i11 < 0 || i14 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.f14930s) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.f14930s);
            }
            if (iHeight > this.f14931t) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.f14931t);
            }
            if (i11 <= com.baidu.mapapi.common.SysOSUtil.getScreenSizeX() && i14 <= com.baidu.mapapi.common.SysOSUtil.getScreenSizeY()) {
                if (iWidth != 0 && iHeight != 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("x", i11);
                        jSONObject.put("y", i14);
                        jSONObject.put("width", iWidth);
                        jSONObject.put("height", iHeight);
                        string = jSONObject.toString();
                    } catch (Exception unused) {
                    }
                }
                this.f14911A.m15004i().SaveScreenToLocal(str, string);
                return;
            }
            this.f14911A.m15004i().SaveScreenToLocal(str, null);
            return;
        }
        this.f14911A.m15004i().SaveScreenToLocal(str, null);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ void setDebugFlags(int i11) {
        super.setDebugFlags(i11);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ void setRenderMode(int i11) {
        super.setRenderMode(i11);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    public /* bridge */ /* synthetic */ void setRenderer(SurfaceRenderer surfaceRenderer) {
        super.setRenderer(surfaceRenderer);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u, android.view.SurfaceHolder.Callback2
    @Deprecated
    public /* bridge */ /* synthetic */ void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        super.surfaceRedrawNeeded(surfaceHolder);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u, android.view.SurfaceHolder.Callback2
    @TargetApi(26)
    public /* bridge */ /* synthetic */ void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        super.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound, int i11, int i12) {
        if (this.f14921j == null) {
            return 0.0f;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(StudyStatistics.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt(StudyStatistics.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f14921j.getZoomToBound(bundle, i11, i12);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(int i11) {
        setZoomLevel(i11);
    }

    @Override // com.baidu.platform.comapi.map.SurfaceHolderCallback2C5221u
    /* renamed from: a */
    public void mo16350a(Context context, C5220t.a aVar, boolean z11) {
        super.mo16350a(context, aVar, z11);
        setBackgroundColor(Color.rgb(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, OneKeyOperationActivity.f53343q, 240));
        setPixelFormatTransparent(false);
        this.f14934w = new C5225y();
        this.f14935x = new GestureDetector(context, this.f14934w);
        C5211k c5211k = new C5211k((WeakReference<MapSurfaceView>) new WeakReference(this), this);
        this.f14924m = c5211k;
        setRenderer(c5211k);
        setRenderMode(1);
        this.f14934w.m16514a(new C5178g(this, null));
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap surfaceView initView");
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound) {
        SysOSUtil sysOSUtil = SysOSUtil.getInstance();
        return getZoomToBoundF(mapBound, sysOSUtil.getScreenWidth(), sysOSUtil.getScreenHeight());
    }

    /* renamed from: a */
    public void m16349a() {
        MapController mapController = this.f14921j;
        if (mapController == null || mapController.getBaseMap() == null || this.f14922k == null) {
            return;
        }
        this.f14929r.clear();
        this.f14922k.m16503a();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setGeoRound(MapStatus.GeoBound geoBound) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapTo2D(boolean z11) {
    }

    public MapSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14915d = false;
        this.f14916e = false;
        this.f14917f = false;
        this.f14918g = true;
        this.f14919h = true;
        this.f14920i = true;
        this.f14921j = null;
        this.f14922k = null;
        this.f14923l = null;
        this.f14926o = false;
        this.f14927p = true;
        this.f14928q = new ArrayList();
        this.f14929r = new ArrayList();
        this.f14930s = 0;
        this.f14931t = 0;
        this.f14932u = new HashSet<>();
        this.f14933v = true;
        this.f14937z = true;
        this.f14912B = 0;
        this.f14913C = 0;
        this.f14914D = 0;
        f14909b++;
    }

    public MapSurfaceView(Context context, C5220t.a aVar) {
        super(context, aVar);
        this.f14915d = false;
        this.f14916e = false;
        this.f14917f = false;
        this.f14918g = true;
        this.f14919h = true;
        this.f14920i = true;
        this.f14921j = null;
        this.f14922k = null;
        this.f14923l = null;
        this.f14926o = false;
        this.f14927p = true;
        this.f14928q = new ArrayList();
        this.f14929r = new ArrayList();
        this.f14930s = 0;
        this.f14931t = 0;
        this.f14932u = new HashSet<>();
        this.f14933v = true;
        this.f14937z = true;
        this.f14912B = 0;
        this.f14913C = 0;
        this.f14914D = 0;
        f14909b++;
    }

    public MapSurfaceView(Context context, C5220t.a aVar, boolean z11) {
        super(context, aVar, z11);
        this.f14915d = false;
        this.f14916e = false;
        this.f14917f = false;
        this.f14918g = true;
        this.f14919h = true;
        this.f14920i = true;
        this.f14921j = null;
        this.f14922k = null;
        this.f14923l = null;
        this.f14926o = false;
        this.f14927p = true;
        this.f14928q = new ArrayList();
        this.f14929r = new ArrayList();
        this.f14930s = 0;
        this.f14931t = 0;
        this.f14932u = new HashSet<>();
        this.f14933v = true;
        this.f14937z = true;
        this.f14912B = 0;
        this.f14913C = 0;
        this.f14914D = 0;
        f14909b++;
    }

    public MapSurfaceView(Context context, boolean z11) {
        super(context, z11);
        this.f14915d = false;
        this.f14916e = false;
        this.f14917f = false;
        this.f14918g = true;
        this.f14919h = true;
        this.f14920i = true;
        this.f14921j = null;
        this.f14922k = null;
        this.f14923l = null;
        this.f14926o = false;
        this.f14927p = true;
        this.f14928q = new ArrayList();
        this.f14929r = new ArrayList();
        this.f14930s = 0;
        this.f14931t = 0;
        this.f14932u = new HashSet<>();
        this.f14933v = true;
        this.f14937z = true;
        this.f14912B = 0;
        this.f14913C = 0;
        this.f14914D = 0;
        f14909b++;
    }
}
