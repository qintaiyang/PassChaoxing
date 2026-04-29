package com.iflytek.cloud;

import android.content.Context;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import x861x.C41339j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeechEvaluator extends z743z {

    /* renamed from: b */
    private static SpeechEvaluator f105873b;

    /* renamed from: a */
    private C41339j f105874a;

    public int startEvaluating(String str, String str2, EvaluatorListener evaluatorListener) {
        C41339j c41339j = this.f105874a;
        if (c41339j == null) {
            return 21001;
        }
        c41339j.setParameter(this.mSessionParams);
        return this.f105874a.startEvaluating(str, str2, evaluatorListener);
    }

    public static SpeechEvaluator createEvaluator(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105873b == null && SpeechUtility.getUtility() != null) {
                    f105873b = new SpeechEvaluator(context, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105873b;
    }

    public static SpeechEvaluator getEvaluator() {
        return f105873b;
    }

    public void cancel() {
        C41339j c41339j = this.f105874a;
        if (c41339j == null || !c41339j.isEvaluating()) {
            return;
        }
        this.f105874a.cancel(false);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        C41339j c41339j = this.f105874a;
        boolean zDestroy = c41339j != null ? c41339j.destroy() : true;
        if (!zDestroy || !(zDestroy = super.destroy())) {
            return zDestroy;
        }
        synchronized (z743z.sSync) {
            f105873b = null;
        }
        return zDestroy;
    }

    public boolean isEvaluating() {
        C41339j c41339j = this.f105874a;
        return c41339j != null && c41339j.isEvaluating();
    }

    public void stopEvaluating() {
        C41339j c41339j = this.f105874a;
        if (c41339j == null || !c41339j.isEvaluating()) {
            DebugLog.LogE("SpeechEvaluator stopEvaluating failed, is not running");
        } else {
            this.f105874a.stopEvaluating();
        }
    }

    public boolean writeAudio(byte[] bArr, int i11, int i12) {
        C41339j c41339j = this.f105874a;
        if (c41339j != null && c41339j.isEvaluating()) {
            return this.f105874a.writeAudio(bArr, i11, i12);
        }
        DebugLog.LogE("SpeechEvaluator writeAudio failed, is not running");
        return false;
    }

    public SpeechEvaluator(Context context, InitListener initListener) {
        this.f105874a = null;
        this.f105874a = new C41339j(context);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public String getParameter(String str) {
        return super.getParameter(str);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean setParameter(String str, String str2) {
        return super.setParameter(str, str2);
    }

    public int startEvaluating(byte[] bArr, String str, EvaluatorListener evaluatorListener) {
        C41339j c41339j = this.f105874a;
        if (c41339j == null) {
            return 21001;
        }
        c41339j.setParameter(this.mSessionParams);
        return this.f105874a.startEvaluating(bArr, str, evaluatorListener);
    }
}
