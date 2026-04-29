package com.baidu.p121b;

import java.util.Comparator;

/* renamed from: com.baidu.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4613d implements Comparator {

    /* renamed from: a */
    final /* synthetic */ C4592c f10139a;

    public C4613d(C4592c c4592c) {
        this.f10139a = c4592c;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(C4584b c4584b, C4584b c4584b2) {
        int i11 = c4584b2.f10003b - c4584b.f10003b;
        if (i11 == 0) {
            boolean z11 = c4584b.f10005d;
            if (z11 && c4584b2.f10005d) {
                return 0;
            }
            if (z11) {
                return -1;
            }
            if (c4584b2.f10005d) {
                return 1;
            }
        }
        return i11;
    }
}
