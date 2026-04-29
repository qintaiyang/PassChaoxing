package com.chaoxing.libspeechrecognizer.widget;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.libspeechrecognizer.C8176R;
import com.chaoxing.libspeechrecognizer.C8177a;
import com.chaoxing.libspeechrecognizer.C8186j;
import com.chaoxing.libspeechrecognizer.InterfaceC8181e;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RecordPanelView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: p */
    public static final int f26648p = 1;

    /* renamed from: q */
    public static final int f26649q = 2;

    /* renamed from: a */
    public RecordTextView f26650a;

    /* renamed from: b */
    public TextView f26651b;

    /* renamed from: c */
    public TextView f26652c;

    /* renamed from: d */
    public RecordBtnView f26653d;

    /* renamed from: e */
    public TextView f26654e;

    /* renamed from: f */
    public View f26655f;

    /* renamed from: g */
    public File f26656g;

    /* renamed from: h */
    public int f26657h;

    /* renamed from: i */
    public boolean f26658i;

    /* renamed from: j */
    public long f26659j;

    /* renamed from: k */
    public InterfaceC8181e f26660k;

    /* renamed from: l */
    public int f26661l;

    /* renamed from: m */
    public long f26662m;

    /* renamed from: n */
    public StringBuilder f26663n;

    /* renamed from: o */
    public Handler f26664o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.RecordPanelView$a */
    public class HandlerC8188a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC8188a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    RecordPanelView.this.m31413E(message.arg1);
                }
            } else {
                RecordPanelView.this.m31410B();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.RecordPanelView$b */
    public class ViewOnTouchListenerC8189b implements View.OnTouchListener {
        public ViewOnTouchListenerC8189b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return RecordPanelView.this.m31420t(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.RecordPanelView$c */
    public class C8190c implements RecognizerListener {
        public C8190c() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
            Log.d("RecordPanelView", "onBeginOfSpeech()");
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
            Log.d("RecordPanelView", "onEndOfSpeech()");
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            RecordPanelView.this.m31421u(speechError);
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean z11) throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (recognizerResult == null) {
                return;
            }
            RecordPanelView.this.f26663n.append(recognizerResult.getResultString());
            if (!z11) {
                RecordPanelView.this.m31411C(true);
            } else if (RecordPanelView.this.f26662m < 1000) {
                RecordPanelView.this.m31417q(new Throwable("录音时间太短"));
            } else {
                RecordPanelView.this.m31422v();
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int i11, byte[] bArr) {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.RecordPanelView$d */
    public class C8191d implements C8177a.b {
        public C8191d() {
        }

        @Override // com.chaoxing.libspeechrecognizer.C8177a.b
        /* renamed from: w */
        public void mo31362w(byte[] bArr, double d11) {
            if (RecordPanelView.this.f26657h != 1) {
                return;
            }
            C8186j.m31385a().m31389e(bArr);
            RecordPanelView.this.f26653d.m31394a(d11);
        }

        @Override // com.chaoxing.libspeechrecognizer.C8177a.b
        /* renamed from: a */
        public void mo31360a(File file, long j11) {
            C8186j.m31385a().m31388d();
            RecordPanelView.this.f26662m = j11;
        }

        @Override // com.chaoxing.libspeechrecognizer.C8177a.b
        /* renamed from: t */
        public void mo31361t(Throwable th2) {
            C8186j.m31385a().m31388d();
            RecordPanelView.this.m31417q(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.RecordPanelView$e */
    public class RunnableC8192e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Throwable val$throwable;

        public RunnableC8192e(Throwable th2) {
            this.val$throwable = th2;
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            RecordPanelView.this.m31411C(false);
            RecordPanelView.this.m31410B();
            if (RecordPanelView.this.f26660k != null) {
                RecordPanelView.this.f26660k.mo31376b(this.val$throwable);
            }
            RecordPanelView.this.m31416p();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public RecordPanelView(Context context) {
        this(context, null);
    }

    public RecordPanelView(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context, attributeSet);
        this.f26657h = 0;
        this.f26658i = false;
        this.f26661l = 0;
        this.f26662m = 0L;
        this.f26663n = new StringBuilder();
        this.f26664o = new HandlerC8188a();
        m31418r();
    }

    /* renamed from: A */
    public final void m31409A() {
        long j11 = this.f26659j;
        if (j11 > 0) {
            this.f26664o.sendEmptyMessageDelayed(1, j11);
            for (int i11 = 1; i11 < 11; i11++) {
                Message message = new Message();
                message.what = 2;
                message.arg1 = i11;
                this.f26664o.sendMessageDelayed(message, this.f26659j - (i11 * 1000));
            }
        }
    }

    /* renamed from: B */
    public void m31410B() throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Log.d("RecordPanelView", "stopRecord()");
        C8177a.m31355l().m31359o();
        m31412D(2);
        this.f26664o.removeMessages(2);
        this.f26664o.removeMessages(1);
    }

    /* renamed from: C */
    public final void m31411C(boolean z11) {
        this.f26650a.m31435i(this.f26663n, z11);
        m31423w(this.f26650a);
    }

    /* renamed from: D */
    public final void m31412D(int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f26657h = i11;
        m31425y();
        int i12 = this.f26657h;
        if (i12 == 0) {
            this.f26650a.setHint("");
            this.f26652c.setText(C8176R.string.cancel);
            this.f26652c.setVisibility(0);
            this.f26654e.setVisibility(8);
            this.f26653d.setImageResource(C8176R.drawable.icon_audio_record);
            this.f26653d.m31394a(-1.0d);
            this.f26651b.setVisibility(0);
            this.f26651b.setText(C8176R.string.button_pushtotalk);
            setBackgroundColor(0);
            return;
        }
        if (i12 == 1) {
            this.f26652c.setVisibility(8);
            this.f26651b.setVisibility(4);
            this.f26650a.setHint(C8176R.string.please_speak);
            setBackgroundColor(this.f26661l);
            return;
        }
        if (i12 == 2) {
            this.f26650a.setHint(C8176R.string.no_content);
            this.f26651b.setVisibility(4);
            this.f26653d.m31394a(-1.0d);
            setBackgroundColor(0);
            this.f26653d.setImageResource(C8176R.drawable.icon_audio_record_disable);
            return;
        }
        if (i12 == 3) {
            this.f26650a.setHint(C8176R.string.no_content);
            this.f26652c.setVisibility(0);
            this.f26654e.setVisibility(0);
            this.f26652c.setText(C8176R.string.clear);
            this.f26653d.setImageResource(C8176R.drawable.icon_audio_record_disable);
        }
    }

    /* renamed from: E */
    public final void m31413E(int i11) {
        if (this.f26657h != 1) {
            return;
        }
        this.f26651b.setVisibility(0);
        this.f26651b.setText(getResources().getString(C8176R.string.can_speak_times, Integer.valueOf(i11)));
    }

    /* renamed from: n */
    public final void m31414n() {
        this.f26650a = (RecordTextView) findViewById(C8176R.id.tvVoiceText);
        this.f26651b = (TextView) findViewById(C8176R.id.tvTime);
        this.f26652c = (TextView) findViewById(C8176R.id.btnRecordLeft);
        this.f26653d = (RecordBtnView) findViewById(C8176R.id.rbvRecord);
        this.f26654e = (TextView) findViewById(C8176R.id.btnRecordRight);
        this.f26655f = findViewById(C8176R.id.ll_panel);
    }

    /* renamed from: o */
    public final void m31415o() {
        InterfaceC8181e interfaceC8181e = this.f26660k;
        if (interfaceC8181e != null) {
            interfaceC8181e.mo31375a();
        }
        this.f26664o.removeMessages(1);
        this.f26664o.removeMessages(2);
    }

    /* renamed from: p */
    public final void m31416p() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f26663n = new StringBuilder();
        this.f26650a.setText((CharSequence) null);
        File file = this.f26656g;
        if (file != null && file.isFile()) {
            this.f26656g.delete();
        }
        m31412D(0);
    }

    /* renamed from: q */
    public final void m31417q(Throwable th2) {
        Log.d("RecordPanelView", "error()");
        this.f26664o.post(new RunnableC8192e(th2));
    }

    /* renamed from: s */
    public void m31419s(boolean z11) {
        this.f26650a.setCursorVisible(z11);
        this.f26655f.setVisibility(z11 ? 8 : 0);
    }

    public void setAudioRecordFile(File file) {
        this.f26656g = file;
    }

    public void setMaxRecrodTime(long j11) {
        this.f26659j = j11;
    }

    public void setOnRecognizerListener(InterfaceC8181e interfaceC8181e) {
        this.f26660k = interfaceC8181e;
    }

    /* renamed from: u */
    public final void m31421u(Throwable th2) throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Log.d("RecordPanelView", "recognizeError()");
        if (this.f26662m < 1000) {
            m31417q(new Throwable("录音时间太短"));
            return;
        }
        m31411C(false);
        m31410B();
        InterfaceC8181e interfaceC8181e = this.f26660k;
        if (interfaceC8181e != null) {
            interfaceC8181e.mo31376b(th2);
        }
        m31422v();
    }

    /* renamed from: x */
    public final void m31424x() {
        InterfaceC8181e interfaceC8181e = this.f26660k;
        if (interfaceC8181e != null) {
            interfaceC8181e.mo31377c(this.f26656g, this.f26650a.getText().toString(), this.f26662m);
        }
        this.f26664o.removeMessages(1);
        this.f26664o.removeMessages(2);
    }

    /* renamed from: y */
    public void m31425y() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this.f26650a, Boolean.valueOf(this.f26657h != 0));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z */
    public final void m31426z() {
        if (this.f26656g == null) {
            return;
        }
        C8186j.m31385a().m31387c(getContext(), new C8190c());
        C8177a.m31355l().m31358n(this.f26656g, new C8191d());
        m31409A();
        m31411C(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            if (this.f26657h == 1) {
                m31410B();
                this.f26658i = false;
                return true;
            }
            if (this.f26658i) {
                this.f26658i = false;
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f26652c) {
            int i11 = this.f26657h;
            if (i11 == 0) {
                m31415o();
            } else if (i11 == 3) {
                m31416p();
            }
        } else if (view == this.f26654e && this.f26657h == 3) {
            m31424x();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: r */
    public final void m31418r() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflater.from(getContext()).inflate(C8176R.layout.layout_record_panel, this);
        this.f26661l = getResources().getColor(C8176R.color.trans_black);
        m31414n();
        this.f26653d.setOnTouchListener(new ViewOnTouchListenerC8189b());
        this.f26652c.setOnClickListener(this);
        this.f26654e.setOnClickListener(this);
        m31412D(0);
    }

    /* renamed from: t */
    public final boolean m31420t(MotionEvent motionEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (motionEvent.getAction() == 0 && this.f26657h == 0) {
            m31412D(1);
            this.f26658i = true;
            m31426z();
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public final void m31422v() throws IllegalStateException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m31410B();
        m31412D(3);
        m31411C(false);
    }

    /* renamed from: w */
    public final void m31423w(TextView textView) {
        int lineCount = textView.getLineCount() * textView.getLineHeight();
        if (lineCount > (textView.getHeight() - textView.getLineHeight()) - 20) {
            textView.scrollTo(0, (lineCount - textView.getHeight()) + textView.getLineHeight() + 20);
        }
    }
}
