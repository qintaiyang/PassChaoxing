package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class QuantizerCelebi {
    public static Map<Integer, Integer> quantize(int[] iArr, int i11) {
        Set<Integer> setKeySet = new QuantizerWu().quantize(iArr, i11).colorToCount.keySet();
        int[] iArr2 = new int[setKeySet.size()];
        Iterator<Integer> it = setKeySet.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            iArr2[i12] = it.next().intValue();
            i12++;
        }
        return QuantizerWsmeans.quantize(iArr, iArr2, i11);
    }

    private QuantizerCelebi() {
    }
}
