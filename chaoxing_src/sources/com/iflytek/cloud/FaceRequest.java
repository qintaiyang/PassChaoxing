package com.iflytek.cloud;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import x861x.C41335f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FaceRequest extends z743z {

    /* renamed from: a */
    private C41335f f105852a;

    /* renamed from: b */
    private Context f105853b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements RequestListener {

        /* renamed from: a */
        private RequestListener f105854a;

        /* renamed from: b */
        private Handler f105855b = new HandlerC42213z895z(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.iflytek.cloud.FaceRequest$z895z$z895z, reason: collision with other inner class name */
        public class HandlerC42213z895z extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42213z895z(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (z895z.this.f105854a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                DebugLog.LogD("SpeechListener onMsg = " + message.what);
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            z895z.this.f105854a.onCompleted((SpeechError) message.obj);
                        }
                    } else {
                        z895z.this.f105854a.onBufferReceived((byte[]) message.obj);
                    }
                } else {
                    z895z.this.f105854a.onEvent(message.arg1, (Bundle) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public z895z(RequestListener requestListener) {
            this.f105854a = null;
            this.f105854a = requestListener;
        }

        @Override // com.iflytek.cloud.RequestListener
        public void onBufferReceived(byte[] bArr) {
            this.f105855b.sendMessage(this.f105855b.obtainMessage(1, bArr));
        }

        @Override // com.iflytek.cloud.RequestListener
        public void onCompleted(SpeechError speechError) {
            this.f105855b.sendMessage(this.f105855b.obtainMessage(2, speechError));
        }

        @Override // com.iflytek.cloud.RequestListener
        public void onEvent(int i11, Bundle bundle) {
            this.f105855b.sendMessage(this.f105855b.obtainMessage(0, i11, 0, bundle));
        }
    }

    public void cancel() {
        synchronized (this) {
            try {
                C41335f c41335f = this.f105852a;
                if (c41335f != null) {
                    c41335f.cancel();
                    this.f105852a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int sendRequest(byte[] bArr, RequestListener requestListener) {
        int iSendRequest;
        synchronized (this) {
            try {
                C41335f c41335f = this.f105852a;
                if (c41335f != null) {
                    c41335f.cancel();
                    this.f105852a = null;
                }
                C41335f c41335f2 = new C41335f(this.f105853b, this.mSessionParams);
                this.f105852a = c41335f2;
                iSendRequest = c41335f2.sendRequest(bArr, new z895z(requestListener));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iSendRequest;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        boolean zDestroy = this.f105852a.destroy();
        return zDestroy ? super.destroy() : zDestroy;
    }

    public FaceRequest(Context context) {
        this.f105853b = context;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public String getParameter(String str) {
        return super.getParameter(str);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean setParameter(String str, String str2) {
        return super.setParameter(str, str2);
    }
}
