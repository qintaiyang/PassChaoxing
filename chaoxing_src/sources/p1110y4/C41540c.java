package p1110y4;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.aicommon.rxpermission.RxPermissionsFragment;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34350f0;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41540c {

    /* renamed from: b */
    public static final String f150912b = "c";

    /* renamed from: c */
    public static final Object f150913c = new Object();

    /* renamed from: a */
    @VisibleForTesting
    public f<RxPermissionsFragment> f150914a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$a */
    public class a implements f<RxPermissionsFragment> {

        /* renamed from: a */
        public RxPermissionsFragment f150915a;

        /* renamed from: b */
        public final /* synthetic */ FragmentManager f150916b;

        @Override // p1110y4.C41540c.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized RxPermissionsFragment get() {
            try {
                if (this.f150915a == null) {
                    this.f150915a = C41540c.this.m168049i(this.f150916b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f150915a;
        }

        public a(final FragmentManager val$fragmentManager) {
            this.f150916b = val$fragmentManager;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$b */
    public class b<T> implements InterfaceC34350f0<T, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f150918a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: y4.c$b$a */
        public class a implements InterfaceC39440o<List<C41538a>, InterfaceC34344e0<Boolean>> {
            public a() {
            }

            @Override // r40.InterfaceC39440o
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC34344e0<Boolean> apply(List<C41538a> permissions) {
                if (permissions.isEmpty()) {
                    return AbstractC34882z.empty();
                }
                Iterator<C41538a> it = permissions.iterator();
                while (it.hasNext()) {
                    if (!it.next().f150906b) {
                        return AbstractC34882z.just(Boolean.FALSE);
                    }
                }
                return AbstractC34882z.just(Boolean.TRUE);
            }
        }

        public b(final String[] val$permissions) {
            this.f150918a = val$permissions;
        }

        @Override // io.reactivex.InterfaceC34350f0
        /* renamed from: a */
        public InterfaceC34344e0<Boolean> mo137960a(AbstractC34882z<T> o11) {
            return C41540c.this.m168056p(o11, this.f150918a).buffer(this.f150918a.length).flatMap(new a());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$c */
    public class c<T> implements InterfaceC34350f0<T, C41538a> {

        /* renamed from: a */
        public final /* synthetic */ String[] f150921a;

        public c(final String[] val$permissions) {
            this.f150921a = val$permissions;
        }

        @Override // io.reactivex.InterfaceC34350f0
        /* renamed from: a */
        public InterfaceC34344e0<C41538a> mo137960a(AbstractC34882z<T> o11) {
            return C41540c.this.m168056p(o11, this.f150921a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$d */
    public class d<T> implements InterfaceC34350f0<T, C41538a> {

        /* renamed from: a */
        public final /* synthetic */ String[] f150923a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: y4.c$d$a */
        public class a implements InterfaceC39440o<List<C41538a>, InterfaceC34344e0<C41538a>> {
            public a() {
            }

            @Override // r40.InterfaceC39440o
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC34344e0<C41538a> apply(List<C41538a> permissions) {
                if (permissions.isEmpty()) {
                    return AbstractC34882z.empty();
                }
                return AbstractC34882z.just(new C41538a(permissions));
            }
        }

        public d(final String[] val$permissions) {
            this.f150923a = val$permissions;
        }

        @Override // io.reactivex.InterfaceC34350f0
        /* renamed from: a */
        public InterfaceC34344e0<C41538a> mo137960a(AbstractC34882z<T> o11) {
            return C41540c.this.m168056p(o11, this.f150923a).buffer(this.f150923a.length).flatMap(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$e */
    public class e implements InterfaceC39440o<Object, AbstractC34882z<C41538a>> {

        /* renamed from: a */
        public final /* synthetic */ String[] f150926a;

        public e(final String[] val$permissions) {
            this.f150926a = val$permissions;
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC34882z<C41538a> apply(Object o11) {
            return C41540c.this.m168060t(this.f150926a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @FunctionalInterface
    /* renamed from: y4.c$f */
    public interface f<V> {
        V get();
    }

    public C41540c(@NonNull final FragmentActivity activity) {
        this.f150914a = m168048h(activity.getSupportFragmentManager());
    }

    /* renamed from: o */
    public final AbstractC34882z<?> m168055o(final String... permissions) {
        for (String str : permissions) {
            if (!this.f150914a.get().m18778i9(str)) {
                return AbstractC34882z.empty();
            }
        }
        return AbstractC34882z.just(f150913c);
    }

    @TargetApi(23)
    /* renamed from: x */
    public final boolean m168064x(final Activity activity, final String... permissions) {
        for (String str : permissions) {
            if (!m168050j(str) && !activity.shouldShowRequestPermissionRationale(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public <T> InterfaceC34350f0<T, Boolean> m168044d(final String... permissions) {
        return new b(permissions);
    }

    /* renamed from: e */
    public <T> InterfaceC34350f0<T, C41538a> m168045e(final String... permissions) {
        return new c(permissions);
    }

    /* renamed from: f */
    public <T> InterfaceC34350f0<T, C41538a> m168046f(final String... permissions) {
        return new d(permissions);
    }

    /* renamed from: g */
    public final RxPermissionsFragment m168047g(@NonNull final FragmentManager fragmentManager) {
        return (RxPermissionsFragment) fragmentManager.findFragmentByTag(f150912b);
    }

    @NonNull
    /* renamed from: h */
    public final f<RxPermissionsFragment> m168048h(@NonNull final FragmentManager fragmentManager) {
        return new a(fragmentManager);
    }

    /* renamed from: k */
    public boolean m168051k() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: m */
    public void m168053m(String[] permissions, int[] grantResults) {
        this.f150914a.get().m18783n9(permissions, grantResults, new boolean[permissions.length]);
    }

    /* renamed from: n */
    public final AbstractC34882z<?> m168054n(AbstractC34882z<?> trigger, AbstractC34882z<?> pending) {
        return trigger == null ? AbstractC34882z.just(f150913c) : AbstractC34882z.merge(trigger, pending);
    }

    /* renamed from: p */
    public final AbstractC34882z<C41538a> m168056p(final AbstractC34882z<?> trigger, final String... permissions) {
        if (permissions == null || permissions.length == 0) {
            throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
        }
        return m168054n(trigger, m168055o(permissions)).flatMap(new e(permissions));
    }

    /* renamed from: q */
    public AbstractC34882z<Boolean> m168057q(final String... permissions) {
        return AbstractC34882z.just(f150913c).compose(m168044d(permissions));
    }

    /* renamed from: r */
    public AbstractC34882z<C41538a> m168058r(final String... permissions) {
        return AbstractC34882z.just(f150913c).compose(m168045e(permissions));
    }

    /* renamed from: s */
    public AbstractC34882z<C41538a> m168059s(final String... permissions) {
        return AbstractC34882z.just(f150913c).compose(m168046f(permissions));
    }

    @TargetApi(23)
    /* renamed from: t */
    public final AbstractC34882z<C41538a> m168060t(final String... permissions) {
        ArrayList arrayList = new ArrayList(permissions.length);
        ArrayList arrayList2 = new ArrayList();
        for (String str : permissions) {
            this.f150914a.get().m18782m9("Requesting permission " + str);
            if (m168050j(str)) {
                arrayList.add(AbstractC34882z.just(new C41538a(str, true, false)));
            } else if (m168052l(str)) {
                arrayList.add(AbstractC34882z.just(new C41538a(str, false, false)));
            } else {
                PublishSubject<C41538a> publishSubjectM18779j9 = this.f150914a.get().m18779j9(str);
                if (publishSubjectM18779j9 == null) {
                    arrayList2.add(str);
                    publishSubjectM18779j9 = PublishSubject.m138713l();
                    this.f150914a.get().m18786q9(str, publishSubjectM18779j9);
                }
                arrayList.add(publishSubjectM18779j9);
            }
        }
        if (!arrayList2.isEmpty()) {
            m168061u((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
        return AbstractC34882z.concat(AbstractC34882z.fromIterable(arrayList));
    }

    @TargetApi(23)
    /* renamed from: u */
    public void m168061u(String[] permissions) {
        this.f150914a.get().m18782m9("requestPermissionsFromFragment " + TextUtils.join(", ", permissions));
        this.f150914a.get().m18784o9(permissions);
    }

    /* renamed from: v */
    public void m168062v(boolean logging) {
        this.f150914a.get().m18785p9(logging);
    }

    public C41540c(@NonNull final Fragment fragment) {
        this.f150914a = m168048h(fragment.getChildFragmentManager());
    }

    /* renamed from: i */
    public final RxPermissionsFragment m168049i(@NonNull final FragmentManager fragmentManager) {
        RxPermissionsFragment rxPermissionsFragmentM168047g = m168047g(fragmentManager);
        if (rxPermissionsFragmentM168047g == null) {
            RxPermissionsFragment rxPermissionsFragment = new RxPermissionsFragment();
            fragmentManager.beginTransaction().add(rxPermissionsFragment, f150912b).commitNowAllowingStateLoss();
            return rxPermissionsFragment;
        }
        return rxPermissionsFragmentM168047g;
    }

    /* renamed from: j */
    public boolean m168050j(String permission) {
        if (m168051k() && !this.f150914a.get().m18780k9(permission)) {
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public boolean m168052l(String permission) {
        if (m168051k() && this.f150914a.get().m18781l9(permission)) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public AbstractC34882z<Boolean> m168063w(final Activity activity, final String... permissions) {
        if (!m168051k()) {
            return AbstractC34882z.just(Boolean.FALSE);
        }
        return AbstractC34882z.just(Boolean.valueOf(m168064x(activity, permissions)));
    }
}
