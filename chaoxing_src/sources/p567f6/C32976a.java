package p567f6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import p1147z6.C41879b;
import p803o6.AbstractC38105b;
import p803o6.InterfaceC38104a;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39466g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32976a extends C32977b {

    /* renamed from: c */
    public AbstractC38105b f127075c;

    /* renamed from: d */
    public AbstractC39466g f127076d;

    /* renamed from: e */
    public boolean f127077e;

    /* renamed from: f */
    public final InterfaceC38104a f127078f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f6.a$a */
    public class a implements InterfaceC38104a {
        public a() {
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: a */
        public void mo134043a(AiAnalysisFile analysisFile, String msg) {
            C32976a.this.f143206a.m160249g(C32976a.this, msg);
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: b */
        public void mo134044b(AiAnalysisFile analysisFile, int progress) {
            C32976a.this.f143206a.m160250h(C32976a.this, progress / 2);
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: c */
        public void mo134045c(AiAnalysisFile analysisFile) {
            C32976a.this.f143206a.m160250h(C32976a.this, 50);
            C32976a.this.f127077e = true;
            C32976a c32976a = C32976a.this;
            c32976a.m134051i(analysisFile, c32976a.f127076d);
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: d */
        public void mo134046d(AiAnalysisFile analysisFile) {
            C32976a.this.f127077e = false;
            C32976a c32976a = C32976a.this;
            c32976a.m134051i(analysisFile, c32976a.f127076d);
        }
    }

    @Override // p567f6.C32977b
    /* renamed from: h */
    public void mo134042h(long bytesWritten, long contentLength, boolean done) {
        int i11 = (int) ((bytesWritten * 100.0f) / contentLength);
        if (this.f127077e) {
            i11 = (i11 / 2) + 50;
        }
        this.f143206a.m160250h(this, i11);
    }

    /* renamed from: o */
    private void m134040o() {
        AbstractC38105b abstractC38105b = this.f127075c;
        if (abstractC38105b != null) {
            abstractC38105b.m156855g(null);
            this.f127075c.mo91594b();
        }
    }

    public C32976a(AbstractC39461b uploadManager) {
        super(uploadManager);
        this.f127078f = new a();
    }

    /* renamed from: p */
    private void m134041p(AiAnalysisFile analysisFile) {
        AbstractC38105b abstractC38105bMo91622N = C41879b.m169325b().mo91622N();
        this.f127075c = abstractC38105bMo91622N;
        abstractC38105bMo91622N.m156855g(this.f127078f);
        this.f127075c.mo91595c(analysisFile);
    }

    @Override // p567f6.C32977b, p911r6.AbstractC39464e
    /* renamed from: a */
    public void mo5280a() {
        m134040o();
        super.mo5280a();
    }

    @Override // p567f6.C32977b, p911r6.AbstractC39464e
    /* renamed from: c */
    public void mo5281c(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (analysisFile.m18929c() == null) {
            m160258b("star_file upload failed, file is null");
        } else {
            this.f127076d = uploadParam;
            m134041p(analysisFile);
        }
    }
}
