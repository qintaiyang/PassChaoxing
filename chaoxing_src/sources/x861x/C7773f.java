package x861x;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.RequestListener;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import j90.C6091a;
import m90.C6252a;
import m90.C6253b;
import org.json.JSONObject;
import p192e2.C5792a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import z102z.C7868a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7773f extends z743z {

    /* renamed from: i */
    public Context f23950i;

    /* renamed from: j */
    public C7868a f23951j;

    /* renamed from: k */
    public RequestListener f23952k;

    /* renamed from: g */
    public String f23948g = "http://openapi.openspeech.cn/webapi/wfr.do";

    /* renamed from: h */
    public String f23949h = "pver=1.0";

    /* renamed from: l */
    public C7868a.a f23953l = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.f$a */
    public class a implements C7868a.a {
        public a() {
        }

        @Override // z102z.C7868a.a
        /* renamed from: a */
        public void mo25543a(C7868a c7868a, byte[] bArr) throws NumberFormatException {
            if (bArr != null) {
                try {
                    String str = new String(bArr, "utf-8");
                    DebugLog.LogD(str);
                    int i9 = Integer.parseInt(new JSONObject(str).getString("ret"));
                    if (i9 != 0) {
                        onError(new SpeechError(i9, "wfr"));
                        return;
                    }
                    if (C7773f.this.f23952k != null) {
                        C6091a.m20441a("GetNotifyResult", null);
                        C7773f.this.f23952k.onBufferReceived(bArr);
                    }
                    onError(null);
                } catch (Exception unused) {
                    onError(new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_AUDIO_DECODER));
                }
            }
        }

        @Override // z102z.C7868a.a
        public void onError(SpeechError speechError) {
            if (speechError != null) {
                DebugLog.LogE("upload error. please check net state:" + speechError.getErrorCode());
            } else {
                DebugLog.LogD("upload succeed");
            }
            if (C7773f.this.f23952k != null) {
                C7773f.this.f23952k.onCompleted(speechError);
            }
        }
    }

    public void cancel() {
        this.f23951j.m25955a();
        this.f23951j = null;
    }

    public int sendRequest(byte[] bArr, RequestListener requestListener) {
        try {
            this.f23952k = requestListener;
            if (SpeechUtility.getUtility() == null) {
                return 10111;
            }
            String strM20764u = ((z743z) this).mSessionParams.m20764u("server_url");
            if (TextUtils.isEmpty(strM20764u)) {
                strM20764u = this.f23948g;
            }
            String strM20784s = C6253b.m20784s(this.f23950i, ((z743z) this).mSessionParams);
            this.f23951j.m25961b(((z743z) this).mSessionParams.m20747a(C5792a.f18130Q, 20000));
            this.f23951j.m25956a(1);
            this.f23951j.m25958a(strM20764u, this.f23949h, bArr, strM20784s);
            this.f23951j.m25959a(this.f23953l);
            C6091a.m20441a("LastDataFlag", null);
            return 0;
        } catch (Exception unused) {
            return 20999;
        }
    }

    public C7773f(Context context, C6252a c6252a) {
        this.f23950i = null;
        this.f23951j = null;
        ((z743z) this).mSessionParams = c6252a;
        this.f23950i = context;
        this.f23951j = new C7868a();
    }

    public boolean destroy() {
        return super.destroy();
    }
}
