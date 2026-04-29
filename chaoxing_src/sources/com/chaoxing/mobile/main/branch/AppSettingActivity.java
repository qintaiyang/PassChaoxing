package com.chaoxing.mobile.main.branch;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.main.branch.AppSettingActivity;
import com.chaoxing.mobile.main.branch.p232ui.YoungsterActivity;
import com.chaoxing.mobile.settings.BackupActivity;
import com.chaoxing.mobile.settings.SettingsActivity;
import com.chaoxing.mobile.settings.SwitchAccountActivity;
import com.chaoxing.mobile.settings.blacklist.view.BlacklistManagerFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.mine.GeneralSettingsActivity;
import com.chaoxing.study.settings.AccountProfileActivity;
import com.chaoxing.study.settings.SettingsViewModel;
import com.chaoxing.webkit.WebLink;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cu.C32300a;
import hm.C33670a;
import jm.C35166f;
import p550em.C32844p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AppSettingActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: w */
    public static final String f60084w = "https://appswh.chaoxing.com/app/feedback/helpCenter";

    /* renamed from: x */
    public static final int f60085x = 60931;

    /* renamed from: y */
    public static final String f60086y = "AppSettingActivity";

    /* renamed from: a */
    public CToolbar f60087a;

    /* renamed from: b */
    public View f60088b;

    /* renamed from: c */
    public View f60089c;

    /* renamed from: d */
    public ImageView f60090d;

    /* renamed from: e */
    public TextView f60091e;

    /* renamed from: f */
    public View f60092f;

    /* renamed from: g */
    public View f60093g;

    /* renamed from: h */
    public View f60094h;

    /* renamed from: i */
    public View f60095i;

    /* renamed from: j */
    public SettingsViewModel f60096j;

    /* renamed from: k */
    public CardView f60097k;

    /* renamed from: l */
    public CardView f60098l;

    /* renamed from: m */
    public View f60099m;

    /* renamed from: n */
    public SwitchButton f60100n;

    /* renamed from: o */
    public View f60101o;

    /* renamed from: p */
    public View f60102p;

    /* renamed from: q */
    public View f60103q;

    /* renamed from: r */
    public View f60104r;

    /* renamed from: s */
    public View f60105s;

    /* renamed from: t */
    public CompoundButton.OnCheckedChangeListener f60106t = new C16889a();

    /* renamed from: u */
    public CToolbar.InterfaceC8173c f60107u = new C16890b();

    /* renamed from: v */
    public InterfaceC24057a f60108v = new C16893e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.AppSettingActivity$a */
    public class C16889a implements CompoundButton.OnCheckedChangeListener {
        public C16889a() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m65437a(C16889a c16889a, Boolean bool) {
            if (bool == Boolean.TRUE) {
                c16889a.getClass();
                WebViewerUtil.m93623c().m93630i(1);
            } else {
                AppSettingActivity.this.m65434v5();
                C6518a.m23606k(AppSettingActivity.this, "操作失败，请重试").m23623s();
            }
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (buttonView.getId() == C8207R.id.sw_recommend) {
                if (AccountManager.m97946E().m98012c0()) {
                    AppSettingActivity.this.m65434v5();
                    AccountManager.m97946E().m97988O0();
                } else {
                    AppSettingActivity.this.f60096j.m101514e(isChecked).observe(AppSettingActivity.this, new Observer() { // from class: com.chaoxing.mobile.main.branch.i
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            AppSettingActivity.C16889a.m65437a(this.f60259a, (Boolean) obj);
                        }
                    });
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.AppSettingActivity$b */
    public class C16890b implements CToolbar.InterfaceC8173c {
        public C16890b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                AppSettingActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.AppSettingActivity$c */
    public class DialogInterfaceOnClickListenerC16891c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f60111a;

        public DialogInterfaceOnClickListenerC16891c(final CustomerDialog val$cd) {
            this.f60111a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f60111a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.AppSettingActivity$d */
    public class DialogInterfaceOnClickListenerC16892d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16892d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AccountManager.m97946E().m98044x0();
            AppSettingActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.AppSettingActivity$e */
    public class C16893e extends C24062c0 {
        public C16893e() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            AppSettingActivity.this.f60097k.setVisibility(0);
            AppSettingActivity.this.f60098l.setVisibility(0);
            AppSettingActivity.this.m65434v5();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            AppSettingActivity.this.finish();
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f60087a = cToolbar;
        cToolbar.setTitle(C8207R.string.setting);
        this.f60088b = findViewById(C8207R.id.rlVersion);
        this.f60089c = findViewById(C8207R.id.rlBackup);
        this.f60090d = (ImageView) findViewById(C8207R.id.ivRedTag);
        this.f60091e = (TextView) findViewById(C8207R.id.tvVersionArrow);
        this.f60092f = findViewById(C8207R.id.rlAccountManage);
        this.f60093g = findViewById(C8207R.id.rlNewMsgTip);
        this.f60095i = findViewById(C8207R.id.rlHelpCenter);
        View viewFindViewById = findViewById(C8207R.id.rlYoungsterModel);
        this.f60094h = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f60091e.setText(C32844p.m133655l(this));
        this.f60087a.setOnActionClickListener(this.f60107u);
        this.f60088b.setOnClickListener(this);
        this.f60092f.setOnClickListener(this);
        this.f60093g.setOnClickListener(this);
        this.f60095i.setOnClickListener(this);
        this.f60094h.setOnClickListener(this);
        this.f60089c.setOnClickListener(this);
        CardView cardView = (CardView) findViewById(C8207R.id.settings_switch_account);
        this.f60097k = cardView;
        cardView.setOnClickListener(this);
        this.f60097k.setVisibility(AccountManager.m97946E().m98012c0() ? 8 : 0);
        CardView cardView2 = (CardView) findViewById(C8207R.id.settings_sign_out);
        this.f60098l = cardView2;
        cardView2.setOnClickListener(this);
        this.f60098l.setVisibility(AccountManager.m97946E().m98012c0() ? 8 : 0);
        View viewFindViewById2 = findViewById(C8207R.id.rlGeneralSettings);
        this.f60099m = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f60100n = (SwitchButton) findViewById(C8207R.id.sw_recommend);
        View viewFindViewById3 = findViewById(C8207R.id.item_privacy_policy);
        this.f60101o = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        View viewFindViewById4 = findViewById(C8207R.id.item_blacklist);
        this.f60102p = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this);
        View viewFindViewById5 = findViewById(C8207R.id.item_user_protocol);
        this.f60103q = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this);
        View viewFindViewById6 = findViewById(C8207R.id.item_personal_information_collection_checklist);
        this.f60104r = viewFindViewById6;
        viewFindViewById6.setOnClickListener(this);
        View viewFindViewById7 = findViewById(C8207R.id.item_third_party_information_sharing_checklist);
        this.f60105s = viewFindViewById7;
        viewFindViewById7.setOnClickListener(this);
        m65434v5();
        ((RelativeLayout) findViewById(C8207R.id.item_input)).setVisibility(8);
        C33670a.m136191b(this).m136192a().m136195c().observe(this, new Observer() { // from class: com.chaoxing.mobile.main.branch.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f60235a.f60097k.setVisibility(((Boolean) obj).booleanValue() ? 8 : 0);
            }
        });
    }

    /* renamed from: n5 */
    public final void m65429n5() {
        C8107h.m31046a(this, BlacklistManagerFragment.class, new Bundle());
    }

    /* renamed from: q5 */
    public final void m65430q5() {
        startActivity(new Intent(this, (Class<?>) GeneralSettingsActivity.class));
    }

    /* renamed from: u5 */
    public final void m65433u5() {
        startActivity(new Intent(this, (Class<?>) YoungsterActivity.class));
    }

    /* renamed from: v5 */
    public final void m65434v5() {
        this.f60100n.setOnCheckedChangeListener(null);
        if (AccountManager.m97946E().m98012c0()) {
            this.f60100n.setChecked(false);
        } else {
            Account accountM97969F = AccountManager.m97946E().m97969F();
            boolean z11 = true;
            if (accountM97969F.getUserConfig() != null && accountM97969F.getUserConfig().getRecommend() != null) {
                z11 = accountM97969F.getUserConfig().getRecommend().getAll() == 1;
            }
            this.f60100n.setChecked(z11);
        }
        this.f60100n.setOnCheckedChangeListener(this.f60106t);
    }

    /* renamed from: w5 */
    public final void m65435w5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.settings_sign_out_tips));
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC16891c(customerDialog));
        customerDialog.m24867L(C8207R.string.settings_quit, new DialogInterfaceOnClickListenerC16892d());
        customerDialog.show();
    }

    /* renamed from: x5 */
    public final void m65436x5() {
        startActivity(new Intent(this, (Class<?>) SwitchAccountActivity.class));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public final void m65427j5(Runnable runnable) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            runnable.run();
        }
    }

    /* renamed from: l5 */
    public final void m65428l5() {
        C35166f.m139714w();
        startActivity(new Intent(this, (Class<?>) AccountProfileActivity.class));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 60931 && resultCode == -1) {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (view == this.f60088b) {
            startActivity(new Intent(this, (Class<?>) SettingsActivity.class));
        } else if (view == this.f60089c) {
            startActivity(new Intent(this, (Class<?>) BackupActivity.class));
        } else if (view == this.f60092f) {
            m65427j5(new Runnable() { // from class: com.chaoxing.mobile.main.branch.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60236a.m65428l5();
                }
            });
        } else if (view == this.f60093g) {
            m65427j5(new Runnable() { // from class: com.chaoxing.mobile.main.branch.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60237a.m65431s5();
                }
            });
        } else if (view == this.f60095i) {
            m65432t5(f60084w);
        } else if (view == this.f60094h) {
            m65427j5(new Runnable() { // from class: com.chaoxing.mobile.main.branch.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60238a.m65433u5();
                }
            });
        } else if (view == this.f60097k) {
            m65427j5(new Runnable() { // from class: com.chaoxing.mobile.main.branch.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60239a.m65436x5();
                }
            });
        } else if (view == this.f60098l) {
            m65427j5(new Runnable() { // from class: com.chaoxing.mobile.main.branch.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60240a.m65435w5();
                }
            });
        } else if (id2 == C8207R.id.rlGeneralSettings) {
            m65427j5(new Runnable() { // from class: com.chaoxing.mobile.main.branch.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60241a.m65430q5();
                }
            });
        } else if (id2 == C8207R.id.item_privacy_policy) {
            C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(PrivacyPolicyHelper.f26884a));
        } else if (id2 == C8207R.id.item_user_protocol) {
            C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(PrivacyPolicyHelper.f26885b));
        } else if (id2 == C8207R.id.item_personal_information_collection_checklist) {
            C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(PrivacyPolicyHelper.f26888e));
        } else if (id2 == C8207R.id.item_third_party_information_sharing_checklist) {
            C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(PrivacyPolicyHelper.f26889f));
        } else if (id2 == C8207R.id.item_blacklist) {
            m65427j5(new Runnable() { // from class: com.chaoxing.mobile.main.branch.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60242a.m65429n5();
                }
            });
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_app_setting);
        this.f60096j = (SettingsViewModel) new ViewModelProvider(this).get(SettingsViewModel.class);
        AccountManager.m97946E().m98021l(this, this.f60108v);
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AccountManager.m97946E().m97972G0(this.f60108v);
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

    /* renamed from: s5 */
    public final void m65431s5() {
        C35166f.m139690A();
        startActivity(new Intent(this, (Class<?>) MessageSettingActivity.class));
    }

    /* renamed from: t5 */
    public void m65432t5(String url) {
        C35166f.m139716y();
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(url);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }
}
