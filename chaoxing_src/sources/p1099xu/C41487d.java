package p1099xu;

import android.util.SparseArray;
import com.chaychan.adapter.ItemProviderException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xu.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41487d {

    /* renamed from: a */
    public SparseArray<AbstractC41484a> f150825a = new SparseArray<>();

    /* renamed from: a */
    public SparseArray<AbstractC41484a> m167899a() {
        return this.f150825a;
    }

    /* renamed from: b */
    public void m167900b(AbstractC41484a abstractC41484a) {
        if (abstractC41484a == null) {
            throw new ItemProviderException("ItemProvider can not be null");
        }
        int iMo54679e = abstractC41484a.mo54679e();
        if (this.f150825a.get(iMo54679e) == null) {
            this.f150825a.put(iMo54679e, abstractC41484a);
        }
    }
}
