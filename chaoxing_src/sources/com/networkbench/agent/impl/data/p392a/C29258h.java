package com.networkbench.agent.impl.data.p392a;

import android.content.Context;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.RequiresApi;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.asyncaction.C29109a;
import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.asyncaction.p376a.C29111b;
import com.networkbench.agent.impl.crash.C29225e;
import com.networkbench.agent.impl.data.p395d.C29274a;
import com.networkbench.agent.impl.data.p395d.C29275b;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.floatbtnmanager.C29369q;
import com.networkbench.agent.impl.floatbtnmanager.PageFloatingBtn;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlinx.coroutines.C37120q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29258h {

    /* renamed from: c */
    public static C29127q f110431c = null;

    /* renamed from: f */
    private static final String f110434f = "NBSAgent.NBSEventActionManager";

    /* renamed from: h */
    private static Method f110436h = null;

    /* renamed from: i */
    private static final String f110437i = "Touch on ";

    /* renamed from: j */
    private static final String f110438j = "Resource Id: ";

    /* renamed from: k */
    private static final String f110439k = "Initiate ";

    /* renamed from: g */
    private static final InterfaceC29242e f110435g = C29243f.m117462a();

    /* renamed from: a */
    public static String f110429a = "";

    /* renamed from: l */
    private static C29251a f110440l = null;

    /* renamed from: b */
    public static C29275b f110430b = new C29274a();

    /* renamed from: m */
    private static Context f110441m = C29705p.m119822v().m119833K();

    /* renamed from: n */
    private static C29109a f110442n = null;

    /* renamed from: d */
    public static boolean f110432d = false;

    /* renamed from: e */
    public static ConcurrentLinkedQueue<C29257g> f110433e = new ConcurrentLinkedQueue<>();

    /* renamed from: o */
    private static Map<String, String> f110443o = new C29225e.a();

    /* renamed from: a */
    public static void m117601a(Object obj, Object obj2) {
    }

    /* renamed from: b */
    public static String m117604b() {
        C29251a c29251a = f110440l;
        return c29251a == null ? "" : c29251a.m117545a();
    }

    /* renamed from: c */
    public static String m117607c(View view) {
        if (view == null) {
            throw new NullPointerException("getUniqueId view is null");
        }
        String strM117613f = (m117615h(view) == null || TextUtils.isEmpty(m117615h(view).toString())) ? m117613f(view) : m117615h(view) == null ? null : m117615h(view).toString();
        if (TextUtils.isEmpty(strM117613f)) {
            strM117613f = C29682ag.m119616b(view);
        }
        f110435g.mo117454a("id:" + view.getId() + ", result:" + strM117613f);
        return strM117613f;
    }

    /* renamed from: d */
    public static String m117609d(View view) {
        if (view == null) {
            return null;
        }
        String str = (String) view.getTag(ConfigurationName.FRAGMENT_TAG);
        return (str == null && view.getParent() != null && (view.getParent() instanceof ViewGroup)) ? m117609d((ViewGroup) view.getParent()) : str;
    }

    /* renamed from: e */
    private static String m117611e(View view) {
        if (view == null) {
            return null;
        }
        String strM117595a = m117595a(view.getContentDescription());
        return (strM117595a == null && (view instanceof TextView)) ? m117595a(((TextView) view).getText()) : strM117595a;
    }

    /* renamed from: f */
    private static String m117613f(View view) {
        String str = null;
        if (view == null) {
            return null;
        }
        if (view.getId() != -1) {
            str = "0x" + Integer.toHexString(view.getId());
            if (C29705p.m119822v().m119833K() != null) {
                try {
                    return C29705p.m119822v().m119833K().getResources().getResourceEntryName(view.getId());
                } catch (Throwable unused) {
                    f110435g.mo117461e("view getViewEntryNameOrID not find");
                }
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m117592a() {
        return f110429a;
    }

    /* renamed from: b */
    public static String m117605b(View view) {
        if (view == null) {
            return null;
        }
        String str = "0x" + Integer.toHexString(view.getId());
        Object tag = view.getTag();
        if (tag == null) {
            return str;
        }
        return str + "#" + tag.toString();
    }

    /* renamed from: h */
    private static Object m117615h(View view) {
        if (view == null) {
            return null;
        }
        return view.getTag(C29104R.string.view_attached_id);
    }

    /* renamed from: a */
    private static String m117595a(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() <= 0) {
            return null;
        }
        String string = charSequence.toString();
        return string.length() > 50 ? string.substring(0, 50) : string;
    }

    @RequiresApi(api = 21)
    /* renamed from: g */
    private static View m117614g(View view) {
        View viewM118236c;
        if (m117615h(view) == null && (viewM118236c = C29369q.m118236c(view)) != null && NBSActionInstrumentation.getRow(viewM118236c) != null) {
            Logger.debug(f110434f, "getAvaliableView container row tag:" + NBSActionInstrumentation.getRow(viewM118236c) + ", column tag:" + NBSActionInstrumentation.getColumn(viewM118236c));
            return viewM118236c;
        }
        return view;
    }

    /* renamed from: i */
    private static String m117616i(View view) {
        return C29682ag.m119630c(view);
    }

    /* renamed from: e */
    public static void m117612e() {
        C29127q c29127q;
        C29245h.m117496w("onUserActionEnd!!!!!!!!!!!!!!");
        if (C29705p.m119822v().m119883ah() && (c29127q = f110431c) != null) {
            C29109a c29109a = f110442n;
            if (c29109a == null) {
                f110435g.mo117460d("actionTraceMetrics==null");
                return;
            }
            c29127q.m116899a(c29109a, System.currentTimeMillis());
            C29109a c29109a2 = f110442n;
            if (!C0264s.m968a(c29109a2)) {
                f110435g.mo117460d("traceMetrics instanceof TraceMetrics is false, skip");
                return;
            }
            String str = f110429a;
            C29251a c29251a = f110440l;
            C29257g c29257g = new C29257g(c29109a2, str, c29251a == null ? "" : c29251a.m117545a());
            c29257g.f110411e.putAll(f110443o);
            f110443o.clear();
            if (!C29713x.m120074c(f110429a)) {
                Logger.debug(f110434f, "onUserActionEnd store event action");
                C29111b.f109797a.m116826a(c29257g);
            } else {
                Logger.debug(f110434f, "maybe two event action nest，drop top event action");
            }
            f110431c = null;
            f110429a = "";
            f110440l = null;
        }
    }

    /* renamed from: d */
    public static void m117610d() {
        if (f110433e.size() > 0) {
            Harvest.getInstance().getHarvestData().getNbsEventActions().m117617a(f110433e.poll());
        }
        C29254d.m117559a();
    }

    /* renamed from: b */
    public static boolean m117606b(Object obj) throws ClassNotFoundException {
        Class<?> cls;
        Class<?> cls2;
        if (obj == null) {
            return false;
        }
        Class<?> cls3 = null;
        try {
            cls = Class.forName("android.app.Fragment");
        } catch (Exception unused) {
            cls = null;
        }
        try {
            cls2 = Class.forName("android.support.v4.app.Fragment");
        } catch (Exception unused2) {
            cls2 = null;
        }
        try {
            cls3 = Class.forName("androidx.fragment.app.Fragment");
        } catch (Exception unused3) {
        }
        if (cls2 == null && cls3 == null && cls == null) {
            return false;
        }
        if (cls2 != null) {
            try {
                if (cls2.isInstance(obj)) {
                    return true;
                }
            } catch (Exception unused4) {
            }
        }
        if (cls3 != null && cls3.isInstance(obj)) {
            return true;
        }
        if (cls != null) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m117593a(View view) {
        String strM117611e = null;
        if (view == null || !(view instanceof LinearLayout)) {
            return null;
        }
        LinearLayout linearLayout = (LinearLayout) view;
        for (int i11 = 0; i11 < linearLayout.getChildCount(); i11++) {
            strM117611e = m117611e(linearLayout.getChildAt(i11));
            if (strM117611e != null) {
                return strM117611e;
            }
        }
        return strM117611e;
    }

    /* renamed from: c */
    public static void m117608c() {
        f110431c = C29127q.m116889a();
        NBSTraceUnit nBSTraceUnit = new NBSTraceUnit();
        nBSTraceUnit.metricName = f110429a;
        nBSTraceUnit.unitType = EnumC29308q.OPERATE_ACTION_ROOT_UNIT;
        nBSTraceUnit.shouldPushPop = true;
        C29109a c29109a = new C29109a(nBSTraceUnit, f110430b.m117732a());
        f110442n = c29109a;
        f110431c.m116898a(c29109a);
    }

    /* renamed from: a */
    private static String m117594a(View view, SlowStartState.ListenerActionType listenerActionType) {
        if (view == null) {
            return f110439k + listenerActionType.toString();
        }
        String strM117611e = m117611e(view);
        if (strM117611e == null) {
            strM117611e = m117593a(view);
        }
        if (strM117611e != null) {
            return strM117611e;
        }
        String strM117613f = m117613f(view);
        if (strM117613f == null) {
            return f110437i + view.getClass().getSimpleName();
        }
        return f110438j + strM117613f;
    }

    /* renamed from: a */
    public static View m117591a(Object obj) {
        String string;
        Method method;
        CharSequence charSequence;
        if (obj == null || f110441m == null) {
            return null;
        }
        if (obj instanceof MenuItem) {
            string = obj.toString();
        } else {
            try {
                if (f110436h == null) {
                    f110436h = obj.getClass().getMethod("getTitle", null);
                }
                method = f110436h;
            } catch (Throwable unused) {
            }
            string = (method == null || (charSequence = (CharSequence) method.invoke(obj, null)) == null) ? null : charSequence.toString();
        }
        if (string == null) {
            return null;
        }
        View view = new View(f110441m);
        view.setTag(C29104R.string.view_menuitem_attached_id, string);
        return view;
    }

    /* renamed from: a */
    public static void m117599a(SlowStartState.ListenerActionType listenerActionType, String str, boolean z11) {
        if (z11) {
            Harvest.addActionAndInteraction(C37120q0.f137321d + listenerActionType.name(), str, str);
            if (C29705p.m119822v().m119883ah()) {
                f110429a = ScreenNameManager.getCurrentScreenName() + "#" + str;
                m117603a(listenerActionType.name(), f110429a, str, -1);
                m117608c();
            }
        }
    }

    /* renamed from: a */
    public static void m117598a(SlowStartState.ListenerActionType listenerActionType, View view, boolean z11, int i11) {
        Logger.debug(f110434f, "onUserActionbegin !!!!!!! actionType:" + listenerActionType);
        if (z11) {
            Harvest.addActionAndInteraction(C37120q0.f137321d + listenerActionType.name(), m117594a(view, listenerActionType), m117605b(view));
            if (C29705p.m119822v().m119883ah()) {
                String str = null;
                if (view != null) {
                    try {
                        View viewM117614g = m117614g(view);
                        String strM117607c = m117607c(viewM117614g);
                        f110440l = new C29251a(viewM117614g);
                        str = strM117607c;
                    } catch (Throwable th2) {
                        Logger.error(f110434f, "not getuniQueId", th2);
                    }
                }
                f110429a = m117616i(view) + "#" + str;
                m117603a(listenerActionType.name(), f110429a, C29682ag.m119639d(view), i11);
                m117608c();
                PageFloatingBtn.setActionFeatures(f110440l);
            }
        }
    }

    /* renamed from: a */
    public static void m117600a(SlowStartState.ListenerActionType listenerActionType, String str, boolean z11, int i11, long j11) {
        f110432d = true;
        if (z11) {
            Harvest.addActionAndInteraction(C37120q0.f137321d + listenerActionType.name(), str, str);
            if (C29705p.m119822v().m119883ah()) {
                f110429a = str;
                m117603a(listenerActionType.name(), f110429a, str, i11);
                if (f110433e.isEmpty()) {
                    f110433e.offer(new C29257g(j11, -1L, str, true));
                }
            }
        }
    }

    /* renamed from: a */
    public static void m117596a(long j11, long j12, String str) {
        if (C29705p.m119822v().m119883ah()) {
            if (f110433e.peek().m117588d() == j11 && f110433e.peek().f110409c.equals(str)) {
                f110433e.peek().m117585a(j12);
            } else {
                new C29257g(j11, j12, str, true);
            }
            f110429a = "";
            f110432d = false;
        }
    }

    /* renamed from: a */
    public static void m117603a(String str, String str2, String str3, int i11) {
        if (C29705p.m119822v().m119886ak()) {
            Logger.debug(f110434f, "createNewFeaturesData name:" + str + ", userActionId:" + str2 + ", text:" + str3 + ", position:" + i11);
            f110430b = new C29275b(str, str2, str3, i11);
        }
    }

    /* renamed from: a */
    public static void m117597a(SlowStartState.ListenerActionType listenerActionType, View view, boolean z11) {
        m117598a(listenerActionType, view, z11, -1);
    }

    /* renamed from: a */
    public static void m117602a(String str, String str2) {
        if (TextUtils.isEmpty(f110429a)) {
            return;
        }
        f110443o.put(str, str2);
    }
}
