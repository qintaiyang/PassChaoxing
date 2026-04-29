package com.chaoxing.mobile.study.home.mainpage2;

import androidx.annotation.StringRes;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageConfig;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageTab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageConfigManager {

    /* renamed from: a */
    public static final int f82455a = 256;

    /* renamed from: b */
    public static final int f82456b = 257;

    /* renamed from: c */
    public static final int f82457c = 258;

    /* renamed from: d */
    public static final int f82458d = 1;

    /* renamed from: e */
    public static final int f82459e = 2;

    /* renamed from: f */
    public static final int f82460f = 3;

    /* renamed from: g */
    public static MainPageConfig f82461g = m89108e();

    /* renamed from: h */
    public static int f82462h = 2;

    /* renamed from: i */
    public static InterfaceC22364a f82463i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager$a */
    public interface InterfaceC22364a {
        /* renamed from: a */
        void mo83586a(int mode);
    }

    /* renamed from: A */
    public static void m89101A() {
        f82462h = 2;
        f82461g = m89108e();
    }

    /* renamed from: B */
    public static void m89102B(MainPageConfig config) {
        if (config != null) {
            f82461g = config;
        } else {
            f82461g = m89108e();
        }
    }

    /* renamed from: C */
    public static void m89103C(LifecycleOwner owner, InterfaceC22364a onMainPageModeChangeListener) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || f82463i == onMainPageModeChangeListener) {
            return;
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    InterfaceC22364a unused = MainPageConfigManager.f82463i = null;
                }
            }
        });
        f82463i = onMainPageModeChangeListener;
    }

    /* renamed from: b */
    public static void m89105b(MainPageConfig config) {
        List<MainPageTab> list;
        if (config == null || (list = config.list) == null || list.isEmpty()) {
            return;
        }
        for (MainPageTab mainPageTab : config.list) {
            if (m89119p(mainPageTab)) {
                mainPageTab.setDisplay(0);
            }
        }
    }

    /* renamed from: c */
    public static MainPageTab m89106c(int display) {
        return new MainPageTab("showHp_huodong", m89118o(C8207R.string.string_home_tab_active), display);
    }

    /* renamed from: d */
    public static MainPageTab m89107d(int display) {
        return new MainPageTab("showHp_guanzhu", m89118o(C8207R.string.string_home_tab_attention), display);
    }

    /* renamed from: e */
    public static MainPageConfig m89108e() {
        MainPageConfig mainPageConfig = new MainPageConfig();
        mainPageConfig.showHp_model = 3;
        mainPageConfig.showMicroServiceHp = 0;
        mainPageConfig.showHp_changyong = 1;
        mainPageConfig.showHp_faxian = 0;
        mainPageConfig.showHp_guanzhu = 0;
        mainPageConfig.showHp_huodong = 0;
        mainPageConfig.showHp_weidushu = 0;
        mainPageConfig.showHp_zhishipin = 0;
        mainPageConfig.showHp_zhizhen = 1;
        mainPageConfig.list = m89109f(mainPageConfig);
        return mainPageConfig;
    }

    /* renamed from: f */
    public static List<MainPageTab> m89109f(MainPageConfig config) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m89114k(config.showHp_changyong));
        arrayList.add(m89110g(config.showHp_faxian));
        arrayList.add(m89112i(config.showMicroServiceHp));
        arrayList.add(m89107d(config.showHp_guanzhu));
        arrayList.add(m89106c(config.showHp_huodong));
        arrayList.add(m89111h(config.showHp_weidushu));
        arrayList.add(m89115l(config.showHp_zhishipin));
        return arrayList;
    }

    /* renamed from: g */
    public static MainPageTab m89110g(int display) {
        return new MainPageTab("showHp_faxian", m89118o(C8207R.string.string_home_tab_find), display);
    }

    /* renamed from: h */
    public static MainPageTab m89111h(int display) {
        return new MainPageTab("showHp_weidushu", m89118o(C8207R.string.string_home_tab_micro_read), display);
    }

    /* renamed from: i */
    public static MainPageTab m89112i(int display) {
        return new MainPageTab("showMicroServiceHp", m89118o(C8207R.string.string_home_tab_main), display);
    }

    /* renamed from: j */
    public static MainPageTab m89113j() {
        return new MainPageTab("showHp_recommend_temp", "校园补给站", 1);
    }

    /* renamed from: k */
    public static MainPageTab m89114k(int display) {
        return new MainPageTab("showHp_changyong", m89118o(C8207R.string.string_home_tab_record), display);
    }

    /* renamed from: l */
    public static MainPageTab m89115l(int display) {
        return new MainPageTab("showHp_zhishipin", m89118o(C8207R.string.string_home_tab_zhi_video), display);
    }

    /* renamed from: m */
    public static MainPageConfig m89116m() {
        if (f82461g == null) {
            f82461g = m89108e();
        }
        List<MainPageTab> list = f82461g.list;
        if (list == null || list.isEmpty()) {
            MainPageConfig mainPageConfig = f82461g;
            mainPageConfig.list = m89109f(mainPageConfig);
        }
        m89105b(f82461g);
        return f82461g;
    }

    /* renamed from: n */
    public static int m89117n() {
        return f82462h;
    }

    /* renamed from: p */
    public static boolean m89119p(MainPageTab tab) {
        return tab != null && "showHp_huodong".equals(tab.getKey());
    }

    /* renamed from: q */
    public static boolean m89120q(MainPageTab tab) {
        return tab != null && "showHp_guanzhu".equals(tab.getKey());
    }

    /* renamed from: r */
    public static boolean m89121r(MainPageTab tab) {
        return tab != null && "showHp_faxian".equals(tab.getKey());
    }

    /* renamed from: t */
    public static boolean m89123t(MainPageTab tab) {
        return tab != null && "showHp_weidushu".equals(tab.getKey());
    }

    /* renamed from: u */
    public static boolean m89124u(MainPageTab tab) {
        return tab != null && "showMicroServiceHp".equals(tab.getKey());
    }

    /* renamed from: v */
    public static boolean m89125v(MainPageTab tab) {
        return tab != null && "showHp_recommend_temp".equals(tab.getKey());
    }

    /* renamed from: w */
    public static boolean m89126w(MainPageTab tab) {
        return tab != null && "showHp_changyong".equals(tab.getKey());
    }

    /* renamed from: y */
    public static boolean m89128y(MainPageTab tab) {
        return tab != null && "showHp_zhishipin".equals(tab.getKey());
    }

    /* renamed from: z */
    public static void m89129z(int mode) {
        if (mode != f82462h) {
            f82462h = mode;
            InterfaceC22364a interfaceC22364a = f82463i;
            if (interfaceC22364a != null) {
                interfaceC22364a.mo83586a(mode);
            }
        }
    }

    /* renamed from: o */
    public static String m89118o(@StringRes int resId) {
        return C8104e.m30969l().m30979m().getString(resId);
    }

    /* renamed from: s */
    public static int m89122s(MainPageConfig oldConfig) {
        MainPageConfig mainPageConfigM89116m = m89116m();
        if (mainPageConfigM89116m == null) {
            return 256;
        }
        if (oldConfig == null) {
            return 257;
        }
        List<MainPageTab> list = mainPageConfigM89116m.list;
        List<MainPageTab> list2 = oldConfig.list;
        if (list == null || list2 == null || list.size() != list2.size()) {
            return 257;
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            MainPageTab mainPageTab = list.get(i11);
            if (mainPageTab.getDisplay() == 1 || m89124u(mainPageTab)) {
                sb2.append(mainPageTab.getKey());
                sb3.append(mainPageTab.getName());
            }
            MainPageTab mainPageTab2 = list2.get(i11);
            if (mainPageTab2.getDisplay() == 1 || m89124u(mainPageTab2)) {
                sb4.append(mainPageTab2.getKey());
                sb5.append(mainPageTab2.getName());
            }
        }
        if (!sb2.toString().equals(sb4.toString())) {
            return 257;
        }
        if (sb3.toString().equals(sb5.toString())) {
            return 256;
        }
        return 258;
    }

    /* renamed from: x */
    public static boolean m89127x() {
        MainPageConfig mainPageConfigM89116m = m89116m();
        if (mainPageConfigM89116m == null || mainPageConfigM89116m.list == null) {
            return true;
        }
        for (MainPageTab mainPageTab : new ArrayList(mainPageConfigM89116m.list)) {
            if (!m89124u(mainPageTab) && !m89119p(mainPageTab) && mainPageTab.getDisplay() == 1) {
                return true;
            }
        }
        return false;
    }
}
