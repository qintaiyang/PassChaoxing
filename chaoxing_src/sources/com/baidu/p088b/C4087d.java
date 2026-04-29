package com.baidu.p088b;

import java.util.Comparator;

/* renamed from: com.baidu.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4087d implements Comparator {

    /* renamed from: a */
    final /* synthetic */ C4066c f8412a;

    public C4087d(C4066c c4066c) {
        this.f8412a = c4066c;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(C4058b c4058b, C4058b c4058b2) {
        int i9 = c4058b2.f8276b - c4058b.f8276b;
        if (i9 == 0) {
            boolean z9 = c4058b.f8278d;
            if (z9 && c4058b2.f8278d) {
                return 0;
            }
            if (z9) {
                return -1;
            }
            if (c4058b2.f8278d) {
                return 1;
            }
        }
        return i9;
    }
}
