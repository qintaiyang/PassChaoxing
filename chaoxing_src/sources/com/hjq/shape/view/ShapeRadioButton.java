package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.hjq.shape.C27200R;
import p034ay.InterfaceC2818b;
import p034ay.InterfaceC2819c;
import p034ay.InterfaceC2820d;
import p1171zx.C41995a;
import p1171zx.C41996b;
import p1171zx.C41997c;
import p589fy.C33185h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ShapeRadioButton extends AppCompatRadioButton implements InterfaceC2819c, InterfaceC2820d, InterfaceC2818b {

    /* renamed from: d */
    public static final C33185h f102379d = new C33185h();

    /* renamed from: a */
    public final C41996b f102380a;

    /* renamed from: b */
    public final C41997c f102381b;

    /* renamed from: c */
    public final C41995a f102382c;

    public ShapeRadioButton(Context context) {
        this(context, null);
    }

    public ShapeRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C27200R.attr.radioButtonStyle);
    }

    @Override // p034ay.InterfaceC2818b
    public C41995a getButtonDrawableBuilder() {
        return this.f102382c;
    }

    @Override // p034ay.InterfaceC2819c
    public C41996b getShapeDrawableBuilder() {
        return this.f102380a;
    }

    @Override // p034ay.InterfaceC2820d
    public C41997c getTextColorBuilder() {
        return this.f102381b;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C41997c c41997c = this.f102381b;
        if (c41997c == null || !(c41997c.m170185o() || this.f102381b.m170186p())) {
            super.setText(charSequence, bufferType);
        } else {
            super.setText(this.f102381b.m170172b(charSequence), bufferType);
        }
    }

    public ShapeRadioButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C27200R.styleable.ShapeRadioButton, 0, C27200R.style.ShapeRadioButtonStyle);
        C33185h c33185h = f102379d;
        C41996b c41996b = new C41996b(this, typedArrayObtainStyledAttributes, c33185h);
        this.f102380a = c41996b;
        C41997c c41997c = new C41997c(this, typedArrayObtainStyledAttributes, c33185h);
        this.f102381b = c41997c;
        C41995a c41995a = new C41995a(this, typedArrayObtainStyledAttributes, c33185h);
        this.f102382c = c41995a;
        typedArrayObtainStyledAttributes.recycle();
        c41996b.m170108R();
        if (!c41997c.m170185o() && !c41997c.m170186p()) {
            c41997c.m170184n();
        } else {
            setText(getText());
        }
        c41995a.m170068g();
    }

    @Override // androidx.appcompat.widget.AppCompatRadioButton, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C41995a c41995a = this.f102382c;
        if (c41995a == null) {
            return;
        }
        c41995a.m170071j(drawable);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i11) {
        super.setTextColor(i11);
        C41997c c41997c = this.f102381b;
        if (c41997c == null) {
            return;
        }
        c41997c.m170188r(i11);
    }
}
