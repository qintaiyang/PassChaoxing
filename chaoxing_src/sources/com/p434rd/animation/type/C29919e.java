package com.p434rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import androidx.annotation.NonNull;
import b00.C2835b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29919e extends C29918d {
    @Override // com.p434rd.animation.type.C29918d
    @NonNull
    /* renamed from: n */
    public PropertyValuesHolder mo121065n(boolean z11) {
        int i11;
        int i12;
        String str;
        if (z11) {
            i12 = this.f113412l;
            i11 = (int) (i12 * this.f113413m);
            str = C29918d.f113410r;
        } else {
            i11 = this.f113412l;
            i12 = (int) (i11 * this.f113413m);
            str = C29918d.f113411s;
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i11, i12);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    public C29919e(@NonNull C2835b.a aVar) {
        super(aVar);
    }
}
