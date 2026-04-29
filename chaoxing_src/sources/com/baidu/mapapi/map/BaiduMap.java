package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.PointerIconCompat;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.HexagonMap;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapViewLayoutParams;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.bmsdk.p149ui.BaseUI;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comapi.map.C4985b;
import com.baidu.mapsdkplatform.comapi.map.C5000q;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.mapsdkplatform.comapi.map.EnumC4987d;
import com.baidu.mapsdkplatform.comapi.map.EnumC5001r;
import com.baidu.mapsdkplatform.comapi.map.InterfaceC4991h;
import com.baidu.mapsdkplatform.comapi.map.InterfaceC5006w;
import com.baidu.mapsdkplatform.comapi.map.p153z.C5011c;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmArc;
import com.baidu.platform.comapi.bmsdk.BmBaseLine;
import com.baidu.platform.comapi.bmsdk.BmBaseMarker;
import com.baidu.platform.comapi.bmsdk.BmCircle;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGround;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmMultiPoint;
import com.baidu.platform.comapi.bmsdk.BmPolygon;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.InterfaceC5148c;
import com.baidu.platform.comapi.bmsdk.p189ui.BmBaseUI;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.InterfaceC5188c;
import com.baidu.platform.comapi.map.InterfaceC5223w;
import com.baidu.platform.comapi.map.InterfaceC5224x;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.fanzhou.util.C26097c;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BaiduMap {
    public static final int MAP_TYPE_NONE = 3;
    public static final int MAP_TYPE_NORMAL = 1;
    public static final int MAP_TYPE_SATELLITE = 2;
    public static final float REAL_MAX_ZOOM_LEVEL = 22.0f;
    public static final float REAL_MIN_ZOOM_LEVEL = 4.0f;

    /* renamed from: a */
    private static final String f12442a = "BaiduMap";

    /* renamed from: b */
    private static volatile boolean f12443b = false;

    /* renamed from: c */
    private static volatile boolean f12444c = false;
    public static int mapStatusReason = 256;

    /* renamed from: J */
    private OnMarkerDragListener f12454J;

    /* renamed from: K */
    private OnMyLocationClickListener f12455K;

    /* renamed from: L */
    private SnapshotReadyCallback f12456L;

    /* renamed from: M */
    private Building3DListener f12457M;

    /* renamed from: N */
    private CopyOnWriteArrayList<Building> f12458N;

    /* renamed from: O */
    private OnMapDrawFrameCallback f12459O;

    /* renamed from: P */
    private OnBaseIndoorMapListener f12460P;

    /* renamed from: Q */
    private OnMapRenderValidDataListener f12461Q;

    /* renamed from: R */
    private OnHeatMapDrawFrameCallBack f12462R;

    /* renamed from: S */
    private OnSynchronizationListener f12463S;

    /* renamed from: T */
    private TileOverlay f12464T;

    /* renamed from: U */
    private HeatMap f12465U;

    /* renamed from: V */
    private HexagonMap f12466V;

    /* renamed from: Z */
    private Map<String, InfoWindow> f12470Z;

    /* renamed from: a0 */
    private Map<InfoWindow, Marker> f12471a0;

    /* renamed from: b0 */
    private Marker f12472b0;

    /* renamed from: c0 */
    private MyLocationData f12473c0;

    /* renamed from: d */
    private Projection f12474d;

    /* renamed from: d0 */
    private MyLocationConfiguration f12475d0;

    /* renamed from: e */
    private UiSettings f12476e;

    /* renamed from: e0 */
    private OnLocationModeChangeListener f12477e0;

    /* renamed from: f */
    private MapSurfaceView f12478f;

    /* renamed from: f0 */
    MapView f12479f0;

    /* renamed from: g */
    private MapTextureView f12480g;

    /* renamed from: g0 */
    TextureMapView f12481g0;

    /* renamed from: h */
    private C4985b f12482h;

    /* renamed from: h0 */
    WearMapView f12483h0;

    /* renamed from: i0 */
    EnumC5001r f12485i0;

    /* renamed from: j */
    private List<Overlay> f12486j;

    /* renamed from: j0 */
    private boolean f12487j0;

    /* renamed from: k */
    private List<Marker> f12488k;

    /* renamed from: k0 */
    private boolean f12489k0;

    /* renamed from: l */
    private List<Marker> f12490l;

    /* renamed from: l0 */
    private boolean f12491l0;

    /* renamed from: m */
    private List<InfoWindow> f12492m;

    /* renamed from: m0 */
    private boolean f12493m0;

    /* renamed from: n */
    private Overlay.InterfaceC4862a f12494n;

    /* renamed from: n0 */
    private Point f12495n0;

    /* renamed from: o */
    private BaseUI.onBaseUIListener f12496o;

    /* renamed from: p */
    private HexagonMap.InterfaceC4852b f12498p;

    /* renamed from: q */
    private InfoWindow.InterfaceC4853a f12500q;

    /* renamed from: q0 */
    private C5011c f12501q0;

    /* renamed from: r */
    private InfoWindowAdapter f12502r;

    /* renamed from: s */
    private OnMapStatusChangeListener f12503s;

    /* renamed from: t */
    private OnMapTouchListener f12504t;

    /* renamed from: u */
    private onMapGestureListener f12505u;

    /* renamed from: v */
    private OnMapClickListener f12506v;

    /* renamed from: w */
    private OnMapLoadedCallback f12507w;

    /* renamed from: x */
    private OnMapRenderCallback f12508x;

    /* renamed from: y */
    private OnMapDoubleClickListener f12509y;

    /* renamed from: z */
    private OnMapLongClickListener f12510z;

    /* renamed from: A */
    private CopyOnWriteArrayList<OnMarkerClickListener> f12445A = new CopyOnWriteArrayList<>();

    /* renamed from: B */
    private CopyOnWriteArrayList<OnMarkerWithBaseUIClickListener> f12446B = new CopyOnWriteArrayList<>();

    /* renamed from: C */
    private CopyOnWriteArrayList<OnPolylineClickListener> f12447C = new CopyOnWriteArrayList<>();

    /* renamed from: D */
    private CopyOnWriteArrayList<OnMultiPointClickListener> f12448D = new CopyOnWriteArrayList<>();

    /* renamed from: E */
    private CopyOnWriteArrayList<OnCircleClickListener> f12449E = new CopyOnWriteArrayList<>();

    /* renamed from: F */
    private CopyOnWriteArrayList<OnPolygonClickListener> f12450F = new CopyOnWriteArrayList<>();

    /* renamed from: G */
    private CopyOnWriteArrayList<OnGroundOverlayClickListener> f12451G = new CopyOnWriteArrayList<>();

    /* renamed from: H */
    private CopyOnWriteArrayList<OnTextClickListener> f12452H = new CopyOnWriteArrayList<>();

    /* renamed from: I */
    private CopyOnWriteArrayList<OnArcClickListener> f12453I = new CopyOnWriteArrayList<>();

    /* renamed from: W */
    private Lock f12467W = new ReentrantLock();

    /* renamed from: X */
    private Lock f12468X = new ReentrantLock();

    /* renamed from: Y */
    private Lock f12469Y = new ReentrantLock();

    /* renamed from: o0 */
    private volatile boolean f12497o0 = false;

    /* renamed from: p0 */
    private boolean f12499p0 = false;

    /* renamed from: i */
    private BmLayer f12484i = new BmLayer(true);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnArcClickListener {
        boolean onArcClick(Arc arc);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnBaseIndoorMapListener {
        void onBaseIndoorMapMode(boolean z11, MapBaseIndoorMapInfo mapBaseIndoorMapInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnCircleClickListener {
        boolean onCircleClick(Circle circle);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnGroundOverlayClickListener {
        boolean onGroundOverlayClick(GroundOverlay groundOverlay);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnHeatMapDrawFrameCallBack {
        void frameIndex(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnLocationModeChangeListener {
        void onLocationModeChange(MyLocationConfiguration.LocationMode locationMode);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapClickListener {
        void onMapClick(LatLng latLng);

        void onMapPoiClick(MapPoi mapPoi);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapDoubleClickListener {
        void onMapDoubleClick(LatLng latLng);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapDrawFrameCallback {
        void onMapDrawFrame(MapStatus mapStatus);

        @Deprecated
        void onMapDrawFrame(GL10 gl10, MapStatus mapStatus);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapLoadedCallback {
        void onMapLoaded();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng latLng);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapRenderCallback {
        void onMapRenderFinished();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapRenderValidDataListener {
        void onMapRenderValidData(boolean z11, int i11, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapStatusChangeListener {
        public static final int REASON_API_ANIMATION = 2;
        public static final int REASON_DEVELOPER_ANIMATION = 3;
        public static final int REASON_GESTURE = 1;

        void onMapStatusChange(MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMapTouchListener {
        void onTouch(MotionEvent motionEvent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker marker);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker marker);

        void onMarkerDragEnd(Marker marker);

        void onMarkerDragStart(Marker marker);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMarkerWithBaseUIClickListener {
        void onMarkerClick(Marker marker);

        void onMarkerClick(Marker marker, BaseUI baseUI);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMultiPointClickListener {
        boolean onMultiPointClick(MultiPoint multiPoint, MultiPointItem multiPointItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnMyLocationClickListener {
        boolean onMyLocationClick();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnPolygonClickListener {
        boolean onPolygonClick(Polygon polygon);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnPolylineClickListener {
        boolean onPolylineClick(Polyline polyline);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnSynchronizationListener {
        void onMapStatusChangeReason(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnTextClickListener {
        boolean onTextClick(Text text);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap bitmap);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$a */
    public class C4834a implements InterfaceC5188c {
        public C4834a() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5188c
        /* renamed from: a */
        public void mo14295a(Bitmap bitmap) {
            BaiduMap.this.f12456L.onSnapshotReady(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$b */
    public class C4835b implements InterfaceC5188c {
        public C4835b() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5188c
        /* renamed from: a */
        public void mo14295a(Bitmap bitmap) {
            BaiduMap.this.f12456L.onSnapshotReady(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$c */
    public class C4836c implements InterfaceC5188c {
        public C4836c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5188c
        /* renamed from: a */
        public void mo14295a(Bitmap bitmap) {
            BaiduMap.this.f12456L.onSnapshotReady(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$d */
    public class C4837d implements InterfaceC5188c {
        public C4837d() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5188c
        /* renamed from: a */
        public void mo14295a(Bitmap bitmap) {
            BaiduMap.this.f12456L.onSnapshotReady(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$f */
    public class C4839f implements InterfaceC5148c {
        @Override // com.baidu.platform.comapi.bmsdk.InterfaceC5148c
        /* renamed from: a */
        public void mo14296a(BmDrawItem bmDrawItem) {
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            if (bmDrawItem instanceof BmArc) {
                BmArc bmArc = (BmArc) bmDrawItem;
                Iterator it = BaiduMap.this.f12453I.iterator();
                while (it.hasNext()) {
                    ((OnArcClickListener) it.next()).onArcClick(bmArc.m16055c());
                }
                return;
            }
            if (bmDrawItem instanceof BmBaseLine) {
                BmBaseLine bmBaseLine = (BmBaseLine) bmDrawItem;
                Iterator it2 = BaiduMap.this.f12447C.iterator();
                while (it2.hasNext()) {
                    ((OnPolylineClickListener) it2.next()).onPolylineClick(bmBaseLine.m16061c());
                }
                return;
            }
            if (bmDrawItem instanceof BmCircle) {
                BmCircle bmCircle = (BmCircle) bmDrawItem;
                bmCircle.m16106e().f12572q = (int) bmCircle.m16107a();
                Iterator it3 = BaiduMap.this.f12449E.iterator();
                while (it3.hasNext()) {
                    ((OnCircleClickListener) it3.next()).onCircleClick(bmCircle.m16106e());
                }
                return;
            }
            if (bmDrawItem instanceof BmPolygon) {
                BmPolygon bmPolygon = (BmPolygon) bmDrawItem;
                bmPolygon.m16165d().f12994w = (int) bmPolygon.m16107a();
                Iterator it4 = BaiduMap.this.f12450F.iterator();
                while (it4.hasNext()) {
                    ((OnPolygonClickListener) it4.next()).onPolygonClick(bmPolygon.m16165d());
                }
                return;
            }
            if (bmDrawItem instanceof BmIconMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                String name = bmIconMarker.getName();
                Set<String> setKeySet = BaiduMap.this.f12470Z.keySet();
                if (setKeySet.isEmpty() || !setKeySet.contains(name)) {
                    Iterator it5 = BaiduMap.this.f12445A.iterator();
                    while (it5.hasNext()) {
                        ((OnMarkerClickListener) it5.next()).onMarkerClick(bmIconMarker.m16136c());
                    }
                    Iterator it6 = BaiduMap.this.f12446B.iterator();
                    while (it6.hasNext()) {
                        ((OnMarkerWithBaseUIClickListener) it6.next()).onMarkerClick(bmIconMarker.m16136c());
                    }
                    return;
                }
                for (String str : setKeySet) {
                    if (str != null && str.equals(name)) {
                        InfoWindow infoWindow = (InfoWindow) BaiduMap.this.f12470Z.get(str);
                        if (infoWindow == null || (onInfoWindowClickListener = infoWindow.f12741e) == null) {
                            return;
                        }
                        onInfoWindowClickListener.onInfoWindowClick();
                        return;
                    }
                }
                return;
            }
            if (bmDrawItem instanceof BmTextMarker) {
                BmTextMarker bmTextMarker = (BmTextMarker) bmDrawItem;
                Iterator it7 = BaiduMap.this.f12452H.iterator();
                while (it7.hasNext()) {
                    ((OnTextClickListener) it7.next()).onTextClick(bmTextMarker.m16186c());
                }
                return;
            }
            if (bmDrawItem instanceof BmGround) {
                BmGround bmGround = (BmGround) bmDrawItem;
                Iterator it8 = BaiduMap.this.f12451G.iterator();
                while (it8.hasNext()) {
                    ((OnGroundOverlayClickListener) it8.next()).onGroundOverlayClick(bmGround.m16132c());
                }
                return;
            }
            if (!(bmDrawItem instanceof BmPrism) && (bmDrawItem instanceof BmMultiPoint)) {
                BmMultiPoint bmMultiPoint = (BmMultiPoint) bmDrawItem;
                int iM16157d = bmMultiPoint.m16157d();
                MultiPoint multiPointM16159e = bmMultiPoint.m16159e();
                if (multiPointM16159e == null) {
                    return;
                }
                Iterator it9 = BaiduMap.this.f12448D.iterator();
                while (it9.hasNext()) {
                    ((OnMultiPointClickListener) it9.next()).onMultiPointClick(bmMultiPoint.m16159e(), multiPointM16159e.getMultiPointItem(iM16157d));
                }
            }
        }

        public C4839f() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.InterfaceC5148c
        /* renamed from: a */
        public void mo14297a(BmDrawItem bmDrawItem, BmBaseUI bmBaseUI) {
            if (bmDrawItem instanceof BmBaseMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                Iterator it = BaiduMap.this.f12446B.iterator();
                while (it.hasNext()) {
                    OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener = (OnMarkerWithBaseUIClickListener) it.next();
                    if (bmIconMarker.m16136c() != null && bmBaseUI != null && bmBaseUI.m16220a() != null) {
                        onMarkerWithBaseUIClickListener.onMarkerClick(bmIconMarker.m16136c(), bmBaseUI.m16220a());
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$g */
    public class C4840g implements BaseUI.onBaseUIListener {
        public C4840g() {
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIRemove(BaseUI baseUI) {
            if (BaiduMap.this.f12484i != null) {
                BaiduMap.this.f12484i.m16146b();
            }
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIUpdate(BaseUI baseUI) {
            if (BaiduMap.this.f12484i != null) {
                BaiduMap.this.f12484i.m16146b();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$h */
    public class C4841h implements HexagonMap.InterfaceC4852b {
        @Override // com.baidu.mapapi.map.HexagonMap.InterfaceC4852b
        /* renamed from: a */
        public void mo14298a(HexagonMap hexagonMap) {
            if (BaiduMap.this.f12482h == null || hexagonMap == null) {
                return;
            }
            BaiduMap.this.f12468X.lock();
            if (BaiduMap.this.f12466V != null && hexagonMap == BaiduMap.this.f12466V) {
                BaiduMap.this.f12482h.m14997f();
                BaiduMap.this.f12466V = null;
                BaiduMap.this.f12482h.m15015l(false);
            }
            BaiduMap.this.f12468X.unlock();
        }

        public C4841h() {
        }

        @Override // com.baidu.mapapi.map.HexagonMap.InterfaceC4852b
        /* renamed from: a */
        public void mo14299a(HexagonMap hexagonMap, boolean z11) {
            if (BaiduMap.this.f12482h == null || hexagonMap == null) {
                return;
            }
            BaiduMap.this.f12468X.lock();
            BaiduMap.this.f12482h.m15017m(z11);
            BaiduMap.this.f12468X.unlock();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$i */
    public class C4842i implements Overlay.InterfaceC4862a {
        public C4842i() {
        }

        @Override // com.baidu.mapapi.map.Overlay.InterfaceC4862a
        /* renamed from: a */
        public void mo14300a(Overlay overlay) {
            if (BaiduMap.this.f12497o0) {
                return;
            }
            if (overlay != null && BaiduMap.this.f12486j.contains(overlay)) {
                Bundle bundleMo14462a = overlay.mo14462a();
                if (BaiduMap.this.f12482h != null) {
                    BaiduMap.this.f12482h.m15005i(bundleMo14462a);
                }
                BaiduMap.this.f12486j.remove(overlay);
            }
            if (overlay != null && BaiduMap.this.f12490l.contains(overlay)) {
                BaiduMap.this.f12490l.remove(overlay);
            }
            if (overlay != null && BaiduMap.this.f12458N.contains(overlay)) {
                BaiduMap.this.f12458N.remove(overlay);
            }
            if (overlay == null || !BaiduMap.this.f12488k.contains(overlay)) {
                return;
            }
            Marker marker = (Marker) overlay;
            if (marker.f12853G != null) {
                BaiduMap.this.f12488k.remove(marker);
                if (BaiduMap.this.f12488k.size() != 0 || BaiduMap.this.f12482h == null) {
                    return;
                }
                BaiduMap.this.f12482h.m15025q(false);
            }
        }

        @Override // com.baidu.mapapi.map.Overlay.InterfaceC4862a
        /* renamed from: b */
        public boolean mo14301b(Overlay overlay) {
            return (BaiduMap.this.f12486j == null || BaiduMap.this.f12486j.contains(overlay)) ? false : true;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00a4 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d1  */
        @Override // com.baidu.mapapi.map.Overlay.InterfaceC4862a
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo14302c(Overlay overlay) {
            if (BaiduMap.this.f12497o0) {
                return;
            }
            if (overlay != null && BaiduMap.this.f12486j.contains(overlay)) {
                if (overlay instanceof Marker) {
                    Marker marker = (Marker) overlay;
                    boolean z11 = true;
                    if (marker.f12870h != null) {
                        ArrayList<BitmapDescriptor> arrayList = marker.f12853G;
                        if (arrayList != null && arrayList.size() > 1) {
                            Bundle bundle = new Bundle();
                            if (BaiduMap.this.f12482h != null && !BaiduMap.this.f12497o0) {
                                marker.remove();
                                marker.f12853G.clear();
                                BaiduMap.this.f12482h.m14990d(overlay.mo14229a(bundle));
                                BaiduMap.this.f12486j.add(overlay);
                            }
                            if (BaiduMap.this.f12482h != null && !z11 && !BaiduMap.this.f12497o0) {
                                if (OverlayUtil.isOverlayUpgrade()) {
                                    BaiduMap.this.f12482h.m15014l(overlay.mo14229a(new Bundle()));
                                } else if (overlay instanceof Polyline) {
                                    BaiduMap.this.m14267c(overlay);
                                } else {
                                    BaiduMap.this.f12482h.m15014l(overlay.mo14229a(new Bundle()));
                                }
                            }
                        }
                    } else {
                        ArrayList<BitmapDescriptor> arrayList2 = marker.f12853G;
                        if (arrayList2 != null && arrayList2.size() != 0) {
                            if (BaiduMap.this.f12488k.contains(marker)) {
                                BaiduMap.this.f12488k.remove(marker);
                            }
                            BaiduMap.this.f12488k.add(marker);
                            if (BaiduMap.this.f12482h != null) {
                                BaiduMap.this.f12482h.m15025q(true);
                            }
                        }
                    }
                    z11 = false;
                    if (BaiduMap.this.f12482h != null) {
                        if (OverlayUtil.isOverlayUpgrade()) {
                        }
                    }
                } else {
                    z11 = false;
                    if (BaiduMap.this.f12482h != null) {
                    }
                }
            }
            if (BaiduMap.this.f12490l.contains(overlay)) {
                BaiduMap.this.f12490l.remove(overlay);
            }
            if (BaiduMap.this.f12458N.contains(overlay)) {
                BaiduMap.this.f12458N.remove(overlay);
            }
            if (overlay instanceof Marker) {
                BaiduMap.this.f12490l.add((Marker) overlay);
            }
            if (overlay instanceof Building) {
                BaiduMap.this.f12458N.add((Building) overlay);
            }
        }

        @Override // com.baidu.mapapi.map.Overlay.InterfaceC4862a
        /* renamed from: d */
        public LatLngBounds mo14303d(Overlay overlay) {
            if (BaiduMap.this.f12482h == null || overlay == null) {
                return null;
            }
            Bundle bundle = new Bundle();
            overlay.mo14229a(bundle);
            return BaiduMap.this.f12482h.m14996f(bundle);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$j */
    public class C4843j implements InfoWindow.InterfaceC4853a {
        public C4843j() {
        }

        @Override // com.baidu.mapapi.map.InfoWindow.InterfaceC4853a
        /* renamed from: a */
        public void mo14304a(InfoWindow infoWindow) {
            BaiduMap.this.hideInfoWindow(infoWindow);
        }

        @Override // com.baidu.mapapi.map.InfoWindow.InterfaceC4853a
        /* renamed from: b */
        public void mo14305b(InfoWindow infoWindow) throws NoSuchAlgorithmException {
            BaiduMap.this.m14264b(infoWindow);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$k */
    public class C4844k implements InterfaceC5224x {
        @Override // com.baidu.platform.comapi.map.InterfaceC5224x
        /* renamed from: a */
        public void mo14306a(int i11) {
            for (int i12 = 0; i12 < BaiduMap.this.f12458N.size(); i12++) {
                if (((Building) BaiduMap.this.f12458N.get(i12)).getBuildingId() == i11) {
                    BaiduMap.this.f12457M.onBuildingFloorAnimationStop((Building) BaiduMap.this.f12458N.get(i12));
                }
            }
        }

        public C4844k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$l */
    public class C4845l implements InterfaceC5223w {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.baidu.mapapi.map.BaiduMap$l$a */
        public class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ InfoWindow f12524a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(InfoWindow infoWindow) {
                this.f12524a = infoWindow;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.f12524a.f12739c.setLayoutParams(new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(this.f12524a.f12740d).yOffset(this.f12524a.f12743g).build());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14309a(C5002s c5002s) {
            int i11 = BaiduMap.mapStatusReason;
            int i12 = (i11 & 256) == 256 ? 3 : (i11 & 16) == 16 ? 2 : 1;
            if (BaiduMap.this.f12503s != null) {
                MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
                BaiduMap.this.f12503s.onMapStatusChangeStart(mapStatusM14401a);
                BaiduMap.this.f12503s.onMapStatusChangeStart(mapStatusM14401a, i12);
            }
            if (BaiduMap.this.f12463S != null) {
                BaiduMap.this.f12463S.onMapStatusChangeReason(i12);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14320b(C5002s c5002s) {
            MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
            if (BaiduMap.this.f12503s != null) {
                BaiduMap.this.f12503s.onMapStatusChangeFinish(mapStatusM14401a);
            }
            if (BaiduMap.this.f12505u != null) {
                BaiduMap.this.f12505u.onMapStatusChangeFinish(mapStatusM14401a);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public void mo14324c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: d */
        public boolean mo14330d(Point point, Point point2, C5002s c5002s) {
            MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
            if (BaiduMap.this.f12505u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f12505u.onMapKneading(point, point2, mapStatusM14401a);
        }

        public C4845l() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public void mo14325c(C5002s c5002s) {
            if (BaiduMap.this.f12503s != null) {
                BaiduMap.this.f12503s.onMapStatusChange(MapStatus.m14401a(c5002s));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: e */
        public void mo14331e(GeoPoint geoPoint) {
            if (BaiduMap.this.f12510z != null) {
                BaiduMap.this.f12510z.onMapLongClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: f */
        public void mo14332f(GeoPoint geoPoint) {
            if (BaiduMap.this.f12472b0 == null || !BaiduMap.this.f12472b0.f12879q) {
                return;
            }
            BaiduMap.this.f12472b0.setPosition(BaiduMap.this.f12474d.fromScreenLocation(new Point(BaiduMap.this.f12474d.toScreenLocation(CoordUtil.mc2ll(geoPoint)).x, r3.y - 60)));
            if (BaiduMap.this.f12454J != null && BaiduMap.this.f12472b0.f12879q) {
                BaiduMap.this.f12454J.onMarkerDragEnd(BaiduMap.this.f12472b0);
            }
            BaiduMap.this.f12472b0 = null;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: g */
        public void mo14333g(GeoPoint geoPoint) {
            if (BaiduMap.this.f12472b0 == null || !BaiduMap.this.f12472b0.f12879q) {
                return;
            }
            BaiduMap.this.f12472b0.setPosition(BaiduMap.this.f12474d.fromScreenLocation(new Point(BaiduMap.this.f12474d.toScreenLocation(CoordUtil.mc2ll(geoPoint)).x, r3.y - 60)));
            if (BaiduMap.this.f12454J == null || !BaiduMap.this.f12472b0.f12879q) {
                return;
            }
            BaiduMap.this.f12454J.onMarkerDrag(BaiduMap.this.f12472b0);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public boolean mo14327c(Point point, Point point2, C5002s c5002s) {
            MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
            if (BaiduMap.this.f12505u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f12505u.onMapScroll(point, point2, mapStatusM14401a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: d */
        public void mo14328d() {
            BaiduMap baiduMap = BaiduMap.this;
            baiduMap.f12474d = new Projection(baiduMap.f12482h);
            BaiduMap.this.f12493m0 = true;
            if (BaiduMap.this.f12507w != null) {
                BaiduMap.this.f12507w.onMapLoaded();
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public boolean mo14323b(Point point, Point point2, C5002s c5002s) {
            MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
            if (BaiduMap.this.f12505u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f12505u.onMapTwoClick(point, point2, mapStatusM14401a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14308a(MotionEvent motionEvent) {
            if (BaiduMap.this.f12504t != null) {
                BaiduMap.this.f12504t.onTouch(motionEvent);
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public void mo14326c(GeoPoint geoPoint) {
            if (BaiduMap.this.f12506v != null) {
                BaiduMap.this.f12506v.onMapClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: d */
        public void mo14329d(GeoPoint geoPoint) {
            if (BaiduMap.this.f12472b0 == null || !BaiduMap.this.f12472b0.f12879q) {
                return;
            }
            BaiduMap.this.f12472b0.setPosition(BaiduMap.this.f12474d.fromScreenLocation(new Point(BaiduMap.this.f12474d.toScreenLocation(CoordUtil.mc2ll(geoPoint)).x, r3.y - 60)));
            if (BaiduMap.this.f12454J == null || !BaiduMap.this.f12472b0.f12879q) {
                return;
            }
            BaiduMap.this.f12454J.onMarkerDrag(BaiduMap.this.f12472b0);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14314a(Point point, Point point2, C5002s c5002s) {
            MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
            if (BaiduMap.this.f12505u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f12505u.onMapOverLooking(point, point2, mapStatusM14401a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14321b(GeoPoint geoPoint) {
            if (BaiduMap.this.f12509y != null) {
                LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
                BaiduMap.mapStatusReason |= 1;
                BaiduMap.this.f12509y.onMapDoubleClick(latLngMc2ll);
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14316a(MotionEvent motionEvent, float f11, float f12, C5002s c5002s) {
            MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
            if (BaiduMap.this.f12505u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f12505u.onMapFling(motionEvent, f11, f12, mapStatusM14401a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14319b() {
            if (BaiduMap.this.f12508x != null) {
                BaiduMap.this.f12508x.onMapRenderFinished();
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14322b(String str) {
            JSONObject jSONObjectOptJSONObject;
            String strOptString;
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            C5002s c5002sM15036w;
            try {
                JSONObject jSONObject = new JSONObject(str);
                GeoPoint geoPointM14946a = BaiduMap.this.f12482h.m14946a(jSONObject.optInt("px"), jSONObject.optInt("py"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                int iOptInt = -1;
                if (jSONArrayOptJSONArray != null) {
                    jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                    if (jSONObjectOptJSONObject != null) {
                        iOptInt = jSONObjectOptJSONObject.optInt("ty");
                    }
                } else {
                    jSONObjectOptJSONObject = null;
                }
                if (iOptInt == 17) {
                    if (BaiduMap.this.f12506v != null) {
                        MapPoi mapPoi = new MapPoi();
                        mapPoi.m14400a(jSONObjectOptJSONObject);
                        BaiduMap.this.f12506v.onMapPoiClick(mapPoi);
                        return;
                    }
                    return;
                }
                if (iOptInt == 18) {
                    if (BaiduMap.this.f12455K != null) {
                        BaiduMap.this.f12455K.onMyLocationClick();
                        return;
                    } else {
                        mo14326c(geoPointM14946a);
                        return;
                    }
                }
                if (iOptInt == 19) {
                    if (BaiduMap.this.f12482h != null && (c5002sM15036w = BaiduMap.this.f12482h.m15036w()) != null) {
                        c5002sM15036w.f14118c = 0;
                        c5002sM15036w.f14117b = 0;
                        BaiduMap.mapStatusReason |= 16;
                        BaiduMap.this.f12482h.m14961a(c5002sM15036w, 300);
                        return;
                    }
                    return;
                }
                if (iOptInt == 90909) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("marker_id") : "";
                    Set<String> setKeySet = BaiduMap.this.f12470Z.keySet();
                    if (setKeySet.isEmpty() || !setKeySet.contains(strOptString)) {
                        for (Overlay overlay : BaiduMap.this.f12486j) {
                            if ((overlay instanceof Marker) && overlay.f12966a.equals(strOptString)) {
                                if (!BaiduMap.this.f12445A.isEmpty()) {
                                    Iterator it = BaiduMap.this.f12445A.iterator();
                                    while (it.hasNext()) {
                                        ((OnMarkerClickListener) it.next()).onMarkerClick((Marker) overlay);
                                    }
                                    return;
                                }
                                mo14326c(geoPointM14946a);
                            }
                        }
                        return;
                    }
                    for (String str2 : setKeySet) {
                        if (str2 != null && str2.equals(strOptString)) {
                            InfoWindow infoWindow = (InfoWindow) BaiduMap.this.f12470Z.get(str2);
                            if (infoWindow != null && (onInfoWindowClickListener = infoWindow.f12741e) != null) {
                                onInfoWindowClickListener.onInfoWindowClick();
                                return;
                            } else {
                                mo14326c(geoPointM14946a);
                                return;
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90910) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("polyline_id") : "";
                    for (Overlay overlay2 : BaiduMap.this.f12486j) {
                        if ((overlay2 instanceof Polyline) && overlay2.f12966a.equals(strOptString)) {
                            if (!BaiduMap.this.f12447C.isEmpty()) {
                                Iterator it2 = BaiduMap.this.f12447C.iterator();
                                while (it2.hasNext()) {
                                    ((OnPolylineClickListener) it2.next()).onPolylineClick((Polyline) overlay2);
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90911) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("multipoint_id") : "";
                    for (Overlay overlay3 : BaiduMap.this.f12486j) {
                        if ((overlay3 instanceof MultiPoint) && overlay3.f12966a.equals(strOptString)) {
                            if (!BaiduMap.this.f12448D.isEmpty()) {
                                Iterator it3 = BaiduMap.this.f12448D.iterator();
                                while (it3.hasNext()) {
                                    OnMultiPointClickListener onMultiPointClickListener = (OnMultiPointClickListener) it3.next();
                                    MultiPoint multiPoint = (MultiPoint) overlay3;
                                    List<MultiPointItem> multiPointItems = multiPoint.getMultiPointItems();
                                    if (jSONObjectOptJSONObject != null) {
                                        int iOptInt2 = jSONObjectOptJSONObject.optInt("multipoint_index");
                                        if (multiPointItems != null && iOptInt2 >= 0 && multiPointItems.size() > iOptInt2) {
                                            onMultiPointClickListener.onMultiPointClick(multiPoint, multiPointItems.get(iOptInt2));
                                        }
                                    }
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90912) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay4 : BaiduMap.this.f12486j) {
                        if ((overlay4 instanceof Polygon) && overlay4.f12966a.equals(strOptString)) {
                            if (!BaiduMap.this.f12450F.isEmpty()) {
                                Iterator it4 = BaiduMap.this.f12450F.iterator();
                                while (it4.hasNext()) {
                                    OnPolygonClickListener onPolygonClickListener = (OnPolygonClickListener) it4.next();
                                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("hole_clicked_index")) {
                                        ((Polygon) overlay4).f12994w = jSONObjectOptJSONObject.optInt("hole_clicked_index");
                                    }
                                    onPolygonClickListener.onPolygonClick((Polygon) overlay4);
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90914) {
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("overlay_id");
                        for (Overlay overlay5 : BaiduMap.this.f12486j) {
                            if ((overlay5 instanceof Circle) && overlay5.f12966a.equals(strOptString2)) {
                                if (!BaiduMap.this.f12449E.isEmpty()) {
                                    Iterator it5 = BaiduMap.this.f12449E.iterator();
                                    while (it5.hasNext()) {
                                        OnCircleClickListener onCircleClickListener = (OnCircleClickListener) it5.next();
                                        if (jSONObjectOptJSONObject.has("hole_clicked_index")) {
                                            ((Circle) overlay5).f12572q = jSONObjectOptJSONObject.optInt("hole_clicked_index");
                                        }
                                        onCircleClickListener.onCircleClick((Circle) overlay5);
                                    }
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (iOptInt == 90915) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay6 : BaiduMap.this.f12486j) {
                        if ((overlay6 instanceof GroundOverlay) && overlay6.f12966a.equals(strOptString)) {
                            if (!BaiduMap.this.f12451G.isEmpty()) {
                                Iterator it6 = BaiduMap.this.f12451G.iterator();
                                while (it6.hasNext()) {
                                    ((OnGroundOverlayClickListener) it6.next()).onGroundOverlayClick((GroundOverlay) overlay6);
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90916) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay7 : BaiduMap.this.f12486j) {
                        if ((overlay7 instanceof Text) && overlay7.f12966a.equals(strOptString)) {
                            if (!BaiduMap.this.f12452H.isEmpty()) {
                                Iterator it7 = BaiduMap.this.f12452H.iterator();
                                while (it7.hasNext()) {
                                    ((OnTextClickListener) it7.next()).onTextClick((Text) overlay7);
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90917) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay8 : BaiduMap.this.f12486j) {
                        if ((overlay8 instanceof Arc) && overlay8.f12966a.equals(strOptString)) {
                            if (!BaiduMap.this.f12453I.isEmpty()) {
                                Iterator it8 = BaiduMap.this.f12453I.iterator();
                                while (it8.hasNext()) {
                                    ((OnArcClickListener) it8.next()).onArcClick((Arc) overlay8);
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90918) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay9 : BaiduMap.this.f12486j) {
                        if ((overlay9 instanceof Polyline) && overlay9.f12966a.equals(strOptString)) {
                            if (!BaiduMap.this.f12447C.isEmpty()) {
                                Iterator it9 = BaiduMap.this.f12447C.iterator();
                                while (it9.hasNext()) {
                                    ((OnPolylineClickListener) it9.next()).onPolylineClick((Polyline) overlay9);
                                }
                            } else {
                                mo14326c(geoPointM14946a);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14315a(Point point, C5002s c5002s) {
            MapStatus mapStatusM14401a = MapStatus.m14401a(c5002s);
            if (BaiduMap.this.f12505u == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.f12505u.onMapDoubleTouch(point, mapStatusM14401a);
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14317a(BmDrawItem bmDrawItem) {
            if (bmDrawItem == null) {
                return false;
            }
            Boolean bool = Boolean.FALSE;
            Iterator it = BaiduMap.this.f12486j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Overlay overlay = (Overlay) it.next();
                if ((overlay instanceof Marker) && overlay.getName().equals(bmDrawItem.getName())) {
                    Marker marker = (Marker) overlay;
                    if (marker.f12879q) {
                        BaiduMap.this.f12472b0 = marker;
                        BaiduMap.this.f12472b0.setPosition(BaiduMap.this.f12474d.fromScreenLocation(new Point(BaiduMap.this.f12474d.toScreenLocation(BaiduMap.this.f12472b0.f12869g).x, r6.y - 60)));
                        if (BaiduMap.this.f12454J != null) {
                            BaiduMap.this.f12454J.onMarkerDragStart(BaiduMap.this.f12472b0);
                        }
                        bool = Boolean.TRUE;
                    }
                }
            }
            return bool.booleanValue();
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14310a(GeoPoint geoPoint) {
            if (BaiduMap.this.f12472b0 == null || !BaiduMap.this.f12472b0.f12879q) {
                return;
            }
            BaiduMap.this.f12472b0.setPosition(BaiduMap.this.f12474d.fromScreenLocation(new Point(BaiduMap.this.f12474d.toScreenLocation(CoordUtil.mc2ll(geoPoint)).x, r3.y - 60)));
            if (BaiduMap.this.f12454J != null && BaiduMap.this.f12472b0.f12879q) {
                BaiduMap.this.f12454J.onMarkerDragEnd(BaiduMap.this.f12472b0);
            }
            BaiduMap.this.f12472b0 = null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
        
            r2 = (com.baidu.mapapi.map.Marker) r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
        
            if (r2.f12879q == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        
            r4.f12523a.f12472b0 = r2;
            r4.f12523a.f12472b0.setPosition(r4.f12523a.f12474d.fromScreenLocation(new android.graphics.Point(r4.f12523a.f12474d.toScreenLocation(r4.f12523a.f12472b0.f12869g).x, r5.y - 60)));
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
        
            if (r4.f12523a.f12454J == null) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00a5, code lost:
        
            r4.f12523a.f12454J.onMarkerDragStart(r4.f12523a.f12472b0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
        
            return true;
         */
        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo14318a(String str) {
            JSONObject jSONObjectOptJSONObject;
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("dataset");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt("ty") == 90909) {
                    String strOptString = jSONObjectOptJSONObject.optString("marker_id");
                    Set setKeySet = BaiduMap.this.f12470Z.keySet();
                    if (setKeySet.isEmpty() || !setKeySet.contains(strOptString)) {
                        Iterator it = BaiduMap.this.f12486j.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Overlay overlay = (Overlay) it.next();
                            if ((overlay instanceof Marker) && overlay.f12966a.equals(strOptString)) {
                                break;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14311a(GL10 gl10, C5002s c5002s) {
            View view;
            if (BaiduMap.this.f12470Z != null && !BaiduMap.this.f12470Z.values().isEmpty()) {
                for (InfoWindow infoWindow : BaiduMap.this.f12470Z.values()) {
                    if (infoWindow != null && (view = infoWindow.f12739c) != null) {
                        view.post(new a(infoWindow));
                    }
                }
            }
            if (BaiduMap.this.f12459O != null) {
                BaiduMap.this.f12459O.onMapDrawFrame(MapStatus.m14401a(c5002s));
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14312a(boolean z11) {
            if (BaiduMap.this.f12460P != null) {
                BaiduMap.this.f12460P.onBaseIndoorMapMode(z11, BaiduMap.this.getFocusedBaseIndoorMapInfo());
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14307a() {
            if (BaiduMap.this.f12482h != null) {
                BaiduMap.this.f12482h.m15025q(false);
            }
            BaiduMap.this.f12467W.lock();
            try {
                if (BaiduMap.this.f12465U != null) {
                    BaiduMap baiduMap = BaiduMap.this;
                    baiduMap.m14291a(baiduMap.f12465U);
                }
            } finally {
                BaiduMap.this.f12467W.unlock();
            }
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14313a(boolean z11, int i11) {
            if (BaiduMap.this.f12461Q != null) {
                BaiduMap.this.f12461Q.onMapRenderValidData(z11, i11, BaiduMap.this.m14253a(i11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$m */
    public class C4846m implements InterfaceC4991h {
        public C4846m() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.InterfaceC4991h
        /* renamed from: a */
        public Bundle mo14334a(int i11, int i12) {
            BaiduMap.this.f12467W.lock();
            try {
                if (BaiduMap.this.f12465U == null) {
                    BaiduMap.this.f12467W.unlock();
                    return null;
                }
                if (BaiduMap.this.f12462R != null) {
                    BaiduMap.this.f12462R.frameIndex(i11);
                }
                HeatMapData data = BaiduMap.this.f12465U.getData(i11, i12);
                if (data == null) {
                    BaiduMap.this.f12467W.unlock();
                    return null;
                }
                Bundle bundle = data.toBundle();
                BaiduMap.this.f12467W.unlock();
                return bundle;
            } catch (Throwable th2) {
                BaiduMap.this.f12467W.unlock();
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$n */
    public class C4847n implements InterfaceC5006w {
        public C4847n() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.InterfaceC5006w
        /* renamed from: a */
        public Bundle mo14335a(int i11, int i12, int i13, Context context) {
            BaiduMap.this.f12469Y.lock();
            try {
                if (BaiduMap.this.f12464T != null) {
                    Tile tileM14517a = BaiduMap.this.f12464T.m14517a(i11, i12, i13);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("mapLayerDataReq tile t == null = ");
                    sb2.append(tileM14517a == null);
                    Log.e("SDKTileLayer", sb2.toString());
                    if (tileM14517a != null) {
                        return tileM14517a.toBundle();
                    }
                }
                BaiduMap.this.f12469Y.unlock();
                return null;
            } finally {
                BaiduMap.this.f12469Y.unlock();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface onMapGestureListener {
        boolean onMapDoubleTouch(Point point, MapStatus mapStatus);

        boolean onMapFling(MotionEvent motionEvent, float f11, float f12, MapStatus mapStatus);

        boolean onMapKneading(Point point, Point point2, MapStatus mapStatus);

        boolean onMapOverLooking(Point point, Point point2, MapStatus mapStatus);

        boolean onMapScroll(Point point, Point point2, MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        boolean onMapTwoClick(Point point, Point point2, MapStatus mapStatus);
    }

    public BaiduMap(Context context, MapTextureView mapTextureView, C5000q c5000q) {
        this.f12480g = mapTextureView;
        C4985b c4985b = new C4985b(context, mapTextureView, c5000q, (String) null, 0);
        this.f12482h = c4985b;
        mapTextureView.setBaseMap(c4985b);
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f12480g.addBmLayer(this.f12484i);
            this.f12482h.m14963a(this.f12484i);
            this.f12484i.setLayerTag("DefaultBmLayer");
        }
        this.f12485i0 = EnumC5001r.TextureView;
        m14263b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m14253a(int i11) {
        if (i11 == 0) {
            return "数据请求成功";
        }
        switch (i11) {
            case 1004:
                return "网络连接错误";
            case 1005:
                return "请求发送错误";
            case 1006:
                return "响应数据读取失败";
            case 1007:
                return "返回响应数据过大，数据溢出";
            case 1008:
                return "当前网络类型有问题";
            case 1009:
                return "数据不一致";
            case 1010:
                return "请求取消";
            case 1011:
                return "网络超时错误";
            case 1012:
                return "网络连接超时";
            case 1013:
                return "网络发送超时";
            case 1014:
                return "网络接收超时";
            case PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW /* 1015 */:
                return "DNS解析错误";
            case 1016:
                return "DNS解析超时";
            case PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW /* 1017 */:
                return "网络写错误";
            case PointerIconCompat.TYPE_ZOOM_IN /* 1018 */:
                return "SSL握手错误";
            case 1019:
                return "SSL握手超时";
            default:
                return "";
        }
    }

    public final Overlay addOverlay(OverlayOptions overlayOptions) {
        Overlay overlay;
        if (overlayOptions == null || this.f12497o0 || (overlay = overlayOptions.getOverlay()) == null) {
            return null;
        }
        overlay.listener = this.f12494n;
        if (OverlayUtil.isOverlayUpgrade() && ((overlay instanceof Arc) || (overlay instanceof Circle) || (overlay instanceof Polygon) || (overlay instanceof Polyline) || (overlay instanceof Marker) || (overlay instanceof Text) || (overlay instanceof GroundOverlay) || (overlay instanceof MultiPoint) || (overlay instanceof Prism) || (overlay instanceof BM3DModel) || (overlay instanceof Track))) {
            m14250a(overlay);
            if (overlay instanceof Marker) {
                Marker marker = (Marker) overlay;
                marker.f12862P = this.f12500q;
                ArrayList<BitmapDescriptor> arrayList = marker.f12853G;
                if (arrayList != null && arrayList.size() != 0) {
                    this.f12488k.add(marker);
                    C4985b c4985b = this.f12482h;
                    if (c4985b != null) {
                        c4985b.m15025q(true);
                    }
                }
                this.f12490l.add(marker);
                InfoWindow infoWindow = marker.f12861O;
                if (infoWindow != null) {
                    showInfoWindow(infoWindow, false);
                }
                if (overlay instanceof Building) {
                    this.f12458N.add((Building) overlay);
                }
            }
            return overlay;
        }
        if (overlay instanceof Marker) {
            Marker marker2 = (Marker) overlay;
            marker2.f12862P = this.f12500q;
            ArrayList<BitmapDescriptor> arrayList2 = marker2.f12853G;
            if (arrayList2 != null && arrayList2.size() != 0) {
                this.f12488k.add(marker2);
                C4985b c4985b2 = this.f12482h;
                if (c4985b2 != null) {
                    c4985b2.m15025q(true);
                }
            }
            this.f12490l.add(marker2);
            InfoWindow infoWindow2 = marker2.f12861O;
            if (infoWindow2 != null) {
                showInfoWindow(infoWindow2, false);
            }
            if (overlay instanceof Building) {
                this.f12458N.add((Building) overlay);
            }
        }
        Bundle bundle = new Bundle();
        overlay.mo14229a(bundle);
        if (this.f12482h != null && !this.f12497o0) {
            this.f12482h.m14990d(bundle);
        }
        this.f12486j.add(overlay);
        return overlay;
    }

    public final List<Overlay> addOverlays(List<OverlayOptions> list) {
        int i11;
        if (list == null || this.f12497o0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        int i12 = size / 400;
        for (int i13 = 0; i13 < i12 + 1; i13++) {
            for (int i14 = 0; i14 < 400 && (i11 = (i13 * 400) + i14) < size; i14++) {
                if (this.f12497o0) {
                    return null;
                }
                OverlayOptions overlayOptions = list.get(i11);
                if (overlayOptions != null) {
                    Bundle bundle = new Bundle();
                    Overlay overlay = overlayOptions.getOverlay();
                    overlay.listener = this.f12494n;
                    boolean z11 = overlay instanceof Marker;
                    if (z11) {
                        Marker marker = (Marker) overlay;
                        marker.f12862P = this.f12500q;
                        InfoWindowAdapter infoWindowAdapter = this.f12502r;
                        if (infoWindowAdapter != null) {
                            marker.f12868V = infoWindowAdapter;
                        }
                        ArrayList<BitmapDescriptor> arrayList3 = marker.f12853G;
                        if (arrayList3 != null && arrayList3.size() != 0) {
                            this.f12488k.add(marker);
                            C4985b c4985b = this.f12482h;
                            if (c4985b != null) {
                                c4985b.m15025q(true);
                            }
                        }
                        this.f12490l.add(marker);
                    }
                    if (overlay instanceof Building) {
                        this.f12458N.add((Building) overlay);
                    }
                    this.f12486j.add(overlay);
                    arrayList.add(overlay);
                    if (!OverlayUtil.isOverlayUpgrade()) {
                        overlay.mo14229a(bundle);
                        C4985b c4985b2 = this.f12482h;
                        if (c4985b2 != null) {
                            c4985b2.m14985c(bundle);
                            this.f12482h.m14951a(bundle);
                        }
                        arrayList2.add(bundle);
                    } else if ((overlay instanceof Arc) || (overlay instanceof Circle) || (overlay instanceof Polygon) || (overlay instanceof Polyline) || z11 || (overlay instanceof Text)) {
                        m14250a(overlay);
                    } else {
                        overlay.mo14229a(bundle);
                        C4985b c4985b3 = this.f12482h;
                        if (c4985b3 != null) {
                            c4985b3.m14985c(bundle);
                            this.f12482h.m14951a(bundle);
                        }
                        arrayList2.add(bundle);
                    }
                }
            }
            if (this.f12482h != null && !arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                Bundle[] bundleArr = new Bundle[size2];
                for (int i15 = 0; i15 < size2; i15++) {
                    bundleArr[i15] = (Bundle) arrayList2.get(i15);
                }
                this.f12482h.m14970a(bundleArr);
            }
        }
        return arrayList;
    }

    public TileOverlay addTileLayer(TileOverlayOptions tileOverlayOptions) {
        if (tileOverlayOptions == null) {
            return null;
        }
        TileOverlay tileOverlay = this.f12464T;
        if (tileOverlay != null) {
            tileOverlay.m14519c();
            this.f12464T.f13190c = null;
        }
        HashMap map = new HashMap();
        map.put(ExifInterface.GPS_DIRECTION_TRUE, Integer.valueOf(tileOverlayOptions.datasource));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, ExifInterface.GPS_DIRECTION_TRUE, "0", map);
        C4985b c4985b = this.f12482h;
        if (c4985b == null || !c4985b.m14995e(tileOverlayOptions.m14521a())) {
            return null;
        }
        TileOverlay tileOverlayM14522a = tileOverlayOptions.m14522a(this);
        this.f12464T = tileOverlayM14522a;
        return tileOverlayM14522a;
    }

    public final TraceOverlay addTraceOverlay(TraceOptions traceOptions, TraceAnimationListener traceAnimationListener) {
        if (traceOptions == null) {
            return null;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "TO", "0", null);
        C5011c c5011c = this.f12501q0;
        if (c5011c == null || c5011c.m15155c()) {
            EnumC5001r enumC5001r = this.f12485i0;
            if (enumC5001r == EnumC5001r.GLSurfaceView) {
                this.f12501q0 = new C5011c(this.f12478f);
            } else {
                if (enumC5001r != EnumC5001r.TextureView) {
                    return null;
                }
                this.f12501q0 = new C5011c(this.f12480g);
            }
            this.f12501q0.m15154b();
        }
        this.f12501q0.m15153a(traceAnimationListener);
        return this.f12501q0.m15151a(traceOptions);
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate, int i11) {
        if (mapStatusUpdate == null || i11 < 0) {
            return;
        }
        C5002s c5002sM14252a = m14252a(mapStatusUpdate);
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        mapStatusReason |= 256;
        if (this.f12493m0) {
            c4985b.m14961a(c5002sM14252a, i11);
        } else {
            c4985b.m14960a(c5002sM14252a);
        }
    }

    public void hideInfoWindow() {
        View view;
        MapView mapView;
        Collection<InfoWindow> collectionValues = this.f12470Z.values();
        if (!collectionValues.isEmpty()) {
            for (InfoWindow infoWindow : collectionValues) {
                if (infoWindow != null && (view = infoWindow.f12739c) != null) {
                    int i11 = C4838e.f12516b[this.f12485i0.ordinal()];
                    if (i11 == 1) {
                        TextureMapView textureMapView = this.f12481g0;
                        if (textureMapView != null) {
                            textureMapView.removeView(view);
                        }
                    } else if (i11 == 2 && (mapView = this.f12479f0) != null) {
                        mapView.removeView(view);
                    }
                }
            }
        }
        for (Overlay overlay : this.f12486j) {
            Set<String> setKeySet = this.f12470Z.keySet();
            String str = overlay.f12966a;
            if ((overlay instanceof Marker) && !setKeySet.isEmpty() && setKeySet.contains(str)) {
                overlay.remove();
            }
        }
        this.f12470Z.clear();
        this.f12471a0.clear();
        this.f12492m.clear();
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        showInfoWindow(infoWindow, true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMap$e */
    public static /* synthetic */ class C4838e {

        /* renamed from: a */
        static final /* synthetic */ int[] f12515a;

        /* renamed from: b */
        static final /* synthetic */ int[] f12516b;

        static {
            int[] iArr = new int[EnumC5001r.values().length];
            f12516b = iArr;
            try {
                iArr[EnumC5001r.TextureView.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12516b[EnumC5001r.GLSurfaceView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[MyLocationConfiguration.LocationMode.values().length];
            f12515a = iArr2;
            try {
                iArr2[MyLocationConfiguration.LocationMode.COMPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12515a[MyLocationConfiguration.LocationMode.FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12515a[MyLocationConfiguration.LocationMode.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: b */
    private void m14263b() {
        this.f12497o0 = false;
        this.f12486j = new CopyOnWriteArrayList();
        this.f12488k = new CopyOnWriteArrayList();
        this.f12490l = new CopyOnWriteArrayList();
        this.f12458N = new CopyOnWriteArrayList<>();
        this.f12470Z = new ConcurrentHashMap();
        this.f12471a0 = new ConcurrentHashMap();
        this.f12492m = new CopyOnWriteArrayList();
        this.f12495n0 = new Point((int) (SysOSUtil.getDensity() * 40.0f), (int) (SysOSUtil.getDensity() * 40.0f));
        this.f12476e = new UiSettings(this.f12482h);
        BmLayer bmLayer = this.f12484i;
        if (bmLayer != null) {
            bmLayer.m16140a(new C4839f());
        }
        this.f12496o = new C4840g();
        this.f12498p = new C4841h();
        this.f12494n = new C4842i();
        this.f12500q = new C4843j();
        this.f12482h.m14965a(new C4844k());
        this.f12482h.m14964a(new C4845l());
        this.f12482h.m14959a(new C4846m());
        this.f12482h.m14962a(new C4847n());
        this.f12487j0 = this.f12482h.m14938S();
        this.f12489k0 = this.f12482h.m14926E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m14267c(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItemM16139a;
        if (overlay == null || this.f12497o0 || (bmLayer = this.f12484i) == null || (bmDrawItemM16139a = bmLayer.m16139a(overlay.getName())) == null) {
            return;
        }
        this.f12484i.m16143a(bmDrawItemM16139a);
        BmDrawItem drawItem = overlay.toDrawItem();
        this.f12484i.m16144a(drawItem, drawItem.m16115b());
        this.f12484i.m16146b();
    }

    public void addHeatMap(HeatMap heatMap) {
        if (heatMap == null || this.f12482h == null) {
            return;
        }
        this.f12467W.lock();
        try {
            HeatMap heatMap2 = this.f12465U;
            if (heatMap == heatMap2) {
                this.f12467W.unlock();
                return;
            }
            if (heatMap2 != null) {
                heatMap2.m14370a();
                this.f12465U.m14371c();
                this.f12465U.f12660C = null;
                this.f12482h.m14992e();
            }
            this.f12465U = heatMap;
            heatMap.f12660C = this;
            Bundle bundle = heatMap.toBundle();
            this.f12482h.m15015l(true);
            this.f12482h.m15000g(bundle);
            HashMap map = new HashMap();
            HeatMap heatMap3 = this.f12465U;
            if (heatMap3 != null) {
                map.put("H", Integer.valueOf(heatMap3.getMaxHigh()));
                map.put("I", Integer.valueOf(this.f12465U.isInitAnimation() ? 1 : 0));
                map.put("F", Integer.valueOf(this.f12465U.isFrameAnimation() ? 1 : 0));
            }
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "H", "0", map);
            this.f12467W.unlock();
        } catch (Throwable th2) {
            this.f12467W.unlock();
            throw th2;
        }
    }

    public void addHexagonMap(HexagonMap hexagonMap) {
        if (hexagonMap == null || this.f12482h == null) {
            return;
        }
        this.f12468X.lock();
        if (this.f12466V != null) {
            this.f12482h.m14997f();
        }
        this.f12466V = hexagonMap;
        hexagonMap.hexagonMapLayerListener = this.f12498p;
        Bundle bundle = hexagonMap.toBundle();
        this.f12482h.m15017m(true);
        this.f12482h.m14979b(bundle);
        this.f12468X.unlock();
    }

    public void changeLocationLayerOrder(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14969a(z11);
    }

    public void cleanCache(int i11) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14948a(i11);
    }

    public final void clear() {
        if (this.f12497o0) {
            return;
        }
        this.f12486j.clear();
        this.f12488k.clear();
        this.f12490l.clear();
        this.f12458N.clear();
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m15025q(false);
            this.f12482h.m14988d();
        }
        BmLayer bmLayer = this.f12484i;
        if (bmLayer != null) {
            bmLayer.m16141a();
            this.f12484i.m16146b();
        }
        hideInfoWindow();
    }

    public void closeParticleEffectByType(ParticleEffectType particleEffectType) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14955a(particleEffectType);
        }
    }

    public boolean customParticleEffectByType(ParticleEffectType particleEffectType, ParticleOptions particleOptions) {
        if (this.f12482h == null) {
            return false;
        }
        if (particleEffectType == ParticleEffectType.Fireworks || particleEffectType == ParticleEffectType.Flower) {
            m14260a(particleEffectType);
        }
        Bundle bundle = new Bundle();
        if (particleOptions != null) {
            if (particleOptions.getParticleImgs() != null) {
                int size = particleOptions.getParticleImgs().size();
                bundle.putInt("total", size);
                for (int i11 = 0; i11 < size; i11++) {
                    if (particleOptions.getParticleImgs().get(i11) != null) {
                        bundle.putBundle(String.format("texture_%d", Integer.valueOf(i11)), particleOptions.getParticleImgs().get(i11).m14340a());
                    }
                }
            }
            if (particleOptions.getParticlePos() != null) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(particleOptions.getParticlePos());
                bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            }
        }
        return this.f12482h.m14973a(particleEffectType, bundle);
    }

    public List<InfoWindow> getAllInfoWindows() {
        return this.f12492m;
    }

    public final Point getCompassPosition() {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            return m14246a(c4985b.m15013l());
        }
        return null;
    }

    public MapBaseIndoorMapInfo getFocusedBaseIndoorMapInfo() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return null;
        }
        return c4985b.m15018n();
    }

    public final int getFontSizeLevel() {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            return c4985b.m15020o();
        }
        return 1;
    }

    public MapSurfaceView getGLMapView() {
        return this.f12478f;
    }

    public OnHeatMapDrawFrameCallBack getHeatMapDrawFrameCallBack() {
        return this.f12462R;
    }

    public boolean getIsSDKLayerBelowBmLayer() {
        return this.f12499p0;
    }

    public final MyLocationConfiguration getLocationConfiguration() {
        return this.f12475d0;
    }

    public final MyLocationData getLocationData() {
        return this.f12473c0;
    }

    public final String getMapApprovalNumber() {
        C4985b c4985b = this.f12482h;
        return c4985b == null ? "" : c4985b.m15028s();
    }

    public final String getMapCopyrightInfo() {
        C4985b c4985b = this.f12482h;
        return c4985b == null ? "" : c4985b.m15030t();
    }

    public MapLanguage getMapLanguage() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return MapLanguage.CHINESE;
        }
        return MapLanguage.values()[c4985b.m15032u()];
    }

    public final String getMapMappingQualificationInfo() {
        C4985b c4985b = this.f12482h;
        return c4985b == null ? "" : c4985b.m15034v();
    }

    public final MapStatus getMapStatus() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return null;
        }
        return MapStatus.m14401a(c4985b.m15036w());
    }

    public final LatLngBounds getMapStatusLimit() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return null;
        }
        return c4985b.m15038x();
    }

    public MapTextureView getMapTextureView() {
        return this.f12480g;
    }

    public final int getMapType() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return 1;
        }
        if (c4985b.m14930J()) {
            return this.f12482h.m14934N() ? 2 : 1;
        }
        return 3;
    }

    public final float getMaxZoomLevel() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return 0.0f;
        }
        return c4985b.m15040y();
    }

    public final float getMinZoomLevel() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return 0.0f;
        }
        return c4985b.f14021e;
    }

    public LatLngBounds getOverlayLatLngBounds(OverlayOptions overlayOptions) {
        if (overlayOptions == null || this.f12482h == null) {
            return null;
        }
        Overlay overlay = overlayOptions.getOverlay();
        Bundle bundle = new Bundle();
        overlay.mo14229a(bundle);
        return this.f12482h.m14996f(bundle);
    }

    public boolean getPoiTagEnable(PoiTagType poiTagType) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            return c4985b.m14974a(poiTagType);
        }
        return false;
    }

    public final Projection getProjection() {
        return this.f12474d;
    }

    public float[] getProjectionMatrix() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return null;
        }
        return c4985b.m15043z();
    }

    public final UiSettings getUiSettings() {
        return this.f12476e;
    }

    public float[] getViewMatrix() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return null;
        }
        return c4985b.m14918A();
    }

    public float getZoomToBound(int i11, int i12, int i13, int i14, int i15, int i16) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return 0.0f;
        }
        return c4985b.m14943a(i11, i12, i13, i14, i15, i16);
    }

    @Deprecated
    public MapSurfaceView getmGLMapView() {
        return this.f12478f;
    }

    public void hideSDKLayer() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14923D();
    }

    public final boolean isBaiduHeatMapEnabled() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return false;
        }
        return c4985b.m14928H();
    }

    public boolean isBaseIndoorMapMode() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return false;
        }
        return c4985b.m14929I();
    }

    public final boolean isBuildingsEnabled() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return false;
        }
        return c4985b.m14931K();
    }

    public final boolean isMyLocationEnabled() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return false;
        }
        return c4985b.m15027r();
    }

    public final boolean isShowMapPoi() {
        return this.f12487j0;
    }

    public final boolean isSupportBaiduHeatMap() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return false;
        }
        return c4985b.m15009j();
    }

    public final boolean isTrafficEnabled() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return false;
        }
        return c4985b.m14936P();
    }

    public final void removeMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (this.f12445A.contains(onMarkerClickListener)) {
            this.f12445A.remove(onMarkerClickListener);
        }
    }

    public final void removeMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (this.f12446B.contains(onMarkerWithBaseUIClickListener)) {
            this.f12446B.remove(onMarkerWithBaseUIClickListener);
        }
    }

    public void removeOverLays(List<Overlay> list) {
        int i11;
        C4985b c4985b;
        if (list == null || this.f12497o0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i12 = size / 400;
        for (int i13 = 0; i13 < i12 + 1; i13++) {
            for (int i14 = 0; i14 < 400 && (i11 = (i13 * 400) + i14) < size; i14++) {
                if (this.f12497o0) {
                    return;
                }
                Overlay overlay = list.get(i11);
                if (overlay != null) {
                    if (OverlayUtil.isOverlayUpgrade()) {
                        m14265b(overlay);
                    } else {
                        Bundle bundleMo14462a = overlay.mo14462a();
                        C4985b c4985b2 = this.f12482h;
                        if (c4985b2 != null) {
                            c4985b2.m14985c(bundleMo14462a);
                        }
                        arrayList.add(bundleMo14462a);
                    }
                    List<Marker> list2 = this.f12490l;
                    if (list2 != null && list2.contains(overlay)) {
                        this.f12490l.remove(overlay);
                    }
                    CopyOnWriteArrayList<Building> copyOnWriteArrayList = this.f12458N;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(overlay)) {
                        this.f12458N.remove(overlay);
                    }
                    if (this.f12488k.contains(overlay)) {
                        Marker marker = (Marker) overlay;
                        if (marker.f12853G != null) {
                            this.f12488k.remove(marker);
                            if (this.f12488k.size() == 0 && (c4985b = this.f12482h) != null) {
                                c4985b.m15025q(false);
                            }
                        }
                    }
                }
            }
            if (this.f12482h != null && !arrayList.isEmpty()) {
                int size2 = arrayList.size();
                Bundle[] bundleArr = new Bundle[size2];
                for (int i15 = 0; i15 < size2; i15++) {
                    bundleArr[i15] = (Bundle) arrayList.get(i15);
                }
                this.f12482h.m14981b(bundleArr);
            }
        }
        this.f12486j.removeAll(list);
    }

    public final void setBaiduHeatMapEnabled(boolean z11) {
        if (this.f12482h != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "H", "0", null);
            this.f12482h.m14991d(z11);
        }
    }

    public final void setBuildingsEnabled(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14980b(z11);
        }
    }

    public void setCompassEnable(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14986c(z11);
    }

    public void setCompassIcon(Bitmap bitmap) {
        if (bitmap == null) {
            throw new IllegalArgumentException("BDMapSDKException: compass's icon can not be null");
        }
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14950a(bitmap);
    }

    public void setCompassPosition(Point point) {
        if (this.f12482h == null) {
            return;
        }
        if (this.f12482h.m14971a(new Point(point.x, point.y))) {
            this.f12495n0 = point;
        }
    }

    @Deprecated
    public boolean setCustomTrafficColor(String str, String str2, String str3, String str4) {
        if (this.f12482h == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4)) {
                return true;
            }
            this.f12482h.m14949a(Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), false);
            return true;
        }
        if (str.matches("^#[0-9a-fA-F]{8}$") && str2.matches("^#[0-9a-fA-F]{8}$") && str3.matches("^#[0-9a-fA-F]{8}$") && str4.matches("^#[0-9a-fA-F]{8}$")) {
            this.f12482h.m14949a(Color.parseColor(str), Color.parseColor(str2), Color.parseColor(str3), Color.parseColor(str4), true);
            return true;
        }
        Log.e(f12442a, "the string of the input customTrafficColor is error");
        return false;
    }

    public void setDEMEnable(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m15001g(z11);
        }
    }

    public final void setFontSizeLevel(int i11) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14984c(i11);
        }
    }

    public void setHeatMapFrameAnimationIndex(int i11) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14989d(i11);
    }

    public final void setIndoorEnable(boolean z11) {
        if (this.f12482h != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3", null);
            this.f12491l0 = z11;
            this.f12482h.m14920B(z11);
        }
        OnBaseIndoorMapListener onBaseIndoorMapListener = this.f12460P;
        if (onBaseIndoorMapListener == null || z11) {
            return;
        }
        onBaseIndoorMapListener.onBaseIndoorMapMode(false, null);
    }

    public final void setInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter) {
        this.f12502r = infoWindowAdapter;
    }

    public void setLayerClickable(MapLayer mapLayer, boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14953a(mapLayer, z11);
    }

    public void setMapBackgroundColor(int i11) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14976b(i11);
    }

    public void setMapBackgroundImage(BitmapDescriptor bitmapDescriptor) throws NoSuchAlgorithmException {
        if (this.f12482h == null) {
            return;
        }
        if (bitmapDescriptor == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("reset", 1);
            this.f12482h.m15007j(bundle);
        } else {
            if (bitmapDescriptor.getBitmap().getByteCount() > 10240000) {
                return;
            }
            Bundle bundleM14340a = bitmapDescriptor.m14340a();
            bundleM14340a.putInt("reset", 0);
            this.f12482h.m15007j(bundleM14340a);
        }
    }

    public final void setMapLanguage(MapLanguage mapLanguage) {
        if (mapLanguage == MapLanguage.ENGLISH && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
            Log.e("baidumapsdk", " No advanced permission to set English map");
            return;
        }
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14993e(mapLanguage.ordinal());
        }
    }

    public final void setMapStatus(MapStatusUpdate mapStatusUpdate) {
        if (mapStatusUpdate == null) {
            return;
        }
        C5002s c5002sM14252a = m14252a(mapStatusUpdate);
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        mapStatusReason |= 256;
        c4985b.m14960a(c5002sM14252a);
        OnMapStatusChangeListener onMapStatusChangeListener = this.f12503s;
        if (onMapStatusChangeListener != null) {
            onMapStatusChangeListener.onMapStatusChange(getMapStatus());
        }
    }

    public final void setMapStatusLimits(LatLngBounds latLngBounds) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14958a(latLngBounds);
        setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBounds));
    }

    public final void setMapType(int i11) {
        if (this.f12482h == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(ExifInterface.GPS_DIRECTION_TRUE, Integer.valueOf(i11));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "M", "4", map);
        if (i11 == 1) {
            this.f12482h.m15035v(false);
            this.f12482h.m14925E(this.f12487j0);
            this.f12482h.m14922C(this.f12489k0);
            this.f12482h.m14994e(true);
            this.f12482h.m14920B(this.f12491l0);
        } else if (i11 == 2) {
            this.f12482h.m15035v(true);
            this.f12482h.m14925E(this.f12487j0);
            this.f12482h.m14922C(this.f12489k0);
            this.f12482h.m14994e(true);
        } else if (i11 == 3) {
            if (this.f12482h.m14938S()) {
                this.f12482h.m14925E(false);
            }
            if (this.f12482h.m14926E()) {
                this.f12482h.m14922C(false);
            }
            this.f12482h.m14994e(false);
            this.f12482h.m14920B(false);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("BasicMap setMapType type = " + i11);
        }
    }

    public final void setMaxAndMinZoomLevel(float f11, float f12) {
        C4985b c4985b;
        if (f11 <= 22.0f && f12 >= 4.0f && f11 >= f12 && (c4985b = this.f12482h) != null) {
            c4985b.m14947a(f11, f12);
        }
    }

    public final void setMyLocationConfiguration(MyLocationConfiguration myLocationConfiguration) {
        OnLocationModeChangeListener onLocationModeChangeListener;
        this.f12475d0 = myLocationConfiguration;
        m14259a(this.f12473c0, myLocationConfiguration);
        m14258a(this.f12475d0);
        if (myLocationConfiguration == null || !isMyLocationEnabled() || (onLocationModeChangeListener = this.f12477e0) == null) {
            return;
        }
        onLocationModeChangeListener.onLocationModeChange(myLocationConfiguration.locationMode);
    }

    public final void setMyLocationData(MyLocationData myLocationData) {
        this.f12473c0 = myLocationData;
        if (this.f12475d0 == null) {
            this.f12475d0 = new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, false, null);
        }
        m14259a(myLocationData, this.f12475d0);
    }

    public final void setMyLocationEnabled(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m15021o(z11);
        }
    }

    public final void setOn3DBuildingListener(Building3DListener building3DListener) {
        this.f12457M = building3DListener;
    }

    public final void setOnArcClickListener(OnArcClickListener onArcClickListener) {
        if (onArcClickListener != null) {
            this.f12453I.add(onArcClickListener);
        }
    }

    public final void setOnCircleClickListener(OnCircleClickListener onCircleClickListener) {
        if (onCircleClickListener != null) {
            this.f12449E.add(onCircleClickListener);
        }
    }

    public final void setOnGroundOverlayClickListener(OnGroundOverlayClickListener onGroundOverlayClickListener) {
        if (onGroundOverlayClickListener != null) {
            this.f12451G.add(onGroundOverlayClickListener);
        }
    }

    public void setOnHeatMapDrawFrameCallBack(OnHeatMapDrawFrameCallBack onHeatMapDrawFrameCallBack) {
        this.f12462R = onHeatMapDrawFrameCallBack;
    }

    public final void setOnLocationModeChangeListener(OnLocationModeChangeListener onLocationModeChangeListener) {
        this.f12477e0 = onLocationModeChangeListener;
    }

    public final void setOnMapClickListener(OnMapClickListener onMapClickListener) {
        this.f12506v = onMapClickListener;
    }

    public final void setOnMapDoubleClickListener(OnMapDoubleClickListener onMapDoubleClickListener) {
        this.f12509y = onMapDoubleClickListener;
    }

    public final void setOnMapDrawFrameCallback(OnMapDrawFrameCallback onMapDrawFrameCallback) {
        this.f12459O = onMapDrawFrameCallback;
    }

    public void setOnMapLoadedCallback(OnMapLoadedCallback onMapLoadedCallback) {
        this.f12507w = onMapLoadedCallback;
    }

    public final void setOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener) {
        this.f12510z = onMapLongClickListener;
    }

    public void setOnMapRenderCallbadk(OnMapRenderCallback onMapRenderCallback) {
        this.f12508x = onMapRenderCallback;
    }

    public final void setOnMapRenderValidDataListener(OnMapRenderValidDataListener onMapRenderValidDataListener) {
        this.f12461Q = onMapRenderValidDataListener;
    }

    public final void setOnMapStatusChangeListener(OnMapStatusChangeListener onMapStatusChangeListener) {
        this.f12503s = onMapStatusChangeListener;
    }

    public final void setOnMapTouchListener(OnMapTouchListener onMapTouchListener) {
        this.f12504t = onMapTouchListener;
    }

    public final void setOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (onMarkerClickListener == null || this.f12445A.contains(onMarkerClickListener)) {
            return;
        }
        this.f12445A.add(onMarkerClickListener);
    }

    public final void setOnMarkerDragListener(OnMarkerDragListener onMarkerDragListener) {
        this.f12454J = onMarkerDragListener;
    }

    public final void setOnMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (onMarkerWithBaseUIClickListener == null || this.f12446B.contains(onMarkerWithBaseUIClickListener)) {
            return;
        }
        this.f12446B.add(onMarkerWithBaseUIClickListener);
    }

    public final void setOnMultiPointClickListener(OnMultiPointClickListener onMultiPointClickListener) {
        if (onMultiPointClickListener != null) {
            this.f12448D.add(onMultiPointClickListener);
        }
    }

    public final void setOnMyLocationClickListener(OnMyLocationClickListener onMyLocationClickListener) {
        this.f12455K = onMyLocationClickListener;
    }

    public final void setOnPolygonClickListener(OnPolygonClickListener onPolygonClickListener) {
        if (onPolygonClickListener != null) {
            this.f12450F.add(onPolygonClickListener);
        }
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener onPolylineClickListener) {
        if (onPolylineClickListener != null) {
            this.f12447C.add(onPolylineClickListener);
        }
    }

    public final void setOnSynchronizationListener(OnSynchronizationListener onSynchronizationListener) {
        this.f12463S = onSynchronizationListener;
    }

    public final void setOnTextClickListener(OnTextClickListener onTextClickListener) {
        if (onTextClickListener != null) {
            this.f12452H.add(onTextClickListener);
        }
    }

    public void setOverlayUnderPoi(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m15026r(z11);
    }

    public void setPixelFormatTransparent(boolean z11) {
        MapSurfaceView mapSurfaceView = this.f12478f;
        if (mapSurfaceView == null) {
            return;
        }
        if (z11) {
            mapSurfaceView.setPixelFormatTransparent(true);
        } else {
            mapSurfaceView.setPixelFormatTransparent(false);
        }
    }

    public void setPoiTagEnable(PoiTagType poiTagType, boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14956a(poiTagType, z11);
        }
    }

    public final void setTrafficEnabled(boolean z11) {
        if (this.f12482h != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "1", null);
            this.f12482h.m15039x(z11);
        }
    }

    public final void setViewPadding(int i11, int i12, int i13, int i14) {
        MapView mapView;
        if (i11 < 0 || i12 < 0 || i13 < 0 || i14 < 0 || this.f12482h == null) {
            return;
        }
        int i15 = C4838e.f12516b[this.f12485i0.ordinal()];
        if (i15 != 1) {
            if (i15 == 2 && (mapView = this.f12479f0) != null) {
                C4985b c4985b = this.f12482h;
                Point point = this.f12495n0;
                c4985b.m14971a(new Point((int) (i11 + (point.x * (((mapView.getWidth() - i11) - i13) / this.f12479f0.getWidth()))), (int) (i12 + (point.y * (((this.f12479f0.getHeight() - i12) - i14) / this.f12479f0.getHeight())))));
                this.f12479f0.setPadding(i11, i12, i13, i14);
                this.f12479f0.invalidate();
                return;
            }
            return;
        }
        if (this.f12481g0 == null) {
            return;
        }
        C4985b c4985b2 = this.f12482h;
        Point point2 = this.f12495n0;
        c4985b2.m14971a(new Point((int) (i11 + (point2.x * (((r0.getWidth() - i11) - i13) / this.f12481g0.getWidth()))), (int) (i12 + (point2.y * (((this.f12481g0.getHeight() - i12) - i14) / this.f12481g0.getHeight())))));
        this.f12481g0.setPadding(i11, i12, i13, i14);
        this.f12481g0.invalidate();
    }

    public void showInfoWindow(InfoWindow infoWindow, boolean z11) {
        boolean z12;
        MapView mapView;
        Set<InfoWindow> setKeySet = this.f12471a0.keySet();
        if (infoWindow == null || setKeySet.contains(infoWindow) || this.f12497o0) {
            return;
        }
        if (z11) {
            hideInfoWindow();
        }
        infoWindow.f12742f = this.f12500q;
        View view = infoWindow.f12739c;
        if (view == null || !infoWindow.f12747k) {
            z12 = true;
        } else {
            view.destroyDrawingCache();
            MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.f12740d).yOffset(infoWindow.f12743g).build();
            int i11 = C4838e.f12516b[this.f12485i0.ordinal()];
            if (i11 == 1) {
                TextureMapView textureMapView = this.f12481g0;
                if (textureMapView != null) {
                    textureMapView.addView(view, mapViewLayoutParamsBuild);
                }
            } else if (i11 == 2 && (mapView = this.f12479f0) != null) {
                mapView.addView(view, mapViewLayoutParamsBuild);
            }
            z12 = false;
        }
        BitmapDescriptor bitmapDescriptorM14247a = m14247a(infoWindow);
        if (bitmapDescriptorM14247a == null) {
            return;
        }
        Overlay overlay = new MarkerOptions().perspective(false).icon(bitmapDescriptorM14247a).position(infoWindow.f12740d).zIndex(32767).yOffset(infoWindow.f12743g).infoWindow(infoWindow).getOverlay();
        overlay.listener = this.f12494n;
        overlay.type = EnumC4987d.popup;
        Bundle bundle = new Bundle();
        overlay.mo14229a(bundle);
        if (infoWindow.f12739c != null) {
            bundle.putInt("draw_with_view", 1);
        } else {
            bundle.putInt("draw_with_view", 0);
        }
        if (this.f12482h != null && z12 && !this.f12497o0) {
            if (OverlayUtil.isOverlayUpgrade()) {
                BmDrawItem bmDrawItemM16139a = this.f12484i.m16139a(overlay.getName());
                if (bmDrawItemM16139a != null) {
                    this.f12484i.m16143a(bmDrawItemM16139a);
                }
                BmDrawItem drawItem = overlay.toDrawItem();
                this.f12484i.m16144a(drawItem, drawItem.m16115b());
                this.f12484i.m16146b();
            } else {
                this.f12482h.m14990d(bundle);
            }
            this.f12486j.add(overlay);
        }
        Marker marker = (Marker) overlay;
        marker.f12862P = this.f12500q;
        this.f12470Z.put(marker.f12966a, infoWindow);
        this.f12471a0.put(infoWindow, marker);
        this.f12492m.add(infoWindow);
    }

    public void showInfoWindows(List<InfoWindow> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<InfoWindow> it = list.iterator();
        while (it.hasNext()) {
            showInfoWindow(it.next(), false);
        }
    }

    public final void showMapIndoorPoi(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14922C(z11);
            this.f12489k0 = z11;
        }
    }

    public final void showMapPoi(boolean z11) {
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14925E(z11);
            this.f12487j0 = z11;
        }
    }

    public void showOperateLayer(boolean z11) {
        if (this.f12482h == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "2", null);
        this.f12482h.m14924D(z11);
    }

    public boolean showParticleEffectByType(ParticleEffectType particleEffectType) {
        if (this.f12482h == null) {
            return false;
        }
        if (particleEffectType == ParticleEffectType.Fireworks || particleEffectType == ParticleEffectType.Flower) {
            m14260a(particleEffectType);
        }
        return this.f12482h.m14982b(particleEffectType);
    }

    public void showSDKLayer() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14940U();
    }

    public final void snapshot(SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        this.f12456L = snapshotReadyCallback;
        int i11 = C4838e.f12516b[this.f12485i0.ordinal()];
        if (i11 != 1) {
            if (i11 != 2 || (mapSurfaceView = this.f12478f) == null || mapSurfaceView.getController() == null) {
                return;
            }
            this.f12478f.doCaptureMapView(new C4835b(), new Rect(0, 0, this.f12478f.getController().getScreenWidth(), this.f12478f.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
            this.f12478f.requestRender();
            return;
        }
        MapTextureView mapTextureView = this.f12480g;
        if (mapTextureView == null || mapTextureView.getController() == null) {
            return;
        }
        this.f12480g.doCaptureMapView(new C4834a(), new Rect(0, 0, this.f12480g.getController().getScreenWidth(), this.f12480g.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
        this.f12480g.requestRender();
    }

    public final void snapshotScope(Rect rect, SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        if (this.f12482h == null) {
            return;
        }
        this.f12456L = snapshotReadyCallback;
        int i11 = C4838e.f12516b[this.f12485i0.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 && (mapSurfaceView = this.f12478f) != null) {
                mapSurfaceView.doCaptureMapView(new C4837d(), rect, Bitmap.Config.ARGB_8888);
                this.f12478f.requestRender();
                return;
            }
            return;
        }
        MapTextureView mapTextureView = this.f12480g;
        if (mapTextureView != null) {
            mapTextureView.doCaptureMapView(new C4836c(), rect, Bitmap.Config.ARGB_8888);
            this.f12480g.requestRender();
        }
    }

    public void startHeatMapFrameAnimation() {
        if (this.f12482h == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "H", "1", null);
        this.f12482h.m14941V();
    }

    public void stopHeatMapFrameAnimation() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return;
        }
        c4985b.m14942W();
    }

    public MapBaseIndoorMapInfo.SwitchFloorError switchBaseIndoorMapFloor(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_INFO_ERROR;
            map.put(ExifInterface.LATITUDE_SOUTH, switchFloorError.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3.1", map);
            return switchFloorError;
        }
        MapBaseIndoorMapInfo focusedBaseIndoorMapInfo = getFocusedBaseIndoorMapInfo();
        if (focusedBaseIndoorMapInfo == null) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError2 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put(ExifInterface.LATITUDE_SOUTH, switchFloorError2.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3.1", map);
            return switchFloorError2;
        }
        if (!str2.equals(focusedBaseIndoorMapInfo.f12751a)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError3 = MapBaseIndoorMapInfo.SwitchFloorError.FOCUSED_ID_ERROR;
            map.put(ExifInterface.LATITUDE_SOUTH, switchFloorError3.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3.1", map);
            return switchFloorError3;
        }
        ArrayList<String> floors = focusedBaseIndoorMapInfo.getFloors();
        if (floors == null || !floors.contains(str)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError4 = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_OVERLFLOW;
            map.put(ExifInterface.LATITUDE_SOUTH, switchFloorError4.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3.1", map);
            return switchFloorError4;
        }
        C4985b c4985b = this.f12482h;
        if (c4985b == null || !c4985b.m14983b(str, str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError5 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put(ExifInterface.LATITUDE_SOUTH, switchFloorError5.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3.1", map);
            return switchFloorError5;
        }
        MapBaseIndoorMapInfo.SwitchFloorError switchFloorError6 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_OK;
        map.put(ExifInterface.LATITUDE_SOUTH, switchFloorError6.name());
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3.1", map);
        return switchFloorError6;
    }

    public void switchLayerOrder(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.f12482h == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "5", null);
        if ((this.f12482h.m14972a(mapLayer, mapLayer2) && mapLayer == MapLayer.BM_LAYER_OVERLAY && mapLayer2 == MapLayer.MAP_LAYER_OVERLAY) || (mapLayer == MapLayer.MAP_LAYER_OVERLAY && mapLayer2 == MapLayer.BM_LAYER_OVERLAY)) {
            boolean z11 = !this.f12499p0;
            this.f12499p0 = z11;
            this.f12482h.m15033u(z11);
        }
    }

    public boolean switchOverlayLayerAndNavigationLayer(boolean z11) {
        if (this.f12482h == null) {
            return false;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "4", null);
        return this.f12482h.m14927F(z11);
    }

    public void updateHeatMap(HeatMap heatMap) {
        if (heatMap == null || this.f12482h == null) {
            return;
        }
        this.f12467W.lock();
        try {
            this.f12465U = heatMap;
            heatMap.f12660C = this;
            this.f12482h.m15010k(heatMap.toBundle());
        } finally {
            this.f12467W.unlock();
        }
    }

    @Deprecated
    public final MyLocationConfiguration getLocationConfigeration() {
        return getLocationConfiguration();
    }

    public List<Marker> getMarkersInBounds(LatLngBounds latLngBounds) {
        if (getMapStatus() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f12490l.size() == 0) {
            return null;
        }
        for (Marker marker : this.f12490l) {
            if (latLngBounds.contains(marker.getPosition())) {
                arrayList.add(marker);
            }
        }
        return arrayList;
    }

    @Deprecated
    public final void setMyLocationConfigeration(MyLocationConfiguration myLocationConfiguration) {
        setMyLocationConfiguration(myLocationConfiguration);
    }

    public final void setOnBaseIndoorMapListener(OnBaseIndoorMapListener onBaseIndoorMapListener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "C", "3.2", null);
        this.f12460P = onBaseIndoorMapListener;
    }

    public final void setOnMapGestureListener(onMapGestureListener onmapgesturelistener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "GD", "0", null);
        this.f12505u = onmapgesturelistener;
    }

    @Deprecated
    public final void setPadding(int i11, int i12, int i13, int i14) {
        setViewPadding(i11, i12, i13, i14);
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate) {
        animateMapStatus(mapStatusUpdate, 300);
    }

    /* renamed from: c */
    public void m14294c() {
        this.f12497o0 = true;
        C5011c c5011c = this.f12501q0;
        if (c5011c != null) {
            c5011c.m15156d();
            this.f12501q0 = null;
        }
        hideInfoWindow();
    }

    /* renamed from: a */
    private Overlay m14250a(Overlay overlay) {
        if (overlay == null || this.f12497o0 || this.f12484i == null || this.f12482h == null) {
            return null;
        }
        this.f12486j.add(overlay);
        overlay.setBmLayer(this.f12484i);
        BmDrawItem bmDrawItemM16139a = this.f12484i.m16139a(overlay.getName());
        if (bmDrawItemM16139a != null) {
            this.f12484i.m16143a(bmDrawItemM16139a);
        }
        BmDrawItem drawItem = overlay.toDrawItem();
        this.f12484i.m16144a(drawItem, drawItem.m16115b());
        this.f12484i.m16146b();
        return overlay;
    }

    /* renamed from: a */
    private C5002s m14252a(MapStatusUpdate mapStatusUpdate) {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return null;
        }
        C5002s c5002sM15036w = c4985b.m15036w();
        MapStatus mapStatusM14415a = mapStatusUpdate.m14415a(this.f12482h, getMapStatus());
        if (mapStatusM14415a == null) {
            return null;
        }
        return mapStatusM14415a.m14404b(c5002sM15036w);
    }

    public void hideInfoWindow(InfoWindow infoWindow) {
        MapView mapView;
        Set<InfoWindow> setKeySet = this.f12471a0.keySet();
        if (infoWindow == null || setKeySet.isEmpty() || !setKeySet.contains(infoWindow)) {
            return;
        }
        View view = infoWindow.f12739c;
        if (view != null) {
            int i11 = C4838e.f12516b[this.f12485i0.ordinal()];
            if (i11 == 1) {
                TextureMapView textureMapView = this.f12481g0;
                if (textureMapView != null) {
                    textureMapView.removeView(view);
                }
            } else if (i11 == 2 && (mapView = this.f12479f0) != null) {
                mapView.removeView(view);
            }
        }
        Marker marker = this.f12471a0.get(infoWindow);
        if (marker != null) {
            marker.remove();
            this.f12470Z.remove(marker.f12966a);
        }
        this.f12471a0.remove(infoWindow);
        this.f12492m.remove(infoWindow);
    }

    /* renamed from: a */
    private final void m14258a(MyLocationConfiguration myLocationConfiguration) {
        Bitmap bitmap;
        C4985b c4985b;
        Bitmap bitmap2;
        Bitmap bitmap3;
        C4985b c4985b2 = this.f12482h;
        if (c4985b2 != null) {
            c4985b2.m14999g();
        }
        ArrayList arrayList = new ArrayList();
        if (myLocationConfiguration.isEnableCustom()) {
            if (myLocationConfiguration.getArrow() != null && (bitmap3 = myLocationConfiguration.getArrow().getBitmap()) != null && !bitmap3.isRecycled()) {
                OverlayLocationData overlayLocationData = new OverlayLocationData();
                overlayLocationData.setImage(bitmap3);
                overlayLocationData.setImgHeight(bitmap3.getHeight());
                overlayLocationData.setImgWidth(bitmap3.getWidth());
                overlayLocationData.setImgType("arrowicon");
                overlayLocationData.setImgName("arrowicon_" + bitmap3.hashCode());
                overlayLocationData.setArrowSize(myLocationConfiguration.getArrowSize());
                overlayLocationData.setRotation(1);
                arrayList.add(overlayLocationData);
            }
            if (myLocationConfiguration.getCustomMarker() != null && (bitmap2 = myLocationConfiguration.getCustomMarker().getBitmap()) != null && !bitmap2.isRecycled()) {
                OverlayLocationData overlayLocationData2 = new OverlayLocationData();
                overlayLocationData2.setImage(bitmap2);
                overlayLocationData2.setImgHeight(bitmap2.getHeight());
                overlayLocationData2.setImgWidth(bitmap2.getWidth());
                overlayLocationData2.setImgType("icon");
                overlayLocationData2.setImgName(C26097c.f100196b + bitmap2.hashCode());
                overlayLocationData2.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData2.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData2.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData2);
            }
            if (myLocationConfiguration.getGifMarker() != null) {
                OverlayLocationData overlayLocationData3 = new OverlayLocationData();
                overlayLocationData3.setImgType("gificon");
                overlayLocationData3.setImgName("gificon");
                overlayLocationData3.setGIFImgPath(myLocationConfiguration.getGifMarker());
                overlayLocationData3.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData3.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData3.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData3);
            }
        } else if (myLocationConfiguration.getCustomMarker() != null && (bitmap = myLocationConfiguration.getCustomMarker().getBitmap()) != null && !bitmap.isRecycled()) {
            OverlayLocationData overlayLocationData4 = new OverlayLocationData();
            overlayLocationData4.setImage(bitmap);
            overlayLocationData4.setImgHeight(bitmap.getHeight());
            overlayLocationData4.setImgWidth(bitmap.getWidth());
            overlayLocationData4.setImgName("icon");
            overlayLocationData4.setRotation(myLocationConfiguration.enableDirection ? 1 : 0);
            arrayList.add(overlayLocationData4);
        }
        if (arrayList.size() <= 0 || (c4985b = this.f12482h) == null) {
            return;
        }
        c4985b.m14968a(arrayList);
    }

    public BaiduMap(Context context, MapSurfaceView mapSurfaceView, C5000q c5000q) {
        this.f12478f = mapSurfaceView;
        C4985b c4985b = new C4985b(context, mapSurfaceView, c5000q, (String) null, 0);
        this.f12482h = c4985b;
        mapSurfaceView.setBaseMap(c4985b);
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f12478f.addBmLayer(this.f12484i);
            this.f12482h.m14963a(this.f12484i);
            this.f12484i.setLayerTag("DefaultBmLayer");
        }
        this.f12485i0 = EnumC5001r.GLSurfaceView;
        m14263b();
    }

    /* renamed from: b */
    private void m14265b(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItemM16139a;
        if (overlay == null || this.f12497o0 || (bmLayer = this.f12484i) == null || (bmDrawItemM16139a = bmLayer.m16139a(overlay.getName())) == null) {
            return;
        }
        this.f12484i.m16143a(bmDrawItemM16139a);
        this.f12484i.m16146b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m14264b(InfoWindow infoWindow) throws NoSuchAlgorithmException {
        boolean z11;
        MapView mapView;
        if (infoWindow == null || this.f12497o0) {
            return;
        }
        Set<InfoWindow> setKeySet = this.f12471a0.keySet();
        if (!setKeySet.isEmpty() && setKeySet.contains(infoWindow)) {
            View view = infoWindow.f12739c;
            if (view == null || !infoWindow.f12747k) {
                z11 = true;
            } else {
                view.destroyDrawingCache();
                MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.f12740d).yOffset(infoWindow.f12743g).build();
                int i11 = C4838e.f12516b[this.f12485i0.ordinal()];
                if (i11 == 1) {
                    TextureMapView textureMapView = this.f12481g0;
                    if (textureMapView != null) {
                        textureMapView.addView(view, mapViewLayoutParamsBuild);
                        view.setLayoutParams(mapViewLayoutParamsBuild);
                    }
                } else if (i11 == 2 && (mapView = this.f12479f0) != null) {
                    mapView.addView(view, mapViewLayoutParamsBuild);
                }
                if (infoWindow.f12746j) {
                    z11 = false;
                }
            }
            BitmapDescriptor bitmapDescriptorM14247a = m14247a(infoWindow);
            Marker marker = this.f12471a0.get(infoWindow);
            if (marker != null) {
                Bundle bundle = new Bundle();
                if (infoWindow.f12738b != null) {
                    marker.type = EnumC4987d.popup;
                    marker.f12870h = bitmapDescriptorM14247a;
                    if (infoWindow.f12739c != null) {
                        bundle.putInt("draw_with_view", 1);
                    } else {
                        bundle.putInt("draw_with_view", 0);
                    }
                }
                marker.f12869g = infoWindow.f12740d;
                marker.f12883u = infoWindow.f12743g;
                marker.mo14229a(bundle);
                if (this.f12482h == null || !z11 || this.f12497o0) {
                    return;
                }
                if (OverlayUtil.isOverlayUpgrade()) {
                    m14250a(marker);
                    return;
                } else {
                    this.f12482h.m15014l(bundle);
                    return;
                }
            }
            return;
        }
        showInfoWindow(infoWindow, false);
    }

    /* renamed from: a */
    private final void m14259a(MyLocationData myLocationData, MyLocationConfiguration myLocationConfiguration) {
        float f11;
        if (myLocationData == null || myLocationConfiguration == null || !isMyLocationEnabled()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(new LatLng(myLocationData.latitude, myLocationData.longitude));
        try {
            jSONObject.put("type", 0);
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
            jSONObject2.put("radius", CoordUtil.getMCDistanceByOneLatLngAndRadius(r14, (int) myLocationData.accuracy));
            float f12 = myLocationData.direction;
            if (myLocationConfiguration.enableDirection) {
                f11 = f12 % 360.0f;
                if (f11 > 180.0f) {
                    f11 -= 360.0f;
                } else if (f11 < -180.0f) {
                    f11 += 360.0f;
                }
            } else {
                f11 = -1001.0f;
            }
            jSONObject2.put("direction", f11);
            jSONObject2.put("iconarrownor", "NormalLocArrow");
            if (!myLocationConfiguration.isEnableCustom()) {
                jSONObject2.put("iconarrownorid", 28);
                jSONObject2.put("iconarrowfocid", 29);
            }
            jSONObject2.put("iconarrowfoc", "FocusLocArrow");
            jSONObject2.put("lineid", myLocationConfiguration.accuracyCircleStrokeColor);
            jSONObject2.put("areaid", myLocationConfiguration.accuracyCircleFillColor);
            jSONObject2.put("width", myLocationConfiguration.width);
            jSONArray.put(jSONObject2);
            if (myLocationConfiguration.locationMode == MyLocationConfiguration.LocationMode.COMPASS) {
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                jSONObject3.put("radius", 0);
                jSONObject3.put("direction", 0);
                jSONObject3.put("iconarrownor", "direction_wheel");
                jSONObject3.put("iconarrowfoc", "direction_wheel");
                jSONObject3.put("iconarrownorid", 54);
                jSONObject3.put("iconarrowfocid", 54);
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("data", jSONArray);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        C4985b c4985b = this.f12482h;
        if (c4985b != null) {
            c4985b.m14966a(jSONObject.toString(), (Bundle) null);
        }
        int i11 = C4838e.f12515a[myLocationConfiguration.locationMode.ordinal()];
        if (i11 == 1) {
            animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().rotate(myLocationData.direction).overlook(-45.0f).target(new LatLng(myLocationData.latitude, myLocationData.longitude)).targetScreen(getMapStatus().targetScreen).zoom(getMapStatus().zoom).build()));
        } else {
            if (i11 != 2) {
                return;
            }
            animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().target(new LatLng(myLocationData.latitude, myLocationData.longitude)).zoom(getMapStatus().zoom).rotate(getMapStatus().rotate).overlook(getMapStatus().overlook).targetScreen(getMapStatus().targetScreen).build()));
        }
    }

    /* renamed from: a */
    public void m14291a(HeatMap heatMap) {
        this.f12467W.lock();
        try {
            HeatMap heatMap2 = this.f12465U;
            if (heatMap2 != null && this.f12482h != null && heatMap == heatMap2) {
                heatMap2.m14370a();
                this.f12465U.m14371c();
                this.f12465U.f12660C = null;
                this.f12482h.m14992e();
                this.f12465U = null;
                this.f12482h.m15015l(false);
            }
        } finally {
            this.f12467W.unlock();
        }
    }

    /* renamed from: a */
    private Point m14246a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIntValue = 0;
        int iIntValue2 = 0;
        for (String str2 : str.replaceAll("^\\{", "").replaceAll("\\}$", "").split(",")) {
            String[] strArrSplit = str2.replaceAll("\"", "").split(Constants.COLON_SEPARATOR);
            if ("x".equals(strArrSplit[0])) {
                iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
            }
            if ("y".equals(strArrSplit[0])) {
                iIntValue2 = Integer.valueOf(strArrSplit[1]).intValue();
            }
        }
        return new Point(iIntValue, iIntValue2);
    }

    /* renamed from: a */
    private BitmapDescriptor m14247a(InfoWindow infoWindow) {
        View view = infoWindow.f12739c;
        if (view != null && infoWindow.f12747k) {
            if (infoWindow.f12744h) {
                if (infoWindow.f12745i <= 0) {
                    infoWindow.f12745i = SysOSUtil.getDensityDpi();
                }
                return BitmapDescriptorFactory.fromViewWithDpi(infoWindow.f12739c, infoWindow.f12745i);
            }
            return BitmapDescriptorFactory.fromView(view);
        }
        return infoWindow.f12738b;
    }

    /* renamed from: a */
    public boolean m14293a() {
        C4985b c4985b = this.f12482h;
        if (c4985b == null) {
            return false;
        }
        return c4985b.m14987c();
    }

    /* renamed from: a */
    public void m14292a(TileOverlay tileOverlay) {
        this.f12469Y.lock();
        if (tileOverlay != null) {
            try {
                if (this.f12464T == tileOverlay) {
                    tileOverlay.m14519c();
                    tileOverlay.f13190c = null;
                    C4985b c4985b = this.f12482h;
                    if (c4985b != null) {
                        c4985b.m14939T();
                    }
                }
            } finally {
                this.f12464T = null;
                this.f12469Y.unlock();
            }
        }
    }

    /* renamed from: a */
    private void m14260a(ParticleEffectType particleEffectType) {
        BitmapDescriptor bitmapDescriptorFromAsset;
        if (ParticleEffectType.Flower == particleEffectType && !f12443b && (bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset("flower.png")) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("total", 1);
            bundle.putBundle(String.format("texture_%d", 0), bitmapDescriptorFromAsset.m14340a());
            if (this.f12482h.m14973a(particleEffectType, bundle)) {
                f12443b = true;
            }
        }
        if (ParticleEffectType.Fireworks != particleEffectType || f12444c) {
            return;
        }
        BitmapDescriptor bitmapDescriptorFromAsset2 = BitmapDescriptorFactory.fromAsset("firework_bullet.png");
        BitmapDescriptor bitmapDescriptorFromAsset3 = BitmapDescriptorFactory.fromAsset("firework_tail.png");
        if (bitmapDescriptorFromAsset2 == null || bitmapDescriptorFromAsset3 == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("total", 2);
        bundle2.putBundle(String.format("texture_%d", 0), bitmapDescriptorFromAsset2.m14340a());
        bundle2.putBundle(String.format("texture_%d", 1), bitmapDescriptorFromAsset3.m14340a());
        if (this.f12482h.m14973a(particleEffectType, bundle2)) {
            f12444c = true;
        }
    }
}
