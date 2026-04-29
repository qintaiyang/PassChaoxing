package com.chaoxing.mobile.note.widget;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.widget.EditText;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class Listen2PasteEditText extends EditText {

    /* renamed from: c */
    public static final String f68419c = "Listen2PasteEditText";

    /* renamed from: a */
    public Context f68420a;

    /* renamed from: b */
    public InterfaceC18784a f68421b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.Listen2PasteEditText$a */
    public interface InterfaceC18784a {
        /* renamed from: a */
        void mo72990a(String o11);
    }

    public Listen2PasteEditText(Context context) {
        super(context);
        this.f68420a = context;
    }

    public void setIClipCallback(InterfaceC18784a pIClipCallback) {
        this.f68421b = pIClipCallback;
    }

    public Listen2PasteEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68420a = context;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        CharSequence charSequenceCoerceToText;
        if (id2 == 16908322) {
            getSelectionStart();
            C32778a c32778aM133243c = C32778a.m133243c(this.f68420a);
            if (c32778aM133243c.m133246d() != null && c32778aM133243c.m133246d().getItemCount() > 0) {
                charSequenceCoerceToText = c32778aM133243c.m133246d().getItemAt(0).coerceToText(this.f68420a);
            } else {
                charSequenceCoerceToText = null;
            }
            c32778aM133243c.m133251i(ClipData.newPlainText(null, charSequenceCoerceToText));
            super.onTextContextMenuItem(16908322);
            SpannableString spannableString = new SpannableString(getText());
            InterfaceC18784a interfaceC18784a = this.f68421b;
            if (interfaceC18784a != null) {
                interfaceC18784a.mo72990a(spannableString.toString());
                return true;
            }
            return true;
        }
        return super.onTextContextMenuItem(id2);
    }
}
