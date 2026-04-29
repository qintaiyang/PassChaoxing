package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.EvaluatorListener;
import com.iflytek.cloud.EvaluatorResult;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C7872e;
import z895z.C7936a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7777j extends z963z {

    /* renamed from: g */
    public boolean f23976g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.j$a */
    public final class a implements EvaluatorListener {

        /* renamed from: a */
        public EvaluatorListener f23977a;

        /* renamed from: b */
        public Handler f23978b = new HandlerC8037a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.j$a$a, reason: collision with other inner class name */
        public class HandlerC8037a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC8037a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f23977a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    boolean z9 = true;
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 4) {
                                    EvaluatorListener evaluatorListener = a.this.f23977a;
                                    EvaluatorResult evaluatorResult = (EvaluatorResult) message.obj;
                                    if (message.arg1 != 1) {
                                        z9 = false;
                                    }
                                    evaluatorListener.onResult(evaluatorResult, z9);
                                } else if (i9 == 6) {
                                    Message message2 = (Message) message.obj;
                                    a.this.f23977a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                a.this.f23977a.onEndOfSpeech();
                            }
                        } else {
                            a.this.f23977a.onBeginOfSpeech();
                        }
                    } else {
                        a.this.f23977a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    a.this.f23977a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(EvaluatorListener evaluatorListener) {
            this.f23977a = null;
            this.f23977a = evaluatorListener;
        }

        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f23978b.sendMessage(this.f23978b.obtainMessage(2, 0, 0, null));
        }

        public void onEndOfSpeech() {
            this.f23978b.sendMessage(this.f23978b.obtainMessage(3, 0, 0, null));
        }

        public void onError(SpeechError speechError) {
            C7777j.this.m25568f();
            this.f23978b.sendMessage(this.f23978b.obtainMessage(0, speechError));
        }

        public void onEvent(int i9, int i10, int i11, Bundle bundle) {
            Message message = new Message();
            message.what = i9;
            message.arg1 = i10;
            message.arg2 = i11;
            message.obj = bundle;
            Message.obtain(this.f23978b, 6, message).sendToTarget();
        }

        public void onResult(EvaluatorResult evaluatorResult, boolean z9) {
            if (z9) {
                C7777j.this.m25568f();
            }
            this.f23978b.sendMessage(this.f23978b.obtainMessage(4, !z9 ? 0 : 1, 0, evaluatorResult));
        }

        public void onVolumeChanged(int i9, byte[] bArr) {
            this.f23978b.sendMessage(this.f23978b.obtainMessage(1, i9, 0, bArr));
        }
    }

    public int startEvaluating(String str, String str2, EvaluatorListener evaluatorListener) {
        int errorCode;
        synchronized (((z963z) this).b) {
            try {
                try {
                    try {
                        this.f23976g = ((z743z) this).mSessionParams.m20756j("request_audio_focus", true);
                        errorCode = 0;
                        if (((z963z) this).c != null && ((z963z) this).c.isRunning()) {
                            ((z963z) this).c.cancel(((z743z) this).mSessionParams.m20756j("ise_interrupt_error", false));
                        }
                        ((z963z) this).c = new C7936a(((z963z) this).a, ((z743z) this).mSessionParams, a("eva"));
                        C7872e.m25987b(((z963z) this).a, Boolean.valueOf(this.f23976g), null);
                        ((C7936a) ((z963z) this).c).m26320a(str, str2, new a(evaluatorListener));
                    } catch (SpeechError e10) {
                        errorCode = e10.getErrorCode();
                        DebugLog.LogE(e10);
                    }
                } finally {
                    return errorCode;
                }
            } catch (Throwable th) {
            }
        }
        return errorCode;
    }

    public void cancel(boolean z9) {
        synchronized (((z963z) this).b) {
            m25568f();
        }
        super.cancel(z9);
    }

    /* renamed from: f */
    public void m25568f() {
        if (((z963z) this).c != null) {
            String strM20749c = ((z963z) this).c.getParam().m20749c("ise_audio_path");
            if (!TextUtils.isEmpty(strM20749c) && FileUtil.saveFile(((C7936a) ((z963z) this).c).m26319a(), strM20749c)) {
                FileUtil.formatPcm(((z963z) this).c.getParam().m20750d("audio_format", null), strM20749c, ((z963z) this).c.getParam().m20747a("sample_rate", ((z963z) this).c.mSampleRate));
            }
        }
        C7872e.m25988c(((z963z) this).a, Boolean.valueOf(this.f23976g), null);
    }

    public void stopEvaluating() {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c != null) {
                    ((C7936a) ((z963z) this).c).m26323c(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean writeAudio(byte[] bArr, int i9, int i10) {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c == null) {
                    DebugLog.LogD("writeAudio error, no active session.");
                    return false;
                }
                if (bArr != null && bArr.length > 0) {
                    if (bArr.length < i10 + i9) {
                        DebugLog.LogD("writeAudio error,buffer length < length.");
                        return false;
                    }
                    ((C7936a) ((z963z) this).c).onRecordBuffer(bArr, i9, i10);
                    return true;
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C7777j(Context context) {
        super(context);
        this.f23976g = false;
    }

    /* renamed from: d */
    public boolean m25567d() {
        return super.d();
    }

    public boolean isEvaluating() {
        return c();
    }

    public int startEvaluating(byte[] bArr, String str, EvaluatorListener evaluatorListener) {
        int errorCode;
        synchronized (((z963z) this).b) {
            try {
                try {
                    try {
                        this.f23976g = ((z743z) this).mSessionParams.m20756j("request_audio_focus", true);
                        errorCode = 0;
                        if (((z963z) this).c != null && ((z963z) this).c.isRunning()) {
                            ((z963z) this).c.cancel(((z743z) this).mSessionParams.m20756j("ise_interrupt_error", false));
                        }
                        ((z963z) this).c = new C7936a(((z963z) this).a, ((z743z) this).mSessionParams, a("eva"));
                        C7872e.m25987b(((z963z) this).a, Boolean.valueOf(this.f23976g), null);
                        ((C7936a) ((z963z) this).c).m26322a(bArr, str, new a(evaluatorListener));
                    } catch (SpeechError e10) {
                        errorCode = e10.getErrorCode();
                        DebugLog.LogE(e10);
                    }
                } finally {
                    return errorCode;
                }
            } catch (Throwable th) {
            }
        }
        return errorCode;
    }
}
