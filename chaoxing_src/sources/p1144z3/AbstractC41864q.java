package p1144z3;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41864q<T> extends AbstractC41857j<T> {
    public AbstractC41864q(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: w */
    public abstract Drawable mo169242w(T t11);

    @Deprecated
    public AbstractC41864q(ImageView imageView, boolean z11) {
        super(imageView, z11);
    }

    @Override // p1144z3.AbstractC41857j
    /* renamed from: u */
    public void mo53587u(@Nullable T t11) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f151944b).getLayoutParams();
        Drawable drawableMo169242w = mo169242w(t11);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableMo169242w = new C41856i(drawableMo169242w, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.f151944b).setImageDrawable(drawableMo169242w);
    }
}
