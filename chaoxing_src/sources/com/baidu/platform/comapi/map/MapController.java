package com.baidu.platform.comapi.map;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.text.util.LocalePreferences;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.location.CoordinateUtil;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.p190c0.C5190a;
import com.baidu.platform.comapi.map.p190c0.C5191b;
import com.baidu.platform.comapi.map.p190c0.C5192c;
import com.baidu.platform.comapi.map.p190c0.C5193d;
import com.baidu.platform.comapi.map.p191d0.C5196b;
import com.baidu.platform.comapi.map.p191d0.C5197c;
import com.baidu.platform.comapi.util.AbstractHandlerC5241i;
import com.baidu.platform.comapi.util.C5231a;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.huawei.hms.framework.common.ExceptionCode;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MapController {
    public static final String ANDROID_SDK_LAYER_TAG = "android_sdk";
    public static final String CITY_AREA_TAG = "cityarea";
    public static final String COMPASS_LAYER_TAG = "compass";
    public static final String DEFAULT_LAYER_TAG = "default";
    public static final String DYNAMIC_MAP_LAYER_TAG = "dynamicmap";
    public static final String FOOTSURFACE_LAYER_TAG = "footsurface";
    public static final String HEATMAP_LAYER_TAG = "heatmap";
    public static final String ITEM_LAYER_TAG = "item";
    public static final String ITSROUTE_LAYER_TAG = "itsroute";
    public static final String LOCAL_LIMIT_MAP_LAYER_TAG = "dynamiclimit";
    public static final String LOCATION_LAYER_TAG = "location";
    public static final int MSG_LONGLINK_CONNECT = 1;
    public static final int MSG_LONGLINK_DISCONNECT = 2;
    public static final String POISON_LAYER_TAG = "poison";
    public static final String POPUP_LAYER_TAG = "popup";
    public static final String RTPOPUP_LAYER_TAG = "rtpopup";
    public static final String RT_POPUP_LAYER_TAG = "rtpopup";
    public static final String SHARELOCATION_BUBBLE = "smshare";
    public static final String STREETPOPUP_LAYER_TAG = "streetpopup";
    public static final String STREETROUTE_LAYER_TAG = "streetroute";

    /* renamed from: a */
    private static final String f14825a = "MapController";

    /* renamed from: b */
    private static boolean f14826b = true;

    /* renamed from: c */
    private static float f14827c = 0.0f;

    /* renamed from: d */
    private static float f14828d = 0.0f;

    /* renamed from: e */
    private static boolean f14829e = false;

    /* renamed from: f */
    private static long f14830f = 0;

    /* renamed from: g */
    private static List<AppBaseMap> f14831g = new ArrayList();
    public static boolean isCompass = false;
    public static boolean mLocIconOnScreen = true;
    public static boolean m_registered_SENSOR_ORIENTATION;

    /* renamed from: M */
    private long f14844M;

    /* renamed from: c0 */
    SoftReference<MapViewInterface> f14860c0;

    /* renamed from: d0 */
    NaviMapViewListener f14861d0;

    /* renamed from: e0 */
    private long f14862e0;

    /* renamed from: h */
    private C5197c f14865h;
    public boolean mHasBmDrawItemDraging;
    public boolean mHasMapObjDraging;
    public boolean mIsMapLoadFinish;
    public boolean mIsMapLoadStart;
    public InterfaceC5224x mOverlayListener;

    /* renamed from: o */
    private MapFirstFrameCallback f14874o;

    /* renamed from: q */
    private Point f14876q;

    /* renamed from: r */
    private LatLng f14877r;

    /* renamed from: w */
    private Handler f14882w;

    /* renamed from: i */
    private boolean f14867i = true;

    /* renamed from: j */
    private boolean f14869j = true;

    /* renamed from: k */
    int f14870k = 0;

    /* renamed from: l */
    private int f14871l = 1;

    /* renamed from: m */
    private int f14872m = 1;

    /* renamed from: n */
    private boolean f14873n = false;

    /* renamed from: p */
    private boolean f14875p = false;

    /* renamed from: s */
    private boolean f14878s = false;

    /* renamed from: t */
    private boolean f14879t = false;

    /* renamed from: u */
    private AppBaseMap f14880u = null;

    /* renamed from: v */
    private long f14881v = 0;
    public int nearlyRadius = 20;

    /* renamed from: z */
    private boolean f14885z = false;

    /* renamed from: A */
    private boolean f14832A = false;

    /* renamed from: B */
    private boolean f14833B = false;

    /* renamed from: C */
    private boolean f14834C = false;

    /* renamed from: D */
    private C5170a f14835D = new C5170a();

    /* renamed from: E */
    private boolean f14836E = true;

    /* renamed from: F */
    private boolean f14837F = false;

    /* renamed from: G */
    private boolean f14838G = true;

    /* renamed from: H */
    private boolean f14839H = true;

    /* renamed from: I */
    private boolean f14840I = false;

    /* renamed from: J */
    private float f14841J = -1.0f;

    /* renamed from: K */
    private float f14842K = -1.0f;

    /* renamed from: L */
    private float f14843L = 0.0f;

    /* renamed from: N */
    private boolean f14845N = false;

    /* renamed from: O */
    private boolean f14846O = false;

    /* renamed from: P */
    private boolean f14847P = false;

    /* renamed from: Q */
    private boolean f14848Q = true;

    /* renamed from: R */
    private boolean f14849R = true;

    /* renamed from: S */
    private boolean f14850S = true;

    /* renamed from: T */
    private boolean f14851T = true;
    public boolean mIsInertialAnimation = true;

    /* renamed from: U */
    private boolean f14852U = false;

    /* renamed from: V */
    MapViewListener f14853V = null;

    /* renamed from: W */
    CaptureMapListener f14854W = null;

    /* renamed from: X */
    InterfaceC5208h f14855X = null;

    /* renamed from: Y */
    InterfaceC5226z f14856Y = null;

    /* renamed from: Z */
    MapRenderModeChangeListener f14857Z = null;

    /* renamed from: a0 */
    EngineMsgListener f14858a0 = null;

    /* renamed from: b0 */
    MapViewSurfaceListener f14859b0 = null;
    public float mMaxZoomLevel = 22.0f;
    public float mMinZoomLevel = 4.0f;
    public boolean mIsMoving = false;
    public boolean mIsAnimating = false;

    /* renamed from: f0 */
    private boolean f14863f0 = false;

    /* renamed from: g0 */
    private boolean f14864g0 = false;

    /* renamed from: h0 */
    private C5196b f14866h0 = new C5196b(this);

    /* renamed from: i0 */
    private MapControlMode f14868i0 = MapControlMode.DEFAULT;
    public List<InterfaceC5223w> mListeners = new CopyOnWriteArrayList();

    /* renamed from: x */
    private int f14883x = SysOSUtil.getInstance().getScreenWidth();

    /* renamed from: y */
    private int f14884y = SysOSUtil.getInstance().getScreenHeight();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum HeatMapType {
        CITY(0),
        SCENERY(1),
        CEMETERY(2);


        /* renamed from: b */
        private final int f14887b;

        public int getId() {
            return this.f14887b;
        }

        HeatMapType(int i11) {
            this.f14887b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MapControlMode {
        DEFAULT(1),
        INDOOR(2),
        STREET(3),
        STREET_WAITING(4);


        /* renamed from: b */
        private final int f14889b;

        MapControlMode(int i11) {
            this.f14889b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface MapFirstFrameCallback {
        void onFirstFrameDrawing(MapController mapController);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MapLayerType {
        DEFAULT(1),
        SATELLITE(2),
        INDOOR(3),
        STREET(5);


        /* renamed from: b */
        private final int f14891b;

        MapLayerType(int i11) {
            this.f14891b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MapSceneMode {
        DEFAULT(0),
        POI(1),
        ROUTE(2),
        INTERNAL(3),
        INDOOR(7);


        /* renamed from: b */
        private final int f14893b;

        public int getMode() {
            return this.f14893b;
        }

        MapSceneMode(int i11) {
            this.f14893b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MapStyleMode {
        DEFAULT(1),
        SEARCH_POI(2),
        SEARCH_ROUTE(3),
        NAV_DAY(4),
        NAV_NIGHT(5),
        WALK_DAY(6),
        INTERNAL(7),
        INTERNAL_SPECIAL(8),
        FOOT_PRINT(9);


        /* renamed from: b */
        private final int f14895b;

        public int getMode() {
            return this.f14895b;
        }

        MapStyleMode(int i11) {
            this.f14895b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RecycleMemoryLevel {
        NORMAL(0),
        FULL(1);


        /* renamed from: b */
        private final int f14898b;

        public int getLevel() {
            return this.f14898b;
        }

        RecycleMemoryLevel(int i11) {
            this.f14898b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.MapController$a */
    public class C5170a {

        /* renamed from: a */
        public boolean f14899a = false;

        /* renamed from: b */
        float f14900b = 0.0f;

        /* renamed from: c */
        GeoPoint f14901c;

        /* renamed from: d */
        com.baidu.platform.comapi.basestruct.Point f14902d;

        /* renamed from: a */
        public void m16343a() {
            this.f14899a = false;
            this.f14900b = 0.0f;
            this.f14901c = null;
            this.f14902d = null;
        }

        public C5170a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.baidu.platform.comapi.map.MapController$b */
    public class HandlerC5171b extends AbstractHandlerC5241i {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.baidu.platform.comapi.map.MapController$b$a */
        public class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ MapStatus f14905a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(MapStatus mapStatus) {
                this.f14905a = mapStatus;
            }

            @Override // java.lang.Runnable
            public void run() {
                GeoPoint geoPointFromPixels;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (MapController.this.getMapView() != null && MapController.this.getMapView().getProjection() != null) {
                    geoPointFromPixels = MapController.this.f14860c0.get().getProjection().fromPixels(this.f14905a.winRound.left + (MapController.this.getScreenWidth() / 2), this.f14905a.winRound.f152660top + (MapController.this.getScreenHeight() / 2));
                } else {
                    geoPointFromPixels = null;
                }
                if (geoPointFromPixels != null) {
                    MapController.CleanAfterDBClick(MapController.this.f14881v, (float) geoPointFromPixels.getLongitudeE6(), (float) geoPointFromPixels.getLatitudeE6());
                }
                MapController.this.f14846O = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.baidu.platform.comapi.map.MapController$b$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C5002s mapStatusInner = MapController.this.getMapStatusInner();
                if (MapController.this.mListeners != null) {
                    for (int i11 = 0; i11 < MapController.this.mListeners.size(); i11++) {
                        InterfaceC5223w interfaceC5223w = MapController.this.mListeners.get(i11);
                        if (interfaceC5223w != null) {
                            interfaceC5223w.mo14328d();
                            MapController.this.f14845N = true;
                            interfaceC5223w.mo14320b(mapStatusInner);
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public HandlerC5171b() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.AbstractHandlerC5241i
        /* renamed from: a */
        public void mo14528a(Message message) {
            boolean z11;
            NaviMapViewListener naviMapViewListener;
            NaviMapViewListener naviMapViewListener2;
            InterfaceC5224x interfaceC5224x;
            InterfaceC5208h interfaceC5208h;
            CaptureMapListener captureMapListener;
            if (message.what == 4000 && (captureMapListener = MapController.this.f14854W) != null) {
                captureMapListener.onGetCaptureMap(message.arg2 == 1);
            }
            if (message.what == 519 && (interfaceC5208h = MapController.this.f14855X) != null) {
                interfaceC5208h.m16485a();
            }
            if (message.what == 65304 && (interfaceC5224x = MapController.this.mOverlayListener) != null) {
                interfaceC5224x.mo14306a(message.arg2);
            }
            int i11 = message.what;
            if (i11 == 39) {
                if (((Long) message.obj).longValue() != MapController.this.f14881v) {
                    return;
                }
                int i12 = message.arg1;
                if (i12 == 2) {
                    if (MapController.this.mListeners == null) {
                        return;
                    }
                    for (int i13 = 0; i13 < MapController.this.mListeners.size(); i13++) {
                        InterfaceC5223w interfaceC5223w = MapController.this.mListeners.get(i13);
                        if (interfaceC5223w != null) {
                            interfaceC5223w.mo14319b();
                        }
                    }
                    MapController mapController = MapController.this;
                    mapController.mIsMoving = false;
                    mapController.mIsAnimating = false;
                } else if (i12 == 100) {
                    if (MapController.this.f14846O) {
                        SoftReference<MapViewInterface> softReference = MapController.this.f14860c0;
                        if (softReference == null || softReference.get() == null) {
                            return;
                        } else {
                            MapTaskManager.getDefaultThreadPool().execute(new a(MapController.this.getMapStatus()));
                        }
                    }
                    if (MapController.this.f14847P) {
                        MapController.this.f14847P = false;
                    }
                    MapController.this.f14832A = false;
                    MapController mapController2 = MapController.this;
                    mapController2.mIsMoving = false;
                    mapController2.mIsAnimating = false;
                    if (mapController2.getMapViewListener() != null) {
                        MapController.this.getMapViewListener().onMapAnimationFinish();
                    }
                    if (MapController.this.isNaviMode() && (naviMapViewListener = MapController.this.f14861d0) != null) {
                        naviMapViewListener.onMapAnimationFinish();
                    }
                    MapController mapController3 = MapController.this;
                    if (mapController3.mListeners != null && mapController3.f14845N) {
                        C5002s mapStatusInner = MapController.this.getMapStatusInner();
                        for (int i14 = 0; i14 < MapController.this.mListeners.size(); i14++) {
                            InterfaceC5223w interfaceC5223w2 = MapController.this.mListeners.get(i14);
                            if (interfaceC5223w2 != null) {
                                interfaceC5223w2.mo14320b(mapStatusInner);
                            }
                        }
                    }
                } else if (i12 == 200) {
                    MapController.this.mIsMoving = false;
                } else if (i12 != 300) {
                    MapRenderModeChangeListener mapRenderModeChangeListener = MapController.this.f14857Z;
                    if (mapRenderModeChangeListener != null) {
                        mapRenderModeChangeListener.onMapRenderModeChange(i12);
                    }
                    if (MapController.this.isNaviMode() && (naviMapViewListener2 = MapController.this.f14861d0) != null) {
                        naviMapViewListener2.onMapRenderModeChange(message.arg1);
                    }
                } else if (MapController.this.f14874o != null) {
                    MapController.this.f14874o.onFirstFrameDrawing(MapController.this);
                }
                MapController mapController4 = MapController.this;
                if (!mapController4.mIsMapLoadFinish && mapController4.f14884y > 0 && MapController.this.f14883x > 0 && MapController.this.getMapView() != null && MapController.this.getMapView().getProjection() != null && MapController.this.getMapView().getProjection().fromPixels(0, 0) != null) {
                    MapController.this.mIsMapLoadFinish = true;
                    MapTaskManager.postToMainThread(new b(), 0L);
                }
                if (MapController.this.mListeners != null) {
                    for (int i15 = 0; i15 < MapController.this.mListeners.size(); i15++) {
                        InterfaceC5223w interfaceC5223w3 = MapController.this.mListeners.get(i15);
                        if (interfaceC5223w3 != null) {
                            interfaceC5223w3.mo14324c();
                        }
                    }
                }
            } else if (i11 == 41) {
                if (((Long) message.obj).longValue() != MapController.this.f14881v) {
                    return;
                }
                MapController mapController5 = MapController.this;
                if (mapController5.mListeners == null) {
                    return;
                }
                if (mapController5.mIsMoving || mapController5.mIsAnimating) {
                    C5002s mapStatusInner2 = mapController5.getMapStatusInner();
                    for (int i16 = 0; i16 < MapController.this.mListeners.size(); i16++) {
                        InterfaceC5223w interfaceC5223w4 = MapController.this.mListeners.get(i16);
                        if (interfaceC5223w4 != null) {
                            interfaceC5223w4.mo14325c(mapStatusInner2);
                        }
                    }
                }
            } else if (i11 == 2082) {
                int i17 = message.arg1;
                if (i17 == 1003) {
                    i17 = 0;
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (OpenLogUtil.isMapLogEnable()) {
                    C4979b.m14854a().m14857a("onMapRenderValidFrame isValid = " + z11 + "; errorCode = " + i17);
                }
                if (MapController.this.mListeners != null) {
                    for (int i18 = 0; i18 < MapController.this.mListeners.size(); i18++) {
                        InterfaceC5223w interfaceC5223w5 = MapController.this.mListeners.get(i18);
                        if (interfaceC5223w5 != null) {
                            interfaceC5223w5.mo14313a(z11, i17);
                        }
                    }
                }
            }
            if (message.what == 512) {
                int i19 = message.arg1;
                if (MapController.this.getMapViewListener() != null) {
                    MapController.this.getMapViewListener().onClickedPopup(i19);
                }
            }
            if (message.what == 50) {
                if (OpenLogUtil.isMapLogEnable()) {
                    C4979b.m14854a().m14857a("EngineMeassage IndoorMap msg.what = " + message.what + "; msg.arg1 = " + message.arg1);
                }
                MapController mapController6 = MapController.this;
                EngineMsgListener engineMsgListener = mapController6.f14858a0;
                if (engineMsgListener != null) {
                    int i21 = message.arg1;
                    if (i21 == 1) {
                        MapController.this.f14858a0.onEnterIndoorMapMode(mapController6.getFocusedBaseIndoorMapInfo());
                    } else if (i21 == 0) {
                        engineMsgListener.onExitIndoorMapMode();
                    }
                }
                MapController mapController7 = MapController.this;
                if (mapController7.mListeners == null) {
                    return;
                }
                IndoorMapInfo focusedBaseIndoorMapInfo = mapController7.getFocusedBaseIndoorMapInfo();
                for (int i22 = 0; i22 < MapController.this.mListeners.size(); i22++) {
                    InterfaceC5223w interfaceC5223w6 = MapController.this.mListeners.get(i22);
                    if (interfaceC5223w6 != null) {
                        int i23 = message.arg1;
                        if (i23 == 0) {
                            interfaceC5223w6.mo14312a(false);
                            MapController.this.mMaxZoomLevel = 22.0f;
                        } else if (i23 == 1) {
                            if (MapController.this.getMapStatus().level < 18.0f || focusedBaseIndoorMapInfo == null) {
                                interfaceC5223w6.mo14312a(false);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            } else {
                                interfaceC5223w6.mo14312a(true);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            }
                        }
                    }
                }
            }
            if (message.what == 51) {
                MapController.this.setNetStatus(message.arg1);
            }
            if (message.what == 65301) {
                MapController mapController8 = MapController.this;
                if (mapController8.f14858a0 != null) {
                    int i24 = message.arg1;
                    if (i24 == 1) {
                        mapController8.getMapBarData();
                    } else if (i24 == 0) {
                        C5231a.m16544a().m16547a(new C5184a());
                    }
                }
            }
        }
    }

    public static native int CleanAfterDBClick(long j11, float f11, float f12);

    public static native int MapProc(long j11, int i11, int i12, int i13, int i14, int i15, double d11, double d12, double d13, double d14);

    public int MapMsgProc(int i11, int i12, int i13) {
        return MapMsgProc(i11, i12, i13, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d);
    }

    public MapStatus getCurrentMapStatus() {
        return m16319a(false);
    }

    public MapStatus getMapStatus() {
        return m16319a(true);
    }

    public void handleDoubleDownClick(MotionEvent motionEvent) {
        this.f14837F = true;
        this.f14841J = motionEvent.getX();
        this.f14842K = motionEvent.getY();
        this.f14844M = System.currentTimeMillis();
        C5231a.m16544a().m16547a(new C5193d());
    }

    public boolean handlePopupClick(int i11, int i12) {
        return false;
    }

    public boolean handleZoomTo(int i11) {
        if (i11 == 0) {
            MapMsgProc(4097, -1, 0);
        } else if (i11 == 1) {
            MapMsgProc(4096, -1, 0);
        }
        return false;
    }

    public boolean isPressedOnPopup(int i11, int i12) {
        return false;
    }

    public void saveScreenToLocal(String str, int i11, int i12, int i13, int i14) {
        if (!m16321a() || TextUtils.isEmpty(str)) {
            return;
        }
        String string = null;
        if (i13 != 0 && i14 != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", i11);
                jSONObject.put("y", i12);
                jSONObject.put("width", i13);
                jSONObject.put("height", i14);
                string = jSONObject.toString();
            } catch (Exception unused) {
            }
        }
        this.f14880u.SaveScreenToLocal(str, string);
    }

    public void setMapStatus(MapStatus mapStatus, boolean z11) {
        if (!m16321a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("level", mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(StudyStatistics.LEFT, mapStatus.winRound.left);
        bundle.putInt(StudyStatistics.RIGHT, mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.f152660top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.f152659top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt(ExecutorServiceC5463a.f15950g, 0);
        bundle.putInt("animatime", 0);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z11 ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        this.f14880u.SetMapStatus(bundle);
    }

    public void setMapStatusWithAnimation(MapStatus mapStatus, int i11, boolean z11) {
        if (!m16321a() || this.f14880u == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("level", mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(StudyStatistics.LEFT, mapStatus.winRound.left);
        bundle.putInt(StudyStatistics.RIGHT, mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.f152660top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.f152659top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt(ExecutorServiceC5463a.f15950g, 1);
        bundle.putInt("animatime", i11);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z11 ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        this.f14880u.SetMapStatus(bundle);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RecommendPoiScene {
        BASE(0),
        INTERNATIONAL(1);

        public int value;

        RecommendPoiScene(int i11) {
            this.value = i11;
        }
    }

    public int MapMsgProc(int i11, int i12, int i13, int i14, int i15, double d11, double d12, double d13, double d14) {
        if (m16321a()) {
            return MapProc(this.f14881v, i11, i12, i13, i14, i15, d11, d12, d13, d14);
        }
        return -1;
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.f14880u.addOneOverlayItem(bundle);
    }

    public boolean cleanCache(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.f14880u;
        return appBaseMap != null && appBaseMap.cleanCache(mapLayerType.f14891b, false);
    }

    public boolean createByDuplicateAppBaseMap(long j11) {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f14880u = appBaseMap;
        if (!appBaseMap.CreateByDuplicate(j11)) {
            this.f14880u = null;
            this.f14881v = 0L;
            return false;
        }
        this.f14864g0 = true;
        this.f14881v = this.f14880u.GetId();
        List<AppBaseMap> list = f14831g;
        if (list != null) {
            list.add(this.f14880u);
        }
        return true;
    }

    public void forceSetMapScene(int i11) {
        this.f14871l = i11;
        if (m16321a()) {
            this.f14880u.setMapScene(this.f14871l);
        }
    }

    public boolean forceSetMapThemeScene(int i11, int i12, Bundle bundle) {
        this.f14872m = i11;
        this.f14871l = i12;
        if (m16321a()) {
            return this.f14880u.setMapThemeScene(i11, i12, bundle);
        }
        return false;
    }

    public AppBaseMap getBaseMap() {
        return this.f14880u;
    }

    public int getCacheSize(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.f14880u;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.GetCacheSize(mapLayerType.f14891b);
    }

    public CaptureMapListener getCaptureMapListener() {
        return this.f14854W;
    }

    public String getCityInfoByID(int i11) {
        AppBaseMap appBaseMap = this.f14880u;
        if (appBaseMap != null) {
            return appBaseMap.GetCityInfoByID(i11);
        }
        return null;
    }

    public float getCurrentZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.f14880u;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus(false)) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble("level");
    }

    public C5197c getGestureMonitor() {
        if (this.f14865h == null) {
            this.f14865h = new C5197c(this);
        }
        return this.f14865h;
    }

    public Bundle getGestureOptInfoForLog() {
        Bundle bundle = null;
        if (!this.f14835D.f14899a) {
            return null;
        }
        MapStatus mapStatus = getMapStatus();
        int intX = this.f14835D.f14902d.getIntX();
        int intY = this.f14835D.f14902d.getIntY();
        boolean z11 = false;
        boolean z12 = Math.sqrt((double) ((intX * intX) + (intY * intY))) > 100.0d;
        if (this.f14835D.f14900b > 0.0f && Math.abs(mapStatus.level - r3) >= 0.5d) {
            z11 = true;
        }
        if (z12 || z11) {
            bundle = new Bundle();
            bundle.putDouble("pre_x", this.f14835D.f14901c.getLongitude());
            bundle.putDouble("pre_y", this.f14835D.f14901c.getLatitude());
            bundle.putFloat("pre_level", this.f14835D.f14900b);
        }
        this.f14835D.m16343a();
        return bundle;
    }

    public InterfaceC5208h getHideIndoorPopupListener() {
        return this.f14855X;
    }

    public EngineMsgListener getIndoorMapListener() {
        return this.f14858a0;
    }

    public LatLng getLatLngGesturesCenter() {
        return this.f14877r;
    }

    public List<InterfaceC5223w> getListeners() {
        return this.mListeners;
    }

    public boolean getMapClickEnable() {
        return this.f14885z;
    }

    public MapControlMode getMapControlMode() {
        return this.f14868i0;
    }

    public long getMapId() {
        return this.f14881v;
    }

    public MapRenderModeChangeListener getMapRenderModeChangeListener() {
        return this.f14857Z;
    }

    public MapViewInterface getMapView() {
        SoftReference<MapViewInterface> softReference = this.f14860c0;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        return this.f14853V;
    }

    public MapViewSurfaceListener getMapViewSurfaceListener() {
        return this.f14859b0;
    }

    public NaviMapViewListener getNaviMapViewListener() {
        return this.f14861d0;
    }

    public Point getPointGesturesCenter() {
        return this.f14876q;
    }

    public int getSceneLayerScene() {
        return this.f14871l;
    }

    public int getSceneLayerTheme() {
        return this.f14872m;
    }

    public InterfaceC5226z getStreetArrowClickListener() {
        return this.f14856Y;
    }

    public int getVMPMapCityCode() {
        if (this.f14880u == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.f14880u.GetVMPMapCityInfo(bundle);
        return bundle.getInt("code");
    }

    public int getVMPMapCityItsInfo() {
        if (this.f14880u == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "its");
        this.f14880u.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public int getVMPMapCityLevel() {
        if (this.f14880u == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.f14880u.GetVMPMapCityInfo(bundle);
        return bundle.getInt("level");
    }

    public int getVMPMapCitySatInfo() {
        if (this.f14880u == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", LocalePreferences.FirstDayOfWeek.SATURDAY);
        this.f14880u.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public float getZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.f14880u;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus()) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble("level");
    }

    public void handleDoubleClickZoom(MotionEvent motionEvent) {
        if (this.f14838G && System.currentTimeMillis() - this.f14844M >= 100) {
            mapStatusChangeStart();
            this.mIsAnimating = true;
            float y11 = motionEvent.getY();
            float f11 = this.f14842K - y11;
            MapMsgProc(8193, 3, (int) ((f11 / (getScreenHeight() / 9.0f)) * 10000.0f));
            this.f14843L = f11;
            this.f14842K = y11;
            C5231a.m16544a().m16547a(new C5193d());
            if (!isNaviMode() || getNaviMapViewListener() == null) {
                return;
            }
            getNaviMapViewListener().onAction(521, null);
        }
    }

    @SuppressLint({"FloatMath"})
    public boolean handleFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        if (!f14826b || !this.f14851T || !this.f14869j) {
            return false;
        }
        float fSqrt = (float) ((((float) Math.sqrt((f11 * f11) + (f12 * f12))) / (SysOSUtil.getInstance().getDensityDPI() / 310.0f)) * 1.3d);
        if (getMapControlMode() != MapControlMode.STREET && fSqrt < 300.0f) {
            this.f14832A = false;
            return false;
        }
        this.f14832A = true;
        if (this.mListeners != null) {
            C5002s mapStatusInner = getMapStatusInner();
            for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                InterfaceC5223w interfaceC5223w = this.mListeners.get(i11);
                if (interfaceC5223w != null && interfaceC5223w.mo14316a(motionEvent2, f11, f12, mapStatusInner)) {
                    this.f14863f0 = false;
                    return false;
                }
            }
        }
        getGestureMonitor().m16388a();
        mapStatusChangeStart();
        MapMsgProc(34, (int) fSqrt, (((int) motionEvent2.getY()) << 16) | ((int) motionEvent2.getX()));
        if (getMapViewListener() != null) {
            C5231a.m16544a().m16547a(new C5192c());
        }
        this.f14863f0 = false;
        if (this.mListeners != null) {
            for (int i12 = 0; i12 < this.mListeners.size(); i12++) {
                InterfaceC5223w interfaceC5223w2 = this.mListeners.get(i12);
                if (interfaceC5223w2 != null) {
                    interfaceC5223w2.mo14308a(motionEvent2);
                }
            }
        }
        return true;
    }

    public int handleMapModeGet() {
        return MapMsgProc(4113, 0, 0);
    }

    public void handleRightClick() {
        MapMsgProc(20739, 0, 0);
    }

    public void handleStreetscapeDoubleTouch(MotionEvent motionEvent) {
        float longitudeE6;
        float latitudeE6;
        SoftReference<MapViewInterface> softReference = this.f14860c0;
        if (softReference == null || softReference.get() == null || this.f14860c0.get().getProjection() == null) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        Projection projection = this.f14860c0.get().getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = projection.fromPixels(winRound.left + (this.f14883x / 2), winRound.f152660top + (this.f14884y / 2));
        if (geoPointFromPixels != null) {
            longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
            latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
        } else {
            longitudeE6 = 0.0f;
            latitudeE6 = 0.0f;
        }
        MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.f14884y / 2) << 16) | (this.f14883x / 2), 0, 0, longitudeE6, latitudeE6, 0.0d, 0.0d);
    }

    public boolean handleTouchMove(MotionEvent motionEvent) {
        if (!f14826b || System.currentTimeMillis() - f14830f < 300) {
            return true;
        }
        int i11 = 0;
        if (this.mHasMapObjDraging) {
            if (getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i11 < this.mListeners.size()) {
                        InterfaceC5223w interfaceC5223w = this.mListeners.get(i11);
                        if (interfaceC5223w != null && geoPointFromPixels != null) {
                            interfaceC5223w.mo14333g(geoPointFromPixels);
                        }
                        i11++;
                    }
                }
            }
            return true;
        }
        if (this.mHasBmDrawItemDraging) {
            if (getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels2 = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i11 < this.mListeners.size()) {
                        InterfaceC5223w interfaceC5223w2 = this.mListeners.get(i11);
                        if (interfaceC5223w2 != null && geoPointFromPixels2 != null) {
                            interfaceC5223w2.mo14329d(geoPointFromPixels2);
                        }
                        i11++;
                    }
                }
            }
            return true;
        }
        float fAbs = Math.abs(motionEvent.getX() - f14827c);
        float fAbs2 = Math.abs(motionEvent.getY() - f14828d);
        double density = SysOSUtil.getInstance().getDensity();
        if (density > 1.5d) {
            density *= 1.5d;
        }
        float f11 = (float) density;
        if (f14829e && fAbs / f11 <= 3.0f && fAbs2 / f11 <= 3.0f) {
            return true;
        }
        f14829e = false;
        if (isCompass) {
            C5231a.m16544a().m16547a(new C5190a());
        }
        procGestureForLog(true, new com.baidu.platform.comapi.basestruct.Point(fAbs, fAbs2));
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        float x12 = f14827c - motionEvent.getX();
        float y12 = f14828d - motionEvent.getY();
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x12), (int) (motionEvent.getRawY() + y12));
        if (x11 < 0) {
            x11 = 0;
        }
        if (y11 < 0) {
            y11 = 0;
        }
        if (this.mListeners != null) {
            C5002s mapStatusInner = getMapStatusInner();
            for (int i12 = 0; i12 < this.mListeners.size(); i12++) {
                InterfaceC5223w interfaceC5223w3 = this.mListeners.get(i12);
                if (interfaceC5223w3 != null && interfaceC5223w3.mo14327c(point2, point, mapStatusInner)) {
                    this.f14832A = false;
                    this.f14875p = true;
                    this.f14863f0 = true;
                    return false;
                }
            }
        }
        if (this.f14867i) {
            getGestureMonitor().m16394d();
            this.f14867i = false;
        }
        mapStatusChangeStart();
        MapMsgProc(3, 0, (y11 << 16) | x11);
        C5231a.m16544a().m16547a(new C5191b(false, true));
        this.f14832A = false;
        this.f14875p = true;
        this.f14863f0 = true;
        return false;
    }

    public void initAppBaseMap() {
        if (f14831g.size() == 0) {
            initBaseMap();
        } else {
            createByDuplicateAppBaseMap(f14831g.get(0).GetId());
        }
    }

    public void initBaseMap() {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.f14880u = appBaseMap;
        appBaseMap.Create();
        this.f14881v = this.f14880u.GetId();
        List<AppBaseMap> list = f14831g;
        if (list != null) {
            list.add(this.f14880u);
        }
    }

    public void initMapResources(Bundle bundle) {
        if (this.f14833B || bundle == null || this.f14880u == null) {
            return;
        }
        boolean z11 = SysOSUtil.getInstance().getDensityDPI() >= 180;
        this.nearlyRadius = (SysOSUtil.getInstance().getDensityDPI() * 25) / 240;
        String string = bundle.getString("modulePath");
        String string2 = bundle.getString("appSdcardPath");
        String string3 = bundle.getString("appCachePath");
        String string4 = bundle.getString("appSecondCachePath");
        String string5 = bundle.getString("engineErrorPath");
        int i11 = bundle.getInt("mapTmpMax");
        int i12 = bundle.getInt("domTmpMax");
        int i13 = bundle.getInt("itsTmpMax");
        int i14 = bundle.getInt("ssgTmpMax");
        String str = z11 ? "/h/" : "/l/";
        String str2 = string + "/cfg";
        String str3 = string2 + "/vmp";
        String str4 = str2 + "/a/";
        String str5 = str3 + str;
        String str6 = str3 + str;
        String str7 = string3 + "/tmp/";
        String str8 = string4 + "/tmp/";
        Bundle bundle2 = new Bundle();
        bundle2.putString("cfgdataroot", str4);
        bundle2.putString("vmpdataroot", str5);
        bundle2.putString("tmpdataroot", str7);
        bundle2.putString("tmpdatapast", str8);
        bundle2.putString("importroot", str6);
        bundle2.putString("stylerespath", str2 + "/a/");
        if (string5 != null && string5.length() > 0) {
            bundle2.putString("engineerrorpath", string5);
        }
        if (this.f14883x <= 0 || this.f14884y <= 0) {
            this.f14883x = SysOSUtil.getInstance().getScreenWidth();
            this.f14884y = SysOSUtil.getInstance().getScreenWidth();
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("MapControl init screenWidth: " + this.f14883x + "; screenHeight: " + this.f14884y);
        }
        bundle2.putInt("cx", this.f14883x);
        bundle2.putInt("cy", this.f14884y);
        bundle2.putInt("ndpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putFloat("fdpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putInt("maptmpmax", i11);
        bundle2.putInt("domtmpmax", i12);
        bundle2.putInt("itstmpmax", i13);
        bundle2.putInt("ssgtmpmax", i14);
        bundle2.putInt("pathchange", 0);
        if (bundle.containsKey("maptheme")) {
            bundle2.putInt("maptheme", bundle.getInt("maptheme"));
        }
        if (bundle.containsKey("mapscene")) {
            bundle2.putInt("mapscene", bundle.getInt("mapscene"));
        }
        if (bundle.containsKey("fontsizelevel")) {
            bundle2.putInt("fontsizelevel", bundle.getInt("fontsizelevel"));
        }
        if (!JNIInitializer.isUserTest()) {
            JNIInitializer.isDebug();
        }
        if (this.f14880u.initWithOptions(bundle2, false)) {
            this.f14880u.SetMapStatus(bundle);
            this.f14833B = true;
            return;
        }
        Log.e(f14825a, "MapControl init fail!");
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("MapControl init fail");
        }
        HashMap map = new HashMap();
        map.put(ExifInterface.LONGITUDE_EAST, "0");
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "M", "0.2", map);
    }

    public boolean is3DGestureEnable() {
        return this.f14848Q;
    }

    public boolean isCanTouchMove() {
        return this.f14851T;
    }

    public boolean isDoubleClickMoveZoom() {
        return this.f14838G;
    }

    public boolean isDoubleClickZoom() {
        return this.f14836E;
    }

    public boolean isDuplicate() {
        return this.f14864g0;
    }

    public boolean isEnableDMoveZoom() {
        return this.f14837F;
    }

    public boolean isEnableZoom() {
        return this.f14850S;
    }

    public boolean isEnlargeCenterWithDoubleClickEnabled() {
        return this.f14840I;
    }

    public boolean isFlingEnabled() {
        return this.f14869j;
    }

    public boolean isMovedMap() {
        return this.f14875p;
    }

    public boolean isOverlookGestureEnable() {
        return this.f14849R;
    }

    public boolean isTwoTouchClickZoomEnabled() {
        return this.f14839H;
    }

    public void mapStatusChangeStart() {
        if (this.mIsMoving) {
            return;
        }
        this.mIsMoving = true;
        this.mIsAnimating = false;
        if (this.mListeners != null) {
            C5002s mapStatusInner = getMapStatusInner();
            for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                InterfaceC5223w interfaceC5223w = this.mListeners.get(i11);
                if (interfaceC5223w != null) {
                    interfaceC5223w.mo14309a(mapStatusInner);
                }
            }
        }
    }

    public void procGestureForLog(boolean z11, com.baidu.platform.comapi.basestruct.Point point) {
        if (!this.f14835D.f14899a) {
            MapStatus mapStatus = getMapStatus();
            C5170a c5170a = this.f14835D;
            c5170a.f14899a = true;
            c5170a.f14900b = mapStatus.level;
            c5170a.f14901c = new GeoPoint(mapStatus.centerPtX, mapStatus.centerPtY);
            this.f14835D.f14902d = new com.baidu.platform.comapi.basestruct.Point(0, 0);
        }
        if (z11) {
            int iAbs = Math.abs(point.getIntX());
            int iAbs2 = Math.abs(point.getIntY());
            com.baidu.platform.comapi.basestruct.Point point2 = this.f14835D.f14902d;
            point2.setIntX(point2.getIntX() + iAbs);
            com.baidu.platform.comapi.basestruct.Point point3 = this.f14835D.f14902d;
            point3.setIntY(point3.getIntY() + iAbs2);
        }
    }

    public void registMapViewListener(InterfaceC5223w interfaceC5223w) {
        List<InterfaceC5223w> list;
        if (interfaceC5223w == null || (list = this.mListeners) == null) {
            return;
        }
        list.add(interfaceC5223w);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.f14880u.removeOneOverlayItem(bundle);
    }

    public void scrollBy(int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return;
        }
        MapStatus.WinRound winRound = getMapStatus().winRound;
        m16340d(winRound.left + (this.f14883x / 2) + i11, winRound.f152660top + (this.f14884y / 2) + i12);
    }

    public void set3DGestureEnable(boolean z11) {
        this.f14848Q = z11;
    }

    public void setActingTwoClickZoom(boolean z11) {
        this.f14847P = z11;
    }

    public void setCanTouchMove(boolean z11) {
        this.f14851T = z11;
    }

    public void setCaptureMapListener(CaptureMapListener captureMapListener) {
        this.f14854W = captureMapListener;
    }

    public void setDoubleClickMoveZoomEnable(boolean z11) {
        this.f14838G = z11;
    }

    public void setDoubleClickZoom(boolean z11) {
        this.f14836E = z11;
    }

    public void setEnableZoom(boolean z11) {
        this.f14850S = z11;
    }

    public void setEngineMsgListener(EngineMsgListener engineMsgListener) {
        this.f14858a0 = engineMsgListener;
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z11) {
        this.f14840I = z11;
    }

    public void setFlingEnable(boolean z11) {
        this.f14869j = z11;
    }

    public void setHideIndoorPopupListener(InterfaceC5208h interfaceC5208h) {
        this.f14855X = interfaceC5208h;
    }

    public void setInertialAnimation(boolean z11) {
        this.mIsInertialAnimation = z11;
        this.f14846O = z11;
        this.f14847P = z11;
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f14877r = latLng;
    }

    public void setMapClickEnable(boolean z11) {
        this.f14885z = z11;
    }

    public void setMapFirstFrameCallback(MapFirstFrameCallback mapFirstFrameCallback) {
        this.f14874o = mapFirstFrameCallback;
    }

    public void setMapRenderModeChangeListener(MapRenderModeChangeListener mapRenderModeChangeListener) {
        this.f14857Z = mapRenderModeChangeListener;
    }

    public void setMapViewInterface(MapViewInterface mapViewInterface) {
        this.f14860c0 = new SoftReference<>(mapViewInterface);
    }

    public void setMapViewListener(MapViewListener mapViewListener) {
        this.f14853V = mapViewListener;
    }

    public void setMapViewSurfaceListener(MapViewSurfaceListener mapViewSurfaceListener) {
        this.f14859b0 = mapViewSurfaceListener;
    }

    public void setMaxAndMinZoomLevel(float f11, float f12) {
        this.mMaxZoomLevel = f11;
        this.mMinZoomLevel = f12;
    }

    public void setNaviMapViewListener(NaviMapViewListener naviMapViewListener) {
        this.f14861d0 = naviMapViewListener;
    }

    public void setNetStatus(int i11) {
        EngineMsgListener engineMsgListener = this.f14858a0;
        if (engineMsgListener == null) {
            return;
        }
        if (i11 == 1) {
            engineMsgListener.onLongLinkConnect();
        } else if (i11 == 2 && this.f14870k != i11) {
            engineMsgListener.onLongLinkDisConnect();
        }
        this.f14870k = i11;
    }

    public void setOverlayListener(InterfaceC5224x interfaceC5224x) {
        this.mOverlayListener = interfaceC5224x;
    }

    public void setOverlayMapCallBack(C5217q c5217q) {
        AppBaseMap appBaseMap;
        if (c5217q == null || (appBaseMap = this.f14880u) == null) {
            return;
        }
        appBaseMap.SetCallback(c5217q);
    }

    public void setOverlookGestureEnable(boolean z11) {
        this.f14849R = z11;
    }

    public void setPointGesturesCenter(Point point) {
        this.f14876q = point;
    }

    public void setSDKLayerBelowBmLayer(boolean z11) {
        this.f14852U = z11;
    }

    public void setScreenSize(int i11, int i12) {
        this.f14883x = i11;
        this.f14884y = i12;
    }

    public void setStreetArrowClickListener(InterfaceC5226z interfaceC5226z) {
        this.f14856Y = interfaceC5226z;
    }

    public void setTravelMode(boolean z11) {
        this.f14873n = z11;
    }

    public void setTwoTouchClickZoomEnabled(boolean z11) {
        this.f14839H = z11;
    }

    public void unInitForMultiTextureView() {
        AppBaseMap appBaseMap;
        if (!this.f14833B || (appBaseMap = this.f14880u) == null) {
            return;
        }
        appBaseMap.Release();
        this.f14880u = null;
        this.f14833B = false;
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.f14880u.updateOneOverlayItem(bundle);
    }

    public MapController() {
        this.f14882w = null;
        this.f14882w = new HandlerC5171b();
        m16326b();
    }

    public static int GetAdaptKeyCode(int i11) {
        switch (i11) {
            case 19:
                return 17;
            case 20:
                return 19;
            case 21:
                return 16;
            case 22:
                return 18;
            default:
                return 0;
        }
    }

    /* renamed from: a */
    private boolean m16321a() {
        return this.f14833B && this.f14880u != null;
    }

    /* renamed from: b */
    private boolean m16327b(int i11, int i12) {
        JSONObject jSONObject;
        int i13;
        String str;
        JSONArray jSONArray;
        ArrayList arrayList;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        ArrayList arrayList2;
        double intX;
        double intY;
        String str14 = MapBundleKey.MapObjKey.OBJ_GEO;
        String str15 = "index";
        String str16 = "in";
        String str17 = "rotation";
        String str18 = "ty";
        String str19 = "z";
        String str20 = "y";
        String str21 = "x";
        String str22 = "ud";
        boolean zM16321a = m16321a();
        String str23 = MapBundleKey.MapObjKey.OBJ_DIS;
        if (!zM16321a || getMapViewListener() == null) {
            return false;
        }
        int i14 = this.nearlyRadius;
        String str24 = MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID;
        String strGetNearlyObjID = this.f14880u.GetNearlyObjID(-1L, i11, i12, (int) (i14 * getZoomUnitsInMeter()));
        if (strGetNearlyObjID == null) {
            return false;
        }
        new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONObject(strGetNearlyObjID).getJSONArray("dataset");
            if (((JSONObject) jSONArray2.get(0)).getInt("ty") != 7000) {
                return false;
            }
            ArrayList arrayList3 = new ArrayList();
            int i15 = 0;
            while (i15 < jSONArray2.length()) {
                try {
                    jSONObject = (JSONObject) jSONArray2.get(i15);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    i13 = i15;
                    str = str18;
                } else {
                    i13 = i15;
                    int i16 = jSONObject.getInt(str18);
                    str = str18;
                    if (i16 != 26) {
                        MapObj mapObj = new MapObj();
                        jSONArray = jSONArray2;
                        if (jSONObject.has(str22)) {
                            arrayList = arrayList3;
                            mapObj.strUid = jSONObject.getString(str22);
                        } else {
                            arrayList = arrayList3;
                            mapObj.strUid = "";
                        }
                        mapObj.strText = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                        if (jSONObject.has(str16)) {
                            mapObj.nIndex = jSONObject.getInt(str16);
                        } else if (jSONObject.has(str15)) {
                            mapObj.nIndex = jSONObject.getInt(str15);
                        } else {
                            mapObj.nIndex = 0;
                        }
                        if (jSONObject.has(str14)) {
                            com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(str14));
                            com.baidu.platform.comapi.basestruct.Point point = mapObj.geoPt;
                            if (pointComplexPtToPoint == null) {
                                str4 = str14;
                                str5 = str15;
                                intX = 0.0d;
                            } else {
                                str4 = str14;
                                str5 = str15;
                                intX = pointComplexPtToPoint.getIntX();
                            }
                            if (pointComplexPtToPoint == null) {
                                str2 = str22;
                                str3 = "";
                                str6 = str16;
                                intY = 0.0d;
                            } else {
                                str6 = str16;
                                str2 = str22;
                                str3 = "";
                                intY = pointComplexPtToPoint.getIntY();
                            }
                            point.setTo(intX, intY);
                        } else {
                            str2 = str22;
                            str3 = "";
                            str4 = str14;
                            str5 = str15;
                            str6 = str16;
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                mapObj.geoPt.setTo((int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                            }
                        }
                        if (jSONObject.has("ts")) {
                            mapObj.sltime = jSONObject.getInt("ts");
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                            mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                            mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                        }
                        mapObj.nType = i16;
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                            mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                            mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                        }
                        str7 = str24;
                        if (jSONObject.has(str7)) {
                            mapObj.ssIndoorId = jSONObject.getString(str7);
                        }
                        String str25 = str2;
                        if (jSONObject.has(str25)) {
                            mapObj.ssPoiUid = jSONObject.getString(str25);
                        }
                        String str26 = str23;
                        if (jSONObject.has(str26)) {
                            mapObj.offset = jSONObject.getInt(str26);
                        }
                        str8 = str21;
                        if (jSONObject.has(str8)) {
                            mapObj.geoPt.setIntX(jSONObject.getInt(str8));
                            mapObj.streetArrowCenterX = jSONObject.getDouble(str8);
                        }
                        str9 = str20;
                        if (jSONObject.has(str9)) {
                            mapObj.geoPt.setIntY(jSONObject.getInt(str9));
                            mapObj.streetArrowCenterY = jSONObject.getDouble(str9);
                        }
                        str10 = str19;
                        if (jSONObject.has(str10)) {
                            mapObj.ssZ = jSONObject.getInt(str10);
                        }
                        str11 = str17;
                        if (jSONObject.has(str11)) {
                            str12 = str25;
                            str23 = str26;
                            mapObj.ssRotation = jSONObject.getDouble(str11);
                        } else {
                            str12 = str25;
                            str23 = str26;
                        }
                        if (jSONObject.has("pid")) {
                            mapObj.ssPanoId = jSONObject.getString("pid");
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                            mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                            mapObj.dynamicSrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                        } else {
                            mapObj.dynamicSrc = -1;
                        }
                        if (jSONObject.has("ad")) {
                            mapObj.f14908ad = jSONObject.getInt("ad");
                        } else {
                            mapObj.f14908ad = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                            mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                        } else {
                            mapObj.adstyle = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                            mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                            str13 = str3;
                        } else {
                            str13 = str3;
                            mapObj.qid = str13;
                        }
                        if (jSONObject.has("puid")) {
                            mapObj.puid = jSONObject.getString("puid");
                        } else {
                            mapObj.puid = str13;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                            mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                        } else {
                            mapObj.adLog = str13;
                        }
                        if (jSONObject.has("url")) {
                            mapObj.url = jSONObject.getString("url");
                        } else {
                            mapObj.url = str13;
                        }
                        if (jSONObject.has("level")) {
                            mapObj.level = jSONObject.getInt("level");
                        } else {
                            mapObj.level = -1;
                        }
                        arrayList2 = arrayList;
                        arrayList2.add(mapObj);
                        jSONArray2 = jSONArray;
                        str24 = str7;
                        str21 = str8;
                        str20 = str9;
                        str19 = str10;
                        str17 = str11;
                        str18 = str;
                        str16 = str6;
                        str14 = str4;
                        str15 = str5;
                        i15 = i13 + 1;
                        arrayList3 = arrayList2;
                        str22 = str12;
                    }
                }
                str12 = str22;
                jSONArray = jSONArray2;
                arrayList2 = arrayList3;
                str4 = str14;
                str5 = str15;
                str6 = str16;
                str11 = str17;
                str10 = str19;
                str9 = str20;
                str8 = str21;
                str7 = str24;
                jSONArray2 = jSONArray;
                str24 = str7;
                str21 = str8;
                str20 = str9;
                str19 = str10;
                str17 = str11;
                str18 = str;
                str16 = str6;
                str14 = str4;
                str15 = str5;
                i15 = i13 + 1;
                arrayList3 = arrayList2;
                str22 = str12;
            }
            getMapViewListener().onClickedParticleEventMapObj(arrayList3);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private void m16330c() {
        this.f14837F = false;
        this.f14843L = 0.0f;
        this.f14841J = -1.0f;
        this.f14842K = -1.0f;
    }

    public static int getScaleDis(int i11) {
        switch (i11) {
            case 1:
                return ExceptionCode.CRASH_EXCEPTION;
            case 2:
                return 5000000;
            case 3:
                return JCameraView.MEDIA_QUALITY_HIGH;
            case 4:
                return 1000000;
            case 5:
                return 500000;
            case 6:
                return 200000;
            case 7:
                return 100000;
            case 8:
                return C33144d.f127404d;
            case 9:
                return 25000;
            case 10:
                return 20000;
            case 11:
                return 10000;
            case 12:
                return 5000;
            case 13:
                return 2000;
            case 14:
                return 1000;
            case 15:
                return 500;
            case 16:
                return 200;
            case 17:
                return 100;
            case 18:
                return 50;
            case 19:
                return 20;
            case 20:
                return 10;
            case 21:
                return 5;
            case 22:
                return 2;
            default:
                return 0;
        }
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        if (!m16321a()) {
            return 0.0f;
        }
        return this.f14880u.GetFZoomToBoundF(bundle, bundle2);
    }

    public void SetStyleMode(int i11) {
        setMapScene(i11);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.AddStreetCustomMarker(bundle, bitmap);
    }

    public void animateTo(GeoPoint geoPoint, int i11) {
        if (!m16321a()) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        mapStatus.centerPtX = geoPoint.getLongitude();
        mapStatus.centerPtY = geoPoint.getLatitude();
        setMapStatusWithAnimation(mapStatus, i11);
    }

    public void clearUniversalLayer() {
        if (m16321a()) {
            this.f14880u.clearUniversalLayer();
        }
    }

    /* renamed from: d */
    public void m16340d(int i11, int i12) {
        if (m16321a()) {
            this.f14880u.MoveToScrPoint(i11, i12);
        }
    }

    public void enablePOIAnimation(boolean z11) {
        if (m16321a()) {
            this.f14880u.enablePOIAnimation(z11);
        }
    }

    public float getAdapterZoomUnitsEx() {
        if (!m16321a()) {
            return 0.0f;
        }
        return this.f14880u.GetAdapterZoomUnitsEx();
    }

    public IndoorMapInfo getFocusedBaseIndoorMapInfo() {
        String[] strArr;
        int[] iArr;
        if (!m16321a()) {
            return null;
        }
        String strGetFocusedBaseIndoorMapInfo = this.f14880u.GetFocusedBaseIndoorMapInfo();
        if (!TextUtils.isEmpty(strGetFocusedBaseIndoorMapInfo)) {
            try {
                JSONObject jSONObject = new JSONObject(strGetFocusedBaseIndoorMapInfo);
                String strOptString = jSONObject.optString("focusindoorid");
                String strOptString2 = jSONObject.optString("curfloor");
                int iOptInt = jSONObject.optInt("idrtype");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("floorlist");
                if (jSONArrayOptJSONArray != null) {
                    strArr = new String[jSONArrayOptJSONArray.length()];
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i11));
                    }
                    arrayList.toArray(strArr);
                } else {
                    strArr = null;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("floorattribute");
                if (jSONArrayOptJSONArray2 != null) {
                    iArr = new int[jSONArrayOptJSONArray2.length()];
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        iArr[i12] = jSONArrayOptJSONArray2.optInt(i12);
                    }
                } else {
                    iArr = null;
                }
                return new IndoorMapInfo(strOptString, strOptString2, strArr, iArr, iOptInt, jSONObject.optInt("idrguide"), jSONObject.optString("idrsearch"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public boolean getMapBarData() {
        String string;
        String string2;
        if (!m16321a()) {
            return false;
        }
        Bundle bundle = new Bundle();
        this.f14880u.getMapBarData(bundle);
        byte[] byteArray = new byte[0];
        String string3 = null;
        if (bundle.containsKey("uid")) {
            string = bundle.getString("uid");
        } else {
            string = null;
        }
        if (bundle.containsKey("searchbound")) {
            string2 = bundle.getString("searchbound");
        } else {
            string2 = null;
        }
        if (bundle.containsKey("curfloor")) {
            string3 = bundle.getString("curfloor");
        }
        if (bundle.containsKey("barinfo")) {
            byteArray = bundle.getByteArray("barinfo");
        }
        C5231a.m16544a().m16547a(new C5186b(string, string2, string3, byteArray));
        return true;
    }

    public boolean getMapBarShowData() {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.getMapBarData(new Bundle());
    }

    public int getMapScene() {
        if (!m16321a()) {
            return 0;
        }
        return this.f14880u.getMapScene();
    }

    public C5002s getMapStatusInner() {
        if (!m16321a()) {
            return null;
        }
        Bundle bundleGetMapStatus = this.f14880u.GetMapStatus();
        C5002s c5002s = new C5002s();
        c5002s.m15111a(bundleGetMapStatus);
        return c5002s;
    }

    public int getMapTheme() {
        if (!m16321a()) {
            return 0;
        }
        return this.f14880u.getMapTheme();
    }

    public String getProjectionPt(String str) {
        if (!m16321a()) {
            return null;
        }
        return this.f14880u.getProjectionPt(str);
    }

    public int getScaleLevel(int i11, int i12) {
        if (!m16321a()) {
            return 0;
        }
        return this.f14880u.getScaleLevel(i11, i12);
    }

    public int getScreenHeight() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i11 = winRound.bottom - winRound.f152660top;
        this.f14884y = i11;
        return i11;
    }

    public int getScreenWidth() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i11 = winRound.right - winRound.left;
        this.f14883x = i11;
        return i11;
    }

    public float getZoomToBound(Bundle bundle, int i11, int i12) {
        if (!m16321a()) {
            return 0.0f;
        }
        return this.f14880u.GetZoomToBound(bundle, i11, i12);
    }

    public float getZoomToBoundF(Bundle bundle) {
        if (!m16321a()) {
            return 0.0f;
        }
        return this.f14880u.GetZoomToBoundF(bundle);
    }

    public double getZoomUnitsInMeter() {
        Bundle bundleGetMapStatus;
        AppBaseMap baseMap = getBaseMap();
        if (baseMap != null && (bundleGetMapStatus = baseMap.GetMapStatus()) != null) {
            double d11 = bundleGetMapStatus.getFloat("adapterZoomUnits");
            if (d11 > 1.0E-4d) {
                return d11;
            }
        }
        return Math.pow(2.0d, 18.0f - getZoomLevel());
    }

    public void handleClick(MotionEvent motionEvent) {
        MapMsgProc(20738, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public void handleDoubleTouch(MotionEvent motionEvent) {
        SoftReference<MapViewInterface> softReference;
        GeoPoint geoPointFromPixels;
        float latitudeE6;
        NaviMapViewListener naviMapViewListener;
        if (System.currentTimeMillis() - this.f14844M <= 150) {
            if (isNaviMode() && (naviMapViewListener = this.f14861d0) != null) {
                naviMapViewListener.onAction(513, motionEvent);
                return;
            }
            if (this.f14836E && (softReference = this.f14860c0) != null && softReference.get() != null && this.f14860c0.get().getProjection() != null) {
                MapStatus mapStatus = getMapStatus();
                float x11 = motionEvent.getX() - (mapStatus.winRound.left + (getScreenWidth() / 2));
                float y11 = (motionEvent.getY() - (mapStatus.winRound.f152660top + (getScreenHeight() / 2))) * (-1.0f);
                float longitudeE6 = 0.0f;
                if (!isCompass && !this.f14840I) {
                    if (this.f14876q != null) {
                        Projection projection = this.f14860c0.get().getProjection();
                        Point point = this.f14876q;
                        geoPointFromPixels = projection.fromPixels(point.x, point.y);
                    } else {
                        LatLng latLng = this.f14877r;
                        if (latLng != null) {
                            geoPointFromPixels = CoordUtil.ll2mc(latLng);
                        } else {
                            geoPointFromPixels = this.f14860c0.get().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                        }
                    }
                } else {
                    geoPointFromPixels = this.f14860c0.get().getProjection().fromPixels(mapStatus.winRound.left + (getScreenWidth() / 2), mapStatus.winRound.f152660top + (getScreenHeight() / 2));
                    x11 = 0.0f;
                    y11 = 0.0f;
                }
                if (geoPointFromPixels != null) {
                    longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
                    latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
                } else {
                    latitudeE6 = 0.0f;
                }
                this.f14846O = true;
                Point point2 = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                if (geoPointFromPixels != null && this.mListeners != null) {
                    for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                        InterfaceC5223w interfaceC5223w = this.mListeners.get(i11);
                        if (interfaceC5223w != null) {
                            interfaceC5223w.mo14321b(geoPointFromPixels);
                            if (interfaceC5223w.mo14315a(point2, getMapStatusInner())) {
                                return;
                            }
                        }
                    }
                }
                getGestureMonitor().m16389a(this.f14860c0.get().getZoomLevel() + 1.0f);
                mapStatusChangeStart();
                MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.f14884y / 2) << 16) | (this.f14883x / 2), 0, 0, longitudeE6, latitudeE6, x11, y11);
                f14830f = System.currentTimeMillis();
                procGestureForLog(false, null);
            }
        }
    }

    public boolean handleKeyEvent(int i11, KeyEvent keyEvent) {
        int iGetAdaptKeyCode = GetAdaptKeyCode(i11);
        if (iGetAdaptKeyCode == 0) {
            return false;
        }
        MapMsgProc(1, iGetAdaptKeyCode, 0);
        return true;
    }

    public void handleLongClick(MotionEvent motionEvent) {
        MapMsgProc(20737, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public boolean handleTouchEvent(MotionEvent motionEvent) {
        if (!m16321a()) {
            return false;
        }
        if (!this.f14832A) {
            this.f14866h0.m16381a(motionEvent);
        }
        if (motionEvent.getPointerCount() == 2) {
            this.f14867i = true;
            f14826b = false;
            m16330c();
            procGestureForLog(false, null);
        }
        if (motionEvent.getAction() != 2 && this.f14837F) {
            this.f14867i = true;
            m16330c();
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    return false;
                }
                if (this.f14837F) {
                    handleDoubleClickZoom(motionEvent);
                } else if (this.f14851T) {
                    handleTouchMove(motionEvent);
                }
            } else {
                f14826b = true;
                this.f14867i = true;
                handleTouchUp(motionEvent);
            }
        } else {
            this.f14867i = true;
            m16320a(motionEvent);
        }
        if (this.mListeners != null) {
            for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                InterfaceC5223w interfaceC5223w = this.mListeners.get(i11);
                if (interfaceC5223w != null) {
                    interfaceC5223w.mo14308a(motionEvent);
                }
            }
        }
        return true;
    }

    public boolean handleTouchSingleClick(MotionEvent motionEvent) {
        NaviMapViewListener naviMapViewListener;
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        this.f14879t = m16331c(x11, y11);
        if (m16327b(x11, y11) || handlePopupClick(x11, y11)) {
            return true;
        }
        if ((OverlayUtil.isOverlayUpgrade() && m16324a(x11, y11, this.f14879t)) || m16323a(1, x11, y11)) {
            return true;
        }
        if (this.f14885z && m16322a(x11, y11)) {
            return true;
        }
        if (isNaviMode() && (naviMapViewListener = this.f14861d0) != null) {
            naviMapViewListener.onAction(514, motionEvent);
        }
        if (getMapViewListener() != null) {
            getMapViewListener().onClickedBackground((int) motionEvent.getX(), (int) motionEvent.getY());
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleTouchUp(MotionEvent motionEvent) {
        boolean z11;
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        if (x11 < 0) {
            x11 = 0;
        }
        if (y11 < 0) {
            y11 = 0;
        }
        if (this.mHasMapObjDraging) {
            if (this.mListeners != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(x11, y11);
                for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                    InterfaceC5223w interfaceC5223w = this.mListeners.get(i11);
                    if (interfaceC5223w != null && geoPointFromPixels != null) {
                        interfaceC5223w.mo14310a(geoPointFromPixels);
                    }
                }
            }
            this.mHasMapObjDraging = false;
            return true;
        }
        if (this.mHasBmDrawItemDraging) {
            if (this.mListeners != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels2 = getMapView().getProjection().fromPixels(x11, y11);
                for (int i12 = 0; i12 < this.mListeners.size(); i12++) {
                    InterfaceC5223w interfaceC5223w2 = this.mListeners.get(i12);
                    if (interfaceC5223w2 != null && geoPointFromPixels2 != null) {
                        interfaceC5223w2.mo14332f(geoPointFromPixels2);
                    }
                }
            }
            this.mHasBmDrawItemDraging = false;
            return true;
        }
        if (f14826b) {
            MapMsgProc(5, 0, x11 | (y11 << 16));
        }
        if (!this.f14832A && getMapViewListener() != null) {
            getMapViewListener().onMapAnimationFinish();
        }
        if (!this.f14832A && isNaviMode() && getNaviMapViewListener() != null) {
            getNaviMapViewListener().onMapAnimationFinish();
        }
        if (motionEvent.getEventTime() - this.f14862e0 < 300 && Math.abs(motionEvent.getX() - f14827c) < 10.0f && Math.abs(motionEvent.getY() - f14828d) < 10.0f) {
            z11 = true;
        } else {
            z11 = false;
        }
        C5002s mapStatusInner = getMapStatusInner();
        if (!this.f14832A) {
            if (!z11) {
                float f11 = mapStatusInner.f14116a;
                if (f11 >= this.mMaxZoomLevel || f11 < this.mMinZoomLevel) {
                    if (this.f14863f0) {
                        if (!this.f14846O && !this.f14847P && !this.mIsAnimating && this.mListeners != null) {
                            for (int i13 = 0; i13 < this.mListeners.size(); i13++) {
                                InterfaceC5223w interfaceC5223w3 = this.mListeners.get(i13);
                                if (interfaceC5223w3 != null) {
                                    interfaceC5223w3.mo14320b(mapStatusInner);
                                }
                            }
                            this.mIsMoving = false;
                        }
                    }
                }
            }
        }
        this.f14863f0 = false;
        this.f14832A = false;
        C5231a.m16544a().m16547a(new C5191b(true, false));
        C5231a.m16544a().m16547a(new C5192c());
        return true;
    }

    public boolean handleTrackballEvent(MotionEvent motionEvent) {
        int i11;
        if (!m16321a()) {
            return false;
        }
        if (motionEvent.getAction() == 2) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (rawX > 0.0f) {
                i11 = 18;
            } else if (rawX < 0.0f) {
                i11 = 16;
            } else {
                i11 = 0;
            }
            if (rawY > 0.0f) {
                i11 = 19;
            } else if (rawY < 0.0f) {
                i11 = 17;
            }
            if (i11 == 0) {
                return false;
            }
            MapMsgProc(1, i11, 0);
        }
        return true;
    }

    public boolean importMapTheme(int i11) {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.importMapTheme(i11);
    }

    public boolean isBaseIndoorMapMode() {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.IsBaseIndoorMapMode();
    }

    public boolean isEnableIndoor3D() {
        if (m16321a()) {
            return this.f14880u.isEnableIndoor3D();
        }
        return true;
    }

    public boolean isInFocusBarBorder(GeoPoint geoPoint, double d11) {
        if (!m16321a() || geoPoint == null || !this.f14880u.IsPointInFocusBarBorder(geoPoint.getLongitude(), geoPoint.getLatitude(), d11)) {
            return false;
        }
        return true;
    }

    public boolean isInFocusIndoorBuilding(GeoPoint geoPoint) {
        if (!m16321a() || geoPoint == null || !this.f14880u.IsPointInFocusIDRBorder(geoPoint.getLongitude(), geoPoint.getLatitude())) {
            return false;
        }
        return true;
    }

    public boolean isMapAnimationRunning() {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.isAnimationRunning();
    }

    public boolean isNaviMode() {
        if (m16321a()) {
            return this.f14880u.isNaviMode();
        }
        return false;
    }

    public boolean isStreetArrowShown() {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.IsStreetArrowShown();
    }

    public boolean isStreetCustomMarkerShown() {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.IsStreetCustomMarkerShown();
    }

    public boolean isStreetPOIMarkerShown() {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.IsStreetPOIMarkerShown();
    }

    public boolean isStreetRoadClickable() {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.IsStreetRoadClickable();
    }

    public void onPause() {
        if (m16321a()) {
            this.f14880u.OnPause();
        }
    }

    public void onResume() {
        if (m16321a()) {
            this.f14880u.OnResume();
        }
    }

    public void recycleMemory(RecycleMemoryLevel recycleMemoryLevel) {
        if (m16321a()) {
            this.f14880u.recycleMemory(recycleMemoryLevel.getLevel());
        }
    }

    public void removeStreetAllCustomMarker() {
        if (!m16321a()) {
            return;
        }
        this.f14880u.RemoveStreetAllCustomMarker();
    }

    public void removeStreetCustomMarker(String str) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.RemoveStreetCustomMaker(str);
    }

    public void setAllStreetCustomMarkerVisibility(boolean z11) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.SetAllStreetCustomMarkerVisibility(z11);
    }

    public void setEnableIndoor3D(boolean z11) {
        if (m16321a()) {
            this.f14880u.setEnableIndoor3D(z11);
        }
    }

    public boolean setLayerSceneMode(long j11, MapSceneMode mapSceneMode) {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.SetLayerSceneMode(j11, mapSceneMode.getMode());
    }

    public int setMapControlMode(MapControlMode mapControlMode) {
        if (!m16321a()) {
            return -1;
        }
        this.f14868i0 = mapControlMode;
        return this.f14880u.SetMapControlMode(mapControlMode.f14889b);
    }

    public void setMapScene(int i11) {
        if (i11 != getMapScene()) {
            this.f14871l = i11;
            if (m16321a()) {
                this.f14880u.setMapScene(this.f14871l);
            }
        }
    }

    public boolean setMapTheme(int i11, Bundle bundle) {
        if (!m16321a()) {
            return false;
        }
        if (this.f14880u.getMapTheme() == i11) {
            return true;
        }
        this.f14872m = i11;
        return this.f14880u.setMapTheme(i11, bundle);
    }

    public boolean setMapThemeScene(int i11, int i12, Bundle bundle) {
        if (!m16321a()) {
            return false;
        }
        if (this.f14880u.getMapTheme() == i11 && this.f14880u.getMapScene() == i12) {
            return true;
        }
        this.f14872m = i11;
        this.f14871l = i12;
        return this.f14880u.setMapThemeScene(i11, i12, bundle);
    }

    public void setRecommendPOIScene(RecommendPoiScene recommendPoiScene) {
        if (m16321a()) {
            this.f14880u.setRecommendPOIScene(recommendPoiScene.value);
        }
    }

    public void setStreetArrowShow(boolean z11) {
        if (m16321a()) {
            this.f14880u.SetStreetArrowShow(z11);
        }
    }

    public void setStreetMarkerClickable(String str, boolean z11) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.SetStreetMarkerClickable(str, z11);
    }

    public void setStreetRoadClickable(boolean z11) {
        if (m16321a()) {
            this.f14880u.SetStreetRoadClickable(z11);
        }
    }

    public void setStyleMode(MapStyleMode mapStyleMode) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.SetStyleMode(mapStyleMode.getMode());
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z11, String str) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.SetTargetStreetCustomMarkerVisibility(z11, str);
    }

    public void setUniversalFilter(String str) {
        if (m16321a()) {
            this.f14880u.setUniversalFilter(str);
        }
    }

    public void showBaseIndoorMap(boolean z11) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.ShowBaseIndoorMap(z11);
    }

    public void showStreetPOIMarker(boolean z11) {
        if (!m16321a()) {
            return;
        }
        this.f14880u.ShowStreetPOIMarker(z11);
    }

    public void showUniversalLayer(Bundle bundle) {
        if (m16321a()) {
            this.f14880u.showUniversalLayer(bundle);
        }
    }

    public void startIndoorAnimation() {
        if (!m16321a()) {
            return;
        }
        this.f14880u.StartIndoorAnimation();
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        if (!m16321a()) {
            return false;
        }
        return this.f14880u.SwitchBaseIndoorMapFloor(str, str2);
    }

    public void unInit() {
        AppBaseMap appBaseMap;
        m16334d();
        Handler handler = this.f14882w;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f14882w = null;
        }
        List<AppBaseMap> list = f14831g;
        if (list != null) {
            list.remove(this.f14880u);
        }
        List<InterfaceC5223w> list2 = this.mListeners;
        if (list2 != null) {
            list2.clear();
        }
        if (this.f14833B && (appBaseMap = this.f14880u) != null) {
            appBaseMap.Release();
            this.f14880u = null;
            this.f14833B = false;
        }
        if (this.f14857Z != null) {
            this.f14857Z = null;
        }
    }

    public void updateDrawFPS() {
        if (m16321a()) {
            this.f14880u.updateDrawFPS();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a2 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0299 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ac A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02be A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02d0 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e2 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f4 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0306 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x031a A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x032c A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x033e A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x034d A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x035c A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x036e A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0380 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x039e A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03bc A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03ce A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03e0 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f2 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0404 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0410 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x041b A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0425 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0430 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x043a A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0445 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x044f A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x045a A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0464 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x046f A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0479 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0484 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x048e A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0499 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04ab A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04b5 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04c0 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04ca A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04d5 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04df A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04eb A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04f5 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0500 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x050a A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0515 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x051f A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x052a A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0537 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0758 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x07b8 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x07c6 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x07d5 A[Catch: JSONException -> 0x00a2, TryCatch #0 {JSONException -> 0x00a2, blocks: (B:30:0x006a, B:33:0x007d, B:35:0x0083, B:37:0x0098, B:39:0x00a6, B:41:0x00af, B:42:0x00b8, B:44:0x00be, B:45:0x00c4, B:47:0x00cd, B:49:0x00d5, B:51:0x00fb, B:100:0x019c, B:102:0x01a2, B:377:0x06db, B:105:0x01c5, B:107:0x01d3, B:109:0x01e5, B:112:0x01ee, B:114:0x01f7, B:116:0x0206, B:121:0x0223, B:123:0x022c, B:130:0x025d, B:137:0x0290, B:139:0x0299, B:140:0x02a3, B:142:0x02ac, B:143:0x02b5, B:145:0x02be, B:146:0x02c7, B:148:0x02d0, B:149:0x02d9, B:151:0x02e2, B:152:0x02eb, B:154:0x02f4, B:155:0x02fd, B:157:0x0306, B:158:0x030f, B:160:0x031a, B:161:0x0323, B:163:0x032c, B:164:0x0335, B:166:0x033e, B:167:0x0347, B:169:0x034d, B:170:0x0353, B:172:0x035c, B:173:0x0365, B:175:0x036e, B:176:0x0377, B:178:0x0380, B:179:0x0395, B:181:0x039e, B:182:0x03b3, B:184:0x03bc, B:185:0x03c5, B:187:0x03ce, B:188:0x03d7, B:190:0x03e0, B:191:0x03e9, B:193:0x03f2, B:194:0x03fb, B:196:0x0404, B:198:0x0412, B:200:0x041b, B:202:0x0427, B:204:0x0430, B:206:0x043c, B:208:0x0445, B:210:0x0451, B:212:0x045a, B:214:0x0466, B:216:0x046f, B:218:0x047b, B:220:0x0484, B:222:0x0490, B:224:0x0499, B:225:0x04a2, B:227:0x04ab, B:229:0x04b7, B:231:0x04c0, B:233:0x04cc, B:235:0x04d5, B:237:0x04e2, B:239:0x04eb, B:241:0x04f7, B:243:0x0500, B:245:0x050c, B:247:0x0515, B:249:0x0521, B:251:0x052a, B:254:0x0537, B:256:0x055b, B:376:0x06d8, B:299:0x05c9, B:305:0x05db, B:318:0x0601, B:320:0x0607, B:414:0x0743, B:416:0x074a, B:418:0x0750, B:419:0x0758, B:421:0x075e, B:422:0x0766, B:424:0x076c, B:425:0x0774, B:427:0x077a, B:428:0x0782, B:430:0x0788, B:431:0x0790, B:433:0x0796, B:434:0x079e, B:438:0x07a8, B:439:0x07b0, B:440:0x07b8, B:442:0x07be, B:443:0x07c6, B:445:0x07cc, B:446:0x07d5, B:448:0x07db, B:325:0x061a, B:327:0x0620, B:332:0x0630, B:333:0x0633, B:335:0x0639, B:338:0x0647, B:340:0x064d, B:345:0x065e, B:349:0x066b, B:351:0x0671, B:365:0x06a1, B:367:0x06a9, B:369:0x06af, B:370:0x06b7, B:373:0x06c6, B:248:0x051f, B:244:0x050a, B:240:0x04f5, B:236:0x04df, B:232:0x04ca, B:228:0x04b5, B:221:0x048e, B:217:0x0479, B:213:0x0464, B:209:0x044f, B:205:0x043a, B:201:0x0425, B:197:0x0410, B:129:0x0256, B:126:0x0244, B:132:0x0262, B:134:0x026f, B:136:0x0278, B:117:0x020d, B:119:0x0216, B:120:0x0220, B:113:0x01f5, B:108:0x01e0, B:85:0x0141, B:88:0x0152, B:91:0x0165, B:95:0x0174, B:97:0x0188, B:98:0x018e), top: B:452:0x006a }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m16322a(int i11, int i12) {
        int intY;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i13;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        JSONArray jSONArray;
        int i14;
        ArrayList arrayList14;
        ArrayList arrayList15;
        ArrayList arrayList16;
        ArrayList arrayList17;
        double intX;
        double intY2;
        JSONObject jSONObject;
        NaviMapViewListener naviMapViewListener;
        NaviMapViewListener naviMapViewListener2;
        if (!m16321a()) {
            return false;
        }
        if (getMapViewListener() == null && this.f14861d0 == null) {
            return false;
        }
        int zoomUnitsInMeter = (int) (this.nearlyRadius * getZoomUnitsInMeter());
        int intX2 = i11;
        com.baidu.platform.comapi.basestruct.Point pointOnTapInterception = (!isNaviMode() || (naviMapViewListener2 = this.f14861d0) == null) ? null : naviMapViewListener2.onTapInterception(new com.baidu.platform.comapi.basestruct.Point(intX2, i12));
        if (pointOnTapInterception != null) {
            intX2 = pointOnTapInterception.getIntX();
            intY = pointOnTapInterception.getIntY();
        } else {
            intY = i12;
        }
        int i15 = intX2;
        String strGetNearlyObjID = this.f14880u.GetNearlyObjID(-1L, i15, intY, zoomUnitsInMeter);
        if (strGetNearlyObjID == null) {
            return false;
        }
        if (isNaviMode() && (naviMapViewListener = this.f14861d0) != null && naviMapViewListener.onItemClick(strGetNearlyObjID, i15, intY)) {
            return true;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strGetNearlyObjID);
            ArrayList arrayList18 = new ArrayList();
            if (jSONObject2.has(MapBundleKey.MapObjKey.OBJ_MCAR) && (jSONObject = jSONObject2.getJSONObject(MapBundleKey.MapObjKey.OBJ_MCAR)) != null) {
                ArrayList arrayList19 = new ArrayList();
                MapObj mapObj = new MapObj();
                mapObj.routeType = MapBundleKey.MapObjKey.OBJ_MCAR;
                if (jSONObject.has("id")) {
                    mapObj.routeId = jSONObject.getInt("id");
                }
                if (jSONObject.has("status")) {
                    mapObj.status = jSONObject.getInt("status");
                }
                if (jSONObject.has("in")) {
                    mapObj.index = jSONObject.getInt("in");
                }
                arrayList19.add(mapObj);
                if (getMapViewListener() != null) {
                    getMapViewListener().onClickedRouteObj(arrayList19);
                }
                return true;
            }
            JSONArray jSONArray2 = jSONObject2.getJSONArray("dataset");
            int i16 = ((JSONObject) jSONArray2.get(0)).getInt("ty");
            if (i16 == 22) {
                arrayList2 = new ArrayList();
            } else {
                if (i16 != 3 && i16 != 13 && i16 != 14 && i16 != 16 && i16 != 15 && i16 != 4 && i16 != 103 && i16 != 25 && i16 != 31 && i16 != 104 && i16 != 5000 && i16 != 6018 && i16 != 6019) {
                    if (i16 == 8 || i16 == 1 || i16 == 2) {
                        arrayList3 = new ArrayList();
                    } else {
                        if (i16 == 6) {
                            arrayList6 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList7 = null;
                            arrayList5 = null;
                            i13 = 0;
                            int i17 = -1;
                            while (i13 < jSONArray2.length()) {
                                JSONObject jSONObject3 = (JSONObject) jSONArray2.get(i13);
                                int i18 = jSONObject3.getInt("ty");
                                if (i18 == 26) {
                                    jSONArray = jSONArray2;
                                    arrayList16 = arrayList18;
                                    arrayList9 = arrayList2;
                                    i14 = i13;
                                    arrayList17 = arrayList;
                                    arrayList10 = arrayList4;
                                    arrayList11 = arrayList6;
                                    arrayList14 = arrayList7;
                                    arrayList15 = arrayList5;
                                } else {
                                    MapObj mapObj2 = new MapObj();
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_LAYER_ID)) {
                                        arrayList13 = arrayList18;
                                        mapObj2.layer_id = (int) jSONObject3.getLong(MapBundleKey.MapObjKey.OBJ_LAYER_ID);
                                    } else {
                                        arrayList13 = arrayList18;
                                        mapObj2.layer_id = 0;
                                    }
                                    if (jSONObject3.has("ud")) {
                                        mapObj2.strUid = jSONObject3.getString("ud");
                                    } else {
                                        mapObj2.strUid = "";
                                    }
                                    mapObj2.strText = jSONObject3.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                                    if (jSONObject3.has("in")) {
                                        mapObj2.nIndex = jSONObject3.getInt("in");
                                    } else if (jSONObject3.has("index")) {
                                        mapObj2.nIndex = jSONObject3.getInt("index");
                                    } else {
                                        mapObj2.nIndex = 0;
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_GEO)) {
                                        com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject3.getString(MapBundleKey.MapObjKey.OBJ_GEO));
                                        com.baidu.platform.comapi.basestruct.Point point = mapObj2.geoPt;
                                        if (pointComplexPtToPoint == null) {
                                            jSONArray = jSONArray2;
                                            intX = 0.0d;
                                        } else {
                                            jSONArray = jSONArray2;
                                            intX = pointComplexPtToPoint.getIntX();
                                        }
                                        if (pointComplexPtToPoint == null) {
                                            i14 = i13;
                                            intY2 = 0.0d;
                                        } else {
                                            i14 = i13;
                                            intY2 = pointComplexPtToPoint.getIntY();
                                        }
                                        point.setTo(intX, intY2);
                                    } else {
                                        jSONArray = jSONArray2;
                                        i14 = i13;
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                            arrayList9 = arrayList2;
                                            mapObj2.geoPt.setTo((int) jSONObject3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                            mapObj2.geoZ = (float) jSONObject3.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                            mapObj2.indoorpoi = jSONObject3.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                            mapObj2.poiOnlineType = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                            mapObj2.bid = jSONObject3.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                        }
                                        if (jSONObject3.has("ts")) {
                                            mapObj2.sltime = jSONObject3.getInt("ts");
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                            mapObj2.slobj = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                            mapObj2.slvisi = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                                        }
                                        mapObj2.nType = i18;
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                            mapObj2.offset = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                            mapObj2.ssName = jSONObject3.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                            mapObj2.ssIndoorId = jSONObject3.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                        }
                                        if (jSONObject3.has("ud")) {
                                            mapObj2.ssPoiUid = jSONObject3.getString("ud");
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                            mapObj2.ssType = jSONObject3.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                            mapObj2.offset = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                                        }
                                        if (jSONObject3.has("x")) {
                                            mapObj2.geoPt.setIntX(jSONObject3.getInt("x"));
                                            mapObj2.streetArrowCenterX = jSONObject3.getDouble("x");
                                        }
                                        if (jSONObject3.has("y")) {
                                            mapObj2.geoPt.setIntY(jSONObject3.getInt("y"));
                                            mapObj2.streetArrowCenterY = jSONObject3.getDouble("y");
                                        }
                                        if (jSONObject3.has("z")) {
                                            mapObj2.ssZ = jSONObject3.getInt("z");
                                        }
                                        if (jSONObject3.has("rotation")) {
                                            mapObj2.ssRotation = jSONObject3.getDouble("rotation");
                                        }
                                        if (jSONObject3.has("pid")) {
                                            mapObj2.ssPanoId = jSONObject3.getString("pid");
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                            mapObj2.ssData = jSONObject3.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                            int i19 = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                            mapObj2.dynamicSrc = i19;
                                            i17 = i19;
                                        } else {
                                            mapObj2.dynamicSrc = -1;
                                        }
                                        if (!jSONObject3.has("ad")) {
                                            mapObj2.f14908ad = jSONObject3.getInt("ad");
                                        } else {
                                            mapObj2.f14908ad = -1;
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                            mapObj2.adstyle = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                        } else {
                                            mapObj2.adstyle = -1;
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                            mapObj2.qid = jSONObject3.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                        } else {
                                            mapObj2.qid = "";
                                        }
                                        if (!jSONObject3.has("puid")) {
                                            mapObj2.puid = jSONObject3.getString("puid");
                                        } else {
                                            mapObj2.puid = "";
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                            mapObj2.dysrc = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                        } else {
                                            mapObj2.dysrc = -1;
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                            mapObj2.dystge = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                        } else {
                                            mapObj2.dystge = -1;
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                            mapObj2.isAgg = jSONObject3.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                            mapObj2.adLog = jSONObject3.getString(MapBundleKey.MapObjKey.AD_LOG);
                                        } else {
                                            mapObj2.adLog = "";
                                        }
                                        if (!jSONObject3.has("url")) {
                                            mapObj2.url = jSONObject3.getString("url");
                                        } else {
                                            mapObj2.url = "";
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                            mapObj2.style_id = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                                        } else {
                                            mapObj2.style_id = 0;
                                        }
                                        if (!jSONObject3.has("level")) {
                                            mapObj2.level = jSONObject3.getInt("level");
                                        } else {
                                            mapObj2.level = -1;
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                            mapObj2.clickAction = jSONObject3.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                        } else {
                                            mapObj2.clickAction = "";
                                        }
                                        if (!jSONObject3.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                            mapObj2.exJson = jSONObject3.getString(MapBundleKey.MapObjKey.EX_JSON);
                                        } else {
                                            mapObj2.exJson = "";
                                        }
                                        if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                            mapObj2.statisticValue = jSONObject3.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                        }
                                        if (i16 != 22) {
                                            ItsMapObj itsMapObj = new ItsMapObj();
                                            itsMapObj.baseMapObj = mapObj2;
                                            itsMapObj.tTrafficStart = jSONObject3.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                            itsMapObj.tTrafficEnd = jSONObject3.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                            itsMapObj.strTrafficDetail = jSONObject3.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                            if (arrayList9 != null) {
                                                arrayList9.add(itsMapObj);
                                            }
                                            arrayList17 = arrayList;
                                            arrayList10 = arrayList4;
                                            arrayList11 = arrayList6;
                                        } else {
                                            if (i16 == 3 || i16 == 13 || i16 == 14 || i16 == 16 || i16 == 15 || i16 == 4 || i16 == 103 || i16 == 25 || i16 == 31 || i16 == 104 || i16 == 5000 || i16 == 6018) {
                                                arrayList10 = arrayList4;
                                                arrayList11 = arrayList6;
                                                arrayList14 = arrayList7;
                                                arrayList15 = arrayList5;
                                                arrayList16 = arrayList13;
                                                arrayList17 = arrayList;
                                            } else if (i16 == 6019) {
                                                arrayList17 = arrayList;
                                                arrayList10 = arrayList4;
                                                arrayList11 = arrayList6;
                                                arrayList14 = arrayList7;
                                                arrayList15 = arrayList5;
                                                arrayList16 = arrayList13;
                                            } else {
                                                if (i16 == 8 || i16 == 1 || i16 == 2) {
                                                    arrayList10 = arrayList4;
                                                    arrayList11 = arrayList6;
                                                    arrayList14 = arrayList7;
                                                    arrayList15 = arrayList5;
                                                    arrayList16 = arrayList13;
                                                    if (arrayList10 != null) {
                                                        arrayList10.add(mapObj2);
                                                    }
                                                } else if (i16 == 6) {
                                                    arrayList11 = arrayList6;
                                                    if (arrayList11 != null) {
                                                        arrayList11.add(mapObj2);
                                                    }
                                                    arrayList17 = arrayList;
                                                    arrayList10 = arrayList4;
                                                } else {
                                                    arrayList11 = arrayList6;
                                                    if (i16 == 24) {
                                                        arrayList14 = arrayList7;
                                                        if (arrayList14 != null) {
                                                            arrayList14.add(mapObj2);
                                                        }
                                                        arrayList17 = arrayList;
                                                        arrayList10 = arrayList4;
                                                        arrayList15 = arrayList5;
                                                        arrayList16 = arrayList13;
                                                    } else {
                                                        arrayList14 = arrayList7;
                                                        if (i16 == 1234 || i16 == 1236 || i16 == 2000 || i16 == 2001) {
                                                            arrayList10 = arrayList4;
                                                            arrayList12 = arrayList5;
                                                            arrayList8 = arrayList13;
                                                            getMapViewListener().onClickedStreetIndoorPoi(mapObj2);
                                                            break;
                                                        }
                                                        if (i16 == 1235) {
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickStreetArrow(mapObj2);
                                                            }
                                                        } else if (i16 != 2002) {
                                                            if (i16 == 1239) {
                                                                arrayList10 = arrayList4;
                                                                if (arrayList10 != null) {
                                                                    arrayList10.add(mapObj2);
                                                                }
                                                                if (getMapViewListener() != null) {
                                                                    getMapViewListener().onClickedRouteLabelObj(arrayList10);
                                                                }
                                                            } else {
                                                                arrayList10 = arrayList4;
                                                                if (i16 != 6000) {
                                                                    if (i16 == 7000) {
                                                                        arrayList15 = arrayList5;
                                                                        if (arrayList15 != null) {
                                                                            arrayList15.add(mapObj2);
                                                                        }
                                                                    } else {
                                                                        arrayList15 = arrayList5;
                                                                        if (i16 == 6002) {
                                                                            if (getMapViewListener() != null) {
                                                                                getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj2, jSONObject3.optBoolean("bchecked"));
                                                                            }
                                                                        } else if (i16 != 90909 && i16 != 90910 && i16 != 90914 && i16 != 90912 && i16 != 90915 && i16 != 90916) {
                                                                            arrayList16 = arrayList13;
                                                                            arrayList16.add(mapObj2);
                                                                        } else {
                                                                            arrayList16 = arrayList13;
                                                                            if (getMapViewListener() != null) {
                                                                                getMapViewListener().onClickSdkMapObj(i16, jSONObject3);
                                                                            }
                                                                        }
                                                                    }
                                                                    arrayList17 = arrayList;
                                                                    arrayList16 = arrayList13;
                                                                } else if (getMapViewListener() != null) {
                                                                    getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj2, true);
                                                                }
                                                            }
                                                            arrayList12 = arrayList5;
                                                            arrayList8 = arrayList13;
                                                        } else if (getMapViewListener() != null) {
                                                            getMapViewListener().onClickStreetSurface(mapObj2);
                                                        }
                                                        arrayList10 = arrayList4;
                                                        arrayList12 = arrayList5;
                                                        arrayList8 = arrayList13;
                                                    }
                                                }
                                                arrayList17 = arrayList;
                                            }
                                            if (arrayList17 != null) {
                                                arrayList17.add(mapObj2);
                                            }
                                        }
                                        arrayList14 = arrayList7;
                                        arrayList15 = arrayList5;
                                        arrayList16 = arrayList13;
                                    }
                                    arrayList9 = arrayList2;
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                    }
                                    if (jSONObject3.has("ts")) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                    }
                                    mapObj2.nType = i18;
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                    }
                                    if (jSONObject3.has("ud")) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                    }
                                    if (jSONObject3.has("x")) {
                                    }
                                    if (jSONObject3.has("y")) {
                                    }
                                    if (jSONObject3.has("z")) {
                                    }
                                    if (jSONObject3.has("rotation")) {
                                    }
                                    if (jSONObject3.has("pid")) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                    }
                                    if (!jSONObject3.has("ad")) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                    }
                                    if (!jSONObject3.has("puid")) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                    }
                                    if (!jSONObject3.has("url")) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                    }
                                    if (!jSONObject3.has("level")) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                    }
                                    if (!jSONObject3.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                    }
                                    if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                    }
                                    if (i16 != 22) {
                                    }
                                    arrayList14 = arrayList7;
                                    arrayList15 = arrayList5;
                                    arrayList16 = arrayList13;
                                }
                                i13 = i14 + 1;
                                arrayList7 = arrayList14;
                                arrayList4 = arrayList10;
                                arrayList = arrayList17;
                                arrayList5 = arrayList15;
                                arrayList18 = arrayList16;
                                arrayList6 = arrayList11;
                                jSONArray2 = jSONArray;
                                arrayList2 = arrayList9;
                            }
                            arrayList8 = arrayList18;
                            arrayList9 = arrayList2;
                            arrayList10 = arrayList4;
                            arrayList11 = arrayList6;
                            arrayList12 = arrayList5;
                            ArrayList arrayList20 = arrayList;
                            int i21 = i17;
                            if (i16 == 6) {
                                if (i16 == 8) {
                                    if (getMapViewListener() != null) {
                                        getMapViewListener().onClickedRouteObj(arrayList10);
                                    }
                                } else if (i16 == 25 || i16 == 31) {
                                    if (getMapViewListener() != null) {
                                        getMapViewListener().onClickedPoiObj(arrayList20);
                                    }
                                } else if (i16 != 5000) {
                                    if (i16 != 7000) {
                                        if (i16 != 22) {
                                            if (i16 != 23) {
                                                if (i16 != 103 && i16 != 104) {
                                                    if (i16 != 6018 && i16 != 6019) {
                                                        if (i16 != 6060 && i16 != 6061) {
                                                            if (i16 != 1 && i16 != 2) {
                                                                if (i16 != 3 && i16 != 4) {
                                                                    switch (i16) {
                                                                        case 20:
                                                                            if (getMapViewListener() != null) {
                                                                                getMapViewListener().onClickedStreetPopup(strGetNearlyObjID);
                                                                                break;
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            }
                                                        } else if (getMapViewListener() != null) {
                                                            getMapViewListener().onClickedMapObj(arrayList8);
                                                        }
                                                    } else if (getMapViewListener() != null) {
                                                        getMapViewListener().onClickedUniversalLayerPoiEventMapObj(arrayList20);
                                                    }
                                                }
                                            } else if (getMapViewListener() != null) {
                                                getMapViewListener().onClickedMapObj(arrayList8);
                                            }
                                        } else if (getMapViewListener() != null) {
                                            getMapViewListener().onClickedItsMapObj(arrayList9);
                                        }
                                    } else if (getMapViewListener() != null) {
                                        getMapViewListener().onClickedParticleEventMapObj(arrayList12);
                                    }
                                } else if (getMapViewListener() != null) {
                                    if (i21 == 27) {
                                        getMapViewListener().onClickPolymericMapObj(arrayList20);
                                    } else {
                                        getMapViewListener().onClickedPoiObj(arrayList20);
                                    }
                                }
                            } else if (getMapViewListener() != null) {
                                getMapViewListener().onClickedMapObj(arrayList11);
                            }
                            return true;
                        }
                        if (i16 == 24) {
                            arrayList7 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList6 = null;
                            arrayList5 = null;
                            i13 = 0;
                            int i172 = -1;
                            while (i13 < jSONArray2.length()) {
                            }
                            arrayList8 = arrayList18;
                            arrayList9 = arrayList2;
                            arrayList10 = arrayList4;
                            arrayList11 = arrayList6;
                            arrayList12 = arrayList5;
                            ArrayList arrayList202 = arrayList;
                            int i212 = i172;
                            if (i16 == 6) {
                            }
                            return true;
                        }
                        if (i16 == 1239) {
                            arrayList3 = new ArrayList();
                        } else {
                            if (i16 == 7000) {
                                arrayList5 = new ArrayList();
                                arrayList2 = null;
                                arrayList = null;
                                arrayList4 = null;
                                arrayList6 = null;
                                arrayList7 = null;
                                i13 = 0;
                                int i1722 = -1;
                                while (i13 < jSONArray2.length()) {
                                }
                                arrayList8 = arrayList18;
                                arrayList9 = arrayList2;
                                arrayList10 = arrayList4;
                                arrayList11 = arrayList6;
                                arrayList12 = arrayList5;
                                ArrayList arrayList2022 = arrayList;
                                int i2122 = i1722;
                                if (i16 == 6) {
                                }
                                return true;
                            }
                            arrayList2 = null;
                        }
                    }
                    arrayList4 = arrayList3;
                    arrayList2 = null;
                    arrayList = null;
                    arrayList6 = null;
                    arrayList7 = null;
                    arrayList5 = null;
                    i13 = 0;
                    int i17222 = -1;
                    while (i13 < jSONArray2.length()) {
                    }
                    arrayList8 = arrayList18;
                    arrayList9 = arrayList2;
                    arrayList10 = arrayList4;
                    arrayList11 = arrayList6;
                    arrayList12 = arrayList5;
                    ArrayList arrayList20222 = arrayList;
                    int i21222 = i17222;
                    if (i16 == 6) {
                    }
                    return true;
                }
                arrayList = new ArrayList();
                arrayList2 = null;
                arrayList4 = null;
                arrayList6 = null;
                arrayList7 = null;
                arrayList5 = null;
                i13 = 0;
                int i172222 = -1;
                while (i13 < jSONArray2.length()) {
                }
                arrayList8 = arrayList18;
                arrayList9 = arrayList2;
                arrayList10 = arrayList4;
                arrayList11 = arrayList6;
                arrayList12 = arrayList5;
                ArrayList arrayList202222 = arrayList;
                int i212222 = i172222;
                if (i16 == 6) {
                }
                return true;
            }
            arrayList = null;
            arrayList4 = null;
            arrayList6 = null;
            arrayList7 = null;
            arrayList5 = null;
            i13 = 0;
            int i1722222 = -1;
            while (i13 < jSONArray2.length()) {
            }
            arrayList8 = arrayList18;
            arrayList9 = arrayList2;
            arrayList10 = arrayList4;
            arrayList11 = arrayList6;
            arrayList12 = arrayList5;
            ArrayList arrayList2022222 = arrayList;
            int i2122222 = i1722222;
            if (i16 == 6) {
            }
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: d */
    private void m16334d() {
        MessageProxy.unRegisterMessageHandler(4000, this.f14882w);
        MessageProxy.unRegisterMessageHandler(519, this.f14882w);
        MessageProxy.unRegisterMessageHandler(39, this.f14882w);
        MessageProxy.unRegisterMessageHandler(512, this.f14882w);
        MessageProxy.unRegisterMessageHandler(65297, this.f14882w);
        MessageProxy.unRegisterMessageHandler(65298, this.f14882w);
        MessageProxy.unRegisterMessageHandler(50, this.f14882w);
        MessageProxy.unRegisterMessageHandler(51, this.f14882w);
        MessageProxy.unRegisterMessageHandler(65301, this.f14882w);
        MessageProxy.unRegisterMessageHandler(41, this.f14882w);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.f14882w);
        MessageProxy.unRegisterMessageHandler(65304, this.f14882w);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m16331c(int i11, int i12) {
        SoftReference<MapViewInterface> softReference;
        JSONException jSONException;
        JSONObject jSONObject;
        int i13;
        JSONObject jSONObjectOptJSONObject;
        if (!m16321a() || (softReference = this.f14860c0) == null || softReference.get() == null) {
            return false;
        }
        int zoomUnitsInMeter = (int) (this.nearlyRadius * getZoomUnitsInMeter());
        MapViewInterface mapViewInterface = this.f14860c0.get();
        this.f14878s = false;
        for (int size = mapViewInterface.getBmlayers().size() - 1; size >= 0; size--) {
            BmLayer bmLayer = mapViewInterface.getBmlayers().get(size);
            if (bmLayer != null && bmLayer.m16138a(i11, i12, zoomUnitsInMeter) != null) {
                this.f14878s = true;
            }
        }
        String strGetNearlyObjID = this.f14880u.GetNearlyObjID(-1L, i11, i12, this.nearlyRadius);
        if (strGetNearlyObjID != null && !strGetNearlyObjID.equals("")) {
            try {
                jSONObject = new JSONObject(strGetNearlyObjID);
                try {
                    jSONObject.put("px", i11);
                    jSONObject.put("py", i12);
                } catch (JSONException e11) {
                    jSONException = e11;
                    jSONException.printStackTrace();
                    if (!this.f14878s) {
                    }
                    boolean z11 = false;
                    while (i13 < this.mListeners.size()) {
                    }
                    return z11;
                }
            } catch (JSONException e12) {
                jSONException = e12;
                jSONObject = null;
            }
            if ((!this.f14878s && this.f14852U) || this.mListeners == null) {
                return false;
            }
            boolean z112 = false;
            for (i13 = 0; i13 < this.mListeners.size(); i13++) {
                InterfaceC5223w interfaceC5223w = this.mListeners.get(i13);
                if (jSONObject != null && interfaceC5223w != null) {
                    interfaceC5223w.mo14322b(jSONObject.toString());
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                    if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt("ty") >= 90909) {
                        z112 = true;
                    }
                }
            }
            return z112;
        }
        if (this.f14878s || this.mListeners == null || getMapView() == null || getMapView().getProjection() == null) {
            return false;
        }
        GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(i11, i12);
        for (int i14 = 0; i14 < this.mListeners.size(); i14++) {
            InterfaceC5223w interfaceC5223w2 = this.mListeners.get(i14);
            if (interfaceC5223w2 != null) {
                interfaceC5223w2.mo14326c(geoPointFromPixels);
            }
        }
        return false;
    }

    public void saveScreenToLocal(String str) {
        saveScreenToLocal(str, 0, 0, 0, 0);
    }

    public void setMapStatus(Bundle bundle) {
        if (m16321a()) {
            this.f14880u.SetMapStatus(bundle);
        }
    }

    public void setMapStatus(MapStatus mapStatus) {
        if (!m16321a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("level", mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(StudyStatistics.LEFT, mapStatus.winRound.left);
        bundle.putInt(StudyStatistics.RIGHT, mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.f152660top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.f152659top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt("animatime", mapStatus.animationTime);
        bundle.putInt(ExecutorServiceC5463a.f15950g, mapStatus.hasAnimation);
        bundle.putInt("animationType", mapStatus.animationType);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        mapStatusChangeStart();
        this.f14880u.SetMapStatus(bundle);
    }

    public void setMapStatusWithAnimation(MapStatus mapStatus, int i11) {
        if (!m16321a() || this.f14880u == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("level", mapStatus.level);
        bundle.putDouble("rotation", mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt(StudyStatistics.LEFT, mapStatus.winRound.left);
        bundle.putInt(StudyStatistics.RIGHT, mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.f152660top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.f152659top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt(ExecutorServiceC5463a.f15950g, 1);
        bundle.putInt("animatime", i11);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        mapStatusChangeStart();
        this.mIsAnimating = true;
        this.f14880u.SetMapStatus(bundle);
    }

    public void setMapStatusWithAnimation(MapStatus mapStatus, int i11, int i12) {
        if (!m16321a() || this.f14880u == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("animationType", i11);
        bundle.putInt("animatime", i12);
        bundle.putInt(StudyStatistics.LEFT, mapStatus.winRound.left);
        bundle.putInt(StudyStatistics.RIGHT, mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.f152660top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        if (i11 != 4) {
            bundle.putDouble("level", mapStatus.level);
            bundle.putDouble("rotation", mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.f152659top);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
            bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        }
        this.f14880u.SetNewMapStatus(bundle);
    }

    /* renamed from: b */
    private void m16326b() {
        MessageProxy.registerMessageHandler(4000, this.f14882w);
        MessageProxy.registerMessageHandler(519, this.f14882w);
        MessageProxy.registerMessageHandler(39, this.f14882w);
        MessageProxy.registerMessageHandler(512, this.f14882w);
        MessageProxy.registerMessageHandler(65297, this.f14882w);
        MessageProxy.registerMessageHandler(65298, this.f14882w);
        MessageProxy.registerMessageHandler(50, this.f14882w);
        MessageProxy.registerMessageHandler(51, this.f14882w);
        MessageProxy.registerMessageHandler(65301, this.f14882w);
        MessageProxy.registerMessageHandler(41, this.f14882w);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.f14882w);
        MessageProxy.registerMessageHandler(65304, this.f14882w);
    }

    /* renamed from: a */
    private void m16320a(MotionEvent motionEvent) {
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        f14827c = x11;
        f14828d = y11;
        MapMsgProc(4, 0, x11 | (y11 << 16));
        f14829e = true;
        this.f14862e0 = motionEvent.getDownTime();
    }

    /* renamed from: a */
    private boolean m16324a(int i11, int i12, boolean z11) {
        SoftReference<MapViewInterface> softReference = this.f14860c0;
        if (softReference != null && softReference.get() != null) {
            int zoomUnitsInMeter = (int) (this.nearlyRadius * getZoomUnitsInMeter());
            MapViewInterface mapViewInterface = this.f14860c0.get();
            int size = mapViewInterface.getBmlayers().size() - 1;
            while (size >= 0) {
                int i13 = i11;
                int i14 = i12;
                boolean z12 = z11;
                if (mapViewInterface.getBmlayers().get(size).m16142a(i13, i14, zoomUnitsInMeter, z12, this.f14852U)) {
                    return true;
                }
                size--;
                i11 = i13;
                i12 = i14;
                z11 = z12;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cf  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m16323a(int i11, int i12, int i13) {
        int i14;
        long j11;
        int i15;
        int i16;
        int i17;
        String strGetNearlyObjID;
        boolean z11 = false;
        if (!m16321a()) {
            return false;
        }
        SoftReference<MapViewInterface> softReference = this.f14860c0;
        if (softReference != null && softReference.get() != null) {
            MapViewInterface mapViewInterface = this.f14860c0.get();
            long j12 = 0;
            try {
                for (int size = mapViewInterface.getOverlays().size() - 1; size >= 0; size--) {
                    Overlay overlay = mapViewInterface.getOverlays().get(size);
                    if (overlay.mType == 27) {
                        j11 = overlay.mLayerID;
                        try {
                            int zoomUnitsInMeter = (int) (this.nearlyRadius * getZoomUnitsInMeter());
                            AppBaseMap appBaseMap = this.f14880u;
                            if (appBaseMap != null && (strGetNearlyObjID = appBaseMap.GetNearlyObjID(j11, i12, i13, zoomUnitsInMeter)) != null && !strGetNearlyObjID.equals("")) {
                                JSONObject jSONObject = (JSONObject) new JSONObject(strGetNearlyObjID).getJSONArray("dataset").get(0);
                                int i18 = jSONObject.getInt("itemindex");
                                try {
                                    int iOptInt = jSONObject.optInt("clickindex", -1);
                                    i17 = i11;
                                    i16 = iOptInt;
                                    i15 = i18;
                                    z11 = true;
                                    break;
                                } catch (JSONException unused) {
                                    i14 = i18;
                                    j12 = j11;
                                    j11 = j12;
                                    i15 = i14;
                                    i16 = -1;
                                    i17 = i11;
                                    if (i17 == 1) {
                                        GeoPoint geoPointFromPixels = mapViewInterface.getProjection().fromPixels(i12, i13);
                                        if (i16 == -1) {
                                        }
                                    }
                                    return z11;
                                }
                            }
                            j12 = j11;
                        } catch (JSONException unused2) {
                            j12 = j11;
                            i14 = -1;
                            j11 = j12;
                            i15 = i14;
                            i16 = -1;
                            i17 = i11;
                            if (i17 == 1) {
                            }
                            return z11;
                        }
                    }
                }
                j11 = j12;
                i15 = -1;
            } catch (JSONException unused3) {
            }
            i16 = -1;
            i17 = i11;
            if (i17 == 1 && getMapViewListener() != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels2 = mapViewInterface.getProjection().fromPixels(i12, i13);
                if (i16 == -1) {
                    getMapViewListener().onClickedItem(i15, i16, geoPointFromPixels2, j11);
                } else {
                    getMapViewListener().onClickedItem(i15, geoPointFromPixels2, j11);
                }
            }
        }
        return z11;
    }

    /* renamed from: a */
    private MapStatus m16319a(boolean z11) {
        if (!m16321a()) {
            return new MapStatus();
        }
        Bundle bundleGetMapStatus = this.f14880u.GetMapStatus(z11);
        if (bundleGetMapStatus == null) {
            return new MapStatus();
        }
        MapStatus mapStatus = new MapStatus();
        mapStatus.level = (float) bundleGetMapStatus.getDouble("level");
        mapStatus.rotation = (int) bundleGetMapStatus.getDouble("rotation");
        mapStatus.overlooking = (int) bundleGetMapStatus.getDouble("overlooking");
        mapStatus.centerPtX = bundleGetMapStatus.getDouble("centerptx");
        mapStatus.centerPtY = bundleGetMapStatus.getDouble("centerpty");
        mapStatus.centerPtZ = bundleGetMapStatus.getDouble("centerptz");
        mapStatus.winRound.left = bundleGetMapStatus.getInt(StudyStatistics.LEFT);
        mapStatus.winRound.right = bundleGetMapStatus.getInt(StudyStatistics.RIGHT);
        mapStatus.winRound.f152660top = bundleGetMapStatus.getInt("top");
        mapStatus.winRound.bottom = bundleGetMapStatus.getInt("bottom");
        mapStatus.geoRound.left = bundleGetMapStatus.getLong("gleft");
        mapStatus.geoRound.right = bundleGetMapStatus.getLong("gright");
        mapStatus.geoRound.f152659top = bundleGetMapStatus.getLong("gtop");
        mapStatus.geoRound.bottom = bundleGetMapStatus.getLong("gbottom");
        mapStatus.xOffset = bundleGetMapStatus.getFloat("xoffset");
        mapStatus.yOffset = bundleGetMapStatus.getFloat("yoffset");
        mapStatus.bfpp = bundleGetMapStatus.getInt("bfpp") == 1;
        mapStatus.panoId = bundleGetMapStatus.getString("panoid");
        mapStatus.streetIndicateAngle = bundleGetMapStatus.getFloat("siangle");
        mapStatus.isBirdEye = bundleGetMapStatus.getInt("isbirdeye") == 1;
        mapStatus.streetExt = bundleGetMapStatus.getInt("ssext");
        mapStatus.roadOffsetX = bundleGetMapStatus.getFloat("roadOffsetX");
        mapStatus.roadOffsetY = bundleGetMapStatus.getFloat("roadOffsetY");
        mapStatus.bOverlookSpringback = bundleGetMapStatus.getInt("boverlookback") == 1;
        mapStatus.minOverlooking = (int) bundleGetMapStatus.getFloat("minoverlook");
        mapStatus.xScreenOffset = bundleGetMapStatus.getFloat("xScreenOffset");
        mapStatus.yScreenOffset = bundleGetMapStatus.getFloat("yScreenOffset");
        MapStatus.GeoBound geoBound = mapStatus.geoRound;
        if (geoBound.left <= -20037508) {
            geoBound.left = -20037508L;
        }
        if (geoBound.right >= 20037508) {
            geoBound.right = 20037508L;
        }
        if (geoBound.f152659top >= 20037508) {
            geoBound.f152659top = 20037508L;
        }
        if (geoBound.bottom <= -20037508) {
            geoBound.bottom = -20037508L;
        }
        return mapStatus;
    }
}
