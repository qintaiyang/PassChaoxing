package com.hjq.shape.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.shape.C27200R;
import p034ay.InterfaceC2819c;
import p1171zx.C41996b;
import p589fy.C33187j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ShapeRecyclerView extends RecyclerView implements InterfaceC2819c {

    /* renamed from: b */
    public static final C33187j f102363b = new C33187j();

    /* renamed from: a */
    public final C41996b f102364a;

    public ShapeRecyclerView(Context context) {
        this(context, null);
    }

    public ShapeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p034ay.InterfaceC2819c
    public C41996b getShapeDrawableBuilder() {
        return this.f102364a;
    }

    public ShapeRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C27200R.styleable.ShapeRecyclerView);
        C41996b c41996b = new C41996b(this, typedArrayObtainStyledAttributes, f102363b);
        this.f102364a = c41996b;
        typedArrayObtainStyledAttributes.recycle();
        c41996b.m170108R();
    }
}
