package p005a4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import p005a4.InterfaceC0070f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a4.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0065a<R> implements InterfaceC0071g<R> {

    /* renamed from: a */
    public final InterfaceC0071g<Drawable> f220a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a4.a$a */
    public final class a implements InterfaceC0070f<R> {

        /* renamed from: a */
        public final InterfaceC0070f<Drawable> f221a;

        public a(InterfaceC0070f<Drawable> interfaceC0070f) {
            this.f221a = interfaceC0070f;
        }

        @Override // p005a4.InterfaceC0070f
        /* renamed from: a */
        public boolean mo257a(R r11, InterfaceC0070f.a aVar) {
            return this.f221a.mo257a(new BitmapDrawable(aVar.getView().getResources(), AbstractC0065a.this.mo256b(r11)), aVar);
        }
    }

    /* renamed from: b */
    public abstract Bitmap mo256b(R r11);

    @Override // p005a4.InterfaceC0071g
    /* renamed from: a */
    public InterfaceC0070f<R> mo255a(DataSource dataSource, boolean z11) {
        return new a(this.f220a.mo255a(dataSource, z11));
    }

    public AbstractC0065a(InterfaceC0071g<Drawable> interfaceC0071g) {
        this.f220a = interfaceC0071g;
    }
}
