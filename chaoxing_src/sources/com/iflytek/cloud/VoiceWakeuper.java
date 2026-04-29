package com.iflytek.cloud;

import android.content.Context;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.FileDownloadListener;
import com.iflytek.cloud.util.ResourceUtil;
import p90.AbstractC38963a;
import x861x.C41331b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VoiceWakeuper extends z743z {

    /* renamed from: b */
    private static VoiceWakeuper f105908b;

    /* renamed from: a */
    private C41331b f105909a;

    public static synchronized VoiceWakeuper createWakeuper(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105908b == null && SpeechUtility.getUtility() != null) {
                    f105908b = new VoiceWakeuper(context, initListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105908b;
    }

    public static VoiceWakeuper getWakeuper() {
        return f105908b;
    }

    public void cancel() {
        this.f105909a.cancel(false);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        C41331b c41331b = this.f105909a;
        boolean zDestroy = c41331b != null ? c41331b.destroy() : true;
        AbstractC38963a abstractC38963aM158927i = AbstractC38963a.m158927i();
        if (abstractC38963aM158927i != null) {
            abstractC38963aM158927i.mo158932d();
        }
        if (zDestroy && (zDestroy = super.destroy())) {
            synchronized (z743z.sSync) {
                f105908b = null;
            }
            SpeechUtility utility = SpeechUtility.getUtility();
            if (utility != null) {
                DebugLog.LogD("Destory ivw engine.");
                utility.setParameter(ResourceUtil.ENGINE_DESTROY, "engine_destroy=ivw");
                return zDestroy;
            }
        }
        return zDestroy;
    }

    public int downloadResource(String str, String str2, String str3, FileDownloadListener fileDownloadListener) {
        return this.f105909a.m167281g(str, str2, str3, true, fileDownloadListener);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public String getParameter(String str) {
        if (str == null || !str.startsWith("aimic_on_")) {
            return super.getParameter(str);
        }
        AbstractC38963a abstractC38963aM158927i = AbstractC38963a.m158927i();
        if ("aimic_on_channel".equals(str)) {
            return Integer.toString(AbstractC38963a.m158928l());
        }
        if ("aimic_on_version".equals(str)) {
            return AbstractC38963a.m158929m();
        }
        if (abstractC38963aM158927i != null) {
            return abstractC38963aM158927i.mo158936h(str.substring(9));
        }
        DebugLog.LogE("aimic is null !");
        return null;
    }

    public boolean isListening() {
        return this.f105909a.isListening();
    }

    public int queryResource(String str, RequestListener requestListener) {
        return this.f105909a.m167282h(str, true, requestListener);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean setParameter(String str, String str2) {
        if (str == null || !str.startsWith("aimic_on_")) {
            return super.setParameter(str, str2);
        }
        AbstractC38963a abstractC38963aM158927i = AbstractC38963a.m158927i();
        if (abstractC38963aM158927i != null) {
            if (SpeechConstant.IVW_RESET_AIMIC.equals(str)) {
                abstractC38963aM158927i.mo158939n();
                return false;
            }
            if (abstractC38963aM158927i.mo158930a(str.substring(9), str2) == 0) {
                return true;
            }
        }
        return false;
    }

    public int startListening(WakeuperListener wakeuperListener) {
        this.f105909a.setParameter("params", null);
        this.f105909a.setParameter(this.mSessionParams);
        return this.f105909a.startListening(wakeuperListener);
    }

    public void stopListening() {
        this.f105909a.stopListening();
    }

    public int writeAudio(byte[] bArr, int i11, int i12) {
        C41331b c41331b = this.f105909a;
        if (c41331b != null && c41331b.isListening()) {
            return this.f105909a.writeAudio(bArr, i11, i12);
        }
        DebugLog.LogE("VoiceWakeup writeAudio failed, is not running");
        return ErrorCode.ERROR_ENGINE_CALL_FAIL;
    }

    private VoiceWakeuper(Context context, InitListener initListener) {
        this.f105909a = null;
        this.f105909a = new C41331b(context);
    }
}
