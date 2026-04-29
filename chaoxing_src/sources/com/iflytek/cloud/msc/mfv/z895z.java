package com.iflytek.cloud.msc.mfv;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import j90.C35111a;
import java.io.UnsupportedEncodingException;
import m90.C37701b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class z895z extends com.iflytek.cloud.msc.module.z235z {

    /* renamed from: a */
    private MSCSessionInfo f106015a = new MSCSessionInfo();

    /* renamed from: b */
    private MSCSessionInfo f106016b = new MSCSessionInfo();

    /* renamed from: c */
    private byte[] f106017c = null;

    /* renamed from: a */
    public synchronized void m113291a(StringBuffer stringBuffer, byte[] bArr, int i11, boolean z11) throws SpeechError {
        try {
            StringBuffer stringBuffer2 = new StringBuffer(stringBuffer.toString());
            stringBuffer2.append(",data_status=");
            if (z11) {
                stringBuffer2.append(1);
            } else {
                stringBuffer2.append(2);
            }
            DebugLog.LogS("pushAudioData, param:" + stringBuffer2.toString());
            m113289a(stringBuffer2.toString(), bArr, i11);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized int getAudioVolume() {
        int i11;
        int iQMFVGetParam;
        i11 = 0;
        try {
            try {
                iQMFVGetParam = MSC.QMFVGetParam(this.mClientID, SpeechConstant.VOLUME.getBytes(), this.f106016b);
                try {
                    if (iQMFVGetParam == 0) {
                        i11 = Integer.parseInt(new String(new String(this.f106016b.buffer)));
                    } else {
                        DebugLog.LogI("VAD CHECK FALSE");
                    }
                } catch (Exception unused) {
                    DebugLog.LogI("getAudioVolume Exception vadret = " + iQMFVGetParam);
                    return i11;
                }
            } catch (Exception unused2) {
                iQMFVGetParam = 0;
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
            if (MSC.QMFVGetParam(cArr, str.getBytes(), this.f106015a) == 0) {
                return new String(this.f106015a.buffer);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public synchronized boolean setParam(String str, String str2) {
        char[] cArr;
        int iQMFVSetParam;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (cArr = this.mClientID) == null) {
            return false;
        }
        try {
            iQMFVSetParam = MSC.QMFVSetParam(cArr, str.getBytes("utf-8"), str2.getBytes("utf-8"));
        } catch (UnsupportedEncodingException e11) {
            DebugLog.LogE(e11);
            iQMFVSetParam = -1;
        }
        return iQMFVSetParam == 0;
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
        DebugLog.LogD("sessionEnd leavel:" + (MSC.QMFVSessionEnd(this.mClientID, str.getBytes()) == 0) + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.mClientID = null;
        this.mSessionID = null;
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public int sessionBegin(Context context, String str, com.iflytek.cloud.msc.module.z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        String strM154874r = C37701b.m154874r(context, str, z895zVar);
        DebugLog.LogS("sessionBegin Params:" + strM154874r);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C35111a.m139290a("MSCSessionBegin", null);
        synchronized (z895z.class) {
            this.mClientID = MSC.QMFVSessionBegin(strM154874r.getBytes(z895zVar.getParamEncoding()), this.f106015a);
        }
        C35111a.m139290a("SessionBeginEnd", null);
        DebugLog.LogD("sessionBegin ErrCode:" + this.f106015a.errorcode + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        int i11 = this.f106015a.errorcode;
        if (i11 != 0 && i11 != 10129 && i11 != 10113 && i11 != 10132) {
            throw new SpeechError(i11);
        }
        return i11;
    }

    /* renamed from: a */
    public synchronized void m113290a(String str) throws SpeechError {
        C35111a.m139290a("LastDataFlag", null);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ssub=" + str);
        stringBuffer.append(",data_status=4");
        DebugLog.LogD("mfv pushEndFlag, param:" + stringBuffer.toString());
        m113289a(stringBuffer.toString(), new byte[0], 0);
    }

    /* renamed from: a */
    private synchronized void m113289a(String str, byte[] bArr, int i11) throws SpeechError {
        int iQMFVDataWrite = MSC.QMFVDataWrite(this.mClientID, str.getBytes(), bArr, i11, this.f106016b);
        this.f106015a.sesstatus = this.f106016b.sesstatus;
        DebugLog.LogI("QISRAudioWrite length:" + i11);
        if (iQMFVDataWrite != 0) {
            throw new SpeechError(this.f106016b.errorcode);
        }
    }
}
