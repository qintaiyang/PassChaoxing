package p402y4;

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
import io.reactivex.e0;
import io.reactivex.f0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r40.o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7811c {

    /* renamed from: b */
    public static final String f24240b = "c";

    /* renamed from: c */
    public static final Object f24241c = new Object();

    /* renamed from: a */
    @VisibleForTesting
    public f<RxPermissionsFragment> f24242a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$a */
    public class a implements f<RxPermissionsFragment> {

        /* renamed from: a */
        public RxPermissionsFragment f24243a;

        /* renamed from: b */
        public final /* synthetic */ FragmentManager f24244b;

        @Override // p402y4.C7811c.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized RxPermissionsFragment get() {
            try {
                if (this.f24243a == null) {
                    this.f24243a = C7811c.this.m25786i(this.f24244b);
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f24243a;
        }

        public a(final FragmentManager val$fragmentManager) {
            this.f24244b = val$fragmentManager;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$b */
    public class b<T> implements f0<T, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f24246a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: y4.c$b$a */
        public class a implements o<List<C7809a>, e0<Boolean>> {
            public a() {
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e0<Boolean> apply(List<C7809a> permissions) {
                if (permissions.isEmpty()) {
                    return z.empty();
                }
                Iterator<C7809a> it = permissions.iterator();
                while (it.hasNext()) {
                    if (!it.next().f24234b) {
                        return z.just(Boolean.FALSE);
                    }
                }
                return z.just(Boolean.TRUE);
            }
        }

        public b(final String[] val$permissions) {
            this.f24246a = val$permissions;
        }

        /* renamed from: a */
        public e0<Boolean> m25803a(z<T> o9) {
            return C7811c.this.m25793p(o9, this.f24246a).buffer(this.f24246a.length).flatMap(new a());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$c */
    public class c<T> implements f0<T, C7809a> {

        /* renamed from: a */
        public final /* synthetic */ String[] f24249a;

        public c(final String[] val$permissions) {
            this.f24249a = val$permissions;
        }

        /* renamed from: a */
        public e0<C7809a> m25805a(z<T> o9) {
            return C7811c.this.m25793p(o9, this.f24249a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$d */
    public class d<T> implements f0<T, C7809a> {

        /* renamed from: a */
        public final /* synthetic */ String[] f24251a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: y4.c$d$a */
        public class a implements o<List<C7809a>, e0<C7809a>> {
            public a() {
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e0<C7809a> apply(List<C7809a> permissions) {
                if (permissions.isEmpty()) {
                    return z.empty();
                }
                return z.just(new C7809a(permissions));
            }
        }

        public d(final String[] val$permissions) {
            this.f24251a = val$permissions;
        }

        /* renamed from: a */
        public e0<C7809a> m25806a(z<T> o9) {
            return C7811c.this.m25793p(o9, this.f24251a).buffer(this.f24251a.length).flatMap(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y4.c$e */
    public class e implements o<Object, z<C7809a>> {

        /* renamed from: a */
        public final /* synthetic */ String[] f24254a;

        public e(final String[] val$permissions) {
            this.f24254a = val$permissions;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public z<C7809a> apply(Object o9) {
            return C7811c.this.m25797t(this.f24254a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @FunctionalInterface
    /* renamed from: y4.c$f */
    public interface f<V> {
        V get();
    }

    public C7811c(@NonNull final FragmentActivity activity) {
        this.f24242a = m25785h(activity.getSupportFragmentManager());
    }

    /* renamed from: o */
    public final z<?> m25792o(final String... permissions) {
        for (String str : permissions) {
            if (!this.f24242a.get().m15508i9(str)) {
                return z.empty();
            }
        }
        return z.just(f24241c);
    }

    @TargetApi(23)
    /* renamed from: x */
    public final boolean m25801x(final Activity activity, final String... permissions) {
        for (String str : permissions) {
            if (!m25787j(str) && !activity.shouldShowRequestPermissionRationale(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public <T> f0<T, Boolean> m25781d(final String... permissions) {
        return new b(permissions);
    }

    /* renamed from: e */
    public <T> f0<T, C7809a> m25782e(final String... permissions) {
        return new c(permissions);
    }

    /* renamed from: f */
    public <T> f0<T, C7809a> m25783f(final String... permissions) {
        return new d(permissions);
    }

    /* renamed from: g */
    public final RxPermissionsFragment m25784g(@NonNull final FragmentManager fragmentManager) {
        return (RxPermissionsFragment) fragmentManager.findFragmentByTag(f24240b);
    }

    @NonNull
    /* renamed from: h */
    public final f<RxPermissionsFragment> m25785h(@NonNull final FragmentManager fragmentManager) {
        return new a(fragmentManager);
    }

    /* renamed from: k */
    public boolean m25788k() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: m */
    public void m25790m(String[] permissions, int[] grantResults) {
        this.f24242a.get().m15513n9(permissions, grantResults, new boolean[permissions.length]);
    }

    /* renamed from: n */
    public final z<?> m25791n(z<?> trigger, z<?> pending) {
        return trigger == null ? z.just(f24241c) : z.merge(trigger, pending);
    }

    /* renamed from: p */
    public final z<C7809a> m25793p(final z<?> trigger, final String... permissions) {
        if (permissions == null || permissions.length == 0) {
            throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
        }
        return m25791n(trigger, m25792o(permissions)).flatMap(new e(permissions));
    }

    /* renamed from: q */
    public z<Boolean> m25794q(final String... permissions) {
        return z.just(f24241c).compose(m25781d(permissions));
    }

    /* renamed from: r */
    public z<C7809a> m25795r(final String... permissions) {
        return z.just(f24241c).compose(m25782e(permissions));
    }

    /* renamed from: s */
    public z<C7809a> m25796s(final String... permissions) {
        return z.just(f24241c).compose(m25783f(permissions));
    }

    @TargetApi(23)
    /* renamed from: t */
    public final z<C7809a> m25797t(final String... permissions) {
        ArrayList arrayList = new ArrayList(permissions.length);
        ArrayList arrayList2 = new ArrayList();
        for (String str : permissions) {
            this.f24242a.get().m15512m9("Requesting permission " + str);
            if (m25787j(str)) {
                arrayList.add(z.just(new C7809a(str, true, false)));
            } else if (m25789l(str)) {
                arrayList.add(z.just(new C7809a(str, false, false)));
            } else {
                PublishSubject<C7809a> publishSubjectM15509j9 = this.f24242a.get().m15509j9(str);
                if (publishSubjectM15509j9 == null) {
                    arrayList2.add(str);
                    publishSubjectM15509j9 = PublishSubject.l();
                    this.f24242a.get().m15516q9(str, publishSubjectM15509j9);
                }
                arrayList.add(publishSubjectM15509j9);
            }
        }
        if (!arrayList2.isEmpty()) {
            m25798u((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
        return z.concat(z.fromIterable(arrayList));
    }

    @TargetApi(23)
    /* renamed from: u */
    public void m25798u(String[] permissions) {
        this.f24242a.get().m15512m9("requestPermissionsFromFragment " + TextUtils.join(", ", permissions));
        this.f24242a.get().m15514o9(permissions);
    }

    /* renamed from: v */
    public void m25799v(boolean logging) {
        this.f24242a.get().m15515p9(logging);
    }

    public C7811c(@NonNull final Fragment fragment) {
        this.f24242a = m25785h(fragment.getChildFragmentManager());
    }

    /* renamed from: i */
    public final RxPermissionsFragment m25786i(@NonNull final FragmentManager fragmentManager) {
        RxPermissionsFragment rxPermissionsFragmentM25784g = m25784g(fragmentManager);
        if (rxPermissionsFragmentM25784g == null) {
            RxPermissionsFragment rxPermissionsFragment = new RxPermissionsFragment();
            fragmentManager.beginTransaction().add(rxPermissionsFragment, f24240b).commitNowAllowingStateLoss();
            return rxPermissionsFragment;
        }
        return rxPermissionsFragmentM25784g;
    }

    /* renamed from: j */
    public boolean m25787j(String permission) {
        if (m25788k() && !this.f24242a.get().m15510k9(permission)) {
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public boolean m25789l(String permission) {
        if (m25788k() && this.f24242a.get().m15511l9(permission)) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public z<Boolean> m25800w(final Activity activity, final String... permissions) {
        if (!m25788k()) {
            return z.just(Boolean.FALSE);
        }
        return z.just(Boolean.valueOf(m25801x(activity, permissions)));
    }
}
