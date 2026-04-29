package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class XListView extends ListView {

    /* renamed from: a */
    public int f21229a;

    public XListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        m24965a(context, attrs);
    }

    /* renamed from: a */
    public final void m24965a(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.ExtAttribute);
        this.f21229a = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.ExtAttribute_fadeColor, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.AbsListView, android.view.View
    public int getSolidColor() {
        return this.f21229a;
    }

    public XListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m24965a(context, attrs);
    }

    public XListView(Context context) {
        super(context);
    }
}
