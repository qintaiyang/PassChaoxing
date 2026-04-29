package p247j5;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import p298o6.AbstractC6339b;
import p298o6.InterfaceC6338a;
import p333r6.AbstractC6767b;
import p333r6.AbstractC6772g;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6075a extends C6076b {

    /* renamed from: c */
    public AbstractC6339b f18809c;

    /* renamed from: d */
    public AbstractC6772g f18810d;

    /* renamed from: e */
    public boolean f18811e;

    /* renamed from: f */
    public final InterfaceC6338a f18812f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j5.a$a */
    public class a implements InterfaceC6338a {
        public a() {
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: a */
        public void mo19707a(AiAnalysisFile analysisFile, String msg) {
            C6075a.this.f20339a.m22194g(C6075a.this, msg);
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: b */
        public void mo19708b(AiAnalysisFile analysisFile, int progress) {
            C6075a.this.f20339a.m22195h(C6075a.this, progress / 2);
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: c */
        public void mo19709c(AiAnalysisFile analysisFile) {
            C6075a.this.f20339a.m22195h(C6075a.this, 50);
            C6075a.this.f18811e = true;
            C6075a c6075a = C6075a.this;
            c6075a.m20418i(analysisFile, c6075a.f18810d);
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: d */
        public void mo19710d(AiAnalysisFile analysisFile) {
            C6075a.this.f18811e = false;
            C6075a c6075a = C6075a.this;
            c6075a.m20418i(analysisFile, c6075a.f18810d);
        }
    }

    @Override // p247j5.C6076b
    /* renamed from: h */
    public void mo20411h(long bytesWritten, long contentLength, boolean done) {
        int i9 = (int) ((bytesWritten * 100.0f) / contentLength);
        if (this.f18811e) {
            i9 = (i9 / 2) + 50;
        }
        this.f20339a.m22195h(this, i9);
    }

    /* renamed from: o */
    public final void m20412o() {
        AbstractC6339b abstractC6339b = this.f18809c;
        if (abstractC6339b != null) {
            abstractC6339b.m21156g(null);
            this.f18809c.m21151b();
        }
    }

    public C6075a(AbstractC6767b uploadManager) {
        super(uploadManager);
        this.f18812f = new a();
    }

    @Override // p247j5.C6076b, p333r6.AbstractC6770e
    /* renamed from: a */
    public void mo2210a() {
        m20412o();
        super.mo2210a();
    }

    @Override // p247j5.C6076b, p333r6.AbstractC6770e
    /* renamed from: c */
    public void mo2211c(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        if (analysisFile.m15669c() == null) {
            m22203b("star_file upload failed, file is null");
        } else {
            this.f18810d = uploadParam;
            m20413p(analysisFile);
        }
    }

    /* renamed from: p */
    public final void m20413p(AiAnalysisFile analysisFile) {
        AbstractC6339b abstractC6339bMo26146N = C7910b.m26178b().mo26146N();
        this.f18809c = abstractC6339bMo26146N;
        abstractC6339bMo26146N.m21156g(this.f18812f);
        this.f18809c.m21152c(analysisFile);
    }
}
