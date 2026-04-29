package me.kareluo.p767ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import me.kareluo.p767ui.PopLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PopHorizontalScrollView extends HorizontalScrollView implements PopLayout.InterfaceC37739a {
    public PopHorizontalScrollView(Context context) {
        super(context);
    }

    public PopHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PopHorizontalScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // me.kareluo.p767ui.PopLayout.InterfaceC37739a
    /* renamed from: a */
    public void mo155230a(int i11, int i12) {
        if (getChildCount() > 0) {
            KeyEvent.Callback childAt = getChildAt(0);
            if (childAt instanceof PopLayout.InterfaceC37739a) {
                ((PopLayout.InterfaceC37739a) childAt).mo155230a(i11, i12);
            }
        }
    }
}
