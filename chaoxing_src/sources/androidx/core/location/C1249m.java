package androidx.core.location;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.core.location.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C1249m {
    /* renamed from: b */
    public static void m1739b(LocationListenerCompat locationListenerCompat, @NonNull List list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            locationListenerCompat.onLocationChanged((Location) list.get(i11));
        }
    }

    /* renamed from: a */
    public static void m1738a(LocationListenerCompat locationListenerCompat, int i11) {
    }

    /* renamed from: c */
    public static void m1740c(LocationListenerCompat locationListenerCompat, @NonNull String str) {
    }

    /* renamed from: d */
    public static void m1741d(LocationListenerCompat locationListenerCompat, @NonNull String str) {
    }

    /* renamed from: e */
    public static void m1742e(LocationListenerCompat locationListenerCompat, @NonNull String str, int i11, @Nullable Bundle bundle) {
    }
}
