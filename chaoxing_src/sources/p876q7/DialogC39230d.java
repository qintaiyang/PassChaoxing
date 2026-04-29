package p876q7;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DialogC39230d extends Dialog {

    /* renamed from: a */
    public InterfaceC39233g f142559a;

    /* renamed from: b */
    public final View.OnLayoutChangeListener f142560b;

    /* renamed from: c */
    public final OnApplyWindowInsetsListener f142561c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.d$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            if (DialogC39230d.this.getWindow() != null) {
                DialogC39230d.this.getWindow().getDecorView().requestApplyInsets();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.d$b */
    public class b implements OnApplyWindowInsetsListener {
        public b() {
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
            if (DialogC39230d.this.f142559a != null) {
                if (zIsVisible) {
                    DialogC39230d.this.f142559a.mo21744e(i13, false);
                    return windowInsetsCompat;
                }
                DialogC39230d.this.f142559a.mo21743d(false);
            }
            return windowInsetsCompat;
        }
    }

    /* renamed from: d */
    public void m159654d(InterfaceC39233g interfaceC39233g) {
        this.f142559a = interfaceC39233g;
    }

    public DialogC39230d(@NonNull Context context) {
        super(context);
        this.f142560b = new a();
        this.f142561c = new b();
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(new FrameLayout(context));
        m159652b();
    }

    /* renamed from: b */
    public final void m159652b() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = 0;
        attributes.height = -1;
        attributes.gravity = 8388659;
        attributes.flags = 131368;
        window.setAttributes(attributes);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setDimAmount(0.0f);
        window.setSoftInputMode(18);
        View decorView = window.getDecorView();
        ViewCompat.setOnApplyWindowInsetsListener(decorView, this.f142561c);
        decorView.addOnLayoutChangeListener(this.f142560b);
    }

    /* renamed from: c */
    public void m159653c() {
        if (getWindow() != null) {
            View decorView = getWindow().getDecorView();
            ViewCompat.setOnApplyWindowInsetsListener(decorView, null);
            decorView.removeOnLayoutChangeListener(this.f142560b);
        }
        dismiss();
    }

    /* renamed from: e */
    public void m159655e() {
        show();
    }
}
