package p207f6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.request.model.AiAgentUploadResponse;
import org.json.JSONException;
import p268l6.C6138b;
import p333r6.AbstractC6767b;
import p333r6.AbstractC6770e;
import p333r6.AbstractC6772g;
import p333r6.InterfaceC6771f;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5846b extends AbstractC6770e {

    /* renamed from: b */
    public InterfaceC6804d<AiAgentUploadResponse> f18427b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f6.b$a */
    public class a implements InterfaceC6771f {
        public a() {
        }

        @Override // p333r6.InterfaceC6771f
        /* renamed from: a */
        public void mo2212a(long bytesWritten, long contentLength, boolean done) {
            C5846b.this.mo19706h(bytesWritten, contentLength, done);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f6.b$b */
    public class b implements InterfaceC6808f<AiAgentUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ AiAnalysisFile f18429a;

        public b(final AiAnalysisFile val$analysisFile) {
            this.f18429a = val$analysisFile;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<AiAgentUploadResponse> call, Throwable throwable) {
            C5846b.this.m22203b("star_file upload failure");
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<AiAgentUploadResponse> call, C6807e0<AiAgentUploadResponse> response) {
            String file_id;
            if (response.m22286g() && response.m22282a() != null) {
                AiAgentUploadResponse aiAgentUploadResponseM22282a = response.m22282a();
                if (aiAgentUploadResponseM22282a.getCode() == 200) {
                    if (aiAgentUploadResponseM22282a.getData() != null) {
                        file_id = aiAgentUploadResponseM22282a.getData().getFile_id();
                    } else {
                        file_id = "";
                    }
                    this.f18429a.m15669c().setFileId(file_id);
                    C5846b.this.f20339a.m22196i(C5846b.this);
                    return;
                }
                C5846b.this.f20339a.m22194g(C5846b.this, aiAgentUploadResponseM22282a.getMsg());
                return;
            }
            C5846b.this.m22203b("star_file upload failed, " + response.m22287h());
        }
    }

    /* renamed from: h */
    public void mo19706h(long bytesWritten, long contentLength, boolean done) {
        this.f20339a.m22195h(this, (int) ((bytesWritten * 100.0f) / contentLength));
    }

    @Override // p333r6.AbstractC6770e
    /* renamed from: a */
    public void mo2210a() {
        InterfaceC6804d<AiAgentUploadResponse> interfaceC6804d = this.f18427b;
        if (interfaceC6804d != null) {
            interfaceC6804d.cancel();
        }
    }

    /* renamed from: i */
    public void m19715i(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) throws JSONException {
        if (!(uploadParam instanceof C5848d)) {
            m22203b("star_file upload failed, session is null");
            return;
        }
        InterfaceC6804d<AiAgentUploadResponse> interfaceC6804dM20618b = C6138b.m20618b(((C5848d) uploadParam).m19716a(), analysisFile.m15669c(), new a());
        this.f18427b = interfaceC6804dM20618b;
        if (interfaceC6804dM20618b == null) {
            m22203b("star_file upload failed, create request failed");
        } else {
            interfaceC6804dM20618b.mo22261i(new b(analysisFile));
        }
    }

    public C5846b(AbstractC6767b uploadManager) {
        super(uploadManager);
    }

    @Override // p333r6.AbstractC6770e
    /* renamed from: c */
    public void mo2211c(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) throws JSONException {
        if (analysisFile.m15669c() == null) {
            m22203b("star_file upload failed, file is null");
        } else {
            m19715i(analysisFile, uploadParam);
        }
    }
}
