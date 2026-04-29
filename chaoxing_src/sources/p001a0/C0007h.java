package p001a0;

import android.graphics.Path;
import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;
import p531e0.C32678i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0007h {

    /* renamed from: a */
    public final List<AbstractC0000a<C32678i, Path>> f43a;

    /* renamed from: b */
    public final List<AbstractC0000a<Integer, Integer>> f44b;

    /* renamed from: c */
    public final List<Mask> f45c;

    /* renamed from: a */
    public List<AbstractC0000a<C32678i, Path>> m56a() {
        return this.f43a;
    }

    /* renamed from: b */
    public List<Mask> m57b() {
        return this.f45c;
    }

    /* renamed from: c */
    public List<AbstractC0000a<Integer, Integer>> m58c() {
        return this.f44b;
    }

    public C0007h(List<Mask> list) {
        this.f45c = list;
        this.f43a = new ArrayList(list.size());
        this.f44b = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f43a.add(list.get(i11).m9408b().mo131785a());
            this.f44b.add(list.get(i11).m9409c().mo131785a());
        }
    }
}
