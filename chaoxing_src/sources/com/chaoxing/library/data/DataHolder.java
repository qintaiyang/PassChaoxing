package com.chaoxing.library.data;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.library.app.InterfaceC8109j;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DataHolder<T> {

    /* renamed from: e */
    public static final String f26515e = "_data_holder_id";

    /* renamed from: f */
    public static Map<String, DataHolder> f26516f = new HashMap();

    /* renamed from: b */
    public T f26518b;

    /* renamed from: c */
    public boolean f26519c = true;

    /* renamed from: d */
    public boolean f26520d = true;

    /* renamed from: a */
    public String f26517a = UUID.randomUUID().toString();

    /* renamed from: d */
    public static <T> DataHolder<T> m31228d(Intent intent, Class<T> type) {
        return f26516f.get(intent.getStringExtra(f26515e));
    }

    /* renamed from: e */
    public static <T> DataHolder<T> m31229e(String id2, Class<T> type) {
        return f26516f.get(id2);
    }

    /* renamed from: h */
    public static void m31230h(DataHolder holder) {
        if (holder != null) {
            m31231i(holder.m31237g());
        }
    }

    /* renamed from: i */
    public static void m31231i(String id2) {
        f26516f.remove(id2);
    }

    /* renamed from: m */
    public static void m31232m(Context context, InterfaceC8109j intentCreator, DataHolder holder) {
        if (holder == null) {
            return;
        }
        context.startActivity(m31227c(intentCreator, holder));
    }

    /* renamed from: o */
    public static void m31233o(Activity activity, InterfaceC8109j intentCreator, int requestCode, DataHolder holder) {
        if (holder == null) {
            return;
        }
        activity.startActivityForResult(m31227c(intentCreator, holder), requestCode);
    }

    /* renamed from: q */
    public static void m31234q(Fragment fragment, InterfaceC8109j intentCreator, int requestCode, DataHolder holder) {
        if (holder == null) {
            return;
        }
        fragment.startActivityForResult(m31227c(intentCreator, holder), requestCode);
    }

    /* renamed from: r */
    public static <T> DataHolder<T> m31235r(LifecycleOwner owner, Class<T> type) {
        return new DataHolder<>(owner);
    }

    /* renamed from: f */
    public T m31236f() {
        if (this.f26520d) {
            m31231i(this.f26517a);
        }
        return this.f26518b;
    }

    /* renamed from: g */
    public String m31237g() {
        return this.f26517a;
    }

    /* renamed from: j */
    public DataHolder<T> m31238j(boolean autoClear) {
        this.f26520d = autoClear;
        return this;
    }

    /* renamed from: k */
    public DataHolder<T> m31239k(T data) {
        this.f26518b = data;
        return this;
    }

    /* renamed from: s */
    public DataHolder<T> m31243s(boolean lifecycle) {
        this.f26519c = lifecycle;
        return this;
    }

    @SuppressLint({"RestrictedApi"})
    public DataHolder(LifecycleOwner owner) {
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.library.data.DataHolder.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY && DataHolder.this.f26519c) {
                    DataHolder.m31231i(DataHolder.this.f26517a);
                }
            }
        });
        f26516f.put(this.f26517a, this);
    }

    /* renamed from: c */
    public static Intent m31227c(InterfaceC8109j intentCreator, DataHolder holder) {
        Intent intentMo31061a = intentCreator.mo31061a();
        intentMo31061a.putExtra(f26515e, holder.m31237g());
        return intentMo31061a;
    }

    /* renamed from: l */
    public void m31240l(Context context, InterfaceC8109j intentCreator) {
        m31232m(context, intentCreator, this);
    }

    /* renamed from: n */
    public void m31241n(Activity activity, InterfaceC8109j intentCreator, int requestCode) {
        m31233o(activity, intentCreator, requestCode, this);
    }

    /* renamed from: p */
    public void m31242p(Fragment fragment, InterfaceC8109j intentCreator, int requestCode) {
        m31234q(fragment, intentCreator, requestCode, this);
    }
}
