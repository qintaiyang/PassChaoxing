package io.reactivex.internal.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34819o<T> implements InterfaceC39440o<List<T>, List<T>> {

    /* renamed from: a */
    public final Comparator<? super T> f132051a;

    @Override // r40.InterfaceC39440o
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<T> apply(List<T> list) throws Exception {
        Collections.sort(list, this.f132051a);
        return list;
    }

    public C34819o(Comparator<? super T> comparator) {
        this.f132051a = comparator;
    }
}
