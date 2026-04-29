package com.baidu.p121b.p123b;

import java.util.Comparator;

/* renamed from: com.baidu.b.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4586b implements Comparator {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(AbstractC4585a abstractC4585a, AbstractC4585a abstractC4585a2) {
        long jM12409b = abstractC4585a.m12409b() - abstractC4585a2.m12409b();
        if (jM12409b != 0) {
            if (jM12409b > 0) {
                return -1;
            }
            return 1;
        }
        return abstractC4585a.m12406a().compareTo(abstractC4585a2.m12406a());
    }
}
