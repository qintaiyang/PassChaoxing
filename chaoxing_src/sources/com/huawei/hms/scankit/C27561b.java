package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p319p.C27614e0;
import com.huawei.hms.scankit.p319p.C27664j0;
import com.huawei.hms.scankit.p319p.C27674k0;
import com.huawei.hms.scankit.p319p.C27694m0;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27782v3;
import com.huawei.hms.scankit.p319p.C27791w3;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.huawei.hms.scankit.p319p.EnumC27685l1;
import com.huawei.hms.scankit.p319p.InterfaceC27619e5;
import com.huawei.hms.scankit.p319p.InterfaceC27629f5;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27561b {

    /* renamed from: H */
    public static final String f103685H = "b";

    /* renamed from: I */
    public static volatile C27782v3 f103686I;

    /* renamed from: J */
    public static volatile C27791w3 f103687J;

    /* renamed from: D */
    private IOnErrorCallback f103691D;

    /* renamed from: a */
    private final Rect f103695a;

    /* renamed from: b */
    private final int f103696b;

    /* renamed from: c */
    private final boolean f103697c;

    /* renamed from: d */
    private Context f103698d;

    /* renamed from: e */
    private HandlerC27559a f103699e;

    /* renamed from: f */
    private InterfaceC27629f5 f103700f;

    /* renamed from: g */
    private C27664j0 f103701g;

    /* renamed from: h */
    private ViewfinderView f103702h;

    /* renamed from: i */
    public TextureView f103703i;

    /* renamed from: j */
    private TextureView.SurfaceTextureListener f103704j;

    /* renamed from: k */
    private Collection<BarcodeFormat> f103705k;

    /* renamed from: l */
    private Map<EnumC27685l1, ?> f103706l;

    /* renamed from: m */
    private String f103707m;

    /* renamed from: o */
    private String f103709o;

    /* renamed from: q */
    private float f103711q;

    /* renamed from: u */
    private boolean f103715u;

    /* renamed from: v */
    private boolean f103716v;

    /* renamed from: w */
    private boolean f103717w;

    /* renamed from: x */
    private IObjectWrapper f103718x;

    /* renamed from: y */
    private InterfaceC27619e5 f103719y;

    /* renamed from: z */
    private IOnResultCallback f103720z;

    /* renamed from: p */
    private boolean f103710p = true;

    /* renamed from: r */
    private boolean f103712r = true;

    /* renamed from: s */
    private boolean f103713s = false;

    /* renamed from: t */
    private boolean f103714t = true;

    /* renamed from: A */
    private boolean f103688A = false;

    /* renamed from: B */
    private boolean f103689B = false;

    /* renamed from: E */
    private boolean f103692E = true;

    /* renamed from: F */
    private boolean f103693F = false;

    /* renamed from: G */
    private boolean f103694G = false;

    /* renamed from: n */
    private boolean f103708n = false;

    /* renamed from: C */
    private boolean f103690C = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.scankit.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C27561b.this.f103701g.m111530m();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.b$b */
    public class b implements C27664j0.d {
        public b() {
        }

        @Override // com.huawei.hms.scankit.p319p.C27664j0.d
        /* renamed from: b */
        public void mo110899b() {
            if (C27561b.this.f103691D != null) {
                try {
                    C27561b.this.f103691D.onError(-1000);
                } catch (RemoteException unused) {
                    C27718o4.m111792b(C27561b.f103685H, "RemoteException");
                }
            }
        }

        @Override // com.huawei.hms.scankit.p319p.C27664j0.d
        /* renamed from: a */
        public void mo110898a() {
        }

        @Override // com.huawei.hms.scankit.p319p.C27664j0.d
        /* renamed from: c */
        public void mo110900c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.b$c */
    public class c implements TextureView.SurfaceTextureListener {
        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            C27561b.this.f103689B = false;
            if (surfaceTexture == null) {
                C27718o4.m111792b(C27561b.f103685H, "*** WARNING *** surfaceCreated() gave us a null surface!");
            }
            if (C27561b.this.f103708n) {
                return;
            }
            C27561b.this.f103708n = true;
            if (C27561b.this.f103698d.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) == 0) {
                C27561b c27561b = C27561b.this;
                c27561b.m110871a(c27561b.f103703i);
            } else {
                if (C27561b.this.f103694G || !(C27561b.this.f103698d instanceof Activity) || Build.VERSION.SDK_INT < 23) {
                    return;
                }
                C27561b.this.f103689B = true;
                ((Activity) C27561b.this.f103698d).requestPermissions(new String[]{"android.permission.CAMERA"}, 1);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C27561b.this.f103708n = false;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.b$d */
    public class d implements InterfaceC27629f5 {
        public d() {
        }

        @Override // com.huawei.hms.scankit.p319p.InterfaceC27629f5
        /* renamed from: a */
        public void mo110901a(HmsScan[] hmsScanArr, Bitmap bitmap, float f11) {
            C27561b.this.m110886a(hmsScanArr, bitmap);
        }
    }

    /* renamed from: f */
    public void m110894f() {
        TextureView textureView;
        TextureView textureView2;
        this.f103690C = false;
        try {
            f103686I = new C27782v3((Bundle) ObjectWrapper.unwrap(this.f103718x), this.f103709o);
            f103686I.m112183h();
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103685H, "RuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103685H, "Exception");
        }
        if (!this.f103688A && !this.f103708n && (textureView2 = this.f103703i) != null) {
            textureView2.setSurfaceTextureListener(this.f103704j);
            if (this.f103708n) {
                m110871a(this.f103703i);
            } else {
                this.f103703i.setSurfaceTextureListener(this.f103704j);
            }
        }
        if (this.f103689B && this.f103698d.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) == 0 && (textureView = this.f103703i) != null) {
            this.f103689B = false;
            m110871a(textureView);
        }
    }

    /* renamed from: g */
    public void m110895g() {
        this.f103690C = false;
        TextureView textureView = this.f103703i;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(this.f103704j);
            this.f103688A = true;
            if (this.f103708n) {
                m110871a(this.f103703i);
            } else {
                this.f103703i.setSurfaceTextureListener(this.f103704j);
            }
        }
    }

    /* renamed from: h */
    public void m110896h() throws InterruptedException {
        this.f103690C = true;
        if (f103686I != null) {
            f103686I.m112184i();
        }
        f103686I = null;
        if (this.f103688A) {
            m110880j();
        }
    }

    /* renamed from: j */
    private void m110880j() throws InterruptedException {
        HandlerC27559a handlerC27559a = this.f103699e;
        if (handlerC27559a != null) {
            handlerC27559a.m110864e();
            this.f103699e = null;
        }
        this.f103701g.m111529l();
    }

    /* renamed from: c */
    public void m110890c() {
        this.f103690C = false;
        try {
            f103687J = new C27791w3((Bundle) ObjectWrapper.unwrap(this.f103718x), this.f103709o);
            f103687J.m112228a("single");
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103685H, "RuntimeException");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103685H, "Exception");
        }
        if (this.f103698d.getPackageManager() != null && !this.f103698d.getPackageManager().hasSystemFeature("android.hardware.camera")) {
            Log.e("scankit", "has no camera");
            return;
        }
        C27614e0 c27614e0M110869a = m110869a(this.f103698d);
        Log.i(f103685H, "onCreate: CameraManageOncreate");
        this.f103701g = new C27664j0(this.f103698d, c27614e0M110869a);
        new Thread(new a()).start();
        this.f103701g.m111512a(new b());
        this.f103704j = new c();
        this.f103700f = new d();
    }

    /* renamed from: d */
    public void m110892d() {
        this.f103690C = true;
        this.f103703i.setSurfaceTextureListener(null);
        this.f103701g.m111528k();
        f103687J.f104838l.m112256b();
        f103687J = null;
    }

    /* renamed from: e */
    public void m110893e() throws InterruptedException {
        this.f103690C = true;
        if (this.f103688A) {
            return;
        }
        m110880j();
    }

    /* renamed from: i */
    public void m110897i() {
        try {
            C27664j0 c27664j0 = this.f103701g;
            if (c27664j0 != null) {
                c27664j0.m111521d(1);
            }
        } catch (RuntimeException unused) {
            C27718o4.m111792b(f103685H, "RuntimeException in reset zoomValue");
        } catch (Exception unused2) {
            C27718o4.m111792b(f103685H, "Exception in reset zoomValue");
        }
    }

    public C27561b(Context context, TextureView textureView, ViewfinderView viewfinderView, Rect rect, int i11, IObjectWrapper iObjectWrapper, boolean z11, String str, boolean z12) {
        this.f103698d = context;
        this.f103702h = viewfinderView;
        this.f103718x = iObjectWrapper;
        this.f103703i = textureView;
        this.f103695a = rect;
        this.f103696b = i11;
        this.f103697c = z11;
        this.f103709o = str;
        this.f103716v = z12;
    }

    /* renamed from: b */
    public boolean m110889b(MotionEvent motionEvent) {
        C27664j0 c27664j0 = this.f103701g;
        if (c27664j0 == null || !this.f103710p || c27664j0.m111523f().m111536a() < C27664j0.c.CAMERA_OPENED.m111536a() || motionEvent.getPointerCount() <= 1) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 2) {
            float fM110868a = m110868a(motionEvent);
            float f11 = this.f103711q;
            if (fM110868a > f11 + 6.0f) {
                m110873a(true, this.f103701g);
            } else if (fM110868a < f11 - 6.0f) {
                m110873a(false, this.f103701g);
            } else {
                C27718o4.m111794d("CaptureHelper", "MotionEvent.ACTION_MOVE no handleZoom");
            }
            this.f103711q = fM110868a;
        } else if (action == 5) {
            this.f103711q = m110868a(motionEvent);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m110871a(TextureView textureView) {
        if (textureView != null && textureView.getSurfaceTexture() != null) {
            try {
                this.f103701g.m111511a(textureView);
                this.f103701g.m111515a(Collections.singletonList(new C27674k0.a(new Rect(-150, -150, 150, 150), 1000)));
                try {
                    this.f103701g.m111531n();
                } catch (Exception unused) {
                    C27718o4.m111792b(f103685H, "initCamera() get exception");
                }
                if (this.f103699e == null) {
                    HandlerC27559a handlerC27559a = new HandlerC27559a(this.f103698d, this.f103702h, this.f103700f, this.f103705k, this.f103706l, this.f103707m, this.f103701g, this.f103695a, this.f103696b, this.f103716v, this.f103692E);
                    this.f103699e = handlerC27559a;
                    handlerC27559a.m110861c(this.f103715u);
                    this.f103699e.m110857a(this.f103717w);
                    this.f103699e.m110860b(this.f103712r);
                    this.f103699e.m110855a(this.f103719y);
                    return;
                }
                return;
            } catch (Exception e11) {
                if (f103686I != null) {
                    f103686I.m112182c(-1002);
                }
                C27718o4.m111791a(f103685H, "initCamera IOException", e11);
                return;
            }
        }
        C27718o4.m111795e(f103685H, "initCamera() no surface view");
    }

    /* renamed from: b */
    public void m110887b(boolean z11) {
        this.f103692E = z11;
    }

    /* renamed from: b */
    public boolean m110888b() {
        return this.f103693F;
    }

    /* renamed from: c */
    public void m110891c(boolean z11) {
        this.f103694G = z11;
    }

    /* renamed from: a */
    private void m110873a(boolean z11, C27664j0 c27664j0) {
        try {
            C27694m0 c27694m0M111524g = c27664j0.m111524g();
            if (c27664j0.m111527j()) {
                int iM111650c = c27694m0M111524g.m111650c();
                int iM111649b = c27694m0M111524g.m111649b();
                if (z11 && iM111649b < iM111650c) {
                    iM111649b++;
                } else if (iM111649b > 0) {
                    iM111649b--;
                } else {
                    C27718o4.m111794d(f103685H, "handleZoom  zoom not change");
                }
                c27664j0.m111521d(iM111649b);
                return;
            }
            C27718o4.m111794d(f103685H, "zoom not supported");
        } catch (RuntimeException unused) {
            Log.e(f103685H, "handleZoom: RuntimeException");
        }
    }

    /* renamed from: a */
    private float m110868a(MotionEvent motionEvent) {
        float x11 = motionEvent.getX(0) - motionEvent.getX(1);
        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
        double dSqrt = Math.sqrt((x11 * x11) + (y11 * y11));
        if (Double.isInfinite(dSqrt) || Double.isNaN(dSqrt)) {
            return 0.0f;
        }
        return BigDecimal.valueOf(dSqrt).floatValue();
    }

    /* renamed from: a */
    public void m110886a(HmsScan[] hmsScanArr, Bitmap bitmap) {
        C27718o4.m111789a("scan-time", "decode time:" + System.currentTimeMillis());
        try {
            String str = f103685H;
            C27718o4.m111794d(str, "result onResult");
            if (this.f103719y.mo110950a()) {
                C27718o4.m111794d(str, "result intercepted");
                return;
            }
            if (f103686I != null) {
                f103686I.m112181a(hmsScanArr);
            }
            if (!this.f103697c) {
                hmsScanArr = C27795w7.m112310a(hmsScanArr);
            }
            if (this.f103719y != null) {
                if (this.f103702h != null && hmsScanArr.length > 0 && hmsScanArr[0] != null) {
                    C27718o4.m111794d(str, "result draw result point");
                    if (this.f103698d instanceof Activity) {
                        this.f103702h.m110847a(hmsScanArr[0].getBorderRect(), C27795w7.m112317c((Activity) this.f103698d), this.f103701g.m111522e());
                    }
                    this.f103690C = false;
                }
                this.f103719y.mo110951a(hmsScanArr);
            }
            if (this.f103720z != null) {
                try {
                    C27718o4.m111794d(str, "result callback end: pauseStatus" + this.f103690C);
                    if (this.f103690C) {
                        return;
                    }
                    if (this.f103717w && hmsScanArr != null && hmsScanArr.length > 0 && hmsScanArr[0] != null) {
                        Context context = this.f103698d;
                        if (context instanceof Activity) {
                            hmsScanArr[0].originalBitmap = C27795w7.m112295a(bitmap, ((Activity) context).getWindowManager().getDefaultDisplay().getRotation());
                        }
                    }
                    this.f103720z.onResult(hmsScanArr);
                } catch (RemoteException e11) {
                    if (f103686I != null) {
                        f103686I.m112182c(-1003);
                    }
                    C27718o4.m111795e("CaptureHelper", "onResult  RemoteException  e:" + e11);
                }
            }
        } catch (RuntimeException e12) {
            Log.e(f103685H, "onResult:RuntimeException " + e12);
        } catch (Exception e13) {
            Log.e(f103685H, "onResult:Exception: " + e13);
        }
    }

    /* renamed from: a */
    public C27561b m110882a(boolean z11) {
        this.f103717w = z11;
        HandlerC27559a handlerC27559a = this.f103699e;
        if (handlerC27559a != null) {
            handlerC27559a.m110857a(z11);
        }
        return this;
    }

    /* renamed from: a */
    public C27561b m110881a(InterfaceC27619e5 interfaceC27619e5) {
        this.f103719y = interfaceC27619e5;
        return this;
    }

    /* renamed from: a */
    public void m110885a(IOnResultCallback iOnResultCallback) {
        this.f103720z = iOnResultCallback;
    }

    /* renamed from: a */
    public C27664j0 m110883a() {
        return this.f103701g;
    }

    /* renamed from: a */
    public void m110884a(IOnErrorCallback iOnErrorCallback) {
        this.f103691D = iOnErrorCallback;
    }

    /* renamed from: a */
    private C27614e0 m110869a(Context context) {
        C27614e0 c27614e0M111275a;
        Activity activity = (Activity) context;
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        Log.i(f103685H, "initCameraConfig:falserotation" + rotation);
        if (rotation == 0) {
            c27614e0M111275a = new C27614e0.b().m111273a(new Point(1920, 1080)).m111272a(1).m111276b(90).m111277b(false).m111274a(true).m111275a();
        } else if (rotation == 1) {
            c27614e0M111275a = new C27614e0.b().m111273a(new Point(1920, 1080)).m111272a(1).m111276b(0).m111277b(false).m111274a(true).m111275a();
        } else if (rotation == 2) {
            c27614e0M111275a = new C27614e0.b().m111273a(new Point(1920, 1080)).m111272a(1).m111276b(270).m111277b(false).m111274a(true).m111275a();
        } else if (rotation != 3) {
            c27614e0M111275a = new C27614e0.b().m111273a(new Point(1920, 1080)).m111272a(1).m111276b(90).m111277b(false).m111274a(true).m111275a();
        } else {
            c27614e0M111275a = new C27614e0.b().m111273a(new Point(1920, 1080)).m111272a(1).m111276b(180).m111277b(false).m111274a(true).m111275a();
        }
        if (C27795w7.m112324f(context) || C27795w7.m112314b(activity) || C27795w7.m112322e(context)) {
            c27614e0M111275a.m111266a(new Point(1080, 1080));
            this.f103693F = true;
        }
        if ("ceres-c3".equals(Build.DEVICE)) {
            c27614e0M111275a = new C27614e0.b().m111273a(new Point(1080, 1920)).m111272a(1).m111277b(false).m111274a(true).m111275a();
        }
        boolean zM112313b = C27795w7.m112313b();
        boolean zM112321e = C27795w7.m112321e();
        if ((!C27795w7.m112322e(context) || zM112313b) && (!C27795w7.m112314b(activity) || zM112321e)) {
            return c27614e0M111275a;
        }
        C27614e0 c27614e0M111275a2 = new C27614e0.b().m111273a(new Point(1080, 1080)).m111272a(1).m111276b(90).m111277b(false).m111274a(true).m111275a();
        this.f103693F = true;
        return c27614e0M111275a2;
    }
}
