package z895z;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import j90.C6091a;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import m90.C6253b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z895z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7937b extends z235z {

    /* renamed from: g */
    public MSCSessionInfo f24874g = new MSCSessionInfo();

    /* renamed from: h */
    public MSCSessionInfo f24875h = new MSCSessionInfo();

    /* renamed from: i */
    public byte[] f24876i = null;

    private synchronized void writeData(byte[] bArr, int i9, int i10) throws SpeechError {
        DebugLog.LogI("QISEAudioWrite enter, length: " + i9);
        int iQISEAudioWrite = MSC.QISEAudioWrite(((z235z) this).mClientID, bArr, i9, i10, this.f24875h);
        DebugLog.LogI("QISEAudioWrite leave: " + iQISEAudioWrite);
        this.f24874g.sesstatus = this.f24875h.sesstatus;
        if (iQISEAudioWrite != 0) {
            throw new SpeechError(this.f24875h.errorcode);
        }
    }

    /* renamed from: b */
    public synchronized void m26325b(byte[] bArr, byte[] bArr2) throws SpeechError {
        DebugLog.LogD("QISETextPut enter");
        int iQISETextPut = MSC.QISETextPut(((z235z) this).mClientID, bArr, bArr2);
        DebugLog.LogD("QISETextPut leave: " + iQISETextPut);
        if (iQISETextPut != 0) {
            throw new SpeechError(iQISETextPut);
        }
    }

    public synchronized int getAudioVolume() {
        int iQISEGetParam;
        char[] cArr = ((z235z) this).mClientID;
        int i9 = 0;
        if (cArr == null) {
            return 0;
        }
        try {
            iQISEGetParam = MSC.QISEGetParam(cArr, "volume".getBytes(), this.f24875h);
        } catch (Throwable unused) {
            iQISEGetParam = 0;
        }
        try {
            if (iQISEGetParam == 0) {
                i9 = Integer.parseInt(new String(new String(this.f24875h.buffer)));
            } else {
                DebugLog.LogI("VAD CHECK FALSE");
            }
        } catch (Throwable unused2) {
            DebugLog.LogI("getAudioVolume Exception vadret = " + iQISEGetParam);
            return i9;
        }
        return i9;
    }

    public synchronized int getEpStatus() {
        return this.f24875h.epstatues;
    }

    public synchronized String getStringValue(String str) {
        char[] cArr = ((z235z) this).mClientID;
        if (cArr == null) {
            return null;
        }
        try {
            if (MSC.QISEGetParam(cArr, str.getBytes(), this.f24874g) == 0) {
                return new String(this.f24874g.buffer);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public synchronized void pushAudioData(byte[] bArr, int i9) throws SpeechError {
        writeData(bArr, i9, 2);
    }

    public synchronized void pushEndFlag() throws SpeechError {
        C6091a.m20441a("LastDataFlag", null);
        DebugLog.LogD("IseSession pushEndFlag");
        writeData(new byte[0], 0, 4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    public int sessionBegin(Context context, String str, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        ((z235z) this).mClientID = null;
        String strM20775j = C6253b.m20775j(context, z895zVar);
        C6091a.m20441a("MSCSessionBegin", null);
        DebugLog.LogD("QISESessionBegin enter");
        if (TextUtils.isEmpty(str)) {
            ((z235z) this).mClientID = MSC.QISESessionBegin(strM20775j.getBytes(z895zVar.getParamEncoding()), (byte[]) null, this.f24874g);
        } else {
            ((z235z) this).mClientID = MSC.QISESessionBegin(strM20775j.getBytes(z895zVar.getParamEncoding()), str.getBytes(z895zVar.getParamEncoding()), this.f24874g);
            DebugLog.LogD("sessionBegin userModelId:" + str);
        }
        DebugLog.LogD("QISESessionBegin leave: " + this.f24874g.errorcode);
        C6091a.m20441a("SessionBeginEnd", null);
        int i9 = this.f24874g.errorcode;
        if (i9 == 0 || i9 == 10129 || i9 == 10113 || i9 == 10132) {
            return i9;
        }
        throw new SpeechError(i9);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    /* renamed from: a */
    public z235z.z895z m26324a() throws SpeechError {
        Date date = new Date();
        this.f24876i = MSC.QISEGetResult(((z235z) this).mClientID, this.f24874g);
        Date date2 = new Date();
        StringBuilder sb = new StringBuilder();
        sb.append("QISRGetResult leave: ");
        sb.append(this.f24876i != null);
        sb.append(" time:");
        sb.append(date2.getTime() - date.getTime());
        DebugLog.LogI(sb.toString());
        MSCSessionInfo mSCSessionInfo = this.f24874g;
        int i9 = mSCSessionInfo.errorcode;
        if (i9 != 0) {
            DebugLog.LogE("Result: error " + i9);
            throw new SpeechError(i9);
        }
        int i10 = mSCSessionInfo.rsltstatus;
        if (i10 == 0) {
            DebugLog.LogD("ResultStatus: hasResult" + i10);
            return z235z.z895z.a;
        }
        if (i10 == 2) {
            DebugLog.LogI("ResultStatus: noResult" + i10);
            return z235z.z895z.c;
        }
        if (i10 != 5) {
            DebugLog.LogD("IseSession getResult get unmatched result status: " + i10);
            return z235z.z895z.c;
        }
        DebugLog.LogD("ResultStatus: resultOver" + i10);
        return z235z.z895z.f;
    }

    public byte[] getResultData() {
        return this.f24876i;
    }

    public String getSessionID() {
        if (((z235z) this).mSessionID == null) {
            ((z235z) this).mSessionID = getStringValue(DispatchConstants.SID);
        }
        return ((z235z) this).mSessionID;
    }

    public void sessionEnd(String str) {
        if (((z235z) this).mClientID == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        DebugLog.LogD("ISESessionEnd enter ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DebugLog.LogD("ISESessionEnd leave: " + MSC.QISESessionEnd(((z235z) this).mClientID, str.getBytes()) + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        ((z235z) this).mClientID = null;
        ((z235z) this).mSessionID = null;
    }
}
