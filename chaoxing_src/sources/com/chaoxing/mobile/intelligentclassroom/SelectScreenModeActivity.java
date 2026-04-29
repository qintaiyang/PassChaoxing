package com.chaoxing.mobile.intelligentclassroom;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.DialogC16111d;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeInfo;
import com.chaoxing.mobile.intelligentclassroom.bean.ConnectCodeValidateInfo;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;
import com.chaoxing.mobile.intelligentclassroom.viewmodel.IcViewModel;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p656ii.C33974a;
import p656ii.C33975b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectScreenModeActivity extends BaseActivity {

    /* renamed from: m */
    public static final String f57596m = "screen_ip";

    /* renamed from: n */
    public static final String f57597n = "screen_name";

    /* renamed from: o */
    public static final String f57598o = "is_input_ip";

    /* renamed from: p */
    public static boolean f57599p;

    /* renamed from: q */
    public static boolean f57600q;

    /* renamed from: a */
    public CToolbar f57601a;

    /* renamed from: b */
    public FrameLayout f57602b;

    /* renamed from: c */
    public TextView f57603c;

    /* renamed from: d */
    public FrameLayout f57604d;

    /* renamed from: e */
    public TextView f57605e;

    /* renamed from: f */
    public IcViewModel f57606f;

    /* renamed from: g */
    public String f57607g;

    /* renamed from: h */
    public String f57608h;

    /* renamed from: i */
    public boolean f57609i;

    /* renamed from: j */
    public String f57610j;

    /* renamed from: k */
    public String f57611k;

    /* renamed from: l */
    public DialogC16111d f57612l;

    /* renamed from: a5 */
    public static /* synthetic */ void m62352a5(final SelectScreenModeActivity selectScreenModeActivity, ConnectCodeValidateInfo connectCodeValidateInfo) {
        if (connectCodeValidateInfo != null) {
            selectScreenModeActivity.getClass();
            if (connectCodeValidateInfo.getData() == 0) {
                selectScreenModeActivity.getWeakHandler().removeCallbacksAndMessages(null);
                if (C26117w.m106865q(selectScreenModeActivity.f57611k) || C26117w.m106865q(selectScreenModeActivity.f57610j)) {
                    return;
                }
                DialogC16111d dialogC16111d = selectScreenModeActivity.f57612l;
                if (dialogC16111d != null && dialogC16111d.isShowing()) {
                    selectScreenModeActivity.f57612l.m62423c(8);
                    selectScreenModeActivity.f57612l.m62426f(0);
                    selectScreenModeActivity.f57612l.m62425e(C8207R.drawable.content_screen_success);
                    selectScreenModeActivity.f57612l.m62424d(C8207R.string.ic_connect_code_success);
                }
                selectScreenModeActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.g1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SelectScreenModeActivity.m62354c5(this.f57697a);
                    }
                }, 500L);
                return;
            }
        }
        if (C26117w.m106865q(selectScreenModeActivity.f57611k)) {
            return;
        }
        selectScreenModeActivity.getWeakHandler().removeCallbacksAndMessages(null);
        selectScreenModeActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.f1
            @Override // java.lang.Runnable
            public final void run() {
                SelectScreenModeActivity selectScreenModeActivity2 = this.f57686a;
                selectScreenModeActivity2.f57606f.m62506i(Integer.parseInt(selectScreenModeActivity2.f57611k));
            }
        }, 1000L);
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m62354c5(final SelectScreenModeActivity selectScreenModeActivity) {
        DialogC16111d dialogC16111d = selectScreenModeActivity.f57612l;
        if (dialogC16111d == null || !dialogC16111d.isShowing()) {
            return;
        }
        selectScreenModeActivity.m62362j5();
        selectScreenModeActivity.m62368w5();
        EventBus.getDefault().post(new C33974a(true));
        selectScreenModeActivity.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f57729a.m62366u5();
            }
        }, 1500L);
    }

    private void initView() {
        this.f57601a = (CToolbar) findViewById(C8207R.id.tool_bar);
        TextView textView = (TextView) findViewById(C8207R.id.screen_name);
        this.f57602b = (FrameLayout) findViewById(C8207R.id.layout_group_screen);
        this.f57603c = (TextView) findViewById(C8207R.id.group_screen);
        this.f57604d = (FrameLayout) findViewById(C8207R.id.layout_content_screen);
        this.f57605e = (TextView) findViewById(C8207R.id.content_screen);
        this.f57601a.setTitle(C8207R.string.ic_screen);
        textView.setText(this.f57608h);
    }

    /* renamed from: n5 */
    private void m62360n5() {
        this.f57601a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.intelligentclassroom.l1
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                SelectScreenModeActivity.m62349U4(this.f57735a, cToolbar, view);
            }
        });
        this.f57602b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectScreenModeActivity.m62357g5(this.f57743a, view);
            }
        });
        this.f57603c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectScreenModeActivity.m62358h5(this.f57755a, view);
            }
        });
        this.f57604d.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectScreenModeActivity.m62348T4(this.f57664a, view);
            }
        });
        this.f57605e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectScreenModeActivity.m62356f5(this.f57682a, view);
            }
        });
    }

    /* renamed from: q5 */
    private void m62361q5() {
        this.f57606f = (IcViewModel) new ViewModelProvider(this).get(IcViewModel.class);
        m62364s5();
        m62365t5();
    }

    /* renamed from: j5 */
    public void m62362j5() {
        DialogC16111d dialogC16111d = this.f57612l;
        if (dialogC16111d != null) {
            dialogC16111d.dismiss();
        }
    }

    /* renamed from: s5 */
    public final void m62364s5() {
        this.f57606f.m62504g().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroom.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectScreenModeActivity.m62353b5(this.f57714a, (ConnectCodeInfo) obj);
            }
        });
    }

    /* renamed from: t5 */
    public final void m62365t5() {
        this.f57606f.m62505h().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroom.c1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectScreenModeActivity.m62352a5(this.f57657a, (ConnectCodeValidateInfo) obj);
            }
        });
    }

    /* renamed from: u5 */
    public final void m62366u5() {
        Intent intent = new Intent(this, (Class<?>) MainTabActivity.class);
        intent.putExtra(MainTabActivity.f60730P, true);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: v5 */
    public void m62367v5() {
        if (this.f57612l == null) {
            this.f57612l = new DialogC16111d(this);
        }
        this.f57612l.m62427g(new DialogC16111d.a() { // from class: com.chaoxing.mobile.intelligentclassroom.j1
            @Override // com.chaoxing.mobile.intelligentclassroom.DialogC16111d.a
            public final void onClose() {
                SelectScreenModeActivity.m62351X4(this.f57717a);
            }
        });
        this.f57612l.show();
    }

    /* renamed from: x5 */
    public final void m62369x5() {
        if (f57599p && C16096a2.m62402c(this).m62405f()) {
            C6518a.m23605j(this, C8207R.string.ic_student_show_duplicate).m23623s();
            return;
        }
        f57599p = false;
        f57600q = true;
        this.f57606f.m62503f();
    }

    /* renamed from: y5 */
    public final void m62370y5() {
        if (f57600q && ContentScreenFloatManager.INSTANCE.isScreening()) {
            C6518a.m23605j(this, C8207R.string.ic_student_show_duplicate).m23623s();
            return;
        }
        f57600q = false;
        f57599p = true;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.f57607g);
        C16180z0.m62531d(this, this.f57608h, arrayList, this.f57609i);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62348T4(SelectScreenModeActivity selectScreenModeActivity, View view) {
        selectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        selectScreenModeActivity.m62369x5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62349U4(SelectScreenModeActivity selectScreenModeActivity, CToolbar cToolbar, View view) {
        selectScreenModeActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            selectScreenModeActivity.finish();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m62351X4(SelectScreenModeActivity selectScreenModeActivity) {
        selectScreenModeActivity.getWeakHandler().removeCallbacksAndMessages(null);
        PushParams pushParams = new PushParams();
        pushParams.setCommand(14);
        pushParams.setIp(selectScreenModeActivity.f57610j);
        pushParams.setPort(7003);
        pushParams.setConnectCode(selectScreenModeActivity.f57611k);
        pushParams.setScreenName(selectScreenModeActivity.f57608h);
        C16177y0.m62517m().m62523q(selectScreenModeActivity, pushParams.getCommand(), pushParams.getIp(), pushParams.getPort(), pushParams.getConnectCode());
        selectScreenModeActivity.f57606f.m62501d("0");
        EventBus.getDefault().post(new C33974a(false));
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m62353b5(SelectScreenModeActivity selectScreenModeActivity, ConnectCodeInfo connectCodeInfo) {
        selectScreenModeActivity.getClass();
        if (connectCodeInfo != null && connectCodeInfo.getResult() != 0) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(selectScreenModeActivity.f57607g);
            C16180z0.m62532e(selectScreenModeActivity, selectScreenModeActivity.f57608h, arrayList, selectScreenModeActivity.f57609i, connectCodeInfo.getData());
            return;
        }
        C6518a.m23605j(selectScreenModeActivity, C8207R.string.ic_connect_code_error).m23623s();
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m62356f5(SelectScreenModeActivity selectScreenModeActivity, View view) {
        selectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        selectScreenModeActivity.m62369x5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m62357g5(SelectScreenModeActivity selectScreenModeActivity, View view) {
        selectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        selectScreenModeActivity.m62370y5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m62358h5(SelectScreenModeActivity selectScreenModeActivity, View view) {
        selectScreenModeActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        selectScreenModeActivity.m62370y5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m62359i5(SelectScreenModeActivity selectScreenModeActivity) {
        selectScreenModeActivity.getClass();
        PushParams pushParams = new PushParams();
        pushParams.setCommand(14);
        pushParams.setIp(selectScreenModeActivity.f57610j);
        pushParams.setPort(7003);
        pushParams.setConnectCode(selectScreenModeActivity.f57611k);
        pushParams.setScreenName(selectScreenModeActivity.f57608h);
        ContentScreenFloatManager.INSTANCE.initFloatView(selectScreenModeActivity, pushParams);
    }

    private void init() {
        m62363l5();
        initView();
        m62360n5();
        m62361q5();
        EventBus.getDefault().register(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Subscribe
    public void handleContentScreenStatusEvent(C33975b event) {
        if (!isFinishing()) {
            m62367v5();
            this.f57610j = event.m137249b();
            String strM137248a = event.m137248a();
            this.f57611k = strM137248a;
            this.f57606f.m62506i(Integer.parseInt(strM137248a));
        }
    }

    /* renamed from: l5 */
    public final void m62363l5() {
        this.f57607g = getIntent().getStringExtra(f57596m);
        this.f57608h = getIntent().getStringExtra(f57597n);
        this.f57609i = getIntent().getBooleanExtra("is_input_ip", false);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_screen_mode);
        init();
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
    public final void m62368w5() {
        getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.h1
            @Override // java.lang.Runnable
            public final void run() {
                SelectScreenModeActivity.m62359i5(this.f57707a);
            }
        }, 1000L);
    }
}
