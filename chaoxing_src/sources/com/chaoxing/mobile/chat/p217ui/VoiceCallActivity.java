package com.chaoxing.mobile.chat.p217ui;

import android.R;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.CallManager;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ga.C33328b;
import ie.C33960f;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1018vj.C40759a;
import p20.C38876c;
import p514df.C32538a;
import p514df.C32551g0;
import p514df.C32579u0;
import p514df.C32583w0;
import p514df.C32585x0;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceCallActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: x */
    public static final String f32886x = "VoiceCallActivity";

    /* renamed from: a */
    public LinearLayout f32887a;

    /* renamed from: b */
    public LinearLayout f32888b;

    /* renamed from: c */
    public ViewGroup f32889c;

    /* renamed from: d */
    public ImageView f32890d;

    /* renamed from: e */
    public ImageView f32891e;

    /* renamed from: f */
    public ImageView f32892f;

    /* renamed from: g */
    public ImageView f32893g;

    /* renamed from: h */
    public ImageView f32894h;

    /* renamed from: i */
    public ImageView f32895i;

    /* renamed from: j */
    public RelativeLayout f32896j;

    /* renamed from: k */
    public CircleImageView f32897k;

    /* renamed from: l */
    public ImageView f32898l;

    /* renamed from: m */
    public TextView f32899m;

    /* renamed from: n */
    public TextView f32900n;

    /* renamed from: o */
    public TextView f32901o;

    /* renamed from: p */
    public VoiceCallManager f32902p;

    /* renamed from: r */
    public TextView f32904r;

    /* renamed from: s */
    public TextView f32905s;

    /* renamed from: t */
    public AudioManager f32906t;

    /* renamed from: u */
    public C38876c f32907u;

    /* renamed from: q */
    public Handler f32903q = new Handler();

    /* renamed from: v */
    public boolean f32908v = true;

    /* renamed from: w */
    public boolean f32909w = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceCallActivity$a */
    public class RunnableC9839a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9839a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(800L);
            VoiceCallActivity.this.findViewById(C8207R.id.root_layout).startAnimation(alphaAnimation);
            VoiceCallActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceCallActivity$b */
    public class RunnableC9840b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9840b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(VoiceCallActivity.this)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (!VoiceCallActivity.this.f32908v) {
                VoiceCallActivity.this.f32909w = true;
            } else {
                VoiceCallActivity.this.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private void initData() {
        String strM32861P = this.f32902p.m32861P();
        String strM32857N = this.f32902p.m32857N();
        if (!TextUtils.isEmpty(strM32861P)) {
            this.f32900n.setText(strM32861P);
            if (TextUtils.isEmpty(strM32857N)) {
                return;
            }
            C26119y.m106942q(this, strM32857N, this.f32897k, C8207R.drawable.default_avatar);
            return;
        }
        C6335d.m22919d().m23008u().mo22954v("CAll error ;name is null");
        try {
            ((NotificationManager) getSystemService("notification")).cancelAll();
            VoiceCallManager voiceCallManager = this.f32902p;
            if (voiceCallManager != null) {
                voiceCallManager.m32843F();
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22954v("CAll error ;e = " + e11.toString());
        }
        finish();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void acceptedCallingStatus(C32579u0 event) {
        if (this.f32902p.m32552c() || !this.f32902p.m32876g0()) {
            return;
        }
        this.f32902p.m32865R();
        m37905e5();
    }

    /* renamed from: b5 */
    public final void m37903b5() {
        this.f32903q.postDelayed(new RunnableC9839a(), 200L);
    }

    /* renamed from: c5 */
    public final void m37904c5() {
        this.f32902p.m32883o0(getApplicationContext());
        if (!C33328b.m135101a(this)) {
            new AlertDialog.Builder(this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.k4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    VoiceCallActivity.m37899U4(this.f33147a, dialogInterface, i11);
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
        } else {
            this.f32902p.m32837B();
            finish();
        }
    }

    /* renamed from: e5 */
    public final void m37905e5() {
        if (this.f32902p.m32876g0()) {
            this.f32894h.setImageResource(C8207R.drawable.icon_speaker_on);
            this.f32895i.setImageResource(C8207R.drawable.icon_speaker_on);
        } else {
            this.f32894h.setImageResource(C8207R.drawable.icon_speaker_normal);
            this.f32895i.setImageResource(C8207R.drawable.icon_speaker_normal);
        }
    }

    /* renamed from: f5 */
    public final void m37906f5() {
        if (this.f32902p.m32877h0()) {
            this.f32893g.setImageResource(C8207R.drawable.icon_mute_on);
        } else {
            this.f32893g.setImageResource(C8207R.drawable.icon_mute_normal);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateCallHint(C32551g0 event) {
        this.f32905s.setVisibility(event.m132454b());
        if (event.m132454b() == 0) {
            this.f32905s.setText(event.m132453a());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateCallTime(C32538a event) {
        this.f32901o.setText(event != null ? event.m132437a() : this.f32902p.m32850J());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateCallingStatus(C32585x0 event) {
        if (event == null) {
            return;
        }
        m37907g5(event.f125939a);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m37898T4(VoiceCallActivity voiceCallActivity, Boolean bool) {
        voiceCallActivity.getClass();
        if (bool.booleanValue()) {
            voiceCallActivity.updateCallTime(null);
            voiceCallActivity.f32902p.m32886r0();
            voiceCallActivity.m37906f5();
            voiceCallActivity.m37905e5();
            voiceCallActivity.initData();
            voiceCallActivity.m37907g5(voiceCallActivity.f32902p.m32551b());
            return;
        }
        C6518a.m23605j(voiceCallActivity, C25727R.string.public_permission_record_audio).m23623s();
        voiceCallActivity.finish();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m37899U4(VoiceCallActivity voiceCallActivity, DialogInterface dialogInterface, int i11) {
        voiceCallActivity.getClass();
        voiceCallActivity.startActivityForResult(C33328b.m135102b(voiceCallActivity), C40759a.f148427c);
    }

    /* renamed from: a5 */
    public static View m37902a5(Activity context) {
        return ((ViewGroup) context.findViewById(R.id.content)).getChildAt(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m37907g5(CallManager.CallingState callingState) {
        C6335d.m22919d().m23008u().mo22909i(f32886x, "updateView = " + callingState);
        if (!CallManager.CallingState.CONNECTING.equals(callingState) && !CallManager.CallingState.CONNECTED.equals(callingState) && !CallManager.CallingState.NORMAL.equals(callingState)) {
            if (CallManager.CallingState.IN_CALL.equals(callingState)) {
                this.f32887a.setVisibility(8);
                this.f32888b.setVisibility(0);
                this.f32898l.setVisibility(0);
                this.f32896j.setVisibility(0);
                this.f32889c.setVisibility(8);
                this.f32899m.setVisibility(8);
                this.f32904r.setText("挂断");
                this.f32901o.setVisibility(0);
                setVolumeControlStream(0);
                return;
            }
            if (!CallManager.CallingState.UNANSWERED.equals(callingState)) {
                CallManager.CallingState callingState2 = CallManager.CallingState.OFFLINE;
                if (!callingState2.equals(callingState) && !CallManager.CallingState.NORESPONSE.equals(callingState)) {
                    if (CallManager.CallingState.REFUESD.equals(callingState)) {
                        C6518a.m23606k(this, "已拒绝,通话结束").m23623s();
                        return;
                    }
                    if (CallManager.CallingState.BEREFUESD.equals(callingState)) {
                        if (!this.f32902p.m32552c()) {
                            C6518a.m23606k(this, "对方拒绝了你的语音聊天邀请").m23623s();
                            return;
                        } else {
                            C6518a.m23606k(this, "对方已挂断").m23623s();
                            return;
                        }
                    }
                    if (!CallManager.CallingState.DISCONNNECTED.equals(callingState) && !CallManager.CallingState.ERROR.equals(callingState)) {
                        if (CallManager.CallingState.FINISH.equals(callingState)) {
                            m37903b5();
                            return;
                        }
                        if (CallManager.CallingState.CANCED.equals(callingState)) {
                            if (!this.f32902p.m32552c()) {
                                this.f32899m.setText(C8207R.string.have_connected_with);
                                C6518a.m23606k(this, "聊天已取消").m23623s();
                                return;
                            }
                            return;
                        }
                        if (!CallManager.CallingState.BUSY.equals(callingState)) {
                            if (callingState2.equals(callingState)) {
                                C6518a.m23606k(this, "通话已中断").m23623s();
                                return;
                            } else {
                                if (CallManager.CallingState.ANSWERING.equals(callingState)) {
                                    this.f32892f.setClickable(false);
                                    this.f32892f.setImageResource(C8207R.drawable.icon_answer_g1);
                                    this.f32899m.setText(getString(C8207R.string.voice_call_answering));
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    C6518a.m23606k(this, "通话结束").m23623s();
                    return;
                }
            }
            C6518a.m23606k(this, "聊天已取消").m23623s();
            return;
        }
        if (!this.f32902p.m32552c()) {
            this.f32887a.setVisibility(8);
            this.f32888b.setVisibility(0);
            this.f32898l.setVisibility(0);
            this.f32896j.setVisibility(8);
            this.f32899m.setText(C8207R.string.have_connected_with);
            return;
        }
        this.f32887a.setVisibility(0);
        this.f32888b.setVisibility(8);
        this.f32898l.setVisibility(0);
        this.f32896j.setVisibility(8);
        this.f32899m.setText(C8207R.string.have_connected_with_not);
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return getResources().getColor(C8207R.color.voice_call_bg_color);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 63222) {
            this.f32903q.postDelayed(new RunnableC9840b(), 500L);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalStateException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_refuse_call) {
            C6784m.m24770f(this.f32898l, false);
            this.f32902p.m32894y0();
            VoiceCallManager.m32809D0();
        } else if (id2 == C8207R.id.btn_answer_call) {
            if (!C33960f.m137136l(this)) {
                C6518a.m23605j(this, C8207R.string.net_connection_closed_message).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            this.f32902p.m32895z();
        } else if (id2 == C8207R.id.btn_hangup_call) {
            C6784m.m24770f(this.f32898l, false);
            C6784m.m24770f(this.f32890d, false);
            this.f32902p.m32867S();
            VoiceCallManager.m32812L(this).m32849I0();
            VoiceCallManager.m32809D0();
        } else if (id2 == C8207R.id.iv_mute) {
            this.f32902p.m32866R0();
            m37906f5();
        } else if (id2 != C8207R.id.iv_handsfree && id2 != C8207R.id.iv_handsfree2) {
            if (id2 == C8207R.id.iv_shrink) {
                m37904c5();
            }
        } else {
            this.f32902p.m32865R();
            m37905e5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        setContentView(C8207R.layout.activity_voice_call);
        this.f32906t = (AudioManager) getSystemService("audio");
        this.f32887a = (LinearLayout) findViewById(C8207R.id.ll_coming_call);
        this.f32888b = (LinearLayout) findViewById(C8207R.id.ll_hangup_call);
        this.f32889c = (ViewGroup) findViewById(C8207R.id.vg_handsfree2);
        this.f32891e = (ImageView) findViewById(C8207R.id.btn_refuse_call);
        this.f32892f = (ImageView) findViewById(C8207R.id.btn_answer_call);
        this.f32890d = (ImageView) findViewById(C8207R.id.btn_hangup_call);
        this.f32904r = (TextView) findViewById(C8207R.id.tvHangup);
        this.f32893g = (ImageView) findViewById(C8207R.id.iv_mute);
        this.f32894h = (ImageView) findViewById(C8207R.id.iv_handsfree);
        this.f32895i = (ImageView) findViewById(C8207R.id.iv_handsfree2);
        this.f32899m = (TextView) findViewById(C8207R.id.tv_call_state);
        this.f32900n = (TextView) findViewById(C8207R.id.tv_nick);
        this.f32901o = (TextView) findViewById(C8207R.id.chronometer);
        this.f32896j = (RelativeLayout) findViewById(C8207R.id.ll_voice_control);
        this.f32897k = (CircleImageView) findViewById(C8207R.id.swing_card);
        this.f32898l = (ImageView) findViewById(C8207R.id.iv_shrink);
        this.f32905s = (TextView) findViewById(C8207R.id.tv_call_hint);
        this.f32891e.setOnClickListener(this);
        this.f32892f.setOnClickListener(this);
        this.f32890d.setOnClickListener(this);
        this.f32893g.setOnClickListener(this);
        this.f32894h.setOnClickListener(this);
        this.f32895i.setOnClickListener(this);
        this.f32898l.setOnClickListener(this);
        getWindow().addFlags(6815872);
        this.f32907u = new C38876c(this);
        this.f32902p = VoiceCallManager.m32812L(getApplication());
        setVolumeControlStream(3);
        initData();
        this.f32907u.m158743q("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.j4
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                VoiceCallActivity.m37898T4(this.f33124a, (Boolean) obj);
            }
        });
        EventBus.getDefault().register(this);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        int i11;
        NBSActionInstrumentation.onKeyDownAction(keyCode);
        if (keyCode == 4) {
            moveTaskToBack(true);
            return true;
        }
        if (keyCode != 24 && keyCode != 25) {
            return super.onKeyDown(keyCode, event);
        }
        if (this.f32902p.m32551b() == CallManager.CallingState.IN_CALL) {
            i11 = 0;
        } else {
            i11 = 3;
        }
        if (keyCode == 24) {
            this.f32906t.adjustStreamVolume(i11, 1, 5);
        } else if (keyCode == 25) {
            this.f32906t.adjustStreamVolume(i11, -1, 5);
        }
        return true;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f32908v = false;
        try {
            CallManager.CallingState callingStateM32551b = this.f32902p.m32551b();
            if (callingStateM32551b == CallManager.CallingState.IN_CALL || callingStateM32551b == CallManager.CallingState.CONNECTING || callingStateM32551b == CallManager.CallingState.NORMAL || callingStateM32551b == CallManager.CallingState.ANSWERING) {
                C6335d.m22919d().m23008u().mo22905d(f32886x, "onPause callingState->" + callingStateM32551b);
                this.f32902p.m32883o0(getApplicationContext());
                if (C33328b.m135101a(this)) {
                    this.f32902p.m32837B();
                }
            }
        } catch (Exception unused) {
        }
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
        this.f32908v = true;
        if (this.f32909w) {
            this.f32909w = false;
            if (C33328b.m135101a(this)) {
                this.f32902p.m32837B();
            }
            finish();
        } else {
            this.f32902p.m32838B0();
        }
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshVoiceCallView(C32583w0 event) {
        initData();
    }
}
