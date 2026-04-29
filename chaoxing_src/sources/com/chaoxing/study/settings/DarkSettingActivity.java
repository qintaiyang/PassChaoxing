package com.chaoxing.study.settings;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.settings.DarkSettingActivity;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class DarkSettingActivity extends BaseActivity {

    /* renamed from: f */
    @NotNull
    public static final C24818a f94405f = new C24818a(null);

    /* renamed from: a */
    public CToolbar f94406a;

    /* renamed from: b */
    public SwitchButton f94407b;

    /* renamed from: c */
    public TextView f94408c;

    /* renamed from: d */
    public TextView f94409d;

    /* renamed from: e */
    public View f94410e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.DarkSettingActivity$a */
    public static final class C24818a {
        public /* synthetic */ C24818a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C24818a() {
        }

        @InterfaceC38930o
        /* renamed from: a */
        public final void m101507a(@NotNull AppCompatActivity context) {
            C35645f0.m144276p(context, "context");
            context.startActivity(new Intent(context, (Class<?>) DarkSettingActivity.class));
        }
    }

    /* renamed from: a5 */
    private final void m101501a5() {
        CToolbar cToolbar = this.f94406a;
        TextView textView = null;
        if (cToolbar == null) {
            C35645f0.m144260S("toolbar");
            cToolbar = null;
        }
        cToolbar.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: zs.b
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                DarkSettingActivity.m101502b5(this.f152541a, cToolbar2, view);
            }
        });
        SwitchButton switchButton = this.f94407b;
        if (switchButton == null) {
            C35645f0.m144260S("sbFollowSystem");
            switchButton = null;
        }
        switchButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: zs.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                DarkSettingActivity.m101503c5(this.f152542a, compoundButton, z11);
            }
        });
        TextView textView2 = this.f94409d;
        if (textView2 == null) {
            C35645f0.m144260S("tvDark");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: zs.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DarkSettingActivity.m101504e5(this.f152543a, view);
            }
        });
        TextView textView3 = this.f94408c;
        if (textView3 == null) {
            C35645f0.m144260S("tvDarkNormal");
        } else {
            textView = textView3;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: zs.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DarkSettingActivity.m101505f5(this.f152544a, view);
            }
        });
    }

    @InterfaceC38930o
    /* renamed from: g5 */
    public static final void m101506g5(@NotNull AppCompatActivity appCompatActivity) {
        f94405f.m101507a(appCompatActivity);
    }

    private final void initView() {
        View viewFindViewById = findViewById(C8207R.id.toolbar);
        C35645f0.m144275o(viewFindViewById, "findViewById(...)");
        this.f94406a = (CToolbar) viewFindViewById;
        View viewFindViewById2 = findViewById(C8207R.id.sw_dark_follow_sys_settings);
        C35645f0.m144275o(viewFindViewById2, "findViewById(...)");
        this.f94407b = (SwitchButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(C8207R.id.tv_dark);
        C35645f0.m144275o(viewFindViewById3, "findViewById(...)");
        this.f94409d = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C8207R.id.tv_dark_normal);
        C35645f0.m144275o(viewFindViewById4, "findViewById(...)");
        this.f94408c = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(C8207R.id.item_dark_manual);
        C35645f0.m144275o(viewFindViewById5, "findViewById(...)");
        this.f94410e = viewFindViewById5;
    }

    /* renamed from: b5 */
    public static final void m101502b5(DarkSettingActivity darkSettingActivity, CToolbar cToolbar, View view) {
        if (C35645f0.m144267g(view, cToolbar.getLeftAction())) {
            darkSettingActivity.onBackPressed();
        }
    }

    /* renamed from: c5 */
    public static final void m101503c5(DarkSettingActivity darkSettingActivity, CompoundButton compoundButton, boolean z11) {
        C22002o.m87784a().m87792i(darkSettingActivity.getApplicationContext(), false);
        View view = null;
        if (z11) {
            View view2 = darkSettingActivity.f94410e;
            if (view2 == null) {
                C35645f0.m144260S("darkManualView");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            C22002o.m87784a().m87791h(darkSettingActivity.getApplicationContext(), true);
            if (AppCompatDelegate.getDefaultNightMode() != C22002o.m87784a().m87786b(darkSettingActivity)) {
                AppCompatDelegate.setDefaultNightMode(-1);
            }
        } else {
            View view3 = darkSettingActivity.f94410e;
            if (view3 == null) {
                C35645f0.m144260S("darkManualView");
            } else {
                view = view3;
            }
            view.setVisibility(8);
            C22002o.m87784a().m87791h(darkSettingActivity.getApplicationContext(), false);
            C22002o.m87784a().m87792i(darkSettingActivity.getApplicationContext(), false);
            AppCompatDelegate.setDefaultNightMode(1);
        }
        C22002o.m87785g();
    }

    /* renamed from: e5 */
    public static final void m101504e5(DarkSettingActivity darkSettingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C22002o.m87784a().m87792i(darkSettingActivity.getApplicationContext(), true);
        AppCompatDelegate.setDefaultNightMode(2);
        C22002o.m87785g();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f5 */
    public static final void m101505f5(DarkSettingActivity darkSettingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C22002o.m87784a().m87792i(darkSettingActivity.getApplicationContext(), false);
        AppCompatDelegate.setDefaultNightMode(1);
        C22002o.m87785g();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.widget.TextView] */
    private final void initData() {
        SwitchButton switchButton = null;
        if (C22002o.m87784a().m87787c(this)) {
            View view = this.f94410e;
            if (view == null) {
                C35645f0.m144260S("darkManualView");
                view = null;
            }
            view.setVisibility(8);
            SwitchButton switchButton2 = this.f94407b;
            if (switchButton2 == null) {
                C35645f0.m144260S("sbFollowSystem");
            } else {
                switchButton = switchButton2;
            }
            switchButton.setChecked(true);
            return;
        }
        SwitchButton switchButton3 = this.f94407b;
        if (switchButton3 == null) {
            C35645f0.m144260S("sbFollowSystem");
            switchButton3 = null;
        }
        switchButton3.setChecked(false);
        View view2 = this.f94410e;
        if (view2 == null) {
            C35645f0.m144260S("darkManualView");
            view2 = null;
        }
        view2.setVisibility(0);
        if (C22002o.m87784a().m87789e(this)) {
            TextView textView = this.f94409d;
            if (textView == null) {
                C35645f0.m144260S("tvDark");
                textView = null;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.setting_check_right, 0);
            ?? r02 = this.f94408c;
            if (r02 == 0) {
                C35645f0.m144260S("tvDarkNormal");
            } else {
                switchButton = r02;
            }
            switchButton.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            return;
        }
        TextView textView2 = this.f94409d;
        if (textView2 == null) {
            C35645f0.m144260S("tvDark");
            textView2 = null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        ?? r03 = this.f94408c;
        if (r03 == 0) {
            C35645f0.m144260S("tvDarkNormal");
        } else {
            switchButton = r03;
        }
        switchButton.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.setting_check_right, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C8207R.layout.activity_dark_setting);
        initView();
        initData();
        m101501a5();
        NBSAppInstrumentation.activityCreateEndIns();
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
}
