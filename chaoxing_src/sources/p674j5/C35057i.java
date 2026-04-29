package p674j5;

import com.chaoxing.aicore.coze.InterfaceC5692a;
import com.chaoxing.aicore.coze.upload.CozeFileData;
import com.chaoxing.aicore.data.AiAgentFile;
import okhttp3.MultipartBody;
import p761m6.C37667e;
import p911r6.C39463d;
import p911r6.InterfaceC39465f;
import p956t4.C40159b;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j5.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35057i {
    /* renamed from: a */
    public static /* synthetic */ void m139106a(InterfaceC39465f interfaceC39465f, long j11, long j12, boolean z11) {
        if (interfaceC39465f != null) {
            interfaceC39465f.mo5282a(j11, j12, z11);
        }
    }

    /* renamed from: b */
    public static InterfaceC39530d<CozeFileData> m139107b(String appId, AiAgentFile agentFile, final InterfaceC39465f progressListener) {
        try {
            return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154746c()).m164369o(InterfaceC5692a.class)).m19080b(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("app_id", appId).addFormDataPart("type", "2").addFormDataPart("file", agentFile.getName(), new C39463d(agentFile, new InterfaceC39465f() { // from class: j5.h
                @Override // p911r6.InterfaceC39465f
                /* renamed from: a */
                public final void mo5282a(long j11, long j12, boolean z11) {
                    C35057i.m139106a(progressListener, j11, j12, z11);
                }
            })).build());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static InterfaceC39530d<CozeFileData> m139108c(String appId, String imageBase64) {
        try {
            return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154746c()).m164369o(InterfaceC5692a.class)).m19087i(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("app_id", appId).addFormDataPart("base64String", imageBase64).addFormDataPart("type", "1").build());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
