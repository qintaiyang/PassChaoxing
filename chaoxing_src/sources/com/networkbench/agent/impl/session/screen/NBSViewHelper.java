package com.networkbench.agent.impl.session.screen;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import com.networkbench.agent.impl.floatbtnmanager.C29366n;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29682ag;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSViewHelper {
    private static final String FIELD_NAME_GLOBAL = "mGlobal";
    private static final String FIELD_NAME_PARAMS = "mParams";
    private static final String FIELD_NAME_ROOTS = "mRoots";
    private static final String FIELD_NAME_VIEW = "mView";
    private static final String FIELD_NAME_WINDOW_MANAGER = "mWindowManager";
    private static final int[] sLocation = new int[2];

    private static Object getFieldValue(String str, Object obj) throws NoSuchFieldException, SecurityException {
        if (obj == null) {
            return null;
        }
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            if (declaredField == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Exception e11) {
            C29245h.m117475c("NBSViewHelper  getFieldValue has an error ,", e11);
            return null;
        }
    }

    public static List<C29366n> getRootViews() {
        ArrayList arrayList = new ArrayList();
        Object fieldValue = getFieldValue(FIELD_NAME_GLOBAL, C29682ag.m119645e().getSystemService("window"));
        Object fieldValue2 = getFieldValue(FIELD_NAME_ROOTS, fieldValue);
        Object fieldValue3 = getFieldValue(FIELD_NAME_PARAMS, fieldValue);
        if (fieldValue2 != null && fieldValue3 != null) {
            Object[] array = ((List) fieldValue2).toArray();
            List list = (List) fieldValue3;
            WindowManager.LayoutParams[] layoutParamsArr = (WindowManager.LayoutParams[]) list.toArray(new WindowManager.LayoutParams[list.size()]);
            for (int i11 = 0; i11 < array.length; i11++) {
                View view = (View) getFieldValue(FIELD_NAME_VIEW, array[i11]);
                if (view != null && view.getVisibility() == 0) {
                    arrayList.add(new C29366n(view, layoutParamsArr[i11]));
                }
            }
        }
        return arrayList;
    }

    public static Rect getVisibleRect(View view) {
        Rect rect = new Rect();
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        return rect;
    }

    private NBSViewHelper() {
    }
}
