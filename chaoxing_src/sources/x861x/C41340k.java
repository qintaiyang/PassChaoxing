package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.IdentityListener;
import com.iflytek.cloud.IdentityResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.mfv.z235z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C41832e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41340k extends z963z {

    /* renamed from: g */
    public boolean f150229g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.k$a */
    public final class a implements IdentityListener {

        /* renamed from: a */
        public IdentityListener f150230a;

        /* renamed from: b */
        public boolean f150231b = false;

        /* renamed from: c */
        public Handler f150232c = new HandlerC42330a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.k$a$a, reason: collision with other inner class name */
        public class HandlerC42330a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42330a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f150230a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 == 4) {
                        IdentityListener identityListener = a.this.f150230a;
                        IdentityResult identityResult = (IdentityResult) message.obj;
                        if (message.arg1 == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        identityListener.onResult(identityResult, z11);
                        if (!a.this.f150231b) {
                            C41340k.this.m167333h("ui_frs");
                            a.this.f150231b = true;
                        }
                        if (1 == message.arg1) {
                            C41340k.this.m167333h("ui_lrs");
                        }
                    } else if (i11 == 6) {
                        Message message2 = (Message) message.obj;
                        a.this.f150230a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                    }
                } else {
                    a.this.f150230a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(IdentityListener identityListener) {
            this.f150230a = null;
            this.f150230a = identityListener;
        }

        /* renamed from: b */
        public void m167337b() throws Throwable {
            ((z235z) ((z963z) C41340k.this).f106039c).m113283a().m169210a();
            C41832e.m169176c(((z963z) C41340k.this).f106037a, Boolean.valueOf(C41340k.this.f150229g), null);
        }

        @Override // com.iflytek.cloud.IdentityListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
            Message message = new Message();
            message.what = i11;
            message.arg1 = i12;
            message.arg2 = i13;
            message.obj = bundle;
            this.f150232c.sendMessage(this.f150232c.obtainMessage(6, 0, 0, message));
        }

        @Override // com.iflytek.cloud.IdentityListener
        public void onResult(IdentityResult identityResult, boolean z11) throws Throwable {
            if (z11) {
                m167337b();
            }
            this.f150232c.sendMessage(this.f150232c.obtainMessage(4, !z11 ? 0 : 1, 0, identityResult));
        }

        @Override // com.iflytek.cloud.IdentityListener
        public void onError(SpeechError speechError) throws Throwable {
            m167337b();
            this.f150232c.sendMessage(this.f150232c.obtainMessage(0, speechError));
        }
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    public void cancel(boolean z11) {
        C41832e.m169176c(this.f106037a, Boolean.valueOf(this.f150229g), null);
        super.cancel(z11);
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
    public void m167333h(String str) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((z235z) this.f106039c).getPerfLog().m113298a(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int startWorking(IdentityListener identityListener) {
        int errorCode;
        synchronized (this.f106038b) {
            try {
                try {
                    try {
                        this.f150229g = this.mSessionParams.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, true);
                        errorCode = 0;
                        if (this.f106039c != null && this.f106039c.isRunning()) {
                            this.f106039c.cancel(this.mSessionParams.m154847j(SpeechConstant.MFV_INTERRUPT_ERROR, false));
                        }
                        this.f106039c = new z235z(this.f106037a, this.mSessionParams, m113292a("mfv"));
                        C41832e.m169175b(this.f106037a, Boolean.valueOf(this.f150229g), null);
                        ((z235z) this.f106039c).m113284a(new a(identityListener));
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

    public void stopWrite(String str) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((z235z) this.f106039c).m113287a(str, true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int writeData(String str, String str2, byte[] bArr, int i11, int i12) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c == null) {
                    DebugLog.LogE("writeAudio error, no active session.");
                    return ErrorCode.ERROR_ENGINE_CALL_FAIL;
                }
                if (i12 < 0) {
                    DebugLog.LogE("writeAudio error, length < 0.");
                    return 10109;
                }
                if (bArr == null || bArr.length >= i12 + i11) {
                    ((z235z) this.f106039c).m113285a(str, str2, bArr, i11, i12);
                    return 0;
                }
                DebugLog.LogE("writeAudio error, buffer length < offset + length.");
                return 10109;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C41340k(Context context) {
        super(context);
        this.f150229g = false;
    }

    public boolean isWorking() {
        return mo113294c();
    }
}
