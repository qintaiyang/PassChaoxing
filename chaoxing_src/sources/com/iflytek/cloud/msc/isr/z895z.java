package com.iflytek.cloud.msc.isr;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.GrammarListener;
import com.iflytek.cloud.LexiconListener;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import j90.C35111a;
import java.io.UnsupportedEncodingException;
import m90.C37700a;
import m90.C37701b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z895z extends com.iflytek.cloud.msc.module.z235z {

    /* renamed from: e */
    private static GrammarListener f105932e;

    /* renamed from: f */
    private static LexiconListener f105933f;

    /* renamed from: a */
    private MSCSessionInfo f105934a = new MSCSessionInfo();

    /* renamed from: b */
    private MSCSessionInfo f105935b = new MSCSessionInfo();

    /* renamed from: c */
    private byte[] f105936c = null;

    /* renamed from: d */
    private String f105937d = "";

    private synchronized void writeData(byte[] bArr, int i11, int i12) throws SpeechError {
        int iQISRAudioWrite = MSC.QISRAudioWrite(this.mClientID, bArr, i11, i12, this.f105935b);
        this.f105934a.sesstatus = this.f105935b.sesstatus;
        DebugLog.LogI("QISRAudioWrite length:" + i11);
        if (iQISRAudioWrite != 0) {
            throw new SpeechError(this.f105935b.errorcode);
        }
    }

    /* renamed from: a */
    public int m113252a(String str, String str2, GrammarListener grammarListener, C37700a c37700a) {
        f105932e = grammarListener;
        String string = c37700a.toString();
        String strM154841d = c37700a.m154841d(SpeechConstant.TEXT_ENCODING, "utf-8");
        String strM154841d2 = c37700a.m154841d("pte", "utf-8");
        try {
            byte[] bytes = str2.getBytes(strM154841d);
            C35111a.m139290a("LastDataFlag", null);
            DebugLog.LogD("QISRBuildGrammar begin, garmmar: " + str2);
            int iQISRBuildGrammar = MSC.QISRBuildGrammar(str.getBytes(strM154841d2), bytes, bytes.length, string.getBytes(strM154841d2), "grammarCallBack", this);
            DebugLog.LogD("QISRBuildGrammar leave: " + iQISRBuildGrammar);
            return iQISRBuildGrammar;
        } catch (UnsupportedEncodingException e11) {
            DebugLog.LogE(e11);
            return ErrorCode.ERROR_INVALID_PARAM;
        }
    }

    public synchronized int getAudioVolume() {
        int i11;
        int iQISRGetParam;
        i11 = 0;
        try {
            try {
                iQISRGetParam = MSC.QISRGetParam(this.mClientID, SpeechConstant.VOLUME.getBytes(), this.f105935b);
                try {
                    if (iQISRGetParam == 0) {
                        i11 = Integer.parseInt(new String(new String(this.f105935b.buffer)));
                    } else {
                        DebugLog.LogI("VAD CHECK FALSE");
                    }
                } catch (Exception unused) {
                    DebugLog.LogI("getAudioVolume Exception vadret = " + iQISRGetParam);
                    return i11;
                }
            } catch (Exception unused2) {
                iQISRGetParam = 0;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i11;
    }

    public synchronized int getIntValue(String str) {
        int i11 = 0;
        if (this.mClientID == null) {
            return 0;
        }
        try {
            String stringValue = getStringValue(str);
            if (!TextUtils.isEmpty(stringValue)) {
                i11 = Integer.parseInt(new String(stringValue));
            }
        } catch (Exception e11) {
            DebugLog.LogE(e11);
        }
        return i11;
    }

    public synchronized String getStringValue(String str) {
        char[] cArr = this.mClientID;
        if (cArr == null) {
            return null;
        }
        try {
            if (MSC.QISRGetParam(cArr, str.getBytes(), this.f105934a) == 0) {
                return new String(this.f105934a.buffer);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public synchronized void pushAudioData(byte[] bArr, int i11) throws SpeechError {
        writeData(bArr, i11, 2);
    }

    public synchronized void pushEndFlag() throws SpeechError {
        C35111a.m139290a("LastDataFlag", null);
        DebugLog.LogD("IsrSession pushEndFlag");
        writeData(new byte[0], 0, 4);
    }

    public synchronized boolean setParam(String str, String str2) {
        char[] cArr;
        int iQISRSetParam;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (cArr = this.mClientID) == null) {
            return false;
        }
        try {
            iQISRSetParam = MSC.QISRSetParam(cArr, str.getBytes("utf-8"), str2.getBytes("utf-8"));
        } catch (UnsupportedEncodingException e11) {
            DebugLog.LogE(e11);
            iQISRSetParam = -1;
        }
        return iQISRSetParam == 0;
    }

    public String getAudioUrl() {
        return getStringValue("audio_url");
    }

    public String getSessionID() {
        if (this.mSessionID == null) {
            this.mSessionID = getStringValue("sid");
        }
        return this.mSessionID;
    }

    public int grammarCallBack(int i11, char[] cArr) {
        DebugLog.LogD("grammarCallBack begin, errorCode: " + i11);
        C35111a.m139290a("GetNotifyResult", null);
        GrammarListener grammarListener = f105932e;
        if (grammarListener != null) {
            if (i11 != 0) {
                grammarListener.onBuildFinish("", i11 != 0 ? new SpeechError(i11) : null);
            } else {
                grammarListener.onBuildFinish(String.valueOf(cArr), null);
            }
        }
        DebugLog.LogD("grammarCallBack begin, leave");
        return 0;
    }

    public int lexiconCallBack(int i11, char[] cArr) {
        DebugLog.LogD("lexiconCallBack begin, errorCode: " + i11);
        C35111a.m139290a("GetNotifyResult", null);
        LexiconListener lexiconListener = f105933f;
        if (lexiconListener != null) {
            if (i11 != 0) {
                lexiconListener.onLexiconUpdated(this.f105937d, i11 != 0 ? new SpeechError(i11) : null);
            } else {
                lexiconListener.onLexiconUpdated(this.f105937d, null);
            }
        }
        DebugLog.LogD("lexiconCallBack leave");
        return 0;
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public void sessionEnd(String str) {
        if (this.mClientID == null) {
            return;
        }
        DebugLog.LogD("sessionEnd enter ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DebugLog.LogD("sessionEnd leavel:" + (MSC.QISRSessionEnd(this.mClientID, str.getBytes()) == 0) + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.mClientID = null;
        this.mSessionID = null;
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public int sessionBegin(Context context, String str, com.iflytek.cloud.msc.module.z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        String strM154861e = C37701b.m154861e(context, str, z895zVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DebugLog.LogD("QISRSessionBegin begin, grammar: " + str);
        synchronized (z895z.class) {
            try {
                C35111a.m139290a("MSCSessionBegin", null);
                if (TextUtils.isEmpty(str)) {
                    this.mClientID = MSC.QISRSessionBegin(null, strM154861e.getBytes(z895zVar.getParamEncoding()), this.f105934a);
                } else {
                    this.mClientID = MSC.QISRSessionBegin(str.getBytes(z895zVar.getParamEncoding()), strM154861e.getBytes(z895zVar.getParamEncoding()), this.f105934a);
                }
                C35111a.m139290a("SessionBeginEnd", null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("QISRSessionBegin end: " + this.f105934a.errorcode + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        int i11 = this.f105934a.errorcode;
        if (i11 != 0 && i11 != 10129 && i11 != 10113 && i11 != 10132) {
            throw new SpeechError(i11);
        }
        return i11;
    }

    /* renamed from: a */
    public int m113253a(String str, String str2, LexiconListener lexiconListener, C37700a c37700a) {
        f105933f = lexiconListener;
        this.f105937d = str;
        c37700a.m154843f(SpeechConstant.TEXT_ENCODING, "utf-8", false);
        String strM154841d = c37700a.m154841d(SpeechConstant.TEXT_ENCODING, "utf-8");
        String strM154841d2 = c37700a.m154841d("pte", "utf-8");
        String string = c37700a.toString();
        try {
            byte[] bytes = str2.getBytes(strM154841d);
            DebugLog.LogD("QISRUpdateLexicon begin, name: " + str + "content: " + str2);
            C35111a.m139290a("LastDataFlag", null);
            int iQISRUpdateLexicon = MSC.QISRUpdateLexicon(str.getBytes(strM154841d2), bytes, bytes.length, string.getBytes(strM154841d2), "lexiconCallBack", this);
            DebugLog.LogD("QISRUpdateLexicon leave: " + iQISRUpdateLexicon);
            return iQISRUpdateLexicon;
        } catch (UnsupportedEncodingException e11) {
            DebugLog.LogE(e11);
            return ErrorCode.ERROR_INVALID_PARAM;
        }
    }
}
