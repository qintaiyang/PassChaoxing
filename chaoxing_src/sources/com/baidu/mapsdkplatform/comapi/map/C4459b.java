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
import com.baidu.mapsdkplatform.comapi.commonutils.C4453b;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.map.C4668d;
import com.baidu.platform.comapi.map.InterfaceC4697w;
import com.baidu.platform.comapi.map.InterfaceC4698x;
import com.baidu.platform.comapi.map.LocationOverlay;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.baidu.platform.comapi.util.C4713g;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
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
public class C4459b implements MapSDKLayerDataInterface {

    /* renamed from: a */
    public static float f12269a = 1096.0f;

    /* renamed from: b */
    private static int f12270b;

    /* renamed from: c */
    private static int f12271c;

    /* renamed from: A */
    private BmLayer f12272A;

    /* renamed from: C */
    private C4464g f12274C;

    /* renamed from: D */
    private C4466i f12275D;

    /* renamed from: E */
    private InterfaceC4465h f12276E;

    /* renamed from: F */
    private int f12277F;

    /* renamed from: G */
    private int f12278G;

    /* renamed from: R */
    private MapController f12289R;

    /* renamed from: S */
    private LocationOverlay f12290S;

    /* renamed from: T */
    private C4668d f12291T;

    /* renamed from: g */
    private boolean f12296g;

    /* renamed from: h */
    private boolean f12297h;

    /* renamed from: t */
    private C4481x f12309t;

    /* renamed from: u */
    private InterfaceC4480w f12310u;

    /* renamed from: w */
    AppBaseMap f12312w;

    /* renamed from: x */
    private List<AbstractC4458a> f12313x;

    /* renamed from: y */
    private HashMap<MapLayer, AbstractC4458a> f12314y;

    /* renamed from: z */
    private C4479v f12315z;

    /* renamed from: d */
    public float f12293d = 22.0f;

    /* renamed from: e */
    public float f12294e = 4.0f;

    /* renamed from: f */
    public float f12295f = 22.0f;

    /* renamed from: i */
    private boolean f12298i = true;

    /* renamed from: j */
    private boolean f12299j = false;

    /* renamed from: k */
    private boolean f12300k = false;

    /* renamed from: l */
    private boolean f12301l = false;

    /* renamed from: m */
    private boolean f12302m = false;

    /* renamed from: n */
    private boolean f12303n = true;

    /* renamed from: o */
    boolean f12304o = true;

    /* renamed from: p */
    boolean f12305p = true;

    /* renamed from: q */
    boolean f12306q = false;

    /* renamed from: r */
    private boolean f12307r = true;

    /* renamed from: s */
    private boolean f12308s = false;

    /* renamed from: B */
    private boolean f12273B = false;

    /* renamed from: H */
    private boolean f12279H = false;

    /* renamed from: I */
    private boolean f12280I = false;

    /* renamed from: J */
    private long f12281J = 0;

    /* renamed from: K */
    private long f12282K = 0;

    /* renamed from: L */
    private boolean f12283L = false;

    /* renamed from: M */
    private Queue<b> f12284M = new LinkedList();

    /* renamed from: N */
    public MapStatusUpdate f12285N = null;

    /* renamed from: O */
    private boolean f12286O = false;

    /* renamed from: P */
    private boolean f12287P = false;

    /* renamed from: Q */
    private boolean f12288Q = false;

    /* renamed from: U */
    private boolean f12292U = false;

    /* renamed from: v */
    public List<InterfaceC4697w> f12311v = new CopyOnWriteArrayList();

