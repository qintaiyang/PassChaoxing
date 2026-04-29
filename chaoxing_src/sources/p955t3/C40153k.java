package p955t3;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t3.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40153k extends AbstractC40151i<Drawable> {
    @Nullable
    /* renamed from: c */
    public static InterfaceC5482s<Drawable> m163158c(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new C40153k(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<Drawable> mo17880a() {
        return this.f146355a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return Math.max(1, this.f146355a.getIntrinsicWidth() * this.f146355a.getIntrinsicHeight() * 4);
    }

    public C40153k(Drawable drawable) {
        super(drawable);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public void recycle() {
    }
}
