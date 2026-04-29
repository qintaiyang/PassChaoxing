package com.fanzhou.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ViewSwipeListItem extends RelativeLayout {

    /* renamed from: a */
    public boolean f100715a;

    public ViewSwipeListItem(Context context) {
        super(context);
        this.f100715a = true;
    }

    /* renamed from: a */
    public boolean m107243a() {
        return this.f100715a;
    }

    public void setSlideable(boolean slideable) {
        this.f100715a = slideable;
    }

    public ViewSwipeListItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100715a = true;
    }

    public ViewSwipeListItem(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100715a = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.ViewSwipeListItem, defStyleAttr, 0);
        this.f100715a = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.ViewSwipeListItem_slideable, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
