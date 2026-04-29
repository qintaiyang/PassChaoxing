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
import com.bumptech.glide.C4878d;
import com.bumptech.glide.C4884f;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import com.bumptech.glide.load.resource.bitmap.C4980b0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p028c4.C2669l;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5038r implements Handler.Callback {

    /* renamed from: l */
    @VisibleForTesting
    public static final String f14661l = "com.bumptech.glide.manager";

    /* renamed from: m */
    public static final String f14662m = "RMRetriever";

    /* renamed from: n */
    public static final int f14663n = 1;

    /* renamed from: o */
    public static final int f14664o = 1;

    /* renamed from: p */
    public static final int f14665p = 2;

    /* renamed from: q */
    public static final String f14666q = "key";

    /* renamed from: r */
    public static final b f14667r = new a();

    /* renamed from: a */
    public volatile ComponentCallbacks2C4889k f14668a;

    /* renamed from: d */
    public final Handler f14671d;

    /* renamed from: e */
    public final b f14672e;

    /* renamed from: f */
    public final C4884f f14673f;

    /* renamed from: j */
    public final InterfaceC5031k f14677j;

    /* renamed from: k */
    public final C5034n f14678k;

    /* renamed from: b */
    @VisibleForTesting
    public final Map<FragmentManager, FragmentC5036p> f14669b = new HashMap();

    /* renamed from: c */
    @VisibleForTesting
    public final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f14670c = new HashMap();

    /* renamed from: g */
    public final ArrayMap<View, Fragment> f14674g = new ArrayMap<>();

    /* renamed from: h */
    public final ArrayMap<View, android.app.Fragment> f14675h = new ArrayMap<>();

    /* renamed from: i */
    public final Bundle f14676i = new Bundle();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.r$a */
    public class a implements b {
        @Override // com.bumptech.glide.manager.C5038r.b
        @NonNull
        /* renamed from: a */
        public ComponentCallbacks2C4889k mo14077a(@NonNull ComponentCallbacks2C4877c componentCallbacks2C4877c, @NonNull InterfaceC5032l interfaceC5032l, @NonNull InterfaceC5039s interfaceC5039s, @NonNull Context context) {
            return new ComponentCallbacks2C4889k(componentCallbacks2C4877c, interfaceC5032l, interfaceC5039s, context);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.r$b */
    public interface b {
        @NonNull
        /* renamed from: a */
        ComponentCallbacks2C4889k mo14077a(@NonNull ComponentCallbacks2C4877c componentCallbacks2C4877c, @NonNull InterfaceC5032l interfaceC5032l, @NonNull InterfaceC5039s interfaceC5039s, @NonNull Context context);
    }

    @Deprecated
    /* renamed from: e */
    public final void m14911e(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> arrayMap) {
        android.app.Fragment fragment;
        int i9 = 0;
        while (true) {
            int i10 = i9 + 1;
            this.f14676i.putInt("key", i9);
            try {
                fragment = fragmentManager.getFragment(this.f14676i, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                m14910d(fragment.getChildFragmentManager(), arrayMap);
            }
            i9 = i10;
        }
    }

    @NonNull
    /* renamed from: s */
    public SupportRequestManagerFragment m14924s(androidx.fragment.app.FragmentManager fragmentManager) {
        return m14925t(fragmentManager, null);
    }

    /* renamed from: b */
    public static InterfaceC5031k m14906b(C4884f c4884f) {
        return (C4980b0.f14485i && C4980b0.f14484h) ? c4884f.m14216b(C4878d.h.class) ? new ComponentCallbacks2C5029i() : new C5030j() : new C5027g();
    }

    @Nullable
    /* renamed from: c */
    public static Activity m14907c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m14907c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: f */
    public static void m14908f(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m14908f(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    @TargetApi(26)
    @Deprecated
    /* renamed from: d */
    public final void m14910d(@NonNull FragmentManager fragmentManager, @NonNull ArrayMap<View, android.app.Fragment> arrayMap) {
        if (Build.VERSION.SDK_INT < 26) {
            m14911e(fragmentManager, arrayMap);
            return;
        }
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                m14910d(fragment.getChildFragmentManager(), arrayMap);
            }
        }
    }

    @Nullable
    @Deprecated
    /* renamed from: g */
    public final android.app.Fragment m14912g(@NonNull View view, @NonNull Activity activity) {
        this.f14675h.clear();
        m14910d(activity.getFragmentManager(), this.f14675h);
        View viewFindViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f14675h.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14675h.clear();
        return fragment;
    }

    @Nullable
    /* renamed from: h */
    public final Fragment m14913h(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.f14674g.clear();
        m14908f(fragmentActivity.getSupportFragmentManager().getFragments(), this.f14674g);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f14674g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f14674g.clear();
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
        boolean z9 = true;
        boolean z10 = false;
        boolean z11 = message.arg1 == 1;
        int i9 = message.what;
        Object objRemove = null;
        if (i9 == 1) {
            FragmentManager fragmentManager3 = (FragmentManager) message.obj;
            if (m14928x(fragmentManager3, z11)) {
                objRemove = this.f14669b.remove(fragmentManager3);
                fragmentManager = fragmentManager3;
            }
            z10 = true;
            fragmentManager2 = fragmentManager;
        } else if (i9 != 2) {
            fragmentManager2 = null;
            z9 = false;
        } else {
            androidx.fragment.app.FragmentManager fragmentManager4 = (androidx.fragment.app.FragmentManager) message.obj;
            if (m14929y(fragmentManager4, z11)) {
                objRemove = this.f14670c.remove(fragmentManager4);
                fragmentManager = fragmentManager4;
            } else {
                fragmentManager = null;
                z9 = false;
            }
            z10 = true;
            fragmentManager2 = fragmentManager;
        }
        if (Log.isLoggable(f14662m, 5) && z9 && objRemove == null) {
            Log.w(f14662m, "Failed to remove expected request manager fragment, manager: " + fragmentManager2);
        }
        return z10;
    }

    @NonNull
    /* renamed from: l */
    public ComponentCallbacks2C4889k m14917l(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (C2671n.m2173u() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m14920o((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return m14915j((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m14917l(contextWrapper.getBaseContext());
                }
            }
        }
        return m14921p(context);
    }

    @NonNull
    /* renamed from: p */
    public final ComponentCallbacks2C4889k m14921p(@NonNull Context context) {
        if (this.f14668a == null) {
            synchronized (this) {
                try {
                    if (this.f14668a == null) {
                        this.f14668a = this.f14672e.mo14077a(ComponentCallbacks2C4877c.m14090e(context.getApplicationContext()), new C5022b(), new C5028h(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f14668a;
    }

    @NonNull
    /* renamed from: r */
    public final FragmentC5036p m14923r(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment) {
        FragmentC5036p fragmentC5036p = this.f14669b.get(fragmentManager);
        if (fragmentC5036p != null) {
            return fragmentC5036p;
        }
        FragmentC5036p fragmentC5036p2 = (FragmentC5036p) fragmentManager.findFragmentByTag(f14661l);
        if (fragmentC5036p2 != null) {
            return fragmentC5036p2;
        }
        FragmentC5036p fragmentC5036p3 = new FragmentC5036p();
        fragmentC5036p3.m14901j(fragment);
        this.f14669b.put(fragmentManager, fragmentC5036p3);
        fragmentManager.beginTransaction().add(fragmentC5036p3, f14661l).commitAllowingStateLoss();
        this.f14671d.obtainMessage(1, fragmentManager).sendToTarget();
        return fragmentC5036p3;
    }

    @NonNull
    /* renamed from: t */
    public final SupportRequestManagerFragment m14925t(@NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14670c.get(fragmentManager);
        if (supportRequestManagerFragment != null) {
            return supportRequestManagerFragment;
        }
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(f14661l);
        if (supportRequestManagerFragment2 != null) {
            return supportRequestManagerFragment2;
        }
        SupportRequestManagerFragment supportRequestManagerFragment3 = new SupportRequestManagerFragment();
        supportRequestManagerFragment3.m14878s9(fragment);
        this.f14670c.put(fragmentManager, supportRequestManagerFragment3);
        fragmentManager.beginTransaction().add(supportRequestManagerFragment3, f14661l).commitAllowingStateLoss();
        this.f14671d.obtainMessage(2, fragmentManager).sendToTarget();
        return supportRequestManagerFragment3;
    }

    /* renamed from: w */
    public final boolean m14927w() {
        return this.f14673f.m14216b(C4878d.g.class);
    }

    /* renamed from: x */
    public final boolean m14928x(FragmentManager fragmentManager, boolean z9) {
        FragmentC5036p fragmentC5036p = this.f14669b.get(fragmentManager);
        FragmentC5036p fragmentC5036p2 = (FragmentC5036p) fragmentManager.findFragmentByTag(f14661l);
        if (fragmentC5036p2 == fragmentC5036p) {
            return true;
        }
        if (fragmentC5036p2 != null && fragmentC5036p2.m14896e() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + fragmentC5036p2 + " New: " + fragmentC5036p);
        }
        if (z9 || fragmentManager.isDestroyed()) {
            if (Log.isLoggable(f14662m, 5)) {
                if (fragmentManager.isDestroyed()) {
                    Log.w(f14662m, "Parent was destroyed before our Fragment could be added");
                } else {
                    Log.w(f14662m, "Tried adding Fragment twice and failed twice, giving up!");
                }
            }
            fragmentC5036p.m14894c().m14882c();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(fragmentC5036p, f14661l);
        if (fragmentC5036p2 != null) {
            fragmentTransactionAdd.remove(fragmentC5036p2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.f14671d.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable(f14662m, 3)) {
            Log.d(f14662m, "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    /* renamed from: y */
    public final boolean m14929y(androidx.fragment.app.FragmentManager fragmentManager, boolean z9) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f14670c.get(fragmentManager);
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(f14661l);
        if (supportRequestManagerFragment2 == supportRequestManagerFragment) {
            return true;
        }
        if (supportRequestManagerFragment2 != null && supportRequestManagerFragment2.m14873m9() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + supportRequestManagerFragment2 + " New: " + supportRequestManagerFragment);
        }
        if (z9 || fragmentManager.isDestroyed()) {
            if (fragmentManager.isDestroyed()) {
                if (Log.isLoggable(f14662m, 5)) {
                    Log.w(f14662m, "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable(f14662m, 6)) {
                Log.e(f14662m, "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            supportRequestManagerFragment.m14871k9().m14882c();
            return true;
        }
        androidx.fragment.app.FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(supportRequestManagerFragment, f14661l);
        if (supportRequestManagerFragment2 != null) {
            fragmentTransactionAdd.remove(supportRequestManagerFragment2);
        }
        fragmentTransactionAdd.commitNowAllowingStateLoss();
        this.f14671d.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable(f14662m, 3)) {
            Log.d(f14662m, "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    public C5038r(@Nullable b bVar, C4884f c4884f) {
        bVar = bVar == null ? f14667r : bVar;
        this.f14672e = bVar;
        this.f14673f = c4884f;
        this.f14671d = new Handler(Looper.getMainLooper(), this);
        this.f14678k = new C5034n(bVar);
        this.f14677j = m14906b(c4884f);
    }

    @TargetApi(17)
    /* renamed from: a */
    public static void m14905a(@NonNull Activity activity) {
        if (!activity.isDestroyed()) {
        } else {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* renamed from: u */
    public static boolean m14909u(Context context) {
        Activity activityM14907c = m14907c(context);
        if (activityM14907c != null && activityM14907c.isFinishing()) {
            return false;
        }
        return true;
    }

    @NonNull
    @Deprecated
    /* renamed from: i */
    public final ComponentCallbacks2C4889k m14914i(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z9) {
        FragmentC5036p fragmentC5036pM14923r = m14923r(fragmentManager, fragment);
        ComponentCallbacks2C4889k componentCallbacks2C4889kM14896e = fragmentC5036pM14923r.m14896e();
        if (componentCallbacks2C4889kM14896e == null) {
            ComponentCallbacks2C4889k componentCallbacks2C4889kMo14077a = this.f14672e.mo14077a(ComponentCallbacks2C4877c.m14090e(context), fragmentC5036pM14923r.m14894c(), fragmentC5036pM14923r.m14897f(), context);
            if (z9) {
                componentCallbacks2C4889kMo14077a.onStart();
            }
            fragmentC5036pM14923r.m14902k(componentCallbacks2C4889kMo14077a);
            return componentCallbacks2C4889kMo14077a;
        }
        return componentCallbacks2C4889kM14896e;
    }

    @NonNull
    @Deprecated
    /* renamed from: j */
    public ComponentCallbacks2C4889k m14915j(@NonNull Activity activity) {
        if (C2671n.m2172t()) {
            return m14917l(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return m14920o((FragmentActivity) activity);
        }
        m14905a(activity);
        this.f14677j.mo14888a(activity);
        return m14914i(activity, activity.getFragmentManager(), null, m14909u(activity));
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    /* renamed from: k */
    public ComponentCallbacks2C4889k m14916k(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (!C2671n.m2172t()) {
                if (fragment.getActivity() != null) {
                    this.f14677j.mo14888a(fragment.getActivity());
                }
                return m14914i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
            }
            return m14917l(fragment.getActivity().getApplicationContext());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    @NonNull
    /* renamed from: m */
    public ComponentCallbacks2C4889k m14918m(@NonNull View view) {
        if (C2671n.m2172t()) {
            return m14917l(view.getContext().getApplicationContext());
        }
        C2669l.m2151d(view);
        C2669l.m2152e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityM14907c = m14907c(view.getContext());
        if (activityM14907c == null) {
            return m14917l(view.getContext().getApplicationContext());
        }
        if (activityM14907c instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityM14907c;
            Fragment fragmentM14913h = m14913h(view, fragmentActivity);
            if (fragmentM14913h != null) {
                return m14919n(fragmentM14913h);
            }
            return m14920o(fragmentActivity);
        }
        android.app.Fragment fragmentM14912g = m14912g(view, activityM14907c);
        if (fragmentM14912g == null) {
            return m14915j(activityM14907c);
        }
        return m14916k(fragmentM14912g);
    }

    @NonNull
    /* renamed from: n */
    public ComponentCallbacks2C4889k m14919n(@NonNull Fragment fragment) {
        C2669l.m2152e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C2671n.m2172t()) {
            return m14917l(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f14677j.mo14888a(fragment.getActivity());
        }
        androidx.fragment.app.FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        if (m14927w()) {
            return this.f14678k.m14890b(context, ComponentCallbacks2C4877c.m14090e(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
        }
        return m14926v(context, childFragmentManager, fragment, fragment.isVisible());
    }

    @NonNull
    /* renamed from: o */
    public ComponentCallbacks2C4889k m14920o(@NonNull FragmentActivity fragmentActivity) {
        if (C2671n.m2172t()) {
            return m14917l(fragmentActivity.getApplicationContext());
        }
        m14905a(fragmentActivity);
        this.f14677j.mo14888a(fragmentActivity);
        androidx.fragment.app.FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        boolean zM14909u = m14909u(fragmentActivity);
        if (m14927w()) {
            Context applicationContext = fragmentActivity.getApplicationContext();
            return this.f14678k.m14890b(applicationContext, ComponentCallbacks2C4877c.m14090e(applicationContext), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zM14909u);
        }
        return m14926v(fragmentActivity, supportFragmentManager, null, zM14909u);
    }

    @NonNull
    @Deprecated
    /* renamed from: q */
    public FragmentC5036p m14922q(Activity activity) {
        return m14923r(activity.getFragmentManager(), null);
    }

    @NonNull
    /* renamed from: v */
    public final ComponentCallbacks2C4889k m14926v(@NonNull Context context, @NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment, boolean z9) {
        SupportRequestManagerFragment supportRequestManagerFragmentM14925t = m14925t(fragmentManager, fragment);
        ComponentCallbacks2C4889k componentCallbacks2C4889kM14873m9 = supportRequestManagerFragmentM14925t.m14873m9();
        if (componentCallbacks2C4889kM14873m9 == null) {
            ComponentCallbacks2C4889k componentCallbacks2C4889kMo14077a = this.f14672e.mo14077a(ComponentCallbacks2C4877c.m14090e(context), supportRequestManagerFragmentM14925t.m14871k9(), supportRequestManagerFragmentM14925t.m14874n9(), context);
            if (z9) {
                componentCallbacks2C4889kMo14077a.onStart();
            }
            supportRequestManagerFragmentM14925t.m14879t9(componentCallbacks2C4889kMo14077a);
            return componentCallbacks2C4889kMo14077a;
        }
        return componentCallbacks2C4889kM14873m9;
    }
}
