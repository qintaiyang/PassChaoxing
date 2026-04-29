package p876q7;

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
public class C39231e {

    /* renamed from: a */
    public final View f142564a;

    /* renamed from: b */
    public InterfaceC39233g f142565b;

    /* renamed from: c */
    public final a f142566c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.e$a */
    public class a extends WindowInsetsAnimationCompat.Callback implements OnApplyWindowInsetsListener {
        public a() {
            super(0);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        public void onEnd(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            if (C39231e.this.f142565b != null) {
                C39231e.this.f142565b.mo159635a();
            }
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        @NonNull
        public WindowInsetsAnimationCompat.BoundsCompat onStart(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat, @NonNull WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
            if (C39231e.this.f142565b != null) {
                C39231e.this.f142565b.mo159636b();
            }
            return super.onStart(windowInsetsAnimationCompat, boundsCompat);
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
            int i11;
            boolean zIsVisible = windowInsetsCompat.isVisible(WindowInsetsCompat.Type.ime());
            Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime());
            boolean zIsVisible2 = windowInsetsCompat.isVisible(WindowInsetsCompat.Type.navigationBars());
            Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
            int i12 = insets.bottom - insets.f152649top;
            if (zIsVisible2) {
                i11 = insets2.bottom - insets2.f152649top;
            } else {
                i11 = 0;
            }
            int i13 = i12 - i11;
            if (C39231e.this.f142565b != null) {
                if (zIsVisible) {
                    C39231e.this.f142565b.mo21744e(i13, true);
                    return windowInsetsCompat;
                }
                C39231e.this.f142565b.mo21743d(true);
            }
            return windowInsetsCompat;
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
        @NonNull
        public WindowInsetsCompat onProgress(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list) {
            Insets insetsMax = Insets.max(Insets.subtract(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()), windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars())), Insets.NONE);
            if (C39231e.this.f142565b != null) {
                C39231e.this.f142565b.mo159637c(insetsMax.f152649top - insetsMax.bottom);
            }
            return windowInsetsCompat;
        }
    }

    /* renamed from: c */
    public void m159658c(boolean z11) {
        if (z11) {
            ViewCompat.setOnApplyWindowInsetsListener(this.f142564a, this.f142566c);
            ViewCompat.setWindowInsetsAnimationCallback(this.f142564a, this.f142566c);
        } else {
            ViewCompat.setOnApplyWindowInsetsListener(this.f142564a, null);
            ViewCompat.setWindowInsetsAnimationCallback(this.f142564a, null);
        }
    }

    /* renamed from: d */
    public void m159659d(InterfaceC39233g interfaceC39233g) {
        this.f142565b = interfaceC39233g;
    }

    public C39231e(View view) {
        this.f142564a = view;
    }

    /* renamed from: b */
    public void m159657b() {
    }
}
