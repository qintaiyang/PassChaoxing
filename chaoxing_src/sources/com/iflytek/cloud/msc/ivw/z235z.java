package com.iflytek.cloud.msc.ivw;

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
public class z235z extends com.iflytek.cloud.msc.module.z235z {

    /* renamed from: a */
    private MSCSessionInfo f105942a = new MSCSessionInfo();

    /* renamed from: b */
    private MSCSessionInfo f105943b = new MSCSessionInfo();

    private synchronized void writeData(byte[] bArr, int i11, int i12) throws SpeechError {
        int iQIVWAudioWrite = MSC.QIVWAudioWrite(this.mClientID, bArr, i11, i12, this.f105943b);
        this.f105942a.sesstatus = this.f105943b.sesstatus;
        DebugLog.LogI("QIVWAudioWrite length:" + i11);
        if (iQIVWAudioWrite != 0) {
            throw new SpeechError(this.f105943b.errorcode);
        }
    }

    public synchronized void pushAudioData(byte[] bArr, int i11) throws SpeechError {
        writeData(bArr, i11, 2);
    }

    public synchronized void pushEndFlag() throws SpeechError {
        C35111a.m139290a("LastDataFlag", null);
        DebugLog.LogD("ivw session pushEndFlag");
        writeData(new byte[0], 0, 4);
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public void sessionEnd(String str) {
        if (this.mClientID == null) {
            return;
        }
        DebugLog.LogD("sessionEnd enter ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DebugLog.LogD("sessionEnd leave: " + (MSC.QIVWSessionEnd(this.mClientID, str.getBytes()) == 0) + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.mClientID = null;
        this.mSessionID = null;
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public int sessionBegin(Context context, String str, com.iflytek.cloud.msc.module.z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        String strM154871o = C37701b.m154871o(context, str, z895zVar);
        String strM154840c = z895zVar.getParam().m154840c(SpeechConstant.CLOUD_GRAMMAR);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DebugLog.LogD("ivw sessionbegin begin");
        C35111a.m139290a("MSCSessionBegin", null);
        if (TextUtils.isEmpty(strM154840c)) {
            this.mClientID = MSC.QIVWSessionBegin(null, strM154871o.getBytes(z895zVar.getParamEncoding()), this.f105942a);
        } else {
            this.mClientID = MSC.QIVWSessionBegin(strM154840c.getBytes(z895zVar.getParamEncoding()), strM154871o.getBytes(z895zVar.getParamEncoding()), this.f105942a);
        }
        C35111a.m139290a("SessionBeginEnd", null);
        DebugLog.LogD("ivw sessionBegin ErrCode:" + this.f105942a.errorcode + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        int i11 = this.f105942a.errorcode;
        if (i11 != 0 && i11 != 10129 && i11 != 10113 && i11 != 10132) {
            throw new SpeechError(i11);
        }
        return i11;
    }
}
