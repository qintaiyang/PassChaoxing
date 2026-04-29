package com.chaoxing.bookshelf.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.GridView;
import androidx.annotation.Nullable;
import com.chaoxing.bookshelf.BookView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookShelfGradView extends GridView {
    public BookShelfGradView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public BookShelfGradView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Nullable
    /* renamed from: b */
    public final BookView m24311b(View view) {
        if (view instanceof BookView) {
            return (BookView) view;
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public final View m24312c(int x11, int y11) {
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

    public BookShelfGradView(Context context) {
        super(context);
    }

    @Nullable
    /* renamed from: a */
    public final BookView m24310a() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            BookView bookViewM24311b = m24311b(getChildAt(i11));
            if (bookViewM24311b != null && bookViewM24311b.m23795V()) {
                return bookViewM24311b;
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
            BookView bookViewM24310a = m24310a();
            if (bookViewM24310a != null && bookViewM24310a != m24312c(x11, y11)) {
                bookViewM24310a.m23786L();
                return false;
            }
        } else if (actionMasked == 5) {
            return false;
        }
        return super.dispatchTouchEvent(ev2);
    }
}
