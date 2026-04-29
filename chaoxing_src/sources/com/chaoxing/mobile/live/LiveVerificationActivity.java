package com.chaoxing.mobile.live;

import android.app.Activity;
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
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LivePasswordView;
import com.chaoxing.mobile.live.bean.response.LivePwd;
import com.chaoxing.mobile.live.viewmodel.LiveVerificationViewModel;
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
public class LiveVerificationActivity extends BaseActivity {

    /* renamed from: i */
    public static final String f59224i = "params";

    /* renamed from: a */
    public CToolbar f59225a;

    /* renamed from: b */
    public RoundedImageView f59226b;

    /* renamed from: c */
    public TextView f59227c;

    /* renamed from: d */
    public TextView f59228d;

    /* renamed from: e */
    public TextView f59229e;

    /* renamed from: f */
    public LivePasswordView f59230f;

    /* renamed from: g */
    public TextView f59231g;

    /* renamed from: h */
    public LiveVerificationViewModel f59232h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C16586a();
        private boolean isStartFromFloatView;
        private LiveParams liveParams;
        private String liveParamsStr;
        private String method;
        private String subTitle;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LiveVerificationActivity$Params$a */
        public class C16586a implements Parcelable.Creator<Params> {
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
            this.method = in2.readString();
            this.liveParamsStr = in2.readString();
            this.liveParams = (LiveParams) in2.readParcelable(LiveParams.class.getClassLoader());
            this.subTitle = in2.readString();
            this.isStartFromFloatView = in2.readByte() != 0;
        }

        public LiveParams getLiveParams() {
            return this.liveParams;
        }

        public String getLiveParamsStr() {
            return this.liveParamsStr;
        }

        public String getMethod() {
            return this.method;
        }

        public String getSubTitle() {
            return this.subTitle;
        }

        public boolean isStartFromFloatView() {
            return this.isStartFromFloatView;
        }

        public void setLiveParams(LiveParams liveParams) {
            this.liveParams = liveParams;
        }

        public void setLiveParamsStr(String liveParamsStr) {
            this.liveParamsStr = liveParamsStr;
        }

        public void setMethod(String method) {
            this.method = method;
        }

        public void setStartFromFloatView(boolean startFromFloatView) {
            this.isStartFromFloatView = startFromFloatView;
        }

        public void setSubTitle(String subTitle) {
            this.subTitle = subTitle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.method);
            parcel.writeString(this.liveParamsStr);
            parcel.writeParcelable(this.liveParams, i11);
            parcel.writeString(this.subTitle);
            parcel.writeByte(this.isStartFromFloatView ? (byte) 1 : (byte) 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveVerificationActivity$a */
    public class C16587a implements LivePasswordView.InterfaceC16476b {
        public C16587a() {
        }

        @Override // com.chaoxing.mobile.live.LivePasswordView.InterfaceC16476b
        /* renamed from: a */
        public void mo63809a() {
            LiveVerificationActivity.this.f59232h.m64825m(!LiveVerificationActivity.this.f59232h.m64823k());
            LiveVerificationActivity.this.f59230f.m63805d(LiveVerificationActivity.this.f59232h.m64823k());
        }

        @Override // com.chaoxing.mobile.live.LivePasswordView.InterfaceC16476b
        /* renamed from: b */
        public void mo63810b(CharSequence s11) {
            if (s11.length() == 0) {
                LiveVerificationActivity.this.f59232h.m64825m(false);
                LiveVerificationActivity.this.f59230f.m63805d(LiveVerificationActivity.this.f59232h.m64823k());
                LiveVerificationActivity.this.f59231g.setBackground(LiveVerificationActivity.this.getResources().getDrawable(C8207R.drawable.bg_live_password_confirm_not_input));
                return;
            }
            LiveVerificationActivity.this.f59231g.setBackground(LiveVerificationActivity.this.getResources().getDrawable(C8207R.drawable.bg_live_password_confirm));
        }
    }

    /* renamed from: e5 */
    private void m64493e5() {
        this.f59232h.m64816d().observe(this, new Observer() { // from class: com.chaoxing.mobile.live.m3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LiveVerificationActivity.m64487T4(this.f59429a, (LivePwd) obj);
            }
        });
    }

