package p674j5;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.upload.CozeFileData;
import com.chaoxing.aicore.data.AiAgentFile;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39464e;
import p911r6.AbstractC39466g;
import p911r6.InterfaceC39465f;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35050b extends AbstractC39464e {

    /* renamed from: b */
    public InterfaceC39530d<CozeFileData> f132542b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j5.b$a */
    public class a implements InterfaceC39465f {
        public a() {
        }

        @Override // p911r6.InterfaceC39465f
        /* renamed from: a */
        public void mo5282a(long bytesWritten, long contentLength, boolean done) {
            C35050b.this.mo139097h(bytesWritten, contentLength, done);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j5.b$b */
    public class b implements InterfaceC39534f<CozeFileData> {

        /* renamed from: a */
        public final /* synthetic */ AiAgentFile f132544a;

        public b(final AiAgentFile val$agentFile) {
            this.f132544a = val$agentFile;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CozeFileData> call, Throwable throwable) {
            C35050b.this.m160258b("coze_file upload failure");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CozeFileData> call, C39533e0<CozeFileData> response) {
            if (response.m160417g() && response.m160413a() != null) {
                CozeFileData cozeFileDataM160413a = response.m160413a();
                if (cozeFileDataM160413a.isStatus()) {
                    this.f132544a.setFileId(cozeFileDataM160413a.getObjectid());
                    this.f132544a.setLength_str(cozeFileDataM160413a.getSize());
                    this.f132544a.setPicUrl(cozeFileDataM160413a.getPicUrl());
                    C35050b.this.f143206a.m160251i(C35050b.this);
                    return;
                }
                C35050b.this.f143206a.m160249g(C35050b.this, cozeFileDataM160413a.getMsg());
                return;
            }
            C35050b.this.m160258b("coze_file upload failed, " + response.m160418h());
        }
    }

    /* renamed from: h */
    public void mo139097h(long bytesWritten, long contentLength, boolean done) {
        this.f143206a.m160250h(this, (int) ((bytesWritten * 100.0f) / contentLength));
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: a */
    public void mo5280a() {
        InterfaceC39530d<CozeFileData> interfaceC39530d = this.f132542b;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
        }
    }

    /* renamed from: i */
    public void m139104i(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (!(uploadParam instanceof C35055g)) {
            m160258b("coze_file upload failed, appId is null");
            return;
        }
        AiAgentFile aiAgentFileM18929c = analysisFile.m18929c();
        InterfaceC39530d<CozeFileData> interfaceC39530dM139107b = C35057i.m139107b(((C35055g) uploadParam).m139105a(), aiAgentFileM18929c, new a());
        this.f132542b = interfaceC39530dM139107b;
        if (interfaceC39530dM139107b == null) {
            m160258b("coze_file upload failed, request create fail");
        } else {
            interfaceC39530dM139107b.mo160392i(new b(aiAgentFileM18929c));
        }
    }

    public C35050b(AbstractC39461b uploadManager) {
        super(uploadManager);
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: c */
    public void mo5281c(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (analysisFile.m18929c() == null) {
            m160258b("coze_file upload failed, file is null");
        } else {
            m139104i(analysisFile, uploadParam);
        }
    }
}
