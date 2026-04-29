package p1144z3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41851d extends AbstractC41864q<Bitmap> {
    public C41851d(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public C41851d(ImageView imageView, boolean z11) {
        super(imageView, z11);
    }

    @Override // p1144z3.AbstractC41864q
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public Drawable mo169242w(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.f151944b).getResources(), bitmap);
    }
}
