package com.chaoxing.mobile.widget;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.widget.EditText;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class Listen2PasteEditText extends EditText {

    /* renamed from: c */
    public static final String f86348c = "Listen2PasteEditText";

    /* renamed from: a */
    public Context f86349a;

    /* renamed from: b */
    public InterfaceC23387a f86350b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.Listen2PasteEditText$a */
    public interface InterfaceC23387a {
        /* renamed from: a */
        void m93773a(String o11);
    }

    public Listen2PasteEditText(Context context) {
        super(context);
        this.f86349a = context;
    }

    public void setIClipCallback(InterfaceC23387a pIClipCallback) {
        this.f86350b = pIClipCallback;
    }

    public Listen2PasteEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86349a = context;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        if (id2 == 16908322) {
            getSelectionStart();
            ClipData clipDataM133246d = C32778a.m133243c(this.f86349a).m133246d();
            if (clipDataM133246d != null && clipDataM133246d.getItemCount() > 0) {
                clipDataM133246d.getItemAt(0).coerceToText(getContext());
            }
            super.onTextContextMenuItem(16908322);
            SpannableString spannableString = new SpannableString(getText());
            InterfaceC23387a interfaceC23387a = this.f86350b;
            if (interfaceC23387a != null) {
                interfaceC23387a.m93773a(spannableString.toString());
                return true;
            }
            return true;
        }
        return super.onTextContextMenuItem(id2);
    }
}
