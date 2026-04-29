package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.EvaluatorListener;
import com.iflytek.cloud.EvaluatorResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C41832e;
import z895z.HandlerC41909a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41339j extends z963z {

    /* renamed from: g */
    public boolean f150224g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.j$a */
    public final class a implements EvaluatorListener {

        /* renamed from: a */
        public EvaluatorListener f150225a;

        /* renamed from: b */
        public Handler f150226b = new HandlerC42329a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.j$a$a, reason: collision with other inner class name */
        public class HandlerC42329a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42329a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f150225a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    boolean z11 = true;
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 == 4) {
                                    EvaluatorListener evaluatorListener = a.this.f150225a;
                                    EvaluatorResult evaluatorResult = (EvaluatorResult) message.obj;
                                    if (message.arg1 != 1) {
                                        z11 = false;
                                    }
                                    evaluatorListener.onResult(evaluatorResult, z11);
                                } else if (i11 == 6) {
                                    Message message2 = (Message) message.obj;
                                    a.this.f150225a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                a.this.f150225a.onEndOfSpeech();
                            }
                        } else {
                            a.this.f150225a.onBeginOfSpeech();
                        }
                    } else {
                        a.this.f150225a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    a.this.f150225a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(EvaluatorListener evaluatorListener) {
            this.f150225a = null;
            this.f150225a = evaluatorListener;
        }

        @Override // com.iflytek.cloud.EvaluatorListener
        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f150226b.sendMessage(this.f150226b.obtainMessage(2, 0, 0, null));
        }

        @Override // com.iflytek.cloud.EvaluatorListener
        public void onEndOfSpeech() {
            this.f150226b.sendMessage(this.f150226b.obtainMessage(3, 0, 0, null));
        }

        @Override // com.iflytek.cloud.EvaluatorListener
        public void onError(SpeechError speechError) {
            C41339j.this.m167328f();
            this.f150226b.sendMessage(this.f150226b.obtainMessage(0, speechError));
        }

        @Override // com.iflytek.cloud.EvaluatorListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
            Message message = new Message();
            message.what = i11;
            message.arg1 = i12;
            message.arg2 = i13;
            message.obj = bundle;
            Message.obtain(this.f150226b, 6, message).sendToTarget();
        }

        @Override // com.iflytek.cloud.EvaluatorListener
        public void onResult(EvaluatorResult evaluatorResult, boolean z11) {
            if (z11) {
                C41339j.this.m167328f();
            }
            this.f150226b.sendMessage(this.f150226b.obtainMessage(4, !z11 ? 0 : 1, 0, evaluatorResult));
        }

        @Override // com.iflytek.cloud.EvaluatorListener
        public void onVolumeChanged(int i11, byte[] bArr) {
            this.f150226b.sendMessage(this.f150226b.obtainMessage(1, i11, 0, bArr));
        }
    }

    public int startEvaluating(String str, String str2, EvaluatorListener evaluatorListener) {
        int errorCode;
        synchronized (this.f106038b) {
            try {
                try {
                    try {
                        this.f150224g = this.mSessionParams.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, true);
                        errorCode = 0;
                        if (this.f106039c != null && this.f106039c.isRunning()) {
                            this.f106039c.cancel(this.mSessionParams.m154847j(SpeechConstant.ISE_INTERRUPT_ERROR, false));
                        }
                        this.f106039c = new HandlerC41909a(this.f106037a, this.mSessionParams, m113292a(SpeechConstant.ENG_EVA));
                        C41832e.m169175b(this.f106037a, Boolean.valueOf(this.f150224g), null);
                        ((HandlerC41909a) this.f106039c).m169482a(str, str2, new a(evaluatorListener));
                    } catch (SpeechError e11) {
                        errorCode = e11.getErrorCode();
                        DebugLog.LogE(e11);
                    }
                } finally {
                    return errorCode;
                }
            } catch (Throwable th2) {
            }
        }
        return errorCode;
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    public void cancel(boolean z11) {
        synchronized (this.f106038b) {
            m167328f();
        }
        super.cancel(z11);
    }

    /* renamed from: f */
    public void m167328f() {
        if (this.f106039c != null) {
            String strM154840c = this.f106039c.getParam().m154840c(SpeechConstant.ISE_AUDIO_PATH);
            if (!TextUtils.isEmpty(strM154840c) && FileUtil.saveFile(((HandlerC41909a) this.f106039c).m169481a(), strM154840c)) {
                FileUtil.formatPcm(this.f106039c.getParam().m154841d(SpeechConstant.AUDIO_FORMAT, null), strM154840c, this.f106039c.getParam().m154838a("sample_rate", this.f106039c.mSampleRate));
            }
        }
        C41832e.m169176c(this.f106037a, Boolean.valueOf(this.f150224g), null);
    }

    public void stopEvaluating() {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((HandlerC41909a) this.f106039c).m169485c(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean writeAudio(byte[] bArr, int i11, int i12) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c == null) {
                    DebugLog.LogD("writeAudio error, no active session.");
                    return false;
                }
                if (bArr != null && bArr.length > 0) {
                    if (bArr.length < i12 + i11) {
                        DebugLog.LogD("writeAudio error,buffer length < length.");
                        return false;
                    }
                    ((HandlerC41909a) this.f106039c).onRecordBuffer(bArr, i11, i12);
                    return true;
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C41339j(Context context) {
        super(context);
        this.f150224g = false;
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    /* renamed from: d */
    public boolean mo113217d() {
        return super.mo113217d();
    }

    public boolean isEvaluating() {
        return mo113294c();
    }

    public int startEvaluating(byte[] bArr, String str, EvaluatorListener evaluatorListener) {
        int errorCode;
        synchronized (this.f106038b) {
            try {
                try {
                    try {
                        this.f150224g = this.mSessionParams.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, true);
                        errorCode = 0;
                        if (this.f106039c != null && this.f106039c.isRunning()) {
                            this.f106039c.cancel(this.mSessionParams.m154847j(SpeechConstant.ISE_INTERRUPT_ERROR, false));
                        }
                        this.f106039c = new HandlerC41909a(this.f106037a, this.mSessionParams, m113292a(SpeechConstant.ENG_EVA));
                        C41832e.m169175b(this.f106037a, Boolean.valueOf(this.f150224g), null);
                        ((HandlerC41909a) this.f106039c).m169484a(bArr, str, new a(evaluatorListener));
                    } catch (SpeechError e11) {
                        errorCode = e11.getErrorCode();
                        DebugLog.LogE(e11);
                    }
                } finally {
                    return errorCode;
                }
            } catch (Throwable th2) {
            }
        }
        return errorCode;
    }
}
