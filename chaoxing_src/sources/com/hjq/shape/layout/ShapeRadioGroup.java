package com.hjq.shape.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RadioGroup;
import com.hjq.shape.C27200R;
import p034ay.InterfaceC2819c;
import p1171zx.C41996b;
import p589fy.C33186i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ShapeRadioGroup extends RadioGroup implements InterfaceC2819c {

    /* renamed from: b */
    public static final C33186i f102361b = new C33186i();

    /* renamed from: a */
    public final C41996b f102362a;

    public ShapeRadioGroup(Context context) {
        this(context, null);
    }

    public ShapeRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C27200R.styleable.ShapeRadioGroup);
        C41996b c41996b = new C41996b(this, typedArrayObtainStyledAttributes, f102361b);
        this.f102362a = c41996b;
        typedArrayObtainStyledAttributes.recycle();
        c41996b.m170108R();
    }

    @Override // p034ay.InterfaceC2819c
    public C41996b getShapeDrawableBuilder() {
        return this.f102362a;
    }
}
