package com.chaoxing.mobile.note.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextMenu;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentItemTextView extends TextView {

    /* renamed from: a */
    public boolean f68296a;

    public ContentItemTextView(Context context) {
        this(context, null);
    }

    public ContentItemTextView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean enabled) {
        this.f68296a = enabled;
        super.setEnabled(enabled);
    }

    public ContentItemTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (!this.f68296a) {
                return;
            }
            super.setEnabled(false);
            super.setEnabled(this.f68296a);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onCreateContextMenu(ContextMenu menu) {
        super.onCreateContextMenu(menu);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        return super.performLongClick();
    }
}
