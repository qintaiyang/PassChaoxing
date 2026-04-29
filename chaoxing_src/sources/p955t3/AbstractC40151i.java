package p955t3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5474o;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t3.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40151i<T extends Drawable> implements InterfaceC5482s<T>, InterfaceC5474o {

    /* renamed from: a */
    public final T f146355a;

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f146355a.getConstantState();
        return constantState == null ? this.f146355a : (T) constantState.newDrawable();
    }

    public void initialize() {
        T t11 = this.f146355a;
        if (t11 instanceof BitmapDrawable) {
            ((BitmapDrawable) t11).getBitmap().prepareToDraw();
        } else if (t11 instanceof GifDrawable) {
            ((GifDrawable) t11).m18094e().prepareToDraw();
        }
    }

    public AbstractC40151i(T t11) {
        this.f146355a = (T) C3114l.m5082d(t11);
    }
}
