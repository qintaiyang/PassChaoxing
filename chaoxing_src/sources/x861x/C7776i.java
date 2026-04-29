package x861x;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.VerifierUtil;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;
import j90.C6091a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7776i {

    /* renamed from: a */
    public boolean f23974a;

    /* renamed from: b */
    public MSCSessionInfo f23975b;

    /* renamed from: b */
    public String m25562b(byte[] bArr, int i9, int i10, int i11, int i12) {
        if (bArr == null || i9 <= 0 || i10 <= 0 || i12 < 0 || i12 > 3) {
            DebugLog.LogE("Method trackNV21:invalid parameters");
            return null;
        }
        this.f23975b = new MSCSessionInfo();
        C6091a.m20441a("LastDataFlag", null);
        byte[] bArrQIFDMultitracker = MSC.QIFDMultitracker(bArr, bArr.length, i9, i10, i11, i12, this.f23975b);
        C6091a.m20441a("GetNotifyResult", null);
        return m25563c(bArrQIFDMultitracker, this.f23975b);
    }

    /* renamed from: f */
    public String m25566f(Bitmap bitmap) {
        if (bitmap == null || !Bitmap.Config.ALPHA_8.equals(bitmap.getConfig())) {
            DebugLog.LogE("Method detectGray:null parameter or not gray bitmap");
            return null;
        }
        this.f23975b = new MSCSessionInfo();
        C6091a.m20441a("LastDataFlag", null);
        byte[] bArrQIFDFacedetect = MSC.QIFDFacedetect(bitmap, VerifierUtil.getBitmapsize(bitmap), this.f23975b);
        C6091a.m20441a("GetNotifyResult", null);
        return m25563c(bArrQIFDFacedetect, this.f23975b);
    }

    /* renamed from: a */
    public String m25561a(Bitmap bitmap) {
        if (bitmap != null && Bitmap.Config.ARGB_8888.equals(bitmap.getConfig())) {
            return m25566f(VerifierUtil.ARGB2Gray(bitmap));
        }
        DebugLog.LogE("Method detectARGB:null parameter or not ARGB bitmap");
        return null;
    }

    /* renamed from: c */
    public final String m25563c(byte[] bArr, MSCSessionInfo mSCSessionInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (mSCSessionInfo.errorcode == 0) {
                jSONObject = new JSONObject(new String(bArr));
            }
            jSONObject.put("ret", mSCSessionInfo.errorcode);
        } catch (JSONException unused) {
            DebugLog.LogE("face result add errorinfo exception");
        }
        return jSONObject.toString();
    }

    /* renamed from: d */
    public void m25564d() {
        if (this.f23974a) {
            return;
        }
        DebugLog.LogD("QIFDFINIT");
        C6091a.m20441a("SessionEndBegin", null);
        DebugLog.LogD("MSC.QIFDFini result is " + MSC.QIFDFini());
        C6091a.m20441a("SessionEndEnd", null);
        this.f23974a = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    public C7776i(Context context, String str) throws SpeechError {
        try {
            if (SpeechUtility.getUtility() != null) {
                this.f23974a = false;
                m25565e(str);
                return;
            }
            throw new SpeechError(10111);
        } catch (SpeechError e10) {
            DebugLog.LogE(e10.getPlainDescription(true));
        }
    }

    /* renamed from: e */
    public final void m25565e(String str) {
        if (MSC.isLoaded()) {
            DebugLog.LogD("MSC isLoaded：" + MSC.isLoaded());
            this.f23975b = new MSCSessionInfo();
            C6091a.m20441a("MSCSessionBegin", null);
            if (!TextUtils.isEmpty(str)) {
                MSC.QIFDInit(str.getBytes(), this.f23975b);
            } else {
                MSC.QIFDInit((byte[]) null, this.f23975b);
            }
            C6091a.m20441a("SessionBeginEnd", null);
            if (this.f23975b.errorcode != 0) {
                DebugLog.LogE("QIFDINIT INIT FAIL, ERRORCODE:" + this.f23975b.errorcode);
                return;
            }
            DebugLog.LogD("QIFDINIT INIT SUCCESS");
        }
    }
}
