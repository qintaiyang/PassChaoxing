package com.chaoxing.mobile.util;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22765e0 {
    /* renamed from: a */
    public static <T> T m91329a(Parcelable parcelable) {
        Parcel parcelObtain = null;
        if (parcelable == null) {
            return null;
        }
        try {
            parcelObtain = Parcel.obtain();
            parcelObtain.writeParcelable(parcelable, 0);
            parcelObtain.setDataPosition(0);
            return (T) parcelObtain.readParcelable(parcelable.getClass().getClassLoader());
        } finally {
            parcelObtain.recycle();
        }
    }
}
