package p351t3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4948o;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t3.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7249i<T extends Drawable> implements InterfaceC4956s<T>, InterfaceC4948o {

    /* renamed from: a */
    public final T f22702a;

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f22702a.getConstantState();
        return constantState == null ? this.f22702a : (T) constantState.newDrawable();
    }

    public void initialize() {
        T t9 = this.f22702a;
        if (t9 instanceof BitmapDrawable) {
            ((BitmapDrawable) t9).getBitmap().prepareToDraw();
        } else if (t9 instanceof GifDrawable) {
            ((GifDrawable) t9).m14824e().prepareToDraw();
        }
    }

    public AbstractC7249i(T t9) {
        this.f22702a = (T) C2669l.m2151d(t9);
    }
}
