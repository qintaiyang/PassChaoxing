package p911r6;

import com.chaoxing.aicore.analysis.AiAnalysisFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC39464e {

    /* renamed from: a */
    public final AbstractC39461b f143206a;

    /* renamed from: a */
    public abstract void mo5280a();

    /* renamed from: c */
    public abstract void mo5281c(AiAnalysisFile analysisFile, AbstractC39466g uploadParam);

    /* renamed from: b */
    public void m160258b(String msg) {
        AbstractC39461b abstractC39461b = this.f143206a;
        if (abstractC39461b != null) {
            abstractC39461b.m160249g(this, msg);
        }
    }

    public AbstractC39464e(AbstractC39461b uploadManager) {
        this.f143206a = uploadManager;
    }
}
