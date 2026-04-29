package com.bumptech.glide.manager;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.C5404d;
import com.bumptech.glide.C5410f;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.resource.bitmap.C5506b0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p058c4.C3114l;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5564r implements Handler.Callback {

    /* renamed from: l */
    @VisibleForTesting
    public static final String f16388l = "com.bumptech.glide.manager";

    /* renamed from: m */
    public static final String f16389m = "RMRetriever";

    /* renamed from: n */
    public static final int f16390n = 1;

    /* renamed from: o */
    public static final int f16391o = 1;

    /* renamed from: p */
    public static final int f16392p = 2;

    /* renamed from: q */
    public static final String f16393q = "key";

    /* renamed from: r */
    public static final b f16394r = new a();

    /* renamed from: a */
    public volatile ComponentCallbacks2C5415k f16395a;

    /* renamed from: d */
    public final Handler f16398d;

    /* renamed from: e */
    public final b f16399e;

    /* renamed from: f */
    public final C5410f f16400f;

    /* renamed from: j */
    public final InterfaceC5557k f16404j;

    /* renamed from: k */
    public final C5560n f16405k;

    /* renamed from: b */
    @VisibleForTesting
    public final Map<FragmentManager, FragmentC5562p> f16396b = new HashMap();

    /* renamed from: c */
    @VisibleForTesting
    public final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f16397c = new HashMap();

    /* renamed from: g */
    public final ArrayMap<View, Fragment> f16401g = new ArrayMap<>();

    /* renamed from: h */
    public final ArrayMap<View, android.app.Fragment> f16402h = new ArrayMap<>();

    /* renamed from: i */
    public final Bundle f16403i = new Bundle();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.r$a */
    public class a implements b {
        @Override // com.bumptech.glide.manager.C5564r.b
        @NonNull
        /* renamed from: a */
        public ComponentCallbacks2C5415k mo17347a(@NonNull ComponentCallbacks2C5403c componentCallbacks2C5403c, @NonNull InterfaceC5558l interfaceC5558l, @NonNull InterfaceC5565s interfaceC5565s, @NonNull Context context) {
            return new ComponentCallbacks2C5415k(componentCallbacks2C5403c, interfaceC5558l, interfaceC5565s, context);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.r$b */
    public interface b {
        @NonNull
        /* renamed from: a */
        ComponentCallbacks2C5415k mo17347a(@NonNull ComponentCallbacks2C5403c componentCallbacks2C5403c, @NonNull InterfaceC5558l interfaceC5558l, @NonNull InterfaceC5565s interfaceC5565s, @NonNull Context context);
    }

    @Deprecated
    /* renamed from: e */
    public final void m18181e(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> arrayMap) {
        android.app.Fragment fragment;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            this.f16403i.putInt("key", i11);
            try {
                fragment = fragmentManager.getFragment(this.f16403i, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                m18180d(fragment.getChildFragmentManager(), arrayMap);
            }
            i11 = i12;
        }
    }

    @NonNull
    /* renamed from: s */
    public SupportRequestManagerFragment m18194s(androidx.fragment.app.FragmentManager fragmentManager) {
        return m18195t(fragmentManager, null);
    }

    /* renamed from: b */
    public static InterfaceC5557k m18176b(C5410f c5410f) {
        return (C5506b0.f16212i && C5506b0.f16211h) ? c5410f.m17486b(C5404d.h.class) ? new ComponentCallbacks2C5555i() : new C5556j() : new C5553g();
    }

    @Nullable
    /* renamed from: c */
    public static Activity m18177c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m18177c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: f */
    public static void m18178f(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m18178f(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: d */
    public final void m18180d(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> arrayMap) {
        if (Build.VERSION.SDK_INT < 26) {
            m18181e(fragmentManager, arrayMap);
            return;
        }
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                m18180d(fragment.getChildFragmentManager(), arrayMap);
            }
        }
    }

    @Nullable
    @Deprecated
    /* renamed from: g */
    public final android.app.Fragment m18182g(@NonNull View view, @NonNull Activity activity) {
        this.f16402h.clear();
        m18180d(activity.getFragmentManager(), this.f16402h);
        View viewFindViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f16402h.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f16402h.clear();
        return fragment;
    }

    @Nullable
    /* renamed from: h */
    public final Fragment m18183h(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.f16401g.clear();
        m18178f(fragmentActivity.getSupportFragmentManager().getFragments(), this.f16401g);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f16401g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f16401g.clear();
        return fragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        FragmentManager fragmentManager;
        FragmentManager fragmentManager2;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = message.arg1 == 1;
        int i11 = message.what;
        Object objRemove = null;
        if (i11 == 1) {
            FragmentManager fragmentManager3 = (FragmentManager) message.obj;
            if (m18198x(fragmentManager3, z13)) {
                objRemove = this.f16396b.remove(fragmentManager3);
                fragmentManager = fragmentManager3;
            }
            z12 = true;
            fragmentManager2 = fragmentManager;
        } else if (i11 != 2) {
            fragmentManager2 = null;
            z11 = false;
        } else {
            androidx.fragment.app.FragmentManager fragmentManager4 = (androidx.fragment.app.FragmentManager) message.obj;
            if (m18199y(fragmentManager4, z13)) {
                objRemove = this.f16397c.remove(fragmentManager4);
                fragmentManager = fragmentManager4;
            } else {
                fragmentManager = null;
                z11 = false;
            }
            z12 = true;
            fragmentManager2 = fragmentManager;
        }
        if (Log.isLoggable(f16389m, 5) && z11 && objRemove == null) {
            Log.w(f16389m, "Failed to remove expected request manager fragment, manager: " + fragmentManager2);
        }
        return z12;
    }

    @NonNull
    /* renamed from: l */
    public ComponentCallbacks2C5415k m18187l(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (C3116n.m5104u() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m18190o((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return m18185j((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m18187l(contextWrapper.getBaseContext());
                }
            }
        }
        return m18191p(context);
    }

    @NonNull
    /* renamed from: p */
    public final ComponentCallbacks2C5415k m18191p(@NonNull Context context) {
        if (this.f16395a == null) {
            synchronized (this) {
                try {
                    if (this.f16395a == null) {
                        this.f16395a = this.f16399e.mo17347a(ComponentCallbacks2C5403c.m17360e(context.getApplicationContext()), new C5548b(), new C5554h(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f16395a;
    }

    @NonNull
    /* renamed from: r */
    public final FragmentC5562p m18193r(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment) {
        FragmentC5562p fragmentC5562p = this.f16396b.get(fragmentManager);
        if (fragmentC5562p != null) {
            return fragmentC5562p;
        }
        FragmentC5562p fragmentC5562p2 = (FragmentC5562p) fragmentManager.findFragmentByTag(f16388l);
        if (fragmentC5562p2 != null) {
            return fragmentC5562p2;
        }
        FragmentC5562p fragmentC5562p3 = new FragmentC5562p();
        fragmentC5562p3.m18171j(fragment);
        this.f16396b.put(fragmentManager, fragmentC5562p3);
        fragmentManager.beginTransaction().add(fragmentC5562p3, f16388l).commitAllowingStateLoss();
        this.f16398d.obtainMessage(1, fragmentManager).sendToTarget();
        return fragmentC5562p3;
    }

    @NonNull
    /* renamed from: t */
    public final SupportRequestManagerFragment m18195t(@NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f16397c.get(fragmentManager);
        if (supportRequestManagerFragment != null) {
            return supportRequestManagerFragment;
        }
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(f16388l);
        if (supportRequestManagerFragment2 != null) {
            return supportRequestManagerFragment2;
        }
        SupportRequestManagerFragment supportRequestManagerFragment3 = new SupportRequestManagerFragment();
        supportRequestManagerFragment3.m18148s9(fragment);
        this.f16397c.put(fragmentManager, supportRequestManagerFragment3);
        fragmentManager.beginTransaction().add(supportRequestManagerFragment3, f16388l).commitAllowingStateLoss();
        this.f16398d.obtainMessage(2, fragmentManager).sendToTarget();
        return supportRequestManagerFragment3;
    }

    /* renamed from: w */
    public final boolean m18197w() {
        return this.f16400f.m17486b(C5404d.g.class);
    }

    /* renamed from: x */
    public final boolean m18198x(FragmentManager fragmentManager, boolean z11) {
        FragmentC5562p fragmentC5562p = this.f16396b.get(fragmentManager);
        FragmentC5562p fragmentC5562p2 = (FragmentC5562p) fragmentManager.findFragmentByTag(f16388l);
        if (fragmentC5562p2 == fragmentC5562p) {
            return true;
        }
        if (fragmentC5562p2 != null && fragmentC5562p2.m18166e() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + fragmentC5562p2 + " New: " + fragmentC5562p);
        }
        if (z11 || fragmentManager.isDestroyed()) {
            if (Log.isLoggable(f16389m, 5)) {
                if (fragmentManager.isDestroyed()) {
                    Log.w(f16389m, "Parent was destroyed before our Fragment could be added");
                } else {
                    Log.w(f16389m, "Tried adding Fragment twice and failed twice, giving up!");
                }
            }
            fragmentC5562p.m18164c().m18152c();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(fragmentC5562p, f16388l);
        if (fragmentC5562p2 != null) {
            fragmentTransactionAdd.remove(fragmentC5562p2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.f16398d.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable(f16389m, 3)) {
            Log.d(f16389m, "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    /* renamed from: y */
    public final boolean m18199y(androidx.fragment.app.FragmentManager fragmentManager, boolean z11) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f16397c.get(fragmentManager);
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(f16388l);
        if (supportRequestManagerFragment2 == supportRequestManagerFragment) {
            return true;
        }
        if (supportRequestManagerFragment2 != null && supportRequestManagerFragment2.m18143m9() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + supportRequestManagerFragment2 + " New: " + supportRequestManagerFragment);
        }
        if (z11 || fragmentManager.isDestroyed()) {
            if (fragmentManager.isDestroyed()) {
                if (Log.isLoggable(f16389m, 5)) {
                    Log.w(f16389m, "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable(f16389m, 6)) {
                Log.e(f16389m, "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            supportRequestManagerFragment.m18141k9().m18152c();
            return true;
        }
        androidx.fragment.app.FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(supportRequestManagerFragment, f16388l);
        if (supportRequestManagerFragment2 != null) {
            fragmentTransactionAdd.remove(supportRequestManagerFragment2);
        }
        fragmentTransactionAdd.commitNowAllowingStateLoss();
        this.f16398d.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable(f16389m, 3)) {
            Log.d(f16389m, "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    public C5564r(@Nullable b bVar, C5410f c5410f) {
        bVar = bVar == null ? f16394r : bVar;
        this.f16399e = bVar;
        this.f16400f = c5410f;
        this.f16398d = new Handler(Looper.getMainLooper(), this);
        this.f16405k = new C5560n(bVar);
        this.f16404j = m18176b(c5410f);
    }

    @TargetApi(17)
    /* renamed from: a */
    public static void m18175a(@NonNull Activity activity) {
        if (!activity.isDestroyed()) {
        } else {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* renamed from: u */
    public static boolean m18179u(Context context) {
        Activity activityM18177c = m18177c(context);
        if (activityM18177c != null && activityM18177c.isFinishing()) {
            return false;
        }
        return true;
    }

    @NonNull
    @Deprecated
    /* renamed from: i */
    public final ComponentCallbacks2C5415k m18184i(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z11) {
        FragmentC5562p fragmentC5562pM18193r = m18193r(fragmentManager, fragment);
        ComponentCallbacks2C5415k componentCallbacks2C5415kM18166e = fragmentC5562pM18193r.m18166e();
        if (componentCallbacks2C5415kM18166e == null) {
            ComponentCallbacks2C5415k componentCallbacks2C5415kMo17347a = this.f16399e.mo17347a(ComponentCallbacks2C5403c.m17360e(context), fragmentC5562pM18193r.m18164c(), fragmentC5562pM18193r.m18167f(), context);
            if (z11) {
                componentCallbacks2C5415kMo17347a.onStart();
            }
            fragmentC5562pM18193r.m18172k(componentCallbacks2C5415kMo17347a);
            return componentCallbacks2C5415kMo17347a;
        }
        return componentCallbacks2C5415kM18166e;
    }

    @NonNull
    @Deprecated
    /* renamed from: j */
    public ComponentCallbacks2C5415k m18185j(@NonNull Activity activity) {
        if (C3116n.m5103t()) {
            return m18187l(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return m18190o((FragmentActivity) activity);
        }
        m18175a(activity);
        this.f16404j.mo18158a(activity);
        return m18184i(activity, activity.getFragmentManager(), null, m18179u(activity));
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    /* renamed from: k */
    public ComponentCallbacks2C5415k m18186k(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (!C3116n.m5103t()) {
                if (fragment.getActivity() != null) {
                    this.f16404j.mo18158a(fragment.getActivity());
                }
                return m18184i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
            }
            return m18187l(fragment.getActivity().getApplicationContext());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    @NonNull
    /* renamed from: m */
    public ComponentCallbacks2C5415k m18188m(@NonNull View view) {
        if (C3116n.m5103t()) {
            return m18187l(view.getContext().getApplicationContext());
        }
        C3114l.m5082d(view);
        C3114l.m5083e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityM18177c = m18177c(view.getContext());
        if (activityM18177c == null) {
            return m18187l(view.getContext().getApplicationContext());
        }
        if (activityM18177c instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityM18177c;
            Fragment fragmentM18183h = m18183h(view, fragmentActivity);
            if (fragmentM18183h != null) {
                return m18189n(fragmentM18183h);
            }
            return m18190o(fragmentActivity);
        }
        android.app.Fragment fragmentM18182g = m18182g(view, activityM18177c);
        if (fragmentM18182g == null) {
            return m18185j(activityM18177c);
        }
        return m18186k(fragmentM18182g);
    }

    @NonNull
    /* renamed from: n */
    public ComponentCallbacks2C5415k m18189n(@NonNull Fragment fragment) {
        C3114l.m5083e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C3116n.m5103t()) {
            return m18187l(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f16404j.mo18158a(fragment.getActivity());
        }
        androidx.fragment.app.FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        if (m18197w()) {
            return this.f16405k.m18160b(context, ComponentCallbacks2C5403c.m17360e(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
        }
        return m18196v(context, childFragmentManager, fragment, fragment.isVisible());
    }

    @NonNull
    /* renamed from: o */
    public ComponentCallbacks2C5415k m18190o(@NonNull FragmentActivity fragmentActivity) {
        if (C3116n.m5103t()) {
            return m18187l(fragmentActivity.getApplicationContext());
        }
        m18175a(fragmentActivity);
        this.f16404j.mo18158a(fragmentActivity);
        androidx.fragment.app.FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        boolean zM18179u = m18179u(fragmentActivity);
        if (m18197w()) {
            Context applicationContext = fragmentActivity.getApplicationContext();
            return this.f16405k.m18160b(applicationContext, ComponentCallbacks2C5403c.m17360e(applicationContext), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zM18179u);
        }
        return m18196v(fragmentActivity, supportFragmentManager, null, zM18179u);
    }

    @NonNull
    @Deprecated
    /* renamed from: q */
    public FragmentC5562p m18192q(Activity activity) {
        return m18193r(activity.getFragmentManager(), null);
    }

    @NonNull
    /* renamed from: v */
    public final ComponentCallbacks2C5415k m18196v(@NonNull Context context, @NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment, boolean z11) {
        SupportRequestManagerFragment supportRequestManagerFragmentM18195t = m18195t(fragmentManager, fragment);
        ComponentCallbacks2C5415k componentCallbacks2C5415kM18143m9 = supportRequestManagerFragmentM18195t.m18143m9();
        if (componentCallbacks2C5415kM18143m9 == null) {
            ComponentCallbacks2C5415k componentCallbacks2C5415kMo17347a = this.f16399e.mo17347a(ComponentCallbacks2C5403c.m17360e(context), supportRequestManagerFragmentM18195t.m18141k9(), supportRequestManagerFragmentM18195t.m18144n9(), context);
            if (z11) {
                componentCallbacks2C5415kMo17347a.onStart();
            }
            supportRequestManagerFragmentM18195t.m18149t9(componentCallbacks2C5415kMo17347a);
            return componentCallbacks2C5415kMo17347a;
        }
        return componentCallbacks2C5415kM18143m9;
    }
}
