package com.iflytek.cloud;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import x861x.C41340k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class IdentityVerifier extends z743z {

    /* renamed from: d */
    private static IdentityVerifier f105859d;

    /* renamed from: a */
    private C41340k f105860a;

    /* renamed from: b */
    private InitListener f105861b;

    /* renamed from: c */
    private Handler f105862c = new z895z(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class z895z extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public z895z(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (IdentityVerifier.this.f105861b == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                IdentityVerifier.this.f105861b.onInit(message.what);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public static synchronized IdentityVerifier createVerifier(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105859d == null && SpeechUtility.getUtility() != null) {
                    f105859d = new IdentityVerifier(context, initListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105859d;
    }

    public static IdentityVerifier getVerifier() {
        return f105859d;
    }

    public void cancel() {
        C41340k c41340k = this.f105860a;
        if (c41340k == null || !c41340k.isWorking()) {
            DebugLog.LogE("IdentityVerifier cancel failed, is not running");
        } else {
            this.f105860a.cancel(false);
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        C41340k c41340k = this.f105860a;
        boolean zDestroy = c41340k != null ? c41340k.destroy() : true;
        if (!zDestroy || !(zDestroy = super.destroy())) {
            return zDestroy;
        }
        synchronized (z743z.sSync) {
            f105859d = null;
        }
        return zDestroy;
    }

    public int execute(String str, String str2, String str3, IdentityListener identityListener) {
        C41340k c41340k = this.f105860a;
        if (c41340k != null) {
            return c41340k.setParameter(this.mSessionParams) ? this.f105860a.execute(str, str2, str3, identityListener) : ErrorCode.ERROR_INVALID_PARAM;
        }
        DebugLog.LogE("IdentityVerifier execute failed, is not running");
        return 21001;
    }

    public boolean isWorking() {
        C41340k c41340k = this.f105860a;
        return c41340k != null && c41340k.isWorking();
    }

    public int startWorking(IdentityListener identityListener) {
        C41340k c41340k = this.f105860a;
        if (c41340k == null) {
            return 21001;
        }
        c41340k.setParameter(this.mSessionParams);
        return this.f105860a.startWorking(identityListener);
    }

    public void stopWrite(String str) {
        C41340k c41340k = this.f105860a;
        if (c41340k == null || !c41340k.isWorking()) {
            DebugLog.LogE("IdentityVerifier stopListening failed, is not running");
        } else {
            this.f105860a.stopWrite(str);
        }
    }

    public int writeData(String str, String str2, byte[] bArr, int i11, int i12) {
        C41340k c41340k = this.f105860a;
        if (c41340k == null || !c41340k.isWorking()) {
            DebugLog.LogE("IdentityVerifier writeAudio failed, is not running");
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("mVerifierImpl is");
        sb2.append(this.f105860a != null);
        sb2.append("  mVerifierImpl.isWorking() is  ");
        sb2.append(this.f105860a.isWorking());
        DebugLog.LogE(sb2.toString());
        return this.f105860a.writeData(str, str2, bArr, i11, i12);
    }

    public IdentityVerifier(Context context, InitListener initListener) {
        this.f105860a = null;
        this.f105861b = null;
        this.f105861b = initListener;
        this.f105860a = new C41340k(context);
        if (initListener != null) {
            Message.obtain(this.f105862c, 0, 0, 0, null).sendToTarget();
        }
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
