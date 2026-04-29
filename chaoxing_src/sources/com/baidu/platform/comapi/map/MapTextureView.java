package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comapi.map.C4985b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.MapBound;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.heytap.mcssdk.constant.MessageConstant;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MapTextureView extends GLTextureView implements MapRenderModeChangeListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, MapViewInterface, InterfaceC5222v {

    /* renamed from: A */
    private InterfaceC5182d f14947A;

    /* renamed from: o */
    protected C4985b f14948o;

    /* renamed from: p */
    protected MapController f14949p;

    /* renamed from: q */
    protected C5217q f14950q;

    /* renamed from: r */
    protected C5209i f14951r;

    /* renamed from: s */
    protected C5211k f14952s;

    /* renamed from: t */
    int f14953t;

    /* renamed from: u */
    int f14954u;

    /* renamed from: v */
    private List<BmLayer> f14955v;

    /* renamed from: w */
    protected List<Overlay> f14956w;

    /* renamed from: x */
    protected InterfaceC5215o f14957x;

    /* renamed from: y */
    protected C5225y f14958y;

    /* renamed from: z */
    protected GestureDetector f14959z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.MapTextureView$b */
    public class C5180b implements GLSurfaceView.EGLContextFactory {

        /* renamed from: a */
        private int f14960a;

        private C5180b() {
            this.f14960a = 12440;
        }

        /* renamed from: a */
        public String m16362a(String str, int i11) {
            return str + " failed: " + m16360a(i11);
        }

        /* renamed from: b */
        public void m16363b(String str, int i11) {
            throw new RuntimeException(m16362a(str, i11));
        }

        /* renamed from: a */
        private String m16360a(int i11) {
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
                    return m16361b(i11);
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{this.f14960a, 2, 12344});
        }

        /* renamed from: b */
        private String m16361b(int i11) {
            return "0x" + Integer.toHexString(i11);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                m16363b("eglDestroyContex", egl10.eglGetError());
            }
            MapTextureView.this.onRecycle();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.MapTextureView$d */
    public interface InterfaceC5182d {
        /* renamed from: a */
        void m16364a(int i11);
    }

    public MapTextureView(Context context) {
        super(context);
        this.f14949p = null;
        this.f14950q = null;
        this.f14951r = null;
        this.f14952s = null;
        this.f14955v = new ArrayList();
        this.f14956w = new ArrayList();
        m16356a(context);
    }

    /* renamed from: a */
    private void m16356a(Context context) {
        setEGLContextClientVersion(3);
        this.f14958y = new C5225y();
        this.f14959z = new GestureDetector(context, this.f14958y);
        this.f14958y.m16514a(new C5181c());
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap surfaceView initView");
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayerBelow(Overlay overlay, BmLayer bmLayer) {
        return overlay != null ? m16357a(overlay.mLayerID, bmLayer) : m16357a(0L, bmLayer);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addOverlay(Overlay overlay) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || (mapController = this.f14949p) == null || (baseMap = mapController.getBaseMap()) == null) {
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
            this.f14956w.add(overlay);
            this.f14950q.m16504a(innerOverlay);
            return true;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            long jAddLayer = baseMap.AddLayer(itemizedOverlay.getUpdateType(), 0, MapController.ITEM_LAYER_TAG);
            overlay.mLayerID = jAddLayer;
            if (jAddLayer == 0) {
                return false;
            }
            this.f14956w.add(overlay);
            itemizedOverlay.m16317c();
            baseMap.SetLayersClickable(overlay.mLayerID, true);
            baseMap.ShowLayers(overlay.mLayerID, true);
            baseMap.UpdateLayers(overlay.mLayerID);
            return true;
        }
        return false;
    }

    public void doCaptureMapView(InterfaceC5188c interfaceC5188c, int i11, int i12, Bitmap.Config config) {
        this.f14952s.m16491a(interfaceC5188c, i11, i12, config);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean enable3D() {
        return false;
    }

    public synchronized Overlay getOverlay(int i11) {
        for (Overlay overlay : this.f14956w) {
            if (overlay.mType == i11) {
                return overlay;
            }
        }
        return null;
    }

    public Overlay getPopupOverlay() {
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound) {
        return getZoomToBound(mapBound, this.f14953t, this.f14954u);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound, int i11, int i12) {
        if (this.f14949p == null) {
            return 0.0f;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(StudyStatistics.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt(StudyStatistics.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f14949p.getZoomToBoundF(bundle);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isBaseIndoorMap() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isSatellite() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isStreetRoad() {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean isTraffic() {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public synchronized boolean removeBmLayer(BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f14949p;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                baseMap.removeBmLayer(bmLayer.getNativeInstance());
                synchronized (this) {
                    this.f14955v.remove(bmLayer);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean removeOverlay(Overlay overlay) {
        MapController mapController;
        AppBaseMap baseMap;
        if (overlay == null || (mapController = this.f14949p) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        baseMap.ClearLayer(overlay.mLayerID);
        baseMap.ShowLayers(overlay.mLayerID, false);
        baseMap.UpdateLayers(overlay.mLayerID);
        baseMap.RemoveLayer(overlay.mLayerID);
        if (overlay instanceof ItemizedOverlay) {
            this.f14956w.remove(overlay);
        } else if (overlay instanceof InnerOverlay) {
            this.f14956w.remove(overlay);
            this.f14950q.m16505a(overlay);
        }
        overlay.mLayerID = 0L;
        return true;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(float f11) {
        if (this.f14949p == null) {
            return;
        }
        getController().getFocusedBaseIndoorMapInfo();
        if (f11 < 4.0f) {
            f11 = 4.0f;
        } else if (f11 > 22) {
            f11 = 22.0f;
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
        if (overlay == null || overlay2 == null || (mapController = this.f14949p) == null || (baseMap = mapController.getBaseMap()) == null) {
            return false;
        }
        return baseMap.SwitchLayer(overlay.mLayerID, overlay2.mLayerID);
    }

    public void unListenMapRenderMessage() {
        this.f14947A = null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.MapTextureView$c */
    public class C5181c extends GestureDetector.SimpleOnGestureListener {
        private C5181c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            MapController mapController = MapTextureView.this.f14949p;
            if (mapController != null && mapController.getBaseMap() != null) {
                MapController mapController2 = MapTextureView.this.f14949p;
                if (mapController2.mIsMapLoadFinish) {
                    String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), MapTextureView.this.f14949p.nearlyRadius);
                    GeoPoint geoPointFromPixels = null;
                    if (strGetNearlyObjID != null && !strGetNearlyObjID.equals("")) {
                        MapTextureView mapTextureView = MapTextureView.this;
                        if (mapTextureView.f14949p.mListeners != null) {
                            if (mapTextureView.getProjection() != null) {
                                geoPointFromPixels = MapTextureView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                            }
                            for (InterfaceC5223w interfaceC5223w : MapTextureView.this.f14949p.mListeners) {
                                if (interfaceC5223w != null) {
                                    if (interfaceC5223w.mo14318a(strGetNearlyObjID)) {
                                        MapTextureView.this.f14949p.mHasMapObjDraging = true;
                                    } else if (geoPointFromPixels != null) {
                                        interfaceC5223w.mo14331e(geoPointFromPixels);
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    MapTextureView mapTextureView2 = MapTextureView.this;
                    if (mapTextureView2.f14949p.mListeners != null) {
                        if (mapTextureView2.getProjection() != null) {
                            geoPointFromPixels = MapTextureView.this.getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                        }
                        if (geoPointFromPixels != null) {
                            for (InterfaceC5223w interfaceC5223w2 : MapTextureView.this.f14949p.mListeners) {
                                if (interfaceC5223w2 != null) {
                                    interfaceC5223w2.mo14331e(geoPointFromPixels);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public boolean addBmLayer(BmLayer bmLayer) {
        return m16357a(0L, bmLayer);
    }

    public void animateTo(MapStatus mapStatus, int i11) {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            mapController.setMapStatusWithAnimation(mapStatus, i11);
        }
    }

    public void attachBaseMapController(MapController mapController) {
        C5211k c5211k = new C5211k(this, this);
        this.f14952s = c5211k;
        this.f14949p = mapController;
        c5211k.m16493a(mapController.getBaseMap());
        setEGLContextFactory(new C5180b());
        setRenderer(this.f14952s);
        setRenderMode(0);
        this.f14952s.m16494a(true);
        setPreserveEGLContextOnPause(true);
        C5217q c5217q = new C5217q(this.f14949p.getBaseMap());
        this.f14950q = c5217q;
        this.f14949p.setOverlayMapCallBack(c5217q);
        this.f14949p.setMapViewInterface(this);
        m16359e();
        this.f14949p.setMapRenderModeChangeListener(this);
        this.f14951r = new C5209i(this.f14949p);
        this.f14958y.m16515a(this.f14949p);
    }

    /* renamed from: d */
    public void m16358d() {
        MapController mapController = this.f14949p;
        if (mapController == null || mapController.getBaseMap() == null || this.f14950q == null) {
            return;
        }
        this.f14956w.clear();
        this.f14950q.m16503a();
    }

    public void destroyForMultiViews() {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            mapController.unInitForMultiTextureView();
            this.f14949p = null;
        }
        C5217q c5217q = this.f14950q;
        if (c5217q != null) {
            c5217q.m16503a();
            this.f14950q = null;
        }
        this.f14951r = null;
    }

    public void doCaptureMapView(InterfaceC5188c interfaceC5188c, Rect rect, Bitmap.Config config) {
        if (rect != null) {
            int i11 = rect.left;
            int i12 = this.f14954u;
            int i13 = rect.bottom;
            int i14 = i12 < i13 ? 0 : i12 - i13;
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (i11 < 0 || i14 < 0 || iWidth <= 0 || iHeight <= 0) {
                return;
            }
            if (iWidth > this.f14953t) {
                iWidth = Math.abs(rect.width()) - (rect.right - this.f14953t);
            }
            int i15 = iWidth;
            if (iHeight > this.f14954u) {
                iHeight = Math.abs(rect.height()) - (rect.bottom - this.f14954u);
            }
            int i16 = iHeight;
            if (i11 > SysOSUtil.getScreenSizeX() || i14 > SysOSUtil.getScreenSizeY()) {
                return;
            }
            this.f14952s.m16490a(interfaceC5188c, i11, i14, i15, i16, config);
        }
    }

    /* renamed from: e */
    public void m16359e() {
        MapController mapController = this.f14949p;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        m16358d();
    }

    public C4985b getBaseMap() {
        return this.f14948o;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<BmLayer> getBmlayers() {
        return this.f14955v;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapController getController() {
        return this.f14949p;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getCurrentMapStatus() {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            return mapController.getCurrentMapStatus();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getCurrentZoomLevel() {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            return mapController.getCurrentZoomLevel();
        }
        return 0.0f;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.GeoBound getGeoRound() {
        MapController mapController = this.f14949p;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().geoRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public GeoPoint getMapCenter() {
        MapController mapController = this.f14949p;
        if (mapController == null) {
            return null;
        }
        MapStatus mapStatus = mapController.getMapStatus();
        return new GeoPoint(mapStatus.centerPtY, mapStatus.centerPtX);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getMapRotation() {
        MapController mapController = this.f14949p;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().rotation;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus getMapStatus() {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            return mapController.getMapStatus();
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public List<Overlay> getOverlays() {
        return this.f14956w;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public int getOverlooking() {
        MapController mapController = this.f14949p;
        if (mapController == null) {
            return 0;
        }
        return mapController.getMapStatus().overlooking;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public Projection getProjection() {
        return this.f14951r;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public MapStatus.WinRound getWinRound() {
        MapController mapController = this.f14949p;
        if (mapController == null) {
            return null;
        }
        return mapController.getMapStatus().winRound;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomLevel() {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            return mapController.getZoomLevel();
        }
        return 0.0f;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBound(MapBound mapBound, int i11, int i12) {
        if (this.f14949p == null) {
            return 0.0f;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(StudyStatistics.LEFT, mapBound.leftBottomPt.getIntX());
        bundle.putInt("bottom", mapBound.leftBottomPt.getIntY());
        bundle.putInt(StudyStatistics.RIGHT, mapBound.rightTopPt.getIntX());
        bundle.putInt("top", mapBound.rightTopPt.getIntY());
        return this.f14949p.getZoomToBound(bundle, i11, i12);
    }

    public void listenMapRenderMessage(InterfaceC5182d interfaceC5182d) {
        this.f14947A = interfaceC5182d;
    }

    public void onDestroy() {
        C4985b c4985b = this.f14948o;
        if (c4985b != null) {
            List<InterfaceC5223w> list = c4985b.f14038v;
            if (list != null) {
                for (InterfaceC5223w interfaceC5223w : list) {
                    if (interfaceC5223w != null) {
                        interfaceC5223w.mo14307a();
                    }
                }
            }
            this.f14948o.m15002h();
            this.f14948o = null;
        }
        this.f14949p.unInit();
        this.f14949p = null;
        this.f14950q.m16503a();
        this.f14950q = null;
        this.f14951r = null;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        GeoPoint geoPointFromPixels;
        MapController mapController = this.f14949p;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        MapController mapController2 = this.f14949p;
        if (mapController2.mIsMapLoadFinish) {
            String strGetNearlyObjID = mapController2.getBaseMap().GetNearlyObjID(-1L, (int) motionEvent.getX(), (int) motionEvent.getY(), this.f14949p.nearlyRadius);
            if (strGetNearlyObjID == null || strGetNearlyObjID.equals("")) {
                if (this.f14949p.mListeners != null) {
                    geoPointFromPixels = getProjection() != null ? getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                    if (geoPointFromPixels == null) {
                        return;
                    }
                    for (InterfaceC5223w interfaceC5223w : this.f14949p.mListeners) {
                        if (interfaceC5223w != null) {
                            interfaceC5223w.mo14331e(geoPointFromPixels);
                        }
                    }
                    return;
                }
                return;
            }
            if (this.f14949p.mListeners != null) {
                geoPointFromPixels = getProjection() != null ? getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : null;
                for (InterfaceC5223w interfaceC5223w2 : this.f14949p.mListeners) {
                    if (interfaceC5223w2 != null) {
                        if (interfaceC5223w2.mo14318a(strGetNearlyObjID)) {
                            this.f14949p.mHasMapObjDraging = true;
                        } else if (geoPointFromPixels != null) {
                            interfaceC5223w2.mo14331e(geoPointFromPixels);
                        }
                    }
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onMapRenderModeChange(int i11) {
        InterfaceC5215o interfaceC5215o;
        InterfaceC5182d interfaceC5182d = this.f14947A;
        if (interfaceC5182d != null) {
            interfaceC5182d.m16364a(i11);
        }
        if (i11 == 1) {
            requestRender();
            return;
        }
        if (i11 == 0) {
            if (getRenderMode() != 0) {
                setRenderMode(0);
            }
        } else {
            if (i11 != 2 || (interfaceC5215o = this.f14957x) == null) {
                return;
            }
            interfaceC5215o.m16501a();
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onPause() {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            mapController.getBaseMap().OnPause();
        }
        super.onPause();
    }

    public void onRecycle() {
        MapController mapController = this.f14949p;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f14949p.getBaseMap().ResetImageRes();
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView
    public void onResume() {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            mapController.getBaseMap().OnResume();
        }
        super.onResume();
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void refresh(Overlay overlay) {
        if (overlay == null || this.f14949p == null) {
            return;
        }
        if (overlay instanceof ItemizedOverlay) {
            ItemizedOverlay itemizedOverlay = (ItemizedOverlay) overlay;
            if (itemizedOverlay.m16316b()) {
                if (itemizedOverlay.getAllItem().size() <= 0) {
                    this.f14949p.getBaseMap().ClearLayer(overlay.mLayerID);
                    this.f14949p.getBaseMap().ShowLayers(overlay.mLayerID, false);
                    this.f14949p.getBaseMap().UpdateLayers(overlay.mLayerID);
                } else {
                    this.f14949p.getBaseMap().ShowLayers(overlay.mLayerID, true);
                    this.f14949p.getBaseMap().UpdateLayers(overlay.mLayerID);
                }
                itemizedOverlay.m16315b(false);
            }
        }
        MapController mapController = this.f14949p;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        this.f14949p.getBaseMap().UpdateLayers(overlay.mLayerID);
    }

    public void setBaseMap(C4985b c4985b) {
        this.f14948o = c4985b;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapCenter(GeoPoint geoPoint) {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            this.f14949p.setMapStatus(mapStatus);
        }
    }

    public void setMapRenderStableListener(InterfaceC5215o interfaceC5215o) {
        this.f14957x = interfaceC5215o;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapStatus(MapStatus mapStatus) {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            mapController.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setOverlooking(int i11) {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.overlooking = i11;
            this.f14949p.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setRotation(int i11) {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.rotation = i11;
            this.f14949p.setMapStatus(mapStatus);
        }
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setTraffic(boolean z11) {
        AppBaseMap baseMap;
        MapController mapController = this.f14949p;
        if (mapController == null || (baseMap = mapController.getBaseMap()) == null) {
            return;
        }
        baseMap.ShowTrafficMap(z11);
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setWinRound(MapStatus.WinRound winRound) {
        MapController mapController = this.f14949p;
        if (mapController != null) {
            MapStatus mapStatus = mapController.getMapStatus();
            mapStatus.winRound = winRound;
            this.f14949p.setMapStatus(mapStatus);
        }
    }

    public boolean addBmLayerBelow(long j11, BmLayer bmLayer) {
        return m16357a(j11, bmLayer);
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
        for (Overlay overlay : this.f14956w) {
            if (overlay.getClass() == cls) {
                return overlay;
            }
        }
        return null;
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        super.onSurfaceTextureAvailable(surfaceTexture, i11, i12);
        this.f14953t = i11;
        this.f14954u = i12;
        MapController mapController = this.f14949p;
        if (mapController != null) {
            if (mapController.getMapViewSurfaceListener() != null) {
                this.f14949p.getMapViewSurfaceListener().onSurfaceChanged(i11, i12);
            }
            MapStatus mapStatus = getMapStatus();
            MapStatus.WinRound winRound = mapStatus.winRound;
            this.f14953t = Math.abs(winRound.right - winRound.left);
            MapStatus.WinRound winRound2 = mapStatus.winRound;
            this.f14954u = Math.abs(winRound2.bottom - winRound2.f152660top);
        }
        C4985b c4985b = this.f14948o;
        if (c4985b != null) {
            c4985b.m14977b(this.f14953t, this.f14954u);
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        super.onSurfaceTextureDestroyed(surfaceTexture);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        super.onSurfaceTextureSizeChanged(surfaceTexture, i11, i12);
        this.f14953t = i11;
        this.f14954u = i12;
        C5211k c5211k = this.f14952s;
        c5211k.f15183v = i11;
        c5211k.f15184w = i12;
        c5211k.f15185x = 0;
        if (this.f14949p != null) {
            MapStatus mapStatus = getMapStatus();
            MapStatus.WinRound winRound = mapStatus.winRound;
            winRound.left = 0;
            winRound.f152660top = 0;
            winRound.bottom = i12;
            winRound.right = i11;
            this.f14949p.setMapStatusWithAnimation(mapStatus, 4, 0);
            if (this.f14949p.getMapViewSurfaceListener() != null) {
                this.f14949p.getMapViewSurfaceListener().onSurfaceChanged(i11, i12);
            }
            MapStatus mapStatus2 = getMapStatus();
            MapStatus.WinRound winRound2 = mapStatus2.winRound;
            int iAbs = Math.abs(winRound2.right - winRound2.left);
            MapStatus.WinRound winRound3 = mapStatus2.winRound;
            int iAbs2 = Math.abs(winRound3.bottom - winRound3.f152660top);
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("MapTextureView winRoundWidth = " + iAbs + ";winRoundHeight = " + iAbs2 + ";mWidth = " + this.f14953t + ";mHeight = " + this.f14954u);
            }
            if (iAbs > 0 && iAbs2 > 0) {
                this.f14953t = iAbs;
                this.f14954u = iAbs2;
            }
            this.f14949p.setScreenSize(this.f14953t, this.f14954u);
        }
        C4985b c4985b = this.f14948o;
        if (c4985b != null) {
            c4985b.m14977b(this.f14953t, this.f14954u);
        }
    }

    @Override // com.baidu.platform.comapi.map.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        super.onSurfaceTextureUpdated(surfaceTexture);
    }

    @Override // android.view.View, com.baidu.platform.comapi.map.MapViewInterface
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MapStatus mapStatus = getMapStatus();
        if (mapStatus == null) {
            return false;
        }
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int x11 = (int) motionEvent.getX(i11);
            int y11 = (int) motionEvent.getY(i11);
            MapStatus.WinRound winRound = mapStatus.winRound;
            if (x11 < winRound.left || x11 > winRound.right || y11 < winRound.f152660top || y11 > winRound.bottom) {
                return false;
            }
        }
        try {
            GestureDetector gestureDetector = this.f14959z;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            MapController mapController = this.f14949p;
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

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setZoomLevel(int i11) {
        setZoomLevel(i11);
    }

    /* renamed from: a */
    private synchronized boolean m16357a(long j11, BmLayer bmLayer) {
        if (bmLayer != null) {
            MapController mapController = this.f14949p;
            if (mapController != null) {
                AppBaseMap baseMap = mapController.getBaseMap();
                if (baseMap == null) {
                    return false;
                }
                synchronized (this) {
                    if (this.f14955v.contains(bmLayer)) {
                        return false;
                    }
                    this.f14955v.add(bmLayer);
                    return baseMap.addBmLayerBelow(j11, bmLayer.getNativeInstance(), 1, 0);
                }
            }
        }
        return false;
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public float getZoomToBoundF(MapBound mapBound) {
        return getZoomToBoundF(mapBound, this.f14953t, this.f14954u);
    }

    public MapTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14949p = null;
        this.f14950q = null;
        this.f14951r = null;
        this.f14952s = null;
        this.f14955v = new ArrayList();
        this.f14956w = new ArrayList();
        m16356a(context);
    }

    @Override // com.baidu.platform.comapi.map.MapRenderModeChangeListener
    public void onRequestRender() {
    }

    public MapTextureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14949p = null;
        this.f14950q = null;
        this.f14951r = null;
        this.f14952s = null;
        this.f14955v = new ArrayList();
        this.f14956w = new ArrayList();
        m16356a(context);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void saveScreenToLocal(String str) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setBaseIndoorMap(boolean z11) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setGeoRound(MapStatus.GeoBound geoBound) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setMapTo2D(boolean z11) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setSatellite(boolean z11) {
    }

    @Override // com.baidu.platform.comapi.map.MapViewInterface
    public void setStreetRoad(boolean z11) {
    }
}
