package com.huawei.hms.scankit;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27746r3;
import com.huawei.hms.scankit.p319p.C27749r6;
import com.huawei.hms.scankit.p319p.C27791w3;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.huawei.hms.scankit.p319p.InterfaceC27619e5;
import com.huawei.hms.scankit.util.OpencvJNI;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30777bt;
import java.util.Iterator;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BinderC27567e extends IRemoteViewDelegate.Stub implements InterfaceC27619e5, SensorEventListener {

    /* renamed from: y */
    private static final String f103782y = "e";

    /* renamed from: z */
    protected static boolean f103783z;

    /* renamed from: b */
    protected int f103785b;

    /* renamed from: c */
    protected Context f103786c;

    /* renamed from: d */
    protected ProviderRemoteView f103787d;

    /* renamed from: e */
    protected TextureView f103788e;

    /* renamed from: f */
    protected C27561b f103789f;

    /* renamed from: g */
    protected IOnResultCallback f103790g;

    /* renamed from: h */
    protected SensorManager f103791h;

    /* renamed from: i */
    protected View.OnClickListener f103792i;

    /* renamed from: l */
    protected Boolean f103795l;

    /* renamed from: m */
    protected AlertDialog f103796m;

    /* renamed from: n */
    protected Rect f103797n;

    /* renamed from: o */
    private IObjectWrapper f103798o;

    /* renamed from: p */
    protected boolean f103799p;

    /* renamed from: q */
    private OrientationEventListener f103800q;

    /* renamed from: r */
    private boolean f103801r;

    /* renamed from: s */
    protected boolean f103802s;

    /* renamed from: v */
    protected IOnLightCallback f103805v;

    /* renamed from: w */
    protected LinearLayout f103806w;

    /* renamed from: a */
    private volatile C27791w3 f103784a = null;

    /* renamed from: j */
    protected boolean f103793j = false;

    /* renamed from: k */
    protected final Float f103794k = Float.valueOf(40.0f);

    /* renamed from: t */
    protected boolean f103803t = true;

    /* renamed from: u */
    private Point f103804u = null;

    /* renamed from: x */
    boolean f103807x = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.e$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            BinderC27567e.this.f103789f.m110889b(motionEvent);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.e$b */
    public class b extends OrientationEventListener {
        public b(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            int rotation = ((Activity) BinderC27567e.this.f103786c).getWindowManager().getDefaultDisplay().getRotation();
            boolean zM112313b = C27795w7.m112313b();
            boolean zM112321e = C27795w7.m112321e();
            if (C27795w7.m112322e(BinderC27567e.this.f103786c) && !zM112313b) {
                BinderC27567e.this.m110946a(90);
                return;
            }
            if (C27795w7.m112314b((Activity) BinderC27567e.this.f103786c) && !zM112321e) {
                BinderC27567e.this.m110946a(90);
                return;
            }
            if (rotation == 0) {
                BinderC27567e.this.m110946a(90);
                return;
            }
            if (rotation == 1) {
                BinderC27567e.this.m110946a(0);
            } else if (rotation == 2) {
                BinderC27567e.this.m110946a(270);
            } else {
                if (rotation != 3) {
                    return;
                }
                BinderC27567e.this.m110946a(180);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.scankit.e$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            BinderC27567e.this.f103796m.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: b */
    public void m110952b(Point point, boolean z11) {
        int i11;
        int i12;
        float f11;
        float f12;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f103788e.getLayoutParams();
        float f13 = point.x;
        float f14 = point.y;
        boolean zM112313b = C27795w7.m112313b();
        C27718o4.m111794d(f103782y, "initSurfaceViewSize: isPortraitScreen: " + C27795w7.m112317c((Activity) this.f103786c) + " inMultiWindow: " + C27795w7.m112324f(this.f103786c) + " isInMultiWindowFreeform: " + C27795w7.m112314b((Activity) this.f103786c) + " isPadOrFold: " + C27795w7.m112328j(this.f103786c) + " isFoldStateExpand: " + C27795w7.m112326h(this.f103786c) + " isPad: " + C27795w7.m112327i(this.f103786c) + " inMagicWindow: " + C27795w7.m112322e(this.f103786c) + " ignore: " + zM112313b + " screen: " + point.toString() + " width: " + layoutParams.width + " height: " + layoutParams.height + " inMagicWindow " + C27795w7.m112322e(this.f103786c) + " ignore " + zM112313b + " isInit " + z11 + " isSpecialExpectSize " + this.f103789f.m110888b());
        if (C27795w7.m112317c((Activity) this.f103786c) || (C27795w7.m112322e(this.f103786c) && !(C27795w7.m112322e(this.f103786c) && zM112313b))) {
            f103783z = false;
            int i13 = 1280;
            if ("ceres-c3".equals(Build.DEVICE)) {
                i11 = 1280;
                i12 = 1280;
            } else {
                i11 = 1080;
                i12 = 1920;
            }
            if (z11 && (C27795w7.m112324f(this.f103786c) || C27795w7.m112314b((Activity) this.f103786c) || C27795w7.m112322e(this.f103786c))) {
                i11 = 1280;
                i12 = 1280;
            }
            if (this.f103789f.m110888b()) {
                i12 = 1280;
            } else {
                i13 = i11;
            }
            float f15 = i13;
            float f16 = f13 / f15;
            float f17 = i12;
            float f18 = f14 / f17;
            if (f16 > f18) {
                layoutParams.width = -1;
                layoutParams.height = (int) (f17 * f16);
                layoutParams.gravity = 17;
            } else {
                layoutParams.height = -1;
                layoutParams.width = (int) (f15 * f18);
                layoutParams.gravity = 17;
            }
        } else {
            f103783z = true;
            float f19 = 1280.0f;
            if (z11 && (C27795w7.m112324f(this.f103786c) || C27795w7.m112314b((Activity) this.f103786c) || C27795w7.m112322e(this.f103786c))) {
                f11 = 1280.0f;
                f12 = 1280.0f;
            } else {
                f11 = 1920.0f;
                f12 = 1080.0f;
            }
            if (this.f103789f.m110888b()) {
                f12 = 1280.0f;
            } else {
                f19 = f11;
            }
            float f21 = f13 / f19;
            float f22 = f14 / f12;
            if (f21 > f22) {
                layoutParams.width = -1;
                layoutParams.height = (int) (f12 * f21);
                layoutParams.gravity = 17;
            } else {
                layoutParams.height = -1;
                layoutParams.width = (int) (f19 * f22);
                layoutParams.gravity = 17;
            }
        }
        this.f103788e.setLayoutParams(layoutParams);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void resumeContinuouslyScan() throws RemoteException {
        this.f103807x = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m110946a(int i11) {
        C27561b c27561b = this.f103789f;
        if (c27561b == null || c27561b.m110883a() == null) {
            return;
        }
        try {
            Point pointM110945a = m110945a(this.f103786c);
            if (i11 != this.f103789f.m110883a().m111520d()) {
                this.f103789f.m110883a().m111517b(i11);
            }
            if (this.f103789f.m110883a().m111526i()) {
                Point point = this.f103804u;
                if (point == null || point.x != pointM110945a.x) {
                    m110949a(pointM110945a, false);
                }
            }
        } catch (NullPointerException unused) {
            C27718o4.m111795e(f103782y, "adjustCameraOrientation: nullpoint");
        } catch (Exception unused2) {
            C27718o4.m111795e(f103782y, "adjustCameraOrientation: Exception");
        }
    }

    /* renamed from: c */
    public void mo110954c() {
        Object systemService = this.f103786c.getSystemService(C30777bt.f117979ac);
        if (systemService instanceof SensorManager) {
            SensorManager sensorManager = (SensorManager) systemService;
            this.f103791h = sensorManager;
            Iterator<Sensor> it = sensorManager.getSensorList(-1).iterator();
            while (it.hasNext()) {
                if (5 == it.next().getType()) {
                    this.f103793j = true;
                    return;
                }
            }
        }
    }

    /* renamed from: d */
    public ProviderRemoteView mo110955d() {
        return new ProviderRemoteView(DynamicModuleInitializer.getContext() == null ? this.f103786c : DynamicModuleInitializer.getContext(), true);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public HmsScan[] decodeWithBitmap(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        boolean z11;
        boolean z12;
        boolean z13;
        if (!C27746r3.f104630A) {
            OpencvJNI.init();
        }
        Bundle bundle = (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) ? new Bundle() : (Bundle) ObjectWrapper.unwrap(iObjectWrapper2);
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            z12 = false;
            z13 = true;
        } else {
            z11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.USE_APK, false);
            z12 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.SUPPORT_ROLLBACK, false);
            z13 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getBoolean(DetailRect.PARSE_RESULT, true);
        }
        C27746r3.f104636f = z13;
        if (z12 && !C27746r3.f104631a && z11) {
            return new HmsScan[]{C27749r6.m111966b()};
        }
        if (this.f103784a == null) {
            try {
                this.f103784a = new C27791w3(bundle, DetailRect.PHOTO_MODE);
            } catch (RuntimeException unused) {
                C27718o4.m111792b(f103782y, "RuntimeException");
            } catch (Exception unused2) {
                C27718o4.m111792b(f103782y, "Exception");
            }
        }
        return m110948a(iObjectWrapper, iObjectWrapper2);
    }

    /* renamed from: f */
    public void m110957f() {
        try {
            C27561b c27561b = this.f103789f;
            if (c27561b == null || c27561b.m110883a() == null) {
                return;
            }
            this.f103789f.m110883a().m111514a(C37120q0.f137322e);
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "offFlashRuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "offFlashException");
        }
    }

    /* renamed from: g */
    public void m110958g() {
        try {
            C27561b c27561b = this.f103789f;
            if (c27561b == null || c27561b.m110883a() == null) {
                return;
            }
            this.f103789f.m110883a().m111514a("torch");
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "openFlashRuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "openFlashException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public IObjectWrapper getView() {
        return ObjectWrapper.wrap(this.f103787d);
    }

    /* renamed from: h */
    public void m110959h() {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.f103786c).create();
        this.f103796m = alertDialogCreate;
        alertDialogCreate.show();
        View viewInflate = LayoutInflater.from(DynamicModuleInitializer.getContext() == null ? this.f103786c : DynamicModuleInitializer.getContext()).inflate(C27555R.layout.scankit_dialog_layout, (ViewGroup) null);
        Window window = this.f103796m.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.y = 60;
        window.setAttributes(attributes);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setContentView(viewInflate);
        window.setGravity(80);
        viewInflate.findViewById(C27555R.id.dialog_sure_btn).setOnClickListener(new c());
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onCreate(Bundle bundle) {
        Context context = this.f103786c;
        if ((context instanceof Activity) && ((Activity) context).getWindow() != null) {
            ((Activity) this.f103786c).getWindow().setFlags(16777216, 16777216);
        }
        Context context2 = this.f103786c;
        if (context2 != null && context2.getPackageManager() != null) {
            this.f103803t = this.f103786c.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
            C27718o4.m111794d("Scankit", "initlight hasFlash " + this.f103803t);
        }
        mo110956e();
        this.f103789f.m110881a(this);
        this.f103787d.setOnTouchListener(new a());
        IOnResultCallback iOnResultCallback = this.f103790g;
        if (iOnResultCallback != null) {
            this.f103789f.m110885a(iOnResultCallback);
        }
        this.f103789f.m110882a(this.f103801r);
        this.f103789f.m110890c();
        if (Build.VERSION.SDK_INT >= 24) {
            b bVar = new b(this.f103786c);
            this.f103800q = bVar;
            if (bVar.canDetectOrientation()) {
                this.f103800q.enable();
            } else {
                this.f103800q.disable();
            }
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onDestroy() {
        try {
            this.f103789f.m110892d();
            OrientationEventListener orientationEventListener = this.f103800q;
            if (orientationEventListener != null && orientationEventListener.canDetectOrientation()) {
                this.f103800q.disable();
            }
            if (this.f103786c != null) {
                this.f103786c = null;
            }
            AlertDialog alertDialog = this.f103796m;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.f103796m.dismiss();
            this.f103796m = null;
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "onDestroyRuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "onDestroyException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onPause() {
        try {
            this.f103789f.m110893e();
            this.f103791h.unregisterListener(this);
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "onPauseRuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "onPauseException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onResume() {
        try {
            this.f103789f.m110894f();
            SensorManager sensorManager = this.f103791h;
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(5), 2);
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "onResumeRuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "onResumeException");
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f103793j && sensorEvent.sensor.getType() == 5 && this.f103803t) {
            boolean z11 = sensorEvent.values[0] > this.f103794k.floatValue();
            this.f103795l = Boolean.valueOf(z11);
            if (z11) {
                if (sensorEvent.values[0] > 600.0f) {
                    if (this.f103806w != null && !m110953b()) {
                        this.f103806w.setVisibility(8);
                    }
                    IOnLightCallback iOnLightCallback = this.f103805v;
                    if (iOnLightCallback != null) {
                        try {
                            iOnLightCallback.onVisibleChanged(false);
                            return;
                        } catch (RemoteException unused) {
                            C27718o4.m111795e(f103782y, "onSensorChanged RemoteException");
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (C27795w7.m112301a(this.f103786c)) {
                if (this.f103806w != null) {
                    C27718o4.m111794d("Scankit", "initlight onSensorChanged open");
                    this.f103806w.setVisibility(0);
                }
                IOnLightCallback iOnLightCallback2 = this.f103805v;
                if (iOnLightCallback2 != null) {
                    try {
                        iOnLightCallback2.onVisibleChanged(true);
                    } catch (RemoteException unused2) {
                        C27718o4.m111795e(f103782y, "onSensorChanged RemoteException");
                    }
                }
            }
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStart() {
        try {
            this.f103789f.m110895g();
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "onStartRuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "onStartException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStop() {
        try {
            this.f103789f.m110896h();
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "onStopRuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "onStopException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void pauseContinuouslyScan() throws RemoteException {
        C27561b c27561b = this.f103789f;
        if (c27561b != null) {
            c27561b.m110897i();
        }
        this.f103807x = true;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnClickListener(IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper != null) {
            this.f103792i = (View.OnClickListener) ObjectWrapper.unwrap(iObjectWrapper);
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnErrorCallback(IOnErrorCallback iOnErrorCallback) throws RemoteException {
        C27561b c27561b = this.f103789f;
        if (c27561b != null) {
            c27561b.m110884a(iOnErrorCallback);
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnLightVisbleCallBack(IOnLightCallback iOnLightCallback) throws RemoteException {
        this.f103805v = iOnLightCallback;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnResultCallback(IOnResultCallback iOnResultCallback) {
        this.f103790g = iOnResultCallback;
        C27561b c27561b = this.f103789f;
        if (c27561b != null) {
            c27561b.m110885a(iOnResultCallback);
        }
    }

    public BinderC27567e(Context context, int i11, Object obj, IObjectWrapper iObjectWrapper, boolean z11, boolean z12, boolean z13) {
        this.f103785b = 0;
        this.f103799p = false;
        this.f103786c = context;
        this.f103785b = i11;
        this.f103798o = iObjectWrapper;
        if (obj instanceof Rect) {
            this.f103797n = (Rect) obj;
        } else {
            this.f103797n = null;
        }
        this.f103799p = z11;
        this.f103801r = z12;
        this.f103802s = z13;
    }

    /* renamed from: e */
    public void mo110956e() {
        ProviderRemoteView providerRemoteViewMo110955d = mo110955d();
        this.f103787d = providerRemoteViewMo110955d;
        this.f103788e = (TextureView) providerRemoteViewMo110955d.findViewById(C27555R.id.surfaceView);
        C27561b c27561b = new C27561b(this.f103786c, this.f103788e, null, this.f103797n, this.f103785b, this.f103798o, this.f103799p, "CustomizedView", true);
        this.f103789f = c27561b;
        c27561b.m110887b(this.f103802s);
        mo110954c();
        m110949a((Point) null, true);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public boolean getLightStatus() throws RemoteException {
        return m110953b();
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOffLight() throws RemoteException {
        m110957f();
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOnLight() throws RemoteException {
        m110958g();
    }

    /* renamed from: a */
    private static Point m110945a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (!C27795w7.m112324f(context) && !C27795w7.m112322e(context)) {
            defaultDisplay.getRealSize(point);
            return point;
        }
        Log.i(f103782y, "initSurfaceView: is in MultiWindowMode");
        defaultDisplay.getSize(point);
        return point;
    }

    /* renamed from: a */
    public void m110949a(Point point, boolean z11) {
        try {
            if (this.f103786c.getSystemService("window") != null) {
                if (point == null) {
                    point = m110945a(this.f103786c);
                }
                this.f103804u = point;
                m110952b(point, z11);
            }
        } catch (NullPointerException unused) {
            C27718o4.m111795e(f103782y, "initSurfaceView: nullpoint");
        } catch (Exception unused2) {
            C27718o4.m111795e(f103782y, "initSurfaceView: Exception");
        }
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27619e5
    /* renamed from: a */
    public boolean mo110951a(HmsScan[] hmsScanArr) {
        AlertDialog alertDialog;
        if (hmsScanArr == null || hmsScanArr.length <= 0 || (alertDialog = this.f103796m) == null || !alertDialog.isShowing()) {
            return false;
        }
        this.f103796m.dismiss();
        return false;
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27619e5
    /* renamed from: a */
    public boolean mo110950a() {
        return this.f103807x;
    }

    /* renamed from: a */
    private HmsScan[] m110948a(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        boolean z11;
        int iM112311b;
        if (iObjectWrapper == null) {
            C27718o4.m111792b("ScankitRemoteS", "bitmap is null");
            return new HmsScan[0];
        }
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z11 = false;
            iM112311b = 0;
        } else {
            iM112311b = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.FORMAT_FLAG);
            int i11 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
            DetailRect.HMSSCAN_SDK_VALUE = i11;
            z11 = i11 >= 2;
            if (z11) {
                iM112311b = C27795w7.m112311b(iM112311b);
            }
        }
        HmsScan[] hmsScanArrM111971b = C27749r6.m111965a().m111971b((Bitmap) ObjectWrapper.unwrap(iObjectWrapper), iM112311b, true, this.f103784a);
        if (!z11) {
            hmsScanArrM111971b = C27795w7.m112310a(hmsScanArrM111971b);
        }
        if (hmsScanArrM111971b.length == 0) {
            m110959h();
            return hmsScanArrM111971b;
        }
        HmsScan hmsScan = hmsScanArrM111971b[0];
        if (hmsScan != null && TextUtils.isEmpty(hmsScan.originalValue)) {
            m110959h();
        }
        return hmsScanArrM111971b;
    }

    /* renamed from: b */
    public boolean m110953b() {
        try {
            return this.f103789f.m110883a().m111525h().equals("torch");
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103782y, "getFlashStatusRuntimeException");
            return false;
        } catch (Exception unused2) {
            C27718o4.m111792b(f103782y, "getFlashStatusException");
            return false;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i11) {
    }
}
