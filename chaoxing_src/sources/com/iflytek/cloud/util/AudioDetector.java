package com.iflytek.cloud.util;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.util.LinkedHashMap;
import m90.C37700a;
import p972u.C40406a;
import p972u.C40407b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AudioDetector {
    public static final int DEF_BOS = 2000;
    public static final String DEF_ENGINE_TYPE = "fixfront";
    public static final int DEF_EOS = 700;
    public static final int DEF_RATE = 16000;
    public static final String EARLY_START = "early_start";
    public static final int MAX_BUF_LEN = 32768;
    public static final String REDUCE_FLOW = "vad_reduce_flow";
    public static final String RESET_SENTENCE = "reset_sentence";
    public static final String RES_PATH = "vad_res_path";
    public static final String SUB_TIMEOUT = "sub_timeout";
    public static final String THRESHOLD = "threshold";
    public static final String TYPE_FIXFRONT = "fixfront";
    public static final String TYPE_META = "meta";
    public static final String VAD_ENGINE = "vad_engine";

    /* renamed from: a */
    protected static AudioDetector f106084a;

    /* renamed from: b */
    protected static Object f106085b = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DetectorResult {
        public static final int STATUS_BOS = 3;
        public static final int STATUS_EOS = 2;
        public static final int STATUS_OK = 0;
        public static final int STATUS_START = 1;
        public static final int STATUS_TIMEOUT = 4;
        public static final int SUB_END = 2;
        public static final int SUB_OK = 0;
        public static final int SUB_START = 1;
        public static final int SUB_STARTEND = 3;
        public byte[] buffer = null;
        public int offset = 0;
        public int length = 0;
        public int status = 0;
        public int sub = 0;
        public final LinkedHashMap<Integer, Integer> subs = new LinkedHashMap<>();
        public int volume = 0;
        public boolean voice = false;
        public int quality = 0;
        public int start = 0;
        public int end = 0;
        public int error = 0;
        public float confidence = 1.0f;
    }

    /* renamed from: a */
    private static AudioDetector m113313a(Context context, String str) {
        C37700a c37700a = new C37700a();
        c37700a.m154852r(str);
        String strM154840c = c37700a.m154840c(SpeechConstant.LIB_NAME);
        if (!TextUtils.isEmpty(strM154840c) && !m113314a(strM154840c)) {
            DebugLog.LogE("detector factory load library failed: " + strM154840c);
            return null;
        }
        String strM154841d = c37700a.m154841d(VAD_ENGINE, "fixfront");
        if ("fixfront".equalsIgnoreCase(strM154841d)) {
            return new C40407b(context, str);
        }
        if ("meta".equalsIgnoreCase(strM154841d)) {
            return new C40406a(context, str);
        }
        DebugLog.LogE("detector factory unmatched engine type: " + strM154841d);
        return null;
    }

    public abstract boolean destroy();

    public abstract DetectorResult detect(byte[] bArr, int i11, int i12, boolean z11);

    public abstract void reset();

    public abstract void setParameter(String str, String str2);

    public static AudioDetector createDetector(Context context, String str) {
        DebugLog.LogD("createDetector enter, context: " + context + ", param: " + str);
        synchronized (f106085b) {
            try {
                if (f106084a == null) {
                    f106084a = m113313a(context, str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("createDetector leave");
        return f106084a;
    }

    public static AudioDetector getDetector() {
        synchronized (f106085b) {
            DebugLog.LogD("getDetector enter");
        }
        return f106084a;
    }

    public AudioDetector(Context context, String str) {
    }

    /* renamed from: a */
    private static boolean m113314a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable th2) {
            DebugLog.LogE("Load library failed.");
            th2.printStackTrace();
            return false;
        }
    }
}
