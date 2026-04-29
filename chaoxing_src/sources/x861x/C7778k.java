package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.IdentityListener;
import com.iflytek.cloud.IdentityResult;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.mfv.z235z;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C7872e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7778k extends z963z {

    /* renamed from: g */
    public boolean f23981g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.k$a */
    public final class a implements IdentityListener {

        /* renamed from: a */
        public IdentityListener f23982a;

        /* renamed from: b */
        public boolean f23983b = false;

        /* renamed from: c */
        public Handler f23984c = new HandlerC8038a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.k$a$a, reason: collision with other inner class name */
        public class HandlerC8038a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC8038a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                boolean z9;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f23982a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 == 4) {
                        IdentityListener identityListener = a.this.f23982a;
                        IdentityResult identityResult = (IdentityResult) message.obj;
                        if (message.arg1 == 1) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        identityListener.onResult(identityResult, z9);
                        if (!a.this.f23983b) {
                            C7778k.this.m25573h("ui_frs");
                            a.this.f23983b = true;
                        }
                        if (1 == message.arg1) {
                            C7778k.this.m25573h("ui_lrs");
                        }
                    } else if (i9 == 6) {
                        Message message2 = (Message) message.obj;
                        a.this.f23982a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                    }
                } else {
                    a.this.f23982a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(IdentityListener identityListener) {
            this.f23982a = null;
            this.f23982a = identityListener;
        }

        /* renamed from: b */
        public void m25577b() {
            ((z963z) C7778k.this).c.a().m26022a();
            C7872e.m25988c(((z963z) C7778k.this).a, Boolean.valueOf(C7778k.this.f23981g), null);
        }

        public void onEvent(int i9, int i10, int i11, Bundle bundle) {
            Message message = new Message();
            message.what = i9;
            message.arg1 = i10;
            message.arg2 = i11;
            message.obj = bundle;
            this.f23984c.sendMessage(this.f23984c.obtainMessage(6, 0, 0, message));
        }

        public void onResult(IdentityResult identityResult, boolean z9) {
            if (z9) {
                m25577b();
            }
            this.f23984c.sendMessage(this.f23984c.obtainMessage(4, !z9 ? 0 : 1, 0, identityResult));
        }

        public void onError(SpeechError speechError) {
            m25577b();
            this.f23984c.sendMessage(this.f23984c.obtainMessage(0, speechError));
        }
    }

    public void cancel(boolean z9) {
        C7872e.m25988c(((z963z) this).a, Boolean.valueOf(this.f23981g), null);
        super.cancel(z9);
    }

    public int execute(String str, String str2, String str3, IdentityListener identityListener) {
        setParameter("sst", str2);
        int iStartWorking = startWorking(identityListener);
        if (iStartWorking != 0) {
            return iStartWorking;
        }
        int iWriteData = writeData(str, str3, null, 0, 0);
        stopWrite(str);
        return iWriteData;
    }

    /* renamed from: h */
    public void m25573h(String str) {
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

    public int startWorking(IdentityListener identityListener) {
        int errorCode;
        synchronized (((z963z) this).b) {
            try {
                try {
                    try {
                        this.f23981g = ((z743z) this).mSessionParams.m20756j("request_audio_focus", true);
                        errorCode = 0;
                        if (((z963z) this).c != null && ((z963z) this).c.isRunning()) {
                            ((z963z) this).c.cancel(((z743z) this).mSessionParams.m20756j("mfv_interrupt_error", false));
                        }
                        ((z963z) this).c = new z235z(((z963z) this).a, ((z743z) this).mSessionParams, a("mfv"));
                        C7872e.m25987b(((z963z) this).a, Boolean.valueOf(this.f23981g), null);
                        ((z963z) this).c.a(new a(identityListener));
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

    public void stopWrite(String str) {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c != null) {
                    ((z963z) this).c.a(str, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int writeData(String str, String str2, byte[] bArr, int i9, int i10) {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c == null) {
                    DebugLog.LogE("writeAudio error, no active session.");
                    return 21004;
                }
                if (i10 < 0) {
                    DebugLog.LogE("writeAudio error, length < 0.");
                    return 10109;
                }
                if (bArr == null || bArr.length >= i10 + i9) {
                    ((z963z) this).c.a(str, str2, bArr, i9, i10);
                    return 0;
                }
                DebugLog.LogE("writeAudio error, buffer length < offset + length.");
                return 10109;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C7778k(Context context) {
        super(context);
        this.f23981g = false;
    }

    public boolean isWorking() {
        return c();
    }
}
