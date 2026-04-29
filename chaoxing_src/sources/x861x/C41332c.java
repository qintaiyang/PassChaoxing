package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.TranscripterListener;
import com.iflytek.cloud.TranscripterResult;
import com.iflytek.cloud.msc.ist.MscTranscripter;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C41832e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41332c extends z963z {

    /* renamed from: g */
    public boolean f150185g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.c$a */
    public final class a implements TranscripterListener {

        /* renamed from: a */
        public TranscripterListener f150186a;

        /* renamed from: b */
        public boolean f150187b = false;

        /* renamed from: c */
        public Handler f150188c = new HandlerC42326a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.c$a$a, reason: collision with other inner class name */
        public class HandlerC42326a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42326a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f150186a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 == 4) {
                                    TranscripterListener transcripterListener = a.this.f150186a;
                                    TranscripterResult transcripterResult = (TranscripterResult) message.obj;
                                    if (message.arg1 == 1) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    transcripterListener.onResult(transcripterResult, z11);
                                    if (!a.this.f150187b) {
                                        C41332c.this.m167292g("ui_frs");
                                        a.this.f150187b = true;
                                    }
                                    if (1 == message.arg1) {
                                        C41332c.this.m167292g("ui_lrs");
                                    }
                                } else if (i11 == 6) {
                                    Message message2 = (Message) message.obj;
                                    a.this.f150186a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                a.this.f150186a.onEndOfSpeech();
                            }
                        } else {
                            a.this.f150186a.onBeginOfSpeech();
                        }
                    } else {
                        a.this.f150186a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    a.this.f150186a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(TranscripterListener transcripterListener) {
            this.f150186a = null;
            this.f150186a = transcripterListener;
        }

        /* renamed from: b */
        public void m167299b() {
            C41832e.m169176c(((z963z) C41332c.this).f106037a, Boolean.valueOf(C41332c.this.f150185g), null);
        }

        @Override // com.iflytek.cloud.TranscripterListener
        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f150188c.sendMessage(this.f150188c.obtainMessage(2, 0, 0, null));
        }

        @Override // com.iflytek.cloud.TranscripterListener
        public void onEndOfSpeech() {
            this.f150188c.sendMessage(this.f150188c.obtainMessage(3, 0, 0, null));
        }

        @Override // com.iflytek.cloud.TranscripterListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
            Message message = new Message();
            message.what = i11;
            message.arg1 = i12;
            message.arg2 = i13;
            message.obj = bundle;
            this.f150188c.sendMessage(this.f150188c.obtainMessage(6, 0, 0, message));
        }

        @Override // com.iflytek.cloud.TranscripterListener
        public void onResult(TranscripterResult transcripterResult, boolean z11) {
            if (z11) {
                m167299b();
            }
            this.f150188c.sendMessage(this.f150188c.obtainMessage(4, !z11 ? 0 : 1, 0, transcripterResult));
        }

        @Override // com.iflytek.cloud.TranscripterListener
        public void onVolumeChanged(int i11, byte[] bArr) {
            this.f150188c.sendMessage(this.f150188c.obtainMessage(1, i11, 0, bArr));
        }

        @Override // com.iflytek.cloud.TranscripterListener
        public void onError(SpeechError speechError) {
            m167299b();
            this.f150188c.sendMessage(this.f150188c.obtainMessage(0, speechError));
        }
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    public void cancel(boolean z11) {
        C41832e.m169176c(this.f106037a, Boolean.valueOf(this.f150185g), null);
        super.cancel(z11);
    }

    /* renamed from: g */
    public void m167292g(String str) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((MscTranscripter) this.f106039c).getPerfLog().m113298a(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public String m167293i() {
        if (this.f106039c != null) {
            return ((MscTranscripter) this.f106039c).getAudioPath();
        }
        return null;
    }

    /* renamed from: j */
    public String m167294j() {
        if (this.f106039c != null) {
            return this.f106039c.getSessionID();
        }
        return null;
    }

    /* renamed from: k */
    public int m167295k() {
        if (this.f106039c != null) {
            return ((MscTranscripter) this.f106039c).getUploadBytes();
        }
        return 0;
    }

    public int startTranscripting(TranscripterListener transcripterListener) {
        int i11;
        synchronized (this.f106038b) {
            try {
                try {
                    try {
                        this.f150185g = this.mSessionParams.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, true);
                        this.f106039c = new MscTranscripter(this.f106037a, this.mSessionParams, m113292a("ist"));
                        C41832e.m169175b(this.f106037a, Boolean.valueOf(this.f150185g), null);
                        ((MscTranscripter) this.f106039c).startTranscripting(new a(transcripterListener));
                        i11 = 0;
                    } catch (SpeechError e11) {
                        int errorCode = e11.getErrorCode();
                        DebugLog.LogE(e11);
                        i11 = errorCode;
                    }
                } finally {
                    return i11;
                }
            } catch (Throwable th2) {
            }
        }
        return i11;
    }

    public void stopTranscripting() {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((MscTranscripter) this.f106039c).stopTranscripting(true);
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
                    if (((MscTranscripter) this.f106039c).getAudioSource() != -1) {
                        return false;
                    }
                    ((MscTranscripter) this.f106039c).onRecordBuffer(bArr, i11, i12);
                    return true;
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C41332c(Context context) {
        super(context);
        this.f150185g = false;
    }

    public boolean isTranscripting() {
        return mo113294c();
    }
}
