package j40;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C35041b {

    /* renamed from: a */
    public final float f132529a;

    /* renamed from: c */
    public int m139074c(int i11) {
        return (int) ((i11 * this.f132529a) + 0.5f);
    }

    @NonNull
    /* renamed from: a */
    public static C35041b m139072a(float f11) {
        return new C35041b(f11);
    }

    @NonNull
    /* renamed from: b */
    public static C35041b m139073b(@NonNull Context context) {
        return new C35041b(context.getResources().getDisplayMetrics().density);
    }

    public C35041b(float f11) {
        this.f132529a = f11;
    }
}
