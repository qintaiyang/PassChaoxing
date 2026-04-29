package com.iflytek.cloud;

import android.content.Context;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import x861x.C41332c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class SpeechTranscripter extends z743z {
    private static SpeechTranscripter sInstance;
    private C41332c mTranscripter;

    public synchronized int startTranscripting(TranscripterListener transcripterListener) {
        DebugLog.LogD("startTranscripting enter");
        if (this.mTranscripter == null) {
            return 21001;
        }
        if (isTranscripting()) {
            return ErrorCode.ERROR_ENGINE_BUSY;
        }
        this.mTranscripter.setParameter("params", null);
        this.mTranscripter.setParameter("params", this.mSessionParams.toString());
        int iStartTranscripting = this.mTranscripter.startTranscripting(transcripterListener);
        clearOnceParameter();
        return iStartTranscripting;
    }

    private void clearOnceParameter() {
        setParameter("sid", null);
        setParameter(SpeechConstant.IST_AUDIO_UPLOADED, null);
        setParameter(SpeechConstant.IST_SYNC_ID, null);
    }

    public static synchronized SpeechTranscripter createTranscripter(Context context, InitListener initListener) {
        try {
            synchronized (z743z.sSync) {
                try {
                    if (sInstance == null && SpeechUtility.getUtility() != null) {
                        sInstance = new SpeechTranscripter(context, initListener);
                    }
                } finally {
                }
            }
            if (initListener != null) {
                initListener.onInit(0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    public static SpeechTranscripter getTranscripter() {
        return sInstance;
    }

    public void cancel() {
        DebugLog.LogD("cancel enter");
        C41332c c41332c = this.mTranscripter;
        if (c41332c == null || !c41332c.isTranscripting()) {
            DebugLog.LogE("SpeechTranscripter cancel failed, is not running");
        } else {
            this.mTranscripter.cancel(false);
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        C41332c c41332c = this.mTranscripter;
        boolean zDestroy = c41332c != null ? c41332c.destroy() : true;
        if (!zDestroy || !(zDestroy = super.destroy())) {
            return zDestroy;
        }
        synchronized (z743z.sSync) {
            sInstance = null;
        }
        return zDestroy;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public String getParameter(String str) {
        if (this.mTranscripter != null) {
            if ("sid".equalsIgnoreCase(str)) {
                return this.mTranscripter.m167294j();
            }
            if (SpeechConstant.IST_AUDIO_UPLOADED.equalsIgnoreCase(str)) {
                return String.valueOf(this.mTranscripter.m167295k());
            }
            if (SpeechConstant.IST_SYNC_ID.equalsIgnoreCase(str)) {
                return this.mTranscripter.m167294j();
            }
            if (SpeechConstant.IST_AUDIO_PATH.equalsIgnoreCase(str)) {
                return this.mTranscripter.m167293i();
            }
        }
        return super.getParameter(str);
    }

    public boolean isTranscripting() {
        C41332c c41332c = this.mTranscripter;
        return c41332c != null && c41332c.isTranscripting();
    }

    public void stopTranscripting() {
        DebugLog.LogD("stopTranscripting enter");
        C41332c c41332c = this.mTranscripter;
        if (c41332c == null || !c41332c.isTranscripting()) {
            DebugLog.LogE("SpeechTranscripter stopListening failed, is not running");
        } else {
            this.mTranscripter.stopTranscripting();
        }
    }

    public boolean writeAudio(byte[] bArr, int i11, int i12) {
        C41332c c41332c = this.mTranscripter;
        if (c41332c != null && c41332c.isTranscripting()) {
            return this.mTranscripter.writeAudio(bArr, i11, i12);
        }
        DebugLog.LogE("SpeechTranscripter writeAudio failed, is not running");
        return false;
    }

    public SpeechTranscripter(Context context, InitListener initListener) {
        this.mTranscripter = null;
        if (MSC.isLoaded()) {
            this.mTranscripter = new C41332c(context);
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean setParameter(String str, String str2) {
        return super.setParameter(str, str2);
    }
}
