package p247j5;

import com.chaoxing.aicore.coze.InterfaceC5166a;
import com.chaoxing.aicore.coze.upload.CozeFileData;
import com.chaoxing.aicore.data.AiAgentFile;
import okhttp3.MultipartBody;
import p026c2.C2656b;
import p278m6.C6238e;
import p333r6.C6769d;
import p333r6.InterfaceC6771f;
import p352t4.C7255b;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j5.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6083i {
    /* renamed from: a */
    public static /* synthetic */ void m20420a(InterfaceC6771f interfaceC6771f, long j9, long j10, boolean z9) {
        if (interfaceC6771f != null) {
            interfaceC6771f.mo2212a(j9, j10, z9);
        }
    }

    /* renamed from: b */
    public static InterfaceC6804d<CozeFileData> m20421b(String appId, AiAgentFile agentFile, final InterfaceC6771f progressListener) {
        try {
            return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20735c()).m24603o(InterfaceC5166a.class)).m15820b(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(C2656b.f2097K0, appId).addFormDataPart("type", "2").addFormDataPart("file", agentFile.getName(), new C6769d(agentFile, new InterfaceC6771f() { // from class: j5.h
                @Override // p333r6.InterfaceC6771f
                /* renamed from: a */
                public final void mo2212a(long j9, long j10, boolean z9) {
                    C6083i.m20420a(progressListener, j9, j10, z9);
                }
            })).build());
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static InterfaceC6804d<CozeFileData> m20422c(String appId, String imageBase64) {
        try {
            return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20735c()).m24603o(InterfaceC5166a.class)).m15827i(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart(C2656b.f2097K0, appId).addFormDataPart("base64String", imageBase64).addFormDataPart("type", "1").build());
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
