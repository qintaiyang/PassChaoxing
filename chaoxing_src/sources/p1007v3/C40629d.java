package p1007v3;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5474o;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p955t3.AbstractC40151i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40629d extends AbstractC40151i<GifDrawable> implements InterfaceC5474o {
    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<GifDrawable> mo17880a() {
        return GifDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return ((GifDrawable) this.f146355a).m18099j();
    }

    @Override // p955t3.AbstractC40151i, com.bumptech.glide.load.engine.InterfaceC5474o
    public void initialize() {
        ((GifDrawable) this.f146355a).m18094e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public void recycle() {
        ((GifDrawable) this.f146355a).stop();
        ((GifDrawable) this.f146355a).m18102m();
    }

    public C40629d(GifDrawable gifDrawable) {
        super(gifDrawable);
    }
}
