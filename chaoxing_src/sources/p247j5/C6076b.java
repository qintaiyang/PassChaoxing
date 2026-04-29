package p247j5;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.upload.CozeFileData;
import com.chaoxing.aicore.data.AiAgentFile;
import p333r6.AbstractC6767b;
import p333r6.AbstractC6770e;
import p333r6.AbstractC6772g;
import p333r6.InterfaceC6771f;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6076b extends AbstractC6770e {

    /* renamed from: b */
    public InterfaceC6804d<CozeFileData> f18814b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j5.b$a */
    public class a implements InterfaceC6771f {
        public a() {
        }

        @Override // p333r6.InterfaceC6771f
        /* renamed from: a */
        public void mo2212a(long bytesWritten, long contentLength, boolean done) {
            C6076b.this.mo20411h(bytesWritten, contentLength, done);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j5.b$b */
    public class b implements InterfaceC6808f<CozeFileData> {

        /* renamed from: a */
        public final /* synthetic */ AiAgentFile f18816a;

        public b(final AiAgentFile val$agentFile) {
            this.f18816a = val$agentFile;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<CozeFileData> call, Throwable throwable) {
            C6076b.this.m22203b("coze_file upload failure");
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<CozeFileData> call, C6807e0<CozeFileData> response) {
            if (response.m22286g() && response.m22282a() != null) {
                CozeFileData cozeFileDataM22282a = response.m22282a();
                if (cozeFileDataM22282a.isStatus()) {
                    this.f18816a.setFileId(cozeFileDataM22282a.getObjectid());
                    this.f18816a.setLength_str(cozeFileDataM22282a.getSize());
                    this.f18816a.setPicUrl(cozeFileDataM22282a.getPicUrl());
                    C6076b.this.f20339a.m22196i(C6076b.this);
                    return;
                }
                C6076b.this.f20339a.m22194g(C6076b.this, cozeFileDataM22282a.getMsg());
                return;
            }
            C6076b.this.m22203b("coze_file upload failed, " + response.m22287h());
        }
    }

    /* renamed from: h */
    public void mo20411h(long bytesWritten, long contentLength, boolean done) {
        this.f20339a.m22195h(this, (int) ((bytesWritten * 100.0f) / contentLength));
    }

    @Override // p333r6.AbstractC6770e
    /* renamed from: a */
    public void mo2210a() {
        InterfaceC6804d<CozeFileData> interfaceC6804d = this.f18814b;
        if (interfaceC6804d != null) {
            interfaceC6804d.cancel();
        }
    }

    /* renamed from: i */
    public void m20418i(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        if (!(uploadParam instanceof C6081g)) {
            m22203b("coze_file upload failed, appId is null");
            return;
        }
        AiAgentFile aiAgentFileM15669c = analysisFile.m15669c();
        InterfaceC6804d<CozeFileData> interfaceC6804dM20421b = C6083i.m20421b(((C6081g) uploadParam).m20419a(), aiAgentFileM15669c, new a());
        this.f18814b = interfaceC6804dM20421b;
        if (interfaceC6804dM20421b == null) {
            m22203b("coze_file upload failed, request create fail");
        } else {
            interfaceC6804dM20421b.mo22261i(new b(aiAgentFileM15669c));
        }
    }

    public C6076b(AbstractC6767b uploadManager) {
        super(uploadManager);
    }

    @Override // p333r6.AbstractC6770e
    /* renamed from: c */
    public void mo2211c(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        if (analysisFile.m15669c() == null) {
            m22203b("coze_file upload failed, file is null");
        } else {
            m20418i(analysisFile, uploadParam);
        }
    }
}
