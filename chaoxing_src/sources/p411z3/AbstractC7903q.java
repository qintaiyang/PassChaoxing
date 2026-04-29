package p411z3;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7903q<T> extends AbstractC7896j<T> {
    public AbstractC7903q(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: w */
    public abstract Drawable mo26056w(T t9);

    @Deprecated
    public AbstractC7903q(ImageView imageView, boolean z9) {
        super(imageView, z9);
    }

    @Override // p411z3.AbstractC7896j
    /* renamed from: u */
    public void mo26054u(@Nullable T t9) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f24670b).getLayoutParams();
        Drawable drawableMo26056w = mo26056w(t9);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableMo26056w = new C7895i(drawableMo26056w, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.f24670b).setImageDrawable(drawableMo26056w);
    }
}
