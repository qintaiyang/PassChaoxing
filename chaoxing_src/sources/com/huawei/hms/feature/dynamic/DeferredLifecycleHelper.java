package com.huawei.hms.feature.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.feature.dynamic.LifecycleDelegate;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
    public static final int STATUS_ONCREATED = 1;
    public static final int STATUS_ONCREATEVIEW = 2;
    public static final int STATUS_ONINFLATE = 0;
    public static final int STATUS_ONRESUME = 5;
    public static final int STATUS_ONSTART = 4;

    /* renamed from: e */
    public static final String f102899e = "DeferredLifecycleHelper";

    /* renamed from: a */
    public T f102900a;

    /* renamed from: b */
    public Bundle f102901b;

    /* renamed from: c */
    public LinkedList<InterfaceC27317g> f102902c;

    /* renamed from: d */
    public OnDelegateCreatedListener<T> f102903d = new C27311a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper$a */
    public class C27311a implements OnDelegateCreatedListener<T> {
        public C27311a() {
        }

        @Override // com.huawei.hms.feature.dynamic.OnDelegateCreatedListener
        public void onDelegateCreated(T t11) {
            DeferredLifecycleHelper.this.f102900a = t11;
            Iterator it = DeferredLifecycleHelper.this.f102902c.iterator();
            while (it.hasNext()) {
                ((InterfaceC27317g) it.next()).mo109802a(DeferredLifecycleHelper.this.f102900a);
            }
            DeferredLifecycleHelper.this.f102902c.clear();
            DeferredLifecycleHelper.this.f102901b = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper$b */
    public class C27312b implements InterfaceC27317g {

        /* renamed from: a */
        public final /* synthetic */ Activity f102905a;

        /* renamed from: b */
        public final /* synthetic */ Bundle f102906b;

        /* renamed from: c */
        public final /* synthetic */ Bundle f102907c;

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public int mo109801a() {
            return 0;
        }

        public C27312b(Activity activity, Bundle bundle, Bundle bundle2) {
            this.f102905a = activity;
            this.f102906b = bundle;
            this.f102907c = bundle2;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public void mo109802a(LifecycleDelegate lifecycleDelegate) {
            DeferredLifecycleHelper.this.f102900a.onInflate(this.f102905a, this.f102906b, this.f102907c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper$c */
    public class C27313c implements InterfaceC27317g {

        /* renamed from: a */
        public final /* synthetic */ Bundle f102909a;

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public int mo109801a() {
            return 1;
        }

        public C27313c(Bundle bundle) {
            this.f102909a = bundle;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public void mo109802a(LifecycleDelegate lifecycleDelegate) {
            Log.d(DeferredLifecycleHelper.f102899e, "IDelegateLifeCycleCall onCreate:");
            lifecycleDelegate.onCreate(this.f102909a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper$d */
    public class C27314d implements InterfaceC27317g {

        /* renamed from: a */
        public final /* synthetic */ FrameLayout f102911a;

        /* renamed from: b */
        public final /* synthetic */ LayoutInflater f102912b;

        /* renamed from: c */
        public final /* synthetic */ ViewGroup f102913c;

        /* renamed from: d */
        public final /* synthetic */ Bundle f102914d;

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public int mo109801a() {
            return 2;
        }

        public C27314d(FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            this.f102911a = frameLayout;
            this.f102912b = layoutInflater;
            this.f102913c = viewGroup;
            this.f102914d = bundle;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public void mo109802a(LifecycleDelegate lifecycleDelegate) {
            this.f102911a.removeAllViews();
            this.f102911a.addView(DeferredLifecycleHelper.this.f102900a.onCreateView(this.f102912b, this.f102913c, this.f102914d));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper$e */
    public class C27315e implements InterfaceC27317g {
        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public int mo109801a() {
            return 4;
        }

        public C27315e() {
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public void mo109802a(LifecycleDelegate lifecycleDelegate) {
            Log.d(DeferredLifecycleHelper.f102899e, "IDelegateLifeCycleCall onStart:");
            lifecycleDelegate.onStart();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper$f */
    public class C27316f implements InterfaceC27317g {
        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public int mo109801a() {
            return 5;
        }

        public C27316f() {
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper.InterfaceC27317g
        /* renamed from: a */
        public void mo109802a(LifecycleDelegate lifecycleDelegate) {
            Log.d(DeferredLifecycleHelper.f102899e, "IDelegateLifeCycleCall onResume:");
            lifecycleDelegate.onResume();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DeferredLifecycleHelper$g */
    public interface InterfaceC27317g {
        /* renamed from: a */
        int mo109801a();

        /* renamed from: a */
        void mo109802a(LifecycleDelegate lifecycleDelegate);
    }

    public abstract void createDelegate(OnDelegateCreatedListener<T> onDelegateCreatedListener);

    public T getDelegate() {
        return this.f102900a;
    }

    public void onCreate(Bundle bundle) {
        m109799a(bundle, new C27313c(bundle));
    }

    public void onDestroy() {
        T t11 = this.f102900a;
        if (t11 != null) {
            t11.onDestroy();
        } else {
            m109798a(0);
        }
    }

    public void onDestroyView() {
        T t11 = this.f102900a;
        if (t11 != null) {
            t11.onDestroyView();
        } else {
            m109798a(1);
        }
    }

    public void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        m109799a(bundle2, new C27312b(activity, bundle, bundle2));
    }

    public void onLowMemory() {
        T t11 = this.f102900a;
        if (t11 != null) {
            t11.onLowMemory();
        }
    }

    public void onPause() {
        T t11 = this.f102900a;
        if (t11 != null) {
            t11.onPause();
        } else {
            m109798a(5);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        T t11 = this.f102900a;
        if (t11 != null) {
            t11.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = this.f102901b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void onStop() {
        T t11 = this.f102900a;
        if (t11 != null) {
            t11.onStop();
        } else {
            m109798a(4);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        m109799a(bundle, new C27314d(frameLayout, layoutInflater, viewGroup, bundle));
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return frameLayout;
    }

    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        m109799a((Bundle) null, new C27316f());
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        m109799a((Bundle) null, new C27315e());
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: a */
    private void m109798a(int i11) {
        while (!this.f102902c.isEmpty() && this.f102902c.getLast().mo109801a() >= i11) {
            this.f102902c.removeLast();
        }
    }

    /* renamed from: a */
    private void m109799a(Bundle bundle, InterfaceC27317g interfaceC27317g) {
        T t11 = this.f102900a;
        if (t11 != null) {
            interfaceC27317g.mo109802a(t11);
            return;
        }
        if (this.f102902c == null) {
            this.f102902c = new LinkedList<>();
        }
        this.f102902c.add(interfaceC27317g);
        if (bundle != null) {
            Bundle bundle2 = this.f102901b;
            if (bundle2 == null) {
                Object objClone = bundle.clone();
                if (objClone != null && (objClone instanceof Bundle)) {
                    this.f102901b = (Bundle) objClone;
                }
            } else {
                bundle2.putAll(bundle);
            }
        }
        createDelegate(this.f102903d);
    }
}
