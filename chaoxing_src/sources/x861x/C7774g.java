package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.DataDownloader;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechListener;
import com.iflytek.cloud.VerifierListener;
import com.iflytek.cloud.VerifierResult;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.SecureRandom;
import z102z.C7872e;
import z235z.C7884a;
import z235z.C7885b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7774g extends z963z {

    /* renamed from: g */
    public boolean f23955g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.g$a */
    public final class a implements VerifierListener {

        /* renamed from: a */
        public VerifierListener f23956a;

        /* renamed from: b */
        public Handler f23957b = new HandlerC8035a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.g$a$a, reason: collision with other inner class name */
        public class HandlerC8035a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC8035a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f23956a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 != 4) {
                                    if (i9 == 5) {
                                        Message message2 = (Message) message.obj;
                                        a.this.f23956a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                    }
                                } else {
                                    a.this.f23956a.onResult((VerifierResult) message.obj);
                                }
                            } else {
                                a.this.f23956a.onEndOfSpeech();
                            }
                        } else {
                            a.this.f23956a.onBeginOfSpeech();
                        }
                    } else {
                        a.this.f23956a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    a.this.f23956a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(VerifierListener verifierListener) {
            this.f23956a = null;
            this.f23956a = verifierListener;
        }

        /* renamed from: b */
        public void m25552b() {
            String strM20749c = ((z963z) C7774g.this).c.getParam().m20749c("isv_audio_path");
            if (!TextUtils.isEmpty(strM20749c) && FileUtil.saveFile(((C7884a) ((z963z) C7774g.this).c).m26042a(), strM20749c)) {
                FileUtil.formatPcm(((z963z) C7774g.this).c.getParam().m20750d("audio_format", null), strM20749c, ((z963z) C7774g.this).c.getParam().m20747a("sample_rate", ((z963z) C7774g.this).c.mSampleRate));
            }
            C7872e.m25988c(((z963z) C7774g.this).a, Boolean.valueOf(C7774g.this.f23955g), null);
        }

        public void onBeginOfSpeech() {
            this.f23957b.sendMessage(this.f23957b.obtainMessage(2, 0, 0, null));
        }

        public void onEndOfSpeech() {
            this.f23957b.sendMessage(this.f23957b.obtainMessage(3, 0, 0, null));
        }

        public void onVolumeChanged(int i9, byte[] bArr) {
            this.f23957b.sendMessage(this.f23957b.obtainMessage(1, i9, 0, bArr));
        }

        public void onError(SpeechError speechError) {
            m25552b();
            this.f23957b.sendMessage(this.f23957b.obtainMessage(0, speechError));
        }

        public void onEvent(int i9, int i10, int i11, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i9;
            messageObtain.arg1 = i10;
            messageObtain.arg2 = i11;
            messageObtain.obj = bundle;
            Message.obtain(this.f23957b, 5, messageObtain).sendToTarget();
        }

        public void onResult(VerifierResult verifierResult) {
            m25552b();
            this.f23957b.sendMessage(this.f23957b.obtainMessage(4, verifierResult));
        }
    }

    public String generatePassword(int i9) {
        StringBuffer stringBuffer = new StringBuffer();
        SecureRandom secureRandom = new SecureRandom();
        String str = "023456789".charAt(secureRandom.nextInt(9)) + "";
        stringBuffer.append(str);
        for (int i10 = 0; i10 < i9 - 1; i10++) {
            Boolean bool = Boolean.FALSE;
            while (!bool.booleanValue()) {
                str = "023456789".charAt(secureRandom.nextInt(9)) + "";
                if (stringBuffer.indexOf(str) >= 0) {
                    bool = Boolean.FALSE;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(stringBuffer.charAt(stringBuffer.length() - 1));
                    sb.append("");
                    bool = Integer.parseInt(sb.toString()) * Integer.parseInt(str) == 10 ? Boolean.FALSE : Boolean.TRUE;
                }
            }
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public void getPasswordList(SpeechListener speechListener) {
        DataDownloader dataDownloader = new DataDownloader(((z963z) this).a);
        dataDownloader.setParameter(((z743z) this).mSessionParams);
        dataDownloader.downloadData(speechListener);
    }

    public int sendRequest(String str, String str2, SpeechListener speechListener) {
        int i9;
        synchronized (((z963z) this).b) {
            try {
                try {
                    ((z743z) this).mSessionParams.m20758n("cmd", str);
                    ((z743z) this).mSessionParams.m20758n("auth_id", str2);
                    new C7885b(((z963z) this).a, a("manager")).m26047a(((z743z) this).mSessionParams, new C7885b.a(speechListener));
                    i9 = 0;
                } catch (SpeechError e10) {
                    int errorCode = e10.getErrorCode();
                    DebugLog.LogE(e10);
                    i9 = errorCode;
                } catch (Throwable th) {
                    DebugLog.LogE(th);
                    i9 = 20999;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i9;
    }

    public int startListening(VerifierListener verifierListener) {
        int errorCode;
        synchronized (((z963z) this).b) {
            try {
                try {
                    try {
                        this.f23955g = ((z743z) this).mSessionParams.m20756j("request_audio_focus", true);
                        errorCode = 0;
                        if (((z963z) this).c != null && ((z963z) this).c.isRunning()) {
                            ((z963z) this).c.cancel(((z743z) this).mSessionParams.m20756j("isv_interrupt_error", false));
                        }
                        ((z963z) this).c = new C7884a(((z963z) this).a, ((z743z) this).mSessionParams, a("verify"));
                        C7872e.m25987b(((z963z) this).a, Boolean.valueOf(this.f23955g), null);
                        ((C7884a) ((z963z) this).c).m26043a(new a(verifierListener));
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

    public void stopListening() {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c != null) {
                    ((C7884a) ((z963z) this).c).m26045e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int writeAudio(byte[] bArr, int i9, int i10) {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c == null) {
                    DebugLog.LogD("writeAudio error, no active session.");
                    return 21004;
                }
                if (bArr != null && bArr.length > 0) {
                    if (bArr.length < i10 + i9) {
                        DebugLog.LogD("writeAudio error,buffer length < length.");
                        return 10109;
                    }
                    if (((C7884a) ((z963z) this).c).getAudioSource() != -1) {
                        return 10106;
                    }
                    ((C7884a) ((z963z) this).c).onRecordBuffer(bArr, i9, i10);
                    return 0;
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return 10109;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C7774g(Context context) {
        super(context);
        this.f23955g = false;
    }

    public boolean isListening() {
        return c();
    }
}
