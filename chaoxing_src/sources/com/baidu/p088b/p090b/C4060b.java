package com.baidu.p088b.p090b;

import java.util.Comparator;

/* renamed from: com.baidu.b.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4060b implements Comparator {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(AbstractC4059a abstractC4059a, AbstractC4059a abstractC4059a2) {
        long jM9128b = abstractC4059a.m9128b() - abstractC4059a2.m9128b();
        if (jM9128b != 0) {
            if (jM9128b > 0) {
                return -1;
            }
            return 1;
        }
        return abstractC4059a.m9125a().compareTo(abstractC4059a2.m9125a());
    }
}
