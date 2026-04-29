package z235z;

import android.content.Context;
import android.os.SystemClock;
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
import p347t.C7227a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z235z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7886c extends z235z {

    /* renamed from: g */
    public MSCSessionInfo f24617g = new MSCSessionInfo();

    /* renamed from: h */
    public MSCSessionInfo f24618h = new MSCSessionInfo();

    /* renamed from: i */
    public MSCSessionInfo f24619i = new MSCSessionInfo();

    /* renamed from: j */
    public byte[] f24620j = null;

    /* renamed from: b */
    public synchronized boolean m26050b() {
        return this.f24617g.epstatues >= 3;
    }

    public synchronized int getAudioVolume() {
        int i9;
        int iQISVGetParam;
        i9 = 0;
        try {
            try {
                iQISVGetParam = MSC.QISVGetParam(((z235z) this).mClientID, "volume".getBytes(), this.f24618h);
                try {
                    if (iQISVGetParam == 0) {
                        i9 = Integer.parseInt(new String(new String(this.f24618h.buffer)));
                    } else {
                        DebugLog.LogI("VAD CHECK FALSE");
                    }
                } catch (Exception unused) {
                    DebugLog.LogI("getAudioVolume Exception vadret = " + iQISVGetParam);
                    return i9;
                }
            } catch (Exception unused2) {
                iQISVGetParam = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
        return i9;
    }

    public synchronized String getStringValue(String str) {
        char[] cArr = ((z235z) this).mClientID;
        if (cArr == null) {
            return null;
        }
        try {
            if (MSC.QISVGetParam(cArr, str.getBytes(), this.f24617g) == 0) {
                return new String(this.f24617g.buffer);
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
        DebugLog.LogD("IsvSession pushEndFlag");
        writeData(new byte[0], 0, 4);
    }

    public final synchronized void writeData(byte[] bArr, int i9, int i10) throws SpeechError {
        int iQISVAudioWrite = MSC.QISVAudioWrite(((z235z) this).mClientID, (char[]) null, bArr, i9, i10, this.f24617g);
        DebugLog.LogI("QISVAudioWrite error:" + iQISVAudioWrite);
        if (iQISVAudioWrite != 0) {
            throw new SpeechError(iQISVAudioWrite);
        }
    }

    public byte[] getResultData() {
        return this.f24620j;
    }

    public String getSessionID() {
        if (((z235z) this).mSessionID == null) {
            ((z235z) this).mSessionID = getStringValue(DispatchConstants.SID);
        }
        return ((z235z) this).mSessionID;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z235z.z895z getStatus() throws SpeechError {
        Date date = new Date();
        this.f24620j = MSC.QISVGetResult(((z235z) this).mClientID, (char[]) null, this.f24617g);
        Date date2 = new Date();
        StringBuilder sb = new StringBuilder();
        sb.append("QISVGetResult leavel:");
        sb.append(this.f24620j != null);
        sb.append(" time:");
        sb.append(date2.getTime() - date.getTime());
        DebugLog.LogI(sb.toString());
        MSCSessionInfo mSCSessionInfo = this.f24617g;
        int i9 = mSCSessionInfo.errorcode;
        if (i9 != 0) {
            DebugLog.LogE("Result: error errorcode is " + i9);
            throw new SpeechError(i9);
        }
        int i10 = mSCSessionInfo.rsltstatus;
        if (i10 == 0) {
            if (this.f24620j != null) {
                DebugLog.LogD("ResultStatus: hasResult" + i10);
                return z235z.z895z.a;
            }
        } else {
            if (i10 == 1) {
                DebugLog.LogD("ResultStatus: noResult" + i10);
                throw new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_DURATION);
            }
            if (i10 == 5) {
            }
        }
        return z235z.z895z.c;
    }

    public void sessionEnd(String str) {
        if (((z235z) this).mClientID == null) {
            return;
        }
        DebugLog.LogD("isv sessionEnd enter ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        DebugLog.LogD("isv sessionEnd leave:" + (MSC.QISVSessionEnd(((z235z) this).mClientID, str.getBytes()) == 0) + " time:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        ((z235z) this).mClientID = null;
        ((z235z) this).mSessionID = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    /* renamed from: a */
    public int m26049a(Context context, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bytes;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM20749c = z895zVar.getParam().m20749c("vid");
        String strM20779n = C6253b.m20779n(context, z895zVar);
        DebugLog.LogD("sendRequest enter ");
        C6091a.m20441a("LastDataFlag", null);
        if (strM20749c == null) {
            bytes = null;
        } else {
            bytes = strM20749c.getBytes(z895zVar.getParamEncoding());
        }
        char[] cArrQISVQueDelModel = MSC.QISVQueDelModel(bytes, strM20779n.getBytes(z895zVar.getParamEncoding()), this.f24619i);
        C6091a.m20441a("GetNotifyResult", null);
        MSC.QISVQueDelModelRelease(cArrQISVQueDelModel);
        MSCSessionInfo mSCSessionInfo = this.f24619i;
        int i9 = mSCSessionInfo.errorcode;
        if (i9 == 0) {
            if (C7227a.f22670j.equals(new String(mSCSessionInfo.buffer))) {
                i9 = 0;
            } else {
                i9 = -1;
            }
        }
        DebugLog.LogD("sendRequest leave:" + i9 + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        if (i9 != 0 && -1 != i9) {
            throw new SpeechError(i9);
        }
        return i9;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    public int sessionBegin(Context context, String str, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        byte[] bytes;
        String strM20779n = C6253b.m20779n(context, z895zVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C6091a.m20441a("MSCSessionBegin", null);
        DebugLog.LogD("QISVSessionBegin begin");
        byte[] bytes2 = strM20779n.getBytes(z895zVar.getParamEncoding());
        if (str == null) {
            bytes = null;
        } else {
            bytes = str.getBytes(z895zVar.getParamEncoding());
        }
        ((z235z) this).mClientID = MSC.QISVSessionBegin(bytes2, bytes, this.f24617g);
        C6091a.m20441a("SessionBeginEnd", null);
        DebugLog.LogD("QISVSessionBegin ret: " + this.f24617g.errorcode + " time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        int i9 = this.f24617g.errorcode;
        if (i9 != 0 && i9 != 10129 && i9 != 10113 && i9 != 10132) {
            throw new SpeechError(i9);
        }
        return 0;
    }
}
