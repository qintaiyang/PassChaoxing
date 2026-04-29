package p268l6;

import a5.d;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.C5162b;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.request.agent.InterfaceC5356a;
import com.chaoxing.aicore.request.model.AiAgentUploadResponse;
import java.util.Date;
import okhttp3.MultipartBody;
import org.json.JSONException;
import org.json.JSONObject;
import p278m6.C6238e;
import p333r6.C6769d;
import p333r6.InterfaceC6771f;
import p352t4.C7255b;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6138b {
    /* renamed from: a */
    public static /* synthetic */ void m20617a(InterfaceC6771f interfaceC6771f, long j9, long j10, boolean z9) {
        if (interfaceC6771f != null) {
            interfaceC6771f.mo2212a(j9, j10, z9);
        }
    }

    /* renamed from: b */
    public static InterfaceC6804d<AiAgentUploadResponse> m20618b(String sessionId, AiAgentFile agentFile, final InterfaceC6771f progressListener) throws JSONException {
        try {
            C5162b c5162bM15741c = d.e().m15741c();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", AiAccountManager.m15657c().m15659d().getFid());
            jSONObject.put("uid", AiAccountManager.m15657c().m15659d().getUid());
            jSONObject.put("product", c5162bM15741c.m15750a());
            jSONObject.put("rebot_id", c5162bM15741c.m15752c());
            jSONObject.put("session_id", sessionId);
            String string = jSONObject.toString();
            int iRound = Math.round(new Date().getTime() / 1000.0f);
            String strM15644c = C5142m.m15644c((string + "[" + c5162bM15741c.m15751b() + "][" + iRound + "]").replace("\\/", "/"));
            MultipartBody multipartBodyBuild = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", agentFile.getName(), new C6769d(agentFile, new InterfaceC6771f() { // from class: l6.a
                @Override // p333r6.InterfaceC6771f
                /* renamed from: a */
                public final void mo2212a(long j9, long j10, boolean z9) {
                    C6138b.m20617a(progressListener, j9, j10, z9);
                }
            })).build();
            return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20735c()).m24603o(InterfaceC5356a.class)).m16568a(strM15644c, iRound + "", string, multipartBodyBuild);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
