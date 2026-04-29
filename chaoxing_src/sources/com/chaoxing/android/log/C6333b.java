package com.chaoxing.android.log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6333b<E> implements InterfaceC6349r<E[]> {
    @Override // com.chaoxing.android.log.InterfaceC6349r
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String map(@NonNull E[] eArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        int i11 = 0;
        while (i11 < eArr.length) {
            sb2.append(m22915b(eArr[i11]));
            sb2.append(i11 < eArr.length + (-1) ? ", " : "");
            i11++;
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Nullable
    /* renamed from: b */
    public String m22915b(E e11) {
        if (e11 != null) {
            return e11.toString();
        }
        return null;
    }
}
