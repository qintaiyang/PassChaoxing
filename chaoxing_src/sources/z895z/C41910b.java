package z895z;

import android.content.Context;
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
import java.util.Date;
import m90.C37701b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z895z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41910b extends z235z {

    /* renamed from: g */
    public MSCSessionInfo f152166g = new MSCSessionInfo();

    /* renamed from: h */
    public MSCSessionInfo f152167h = new MSCSessionInfo();

    /* renamed from: i */
    public byte[] f152168i = null;

    private synchronized void writeData(byte[] bArr, int i11, int i12) throws SpeechError {
        DebugLog.LogI("QISEAudioWrite enter, length: " + i11);
        int iQISEAudioWrite = MSC.QISEAudioWrite(this.mClientID, bArr, i11, i12, this.f152167h);
        DebugLog.LogI("QISEAudioWrite leave: " + iQISEAudioWrite);
        this.f152166g.sesstatus = this.f152167h.sesstatus;
        if (iQISEAudioWrite != 0) {
            throw new SpeechError(this.f152167h.errorcode);
        }
    }

    /* renamed from: b */
    public synchronized void m169487b(byte[] bArr, byte[] bArr2) throws SpeechError {
        DebugLog.LogD("QISETextPut enter");
        int iQISETextPut = MSC.QISETextPut(this.mClientID, bArr, bArr2);
        DebugLog.LogD("QISETextPut leave: " + iQISETextPut);
        if (iQISETextPut != 0) {
            throw new SpeechError(iQISETextPut);
        }
    }

    public synchronized int getAudioVolume() {
        int iQISEGetParam;
        char[] cArr = this.mClientID;
        int i11 = 0;
        if (cArr == null) {
            return 0;
        }
        try {
            iQISEGetParam = MSC.QISEGetParam(cArr, SpeechConstant.VOLUME.getBytes(), this.f152167h);
        } catch (Throwable unused) {
            iQISEGetParam = 0;
        }
        try {
            if (iQISEGetParam == 0) {
                i11 = Integer.parseInt(new String(new String(this.f152167h.buffer)));
            } else {
                DebugLog.LogI("VAD CHECK FALSE");
            }
        } catch (Throwable unused2) {
            DebugLog.LogI("getAudioVolume Exception vadret = " + iQISEGetParam);
            return i11;
        }
        return i11;
    }

    public synchronized int getEpStatus() {
        return this.f152167h.epstatues;
    }

    public synchronized String getStringValue(String str) {
        char[] cArr = this.mClientID;
        if (cArr == null) {
            return null;
        }
        try {
            if (MSC.QISEGetParam(cArr, str.getBytes(), this.f152166g) == 0) {
                return new String(this.f152166g.buffer);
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
        DebugLog.LogD("IseSession pushEndFlag");
        writeData(new byte[0], 0, 4);
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public int sessionBegin(Context context, String str, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        this.mClientID = null;
        String strM154866j = C37701b.m154866j(context, z895zVar);
        C35111a.m139290a("MSCSessionBegin", null);
        DebugLog.LogD("QISESessionBegin enter");
        if (TextUtils.isEmpty(str)) {
            this.mClientID = MSC.QISESessionBegin(strM154866j.getBytes(z895zVar.getParamEncoding()), null, this.f152166g);
        } else {
            this.mClientID = MSC.QISESessionBegin(strM154866j.getBytes(z895zVar.getParamEncoding()), str.getBytes(z895zVar.getParamEncoding()), this.f152166g);
            DebugLog.LogD("sessionBegin userModelId:" + str);
        }
        DebugLog.LogD("QISESessionBegin leave: " + this.f152166g.errorcode);
        C35111a.m139290a("SessionBeginEnd", null);
        int i11 = this.f152166g.errorcode;
        if (i11 == 0 || i11 == 10129 || i11 == 10113 || i11 == 10132) {
            return i11;
        }
        throw new SpeechError(i11);
    }

    /* renamed from: a */
    public z235z.z895z m169486a() throws SpeechError {
        Date date = new Date();
        this.f152168i = MSC.QISEGetResult(this.mClientID, this.f152166g);
        Date date2 = new Date();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("QISRGetResult leave: ");
        sb2.append(this.f152168i != null);
        sb2.append(" time:");
        sb2.append(date2.getTime() - date.getTime());
        DebugLog.LogI(sb2.toString());
        MSCSessionInfo mSCSessionInfo = this.f152166g;
        int i11 = mSCSessionInfo.errorcode;
        if (i11 != 0) {
            DebugLog.LogE("Result: error " + i11);
            throw new SpeechError(i11);
        }
        int i12 = mSCSessionInfo.rsltstatus;
        if (i12 == 0) {
            DebugLog.LogD("ResultStatus: hasResult" + i12);
            return z235z.z895z.hasResult;
        }
        if (i12 == 2) {
            DebugLog.LogI("ResultStatus: noResult" + i12);
            return z235z.z895z.noResult;
        }
        if (i12 != 5) {
            DebugLog.LogD("IseSession getResult get unmatched result status: " + i12);
            return z235z.z895z.noResult;
        }
        DebugLog.LogD("ResultStatus: resultOver" + i12);
        return z235z.z895z.resultOver;
    }

    public byte[] getResultData() {
        return this.f152168i;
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
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        DebugLog.LogD("ISESessionEnd enter ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DebugLog.LogD("ISESessionEnd leave: " + MSC.QISESessionEnd(this.mClientID, str.getBytes()) + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.mClientID = null;
        this.mSessionID = null;
    }
}
