package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.p217ui.VoiceInputFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p578fh.C33065c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceInputActivity extends BaseActivity2 {

    /* renamed from: c */
    public boolean f32910c = false;

    /* renamed from: d */
    public boolean f32911d = false;

    /* renamed from: e */
    public VoiceInputFragment.InterfaceC9849g f32912e = new C9841a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputActivity$a */
    public class C9841a implements VoiceInputFragment.InterfaceC9849g {
        public C9841a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: B */
        public void mo34557B() {
            VoiceInputActivity.this.f32910c = true;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: G0 */
        public void mo34559G0() {
            if (!VoiceInputActivity.this.f32910c || VoiceInputActivity.this.f32911d) {
                return;
            }
            EventBus.getDefault().post(new C33065c(true));
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: R1 */
        public void mo34562R1(Attachment attachment, String recognizeResult) {
            VoiceInputActivity.this.f32910c = false;
            VoiceInputActivity.this.f32911d = true;
            JSONObject jSONObject = new JSONObject();
            if (attachment != null) {
                try {
                    jSONObject.put("attachment", new JSONObject(C0133a.m636a().m107913D(attachment)));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (!TextUtils.isEmpty(recognizeResult)) {
                jSONObject.put("speechRecText", recognizeResult);
            }
            Intent intent = new Intent();
            intent.putExtra("result", jSONObject.toString());
            VoiceInputActivity.this.setResult(-1, intent);
            VoiceInputActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Y */
        public void mo34565Y() {
            VoiceInputActivity.this.f32910c = false;
            VoiceInputActivity.this.f32911d = false;
            VoiceInputActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: j1 */
        public void mo34566j1() {
            VoiceInputActivity.this.f32910c = false;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: v */
        public void mo34567v() {
            VoiceInputActivity.this.f32910c = false;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: I */
        public void mo34560I(boolean show) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Q1 */
        public void mo34561Q1(boolean remove) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: A */
        public void mo34556A() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: C */
        public void mo34558C() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S0 */
        public void mo34563S0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S1 */
        public void mo34564S1(int recordMode, File recordFile, String result, long soundLength) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_voice_input);
        VoiceInputFragment voiceInputFragment = new VoiceInputFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        bundle.putString("record_uuid", UUID.randomUUID().toString());
        voiceInputFragment.setArguments(bundle);
        voiceInputFragment.m37936E9(this.f32912e);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, voiceInputFragment).commitAllowingStateLoss();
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

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
