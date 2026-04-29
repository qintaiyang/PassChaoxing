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
import j90.C35111a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41338i {

    /* renamed from: a */
    public boolean f150222a;

    /* renamed from: b */
    public MSCSessionInfo f150223b;

    /* renamed from: b */
    public String m167323b(byte[] bArr, int i11, int i12, int i13, int i14) {
        if (bArr == null || i11 <= 0 || i12 <= 0 || i14 < 0 || i14 > 3) {
            DebugLog.LogE("Method trackNV21:invalid parameters");
            return null;
        }
        this.f150223b = new MSCSessionInfo();
        C35111a.m139290a("LastDataFlag", null);
        byte[] bArrQIFDMultitracker = MSC.QIFDMultitracker(bArr, bArr.length, i11, i12, i13, i14, this.f150223b);
        C35111a.m139290a("GetNotifyResult", null);
        return m167324c(bArrQIFDMultitracker, this.f150223b);
    }

    /* renamed from: f */
    public String m167327f(Bitmap bitmap) {
        if (bitmap == null || !Bitmap.Config.ALPHA_8.equals(bitmap.getConfig())) {
            DebugLog.LogE("Method detectGray:null parameter or not gray bitmap");
            return null;
        }
        this.f150223b = new MSCSessionInfo();
        C35111a.m139290a("LastDataFlag", null);
        byte[] bArrQIFDFacedetect = MSC.QIFDFacedetect(bitmap, VerifierUtil.getBitmapsize(bitmap), this.f150223b);
        C35111a.m139290a("GetNotifyResult", null);
        return m167324c(bArrQIFDFacedetect, this.f150223b);
    }

    /* renamed from: a */
    public String m167322a(Bitmap bitmap) {
        if (bitmap != null && Bitmap.Config.ARGB_8888.equals(bitmap.getConfig())) {
            return m167327f(VerifierUtil.ARGB2Gray(bitmap));
        }
        DebugLog.LogE("Method detectARGB:null parameter or not ARGB bitmap");
        return null;
    }

    /* renamed from: c */
    public final String m167324c(byte[] bArr, MSCSessionInfo mSCSessionInfo) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (mSCSessionInfo.errorcode == 0) {
                jSONObject = new JSONObject(new String(bArr));
            }
            jSONObject.put(SpeechUtility.TAG_RESOURCE_RET, mSCSessionInfo.errorcode);
        } catch (JSONException unused) {
            DebugLog.LogE("face result add errorinfo exception");
        }
        return jSONObject.toString();
    }

    /* renamed from: d */
    public void m167325d() {
        if (this.f150222a) {
            return;
        }
        DebugLog.LogD("QIFDFINIT");
        C35111a.m139290a("SessionEndBegin", null);
        DebugLog.LogD("MSC.QIFDFini result is " + MSC.QIFDFini());
        C35111a.m139290a("SessionEndEnd", null);
        this.f150222a = true;
    }

    public C41338i(Context context, String str) throws SpeechError {
        try {
            if (SpeechUtility.getUtility() != null) {
                this.f150222a = false;
                m167326e(str);
                return;
            }
            throw new SpeechError(10111);
        } catch (SpeechError e11) {
            DebugLog.LogE(e11.getPlainDescription(true));
        }
    }

    /* renamed from: e */
    public final void m167326e(String str) {
        if (MSC.isLoaded()) {
            DebugLog.LogD("MSC isLoaded：" + MSC.isLoaded());
            this.f150223b = new MSCSessionInfo();
            C35111a.m139290a("MSCSessionBegin", null);
            if (!TextUtils.isEmpty(str)) {
                MSC.QIFDInit(str.getBytes(), this.f150223b);
            } else {
                MSC.QIFDInit(null, this.f150223b);
            }
            C35111a.m139290a("SessionBeginEnd", null);
            if (this.f150223b.errorcode != 0) {
                DebugLog.LogE("QIFDINIT INIT FAIL, ERRORCODE:" + this.f150223b.errorcode);
                return;
            }
            DebugLog.LogD("QIFDINIT INIT SUCCESS");
        }
    }
}
