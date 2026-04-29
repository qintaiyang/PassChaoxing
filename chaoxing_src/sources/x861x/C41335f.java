package x861x;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.RequestListener;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import j90.C35111a;
import m90.C37700a;
import m90.C37701b;
import org.json.JSONObject;
import z102z.C41828a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41335f extends z743z {

    /* renamed from: i */
    public Context f150198i;

    /* renamed from: j */
    public C41828a f150199j;

    /* renamed from: k */
    public RequestListener f150200k;

    /* renamed from: g */
    public String f150196g = "http://openapi.openspeech.cn/webapi/wfr.do";

    /* renamed from: h */
    public String f150197h = "pver=1.0";

    /* renamed from: l */
    public C41828a.a f150201l = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.f$a */
    public class a implements C41828a.a {
        public a() {
        }

        @Override // z102z.C41828a.a
        /* renamed from: a */
        public void mo113266a(C41828a c41828a, byte[] bArr) throws NumberFormatException {
            if (bArr != null) {
                try {
                    String str = new String(bArr, "utf-8");
                    DebugLog.LogD(str);
                    int i11 = Integer.parseInt(new JSONObject(str).getString(SpeechUtility.TAG_RESOURCE_RET));
                    if (i11 != 0) {
                        onError(new SpeechError(i11, SpeechConstant.ENG_WFR));
                        return;
                    }
                    if (C41335f.this.f150200k != null) {
                        C35111a.m139290a("GetNotifyResult", null);
                        C41335f.this.f150200k.onBufferReceived(bArr);
                    }
                    onError(null);
                } catch (Exception unused) {
                    onError(new SpeechError(20004));
                }
            }
        }

        @Override // z102z.C41828a.a
        public void onError(SpeechError speechError) {
            if (speechError != null) {
                DebugLog.LogE("upload error. please check net state:" + speechError.getErrorCode());
            } else {
                DebugLog.LogD("upload succeed");
            }
            if (C41335f.this.f150200k != null) {
                C41335f.this.f150200k.onCompleted(speechError);
            }
        }
    }

    public void cancel() {
        this.f150199j.m169143a();
        this.f150199j = null;
    }

    public int sendRequest(byte[] bArr, RequestListener requestListener) {
        try {
            this.f150200k = requestListener;
            if (SpeechUtility.getUtility() == null) {
                return 10111;
            }
            String strM154855u = this.mSessionParams.m154855u("server_url");
            if (TextUtils.isEmpty(strM154855u)) {
                strM154855u = this.f150196g;
            }
            String strM154875s = C37701b.m154875s(this.f150198i, this.mSessionParams);
            this.f150199j.m169149b(this.mSessionParams.m154838a("timeout", 20000));
            this.f150199j.m169144a(1);
            this.f150199j.m169146a(strM154855u, this.f150197h, bArr, strM154875s);
            this.f150199j.m169147a(this.f150201l);
            C35111a.m139290a("LastDataFlag", null);
            return 0;
        } catch (Exception unused) {
            return ErrorCode.ERROR_UNKNOWN;
        }
    }

    public C41335f(Context context, C37700a c37700a) {
        this.f150198i = null;
        this.f150199j = null;
        this.mSessionParams = c37700a;
        this.f150198i = context;
        this.f150199j = new C41828a();
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        return super.destroy();
    }
}
