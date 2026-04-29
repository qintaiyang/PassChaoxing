package com.chaoxing.bookshelf.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookShelfRecyclerView extends RecyclerView {
    public BookShelfRecyclerView(Context context) {
        super(context);
    }

    public BookShelfRecyclerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Nullable
    /* renamed from: b */
    public final BookShelfLeftDeleteItem m24333b(View view) {
        if (view instanceof BookShelfLeftDeleteItem) {
            return (BookShelfLeftDeleteItem) view;
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public final View m24334c(int x11, int y11) {
        Rect rect = new Rect();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0) {
                childAt.getHitRect(rect);
                if (rect.contains(x11, y11)) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public BookShelfRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Nullable
    /* renamed from: a */
    public final BookShelfLeftDeleteItem m24332a() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            BookShelfLeftDeleteItem bookShelfLeftDeleteItemM24333b = m24333b(getChildAt(i11));
            if (bookShelfLeftDeleteItemM24333b != null && bookShelfLeftDeleteItemM24333b.m24323k()) {
                return bookShelfLeftDeleteItemM24333b;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        int actionMasked = ev2.getActionMasked();
        if (actionMasked == 0) {
            int x11 = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            BookShelfLeftDeleteItem bookShelfLeftDeleteItemM24332a = m24332a();
            if (bookShelfLeftDeleteItemM24332a != null && bookShelfLeftDeleteItemM24332a != m24334c(x11, y11)) {
                bookShelfLeftDeleteItemM24332a.m24318f();
                return false;
            }
        } else if (actionMasked == 5) {
            return false;
        }
        return super.dispatchTouchEvent(ev2);
    }
}
