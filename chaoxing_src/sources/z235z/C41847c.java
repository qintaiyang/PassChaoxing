package z235z;

import android.content.Context;
import android.os.SystemClock;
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
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z235z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41847c extends z235z {

    /* renamed from: g */
    public MSCSessionInfo f151891g = new MSCSessionInfo();

    /* renamed from: h */
    public MSCSessionInfo f151892h = new MSCSessionInfo();

    /* renamed from: i */
    public MSCSessionInfo f151893i = new MSCSessionInfo();

    /* renamed from: j */
    public byte[] f151894j = null;

    /* renamed from: b */
    public synchronized boolean m169238b() {
        return this.f151891g.epstatues >= 3;
    }

    public synchronized int getAudioVolume() {
        int i11;
        int iQISVGetParam;
        i11 = 0;
        try {
            try {
                iQISVGetParam = MSC.QISVGetParam(this.mClientID, SpeechConstant.VOLUME.getBytes(), this.f151892h);
                try {
                    if (iQISVGetParam == 0) {
                        i11 = Integer.parseInt(new String(new String(this.f151892h.buffer)));
                    } else {
                        DebugLog.LogI("VAD CHECK FALSE");
                    }
                } catch (Exception unused) {
                    DebugLog.LogI("getAudioVolume Exception vadret = " + iQISVGetParam);
                    return i11;
                }
            } catch (Exception unused2) {
                iQISVGetParam = 0;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i11;
    }

    public synchronized String getStringValue(String str) {
        char[] cArr = this.mClientID;
        if (cArr == null) {
            return null;
        }
        try {
            if (MSC.QISVGetParam(cArr, str.getBytes(), this.f151891g) == 0) {
                return new String(this.f151891g.buffer);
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
        DebugLog.LogD("IsvSession pushEndFlag");
        writeData(new byte[0], 0, 4);
    }

    public final synchronized void writeData(byte[] bArr, int i11, int i12) throws SpeechError {
        int iQISVAudioWrite = MSC.QISVAudioWrite(this.mClientID, null, bArr, i11, i12, this.f151891g);
        DebugLog.LogI("QISVAudioWrite error:" + iQISVAudioWrite);
        if (iQISVAudioWrite != 0) {
            throw new SpeechError(iQISVAudioWrite);
        }
    }

    public byte[] getResultData() {
        return this.f151894j;
    }

    public String getSessionID() {
        if (this.mSessionID == null) {
            this.mSessionID = getStringValue("sid");
        }
        return this.mSessionID;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z235z.z895z getStatus() throws SpeechError {
        Date date = new Date();
        this.f151894j = MSC.QISVGetResult(this.mClientID, null, this.f151891g);
        Date date2 = new Date();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("QISVGetResult leavel:");
        sb2.append(this.f151894j != null);
        sb2.append(" time:");
        sb2.append(date2.getTime() - date.getTime());
        DebugLog.LogI(sb2.toString());
        MSCSessionInfo mSCSessionInfo = this.f151891g;
        int i11 = mSCSessionInfo.errorcode;
        if (i11 != 0) {
            DebugLog.LogE("Result: error errorcode is " + i11);
            throw new SpeechError(i11);
        }
        int i12 = mSCSessionInfo.rsltstatus;
        if (i12 == 0) {
            if (this.f151894j != null) {
                DebugLog.LogD("ResultStatus: hasResult" + i12);
                return z235z.z895z.hasResult;
            }
        } else {
            if (i12 == 1) {
                DebugLog.LogD("ResultStatus: noResult" + i12);
                throw new SpeechError(20005);
            }
            if (i12 == 5) {
            }
        }
        return z235z.z895z.noResult;
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public void sessionEnd(String str) {
        if (this.mClientID == null) {
            return;
        }
        DebugLog.LogD("isv sessionEnd enter ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DebugLog.LogD("isv sessionEnd leave:" + (MSC.QISVSessionEnd(this.mClientID, str.getBytes()) == 0) + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.mClientID = null;
        this.mSessionID = null;
    }

    /* renamed from: a */
    public int m169237a(Context context, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bytes;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM154840c = z895zVar.getParam().m154840c(SpeechConstant.ISV_VID);
        String strM154870n = C37701b.m154870n(context, z895zVar);
        DebugLog.LogD("sendRequest enter ");
        C35111a.m139290a("LastDataFlag", null);
        if (strM154840c == null) {
            bytes = null;
        } else {
            bytes = strM154840c.getBytes(z895zVar.getParamEncoding());
        }
        char[] cArrQISVQueDelModel = MSC.QISVQueDelModel(bytes, strM154870n.getBytes(z895zVar.getParamEncoding()), this.f151893i);
        C35111a.m139290a("GetNotifyResult", null);
        MSC.QISVQueDelModelRelease(cArrQISVQueDelModel);
        MSCSessionInfo mSCSessionInfo = this.f151893i;
        int i11 = mSCSessionInfo.errorcode;
        if (i11 == 0) {
            if (C40111a.f146200j.equals(new String(mSCSessionInfo.buffer))) {
                i11 = 0;
            } else {
                i11 = -1;
            }
        }
        DebugLog.LogD("sendRequest leave:" + i11 + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        if (i11 != 0 && -1 != i11) {
            throw new SpeechError(i11);
        }
        return i11;
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public int sessionBegin(Context context, String str, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bytes;
        String strM154870n = C37701b.m154870n(context, z895zVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C35111a.m139290a("MSCSessionBegin", null);
        DebugLog.LogD("QISVSessionBegin begin");
        byte[] bytes2 = strM154870n.getBytes(z895zVar.getParamEncoding());
        if (str == null) {
            bytes = null;
        } else {
            bytes = str.getBytes(z895zVar.getParamEncoding());
        }
        this.mClientID = MSC.QISVSessionBegin(bytes2, bytes, this.f151891g);
        C35111a.m139290a("SessionBeginEnd", null);
        DebugLog.LogD("QISVSessionBegin ret: " + this.f151891g.errorcode + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        int i11 = this.f151891g.errorcode;
        if (i11 != 0 && i11 != 10129 && i11 != 10113 && i11 != 10132) {
            throw new SpeechError(i11);
        }
        return 0;
    }
}
