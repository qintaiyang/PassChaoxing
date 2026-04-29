package p183d5;

import a5.b;
import a5.d;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3209b;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.asr.core.AiAsrConfig;
import com.chaoxing.aicore.asr.core.AiAsrResult;
import com.chaoxing.aicore.asr.core.websocket.AiWSConnectState;
import com.chaoxing.aicore.asr.core.websocket.C5156f;
import org.json.JSONException;
import org.json.JSONObject;
import p195e5.C5797a;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5700a implements C5156f.c, C5156f.d {

    /* renamed from: f */
    public static final String f17729f = "ws://asr.chaoxing.com";

    /* renamed from: a */
    public final AiAsrConfig f17730a;

    /* renamed from: b */
    public final C5156f f17731b;

    /* renamed from: c */
    public String f17732c = "";

    /* renamed from: d */
    public String f17733d = "";

    /* renamed from: e */
    public a f17734e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d5.a$a */
    public interface a {
        /* renamed from: c */
        void mo2189c();

        /* renamed from: d */
        void mo2190d(int code, String reason);

        /* renamed from: e */
        void mo2191e(String text, boolean isFinal);

        /* renamed from: g */
        void mo2193g();
    }

    /* renamed from: c */
    public void m19205c() {
        this.f17731b.m15702d();
    }

    /* renamed from: d */
    public void m19206d() {
        AiWSConnectState aiWSConnectStateM15705g = this.f17731b.m15705g();
        if (aiWSConnectStateM15705g.m15696i() || aiWSConnectStateM15705g.m15698k()) {
            return;
        }
        m19210h();
        String strM19207e = m19207e();
        this.f17731b.m15703e(String.format("ws://asr.chaoxing.com?%s&sign=%s", strM19207e, C5797a.m19531b(d.e().m15745g().m15770e(), strM19207e)));
    }

    /* renamed from: f */
    public boolean m19208f() {
        C5156f c5156f = this.f17731b;
        return (c5156f == null || c5156f.m15705g() == null || !this.f17731b.m15705g().m15698k()) ? false : true;
    }

    /* renamed from: g */
    public final void m19209g(int code, String reason) {
        a aVar = this.f17734e;
        if (aVar != null) {
            aVar.mo2190d(code, reason);
        }
    }

    /* renamed from: h */
    public final void m19210h() {
        this.f17732c = "";
        this.f17733d = "";
    }

    /* renamed from: i */
    public void m19211i(byte[] data, int size) {
        this.f17731b.m15707i(data, size);
    }

    /* renamed from: j */
    public void m19212j() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_speaking", false);
            this.f17731b.m15706h(jSONObject.toString());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: k */
    public void m19213k(String msg) {
        this.f17731b.m15706h(msg);
    }

    /* renamed from: l */
    public void m19214l(a callback) {
        this.f17734e = callback;
    }

    public C5700a(AiAsrConfig config) {
        this.f17730a = config;
        C5156f c5156f = new C5156f();
        this.f17731b = c5156f;
        c5156f.m15709k(this);
        c5156f.m15710l(this);
    }

    @Override // com.chaoxing.aicore.asr.core.websocket.C5156f.d
    /* renamed from: a */
    public void mo15717a(String msg) {
        boolean z9;
        try {
            if (!TextUtils.isEmpty(msg)) {
                AiAsrResult aiAsrResult = (AiAsrResult) C7905a.m26113a(msg, AiAsrResult.class);
                if (TextUtils.equals(aiAsrResult.getMode(), AiAsrResult.ASR_MODE_OFFLINE)) {
                    this.f17733d = "";
                    this.f17732c += aiAsrResult.getText();
                } else {
                    this.f17733d += aiAsrResult.getText();
                }
                String str = this.f17732c + this.f17733d;
                if (!str.endsWith(C3209b.f5673h) && !str.endsWith("。")) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (aiAsrResult.isIs_final() && !z9) {
                    str = str + "。";
                }
                String strM19217c = C5701b.m19217c(str);
                a aVar = this.f17734e;
                if (aVar != null) {
                    aVar.mo2191e(strM19217c, aiAsrResult.isIs_final());
                }
            }
        } catch (Exception unused) {
            m19209g(2001, "asr parse error");
        }
    }

    @Override // com.chaoxing.aicore.asr.core.websocket.C5156f.c
    /* renamed from: b */
    public void mo15716b(AiWSConnectState connectState) {
        a aVar;
        if (connectState.m15697j()) {
            if (connectState.m15693f() != 0) {
                m19209g(2000, connectState.m15694g());
            }
        } else {
            if (connectState.m15698k()) {
                AiAsrConfig aiAsrConfig = this.f17730a;
                if (aiAsrConfig != null) {
                    m19213k(C7905a.m26119g(aiAsrConfig));
                }
                a aVar2 = this.f17734e;
                if (aVar2 != null) {
                    aVar2.mo2189c();
                    return;
                }
                return;
            }
            if (connectState.m15695h() && (aVar = this.f17734e) != null) {
                aVar.mo2193g();
            }
        }
    }

    /* renamed from: e */
    public final String m19207e() {
        return String.format("appId=%s&package=%s&puid=%s&t=%s&v=%s", d.e().m15745g().m15769d(), b.f().g().getPackageName(), AiAccountManager.m15657c().m15659d().getUid(), System.currentTimeMillis() + "", "1");
    }
}
