package com.networkbench.agent.impl.floatbtnmanager;

import android.view.View;
import android.view.WindowManager;
import com.networkbench.agent.impl.util.C29682ag;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29358f {

    /* renamed from: a */
    private static final String f110919a = "mWindowManager";

    /* renamed from: b */
    private static final String f110920b = "mGlobal";

    /* renamed from: c */
    private static final String f110921c = "mRoots";

    /* renamed from: d */
    private static final String f110922d = "mParams";

    /* renamed from: e */
    private static final String f110923e = "mView";

    /* renamed from: a */
    public static List<C29366n> m118172a() {
        ArrayList arrayList = new ArrayList();
        Object objM118171a = m118171a(f110920b, C29682ag.m119645e().getSystemService("window"));
        Object objM118171a2 = m118171a(f110921c, objM118171a);
        Object objM118171a3 = m118171a(f110922d, objM118171a);
        if (objM118171a2 != null && objM118171a3 != null) {
            Object[] array = ((List) objM118171a2).toArray();
            List list = (List) objM118171a3;
            WindowManager.LayoutParams[] layoutParamsArr = (WindowManager.LayoutParams[]) list.toArray(new WindowManager.LayoutParams[list.size()]);
            for (int i11 = 0; i11 < array.length; i11++) {
                View view = (View) m118171a(f110923e, array[i11]);
                if (view != null && view.getVisibility() == 0) {
                    arrayList.add(new C29366n(view, layoutParamsArr[i11]));
                }
            }
        }
        return arrayList;
    }

    private C29358f() {
    }

    /* renamed from: a */
    private static Object m118171a(String str, Object obj) {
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
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }
}
