package p20;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tbruyelle.rxpermissions2.RxPermissionsFragment;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34350f0;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p20.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C38876c {

    /* renamed from: b */
    public static final String f141765b = "c";

    /* renamed from: c */
    public static final Object f141766c = new Object();

    /* renamed from: a */
    @VisibleForTesting
    public f<RxPermissionsFragment> f141767a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.c$a */
    public class a implements f<RxPermissionsFragment> {

        /* renamed from: a */
        public RxPermissionsFragment f141768a;

        /* renamed from: b */
        public final /* synthetic */ FragmentManager f141769b;

        @Override // p20.C38876c.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized RxPermissionsFragment get() {
            try {
                if (this.f141768a == null) {
                    this.f141768a = C38876c.this.m158735i(this.f141769b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f141768a;
        }

        public a(FragmentManager fragmentManager) {
            this.f141769b = fragmentManager;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.c$b */
    public class b<T> implements InterfaceC34350f0<T, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f141771a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p20.c$b$a */
        public class a implements InterfaceC39440o<List<C38875b>, InterfaceC34344e0<Boolean>> {
            public a() {
            }

            @Override // r40.InterfaceC39440o
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC34344e0<Boolean> apply(List<C38875b> list) {
                if (list.isEmpty()) {
                    return AbstractC34882z.empty();
                }
                Iterator<C38875b> it = list.iterator();
                while (it.hasNext()) {
                    if (!it.next().f141759b) {
                        return AbstractC34882z.just(Boolean.FALSE);
                    }
                }
                return AbstractC34882z.just(Boolean.TRUE);
            }
        }

        public b(String[] strArr) {
            this.f141771a = strArr;
        }

        @Override // io.reactivex.InterfaceC34350f0
        /* renamed from: a */
        public InterfaceC34344e0<Boolean> mo137960a(AbstractC34882z<T> abstractC34882z) {
            return C38876c.this.m158742p(abstractC34882z, this.f141771a).buffer(this.f141771a.length).flatMap(new a());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.c$c */
    public class c<T> implements InterfaceC34350f0<T, C38875b> {

        /* renamed from: a */
        public final /* synthetic */ String[] f141774a;

        public c(String[] strArr) {
            this.f141774a = strArr;
        }

        @Override // io.reactivex.InterfaceC34350f0
        /* renamed from: a */
        public InterfaceC34344e0<C38875b> mo137960a(AbstractC34882z<T> abstractC34882z) {
            return C38876c.this.m158742p(abstractC34882z, this.f141774a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.c$d */
    public class d<T> implements InterfaceC34350f0<T, C38875b> {

        /* renamed from: a */
        public final /* synthetic */ String[] f141776a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p20.c$d$a */
        public class a implements InterfaceC39440o<List<C38875b>, InterfaceC34344e0<C38875b>> {
            public a() {
            }

            @Override // r40.InterfaceC39440o
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC34344e0<C38875b> apply(List<C38875b> list) {
                if (list.isEmpty()) {
                    return AbstractC34882z.empty();
                }
                return AbstractC34882z.just(new C38875b(list));
            }
        }

        public d(String[] strArr) {
            this.f141776a = strArr;
        }

        @Override // io.reactivex.InterfaceC34350f0
        /* renamed from: a */
        public InterfaceC34344e0<C38875b> mo137960a(AbstractC34882z<T> abstractC34882z) {
            return C38876c.this.m158742p(abstractC34882z, this.f141776a).buffer(this.f141776a.length).flatMap(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p20.c$e */
    public class e implements InterfaceC39440o<Object, AbstractC34882z<C38875b>> {

        /* renamed from: a */
        public final /* synthetic */ String[] f141779a;

        public e(String[] strArr) {
            this.f141779a = strArr;
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC34882z<C38875b> apply(Object obj) {
            return C38876c.this.m158746t(this.f141779a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @FunctionalInterface
    /* renamed from: p20.c$f */
    public interface f<V> {
        V get();
    }

    public C38876c(@NonNull FragmentActivity fragmentActivity) {
        this.f141767a = m158734h(fragmentActivity.getSupportFragmentManager());
    }

    /* renamed from: o */
    public final AbstractC34882z<?> m158741o(String... strArr) {
        for (String str : strArr) {
            if (!this.f141767a.get().m122594i9(str)) {
                return AbstractC34882z.empty();
            }
        }
        return AbstractC34882z.just(f141766c);
    }

    @TargetApi(23)
    /* renamed from: x */
    public final boolean m158750x(Activity activity, String... strArr) {
        for (String str : strArr) {
            if (!m158736j(str) && !activity.shouldShowRequestPermissionRationale(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public <T> InterfaceC34350f0<T, Boolean> m158730d(String... strArr) {
        return new b(strArr);
    }

    /* renamed from: e */
    public <T> InterfaceC34350f0<T, C38875b> m158731e(String... strArr) {
        return new c(strArr);
    }

    /* renamed from: f */
    public <T> InterfaceC34350f0<T, C38875b> m158732f(String... strArr) {
        return new d(strArr);
    }

    /* renamed from: g */
    public final RxPermissionsFragment m158733g(@NonNull FragmentManager fragmentManager) {
        return (RxPermissionsFragment) fragmentManager.findFragmentByTag(f141765b);
    }

    @NonNull
    /* renamed from: h */
    public final f<RxPermissionsFragment> m158734h(@NonNull FragmentManager fragmentManager) {
        return new a(fragmentManager);
    }

    /* renamed from: k */
    public boolean m158737k() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: m */
    public void m158739m(String[] strArr, int[] iArr) {
        this.f141767a.get().m122599n9(strArr, iArr, new boolean[strArr.length]);
    }

    /* renamed from: n */
    public final AbstractC34882z<?> m158740n(AbstractC34882z<?> abstractC34882z, AbstractC34882z<?> abstractC34882z2) {
        return abstractC34882z == null ? AbstractC34882z.just(f141766c) : AbstractC34882z.merge(abstractC34882z, abstractC34882z2);
    }

    /* renamed from: p */
    public final AbstractC34882z<C38875b> m158742p(AbstractC34882z<?> abstractC34882z, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
        }
        return m158740n(abstractC34882z, m158741o(strArr)).flatMap(new e(strArr));
    }

    /* renamed from: q */
    public AbstractC34882z<Boolean> m158743q(String... strArr) {
        return AbstractC34882z.just(f141766c).compose(m158730d(strArr));
    }

    /* renamed from: r */
    public AbstractC34882z<C38875b> m158744r(String... strArr) {
        return AbstractC34882z.just(f141766c).compose(m158731e(strArr));
    }

    /* renamed from: s */
    public AbstractC34882z<C38875b> m158745s(String... strArr) {
        return AbstractC34882z.just(f141766c).compose(m158732f(strArr));
    }

    @TargetApi(23)
    /* renamed from: t */
    public final AbstractC34882z<C38875b> m158746t(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        ArrayList arrayList2 = new ArrayList();
        for (String str : strArr) {
            this.f141767a.get().m122598m9("Requesting permission " + str);
            if (m158736j(str)) {
                arrayList.add(AbstractC34882z.just(new C38875b(str, true, false)));
            } else if (m158738l(str)) {
                arrayList.add(AbstractC34882z.just(new C38875b(str, false, false)));
            } else {
                PublishSubject<C38875b> publishSubjectM122595j9 = this.f141767a.get().m122595j9(str);
                if (publishSubjectM122595j9 == null) {
                    arrayList2.add(str);
                    publishSubjectM122595j9 = PublishSubject.m138713l();
                    this.f141767a.get().m122602q9(str, publishSubjectM122595j9);
                }
                arrayList.add(publishSubjectM122595j9);
            }
        }
        if (!arrayList2.isEmpty()) {
            m158747u((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
        return AbstractC34882z.concat(AbstractC34882z.fromIterable(arrayList));
    }

    @TargetApi(23)
    /* renamed from: u */
    public void m158747u(String[] strArr) {
        this.f141767a.get().m122598m9("requestPermissionsFromFragment " + TextUtils.join(", ", strArr));
        this.f141767a.get().m122600o9(strArr);
    }

    /* renamed from: v */
    public void m158748v(boolean z11) {
        this.f141767a.get().m122601p9(z11);
    }

    public C38876c(@NonNull Fragment fragment) {
        this.f141767a = m158734h(fragment.getChildFragmentManager());
    }

    /* renamed from: i */
    public final RxPermissionsFragment m158735i(@NonNull FragmentManager fragmentManager) {
        RxPermissionsFragment rxPermissionsFragmentM158733g = m158733g(fragmentManager);
        if (rxPermissionsFragmentM158733g == null) {
            RxPermissionsFragment rxPermissionsFragment = new RxPermissionsFragment();
            fragmentManager.beginTransaction().add(rxPermissionsFragment, f141765b).commitNow();
            return rxPermissionsFragment;
        }
        return rxPermissionsFragmentM158733g;
    }

    /* renamed from: j */
    public boolean m158736j(String str) {
        if (m158737k() && !this.f141767a.get().m122596k9(str)) {
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public boolean m158738l(String str) {
        if (m158737k() && this.f141767a.get().m122597l9(str)) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public AbstractC34882z<Boolean> m158749w(Activity activity, String... strArr) {
        if (!m158737k()) {
            return AbstractC34882z.just(Boolean.FALSE);
        }
        return AbstractC34882z.just(Boolean.valueOf(m158750x(activity, strArr)));
    }
}
