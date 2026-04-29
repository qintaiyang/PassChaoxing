package com.networkbench.agent.impl.fragmentadapt;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.Spinner;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.session.screen.NBSMaskViewRect;
import com.networkbench.agent.impl.session.screen.NBSMaskViewType;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.fragmentadapt.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29375f implements InterfaceC29372c {

    /* renamed from: a */
    public static C29375f f110985a = new C29375f();

    /* renamed from: b */
    protected static final String f110986b = "NBSAgent.FragmentLifecycleCallbacks";

    /* renamed from: c */
    private static final int f110987c = 5;

    /* renamed from: d */
    private final Set<Object> f110988d = new C29377h();

    /* renamed from: e */
    private final Queue<WeakReference<Object>> f110989e = new LinkedList();

    /* renamed from: f */
    private boolean m118269f(Object obj) {
        if (obj == null) {
            Logger.debug(f110986b, "fragment is null,return");
            return false;
        }
        if ("com.bumptech.glide.manager.SupportRequestManagerFragment".equals(obj.getClass().getCanonicalName())) {
            Logger.debug(f110986b, "fragment is SupportRequestManagerFragment,return");
            return false;
        }
        if (this.f110988d.contains(obj)) {
            Logger.debug(f110986b, "pageFragment contains,return");
            return false;
        }
        if (C29374e.m118261a(obj)) {
            return true;
        }
        Logger.debug(f110986b, "fragment is not visible,return");
        return false;
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: a */
    public void mo118250a(Object obj) {
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: b */
    public void mo118253b(Object obj) {
    }

    /* renamed from: g */
    private void m118270g(Object obj) {
        if (obj == null) {
            return;
        }
        if (this.f110989e.size() > 5) {
            this.f110989e.remove();
        }
        this.f110989e.add(new WeakReference<>(obj));
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: a */
    public void mo118251a(Object obj, View view, Bundle bundle) {
        Window window;
        try {
            String name = obj.getClass().getName();
            view.setTag(C29104R.id.tingyun_tag_view_fragment_name, name);
            Logger.debug(f110986b, "onViewCreated:" + name);
            if (view instanceof ViewGroup) {
                m118267a(name, (ViewGroup) view);
                Logger.debug(f110986b, "traverseView end");
            }
            Activity activityM118240a = C29370a.m118240a(view.getContext());
            if (activityM118240a != null && (window = activityM118240a.getWindow()) != null) {
                window.getDecorView().getRootView().setTag(C29104R.id.tingyun_tag_view_fragment_name, "");
            }
            C29371b.m118249a(name, obj);
        } catch (Throwable th2) {
            Logger.error(f110986b, "onViewCreated", th2);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: b */
    public void mo118254b(Object obj, boolean z11) {
        try {
            if (obj == null) {
                Logger.debug(f110986b, "object is null");
                return;
            }
            Logger.debug(f110986b, "setUserVisibleHint:" + obj.getClass().getName() + ", isVisibleToUser" + z11);
            if (!z11) {
                this.f110988d.remove(obj);
                Logger.debug(f110986b, "fragment isVisibleToUser is false,return");
            } else if (m118269f(obj)) {
                this.f110988d.add(obj);
            }
        } catch (Throwable th2) {
            Logger.debug(f110986b, "setUserVisibleHint", th2);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: c */
    public void mo118255c(Object obj) {
        try {
            Logger.debug(f110986b, "onResume on FragmentViewScreenCallbacks:" + obj.getClass().getName() + ", obj:" + obj);
            if (m118269f(obj)) {
                this.f110988d.add(obj);
            }
            m118270g(obj);
        } catch (Throwable th2) {
            Logger.error(f110986b, "onResume", th2);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: d */
    public void mo118256d(Object obj) {
        try {
            Logger.debug(f110986b, "onPause on FragmentViewScreenCallbacks:" + obj.getClass().getName());
            this.f110988d.remove(obj);
        } catch (Throwable th2) {
            Logger.error(f110986b, "onPause", th2);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: a */
    public void mo118252a(Object obj, boolean z11) {
        try {
            if (obj == null) {
                Logger.debug(f110986b, "fragment is null,return");
                return;
            }
            Logger.debug(f110986b, "onHiddenChanged on FragmentViewScreenCallbacks:" + obj.getClass().getName() + ", hidden:" + z11);
            if (z11) {
                this.f110988d.remove(obj);
                Logger.debug(f110986b, "fragment hidden is true,return");
            } else if (m118269f(obj)) {
                this.f110988d.add(obj);
            }
        } catch (Throwable th2) {
            Logger.error(f110986b, "onHiddenChanged", th2);
        }
    }

    /* renamed from: a */
    private static void m118267a(String str, ViewGroup viewGroup) {
        try {
            if (!TextUtils.isEmpty(str) && viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setTag(C29104R.id.tingyun_tag_view_fragment_name, str);
                    if ((childAt instanceof ViewGroup) && !(childAt instanceof ListView) && !(childAt instanceof GridView) && !(childAt instanceof Spinner) && !(childAt instanceof RadioGroup)) {
                        m118267a(str, (ViewGroup) childAt);
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.error(f110986b, "traverseView error", th2);
        }
    }

    @Override // com.networkbench.agent.impl.fragmentadapt.InterfaceC29372c
    /* renamed from: e */
    public void mo118257e(Object obj) {
    }

    /* renamed from: a */
    public List<NBSMaskViewRect> m118271a(String str, Set<Class<?>> set) throws NullPointerException {
        Rect rectM118266f;
        Rect rectM118266f2;
        ArrayList arrayList = new ArrayList();
        if (!C29713x.m120074c(str)) {
            for (Object obj : this.f110988d) {
                if (obj != null) {
                    Logger.debug(f110986b, "getFragmentRect obj: " + obj.getClass().getName());
                    if (m118268a(obj, str, set) && (rectM118266f2 = C29374e.m118266f(obj)) != null) {
                        Logger.debug(f110986b, "mPageFragments find rect:" + rectM118266f2);
                        arrayList.add(new NBSMaskViewRect(rectM118266f2, NBSMaskViewType.FRAGMENT, obj.getClass().getName()));
                    }
                }
            }
            Iterator<WeakReference<Object>> it = this.f110989e.iterator();
            while (it.hasNext()) {
                Object obj2 = it.next().get();
                if (obj2 != null) {
                    Logger.debug(f110986b, "allResumeFragments obj: " + obj2.getClass().getName());
                    if (!this.f110988d.contains(obj2) && m118268a(obj2, str, set) && (rectM118266f = C29374e.m118266f(obj2)) != null) {
                        Logger.debug(f110986b, "allResumeFragments find rect:" + rectM118266f);
                        arrayList.add(new NBSMaskViewRect(rectM118266f, NBSMaskViewType.FRAGMENT, obj2.getClass().getName()));
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private boolean m118268a(Object obj, String str, Set<Class<?>> set) {
        if (obj == null) {
            return false;
        }
        if (str.contains(obj.getClass().getName())) {
            return true;
        }
        Iterator<Class<?>> it = set.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(obj)) {
                return true;
            }
        }
        return false;
    }
}
