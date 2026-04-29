package p333r6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC6770e {

    /* renamed from: a */
    public final AbstractC6767b f20339a;

    /* renamed from: a */
    public abstract void mo2210a();

    /* renamed from: c */
    public abstract void mo2211c(AiAnalysisFile analysisFile, AbstractC6772g uploadParam);

    /* renamed from: b */
    public void m22203b(String msg) {
        AbstractC6767b abstractC6767b = this.f20339a;
        if (abstractC6767b != null) {
            abstractC6767b.m22194g(this, msg);
        }
    }

    public AbstractC6770e(AbstractC6767b uploadManager) {
        this.f20339a = uploadManager;
    }
}
