package com.chaoxing.mobile.group.topic;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.util.AttributeSet;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.widget.AtToInBlueEditText;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyEditorEditText extends AtToInBlueEditText {

    /* renamed from: D */
    public static final int f49457D = 16908333;

    /* renamed from: E */
    public static final int f49458E = 16908319;

    /* renamed from: F */
    public static final int f49459F = 16908320;

    /* renamed from: G */
    public static final int f49460G = 16908321;

    /* renamed from: H */
    public static final int f49461H = 16908322;

    public ReplyEditorEditText(Context context) {
        super(context);
    }

    public ReplyEditorEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ReplyEditorEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        int iMax;
        CharSequence charSequenceCoerceToText;
        if (id2 == 16908322) {
            int length = getText().length();
            if (isFocused()) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                length = Math.max(0, Math.max(selectionStart, selectionEnd));
            } else {
                iMax = 0;
            }
            ClipData clipDataM133246d = C32778a.m133243c(getContext()).m133246d();
            if (clipDataM133246d != null && clipDataM133246d.getItemCount() > 0) {
                charSequenceCoerceToText = clipDataM133246d.getItemAt(0).coerceToText(getContext());
            } else {
                charSequenceCoerceToText = null;
            }
            if (charSequenceCoerceToText != null) {
                Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(getContext(), charSequenceCoerceToText, 20);
                Editable text = getText();
                Selection.setSelection(getText(), length);
                text.replace(iMax, length, smiledTextByIconSize);
            }
            return true;
        }
        super.onTextContextMenuItem(id2);
        return true;
    }
}
