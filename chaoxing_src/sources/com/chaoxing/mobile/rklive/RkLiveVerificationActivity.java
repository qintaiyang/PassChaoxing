package com.chaoxing.mobile.rklive;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.rklive.RkLivePasswordView;
import com.chaoxing.mobile.rklive.bean.response.LivePwd;
import com.chaoxing.mobile.rklive.viewmodel.RkLiveVerificationViewModel;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkLiveVerificationActivity extends BaseActivity {

    /* renamed from: i */
    public static final String f79986i = "params";

    /* renamed from: a */
    public CToolbar f79987a;

    /* renamed from: b */
    public RoundedImageView f79988b;

    /* renamed from: c */
    public TextView f79989c;

    /* renamed from: d */
    public TextView f79990d;

    /* renamed from: e */
    public TextView f79991e;

    /* renamed from: f */
    public RkLivePasswordView f79992f;

    /* renamed from: g */
    public TextView f79993g;

    /* renamed from: h */
    public RkLiveVerificationViewModel f79994h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C21658a();
        private LiveParams liveParams;
        private String title;
        private int type;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.rklive.RkLiveVerificationActivity$Params$a */
        public class C21658a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.type = in2.readInt();
            this.liveParams = (LiveParams) in2.readParcelable(LiveParams.class.getClassLoader());
            this.title = in2.readString();
        }

        public LiveParams getLiveParams() {
            return this.liveParams;
        }

        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.type;
        }

        public void setLiveParams(LiveParams liveParams) {
            this.liveParams = liveParams;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setType(int type) {
            this.type = type;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.type);
            dest.writeParcelable(this.liveParams, flags);
            dest.writeString(this.title);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLiveVerificationActivity$a */
    public class C21659a implements RkLivePasswordView.InterfaceC21636b {
        public C21659a() {
        }

        @Override // com.chaoxing.mobile.rklive.RkLivePasswordView.InterfaceC21636b
        /* renamed from: a */
        public void mo85623a() {
            RkLiveVerificationActivity.this.f79994h.m86105m(!RkLiveVerificationActivity.this.f79994h.m86103k());
            RkLiveVerificationActivity.this.f79992f.m85619d(RkLiveVerificationActivity.this.f79994h.m86103k());
        }

        @Override // com.chaoxing.mobile.rklive.RkLivePasswordView.InterfaceC21636b
        /* renamed from: b */
        public void mo85624b(CharSequence s11) {
            if (s11.length() == 0) {
                RkLiveVerificationActivity.this.f79994h.m86105m(false);
                RkLiveVerificationActivity.this.f79992f.m85619d(RkLiveVerificationActivity.this.f79994h.m86103k());
                RkLiveVerificationActivity.this.f79993g.setBackground(RkLiveVerificationActivity.this.getResources().getDrawable(C8207R.drawable.bg_live_password_confirm_not_input));
                return;
            }
            RkLiveVerificationActivity.this.f79993g.setBackground(RkLiveVerificationActivity.this.getResources().getDrawable(C8207R.drawable.bg_live_password_confirm));
        }
    }

    /* renamed from: g5 */
    private void m85809g5() {
        this.f79994h.m86096d().observe(this, new Observer() { // from class: com.chaoxing.mobile.rklive.n1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RkLiveVerificationActivity.m85803T4(this.f80210a, (LivePwd) obj);
            }
        });
    }

    private void init() {
        this.f79987a.setTitle(this.f79994h.m86101i());
        if (C26117w.m106865q(this.f79994h.m86100h().getLiveParams().getCoverImgUrl())) {
            this.f79988b.setVisibility(8);
        } else {
            this.f79988b.setVisibility(0);
            C26119y.m106940p(this, this.f79994h.m86100h().getLiveParams().getCoverImgUrl(), this.f79988b);
        }
        this.f79989c.setText(this.f79994h.m86100h().getTitle());
        this.f79990d.setText(this.f79994h.m86102j());
        if (C26117w.m106865q(this.f79994h.m86100h().getLiveParams().getYgDate())) {
            this.f79991e.setVisibility(8);
        } else {
            this.f79991e.setVisibility(0);
            this.f79991e.setText(this.f79994h.m86099g());
        }
        this.f79992f.m85620f(C8207R.drawable.bg_live_password_not_input).m85621g(8).m85622h(8);
    }

    private void initView() {
        this.f79987a = (CToolbar) findViewById(C8207R.id.tool_bar);
        this.f79988b = (RoundedImageView) findViewById(C8207R.id.cover);
        this.f79989c = (TextView) findViewById(C8207R.id.title);
        this.f79990d = (TextView) findViewById(C8207R.id.username);
        this.f79991e = (TextView) findViewById(C8207R.id.notice_time);
        this.f79992f = (RkLivePasswordView) findViewById(C8207R.id.password_view);
        this.f79993g = (TextView) findViewById(C8207R.id.confirm);
        this.f79987a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.rklive.l1
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                RkLiveVerificationActivity.m85804U4(this.f80202a, cToolbar, view);
            }
        });
        this.f79992f.setOnLivePasswordListener(new C21659a());
        this.f79993g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.rklive.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RkLiveVerificationActivity.m85805W4(this.f80206a, view);
            }
        });
    }

    /* renamed from: c5 */
    public final void m85810c5(LiveParams params, String title) {
        Intent intent = new Intent(this, (Class<?>) RkLivePlayActivity.class);
        intent.putExtra(RkBaseLiveActivity.f79814h, params);
        intent.putExtra("title", title);
        startActivity(intent);
    }

    /* renamed from: e5 */
    public final void m85811e5(LiveParams params, String title) {
        Intent intent = new Intent(this, (Class<?>) RkLiveReplayActivity.class);
        intent.putExtra(RkBaseLiveActivity.f79814h, params);
        intent.putExtra("title", title);
        startActivity(intent);
    }

    /* renamed from: f5 */
    public final void m85812f5() {
        if (this.f79994h.m86100h().getType() == 0) {
            m85810c5(this.f79994h.m86100h().getLiveParams(), this.f79994h.m86100h().getTitle());
        } else {
            m85811e5(this.f79994h.m86100h().getLiveParams(), this.f79994h.m86100h().getTitle());
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m85803T4(RkLiveVerificationActivity rkLiveVerificationActivity, LivePwd livePwd) {
        rkLiveVerificationActivity.getClass();
        if (livePwd == null) {
            return;
        }
        if (livePwd.isValidate()) {
            rkLiveVerificationActivity.f79992f.m85620f(C8207R.drawable.bg_live_password_not_input).m85622h(8);
            rkLiveVerificationActivity.m85812f5();
            rkLiveVerificationActivity.finish();
            return;
        }
        rkLiveVerificationActivity.f79992f.m85620f(C8207R.drawable.bg_live_password_input_error).m85622h(0);
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m85804U4(RkLiveVerificationActivity rkLiveVerificationActivity, CToolbar cToolbar, View view) {
        rkLiveVerificationActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            rkLiveVerificationActivity.finish();
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m85805W4(RkLiveVerificationActivity rkLiveVerificationActivity, View view) {
        rkLiveVerificationActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        rkLiveVerificationActivity.f79994h.m86095c(rkLiveVerificationActivity.f79992f.getPassword().toString());
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Params params;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_rklive_verification);
        this.f79994h = (RkLiveVerificationViewModel) new ViewModelProvider(this).get(RkLiveVerificationViewModel.class);
        if (getIntent() != null) {
            params = (Params) getIntent().getParcelableExtra("params");
        } else {
            params = null;
        }
        this.f79994h.m86104l(params);
        initView();
        init();
        m85809g5();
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
