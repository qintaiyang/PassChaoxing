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
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z235z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HandlerC41846b extends z895z {

    /* renamed from: a */
    private C41847c f151886a;

    /* renamed from: b */
    private SpeechListener f151887b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z235z.b$a */
    public static final class a implements SpeechListener {

        /* renamed from: a */
        public SpeechListener f151888a;

        /* renamed from: b */
        public Handler f151889b = new HandlerC42331a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: z235z.b$a$a, reason: collision with other inner class name */
        public class HandlerC42331a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42331a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f151888a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            a.this.f151888a.onCompleted((SpeechError) message.obj);
                        }
                    } else {
                        a.this.f151888a.onBufferReceived((byte[]) message.obj);
                    }
                } else {
                    a.this.f151888a.onEvent(message.arg1, (Bundle) message.obj);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.iflytek.cloud.SpeechListener
        public void onBufferReceived(byte[] bArr) {
            this.f151889b.sendMessage(this.f151889b.obtainMessage(1, bArr));
        }

        @Override // com.iflytek.cloud.SpeechListener
        public void onCompleted(SpeechError speechError) {
            this.f151889b.sendMessage(this.f151889b.obtainMessage(2, speechError));
        }

        @Override // com.iflytek.cloud.SpeechListener
        public void onEvent(int i11, Bundle bundle) {
            this.f151889b.sendMessage(this.f151889b.obtainMessage(0, i11, 0, bundle));
        }

        public a(SpeechListener speechListener) {
            this.f151888a = null;
            this.f151888a = speechListener;
        }
    }

    /* renamed from: a */
    public void m169235a(C37700a c37700a, a aVar) {
        this.f151887b = aVar;
        setParams(c37700a);
        Message messageObtain = Message.obtain();
        messageObtain.what = 13;
        sendMsg(messageObtain);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.f151886a.getClientID();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        return this.f151886a.getSessionID();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onMsgProcess(Message message) throws Throwable {
        if (message.what != 13) {
            return;
        }
        synchronized (HandlerC41846b.class) {
            try {
                String str = String.format("{'ret':%d,'cmd':%s}", Integer.valueOf(this.f151886a.m169237a(this.mContext, this)), getParam().m154840c("cmd"));
                SpeechListener speechListener = this.f151887b;
                if (speechListener != null) {
                    speechListener.onBufferReceived(str.getBytes(getParamEncoding()));
                }
                sendMsg(21);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public HandlerC41846b(Context context, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f151886a = new C41847c();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        super.onEnd(speechError);
        SpeechListener speechListener = this.f151887b;
        if (speechListener != null) {
            speechListener.onCompleted(speechError);
        }
    }
}
