package p803o6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC38105b {

    /* renamed from: a */
    public InterfaceC38104a f140691a;

    /* renamed from: b */
    public abstract void mo91594b();

    /* renamed from: c */
    public abstract void mo91595c(AiAnalysisFile analysisFile);

    /* renamed from: e */
    public abstract boolean mo91596e(AiAnalysisFile analysisFile);

    /* renamed from: a */
    public void m156852a(AiAnalysisFile analysisFile) {
        InterfaceC38104a interfaceC38104a = this.f140691a;
        if (interfaceC38104a != null) {
            interfaceC38104a.mo134046d(analysisFile);
        }
    }

    /* renamed from: d */
    public void m156853d(AiAnalysisFile analysisFile, String msg) {
        InterfaceC38104a interfaceC38104a = this.f140691a;
        if (interfaceC38104a != null) {
            interfaceC38104a.mo134043a(analysisFile, msg);
        }
    }

    /* renamed from: f */
    public void m156854f(AiAnalysisFile analysisFile, int progress) {
        InterfaceC38104a interfaceC38104a = this.f140691a;
        if (interfaceC38104a != null) {
            interfaceC38104a.mo134044b(analysisFile, progress);
        }
    }

    /* renamed from: g */
    public void m156855g(InterfaceC38104a downloadCallback) {
        this.f140691a = downloadCallback;
    }

    /* renamed from: h */
    public void m156856h(AiAnalysisFile analysisFile) {
        InterfaceC38104a interfaceC38104a = this.f140691a;
        if (interfaceC38104a != null) {
            interfaceC38104a.mo134045c(analysisFile);
        }
    }
}
