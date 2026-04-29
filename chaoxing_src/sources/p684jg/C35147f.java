package p684jg;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.reader.util.C23897v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jg.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C35147f {

    /* renamed from: c */
    public static final int f132717c = 0;

    /* renamed from: d */
    public static final int f132718d = 140;

    /* renamed from: e */
    public static final int f132719e = 100;

    /* renamed from: f */
    public static final int f132720f = 100;

    /* renamed from: g */
    public static final int f132721g = 100;

    /* renamed from: h */
    public static final int f132722h = 380;

    /* renamed from: i */
    public static final int f132723i = 140;

    /* renamed from: j */
    public static final int f132724j = 210;

    /* renamed from: k */
    public static final int f132725k = 76;

    /* renamed from: l */
    public static final int f132726l = 60;

    /* renamed from: m */
    public static final String f132727m = "force_fsg_nav_bar";

    /* renamed from: n */
    public static final String f132728n = "navigationbar_is_min";

    /* renamed from: o */
    public static final String f132729o = "navigation_gesture_on";

    /* renamed from: p */
    public static final String f132730p = "navigationbar_is_min";

    /* renamed from: q */
    public static final String f132731q = "navigationbar_hide_bar_enabled";

    /* renamed from: r */
    public static volatile boolean f132732r = false;

    /* renamed from: s */
    public static final String f132733s = "FloatWindowPosition";

    /* renamed from: t */
    public static volatile C35147f f132734t;

    /* renamed from: a */
    public Map<String, c> f132735a = new HashMap();

    /* renamed from: b */
    public c f132736b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jg.f$a */
    public class a implements Comparator<c> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c o12, c o22) {
            return o12.f132741c - o22.f132741c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jg.f$b */
    public class b implements Comparator<c> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c o12, c o22) {
            return o12.f132740b - o22.f132740b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jg.f$c */
    public static class c {

        /* renamed from: a */
        public int f132739a;

        /* renamed from: b */
        public int f132740b;

        /* renamed from: c */
        public int f132741c;

        /* renamed from: a */
        public int m139482a() {
            return this.f132739a;
        }

        /* renamed from: b */
        public int m139483b() {
            return this.f132740b;
        }

        /* renamed from: c */
        public int m139484c() {
            return this.f132741c;
        }

        /* renamed from: d */
        public c m139485d(int size) {
            this.f132739a = size;
            return this;
        }

        /* renamed from: e */
        public c m139486e(int x11) {
            this.f132740b = x11;
            return this;
        }

        /* renamed from: f */
        public c m139487f(int y11) {
            this.f132741c = y11;
            return this;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m139464c(Context context) {
        String str;
        String str2 = Build.BRAND;
        if (C23897v.m97260g()) {
            str = "force_fsg_nav_bar";
        } else if (!C23897v.m97258e()) {
            str = (C23897v.m97264k() || C23897v.m97261h()) ? "navigation_gesture_on" : "SAMSUNG".equalsIgnoreCase(str2) ? "navigationbar_hide_bar_enabled" : "navigationbar_is_min";
        }
        return m139468h(context) ? ((str2.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("OPPO")) ? Settings.Secure.getInt(context.getContentResolver(), str, 0) : Settings.Global.getInt(context.getContentResolver(), str, 0)) != 1 : m139469j(context);
    }

    /* renamed from: e */
    public static C35147f m139465e() {
        if (f132734t == null) {
            synchronized (C35147f.class) {
                try {
                    if (f132734t == null) {
                        f132734t = new C35147f();
                    }
                } finally {
                }
            }
        }
        return f132734t;
    }

    /* renamed from: f */
    public static int m139466f(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: g */
    public static int m139467g(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: h */
    public static boolean m139468h(Context context) {
        float f11;
        float f12;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int i11 = point.x;
            int i12 = point.y;
            if (i11 < i12) {
                f12 = i11;
                f11 = i12;
            } else {
                float f13 = i12;
                f11 = i11;
                f12 = f13;
            }
            if (f11 / f12 >= 1.97f) {
                f132732r = true;
            }
        }
        return f132732r;
    }

    /* renamed from: j */
    public static boolean m139469j(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        int i12 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i12 - displayMetrics2.widthPixels > 0 || i11 - displayMetrics2.heightPixels > 0;
    }

    /* renamed from: a */
    public c m139473a(Context context, int x11, int y11) {
        if (this.f132735a.size() < 1) {
            return new c().m139485d((int) C6514d.m23592a(context, 72.0f)).m139486e(x11).m139487f(y11);
        }
        c cVarM139487f = new c().m139485d(this.f132736b.m139482a()).m139486e(this.f132736b.f132740b).m139487f(this.f132736b.f132741c);
        Collection<c> collectionValues = this.f132735a.values();
        int height = C6515e.m23597b(C6515e.m23600e(context)).getHeight();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(collectionValues);
        Collections.sort(arrayList, new a());
        c cVar = (c) arrayList.get(arrayList.size() - 1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(collectionValues);
        Collections.sort(arrayList2, new b());
        c cVar2 = (c) arrayList2.get(arrayList2.size() - 1);
        if (cVar.m139484c() < cVarM139487f.m139484c() || cVar2.m139483b() > cVarM139487f.m139483b()) {
            cVar2.m139483b();
            cVarM139487f.m139483b();
            return cVarM139487f;
        }
        if (cVar.f132741c < height) {
            return new c().m139486e(x11).m139487f((int) (cVar.f132741c + cVar.m139482a() + C6514d.m23592a(context, 10.0f)));
        }
        c cVarM139487f2 = new c().m139486e(x11).m139487f((int) (cVar.f132741c + cVar.m139482a() + C6514d.m23592a(context, 10.0f)));
        cVarM139487f2.m139487f(this.f132736b.m139484c());
        if ((this.f132736b.m139483b() - this.f132736b.m139482a()) - C6514d.m23592a(context, 10.0f) > 0.0f) {
            cVarM139487f2.m139486e((int) ((this.f132736b.m139483b() - this.f132736b.m139482a()) - C6514d.m23592a(context, 10.0f)));
            return cVarM139487f2;
        }
        cVarM139487f2.m139486e(0);
        return cVarM139487f2;
    }

    /* renamed from: d */
    public final List<c> m139475d(Context context, int defaultX, int defaultY) {
        int iM23592a = (int) C6514d.m23592a(context, 72.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new c().m139486e(defaultX).m139487f(defaultY).m139485d((int) C6514d.m23592a(context, 72.0f)));
        arrayList.add(new c().m139486e(defaultX).m139487f((int) (defaultY + iM23592a + C6514d.m23592a(context, 10.0f))).m139485d((int) C6514d.m23592a(context, 72.0f)));
        arrayList.add(new c().m139486e(defaultX).m139487f((int) (defaultY + (iM23592a * 2) + C6514d.m23592a(context, 20.0f))).m139485d((int) C6514d.m23592a(context, 72.0f)));
        return arrayList;
    }

    /* renamed from: i */
    public void m139476i(String id2, c window) {
        if (this.f132735a.isEmpty() && window != null) {
            this.f132736b = window;
        }
        this.f132735a.remove(id2);
        this.f132735a.put(id2, window);
    }

    /* renamed from: l */
    public void m139478l(String id2) {
        if (this.f132735a.isEmpty()) {
            return;
        }
        this.f132735a.remove(id2);
    }

    /* renamed from: m */
    public static int m139470m(Context context, int initHeight, boolean isFromTop) {
        int iM23599d = C6515e.m23599d(context);
        if (initHeight <= 140) {
            return (int) (C6514d.m23592a(context, 140.0f) - iM23599d);
        }
        int iM139466f = m139466f(context);
        int iM23592a = (int) C6514d.m23592a(context, initHeight);
        if (iM23592a >= iM139466f) {
            return (int) ((iM139466f - C6514d.m23592a(context, 140.0f)) - iM23599d);
        }
        if (isFromTop) {
            return iM23592a - iM23599d;
        }
        return (iM139466f - iM23592a) - iM23599d;
    }

    /* renamed from: n */
    public static int m139471n(Context context, int initWidth) {
        int iM139467g = m139467g(context);
        int iM23592a = (int) C6514d.m23592a(context, initWidth);
        if (initWidth > 0 && iM23592a < iM139467g) {
            return iM139467g - iM23592a;
        }
        return (int) (iM139467g - C6514d.m23592a(context, 76.0f));
    }

    /* renamed from: o */
    public static int m139472o(Context context, int initHeight, boolean isFromTop) {
        int iM23598c;
        int iM23599d = C6515e.m23599d(context);
        if (initHeight <= 140) {
            return (int) (C6514d.m23592a(context, 140.0f) - iM23599d);
        }
        int iM23592a = (int) C6514d.m23592a(context, initHeight);
        if (isFromTop) {
            return iM23592a - iM23599d;
        }
        if (m139464c(context)) {
            iM23598c = C6515e.m23598c(context);
        } else {
            iM23598c = 0;
        }
        int iM139466f = m139466f(context);
        if (iM23592a >= iM139466f) {
            return (int) (((iM139466f - C6514d.m23592a(context, 140.0f)) - iM23599d) - iM23598c);
        }
        return ((iM139466f - iM23592a) - iM23599d) - iM23598c;
    }

    /* renamed from: b */
    public c m139474b(Context context) {
        int width = (int) (C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 87.0f));
        int iM23592a = (int) (C6514d.m23592a(context, 92.0f) - C6515e.m23599d(context));
        c cVarM139487f = new c().m139485d((int) C6514d.m23592a(context, 72.0f)).m139486e(width).m139487f(iM23592a);
        if (this.f132736b != null) {
            cVarM139487f = new c().m139485d(this.f132736b.m139482a()).m139486e(this.f132736b.m139483b()).m139487f(this.f132736b.m139484c());
        }
        List<c> listM139475d = m139475d(context, width, iM23592a);
        if (!this.f132735a.isEmpty()) {
            Iterator<c> it = this.f132735a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c next = it.next();
                if (m139479p(context, next, width, iM23592a)) {
                    m139477k(listM139475d, next);
                    break;
                }
            }
        }
        if (!listM139475d.isEmpty()) {
            return listM139475d.get(0);
        }
        return cVarM139487f;
    }

    /* renamed from: k */
    public final void m139477k(List<c> defaultPositions, c showWindow) {
        int i11;
        int i12;
        Iterator<c> it = defaultPositions.iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i13 = showWindow.f132740b;
            int i14 = next.f132740b;
            if (i13 >= i14) {
                int i15 = next.f132739a;
                if (i13 <= i14 + i15 && (i11 = showWindow.f132741c) >= (i12 = next.f132741c) && i11 <= i12 + i15) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: p */
    public final boolean m139479p(Context context, c showWindow, int defaultX, int defaultY) {
        if (showWindow.m139483b() + showWindow.f132739a > defaultX && showWindow.m139484c() < showWindow.f132739a + defaultY && showWindow.m139484c() + showWindow.m139482a() < defaultY) {
            return true;
        }
        if (showWindow.m139483b() + showWindow.f132739a > defaultX && showWindow.m139484c() < (showWindow.f132739a * 2) + defaultY + C6514d.m23592a(context, 10.0f) && showWindow.m139484c() + showWindow.m139482a() < showWindow.f132739a + defaultY + C6514d.m23592a(context, 10.0f)) {
            return true;
        }
        if (showWindow.m139483b() + showWindow.f132739a > defaultX && showWindow.m139484c() < (showWindow.f132739a * 3) + defaultY + C6514d.m23592a(context, 20.0f) && showWindow.m139484c() + showWindow.m139482a() < defaultY + (showWindow.f132739a * 2) + C6514d.m23592a(context, 20.0f)) {
            return true;
        }
        return false;
    }
}
