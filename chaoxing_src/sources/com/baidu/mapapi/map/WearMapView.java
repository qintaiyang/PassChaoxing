package com.baidu.mapapi.map;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.MapViewLayoutParams;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4978a;
import com.baidu.mapsdkplatform.comapi.map.C4986c;
import com.baidu.mapsdkplatform.comapi.map.C4988e;
import com.baidu.mapsdkplatform.comapi.map.C5000q;
import com.baidu.mapsdkplatform.comapi.map.C5002s;
import com.baidu.mapsdkplatform.comapi.map.ViewOnTouchListenerC5008y;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.map.InterfaceC5223w;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.chaoxing.camera.JCameraView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;
import javax.microedition.khronos.opengles.GL10;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(20)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WearMapView extends ViewGroup implements View.OnApplyWindowInsetsListener {
    public static final int BT_INVIEW = 1;

    /* renamed from: b */
    private static String f13254b;

    /* renamed from: h */
    private static final SparseArray<Integer> f13260h;

    /* renamed from: A */
    private float f13261A;

    /* renamed from: B */
    private int f13262B;

    /* renamed from: C */
    private int f13263C;

    /* renamed from: D */
    private int f13264D;

    /* renamed from: E */
    private int f13265E;

    /* renamed from: F */
    private int f13266F;

    /* renamed from: G */
    private int f13267G;

    /* renamed from: H */
    private boolean f13268H;

    /* renamed from: i */
    private MapSurfaceView f13269i;

    /* renamed from: j */
    private BaiduMap f13270j;

    /* renamed from: k */
    private ImageView f13271k;

    /* renamed from: l */
    private Bitmap f13272l;

    /* renamed from: m */
    private ViewOnTouchListenerC5008y f13273m;
    public AnimationTask mTask;
    public Timer mTimer;
    public HandlerC4883f mTimerHandler;

    /* renamed from: n */
    private boolean f13274n;

    /* renamed from: o */
    private Point f13275o;

    /* renamed from: p */
    private Point f13276p;

    /* renamed from: q */
    private RelativeLayout f13277q;

    /* renamed from: r */
    private SwipeDismissView f13278r;

    /* renamed from: s */
    private TextView f13279s;

    /* renamed from: t */
    private TextView f13280t;

    /* renamed from: u */
    private ImageView f13281u;

    /* renamed from: v */
    private boolean f13282v;

    /* renamed from: w */
    private Context f13283w;

    /* renamed from: x */
    ScreenShape f13284x;

    /* renamed from: y */
    private boolean f13285y;

    /* renamed from: z */
    private boolean f13286z;

    /* renamed from: a */
    private static final String f13253a = MapView.class.getSimpleName();

    /* renamed from: c */
    private static int f13255c = 0;

    /* renamed from: d */
    private static int f13256d = 0;

    /* renamed from: e */
    private static int f13257e = 0;

    /* renamed from: f */
    private static int f13258f = 0;

    /* renamed from: g */
    private static int f13259g = 10;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AnimationTask extends TimerTask {
        public AnimationTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Message message = new Message();
            message.what = 1;
            WearMapView.this.mTimerHandler.sendMessage(message);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnDismissCallback {
        void onDismiss();

        void onNotify();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ScreenShape {
        ROUND,
        RECTANGLE,
        UNDETECTED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.WearMapView$a */
    public class C4878a implements C4986c.c {

        /* renamed from: a */
        final /* synthetic */ CustomMapStyleCallBack f13289a;

        /* renamed from: b */
        final /* synthetic */ MapCustomStyleOptions f13290b;

        public C4878a(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f13289a = customMapStyleCallBack;
            this.f13290b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onCustomMapStyleLoadFailed(int i11, String str, String str2) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f13289a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i11, str, str2)) && !WearMapView.this.f13268H) {
                WearMapView.this.m14540a(str2, this.f13290b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onCustomMapStyleLoadSuccess(boolean z11, String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f13289a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z11, str)) && !TextUtils.isEmpty(str)) {
                WearMapView.this.m14541a(str, "");
                WearMapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4986c.c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f13289a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                WearMapView.this.f13268H = true;
                WearMapView.this.m14540a(str, this.f13290b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.WearMapView$b */
    public class C4879b implements InterfaceC5223w {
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

        public C4879b() {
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
            if (WearMapView.this.f13269i == null || WearMapView.this.f13269i.getBaseMap() == null) {
                return;
            }
            float zoomLevel = WearMapView.this.f13269i.getZoomLevel();
            if (zoomLevel < WearMapView.this.f13269i.getController().mMinZoomLevel) {
                zoomLevel = WearMapView.this.f13269i.getController().mMinZoomLevel;
            } else if (zoomLevel > WearMapView.this.f13269i.getController().mMaxZoomLevel) {
                zoomLevel = WearMapView.this.f13269i.getController().mMaxZoomLevel;
            }
            if (Math.abs(WearMapView.this.f13261A - zoomLevel) > 0.0f) {
                Integer num = (Integer) WearMapView.f13260h.get(Math.round(zoomLevel));
                int iIntValue = num.intValue();
                int zoomUnitsInMeter = ((int) (iIntValue / WearMapView.this.f13269i.getController().getZoomUnitsInMeter())) / 2;
                WearMapView.this.f13281u.setPadding(zoomUnitsInMeter, 0, zoomUnitsInMeter, 0);
                if (iIntValue >= 1000) {
                    str = String.format(" %d公里 ", Integer.valueOf(iIntValue / 1000));
                } else {
                    str = String.format(" %d米 ", num);
                }
                WearMapView.this.f13279s.setText(str);
                WearMapView.this.f13280t.setText(str);
                WearMapView.this.f13261A = zoomLevel;
            }
            WearMapView.this.requestLayout();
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
    /* renamed from: com.baidu.mapapi.map.WearMapView$c */
    public class ViewOnClickListenerC4880c implements View.OnClickListener {
        public ViewOnClickListenerC4880c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C5002s c5002sM15036w = WearMapView.this.f13269i.getBaseMap().m15036w();
            c5002sM15036w.f14116a -= 1.0f;
            WearMapView.this.f13269i.getBaseMap().m14961a(c5002sM15036w, 300);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapapi.map.WearMapView$d */
    public class ViewOnClickListenerC4881d implements View.OnClickListener {
        public ViewOnClickListenerC4881d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C5002s c5002sM15036w = WearMapView.this.f13269i.getBaseMap().m15036w();
            c5002sM15036w.f14116a += 1.0f;
            WearMapView.this.f13269i.getBaseMap().m14961a(c5002sM15036w, 300);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.WearMapView$e */
    public class C4882e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f13295a;

        public C4882e(View view) {
            this.f13295a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f13295a.setVisibility(4);
            super.onAnimationEnd(animator);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.baidu.mapapi.map.WearMapView$f */
    public class HandlerC4883f extends Handler {

        /* renamed from: a */
        private final WeakReference<Context> f13297a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC4883f(Context context) {
            this.f13297a = new WeakReference<>(context);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f13297a.get() == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            super.handleMessage(message);
            if (message.what == 1) {
                if (WearMapView.this.f13273m != null) {
                    WearMapView.this.m14542a(true);
                } else {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public WearMapView(Context context) throws IOException {
        super(context);
        this.f13274n = true;
        this.f13282v = true;
        this.f13284x = ScreenShape.ROUND;
        this.f13285y = true;
        this.f13286z = true;
        this.f13268H = false;
        m14534a(context, (BaiduMapOptions) null);
    }

    public final void onEnterAmbient(Bundle bundle) {
        m14532a(0);
    }

    public void onExitAmbient() {
        m14532a(1);
    }

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        f13260h = sparseArray;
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

    /* renamed from: d */
    private void m14554d(Context context) {
        ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = new ViewOnTouchListenerC5008y(context, true);
        this.f13273m = viewOnTouchListenerC5008y;
        if (viewOnTouchListenerC5008y.m15125c()) {
            this.f13273m.setOnZoomOutClickListener(new ViewOnClickListenerC4880c());
            this.f13273m.setOnZoomInClickListener(new ViewOnClickListenerC4881d());
            addView(this.f13273m);
        }
    }

    /* renamed from: e */
    private void m14556e() {
        if (this.f13269i != null && this.f13282v) {
            m14546b();
            this.f13282v = false;
        }
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: customMapStylePath String is illegal");
        }
        if (!new File(str).exists()) {
            throw new RuntimeException("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
        f13254b = str;
    }

    @Deprecated
    public static void setIconCustom(int i11) {
        f13256d = i11;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i11) {
        f13255c = i11;
    }

    private static void setScreenSize(Context context) {
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            super.addView(view, layoutParams);
        }
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.f13270j;
        baiduMap.f12483h0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f13260h.get((int) this.f13269i.getZoomLevel()).intValue();
    }

    public int getScaleControlViewHeight() {
        return this.f13266F;
    }

    public int getScaleControlViewWidth() {
        return this.f13267G;
    }

    public void onCreate(Context context, Bundle bundle) throws IOException {
        if (bundle == null) {
            return;
        }
        MapStatus mapStatus = (MapStatus) bundle.getParcelable("mapstatus");
        if (this.f13275o != null) {
            this.f13275o = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f13276p != null) {
            this.f13276p = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f13285y = bundle.getBoolean("mZoomControlEnabled");
        this.f13286z = bundle.getBoolean("mScaleControlEnabled");
        setPadding(bundle.getInt("paddingLeft"), bundle.getInt("paddingTop"), bundle.getInt("paddingRight"), bundle.getInt("paddingBottom"));
        m14534a(context, new BaiduMapOptions().mapStatus(mapStatus));
    }

    public final void onDestroy() {
        if (this.f13283w != null) {
            this.f13269i.unInit();
        }
        Bitmap bitmap = this.f13272l;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f13272l.recycle();
            this.f13272l = null;
        }
        this.f13273m.m15126d();
        BMapManager.destroy();
        C4988e.m15067a();
        AnimationTask animationTask = this.mTask;
        if (animationTask != null) {
            animationTask.cancel();
        }
        this.f13283w = null;
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f13270j) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        Point point = this.f13275o;
        if (point != null) {
            bundle.putParcelable("scalePosition", point);
        }
        Point point2 = this.f13276p;
        if (point2 != null) {
            bundle.putParcelable("zoomPosition", point2);
        }
        bundle.putBoolean("mZoomControlEnabled", this.f13285y);
        bundle.putBoolean("mScaleControlEnabled", this.f13286z);
        bundle.putInt("paddingLeft", this.f13262B);
        bundle.putInt("paddingTop", this.f13264D);
        bundle.putInt("paddingRight", this.f13263C);
        bundle.putInt("paddingBottom", this.f13265E);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f13271k) {
            return;
        }
        super.removeView(view);
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            C4986c.m15044a().m15065a(this.f13283w, customMapStyleId, new C4878a(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        m14541a(localCustomStyleFilePath, "");
    }

    public void setMapCustomStylePath(String str) {
        m14541a(str, "");
    }

    public void setOnDismissCallbackListener(OnDismissCallback onDismissCallback) {
        SwipeDismissView swipeDismissView = this.f13278r;
        if (swipeDismissView == null) {
            return;
        }
        swipeDismissView.setCallback(onDismissCallback);
    }

    @Override // android.view.View
    public void setPadding(int i11, int i12, int i13, int i14) {
        this.f13262B = i11;
        this.f13264D = i12;
        this.f13263C = i13;
        this.f13265E = i14;
    }

    public void setScaleControlPosition(Point point) {
        int i11;
        if (point != null && (i11 = point.x) >= 0 && point.y >= 0 && i11 <= getWidth() && point.y <= getHeight()) {
            this.f13275o = point;
            requestLayout();
        }
    }

    public void setShape(ScreenShape screenShape) {
        this.f13284x = screenShape;
    }

    public void setViewAnimitionEnable(boolean z11) {
        this.f13274n = z11;
    }

    public void setZoomControlsPosition(Point point) {
        int i11;
        if (point != null && (i11 = point.x) >= 0 && point.y >= 0 && i11 <= getWidth() && point.y <= getHeight()) {
            this.f13276p = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z11) {
        this.f13277q.setVisibility(z11 ? 0 : 8);
        this.f13286z = z11;
    }

    public void showZoomControls(boolean z11) {
        if (this.f13273m.m15125c()) {
            this.f13273m.setVisibility(z11 ? 0 : 8);
            this.f13285y = z11;
        }
    }

    /* renamed from: b */
    private void m14547b(Context context) throws IOException {
        this.f13277q = new RelativeLayout(context);
        this.f13277q.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f13279s = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f13279s.setTextColor(Color.parseColor("#FFFFFF"));
        this.f13279s.setTextSize(2, 11.0f);
        TextView textView = this.f13279s;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f13279s.setLayoutParams(layoutParams);
        this.f13279s.setId(Integer.MAX_VALUE);
        this.f13277q.addView(this.f13279s);
        this.f13280t = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f13280t.setTextColor(Color.parseColor("#000000"));
        this.f13280t.setTextSize(2, 11.0f);
        this.f13280t.setLayoutParams(layoutParams2);
        this.f13277q.addView(this.f13280t);
        this.f13281u = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f13279s.getId());
        this.f13281u.setLayoutParams(layoutParams3);
        Bitmap bitmapM14851a = C4978a.m14851a("icon_scale.9.png", context);
        byte[] ninePatchChunk = bitmapM14851a.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        this.f13281u.setBackgroundDrawable(new NinePatchDrawable(bitmapM14851a, ninePatchChunk, new Rect(), null));
        this.f13277q.addView(this.f13281u);
        addView(this.f13277q);
    }

    /* renamed from: c */
    private void m14551c(Context context) {
        this.f13278r = new SwipeDismissView(context, this);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams((int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), f13258f);
        this.f13278r.setBackgroundColor(Color.argb(0, 0, 0, 0));
        this.f13278r.setLayoutParams(layoutParams);
        addView(this.f13278r);
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (windowInsets.isRound()) {
            this.f13284x = ScreenShape.ROUND;
            return windowInsets;
        }
        this.f13284x = ScreenShape.RECTANGLE;
        return windowInsets;
    }

    public final void onDismiss() {
        removeAllViews();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.mTimer = new Timer();
                AnimationTask animationTask = this.mTask;
                if (animationTask != null) {
                    animationTask.cancel();
                }
                AnimationTask animationTask2 = new AnimationTask();
                this.mTask = animationTask2;
                this.mTimer.schedule(animationTask2, 5000L);
            }
        } else if (this.f13273m.getVisibility() == 0) {
            Timer timer = this.mTimer;
            if (timer != null) {
                if (this.mTask != null) {
                    timer.cancel();
                    this.mTask.cancel();
                }
                this.mTimer = null;
                this.mTask = null;
            }
        } else if (this.f13273m.getVisibility() == 4) {
            if (this.mTimer != null) {
                AnimationTask animationTask3 = this.mTask;
                if (animationTask3 != null) {
                    animationTask3.cancel();
                }
                this.mTimer.cancel();
                this.mTask = null;
                this.mTimer = null;
            }
            m14542a(false);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(20)
    public final void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        float width;
        float height;
        Point point;
        int iM14530a;
        int iM14530a2;
        int iM14530a3;
        int iM14530a4;
        int iM14530a5;
        int childCount = getChildCount();
        m14536a(this.f13271k);
        if (((getWidth() - this.f13262B) - this.f13263C) - this.f13271k.getMeasuredWidth() > 0 && ((getHeight() - this.f13264D) - this.f13265E) - this.f13271k.getMeasuredHeight() > 0) {
            width = ((getWidth() - this.f13262B) - this.f13263C) / getWidth();
            height = ((getHeight() - this.f13264D) - this.f13265E) / getHeight();
        } else {
            this.f13262B = 0;
            this.f13263C = 0;
            this.f13265E = 0;
            this.f13264D = 0;
            width = 1.0f;
            height = 1.0f;
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            View view = this.f13269i;
            if (childAt == view) {
                view.layout(0, 0, getWidth(), getHeight());
            } else if (childAt == this.f13271k) {
                int i16 = (int) (this.f13265E + (12.0f * height));
                if (this.f13284x == ScreenShape.ROUND) {
                    m14536a(this.f13273m);
                    int i17 = f13257e / 2;
                    iM14530a4 = m14530a(i17, this.f13273m.getMeasuredWidth() / 2);
                    iM14530a5 = ((f13257e / 2) - m14530a(i17, i17 - iM14530a4)) + f13259g;
                } else {
                    iM14530a4 = 0;
                    iM14530a5 = 0;
                }
                int i18 = (f13258f - iM14530a4) - i16;
                int measuredHeight = i18 - this.f13271k.getMeasuredHeight();
                int i19 = f13257e - iM14530a5;
                this.f13271k.layout(i19 - this.f13271k.getMeasuredWidth(), measuredHeight, i19, i18);
            } else {
                ViewOnTouchListenerC5008y viewOnTouchListenerC5008y = this.f13273m;
                if (childAt == viewOnTouchListenerC5008y) {
                    if (viewOnTouchListenerC5008y.m15125c()) {
                        m14536a(this.f13273m);
                        Point point2 = this.f13276p;
                        if (point2 == null) {
                            if (this.f13284x == ScreenShape.ROUND) {
                                iM14530a3 = m14530a(f13258f / 2, this.f13273m.getMeasuredWidth() / 2);
                            } else {
                                iM14530a3 = 0;
                            }
                            int i21 = (int) ((12.0f * height) + this.f13264D + iM14530a3);
                            int measuredWidth = (f13257e - this.f13273m.getMeasuredWidth()) / 2;
                            this.f13273m.layout(measuredWidth, i21, this.f13273m.getMeasuredWidth() + measuredWidth, this.f13273m.getMeasuredHeight() + i21);
                        } else {
                            ViewOnTouchListenerC5008y viewOnTouchListenerC5008y2 = this.f13273m;
                            int i22 = point2.x;
                            viewOnTouchListenerC5008y2.layout(i22, point2.y, viewOnTouchListenerC5008y2.getMeasuredWidth() + i22, this.f13276p.y + this.f13273m.getMeasuredHeight());
                        }
                    }
                } else if (childAt == this.f13277q) {
                    if (this.f13284x == ScreenShape.ROUND) {
                        m14536a(viewOnTouchListenerC5008y);
                        int i23 = f13257e / 2;
                        iM14530a = m14530a(i23, this.f13273m.getMeasuredWidth() / 2);
                        iM14530a2 = ((f13257e / 2) - m14530a(i23, i23 - iM14530a)) + f13259g;
                    } else {
                        iM14530a = 0;
                        iM14530a2 = 0;
                    }
                    m14536a(this.f13277q);
                    Point point3 = this.f13275o;
                    if (point3 == null) {
                        this.f13267G = this.f13277q.getMeasuredWidth();
                        this.f13266F = this.f13277q.getMeasuredHeight();
                        int i24 = (int) (this.f13262B + (5.0f * width) + iM14530a2);
                        int i25 = (f13258f - ((int) (this.f13265E + (12.0f * height)))) - iM14530a;
                        this.f13277q.layout(i24, i25 - this.f13277q.getMeasuredHeight(), this.f13267G + i24, i25);
                    } else {
                        RelativeLayout relativeLayout = this.f13277q;
                        int i26 = point3.x;
                        relativeLayout.layout(i26, point3.y, relativeLayout.getMeasuredWidth() + i26, this.f13275o.y + this.f13277q.getMeasuredHeight());
                    }
                } else {
                    View view2 = this.f13278r;
                    if (childAt == view2) {
                        m14536a(view2);
                        this.f13278r.layout(0, 0, this.f13278r.getMeasuredWidth(), f13258f);
                    } else {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof MapViewLayoutParams) {
                            MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                            if (mapViewLayoutParams.f12833c == MapViewLayoutParams.ELayoutMode.absoluteMode) {
                                point = mapViewLayoutParams.f12832b;
                            } else {
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(mapViewLayoutParams.f12831a);
                                if (this.f13269i.getBaseMap() != null) {
                                    point = this.f13269i.getBaseMap().m14944a(geoPointLl2mc);
                                } else {
                                    point = new Point();
                                }
                            }
                            m14536a(childAt);
                            int measuredWidth2 = childAt.getMeasuredWidth();
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            float f11 = mapViewLayoutParams.f12834d;
                            int i27 = (int) (point.x - (f11 * measuredWidth2));
                            int i28 = ((int) (point.y - (mapViewLayoutParams.f12835e * measuredHeight2))) + mapViewLayoutParams.f12836f;
                            childAt.layout(i27, i28, measuredWidth2 + i27, measuredHeight2 + i28);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private int m14530a(int i11, int i12) {
        return i11 - ((int) Math.sqrt(Math.pow(i11, 2.0d) - Math.pow(i12, 2.0d)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14540a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            m14541a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        m14541a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    /* renamed from: d */
    private void m14553d() {
        if (this.f13269i == null || this.f13282v) {
            return;
        }
        m14531a();
        this.f13282v = true;
    }

    public WearMapView(Context context, AttributeSet attributeSet) throws IOException {
        super(context, attributeSet);
        this.f13274n = true;
        this.f13282v = true;
        this.f13284x = ScreenShape.ROUND;
        this.f13285y = true;
        this.f13286z = true;
        this.f13268H = false;
        m14534a(context, (BaiduMapOptions) null);
    }

    /* renamed from: a */
    private void m14534a(Context context, BaiduMapOptions baiduMapOptions) throws IOException {
        Point point;
        Point point2;
        setScreenSize(context);
        setOnApplyWindowInsetsListener(this);
        this.f13283w = context;
        this.mTimerHandler = new HandlerC4883f(context);
        this.mTimer = new Timer();
        AnimationTask animationTask = this.mTask;
        if (animationTask != null) {
            animationTask.cancel();
        }
        AnimationTask animationTask2 = new AnimationTask();
        this.mTask = animationTask2;
        this.mTimer.schedule(animationTask2, 5000L);
        C4988e.m15069c();
        BMapManager.init();
        m14535a(context, baiduMapOptions, f13254b);
        this.f13269i.getController().set3DGestureEnable(false);
        this.f13269i.getController().setOverlookGestureEnable(false);
        m14533a(context);
        m14554d(context);
        m14551c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f12535h) {
            this.f13273m.setVisibility(4);
        }
        m14547b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f12536i) {
            this.f13277q.setVisibility(4);
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f12539l) != null) {
            this.f13276p = point2;
        }
        if (baiduMapOptions == null || (point = baiduMapOptions.f12538k) == null) {
            return;
        }
        this.f13275o = point;
    }

    public WearMapView(Context context, AttributeSet attributeSet, int i11) throws IOException {
        super(context, attributeSet, i11);
        this.f13274n = true;
        this.f13282v = true;
        this.f13284x = ScreenShape.ROUND;
        this.f13285y = true;
        this.f13286z = true;
        this.f13268H = false;
        m14534a(context, (BaiduMapOptions) null);
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z11) {
    }

    public void setMapCustomStyleEnable(boolean z11) {
    }

    public WearMapView(Context context, BaiduMapOptions baiduMapOptions) throws IOException {
        super(context);
        this.f13274n = true;
        this.f13282v = true;
        this.f13284x = ScreenShape.ROUND;
        this.f13285y = true;
        this.f13286z = true;
        this.f13268H = false;
        m14534a(context, baiduMapOptions);
    }

    /* renamed from: b */
    private void m14546b() {
        MapSurfaceView mapSurfaceView = this.f13269i;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.onForeground();
    }

    /* renamed from: a */
    private void m14535a(Context context, BaiduMapOptions baiduMapOptions, String str) {
        this.f13269i = new MapSurfaceView(context);
        if (baiduMapOptions != null) {
            this.f13270j = new BaiduMap(context, this.f13269i, baiduMapOptions.m14336a());
        } else {
            this.f13270j = new BaiduMap(context, this.f13269i, (C5000q) null);
        }
        addView(this.f13269i);
        this.f13269i.getBaseMap().m14964a(new C4879b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14542a(boolean z11) {
        if (this.f13274n) {
            m14537a(this.f13273m, z11);
        }
    }

    /* renamed from: a */
    private void m14533a(Context context) throws IOException {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapM14851a = C4978a.m14851a(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f13272l = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix, true);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f13272l = Bitmap.createBitmap(bitmapM14851a, 0, 0, bitmapM14851a.getWidth(), bitmapM14851a.getHeight(), matrix2, true);
        } else {
            this.f13272l = bitmapM14851a;
        }
        if (this.f13272l != null) {
            ImageView imageView = new ImageView(context);
            this.f13271k = imageView;
            imageView.setImageBitmap(this.f13272l);
            addView(this.f13271k);
        }
    }

    public void setCustomStyleFilePathAndMode(String str, int i11) {
    }

    /* renamed from: a */
    private void m14531a() {
        MapSurfaceView mapSurfaceView = this.f13269i;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.onBackground();
    }

    /* renamed from: a */
    private void m14532a(int i11) {
        MapSurfaceView mapSurfaceView = this.f13269i;
        if (mapSurfaceView == null) {
            return;
        }
        if (i11 == 0) {
            mapSurfaceView.onPause();
            m14553d();
        } else {
            if (i11 != 1) {
                return;
            }
            mapSurfaceView.onResume();
            m14556e();
        }
    }

    /* renamed from: a */
    private void m14536a(View view) {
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

    /* renamed from: a */
    private void m14537a(View view, boolean z11) {
        if (z11) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "TranslationY", 0.0f, -50.0f), ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f));
            animatorSet.addListener(new C4882e(view));
            animatorSet.setDuration(1200L);
            animatorSet.start();
            return;
        }
        view.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, "TranslationY", -50.0f, 0.0f), ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f));
        animatorSet2.setDuration(1200L);
        animatorSet2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14541a(String str, String str2) {
        MapSurfaceView mapSurfaceView = this.f13269i;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f13253a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f13253a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f13253a, "customStyleFile does not exist , please check!");
        } else {
            this.f13269i.getBaseMap().m14967a(str, "");
        }
    }
}
