package com.chaoxing.mobile.player.danmu.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.chaoxing.mobile.chat.util.SmileUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class VideoDanmuEditText extends AppCompatEditText {

    /* renamed from: b */
    public static final int f75869b = 16908322;

    /* renamed from: a */
    public InterfaceC20641a f75870a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoDanmuEditText$a */
    public interface InterfaceC20641a {
        /* renamed from: a */
        void mo81665a();
    }

    public VideoDanmuEditText(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int keyCode, KeyEvent event) {
        InterfaceC20641a interfaceC20641a;
        if (keyCode != 4 || event.getAction() != 1 || (interfaceC20641a = this.f75870a) == null) {
            return false;
        }
        interfaceC20641a.mo81665a();
        return false;
    }

    public VideoDanmuEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: b */
    public void m81666b(InterfaceC20641a onKeyboardListener) {
        this.f75870a = onKeyboardListener;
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
