package p567f6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.request.model.AiAgentUploadResponse;
import p735l6.C37334b;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39464e;
import p911r6.AbstractC39466g;
import p911r6.InterfaceC39465f;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32977b extends AbstractC39464e {

    /* renamed from: b */
    public InterfaceC39530d<AiAgentUploadResponse> f127080b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f6.b$a */
    public class a implements InterfaceC39465f {
        public a() {
        }

        @Override // p911r6.InterfaceC39465f
        /* renamed from: a */
        public void mo5282a(long bytesWritten, long contentLength, boolean done) {
            C32977b.this.mo134042h(bytesWritten, contentLength, done);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f6.b$b */
    public class b implements InterfaceC39534f<AiAgentUploadResponse> {

        /* renamed from: a */
        public final /* synthetic */ AiAnalysisFile f127082a;

        public b(final AiAnalysisFile val$analysisFile) {
            this.f127082a = val$analysisFile;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AiAgentUploadResponse> call, Throwable throwable) {
            C32977b.this.m160258b("star_file upload failure");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<AiAgentUploadResponse> call, C39533e0<AiAgentUploadResponse> response) {
            String file_id;
            if (response.m160417g() && response.m160413a() != null) {
                AiAgentUploadResponse aiAgentUploadResponseM160413a = response.m160413a();
                if (aiAgentUploadResponseM160413a.getCode() == 200) {
                    if (aiAgentUploadResponseM160413a.getData() != null) {
                        file_id = aiAgentUploadResponseM160413a.getData().getFile_id();
                    } else {
                        file_id = "";
                    }
                    this.f127082a.m18929c().setFileId(file_id);
                    C32977b.this.f143206a.m160251i(C32977b.this);
                    return;
                }
                C32977b.this.f143206a.m160249g(C32977b.this, aiAgentUploadResponseM160413a.getMsg());
                return;
            }
            C32977b.this.m160258b("star_file upload failed, " + response.m160418h());
        }
    }

    /* renamed from: h */
    public void mo134042h(long bytesWritten, long contentLength, boolean done) {
        this.f143206a.m160250h(this, (int) ((bytesWritten * 100.0f) / contentLength));
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: a */
    public void mo5280a() {
        InterfaceC39530d<AiAgentUploadResponse> interfaceC39530d = this.f127080b;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
        }
    }

    /* renamed from: i */
    public void m134051i(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (!(uploadParam instanceof C32979d)) {
            m160258b("star_file upload failed, session is null");
            return;
        }
        InterfaceC39530d<AiAgentUploadResponse> interfaceC39530dM153597b = C37334b.m153597b(((C32979d) uploadParam).m134052a(), analysisFile.m18929c(), new a());
        this.f127080b = interfaceC39530dM153597b;
        if (interfaceC39530dM153597b == null) {
            m160258b("star_file upload failed, create request failed");
        } else {
            interfaceC39530dM153597b.mo160392i(new b(analysisFile));
        }
    }

    public C32977b(AbstractC39461b uploadManager) {
        super(uploadManager);
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: c */
    public void mo5281c(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (analysisFile.m18929c() == null) {
            m160258b("star_file upload failed, file is null");
        } else {
            m134051i(analysisFile, uploadParam);
        }
    }
}
