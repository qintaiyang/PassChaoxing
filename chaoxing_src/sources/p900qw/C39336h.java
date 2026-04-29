package p900qw;

import pw.AbstractC39145f;
import pw.AbstractC39146g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qw.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39336h extends AbstractC39146g {
    @Override // pw.AbstractC39146g
    /* renamed from: O */
    public void mo159426O(AbstractC39145f... sprites) {
        int i11 = 0;
        while (i11 < sprites.length) {
            AbstractC39145f abstractC39145f = sprites[i11];
            i11++;
            abstractC39145f.m159396u(i11 * 200);
        }
    }

    @Override // pw.AbstractC39146g
    /* renamed from: P */
    public AbstractC39145f[] mo159427P() {
        return new AbstractC39145f[]{new C39338j(), new C39338j(), new C39338j()};
    }
}
