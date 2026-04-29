package z235z;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechListener;
import com.iflytek.cloud.msc.module.z895z;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import m90.C6252a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z235z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7885b extends z895z {

    /* renamed from: a */
    private C7886c f24612a;

    /* renamed from: b */
    private SpeechListener f24613b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z235z.b$a */
    public static final class a implements SpeechListener {

        /* renamed from: a */
        public SpeechListener f24614a;

        /* renamed from: b */
        public Handler f24615b = new HandlerC8039a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: z235z.b$a$a, reason: collision with other inner class name */
        public class HandlerC8039a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC8039a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f24614a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            a.this.f24614a.onCompleted((SpeechError) message.obj);
                        }
                    } else {
                        a.this.f24614a.onBufferReceived((byte[]) message.obj);
                    }
                } else {
                    a.this.f24614a.onEvent(message.arg1, (Bundle) message.obj);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public void onBufferReceived(byte[] bArr) {
            this.f24615b.sendMessage(this.f24615b.obtainMessage(1, bArr));
        }

        public void onCompleted(SpeechError speechError) {
            this.f24615b.sendMessage(this.f24615b.obtainMessage(2, speechError));
        }

        public void onEvent(int i9, Bundle bundle) {
            this.f24615b.sendMessage(this.f24615b.obtainMessage(0, i9, 0, bundle));
        }

        public a(SpeechListener speechListener) {
            this.f24614a = null;
            this.f24614a = speechListener;
        }
    }

    /* renamed from: a */
    public void m26047a(C6252a c6252a, a aVar) {
        this.f24613b = aVar;
        setParams(c6252a);
        Message messageObtain = Message.obtain();
        messageObtain.what = 13;
        sendMsg(messageObtain);
    }

    public String getClientID() {
        return this.f24612a.getClientID();
    }

    public String getSessionID() {
        return this.f24612a.getSessionID();
    }

    public void onMsgProcess(Message message) throws Throwable {
        if (message.what != 13) {
            return;
        }
        synchronized (C7885b.class) {
            try {
                String str = String.format("{'ret':%d,'cmd':%s}", Integer.valueOf(this.f24612a.m26049a(((z895z) this).mContext, this)), getParam().m20749c("cmd"));
                SpeechListener speechListener = this.f24613b;
                if (speechListener != null) {
                    speechListener.onBufferReceived(str.getBytes(getParamEncoding()));
                }
                sendMsg(21);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C7885b(Context context, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f24612a = new C7886c();
    }

    public void onEnd(SpeechError speechError) {
        super.onEnd(speechError);
        SpeechListener speechListener = this.f24613b;
        if (speechListener != null) {
            speechListener.onCompleted(speechError);
        }
    }
}
