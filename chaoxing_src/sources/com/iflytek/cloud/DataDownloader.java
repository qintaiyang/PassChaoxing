package com.iflytek.cloud;

import android.content.Context;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import o90.HandlerC38120a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DataDownloader extends z963z {
    @Override // com.iflytek.cloud.msc.module.z963z
    /* renamed from: d */
    public boolean mo113217d() {
        return true;
    }

    public int downloadData(SpeechListener speechListener) {
        try {
            this.f106039c = new HandlerC38120a(this.f106037a, this.mSessionParams, m113292a("download"));
            ((HandlerC38120a) this.f106039c).m156904a(new z963z.z895z(speechListener));
            return 0;
        } catch (SpeechError e11) {
            int errorCode = e11.getErrorCode();
            DebugLog.LogE(e11);
            return errorCode;
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return ErrorCode.ERROR_UNKNOWN;
        }
    }

    public DataDownloader(Context context) {
        super(context);
    }
}
