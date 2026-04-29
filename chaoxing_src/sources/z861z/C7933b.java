package z861z;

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
import m90.C6253b;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z861z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7933b extends z235z {

    /* renamed from: g */
    public MSCSessionInfo f24814g = new MSCSessionInfo();

    /* renamed from: a */
    public synchronized void m26277a(byte[] bArr) throws SpeechError {
        DebugLog.LogD("QTTSTextPut enter");
        C6091a.m20441a("LastDataFlag", null);
        int iQTTSTextPut = MSC.QTTSTextPut(((z235z) this).mClientID, bArr);
        DebugLog.LogD("QTTSTextPut leavel:" + iQTTSTextPut);
        if (iQTTSTextPut != 0) {
            throw new SpeechError(iQTTSTextPut);
        }
    }

    /* renamed from: b */
    public synchronized byte[] m26278b() throws SpeechError {
        byte[] bArrQTTSAudioGet;
        try {
            if (((z235z) this).mClientID == null) {
                throw new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_VIDEO_DECODER);
            }
            DebugLog.LogI("QTTSAudioGet enter");
            bArrQTTSAudioGet = MSC.QTTSAudioGet(((z235z) this).mClientID, this.f24814g);
            StringBuilder sb = new StringBuilder();
            sb.append("QTTSAudioGet leave:");
            sb.append(this.f24814g.errorcode);
            sb.append("value len = ");
            sb.append(bArrQTTSAudioGet == null ? 0 : bArrQTTSAudioGet.length);
            DebugLog.LogI(sb.toString());
            int i9 = this.f24814g.errorcode;
            if (i9 != 0) {
                throw new SpeechError(i9);
            }
        } catch (Throwable th) {
            throw th;
        }
        return bArrQTTSAudioGet;
    }

    /* renamed from: e */
    public synchronized boolean m26281e() {
        return 2 == this.f24814g.sesstatus;
    }

    public synchronized int getIntValue(String str) {
        int i9 = 0;
        if (((z235z) this).mClientID == null) {
            return 0;
        }
        try {
            String stringValue = getStringValue(str);
            if (!TextUtils.isEmpty(stringValue)) {
                i9 = Integer.parseInt(new String(stringValue));
            }
        } catch (Exception unused) {
        }
        return i9;
    }

    public synchronized String getStringValue(String str) {
        char[] cArr = ((z235z) this).mClientID;
        if (cArr == null) {
            return null;
        }
        try {
            if (MSC.QTTSGetParam(cArr, str.getBytes(), this.f24814g) == 0) {
                return new String(this.f24814g.buffer);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    public int sessionBegin(Context context, String str, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        ((z235z) this).mClientID = null;
        String strM20785t = C6253b.m20785t(context, z895zVar);
        DebugLog.LogD("QTTSSessionBegin enter");
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bytes = strM20785t.getBytes(z895zVar.getParamEncoding());
        C6091a.m20441a("MSCSessionBegin", null);
        synchronized (C7933b.class) {
            ((z235z) this).mClientID = MSC.QTTSSessionBegin(bytes, this.f24814g);
        }
        C6091a.m20441a("SessionBeginEnd", null);
        DebugLog.LogD("QTTSSessionBegin leave:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " ErrorCode:" + this.f24814g.errorcode);
        int i9 = this.f24814g.errorcode;
        if (i9 == 0 || i9 == 10129 || i9 == 10113 || i9 == 10132) {
            return i9;
        }
        throw new SpeechError(i9);
    }

    /* renamed from: c */
    public int m26279c() {
        try {
            return Integer.parseInt(getStringValue("ced"));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public String m26280d() {
        try {
            char[] cArrQTTSAudioInfo = MSC.QTTSAudioInfo(((z235z) this).mClientID);
            return (cArrQTTSAudioInfo == null || cArrQTTSAudioInfo.length <= 0) ? "" : new String(cArrQTTSAudioInfo);
        } catch (Exception e10) {
            DebugLog.LogE(e10);
            return "";
        }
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
        DebugLog.LogD("QTTSSessionEnd enter");
        DebugLog.LogD("QTTSSessionEnd leavel:" + MSC.QTTSSessionEnd(((z235z) this).mClientID, str.getBytes()));
        ((z235z) this).mClientID = null;
        ((z235z) this).mSessionID = null;
    }
}
