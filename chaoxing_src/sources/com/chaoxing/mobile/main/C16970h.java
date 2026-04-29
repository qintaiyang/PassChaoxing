package com.chaoxing.mobile.main;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import com.chaoxing.mobile.C8207R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16970h {

    /* renamed from: e */
    public static final int f60386e = 0;

    /* renamed from: f */
    public static final int f60387f = 1;

    /* renamed from: g */
    public static final String f60388g = "appSkin";

    /* renamed from: j */
    public static final String f60391j = "_n";

    /* renamed from: a */
    public View f60393a = null;

    /* renamed from: b */
    public WindowManager f60394b;

    /* renamed from: c */
    public boolean f60395c;

    /* renamed from: d */
    public Activity f60396d;

    /* renamed from: h */
    public static List<a> f60389h = new LinkedList();

    /* renamed from: i */
    public static HashMap<String, HashMap<String, Integer>> f60390i = new HashMap<>();

    /* renamed from: k */
    public static int f60392k = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.h$a */
    public interface a {
        /* renamed from: O1 */
        void mo36092O1();
    }

    /* renamed from: f */
    public static int m65784f() {
        return f60392k;
    }

    /* renamed from: h */
    public static int m65786h(Context context, int resIds, int mode) throws Resources.NotFoundException {
        if (mode == 0) {
            return resIds;
        }
        String resourceEntryName = context.getResources().getResourceEntryName(resIds);
        String resourceTypeName = context.getResources().getResourceTypeName(resIds);
        HashMap<String, Integer> map = f60390i.get(resourceTypeName);
        if (map == null) {
            map = new HashMap<>();
        }
        Integer num = map.get(resourceEntryName + "_n");
        if (num != null && num.intValue() != 0) {
            return num.intValue();
        }
        try {
            int identifier = context.getResources().getIdentifier(resourceEntryName + "_n", resourceTypeName, context.getPackageName());
            map.put(resourceEntryName + "_n", Integer.valueOf(identifier));
            f60390i.put(resourceTypeName, map);
            return identifier;
        } catch (Resources.NotFoundException e11) {
            e11.printStackTrace();
            return resIds;
        }
    }

    /* renamed from: i */
    public static C16970h m65787i() {
        return new C16970h();
    }

    /* renamed from: k */
    public static void m65788k(a listener) {
        if (f60389h.contains(listener)) {
            return;
        }
        f60389h.add(listener);
    }

    /* renamed from: l */
    public static void m65789l(int status) {
        if (f60392k != status) {
            f60392k = status;
            if (f60389h.size() > 0) {
                Iterator<a> it = f60389h.iterator();
                while (it.hasNext()) {
                    it.next().mo36092O1();
                }
            }
        }
    }

    /* renamed from: m */
    public static void m65790m(a listener) {
        if (f60389h.contains(listener)) {
            f60389h.remove(listener);
        }
    }

    /* renamed from: a */
    public void m65791a(int status) {
        if (status == 0) {
            m65792b();
        } else {
            m65793c();
        }
    }

    /* renamed from: b */
    public void m65792b() {
        View view = this.f60393a;
        if (view != null) {
            this.f60394b.removeView(view);
            this.f60393a = null;
            this.f60395c = false;
        }
    }

    /* renamed from: c */
    public void m65793c() {
        if (this.f60395c) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(Build.VERSION.SDK_INT < 26 ? 2002 : 2038, 24, -2);
        layoutParams.gravity = 80;
        layoutParams.y = 10;
        View view = new View(this.f60396d);
        this.f60393a = view;
        view.setBackgroundResource(C8207R.color.night_float_color);
        this.f60394b.addView(this.f60393a, layoutParams);
        this.f60395c = true;
    }

    /* renamed from: j */
    public C16970h m65794j(Activity activity) {
        this.f60396d = activity;
        this.f60394b = (WindowManager) activity.getSystemService("window");
        return this;
    }

    /* renamed from: d */
    public static int m65782d(Context context, int resId) {
        return context.getResources().getColor(m65785g(context, resId));
    }

    /* renamed from: e */
    public static int m65783e(Context context, int resId, int mode) {
        return context.getResources().getColor(m65786h(context, resId, mode));
    }

    /* renamed from: g */
    public static int m65785g(Context context, int resIds) {
        return m65786h(context, resIds, m65784f());
    }
}
