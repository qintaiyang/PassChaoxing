package p324q7;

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
public class DialogC6699d extends Dialog {

    /* renamed from: a */
    public InterfaceC6702g f20235a;

    /* renamed from: b */
    public final View.OnLayoutChangeListener f20236b;

    /* renamed from: c */
    public final OnApplyWindowInsetsListener f20237c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.d$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            if (DialogC6699d.this.getWindow() != null) {
                DialogC6699d.this.getWindow().getDecorView().requestApplyInsets();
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
            if (DialogC6699d.this.f20235a != null) {
                if (zIsVisible) {
                    DialogC6699d.this.f20235a.mo18496e(i11, false);
                    return windowInsetsCompat;
                }
                DialogC6699d.this.f20235a.mo18495d(false);
            }
            return windowInsetsCompat;
        }
    }

    /* renamed from: d */
    public void m22104d(InterfaceC6702g interfaceC6702g) {
        this.f20235a = interfaceC6702g;
    }

    public DialogC6699d(@NonNull Context context) {
        super(context);
        this.f20236b = new a();
        this.f20237c = new b();
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(new FrameLayout(context));
        m22102b();
    }

    /* renamed from: b */
    public final void m22102b() {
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
        ViewCompat.setOnApplyWindowInsetsListener(decorView, this.f20237c);
        decorView.addOnLayoutChangeListener(this.f20236b);
    }

    /* renamed from: c */
    public void m22103c() {
        if (getWindow() != null) {
            View decorView = getWindow().getDecorView();
            ViewCompat.setOnApplyWindowInsetsListener(decorView, null);
            decorView.removeOnLayoutChangeListener(this.f20236b);
        }
        dismiss();
    }

    /* renamed from: e */
    public void m22105e() {
        show();
    }
}
