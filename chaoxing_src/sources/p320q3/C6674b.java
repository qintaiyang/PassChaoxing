package p320q3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.volley.DefaultRetryPolicy;
import com.bumptech.glide.load.data.C4903j;
import java.io.InputStream;
import p275m3.C6225d;
import p275m3.C6226e;
import p310p3.C6592g;
import p310p3.C6598m;
import p310p3.C6603r;
import p310p3.InterfaceC6599n;
import p310p3.InterfaceC6600o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6674b implements InterfaceC6599n<C6592g, InputStream> {

    /* renamed from: b */
    public static final C6225d<Integer> f20136b = C6225d.m20703g("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf(DefaultRetryPolicy.DEFAULT_TIMEOUT_MS));

    /* renamed from: a */
    @Nullable
    public final C6598m<C6592g, C6592g> f20137a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.b$a */
    public static class a implements InterfaceC6600o<C6592g, InputStream> {

        /* renamed from: a */
        public final C6598m<C6592g, C6592g> f20138a = new C6598m<>(500);

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<C6592g, InputStream> mo21650b(C6603r c6603r) {
            return new C6674b(this.f20138a);
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    public C6674b() {
        this(null);
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull C6592g c6592g) {
        return true;
    }

    public C6674b(@Nullable C6598m<C6592g, C6592g> c6598m) {
        this.f20137a = c6598m;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<InputStream> mo21645a(@NonNull C6592g c6592g, int i9, int i10, @NonNull C6226e c6226e) {
        C6598m<C6592g, C6592g> c6598m = this.f20137a;
        if (c6598m != null) {
            C6592g c6592gM21696b = c6598m.m21696b(c6592g, 0, 0);
            if (c6592gM21696b == null) {
                this.f20137a.m21697c(c6592g, 0, 0, c6592g);
            } else {
                c6592g = c6592gM21696b;
            }
        }
        return new InterfaceC6599n.a<>(c6592g, new C4903j(c6592g, ((Integer) c6226e.m20708c(f20136b)).intValue()));
    }
}
