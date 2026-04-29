package com.hjq.shape.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.hjq.shape.C27200R;
import p034ay.InterfaceC2819c;
import p034ay.InterfaceC2820d;
import p1171zx.C41996b;
import p1171zx.C41997c;
import p589fy.C33189l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ShapeTextView extends AppCompatTextView implements InterfaceC2819c, InterfaceC2820d {

    /* renamed from: c */
    public static final C33189l f102383c = new C33189l();

    /* renamed from: a */
    public final C41996b f102384a;

    /* renamed from: b */
    public final C41997c f102385b;

    public ShapeTextView(Context context) {
        this(context, null);
    }

    public ShapeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // p034ay.InterfaceC2819c
    public C41996b getShapeDrawableBuilder() {
        return this.f102384a;
    }

    @Override // p034ay.InterfaceC2820d
    public C41997c getTextColorBuilder() {
        return this.f102385b;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C41997c c41997c = this.f102385b;
        if (c41997c == null || !(c41997c.m170185o() || this.f102385b.m170186p())) {
            super.setText(charSequence, bufferType);
        } else {
            super.setText(this.f102385b.m170172b(charSequence), bufferType);
        }
    }

    public ShapeTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C27200R.styleable.ShapeTextView);
        C33189l c33189l = f102383c;
        C41996b c41996b = new C41996b(this, typedArrayObtainStyledAttributes, c33189l);
        this.f102384a = c41996b;
        C41997c c41997c = new C41997c(this, typedArrayObtainStyledAttributes, c33189l);
        this.f102385b = c41997c;
        typedArrayObtainStyledAttributes.recycle();
        c41996b.m170108R();
        if (!c41997c.m170185o() && !c41997c.m170186p()) {
            c41997c.m170184n();
        } else {
            setText(getText());
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i11) {
        super.setTextColor(i11);
        C41997c c41997c = this.f102385b;
        if (c41997c == null) {
            return;
        }
        c41997c.m170188r(i11);
    }
}
