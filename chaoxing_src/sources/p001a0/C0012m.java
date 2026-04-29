package p001a0;

import android.graphics.Path;
import androidx.annotation.Nullable;
import java.util.List;
import p1140z.InterfaceC41815t;
import p531e0.C32678i;
import p641i0.C33738i;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0012m extends AbstractC0000a<C32678i, Path> {

    /* renamed from: i */
    public final C32678i f54i;

    /* renamed from: j */
    public final Path f55j;

    /* renamed from: k */
    public List<InterfaceC41815t> f56k;

    @Override // p001a0.AbstractC0000a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path mo25i(C34998a<C32678i> c34998a, float f11) {
        this.f54i.m132869c(c34998a.f132434b, c34998a.f132435c, f11);
        C32678i c32678iMo169096h = this.f54i;
        List<InterfaceC41815t> list = this.f56k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c32678iMo169096h = this.f56k.get(size).mo169096h(c32678iMo169096h);
            }
        }
        C33738i.m136663i(c32678iMo169096h, this.f55j);
        return this.f55j;
    }

    /* renamed from: q */
    public void m66q(@Nullable List<InterfaceC41815t> list) {
        this.f56k = list;
    }

    public C0012m(List<C34998a<C32678i>> list) {
        super(list);
        this.f54i = new C32678i();
        this.f55j = new Path();
    }
}
