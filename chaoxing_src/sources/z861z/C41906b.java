package z861z;

import android.content.Context;
import android.text.TextUtils;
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
/* renamed from: z861z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41906b extends z235z {

    /* renamed from: g */
    public MSCSessionInfo f152106g = new MSCSessionInfo();

    /* renamed from: a */
    public synchronized void m169440a(byte[] bArr) throws SpeechError {
        DebugLog.LogD("QTTSTextPut enter");
        C35111a.m139290a("LastDataFlag", null);
        int iQTTSTextPut = MSC.QTTSTextPut(this.mClientID, bArr);
        DebugLog.LogD("QTTSTextPut leavel:" + iQTTSTextPut);
        if (iQTTSTextPut != 0) {
            throw new SpeechError(iQTTSTextPut);
        }
    }

    /* renamed from: b */
    public synchronized byte[] m169441b() throws SpeechError {
        byte[] bArrQTTSAudioGet;
        try {
            if (this.mClientID == null) {
                throw new SpeechError(20003);
            }
            DebugLog.LogI("QTTSAudioGet enter");
            bArrQTTSAudioGet = MSC.QTTSAudioGet(this.mClientID, this.f152106g);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("QTTSAudioGet leave:");
            sb2.append(this.f152106g.errorcode);
            sb2.append("value len = ");
            sb2.append(bArrQTTSAudioGet == null ? 0 : bArrQTTSAudioGet.length);
            DebugLog.LogI(sb2.toString());
            int i11 = this.f152106g.errorcode;
            if (i11 != 0) {
                throw new SpeechError(i11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bArrQTTSAudioGet;
    }

    /* renamed from: e */
    public synchronized boolean m169444e() {
        return 2 == this.f152106g.sesstatus;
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
        } catch (Exception unused) {
        }
        return i11;
    }

    public synchronized String getStringValue(String str) {
        char[] cArr = this.mClientID;
        if (cArr == null) {
            return null;
        }
        try {
            if (MSC.QTTSGetParam(cArr, str.getBytes(), this.f152106g) == 0) {
                return new String(this.f152106g.buffer);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.iflytek.cloud.msc.module.z235z
    public int sessionBegin(Context context, String str, z895z z895zVar) throws SpeechError, UnsupportedEncodingException {
        this.mClientID = null;
        String strM154876t = C37701b.m154876t(context, z895zVar);
        DebugLog.LogD("QTTSSessionBegin enter");
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bytes = strM154876t.getBytes(z895zVar.getParamEncoding());
        C35111a.m139290a("MSCSessionBegin", null);
        synchronized (C41906b.class) {
            this.mClientID = MSC.QTTSSessionBegin(bytes, this.f152106g);
        }
        C35111a.m139290a("SessionBeginEnd", null);
        DebugLog.LogD("QTTSSessionBegin leave:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " ErrorCode:" + this.f152106g.errorcode);
        int i11 = this.f152106g.errorcode;
        if (i11 == 0 || i11 == 10129 || i11 == 10113 || i11 == 10132) {
            return i11;
        }
        throw new SpeechError(i11);
    }

    /* renamed from: c */
    public int m169442c() {
        try {
            return Integer.parseInt(getStringValue("ced"));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public String m169443d() {
        try {
            char[] cArrQTTSAudioInfo = MSC.QTTSAudioInfo(this.mClientID);
            return (cArrQTTSAudioInfo == null || cArrQTTSAudioInfo.length <= 0) ? "" : new String(cArrQTTSAudioInfo);
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            return "";
        }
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
        DebugLog.LogD("QTTSSessionEnd enter");
        DebugLog.LogD("QTTSSessionEnd leavel:" + MSC.QTTSSessionEnd(this.mClientID, str.getBytes()));
        this.mClientID = null;
        this.mSessionID = null;
    }
}
