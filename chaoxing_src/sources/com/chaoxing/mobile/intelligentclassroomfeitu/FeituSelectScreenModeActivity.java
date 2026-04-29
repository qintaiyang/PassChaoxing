package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.DialogC16244d;
import com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MediaBrowserActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.PermissionActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.ConnectCodeInfo;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.ConnectCodeValidateInfo;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroomfeitu.util.C16331a;
import com.chaoxing.mobile.intelligentclassroomfeitu.viewmodel.IcViewModel;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.fanzhou.util.C26117w;
import com.huawei.hms.android.SystemUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.HandlerC30494b;
import com.toofifi.mobile.bean.DeviceInfo;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p886qi.C39289a;
import p886qi.C39290b;
import si.C40055a;
import si.C40056b;
import si.C40058d;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeituSelectScreenModeActivity extends BaseActivity {

    /* renamed from: A */
    public static boolean f57866A = false;

    /* renamed from: B */
    public static boolean f57867B = false;

    /* renamed from: C */
    public static final int f57868C = 1;

    /* renamed from: D */
    public static String[] f57869D = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: v */
    public static final int f57870v = 2;

    /* renamed from: w */
    public static final int f57871w = 0;

    /* renamed from: x */
    public static final int f57872x = 1;

    /* renamed from: y */
    public static final String f57873y = "is_input_ip";

    /* renamed from: z */
    public static final String f57874z = "feitu_device_info";

    /* renamed from: d */
    public CToolbar f57878d;

    /* renamed from: e */
    public FrameLayout f57879e;

    /* renamed from: f */
    public FrameLayout f57880f;

    /* renamed from: g */
    public FrameLayout f57881g;

    /* renamed from: h */
    public FrameLayout f57882h;

    /* renamed from: i */
    public FrameLayout f57883i;

    /* renamed from: j */
    public Button f57884j;

    /* renamed from: k */
    public IcViewModel f57885k;

    /* renamed from: l */
    public String f57886l;

    /* renamed from: m */
    public String f57887m;

    /* renamed from: n */
    public boolean f57888n;

    /* renamed from: o */
    public DeviceInfo f57889o;

    /* renamed from: q */
    public MediaProjectionManager f57891q;

    /* renamed from: r */
    public String f57892r;

    /* renamed from: s */
    public String f57893s;

    /* renamed from: t */
    public DialogC16244d f57894t;

    /* renamed from: a */
    public int f57875a = 0;

    /* renamed from: b */
    public String f57876b = null;

    /* renamed from: c */
    public String f57877c = null;

    /* renamed from: p */
    public int f57890p = 0;

    /* renamed from: u */
    public HandlerC30494b f57895u = new HandlerC16190a(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeituSelectScreenModeActivity$a */
    public class HandlerC16190a extends HandlerC30494b {
        public HandlerC16190a(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message msg, int what) {
            super.handleMessage(msg, what);
            if (what != 4098) {
                if (what != 4243) {
                    if (what != 4205) {
                        if (what == 4206) {
                            C41515b.m167933g().m167957X();
                            synchronized (C40423c.m164300a()) {
                                C40423c.m164300a().m164301b(1);
                                C40423c.m164300a().notify();
                            }
                            SystemClock.sleep(50L);
                            C41515b.m167933g().m167970h();
                            return;
                        }
                        return;
                    }
                    synchronized (C40421a.m164298a()) {
                        C40421a.m164298a().m164299b(1);
                        C40421a.m164298a().notify();
                    }
                    SystemClock.sleep(50L);
                    C41515b.m167933g().m167970h();
                    return;
                }
                if (!FeituSelectScreenModeActivity.this.f57889o.f116086ip.equals((String) msg.obj)) {
                    return;
                }
                C39289a.m159898c(FeituSelectScreenModeActivity.this.f57889o.f116086ip, FeituSelectScreenModeActivity.this.getApplication());
                Intent intent = new Intent();
                intent.setAction(C39290b.f142862W);
                FeituSelectScreenModeActivity.this.sendBroadcast(intent);
                FeituSelectScreenModeActivity.this.finish();
                return;
            }
            C41515b.m167933g().m167957X();
            synchronized (C40425e.m164302a()) {
                C40425e.m164302a().m164303b(1);
                C40425e.m164302a().notify();
            }
            SystemClock.sleep(50L);
            C41515b.m167933g().m167970h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.FeituSelectScreenModeActivity$b */
    public class RunnableC16191b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16191b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FeituSelectScreenModeActivity feituSelectScreenModeActivity = FeituSelectScreenModeActivity.this;
            feituSelectScreenModeActivity.f57890p = C16331a.m63084b(feituSelectScreenModeActivity);
            if (FeituSelectScreenModeActivity.this.f57890p == 0) {
                FeituSelectScreenModeActivity feituSelectScreenModeActivity2 = FeituSelectScreenModeActivity.this;
                feituSelectScreenModeActivity2.f57891q = (MediaProjectionManager) feituSelectScreenModeActivity2.getSystemService("media_projection");
                FeituSelectScreenModeActivity.this.startActivityForResult(FeituSelectScreenModeActivity.this.f57891q.createScreenCaptureIntent(), 1000);
            } else {
                C30496d.m123640d().m123646g(10001);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62592U4(final FeituSelectScreenModeActivity feituSelectScreenModeActivity, ConnectCodeValidateInfo connectCodeValidateInfo) {
        if (connectCodeValidateInfo != null) {
            feituSelectScreenModeActivity.getClass();
            if (connectCodeValidateInfo.getData() == 0) {
                feituSelectScreenModeActivity.getWeakHandler().removeCallbacksAndMessages(null);
                if (C26117w.m106865q(feituSelectScreenModeActivity.f57893s) || C26117w.m106865q(feituSelectScreenModeActivity.f57892r)) {
                    return;
                }
                DialogC16244d dialogC16244d = feituSelectScreenModeActivity.f57894t;
                if (dialogC16244d != null && dialogC16244d.isShowing()) {
                    feituSelectScreenModeActivity.f57894t.m62863c(8);
                    feituSelectScreenModeActivity.f57894t.m62866f(0);
                    feituSelectScreenModeActivity.f57894t.m62865e(C8207R.drawable.content_screen_success);
                    feituSelectScreenModeActivity.f57894t.m62864d(C8207R.string.ic_connect_code_success);
                }
                feituSelectScreenModeActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FeituSelectScreenModeActivity.m62601h5(this.f58280a);
                    }
                }, 500L);
                return;
            }
        }
        if (C26117w.m106865q(feituSelectScreenModeActivity.f57893s)) {
            return;
        }
        feituSelectScreenModeActivity.getWeakHandler().removeCallbacksAndMessages(null);
        feituSelectScreenModeActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.i0
            @Override // java.lang.Runnable
            public final void run() {
                FeituSelectScreenModeActivity feituSelectScreenModeActivity2 = this.f58278a;
                feituSelectScreenModeActivity2.f57885k.m63115i(Integer.parseInt(feituSelectScreenModeActivity2.f57893s));
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m62587A5() {
        Intent intent = new Intent(this, (Class<?>) MainTabActivity.class);
        intent.putExtra(MainTabActivity.f60730P, true);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: J5 */
    private void m62590J5() throws Throwable {
        C6518a.m23606k(this, "开启镜像投屏").m23623s();
        System.currentTimeMillis();
        if (!C41515b.m167933g().m167979q(this.f57889o.f116086ip)) {
            C6518a.m23606k(this, "设备不存在").m23623s();
            return;
        }
        int iM167970h = C41515b.m167933g().m167970h();
        if (1 == iM167970h) {
            C41515b.m167933g().m167958Y();
        } else if (iM167970h == 0) {
            m62619O5("mirror_layout");
            C16221b0.m62769b(this).m62770c(this);
        }
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m62601h5(final FeituSelectScreenModeActivity feituSelectScreenModeActivity) {
        DialogC16244d dialogC16244d = feituSelectScreenModeActivity.f57894t;
        if (dialogC16244d == null || !dialogC16244d.isShowing()) {
            return;
        }
        feituSelectScreenModeActivity.m62621v5();
        feituSelectScreenModeActivity.m62588G5();
        EventBus.getDefault().post(new C40055a(true));
        feituSelectScreenModeActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58297a.m62587A5();
            }
        }, 1500L);
    }

    private void initView() {
        this.f57878d = (CToolbar) findViewById(C8207R.id.tool_bar);
        TextView textView = (TextView) findViewById(C8207R.id.screen_name);
        this.f57879e = (FrameLayout) findViewById(C8207R.id.layout_group_screen);
        this.f57880f = (FrameLayout) findViewById(C8207R.id.layout_content_screen);
        this.f57881g = (FrameLayout) findViewById(C8207R.id.layout_media_screen);
        this.f57882h = (FrameLayout) findViewById(C8207R.id.layout_img_screen);
        this.f57883i = (FrameLayout) findViewById(C8207R.id.layout_file_screen);
        this.f57878d.setTitle(C8207R.string.ic_screen);
        textView.setText(this.f57889o.devname);
        this.f57884j = (Button) findViewById(C8207R.id.screen_cancle);
        this.f57878d.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.l0
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                FeituSelectScreenModeActivity.m62600g5(this.f58304a, cToolbar, view);
            }
        });
        this.f57884j.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeituSelectScreenModeActivity.m62602i5(this.f58312a, view);
            }
        });
        this.f57879e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                FeituSelectScreenModeActivity.m62594X4(this.f58315a, view);
            }
        });
        this.f57880f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeituSelectScreenModeActivity.m62599f5(this.f58320a, view);
            }
        });
        this.f57881g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeituSelectScreenModeActivity.m62598e5(this.f58333a, view);
            }
        });
        this.f57882h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeituSelectScreenModeActivity.m62604l5(this.f58146a, view);
            }
        });
        this.f57883i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeituSelectScreenModeActivity.m62593W4(this.f58161a, view);
            }
        });
    }

    /* renamed from: x5 */
    private void m62610x5() {
        this.f57885k = (IcViewModel) new ViewModelProvider(this).get(IcViewModel.class);
        m62611y5();
        m62612z5();
    }

    /* renamed from: y5 */
    private void m62611y5() {
        this.f57885k.m63113g().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeituSelectScreenModeActivity.m62596b5(this.f58165a, (ConnectCodeInfo) obj);
            }
        });
    }

    /* renamed from: z5 */
    private void m62612z5() {
        this.f57885k.m63114h().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeituSelectScreenModeActivity.m62592U4(this.f58276a, (ConnectCodeValidateInfo) obj);
            }
        });
    }

    /* renamed from: C5 */
    public void m62613C5() throws Throwable {
        String strM63089g = C16331a.m63089g(SystemUtils.PRODUCT_BRAND);
        if (strM63089g == null || !strM63089g.toLowerCase().contains("meizu")) {
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, 1001);
            return;
        }
        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName()));
        intent2.setFlags(268435456);
        startActivityForResult(intent2, 1001);
    }

    /* renamed from: F5 */
    public void m62615F5() {
        if (this.f57894t == null) {
            this.f57894t = new DialogC16244d(this);
        }
        this.f57894t.m62867g(new DialogC16244d.a() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.c0
            @Override // com.chaoxing.mobile.intelligentclassroomfeitu.DialogC16244d.a
            public final void onClose() {
                FeituSelectScreenModeActivity.m62595a5(this.f58076a);
            }
        });
        this.f57894t.show();
    }

    /* renamed from: I5 */
    public final void m62616I5() {
        startActivity(new Intent(this, (Class<?>) PermissionActivity.class).putExtra("target_activity", 2).putExtra("request_code", 200));
    }

    /* renamed from: P5 */
    public void m62620P5() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, f57869D, 1);
        } else {
            m62618L5(this.f57875a);
        }
    }

    @Subscribe
    public void handleFeituMirrorEvent(C40058d feituMirrorEvent) {
        if (feituMirrorEvent.f146008a) {
            finish();
        }
    }

    /* renamed from: v5 */
    public void m62621v5() {
        DialogC16244d dialogC16244d = this.f57894t;
        if (dialogC16244d != null) {
            dialogC16244d.dismiss();
        }
    }

    /* renamed from: G5 */
    private void m62588G5() {
        getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.g0
            @Override // java.lang.Runnable
            public final void run() {
                FeituSelectScreenModeActivity.m62603j5(this.f58272a);
            }
        }, 1000L);
    }

    /* renamed from: H5 */
    private void m62589H5() {
        if (C41515b.m167933g().m167970h() > 0) {
            C6518a.m23605j(this, C8207R.string.ic_student_show_duplicate).m23623s();
            return;
        }
        f57866A = false;
        f57867B = true;
        this.f57885k.m63112f();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m62593W4(FeituSelectScreenModeActivity feituSelectScreenModeActivity, View view) {
        feituSelectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        feituSelectScreenModeActivity.m62616I5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m62594X4(FeituSelectScreenModeActivity feituSelectScreenModeActivity, View view) throws Throwable {
        feituSelectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        feituSelectScreenModeActivity.m62590J5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m62595a5(FeituSelectScreenModeActivity feituSelectScreenModeActivity) {
        feituSelectScreenModeActivity.getWeakHandler().removeCallbacksAndMessages(null);
        PushParams pushParams = new PushParams();
        pushParams.setCommand(14);
        pushParams.setIp(feituSelectScreenModeActivity.f57892r);
        pushParams.setPort(7003);
        pushParams.setConnectCode(feituSelectScreenModeActivity.f57893s);
        pushParams.setScreenName(feituSelectScreenModeActivity.f57887m);
        C16312o1.m63064m().m63070q(feituSelectScreenModeActivity, pushParams.getCommand(), pushParams.getIp(), pushParams.getPort(), pushParams.getConnectCode());
        feituSelectScreenModeActivity.f57885k.m63110d("0");
        EventBus.getDefault().post(new C40055a(false));
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m62596b5(FeituSelectScreenModeActivity feituSelectScreenModeActivity, ConnectCodeInfo connectCodeInfo) {
        feituSelectScreenModeActivity.getClass();
        if (connectCodeInfo != null && connectCodeInfo.getResult() != 0) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(feituSelectScreenModeActivity.f57889o.f116086ip);
            C16315p1.m63079e(feituSelectScreenModeActivity, feituSelectScreenModeActivity.f57889o.devname, arrayList, feituSelectScreenModeActivity.f57888n, connectCodeInfo.getData());
            return;
        }
        C6518a.m23605j(feituSelectScreenModeActivity, C8207R.string.ic_connect_code_error).m23623s();
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m62598e5(FeituSelectScreenModeActivity feituSelectScreenModeActivity, View view) {
        feituSelectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        feituSelectScreenModeActivity.m62617K5(1);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m62599f5(FeituSelectScreenModeActivity feituSelectScreenModeActivity, View view) {
        feituSelectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        feituSelectScreenModeActivity.m62589H5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m62600g5(FeituSelectScreenModeActivity feituSelectScreenModeActivity, CToolbar cToolbar, View view) {
        feituSelectScreenModeActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            feituSelectScreenModeActivity.finish();
        }
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m62602i5(FeituSelectScreenModeActivity feituSelectScreenModeActivity, View view) {
        feituSelectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        feituSelectScreenModeActivity.m62614E5();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void init() {
        initView();
        m62610x5();
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m62603j5(FeituSelectScreenModeActivity feituSelectScreenModeActivity) {
        feituSelectScreenModeActivity.getClass();
        PushParams pushParams = new PushParams();
        pushParams.setCommand(14);
        pushParams.setIp(feituSelectScreenModeActivity.f57892r);
        pushParams.setPort(7003);
        pushParams.setConnectCode(feituSelectScreenModeActivity.f57893s);
        pushParams.setScreenName(feituSelectScreenModeActivity.f57887m);
        ContentScreenFloatManager.INSTANCE.initFloatView(feituSelectScreenModeActivity, pushParams);
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m62604l5(FeituSelectScreenModeActivity feituSelectScreenModeActivity, View view) {
        feituSelectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        feituSelectScreenModeActivity.m62617K5(2);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: E5 */
    public final void m62614E5() {
        int iM167970h = C41515b.m167933g().m167970h();
        if (1 == iM167970h) {
            C41515b.m167933g().m167958Y();
        } else if (iM167970h != 0) {
            C41515b.m167933g().m167956W();
        }
        C39289a.m159898c(this.f57889o.f116086ip, getApplication());
        C6518a.m23606k(this, "已断开连接").m23623s();
        C16221b0.m62769b(this).m62771d();
        finish();
    }

    /* renamed from: K5 */
    public final void m62617K5(int mediaType) {
        if (!C41515b.m167933g().m167979q(this.f57889o.f116086ip)) {
            C6518a.m23606k(this, "设备不存在").m23623s();
        } else {
            this.f57875a = mediaType;
            m62620P5();
        }
    }

    /* renamed from: L5 */
    public final void m62618L5(int position) {
        if (1 == C41515b.m167933g().m167970h()) {
            C41515b.m167933g().m167958Y();
        }
        Intent intent = new Intent(this, (Class<?>) MediaBrowserActivity.class);
        intent.putExtra("position", position);
        intent.putExtra("dev_name", this.f57889o.devname);
        intent.putExtra("dev_ip", this.f57889o.f116086ip);
        startActivity(intent);
    }

    /* renamed from: O5 */
    public final void m62619O5(String who) throws Throwable {
        if (C41515b.m167933g().m167970h() > 1) {
            C41515b.m167933g().m167956W();
        }
        if ("NOTIFICATION_ACTION".equals(who)) {
            SystemClock.sleep(1000L);
        }
        int iM63084b = C16331a.m63084b(this);
        this.f57890p = iM63084b;
        if (iM63084b == 0) {
            MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
            this.f57891q = mediaProjectionManager;
            startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), 1000);
        } else {
            m62613C5();
            C6518a.m23606k(this, "没有悬浮窗权限").m23623s();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Subscribe
    public void handleContentScreenStatusEvent(C40056b event) {
        if (!isFinishing()) {
            m62615F5();
            this.f57892r = event.m162799b();
            String strM162798a = event.m162798a();
            this.f57893s = strM162798a;
            this.f57885k.m63115i(Integer.parseInt(strM162798a));
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        long j11;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1000) {
            if (resultCode == -1) {
                C41515b.m167933g().m167945L(data);
                if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0) {
                    ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 1002);
                    return;
                } else {
                    C41515b.m167933g().m167950Q();
                    return;
                }
            }
            return;
        }
        if (1001 == requestCode) {
            this.f57890p = C16331a.m63084b(this);
            Handler handler = new Handler();
            RunnableC16191b runnableC16191b = new RunnableC16191b();
            if (this.f57890p != 0) {
                j11 = 500;
            } else {
                j11 = 0;
            }
            handler.postDelayed(runnableC16191b, j11);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_screen_mode_feitu);
        this.f57889o = (DeviceInfo) getIntent().getSerializableExtra(f57874z);
        this.f57888n = getIntent().getBooleanExtra("is_input_ip", false);
        EventBus.getDefault().register(this);
        init();
        m62622w5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: w5 */
    public final void m62622w5() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        this.f57876b = intent.getStringExtra("devIp");
        String stringExtra = intent.getStringExtra("devName");
        this.f57877c = stringExtra;
        MediaBrowserActivity.f57956n = stringExtra;
    }
}