    private void init() {
        this.f59225a.setTitle(this.f59232h.m64821i());
        if (C26117w.m106865q(this.f59232h.m64820h().getLiveParams().getCoverImgUrl())) {
            this.f59226b.setVisibility(8);
        } else {
            this.f59226b.setVisibility(0);
            C26119y.m106940p(this, this.f59232h.m64820h().getLiveParams().getCoverImgUrl(), this.f59226b);
        }
        this.f59227c.setText(this.f59232h.m64820h().getSubTitle());
        this.f59228d.setText(this.f59232h.m64822j());
        if (C26117w.m106865q(this.f59232h.m64820h().getLiveParams().getYgDate())) {
            this.f59229e.setVisibility(8);
        } else {
            this.f59229e.setVisibility(0);
            this.f59229e.setText(this.f59232h.m64819g());
        }
        this.f59230f.m63806f(C8207R.drawable.bg_live_password_not_input).m63807g(8).m63808h(8);
    }

    private void initView() {
        this.f59225a = (CToolbar) findViewById(C8207R.id.tool_bar);
        this.f59226b = (RoundedImageView) findViewById(C8207R.id.cover);
        this.f59227c = (TextView) findViewById(C8207R.id.title);
        this.f59228d = (TextView) findViewById(C8207R.id.username);
        this.f59229e = (TextView) findViewById(C8207R.id.notice_time);
        this.f59230f = (LivePasswordView) findViewById(C8207R.id.password_view);
        this.f59231g = (TextView) findViewById(C8207R.id.confirm);
        this.f59225a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.live.k3
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                LiveVerificationActivity.m64489W4(this.f59419a, cToolbar, view);
            }
        });
        this.f59230f.setOnLivePasswordListener(new C16587a());
        this.f59231g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.live.l3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveVerificationActivity.m64488U4(this.f59424a, view);
            }
        });
    }

    /* renamed from: c5 */
    public final void m64494c5() {
        Intent intent = new Intent(this, (Class<?>) LaunchLiveActivity.class);
        intent.putExtra("method", this.f59232h.m64820h().getMethod());
        intent.putExtra("liveParamsStr", this.f59232h.m64820h().getLiveParamsStr());
        intent.putExtra("liveParams", this.f59232h.m64820h().getLiveParams());
        intent.putExtra("subTitle", this.f59232h.m64820h().getSubTitle());
        intent.putExtra("isStartFromFloatView", this.f59232h.m64820h().isStartFromFloatView());
        if (!this.f59232h.m64820h().isStartFromFloatView()) {
            startActivity(intent);
            return;
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            intent.addFlags(131072);
            activityM30980n.startActivity(intent);
        } else {
            intent.addFlags(131072);
            intent.addFlags(268435456);
            C8104e.m30969l().m30979m().startActivity(intent);
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m64487T4(LiveVerificationActivity liveVerificationActivity, LivePwd livePwd) {
        liveVerificationActivity.getClass();
        if (livePwd == null) {
            return;
        }
        if (livePwd.isValidate()) {
            liveVerificationActivity.f59230f.m63806f(C8207R.drawable.bg_live_password_not_input).m63808h(8);
            liveVerificationActivity.m64494c5();
            liveVerificationActivity.finish();
            return;
        }
        liveVerificationActivity.f59230f.m63806f(C8207R.drawable.bg_live_password_input_error).m63808h(0);
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m64488U4(LiveVerificationActivity liveVerificationActivity, View view) {
        liveVerificationActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        liveVerificationActivity.f59232h.m64815c(liveVerificationActivity.f59230f.getPassword().toString());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m64489W4(LiveVerificationActivity liveVerificationActivity, CToolbar cToolbar, View view) {
        liveVerificationActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            liveVerificationActivity.finish();
        }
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
        setContentView(C8207R.layout.activity_live_verification);
        this.f59232h = (LiveVerificationViewModel) new ViewModelProvider(this).get(LiveVerificationViewModel.class);
        if (getIntent() != null) {
            params = (Params) getIntent().getParcelableExtra("params");
        } else {
            params = null;
        }
        this.f59232h.m64824l(params);
        initView();
        init();
        m64493e5();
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
