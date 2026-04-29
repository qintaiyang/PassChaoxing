package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libspeechrecognizer.C8176R;
import com.chaoxing.libspeechrecognizer.C8186j;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.widget.RecordTextView;
import com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10255v0;
import com.chaoxing.mobile.chat.widget.VoiceLevelView;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.record.manager.C23913a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32605c;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1154ze.C41926a;
import p1154ze.C41927b;
import p1154ze.C41929d;
import p1154ze.C41930e;
import p578fh.C33065c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceInputFragment extends BaseFragment implements View.OnClickListener, C23913a.s, C23913a.p {

    /* renamed from: C */
    public static final int f32918C = 101;

    /* renamed from: D */
    public static final String f32919D = "VoiceInputFragment";

    /* renamed from: E */
    public static final int f32920E = 118;

    /* renamed from: e */
    public FragmentActivity f32923e;

    /* renamed from: f */
    public InterfaceC9849g f32924f;

    /* renamed from: g */
    public View f32925g;

    /* renamed from: h */
    public View f32926h;

    /* renamed from: i */
    public TextView f32927i;

    /* renamed from: j */
    public TextView f32928j;

    /* renamed from: k */
    public TextView f32929k;

    /* renamed from: l */
    public TextView f32930l;

    /* renamed from: m */
    public TextView f32931m;

    /* renamed from: n */
    public TextView f32932n;

    /* renamed from: o */
    public View f32933o;

    /* renamed from: p */
    public VoiceLevelView f32934p;

    /* renamed from: q */
    public ImageView f32935q;

    /* renamed from: r */
    public RecordTextView f32936r;

    /* renamed from: s */
    public View f32937s;

    /* renamed from: t */
    public int f32938t;

    /* renamed from: u */
    public String f32939u;

    /* renamed from: v */
    public int f32940v;

    /* renamed from: z */
    public long f32944z;

    /* renamed from: w */
    public boolean f32941w = false;

    /* renamed from: x */
    public SimpleDateFormat f32942x = new SimpleDateFormat("H:mm:ss");

    /* renamed from: y */
    public Handler f32943y = new Handler();

    /* renamed from: A */
    public StringBuilder f32921A = new StringBuilder();

    /* renamed from: B */
    public boolean f32922B = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputFragment$a */
    public class C9843a implements C41926a.a {
        public C9843a() {
        }

        @Override // p1154ze.C41926a.a
        /* renamed from: a */
        public void mo34343a(String text, boolean isEnd) {
            C6335d.m22919d().mo22909i(VoiceInputFragment.f32919D, isEnd + " = onRecognizeText..." + text);
            VoiceInputFragment.this.f32921A = new StringBuilder(text);
            VoiceInputFragment.this.m37940L9(isEnd ^ true);
        }

        @Override // p1154ze.C41926a.a
        /* renamed from: b */
        public void mo34344b(int code, String reason) {
            C6335d.m22919d().m23008u().mo22909i(VoiceInputFragment.f32919D, code + "onRecognizeError..." + reason);
            C41929d.f152254e = C41929d.f152254e + 1;
            VoiceInputFragment.m37915J9();
        }

        @Override // p1154ze.C41926a.a
        /* renamed from: c */
        public void mo34345c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputFragment$b */
    public class C9844b implements ViewOnClickListenerC10255v0.a {
        public C9844b() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10255v0.a
        /* renamed from: a */
        public void mo37945a(int mode) {
            VoiceInputFragment.this.f32938t = mode;
            if (VoiceInputFragment.this.f32940v == 1) {
                C22775j0.m91369h(VoiceInputFragment.this.getContext(), "voice_input_mode_reply", mode);
            } else {
                C22775j0.m91369h(VoiceInputFragment.this.getContext(), "voice_input_mode", mode);
            }
            VoiceInputFragment.this.m37941M9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputFragment$c */
    public class C9845c implements C23913a.r {
        public C9845c() {
        }

        @Override // com.chaoxing.record.manager.C23913a.r
        /* renamed from: a */
        public void mo37946a(File file) {
            VoiceInputFragment.this.m37944z9(file);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputFragment$d */
    public class C9846d implements C23913a.q {
        public C9846d() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean access) {
            if (access) {
                C23913a.m97492h0().m97548b1(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputFragment$e */
    public class RunnableC9847e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9847e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            VoiceInputFragment.this.m37940L9(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputFragment$f */
    public class C9848f implements RecognizerListener {
        public C9848f() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            if (!VoiceInputFragment.this.f32941w) {
                C8186j.m31385a().m31388d();
            } else if (speechError.getErrorCode() == 11201) {
                VoiceInputFragment.this.m37939I9();
                C6518a.m23606k(VoiceInputFragment.this.f32923e, "使用次数已达上限，暂时无法识别").m23623s();
            } else {
                C8186j.m31385a().m31388d();
                VoiceInputFragment.this.m37937G9();
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean islast) {
            if (recognizerResult == null || C26119y.m106919e0(VoiceInputFragment.this.f32923e)) {
                return;
            }
            VoiceInputFragment.this.f32921A.append(recognizerResult.getResultString());
            VoiceInputFragment.this.m37940L9(true);
            if (islast) {
                if (!VoiceInputFragment.this.f32941w) {
                    C8186j.m31385a().m31388d();
                } else {
                    C8186j.m31385a().m31388d();
                    VoiceInputFragment.this.m37937G9();
                }
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int volume, byte[] data) {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i22, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInputFragment$g */
    public interface InterfaceC9849g {
        /* renamed from: A */
        void mo34556A();

        /* renamed from: B */
        void mo34557B();

        /* renamed from: C */
        void mo34558C();

        /* renamed from: G0 */
        void mo34559G0();

        /* renamed from: I */
        void mo34560I(boolean show);

        /* renamed from: Q1 */
        void mo34561Q1(boolean remove);

        /* renamed from: R1 */
        void mo34562R1(Attachment attachment, String recognizeResult);

        /* renamed from: S0 */
        void mo34563S0();

        /* renamed from: S1 */
        void mo34564S1(int recordMode, File recordFile, String result, long soundLength);

        /* renamed from: Y */
        void mo34565Y();

        /* renamed from: j1 */
        void mo34566j1();

        /* renamed from: v */
        void mo34567v();
    }

    /* renamed from: G9 */
    public final void m37937G9() {
        this.f32941w = true;
        if (!C41927b.m169654a().mo169656a()) {
            m37938H9();
        } else {
            C6335d.m22919d().m23008u().mo22909i(f32919D, "stopListeningCx...");
            C41930e.m169660b().m169669j();
        }
    }

    /* renamed from: I9 */
    public final void m37939I9() {
        this.f32941w = false;
        if (C41927b.m169654a().mo169656a()) {
            m37915J9();
        } else {
            C6335d.m22919d().m23008u().mo22909i(f32919D, "stopListening...");
            C8186j.m31385a().m31388d();
        }
        this.f32943y.postDelayed(new RunnableC9847e(), 300L);
    }

    /* renamed from: K9 */
    private String m37916K9(long time) {
        if (time < 1000) {
            time = 1000;
        }
        if (time >= 3600000) {
            this.f32942x.applyPattern("H:mm:ss");
            return this.f32942x.format(Long.valueOf(time));
        }
        this.f32942x.applyPattern("mm:ss");
        return this.f32942x.format(Long.valueOf(time));
    }

    private void initView(View view) {
        this.f32925g = view.findViewById(C8207R.id.vg_container);
        this.f32926h = view.findViewById(C8207R.id.vg_close_btn);
        this.f32927i = (TextView) view.findViewById(C8207R.id.tv_clear_btn);
        this.f32928j = (TextView) view.findViewById(C8207R.id.tv_send_btn);
        this.f32929k = (TextView) view.findViewById(C8207R.id.tv_cancel_tip);
        this.f32930l = (TextView) view.findViewById(C8207R.id.tv_record_tip);
        this.f32931m = (TextView) view.findViewById(C8207R.id.tv_record_mode);
        this.f32932n = (TextView) view.findViewById(C8207R.id.tv_time);
        this.f32933o = view.findViewById(C8207R.id.vg_record_btn);
        this.f32934p = (VoiceLevelView) view.findViewById(C8207R.id.view_voice_level);
        this.f32935q = (ImageView) view.findViewById(C8207R.id.iv_record_btn);
        this.f32936r = (RecordTextView) view.findViewById(C8207R.id.tv_record_text);
        this.f32937s = view.findViewById(C8207R.id.ll_button);
        this.f32926h.setOnClickListener(this);
        this.f32927i.setOnClickListener(this);
        this.f32928j.setOnClickListener(this);
        this.f32931m.setOnClickListener(this);
        this.f32935q.setOnClickListener(this);
        this.f32935q.requestFocus();
        this.f32936r.setOnClickListener(this);
        this.f32936r.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    /* renamed from: B9 */
    public final void m37933B9() {
        C23913a.m97466G0(this.f32939u);
        this.f32939u = UUID.randomUUID().toString();
        this.f32944z = 0L;
        this.f32921A = new StringBuilder();
        m37940L9(false);
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        InterfaceC9849g interfaceC9849g = this.f32924f;
        if (interfaceC9849g != null) {
            interfaceC9849g.mo34558C();
        }
    }

    /* renamed from: C9 */
    public final void m37934C9() {
        ViewOnClickListenerC10255v0 viewOnClickListenerC10255v0 = new ViewOnClickListenerC10255v0(getContext(), this.f32938t);
        viewOnClickListenerC10255v0.m39211c(new C9844b());
        viewOnClickListenerC10255v0.showAtLocation(this.f32935q, 80, 0, 0);
    }

    /* renamed from: E9 */
    public void m37936E9(InterfaceC9849g buttonClickListener) {
        this.f32924f = buttonClickListener;
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: I0 */
    public void mo29759I0() {
        InterfaceC9849g interfaceC9849g = this.f32924f;
        if (interfaceC9849g != null) {
            interfaceC9849g.mo34556A();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: J1 */
    public void mo29761J1() {
        InterfaceC9849g interfaceC9849g = this.f32924f;
        if (interfaceC9849g != null) {
            interfaceC9849g.mo34559G0();
        }
    }

    /* renamed from: L9 */
    public final void m37940L9(boolean showPoint) {
        this.f32936r.m38834n(this.f32921A, showPoint);
    }

    /* renamed from: M9 */
    public final void m37941M9() {
        int i11 = this.f32938t;
        if (i11 == 0) {
            this.f32931m.setText(this.f32923e.getString(C8207R.string.voice_input_send_both));
            this.f32936r.setVisibility(0);
        } else if (i11 == 1) {
            this.f32931m.setText(this.f32923e.getString(C8207R.string.voice_input_send_voice));
            this.f32936r.setVisibility(8);
        } else {
            this.f32931m.setText(this.f32923e.getString(C8207R.string.voice_input_send_text));
            this.f32936r.setVisibility(0);
        }
        m37917N9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 101) {
            if (requestCode != 118 || Build.VERSION.SDK_INT < 23) {
                return;
            }
            if (Settings.canDrawOverlays(getActivity())) {
                C23913a.m97492h0().m97548b1(true);
                return;
            }
            if (!C23913a.m97511v0()) {
                C23913a.m97464F0();
            }
            C6518a.m23606k(getActivity(), getString(C8207R.string.alert_window_permission_denied)).m23623s();
            return;
        }
        if (resultCode != -1 || data == null) {
            return;
        }
        String stringExtra = data.getStringExtra("editContent");
        if (!C26117w.m106867s(stringExtra)) {
            StringBuilder sb2 = new StringBuilder();
            this.f32921A = sb2;
            sb2.append(stringExtra);
            m37940L9(false);
        }
        if (data.getBooleanExtra("sendVoice", false)) {
            m37935D9();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: s0 */
    public void mo29794s0(long time) {
        this.f32944z = time;
        this.f32932n.setText(m37916K9(time));
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        InterfaceC9849g interfaceC9849g = this.f32924f;
        if (interfaceC9849g != null) {
            interfaceC9849g.mo34567v();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: w */
    public void mo29802w(byte[] data, double volume) {
        this.f32934p.m38927a(volume);
        if (this.f32938t == 1 || !this.f32941w) {
            return;
        }
        if (C41927b.m169654a().mo169656a()) {
            C41930e.m169660b().m169664e(data, data.length);
        } else {
            C8186j.m31385a().m31389e(data);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        C23913a.m97466G0(this.f32939u);
        InterfaceC9849g interfaceC9849g = this.f32924f;
        if (interfaceC9849g != null) {
            interfaceC9849g.mo34562R1(attachment, this.f32936r.getText().toString());
        }
        m37933B9();
    }

    /* renamed from: z9 */
    public final void m37944z9(File file) {
        if (this.f32924f != null) {
            String string = this.f32936r.getText().toString();
            if (C26117w.m106867s(string)) {
                string = null;
            }
            String str = string;
            int i11 = this.f32938t;
            if (i11 == 2 && str == null) {
                m37930v9();
                return;
            }
            InterfaceC9849g interfaceC9849g = this.f32924f;
            long j11 = this.f32944z;
            if (j11 < 1000) {
                j11 = 1000;
            }
            interfaceC9849g.mo34564S1(i11, file, str, j11);
            m37933B9();
        }
    }

    /* renamed from: F9 */
    private void m37914F9() {
        if (!C23913a.m97508t0(getActivity(), this.f32939u)) {
            if (C23913a.m97492h0() == null) {
                C23913a.m97479V(this.f32923e, C23913a.f89924b0);
                C23913a.m97492h0().m97527N0(false);
                C23913a.m97492h0().m97524J0(0);
                C23913a.m97492h0().m97533S0(null);
                C23913a.m97481W0(this.f32939u);
            }
            C23913a.m97492h0().m97523I0(this);
            C23913a.m97492h0().m97535T0(this);
            int iM97565n0 = C23913a.m97492h0().m97565n0();
            if (iM97565n0 == 1) {
                C23913a.m97492h0().m97520D0();
            } else {
                if (iM97565n0 != 0 && iM97565n0 != 4) {
                    return;
                }
                C23913a.m97492h0().m97570x0(this, true, 118, new C9846d());
            }
        }
    }

    /* renamed from: J9 */
    public static void m37915J9() {
        if (C41927b.m169654a().mo169656a()) {
            C6335d.m22919d().m23008u().mo22909i(f32919D, "stopRecognizeCx...");
            C41930e.m169660b().m169670k();
        }
    }

    /* renamed from: N9 */
    private void m37917N9() {
        int iM97565n0;
        String strM37916K9;
        if (!isAdded()) {
            return;
        }
        if (C23913a.m97492h0() != null) {
            iM97565n0 = C23913a.m97492h0().m97565n0();
        } else {
            iM97565n0 = 0;
        }
        if (C23913a.m97492h0() == null) {
            strM37916K9 = m37916K9(0L);
        } else {
            strM37916K9 = m37916K9(C23913a.m97492h0().m97553f0());
        }
        this.f32932n.setText(strM37916K9);
        if (iM97565n0 == 0) {
            this.f32937s.setVisibility(8);
            this.f32934p.setVisibility(8);
            this.f32932n.setVisibility(8);
            this.f32931m.setVisibility(0);
            this.f32930l.setVisibility(0);
            this.f32930l.setText("点击开始录音");
            this.f32936r.setVisibility(8);
            this.f32926h.setVisibility(0);
            this.f32935q.setImageResource(C8207R.drawable.voice_icon_mic_2);
            this.f32935q.setBackgroundResource(C8207R.drawable.bg_voice_btn_0099ff);
        } else if (iM97565n0 == 1) {
            this.f32937s.setVisibility(8);
            this.f32934p.setVisibility(0);
            this.f32932n.setVisibility(0);
            ((RelativeLayout.LayoutParams) this.f32932n.getLayoutParams()).bottomMargin = (int) C6514d.m23592a(this.f32923e, 25.0f);
            this.f32931m.setVisibility(8);
            this.f32930l.setVisibility(8);
            if (this.f32938t == 1) {
                this.f32936r.setVisibility(8);
            } else {
                this.f32936r.setVisibility(0);
            }
            this.f32926h.setVisibility(8);
            this.f32935q.setImageResource(C8207R.drawable.voice_icon_mic_2);
            this.f32935q.setBackgroundResource(C8207R.drawable.bg_voice_btn_0099ff);
        } else if (iM97565n0 == 4) {
            this.f32937s.setVisibility(0);
            this.f32934p.setVisibility(8);
            this.f32932n.setVisibility(0);
            ((RelativeLayout.LayoutParams) this.f32932n.getLayoutParams()).bottomMargin = (int) C6514d.m23592a(this.f32923e, 60.0f);
            this.f32931m.setVisibility(8);
            this.f32930l.setVisibility(0);
            this.f32930l.setText(getString(C8207R.string.click_to_continue_record));
            if (this.f32938t == 1) {
                this.f32936r.setVisibility(8);
            } else {
                this.f32936r.setVisibility(0);
            }
            this.f32926h.setVisibility(8);
            this.f32935q.setImageResource(C8207R.drawable.voice_icon_stop);
            this.f32935q.setBackgroundResource(C8207R.drawable.bg_voice_btn_fa5150);
        }
        m37942w9();
    }

    /* renamed from: v9 */
    private void m37930v9() {
        m37915J9();
        if (C23913a.m97492h0() == null) {
            InterfaceC9849g interfaceC9849g = this.f32924f;
            if (interfaceC9849g != null) {
                interfaceC9849g.mo34565Y();
            }
            m37933B9();
            return;
        }
        m37931x9();
    }

    /* renamed from: x9 */
    private void m37931x9() {
        m37915J9();
        if (C23913a.m97492h0() == null) {
            return;
        }
        if (C23913a.m97492h0().m97565n0() == 1) {
            C23913a.m97492h0().m97520D0();
        }
        InterfaceC9849g interfaceC9849g = this.f32924f;
        if (interfaceC9849g != null) {
            interfaceC9849g.mo34565Y();
        }
        m37933B9();
    }

    /* renamed from: A9 */
    public void m37932A9() {
        C6335d.m22919d().m23008u().mo22909i(f32919D, "pauseRecognizer...");
        C41930e.m169660b().m169665f();
        m37940L9(false);
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        if (!isAdded()) {
            return;
        }
        InterfaceC9849g interfaceC9849g = this.f32924f;
        if (interfaceC9849g != null) {
            interfaceC9849g.mo34557B();
        }
        if (this.f32938t != 1) {
            m37937G9();
        }
        m37917N9();
    }

    /* renamed from: D9 */
    public final void m37935D9() {
        m37915J9();
        if (C23913a.m97492h0() != null) {
            int iM97565n0 = C23913a.m97492h0().m97565n0();
            if (iM97565n0 == 1) {
                C23913a.m97492h0().m97520D0();
            }
            if (iM97565n0 == 0) {
                InterfaceC9849g interfaceC9849g = this.f32924f;
                if (interfaceC9849g != null) {
                    interfaceC9849g.mo34566j1();
                    return;
                }
                return;
            }
            if (iM97565n0 != 2 && iM97565n0 != 4) {
                return;
            }
            if (this.f32940v == 1) {
                if (this.f32938t == 2) {
                    if (C26117w.m106867s(this.f32936r.getText().toString())) {
                        m37930v9();
                        return;
                    } else {
                        mo29805x(null);
                        return;
                    }
                }
                C23913a.m97492h0().m97557h1();
                return;
            }
            File fileM97563l0 = C23913a.m97492h0().m97563l0();
            if (fileM97563l0 == null) {
                C23913a.m97492h0().m97552e1(true, new C9845c());
            } else {
                m37944z9(fileM97563l0);
            }
        }
    }

    /* renamed from: H9 */
    public final void m37938H9() {
        C6335d.m22919d().m23008u().mo22909i(f32919D, "startRecognizeXF...");
        C8186j.m31385a().m31387c(this.f32923e, new C9848f());
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z */
    public void mo29779Z() {
        if (C41927b.m169654a().mo169656a()) {
            m37932A9();
        } else {
            C6335d.m22919d().m23008u().mo22909i(f32919D, "onPauseRecordXF...");
            m37939I9();
        }
        m37917N9();
    }

    @Subscribe
    public void directUpload(C32605c directUploadVoiceEvent) {
        if (C23913a.m97492h0() == null) {
            return;
        }
        int iM97565n0 = C23913a.m97492h0().m97565n0();
        C23913a.m97492h0().m97522H0();
        if (iM97565n0 == 1) {
            C23913a.m97492h0().m97520D0();
        }
        if (directUploadVoiceEvent.m132551a()) {
            C23913a.m97492h0().m97557h1();
        } else {
            C23913a.m97492h0().m97558i1();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32940v = arguments.getInt("type");
            this.f32939u = arguments.getString("record_uuid");
        }
        if (this.f32940v == 1) {
            this.f32927i.setText(getString(C7662R.string.record_delete));
            this.f32928j.setText(getString(C7662R.string.record_upload));
            this.f32938t = C22775j0.m91364c(getContext(), "voice_input_mode_reply", 0);
        } else {
            this.f32938t = C22775j0.m91364c(getContext(), "voice_input_mode", 0);
        }
        if (C26117w.m106867s(this.f32939u)) {
            this.f32939u = UUID.randomUUID().toString();
        }
        this.f32942x.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        EventBus.getDefault().register(this);
        m37941M9();
        this.f32922B = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f32923e = getActivity();
        if (C41927b.m169654a().mo169656a()) {
            m37943y9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C23913a.m97508t0(getActivity(), this.f32939u)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97571z0()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f32928j) {
            m37935D9();
        } else if (v11 == this.f32927i) {
            m37931x9();
        } else if (v11 == this.f32935q) {
            m37914F9();
        } else if (v11 == this.f32931m) {
            m37934C9();
        } else if (v11 == this.f32936r) {
            Intent intent = new Intent(getContext(), (Class<?>) VoiceInputEditActivity.class);
            intent.putExtra("editContent", this.f32936r.getText().toString());
            startActivityForResult(intent, 101);
        } else if (v11 == this.f32926h) {
            m37930v9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_voice_input, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        m37933B9();
        C41930e.m169660b().m169666g();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (this.f32922B && !hidden) {
            m37917N9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        m37917N9();
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void showFloatView(C33065c recordVoiceHiddenEvent) {
        if (recordVoiceHiddenEvent.m134336a() && C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97522H0();
        } else if (!C23913a.m97516y0() && C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97539X();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: t */
    public void mo29796t(Throwable t11) {
        m37939I9();
    }

    /* renamed from: w9 */
    public final void m37942w9() {
        int iM97565n0;
        if (C23913a.m97492h0() != null) {
            iM97565n0 = C23913a.m97492h0().m97565n0();
        } else {
            iM97565n0 = 0;
        }
        ViewGroup.LayoutParams layoutParams = this.f32925g.getLayoutParams();
        if (layoutParams != null) {
            if (iM97565n0 == 0) {
                this.f32936r.setHint("");
                this.f32936r.setOnClickListener(null);
                layoutParams.height = (int) C6514d.m23592a(this.f32923e, 250.0f);
                InterfaceC9849g interfaceC9849g = this.f32924f;
                if (interfaceC9849g != null) {
                    interfaceC9849g.mo34560I(false);
                    return;
                }
                return;
            }
            if (iM97565n0 == 1) {
                if (this.f32938t == 1) {
                    layoutParams.height = (int) C6514d.m23592a(this.f32923e, 250.0f);
                    InterfaceC9849g interfaceC9849g2 = this.f32924f;
                    if (interfaceC9849g2 != null) {
                        interfaceC9849g2.mo34560I(true);
                        return;
                    }
                    return;
                }
                this.f32936r.setHint(C8176R.string.please_speak);
                this.f32936r.setOnClickListener(null);
                layoutParams.height = (int) C6514d.m23592a(this.f32923e, 330.0f);
                InterfaceC9849g interfaceC9849g3 = this.f32924f;
                if (interfaceC9849g3 != null) {
                    interfaceC9849g3.mo34560I(true);
                    return;
                }
                return;
            }
            if (iM97565n0 == 4) {
                if (this.f32938t == 1) {
                    layoutParams.height = (int) C6514d.m23592a(this.f32923e, 250.0f);
                    InterfaceC9849g interfaceC9849g4 = this.f32924f;
                    if (interfaceC9849g4 != null) {
                        interfaceC9849g4.mo34560I(true);
                        return;
                    }
                    return;
                }
                this.f32936r.setHint(C8176R.string.no_content);
                this.f32936r.setOnClickListener(this);
                layoutParams.height = (int) C6514d.m23592a(this.f32923e, 330.0f);
                InterfaceC9849g interfaceC9849g5 = this.f32924f;
                if (interfaceC9849g5 != null) {
                    interfaceC9849g5.mo34560I(true);
                }
            }
        }
    }

    /* renamed from: y9 */
    public final void m37943y9() {
        C6335d.m22919d().m23008u().mo22909i(f32919D, "initCxASR...");
        C41930e.m169660b().m169668i(C41926a.f152245d);
        C41930e.m169660b().m169667h(new C9843a());
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z0 */
    public void mo29780Z0() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: g1 */
    public void mo29782g1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: i1 */
    public void mo29783i1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: n0 */
    public void mo29788n0() {
    }
}
