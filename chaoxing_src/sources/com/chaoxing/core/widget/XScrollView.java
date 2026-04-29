package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ScrollView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class XScrollView extends ScrollView {

    /* renamed from: a */
    public int f21230a;

    public XScrollView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        m24966a(context, attrs);
    }

    /* renamed from: a */
    public final void m24966a(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.ExtAttribute);
        this.f21230a = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.ExtAttribute_fadeColor, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public int getSolidColor() {
        return this.f21230a;
    }

    public XScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m24966a(context, attrs);
    }

    public XScrollView(Context context) {
        super(context);
    }
}
