package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AudioRecordActivity extends BaseActivity implements RecordVoiceFragment.InterfaceC23926j, View.OnClickListener {

    /* renamed from: a */
    public RecordVoiceFragment f62612a;

    /* renamed from: e */
    public TextView f62616e;

    /* renamed from: f */
    public View f62617f;

    /* renamed from: g */
    public int f62618g;

    /* renamed from: h */
    public String f62619h;

    /* renamed from: i */
    public float f62620i;

    /* renamed from: j */
    public float f62621j;

    /* renamed from: m */
    public boolean f62624m;

    /* renamed from: n */
    public int f62625n;

    /* renamed from: b */
    public boolean f62613b = false;

    /* renamed from: c */
    public boolean f62614c = false;

    /* renamed from: d */
    public boolean f62615d = false;

    /* renamed from: k */
    public float f62622k = 0.0f;

    /* renamed from: l */
    public float f62623l = 0.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AudioRecordActivity$a */
    public class ViewOnTouchListenerC17452a implements View.OnTouchListener {
        public ViewOnTouchListenerC17452a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent event) {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float x11 = event.getX();
                        float y11 = event.getY();
                        AudioRecordActivity audioRecordActivity = AudioRecordActivity.this;
                        float f11 = audioRecordActivity.f62623l;
                        if (Math.abs(x11 - audioRecordActivity.f62620i) >= 5.0f || Math.abs(y11 - AudioRecordActivity.this.f62621j) >= 5.0f) {
                            AudioRecordActivity.this.f62624m = true;
                        } else {
                            AudioRecordActivity.this.f62624m = false;
                        }
                        AudioRecordActivity audioRecordActivity2 = AudioRecordActivity.this;
                        audioRecordActivity2.f62622k = x11;
                        audioRecordActivity2.f62623l = y11;
                    }
                } else if (!AudioRecordActivity.this.f62624m) {
                    AudioRecordActivity.this.m68001c5();
                }
            } else {
                AudioRecordActivity.this.f62622k = event.getX();
                AudioRecordActivity.this.f62623l = event.getY();
                AudioRecordActivity audioRecordActivity3 = AudioRecordActivity.this;
                audioRecordActivity3.f62620i = audioRecordActivity3.f62622k;
                AudioRecordActivity audioRecordActivity4 = AudioRecordActivity.this;
                audioRecordActivity4.f62621j = audioRecordActivity4.f62623l;
                AudioRecordActivity.this.f62624m = false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AudioRecordActivity$b */
    public class C17453b implements RecordVoiceFragment.InterfaceC23927k {
        public C17453b() {
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23927k
        public void onClose() {
            AudioRecordActivity.this.m68001c5();
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        this.f62613b = true;
        this.f62614c = false;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Y */
    public void mo29777Y() {
        this.f62613b = false;
        this.f62615d = false;
        setResult(0);
        finish();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: j1 */
    public void mo29785j1() {
        this.f62613b = false;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        this.f62613b = false;
        this.f62615d = false;
        this.f62616e.setVisibility(8);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: w2 */
    public void mo29803w2() {
        this.f62614c = true;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        this.f62613b = false;
        this.f62615d = false;
        this.f62616e.setVisibility(8);
        Intent intent = new Intent();
        intent.putExtra("attachment", attachment);
        setResult(-1, intent);
        finish();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        this.f62616e.setVisibility(0);
        this.f62615d = true;
    }

    /* renamed from: c5 */
    public void m68001c5() {
        if (this.f62618g == 1) {
            if (this.f62615d) {
                return;
            }
        } else if (this.f62613b || this.f62615d) {
            return;
        }
        if (C23913a.m97492h0() != null && (C23913a.m97492h0().m97565n0() == 4 || C23913a.m97492h0().m97565n0() == 1)) {
            C23913a.m97492h0().m97539X();
        }
        setResult(0);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (this.f62618g == 0) {
            C23913a.m97466G0(this.f62619h);
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f62618g == 1) {
            if (this.f62615d) {
                return;
            }
        } else if (this.f62613b || this.f62615d) {
            return;
        }
        if (C23913a.m97492h0() != null && (C23913a.m97492h0().m97565n0() == 4 || C23913a.m97492h0().m97565n0() == 1)) {
            C23913a.m97492h0().m97539X();
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_record_voice);
        TextView textView = (TextView) findViewById(C8207R.id.tvUploading);
        this.f62616e = textView;
        textView.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.rl_container);
        this.f62617f = viewFindViewById;
        viewFindViewById.setOnTouchListener(new ViewOnTouchListenerC17452a());
        this.f62612a = new RecordVoiceFragment();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f62618g = extras.getInt("audioType");
            this.f62625n = extras.getInt("recordFileType", 0);
            this.f62619h = extras.getString("record_uuid");
            if (this.f62618g == 4) {
                this.f62612a.m97604q9(true);
            }
            extras.putBoolean("isShowClear", true);
        }
        this.f62612a.setArguments(extras);
        this.f62612a.m97603p9(this);
        this.f62612a.m97606s9(new C17453b());
        this.f62613b = false;
        this.f62614c = false;
        this.f62615d = false;
        getSupportFragmentManager().beginTransaction().add(C8207R.id.rl_fragment, this.f62612a).commitAllowingStateLoss();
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
        if (C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97522H0();
        }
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

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Q1 */
    public void mo29772Q1(boolean remove) {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: A */
    public void mo29745A() {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: G0 */
    public void mo29756G0() {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: S0 */
    public void mo29775S0() {
    }
}
