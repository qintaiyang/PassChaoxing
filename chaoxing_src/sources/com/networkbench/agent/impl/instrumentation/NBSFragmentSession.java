package com.networkbench.agent.impl.instrumentation;

import android.text.TextUtils;
import android.view.View;
import com.networkbench.agent.impl.asyncaction.p376a.C29111b;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.data.p392a.C29252b;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.p395d.C29279f;
import com.networkbench.agent.impl.data.p395d.C29281h;
import com.networkbench.agent.impl.data.type.C29301j;
import com.networkbench.agent.impl.data.type.C29306o;
import com.networkbench.agent.impl.data.type.C29307p;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.fragmentadapt.C29374e;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29244g;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p415m.C29539g;
import com.networkbench.agent.impl.session.screen.NBSScreenRecordTimer;
import com.networkbench.agent.impl.util.C29678ac;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSFragmentSession {
    private static final String TAG = "NBSAgent.NBSFragmentSession";
    private static final InterfaceC29242e log = new C29244g();
    public static String custPageName = null;
    private static ConcurrentHashMap<String, C29279f> storeFragmentPageData = new ConcurrentHashMap<>();
    private static String beforeFragmentInstanceName = "";
    private static ConcurrentHashMap<String, C29307p> fragmentTraces = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C29539g> fragmentPageSpans = new ConcurrentHashMap<>();

    private static String getInstrumentClassName() {
        return C29678ac.m119537a(4);
    }

    public static void fragmentResumeEnd(Object obj) {
        try {
            if (C29705p.m119822v().m119886ak() && C29374e.m118264d(obj)) {
                String name = obj.getClass().getName();
                String instrumentClassName = getInstrumentClassName();
                Logger.debug(TAG, "resumeEnd real class:" + name + ", instrument class:" + instrumentClassName);
                C29301j fragmentTrace = getFragmentTrace(name);
                if (fragmentTrace == null) {
                    return;
                }
                fragmentTrace.f110692c.m117945a(name, instrumentClassName);
                C29306o c29306oMo117880a = fragmentTrace.mo117880a();
                String str = custPageName;
                if (str != null && c29306oMo117880a != null) {
                    c29306oMo117880a.f110701g = str;
                    custPageName = null;
                }
                if (c29306oMo117880a != null) {
                    C29279f c29279f = new C29279f(0, name, c29306oMo117880a);
                    if (!TextUtils.isEmpty(name)) {
                        storeFragmentPageData.put(name, c29279f);
                    }
                    if (!c29279f.m117763n()) {
                        Logger.debug(TAG, "add data in harvest data ");
                        C29111b.f109797a.m116826a(c29279f);
                        C29281h.m117773a(c29279f, C29258h.f110430b.m117732a());
                    }
                }
                NBSScreenRecordTimer.storeBitmapDelay(100L);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("fragmentSessionResumeEnd has an error : ", th2);
        }
    }

    public static ConcurrentHashMap<String, C29539g> getFragmentPageSpans() {
        return fragmentPageSpans;
    }

    public static void setUserVisibleHint(boolean z11, String str) {
        try {
            Logger.debug(TAG, "isVisible:" + z11 + ", fragmentInstanceName:" + str);
            if (C29705p.m119822v().m119886ak() && z11 && storeFragmentPageData.get(str) != null) {
                if (TextUtils.isEmpty(beforeFragmentInstanceName) || !beforeFragmentInstanceName.equals(str)) {
                    beforeFragmentInstanceName = str;
                    C29279f c29279f = new C29279f(storeFragmentPageData.get(str));
                    c29279f.m117755f().m117735b(C29252b.f110375a.m117550a(str));
                    C29279f.f110547a = c29279f.m117755f();
                    if (c29279f.m117763n()) {
                        return;
                    }
                    C29111b.f109797a.m116826a(c29279f);
                }
            }
        } catch (Throwable th2) {
            C29245h.m117475c("setUserVisibleHint has an error : ", th2);
        }
    }

    public static void fragmentOnCreateViewBegin(Object obj, Object obj2) {
        try {
            if (!C29705p.m119822v().m119886ak() || !C29374e.m118264d(obj)) {
                return;
            }
            String name = obj.getClass().getName();
            String instrumentClassName = getInstrumentClassName();
            Logger.debug(TAG, "onCreateViewBegin real class:" + name + ", instrument class:" + instrumentClassName);
            C29301j c29301j = new C29301j();
            c29301j.f110690a.m117945a(name, instrumentClassName);
            if (obj2 != null && (obj2 instanceof View)) {
                ((View) obj2).setTag(ConfigurationName.FRAGMENT_TAG, name);
            }
            c29301j.mo117883a(name, "#onCreateView", EnumC29308q.FRAGMENT_ONCREATEVIEW);
            fragmentTraces.put(name, c29301j);
            C29258h.f110430b.m117735b(C29252b.f110375a.m117550a(name));
            InterfaceC29242e interfaceC29242e = log;
            interfaceC29242e.mo117454a("NBSPageData.lastPageData sss: " + C29258h.f110430b.asJson());
            if (C29279f.f110547a != null) {
                interfaceC29242e.mo117454a("NBSPageData.lastPageData != null " + C29279f.f110547a.asJson());
                return;
            }
            interfaceC29242e.mo117454a("NBSPageData.lastPageData == null");
        } catch (Throwable th2) {
            C29245h.m117475c("fragmentOnCreateViewBegin has an error : ", th2);
        }
    }

    public static void fragmentOnCreateViewEnd(Object obj) {
        try {
            if (C29705p.m119822v().m119886ak() && C29374e.m118264d(obj)) {
                String name = obj.getClass().getName();
                String instrumentClassName = getInstrumentClassName();
                Logger.debug(TAG, "onCreateViewEnd real class:" + name + ", instrument class:" + instrumentClassName);
                C29301j fragmentTrace = getFragmentTrace(name);
                if (fragmentTrace == null) {
                    return;
                }
                fragmentTrace.f110690a.m117945a(name, instrumentClassName);
                fragmentTrace.mo117941b();
            }
        } catch (Throwable th2) {
            C29245h.m117475c("fragmentOnCreateViewEnd has an error : ", th2);
        }
    }

    public static void fragmentPause(Object obj) {
        try {
            if (Harvest.isUser_action_enabled()) {
                String name = obj.getClass().getName();
                Logger.debug(TAG, "fragmentSessionPause fragmentName:" + obj.getClass().getName());
                if (!TextUtils.isEmpty(name)) {
                    C29301j fragmentTrace = getFragmentTrace(name);
                    if (fragmentTrace != null) {
                        fragmentTrace.m117940a(false);
                    }
                    C29539g c29539g = fragmentPageSpans.get(name + obj.hashCode());
                    if (c29539g == null) {
                        return;
                    }
                    c29539g.m118807b(System.currentTimeMillis());
                    NBSApplicationStateMonitor.getPageSpanStack().add(c29539g);
                    fragmentPageSpans.remove(name + obj.hashCode());
                }
            }
        } catch (Throwable th2) {
            C29245h.m117475c("fragmentSessionPause has an error : ", th2);
        }
    }

    public static void fragmentResumeBegin(Object obj) {
        try {
            if (C29705p.m119822v().m119886ak() && C29374e.m118264d(obj)) {
                FragmentTrackHelper.trackFragmentResume(obj);
                String name = obj.getClass().getName();
                String instrumentClassName = getInstrumentClassName();
                Logger.debug(TAG, "resumeBegin real class:" + name + ", instrument class:" + instrumentClassName);
                C29301j fragmentTrace = getFragmentTrace(name);
                if (fragmentTrace == null) {
                    return;
                }
                fragmentTrace.f110692c.m117945a(name, instrumentClassName);
                fragmentTrace.mo117882a(name, EnumC29308q.FRAGMENT_ONRESUME);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("fragmentSessionResumeBegin has an error : ", th2);
        }
    }

    public static void fragmentStartBegin(Object obj) {
        try {
            if (C29705p.m119822v().m119883ah() && C29374e.m118264d(obj)) {
                String name = obj.getClass().getName();
                String instrumentClassName = getInstrumentClassName();
                Logger.debug(TAG, "startBegin real class:" + name + ", instrument class:" + instrumentClassName);
                if (!TextUtils.isEmpty(name)) {
                    if (C29705p.m119822v().m119886ak()) {
                        C29301j fragmentTrace = getFragmentTrace(name);
                        if (fragmentTrace != null) {
                            fragmentTrace.f110691b.m117945a(name, instrumentClassName);
                            fragmentTrace.mo117942b(name, EnumC29308q.FRAGMENT_ONSTART);
                        } else {
                            return;
                        }
                    }
                    if (!Harvest.isUser_action_enabled()) {
                        return;
                    }
                    C29539g c29539g = new C29539g();
                    c29539g.m118804a(System.currentTimeMillis());
                    c29539g.m118805a(name);
                    fragmentPageSpans.put(name + obj.hashCode(), c29539g);
                }
            }
        } catch (Throwable th2) {
            C29245h.m117475c("fragmentSessionStarted has an error : ", th2);
        }
    }

    public static void fragmentStartEnd(Object obj) {
        try {
            if (C29705p.m119822v().m119886ak() && C29374e.m118264d(obj)) {
                String name = obj.getClass().getName();
                String instrumentClassName = getInstrumentClassName();
                Logger.debug(TAG, "startEnd real class:" + name + ", instrument class:" + instrumentClassName);
                C29301j fragmentTrace = getFragmentTrace(name);
                if (fragmentTrace == null) {
                    return;
                }
                fragmentTrace.f110691b.m117945a(name, instrumentClassName);
                fragmentTrace.mo117943c();
            }
        } catch (Throwable th2) {
            C29245h.m117475c("fragmentStartEnd has an error : ", th2);
        }
    }

    private static C29301j getFragmentTrace(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (C29301j) fragmentTraces.get(str);
    }
}
