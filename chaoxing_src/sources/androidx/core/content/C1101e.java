package androidx.core.content;

import androidx.core.util.C1351k;
import androidx.core.util.Predicate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.core.content.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C1101e implements Predicate {

    /* renamed from: a */
    public final /* synthetic */ String f1517a;

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return this.f1517a.equals((String) obj);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate and(Predicate predicate) {
        return C1351k.m1798a(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public /* synthetic */ Predicate negate() {
        return C1351k.m1799b(this);
    }

    @Override // androidx.core.util.Predicate
    /* renamed from: or */
    public /* synthetic */ Predicate mo1603or(Predicate predicate) {
        return C1351k.m1800c(this, predicate);
    }
}
