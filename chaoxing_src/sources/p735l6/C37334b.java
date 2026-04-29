package p735l6;

import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.C5688b;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.request.agent.InterfaceC5882a;
import com.chaoxing.aicore.request.model.AiAgentUploadResponse;
import java.util.Date;
import okhttp3.MultipartBody;
import org.json.JSONObject;
import p006a5.C0094d;
import p761m6.C37667e;
import p911r6.C39463d;
import p911r6.InterfaceC39465f;
import p956t4.C40159b;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37334b {
    /* renamed from: a */
    public static /* synthetic */ void m153596a(InterfaceC39465f interfaceC39465f, long j11, long j12, boolean z11) {
        if (interfaceC39465f != null) {
            interfaceC39465f.mo5282a(j11, j12, z11);
        }
    }

    /* renamed from: b */
    public static InterfaceC39530d<AiAgentUploadResponse> m153597b(String sessionId, AiAgentFile agentFile, final InterfaceC39465f progressListener) {
        try {
            C5688b c5688bM19001c = C0094d.m405e().m19001c();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", AiAccountManager.m18917c().m18919d().getFid());
            jSONObject.put("uid", AiAccountManager.m18917c().m18919d().getUid());
            jSONObject.put("product", c5688bM19001c.m19010a());
            jSONObject.put("rebot_id", c5688bM19001c.m19012c());
            jSONObject.put("session_id", sessionId);
            String string = jSONObject.toString();
            int iRound = Math.round(new Date().getTime() / 1000.0f);
            String strM18904c = C5668m.m18904c((string + "[" + c5688bM19001c.m19011b() + "][" + iRound + "]").replace("\\/", "/"));
            MultipartBody multipartBodyBuild = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", agentFile.getName(), new C39463d(agentFile, new InterfaceC39465f() { // from class: l6.a
                @Override // p911r6.InterfaceC39465f
                /* renamed from: a */
                public final void mo5282a(long j11, long j12, boolean z11) {
                    C37334b.m153596a(progressListener, j11, j12, z11);
                }
            })).build();
            return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154746c()).m164369o(InterfaceC5882a.class)).m19827a(strM18904c, iRound + "", string, multipartBodyBuild);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
