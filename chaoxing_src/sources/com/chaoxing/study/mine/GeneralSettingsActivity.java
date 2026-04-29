package com.chaoxing.study.mine;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.branch.C16960q;
import com.chaoxing.mobile.main.branch.SetLanguageActivity;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.settings.account.C21976a;
import com.chaoxing.mobile.study.account.C22103i;
import com.chaoxing.mobile.study.account.cache.C22096d;
import com.chaoxing.study.mine.GeneralSettingsActivity;
import com.chaoxing.study.settings.DarkSettingActivity;
import com.chaoxing.study.settings.cache.CacheActivity;
import com.chaoxing.study.settings.log.LogUploadActivity;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ga.C33328b;
import hm.C33670a;
import ie.C33965k;
import jm.C35166f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GeneralSettingsActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f93538a;

    /* renamed from: b */
    public View f93539b;

    /* renamed from: c */
    public View f93540c;

    /* renamed from: d */
    public View f93541d;

    /* renamed from: e */
    public SwitchButton f93542e;

    /* renamed from: f */
    public SwitchButton f93543f;

    /* renamed from: g */
    public SwitchButton f93544g;

    /* renamed from: h */
    public View f93545h;

    /* renamed from: i */
    public SwitchButton f93546i;

    /* renamed from: j */
    public View f93547j;

    /* renamed from: k */
    public View f93548k;

    /* renamed from: l */
    public View f93549l;

    /* renamed from: m */
    public View f93550m;

    /* renamed from: n */
    public View f93551n;

    /* renamed from: o */
    public TextView f93552o;

    /* renamed from: p */
    public GeneralSettingsViewModel f93553p;

    /* renamed from: q */
    public View.OnClickListener f93554q = new ViewOnClickListenerC24571b();

    /* renamed from: r */
    public CompoundButton.OnCheckedChangeListener f93555r = new C24572c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.GeneralSettingsActivity$a */
    public class C24570a implements CToolbar.InterfaceC8173c {
        public C24570a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                GeneralSettingsActivity.this.getOnBackPressedDispatcher().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.GeneralSettingsActivity$b */
    public class ViewOnClickListenerC24571b implements View.OnClickListener {
        public ViewOnClickListenerC24571b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.item_language_settings) {
                GeneralSettingsActivity.this.m100492l5();
            } else if (id2 == C8207R.id.item_storage_settings) {
                GeneralSettingsActivity.this.m100494q5();
            } else if (id2 == C8207R.id.item_upload_log) {
                GeneralSettingsActivity.this.m100493n5();
            } else if (id2 == C8207R.id.item_dark_settings) {
                GeneralSettingsActivity.this.m100491j5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.GeneralSettingsActivity$c */
    public class C24572c implements CompoundButton.OnCheckedChangeListener {
        public C24572c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            int id2 = buttonView.getId();
            if (id2 == C8207R.id.sw_eye_protect) {
                C35166f.m139715x();
                if (isChecked) {
                    if (C33328b.m135101a(GeneralSettingsActivity.this.getApplicationContext())) {
                        C16960q.m65651a().m65655e(GeneralSettingsActivity.this.getApplicationContext(), true);
                        C8104e.m30969l().m30987u();
                        return;
                    } else {
                        GeneralSettingsActivity.this.f93542e.setOnCheckedChangeListener(null);
                        GeneralSettingsActivity.this.f93542e.setChecked(false);
                        GeneralSettingsActivity.this.f93542e.setOnCheckedChangeListener(this);
                        new AlertDialog.Builder(GeneralSettingsActivity.this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.study.mine.b
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i11) {
                                GeneralSettingsActivity.C24572c c24572c = this.f93942a;
                                GeneralSettingsActivity.this.startActivity(C33328b.m135102b(GeneralSettingsActivity.this));
                            }
                        }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
                        return;
                    }
                }
                C16960q.m65651a().m65655e(GeneralSettingsActivity.this.getApplicationContext(), false);
                C8104e.m30969l().m30987u();
                return;
            }
            if (id2 == C8207R.id.swPublicMode) {
                if (!isChecked) {
                    GeneralSettingsActivity.this.m100486e5(false);
                    return;
                }
                DialogC8106g dialogC8106g = new DialogC8106g(GeneralSettingsActivity.this);
                dialogC8106g.m31044y(C8207R.string.settings_message_enable_public_mode);
                dialogC8106g.m31021F(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.study.mine.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        GeneralSettingsActivity.this.m100495s5();
                    }
                });
                dialogC8106g.m31026K(C8207R.string.settings_open, new DialogInterface.OnClickListener() { // from class: com.chaoxing.study.mine.d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        GeneralSettingsActivity.this.m100486e5(true);
                    }
                });
                dialogC8106g.setCancelable(false);
                dialogC8106g.show();
                return;
            }
            if (id2 == C8207R.id.sw_image) {
                if (isChecked) {
                    C16960q.m65651a().m65656f(GeneralSettingsActivity.this.getApplicationContext(), true);
                    return;
                } else {
                    C16960q.m65651a().m65656f(GeneralSettingsActivity.this.getApplicationContext(), false);
                    return;
                }
            }
            if (id2 == C8207R.id.sw_video) {
                if (isChecked) {
                    C16960q.m65651a().m65657g(GeneralSettingsActivity.this.getApplicationContext(), true);
                } else {
                    C16960q.m65651a().m65657g(GeneralSettingsActivity.this.getApplicationContext(), false);
                }
            }
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f93538a = cToolbar;
        cToolbar.setTitle(C8207R.string.setting_general_settings);
        this.f93538a.setOnActionClickListener(new C24570a());
        this.f93539b = findViewById(C8207R.id.eyeProtect);
        this.f93540c = findViewById(C8207R.id.item_save_image);
        this.f93541d = findViewById(C8207R.id.item_save_video);
        this.f93542e = (SwitchButton) findViewById(C8207R.id.sw_eye_protect);
        this.f93543f = (SwitchButton) findViewById(C8207R.id.sw_image);
        this.f93544g = (SwitchButton) findViewById(C8207R.id.sw_video);
        this.f93542e.setOnCheckedChangeListener(this.f93555r);
        this.f93543f.setOnCheckedChangeListener(this.f93555r);
        this.f93544g.setOnCheckedChangeListener(this.f93555r);
        this.f93545h = findViewById(C8207R.id.publicMode);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.swPublicMode);
        this.f93546i = switchButton;
        switchButton.setOnCheckedChangeListener(this.f93555r);
        View viewFindViewById = findViewById(C8207R.id.item_language_settings);
        this.f93547j = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f93554q);
        View viewFindViewById2 = findViewById(C8207R.id.item_language_settings);
        this.f93547j = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f93554q);
        View viewFindViewById3 = findViewById(C8207R.id.item_dark_settings);
        this.f93550m = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.f93554q);
        this.f93551n = findViewById(C8207R.id.view_dark_mode);
        this.f93552o = (TextView) findViewById(C8207R.id.tv_dark);
        View viewFindViewById4 = findViewById(C8207R.id.item_storage_settings);
        this.f93548k = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this.f93554q);
        View viewFindViewById5 = findViewById(C8207R.id.item_upload_log);
        this.f93549l = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this.f93554q);
    }

    /* renamed from: e5 */
    public final void m100486e5(boolean mode) {
        if (mode) {
            C22103i.m88056e(this);
            C22096d.m88031f().m88036i(this);
            C21976a.m87740f(this);
        }
        C33670a.m136191b(this).m136192a().m136193a(mode);
    }

    /* renamed from: g5 */
    public final void m100488g5() {
        if (Build.VERSION.SDK_INT < 29) {
            this.f93551n.setVisibility(8);
            return;
        }
        this.f93551n.setVisibility(0);
        if (C22002o.m87784a().m87787c(getApplicationContext())) {
            this.f93552o.setText(getResources().getString(C8207R.string.dark_follow_system));
        } else if (C22002o.m87784a().m87789e(this)) {
            this.f93552o.setText(getResources().getString(C8207R.string.dark_mode_open));
        } else {
            this.f93552o.setText(getResources().getString(C8207R.string.dark_mode_close));
        }
    }

    /* renamed from: h5 */
    public final void m100489h5() {
        if (Build.VERSION.SDK_INT >= 31) {
            this.f93539b.setVisibility(8);
        }
        boolean z11 = C33965k.m137173a(getApplicationContext()) && C16960q.m65651a().m65652b(getApplicationContext());
        this.f93542e.setOnCheckedChangeListener(null);
        this.f93542e.setChecked(z11);
        this.f93542e.setOnCheckedChangeListener(this.f93555r);
    }

    /* renamed from: n5 */
    public final void m100493n5() {
        startActivity(new Intent(this, (Class<?>) LogUploadActivity.class));
    }

    /* renamed from: q5 */
    public final void m100494q5() {
        startActivity(new Intent(this, (Class<?>) CacheActivity.class));
    }

    /* renamed from: s5 */
    public final void m100495s5() {
        this.f93546i.setOnCheckedChangeListener(null);
        this.f93546i.setChecked(C33670a.m136191b(this).m136192a().m136194b());
        this.f93546i.setOnCheckedChangeListener(this.f93555r);
    }

    private void init() {
        m100489h5();
        m100490i5();
        m100488g5();
        m100495s5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m100490i5() {
        boolean zM65653c = C16960q.m65651a().m65653c(getApplicationContext());
        this.f93543f.setOnCheckedChangeListener(null);
        this.f93543f.setChecked(zM65653c);
        this.f93543f.setOnCheckedChangeListener(this.f93555r);
        boolean zM65654d = C16960q.m65651a().m65654d(getApplicationContext());
        this.f93544g.setOnCheckedChangeListener(null);
        this.f93544g.setChecked(zM65654d);
        this.f93544g.setOnCheckedChangeListener(this.f93555r);
    }

    /* renamed from: j5 */
    public final void m100491j5() {
        DarkSettingActivity.m101506g5(this);
    }

    /* renamed from: l5 */
    public final void m100492l5() {
        C35166f.m139717z();
        startActivity(new Intent(this, (Class<?>) SetLanguageActivity.class));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_general_settings);
        this.f93553p = (GeneralSettingsViewModel) new ViewModelProvider(this).get(GeneralSettingsViewModel.class);
        initView();
        init();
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

    /* renamed from: f5 */
    public final void m100487f5() {
    }
}
