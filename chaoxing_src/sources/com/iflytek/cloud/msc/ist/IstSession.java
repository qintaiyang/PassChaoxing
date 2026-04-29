package com.iflytek.cloud.msc.ist;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import j90.C35111a;
import java.io.UnsupportedEncodingException;
import m90.C37701b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IstSession extends z235z {
    private static final int IST_AUDIO_SAMPLE_CONTINUE = 2;
    private static final int IST_AUDIO_SAMPLE_LAST = 4;
    private MSCSessionInfo mSessionOut = new MSCSessionInfo();
    private MSCSessionInfo mWriteout = new MSCSessionInfo();
    private byte[] mResult = null;

    public static int getIntByTag(String str) {
        try {
            String stringByTag = getStringByTag(str);
            if (TextUtils.isEmpty(stringByTag)) {
                return 0;
            }
            return Integer.parseInt(stringByTag);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getStringByTag(String str) {
        try {
            MSCSessionInfo mSCSessionInfo = new MSCSessionInfo();
            if (MSC.QISRGetParam(null, str.getBytes(), mSCSessionInfo) == 0) {
                return new String(mSCSessionInfo.buffer).trim();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private synchronized void writeData(byte[] bArr, int i11, int i12) throws SpeechError {
        int iQISRAudioWrite = MSC.QISRAudioWrite(this.mClientID, bArr, i11, i12, this.mWriteout);
        this.mSessionOut.sesstatus = this.mWriteout.sesstatus;
        DebugLog.LogI("QISRAudioWrite length:" + i11 + ", aus=" + i12);
        if (iQISRAudioWrite != 0) {
            throw new SpeechError(this.mWriteout.errorcode);
        }
    }

    public synchronized int getAudioVolume() {
        int i11;
        int iQISRGetParam;
        i11 = 0;
        try {
            try {
                iQISRGetParam = MSC.QISRGetParam(this.mClientID, SpeechConstant.VOLUME.getBytes(), this.mWriteout);
                try {
                    if (iQISRGetParam == 0) {
                        i11 = Integer.parseInt(new String(new String(this.mWriteout.buffer)));
                    } else {
                        DebugLog.LogI("VAD CHECK FALSE");
                    }
                } catch (Exception unused) {
                    DebugLog.LogD("getAudioVolume Exception vadret = " + iQISRGetParam);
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

    public synchronized int getEpStatus() {
        return this.mWriteout.epstatues;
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
            if (MSC.QISRGetParam(cArr, str.getBytes(), this.mSessionOut) == 0) {
                return new String(this.mSessionOut.buffer);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public synchronized boolean hasResult() {
        return this.mSessionOut.sesstatus == 0;
    }

    public synchronized void pushAudioData(byte[] bArr, int i11) throws SpeechError {
        writeData(bArr, i11, 2);
    }

    public synchronized void pushEndFlag() throws SpeechError {
        C35111a.m139290a("LastDataFlag", null);
        DebugLog.LogD("IstSession pushEndFlag");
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

    public byte[] getResultData() {
        return this.mResult;
    }

    public String getSessionID() {
        if (this.mSessionID == null) {
            this.mSessionID = getStringValue("sid");
        }
        return this.mSessionID;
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

    public z235z.z895z getStatus() throws SpeechError {
        boolean z11;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mResult = MSC.QISRGetResult(this.mClientID, this.mSessionOut);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("QISRGetResult leave: ");
        if (this.mResult != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        sb2.append(" time:");
        sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        DebugLog.LogI(sb2.toString());
        MSCSessionInfo mSCSessionInfo = this.mSessionOut;
        int i11 = mSCSessionInfo.errorcode;
        if (i11 == 0) {
            int i12 = mSCSessionInfo.rsltstatus;
            if (i12 != 0) {
                if (i12 != 2) {
                    if (i12 != 5) {
                        return z235z.z895z.noResult;
                    }
                    DebugLog.LogD("ResultStatus: resultOver" + i12);
                    return z235z.z895z.resultOver;
                }
                DebugLog.LogI("ResultStatus: noResult" + i12);
                return z235z.z895z.noResult;
            }
            DebugLog.LogD("ResultStatus: hasResult" + i12);
            return z235z.z895z.hasResult;
        }
        DebugLog.LogE("Result: error errorcode is " + i11);
        throw new SpeechError(i11);
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public int sessionBegin(Context context, String str, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        String strM154867k = C37701b.m154867k(context, str, z895zVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (IstSession.class) {
            try {
                C35111a.m139290a("MSCSessionBegin", null);
                if (TextUtils.isEmpty(str)) {
                    DebugLog.LogD(strM154867k);
                    this.mClientID = MSC.QISRSessionBegin(null, strM154867k.getBytes(z895zVar.getParamEncoding()), this.mSessionOut);
                } else {
                    this.mClientID = MSC.QISRSessionBegin(str.getBytes(z895zVar.getParamEncoding()), strM154867k.getBytes(z895zVar.getParamEncoding()), this.mSessionOut);
                    DebugLog.LogD("sessionBegin grammarId:" + str);
                }
                C35111a.m139290a("SessionBeginEnd", null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("sessionBegin ErrCode:" + this.mSessionOut.errorcode + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        int i11 = this.mSessionOut.errorcode;
        if (i11 != 0 && i11 != 10129 && i11 != 10113 && i11 != 10132) {
            throw new SpeechError(i11);
        }
        return i11;
    }

    public synchronized int getIntValue(String str, int i11) {
        if (this.mClientID == null) {
            return i11;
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
}