    public C4459b(Context context, MapTextureView mapTextureView, C4474q c4474q, String str, int i9) throws JSONException {
        MapController mapController = new MapController();
        this.f12289R = mapController;
        mapController.initAppBaseMap();
        m11632a(this.f12289R);
        mapTextureView.attachBaseMapController(this.f12289R);
        this.f12312w = this.f12289R.getBaseMap();
        m11626G();
        m11631a(c4474q);
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.SetSDKLayerCallback(this);
        }
        this.f12289R.onResume();
    }

    /* renamed from: F */
    private void m11625F() throws JSONException {
        try {
            f12270b = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            f12271c = (int) (SysOSUtil.getInstance().getDensity() * 40.0f);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("x", f12270b);
            jSONObject2.put("y", f12270b);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
            C4668d c4668d = this.f12291T;
            if (c4668d != null) {
                c4668d.setData(jSONObject.toString());
                this.f12291T.UpdateOverlay();
            }
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: m */
    private boolean m11635m(Bundle bundle) {
        AppBaseMap appBaseMap;
        if (bundle == null || (appBaseMap = this.f12312w) == null) {
            return false;
        }
        boolean zUpdateSDKTile = appBaseMap.updateSDKTile(bundle);
        if (zUpdateSDKTile) {
            m11636A(zUpdateSDKTile);
            this.f12312w.UpdateLayers(this.f12309t.f12265a);
        }
        return zUpdateSDKTile;
    }

    /* renamed from: A */
    public void m11636A(boolean z9) {
        C4481x c4481x;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4481x = this.f12309t) == null) {
            return;
        }
        appBaseMap.ShowLayers(c4481x.f12265a, z9);
    }

    /* renamed from: B */
    public void m11639B(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        if (z9) {
            this.f12293d = 22.0f;
            this.f12295f = 22.0f;
            MapController mapController = this.f12289R;
            if (mapController != null) {
                mapController.mMaxZoomLevel = 22.0f;
            }
        } else {
            this.f12293d = 22.0f;
            this.f12295f = 22.0f;
            MapController mapController2 = this.f12289R;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 22.0f;
            }
        }
        appBaseMap.ShowBaseIndoorMap(z9);
    }

    /* renamed from: C */
    public void m11641C(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("poiindoormarklayer"), z9);
        }
    }

    /* renamed from: D */
    public void m11642D() {
        if (this.f12312w == null) {
            return;
        }
        synchronized (this.f12313x) {
            try {
                Iterator<AbstractC4458a> it = this.f12313x.iterator();
                while (it.hasNext()) {
                    this.f12312w.ShowLayers(it.next().f12265a, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: E */
    public boolean m11645E() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("poiindoormarklayer"));
        }
        return false;
    }

    /* renamed from: a */
    public void m11668a(long j9, long j10, long j11, long j12, boolean z9) {
    }

    /* renamed from: b */
    public void m11696b(int i9, int i10) {
        this.f12277F = i9;
        this.f12278G = i10;
    }

    /* renamed from: c */
    public void m11705c(boolean z9) throws JSONException {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        if (this.f12291T == null) {
            this.f12291T = new C4668d(appBaseMap);
            MapViewInterface mapView = this.f12289R.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f12291T);
                m11625F();
            }
        }
        this.f12312w.ShowLayers(this.f12291T.mLayerID, z9);
    }

    /* renamed from: d */
    public void m11710d(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        this.f12302m = z9;
        appBaseMap.ShowHotMap(z9, 0);
    }

    /* renamed from: e */
    public boolean m11714e(Bundle bundle) {
        if (this.f12312w == null) {
            return false;
        }
        C4481x c4481x = new C4481x();
        this.f12309t = c4481x;
        long jAddLayer = this.f12312w.AddLayer(c4481x.f12267c, c4481x.f12268d, c4481x.f12266b);
        if (jAddLayer != 0) {
            this.f12309t.f12265a = jAddLayer;
            synchronized (this.f12313x) {
                this.f12313x.add(this.f12309t);
            }
            bundle.putLong("sdktileaddr", jAddLayer);
            if (m11634h(bundle) && m11635m(bundle)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m11717f(boolean z9) throws JSONException {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        this.f12298i = z9;
        if (this.f12291T == null) {
            this.f12291T = new C4668d(appBaseMap);
            MapViewInterface mapView = this.f12289R.getMapView();
            if (mapView != null) {
                mapView.addOverlay(this.f12291T);
                m11625F();
            }
        }
        this.f12312w.ShowLayers(this.f12291T.mLayerID, z9);
    }

    /* renamed from: g */
    public void m11720g(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(z9);
        }
    }

    /* renamed from: h */
    public void m11721h() {
    }

    /* renamed from: i */
    public AppBaseMap m11723i() {
        return this.f12312w;
    }

    /* renamed from: j */
    public boolean m11728j() {
        return false;
    }

    /* renamed from: k */
    public void m11729k(Bundle bundle) {
        C4464g c4464g;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4464g = this.f12274C) == null) {
            return;
        }
        appBaseMap.updateHeatMapData(c4464g.f12265a, bundle);
    }

    /* renamed from: l */
    public String m11732l() {
        return null;
    }

    /* renamed from: n */
    public MapBaseIndoorMapInfo m11737n() {
        String strGetFocusedBaseIndoorMapInfo;
        String str;
        String strOptString;
        String strOptString2 = "";
        AppBaseMap appBaseMap = this.f12312w;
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
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                        arrayList.add(jSONArrayOptJSONArray.get(i9).toString());
                    }
                }
            } catch (JSONException e10) {
                e = e10;
                str = strOptString2;
                strOptString2 = strOptString;
                e.printStackTrace();
                String str2 = str;
                strOptString = strOptString2;
                strOptString2 = str2;
                return new MapBaseIndoorMapInfo(strOptString, strOptString2, arrayList);
            }
        } catch (JSONException e11) {
            e = e11;
            str = "";
        }
        return new MapBaseIndoorMapInfo(strOptString, strOptString2, arrayList);
    }

    /* renamed from: o */
    public void m11740o(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        this.f12299j = z9;
        LocationOverlay locationOverlay = this.f12290S;
        if (locationOverlay != null) {
            appBaseMap.ShowLayers(locationOverlay.mLayerID, z9);
            return;
        }
        MapViewInterface mapView = this.f12289R.getMapView();
        if (mapView != null) {
            LocationOverlay locationOverlay2 = new LocationOverlay(this.f12312w);
            this.f12290S = locationOverlay2;
            mapView.addOverlay(locationOverlay2);
        }
    }

    /* renamed from: p */
    public void m11742p(boolean z9) {
        if (this.f12312w == null || m11751u() == MapLanguage.ENGLISH.ordinal()) {
            Log.e("baidumapsdk", "Opening custom map is not support after setting English map");
            return;
        }
        this.f12292U = z9;
        this.f12312w.setCustomStyleEnable(z9);
        if (OpenLogUtil.isMapLogEnable()) {
            C4453b.m11573a().m11576a("CustomMap setMapCustomEnable enable = " + z9);
        }
    }

    /* renamed from: q */
    public void m11744q(boolean z9) {
        this.f12308s = z9;
    }

    /* renamed from: r */
    public void m11745r(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        if (z9) {
            if (this.f12286O) {
                return;
            }
            appBaseMap.SwitchLayer(appBaseMap.getLayerIDByTag("indoorlayer"), this.f12315z.f12265a);
            this.f12286O = true;
            return;
        }
        if (this.f12286O) {
            appBaseMap.SwitchLayer(this.f12315z.f12265a, appBaseMap.getLayerIDByTag("indoorlayer"));
            this.f12286O = false;
        }
    }

    /* renamed from: s */
    public void m11748s(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setOverlookGestureEnable(z9);
        this.f12303n = z9;
    }

    /* renamed from: t */
    public void m11750t(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.set3DGestureEnable(z9);
        this.f12307r = z9;
    }

    /* renamed from: u */
    public void m11752u(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController != null) {
            mapController.setSDKLayerBelowBmLayer(z9);
        }
    }

    /* renamed from: v */
    public void m11754v(boolean z9) {
        if (this.f12312w == null) {
            return;
        }
        this.f12297h = z9;
        m11629a();
        this.f12312w.ShowSatelliteMap(this.f12297h);
        MapController mapController = this.f12289R;
        if (mapController != null) {
            if (z9) {
                mapController.setMapTheme(2, new Bundle());
            } else {
                mapController.setMapTheme(1, new Bundle());
            }
        }
    }

    /* renamed from: w */
    public void m11756w(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setCanTouchMove(z9);
        this.f12304o = z9;
    }

    /* renamed from: x */
    public void m11758x(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        this.f12296g = z9;
        appBaseMap.ShowTrafficMap(z9);
    }

    /* renamed from: y */
    public float m11759y() {
        MapController mapController = this.f12289R;
        return mapController != null ? mapController.mMaxZoomLevel : this.f12293d;
    }

    /* renamed from: z */
    public void m11761z(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setEnableZoom(z9);
        this.f12305p = z9;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f12316a;

        static {
            int[] iArr = new int[MapLayer.values().length];
            f12316a = iArr;
            try {
                iArr[MapLayer.MAP_LAYER_LOCATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12316a[MapLayer.MAP_LAYER_OVERLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12316a[MapLayer.BM_LAYER_OVERLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12316a[MapLayer.MAP_LAYER_HEATMAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12316a[MapLayer.MAP_LAYER_HEXAGONMAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.b$b */
    public static class b {

        /* renamed from: a */
        public Bundle f12317a;

        public b(Bundle bundle) {
            this.f12317a = bundle;
        }
    }

    /* renamed from: G */
    private void m11626G() {
        this.f12313x = new CopyOnWriteArrayList();
        this.f12314y = new HashMap<>();
        C4479v c4479v = new C4479v();
        this.f12315z = c4479v;
        m11630a(c4479v);
        this.f12314y.put(MapLayer.MAP_LAYER_OVERLAY, this.f12315z);
        m11639B(false);
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.setDEMEnable(false);
        }
    }

    /* renamed from: R */
    private void m11627R() {
        MapController mapController = this.f12289R;
        if (mapController == null || mapController.mIsMoving) {
            return;
        }
        mapController.mIsMoving = true;
        mapController.mIsAnimating = false;
        if (this.f12311v != null) {
            C4476s c4476sM11755w = m11755w();
            for (int i9 = 0; i9 < this.f12311v.size(); i9++) {
                InterfaceC4697w interfaceC4697w = this.f12311v.get(i9);
                if (interfaceC4697w != null) {
                    interfaceC4697w.mo11028a(c4476sM11755w);
                }
            }
        }
    }

    /* renamed from: h */
    private boolean m11634h(Bundle bundle) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.addSDKTileData(bundle);
    }

    /* renamed from: H */
    public boolean m11647H() {
        return this.f12302m;
    }

    /* renamed from: I */
    public boolean m11648I() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.IsBaseIndoorMapMode();
    }

    /* renamed from: J */
    public boolean m11649J() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basemap"));
    }

    /* renamed from: K */
    public boolean m11650K() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.getDrawHouseHeightEnable();
    }

    /* renamed from: L */
    public boolean m11651L() {
        return this.f12303n;
    }

    /* renamed from: M */
    public boolean m11652M() {
        return this.f12307r;
    }

    /* renamed from: N */
    public boolean m11653N() {
        return this.f12297h;
    }

    /* renamed from: O */
    public boolean m11654O() {
        return this.f12304o;
    }

    /* renamed from: P */
    public boolean m11655P() {
        return this.f12296g;
    }

    /* renamed from: Q */
    public boolean m11656Q() {
        return this.f12305p;
    }

    /* renamed from: S */
    public boolean m11657S() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            return appBaseMap.LayersIsShow(appBaseMap.getLayerIDByTag("basepoi"));
        }
        return false;
    }

    /* renamed from: T */
    public void m11658T() {
        C4481x c4481x;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4481x = this.f12309t) == null) {
            return;
        }
        appBaseMap.RemoveLayer(c4481x.f12265a);
        this.f12313x.remove(this.f12309t);
    }

    /* renamed from: U */
    public void m11659U() {
        if (this.f12312w == null) {
            return;
        }
        synchronized (this.f12313x) {
            try {
                for (AbstractC4458a abstractC4458a : this.f12313x) {
                    if (abstractC4458a instanceof C4464g) {
                        this.f12312w.ShowLayers(abstractC4458a.f12265a, false);
                    } else {
                        this.f12312w.ShowLayers(abstractC4458a.f12265a, true);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12312w.ShowTrafficMap(false);
    }

    /* renamed from: V */
    public void m11660V() {
        C4464g c4464g;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4464g = this.f12274C) == null) {
            return;
        }
        appBaseMap.startHeatMapFrameAnimation(c4464g.f12265a);
    }

    /* renamed from: W */
    public void m11661W() {
        C4464g c4464g;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4464g = this.f12274C) == null) {
            return;
        }
        appBaseMap.stopHeatMapFrameAnimation(c4464g.f12265a);
    }

    /* renamed from: a */
    public void m11682a(BmLayer bmLayer) {
        this.f12272A = bmLayer;
    }

    @Override // com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface, com.baidu.platform.comjni.map.basemap.InterfaceC4733a
    public boolean hasLayer(long j9) {
        synchronized (this.f12313x) {
            try {
                Iterator<AbstractC4458a> it = this.f12313x.iterator();
                while (it.hasNext()) {
                    if (it.next().f12265a == j9) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public void m11724i(Bundle bundle) {
        if (this.f12312w == null) {
            return;
        }
        m11704c(bundle);
        this.f12312w.removeOneOverlayItem(bundle);
    }

    /* renamed from: j */
    public void m11726j(Bundle bundle) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setMapBackgroundImage(bundle);
    }

    /* renamed from: l */
    public void m11733l(Bundle bundle) {
        if (this.f12312w == null) {
            return;
        }
        m11704c(bundle);
        m11670a(bundle);
        this.f12312w.updateOneOverlayItem(bundle);
    }

    @Override // com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface, com.baidu.platform.comjni.map.basemap.InterfaceC4733a
    public int mapLayerDataReq(Bundle bundle, long j9, int i9) {
        C4464g c4464g = this.f12274C;
        if (c4464g != null && j9 == c4464g.f12265a && this.f12276E != null) {
            int i10 = bundle.getInt("zoom");
            bundle.putBundle("param", this.f12276E.mo11053a(bundle.getInt("index"), i10));
            return this.f12274C.f12417e;
        }
        C4481x c4481x = this.f12309t;
        if (c4481x == null || j9 != c4481x.f12265a) {
            return 0;
        }
        bundle.putBundle("param", this.f12310u.mo11054a(bundle.getInt("x"), bundle.getInt("y"), bundle.getInt("zoom"), null));
        return this.f12309t.f12417e;
    }

    /* renamed from: q */
    public MapStatusUpdate m11743q() {
        return this.f12285N;
    }

    /* renamed from: a */
    private void m11632a(MapController mapController) {
        if (!JNIInitializer.isResourceInited()) {
            synchronized (JNIInitializer.class) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ExecutorServiceC4937a.f14223g, 1);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, 12.0d);
        bundle.putDouble("centerptx", 1.295815798E7d);
        bundle.putDouble("centerpty", 4825999.74d);
        bundle.putDouble("centerptz", 0.0d);
        bundle.putInt("left", 0);
        bundle.putInt("top", 0);
        int screenHeight = SysOSUtil.getInstance().getScreenHeight();
        bundle.putInt("right", SysOSUtil.getInstance().getScreenWidth());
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
    public float[] m11637A() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getViewMatrix();
    }

    /* renamed from: C */
    public double m11640C() {
        return m11755w().f12401m;
    }

    /* renamed from: E */
    public void m11644E(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basepoi"), z9);
        }
    }

    /* renamed from: b */
    public boolean m11701b(ParticleEffectType particleEffectType) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            return appBaseMap.showParticleEffectByType(particleEffectType.getType());
        }
        return false;
    }

    /* renamed from: g */
    public void m11719g(Bundle bundle) {
        C4464g c4464g;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4464g = this.f12274C) == null) {
            return;
        }
        appBaseMap.initHeatMapData(c4464g.f12265a, bundle);
    }

    /* renamed from: k */
    public boolean m11731k() {
        return this.f12298i;
    }

    /* renamed from: u */
    public int m11751u() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.getMapLanguage();
    }

    /* renamed from: d */
    public void m11707d() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ClearSDKLayer(this.f12315z.f12265a);
    }

    /* renamed from: h */
    public void m11722h(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickMoveZoomEnable(z9);
    }

    /* renamed from: j */
    public void m11727j(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setEnlargeCenterWithDoubleClickEnable(z9);
    }

    /* renamed from: k */
    public void m11730k(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setFlingEnable(z9);
    }

    /* renamed from: s */
    public String m11747s() {
        return this.f12292U ? "" : "GS(2022)460号";
    }

    /* renamed from: t */
    public String m11749t() {
        return this.f12292U ? "" : "长地万方\nMapbox\nMapKin\n樂客LocalKing PalmCit\nESO DigitalGlobal spaceview\nOSRM Copyright ©2017, Project OSRMcontributors, all rights reserved\nHERE© 2019 HERE, all rights reserved\nOpenStreetMap© OpenStreetMapContributor;(OSMF)";
    }

    /* renamed from: w */
    public C4476s m11755w() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus();
        C4476s c4476s = new C4476s();
        c4476s.m11830a(bundleGetMapStatus);
        return c4476s;
    }

    /* renamed from: x */
    public LatLngBounds m11757x() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle mapStatusLimits = appBaseMap.getMapStatusLimits();
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        int i9 = mapStatusLimits.getInt("maxCoorx");
        int i10 = mapStatusLimits.getInt("minCoorx");
        builder.include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("minCoory"), i9))).include(CoordUtil.mc2ll(new GeoPoint(mapStatusLimits.getInt("maxCoory"), i10)));
        return builder.build();
    }

    /* renamed from: y */
    public void m11760y(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setTwoTouchClickZoomEnabled(z9);
    }

    /* renamed from: z */
    public float[] m11762z() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return null;
        }
        return appBaseMap.getProjectionMatrix();
    }

    /* renamed from: b */
    public void m11695b(int i9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setBackgroundColor(i9);
    }

    /* renamed from: g */
    public void m11718g() {
        LocationOverlay locationOverlay = this.f12290S;
        if (locationOverlay != null) {
            locationOverlay.clearLocationLayerData(null);
        }
    }

    /* renamed from: i */
    public void m11725i(boolean z9) {
        MapController mapController = this.f12289R;
        if (mapController == null) {
            return;
        }
        mapController.setDoubleClickZoom(z9);
    }

    /* renamed from: m */
    public void m11736m(boolean z9) {
        if (this.f12312w == null) {
            return;
        }
        if (this.f12275D == null) {
            C4466i c4466i = new C4466i();
            this.f12275D = c4466i;
            m11630a(c4466i);
        }
        this.f12301l = z9;
        this.f12312w.ShowLayers(this.f12275D.f12265a, z9);
    }

    /* renamed from: D */
    public void m11643D(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        this.f12312w.ShowLayers(appBaseMap.getLayerIDByTag("opgrid"), z9);
    }

    /* renamed from: d */
    public void m11709d(Bundle bundle) {
        if (this.f12312w == null) {
            return;
        }
        m11704c(bundle);
        m11670a(bundle);
        this.f12312w.addOneOverlayItem(bundle);
    }

    /* renamed from: l */
    public void m11734l(boolean z9) {
        if (this.f12312w == null) {
            return;
        }
        if (this.f12274C == null) {
            C4464g c4464g = new C4464g();
            this.f12274C = c4464g;
            m11630a(c4464g);
        }
        this.f12300k = z9;
        this.f12312w.ShowLayers(this.f12274C.f12265a, z9);
    }

    /* renamed from: b */
    public void m11699b(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setDrawHouseHeightEnable(z9);
    }

    /* renamed from: c */
    public boolean m11706c() {
        AppBaseMap appBaseMap;
        C4481x c4481x = this.f12309t;
        if (c4481x == null || (appBaseMap = this.f12312w) == null) {
            return false;
        }
        return appBaseMap.cleanSDKTileDataCache(c4481x.f12265a);
    }

    /* renamed from: o */
    public int m11739o() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return 1;
        }
        appBaseMap.getFontSizeLevel();
        return 1;
    }

    /* renamed from: p */
    public int m11741p() {
        return this.f12278G;
    }

    /* renamed from: r */
    public boolean m11746r() {
        return this.f12299j;
    }

    /* renamed from: v */
    public String m11753v() {
        return this.f12292U ? "" : "甲测资字11111342";
    }

    /* renamed from: b */
    public void m11700b(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.removeOverlayItems(bundleArr);
    }

    /* renamed from: f */
    public LatLngBounds m11715f(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int i9 = bundle.getInt("type");
        String string = bundle.getString("encodedPoints");
        LatLngBounds latLngBoundsBuild = new LatLngBounds.Builder().build();
        int i10 = bundle.getInt("encodePointType");
        if (string == null || string.length() <= 0 || !(i9 == EnumC4461d.prism.ordinal() || i9 == EnumC4461d.polygon.ordinal())) {
            return latLngBoundsBuild;
        }
        ArrayList<LatLng> arrayListM13289a = C4713g.m13286a().m13289a(string, i10);
        if (arrayListM13289a == null || arrayListM13289a.size() <= 0) {
            return null;
        }
        int size = arrayListM13289a.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i11 = 0; i11 < size; i11++) {
            GeoPoint geoPointLl2mcDirect = CoordUtil.ll2mcDirect(arrayListM13289a.get(i11));
            dArr[i11] = geoPointLl2mcDirect.getLongitudeE6();
            dArr2[i11] = geoPointLl2mcDirect.getLatitudeE6();
        }
        Point point = new Point();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(arrayListM13289a.get(0));
        Rect rect = new Rect((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6(), (int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6());
        for (int i12 = 1; i12 < size; i12++) {
            int i13 = (int) dArr[i12];
            point.x = i13;
            point.y = (int) dArr2[i12];
            rect.set(Math.min(rect.left, i13), Math.max(rect.top, point.y), Math.max(rect.right, point.x), Math.min(rect.bottom, point.y));
        }
        GeoPoint geoPoint = new GeoPoint(rect.bottom, rect.left);
        GeoPoint geoPoint2 = new GeoPoint(rect.top, rect.right);
        LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
        return new LatLngBounds.Builder().include(latLngMc2ll).include(CoordUtil.mc2ll(geoPoint2)).build();
    }

    /* renamed from: c */
    public void m11704c(Bundle bundle) {
        if (bundle.get("param") != null) {
            Bundle bundle2 = (Bundle) bundle.get("param");
            int i9 = bundle2.getInt("type");
            if (i9 == EnumC4461d.ground.ordinal()) {
                bundle2.putLong("layer_addr", this.f12315z.f12265a);
                return;
            }
            if (i9 >= EnumC4461d.arc.ordinal()) {
                bundle2.putLong("layer_addr", this.f12315z.f12265a);
                return;
            } else if (i9 == EnumC4461d.popup.ordinal()) {
                bundle2.putLong("layer_addr", this.f12315z.f12265a);
                return;
            } else {
                bundle2.putLong("layer_addr", this.f12315z.f12265a);
                return;
            }
        }
        int i10 = bundle.getInt("type");
        if (i10 == EnumC4461d.ground.ordinal()) {
            bundle.putLong("layer_addr", this.f12315z.f12265a);
            return;
        }
        if (i10 >= EnumC4461d.arc.ordinal()) {
            bundle.putLong("layer_addr", this.f12315z.f12265a);
        } else if (i10 == EnumC4461d.popup.ordinal()) {
            bundle.putLong("layer_addr", this.f12315z.f12265a);
        } else {
            bundle.putLong("layer_addr", this.f12315z.f12265a);
        }
    }

    /* renamed from: d */
    public void m11708d(int i9) {
        C4464g c4464g;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4464g = this.f12274C) == null) {
            return;
        }
        appBaseMap.setHeatMapFrameAnimationIndex(c4464g.f12265a, i9);
    }

    /* renamed from: B */
    public int m11638B() {
        return this.f12277F;
    }

    /* renamed from: b */
    public boolean m11702b(String str, String str2) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.SwitchBaseIndoorMapFloor(str, str2);
    }

    /* renamed from: m */
    public C4476s m11735m() {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return null;
        }
        Bundle bundleGetMapStatus = appBaseMap.GetMapStatus(false);
        C4476s c4476s = new C4476s();
        c4476s.m11830a(bundleGetMapStatus);
        return c4476s;
    }

    /* renamed from: e */
    public void m11713e(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.ShowLayers(appBaseMap.getLayerIDByTag("basemap"), z9);
    }

    /* renamed from: b */
    public void m11698b(Bundle bundle) {
        C4466i c4466i;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4466i = this.f12275D) == null) {
            return;
        }
        appBaseMap.addHexagonMapData(c4466i.f12265a, bundle);
    }

    /* renamed from: n */
    public void m11738n(boolean z9) {
        this.f12289R.setInertialAnimation(z9);
    }

    /* renamed from: e */
    public void m11711e() {
        C4464g c4464g;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4464g = this.f12274C) == null) {
            return;
        }
        appBaseMap.clearHeatMapLayerCache(c4464g.f12265a);
        this.f12312w.UpdateLayers(this.f12274C.f12265a);
    }

    /* renamed from: F */
    public boolean m11646F(boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return false;
        }
        long layerIDByTag = appBaseMap.getLayerIDByTag("carnavinode");
        long layerIDByTag2 = this.f12312w.getLayerIDByTag(MapController.ANDROID_SDK_LAYER_TAG);
        if (layerIDByTag != 0 && layerIDByTag2 != 0) {
            if (z9) {
                if (!this.f12288Q) {
                    boolean zSwitchLayer = this.f12312w.SwitchLayer(layerIDByTag, layerIDByTag2);
                    this.f12288Q = true;
                    return zSwitchLayer;
                }
            } else if (this.f12288Q) {
                boolean zSwitchLayer2 = this.f12312w.SwitchLayer(layerIDByTag2, layerIDByTag);
                this.f12288Q = false;
                return zSwitchLayer2;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m11697b(Point point) {
        MapController mapController = this.f12289R;
        if (mapController == null || point == null) {
            return;
        }
        mapController.setPointGesturesCenter(point);
    }

    /* renamed from: b */
    public void m11694b() {
        MapController mapController = this.f12289R;
        if (mapController == null || mapController.mIsMoving || mapController.mIsAnimating) {
            return;
        }
        mapController.mIsAnimating = true;
        if (this.f12311v == null) {
            return;
        }
        C4476s c4476sM11755w = m11755w();
        for (int i9 = 0; i9 < this.f12311v.size(); i9++) {
            InterfaceC4697w interfaceC4697w = this.f12311v.get(i9);
            if (interfaceC4697w != null) {
                interfaceC4697w.mo11028a(c4476sM11755w);
            }
        }
    }

    /* renamed from: e */
    public void m11712e(int i9) {
        if (this.f12312w != null && (!this.f12292U || i9 != MapLanguage.ENGLISH.ordinal())) {
            this.f12312w.setMapLanguage(i9);
        } else {
            Log.e("baidumapsdk", "Opening English map is not supported after setting custom map");
        }
    }

    /* renamed from: a */
    private void m11633a(String str, String str2, long j9) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            cls.getMethod(str2, Long.TYPE).invoke(cls.newInstance(), Long.valueOf(j9));
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m11703c(int i9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.setFontSizeLevel(i9);
        }
    }

    /* renamed from: a */
    private void m11631a(C4474q c4474q) throws JSONException {
        if (c4474q == null) {
            c4474q = new C4474q();
        }
        boolean z9 = c4474q.f12383f;
        this.f12303n = z9;
        this.f12307r = c4474q.f12381d;
        this.f12304o = c4474q.f12382e;
        this.f12305p = c4474q.f12384g;
        m11748s(z9);
        m11750t(this.f12307r);
        m11756w(this.f12304o);
        m11761z(this.f12305p);
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.SetMapControlMode(EnumC4473p.DEFAULT.ordinal());
        boolean z10 = c4474q.f12379b;
        this.f12298i = z10;
        if (z10) {
            if (this.f12291T == null) {
                this.f12291T = new C4668d(this.f12312w);
                MapViewInterface mapView = this.f12289R.getMapView();
                if (mapView != null) {
                    mapView.addOverlay(this.f12291T);
                    m11625F();
                }
            }
            this.f12312w.ShowLayers(this.f12291T.mLayerID, true);
            this.f12312w.ResetImageRes();
        }
        int i9 = c4474q.f12380c;
        if (i9 == 2) {
            m11754v(true);
        }
        if (i9 == 3) {
            if (m11657S()) {
                m11644E(false);
            }
            if (m11645E()) {
                m11641C(false);
            }
            m11713e(false);
            m11639B(false);
        }
    }

    public C4459b(Context context, MapSurfaceView mapSurfaceView, C4474q c4474q, String str, int i9) throws IllegalAccessException, JSONException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        MapController mapController = new MapController();
        this.f12289R = mapController;
        mapController.initAppBaseMap();
        m11632a(this.f12289R);
        mapSurfaceView.setMapController(this.f12289R);
        this.f12312w = this.f12289R.getBaseMap();
        m11633a("com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap", "setId", this.f12289R.getMapId());
        m11626G();
        m11631a(c4474q);
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.SetSDKLayerCallback(this);
        }
        this.f12289R.onResume();
    }

    /* renamed from: f */
    public void m11716f() {
        C4466i c4466i;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || (c4466i = this.f12275D) == null) {
            return;
        }
        appBaseMap.clearHexagonLayerCache(c4466i.f12265a);
        this.f12312w.UpdateLayers(this.f12275D.f12265a);
    }

    /* renamed from: a */
    public boolean m11690a(Point point) throws JSONException {
        int i9;
        int i10;
        if (point != null && this.f12312w != null && (i9 = point.x) >= 0 && (i10 = point.y) >= 0) {
            f12270b = i9;
            f12271c = i10;
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("x", f12270b);
                jSONObject2.put("y", f12271c);
                jSONObject2.put("hidetime", 1000);
                jSONArray.put(jSONObject2);
                jSONObject.put("dataset", jSONArray);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (this.f12291T != null) {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    this.f12291T.setData(jSONObject.toString());
                }
                this.f12291T.UpdateOverlay();
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m11669a(Bitmap bitmap) throws JSONException {
        Bundle bundle;
        if (this.f12312w == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", 0);
            jSONObject2.put("x", f12270b);
            jSONObject2.put("y", f12271c);
            jSONObject2.put("hidetime", 1000);
            jSONArray.put(jSONObject2);
            jSONObject.put("dataset", jSONArray);
        } catch (JSONException e10) {
            e10.printStackTrace();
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
        if (this.f12291T != null) {
            if (!TextUtils.isEmpty(jSONObject.toString())) {
                this.f12291T.setData(jSONObject.toString());
            }
            if (bundle != null) {
                this.f12291T.setParam(bundle);
            }
            this.f12291T.UpdateOverlay();
        }
    }

    /* renamed from: a */
    public void m11666a(float f10, float f11) {
        this.f12293d = f10;
        this.f12295f = f10;
        this.f12294e = f11;
        MapController mapController = this.f12289R;
        if (mapController != null) {
            mapController.setMaxAndMinZoomLevel(f10, f11);
        }
        if (this.f12312w != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("maxLevel", (int) f10);
            bundle.putInt("minLevel", (int) f11);
            this.f12312w.setMaxAndMinZoomLevel(bundle);
        }
    }

    /* renamed from: a */
    private void m11629a() {
        if (!this.f12300k && !this.f12297h && !this.f12296g && !this.f12302m) {
            float f10 = this.f12295f;
            this.f12293d = f10;
            MapController mapController = this.f12289R;
            if (mapController != null) {
                mapController.mMaxZoomLevel = f10;
                return;
            }
            return;
        }
        if (this.f12293d > 20.0f) {
            this.f12293d = 20.0f;
            MapController mapController2 = this.f12289R;
            if (mapController2 != null) {
                mapController2.mMaxZoomLevel = 20.0f;
            }
        }
        if (m11755w().f12389a > 20.0f) {
            C4476s c4476sM11755w = m11755w();
            c4476sM11755w.f12389a = 20.0f;
            m11679a(c4476sM11755w);
        }
    }

    /* renamed from: a */
    public void m11675a(PoiTagType poiTagType, boolean z9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.setPoiTagEnable(poiTagType.ordinal(), z9);
        }
    }

    /* renamed from: a */
    public boolean m11693a(PoiTagType poiTagType) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            return appBaseMap.getPoiTagEnable(poiTagType.ordinal());
        }
        return false;
    }

    /* renamed from: a */
    public void m11674a(ParticleEffectType particleEffectType) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            appBaseMap.closeParticleEffectByType(particleEffectType.getType());
        }
    }

    /* renamed from: a */
    public boolean m11692a(ParticleEffectType particleEffectType, Bundle bundle) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap != null) {
            return appBaseMap.customParticleEffectByType(particleEffectType.getType(), bundle);
        }
        return false;
    }

    /* renamed from: a */
    private void m11630a(AbstractC4458a abstractC4458a) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        abstractC4458a.f12265a = appBaseMap.AddLayer(abstractC4458a.f12267c, abstractC4458a.f12268d, abstractC4458a.f12266b);
        synchronized (this.f12313x) {
            this.f12313x.add(abstractC4458a);
        }
    }

    /* renamed from: a */
    public void m11688a(boolean z9) {
        LocationOverlay locationOverlay;
        LocationOverlay locationOverlay2;
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        if (z9) {
            if (this.f12287P || (locationOverlay2 = this.f12290S) == null) {
                return;
            }
            appBaseMap.SwitchLayer(this.f12315z.f12265a, locationOverlay2.mLayerID);
            this.f12287P = true;
            return;
        }
        if (!this.f12287P || (locationOverlay = this.f12290S) == null) {
            return;
        }
        appBaseMap.SwitchLayer(locationOverlay.mLayerID, this.f12315z.f12265a);
        this.f12287P = false;
    }

    /* renamed from: a */
    public boolean m11691a(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.f12312w == null) {
            return false;
        }
        long jM11628a = m11628a(mapLayer);
        long jM11628a2 = m11628a(mapLayer2);
        if (jM11628a == -1 || jM11628a2 == -1) {
            return false;
        }
        boolean zSwitchLayer = this.f12312w.SwitchLayer(jM11628a, jM11628a2);
        this.f12312w.UpdateLayers(jM11628a2);
        return zSwitchLayer;
    }

    /* renamed from: a */
    public void m11672a(MapLayer mapLayer, boolean z9) {
        if (this.f12312w == null) {
            return;
        }
        long jM11628a = m11628a(mapLayer);
        if (jM11628a == -1) {
            return;
        }
        this.f12312w.SetLayersClickable(jM11628a, z9);
    }

    /* renamed from: a */
    private long m11628a(MapLayer mapLayer) {
        if (this.f12312w == null) {
            return -1L;
        }
        int i9 = a.f12316a[mapLayer.ordinal()];
        if (i9 == 1) {
            LocationOverlay locationOverlay = this.f12290S;
            if (locationOverlay != null) {
                return locationOverlay.mLayerID;
            }
            return -1L;
        }
        if (i9 == 2) {
            C4479v c4479v = this.f12315z;
            if (c4479v != null) {
                return c4479v.f12265a;
            }
            return -1L;
        }
        if (i9 == 3) {
            BmLayer bmLayer = this.f12272A;
            if (bmLayer != null) {
                return bmLayer.m12866c();
            }
            return -1L;
        }
        if (i9 != 4) {
            if (i9 == 5 && this.f12315z != null) {
                return this.f12275D.f12265a;
            }
            return -1L;
        }
        if (this.f12315z != null) {
            return this.f12274C.f12265a;
        }
        return -1L;
    }

    /* renamed from: a */
    public void m11667a(int i9) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.cleanCache(i9, true);
    }

    /* renamed from: a */
    public void m11681a(InterfaceC4480w interfaceC4480w) {
        this.f12310u = interfaceC4480w;
    }

    /* renamed from: a */
    public GeoPoint m11665a(int i9, int i10) {
        return this.f12289R.getMapView().getProjection().fromPixels(i9, i10);
    }

    /* renamed from: a */
    public Point m11663a(GeoPoint geoPoint) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f12289R.getMapView().getProjection().toPixels(geoPoint, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    /* renamed from: a */
    public Point m11664a(GeoPoint geoPoint, int i9) {
        com.baidu.platform.comapi.basestruct.Point pixels = this.f12289R.getMapView().getProjection().toPixels(geoPoint, i9, null);
        if (pixels != null) {
            return new Point(pixels.getIntX(), pixels.getIntY());
        }
        return new Point();
    }

    /* renamed from: a */
    public void m11670a(Bundle bundle) {
        if (bundle != null && bundle.containsKey("encodedPoints") && bundle.containsKey("encodePointType")) {
            int i9 = bundle.getInt("encodePointType");
            if (i9 == EncodePointType.BUILDINGINFO.ordinal() || i9 == EncodePointType.AOI.ordinal() || i9 == EncodePointType.RECOGNIZE_AOI.ordinal()) {
                m11671a(bundle, bundle.getString("encodedPoints"));
            }
        }
    }

    /* renamed from: a */
    public void m11671a(Bundle bundle, String str) {
        if (bundle == null || str == null || str.length() <= 0) {
            return;
        }
        ArrayList<LatLng> arrayListM13289a = C4713g.m13286a().m13289a(str, bundle.getInt("encodePointType"));
        if (arrayListM13289a == null || arrayListM13289a.size() <= 0) {
            return;
        }
        int size = arrayListM13289a.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i9 = 0; i9 < size; i9++) {
            GeoPoint geoPointLl2mcDirect = CoordUtil.ll2mcDirect(arrayListM13289a.get(i9));
            dArr[i9] = geoPointLl2mcDirect.getLongitudeE6();
            dArr2[i9] = geoPointLl2mcDirect.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
        GeoPoint geoPointLl2mcDirect2 = CoordUtil.ll2mcDirect(arrayListM13289a.get(0));
        bundle.putDouble("location_x", geoPointLl2mcDirect2.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mcDirect2.getLatitudeE6());
        if (bundle.getInt("has_dotted_stroke") == 1) {
            bundle.putDouble("dotted_stroke_location_x", geoPointLl2mcDirect2.getLongitudeE6());
            bundle.putDouble("dotted_stroke_location_y", geoPointLl2mcDirect2.getLatitudeE6());
        }
    }

    /* renamed from: a */
    public void m11689a(Bundle[] bundleArr) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null || bundleArr == null) {
            return;
        }
        appBaseMap.addOverlayItems(bundleArr, bundleArr.length);
    }

    /* renamed from: a */
    public void m11686a(String str, String str2) {
        AppBaseMap appBaseMap = this.f12312w;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.initCustomStyle(str, str2);
    }

    /* renamed from: a */
    public float m11662a(int i9, int i10, int i11, int i12, int i13, int i14) {
        if (!this.f12289R.mIsMapLoadFinish) {
            return 12.0f;
        }
        if (this.f12312w == null) {
            return 0.0f;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("left", i9);
        bundle.putInt("right", i11);
        bundle.putInt("bottom", i12);
        bundle.putInt("top", i10);
        bundle.putInt("hasHW", 1);
        bundle.putInt("width", i13);
        bundle.putInt("height", i14);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("left", 0);
        bundle2.putInt("bottom", i14);
        bundle2.putInt("right", i13);
        bundle2.putInt("top", 0);
        return this.f12312w.GetFZoomToBoundF(bundle, bundle2);
    }

    /* renamed from: a */
    public void m11687a(List<OverlayLocationData> list) {
        LocationOverlay locationOverlay = this.f12290S;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setLocationLayerData(list);
        this.f12290S.UpdateOverlay();
    }

    /* renamed from: a */
    public void m11685a(String str, Bundle bundle) {
        LocationOverlay locationOverlay = this.f12290S;
        if (locationOverlay == null) {
            return;
        }
        locationOverlay.setData(str);
        this.f12290S.setParam(bundle);
        this.f12290S.UpdateOverlay();
    }

    /* renamed from: a */
    public void m11676a(LatLng latLng) {
        MapController mapController = this.f12289R;
        if (mapController == null || latLng == null) {
            return;
        }
        mapController.setLatLngGesturesCenter(latLng);
    }

    /* renamed from: a */
    public void m11683a(InterfaceC4697w interfaceC4697w) {
        if (interfaceC4697w == null || this.f12311v == null) {
            return;
        }
        this.f12289R.registMapViewListener(interfaceC4697w);
        this.f12311v.add(interfaceC4697w);
    }

    /* renamed from: a */
    public void m11684a(InterfaceC4698x interfaceC4698x) {
        if (interfaceC4698x == null) {
            return;
        }
        this.f12289R.setOverlayListener(interfaceC4698x);
    }

    /* renamed from: a */
    public void m11678a(InterfaceC4465h interfaceC4465h) {
        this.f12276E = interfaceC4465h;
    }

    /* renamed from: a */
    public void m11679a(C4476s c4476s) {
        if (this.f12312w == null || c4476s == null) {
            return;
        }
        Bundle bundleM11829a = c4476s.m11829a(this);
        bundleM11829a.putInt(ExecutorServiceC4937a.f14223g, 0);
        bundleM11829a.putInt("animatime", 0);
        m11627R();
        this.f12312w.SetMapStatus(bundleM11829a);
    }

    /* renamed from: a */
    public void m11680a(C4476s c4476s, int i9) {
        if (this.f12312w == null || c4476s == null) {
            return;
        }
        Bundle bundleM11829a = c4476s.m11829a(this);
        bundleM11829a.putInt(ExecutorServiceC4937a.f14223g, 1);
        bundleM11829a.putInt("animatime", i9);
        if (this.f12283L) {
            this.f12284M.add(new b(bundleM11829a));
        } else {
            m11694b();
            this.f12312w.SetMapStatus(bundleM11829a);
        }
    }

    /* renamed from: a */
    public void m11677a(LatLngBounds latLngBounds) {
        if (latLngBounds == null || this.f12312w == null) {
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
        this.f12312w.setMapStatusLimits(bundle);
    }

    /* renamed from: a */
    public void m11673a(MapStatusUpdate mapStatusUpdate) {
        this.f12285N = mapStatusUpdate;
    }
}
