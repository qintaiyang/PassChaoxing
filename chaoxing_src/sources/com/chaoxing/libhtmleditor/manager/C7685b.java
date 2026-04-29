package com.chaoxing.libhtmleditor.manager;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.reader.util.C23897v;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.view.CreateNewNoteFloatView;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.Method;
import org.android.agoo.xiaomi.MiPushRegistar;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7685b {

    /* renamed from: l */
    public static final int f24910l = 100;

    /* renamed from: m */
    public static final int f24911m = 140;

    /* renamed from: n */
    public static final int f24912n = 76;

    /* renamed from: o */
    public static final int f24913o = 60;

    /* renamed from: p */
    public static final int f24914p = 100;

    /* renamed from: q */
    public static final String f24915q = "force_fsg_nav_bar";

    /* renamed from: r */
    public static final String f24916r = "navigationbar_is_min";

    /* renamed from: s */
    public static final String f24917s = "navigation_gesture_on";

    /* renamed from: t */
    public static final String f24918t = "navigationbar_is_min";

    /* renamed from: u */
    public static final String f24919u = "navigationbar_hide_bar_enabled";

    /* renamed from: v */
    public static C7685b f24920v;

    /* renamed from: a */
    public Context f24921a;

    /* renamed from: b */
    public Bundle f24922b;

    /* renamed from: c */
    public CreateNewNoteFloatView f24923c;

    /* renamed from: d */
    public WindowManager f24924d;

    /* renamed from: e */
    public WindowManager.LayoutParams f24925e;

    /* renamed from: f */
    public int f24926f = -1;

    /* renamed from: g */
    public int f24927g = -1;

    /* renamed from: h */
    public boolean f24928h = true;

    /* renamed from: i */
    public String f24929i;

    /* renamed from: j */
    public int f24930j;

    /* renamed from: k */
    public e f24931k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C7685b.this.m29134r();
            if (C7685b.this.f24931k != null) {
                C7685b.this.f24931k.mo29144p2(C7685b.this.f24922b);
            } else {
                C40307a.m163708b().mo63194a(C7685b.this.f24922b);
            }
            C7685b.this.m29129c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.b$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ d f24933a;

        public b(d dVar) {
            this.f24933a = dVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C7685b.this.m29134r();
            if (C23913a.m97492h0() == null || C23913a.m97492h0().m97550d0() == null || C26117w.m106867s(C23913a.m97494i0())) {
                C40307a.m163708b().mo63194a(C7685b.this.f24922b);
            } else {
                C40307a.m163708b().mo63194a(C23913a.m97492h0().m97550d0());
            }
            C7685b.this.m29129c();
            d dVar = this.f24933a;
            if (dVar != null) {
                dVar.m29143a(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.b$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ d f24935a;

        public c(d dVar) {
            this.f24935a = dVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C7685b.this.m29135s();
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97550d0() != null && !C26117w.m106867s(C23913a.m97494i0())) {
                C23913a.m97464F0();
            }
            d dVar = this.f24935a;
            if (dVar != null) {
                dVar.m29143a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.b$d */
    public interface d {
        /* renamed from: a */
        void m29143a(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.b$e */
    public interface e {
        /* renamed from: p2 */
        void mo29144p2(Bundle bundle);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.b$f */
    public interface f {
        /* renamed from: a */
        void mo29145a();
    }

    /* renamed from: h */
    public static boolean m29118h(Context context) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            Method method = clsLoadClass.getMethod("hasNotchInScreen", null);
            if (method != null) {
                return ((Boolean) method.invoke(clsLoadClass, null)).booleanValue();
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: j */
    public static boolean m29120j(Context context) throws ClassNotFoundException, SecurityException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            Method[] declaredMethods = clsLoadClass.getDeclaredMethods();
            if (declaredMethods != null) {
                for (Method method : declaredMethods) {
                    if (method != null && method.getName().equalsIgnoreCase("isFeatureSupport")) {
                        return ((Boolean) method.invoke(clsLoadClass, 32)).booleanValue();
                    }
                }
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public void m29129c() {
        this.f24922b = null;
        m29134r();
        this.f24929i = "";
        this.f24928h = false;
        this.f24931k = null;
    }

    /* renamed from: y */
    public final int m29141y(Context context) {
        if (context != null) {
            return m29124o(context) ? (int) ((C6515e.m23597b(C6515e.m23600e(context)).getHeight() - C6514d.m23592a(context, 140.0f)) - C6515e.m23599d(context)) : m29114A(context, 140, false);
        }
        C6335d.m22919d().mo22939X("setNoteFloatViewY context is null");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m29116b(Context context) {
        String str;
        String str2 = Build.BRAND;
        if (C23897v.m97260g()) {
            str = "force_fsg_nav_bar";
        } else if (!C23897v.m97258e()) {
            str = (C23897v.m97264k() || C23897v.m97261h()) ? "navigation_gesture_on" : "SAMSUNG".equalsIgnoreCase(str2) ? "navigationbar_hide_bar_enabled" : "navigationbar_is_min";
        }
        return m29123m(context) ? ((str2.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("OPPO")) ? Settings.Secure.getInt(context.getContentResolver(), str, 0) : Settings.Global.getInt(context.getContentResolver(), str, 0)) != 1 : m29126q(context);
    }

    /* renamed from: f */
    public static synchronized C7685b m29117f(Context context) {
        try {
            if (f24920v == null) {
                f24920v = new C7685b(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f24920v;
    }

    /* renamed from: m */
    public static boolean m29123m(Context context) {
        float f11;
        float f12;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return false;
        }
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
        return f11 / f12 >= 1.97f;
    }

    /* renamed from: o */
    public static boolean m29124o(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        return rotation == 1 || rotation == 3;
    }

    /* renamed from: p */
    public static boolean m29125p() {
        return MiPushRegistar.XIAOMI.equals(Build.MANUFACTURER);
    }

    /* renamed from: q */
    public static boolean m29126q(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        int i12 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i12 - displayMetrics2.widthPixels > 0 || i11 - displayMetrics2.heightPixels > 0;
    }

    /* renamed from: B */
    public void m29127B() {
        CreateNewNoteFloatView createNewNoteFloatView = this.f24923c;
        if ((createNewNoteFloatView == null || !createNewNoteFloatView.isShown()) && this.f24923c == null) {
            this.f24923c = new CreateNewNoteFloatView(this.f24921a);
        }
        if (this.f24930j == C10883e.f36876q0) {
            this.f24926f = -1;
            this.f24927g = -1;
            this.f24923c.setCanMove(false);
        } else {
            this.f24923c.setCanMove(true);
        }
        this.f24923c.setOnClickListener(new a());
        this.f24924d = (WindowManager) this.f24921a.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f24925e = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        if (this.f24930j == C10883e.f36876q0) {
            layoutParams.gravity = 85;
            this.f24926f = (int) C6514d.m23592a(this.f24921a, 16.0f);
            this.f24927g = (int) C6514d.m23592a(this.f24921a, 80.0f);
        } else {
            layoutParams.gravity = 51;
            if (this.f24926f < 0 && this.f24927g < 0) {
                this.f24926f = m29140x(this.f24921a);
                this.f24927g = m29141y(this.f24921a);
            }
        }
        WindowManager.LayoutParams layoutParams2 = this.f24925e;
        layoutParams2.x = this.f24926f;
        layoutParams2.y = this.f24927g;
        layoutParams2.width = (int) C6514d.m23592a(this.f24921a, 60.0f);
        this.f24925e.height = (int) C6514d.m23592a(this.f24921a, 60.0f);
        CreateNewNoteFloatView createNewNoteFloatView2 = this.f24923c;
        if (createNewNoteFloatView2 == null || !createNewNoteFloatView2.isShown()) {
            this.f24924d.addView(this.f24923c, this.f24925e);
        } else {
            this.f24924d.updateViewLayout(this.f24923c, this.f24925e);
        }
    }

    /* renamed from: C */
    public void m29128C(Activity activity, d dVar) {
        if (activity == null) {
            activity = C8104e.m30969l().m30980n();
        }
        if (activity == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(activity);
        customerDialog.m24879v("当前有正在编辑的笔记，是否继续编辑？");
        customerDialog.m24869N("继续编辑", new b(dVar));
        customerDialog.m24864I("暂存草稿", new c(dVar));
        customerDialog.show();
    }

    /* renamed from: d */
    public void m29130d(Activity activity, f fVar) {
        if (fVar != null) {
            fVar.mo29145a();
        }
    }

    /* renamed from: e */
    public Bundle m29131e() {
        return this.f24922b;
    }

    /* renamed from: g */
    public String m29132g() {
        return this.f24929i;
    }

    /* renamed from: n */
    public boolean m29133n() {
        return this.f24928h;
    }

    /* renamed from: r */
    public void m29134r() {
        CreateNewNoteFloatView createNewNoteFloatView = this.f24923c;
        if (createNewNoteFloatView != null) {
            WindowManager.LayoutParams layoutParams = this.f24925e;
            if (layoutParams != null) {
                this.f24926f = layoutParams.x;
                this.f24927g = layoutParams.y;
            } else {
                this.f24926f = -1;
                this.f24927g = -1;
            }
            try {
                this.f24924d.removeViewImmediate(createNewNoteFloatView);
            } catch (Exception unused) {
            } finally {
                this.f24923c = null;
            }
        }
    }

    /* renamed from: t */
    public void m29136t(Bundle bundle) {
        this.f24922b = bundle;
    }

    /* renamed from: u */
    public void m29137u(boolean z11) {
        this.f24928h = z11;
    }

    /* renamed from: v */
    public void m29138v(int i11) {
        this.f24930j = i11;
    }

    /* renamed from: w */
    public void m29139w(String str) {
        this.f24929i = str;
    }

    /* renamed from: x */
    public final int m29140x(Context context) {
        if (context == null) {
            C6335d.m22919d().mo22939X("setNoteFloatViewX context is null");
            return 0;
        }
        int iM23592a = (int) C6514d.m23592a(context, 76.0f);
        int width = C6515e.m23597b(C6515e.m23600e(context)).getWidth();
        if (!m29124o(context)) {
            return width - iM23592a;
        }
        int iM23599d = width - iM23592a;
        if (m29122l(context) && !m29119i(context)) {
            iM23599d -= C6515e.m23599d(context);
        }
        return m29116b(context) ? iM23599d - C6515e.m23598c(context) : iM23599d;
    }

    /* renamed from: z */
    public void m29142z(e eVar) {
        this.f24931k = eVar;
    }

    public C7685b(Context context) {
        this.f24921a = context.getApplicationContext();
    }

    /* renamed from: A */
    public static int m29114A(Context context, int i11, boolean z11) {
        int iM23598c;
        int iM23599d = C6515e.m23599d(context);
        if (i11 <= 100) {
            return (int) (C6514d.m23592a(context, 100.0f) - iM23599d);
        }
        int iM23592a = (int) C6514d.m23592a(context, i11);
        if (z11) {
            return iM23592a - iM23599d;
        }
        if (m29116b(context)) {
            iM23598c = C6515e.m23598c(context);
        } else {
            iM23598c = 0;
        }
        int height = C6515e.m23597b(C6515e.m23600e(context)).getHeight();
        if (iM23592a >= height) {
            return (int) (((height - C6514d.m23592a(context, 140.0f)) - iM23599d) - iM23598c);
        }
        return ((height - iM23592a) - iM23599d) - iM23598c;
    }

    /* renamed from: i */
    public static boolean m29119i(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    /* renamed from: k */
    public static boolean m29121k(Context context) {
        if (!m29125p() || Build.VERSION.SDK_INT < 26 || C6515e.m23599d(context) <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public static boolean m29122l(Context context) {
        if (!m29118h(context) && !m29120j(context) && !m29119i(context) && !m29121k(context)) {
            return false;
        }
        return true;
    }

    /* renamed from: s */
    public void m29135s() {
        C40307a.m163708b().mo63196c(this.f24929i);
        m29134r();
        m29138v(0);
        m29129c();
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97550d0() != null && !C26117w.m106867s(C23913a.m97494i0())) {
            C23913a.m97464F0();
        }
    }
}
