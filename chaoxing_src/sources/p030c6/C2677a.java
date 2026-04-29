package p030c6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.repository.C5324e;
import com.chaoxing.aicore.platform.learning.upload.LearningUploadData;
import p333r6.AbstractC6767b;
import p333r6.AbstractC6770e;
import p333r6.AbstractC6772g;
import p333r6.InterfaceC6771f;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2677a extends AbstractC6770e {

    /* renamed from: b */
    public InterfaceC6804d<LearningDataModel<LearningUploadData>> f2232b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c6.a$a */
    public class a implements InterfaceC6771f {
        @Override // p333r6.InterfaceC6771f
        /* renamed from: a */
        public void mo2212a(long bytesWritten, long contentLength, boolean done) {
            C2677a.this.f20339a.m22195h(C2677a.this, (int) ((bytesWritten * 100.0f) / contentLength));
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c6.a$b */
    public class b implements InterfaceC6808f<LearningDataModel<LearningUploadData>> {
        public b() {
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<LearningDataModel<LearningUploadData>> call, Throwable throwable) {
            C2677a.this.m22203b("learning_file upload failure");
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<LearningDataModel<LearningUploadData>> call, C6807e0<LearningDataModel<LearningUploadData>> response) {
            if (response.m22286g() && response.m22282a() != null) {
                if (response.m22282a().getResult() == 1) {
                    C2677a.this.f20339a.m22196i(C2677a.this);
                    return;
                } else {
                    C2677a.this.f20339a.m22194g(C2677a.this, "");
                    return;
                }
            }
            C2677a.this.m22203b("learning_file upload failed, " + response.m22287h());
        }
    }

    /* renamed from: i */
    private void m2209i(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        if (!(uploadParam instanceof C2679c)) {
            m22203b("learning_file upload failed");
            return;
        }
        C2679c c2679c = (C2679c) uploadParam;
        InterfaceC6804d<LearningDataModel<LearningUploadData>> interfaceC6804dM16346x = C5324e.m16346x(c2679c.m2217b(), c2679c.m2216a(), analysisFile.m15669c(), new a());
        this.f2232b = interfaceC6804dM16346x;
        if (interfaceC6804dM16346x == null) {
            m22203b("learning_file upload failed, request create fail");
        } else {
            interfaceC6804dM16346x.mo22261i(new b());
        }
    }

    @Override // p333r6.AbstractC6770e
    /* renamed from: a */
    public void mo2210a() {
        InterfaceC6804d<LearningDataModel<LearningUploadData>> interfaceC6804d = this.f2232b;
        if (interfaceC6804d != null) {
            interfaceC6804d.cancel();
        }
    }

    public C2677a(AbstractC6767b uploadManager) {
        super(uploadManager);
    }

    @Override // p333r6.AbstractC6770e
    /* renamed from: c */
    public void mo2211c(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        if (analysisFile.m15669c() == null) {
            m22203b("learning_file upload failed, file is null");
        } else {
            m2209i(analysisFile, uploadParam);
        }
    }
}
