package com.fanzhou.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TabButton extends TextView {

    /* renamed from: a */
    public int f100713a;

    /* renamed from: b */
    public int f100714b;

    public TabButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.TabButton1, defStyle, 0);
        this.f100713a = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.TabButton1_selectedTextColor, -1);
        this.f100714b = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.TabButton1_normalTextColor, -16777216);
        typedArrayObtainStyledAttributes.recycle();
        setTextColor(isSelected() ? this.f100713a : this.f100714b);
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean selected) {
        int i11;
        super.setSelected(selected);
        if (selected) {
            i11 = this.f100713a;
        } else {
            i11 = this.f100714b;
        }
        setTextColor(i11);
    }

    public TabButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public TabButton(Context context) {
        this(context, null);
    }
}
