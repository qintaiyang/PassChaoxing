package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import r40.InterfaceC39428c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34813i<T> implements InterfaceC39428c<List<T>, List<T>, List<T>> {

    /* renamed from: a */
    public final Comparator<? super T> f132042a;

    public C34813i(Comparator<? super T> comparator) {
        this.f132042a = comparator;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0037, code lost:
    
        r3 = null;
     */
    @Override // r40.InterfaceC39428c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<T> apply(List<T> list, List<T> list2) throws Exception {
        T next;
        T next2;
        int size = list.size() + list2.size();
        if (size == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(size);
        Iterator<T> it = list.iterator();
        Iterator<T> it2 = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
        } else {
            next = null;
        }
        if (it2.hasNext()) {
            next2 = it2.next();
            while (next != null && next2 != null) {
                if (this.f132042a.compare(next, next2) < 0) {
                    arrayList.add(next);
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                } else {
                    arrayList.add(next2);
                    if (it2.hasNext()) {
                        next2 = it2.next();
                    }
                }
            }
            if (next != null) {
                arrayList.add(next);
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            } else {
                arrayList.add(next2);
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
            }
            return arrayList;
        }
        next2 = null;
    }
}
