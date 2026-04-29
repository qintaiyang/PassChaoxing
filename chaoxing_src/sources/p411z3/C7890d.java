package p411z3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7890d extends AbstractC7903q<Bitmap> {
    public C7890d(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public C7890d(ImageView imageView, boolean z9) {
        super(imageView, z9);
    }

    @Override // p411z3.AbstractC7903q
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public Drawable mo26056w(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.f24670b).getResources(), bitmap);
    }
}
