package p505d5;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.asr.core.AiAsrConfig;
import com.chaoxing.aicore.asr.core.AiAsrResult;
import com.chaoxing.aicore.asr.core.websocket.AiWSConnectState;
import com.chaoxing.aicore.asr.core.websocket.C5682f;
import org.json.JSONObject;
import p006a5.C0092b;
import p006a5.C0094d;
import p1145z4.C41869a;
import p536e5.C32726a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32391a implements C5682f.c, C5682f.d {

    /* renamed from: f */
    public static final String f125395f = "ws://asr.chaoxing.com";

    /* renamed from: a */
    public final AiAsrConfig f125396a;

    /* renamed from: b */
    public final C5682f f125397b;

    /* renamed from: c */
    public String f125398c = "";

    /* renamed from: d */
    public String f125399d = "";

    /* renamed from: e */
    public a f125400e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d5.a$a */
    public interface a {
        /* renamed from: c */
        void mo5150c();

        /* renamed from: d */
        void mo5151d(int code, String reason);

        /* renamed from: e */
        void mo5152e(String text, boolean isFinal);

        /* renamed from: g */
        void mo5154g();
    }

    /* renamed from: c */
    public void m131962c() {
        this.f125397b.m18962d();
    }

    /* renamed from: d */
    public void m131963d() {
        AiWSConnectState aiWSConnectStateM18965g = this.f125397b.m18965g();
        if (aiWSConnectStateM18965g.m18956i() || aiWSConnectStateM18965g.m18958k()) {
            return;
        }
        m131967h();
        String strM131964e = m131964e();
        this.f125397b.m18963e(String.format("ws://asr.chaoxing.com?%s&sign=%s", strM131964e, C32726a.m133098b(C0094d.m405e().m19005g().m19030e(), strM131964e)));
    }

    /* renamed from: f */
    public boolean m131965f() {
        C5682f c5682f = this.f125397b;
        return (c5682f == null || c5682f.m18965g() == null || !this.f125397b.m18965g().m18958k()) ? false : true;
    }

    /* renamed from: g */
    public final void m131966g(int code, String reason) {
        a aVar = this.f125400e;
        if (aVar != null) {
            aVar.mo5151d(code, reason);
        }
    }

    /* renamed from: h */
    public final void m131967h() {
        this.f125398c = "";
        this.f125399d = "";
    }

    /* renamed from: i */
    public void m131968i(byte[] data, int size) {
        this.f125397b.m18967i(data, size);
    }

    /* renamed from: j */
    public void m131969j() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_speaking", false);
            this.f125397b.m18966h(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k */
    public void m131970k(String msg) {
        this.f125397b.m18966h(msg);
    }

    /* renamed from: l */
    public void m131971l(a callback) {
        this.f125400e = callback;
    }

    public C32391a(AiAsrConfig config) {
        this.f125396a = config;
        C5682f c5682f = new C5682f();
        this.f125397b = c5682f;
        c5682f.m18969k(this);
        c5682f.m18970l(this);
    }

    @Override // com.chaoxing.aicore.asr.core.websocket.C5682f.d
    /* renamed from: a */
    public void mo18977a(String msg) {
        boolean z11;
        try {
            if (!TextUtils.isEmpty(msg)) {
                AiAsrResult aiAsrResult = (AiAsrResult) C41869a.m169301a(msg, AiAsrResult.class);
                if (TextUtils.equals(aiAsrResult.getMode(), AiAsrResult.ASR_MODE_OFFLINE)) {
                    this.f125399d = "";
                    this.f125398c += aiAsrResult.getText();
                } else {
                    this.f125399d += aiAsrResult.getText();
                }
                String str = this.f125398c + this.f125399d;
                if (!str.endsWith(C3734b.f7400h) && !str.endsWith("。")) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (aiAsrResult.isIs_final() && !z11) {
                    str = str + "。";
                }
                String strM131974c = C32392b.m131974c(str);
                a aVar = this.f125400e;
                if (aVar != null) {
                    aVar.mo5152e(strM131974c, aiAsrResult.isIs_final());
                }
            }
        } catch (Exception unused) {
            m131966g(2001, "asr parse error");
        }
    }

    @Override // com.chaoxing.aicore.asr.core.websocket.C5682f.c
    /* renamed from: b */
    public void mo18976b(AiWSConnectState connectState) {
        a aVar;
        if (connectState.m18957j()) {
            if (connectState.m18953f() != 0) {
                m131966g(2000, connectState.m18954g());
            }
        } else {
            if (connectState.m18958k()) {
                AiAsrConfig aiAsrConfig = this.f125396a;
                if (aiAsrConfig != null) {
                    m131970k(C41869a.m169307g(aiAsrConfig));
                }
                a aVar2 = this.f125400e;
                if (aVar2 != null) {
                    aVar2.mo5150c();
                    return;
                }
                return;
            }
            if (connectState.m18955h() && (aVar = this.f125400e) != null) {
                aVar.mo5154g();
            }
        }
    }

    /* renamed from: e */
    public final String m131964e() {
        return String.format("appId=%s&package=%s&puid=%s&t=%s&v=%s", C0094d.m405e().m19005g().m19029d(), C0092b.m378f().m385g().getPackageName(), AiAccountManager.m18917c().m18919d().getUid(), System.currentTimeMillis() + "", "1");
    }
}
