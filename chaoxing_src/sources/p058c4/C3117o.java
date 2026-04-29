package p058c4;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.C5411g;
import java.util.Arrays;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41853f;
import p1144z3.InterfaceC41862o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3117o<T> implements C5411g.b<T>, InterfaceC41862o {

    /* renamed from: a */
    public int[] f3701a;

    /* renamed from: b */
    public a f3702b;

    public C3117o() {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.o$a */
    public static final class a extends AbstractC41853f<View, Object> {
        public a(@NonNull View view) {
            super(view);
        }

        @Override // p1144z3.AbstractC41853f
        /* renamed from: l */
        public void mo5113l(@Nullable Drawable drawable) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable drawable) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: b */
        public void mo5112b(@NonNull Object obj, @Nullable InterfaceC0070f<? super Object> interfaceC0070f) {
        }
    }

    public C3117o(@NonNull View view) {
        a aVar = new a(view);
        this.f3702b = aVar;
        aVar.mo17500g(this);
    }

    @Override // com.bumptech.glide.C5411g.b
    @Nullable
    /* renamed from: a */
    public int[] mo5059a(@NonNull T t11, int i11, int i12) {
        int[] iArr = this.f3701a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    /* renamed from: b */
    public void m5110b(@NonNull View view) {
        if (this.f3701a == null && this.f3702b == null) {
            a aVar = new a(view);
            this.f3702b = aVar;
            aVar.mo17500g(this);
        }
    }

    @Override // p1144z3.InterfaceC41862o
    /* renamed from: d */
    public void mo5111d(int i11, int i12) {
        this.f3701a = new int[]{i11, i12};
        this.f3702b = null;
    }
}
