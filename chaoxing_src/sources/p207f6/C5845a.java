package p207f6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import org.json.JSONException;
import p298o6.AbstractC6339b;
import p298o6.InterfaceC6338a;
import p333r6.AbstractC6767b;
import p333r6.AbstractC6772g;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5845a extends C5846b {

    /* renamed from: c */
    public AbstractC6339b f18422c;

    /* renamed from: d */
    public AbstractC6772g f18423d;

    /* renamed from: e */
    public boolean f18424e;

    /* renamed from: f */
    public final InterfaceC6338a f18425f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f6.a$a */
    public class a implements InterfaceC6338a {
        public a() {
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: a */
        public void mo19707a(AiAnalysisFile analysisFile, String msg) {
            C5845a.this.f20339a.m22194g(C5845a.this, msg);
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: b */
        public void mo19708b(AiAnalysisFile analysisFile, int progress) {
            C5845a.this.f20339a.m22195h(C5845a.this, progress / 2);
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: c */
        public void mo19709c(AiAnalysisFile analysisFile) throws JSONException {
            C5845a.this.f20339a.m22195h(C5845a.this, 50);
            C5845a.this.f18424e = true;
            C5845a c5845a = C5845a.this;
            c5845a.m19715i(analysisFile, c5845a.f18423d);
        }

        @Override // p298o6.InterfaceC6338a
        /* renamed from: d */
        public void mo19710d(AiAnalysisFile analysisFile) throws JSONException {
            C5845a.this.f18424e = false;
            C5845a c5845a = C5845a.this;
            c5845a.m19715i(analysisFile, c5845a.f18423d);
        }
    }

    @Override // p207f6.C5846b
    /* renamed from: h */
    public void mo19706h(long bytesWritten, long contentLength, boolean done) {
        int i9 = (int) ((bytesWritten * 100.0f) / contentLength);
        if (this.f18424e) {
            i9 = (i9 / 2) + 50;
        }
        this.f20339a.m22195h(this, i9);
    }

    /* renamed from: o */
    private void m19704o() {
        AbstractC6339b abstractC6339b = this.f18422c;
        if (abstractC6339b != null) {
            abstractC6339b.m21156g(null);
            this.f18422c.m21151b();
        }
    }

    public C5845a(AbstractC6767b uploadManager) {
        super(uploadManager);
        this.f18425f = new a();
    }

    /* renamed from: p */
    private void m19705p(AiAnalysisFile analysisFile) {
        AbstractC6339b abstractC6339bMo26146N = C7910b.m26178b().mo26146N();
        this.f18422c = abstractC6339bMo26146N;
        abstractC6339bMo26146N.m21156g(this.f18425f);
        this.f18422c.m21152c(analysisFile);
    }

    @Override // p207f6.C5846b, p333r6.AbstractC6770e
    /* renamed from: a */
    public void mo2210a() {
        m19704o();
        super.mo2210a();
    }

    @Override // p207f6.C5846b, p333r6.AbstractC6770e
    /* renamed from: c */
    public void mo2211c(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        if (analysisFile.m15669c() == null) {
            m22203b("star_file upload failed, file is null");
        } else {
            this.f18423d = uploadParam;
            m19705p(analysisFile);
        }
    }
}
