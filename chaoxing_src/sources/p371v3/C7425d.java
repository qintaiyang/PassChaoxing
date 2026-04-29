package p371v3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4948o;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p351t3.AbstractC7249i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7425d extends AbstractC7249i<GifDrawable> implements InterfaceC4948o {
    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<GifDrawable> mo14610a() {
        return GifDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return ((GifDrawable) this.f22702a).m14829j();
    }

    @Override // p351t3.AbstractC7249i, com.bumptech.glide.load.engine.InterfaceC4948o
    public void initialize() {
        ((GifDrawable) this.f22702a).m14824e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public void recycle() {
        ((GifDrawable) this.f22702a).stop();
        ((GifDrawable) this.f22702a).m14832m();
    }

    public C7425d(GifDrawable gifDrawable) {
        super(gifDrawable);
    }
}
