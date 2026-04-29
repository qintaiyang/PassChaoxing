package androidx.core.location;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.core.location.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C1053m {
    /* renamed from: b */
    public static void m803b(LocationListenerCompat locationListenerCompat, @NonNull List list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            locationListenerCompat.onLocationChanged((Location) list.get(i2));
        }
    }

    /* renamed from: a */
    public static void m802a(LocationListenerCompat locationListenerCompat, int i2) {
    }

    /* renamed from: c */
    public static void m804c(LocationListenerCompat locationListenerCompat, @NonNull String str) {
    }

    /* renamed from: d */
    public static void m805d(LocationListenerCompat locationListenerCompat, @NonNull String str) {
    }

    /* renamed from: e */
    public static void m806e(LocationListenerCompat locationListenerCompat, @NonNull String str, int i2, @Nullable Bundle bundle) {
    }
}
