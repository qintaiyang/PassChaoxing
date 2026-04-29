package p060c6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.repository.C5850e;
import com.chaoxing.aicore.platform.learning.upload.LearningUploadData;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39464e;
import p911r6.AbstractC39466g;
import p911r6.InterfaceC39465f;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3140a extends AbstractC39464e {

    /* renamed from: b */
    public InterfaceC39530d<LearningDataModel<LearningUploadData>> f3767b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c6.a$a */
    public class a implements InterfaceC39465f {
        @Override // p911r6.InterfaceC39465f
        /* renamed from: a */
        public void mo5282a(long bytesWritten, long contentLength, boolean done) {
            C3140a.this.f143206a.m160250h(C3140a.this, (int) ((bytesWritten * 100.0f) / contentLength));
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c6.a$b */
    public class b implements InterfaceC39534f<LearningDataModel<LearningUploadData>> {
        public b() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LearningDataModel<LearningUploadData>> call, Throwable throwable) {
            C3140a.this.m160258b("learning_file upload failure");
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LearningDataModel<LearningUploadData>> call, C39533e0<LearningDataModel<LearningUploadData>> response) {
            if (response.m160417g() && response.m160413a() != null) {
                if (response.m160413a().getResult() == 1) {
                    C3140a.this.f143206a.m160251i(C3140a.this);
                    return;
                } else {
                    C3140a.this.f143206a.m160249g(C3140a.this, "");
                    return;
                }
            }
            C3140a.this.m160258b("learning_file upload failed, " + response.m160418h());
        }
    }

    /* renamed from: i */
    private void m5279i(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (!(uploadParam instanceof C3142c)) {
            m160258b("learning_file upload failed");
            return;
        }
        C3142c c3142c = (C3142c) uploadParam;
        InterfaceC39530d<LearningDataModel<LearningUploadData>> interfaceC39530dM19606x = C5850e.m19606x(c3142c.m5287b(), c3142c.m5286a(), analysisFile.m18929c(), new a());
        this.f3767b = interfaceC39530dM19606x;
        if (interfaceC39530dM19606x == null) {
            m160258b("learning_file upload failed, request create fail");
        } else {
            interfaceC39530dM19606x.mo160392i(new b());
        }
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: a */
    public void mo5280a() {
        InterfaceC39530d<LearningDataModel<LearningUploadData>> interfaceC39530d = this.f3767b;
        if (interfaceC39530d != null) {
            interfaceC39530d.cancel();
        }
    }

    public C3140a(AbstractC39461b uploadManager) {
        super(uploadManager);
    }

    @Override // p911r6.AbstractC39464e
    /* renamed from: c */
    public void mo5281c(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (analysisFile.m18929c() == null) {
            m160258b("learning_file upload failed, file is null");
        } else {
            m5279i(analysisFile, uploadParam);
        }
    }
}
