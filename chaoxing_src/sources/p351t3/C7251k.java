package p351t3;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t3.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7251k extends AbstractC7249i<Drawable> {
    @Nullable
    /* renamed from: c */
    public static InterfaceC4956s<Drawable> m24258c(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new C7251k(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<Drawable> mo14610a() {
        return this.f22702a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return Math.max(1, this.f22702a.getIntrinsicWidth() * this.f22702a.getIntrinsicHeight() * 4);
    }

    public C7251k(Drawable drawable) {
        super(drawable);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public void recycle() {
    }
}
