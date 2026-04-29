package p001a0;

import com.airbnb.lottie.model.DocumentData;
import java.util.List;
import p669j0.C34998a;
import p669j0.C34999b;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0014o extends AbstractC0006g<DocumentData> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a0.o$a */
    public class a extends C35007j<DocumentData> {

        /* renamed from: d */
        public final /* synthetic */ C34999b f63d;

        /* renamed from: e */
        public final /* synthetic */ C35007j f64e;

        /* renamed from: f */
        public final /* synthetic */ DocumentData f65f;

        public a(C34999b c34999b, C35007j c35007j, DocumentData documentData) {
            this.f63d = c34999b;
            this.f64e = c35007j;
            this.f65f = documentData;
        }

        @Override // p669j0.C35007j
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public DocumentData mo47a(C34999b<DocumentData> c34999b) {
            this.f63d.m139005h(c34999b.m139003f(), c34999b.m138998a(), c34999b.m139004g().f7043a, c34999b.m138999b().f7043a, c34999b.m139001d(), c34999b.m139000c(), c34999b.m139002e());
            String str = (String) this.f64e.mo47a(this.f63d);
            DocumentData documentDataM138999b = c34999b.m139000c() == 1.0f ? c34999b.m138999b() : c34999b.m139004g();
            this.f65f.m9406a(str, documentDataM138999b.f7044b, documentDataM138999b.f7045c, documentDataM138999b.f7046d, documentDataM138999b.f7047e, documentDataM138999b.f7048f, documentDataM138999b.f7049g, documentDataM138999b.f7050h, documentDataM138999b.f7051i, documentDataM138999b.f7052j, documentDataM138999b.f7053k);
            return this.f65f;
        }
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public DocumentData mo25i(C34998a<DocumentData> c34998a, float f11) {
        DocumentData documentData;
        C35007j<A> c35007j = this.f22e;
        if (c35007j == 0) {
            return (f11 != 1.0f || (documentData = c34998a.f132435c) == null) ? c34998a.f132434b : documentData;
        }
        float f12 = c34998a.f132439g;
        Float f13 = c34998a.f132440h;
        float fFloatValue = f13 == null ? Float.MAX_VALUE : f13.floatValue();
        DocumentData documentData2 = c34998a.f132434b;
        DocumentData documentData3 = documentData2;
        DocumentData documentData4 = c34998a.f132435c;
        return (DocumentData) c35007j.m139016b(f12, fFloatValue, documentData3, documentData4 == null ? documentData2 : documentData4, f11, m20d(), m22f());
    }

    /* renamed from: q */
    public void m72q(C35007j<String> c35007j) {
        super.m30n(new a(new C34999b(), c35007j, new DocumentData()));
    }

    public C0014o(List<C34998a<DocumentData>> list) {
        super(list);
    }
}
