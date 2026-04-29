package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.DataDownloader;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechListener;
import com.iflytek.cloud.VerifierListener;
import com.iflytek.cloud.VerifierResult;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.SecureRandom;
import z102z.C41832e;
import z235z.HandlerC41845a;
import z235z.HandlerC41846b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41336g extends z963z {

    /* renamed from: g */
    public boolean f150203g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.g$a */
    public final class a implements VerifierListener {

        /* renamed from: a */
        public VerifierListener f150204a;

        /* renamed from: b */
        public Handler f150205b = new HandlerC42327a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.g$a$a, reason: collision with other inner class name */
        public class HandlerC42327a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42327a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f150204a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 != 4) {
                                    if (i11 == 5) {
                                        Message message2 = (Message) message.obj;
                                        a.this.f150204a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                    }
                                } else {
                                    a.this.f150204a.onResult((VerifierResult) message.obj);
                                }
                            } else {
                                a.this.f150204a.onEndOfSpeech();
                            }
                        } else {
                            a.this.f150204a.onBeginOfSpeech();
                        }
                    } else {
                        a.this.f150204a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    a.this.f150204a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(VerifierListener verifierListener) {
            this.f150204a = null;
            this.f150204a = verifierListener;
        }

        /* renamed from: b */
        public void m167313b() {
            String strM154840c = ((z963z) C41336g.this).f106039c.getParam().m154840c(SpeechConstant.ISV_AUDIO_PATH);
            if (!TextUtils.isEmpty(strM154840c) && FileUtil.saveFile(((HandlerC41845a) ((z963z) C41336g.this).f106039c).m169230a(), strM154840c)) {
                FileUtil.formatPcm(((z963z) C41336g.this).f106039c.getParam().m154841d(SpeechConstant.AUDIO_FORMAT, null), strM154840c, ((z963z) C41336g.this).f106039c.getParam().m154838a("sample_rate", ((z963z) C41336g.this).f106039c.mSampleRate));
            }
            C41832e.m169176c(((z963z) C41336g.this).f106037a, Boolean.valueOf(C41336g.this.f150203g), null);
        }

        @Override // com.iflytek.cloud.VerifierListener
        public void onBeginOfSpeech() {
            this.f150205b.sendMessage(this.f150205b.obtainMessage(2, 0, 0, null));
        }

        @Override // com.iflytek.cloud.VerifierListener
        public void onEndOfSpeech() {
            this.f150205b.sendMessage(this.f150205b.obtainMessage(3, 0, 0, null));
        }

        @Override // com.iflytek.cloud.VerifierListener
        public void onVolumeChanged(int i11, byte[] bArr) {
            this.f150205b.sendMessage(this.f150205b.obtainMessage(1, i11, 0, bArr));
        }

        @Override // com.iflytek.cloud.VerifierListener
        public void onError(SpeechError speechError) {
            m167313b();
            this.f150205b.sendMessage(this.f150205b.obtainMessage(0, speechError));
        }

        @Override // com.iflytek.cloud.VerifierListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i11;
            messageObtain.arg1 = i12;
            messageObtain.arg2 = i13;
            messageObtain.obj = bundle;
            Message.obtain(this.f150205b, 5, messageObtain).sendToTarget();
        }

        @Override // com.iflytek.cloud.VerifierListener
        public void onResult(VerifierResult verifierResult) {
            m167313b();
            this.f150205b.sendMessage(this.f150205b.obtainMessage(4, verifierResult));
        }
    }

    public String generatePassword(int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        SecureRandom secureRandom = new SecureRandom();
        String str = "023456789".charAt(secureRandom.nextInt(9)) + "";
        stringBuffer.append(str);
        for (int i12 = 0; i12 < i11 - 1; i12++) {
            Boolean bool = Boolean.FALSE;
            while (!bool.booleanValue()) {
                str = "023456789".charAt(secureRandom.nextInt(9)) + "";
                if (stringBuffer.indexOf(str) >= 0) {
                    bool = Boolean.FALSE;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(stringBuffer.charAt(stringBuffer.length() - 1));
                    sb2.append("");
                    bool = Integer.parseInt(sb2.toString()) * Integer.parseInt(str) == 10 ? Boolean.FALSE : Boolean.TRUE;
                }
            }
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public void getPasswordList(SpeechListener speechListener) {
        DataDownloader dataDownloader = new DataDownloader(this.f106037a);
        dataDownloader.setParameter(this.mSessionParams);
        dataDownloader.downloadData(speechListener);
    }

    public int sendRequest(String str, String str2, SpeechListener speechListener) {
        int i11;
        synchronized (this.f106038b) {
            try {
                try {
                    this.mSessionParams.m154849n("cmd", str);
                    this.mSessionParams.m154849n(SpeechConstant.AUTH_ID, str2);
                    new HandlerC41846b(this.f106037a, m113292a("manager")).m169235a(this.mSessionParams, new HandlerC41846b.a(speechListener));
                    i11 = 0;
                } catch (SpeechError e11) {
                    int errorCode = e11.getErrorCode();
                    DebugLog.LogE(e11);
                    i11 = errorCode;
                } catch (Throwable th2) {
                    DebugLog.LogE(th2);
                    i11 = ErrorCode.ERROR_UNKNOWN;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return i11;
    }

    public int startListening(VerifierListener verifierListener) {
        int errorCode;
        synchronized (this.f106038b) {
            try {
                try {
                    try {
                        this.f150203g = this.mSessionParams.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, true);
                        errorCode = 0;
                        if (this.f106039c != null && this.f106039c.isRunning()) {
                            this.f106039c.cancel(this.mSessionParams.m154847j(SpeechConstant.ISV_INTERRUPT_ERROR, false));
                        }
                        this.f106039c = new HandlerC41845a(this.f106037a, this.mSessionParams, m113292a("verify"));
                        C41832e.m169175b(this.f106037a, Boolean.valueOf(this.f150203g), null);
                        ((HandlerC41845a) this.f106039c).m169231a(new a(verifierListener));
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

    public void stopListening() {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((HandlerC41845a) this.f106039c).m169233e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int writeAudio(byte[] bArr, int i11, int i12) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c == null) {
                    DebugLog.LogD("writeAudio error, no active session.");
                    return ErrorCode.ERROR_ENGINE_CALL_FAIL;
                }
                if (bArr != null && bArr.length > 0) {
                    if (bArr.length < i12 + i11) {
                        DebugLog.LogD("writeAudio error,buffer length < length.");
                        return 10109;
                    }
                    if (((HandlerC41845a) this.f106039c).getAudioSource() != -1) {
                        return 10106;
                    }
                    ((HandlerC41845a) this.f106039c).onRecordBuffer(bArr, i11, i12);
                    return 0;
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return 10109;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C41336g(Context context) {
        super(context);
        this.f150203g = false;
    }

    public boolean isListening() {
        return mo113294c();
    }
}
