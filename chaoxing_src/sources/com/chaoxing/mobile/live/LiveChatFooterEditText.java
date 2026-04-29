package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.mobile.chat.util.SmileUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveChatFooterEditText extends AppCompatEditText {

    /* renamed from: b */
    public static final int f58684b = 16908322;

    /* renamed from: a */
    public InterfaceC16447a f58685a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatFooterEditText$a */
    public interface InterfaceC16447a {
        /* renamed from: a */
        void mo63578a();
    }

    public LiveChatFooterEditText(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int keyCode, KeyEvent event) {
        InterfaceC16447a interfaceC16447a;
        if (keyCode != 4 || event.getAction() != 1 || (interfaceC16447a = this.f58685a) == null) {
            return false;
        }
        interfaceC16447a.mo63578a();
        return false;
    }

    public LiveChatFooterEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setOnKeyboardListener(InterfaceC16447a onKeyboardListener) {
        this.f58685a = onKeyboardListener;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        super.onTextContextMenuItem(id2);
        if (id2 == 16908322) {
            setText(SmileUtils.getSmiledText(getContext(), getText()));
            return true;
        }
        return true;
    }
}
