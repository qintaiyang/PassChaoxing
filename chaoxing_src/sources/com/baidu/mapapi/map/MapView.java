package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.MapViewLayoutParams;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.BMapManagerInternal;
import com.baidu.mapsdkplatform.comapi.MapAuthListener;
import com.baidu.mapsdkplatform.comapi.commonutils.C4978a;
import com.baidu.mapsdkplatform.comapi.map.C4986c;
import com.baidu.mapsdkplatform.comapi.map.C4988e;
import com.baidu.mapsdkplatform.comapi.map.C5000q;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.mapsdkplatform.comapi.map.ViewOnTouchListenerC5008y;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.InterfaceC5223w;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.util.C5240h;
import com.baidu.platform.comapi.util.MapTaskManager;
import com.baidu.speech.utils.cuid.util.DeviceId;
import com.chaoxing.camera.JCameraView;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.microedition.khronos.opengles.GL10;
import p584ft.C33144d;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MapView extends ViewGroup {

    /* renamed from: a */
    private static final String f12793a = "MapView";

    /* renamed from: b */
    private static String f12794b;

    /* renamed from: c */
    private static int f12795c;

    /* renamed from: d */
    private static int f12796d;

    /* renamed from: e */
    private static final SparseIntArray f12797e;

    /* renamed from: A */
    private int f12798A;

    /* renamed from: B */
    private int f12799B;

    /* renamed from: C */
    private boolean f12800C;

    /* renamed from: f */
    private MapSurfaceView f12801f;

    /* renamed from: g */
    private BaiduMap f12802g;

    /* renamed from: h */
    private ImageView f12803h;

    /* renamed from: i */
    private Bitmap f12804i;

    /* renamed from: j */
    private ViewOnTouchListenerC5008y f12805j;

    /* renamed from: k */
    private Point f12806k;

    /* renamed from: l */
    private Point f12807l;

    /* renamed from: m */
    private RelativeLayout f12808m;

    /* renamed from: n */
    private TextView f12809n;

    /* renamed from: o */
    private TextView f12810o;

    /* renamed from: p */
    private ImageView f12811p;

    /* renamed from: q */
    private Context f12812q;

    /* renamed from: r */
    private MapAuthListener f12813r;

    /* renamed from: s */
    private int f12814s;

    /* renamed from: t */
    private boolean f12815t;

    /* renamed from: u */
    private boolean f12816u;

    /* renamed from: v */
    private float f12817v;

    /* renamed from: w */
    private int f12818w;

    /* renamed from: x */
    private int f12819x;

    /* renamed from: y */
    private int f12820y;

    /* renamed from: z */
    private int f12821z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.MapView$a */
    public class C4855a implements MapAuthListener {
        public C4855a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.MapAuthListener
        public void setAuthParam(String str) {
            if (str != null) {
                C5240h.m16574a(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.MapView$b */
    public class C4856b implements C4986c.c {

        /* renamed from: a */
        final /* synthetic */ CustomMapStyleCallBack f12823a;

        /* renamed from: b */
        final /* synthetic */ MapCustomStyleOptions f12824b;

        public C4856b(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f12823a = customMapStyleCallBack;
            this.f12824b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onCustomMapStyleLoadFailed(int i11, String str, String str2) {
            HashMap map = new HashMap();
            map.put(DeviceId.CUIDInfo.I_FIXED, "local");
            map.put(ExifInterface.LONGITUDE_EAST, "0");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "CS", "0", map);
            CustomMapStyleCallBack customMapStyleCallBack = this.f12823a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i11, str, str2)) && !MapView.this.f12800C) {
                MapView.this.m14424a(str2, this.f12824b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onCustomMapStyleLoadSuccess(boolean z11, String str) {
            HashMap map = new HashMap();
            map.put(DeviceId.CUIDInfo.I_FIXED, C40111a.f146202l);
            map.put(ExifInterface.LONGITUDE_EAST, "1");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "CS", "0", map);
            CustomMapStyleCallBack customMapStyleCallBack = this.f12823a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z11, str)) && z11 && !TextUtils.isEmpty(str)) {
                MapView.this.m14425a(str, "");
                MapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f12823a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                MapView.this.m14424a(str, this.f12824b);
                MapView.this.f12800C = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.MapView$c */
    public class C4857c implements InterfaceC5223w {
        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14307a() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14319b() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public void mo14324c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: d */
        public void mo14328d() {
        }

        public C4857c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14308a(MotionEvent motionEvent) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14321b(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public void mo14325c(C5002s c5002s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: d */
        public void mo14329d(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14309a(C5002s c5002s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14322b(String str) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public void mo14326c(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: d */
        public boolean mo14330d(Point point, Point point2, C5002s c5002s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14310a(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public boolean mo14323b(Point point, Point point2, C5002s c5002s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: c */
        public boolean mo14327c(Point point, Point point2, C5002s c5002s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14311a(GL10 gl10, C5002s c5002s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: b */
        public void mo14320b(C5002s c5002s) {
            if (MapView.this.f12801f == null || MapView.this.f12801f.getController() == null) {
                return;
            }
            float zoomLevel = MapView.this.f12801f.getZoomLevel();
            if (zoomLevel < MapView.this.f12801f.getController().mMinZoomLevel) {
                zoomLevel = MapView.this.f12801f.getController().mMinZoomLevel;
            } else if (zoomLevel > MapView.this.f12801f.getController().mMaxZoomLevel) {
                zoomLevel = MapView.this.f12801f.getController().mMaxZoomLevel;
            }
            if (Math.abs(MapView.this.f12817v - zoomLevel) > 0.0f) {
                int i11 = MapView.f12797e.get(Math.round(zoomLevel));
                int zoomUnitsInMeter = (int) (i11 / MapView.this.f12801f.getController().getZoomUnitsInMeter());
                if (MapView.this.f12811p != null) {
                    int i12 = zoomUnitsInMeter / 2;
                    MapView.this.f12811p.setPadding(i12, 0, i12, 0);
                }
                String str = i11 >= 1000 ? String.format(" %d公里 ", Integer.valueOf(i11 / 1000)) : String.format(" %d米 ", Integer.valueOf(i11));
                if (MapView.this.f12809n != null) {
                    MapView.this.f12809n.setText(str);
                }
                if (MapView.this.f12810o != null) {
                    MapView.this.f12810o.setText(str);
                }
                MapView.this.f12817v = zoomLevel;
            }
            MapView.this.m14429b();
            MapView.this.requestLayout();
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14312a(boolean z11) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public void mo14313a(boolean z11, int i11) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14314a(Point point, Point point2, C5002s c5002s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14315a(Point point, C5002s c5002s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14316a(MotionEvent motionEvent, float f11, float f12, C5002s c5002s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14317a(BmDrawItem bmDrawItem) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: a */
        public boolean mo14318a(String str) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: e */
        public void mo14331e(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: f */
        public void mo14332f(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC5223w
        /* renamed from: g */
        public void mo14333g(GeoPoint geoPoint) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.map.MapView$d */
    public class ViewOnClickListenerC4858d implements View.OnClickListener {
        public ViewOnClickListenerC4858d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            float zoomLevel = MapView.this.f12801f.getZoomLevel();
            float fFloor = zoomLevel - 1.0f;
            double d11 = zoomLevel;
            if (Math.floor(d11) != d11) {
                fFloor = (float) Math.floor(d11);
            }
            if (MapView.this.f12801f.getController() == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            float fMax = Math.max(fFloor, MapView.this.f12801f.getController().mMinZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            MapView.this.f12801f.setZoomLevel(fMax);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.map.MapView$e */
    public class ViewOnClickListenerC4859e implements View.OnClickListener {
        public ViewOnClickListenerC4859e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            float zoomLevel = MapView.this.f12801f.getZoomLevel();
            float fCeil = 1.0f + zoomLevel;
            double d11 = zoomLevel;
            if (((int) Math.ceil(d11)) != ((int) zoomLevel)) {
                fCeil = (float) Math.ceil(d11);
            }
            if (MapView.this.f12801f.getController() == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            float fMin = Math.min(fCeil, MapView.this.f12801f.getController().mMaxZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            MapView.this.f12801f.setZoomLevel(fMin);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.map.MapView$f */
    public class RunnableC4860f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f12829a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4860f(View view) {
            this.f12829a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MapView.this.removeView(this.f12829a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public MapView(Context context) throws IOException {
        super(context);
        this.f12813r = new C4855a();
        this.f12814s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f12815t = true;
        this.f12816u = true;
        this.f12800C = false;
        m14419a(context, (BaiduMapOptions) null);
    }

    public boolean handleMultiTouch(float f11, float f12, float f13, float f14) {
        return false;
    }

    public boolean handleTouchMove(float f11, float f12) {
        return false;
    }

    public boolean handleTouchUp(float f11, float f12) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12797e = sparseIntArray;
        sparseIntArray.append(3, JCameraView.MEDIA_QUALITY_HIGH);
        sparseIntArray.append(4, 1000000);
        sparseIntArray.append(5, 500000);
        sparseIntArray.append(6, 200000);
        sparseIntArray.append(7, 100000);
        sparseIntArray.append(8, C33144d.f127404d);
        sparseIntArray.append(9, 25000);
        sparseIntArray.append(10, 20000);
        sparseIntArray.append(11, 10000);
        sparseIntArray.append(12, 5000);
        sparseIntArray.append(13, 2000);
        sparseIntArray.append(14, 1000);
        sparseIntArray.append(15, 500);
        sparseIntArray.append(16, 200);
        sparseIntArray.append(17, 100);
        sparseIntArray.append(18, 50);
        sparseIntArray.append(19, 20);
        sparseIntArray.append(20, 10);
        sparseIntArray.append(21, 5);
        sparseIntArray.append(22, 2);
        sparseIntArray.append(23, 2);
        sparseIntArray.append(24, 2);
        sparseIntArray.append(25, 2);
        sparseIntArray.append(26, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14429b() {
        ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = this.f12805j;
        if (viewOnTouchListenerC5008y == null || !viewOnTouchListenerC5008y.m15125c() || this.f12801f.getBaseMap() == null) {
            return;
        }
        float f11 = this.f12801f.getBaseMap().m15036w().f14116a;
        this.f12805j.setIsZoomOutEnabled(f11 > this.f12801f.getBaseMap().f14021e);
        this.f12805j.setIsZoomInEnabled(f11 < this.f12801f.getBaseMap().f14020d);
    }

    /* renamed from: c */
    private boolean m14433c() throws ClassNotFoundException {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    private boolean m14435d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: e */
    private void m14437e() {
        HashMap map = new HashMap();
        if (m14433c()) {
            map.put(ExifInterface.GPS_DIRECTION_TRUE, "1");
        } else {
            map.put(ExifInterface.GPS_DIRECTION_TRUE, "0");
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "M", "0", map);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: customMapStylePath String is illegal");
        }
        if (!new File(str).exists()) {
            throw new RuntimeException("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
        f12794b = str;
    }

    @Deprecated
    public static void setIconCustom(int i11) {
        f12796d = i11;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i11) {
        f12795c = i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            super.addView(view, layoutParams);
        }
    }

    public final LogoPosition getLogoPosition() {
        int i11 = this.f12814s;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? LogoPosition.logoPostionleftBottom : LogoPosition.logoPostionRightTop : LogoPosition.logoPostionRightBottom : LogoPosition.logoPostionCenterTop : LogoPosition.logoPostionCenterBottom : LogoPosition.logoPostionleftTop;
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.f12802g;
        baiduMap.f12479f0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f12797e.get(Math.round(this.f12801f.getZoomLevel()));
    }

    public Point getScaleControlPosition() {
        return this.f12806k;
    }

    public int getScaleControlViewHeight() {
        return this.f12798A;
    }

    public int getScaleControlViewWidth() {
        return this.f12799B;
    }

    public Point getZoomControlsPosition() {
        return this.f12807l;
    }

    public boolean inRangeOfView(float f11, float f12) {
        MapSurfaceView mapSurfaceView = this.f12801f;
        return mapSurfaceView != null && mapSurfaceView.inRangeOfView(f11, f12);
    }

    public boolean isShowScaleControl() {
        return this.f12816u;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.f12806k != null) {
            this.f12806k = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f12807l != null) {
            this.f12807l = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f12815t = bundle.getBoolean("mZoomControlEnabled");
        this.f12816u = bundle.getBoolean("mScaleControlEnabled");
        this.f12814s = bundle.getInt("logoPosition");
        setPadding(bundle.getInt("paddingLeft"), bundle.getInt("paddingTop"), bundle.getInt("paddingRight"), bundle.getInt("paddingBottom"));
    }

    public final void onDestroy() {
        BaiduMap baiduMap = this.f12802g;
        if (baiduMap != null) {
            baiduMap.m14294c();
        }
        C5240h.m16573a();
        MapSurfaceView mapSurfaceView = this.f12801f;
        if (mapSurfaceView != null) {
            mapSurfaceView.unInit();
        }
        Bitmap bitmap = this.f12804i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f12804i.recycle();
            this.f12804i = null;
        }
        if (f12794b != null) {
            f12794b = null;
        }
        BMapManagerInternal.getInstance().removeMapAuthListener(this.f12813r);
        this.f12805j.m15126d();
        BMapManager.destroy();
        C4988e.m15067a();
        this.f12812q = null;
    }

    public final void onPause() {
        this.f12801f.onPause();
    }

    public void onResume() {
        this.f12801f.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f12802g) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        bundle.putBoolean("mZoomControlEnabled", this.f12815t);
        bundle.putBoolean("mScaleControlEnabled", this.f12816u);
        bundle.putInt("logoPosition", this.f12814s);
        bundle.putInt("paddingLeft", this.f12818w);
        bundle.putInt("paddingTop", this.f12820y);
        bundle.putInt("paddingRight", this.f12819x);
        bundle.putInt("paddingBottom", this.f12821z);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f12803h) {
            return;
        }
        if (m14435d()) {
            super.removeView(view);
        } else {
            MapTaskManager.postToMainThread(new RunnableC4860f(view), 0L);
        }
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.f12814s = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.f12814s = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            C4986c.m15044a().m15065a(this.f12812q, customMapStyleId, new C4856b(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        m14425a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    public void setMapCustomStyleEnable(boolean z11) {
        MapSurfaceView mapSurfaceView = this.f12801f;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        this.f12801f.getBaseMap().m15023p(z11);
    }

    public void setMapCustomStylePath(String str) {
        HashMap map = new HashMap();
        map.put(DeviceId.CUIDInfo.I_FIXED, "local");
        map.put(ExifInterface.LONGITUDE_EAST, "1");
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "CS", "0", map);
        m14425a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        this.f12818w = i11;
        this.f12820y = i12;
        this.f12819x = i13;
        this.f12821z = i14;
    }

    public void setScaleControlPosition(Point point) {
        int i11;
        if (point != null && (i11 = point.x) >= 0 && point.y >= 0 && i11 <= getWidth() && point.y <= getHeight()) {
            this.f12806k = point;
            requestLayout();
        }
    }

    public void setUpViewEventToMapView(MotionEvent motionEvent) {
        this.f12801f.onTouchEvent(motionEvent);
    }

    public final void setZOrderMediaOverlay(boolean z11) {
        MapSurfaceView mapSurfaceView = this.f12801f;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.setZOrderMediaOverlay(z11);
    }

    public void setZoomControlsPosition(Point point) {
        int i11;
        if (point != null && (i11 = point.x) >= 0 && point.y >= 0 && i11 <= getWidth() && point.y <= getHeight()) {
            this.f12807l = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z11) {
        this.f12808m.setVisibility(z11 ? 0 : 8);
        this.f12816u = z11;
    }

    public void showZoomControls(boolean z11) {
        if (this.f12805j.m15125c()) {
            this.f12805j.setVisibility(z11 ? 0 : 8);
            this.f12815t = z11;
        }
    }

    /* renamed from: c */
    private void m14432c(Context context) {
        ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = new ViewOnTouchListenerC5008y(context, false);
        this.f12805j = viewOnTouchListenerC5008y;
        if (viewOnTouchListenerC5008y.m15125c()) {
            this.f12805j.setOnZoomOutClickListener(new ViewOnClickListenerC4858d());
            this.f12805j.setOnZoomInClickListener(new ViewOnClickListenerC4859e());
            addView(this.f12805j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        float width;
        float height;
        Point point;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        m14421a(this.f12803h);
        if (((getWidth() - this.f12818w) - this.f12819x) - this.f12803h.getMeasuredWidth() > 0 && ((getHeight() - this.f12820y) - this.f12821z) - this.f12803h.getMeasuredHeight() > 0) {
            width = ((getWidth() - this.f12818w) - this.f12819x) / getWidth();
            height = ((getHeight() - this.f12820y) - this.f12821z) / getHeight();
        } else {
            this.f12818w = 0;
            this.f12819x = 0;
            this.f12821z = 0;
            this.f12820y = 0;
            width = 1.0f;
            height = 1.0f;
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt != null) {
                MapSurfaceView mapSurfaceView = this.f12801f;
                if (childAt == mapSurfaceView) {
                    mapSurfaceView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.f12803h;
                    if (childAt == imageView) {
                        float f11 = width * 5.0f;
                        int width2 = (int) (this.f12818w + f11);
                        int i16 = (int) (this.f12819x + f11);
                        float f12 = 5.0f * height;
                        int measuredHeight2 = (int) (this.f12820y + f12);
                        int i17 = (int) (this.f12821z + f12);
                        int i18 = this.f12814s;
                        if (i18 != 1) {
                            if (i18 != 2) {
                                if (i18 != 3) {
                                    if (i18 != 4) {
                                        if (i18 != 5) {
                                            measuredHeight = getHeight() - i17;
                                            measuredWidth = this.f12803h.getMeasuredWidth() + width2;
                                            measuredHeight2 = measuredHeight - this.f12803h.getMeasuredHeight();
                                        } else {
                                            measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                            measuredWidth = getWidth() - i16;
                                            measuredWidth2 = this.f12803h.getMeasuredWidth();
                                        }
                                    } else {
                                        measuredHeight = getHeight() - i17;
                                        measuredHeight2 = measuredHeight - this.f12803h.getMeasuredHeight();
                                        measuredWidth = getWidth() - i16;
                                        measuredWidth2 = this.f12803h.getMeasuredWidth();
                                    }
                                    width2 = measuredWidth - measuredWidth2;
                                } else {
                                    measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                    width2 = (((getWidth() - this.f12803h.getMeasuredWidth()) + this.f12818w) - this.f12819x) / 2;
                                    measuredWidth = (((getWidth() + this.f12803h.getMeasuredWidth()) + this.f12818w) - this.f12819x) / 2;
                                }
                            } else {
                                measuredHeight = getHeight() - i17;
                                measuredHeight2 = measuredHeight - this.f12803h.getMeasuredHeight();
                                width2 = (((getWidth() - this.f12803h.getMeasuredWidth()) + this.f12818w) - this.f12819x) / 2;
                                measuredWidth = (((getWidth() + this.f12803h.getMeasuredWidth()) + this.f12818w) - this.f12819x) / 2;
                            }
                        } else {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.f12803h.getMeasuredWidth() + width2;
                        }
                        this.f12803h.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = this.f12805j;
                        if (childAt == viewOnTouchListenerC5008y) {
                            if (viewOnTouchListenerC5008y.m15125c()) {
                                m14421a(this.f12805j);
                                Point point2 = this.f12807l;
                                if (point2 == null) {
                                    int height2 = (int) (((getHeight() - 15) * height) + this.f12820y);
                                    int width3 = (int) (((getWidth() - 15) * width) + this.f12818w);
                                    int measuredWidth3 = width3 - this.f12805j.getMeasuredWidth();
                                    int measuredHeight3 = height2 - this.f12805j.getMeasuredHeight();
                                    if (this.f12814s == 4) {
                                        height2 -= this.f12803h.getMeasuredHeight();
                                        measuredHeight3 -= this.f12803h.getMeasuredHeight();
                                    }
                                    this.f12805j.layout(measuredWidth3, measuredHeight3, width3, height2);
                                } else {
                                    ViewOnTouchListenerC5008y viewOnTouchListenerC5008y2 = this.f12805j;
                                    int i19 = point2.x;
                                    viewOnTouchListenerC5008y2.layout(i19, point2.y, viewOnTouchListenerC5008y2.getMeasuredWidth() + i19, this.f12807l.y + this.f12805j.getMeasuredHeight());
                                }
                            }
                        } else {
                            RelativeLayout relativeLayout = this.f12808m;
                            if (childAt == relativeLayout) {
                                m14421a(relativeLayout);
                                Point point3 = this.f12806k;
                                if (point3 == null) {
                                    this.f12799B = this.f12808m.getMeasuredWidth();
                                    this.f12798A = this.f12808m.getMeasuredHeight();
                                    int i21 = (int) (this.f12818w + (5.0f * width));
                                    int height3 = (getHeight() - ((int) ((this.f12821z + (height * 5.0f)) + 56.0f))) - this.f12803h.getMeasuredHeight();
                                    this.f12808m.layout(i21, height3, this.f12799B + i21, this.f12798A + height3);
                                } else {
                                    RelativeLayout relativeLayout2 = this.f12808m;
                                    int i22 = point3.x;
                                    relativeLayout2.layout(i22, point3.y, relativeLayout2.getMeasuredWidth() + i22, this.f12806k.y + this.f12808m.getMeasuredHeight());
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    if (mapViewLayoutParams.f12833c == MapViewLayoutParams.ELayoutMode.absoluteMode) {
                                        point = mapViewLayoutParams.f12832b;
                                    } else {
                                        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(mapViewLayoutParams.f12831a);
                                        if (this.f12801f.getBaseMap() != null) {
                                            point = this.f12801f.getBaseMap().m14944a(geoPointLl2mc);
                                        } else {
                                            point = new Point();
                                        }
                                    }
                                    m14421a(childAt);
                                    int measuredWidth4 = childAt.getMeasuredWidth();
                                    int measuredHeight4 = childAt.getMeasuredHeight();
                                    float f13 = mapViewLayoutParams.f12834d;
                                    float f14 = mapViewLayoutParams.f12835e;
                                    int i23 = ((int) (point.x - (f13 * measuredWidth4))) + mapViewLayoutParams.f12837g;
                                    int i24 = ((int) (point.y - (f14 * measuredHeight4))) + mapViewLayoutParams.f12836f;
                                    childAt.layout(i23, i24, measuredWidth4 + i23, measuredHeight4 + i24);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14424a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            m14425a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        m14425a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    /* renamed from: b */
    private void m14430b(Context context) throws IOException {
        this.f12808m = new RelativeLayout(context);
        this.f12808m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f12809n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f12809n.setTextColor(Color.parseColor("#FFFFFF"));
        this.f12809n.setTextSize(2, 11.0f);
        TextView textView = this.f12809n;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f12809n.setLayoutParams(layoutParams);
        this.f12809n.setId(Integer.MAX_VALUE);
        this.f12808m.addView(this.f12809n);
        this.f12810o = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f12810o.setTextColor(Color.parseColor("#000000"));
        this.f12810o.setTextSize(2, 11.0f);
        this.f12810o.setLayoutParams(layoutParams2);
        this.f12808m.addView(this.f12810o);
        this.f12811p = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f12809n.getId());
        ImageView imageView = this.f12811p;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams3);
            Bitmap bitmapM14851a = C4978a.m14851a("icon_scale.9.png", context);
            if (bitmapM14851a != null) {
                byte[] ninePatchChunk = bitmapM14851a.getNinePatchChunk();
                if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                    this.f12811p.setBackgroundDrawable(new NinePatchDrawable(bitmapM14851a, ninePatchChunk, new Rect(), null));
                }
            }
            this.f12808m.addView(this.f12811p);
        }
        addView(this.f12808m);
    }

    public MapView(Context context, AttributeSet attributeSet) throws IOException {
        super(context, attributeSet);
        this.f12813r = new C4855a();
        this.f12814s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f12815t = true;
        this.f12816u = true;
        this.f12800C = false;
        m14419a(context, (BaiduMapOptions) null);
    }

    /* renamed from: a */
    private void m14419a(Context context, BaiduMapOptions baiduMapOptions) throws IOException {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        this.f12812q = context;
        C4988e.m15069c();
        BMapManager.init();
        if (SysOSUtil.getAuthToken() != null) {
            C5240h.m16574a(SysOSUtil.getAuthToken());
        } else {
            BMapManagerInternal.getInstance().setMapAuthListener(this.f12813r);
            PermissionCheck.permissionCheck();
        }
        m14420a(context, baiduMapOptions, f12794b, f12795c);
        m14418a(context);
        m14432c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f12535h) {
            this.f12805j.setVisibility(4);
        }
        m14430b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f12536i) {
            this.f12808m.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.f12537j) != null) {
            this.f12814s = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f12539l) != null) {
            this.f12807l = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.f12538k) != null) {
            this.f12806k = point;
        }
        m14437e();
    }

    public MapView(Context context, AttributeSet attributeSet, int i11) throws IOException {
        super(context, attributeSet, i11);
        this.f12813r = new C4855a();
        this.f12814s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f12815t = true;
        this.f12816u = true;
        this.f12800C = false;
        m14419a(context, (BaiduMapOptions) null);
    }

    public void cancelRenderMap() {
    }

    public void renderMap() {
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z11) {
    }

    public MapView(Context context, BaiduMapOptions baiduMapOptions) throws IOException {
        super(context);
        this.f12813r = new C4855a();
        this.f12814s = LogoPosition.logoPostionleftBottom.ordinal();
        this.f12815t = true;
        this.f12816u = true;
        this.f12800C = false;
        m14419a(context, baiduMapOptions);
    }

    /* renamed from: a */
    private void m14420a(Context context, BaiduMapOptions baiduMapOptions, String str, int i11) {
        this.f12801f = new MapSurfaceView(context);
        if (baiduMapOptions != null) {
            this.f12802g = new BaiduMap(context, this.f12801f, baiduMapOptions.m14336a());
        } else {
            this.f12802g = new BaiduMap(context, this.f12801f, (C5000q) null);
        }
        addView(this.f12801f);
        C4857c c4857c = new C4857c();
        if (this.f12801f.getBaseMap() != null) {
            this.f12801f.getBaseMap().m14964a(c4857c);
        }
    }

    /* renamed from: a */
    private void m14418a(Context context) throws IOException {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapM14851a = C4978a.m14851a(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (bitmapM14851a == null) {
            return;
        }
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f12804i = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix, true);
        } else if (densityDpi > 320) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f12804i = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix2, true);
        } else {
            this.f12804i = bitmapM14851a;
        }
        if (this.f12804i != null) {
            ImageView imageView = new ImageView(context);
            this.f12803h = imageView;
            imageView.setImageBitmap(this.f12804i);
            addView(this.f12803h);
        }
    }

    public void handleTouchDown(float f11, float f12) {
    }

    public void setCustomStyleFilePathAndMode(String str, int i11) {
    }

    /* renamed from: a */
    private void m14421a(View view) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i11 = layoutParams.width;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        int i12 = layoutParams.height;
        if (i12 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14425a(String str, String str2) {
        MapSurfaceView mapSurfaceView = this.f12801f;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f12793a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f12793a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f12793a, "customStyleFile does not exist , please check!");
        } else {
            this.f12801f.getBaseMap().m14967a(str, str2);
        }
    }
}
