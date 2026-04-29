package com.chaoxing.library.data;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.InterfaceC8109j;
import com.chaoxing.library.lifecycle.ResumedLifecycleOwner;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DataSelector<E> {

    /* renamed from: j */
    public static final String f26522j = "_data_selector_id";

    /* renamed from: k */
    public static CopyOnWriteArrayList<DataSelector> f26523k = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public Context f26524a;

    /* renamed from: c */
    public InterfaceC8109j f26526c;

    /* renamed from: d */
    public InterfaceC8159a f26527d;

    /* renamed from: e */
    public List<E> f26528e = new ArrayList();

    /* renamed from: f */
    public MutableLiveData<E> f26529f = new MutableLiveData<>();

    /* renamed from: g */
    public MutableLiveData<List<E>> f26530g = new MutableLiveData<>();

    /* renamed from: h */
    public MutableLiveData<DataSelector<E>> f26531h = new MutableLiveData<>();

    /* renamed from: i */
    public List<InterfaceC8157b> f26532i = new ArrayList();

    /* renamed from: b */
    public String f26525b = UUID.randomUUID().toString();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.data.DataSelector$a */
    public class C8156a implements InterfaceC8109j {
        @Override // com.chaoxing.library.app.InterfaceC8109j
        /* renamed from: a */
        public Intent mo31061a() {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.data.DataSelector$b */
    public interface InterfaceC8157b {
        /* renamed from: a */
        void mo31286a();
    }

    /* renamed from: C */
    public LiveData<E> m31260C() {
        m31273e(true);
        m31266I();
        return this.f26529f;
    }

    /* renamed from: D */
    public LiveData<E> m31261D(Activity activity, int requestCode) {
        m31273e(true);
        m31267J(activity, requestCode);
        return this.f26529f;
    }

    /* renamed from: E */
    public LiveData<E> m31262E(Fragment fragment, int requestCode) {
        m31273e(true);
        m31268K(fragment, requestCode);
        return this.f26529f;
    }

    /* renamed from: w */
    public LiveData<List<E>> m31283w() {
        m31273e(false);
        m31266I();
        return this.f26530g;
    }

    /* renamed from: x */
    public LiveData<List<E>> m31284x(Activity activity, int requestCode) {
        m31273e(false);
        m31267J(activity, requestCode);
        return this.f26530g;
    }

    /* renamed from: y */
    public LiveData<List<E>> m31285y(Fragment fragment, int requestCode) {
        m31273e(false);
        m31268K(fragment, requestCode);
        return this.f26530g;
    }

    /* renamed from: M */
    public static <E> void m31246M(DataSelector<E> selector) {
        if (selector != null) {
            selector.m31269L();
        }
    }

    /* renamed from: N */
    public static <T> DataSelector<T> m31247N(Context context, LifecycleOwner owner, Class<T> type) {
        return new DataSelector<>(context, owner);
    }

    /* renamed from: m */
    public static <E> DataSelector<E> m31253m(String selectorId, Class<E> type) {
        Iterator<DataSelector> it = f26523k.iterator();
        while (it.hasNext()) {
            DataSelector<E> next = it.next();
            if (Objects.equals(next.m31279n(), selectorId)) {
                return next;
            }
        }
        return m31247N(C8104e.m30969l().m30979m(), ResumedLifecycleOwner.m31319a(), type).m31263F(new C8156a()).m31265H(new C8160b());
    }

    /* renamed from: o */
    public static String m31254o(Intent intent) {
        return intent.getStringExtra(f26522j);
    }

    /* renamed from: p */
    public static void m31255p(LifecycleOwner owner, DataSelector selector, InterfaceC8157b listener) {
        if (selector != null) {
            selector.m31272d(owner, listener);
        }
    }

    /* renamed from: q */
    public static <E> void m31256q(DataSelector<E> selector, LifecycleOwner owner, Observer<DataSelector<E>> observer) {
        if (selector != null) {
            selector.f26531h.observe(owner, observer);
        }
    }

    /* renamed from: u */
    public static void m31257u(DataSelector selector) {
        f26523k.remove(selector);
    }

    /* renamed from: v */
    public static void m31258v(String selectorId) {
        Iterator<DataSelector> it = f26523k.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().m31279n(), selectorId)) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: F */
    public DataSelector<E> m31263F(InterfaceC8109j creator) {
        this.f26526c = creator;
        return this;
    }

    /* renamed from: G */
    public void m31264G(List<E> items) {
        this.f26528e.clear();
        this.f26528e.addAll(items);
        this.f26531h.postValue(this);
    }

    /* renamed from: H */
    public DataSelector<E> m31265H(InterfaceC8159a rules) {
        this.f26527d = rules;
        return this;
    }

    /* renamed from: I */
    public final void m31266I() {
        Intent intentM31251h;
        InterfaceC8109j interfaceC8109j = this.f26526c;
        if (interfaceC8109j == null || (intentM31251h = m31251h(interfaceC8109j, this)) == null) {
            return;
        }
        intentM31251h.putExtra(f26522j, this.f26525b);
        Context context = this.f26524a;
        if (context != null) {
            context.startActivity(intentM31251h);
        }
    }

    /* renamed from: J */
    public final void m31267J(Activity activity, int requestCode) {
        Intent intentM31251h;
        InterfaceC8109j interfaceC8109j = this.f26526c;
        if (interfaceC8109j == null || (intentM31251h = m31251h(interfaceC8109j, this)) == null) {
            return;
        }
        intentM31251h.putExtra(f26522j, this.f26525b);
        activity.startActivityForResult(intentM31251h, requestCode);
    }

    /* renamed from: K */
    public final void m31268K(Fragment fragment, int requestCode) {
        Intent intentMo31061a;
        InterfaceC8109j interfaceC8109j = this.f26526c;
        if (interfaceC8109j == null || (intentMo31061a = interfaceC8109j.mo31061a()) == null) {
            return;
        }
        intentMo31061a.putExtra(f26522j, this.f26525b);
        fragment.startActivityForResult(intentMo31061a, requestCode);
    }

    /* renamed from: L */
    public void m31269L() {
        if (this.f26527d.isSingle()) {
            this.f26529f.postValue(!this.f26528e.isEmpty() ? this.f26528e.get(0) : null);
        } else {
            this.f26530g.postValue(this.f26528e);
        }
        Iterator<InterfaceC8157b> it = this.f26532i.iterator();
        while (it.hasNext()) {
            it.next().mo31286a();
        }
    }

    /* renamed from: b */
    public void m31270b(E item, Comparator<E> comparator) {
        if (this.f26527d.isSingle()) {
            this.f26528e.clear();
        } else {
            m31281s(item, comparator);
        }
        this.f26528e.add(item);
        this.f26531h.postValue(this);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: d */
    public void m31272d(LifecycleOwner owner, final InterfaceC8157b listener) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || listener == null || this.f26532i.contains(listener)) {
            return;
        }
        this.f26532i.add(listener);
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.library.data.DataSelector.3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    DataSelector.this.f26532i.remove(listener);
                }
            }
        });
    }

    /* renamed from: e */
    public final void m31273e(boolean singleMode) {
        if (this.f26527d == null) {
            this.f26527d = new C8160b();
        }
        this.f26527d.setSingle(singleMode);
        if (singleMode) {
            this.f26527d.setMaxCount(1);
        }
    }

    /* renamed from: f */
    public void m31274f() {
        this.f26528e.clear();
        this.f26531h.postValue(this);
    }

    /* renamed from: g */
    public boolean m31275g(E item, Comparator<E> comparator) {
        for (E e11 : this.f26528e) {
            if (item == e11) {
                return true;
            }
            if (comparator != null && comparator.compare(e11, item) == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public int m31276i() {
        return this.f26528e.size();
    }

    /* renamed from: j */
    public List<E> m31277j() {
        return this.f26528e;
    }

    /* renamed from: k */
    public InterfaceC8159a m31278k() {
        return this.f26527d;
    }

    /* renamed from: n */
    public String m31279n() {
        return this.f26525b;
    }

    /* renamed from: r */
    public void m31280r() {
        this.f26532i.clear();
    }

    /* renamed from: s */
    public boolean m31281s(E item, Comparator<E> comparator) {
        Iterator<E> it = this.f26528e.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            E next = it.next();
            if (item == next) {
                it.remove();
                z11 = true;
            }
            if (!z11 && comparator != null && comparator.compare(next, item) == 0) {
                it.remove();
                z11 = true;
            }
            if (z11) {
                break;
            }
        }
        if (z11) {
            this.f26531h.postValue(this);
        }
        return z11;
    }

    /* renamed from: t */
    public void m31282t(InterfaceC8157b listener) {
        this.f26532i.remove(listener);
    }

    @SuppressLint({"RestrictedApi"})
    public DataSelector(Context context, LifecycleOwner owner) {
        this.f26524a = context;
        if (!(owner instanceof ResumedLifecycleOwner)) {
            f26523k.add(this);
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.library.data.DataSelector.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    DataSelector.m31257u(DataSelector.this);
                }
            }
        });
    }

    /* renamed from: A */
    public static void m31244A(Context context, InterfaceC8109j creator, DataSelector selector) {
        Intent intentM31251h = m31251h(creator, selector);
        if (intentM31251h != null) {
            context.startActivity(intentM31251h);
        }
    }

    /* renamed from: B */
    public static void m31245B(Fragment fragment, InterfaceC8109j creator, DataSelector selector, int requestCode) {
        Intent intentM31251h = m31251h(creator, selector);
        if (intentM31251h != null) {
            fragment.startActivityForResult(intentM31251h, requestCode);
        }
    }

    /* renamed from: O */
    public static <T> DataSelector<T> m31248O(AppCompatActivity activity, Class<T> type) {
        return m31247N(activity, activity, type);
    }

    /* renamed from: P */
    public static <T> DataSelector<T> m31249P(Fragment fragment, Class<T> type) {
        return m31247N(fragment.getContext(), fragment, type);
    }

    /* renamed from: h */
    public static Intent m31251h(InterfaceC8109j creator, DataSelector selector) {
        Intent intentMo31061a = creator.mo31061a();
        if (intentMo31061a != null) {
            intentMo31061a.putExtra(f26522j, selector.m31279n());
        }
        return intentMo31061a;
    }

    /* renamed from: l */
    public static <E> DataSelector<E> m31252l(Intent intent, Class<E> type) {
        return m31253m(m31254o(intent), type);
    }

    /* renamed from: z */
    public static void m31259z(Activity activity, InterfaceC8109j creator, DataSelector selector, int requestCode) {
        Intent intentM31251h = m31251h(creator, selector);
        if (intentM31251h != null) {
            activity.startActivityForResult(intentM31251h, requestCode);
        }
    }

    /* renamed from: c */
    public void m31271c(List<E> items, Comparator<E> comparator) {
        for (E e11 : items) {
            m31281s(e11, comparator);
            this.f26528e.add(e11);
        }
        this.f26531h.postValue(this);
    }
}
