package com.necer.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.NestedScrollingChild;
import com.necer.C29087R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ViewUtil {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ViewException extends Throwable {
        private View view;

        public View getExceptionView() {
            return this.view;
        }

        public ViewException(View view) {
            this.view = view;
        }
    }

    /* renamed from: a */
    public static View m116720a(Context context, View view) {
        View viewFindViewWithTag = view.findViewWithTag(context.getString(C29087R.string.N_factual_scroll_view));
        if (viewFindViewWithTag != null && m116721b(viewFindViewWithTag)) {
            return viewFindViewWithTag;
        }
        try {
            m116722c(view);
            return null;
        } catch (ViewException e11) {
            e11.printStackTrace();
            return e11.getExceptionView();
        }
    }

    /* renamed from: c */
    public static void m116722c(View view) throws ViewException {
        if ((view instanceof NestedScrollingChild) && m116721b(view)) {
            throw new ViewException(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if ((childAt instanceof NestedScrollingChild) && m116721b(childAt)) {
                    throw new ViewException(childAt);
                }
                m116722c(childAt);
            }
        }
    }

    /* renamed from: b */
    public static boolean m116721b(View view) {
        if (view.getVisibility() != 0) {
            return false;
        }
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            int width = ((ViewGroup) parent).getWidth();
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            int iWidth = rect.width();
            if (!globalVisibleRect || iWidth < width / 2) {
                return false;
            }
            return true;
        }
        return view.getGlobalVisibleRect(new Rect());
    }
}
