package androidx.core.content;

import androidx.core.util.C1156k;
import androidx.core.util.Predicate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.core.content.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C0906e implements Predicate {

    /* renamed from: a */
    public final /* synthetic */ String f787a;

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return this.f787a.equals((String) obj);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate and(Predicate predicate) {
        return C1156k.m862a(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate negate() {
        return C1156k.m863b(this);
    }

    @Override // androidx.core.util.Predicate
    /* renamed from: or */
    public /* synthetic */ Predicate mo667or(Predicate predicate) {
        return C1156k.m864c(this, predicate);
    }
}
