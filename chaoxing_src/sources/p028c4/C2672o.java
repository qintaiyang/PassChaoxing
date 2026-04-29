package p028c4;

import a4.f;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.C4885g;
import java.util.Arrays;
import p411z3.AbstractC7892f;
import p411z3.InterfaceC7901o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2672o<T> implements C4885g.b<T>, InterfaceC7901o {

    /* renamed from: a */
    public int[] f2210a;

    /* renamed from: b */
    public a f2211b;

    public C2672o() {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.o$a */
    public static final class a extends AbstractC7892f<View, Object> {
        public a(@NonNull View view) {
            super(view);
        }

        @Override // p411z3.AbstractC7892f
        /* renamed from: l */
        public void mo2182l(@Nullable Drawable drawable) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: o */
        public void mo2183o(@Nullable Drawable drawable) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: b */
        public void mo2181b(@NonNull Object obj, @Nullable f<? super Object> fVar) {
        }
    }

    public C2672o(@NonNull View view) {
        a aVar = new a(view);
        this.f2211b = aVar;
        aVar.mo14230g(this);
    }

    @Override // com.bumptech.glide.C4885g.b
    @Nullable
    /* renamed from: a */
    public int[] mo2128a(@NonNull T t9, int i9, int i10) {
        int[] iArr = this.f2210a;
        if (iArr == null) {
            return null;
        }
        return Arrays.copyOf(iArr, iArr.length);
    }

    /* renamed from: b */
    public void m2179b(@NonNull View view) {
        if (this.f2210a == null && this.f2211b == null) {
            a aVar = new a(view);
            this.f2211b = aVar;
            aVar.mo14230g(this);
        }
    }

    @Override // p411z3.InterfaceC7901o
    /* renamed from: d */
    public void mo2180d(int i9, int i10) {
        this.f2210a = new int[]{i9, i10};
        this.f2211b = null;
    }
}
