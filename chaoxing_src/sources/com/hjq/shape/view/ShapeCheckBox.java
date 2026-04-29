package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.hjq.shape.C27200R;
import p034ay.InterfaceC2818b;
import p034ay.InterfaceC2819c;
import p034ay.InterfaceC2820d;
import p1171zx.C41995a;
import p1171zx.C41996b;
import p1171zx.C41997c;
import p589fy.C33179b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ShapeCheckBox extends AppCompatCheckBox implements InterfaceC2819c, InterfaceC2820d, InterfaceC2818b {

    /* renamed from: d */
    public static final C33179b f102370d = new C33179b();

    /* renamed from: a */
    public final C41996b f102371a;

    /* renamed from: b */
    public final C41997c f102372b;

    /* renamed from: c */
    public final C41995a f102373c;

    public ShapeCheckBox(Context context) {
        this(context, null);
    }

    public ShapeCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C27200R.attr.checkboxStyle);
    }

    @Override // p034ay.InterfaceC2818b
    public C41995a getButtonDrawableBuilder() {
        return this.f102373c;
    }

    @Override // p034ay.InterfaceC2819c
    public C41996b getShapeDrawableBuilder() {
        return this.f102371a;
    }

    @Override // p034ay.InterfaceC2820d
    public C41997c getTextColorBuilder() {
        return this.f102372b;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C41997c c41997c = this.f102372b;
        if (c41997c == null || !(c41997c.m170185o() || this.f102372b.m170186p())) {
            super.setText(charSequence, bufferType);
        } else {
            super.setText(this.f102372b.m170172b(charSequence), bufferType);
        }
    }

    public ShapeCheckBox(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C27200R.styleable.ShapeCheckBox, 0, C27200R.style.ShapeCheckBoxStyle);
        C33179b c33179b = f102370d;
        C41996b c41996b = new C41996b(this, typedArrayObtainStyledAttributes, c33179b);
        this.f102371a = c41996b;
        C41997c c41997c = new C41997c(this, typedArrayObtainStyledAttributes, c33179b);
        this.f102372b = c41997c;
        C41995a c41995a = new C41995a(this, typedArrayObtainStyledAttributes, c33179b);
        this.f102373c = c41995a;
        typedArrayObtainStyledAttributes.recycle();
        c41996b.m170108R();
        if (!c41997c.m170185o() && !c41997c.m170186p()) {
            c41997c.m170184n();
        } else {
            setText(getText());
        }
        c41995a.m170068g();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C41995a c41995a = this.f102373c;
        if (c41995a == null) {
            return;
        }
        c41995a.m170071j(drawable);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i11) {
        super.setTextColor(i11);
        C41997c c41997c = this.f102372b;
        if (c41997c == null) {
            return;
        }
        c41997c.m170188r(i11);
    }
}
