package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.C4942i;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.engine.prefill.C4951b;
import com.bumptech.glide.load.engine.prefill.C4953d;
import com.bumptech.glide.load.resource.bitmap.C4980b0;
import com.bumptech.glide.load.resource.bitmap.C5013v;
import com.bumptech.glide.manager.C5038r;
import com.bumptech.glide.manager.InterfaceC5024d;
import com.bumptech.glide.request.C5050h;
import com.bumptech.glide.request.InterfaceC5049g;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p028c4.C2669l;
import p028c4.C2671n;
import p295o3.InterfaceC6324j;
import p391x3.AbstractC7745a;
import p391x3.C7749e;
import p391x3.InterfaceC7747c;
import p411z3.C7897k;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ComponentCallbacks2C4877c implements ComponentCallbacks2 {

    /* renamed from: l */
    public static final String f13910l = "image_manager_disk_cache";

    /* renamed from: m */
    public static final String f13911m = "Glide";

    /* renamed from: n */
    @GuardedBy("Glide.class")
    public static volatile ComponentCallbacks2C4877c f13912n;

    /* renamed from: o */
    public static volatile boolean f13913o;

    /* renamed from: a */
    public final C4942i f13914a;

    /* renamed from: b */
    public final InterfaceC4921e f13915b;

    /* renamed from: c */
    public final InterfaceC6324j f13916c;

    /* renamed from: d */
    public final C4883e f13917d;

    /* renamed from: e */
    public final InterfaceC4918b f13918e;

    /* renamed from: f */
    public final C5038r f13919f;

    /* renamed from: g */
    public final InterfaceC5024d f13920g;

    /* renamed from: i */
    public final a f13922i;

    /* renamed from: k */
    @Nullable
    @GuardedBy("this")
    public C4951b f13924k;

    /* renamed from: h */
    @GuardedBy("managers")
    public final List<ComponentCallbacks2C4889k> f13921h = new ArrayList();

    /* renamed from: j */
    public MemoryCategory f13923j = MemoryCategory.NORMAL;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.c$a */
    public interface a {
        @NonNull
        C5050h build();
    }

    /* renamed from: u */
    public synchronized void m14112u(@NonNull C4953d.a... aVarArr) {
        try {
            if (this.f13924k == null) {
                this.f13924k = new C4951b(this.f13916c, this.f13915b, (DecodeFormat) this.f13922i.build().m15009L().m20708c(C5013v.f14567g));
            }
            this.f13924k.m14623c(aVarArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: a */
    public static void m14088a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (f13913o) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        f13913o = true;
        m14097s(context, generatedAppGlideModule);
        f13913o = false;
    }

    @NonNull
    /* renamed from: e */
    public static ComponentCallbacks2C4877c m14090e(@NonNull Context context) {
        if (f13912n == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM14091f = m14091f(context.getApplicationContext());
            synchronized (ComponentCallbacks2C4877c.class) {
                try {
                    if (f13912n == null) {
                        m14088a(context, generatedAppGlideModuleM14091f);
                    }
                } finally {
                }
            }
        }
        return f13912n;
    }

    @Nullable
    /* renamed from: f */
    public static GeneratedAppGlideModule m14091f(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e10) {
            m14100z(e10);
            return null;
        } catch (InstantiationException e11) {
            m14100z(e11);
            return null;
        } catch (NoSuchMethodException e12) {
            m14100z(e12);
            return null;
        } catch (InvocationTargetException e13) {
            m14100z(e13);
            return null;
        }
    }

    @Nullable
    /* renamed from: l */
    public static File m14092l(@NonNull Context context) {
        return m14093m(context, "image_manager_disk_cache");
    }

    @NonNull
    /* renamed from: p */
    public static C5038r m14094p(@Nullable Context context) {
        C2669l.m2152e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m14090e(context).m14111o();
    }

    @VisibleForTesting
    @Deprecated
    /* renamed from: r */
    public static synchronized void m14096r(ComponentCallbacks2C4877c componentCallbacks2C4877c) {
        try {
            if (f13912n != null) {
                m14099y();
            }
            f13912n = componentCallbacks2C4877c;
        } catch (Throwable th) {
            throw th;
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: s */
    public static void m14097s(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        m14098t(context, new C4878d(), generatedAppGlideModule);
    }

    @VisibleForTesting
    /* renamed from: y */
    public static void m14099y() {
        synchronized (ComponentCallbacks2C4877c.class) {
            try {
                if (f13912n != null) {
                    f13912n.m14108j().getApplicationContext().unregisterComponentCallbacks(f13912n);
                    f13912n.f13914a.m14578m();
                }
                f13912n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: z */
    public static void m14100z(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: B */
    public void m14102B(ComponentCallbacks2C4889k componentCallbacks2C4889k) {
        synchronized (this.f13921h) {
            try {
                if (!this.f13921h.contains(componentCallbacks2C4889k)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f13921h.remove(componentCallbacks2C4889k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    /* renamed from: g */
    public InterfaceC4918b m14105g() {
        return this.f13918e;
    }

    @NonNull
    /* renamed from: h */
    public InterfaceC4921e m14106h() {
        return this.f13915b;
    }

    /* renamed from: i */
    public InterfaceC5024d m14107i() {
        return this.f13920g;
    }

    @NonNull
    /* renamed from: j */
    public Context m14108j() {
        return this.f13917d.getBaseContext();
    }

    @NonNull
    /* renamed from: k */
    public C4883e m14109k() {
        return this.f13917d;
    }

    @NonNull
    /* renamed from: n */
    public Registry m14110n() {
        return this.f13917d.m14214i();
    }

    @NonNull
    /* renamed from: o */
    public C5038r m14111o() {
        return this.f13919f;
    }

    /* renamed from: v */
    public void m14113v(ComponentCallbacks2C4889k componentCallbacks2C4889k) {
        synchronized (this.f13921h) {
            try {
                if (this.f13921h.contains(componentCallbacks2C4889k)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f13921h.add(componentCallbacks2C4889k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: w */
    public boolean m14114w(@NonNull InterfaceC7902p<?> interfaceC7902p) {
        synchronized (this.f13921h) {
            try {
                Iterator<ComponentCallbacks2C4889k> it = this.f13921h.iterator();
                while (it.hasNext()) {
                    if (it.next().m14316Y(interfaceC7902p)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ComponentCallbacks2C4877c(@NonNull Context context, @NonNull C4942i c4942i, @NonNull InterfaceC6324j interfaceC6324j, @NonNull InterfaceC4921e interfaceC4921e, @NonNull InterfaceC4918b interfaceC4918b, @NonNull C5038r c5038r, @NonNull InterfaceC5024d interfaceC5024d, int i9, @NonNull a aVar, @NonNull Map<Class<?>, AbstractC4890l<?, ?>> map, @NonNull List<InterfaceC5049g<Object>> list, @NonNull List<InterfaceC7747c> list2, @Nullable AbstractC7745a abstractC7745a, @NonNull C4884f c4884f) {
        this.f13914a = c4942i;
        this.f13915b = interfaceC4921e;
        this.f13918e = interfaceC4918b;
        this.f13916c = interfaceC6324j;
        this.f13919f = c5038r;
        this.f13920g = interfaceC5024d;
        this.f13922i = aVar;
        this.f13917d = new C4883e(context, interfaceC4918b, C4887i.m14246d(this, list2, abstractC7745a), new C7897k(), aVar, map, list, c4942i, c4884f, i9);
    }

    @NonNull
    @Deprecated
    /* renamed from: C */
    public static ComponentCallbacks2C4889k m14082C(@NonNull Activity activity) {
        return m14094p(activity).m14915j(activity);
    }

    @NonNull
    @Deprecated
    /* renamed from: D */
    public static ComponentCallbacks2C4889k m14083D(@NonNull Fragment fragment) {
        return m14094p(fragment.getActivity()).m14916k(fragment);
    }

    @NonNull
    /* renamed from: E */
    public static ComponentCallbacks2C4889k m14084E(@NonNull Context context) {
        return m14094p(context).m14917l(context);
    }

    @NonNull
    /* renamed from: F */
    public static ComponentCallbacks2C4889k m14085F(@NonNull View view) {
        return m14094p(view.getContext()).m14918m(view);
    }

    @NonNull
    /* renamed from: G */
    public static ComponentCallbacks2C4889k m14086G(@NonNull androidx.fragment.app.Fragment fragment) {
        return m14094p(fragment.getContext()).m14919n(fragment);
    }

    @NonNull
    /* renamed from: H */
    public static ComponentCallbacks2C4889k m14087H(@NonNull FragmentActivity fragmentActivity) {
        return m14094p(fragmentActivity).m14920o(fragmentActivity);
    }

    @VisibleForTesting
    /* renamed from: d */
    public static void m14089d() {
        C4980b0.m14698d().m14709l();
    }

    @Nullable
    /* renamed from: m */
    public static File m14093m(@NonNull Context context, @NonNull String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            File file = new File(cacheDir, str);
            if (!file.isDirectory() && !file.mkdirs()) {
                return null;
            }
            return file;
        }
        if (Log.isLoggable("Glide", 6)) {
            Log.e("Glide", "default disk cache dir is null");
        }
        return null;
    }

    @VisibleForTesting
    /* renamed from: q */
    public static void m14095q(@NonNull Context context, @NonNull C4878d c4878d) {
        GeneratedAppGlideModule generatedAppGlideModuleM14091f = m14091f(context);
        synchronized (ComponentCallbacks2C4877c.class) {
            try {
                if (f13912n != null) {
                    m14099y();
                }
                m14098t(context, c4878d, generatedAppGlideModuleM14091f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: t */
    public static void m14098t(@NonNull Context context, @NonNull C4878d c4878d, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        C5038r.b bVarMo14046e;
        Context applicationContext = context.getApplicationContext();
        List<InterfaceC7747c> listM25377a = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo14049c()) {
            listM25377a = new C7749e(applicationContext).m25377a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo14045d().isEmpty()) {
            Set<Class<?>> setMo14045d = generatedAppGlideModule.mo14045d();
            Iterator<InterfaceC7747c> it = listM25377a.iterator();
            while (it.hasNext()) {
                InterfaceC7747c next = it.next();
                if (setMo14045d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<InterfaceC7747c> it2 = listM25377a.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        if (generatedAppGlideModule != null) {
            bVarMo14046e = generatedAppGlideModule.mo14046e();
        } else {
            bVarMo14046e = null;
        }
        c4878d.m14135t(bVarMo14046e);
        Iterator<InterfaceC7747c> it3 = listM25377a.iterator();
        while (it3.hasNext()) {
            it3.next().mo14047a(applicationContext, c4878d);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo14047a(applicationContext, c4878d);
        }
        ComponentCallbacks2C4877c componentCallbacks2C4877cM14117b = c4878d.m14117b(applicationContext, listM25377a, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(componentCallbacks2C4877cM14117b);
        f13912n = componentCallbacks2C4877cM14117b;
    }

    /* renamed from: A */
    public void m14101A(int i9) {
        C2671n.m2154b();
        synchronized (this.f13921h) {
            try {
                Iterator<ComponentCallbacks2C4889k> it = this.f13921h.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f13916c.mo21084a(i9);
        this.f13915b.mo14442a(i9);
        this.f13918e.mo14423a(i9);
    }

    /* renamed from: b */
    public void m14103b() {
        C2671n.m2153a();
        this.f13914a.m14571e();
    }

    /* renamed from: c */
    public void m14104c() {
        C2671n.m2154b();
        this.f13916c.mo21090b();
        this.f13915b.mo14443b();
        this.f13918e.mo14424b();
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m14104c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i9) {
        m14101A(i9);
    }

    @NonNull
    /* renamed from: x */
    public MemoryCategory m14115x(@NonNull MemoryCategory memoryCategory) {
        C2671n.m2154b();
        this.f13916c.mo21091c(memoryCategory.getMultiplier());
        this.f13915b.mo14444c(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.f13923j;
        this.f13923j = memoryCategory;
        return memoryCategory2;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
