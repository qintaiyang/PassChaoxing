package com.iflytek.cloud.msc.module;

import android.content.Context;
import com.iflytek.cloud.SpeechError;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class z235z {
    public static final String TAG_AUDIO_URL = "audio_url";
    public static final String TAG_SID = "sid";
    public char[] mClientID = null;
    public String mSessionID = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum z895z {
        hasResult,
        undefined_1,
        noResult,
        undefined_3,
        undefined_4,
        resultOver
    }

    public abstract int sessionBegin(Context context, String str, com.iflytek.cloud.msc.module.z895z z895zVar) throws SpeechError, UnsupportedEncodingException;

    public abstract void sessionEnd(String str);

    public String getClientID() {
        char[] cArr = this.mClientID;
        if (cArr != null) {
            return new String(cArr);
        }
        return null;
    }
}
