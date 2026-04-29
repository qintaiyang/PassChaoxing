package com.iflytek.cloud;

import android.content.Context;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import x861x.C41336g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeakerVerifier extends z743z {

    /* renamed from: b */
    private static SpeakerVerifier f105869b;

    /* renamed from: a */
    private C41336g f105870a;

    public static SpeakerVerifier createVerifier(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105869b == null && SpeechUtility.getUtility() != null) {
                    f105869b = new SpeakerVerifier(context, initListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105869b;
    }

    public static SpeakerVerifier getVerifier() {
        return f105869b;
    }

    public void cancel() {
        C41336g c41336g = this.f105870a;
        if (c41336g == null || !c41336g.isListening()) {
            return;
        }
        this.f105870a.cancel(false);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        C41336g c41336g = this.f105870a;
        boolean zDestroy = c41336g != null ? c41336g.destroy() : true;
        if (!zDestroy || !(zDestroy = super.destroy())) {
            return zDestroy;
        }
        synchronized (z743z.sSync) {
            f105869b = null;
        }
        return zDestroy;
    }

    public String generatePassword(int i11) {
        C41336g c41336g = this.f105870a;
        if (c41336g != null) {
            return c41336g.generatePassword(i11);
        }
        DebugLog.LogE("SpeakerVerifier getPasswordList failed, is not running");
        return null;
    }

    public void getPasswordList(SpeechListener speechListener) {
        C41336g c41336g = this.f105870a;
        if (c41336g == null) {
            DebugLog.LogE("SpeakerVerifier getPasswordList failed, is not running");
            return;
        }
        c41336g.setParameter("params", null);
        this.mSessionParams.m154843f("subject", SpeechConstant.ENG_IVP, true);
        this.mSessionParams.m154843f("rse", "gb2312", false);
        this.f105870a.setParameter(this.mSessionParams);
        this.f105870a.getPasswordList(speechListener);
    }

    public boolean isListening() {
        C41336g c41336g = this.f105870a;
        return c41336g != null && c41336g.isListening();
    }

    public int sendRequest(String str, String str2, SpeechListener speechListener) {
        return this.f105870a.setParameter(this.mSessionParams) ? this.f105870a.sendRequest(str, str2, speechListener) : ErrorCode.ERROR_INVALID_PARAM;
    }

    public int startListening(VerifierListener verifierListener) {
        C41336g c41336g = this.f105870a;
        if (c41336g == null) {
            return 21001;
        }
        c41336g.setParameter(this.mSessionParams);
        return this.f105870a.startListening(verifierListener);
    }

    public void stopListening() {
        C41336g c41336g = this.f105870a;
        if (c41336g == null || !c41336g.isListening()) {
            DebugLog.LogE("SpeakerVerifier stopListening failed, is not running");
        } else {
            this.f105870a.stopListening();
        }
    }

    public int writeAudio(byte[] bArr, int i11, int i12) {
        C41336g c41336g = this.f105870a;
        if (c41336g != null && c41336g.isListening()) {
            return this.f105870a.writeAudio(bArr, i11, i12);
        }
        DebugLog.LogE("SpeakerVerifier writeAudio failed, is not running");
        return ErrorCode.ERROR_ENGINE_CALL_FAIL;
    }

    public SpeakerVerifier(Context context, InitListener initListener) {
        this.f105870a = null;
        this.f105870a = new C41336g(context);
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
