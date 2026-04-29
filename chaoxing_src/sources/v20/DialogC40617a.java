package v20;

import android.app.Dialog;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC40617a extends Dialog {

    /* renamed from: a */
    public int f148134a;

    /* renamed from: b */
    public boolean f148135b;

    /* renamed from: a */
    public int m165258a() {
        return this.f148134a;
    }

    /* renamed from: b */
    public void m165259b(int i11) {
        Log.e("BaseDialog", "create dialog index=" + i11);
        this.f148134a = i11;
    }

    /* renamed from: c */
    public boolean m165260c() {
        return this.f148135b;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z11) {
        Log.e("BaseDialog", "onWindowFocusChanged() hasFocus=" + z11);
        this.f148135b = z11;
    }

    public DialogC40617a(@NonNull Context context, @StyleRes int i11) {
        super(context, i11);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof TextView) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void hide() {
        dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Log.e("BaseDialog", "show dialog index=" + this.f148134a);
    }
}
