package p324q7;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q7.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6700e {

    /* renamed from: a */
    public final View f20240a;

    /* renamed from: b */
    public InterfaceC6702g f20241b;

    /* renamed from: c */
    public final a f20242c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.e$a */
    public class a extends WindowInsetsAnimationCompat.Callback implements OnApplyWindowInsetsListener {
        public a() {
            super(0);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public void onEnd(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            if (C6700e.this.f20241b != null) {
                C6700e.this.f20241b.mo22085a();
            }
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        @NonNull
        public WindowInsetsAnimationCompat.BoundsCompat onStart(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat, @NonNull WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
            if (C6700e.this.f20241b != null) {
                C6700e.this.f20241b.mo22086b();
            }
            return super.onStart(windowInsetsAnimationCompat, boundsCompat);
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            int i9;
            boolean zIsVisible = windowInsetsCompat.isVisible(WindowInsetsCompat.Type.ime());
            Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime());
            boolean zIsVisible2 = windowInsetsCompat.isVisible(WindowInsetsCompat.Type.navigationBars());
            Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
            int i10 = insets.bottom - insets.f24885top;
            if (zIsVisible2) {
                i9 = insets2.bottom - insets2.f24885top;
            } else {
                i9 = 0;
            }
            int i11 = i10 - i9;
            if (C6700e.this.f20241b != null) {
                if (zIsVisible) {
                    C6700e.this.f20241b.mo18496e(i11, true);
                    return windowInsetsCompat;
                }
                C6700e.this.f20241b.mo18495d(true);
            }
            return windowInsetsCompat;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        @NonNull
        public WindowInsetsCompat onProgress(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list) {
            Insets insetsMax = Insets.max(Insets.subtract(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()), windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars())), Insets.NONE);
            if (C6700e.this.f20241b != null) {
                C6700e.this.f20241b.mo22087c(insetsMax.f24885top - insetsMax.bottom);
            }
            return windowInsetsCompat;
        }
    }

    /* renamed from: c */
    public void m22108c(boolean z9) {
        if (z9) {
            ViewCompat.setOnApplyWindowInsetsListener(this.f20240a, this.f20242c);
            ViewCompat.setWindowInsetsAnimationCallback(this.f20240a, this.f20242c);
        } else {
            ViewCompat.setOnApplyWindowInsetsListener(this.f20240a, null);
            ViewCompat.setWindowInsetsAnimationCallback(this.f20240a, null);
        }
    }

    /* renamed from: d */
    public void m22109d(InterfaceC6702g interfaceC6702g) {
        this.f20241b = interfaceC6702g;
    }

    public C6700e(View view) {
        this.f20240a = view;
    }

    /* renamed from: b */
    public void m22107b() {
    }
}
