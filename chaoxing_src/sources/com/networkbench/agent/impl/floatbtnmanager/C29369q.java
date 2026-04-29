package com.networkbench.agent.impl.floatbtnmanager;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AbsSpinner;
import android.widget.TabHost;
import android.widget.TextView;
import android.widget.Toolbar;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29369q {

    /* renamed from: a */
    public static int f110972a = 0;

    /* renamed from: b */
    public static List<Class<?>> f110973b = null;

    /* renamed from: c */
    private static final String f110974c = "NBSAgent.ViewTouchSearch";

    /* renamed from: d */
    private static final int f110975d = 5;

    /* renamed from: a */
    public static View m118228a(View view, MotionEvent motionEvent) {
        View viewM118233b = m118233b(view, motionEvent);
        if (viewM118233b == null || (viewM118233b instanceof ViewGroup)) {
            return null;
        }
        View viewM118236c = m118236c(viewM118233b);
        if (viewM118236c != null) {
            return viewM118236c;
        }
        View viewM118227a = m118227a(viewM118233b);
        if (viewM118227a != null) {
            return viewM118227a;
        }
        if (viewM118233b.isClickable()) {
            return viewM118233b;
        }
        return null;
    }

    /* renamed from: b */
    private static View m118233b(View view, MotionEvent motionEvent) {
        ArrayList<View> arrayListM118238e = m118238e(view);
        ArrayList arrayList = new ArrayList();
        Rect rect = new Rect();
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        View view2 = null;
        for (View view3 : arrayListM118238e) {
            if (view3.onFilterTouchEventForSecurity(motionEvent) && view3.getVisibility() == 0) {
                view3.getGlobalVisibleRect(rect);
                if (rect.contains(rawX, rawY)) {
                    arrayList.add(view3);
                    view2 = view3;
                }
            }
        }
        return view2;
    }

    static {
        ArrayList arrayList = new ArrayList();
        f110973b = arrayList;
        arrayList.add(AbsSpinner.class);
        f110973b.add(AbsListView.class);
        f110973b.add(TabHost.class);
        try {
            Class.forName("androidx.recyclerview.widget.RecyclerView");
            f110973b.add(RecyclerView.class);
        } catch (Throwable unused) {
        }
        try {
            Class.forName("android.widget.Toolbar");
            f110973b.add(Toolbar.class);
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: c */
    public static View m118236c(View view) {
        if (view == null) {
            return null;
        }
        return m118229a(view, f110973b);
    }

    /* renamed from: d */
    public static String m118237d(View view) {
        if (view == null) {
            return "-1";
        }
        if (NBSActionInstrumentation.getRow(view) == null && NBSActionInstrumentation.getColumn(view) == null) {
            Object parent = view.getParent();
            return (!(parent instanceof View) || parent == null) ? "-1" : m118237d((View) parent);
        }
        Logger.debug(f110974c, "row position is:" + NBSActionInstrumentation.getRow(view) + ", column position is:" + NBSActionInstrumentation.getColumn(view));
        return NBSActionInstrumentation.getRow(view);
    }

    /* renamed from: e */
    private static ArrayList<View> m118238e(View view) {
        if (!(view instanceof ViewGroup)) {
            ArrayList<View> arrayList = new ArrayList<>();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(m118238e(childAt));
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    /* renamed from: a */
    private static View m118230a(List<View> list) {
        if (list.size() <= 0) {
            return null;
        }
        View view = list.get(0);
        for (int i11 = 1; i11 < list.size(); i11++) {
            if (list.get(i11) != null && view.getWidth() > list.get(i11).getWidth() && view.getHeight() > list.get(i11).getHeight()) {
                view = list.get(i11);
            }
        }
        return view;
    }

    /* renamed from: b */
    public static synchronized View m118232b(View view) {
        if (view == null) {
            return null;
        }
        if (view.isClickable()) {
            return view;
        }
        Object parent = view.getParent();
        return parent instanceof View ? m118232b((View) parent) : null;
    }

    /* renamed from: a */
    public static View m118227a(View view) {
        if (view == null) {
            return null;
        }
        return m118232b(view);
    }

    /* renamed from: a */
    public static synchronized View m118229a(View view, List<Class<?>> list) {
        if (view == null) {
            return null;
        }
        if (m118235b(view, list)) {
            return view;
        }
        if (NBSActionInstrumentation.getRow(view) == null && NBSActionInstrumentation.getColumn(view) == null) {
            if (view.isClickable()) {
                Logger.debug(f110974c, "isClickable view is:" + view.getClass().getName());
                return view;
            }
            Object parent = view.getParent();
            return parent instanceof View ? m118229a((View) parent, list) : null;
        }
        Logger.debug(f110974c, "row position is:" + NBSActionInstrumentation.getRow(view) + ", column position is:" + NBSActionInstrumentation.getColumn(view));
        return view;
    }

    /* renamed from: b */
    public static boolean m118235b(View view, List<Class<?>> list) {
        Iterator<Class<?>> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private static String m118234b(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return "";
        }
        int i11 = f110972a;
        if (i11 > 5) {
            Logger.debug(f110974c, "currentDepth is:" + f110972a);
            return "";
        }
        f110972a = i11 + 1;
        for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
            View childAt = viewGroup.getChildAt(i12);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof ViewGroup) {
                    String strM118234b = m118234b((ViewGroup) childAt);
                    if (strM118234b != null && !strM118234b.isEmpty()) {
                        return strM118234b;
                    }
                } else if (childAt instanceof TextView) {
                    return ((TextView) childAt).getText().toString();
                }
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m118231a(ViewGroup viewGroup) {
        f110972a = 0;
        String strM118234b = m118234b(viewGroup);
        Logger.debug(f110974c, "getViewGroupContentWrapper is:" + strM118234b);
        return strM118234b;
    }
}
