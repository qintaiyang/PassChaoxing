package com.baidu.mapsdkplatform.comapi.map;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapapi.map.EncodePointType;
import com.baidu.mapapi.map.MapBaseIndoorMapInfo;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.mapapi.map.MapLayer;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.ParticleEffectType;
import com.baidu.mapapi.map.PoiTagType;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.map.C5194d;
import com.baidu.platform.comapi.map.InterfaceC5223w;
import com.baidu.platform.comapi.map.InterfaceC5224x;
import com.baidu.platform.comapi.map.LocationOverlay;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.baidu.platform.comapi.util.C5239g;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* renamed from: com.baidu.mapsdkplatform.comapi.map.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4985b implements MapSDKLayerDataInterface {

    /* renamed from: a */
    public static float f13996a = 1096.0f;

    /* renamed from: b */
    private static int f13997b;

    /* renamed from: c */
    private static int f13998c;

    /* renamed from: A */
    private BmLayer f13999A;

    /* renamed from: C */
    private C4990g f14001C;

    /* renamed from: D */
    private C4992i f14002D;

    /* renamed from: E */
    private InterfaceC4991h f14003E;

    /* renamed from: F */
    private int f14004F;

    /* renamed from: G */
    private int f14005G;

    /* renamed from: R */
    private MapController f14016R;

    /* renamed from: S */
    private LocationOverlay f14017S;

    /* renamed from: T */
    private C5194d f14018T;

    /* renamed from: g */
    private boolean f14023g;

    /* renamed from: h */
    private boolean f14024h;

    /* renamed from: t */
    private C5007x f14036t;

    /* renamed from: u */
    private InterfaceC5006w f14037u;

    /* renamed from: w */
    AppBaseMap f14039w;

    /* renamed from: x */
    private List<AbstractC4984a> f14040x;

    /* renamed from: y */
    private HashMap<MapLayer, AbstractC4984a> f14041y;

    /* renamed from: z */
    private C5005v f14042z;

    /* renamed from: d */
    public float f14020d = 22.0f;

    /* renamed from: e */
    public float f14021e = 4.0f;

    /* renamed from: f */
    public float f14022f = 22.0f;

    /* renamed from: i */
    private boolean f14025i = true;

    /* renamed from: j */
    private boolean f14026j = false;

    /* renamed from: k */
    private boolean f14027k = false;

    /* renamed from: l */
    private boolean f14028l = false;

    /* renamed from: m */
    private boolean f14029m = false;

    /* renamed from: n */
    private boolean f14030n = true;

    /* renamed from: o */
    boolean f14031o = true;

    /* renamed from: p */
    boolean f14032p = true;

    /* renamed from: q */
    boolean f14033q = false;

    /* renamed from: r */
    private boolean f14034r = true;

    /* renamed from: s */
    private boolean f14035s = false;

    /* renamed from: B */
    private boolean f14000B = false;

    /* renamed from: H */
    private boolean f14006H = false;

    /* renamed from: I */
    private boolean f14007I = false;

    /* renamed from: J */
    private long f14008J = 0;

    /* renamed from: K */
    private long f14009K = 0;

    /* renamed from: L */
    private boolean f14010L = false;

    /* renamed from: M */
    private Queue<b> f14011M = new LinkedList();

    /* renamed from: N */
    public MapStatusUpdate f14012N = null;

    /* renamed from: O */
    private boolean f14013O = false;

    /* renamed from: P */
    private boolean f14014P = false;

    /* renamed from: Q */
    private boolean f14015Q = false;

    /* renamed from: U */
    private boolean f14019U = false;

    /* renamed from: v */
    public List<InterfaceC5223w> f14038v = new CopyOnWriteArrayList();

    public C4985b(Context context, MapTextureView mapTextureView, C5000q c5000q, String str, int i11) {
        MapController mapController = new MapController();
        this.f14016R = mapController;
        mapController.initAppBaseMap();
        m14913a(this.f14016R);
        mapTextureView.attachBaseMapController(this.f14016R);
        this.f14039w = this.f14016R.getBaseMap();
        m14907G();
        m14912a(c5000q);
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.SetSDKLayerCallback(this);
        }
        this.f14016R.onResume();
    }

    /* renamed from: F */
    private void m14906F() {
        try {
            f13997b = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            f13998c = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("x", f13997b);
            jSONObject2.put("y", f13997b);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
            C5194d c5194d = this.f14018T;
            if (c5194d != null) {
                c5194d.setData(jSONObject.toString());
                this.f14018T.UpdateOverlay();
            }
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: m */
    private boolean m14916m(Bundle bundle) {
        AppBaseMap appBaseMap;
        if (bundle == null || (appBaseMap = this.f14039w) == null) {
            return false;
        }
        boolean zUpdateSDKTile = appBaseMap.updateSDKTile(bundle);
        if (zUpdateSDKTile) {
            m14917A(zUpdateSDKTile);
            this.f14039w.UpdateLayers(this.f14036t.f13992a);
        }
        return zUpdateSDKTile;
    }

    /* renamed from: A */
    public void m14917A(boolean z11) {
        C5007x c5007x;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c5007x = this.f14036t) == null) {
            return;
        }
        appBaseMap.ShowLayers(c5007x.f13992a, z11);
    }

    /* renamed from: B */
    public void m14920B(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        if (z11) {
            this.f14020d = 22.0f;
            this.f14022f = 22.0f;
            MapController mapController = this.f14016R;
            if (mapController != null) {
                mapController.mMaxZoomLevel = 22.0f;
            }
        } else {
            this.f14020d = 22.0f;
            this.f14022f = 22.0f;
            MapController mapController2 = this.f14016R;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 22.0f;
            }
        }
        appBaseMap.ShowBaseIndoorMap(z11);
    }

    /* renamed from: C */
    public void m14922C(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("poiindoormarklayer"), z11);
        }
    }

    /* renamed from: D */
    public void m14923D() {
        if (this.f14039w == null) {
            return;
        }
        synchronized (this.f14040x) {
            try {
                Iterator<AbstractC4984a> it = this.f14040x.iterator();
                while (it.hasNext()) {
                    this.f14039w.ShowLayers(it.next().f13992a, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: E */
    public boolean m14926E() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("poiindoormarklayer"));
        }
        return false;
    }

    /* renamed from: a */
    public void m14949a(long j11, long j12, long j13, long j14, boolean z11) {
    }

    /* renamed from: b */
    public void m14977b(int i11, int i12) {
        this.f14004F = i11;
        this.f14005G = i12;
    }

    /* renamed from: c */
    public void m14986c(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        if (this.f14018T == null) {
            this.f14018T = new C5194d(appBaseMap);
            MapViewInterface mapView = this.f14016R.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f14018T);
                m14906F();
            }
        }
        this.f14039w.ShowLayers(this.f14018T.mLayerID, z11);
    }

    /* renamed from: d */
    public void m14991d(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        this.f14029m = z11;
        appBaseMap.ShowHotMap(z11, 0);
    }

    /* renamed from: e */
    public boolean m14995e(Bundle bundle) {
        if (this.f14039w == null) {
            return false;
        }
        C5007x c5007x = new C5007x();
        this.f14036t = c5007x;
        long jAddLayer = this.f14039w.AddLayer(c5007x.f13994c, c5007x.f13995d, c5007x.f13993b);
        if (jAddLayer != 0) {
            this.f14036t.f13992a = jAddLayer;
            synchronized (this.f14040x) {
                this.f14040x.add(this.f14036t);
            }
            bundle.putLong("sdktileaddr", jAddLayer);
            if (m14915h(bundle) && m14916m(bundle)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m14998f(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        this.f14025i = z11;
        if (this.f14018T == null) {
            this.f14018T = new C5194d(appBaseMap);
            MapViewInterface mapView = this.f14016R.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f14018T);
                m14906F();
            }
        }
        this.f14039w.ShowLayers(this.f14018T.mLayerID, z11);
    }

    /* renamed from: g */
    public void m15001g(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(z11);
        }
    }

    /* renamed from: h */
    public void m15002h() {
    }

    /* renamed from: i */
    public AppBaseMap m15004i() {
        return this.f14039w;
    }

    /* renamed from: j */
    public boolean m15009j() {
        return false;
    }

    /* renamed from: k */
    public void m15010k(Bundle bundle) {
        C4990g c4990g;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4990g = this.f14001C) == null) {
            return;
        }
        appBaseMap.updateHeatMapData(c4990g.f13992a, bundle);
    }

    /* renamed from: l */
    public String m15013l() {
        return null;
    }

    /* renamed from: n */
    public MapBaseIndoorMapInfo m15018n() {
        String strGetFocusedBaseIndoorMapInfo;
        String str;
        String strOptString;
        String strOptString2 = "";
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (strGetFocusedBaseIndoorMapInfo = appBaseMap.GetFocusedBaseIndoorMapInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        try {
            JSONObject jSONObject = new JSONObject(strGetFocusedBaseIndoorMapInfo);
            strOptString = jSONObject.optString("focusindoorid");
            try {
                strOptString2 = jSONObject.optString("curfloor");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("floorlist");
                if (jSONArrayOptJSONArray != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        arrayList.add(jSONArrayOptJSONArray.get(i11).toString());
                    }
                }
            } catch (JSONException e11) {
                e = e11;
                str = strOptString2;
                strOptString2 = strOptString;
                e.printStackTrace();
                String str2 = str;
                strOptString = strOptString2;
                strOptString2 = str2;
                return new MapBaseIndoorMapInfo(strOptString, strOptString2, arrayList);
            }
        } catch (JSONException e12) {
            e = e12;
            str = "";
        }
        return new MapBaseIndoorMapInfo(strOptString, strOptString2, arrayList);
    }

    /* renamed from: o */
    public void m15021o(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        this.f14026j = z11;
        LocationOverlay locationOverlay = this.f14017S;
        if (locationOverlay != null) {
            appBaseMap.ShowLayers(locationOverlay.mLayerID, z11);
            return;
        }
        MapViewInterface mapView = this.f14016R.getMapView();
        if (mapView != null) {
            LocationOverlay locationOverlay2 = new LocationOverlay(this.f14039w);
            this.f14017S = locationOverlay2;
            mapView.addOverlay(locationOverlay2);
        }
    }

    /* renamed from: p */
    public void m15023p(boolean z11) {
        if (this.f14039w == null || m15032u() == MapLanguage.ENGLISH.ordinal()) {
            Log.e("baidumapsdk", "Opening custom map is not support after setting English map");
            return;
        }
        this.f14019U = z11;
        this.f14039w.setCustomStyleEnable(z11);
        if (OpenLogUtil.isMapLogEnable()) {
            C4979b.m14854a().m14857a("CustomMap setMapCustomEnable enable = " + z11);
        }
    }

    /* renamed from: q */
    public void m15025q(boolean z11) {
        this.f14035s = z11;
    }

    /* renamed from: r */
    public void m15026r(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        if (z11) {
            if (this.f14013O) {
                return;
            }
            appBaseMap.SwitchLayer(appBaseMap.getLayerIDByTag("indoorlayer"), this.f14042z.f13992a);
            this.f14013O = true;
            return;
        }
        if (this.f14013O) {
            appBaseMap.SwitchLayer(this.f14042z.f13992a, appBaseMap.getLayerIDByTag("indoorlayer"));
            this.f14013O = false;
        }
    }

    /* renamed from: s */
    public void m15029s(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setOverlookGestureEnable(z11);
        this.f14030n = z11;
    }

    /* renamed from: t */
    public void m15031t(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.set3DGestureEnable(z11);
        this.f14034r = z11;
    }

    /* renamed from: u */
    public void m15033u(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController != null) {
            mapController.setSDKLayerBelowBmLayer(z11);
        }
    }

    /* renamed from: v */
    public void m15035v(boolean z11) {
        if (this.f14039w == null) {
            return;
        }
        this.f14024h = z11;
        m14910a();
        this.f14039w.ShowSatelliteMap(this.f14024h);
        MapController mapController = this.f14016R;
        if (mapController != null) {
            if (z11) {
                mapController.setMapTheme(2, new Bundle());
            } else {
                mapController.setMapTheme(1, new Bundle());
            }
        }
    }

    /* renamed from: w */
    public void m15037w(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setCanTouchMove(z11);
        this.f14031o = z11;
    }

    /* renamed from: x */
    public void m15039x(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        this.f14023g = z11;
        appBaseMap.ShowTrafficMap(z11);
    }

    /* renamed from: y */
    public float m15040y() {
        MapController mapController = this.f14016R;
        return mapController != null ? mapController.mMaxZoomLevel : this.f14020d;
    }

    /* renamed from: z */
    public void m15042z(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setEnableZoom(z11);
        this.f14032p = z11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14043a;

        static {
            int[] iArr = new int[MapLayer.values().length];
            f14043a = iArr;
            try {
                iArr[MapLayer.MAP_LAYER_LOCATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14043a[MapLayer.MAP_LAYER_OVERLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14043a[MapLayer.BM_LAYER_OVERLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14043a[MapLayer.MAP_LAYER_HEATMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14043a[MapLayer.MAP_LAYER_HEXAGONMAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.b$b */
    public static class b {

        /* renamed from: a */
        public Bundle f14044a;

        public b(Bundle bundle) {
            this.f14044a = bundle;
        }
    }

    /* renamed from: G */
    private void m14907G() {
        this.f14040x = new CopyOnWriteArrayList();
        this.f14041y = new HashMap<>();
        C5005v c5005v = new C5005v();
        this.f14042z = c5005v;
        m14911a(c5005v);
        this.f14041y.put(MapLayer.MAP_LAYER_OVERLAY, this.f14042z);
        m14920B(false);
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(false);
        }
    }

    /* renamed from: R */
    private void m14908R() {
        MapController mapController = this.f14016R;
        if (mapController == null || mapController.mIsMoving) {
            return;
        }
        mapController.mIsMoving = true;
        mapController.mIsAnimating = false;
        if (this.f14038v != null) {
            C5002s c5002sM15036w = m15036w();
            for (int i11 = 0; i11 < this.f14038v.size(); i11++) {
                InterfaceC5223w interfaceC5223w = this.f14038v.get(i11);
                if (interfaceC5223w != null) {
                    interfaceC5223w.mo14309a(c5002sM15036w);
                }
            }
        }
    }

    /* renamed from: h */
    private boolean m14915h(Bundle bundle) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.addSDKTileData(bundle);
    }

    /* renamed from: H */
    public boolean m14928H() {
        return this.f14029m;
    }

    /* renamed from: I */
    public boolean m14929I() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.IsBaseIndoorMapMode();
    }

    /* renamed from: J */
    public boolean m14930J() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basemap"));
    }

    /* renamed from: K */
    public boolean m14931K() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.getDrawHouseHeightEnable();
    }

    /* renamed from: L */
    public boolean m14932L() {
        return this.f14030n;
    }

    /* renamed from: M */
    public boolean m14933M() {
        return this.f14034r;
    }

    /* renamed from: N */
    public boolean m14934N() {
        return this.f14024h;
    }

    /* renamed from: O */
    public boolean m14935O() {
        return this.f14031o;
    }

    /* renamed from: P */
    public boolean m14936P() {
        return this.f14023g;
    }

    /* renamed from: Q */
    public boolean m14937Q() {
        return this.f14032p;
    }

    /* renamed from: S */
    public boolean m14938S() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basepoi"));
        }
        return false;
    }

    /* renamed from: T */
    public void m14939T() {
        C5007x c5007x;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c5007x = this.f14036t) == null) {
            return;
        }
        appBaseMap.RemoveLayer(c5007x.f13992a);
        this.f14040x.remove(this.f14036t);
    }

    /* renamed from: U */
    public void m14940U() {
        if (this.f14039w == null) {
            return;
        }
        synchronized (this.f14040x) {
            try {
                for (AbstractC4984a abstractC4984a : this.f14040x) {
                    if (abstractC4984a instanceof C4990g) {
                        this.f14039w.ShowLayers(abstractC4984a.f13992a, false);
                    } else {
                        this.f14039w.ShowLayers(abstractC4984a.f13992a, true);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f14039w.ShowTrafficMap(false);
    }

    /* renamed from: V */
    public void m14941V() {
        C4990g c4990g;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4990g = this.f14001C) == null) {
            return;
        }
        appBaseMap.startHeatMapFrameAnimation(c4990g.f13992a);
    }

    /* renamed from: W */
    public void m14942W() {
        C4990g c4990g;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4990g = this.f14001C) == null) {
            return;
        }
        appBaseMap.stopHeatMapFrameAnimation(c4990g.f13992a);
    }

    /* renamed from: a */
    public void m14963a(BmLayer bmLayer) {
        this.f13999A = bmLayer;
    }

    @Override // com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface, com.baidu.platform.comjni.map.basemap.InterfaceC5259a
    public boolean hasLayer(long j11) {
        synchronized (this.f14040x) {
            try {
                Iterator<AbstractC4984a> it = this.f14040x.iterator();
                while (it.hasNext()) {
                    if (it.next().f13992a == j11) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public void m15005i(Bundle bundle) {
        if (this.f14039w == null) {
            return;
        }
        m14985c(bundle);
        this.f14039w.removeOneOverlayItem(bundle);
    }

    /* renamed from: j */
    public void m15007j(Bundle bundle) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setMapBackgroundImage(bundle);
    }

    /* renamed from: l */
    public void m15014l(Bundle bundle) {
        if (this.f14039w == null) {
            return;
        }
        m14985c(bundle);
        m14951a(bundle);
        this.f14039w.updateOneOverlayItem(bundle);
    }

    @Override // com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface, com.baidu.platform.comjni.map.basemap.InterfaceC5259a
    public int mapLayerDataReq(Bundle bundle, long j11, int i11) {
        C4990g c4990g = this.f14001C;
        if (c4990g != null && j11 == c4990g.f13992a && this.f14003E != null) {
            int i12 = bundle.getInt("zoom");
            bundle.putBundle(RemoteMessageConst.MessageBody.PARAM, this.f14003E.mo14334a(bundle.getInt("index"), i12));
            return this.f14001C.f14144e;
        }
        C5007x c5007x = this.f14036t;
        if (c5007x == null || j11 != c5007x.f13992a) {
            return 0;
        }
        bundle.putBundle(RemoteMessageConst.MessageBody.PARAM, this.f14037u.mo14335a(bundle.getInt("x"), bundle.getInt("y"), bundle.getInt("zoom"), null));
        return this.f14036t.f14144e;
    }

    /* renamed from: q */
    public MapStatusUpdate m15024q() {
        return this.f14012N;
    }

    /* renamed from: a */
    private void m14913a(MapController mapController) {
        if (!JNIInitializer.isResourceInited()) {
            synchronized (JNIInitializer.class) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ExecutorServiceC5463a.f15950g, 1);
        bundle.putDouble("level", 12.0d);
        bundle.putDouble("centerptx", 1.295815798E7d);
        bundle.putDouble("centerpty", 4825999.74d);
        bundle.putDouble("centerptz", 0.0d);
        bundle.putInt(StudyStatistics.LEFT, 0);
        bundle.putInt("top", 0);
        int screenHeight = SysOSUtil.getInstance().getScreenHeight();
        bundle.putInt(StudyStatistics.RIGHT, SysOSUtil.getInstance().getScreenWidth());
        bundle.putInt("bottom", screenHeight);
        bundle.putString("modulePath", SysOSUtil.getInstance().getOutputDirPath());
        bundle.putString("appSdcardPath", SysOSUtil.getInstance().getExternalFilesDir());
        bundle.putString("appCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putString("appSecondCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putInt("mapTmpMax", EnvironmentUtilities.getMapTmpStgMax());
        bundle.putInt("domTmpMax", EnvironmentUtilities.getDomTmpStgMax());
        bundle.putInt("itsTmpMax", EnvironmentUtilities.getItsTmpStgMax());
        bundle.putInt("ssgTmpMax", EnvironmentUtilities.getSsgTmpStgMax());
        mapController.initMapResources(bundle);
    }

    /* renamed from: A */
    public float[] m14918A() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getViewMatrix();
    }

    /* renamed from: C */
    public double m14921C() {
        return m15036w().f14128m;
    }

    /* renamed from: E */
    public void m14925E(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basepoi"), z11);
        }
    }

    /* renamed from: b */
    public boolean m14982b(ParticleEffectType particleEffectType) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            return appBaseMap.showParticleEffectByType(particleEffectType.getType());
        }
        return false;
    }

    /* renamed from: g */
    public void m15000g(Bundle bundle) {
        C4990g c4990g;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4990g = this.f14001C) == null) {
            return;
        }
        appBaseMap.initHeatMapData(c4990g.f13992a, bundle);
    }

    /* renamed from: k */
    public boolean m15012k() {
        return this.f14025i;
    }

    /* renamed from: u */
    public int m15032u() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.getMapLanguage();
    }

    /* renamed from: d */
    public void m14988d() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ClearSDKLayer(this.f14042z.f13992a);
    }

    /* renamed from: h */
    public void m15003h(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickMoveZoomEnable(z11);
    }

    /* renamed from: j */
    public void m15008j(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setEnlargeCenterWithDoubleClickEnable(z11);
    }

    /* renamed from: k */
    public void m15011k(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setFlingEnable(z11);
    }

    /* renamed from: s */
    public String m15028s() {
        return this.f14019U ? "" : "GS(2022)460号";
    }

    /* renamed from: t */
    public String m15030t() {
        return this.f14019U ? "" : "长地万方\nMapbox\nMapKin\n樂客LocalKing PalmCit\nESO DigitalGlobal spaceview\nOSRM Copyright ©2017, Project OSRMcontributors, all rights reserved\nHERE© 2019 HERE, all rights reserved\nOpenStreetMap© OpenStreetMapContributor;(OSMF)";
    }

    /* renamed from: w */
    public C5002s m15036w() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus();
        C5002s c5002s = new C5002s();
        c5002s.m15111a(bundleGetMapStatus);
        return c5002s;
    }

    /* renamed from: x */
    public LatLngBounds m15038x() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle mapStatusLimits = appBaseMap.getMapStatusLimits();
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        int i11 = mapStatusLimits.getInt("maxCoorx");
        int i12 = mapStatusLimits.getInt("minCoorx");
        builder.include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("minCoory"), i11))).include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("maxCoory"), i12)));
        return builder.build();
    }

    /* renamed from: y */
    public void m15041y(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setTwoTouchClickZoomEnabled(z11);
    }

    /* renamed from: z */
    public float[] m15043z() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getProjectionMatrix();
    }

    /* renamed from: b */
    public void m14976b(int i11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setBackgroundColor(i11);
    }

    /* renamed from: g */
    public void m14999g() {
        LocationOverlay locationOverlay = this.f14017S;
        if (locationOverlay != null) {
            locationOverlay.clearLocationLayerData(null);
        }
    }

    /* renamed from: i */
    public void m15006i(boolean z11) {
        MapController mapController = this.f14016R;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickZoom(z11);
    }

    /* renamed from: m */
    public void m15017m(boolean z11) {
        if (this.f14039w == null) {
            return;
        }
        if (this.f14002D == null) {
            C4992i c4992i = new C4992i();
            this.f14002D = c4992i;
            m14911a(c4992i);
        }
        this.f14028l = z11;
        this.f14039w.ShowLayers(this.f14002D.f13992a, z11);
    }

    /* renamed from: D */
    public void m14924D(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        this.f14039w.ShowLayers(appBaseMap.getLayerIDByTag("opgrid"), z11);
    }

    /* renamed from: d */
    public void m14990d(Bundle bundle) {
        if (this.f14039w == null) {
            return;
        }
        m14985c(bundle);
        m14951a(bundle);
        this.f14039w.addOneOverlayItem(bundle);
    }

    /* renamed from: l */
    public void m15015l(boolean z11) {
        if (this.f14039w == null) {
            return;
        }
        if (this.f14001C == null) {
            C4990g c4990g = new C4990g();
            this.f14001C = c4990g;
            m14911a(c4990g);
        }
        this.f14027k = z11;
        this.f14039w.ShowLayers(this.f14001C.f13992a, z11);
    }

    /* renamed from: b */
    public void m14980b(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setDrawHouseHeightEnable(z11);
    }

    /* renamed from: c */
    public boolean m14987c() {
        AppBaseMap appBaseMap;
        C5007x c5007x = this.f14036t;
        if (c5007x == null || (appBaseMap = this.f14039w) == null) {
            return false;
        }
        return appBaseMap.cleanSDKTileDataCache(c5007x.f13992a);
    }

    /* renamed from: o */
    public int m15020o() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return 1;
        }
        appBaseMap.getFontSizeLevel();
        return 1;
    }

    /* renamed from: p */
    public int m15022p() {
        return this.f14005G;
    }

    /* renamed from: r */
    public boolean m15027r() {
        return this.f14026j;
    }

    /* renamed from: v */
    public String m15034v() {
        return this.f14019U ? "" : "甲测资字11111342";
    }

    /* renamed from: b */
    public void m14981b(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.removeOverlayItems(bundleArr);
    }

    /* renamed from: f */
    public LatLngBounds m14996f(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int i11 = bundle.getInt("type");
        String string = bundle.getString("encodedPoints");
        LatLngBounds latLngBoundsBuild = new LatLngBounds.Builder().build();
        int i12 = bundle.getInt("encodePointType");
        if (string == null || string.length() <= 0 || !(i11 == EnumC4987d.prism.ordinal() || i11 == EnumC4987d.polygon.ordinal())) {
            return latLngBoundsBuild;
        }
        ArrayList<LatLng> arrayListM16570a = C5239g.m16567a().m16570a(string, i12);
        if (arrayListM16570a == null || arrayListM16570a.size() <= 0) {
            return null;
        }
        int size = arrayListM16570a.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i13 = 0; i13 < size; i13++) {
            GeoPoint geoPointLl2mcDirect = CoordUtil.ll2mcDirect(arrayListM16570a.get(i13));
            dArr[i13] = geoPointLl2mcDirect.getLongitudeE6();
            dArr2[i13] = geoPointLl2mcDirect.getLatitudeE6();
        }
        Point point = new Point();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(arrayListM16570a.get(0));
        Rect rect = new Rect((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6(), (int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6());
        for (int i14 = 1; i14 < size; i14++) {
            int i15 = (int) dArr[i14];
            point.x = i15;
            point.y = (int) dArr2[i14];
            rect.set(Math.min(rect.left, i15), Math.max(rect.top, point.y), Math.max(rect.right, point.x), Math.min(rect.bottom, point.y));
        }
        GeoPoint geoPoint = new GeoPoint(rect.bottom, rect.left);
        GeoPoint geoPoint2 = new GeoPoint(rect.top, rect.right);
        LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
        return new LatLngBounds.Builder().include(latLngMc2ll).include(CoordUtil.mc2ll(geoPoint2)).build();
    }

    /* renamed from: c */
    public void m14985c(Bundle bundle) {
        if (bundle.get(RemoteMessageConst.MessageBody.PARAM) != null) {
            Bundle bundle2 = (Bundle) bundle.get(RemoteMessageConst.MessageBody.PARAM);
            int i11 = bundle2.getInt("type");
            if (i11 == EnumC4987d.ground.ordinal()) {
                bundle2.putLong("layer_addr", this.f14042z.f13992a);
                return;
            }
            if (i11 >= EnumC4987d.arc.ordinal()) {
                bundle2.putLong("layer_addr", this.f14042z.f13992a);
                return;
            } else if (i11 == EnumC4987d.popup.ordinal()) {
                bundle2.putLong("layer_addr", this.f14042z.f13992a);
                return;
            } else {
                bundle2.putLong("layer_addr", this.f14042z.f13992a);
                return;
            }
        }
        int i12 = bundle.getInt("type");
        if (i12 == EnumC4987d.ground.ordinal()) {
            bundle.putLong("layer_addr", this.f14042z.f13992a);
            return;
        }
        if (i12 >= EnumC4987d.arc.ordinal()) {
            bundle.putLong("layer_addr", this.f14042z.f13992a);
        } else if (i12 == EnumC4987d.popup.ordinal()) {
            bundle.putLong("layer_addr", this.f14042z.f13992a);
        } else {
            bundle.putLong("layer_addr", this.f14042z.f13992a);
        }
    }

    /* renamed from: d */
    public void m14989d(int i11) {
        C4990g c4990g;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4990g = this.f14001C) == null) {
            return;
        }
        appBaseMap.setHeatMapFrameAnimationIndex(c4990g.f13992a, i11);
    }

    /* renamed from: B */
    public int m14919B() {
        return this.f14004F;
    }

    /* renamed from: b */
    public boolean m14983b(String str, String str2) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.SwitchBaseIndoorMapFloor(str, str2);
    }

    /* renamed from: m */
    public C5002s m15016m() {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus(false);
        C5002s c5002s = new C5002s();
        c5002s.m15111a(bundleGetMapStatus);
        return c5002s;
    }

    /* renamed from: e */
    public void m14994e(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basemap"), z11);
    }

    /* renamed from: b */
    public void m14979b(Bundle bundle) {
        C4992i c4992i;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4992i = this.f14002D) == null) {
            return;
        }
        appBaseMap.addHexagonMapData(c4992i.f13992a, bundle);
    }

    /* renamed from: n */
    public void m15019n(boolean z11) {
        this.f14016R.setInertialAnimation(z11);
    }

    /* renamed from: e */
    public void m14992e() {
        C4990g c4990g;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4990g = this.f14001C) == null) {
            return;
        }
        appBaseMap.clearHeatMapLayerCache(c4990g.f13992a);
        this.f14039w.UpdateLayers(this.f14001C.f13992a);
    }

    /* renamed from: F */
    public boolean m14927F(boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return false;
        }
        long layerIDByTag = appBaseMap.getLayerIDByTag("carnavinode");
        long layerIDByTag2 = this.f14039w.getLayerIDByTag(MapController.ANDROID_SDK_LAYER_TAG);
        if (layerIDByTag != 0 && layerIDByTag2 != 0) {
            if (z11) {
                if (!this.f14015Q) {
                    boolean zSwitchLayer = this.f14039w.SwitchLayer(layerIDByTag, layerIDByTag2);
                    this.f14015Q = true;
                    return zSwitchLayer;
                }
            } else if (this.f14015Q) {
                boolean zSwitchLayer2 = this.f14039w.SwitchLayer(layerIDByTag2, layerIDByTag);
                this.f14015Q = false;
                return zSwitchLayer2;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m14978b(Point point) {
        MapController mapController = this.f14016R;
        if (mapController == null || point == null) {
            return;
        }
        mapController.setPointGesturesCenter(point);
    }

    /* renamed from: b */
    public void m14975b() {
        MapController mapController = this.f14016R;
        if (mapController == null || mapController.mIsMoving || mapController.mIsAnimating) {
            return;
        }
        mapController.mIsAnimating = true;
        if (this.f14038v == null) {
            return;
        }
        C5002s c5002sM15036w = m15036w();
        for (int i11 = 0; i11 < this.f14038v.size(); i11++) {
            InterfaceC5223w interfaceC5223w = this.f14038v.get(i11);
            if (interfaceC5223w != null) {
                interfaceC5223w.mo14309a(c5002sM15036w);
            }
        }
    }

    /* renamed from: e */
    public void m14993e(int i11) {
        if (this.f14039w != null && (!this.f14019U || i11 != MapLanguage.ENGLISH.ordinal())) {
            this.f14039w.setMapLanguage(i11);
        } else {
            Log.e("baidumapsdk", "Opening English map is not supported after setting custom map");
        }
    }

    /* renamed from: a */
    private void m14914a(String str, String str2, long j11) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            cls.getMethod(str2, Long.TYPE).invoke(cls.newInstance(), Long.valueOf(j11));
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m14984c(int i11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.setFontSizeLevel(i11);
        }
    }

    /* renamed from: a */
    private void m14912a(C5000q c5000q) {
        if (c5000q == null) {
            c5000q = new C5000q();
        }
        boolean z11 = c5000q.f14110f;
        this.f14030n = z11;
        this.f14034r = c5000q.f14108d;
        this.f14031o = c5000q.f14109e;
        this.f14032p = c5000q.f14111g;
        m15029s(z11);
        m15031t(this.f14034r);
        m15037w(this.f14031o);
        m15042z(this.f14032p);
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.SetMapControlMode(EnumC4999p.DEFAULT.ordinal());
        boolean z12 = c5000q.f14106b;
        this.f14025i = z12;
        if (z12) {
            if (this.f14018T == null) {
                this.f14018T = new C5194d(this.f14039w);
                MapViewInterface mapView = this.f14016R.getMapView();
                if (mapView != null) {
                    mapView.addOverlay(this.f14018T);
                    m14906F();
                }
            }
            this.f14039w.ShowLayers(this.f14018T.mLayerID, true);
            this.f14039w.ResetImageRes();
        }
        int i11 = c5000q.f14107c;
        if (i11 == 2) {
            m15035v(true);
        }
        if (i11 == 3) {
            if (m14938S()) {
                m14925E(false);
            }
            if (m14926E()) {
                m14922C(false);
            }
            m14994e(false);
            m14920B(false);
        }
    }

    public C4985b(Context context, MapSurfaceView mapSurfaceView, C5000q c5000q, String str, int i11) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        MapController mapController = new MapController();
        this.f14016R = mapController;
        mapController.initAppBaseMap();
        m14913a(this.f14016R);
        mapSurfaceView.setMapController(this.f14016R);
        this.f14039w = this.f14016R.getBaseMap();
        m14914a("com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap", "setId", this.f14016R.getMapId());
        m14907G();
        m14912a(c5000q);
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.SetSDKLayerCallback(this);
        }
        this.f14016R.onResume();
    }

    /* renamed from: f */
    public void m14997f() {
        C4992i c4992i;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || (c4992i = this.f14002D) == null) {
            return;
        }
        appBaseMap.clearHexagonLayerCache(c4992i.f13992a);
        this.f14039w.UpdateLayers(this.f14002D.f13992a);
    }

    /* renamed from: a */
    public boolean m14971a(Point point) {
        int i11;
        int i12;
        if (point != null && this.f14039w != null && (i11 = point.x) >= 0 && (i12 = point.y) >= 0) {
            f13997b = i11;
            f13998c = i12;
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("x", f13997b);
                jSONObject2.put("y", f13998c);
                jSONObject2.put("hidetime", 1000);
                jSONArray.put(jSONObject2);
                jSONObject.put("dataset", jSONArray);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (this.f14018T != null) {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    this.f14018T.setData(jSONObject.toString());
                }
                this.f14018T.UpdateOverlay();
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m14950a(Bitmap bitmap) {
        Bundle bundle;
        if (this.f14039w == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", 0);
            jSONObject2.put("x", f13997b);
            jSONObject2.put("y", f13998c);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (bitmap == null) {
            bundle = null;
        } else {
            Bundle bundle2 = new Bundle();
            Bundle bundle3 = new Bundle();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            bundle3.putByteArray("imgData", byteBufferAllocate.array());
            bundle3.putString("imgKey", bitmap.hashCode() + "_" + System.currentTimeMillis());
            bundle3.putInt("imgH", bitmap.getHeight());
            bundle3.putInt("imgW", bitmap.getWidth());
            bundle3.putInt("hasIcon", 1);
            bundle2.putBundle("iconData", bundle3);
            bundle = bundle2;
        }
        if (this.f14018T != null) {
            if (!TextUtils.isEmpty(jSONObject.toString())) {
                this.f14018T.setData(jSONObject.toString());
            }
            if (bundle != null) {
                this.f14018T.setParam(bundle);
            }
            this.f14018T.UpdateOverlay();
        }
    }

    /* renamed from: a */
    public void m14947a(float f11, float f12) {
        this.f14020d = f11;
        this.f14022f = f11;
        this.f14021e = f12;
        MapController mapController = this.f14016R;
        if (mapController != null) {
            mapController.setMaxAndMinZoomLevel(f11, f12);
        }
        if (this.f14039w != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("maxLevel", (int) f11);
            bundle.putInt("minLevel", (int) f12);
            this.f14039w.setMaxAndMinZoomLevel(bundle);
        }
    }

    /* renamed from: a */
    private void m14910a() {
        if (!this.f14027k && !this.f14024h && !this.f14023g && !this.f14029m) {
            float f11 = this.f14022f;
            this.f14020d = f11;
            MapController mapController = this.f14016R;
            if (mapController != null) {
                mapController.mMaxZoomLevel = f11;
                return;
            }
            return;
        }
        if (this.f14020d > 20.0f) {
            this.f14020d = 20.0f;
            MapController mapController2 = this.f14016R;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 20.0f;
            }
        }
        if (m15036w().f14116a > 20.0f) {
            C5002s c5002sM15036w = m15036w();
            c5002sM15036w.f14116a = 20.0f;
            m14960a(c5002sM15036w);
        }
    }

    /* renamed from: a */
    public void m14956a(PoiTagType poiTagType, boolean z11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.setPoiTagEnable(poiTagType.ordinal(), z11);
        }
    }

    /* renamed from: a */
    public boolean m14974a(PoiTagType poiTagType) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            return appBaseMap.getPoiTagEnable(poiTagType.ordinal());
        }
        return false;
    }

    /* renamed from: a */
    public void m14955a(ParticleEffectType particleEffectType) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            appBaseMap.closeParticleEffectByType(particleEffectType.getType());
        }
    }

    /* renamed from: a */
    public boolean m14973a(ParticleEffectType particleEffectType, Bundle bundle) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap != null) {
            return appBaseMap.customParticleEffectByType(particleEffectType.getType(), bundle);
        }
        return false;
    }

    /* renamed from: a */
    private void m14911a(AbstractC4984a abstractC4984a) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        abstractC4984a.f13992a = appBaseMap.AddLayer(abstractC4984a.f13994c, abstractC4984a.f13995d, abstractC4984a.f13993b);
        synchronized (this.f14040x) {
            this.f14040x.add(abstractC4984a);
        }
    }

    /* renamed from: a */
    public void m14969a(boolean z11) {
        LocationOverlay locationOverlay;
        LocationOverlay locationOverlay2;
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        if (z11) {
            if (this.f14014P || (locationOverlay2 = this.f14017S) == null) {
                return;
            }
            appBaseMap.SwitchLayer(this.f14042z.f13992a, locationOverlay2.mLayerID);
            this.f14014P = true;
            return;
        }
        if (!this.f14014P || (locationOverlay = this.f14017S) == null) {
            return;
        }
        appBaseMap.SwitchLayer(locationOverlay.mLayerID, this.f14042z.f13992a);
        this.f14014P = false;
    }

    /* renamed from: a */
    public boolean m14972a(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.f14039w == null) {
            return false;
        }
        long jM14909a = m14909a(mapLayer);
        long jM14909a2 = m14909a(mapLayer2);
        if (jM14909a == -1 || jM14909a2 == -1) {
            return false;
        }
        boolean zSwitchLayer = this.f14039w.SwitchLayer(jM14909a, jM14909a2);
        this.f14039w.UpdateLayers(jM14909a2);
        return zSwitchLayer;
    }

    /* renamed from: a */
    public void m14953a(MapLayer mapLayer, boolean z11) {
        if (this.f14039w == null) {
            return;
        }
        long jM14909a = m14909a(mapLayer);
        if (jM14909a == -1) {
            return;
        }
        this.f14039w.SetLayersClickable(jM14909a, z11);
    }

    /* renamed from: a */
    private long m14909a(MapLayer mapLayer) {
        if (this.f14039w == null) {
            return -1L;
        }
        int i11 = a.f14043a[mapLayer.ordinal()];
        if (i11 == 1) {
            LocationOverlay locationOverlay = this.f14017S;
            if (locationOverlay != null) {
                return locationOverlay.mLayerID;
            }
            return -1L;
        }
        if (i11 == 2) {
            C5005v c5005v = this.f14042z;
            if (c5005v != null) {
                return c5005v.f13992a;
            }
            return -1L;
        }
        if (i11 == 3) {
            BmLayer bmLayer = this.f13999A;
            if (bmLayer != null) {
                return bmLayer.m16147c();
            }
            return -1L;
        }
        if (i11 != 4) {
            if (i11 == 5 && this.f14042z != null) {
                return this.f14002D.f13992a;
            }
            return -1L;
        }
        if (this.f14042z != null) {
            return this.f14001C.f13992a;
        }
        return -1L;
    }

    /* renamed from: a */
    public void m14948a(int i11) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.cleanCache(i11, true);
    }

    /* renamed from: a */
    public void m14962a(InterfaceC5006w interfaceC5006w) {
        this.f14037u = interfaceC5006w;
    }

    /* renamed from: a */
    public GeoPoint m14946a(int i11, int i12) {
        return this.f14016R.getMapView().getProjection().fromPixels(i11, i12);
    }

    /* renamed from: a */
    public Point m14944a(GeoPoint geoPoint) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f14016R.getMapView().getProjection().toPixels(geoPoint, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    /* renamed from: a */
    public Point m14945a(GeoPoint geoPoint, int i11) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f14016R.getMapView().getProjection().toPixels(geoPoint, i11, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    /* renamed from: a */
    public void m14951a(Bundle bundle) {
        if (bundle != null && bundle.containsKey("encodedPoints") && bundle.containsKey("encodePointType")) {
            int i11 = bundle.getInt("encodePointType");
            if (i11 == EncodePointType.BUILDINGINFO.ordinal() || i11 == EncodePointType.AOI.ordinal() || i11 == EncodePointType.RECOGNIZE_AOI.ordinal()) {
                m14952a(bundle, bundle.getString("encodedPoints"));
            }
        }
    }

    /* renamed from: a */
    public void m14952a(Bundle bundle, String str) {
        if (bundle == null || str == null || str.length() <= 0) {
            return;
        }
        ArrayList<LatLng> arrayListM16570a = C5239g.m16567a().m16570a(str, bundle.getInt("encodePointType"));
        if (arrayListM16570a == null || arrayListM16570a.size() <= 0) {
            return;
        }
        int size = arrayListM16570a.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i11 = 0; i11 < size; i11++) {
            GeoPoint geoPointLl2mcDirect = CoordUtil.ll2mcDirect(arrayListM16570a.get(i11));
            dArr[i11] = geoPointLl2mcDirect.getLongitudeE6();
            dArr2[i11] = geoPointLl2mcDirect.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
        GeoPoint geoPointLl2mcDirect2 = CoordUtil.ll2mcDirect(arrayListM16570a.get(0));
        bundle.putDouble("location_x", geoPointLl2mcDirect2.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mcDirect2.getLatitudeE6());
        if (bundle.getInt("has_dotted_stroke") == 1) {
            bundle.putDouble("dotted_stroke_location_x", geoPointLl2mcDirect2.getLongitudeE6());
            bundle.putDouble("dotted_stroke_location_y", geoPointLl2mcDirect2.getLatitudeE6());
        }
    }

    /* renamed from: a */
    public void m14970a(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null || bundleArr == null) {
            return;
        }
        appBaseMap.addOverlayItems(bundleArr, bundleArr.length);
    }

    /* renamed from: a */
    public void m14967a(String str, String str2) {
        AppBaseMap appBaseMap = this.f14039w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.initCustomStyle(str, str2);
    }

    /* renamed from: a */
    public float m14943a(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (!this.f14016R.mIsMapLoadFinish) {
            return 12.0f;
        }
        if (this.f14039w == null) {
            return 0.0f;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(StudyStatistics.LEFT, i11);
        bundle.putInt(StudyStatistics.RIGHT, i13);
        bundle.putInt("bottom", i14);
        bundle.putInt("top", i12);
        bundle.putInt("hasHW", 1);
        bundle.putInt("width", i15);
        bundle.putInt("height", i16);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(StudyStatistics.LEFT, 0);
        bundle2.putInt("bottom", i16);
        bundle2.putInt(StudyStatistics.RIGHT, i15);
        bundle2.putInt("top", 0);
        return this.f14039w.GetFZoomToBoundF(bundle, bundle2);
    }

    /* renamed from: a */
    public void m14968a(List<OverlayLocationData> list) {
        LocationOverlay locationOverlay = this.f14017S;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setLocationLayerData(list);
        this.f14017S.UpdateOverlay();
    }

    /* renamed from: a */
    public void m14966a(String str, Bundle bundle) {
        LocationOverlay locationOverlay = this.f14017S;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setData(str);
        this.f14017S.setParam(bundle);
        this.f14017S.UpdateOverlay();
    }

    /* renamed from: a */
    public void m14957a(LatLng latLng) {
        MapController mapController = this.f14016R;
        if (mapController == null || latLng == null) {
            return;
        }
        mapController.setLatLngGesturesCenter(latLng);
    }

    /* renamed from: a */
    public void m14964a(InterfaceC5223w interfaceC5223w) {
        if (interfaceC5223w == null || this.f14038v == null) {
            return;
        }
        this.f14016R.registMapViewListener(interfaceC5223w);
        this.f14038v.add(interfaceC5223w);
    }

    /* renamed from: a */
    public void m14965a(InterfaceC5224x interfaceC5224x) {
        if (interfaceC5224x == null) {
            return;
        }
        this.f14016R.setOverlayListener(interfaceC5224x);
    }

    /* renamed from: a */
    public void m14959a(InterfaceC4991h interfaceC4991h) {
        this.f14003E = interfaceC4991h;
    }

    /* renamed from: a */
    public void m14960a(C5002s c5002s) {
        if (this.f14039w == null || c5002s == null) {
            return;
        }
        Bundle bundleM15110a = c5002s.m15110a(this);
        bundleM15110a.putInt(ExecutorServiceC5463a.f15950g, 0);
        bundleM15110a.putInt("animatime", 0);
        m14908R();
        this.f14039w.SetMapStatus(bundleM15110a);
    }

    /* renamed from: a */
    public void m14961a(C5002s c5002s, int i11) {
        if (this.f14039w == null || c5002s == null) {
            return;
        }
        Bundle bundleM15110a = c5002s.m15110a(this);
        bundleM15110a.putInt(ExecutorServiceC5463a.f15950g, 1);
        bundleM15110a.putInt("animatime", i11);
        if (this.f14010L) {
            this.f14011M.add(new b(bundleM15110a));
        } else {
            m14975b();
            this.f14039w.SetMapStatus(bundleM15110a);
        }
    }

    /* renamed from: a */
    public void m14958a(LatLngBounds latLngBounds) {
        if (latLngBounds == null || this.f14039w == null) {
            return;
        }
        LatLng latLng = latLngBounds.northeast;
        LatLng latLng2 = latLngBounds.southwest;
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLng2);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc2.getLatitudeE6();
        int longitudeE62 = (int) geoPointLl2mc2.getLongitudeE6();
        int latitudeE62 = (int) geoPointLl2mc.getLatitudeE6();
        Bundle bundle = new Bundle();
        bundle.putInt("maxCoorx", longitudeE6);
        bundle.putInt("minCoory", latitudeE6);
        bundle.putInt("minCoorx", longitudeE62);
        bundle.putInt("maxCoory", latitudeE62);
        this.f14039w.setMapStatusLimits(bundle);
    }

    /* renamed from: a */
    public void m14954a(MapStatusUpdate mapStatusUpdate) {
        this.f14012N = mapStatusUpdate;
    }
}
