package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.TranscripterListener;
import com.iflytek.cloud.TranscripterResult;
import com.iflytek.cloud.msc.ist.MscTranscripter;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C7872e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7770c extends z963z {

    /* renamed from: g */
    public boolean f23937g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.c$a */
    public final class a implements TranscripterListener {

        /* renamed from: a */
        public TranscripterListener f23938a;

        /* renamed from: b */
        public boolean f23939b = false;

        /* renamed from: c */
        public Handler f23940c = new HandlerC8034a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.c$a$a, reason: collision with other inner class name */
        public class HandlerC8034a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC8034a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                boolean z9;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f23938a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 4) {
                                    TranscripterListener transcripterListener = a.this.f23938a;
                                    TranscripterResult transcripterResult = (TranscripterResult) message.obj;
                                    if (message.arg1 == 1) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    transcripterListener.onResult(transcripterResult, z9);
                                    if (!a.this.f23939b) {
                                        C7770c.this.m25530g("ui_frs");
                                        a.this.f23939b = true;
                                    }
                                    if (1 == message.arg1) {
                                        C7770c.this.m25530g("ui_lrs");
                                    }
                                } else if (i9 == 6) {
                                    Message message2 = (Message) message.obj;
                                    a.this.f23938a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                a.this.f23938a.onEndOfSpeech();
                            }
                        } else {
                            a.this.f23938a.onBeginOfSpeech();
                        }
                    } else {
                        a.this.f23938a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    a.this.f23938a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(TranscripterListener transcripterListener) {
            this.f23938a = null;
            this.f23938a = transcripterListener;
        }

        /* renamed from: b */
        public void m25537b() {
            C7872e.m25988c(((z963z) C7770c.this).a, Boolean.valueOf(C7770c.this.f23937g), null);
        }

        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f23940c.sendMessage(this.f23940c.obtainMessage(2, 0, 0, null));
        }

        public void onEndOfSpeech() {
            this.f23940c.sendMessage(this.f23940c.obtainMessage(3, 0, 0, null));
        }

        public void onEvent(int i9, int i10, int i11, Bundle bundle) {
            Message message = new Message();
            message.what = i9;
            message.arg1 = i10;
            message.arg2 = i11;
            message.obj = bundle;
            this.f23940c.sendMessage(this.f23940c.obtainMessage(6, 0, 0, message));
        }

        public void onResult(TranscripterResult transcripterResult, boolean z9) {
            if (z9) {
                m25537b();
            }
            this.f23940c.sendMessage(this.f23940c.obtainMessage(4, !z9 ? 0 : 1, 0, transcripterResult));
        }

        public void onVolumeChanged(int i9, byte[] bArr) {
            this.f23940c.sendMessage(this.f23940c.obtainMessage(1, i9, 0, bArr));
        }

        public void onError(SpeechError speechError) {
            m25537b();
            this.f23940c.sendMessage(this.f23940c.obtainMessage(0, speechError));
        }
    }

    public void cancel(boolean z9) {
        C7872e.m25988c(((z963z) this).a, Boolean.valueOf(this.f23937g), null);
        super.cancel(z9);
    }

    /* renamed from: g */
    public void m25530g(String str) {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c != null) {
                    ((z963z) this).c.getPerfLog().a(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public String m25531i() {
        if (((z963z) this).c != null) {
            return ((z963z) this).c.getAudioPath();
        }
        return null;
    }

    /* renamed from: j */
    public String m25532j() {
        if (((z963z) this).c != null) {
            return ((z963z) this).c.getSessionID();
        }
        return null;
    }

    /* renamed from: k */
    public int m25533k() {
        if (((z963z) this).c != null) {
            return ((z963z) this).c.getUploadBytes();
        }
        return 0;
    }

    public int startTranscripting(TranscripterListener transcripterListener) {
        int i9;
        synchronized (((z963z) this).b) {
            try {
                try {
                    try {
                        this.f23937g = ((z743z) this).mSessionParams.m20756j("request_audio_focus", true);
                        ((z963z) this).c = new MscTranscripter(((z963z) this).a, ((z743z) this).mSessionParams, a("ist"));
                        C7872e.m25987b(((z963z) this).a, Boolean.valueOf(this.f23937g), null);
                        ((z963z) this).c.startTranscripting(new a(transcripterListener));
                        i9 = 0;
                    } catch (SpeechError e10) {
                        int errorCode = e10.getErrorCode();
                        DebugLog.LogE(e10);
                        i9 = errorCode;
                    }
                } finally {
                    return i9;
                }
            } catch (Throwable th) {
            }
        }
        return i9;
    }

    public void stopTranscripting() {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c != null) {
                    ((z963z) this).c.stopTranscripting(true);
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
                    if (((z963z) this).c.getAudioSource() != -1) {
                        return false;
                    }
                    ((z963z) this).c.onRecordBuffer(bArr, i9, i10);
                    return true;
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C7770c(Context context) {
        super(context);
        this.f23937g = false;
    }

    public boolean isTranscripting() {
        return c();
    }
}
