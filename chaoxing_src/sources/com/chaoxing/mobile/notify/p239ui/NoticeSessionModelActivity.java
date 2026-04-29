package com.chaoxing.mobile.notify.p239ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.resource.home.MainTabTitle;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26103i;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32535s;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p047bk.C2986a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeSessionModelActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f70918a;

    /* renamed from: b */
    public MainTabTitle f70919b;

    /* renamed from: c */
    public CheckBox f70920c;

    /* renamed from: d */
    public CheckBox f70921d;

    /* renamed from: e */
    public int f70922e;

    /* renamed from: f */
    public LinearLayout f70923f;

    /* renamed from: g */
    public LinearLayout f70924g;

    /* renamed from: h */
    public TextView f70925h;

    /* renamed from: i */
    public CToolbar.InterfaceC8173c f70926i = new C19386h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$a */
    public class ViewOnClickListenerC19379a implements View.OnClickListener {
        public ViewOnClickListenerC19379a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeSessionModelActivity.this.f70920c.setChecked(true);
            if (NoticeSessionModelActivity.this.f70921d.isChecked()) {
                NoticeSessionModelActivity.this.f70921d.setChecked(false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$b */
    public class ViewOnClickListenerC19380b implements View.OnClickListener {
        public ViewOnClickListenerC19380b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeSessionModelActivity.this.f70920c.setChecked(true);
            if (NoticeSessionModelActivity.this.f70921d.isChecked()) {
                NoticeSessionModelActivity.this.f70921d.setChecked(false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$c */
    public class ViewOnClickListenerC19381c implements View.OnClickListener {
        public ViewOnClickListenerC19381c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeSessionModelActivity.this.f70921d.setChecked(true);
            if (NoticeSessionModelActivity.this.f70920c.isChecked()) {
                NoticeSessionModelActivity.this.f70920c.setChecked(false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$d */
    public class ViewOnClickListenerC19382d implements View.OnClickListener {
        public ViewOnClickListenerC19382d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeSessionModelActivity.this.f70921d.setChecked(true);
            if (NoticeSessionModelActivity.this.f70920c.isChecked()) {
                NoticeSessionModelActivity.this.f70920c.setChecked(false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$e */
    public class C19383e implements CompoundButton.OnCheckedChangeListener {
        public C19383e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$f */
    public class C19384f implements CompoundButton.OnCheckedChangeListener {
        public C19384f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$g */
    public class C19385g implements InterfaceC39534f<ResponseBody> {
        public C19385g() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
            t11.toString();
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            ResponseBody responseBodyM160413a = response.m160413a();
            if (responseBodyM160413a == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(responseBodyM160413a.string()).getJSONObject("data");
                int i11 = jSONObject.getInt("mode");
                if (jSONObject.getInt("sessionSwitch") == 1) {
                    NoticeSessionModelActivity.this.f70925h.setVisibility(0);
                    NoticeSessionModelActivity.this.f70924g.setVisibility(0);
                    C22775j0.m91369h(NoticeSessionModelActivity.this, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), i11);
                    return;
                }
                NoticeSessionModelActivity.this.f70925h.setVisibility(8);
                NoticeSessionModelActivity.this.f70924g.setVisibility(8);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$h */
    public class C19386h implements CToolbar.InterfaceC8173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$h$a */
        public class a implements InterfaceC39534f<ResponseBody> {
            public a() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
                t11.toString();
                NoticeSessionModelActivity.this.finish();
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
                ResponseBody responseBodyM160413a = response.m160413a();
                if (responseBodyM160413a == null) {
                    return;
                }
                try {
                    int i11 = new JSONObject(responseBodyM160413a.string()).getJSONObject("data").getInt("mode");
                    C22775j0.m91369h(NoticeSessionModelActivity.this, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), i11);
                    NoticeSessionModelActivity.this.finish();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeSessionModelActivity$h$b */
        public class b implements InterfaceC39534f<ResponseBody> {
            public b() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
                t11.toString();
                NoticeSessionModelActivity.this.finish();
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
                if (response.m160413a() == null) {
                    return;
                }
                NoticeSessionModelActivity.this.finish();
            }
        }

        public C19386h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                ((InterfaceC19019a) C32535s.m132430b().m135168c(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74822Q(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid())).mo160392i(new a());
                return;
            }
            if (view == toolbar.getRightAction()) {
                if (NoticeSessionModelActivity.this.f70920c.isChecked()) {
                    C22775j0.m91369h(NoticeSessionModelActivity.this, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
                    NoticeSessionModelActivity.this.f70922e = 0;
                } else {
                    C22775j0.m91369h(NoticeSessionModelActivity.this, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 1);
                    NoticeSessionModelActivity.this.f70922e = 1;
                }
                ((InterfaceC19019a) C32535s.m132430b().m135168c(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74851s(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()), NoticeSessionModelActivity.this.f70922e).mo160392i(new b());
            }
        }
    }

    private void initView() {
        this.f70918a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f70920c = (CheckBox) findViewById(C8207R.id.cb_selected_standard);
        this.f70923f = (LinearLayout) findViewById(C8207R.id.ll_selected_standard);
        this.f70925h = (TextView) findViewById(C8207R.id.tv_conversation);
        this.f70920c.setOnClickListener(new ViewOnClickListenerC19379a());
        this.f70923f.setOnClickListener(new ViewOnClickListenerC19380b());
        this.f70921d = (CheckBox) findViewById(C8207R.id.cb_selected_conversation);
        this.f70924g = (LinearLayout) findViewById(C8207R.id.ll_selected_conversation);
        this.f70921d.setOnClickListener(new ViewOnClickListenerC19381c());
        this.f70924g.setOnClickListener(new ViewOnClickListenerC19382d());
        if (this.f70922e == 0) {
            this.f70920c.setChecked(true);
        } else {
            this.f70921d.setChecked(true);
        }
        this.f70920c.setOnCheckedChangeListener(new C19383e());
        this.f70921d.setOnCheckedChangeListener(new C19384f());
        this.f70919b = new MainTabTitle(this);
        this.f70918a.getTitleLayout().addView(this.f70919b, new LinearLayout.LayoutParams(-2, -2));
        this.f70918a.getTitleView().setVisibility(8);
        this.f70919b.setTitle(getString(C8207R.string.public_settings));
        ActionView rightAction = this.f70918a.getRightAction();
        rightAction.setText(C8207R.string.comment_ok);
        rightAction.setTextColor(-16147969);
        rightAction.setVisibility(0);
        this.f70918a.setOnActionClickListener(this.f70926i);
        m76345c5();
    }

    /* renamed from: c5 */
    public final void m76345c5() {
        ((InterfaceC19019a) C32535s.m132430b().m135168c(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74822Q(C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid())).mo160392i(new C19385g());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.notice_session_model);
        this.f70922e = C22775j0.m91364c(this, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
        initView();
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
