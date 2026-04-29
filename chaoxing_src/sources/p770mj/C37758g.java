package p770mj;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mj.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37758g implements TextWatcher {

    /* renamed from: a */
    public int f139322a;

    /* renamed from: b */
    public EditText f139323b;

    /* renamed from: a */
    public final long m155290a(CharSequence c11) {
        double d11 = 0.0d;
        for (int i11 = 0; i11 < c11.length(); i11++) {
            char cCharAt = c11.charAt(i11);
            d11 += (cCharAt <= 0 || cCharAt >= 127) ? 1.0d : 0.5d;
        }
        return Math.round(d11);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        int selectionStart = this.f139323b.getSelectionStart();
        int selectionEnd = this.f139323b.getSelectionEnd();
        this.f139323b.removeTextChangedListener(this);
        while (m155290a(s11.toString()) > this.f139322a) {
            s11.delete(selectionStart - 1, selectionEnd);
            selectionStart--;
            selectionEnd--;
        }
        this.f139323b.setSelection(selectionStart);
        this.f139323b.removeTextChangedListener(this);
    }

    public C37758g(int maxLenght, EditText editText) {
        this.f139322a = maxLenght;
        this.f139323b = editText;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
