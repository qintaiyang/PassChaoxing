package com.baidu.mapapi.map;

import android.annotation.SuppressLint;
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
import android.util.SparseArray;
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
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.util.C5240h;
import com.baidu.platform.comapi.util.MapTaskManager;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TextureMapView extends ViewGroup {

    /* renamed from: a */
    private static final String f13150a = "TextureMapView";

    /* renamed from: b */
    private static String f13151b;

    /* renamed from: c */
    private static int f13152c;

    /* renamed from: d */
    private static int f13153d;

    /* renamed from: e */
    private static final SparseArray<Integer> f13154e;

    /* renamed from: A */
    private int f13155A;

    /* renamed from: B */
    private int f13156B;

    /* renamed from: C */
    private boolean f13157C;

    /* renamed from: f */
    private MapTextureView f13158f;

    /* renamed from: g */
    private BaiduMap f13159g;

    /* renamed from: h */
    private ImageView f13160h;

    /* renamed from: i */
    private Bitmap f13161i;

    /* renamed from: j */
    private ViewOnTouchListenerC5008y f13162j;

    /* renamed from: k */
    private Point f13163k;

    /* renamed from: l */
    private Point f13164l;

    /* renamed from: m */
    private RelativeLayout f13165m;

    /* renamed from: n */
    private TextView f13166n;

    /* renamed from: o */
    private TextView f13167o;

    /* renamed from: p */
    private ImageView f13168p;

    /* renamed from: q */
    private Context f13169q;

    /* renamed from: r */
    private MapAuthListener f13170r;

    /* renamed from: s */
    private float f13171s;

    /* renamed from: t */
    private int f13172t;

    /* renamed from: u */
    private boolean f13173u;

    /* renamed from: v */
    private boolean f13174v;

    /* renamed from: w */
    private int f13175w;

    /* renamed from: x */
    private int f13176x;

    /* renamed from: y */
    private int f13177y;

    /* renamed from: z */
    private int f13178z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.TextureMapView$a */
    public class C4868a implements MapAuthListener {
        public C4868a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.MapAuthListener
        public void setAuthParam(String str) {
            if (str != null) {
                C5240h.m16574a(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.TextureMapView$b */
    public class C4869b implements C4986c.c {

        /* renamed from: a */
        final /* synthetic */ CustomMapStyleCallBack f13180a;

        /* renamed from: b */
        final /* synthetic */ MapCustomStyleOptions f13181b;

        public C4869b(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f13180a = customMapStyleCallBack;
            this.f13181b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onCustomMapStyleLoadFailed(int i11, String str, String str2) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f13180a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i11, str, str2)) && !TextureMapView.this.f13157C) {
                TextureMapView.this.m14493a(str2, this.f13181b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onCustomMapStyleLoadSuccess(boolean z11, String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f13180a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z11, str)) && !TextUtils.isEmpty(str)) {
                TextureMapView.this.m14494a(str, "");
                TextureMapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f13180a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                TextureMapView.this.m14493a(str, this.f13181b);
                TextureMapView.this.f13157C = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.TextureMapView$c */
    public class C4870c implements InterfaceC5223w {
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

        public C4870c() {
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
            String str;
            if (TextureMapView.this.f13158f == null || TextureMapView.this.f13158f.getController() == null) {
                return;
            }
            float zoomLevel = TextureMapView.this.f13158f.getZoomLevel();
            if (zoomLevel < TextureMapView.this.f13158f.getController().mMinZoomLevel) {
                zoomLevel = TextureMapView.this.f13158f.getController().mMinZoomLevel;
            } else if (zoomLevel > TextureMapView.this.f13158f.getController().mMaxZoomLevel) {
                zoomLevel = TextureMapView.this.f13158f.getController().mMaxZoomLevel;
            }
            if (Math.abs(TextureMapView.this.f13171s - zoomLevel) > 0.0f) {
                Integer num = (Integer) TextureMapView.f13154e.get(Math.round(zoomLevel));
                int iIntValue = num.intValue();
                int zoomUnitsInMeter = (int) (iIntValue / TextureMapView.this.f13158f.getController().getZoomUnitsInMeter());
                if (TextureMapView.this.f13168p != null) {
                    int i11 = zoomUnitsInMeter / 2;
                    TextureMapView.this.f13168p.setPadding(i11, 0, i11, 0);
                }
                if (iIntValue >= 1000) {
                    str = String.format(" %d公里 ", Integer.valueOf(iIntValue / 1000));
                } else {
                    str = String.format(" %d米 ", num);
                }
                if (TextureMapView.this.f13166n != null) {
                    TextureMapView.this.f13166n.setText(str);
                }
                if (TextureMapView.this.f13167o != null) {
                    TextureMapView.this.f13167o.setText(str);
                }
                TextureMapView.this.f13171s = zoomLevel;
            }
            TextureMapView.this.m14498b();
            TextureMapView.this.requestLayout();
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
    /* renamed from: com.baidu.mapapi.map.TextureMapView$d */
    public class ViewOnClickListenerC4871d implements View.OnClickListener {
        public ViewOnClickListenerC4871d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            float zoomLevel = TextureMapView.this.f13158f.getZoomLevel();
            float fFloor = zoomLevel - 1.0f;
            double d11 = zoomLevel;
            if (Math.floor(d11) != d11) {
                fFloor = (float) Math.floor(d11);
            }
            float fMax = Math.max(fFloor, TextureMapView.this.f13158f.getController().mMinZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            TextureMapView.this.f13158f.setZoomLevel(fMax);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.map.TextureMapView$e */
    public class ViewOnClickListenerC4872e implements View.OnClickListener {
        public ViewOnClickListenerC4872e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            float zoomLevel = TextureMapView.this.f13158f.getZoomLevel();
            float fCeil = 1.0f + zoomLevel;
            double d11 = zoomLevel;
            if (((int) Math.ceil(d11)) != ((int) zoomLevel)) {
                fCeil = (float) Math.ceil(d11);
            }
            float fMin = Math.min(fCeil, TextureMapView.this.f13158f.getController().mMaxZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            TextureMapView.this.f13158f.setZoomLevel(fMin);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.map.TextureMapView$f */
    public class RunnableC4873f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f13186a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4873f(View view) {
            this.f13186a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TextureMapView.this.removeView(this.f13186a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public TextureMapView(Context context) throws IOException {
        super(context);
        this.f13170r = new C4868a();
        this.f13172t = LogoPosition.logoPostionleftBottom.ordinal();
        this.f13173u = true;
        this.f13174v = true;
        this.f13157C = false;
        m14488a(context, (BaiduMapOptions) null);
    }

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        f13154e = sparseArray;
        sparseArray.append(3, Integer.valueOf(JCameraView.MEDIA_QUALITY_HIGH));
        sparseArray.append(4, 1000000);
        sparseArray.append(5, 500000);
        sparseArray.append(6, 200000);
        sparseArray.append(7, 100000);
        sparseArray.append(8, Integer.valueOf(C33144d.f127404d));
        sparseArray.append(9, 25000);
        sparseArray.append(10, 20000);
        sparseArray.append(11, 10000);
        sparseArray.append(12, 5000);
        sparseArray.append(13, 2000);
        sparseArray.append(14, 1000);
        sparseArray.append(15, 500);
        sparseArray.append(16, 200);
        sparseArray.append(17, 100);
        sparseArray.append(18, 50);
        sparseArray.append(19, 20);
        sparseArray.append(20, 10);
        sparseArray.append(21, 5);
        sparseArray.append(22, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14498b() {
        ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = this.f13162j;
        if (viewOnTouchListenerC5008y == null || !viewOnTouchListenerC5008y.m15125c()) {
            return;
        }
        float f11 = this.f13158f.getBaseMap().m15036w().f14116a;
        this.f13162j.setIsZoomOutEnabled(f11 > this.f13158f.getBaseMap().f14021e);
        this.f13162j.setIsZoomInEnabled(f11 < this.f13158f.getBaseMap().f14020d);
    }

    /* renamed from: c */
    private boolean m14502c() throws ClassNotFoundException {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterTextureMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    private boolean m14504d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: e */
    private void m14506e() {
        HashMap map = new HashMap();
        if (m14502c()) {
            map.put(ExifInterface.GPS_DIRECTION_TRUE, "1");
        } else {
            map.put(ExifInterface.GPS_DIRECTION_TRUE, "0");
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel(NBSSpanMetricUnit.Byte, "M", "0.1", map);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: customMapStylePath String is illegal");
        }
        if (!new File(str).exists()) {
            throw new RuntimeException("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
        f13151b = str;
    }

    @Deprecated
    public static void setIconCustom(int i11) {
        f13153d = i11;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i11) {
        f13152c = i11;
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
        int i11 = this.f13172t;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? LogoPosition.logoPostionleftBottom : LogoPosition.logoPostionRightTop : LogoPosition.logoPostionRightBottom : LogoPosition.logoPostionCenterTop : LogoPosition.logoPostionCenterBottom : LogoPosition.logoPostionleftTop;
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.f13159g;
        baiduMap.f12481g0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f13154e.get((int) this.f13158f.getBaseMap().m15036w().f14116a).intValue();
    }

    public Point getScaleControlPosition() {
        return this.f13163k;
    }

    public int getScaleControlViewHeight() {
        return this.f13155A;
    }

    public int getScaleControlViewWidth() {
        return this.f13156B;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.f13163k != null) {
            this.f13163k = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f13164l != null) {
            this.f13164l = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f13173u = bundle.getBoolean("mZoomControlEnabled");
        this.f13174v = bundle.getBoolean("mScaleControlEnabled");
        this.f13172t = bundle.getInt("logoPosition");
        setPadding(bundle.getInt("paddingLeft"), bundle.getInt("paddingTop"), bundle.getInt("paddingRight"), bundle.getInt("paddingBottom"));
    }

    public final void onDestroy() {
        if (this.f13169q != null) {
            this.f13158f.onDestroy();
        }
        C5240h.m16573a();
        Bitmap bitmap = this.f13161i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f13161i.recycle();
        }
        BMapManagerInternal.getInstance().removeMapAuthListener(this.f13170r);
        this.f13162j.m15126d();
        BMapManager.destroy();
        C4988e.m15067a();
        this.f13169q = null;
    }

    public final void onPause() {
        this.f13158f.onPause();
    }

    public void onResume() {
        this.f13158f.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f13159g) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        Point point = this.f13163k;
        if (point != null) {
            bundle.putParcelable("scalePosition", point);
        }
        Point point2 = this.f13164l;
        if (point2 != null) {
            bundle.putParcelable("zoomPosition", point2);
        }
        bundle.putBoolean("mZoomControlEnabled", this.f13173u);
        bundle.putBoolean("mScaleControlEnabled", this.f13174v);
        bundle.putInt("logoPosition", this.f13172t);
        bundle.putInt("paddingLeft", this.f13175w);
        bundle.putInt("paddingTop", this.f13177y);
        bundle.putInt("paddingRight", this.f13176x);
        bundle.putInt("paddingBottom", this.f13178z);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f13160h) {
            return;
        }
        if (m14504d()) {
            super.removeView(view);
        } else {
            MapTaskManager.postToMainThread(new RunnableC4873f(view), 0L);
        }
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.f13172t = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.f13172t = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            C4986c.m15044a().m15065a(this.f13169q, customMapStyleId, new C4869b(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        m14494a(localCustomStyleFilePath, "");
    }

    public void setMapCustomStyleEnable(boolean z11) {
        MapTextureView mapTextureView = this.f13158f;
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        this.f13158f.getBaseMap().m15023p(z11);
    }

    public void setMapCustomStylePath(String str) {
        m14494a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        this.f13175w = i11;
        this.f13177y = i12;
        this.f13176x = i13;
        this.f13178z = i14;
    }

    public void setScaleControlPosition(Point point) {
        int i11;
        if (point != null && (i11 = point.x) >= 0 && point.y >= 0 && i11 <= getWidth() && point.y <= getHeight()) {
            this.f13163k = point;
            requestLayout();
        }
    }

    public void setZoomControlsPosition(Point point) {
        int i11;
        if (point != null && (i11 = point.x) >= 0 && point.y >= 0 && i11 <= getWidth() && point.y <= getHeight()) {
            this.f13164l = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z11) {
        this.f13165m.setVisibility(z11 ? 0 : 8);
        this.f13174v = z11;
    }

    public void showZoomControls(boolean z11) {
        if (this.f13162j.m15125c()) {
            this.f13162j.setVisibility(z11 ? 0 : 8);
            this.f13173u = z11;
        }
    }

    /* renamed from: c */
    private void m14501c(Context context) {
        ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = new ViewOnTouchListenerC5008y(context);
        this.f13162j = viewOnTouchListenerC5008y;
        if (viewOnTouchListenerC5008y.m15125c()) {
            this.f13162j.setOnZoomOutClickListener(new ViewOnClickListenerC4871d());
            this.f13162j.setOnZoomInClickListener(new ViewOnClickListenerC4872e());
            addView(this.f13162j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"NewApi"})
    public final void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        float width;
        float height;
        Point point;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        m14490a(this.f13160h);
        if (((getWidth() - this.f13175w) - this.f13176x) - this.f13160h.getMeasuredWidth() > 0 && ((getHeight() - this.f13177y) - this.f13178z) - this.f13160h.getMeasuredHeight() > 0) {
            width = ((getWidth() - this.f13175w) - this.f13176x) / getWidth();
            height = ((getHeight() - this.f13177y) - this.f13178z) / getHeight();
        } else {
            this.f13175w = 0;
            this.f13176x = 0;
            this.f13178z = 0;
            this.f13177y = 0;
            width = 1.0f;
            height = 1.0f;
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt != null) {
                MapTextureView mapTextureView = this.f13158f;
                if (childAt == mapTextureView) {
                    mapTextureView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.f13160h;
                    if (childAt == imageView) {
                        float f11 = width * 5.0f;
                        int width2 = (int) (this.f13175w + f11);
                        int i16 = (int) (this.f13176x + f11);
                        float f12 = 5.0f * height;
                        int measuredHeight2 = (int) (this.f13177y + f12);
                        int i17 = (int) (this.f13178z + f12);
                        int i18 = this.f13172t;
                        if (i18 != 1) {
                            if (i18 != 2) {
                                if (i18 != 3) {
                                    if (i18 != 4) {
                                        if (i18 != 5) {
                                            measuredHeight = getHeight() - i17;
                                            measuredWidth = this.f13160h.getMeasuredWidth() + width2;
                                            measuredHeight2 = measuredHeight - this.f13160h.getMeasuredHeight();
                                        } else {
                                            measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                            measuredWidth = getWidth() - i16;
                                            measuredWidth2 = this.f13160h.getMeasuredWidth();
                                        }
                                    } else {
                                        measuredHeight = getHeight() - i17;
                                        measuredHeight2 = measuredHeight - this.f13160h.getMeasuredHeight();
                                        measuredWidth = getWidth() - i16;
                                        measuredWidth2 = this.f13160h.getMeasuredWidth();
                                    }
                                    width2 = measuredWidth - measuredWidth2;
                                } else {
                                    measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                    width2 = (((getWidth() - this.f13160h.getMeasuredWidth()) + this.f13175w) - this.f13176x) / 2;
                                    measuredWidth = (((getWidth() + this.f13160h.getMeasuredWidth()) + this.f13175w) - this.f13176x) / 2;
                                }
                            } else {
                                measuredHeight = getHeight() - i17;
                                measuredHeight2 = measuredHeight - this.f13160h.getMeasuredHeight();
                                width2 = (((getWidth() - this.f13160h.getMeasuredWidth()) + this.f13175w) - this.f13176x) / 2;
                                measuredWidth = (((getWidth() + this.f13160h.getMeasuredWidth()) + this.f13175w) - this.f13176x) / 2;
                            }
                        } else {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.f13160h.getMeasuredWidth() + width2;
                        }
                        this.f13160h.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = this.f13162j;
                        if (childAt == viewOnTouchListenerC5008y) {
                            if (viewOnTouchListenerC5008y.m15125c()) {
                                m14490a(this.f13162j);
                                Point point2 = this.f13164l;
                                if (point2 == null) {
                                    int height2 = (int) (((getHeight() - 15) * height) + this.f13177y);
                                    int width3 = (int) (((getWidth() - 15) * width) + this.f13175w);
                                    int measuredWidth3 = width3 - this.f13162j.getMeasuredWidth();
                                    int measuredHeight3 = height2 - this.f13162j.getMeasuredHeight();
                                    if (this.f13172t == 4) {
                                        height2 -= this.f13160h.getMeasuredHeight();
                                        measuredHeight3 -= this.f13160h.getMeasuredHeight();
                                    }
                                    this.f13162j.layout(measuredWidth3, measuredHeight3, width3, height2);
                                } else {
                                    ViewOnTouchListenerC5008y viewOnTouchListenerC5008y2 = this.f13162j;
                                    int i19 = point2.x;
                                    viewOnTouchListenerC5008y2.layout(i19, point2.y, viewOnTouchListenerC5008y2.getMeasuredWidth() + i19, this.f13164l.y + this.f13162j.getMeasuredHeight());
                                }
                            }
                        } else {
                            RelativeLayout relativeLayout = this.f13165m;
                            if (childAt == relativeLayout) {
                                m14490a(relativeLayout);
                                Point point3 = this.f13163k;
                                if (point3 == null) {
                                    this.f13156B = this.f13165m.getMeasuredWidth();
                                    this.f13155A = this.f13165m.getMeasuredHeight();
                                    int i21 = (int) (this.f13175w + (5.0f * width));
                                    int height3 = (getHeight() - ((int) ((this.f13178z + (height * 5.0f)) + 56.0f))) - this.f13160h.getMeasuredHeight();
                                    this.f13165m.layout(i21, height3, this.f13156B + i21, this.f13155A + height3);
                                } else {
                                    RelativeLayout relativeLayout2 = this.f13165m;
                                    int i22 = point3.x;
                                    relativeLayout2.layout(i22, point3.y, relativeLayout2.getMeasuredWidth() + i22, this.f13163k.y + this.f13165m.getMeasuredHeight());
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    if (mapViewLayoutParams.f12833c == MapViewLayoutParams.ELayoutMode.absoluteMode) {
                                        point = mapViewLayoutParams.f12832b;
                                    } else {
                                        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(mapViewLayoutParams.f12831a);
                                        if (this.f13158f.getBaseMap() != null) {
                                            point = this.f13158f.getBaseMap().m14944a(geoPointLl2mc);
                                        } else {
                                            point = new Point();
                                        }
                                    }
                                    m14490a(childAt);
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

    /* renamed from: b */
    private void m14499b(Context context) throws IOException {
        this.f13165m = new RelativeLayout(context);
        this.f13165m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f13166n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f13166n.setTextColor(Color.parseColor("#FFFFFF"));
        this.f13166n.setTextSize(2, 11.0f);
        TextView textView = this.f13166n;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f13166n.setLayoutParams(layoutParams);
        this.f13166n.setId(Integer.MAX_VALUE);
        this.f13165m.addView(this.f13166n);
        this.f13167o = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f13167o.setTextColor(Color.parseColor("#000000"));
        this.f13167o.setTextSize(2, 11.0f);
        this.f13167o.setLayoutParams(layoutParams2);
        this.f13165m.addView(this.f13167o);
        this.f13168p = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f13166n.getId());
        this.f13168p.setLayoutParams(layoutParams3);
        Bitmap bitmapM14851a = C4978a.m14851a("icon_scale.9.png", context);
        byte[] ninePatchChunk = bitmapM14851a.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        this.f13168p.setBackgroundDrawable(new NinePatchDrawable(bitmapM14851a, ninePatchChunk, new Rect(), null));
        this.f13165m.addView(this.f13168p);
        addView(this.f13165m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14493a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            m14494a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        m14494a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    public TextureMapView(Context context, AttributeSet attributeSet) throws IOException {
        super(context, attributeSet);
        this.f13170r = new C4868a();
        this.f13172t = LogoPosition.logoPostionleftBottom.ordinal();
        this.f13173u = true;
        this.f13174v = true;
        this.f13157C = false;
        m14488a(context, (BaiduMapOptions) null);
    }

    /* renamed from: a */
    private void m14488a(Context context, BaiduMapOptions baiduMapOptions) throws IOException {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        setBackgroundColor(-1);
        this.f13169q = context;
        C4988e.m15069c();
        BMapManager.init();
        if (SysOSUtil.getAuthToken() != null) {
            C5240h.m16574a(SysOSUtil.getAuthToken());
        } else {
            BMapManagerInternal.getInstance().setMapAuthListener(this.f13170r);
            PermissionCheck.permissionCheck();
        }
        m14489a(context, baiduMapOptions, f13151b, f13153d);
        m14487a(context);
        m14501c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f12535h) {
            this.f13162j.setVisibility(4);
        }
        m14499b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f12536i) {
            this.f13165m.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.f12537j) != null) {
            this.f13172t = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f12539l) != null) {
            this.f13164l = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.f12538k) != null) {
            this.f13163k = point;
        }
        m14506e();
    }

    public TextureMapView(Context context, AttributeSet attributeSet, int i11) throws IOException {
        super(context, attributeSet, i11);
        this.f13170r = new C4868a();
        this.f13172t = LogoPosition.logoPostionleftBottom.ordinal();
        this.f13173u = true;
        this.f13174v = true;
        this.f13157C = false;
        m14488a(context, (BaiduMapOptions) null);
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z11) {
    }

    public TextureMapView(Context context, BaiduMapOptions baiduMapOptions) throws IOException {
        super(context);
        this.f13170r = new C4868a();
        this.f13172t = LogoPosition.logoPostionleftBottom.ordinal();
        this.f13173u = true;
        this.f13174v = true;
        this.f13157C = false;
        m14488a(context, baiduMapOptions);
    }

    /* renamed from: a */
    private void m14489a(Context context, BaiduMapOptions baiduMapOptions, String str, int i11) {
        MapTextureView mapTextureView = new MapTextureView(context);
        this.f13158f = mapTextureView;
        addView(mapTextureView);
        if (baiduMapOptions != null) {
            this.f13159g = new BaiduMap(context, this.f13158f, baiduMapOptions.m14336a());
        } else {
            this.f13159g = new BaiduMap(context, this.f13158f, (C5000q) null);
        }
        this.f13158f.getBaseMap().m14964a(new C4870c());
    }

    /* renamed from: a */
    private void m14487a(Context context) throws IOException {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapM14851a = C4978a.m14851a(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f13161i = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix, true);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f13161i = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix2, true);
        } else {
            this.f13161i = bitmapM14851a;
        }
        if (this.f13161i != null) {
            ImageView imageView = new ImageView(context);
            this.f13160h = imageView;
            imageView.setImageBitmap(this.f13161i);
            addView(this.f13160h);
        }
    }

    public void setCustomStyleFilePathAndMode(String str, int i11) {
    }

    /* renamed from: a */
    private void m14490a(View view) {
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
    public void m14494a(String str, String str2) {
        MapTextureView mapTextureView = this.f13158f;
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f13150a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f13150a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f13150a, "customStyleFile does not exist , please check!");
        } else {
            this.f13158f.getBaseMap().m14967a(str, str2);
        }
    }
}
