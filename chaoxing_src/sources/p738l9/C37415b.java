package p738l9;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37415b {

    /* renamed from: a */
    public final Bitmap f138099a;

    /* renamed from: b */
    @Nullable
    public final Throwable f138100b;

    /* renamed from: a */
    public static C37415b m153722a(@Nullable Throwable th2) {
        return new C37415b(null, th2);
    }

    /* renamed from: c */
    public static C37415b m153723c(@NonNull Bitmap bitmap) {
        return new C37415b(bitmap, null);
    }

    /* renamed from: b */
    public boolean m153724b() {
        return this.f138099a != null;
    }

    public C37415b(Bitmap bitmap, @Nullable Throwable th2) {
        this.f138099a = bitmap;
        this.f138100b = th2;
    }
}
