package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.LocationManager;
import android.media.projection.MediaProjectionManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import b30.InterfaceC2862a;
import c30.C3093d;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.login.C16774n;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.daimajia.numberprogressbar.NumberProgressBar;
import com.huawei.hms.android.SystemUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.DialogManager;
import com.toofifi.mobile.bean.DeviceInfo;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.smallball.FeituBoxMasterControlService;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30686b;
import com.toofifi.mobile.utils.C30687c;
import com.toofifi.mobile.utils.C30690f;
import com.toofifi.mobile.utils.C30701q;
import java.io.IOException;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t20.C40136g;
import t20.C40141l;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import u20.C40427g;
import u20.C40428h;
import u20.InterfaceC40426f;
import v20.DialogC40621e;
import v20.DialogC40622f;
import v20.DialogC40625i;
import v20.ViewOnClickListenerC40624h;
import w20.C41108b;
import w20.InterfaceC41107a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MainActivityNew extends BaseActivity implements View.OnClickListener, C3093d.a, InterfaceC41107a {

    /* renamed from: b1 */
    public static final String f116903b1 = "MainActivityNew";

    /* renamed from: c1 */
    public static C30701q f116904c1 = null;

    /* renamed from: d1 */
    public static long f116905d1 = 0;

    /* renamed from: e1 */
    public static String f116906e1 = null;

    /* renamed from: f1 */
    public static String[] f116907f1 = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: g1 */
    public static String[] f116908g1 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    /* renamed from: h1 */
    public static final /* synthetic */ boolean f116909h1 = true;

    /* renamed from: A */
    public GridView f116910A;

    /* renamed from: B */
    public GridView f116911B;

    /* renamed from: E */
    public C3093d f116915E;

    /* renamed from: F */
    public C3093d f116916F;

    /* renamed from: G */
    public C40136g f116917G;

    /* renamed from: H */
    public DialogC40622f f116918H;

    /* renamed from: J */
    public DialogC40625i f116920J;

    /* renamed from: K */
    public DialogC40621e f116921K;

    /* renamed from: L */
    public boolean f116922L;

    /* renamed from: O */
    public MediaProjectionManager f116925O;

    /* renamed from: R */
    public boolean f116929R;

    /* renamed from: U */
    public PowerManager f116932U;

    /* renamed from: V */
    public PowerManager.WakeLock f116933V;

    /* renamed from: Y0 */
    public InterfaceC2862a f116940Y0;

    /* renamed from: a0 */
    public WifiManager f116943a0;

    /* renamed from: o */
    public boolean f116947o;

    /* renamed from: p */
    public ImageView f116948p;

    /* renamed from: q */
    public TextView f116949q;

    /* renamed from: r */
    public TextView f116950r;

    /* renamed from: s */
    public LinearLayout f116951s;

    /* renamed from: t */
    public TextView f116952t;

    /* renamed from: u */
    public TextView f116953u;

    /* renamed from: v */
    public ImageView f116954v;

    /* renamed from: w */
    public RelativeLayout f116955w;

    /* renamed from: x */
    public ImageView f116956x;

    /* renamed from: y */
    public TextView f116957y;

    /* renamed from: z */
    public TextView f116958z;

    /* renamed from: C */
    public List<C40136g> f116912C = new ArrayList();

    /* renamed from: D */
    public List<C40136g> f116914D = new ArrayList();

    /* renamed from: I */
    public List<DeviceInfo> f116919I = new ArrayList();

    /* renamed from: M */
    public float f116923M = 0.3f;

    /* renamed from: N */
    public float f116924N = 1.0f;

    /* renamed from: P */
    public int f116926P = 1000;

    /* renamed from: Q */
    public long f116928Q = 0;

    /* renamed from: S */
    public long f116930S = 0;

    /* renamed from: T */
    public long f116931T = 0;

    /* renamed from: W */
    public int f116935W = 0;

    /* renamed from: X */
    public Handler f116937X = null;

    /* renamed from: Y */
    public boolean f116939Y = false;

    /* renamed from: Z */
    public int f116941Z = 0;

    /* renamed from: b0 */
    public C41108b f116945b0 = new C41108b();

    /* renamed from: c0 */
    public boolean f116946c0 = false;

    /* renamed from: C0 */
    public int f116913C0 = 0;

    /* renamed from: P0 */
    public boolean f116927P0 = false;

    /* renamed from: V0 */
    public boolean f116934V0 = false;

    /* renamed from: W0 */
    public long f116936W0 = 0;

    /* renamed from: X0 */
    public long f116938X0 = 0;

    /* renamed from: Z0 */
    public String f116942Z0 = null;

    /* renamed from: a1 */
    public String f116944a1 = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TipStatus {
        UNCONNECTED,
        CONNECTING,
        SEARCHING,
        NODEVICE,
        DEVICE,
        DEVICES
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$a */
    public class DialogInterfaceOnDismissListenerC30613a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC30613a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            MainActivityNew.this.f116918H.m165291m();
            DialogC40625i dialogC40625i = MainActivityNew.this.f116920J;
            if (dialogC40625i == null || dialogC40625i.isShowing()) {
                return;
            }
            ApplicationC0064a.m247b().f216a.m123784d0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$b */
    public class DialogInterfaceOnCancelListenerC30614b implements DialogInterface.OnCancelListener {
        public DialogInterfaceOnCancelListenerC30614b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            MainActivityNew.this.f116918H.m165291m();
            DialogC40625i dialogC40625i = MainActivityNew.this.f116920J;
            if (dialogC40625i == null || dialogC40625i.isShowing()) {
                return;
            }
            ApplicationC0064a.m247b().f216a.m123784d0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$c */
    public class RunnableC30615c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30615c() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainActivityNew.this.f116935W = C40428h.m164320e();
            C30685a.m124438h("after f_permission=" + MainActivityNew.this.f116935W, new Object[0]);
            MainActivityNew mainActivityNew = MainActivityNew.this;
            if (mainActivityNew.f116935W == 0) {
                MainActivityNew.this.startActivityForResult(mainActivityNew.f116925O.createScreenCaptureIntent(), 17);
            } else {
                C30496d.m123640d().m123646g(4110);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$d */
    public class RunnableC30616d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30616d() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainActivityNew.this.f116935W = C40428h.m164320e();
            C30685a.m124438h("after f_permission=" + MainActivityNew.this.f116935W, new Object[0]);
            MainActivityNew mainActivityNew = MainActivityNew.this;
            if (mainActivityNew.f116935W == 0) {
                mainActivityNew.m124263j6();
            } else {
                C30496d.m123640d().m123646g(4110);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$e */
    public class RunnableC30617e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30617e() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            DialogC40622f dialogC40622f = MainActivityNew.this.f116918H;
            if (dialogC40622f != null && dialogC40622f.isShowing()) {
                MainActivityNew.this.f116918H.dismiss();
            }
            MainActivityNew.this.f116935W = C40428h.m164320e();
            MainActivityNew mainActivityNew = MainActivityNew.this;
            if (mainActivityNew.f116935W == 0) {
                mainActivityNew.m124265m6();
            } else {
                mainActivityNew.m124259W5(1001);
                Toast.makeText(MainActivityNew.this, C30454R.string.haveno_float_permission, 0).show();
            }
            MainActivityNew.this.f116934V0 = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$f */
    public class RunnableC30618f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30618f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainActivityNew.this.f116927P0 = true;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$g */
    public class RunnableC30619g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30619g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainActivityNew.this.m124264k6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$h */
    public class RunnableC30620h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30620h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainActivityNew.this.f116947o = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$i */
    public class RunnableC30621i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30621i() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainActivityNew.this.f116929R = false;
            MainActivityNew.this.m124257R5(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$j */
    public class RunnableC30622j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f116970a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30622j(String str) {
            this.f116970a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if ((TextUtils.isEmpty(this.f116970a) || (!TextUtils.isEmpty(MainActivityNew.f116906e1) && !this.f116970a.equals(MainActivityNew.f116906e1))) && C40427g.m164311h() == 0) {
                MainActivityNew.this.m124262i6();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.MainActivityNew$k */
    public class RunnableC30623k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30623k() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            DialogC40622f dialogC40622f = MainActivityNew.this.f116918H;
            if (dialogC40622f != null && dialogC40622f.isShowing()) {
                MainActivityNew.this.f116918H.dismiss();
            }
            MainActivityNew.this.f116935W = C40428h.m164320e();
            MainActivityNew mainActivityNew = MainActivityNew.this;
            if (mainActivityNew.f116935W == 0) {
                mainActivityNew.m124265m6();
            } else {
                mainActivityNew.m124259W5(1001);
                Toast.makeText(MainActivityNew.this, C30454R.string.haveno_float_permission, 0).show();
            }
            MainActivityNew.this.f116934V0 = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: A5 */
    public static byte m124234A5(byte b11, int i11) {
        if (i11 > 7 || i11 < 0) {
            return (byte) 0;
        }
        return (byte) ((b11 >> i11) & 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0225 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:3:0x0001, B:80:0x029c, B:82:0x02a0, B:84:0x02a4, B:86:0x02aa, B:88:0x02b0, B:90:0x02bd, B:15:0x001b, B:17:0x002d, B:19:0x0035, B:21:0x003d, B:23:0x0061, B:28:0x006d, B:30:0x0075, B:32:0x007b, B:33:0x0088, B:34:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00d3, B:41:0x00e2, B:42:0x00ec, B:43:0x00f8, B:45:0x0105, B:46:0x011c, B:48:0x014a, B:50:0x0155, B:52:0x015a, B:54:0x0180, B:56:0x0188, B:58:0x018c, B:60:0x0190, B:79:0x0299, B:51:0x0158, B:47:0x0121, B:63:0x01a2, B:64:0x01df, B:66:0x0220, B:65:0x01e2, B:67:0x0225, B:69:0x025c, B:71:0x0261, B:73:0x0287, B:75:0x028d, B:77:0x0291, B:70:0x025f), top: B:95:0x0001 }] */
    /* renamed from: I5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m124253I5(TipStatus tipStatus) {
        DialogC40622f dialogC40622f;
        RelativeLayout relativeLayout;
        TextView textView;
        Resources resources;
        int i11;
        try {
            int iOrdinal = tipStatus.ordinal();
            if (iOrdinal == 0) {
                this.f116919I.clear();
                C40428h.m164325j();
                C40428h.m164326k(null);
                this.f116955w.setClickable(true);
                this.f116957y.setText(getResources().getText(C30454R.string.tip_disconnect_device));
                this.f116957y.setTextColor(getResources().getColor(C30454R.color.red));
                this.f116958z.setText(C40427g.m164311h() == 0 ? C30454R.string.tip_select_device : C30454R.string.across_ip_connect);
                this.f116958z.setVisibility(0);
                this.f116956x.setVisibility(0);
                this.f116910A.setAlpha(this.f116923M);
                this.f116911B.setAlpha(this.f116923M);
                this.f116955w.setBackgroundResource(C30454R.color.device_connected);
                DialogC40625i dialogC40625i = this.f116920J;
                if ((dialogC40625i == null || !dialogC40625i.isShowing()) && !this.f116939Y) {
                    this.f116939Y = true;
                    if (C40427g.m164311h() == 0) {
                        m124262i6();
                    }
                }
            } else {
                if (iOrdinal == 1) {
                    this.f116955w.setClickable(false);
                    this.f116957y.setText(getResources().getText(C30454R.string.tip_network_connecting));
                    this.f116957y.setTextColor(getResources().getColor(C30454R.color.text_devices));
                    this.f116958z.setVisibility(8);
                    this.f116956x.setVisibility(8);
                    this.f116910A.setAlpha(this.f116923M);
                    this.f116911B.setAlpha(this.f116923M);
                    relativeLayout = this.f116955w;
                } else if (iOrdinal == 2) {
                    this.f116955w.setClickable(false);
                    this.f116957y.setText(getResources().getText(C30454R.string.tip_network_searching));
                    this.f116957y.setTextColor(getResources().getColor(C30454R.color.text_devices));
                    this.f116958z.setVisibility(8);
                    this.f116956x.setVisibility(8);
                    this.f116910A.setAlpha(this.f116923M);
                    this.f116911B.setAlpha(this.f116923M);
                    relativeLayout = this.f116955w;
                } else if (iOrdinal != 3) {
                    if (iOrdinal == 4 || iOrdinal == 5) {
                        this.f116919I.clear();
                        this.f116919I.addAll(C40428h.m164324i());
                        if (C40428h.f147602n == null) {
                            String strM124258U5 = m124258U5();
                            if (this.f116934V0 && !TextUtils.isEmpty(this.f116942Z0)) {
                                String strM124237F5 = m124237F5(this);
                                if (strM124237F5.equals("\"" + this.f116942Z0 + "\"") || strM124237F5.equals(this.f116942Z0)) {
                                    if (ApplicationC0064a.m247b().f216a != null) {
                                        if (!AppStatusManager.m123663g()) {
                                            ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
                                        }
                                        ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
                                    }
                                    C40427g.f147544h.lock();
                                    if (ApplicationC0064a.m247b().f217b != null) {
                                        ApplicationC0064a.m247b().f217b.m124182l(0);
                                    }
                                    C40427g.f147543g = 0;
                                    C40427g.f147544h.unlock();
                                    m124239H5(2);
                                    ApplicationC0064a.m247b().f216a.m123752I(C40428h.f147602n, strM124258U5);
                                    SystemClock.sleep(100L);
                                    m124267o6();
                                    byte b11 = this.f116919I.get(0).compatibleId;
                                    if (b11 >= 6) {
                                        ApplicationC0064a.m247b().f216a.m123786e(strM124258U5, "");
                                    } else if (b11 >= 5) {
                                        ApplicationC0064a.m247b().f216a.m123826z0(strM124258U5, 1);
                                    } else {
                                        C40428h.m164326k(strM124258U5);
                                        ApplicationC0064a.m247b().f216a.m123761N0(strM124258U5);
                                    }
                                }
                            }
                        }
                        this.f116955w.setClickable(true);
                        if (TextUtils.isEmpty(C40428h.f147602n)) {
                            this.f116957y.setText(getResources().getText(C30454R.string.tip_disconnect_device));
                            textView = this.f116957y;
                            resources = getResources();
                            i11 = C30454R.color.red;
                        } else {
                            m124267o6();
                            this.f116957y.setText(String.format(getText(C30454R.string.tip_connect_device).toString(), C40428h.m164323h(C40428h.f147602n)));
                            textView = this.f116957y;
                            resources = getResources();
                            i11 = C30454R.color.text_devices;
                        }
                        textView.setTextColor(resources.getColor(i11));
                        this.f116958z.setText(C40427g.m164311h() == 0 ? C30454R.string.tip_select_device : C30454R.string.across_ip_connect);
                        this.f116958z.setVisibility(0);
                        this.f116956x.setVisibility(0);
                        this.f116910A.setAlpha(this.f116924N);
                        this.f116911B.setAlpha(this.f116924N);
                        this.f116955w.setBackgroundResource(C30454R.color.transparent);
                        if (!this.f116939Y && TextUtils.isEmpty(C40428h.f147602n) && this.f116034f && !this.f116946c0) {
                            Log.d(f116903b1, "show the SelectDeviceDialog");
                            this.f116939Y = true;
                            if (C40427g.m164311h() == 0) {
                                m124262i6();
                            }
                        }
                    }
                }
                relativeLayout.setBackgroundResource(C30454R.color.device_connected);
            }
            if (!this.f116934V0 && (dialogC40622f = this.f116918H) != null && dialogC40622f.isShowing() && C40427g.m164311h() == 0 && System.currentTimeMillis() - this.f116930S > C23470c.f86893b) {
                this.f116930S = System.currentTimeMillis();
                m124262i6();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: P5 */
    public void m124256P5(C40136g c40136g) throws Throwable {
        Message messageObtain = Message.obtain();
        Log.e(f116903b1, "FuncModeClick enter, app status info, AppStatus=" + AppStatusManager.m123657a() + ", ip=" + AppStatusManager.m123658b());
        int i11 = (AppStatusManager.m123665i() || AppStatusManager.m123664h()) ? 1 : (AppStatusManager.m123677u() || AppStatusManager.m123676t()) ? 2 : (AppStatusManager.m123670n() || AppStatusManager.m123669m()) ? 3 : (AppStatusManager.m123672p() || AppStatusManager.m123671o()) ? 4 : 0;
        if (C40428h.m164328m()) {
            C40428h.f147567N = false;
            C30496d.m123640d().m123652m(4099, 0);
            return;
        }
        if (TextUtils.isEmpty(C40428h.f147602n)) {
            return;
        }
        if (getText(C30454R.string.start_screen).toString().equals(c40136g.f146286a) && c40136g.f146289d == 0) {
            if (C40428h.m164328m()) {
                C40428h.f147567N = false;
                C30496d.m123640d().m123652m(4099, 0);
                return;
            }
            if (this.f116910A.getAlpha() == this.f116924N) {
                if (AppStatusManager.m123668l() || AppStatusManager.m123667k()) {
                    m123591x5(C30454R.string.movie2mirror);
                    this.f116929R = true;
                    m124257R5(true);
                    m123586s5(new RunnableC30621i(), 10000L);
                    ApplicationC0064a.m247b().f216a.m123777X0();
                    return;
                }
                if (AppStatusManager.m123663g()) {
                    int iM164320e = C40428h.m164320e();
                    this.f116935W = iM164320e;
                    if (iM164320e == 0) {
                        m124265m6();
                        return;
                    } else {
                        m124259W5(1001);
                        Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (getText(C30454R.string.stop_screen).toString().equals(c40136g.f146286a) && c40136g.f146289d == 1) {
            ApplicationC0064a.m247b().f216a.m123745E0();
            return;
        }
        if (getText(C30454R.string.function_media).toString().equals(c40136g.f146286a)) {
            if (!AppStatusManager.m123665i() && !AppStatusManager.m123664h()) {
                startActivity(new Intent(this, (Class<?>) VideoAudioListActivity.class));
                return;
            }
            messageObtain.what = 4100;
            messageObtain.arg1 = 0;
            messageObtain.arg2 = i11;
            C30496d.m123640d().m123653n(messageObtain);
            return;
        }
        if (getText(C30454R.string.function_image).toString().equals(c40136g.f146286a)) {
            if (!AppStatusManager.m123665i() && !AppStatusManager.m123664h()) {
                startActivity(new Intent(this, (Class<?>) PhotosListActivity.class));
                return;
            }
            messageObtain.what = 4100;
            messageObtain.arg1 = 1;
            messageObtain.arg2 = i11;
            C30496d.m123640d().m123653n(messageObtain);
            return;
        }
        if (getText(C30454R.string.function_server_screen).toString().equals(c40136g.f146286a)) {
            if (!AppStatusManager.m123674r() && !AppStatusManager.m123673q()) {
                startActivity(new Intent(this, (Class<?>) ServerScreenNewActivity.class));
                return;
            }
            messageObtain.what = 4100;
            messageObtain.arg1 = 2;
            messageObtain.arg2 = i11;
            C30496d.m123640d().m123653n(messageObtain);
            return;
        }
        if (getText(C30454R.string.function_document).toString().equals(c40136g.f146286a)) {
            if (AppStatusManager.m123674r() || AppStatusManager.m123673q()) {
                messageObtain.what = 4100;
                messageObtain.arg1 = 3;
                messageObtain.arg2 = i11;
                C30496d.m123640d().m123653n(messageObtain);
                return;
            }
            return;
        }
        if (getText(C30454R.string.function_carema).toString().equals(c40136g.f146286a)) {
            if (AppStatusManager.m123674r() || AppStatusManager.m123673q()) {
                messageObtain.what = 4100;
                messageObtain.arg1 = 4;
                messageObtain.arg2 = i11;
                C30496d.m123640d().m123653n(messageObtain);
                return;
            }
            return;
        }
        if (getText(C30454R.string.function_server_snapshoot).toString().equals(c40136g.f146286a)) {
            if (AppStatusManager.m123674r() || AppStatusManager.m123673q()) {
                messageObtain.what = 4100;
                messageObtain.arg1 = 5;
                messageObtain.arg2 = i11;
                C30496d.m123640d().m123653n(messageObtain);
                return;
            }
            return;
        }
        if (getText(C30454R.string.function_remote).toString().equals(c40136g.f146286a)) {
            if (!AppStatusManager.m123674r() && !AppStatusManager.m123673q()) {
                startActivity(new Intent(this, (Class<?>) RemoteControlActivity.class));
                return;
            }
            messageObtain.what = 4100;
            messageObtain.arg1 = 6;
            messageObtain.arg2 = i11;
            C30496d.m123640d().m123653n(messageObtain);
            return;
        }
        if (!getText(C30454R.string.function_microphone).toString().equals(c40136g.f146286a)) {
            getText(C30454R.string.speech_tool).toString().equals(c40136g.f146286a);
            return;
        }
        if (AppStatusManager.m123674r() || AppStatusManager.m123673q()) {
            messageObtain.what = 4100;
            messageObtain.arg1 = 7;
            messageObtain.arg2 = i11;
            C30496d.m123640d().m123653n(messageObtain);
        }
    }

    /* renamed from: i6 */
    public final void m124262i6() {
        String strM124451u = C30685a.m124451u(2);
        this.f116919I.clear();
        this.f116919I.addAll(C40428h.m164324i());
        Log.i(f116903b1, "dealSelectDeviceClick -- " + strM124451u + ", deviceList.size = " + this.f116919I.size());
        DialogC40622f dialogC40622f = this.f116918H;
        if (dialogC40622f != null && dialogC40622f.isShowing() && this.f116934V0) {
            this.f116918H.m165292o();
        }
        if (this.f116918H == null) {
            this.f116918H = new DialogC40622f(this);
        }
        this.f116918H.m165288i(f116906e1 == null ? getText(C30454R.string.wifi_disconnected).toString() : String.format(getText(C30454R.string.tip_connect).toString(), f116906e1));
        this.f116918H.m165289j(this.f116919I, C40428h.f147602n, 0);
        this.f116918H.setOnDismissListener(new DialogInterfaceOnDismissListenerC30613a());
        this.f116918H.setOnCancelListener(new DialogInterfaceOnCancelListenerC30614b());
        if (this.f116918H.isShowing()) {
            return;
        }
        this.f116918H.show();
    }

    /* renamed from: p6 */
    public final void m124268p6() throws Throwable {
        m124239H5(0);
        ApplicationC0064a.m247b().f216a.m123824y0(C40428h.f147602n);
        if (C40428h.m164330o() == 1) {
            m123572U4();
            m123591x5(C30454R.string.ready_touping);
        }
        this.f116928Q = System.currentTimeMillis();
    }

    /* renamed from: F5 */
    public static String m124237F5(Context context) {
        String ssid;
        String str = f116903b1;
        Log.e(str, "getWIFISSID() enter. who=" + C30685a.m124451u(2));
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (!(locationManager != null ? locationManager.isProviderEnabled(Constant.NETWORK_KEY) : false) && SystemClock.uptimeMillis() - f116905d1 > 5000) {
            f116905d1 = SystemClock.uptimeMillis();
            Toast.makeText(context, context.getString(C30454R.string.gps_unable), 0).show();
        }
        int i11 = Build.VERSION.SDK_INT;
        String strReplace = null;
        if (i11 <= 26 || i11 == 28) {
            Log.e(str, "getWIFISSID() SDK_INT<=26 || SDK_INT==28, SDK_INT=" + i11);
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            if (connectionInfo != null) {
                ssid = connectionInfo.getSSID();
                strReplace = ssid.replace("\"", "");
            }
        } else if (i11 == 27) {
            Log.e(str, "getWIFISSID() SDK_INT==27");
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (!f116909h1 && connectivityManager == null) {
                throw new AssertionError();
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getExtraInfo() != null) {
                ssid = activeNetworkInfo.getExtraInfo();
                strReplace = ssid.replace("\"", "");
            }
        } else {
            Log.e(str, "getWIFISSID() SDK_INT(else)==" + i11);
            WifiManager wifiManager2 = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            WifiInfo connectionInfo2 = wifiManager2 != null ? wifiManager2.getConnectionInfo() : null;
            if (connectionInfo2 != null) {
                strReplace = connectionInfo2.getSSID();
            }
        }
        if (strReplace == null) {
            strReplace = "NULL";
        }
        Log.e(str, "getWIFISSID() exit, ssid=" + strReplace);
        return strReplace;
    }

    /* renamed from: G5 */
    private void m124238G5() throws Throwable {
        if (f116904c1 == null) {
            f116904c1 = new C30701q(this);
        }
        int iM124501a = f116904c1.m124501a();
        if (iM124501a != 3) {
            String str = f116903b1;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("startConnectSsid() to openWifi() by wifiAdmin.checkState()=");
            sb2.append(iM124501a);
            sb2.append(", android version = ");
            int i11 = Build.VERSION.SDK_INT;
            sb2.append(i11);
            Log.e(str, sb2.toString());
            if (i11 >= 29) {
                Toast.makeText(this, getString(C30454R.string.cannot_open_wifi), 1).show();
                return;
            }
        }
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(this, "android.permission.CHANGE_WIFI_STATE");
        String str2 = f116903b1;
        Log.d(str2, "checkChangeWifiPermission wifiGrantedState = " + iCheckSelfPermission);
        if (iCheckSelfPermission != 0) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.CHANGE_WIFI_STATE")) {
                return;
            }
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.CHANGE_WIFI_STATE"}, 1002);
            return;
        }
        if (iM124501a == 3) {
            Log.e(str2, "startConnectSsid() to connectSsid() by wifiAdmin.checkState()=" + iM124501a);
            m124269q6();
            return;
        }
        Log.e(str2, "startConnectSsid() to openWifi() by wifiAdmin.checkState()=" + iM124501a + ", android version = " + Build.VERSION.SDK_INT);
        f116904c1.m124503c();
        this.f116038j = SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m124239H5(int i11) throws Throwable {
        C30685a.m124434d("refreshScreenSharedUi state=" + i11);
        if (i11 == 0) {
            C40136g c40136g = this.f116917G;
            c40136g.f146288c = false;
            c40136g.f146286a = getText(C30454R.string.start_screen).toString();
            this.f116917G.f146289d = 0;
            this.f116915E.notifyDataSetChanged();
            m124257R5(true);
            return;
        }
        if (i11 == 1) {
            m124257R5(false);
            C40136g c40136g2 = this.f116917G;
            c40136g2.f146288c = true;
            c40136g2.f146286a = getText(C30454R.string.stop_screen).toString();
            this.f116917G.f146289d = 1;
            this.f116915E.notifyDataSetChanged();
            return;
        }
        if (i11 == 2) {
            m124257R5(false);
            C40136g c40136g3 = this.f116917G;
            c40136g3.f146288c = false;
            c40136g3.f146286a = getText(C30454R.string.start_screen).toString();
            this.f116917G.f146289d = 0;
            this.f116915E.notifyDataSetChanged();
        }
    }

    /* renamed from: V5 */
    private void m124244V5() {
        if (TextUtils.isEmpty(this.f116942Z0)) {
            return;
        }
        String strM124237F5 = m124237F5(this);
        Log.i(f116903b1, "checkTargetWifiState() wifi_ssid=" + strM124237F5 + ", ssid(NFC) = " + this.f116942Z0);
        if (strM124237F5.equals("unknown id") || strM124237F5.equals("NULL")) {
            this.f116934V0 = false;
            return;
        }
        if (strM124237F5.equals("\"" + this.f116942Z0 + "\"") || strM124237F5.equals(this.f116942Z0)) {
            m123592y5(this.f116942Z0 + " " + getString(C30454R.string.connect_ok));
            this.f116944a1 = null;
            return;
        }
        m123592y5(this.f116942Z0 + " " + getString(C30454R.string.connect_failed_need_manual_connect));
        if (TextUtils.isEmpty(this.f116942Z0)) {
            return;
        }
        if (this.f116920J == null) {
            DialogC40625i dialogC40625i = new DialogC40625i(this);
            this.f116920J = dialogC40625i;
            dialogC40625i.setOnCancelListener(new DialogInterfaceOnCancelListenerC30657k(this));
            this.f116920J.setOnDismissListener(new DialogInterfaceOnDismissListenerC30658l(this));
        }
        this.f116920J.m165300b(this.f116942Z0, this.f116944a1);
        if (!this.f116920J.isShowing()) {
            this.f116920J.show();
        }
        DialogC40622f dialogC40622f = this.f116918H;
        if (dialogC40622f != null && dialogC40622f.isShowing()) {
            this.f116918H.dismiss();
        }
        if (ApplicationC0064a.m247b().f216a != null) {
            ApplicationC0064a.m247b().f216a.m123779Z0(this.f116942Z0, this.f116944a1);
        }
        this.f116942Z0 = null;
        this.f116944a1 = null;
    }

    /* renamed from: b6 */
    private void m124248b6(int i11) {
        m124253I5(i11 != 0 ? i11 != 1 ? TipStatus.DEVICES : TipStatus.DEVICE : this.f116035g ? TipStatus.NODEVICE : TipStatus.UNCONNECTED);
    }

    @Override // w20.InterfaceC41107a
    /* renamed from: M2 */
    public void mo124254M2(int i11) {
        Log.d(f116903b1, "NFCReadError : code = " + i11);
        m123592y5("NFC data error : code = " + i11);
    }

    /* renamed from: R5 */
    public final void m124257R5(boolean z11) throws Throwable {
        if (!this.f116929R || z11) {
            return;
        }
        this.f116929R = false;
        int iM164320e = C40428h.m164320e();
        this.f116935W = iM164320e;
        if (iM164320e == 0) {
            SystemClock.sleep(200L);
            m124265m6();
        } else {
            m124259W5(1001);
            Toast.makeText(this, C30454R.string.haveno_float_permission, 0).show();
        }
    }

    /* renamed from: W5 */
    public void m124259W5(int i11) throws Throwable {
        Intent intent;
        String strM124474b = C30690f.m124474b("ro.product.board");
        String strM124474b2 = C30690f.m124474b(SystemUtils.PRODUCT_BRAND);
        boolean z11 = strM124474b != null && strM124474b.toLowerCase().contains("m5s") && strM124474b2 != null && strM124474b2.toLowerCase().contains("meizu");
        Log.e(f116903b1, "requestAlertWindowPermission() brand=" + strM124474b2 + ", board=" + strM124474b + "; isMeizuPhone=" + z11);
        if (z11) {
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName()));
            intent.setFlags(268435456);
        } else {
            intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(Uri.parse("package:" + getPackageName()));
        }
        startActivityForResult(intent, i11);
    }

    @Override // w20.InterfaceC41107a
    /* renamed from: X3 */
    public void mo124260X3(String str, String str2) throws Throwable {
        boolean zBooleanValue = ((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue();
        Log.e(f116903b1, "NFCReadSuccess : ssid = " + str + ", key = " + str2 + ", is_first_launch = " + zBooleanValue);
        if (zBooleanValue) {
            this.f116946c0 = true;
            ViewOnClickListenerC40624h viewOnClickListenerC40624h = new ViewOnClickListenerC40624h(this);
            viewOnClickListenerC40624h.setOnDismissListener(new DialogInterfaceOnDismissListenerC30655i(this));
            viewOnClickListenerC40624h.m165296f(getText(C30454R.string.nfc_need_permission).toString());
            viewOnClickListenerC40624h.m165295d(new ViewOnClickListenerC30656j(this, viewOnClickListenerC40624h));
            viewOnClickListenerC40624h.show();
            return;
        }
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        boolean z11 = ((Integer) Class.forName("android.miui.AppOpsUtils").getMethod("getApplicationAutoStart", Context.class, String.class).invoke(null, this, getPackageName())).intValue() == 0;
        int iM164320e = C40428h.m164320e();
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION");
        int iCheckSelfPermission2 = ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION");
        int iCheckSelfPermission3 = ContextCompat.checkSelfPermission(this, "android.permission.CHANGE_WIFI_STATE");
        Log.e(f116903b1, "isBgStart = " + z11 + ", f_permission =" + iM164320e + ", permission1 = " + iCheckSelfPermission + ", permission3 = " + iCheckSelfPermission3);
        if (z11 && iM164320e == 0 && iCheckSelfPermission == 0 && iCheckSelfPermission3 == 0) {
            if (((Integer) C30686b.m124455d("spkey_support_acrossip_play", 0)).intValue() == 1) {
                Toast.makeText(this, getString(C30454R.string.nfc_fefused_by_crossip), 1).show();
                return;
            }
            this.f116946c0 = false;
            if (AppStatusManager.m123671o() || AppStatusManager.m123672p() || AppStatusManager.m123667k() || AppStatusManager.m123668l()) {
                ApplicationC0064a.m247b().f216a.m123777X0();
                m123592y5(getString(C30454R.string.nfc_onemore_time));
                return;
            }
            C40427g.m164305b(this);
            if (AppStatusManager.m123674r() || AppStatusManager.m123673q()) {
                m123592y5(getString(C30454R.string.refuse_switch_wifi));
                return;
            }
            this.f116934V0 = true;
            this.f116942Z0 = str;
            this.f116944a1 = str2;
            m124238G5();
            return;
        }
        StringBuilder sb2 = new StringBuilder(getString(C30454R.string.toast_permission_title) + " ");
        if (!z11) {
            sb2.append(getString(C30454R.string.toast_permission_backgroundstart));
        }
        if (iM164320e != 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(z11 ? "" : "、");
            sb3.append(getString(C30454R.string.toast_permission_alertwindow));
            sb2.append(sb3.toString());
        }
        if (iCheckSelfPermission != 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(iM164320e == 0 ? "" : "、");
            sb4.append(getString(C30454R.string.toast_permission_gps));
            sb2.append(sb4.toString());
        }
        if (iCheckSelfPermission2 != 0) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(iCheckSelfPermission == 0 ? "" : "、");
            sb5.append(getString(C30454R.string.toast_permission_wifilocation));
            sb2.append(sb5.toString());
        }
        if (iCheckSelfPermission3 != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(iCheckSelfPermission2 == 0 ? "" : "、");
            sb6.append(getString(C30454R.string.toast_permission_wifistate));
            sb2.append(sb6.toString());
        }
        Toast.makeText(this, sb2.toString(), 1).show();
    }

    /* renamed from: a6 */
    public void m124261a6() throws Throwable {
        C30685a.m124438h(f116903b1, "clearDeviceListUI()");
        this.f116919I.clear();
        C40428h.m164325j();
        C40428h.m164326k(null);
        m124248b6(0);
        m124239H5(2);
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: f5 */
    public void mo123579f5(int i11) {
        if (((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            return;
        }
        this.f116913C0++;
        DialogC40622f dialogC40622f = this.f116918H;
        if (dialogC40622f != null && dialogC40622f.isShowing() && !this.f116934V0 && this.f116913C0 < 2) {
            this.f116918H.m165286g(i11);
        }
        if (i11 == 1) {
            m124253I5(TipStatus.CONNECTING);
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            m124253I5(TipStatus.UNCONNECTED);
        } else {
            Log.e("broadcast_debug", "before call MSG_GET_DEVICE_LIST_DELAYED by networkOnConnection() NETWORK_COMPLETED");
            this.f116937X.removeMessages(InterfaceC40426f.f147450I0);
            this.f116937X.sendEmptyMessageDelayed(InterfaceC40426f.f147450I0, 1000L);
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, android.app.Activity
    public void finish() throws IOException {
        C30685a.m124438h(f116903b1, "finish -- next onDestroy");
        ApplicationC0064a.m247b().f218c = null;
        if (((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            super.finish();
            return;
        }
        if (!this.f116946c0) {
            moveTaskToBack(true);
        }
        if (ApplicationC0064a.m247b().f216a != null) {
            if (!AppStatusManager.m123663g()) {
                ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
            }
            ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
        }
        if (ApplicationC0064a.m247b().f216a != null) {
            ApplicationC0064a.m247b().f216a.m123812s1();
        }
        ApplicationC0064a.m247b().m254h();
        C40427g.m164305b(this);
        super.finish();
        if (this.f116946c0) {
            return;
        }
        System.exit(0);
    }

    /* renamed from: j6 */
    public final void m124263j6() {
        String str = f116903b1;
        Log.e(str, "dosthWhenWifiConnected() wifi_ssid=" + f116906e1 + ", isCalledConnectSsid=" + this.f116927P0 + ", who=" + C30685a.m124451u(2));
        if (this.f116927P0) {
            this.f116937X.removeMessages(InterfaceC40426f.f147444F0);
            this.f116927P0 = false;
            m124244V5();
        }
        if (((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            return;
        }
        String str2 = f116906e1;
        String strM124237F5 = m124237F5(this);
        f116906e1 = strM124237F5;
        if (this.f116946c0) {
            Log.e(str, "dosthWhenWifiConnected() return by isFirstLaunchByNFC=true");
            return;
        }
        C40428h.f147601m = strM124237F5;
        int ipAddress = this.f116943a0.getConnectionInfo().getIpAddress();
        String str3 = (ipAddress & 255) + C3734b.f7400h + ((ipAddress >> 8) & 255) + C3734b.f7400h + ((ipAddress >> 16) & 255) + C3734b.f7400h + ((ipAddress >> 24) & 255);
        if (str3 == null) {
            str3 = f116906e1;
        }
        C40428h.f147599k = str3;
        if (str3 != null) {
            C40428h.f147600l = Integer.parseInt(C40428h.f147599k.substring(str3.lastIndexOf(C3734b.f7400h) + 1));
        }
        DialogC40622f dialogC40622f = this.f116918H;
        if (dialogC40622f != null && dialogC40622f.isShowing()) {
            this.f116918H.m165288i(TextUtils.isEmpty(f116906e1) ? getText(C30454R.string.wifi_disconnected).toString() : String.format(getText(C30454R.string.tip_connect).toString(), f116906e1));
        }
        m123573W4().postDelayed(new RunnableC30622j(str2), C23470c.f86893b);
    }

    @RequiresApi(api = 23)
    /* renamed from: k6 */
    public void m124264k6() {
        Intent intent;
        String str;
        if (this.f116946c0 || Build.VERSION.SDK_INT < 23) {
            return;
        }
        try {
            if (((PowerManager) getSystemService("power")).isIgnoringBatteryOptimizations(getPackageName())) {
                return;
            }
            if (C30690f.m124478f()) {
                intent = new Intent("android.intent.action.MAIN");
                intent.addFlags(268435456);
                intent.addCategory("android.intent.category.LAUNCHER");
                intent.setComponent(ComponentName.unflattenFromString("com.android.settings/.Settings$HighPowerApplicationsActivity"));
            } else {
                String str2 = Build.BRAND;
                if (str2 == null || !str2.toLowerCase().equals("xiaomi")) {
                    intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                    str = "package:" + getPackageName();
                } else {
                    intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                    str = "package:" + getPackageName();
                }
                intent.setData(Uri.parse(str));
            }
            startActivity(intent);
        } catch (Exception e11) {
            Log.e("ex", e11.getMessage());
        }
    }

    /* renamed from: m6 */
    public void m124265m6() throws Throwable {
        C30685a.m124434d("click touping...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f116938X0 = jCurrentTimeMillis;
        long j11 = jCurrentTimeMillis - this.f116936W0;
        if (j11 < 1200) {
            C30685a.m124438h("-----你点击过快-----,space_time=" + j11, new Object[0]);
            return;
        }
        this.f116936W0 = jCurrentTimeMillis;
        if (ApplicationC0064a.m247b().f216a == null || ApplicationC0064a.m247b().f216a.m123782c() != 0) {
            startActivityForResult(this.f116925O.createScreenCaptureIntent(), 17);
        } else if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 301);
        } else {
            Log.i(f116903b1, "readyToPlay() to call readyToSendMirrorPlay()");
            m124266n6();
        }
    }

    /* renamed from: n6 */
    public final void m124266n6() throws Throwable {
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
        if (deviceInfoM164321f == null) {
            m124257R5(false);
            return;
        }
        if (C40428h.m164329n(deviceInfoM164321f)) {
            m124268p6();
        } else if (deviceInfoM164321f.isUsePinCode == 1) {
            Log.e("pincode", "deviceInfo.isUsePinCode == 1,todo sendEmptyMessage(),What.DIALOG_INPUT_PINCODE=4105");
            C30496d.m123640d().m123646g(4105);
            m124257R5(false);
        }
    }

    /* renamed from: o6 */
    public final void m124267o6() {
        if (this.f116915E == null || this.f116912C == null) {
            return;
        }
        if (TextUtils.isEmpty(C40428h.f147602n)) {
            this.f116912C.clear();
            this.f116914D.clear();
            this.f116912C.add(this.f116917G);
            this.f116912C.add(new C40136g(getText(C30454R.string.function_media).toString(), C30454R.drawable.bg_function_audio_video));
            this.f116912C.add(new C40136g(getText(C30454R.string.function_image).toString(), C30454R.drawable.bg_function_photo));
            this.f116915E.notifyDataSetChanged();
            this.f116916F.notifyDataSetChanged();
            C40427g.f147544h.lock();
            if (ApplicationC0064a.m247b().f217b != null) {
                ApplicationC0064a.m247b().f217b.m124182l(0);
            }
            C40427g.f147543g = 0;
            C40427g.f147544h.unlock();
            return;
        }
        DeviceInfo deviceInfoM164321f = C40428h.m164321f(C40428h.f147602n);
        C40428h.f147610v = C40428h.m164316a();
        if (deviceInfoM164321f == null || this.f116915E == null || this.f116912C == null) {
            return;
        }
        C40428h.m164319d(deviceInfoM164321f.protocolConfig, 1);
        byte bM164319d = C40428h.m164319d(deviceInfoM164321f.protocolConfig, 2);
        byte bM164319d2 = C40428h.m164319d(deviceInfoM164321f.protocolConfig, 3);
        this.f116912C.clear();
        this.f116914D.clear();
        this.f116912C.add(this.f116917G);
        this.f116912C.add(new C40136g(getText(C30454R.string.function_media).toString(), C30454R.drawable.bg_function_audio_video));
        this.f116912C.add(new C40136g(getText(C30454R.string.function_image).toString(), C30454R.drawable.bg_function_photo));
        if (C40428h.f147610v >= 4) {
            byte b11 = deviceInfoM164321f.receiverConfig;
            byte bM124234A5 = m124234A5(b11, 1);
            byte bM124234A52 = m124234A5(b11, 2);
            byte bM124234A53 = m124234A5(b11, 3);
            byte bM124234A54 = m124234A5(b11, 4);
            byte bM124234A55 = m124234A5(b11, 5);
            byte bM124234A56 = m124234A5(b11, 6);
            byte bM124234A57 = m124234A5(b11, 7);
            if (bM124234A56 != C40427g.f147550n) {
                C40427g.f147550n = bM124234A56;
            }
            if (bM124234A55 == 0) {
                C40427g.f147544h.lock();
                if (ApplicationC0064a.m247b().f217b != null) {
                    ApplicationC0064a.m247b().f217b.m124182l(0);
                }
                C40427g.f147543g = 0;
                C40427g.f147544h.unlock();
            }
            this.f116914D.add(new C40136g(getText(C30454R.string.function_server_screen).toString(), C30454R.drawable.bg_function_serverscreen));
            if (bM124234A5 == 1) {
                this.f116912C.add(new C40136g(getText(C30454R.string.function_document).toString(), C30454R.drawable.bg_function_document));
            }
            if (bM124234A52 == 1) {
                this.f116914D.add(new C40136g(getText(C30454R.string.function_carema).toString(), C30454R.drawable.bg_function_microphone));
            }
            if (bM124234A53 == 1) {
                this.f116914D.add(new C40136g(getText(C30454R.string.function_server_snapshoot).toString(), C30454R.drawable.bg_function_camera));
            }
            if (1 != bM164319d2 && (bM124234A54 == 1 || (1 == C40427g.m164315l() && 1 == bM124234A55))) {
                this.f116914D.add(new C40136g(getText(C30454R.string.function_remote).toString(), C30454R.drawable.bg_function_controller));
            }
            if (1 != bM164319d && bM124234A57 == 1 && 1 == C40427g.m164315l() && 1 == bM124234A55) {
                this.f116914D.add(new C40136g(getText(C30454R.string.speech_tool).toString(), C30454R.drawable.bg_function_speech_tool));
            }
        } else {
            Log.e(f116903b1, "refreshFuncModes(), GlobalData.g_compatibleId < 4, do nothing !! GlobalData.g_compatibleId = " + ((int) C40428h.f147610v));
        }
        this.f116915E.notifyDataSetChanged();
        this.f116916F.notifyDataSetChanged();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws IOException {
        if (this.f116947o) {
            if (ApplicationC0064a.m247b().f216a != null) {
                if (!AppStatusManager.m123663g()) {
                    ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
                }
                ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
            }
            finish();
            return;
        }
        m123592y5(getString(C30454R.string.exit_tip));
        this.f116947o = true;
        Handler handler = this.f116937X;
        if (handler != null) {
            handler.postDelayed(new RunnableC30620h(), 3000L);
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        PowerManager.WakeLock wakeLock = this.f116933V;
        if (wakeLock != null) {
            wakeLock.release();
        }
        ApplicationC0064a.m247b().f218c = null;
        super.onDestroy();
        if (((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            return;
        }
        this.f116946c0 = false;
        C30685a.m124438h("onDestroy", new Object[0]);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws IOException {
        C30685a.m124434d("-- onNewIntent --");
        super.onNewIntent(intent);
        if (((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            return;
        }
        this.f116945b0.m166207j(intent);
    }

    /* renamed from: q6 */
    public final void m124269q6() throws Throwable {
        Log.e(f116903b1, "startConnectSsid() called by who=" + C30685a.m124451u(2) + ", isConnectByNFC=" + this.f116934V0);
        DialogC40622f dialogC40622f = this.f116918H;
        if (dialogC40622f != null && dialogC40622f.isShowing()) {
            this.f116918H.m165293p();
        }
        this.f116038j = 0L;
        m124251e6();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x018d  */
    /* renamed from: e6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m124251e6() throws Throwable {
        String str;
        WifiConfiguration wifiConfigurationM124502b;
        String strM124237F5 = m124237F5(this);
        String str2 = f116903b1;
        Log.i(str2, "connectSsid() enter, wifi_ssid=" + f116906e1 + ", scanqr_ssid=" + this.f116942Z0 + ", currentSsid=" + strM124237F5 + ", who=" + C30685a.m124451u(2));
        if (!strM124237F5.equals("NULL")) {
            if (strM124237F5.equals("\"" + this.f116942Z0 + "\"") || strM124237F5.equals(this.f116942Z0)) {
                DialogC40622f dialogC40622f = this.f116918H;
                if (dialogC40622f != null) {
                    dialogC40622f.m165292o();
                }
                m123592y5(this.f116942Z0 + " " + getString(C30454R.string.already_connect));
                Log.e(str2, "connectSsid() already connect!");
                boolean zBooleanValue = ((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue();
                if (this.f116934V0 && !zBooleanValue) {
                    String strM124258U5 = m124258U5();
                    if (strM124258U5.equals(C40428h.f147602n)) {
                        Log.i(str2, "connectSsid() def_ip=CURRENT_SELECTED_IP=" + strM124258U5 + ", will be to call readyToPlay() after 1s when f_permission==0");
                        m123586s5(new RunnableC30617e(), 1000L);
                    } else {
                        Log.i(str2, "connectSsid() def_ip!=CURRENT_SELECTED_IP=" + strM124258U5 + ", will be to call openTcpSocketAndTryConnect()");
                        if (ApplicationC0064a.m247b().f216a != null) {
                            if (!AppStatusManager.m123663g()) {
                                ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
                            }
                            ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
                        }
                        C40427g.f147544h.lock();
                        if (ApplicationC0064a.m247b().f217b != null) {
                            ApplicationC0064a.m247b().f217b.m124182l(0);
                        }
                        C40427g.f147543g = 0;
                        C40427g.f147544h.unlock();
                        m124239H5(2);
                        ApplicationC0064a.m247b().f216a.m123752I(C40428h.f147602n, strM124258U5);
                        m124267o6();
                        byte b11 = this.f116919I.get(0).compatibleId;
                        if (b11 >= 6) {
                            ApplicationC0064a.m247b().f216a.m123786e(strM124258U5, "");
                        } else if (b11 >= 5) {
                            ApplicationC0064a.m247b().f216a.m123826z0(strM124258U5, 1);
                        } else {
                            C40428h.m164326k(strM124258U5);
                            ApplicationC0064a.m247b().f216a.m123761N0(strM124258U5);
                        }
                    }
                }
                str = "connectSsid() exit.";
            } else {
                m123573W4().postDelayed(new RunnableC30618f(), 400L);
                boolean zM124506f = f116904c1.m124506f(this.f116942Z0, this.f116944a1);
                if (!zM124506f && (wifiConfigurationM124502b = f116904c1.m124502b(this.f116942Z0)) != null) {
                    zM124506f = f116904c1.m124505e(wifiConfigurationM124502b);
                    if (C30687c.m124461b()) {
                        f116904c1.m124507g();
                    }
                    Log.i(str2, "reconnect_0, ssid=" + this.f116942Z0 + ", config.networkId=" + wifiConfigurationM124502b.networkId + ", isConnectSuccess=" + zM124506f);
                }
                this.f116937X.sendEmptyMessageDelayed(InterfaceC40426f.f147444F0, 20000L);
                str = "connectSsid() exit, isConnectSuccess=" + zM124506f;
            }
        }
        Log.i(str2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O5 */
    public final void m124255O5(String str) throws Throwable {
        String string;
        StringBuilder sb2;
        String str2;
        String str3;
        StringBuilder sb3;
        int i11;
        StringBuilder sb4;
        int i12;
        int i13;
        m123587t5();
        this.f116942Z0 = null;
        this.f116944a1 = null;
        Map<String, String> mapM124476d = C30690f.m124476d(str);
        String str4 = f116903b1;
        Log.i(str4, "dealWithQRResult() result=" + str + ", params=" + mapM124476d);
        HashMap map = (HashMap) mapM124476d;
        String str5 = ", resultCode=";
        int i14 = 1;
        int i15 = 1;
        if (map.containsKey("qc")) {
            if (Integer.valueOf((String) map.get("qc")).intValue() == 1) {
                if (map.containsKey(C16774n.f59671j) && map.containsKey("p")) {
                    String str6 = (String) map.get(C16774n.f59671j);
                    this.f116942Z0 = str6;
                    try {
                        this.f116942Z0 = URLDecoder.decode(str6, "utf-8");
                    } catch (UnsupportedEncodingException e11) {
                        e11.printStackTrace();
                    }
                    this.f116944a1 = (String) map.get("p");
                    if (TextUtils.isEmpty(this.f116942Z0)) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    str4 = f116903b1;
                    str3 = "dealWithQRResult() n&p ssid=";
                    sb4 = new StringBuilder();
                    i11 = i13;
                } else if (map.containsKey("s") && map.containsKey("p")) {
                    this.f116942Z0 = (String) map.get("s");
                    this.f116944a1 = (String) map.get("p");
                    if (TextUtils.isEmpty(this.f116942Z0)) {
                        i12 = 2;
                    } else {
                        i12 = 0;
                    }
                    str3 = "dealWithQRResult() s&p ssid=";
                    sb4 = new StringBuilder();
                    i11 = i12;
                } else {
                    str5 = "dealWithQRResult() qc=1, unknown resultCode=";
                    i15 = 2;
                    sb3 = new StringBuilder();
                }
                sb4.append(str3);
                sb4.append(this.f116942Z0);
                sb4.append(", pwd=");
                sb4.append(this.f116944a1);
                sb3 = sb4;
                i15 = i11;
            } else if (Integer.valueOf((String) map.get("qc")).intValue() == 2) {
                i15 = 3;
                str5 = "dealWithQRResult() qc=2, unknown resultCode=";
                sb3 = new StringBuilder();
            } else {
                str5 = "dealWithQRResult() qc=else, unknown resultCode=";
                sb3 = new StringBuilder();
            }
        } else if (map.containsKey("ssid") && map.containsKey("pwd")) {
            this.f116942Z0 = (String) map.get("ssid");
            this.f116944a1 = (String) map.get("pwd");
            boolean zIsEmpty = TextUtils.isEmpty(this.f116942Z0);
            str3 = "dealWithQRResult() old ssid=";
            sb4 = new StringBuilder();
            i11 = zIsEmpty;
            sb4.append(str3);
            sb4.append(this.f116942Z0);
            sb4.append(", pwd=");
            sb4.append(this.f116944a1);
            sb3 = sb4;
            i15 = i11;
        } else {
            Log.i(str4, "dealWithQRResult() before call parseStandardWiFiQR() result=" + str);
            if (TextUtils.isEmpty(str)) {
                sb2 = new StringBuilder();
                str2 = "parseStandardWiFiQR() failed_1, url=";
            } else if (!"WIFI:".equals(str.substring(0, 5))) {
                sb2 = new StringBuilder();
                str2 = "parseStandardWiFiQR() failed_2, url=";
            } else {
                int iIndexOf = str.indexOf("S:") + 2;
                int iIndexOf2 = str.indexOf(";", iIndexOf);
                int iIndexOf3 = str.indexOf("P:") + 2;
                int iIndexOf4 = str.indexOf(";", iIndexOf3);
                this.f116942Z0 = str.substring(iIndexOf, iIndexOf2);
                this.f116944a1 = str.substring(iIndexOf3, iIndexOf4);
                if (iIndexOf > 2 && iIndexOf <= iIndexOf2 && iIndexOf3 > 2 && iIndexOf3 <= iIndexOf4) {
                    this.f116942Z0 = str.substring(iIndexOf, iIndexOf2);
                    this.f116944a1 = str.substring(iIndexOf3, iIndexOf4);
                    Log.e(str4, "parseStandardWiFiQR() ok, url=" + str + ", ssid=" + this.f116942Z0 + ", pwd=" + this.f116944a1);
                    i14 = 0;
                    str5 = "dealWithQRResult() after call parseStandardWiFiQR() resultCode=";
                    sb3 = new StringBuilder();
                    i15 = i14;
                } else {
                    string = "parseStandardWiFiQR() failed_3, url=" + str + ",index_S=" + iIndexOf + ",end_S=" + iIndexOf2 + ",index_P=" + iIndexOf3 + ",end_P=" + iIndexOf4;
                    Log.e(str4, string);
                    str5 = "dealWithQRResult() after call parseStandardWiFiQR() resultCode=";
                    sb3 = new StringBuilder();
                    i15 = i14;
                }
            }
            sb2.append(str2);
            sb2.append(str);
            string = sb2.toString();
            Log.e(str4, string);
            str5 = "dealWithQRResult() after call parseStandardWiFiQR() resultCode=";
            sb3 = new StringBuilder();
            i15 = i14;
        }
        sb3.append(str5);
        sb3.append(i15);
        Log.i(str4, sb3.toString());
        if (i15 != 0) {
            m123571T4();
            if (this.f116921K == null) {
                DialogC40621e dialogC40621e = new DialogC40621e(this);
                this.f116921K = dialogC40621e;
                dialogC40621e.setOnCancelListener(new DialogInterfaceOnCancelListenerC30653g(this));
                this.f116921K.setOnDismissListener(new DialogInterfaceOnDismissListenerC30654h(this));
            }
            this.f116921K.m165276a(i15, str);
            if (!this.f116921K.isShowing()) {
                this.f116921K.show();
            }
            DialogC40622f dialogC40622f = this.f116918H;
            if (dialogC40622f != null && dialogC40622f.isShowing()) {
                this.f116918H.dismiss();
            }
            this.f116942Z0 = null;
            this.f116944a1 = null;
            return;
        }
        m123571T4();
        m124238G5();
    }

    /* renamed from: U5 */
    public String m124258U5() {
        String str = (String) C30686b.m124455d("spkey_last_selected_ip", "");
        for (int i11 = 0; i11 < this.f116919I.size(); i11++) {
            if (str.equals(this.f116919I.get(i11).f116086ip)) {
                return str;
            }
        }
        if (this.f116919I.size() > 0) {
            return this.f116919I.get(0).f116086ip;
        }
        return str;
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) throws Throwable {
        NumberProgressBar numberProgressBar;
        long j11;
        super.mo123575a5(message, i11);
        int i12 = message.what;
        if (i12 != 4098) {
            if (i12 != 4107) {
                if (i12 != 4236) {
                    if (i12 != 4253) {
                        if (i12 != 4255) {
                            if (i12 != 4298) {
                                switch (i12) {
                                    case InterfaceC40426f.f147533y /* 4197 */:
                                        this.f116940Y0 = (InterfaceC2862a) message.obj;
                                        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                            C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
                                            ActivityCompat.requestPermissions(this, f116907f1, 1000);
                                            return;
                                        }
                                        C30685a.m124438h("We have permission so try again", new Object[0]);
                                        InterfaceC2862a interfaceC2862a = this.f116940Y0;
                                        if (interfaceC2862a != null) {
                                            interfaceC2862a.mo3181a();
                                            return;
                                        }
                                        return;
                                    case InterfaceC40426f.f147535z /* 4198 */:
                                        C40428h.f147612x = false;
                                        return;
                                    case InterfaceC40426f.f147433A /* 4199 */:
                                        if (C40428h.f147612x) {
                                            C40428h.f147612x = false;
                                            m123592y5(getString(C30454R.string.updtae_no));
                                            return;
                                        }
                                        return;
                                    case InterfaceC40426f.f147435B /* 4200 */:
                                        m123592y5(getResources().getString(C30454R.string.app_update_success));
                                        DialogManager.m123623k();
                                        numberProgressBar = DialogManager.f116066d;
                                        if (numberProgressBar == null) {
                                            return;
                                        }
                                        break;
                                    case InterfaceC40426f.f147437C /* 4201 */:
                                        m123592y5(getResources().getString(C30454R.string.app_update_failed));
                                        DialogManager.m123623k();
                                        numberProgressBar = DialogManager.f116066d;
                                        if (numberProgressBar == null) {
                                            return;
                                        }
                                        break;
                                    case InterfaceC40426f.f147439D /* 4202 */:
                                        int i13 = message.arg1;
                                        NumberProgressBar numberProgressBar2 = DialogManager.f116066d;
                                        if (numberProgressBar2 != null) {
                                            numberProgressBar2.setProgress(i13);
                                            return;
                                        }
                                        return;
                                    case InterfaceC40426f.f147441E /* 4203 */:
                                        if (C40428h.f147612x) {
                                            C40428h.f147612x = false;
                                            m123592y5(getString(C30454R.string.network_cant_use));
                                            return;
                                        }
                                        return;
                                    case InterfaceC40426f.f147443F /* 4204 */:
                                        if (this.f116035g) {
                                            DeviceInfo deviceInfo = (DeviceInfo) message.obj;
                                            String str = deviceInfo.f116086ip;
                                            byte b11 = deviceInfo.compatibleId;
                                            if (!str.equals(C40428h.f147602n)) {
                                                C40428h.f147567N = false;
                                                if (ApplicationC0064a.m247b().f216a != null) {
                                                    if (!AppStatusManager.m123663g()) {
                                                        ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
                                                        m124270r6();
                                                    }
                                                    ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
                                                }
                                                C40427g.f147544h.lock();
                                                if (ApplicationC0064a.m247b().f217b != null) {
                                                    ApplicationC0064a.m247b().f217b.m124182l(0);
                                                }
                                                C40427g.f147543g = 0;
                                                C40427g.f147544h.unlock();
                                                m124239H5(2);
                                                Log.i(f116903b1, "case What.DIALOG_SWITCH_DEVICE: releaseOldConnect() ip=" + C40428h.f147602n);
                                                ApplicationC0064a.m247b().f216a.m123752I(C40428h.f147602n, str);
                                                m124267o6();
                                                if (b11 >= 6) {
                                                    ApplicationC0064a.m247b().f216a.m123786e(str, "");
                                                    return;
                                                } else if (b11 >= 5) {
                                                    ApplicationC0064a.m247b().f216a.m123826z0(str, 1);
                                                    return;
                                                } else {
                                                    C40428h.m164326k(str);
                                                    ApplicationC0064a.m247b().f216a.m123761N0(str);
                                                    return;
                                                }
                                            }
                                            return;
                                        }
                                        return;
                                    case InterfaceC40426f.f147445G /* 4205 */:
                                        C30685a.m124434d("MainActivity -- startScreencap--");
                                        long jCurrentTimeMillis = System.currentTimeMillis() - this.f116928Q;
                                        if (jCurrentTimeMillis <= this.f116926P && C40428h.m164330o() != 0) {
                                            j11 = this.f116926P - jCurrentTimeMillis;
                                        } else {
                                            j11 = 0;
                                        }
                                        m123586s5(new RunnableC30650e(this), j11);
                                        synchronized (C40421a.m164298a()) {
                                            String str2 = f116903b1;
                                            C30685a.m124438h(str2, str2 + " handleMessages() case What.START_MIRROR");
                                            C40421a.m164298a().m164299b(1);
                                            C40421a.m164298a().notify();
                                        }
                                        return;
                                    case InterfaceC40426f.f147447H /* 4206 */:
                                        m124270r6();
                                        synchronized (C40423c.m164300a()) {
                                            String str3 = f116903b1;
                                            C30685a.m124438h(str3, str3 + " handleMessages() case What.STOP_MIRROR");
                                            C40423c.m164300a().m164301b(1);
                                            C40423c.m164300a().notify();
                                        }
                                        return;
                                    case InterfaceC40426f.f147449I /* 4207 */:
                                        if (ApplicationC0064a.m247b().f216a != null) {
                                            Log.e("broadcast_debug", "case What.GET_DEVICE_LIST before call udpService.getDeviceList()");
                                            ApplicationC0064a.m247b().f216a.m123813t();
                                            m124253I5(TipStatus.SEARCHING);
                                            this.f116922L = true;
                                            return;
                                        }
                                        return;
                                    case 4208:
                                        if (1 == this.f116941Z) {
                                            this.f116941Z = 0;
                                            m123591x5(C30454R.string.refresh_device_config);
                                        }
                                        C40428h.f147579Z = false;
                                        this.f116922L = false;
                                        m124248b6(C40428h.m164331p());
                                        return;
                                    case 4209:
                                        if (this.f116922L) {
                                            this.f116922L = false;
                                            m124248b6(C40428h.m164331p());
                                            Log.e(f116903b1, "---- Get device list timeout ----");
                                            if (1 == this.f116941Z) {
                                                this.f116941Z = 0;
                                                m123591x5(C30454R.string.refresh_device_config);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    case 4210:
                                        Log.e(f116903b1, "handleMessage PIN_CODE_INPUT_OK , isInFront = " + this.f116034f);
                                        if (this.f116034f) {
                                            m124268p6();
                                            return;
                                        }
                                        return;
                                    case InterfaceC40426f.f147457M /* 4211 */:
                                        Log.e(f116903b1, "handleMessage PIN_CODE_INPUT_ERROR , isInFront = " + this.f116034f);
                                        if (this.f116034f) {
                                            m123591x5(C30454R.string.pincode_input_error);
                                            return;
                                        }
                                        return;
                                    case 4212:
                                        if (!AppStatusManager.m123665i() && !AppStatusManager.m123664h()) {
                                            m124239H5(2);
                                            return;
                                        }
                                        m123572U4();
                                        m123591x5(C30454R.string.touping_success);
                                        m124239H5(1);
                                        return;
                                    default:
                                        switch (i12) {
                                            case InterfaceC40426f.f147536z0 /* 4238 */:
                                                m124267o6();
                                                C3093d c3093d = this.f116915E;
                                                if (c3093d != null) {
                                                    c3093d.m5015c(8);
                                                    return;
                                                }
                                                return;
                                            case InterfaceC40426f.f147434A0 /* 4239 */:
                                                String str4 = message.obj + "";
                                                String str5 = f116903b1;
                                                C30685a.m124438h(str5, "deal case What.MOBILE_DEV_CONNECT_SUCCESS GlobalData.CURRENT_SELECTED_IP = " + C40428h.f147602n + ", temp_ip = " + str4);
                                                if (C40427g.m164314k(str4)) {
                                                    C40428h.m164326k(str4);
                                                    m124267o6();
                                                    this.f116919I.clear();
                                                    this.f116919I.addAll(C40428h.m164324i());
                                                }
                                                this.f116957y.setText(String.format(getText(C30454R.string.tip_connect_device).toString(), C40428h.m164323h(C40428h.f147602n)));
                                                if (message.arg1 == 1) {
                                                    m123571T4();
                                                    m123591x5(C30454R.string.mobile_dev_connect_success);
                                                }
                                                DialogC40622f dialogC40622f = this.f116918H;
                                                if (dialogC40622f != null && dialogC40622f.isShowing()) {
                                                    this.f116918H.m165289j(this.f116919I, C40428h.f147602n, 1);
                                                }
                                                C40427g.m164308e(0);
                                                boolean zBooleanValue = ((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue();
                                                C30685a.m124438h(str5, "deal case What.MOBILE_DEV_CONNECT_SUCCESS isConnectByNFC = " + this.f116934V0 + ", is_first_launch = " + zBooleanValue);
                                                if (this.f116934V0 && !zBooleanValue) {
                                                    m123586s5(new RunnableC30623k(), 1000L);
                                                    return;
                                                }
                                                return;
                                            case 4240:
                                                m123571T4();
                                                int i14 = message.arg1;
                                                if (i14 == 1) {
                                                    m123591x5(C30454R.string.mobile_dev_connect_failed);
                                                } else if (i14 == 2) {
                                                    m123592y5(getString(C30454R.string.pincode_input_error) + ", " + getString(C30454R.string.mobile_dev_connect_failed));
                                                }
                                                C40428h.m164326k(null);
                                                this.f116934V0 = false;
                                                String str6 = message.obj + "";
                                                String str7 = f116903b1;
                                                C30685a.m124438h(str7, "deal case What.MOBILE_DEV_CONNECT_FAILED temp_ip = " + str6);
                                                if (!C40427g.m164314k(str6)) {
                                                    C30685a.m124438h(str7, "deal case What.MOBILE_DEV_CONNECT_FAILED break, isIPv4Address=false");
                                                    return;
                                                }
                                                if (C40427g.f147537a == 1) {
                                                    this.f116919I.clear();
                                                    C40428h.m164325j();
                                                    m124248b6(0);
                                                    C40427g.m164308e(0);
                                                    m124239H5(2);
                                                    return;
                                                }
                                                return;
                                            case InterfaceC40426f.f147438C0 /* 4241 */:
                                                C30685a.m124438h(f116903b1, "deal case What.MOBILE_DEV_CONNECT_CLEAR");
                                                this.f116919I.clear();
                                                C40428h.m164325j();
                                                C40428h.m164326k(null);
                                                m124248b6(0);
                                                m124239H5(2);
                                                m124267o6();
                                                if (ApplicationC0064a.m247b().f217b != null) {
                                                    ApplicationC0064a.m247b().f217b.m124182l(0);
                                                }
                                                DialogC40622f dialogC40622f2 = this.f116918H;
                                                if (dialogC40622f2 != null && dialogC40622f2.isShowing()) {
                                                    this.f116918H.dismiss();
                                                }
                                                m123571T4();
                                                return;
                                            case 4242:
                                                C30685a.m124438h(f116903b1, "deal case What.MOBILE_DEV_CONNECT_LOADING, tag=1");
                                                m123589v5(C30454R.string.mobile_dev_connect_loading, 1);
                                                return;
                                            default:
                                                switch (i12) {
                                                    case InterfaceC40426f.f147448H0 /* 4244 */:
                                                        C30685a.m124438h(f116903b1, "deal case What.MOBILE_DEV_CONNECT_FAILED2");
                                                        return;
                                                    case InterfaceC40426f.f147450I0 /* 4245 */:
                                                    case InterfaceC40426f.f147452J0 /* 4246 */:
                                                        Log.e(f116903b1, "case What.MSG_GET_DEVICE_LIST_DELAYED or _NEED_TIPS");
                                                        if (!this.f116946c0) {
                                                            int iM164311h = C40427g.m164311h();
                                                            if (iM164311h == 0) {
                                                                ApplicationC0064a.m247b().f216a.m123813t();
                                                                m124253I5(TipStatus.SEARCHING);
                                                                this.f116922L = true;
                                                                return;
                                                            } else {
                                                                if (1 == iM164311h) {
                                                                    m124253I5(TipStatus.DEVICES);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                        }
                                }
                                numberProgressBar.setProgress(0);
                                return;
                            }
                            C40428h.f147603o.m163124a();
                            C3093d c3093d2 = this.f116915E;
                            if (c3093d2 != null) {
                                c3093d2.m5015c(8);
                            }
                            m124257R5(false);
                            synchronized (C40423c.m164300a()) {
                                String str8 = f116903b1;
                                C30685a.m124438h(str8, str8 + " handleMessages() case What.STOP_MOVIE");
                                C40423c.m164300a().m164301b(1);
                                C40423c.m164300a().notify();
                            }
                            return;
                        }
                        C30685a.m124438h(f116903b1, "deal case What.MSG_DEV_DISCONNECTED , finish other activities !");
                        C40427g.m164305b(this);
                        m124239H5(2);
                        return;
                    }
                    C30685a.m124438h(f116903b1, "case What.MOBILE_DEV_WIFI_CONNECT_TIMEOUT:");
                    DialogC40622f dialogC40622f3 = this.f116918H;
                    if (dialogC40622f3 != null) {
                        dialogC40622f3.m165292o();
                    }
                    m124244V5();
                    return;
                }
                Log.e(f116903b1, "GET_DEVICE_LIST_TIMEOUT_BY_THREAD call showTipContent()");
                m124248b6(C40428h.m164331p());
                return;
            }
            C3093d c3093d3 = this.f116915E;
            if (c3093d3 != null) {
                c3093d3.m5015c(0);
                this.f116915E.m5017e(C40428h.f147603o.f146332e);
                C40428h.f147603o.f146331d = ((Integer) message.obj).intValue();
                this.f116915E.m5018f(C40428h.f147603o.f146331d);
                C40141l c40141l = C40428h.f147603o;
                if (c40141l.f146331d == c40141l.f146332e) {
                    this.f116915E.m5015c(8);
                    return;
                }
                return;
            }
            return;
        }
        m123591x5(C30454R.string.request_timeout);
        m124270r6();
        synchronized (C40425e.m164302a()) {
            String str9 = f116903b1;
            C30685a.m124438h(str9, str9 + " handleMessages() case What.REQUEST_TIMEOUT");
            C40425e.m164302a().m164303b(1);
            C40425e.m164302a().notify();
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() throws IOException {
        C30685a.m124432b();
        this.f116937X = m123573W4();
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: c5 */
    public void mo123577c5(int i11) {
        super.mo123577c5(i11);
        Log.e(f116903b1, "loadingDialogOnDismiss() loadingDialog.tag=" + i11);
        if (1 == i11) {
            C40427g.f147537a = 1;
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: e5 */
    public void mo123578e5(boolean z11) throws Throwable {
        super.mo123578e5(z11);
        if (!this.f116946c0 && !((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            DialogC40622f dialogC40622f = this.f116918H;
            if (dialogC40622f != null && dialogC40622f.isShowing() && !this.f116934V0) {
                this.f116918H.m165290k(z11);
            }
            if (z11) {
                if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                    C30685a.m124438h("We don't have permission so prompt the user", new Object[0]);
                    ActivityCompat.requestPermissions(this, f116908g1, 1001);
                } else {
                    C30685a.m124438h("We have permission so try again", new Object[0]);
                    int iM164320e = C40428h.m164320e();
                    this.f116935W = iM164320e;
                    if (iM164320e == 0) {
                        m124263j6();
                    } else {
                        m124259W5(1003);
                    }
                }
                Log.e(f116903b1, "networkChanged() before call sendHandlerEmptyMessage(What.GET_DEVICE_LIST) isWifiConnected=" + z11);
                Log.e("broadcast_debug", "before call MSG_GET_DEVICE_LIST_DELAYED_NEED_TIPS by networkChanged() isWifiConnected=" + z11);
                this.f116937X.removeMessages(InterfaceC40426f.f147450I0);
                this.f116937X.sendEmptyMessageDelayed(InterfaceC40426f.f147452J0, 0L);
                return;
            }
            Log.e(f116903b1, "dosthWhenWifiDisconnected() set wifi_ssid=null, who=" + C30685a.m124451u(2));
            f116906e1 = null;
            C40428h.f147601m = null;
            this.f116919I.clear();
            C40428h.m164325j();
            C40428h.m164326k(null);
            m124253I5(TipStatus.UNCONNECTED);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010d A[PHI: r4 r5
  0x010d: PHI (r4v13 android.os.Handler) = (r4v4 android.os.Handler), (r4v19 android.os.Handler) binds: [B:47:0x010b, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r5v8 java.lang.Runnable) = (r5v4 java.lang.Runnable), (r5v13 java.lang.Runnable) binds: [B:47:0x010b, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0110 A[PHI: r4 r5
  0x0110: PHI (r4v15 android.os.Handler) = (r4v4 android.os.Handler), (r4v19 android.os.Handler) binds: [B:47:0x010b, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r5v10 java.lang.Runnable) = (r5v4 java.lang.Runnable), (r5v13 java.lang.Runnable) binds: [B:47:0x010b, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i11, int i12, Intent intent) throws Throwable {
        Handler handler;
        Runnable runnableC30616d;
        long j11;
        super.onActivityResult(i11, i12, intent);
        if (i11 == 0 && i12 == -1 && intent != null) {
            try {
                m124255O5(URLDecoder.decode(intent.getStringExtra("result"), "utf-8"));
                return;
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (i11 == 17 && i12 == -1) {
            ApplicationC0064a.m247b().f216a.m123825z(intent);
            if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 301);
                return;
            } else {
                Log.i(f116903b1, "onActivityResult() PROJECTION permission is ok, to call readyToSendMirrorPlay()");
                m124266n6();
                return;
            }
        }
        if (1001 == i11) {
            this.f116935W = C40428h.m164320e();
            C30685a.m124438h("before f_permission=" + this.f116935W, new Object[0]);
            handler = this.f116937X;
            if (handler != null) {
                runnableC30616d = new RunnableC30615c();
                if (this.f116935W != 0) {
                    j11 = 500;
                } else {
                    j11 = 0;
                }
            } else {
                return;
            }
        } else {
            if (1002 == i11 && i12 == -1) {
                if (f116904c1 == null) {
                    f116904c1 = new C30701q(this);
                }
                int iM124501a = f116904c1.m124501a();
                if (iM124501a != 3) {
                    Log.e(f116903b1, "onActivityResult 1002 to openWifi() by wifiAdmin.checkState()=" + iM124501a);
                    f116904c1.m124503c();
                    this.f116038j = SystemClock.uptimeMillis();
                    return;
                }
                Log.e(f116903b1, "startConnectSsid() to connectSsid() by wifiAdmin.checkState()=" + iM124501a);
                m124269q6();
                return;
            }
            if (1003 == i11) {
                this.f116935W = C40428h.m164320e();
                C30685a.m124438h("before f_permission=" + this.f116935W, new Object[0]);
                handler = this.f116937X;
                if (handler != null) {
                    runnableC30616d = new RunnableC30616d();
                    if (this.f116935W != 0) {
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        handler.postDelayed(runnableC30616d, j11);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C30454R.id.back_textView) {
            if (ApplicationC0064a.m247b().f216a != null) {
                if (!AppStatusManager.m123663g()) {
                    ApplicationC0064a.m247b().f216a.m123792h1(AppStatusManager.m123658b());
                }
                ApplicationC0064a.m247b().f216a.m123772T0(C40428h.f147602n);
            }
            finish();
        } else if (id2 != C30454R.id.setting_imageView) {
            int i11 = 0;
            if (id2 == C30454R.id.tv_tip_click) {
                if (C40427g.m164311h() == 0) {
                    m124262i6();
                } else {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 4112;
                    messageObtain.arg1 = 0;
                    C30496d.m123640d().m123653n(messageObtain);
                }
            } else if (id2 == C30454R.id.rl_device_tip) {
                if (this.f116035g) {
                    if (System.currentTimeMillis() - this.f116931T > C23470c.f86893b) {
                        this.f116931T = System.currentTimeMillis();
                        Log.e(f116903b1, "onClick(rl_device_tip) before call sendHandlerEmptyMessage(What.GET_DEVICE_LIST)");
                        this.f116941Z = 1;
                        int iM164311h = C40427g.m164311h();
                        if (iM164311h == 0) {
                            m123580h5(InterfaceC40426f.f147449I);
                        } else if (1 == iM164311h) {
                            UdpService udpService = ApplicationC0064a.m247b().f216a;
                        }
                    }
                } else {
                    m123591x5(C30454R.string.please_choose_device);
                }
            } else if (id2 == C30454R.id.txt_scan_connect_wifi) {
                if (!AppStatusManager.m123665i() && !AppStatusManager.m123664h()) {
                    if (!AppStatusManager.m123677u() && !AppStatusManager.m123676t()) {
                        if (!AppStatusManager.m123670n() && !AppStatusManager.m123669m()) {
                            if (AppStatusManager.m123672p() || AppStatusManager.m123671o()) {
                                i11 = 4;
                            }
                        } else {
                            i11 = 3;
                        }
                    } else {
                        i11 = 2;
                    }
                } else {
                    i11 = 1;
                }
                if (i11 != 0) {
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 4100;
                    messageObtain2.arg1 = 8;
                    messageObtain2.arg2 = i11;
                    C30496d.m123640d().m123653n(messageObtain2);
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        C30685a.m124432b();
        super.onCreate(bundle);
        float dimension = getResources().getDimension(C30454R.dimen.xbase);
        float dimension2 = getResources().getDimension(C30454R.dimen.ybase);
        Log.e(f116903b1, "res-values:xbase=" + dimension + ",ybase=" + dimension2);
        PrintStream printStream = System.out;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("当前系统字节顺序:ByteOrder.nativeOrder()=");
        sb2.append(ByteOrder.nativeOrder());
        printStream.println(sb2.toString());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(20);
        System.out.println("当前默认的字节顺序buffer.order=" + byteBufferAllocate.order());
        byteBufferAllocate.putShort(0, (short) 260);
        byteBufferAllocate.get(0);
        System.out.println("第0位:" + ((int) byteBufferAllocate.get(0)));
        boolean z11 = true;
        byteBufferAllocate.get(1);
        System.out.println("第1位:" + ((int) byteBufferAllocate.get(1)));
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        System.out.println("当前order=" + byteBufferAllocate.order());
        byteBufferAllocate.putShort(0, (short) 260);
        byteBufferAllocate.get(0);
        System.out.println("第0位:" + ((int) byteBufferAllocate.get(0)));
        byteBufferAllocate.get(1);
        System.out.println("第1位:" + ((int) byteBufferAllocate.get(1)));
        ApplicationC0064a.m247b().f218c = this;
        setContentView(C30454R.layout.activity_main_new);
        this.f116943a0 = (WifiManager) getApplicationContext().getSystemService("wifi");
        this.f116925O = (MediaProjectionManager) getSystemService("media_projection");
        startService(new Intent(this, (Class<?>) UdpService.class));
        this.f116948p = (ImageView) findViewById(C30454R.id.back_imageView);
        this.f116949q = (TextView) findViewById(C30454R.id.back_textView);
        this.f116948p.setVisibility(8);
        this.f116949q.setVisibility(0);
        this.f116949q.setOnClickListener(this);
        this.f116950r = (TextView) findViewById(C30454R.id.title_textView);
        this.f116951s = (LinearLayout) findViewById(C30454R.id.ll_layout_connect_wifi);
        this.f116952t = (TextView) findViewById(C30454R.id.txt_intelligent_connect_wifi);
        TextView textView = (TextView) findViewById(C30454R.id.txt_scan_connect_wifi);
        this.f116953u = textView;
        textView.setOnClickListener(this);
        TextView textView2 = this.f116952t;
        if (Build.VERSION.SDK_INT < 29) {
            z11 = false;
        }
        textView2.setEnabled(z11);
        this.f116952t.setOnClickListener(this);
        this.f116950r.setText(C30454R.string.app_name);
        ImageView imageView = (ImageView) findViewById(C30454R.id.setting_imageView);
        this.f116954v = imageView;
        imageView.setVisibility(0);
        this.f116955w = (RelativeLayout) findViewById(C30454R.id.rl_device_tip);
        this.f116956x = (ImageView) findViewById(C30454R.id.iv_arrow);
        this.f116957y = (TextView) findViewById(C30454R.id.tv_device_tip);
        this.f116958z = (TextView) findViewById(C30454R.id.tv_tip_click);
        this.f116910A = (GridView) findViewById(C30454R.id.screen_projection_function_gridView);
        this.f116911B = (GridView) findViewById(C30454R.id.screen_media_function_gridView);
        this.f116954v.setOnClickListener(this);
        this.f116955w.setOnClickListener(this);
        this.f116957y.setOnClickListener(this);
        this.f116958z.setOnClickListener(this);
        C40136g c40136g = new C40136g(getText(C30454R.string.start_screen).toString(), C30454R.drawable.bg_function_start_screen_normal);
        this.f116917G = c40136g;
        this.f116912C.add(c40136g);
        this.f116912C.add(new C40136g(getText(C30454R.string.function_media).toString(), C30454R.drawable.bg_function_audio_video));
        this.f116912C.add(new C40136g(getText(C30454R.string.function_image).toString(), C30454R.drawable.bg_function_photo));
        C3093d c3093d = new C3093d(this, this.f116912C, C30454R.layout.item_function);
        this.f116915E = c3093d;
        c3093d.m5016d(this);
        C3093d c3093d2 = new C3093d(this, this.f116914D, C30454R.layout.item_function);
        this.f116916F = c3093d2;
        c3093d2.m5016d(this);
        this.f116910A.setAdapter((ListAdapter) this.f116915E);
        this.f116911B.setAdapter((ListAdapter) this.f116916F);
        m124239H5(2);
        this.f116945b0.m166203e(this, MainActivityNew.class);
        this.f116945b0.m166208k(this);
        this.f116945b0.m166207j(getIntent());
        if (this.f116932U == null || this.f116933V == null) {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            this.f116932U = powerManager;
            this.f116933V = powerManager.newWakeLock(6, "socketServer");
        }
        PowerManager.WakeLock wakeLock = this.f116933V;
        if (wakeLock != null && !wakeLock.isHeld()) {
            this.f116933V.acquire();
            Log.e("hb_test", "onCreate() CALL mWakeLock.acquire()");
        }
        Log.e("broadcast_debug", "before call MSG_GET_DEVICE_LIST_DELAYED by onCreate()");
        this.f116937X.removeMessages(InterfaceC40426f.f147450I0);
        this.f116937X.sendEmptyMessageDelayed(InterfaceC40426f.f147450I0, 1000L);
        m123586s5(new RunnableC30619g(), 250L);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) throws Throwable {
        String str;
        super.onRequestPermissionsResult(i11, strArr, iArr);
        C30685a.m124434d("mRequestCode=" + i11 + ", permissions=" + strArr + ", grantResults=" + iArr);
        boolean z11 = false;
        if (i11 != 301) {
            if (i11 != 1000) {
                if (i11 == 1001) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        C30685a.m124438h("获得位置权限，继续对应的操作", new Object[0]);
                        int iM164320e = C40428h.m164320e();
                        this.f116935W = iM164320e;
                        if (iM164320e == 0) {
                            m124263j6();
                            return;
                        } else {
                            m124259W5(1003);
                            return;
                        }
                    }
                    C30685a.m124438h("未能获得位置权限，取消该操作但不要让应用退出", new Object[0]);
                    m123592y5(getString(C30454R.string.permission_deny_cause_wifi_err));
                    return;
                }
                return;
            }
            if (iArr.length > 0 && iArr[0] == 0) {
                C30685a.m124438h("获得读写权限，继续对应的操作", new Object[0]);
                InterfaceC2862a interfaceC2862a = this.f116940Y0;
                if (interfaceC2862a != null) {
                    interfaceC2862a.mo3181a();
                    return;
                }
                return;
            }
            C30685a.m124438h("未能获得读写权限，取消该操作但不要让应用退出", new Object[0]);
            InterfaceC2862a interfaceC2862a2 = this.f116940Y0;
            if (interfaceC2862a2 != null) {
                interfaceC2862a2.mo3182b();
                return;
            }
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            z11 = true;
        }
        String str2 = f116903b1;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onRequestPermissionsResult() 301 permission is ");
        if (z11) {
            str = "ok";
        } else {
            str = "no ok";
        }
        sb2.append(str);
        sb2.append(", to call readyToSendMirrorPlay()");
        Log.i(str2, sb2.toString());
        m124266n6();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws Throwable {
        TextView textView;
        int i11;
        C30685a.m124432b();
        super.onResume();
        boolean z11 = false;
        C30685a.m124438h(f116903b1, "-- onResume --");
        if (((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            return;
        }
        this.f116945b0.m166202d();
        if (ApplicationC0064a.m247b().f217b == null && C40428h.m164320e() == 0) {
            startService(new Intent(this, (Class<?>) FeituBoxMasterControlService.class));
        }
        if (!AppStatusManager.m123662f() && !AppStatusManager.m123661e()) {
            C3093d c3093d = this.f116915E;
            if (c3093d != null) {
                c3093d.m5015c(8);
            }
        } else {
            C3093d c3093d2 = this.f116915E;
            if (c3093d2 != null) {
                c3093d2.m5015c(0);
            }
        }
        if (C40427g.m164311h() == 0) {
            this.f116951s.setAlpha(this.f116924N);
            TextView textView2 = this.f116952t;
            if (Build.VERSION.SDK_INT >= 29) {
                z11 = true;
            }
            textView2.setEnabled(z11);
            this.f116953u.setEnabled(true);
            textView = this.f116958z;
            i11 = C30454R.string.tip_select_device;
        } else {
            this.f116951s.setAlpha(this.f116923M);
            this.f116952t.setEnabled(false);
            this.f116953u.setEnabled(false);
            textView = this.f116958z;
            i11 = C30454R.string.across_ip_connect;
        }
        textView.setText(i11);
        if (!AppStatusManager.m123665i() && !AppStatusManager.m123664h()) {
            m124239H5(2);
        } else {
            m124239H5(1);
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue();
    }

    /* renamed from: r6 */
    public final void m124270r6() throws Throwable {
        m123572U4();
        if (AppStatusManager.m123666j() || AppStatusManager.m123663g()) {
            m124239H5(2);
        }
        ApplicationC0064a.m247b().f216a.m123801n1();
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: z5 */
    public void mo123593z5() throws Throwable {
        super.mo123593z5();
        if ((!TextUtils.isEmpty(this.f116942Z0) && this.f116038j > 0) || ((Boolean) C30686b.m124455d("is_first_launch", Boolean.TRUE)).booleanValue()) {
            m124251e6();
        }
    }
}
