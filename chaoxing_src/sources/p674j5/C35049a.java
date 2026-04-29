package p674j5;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import p1147z6.C41879b;
import p803o6.AbstractC38105b;
import p803o6.InterfaceC38104a;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39466g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35049a extends C35050b {

    /* renamed from: c */
    public AbstractC38105b f132537c;

    /* renamed from: d */
    public AbstractC39466g f132538d;

    /* renamed from: e */
    public boolean f132539e;

    /* renamed from: f */
    public final InterfaceC38104a f132540f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j5.a$a */
    public class a implements InterfaceC38104a {
        public a() {
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: a */
        public void mo134043a(AiAnalysisFile analysisFile, String msg) {
            C35049a.this.f143206a.m160249g(C35049a.this, msg);
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: b */
        public void mo134044b(AiAnalysisFile analysisFile, int progress) {
            C35049a.this.f143206a.m160250h(C35049a.this, progress / 2);
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: c */
        public void mo134045c(AiAnalysisFile analysisFile) {
            C35049a.this.f143206a.m160250h(C35049a.this, 50);
            C35049a.this.f132539e = true;
            C35049a c35049a = C35049a.this;
            c35049a.m139104i(analysisFile, c35049a.f132538d);
        }

        @Override // p803o6.InterfaceC38104a
        /* renamed from: d */
        public void mo134046d(AiAnalysisFile analysisFile) {
            C35049a.this.f132539e = false;
            C35049a c35049a = C35049a.this;
            c35049a.m139104i(analysisFile, c35049a.f132538d);
        }
    }

    @Override // p674j5.C35050b
    /* renamed from: h */
    public void mo139097h(long bytesWritten, long contentLength, boolean done) {
        int i11 = (int) ((bytesWritten * 100.0f) / contentLength);
        if (this.f132539e) {
            i11 = (i11 / 2) + 50;
        }
        this.f143206a.m160250h(this, i11);
    }

    /* renamed from: o */
    public final void m139098o() {
        AbstractC38105b abstractC38105b = this.f132537c;
        if (abstractC38105b != null) {
            abstractC38105b.m156855g(null);
            this.f132537c.mo91594b();
        }
    }

    public C35049a(AbstractC39461b uploadManager) {
        super(uploadManager);
        this.f132540f = new a();
    }

    @Override // p674j5.C35050b, p911r6.AbstractC39464e
    /* renamed from: a */
    public void mo5280a() {
        m139098o();
        super.mo5280a();
    }

    @Override // p674j5.C35050b, p911r6.AbstractC39464e
    /* renamed from: c */
    public void mo5281c(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (analysisFile.m18929c() == null) {
            m160258b("star_file upload failed, file is null");
        } else {
            this.f132538d = uploadParam;
            m139099p(analysisFile);
        }
    }

    /* renamed from: p */
    public final void m139099p(AiAnalysisFile analysisFile) {
        AbstractC38105b abstractC38105bMo91622N = C41879b.m169325b().mo91622N();
        this.f132537c = abstractC38105bMo91622N;
        abstractC38105bMo91622N.m156855g(this.f132540f);
        this.f132537c.mo91595c(analysisFile);
    }
}
