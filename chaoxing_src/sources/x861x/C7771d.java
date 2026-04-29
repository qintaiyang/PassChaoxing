package x861x;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechListener;
import com.iflytek.cloud.TextUnderstanderListener;
import com.iflytek.cloud.UnderstanderResult;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import java.io.UnsupportedEncodingException;
import o90.C6344a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7771d extends z963z {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.d$a */
    public class a implements SpeechListener {

        /* renamed from: a */
        public TextUnderstanderListener f23943a;

        public a(TextUnderstanderListener textUnderstanderListener) {
            this.f23943a = textUnderstanderListener;
        }

        public void onBufferReceived(byte[] bArr) {
            if (bArr != null) {
                try {
                    this.f23943a.onResult(new UnderstanderResult(new String(bArr, "utf-8")));
                } catch (UnsupportedEncodingException e10) {
                    DebugLog.LogE(e10);
                } catch (NullPointerException e11) {
                    DebugLog.LogE(e11);
                }
            }
        }

        public void onCompleted(SpeechError speechError) {
            TextUnderstanderListener textUnderstanderListener = this.f23943a;
            if (textUnderstanderListener == null || speechError == null) {
                return;
            }
            textUnderstanderListener.onError(speechError);
        }

        public void onEvent(int i9, Bundle bundle) {
        }
    }

    public int understandText(String str, TextUnderstanderListener textUnderstanderListener) {
        try {
            if (TextUtils.isEmpty(getParameter("asr_sch"))) {
                setParameter("asr_sch", "1");
            }
            if (TextUtils.isEmpty(getParameter("nlp_version"))) {
                setParameter("nlp_version", MSC.isIflyVersion() ? "3.0" : "2.0");
            }
            if (TextUtils.isEmpty(getParameter("result_type"))) {
                setParameter("result_type", "json");
            }
            if (c()) {
                return 21005;
            }
            ((z963z) this).c = new C6344a(((z963z) this).a, ((z743z) this).mSessionParams, a("textunderstand"));
            ((C6344a) ((z963z) this).c).m21160a((SpeechListener) new z963z.z895z(this, new a(textUnderstanderListener)), str);
            return 0;
        } catch (SpeechError e10) {
            int errorCode = e10.getErrorCode();
            DebugLog.LogE(e10);
            return errorCode;
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return 20999;
        }
    }

    public C7771d(Context context) {
        super(context);
    }

    public void cancel(boolean z9) {
        super.cancel(z9);
    }

    public boolean destroy() {
        return super.destroy();
    }

    public String getParameter(String str) {
        return super/*com.iflytek.cloud.msc.module.z743z*/.getParameter(str);
    }

    public boolean isUnderstanding() {
        return c();
    }

    public boolean setParameter(String str, String str2) {
        return super/*com.iflytek.cloud.msc.module.z743z*/.setParameter(str, str2);
    }
}
