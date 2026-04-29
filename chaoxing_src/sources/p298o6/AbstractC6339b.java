package p298o6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC6339b {

    /* renamed from: a */
    public InterfaceC6338a f19557a;

    /* renamed from: b */
    public abstract void m21151b();

    /* renamed from: c */
    public abstract void m21152c(AiAnalysisFile analysisFile);

    /* renamed from: e */
    public abstract boolean m21154e(AiAnalysisFile analysisFile);

    /* renamed from: a */
    public void m21150a(AiAnalysisFile analysisFile) {
        InterfaceC6338a interfaceC6338a = this.f19557a;
        if (interfaceC6338a != null) {
            interfaceC6338a.mo19710d(analysisFile);
        }
    }

    /* renamed from: d */
    public void m21153d(AiAnalysisFile analysisFile, String msg) {
        InterfaceC6338a interfaceC6338a = this.f19557a;
        if (interfaceC6338a != null) {
            interfaceC6338a.mo19707a(analysisFile, msg);
        }
    }

    /* renamed from: f */
    public void m21155f(AiAnalysisFile analysisFile, int progress) {
        InterfaceC6338a interfaceC6338a = this.f19557a;
        if (interfaceC6338a != null) {
            interfaceC6338a.mo19708b(analysisFile, progress);
        }
    }

    /* renamed from: g */
    public void m21156g(InterfaceC6338a downloadCallback) {
        this.f19557a = downloadCallback;
    }

    /* renamed from: h */
    public void m21157h(AiAnalysisFile analysisFile) {
        InterfaceC6338a interfaceC6338a = this.f19557a;
        if (interfaceC6338a != null) {
            interfaceC6338a.mo19709c(analysisFile);
        }
    }
}
