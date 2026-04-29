package com.chaoxing.bookshelf.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TextButton extends TextView {

    /* renamed from: a */
    public int f20753a;

    /* renamed from: b */
    public int f20754b;

    public TextButton(Context context) {
        this(context, null);
    }

    public TextButton(final Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f20753a = -1;
        this.f20754b = -1;
    }

    /* renamed from: a */
    public final void m24343a() {
        setTextColor(this.f20754b);
    }

    /* renamed from: b */
    public final void m24344b() {
        setTextColor(this.f20753a);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (enabled) {
            m24343a();
        } else {
            m24344b();
        }
    }

    public TextButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }
}
