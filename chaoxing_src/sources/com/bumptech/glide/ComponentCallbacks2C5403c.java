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
import com.bumptech.glide.load.engine.C5468i;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.engine.prefill.C5477b;
import com.bumptech.glide.load.engine.prefill.C5479d;
import com.bumptech.glide.load.resource.bitmap.C5506b0;
import com.bumptech.glide.load.resource.bitmap.C5539v;
import com.bumptech.glide.manager.C5564r;
import com.bumptech.glide.manager.InterfaceC5550d;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p058c4.C3114l;
import p058c4.C3116n;
import p1072x3.AbstractC41286a;
import p1072x3.C41290e;
import p1072x3.InterfaceC41288c;
import p1144z3.C41858k;
import p1144z3.InterfaceC41863p;
import p800o3.InterfaceC38081j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ComponentCallbacks2C5403c implements ComponentCallbacks2 {

    /* renamed from: l */
    public static final String f15637l = "image_manager_disk_cache";

    /* renamed from: m */
    public static final String f15638m = "Glide";

    /* renamed from: n */
    @GuardedBy("Glide.class")
    public static volatile ComponentCallbacks2C5403c f15639n;

    /* renamed from: o */
    public static volatile boolean f15640o;

    /* renamed from: a */
    public final C5468i f15641a;

    /* renamed from: b */
    public final InterfaceC5447e f15642b;

    /* renamed from: c */
    public final InterfaceC38081j f15643c;

    /* renamed from: d */
    public final C5409e f15644d;

    /* renamed from: e */
    public final InterfaceC5444b f15645e;

    /* renamed from: f */
    public final C5564r f15646f;

    /* renamed from: g */
    public final InterfaceC5550d f15647g;

    /* renamed from: i */
    public final a f15649i;

    /* renamed from: k */
    @Nullable
    @GuardedBy("this")
    public C5477b f15651k;

    /* renamed from: h */
    @GuardedBy("managers")
    public final List<ComponentCallbacks2C5415k> f15648h = new ArrayList();

    /* renamed from: j */
    public MemoryCategory f15650j = MemoryCategory.NORMAL;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.c$a */
    public interface a {
        @NonNull
        C5576h build();
    }

    /* renamed from: u */
    public synchronized void m17382u(@NonNull C5479d.a... aVarArr) {
        try {
            if (this.f15651k == null) {
                this.f15651k = new C5477b(this.f15643c, this.f15642b, (DecodeFormat) this.f15649i.build().m18279L().m154617c(C5539v.f16294g));
            }
            this.f15651k.m17893c(aVarArr);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: a */
    public static void m17358a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (f15640o) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        f15640o = true;
        m17367s(context, generatedAppGlideModule);
        f15640o = false;
    }

    @NonNull
    /* renamed from: e */
    public static ComponentCallbacks2C5403c m17360e(@NonNull Context context) {
        if (f15639n == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM17361f = m17361f(context.getApplicationContext());
            synchronized (ComponentCallbacks2C5403c.class) {
                try {
                    if (f15639n == null) {
                        m17358a(context, generatedAppGlideModuleM17361f);
                    }
                } finally {
                }
            }
        }
        return f15639n;
    }

    @Nullable
    /* renamed from: f */
    public static GeneratedAppGlideModule m17361f(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e11) {
            m17370z(e11);
            return null;
        } catch (InstantiationException e12) {
            m17370z(e12);
            return null;
        } catch (NoSuchMethodException e13) {
            m17370z(e13);
            return null;
        } catch (InvocationTargetException e14) {
            m17370z(e14);
            return null;
        }
    }

    @Nullable
    /* renamed from: l */
    public static File m17362l(@NonNull Context context) {
        return m17363m(context, "image_manager_disk_cache");
    }

    @NonNull
    /* renamed from: p */
    public static C5564r m17364p(@Nullable Context context) {
        C3114l.m5083e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m17360e(context).m17381o();
    }

    @VisibleForTesting
    @Deprecated
    /* renamed from: r */
    public static synchronized void m17366r(ComponentCallbacks2C5403c componentCallbacks2C5403c) {
        try {
            if (f15639n != null) {
                m17369y();
            }
            f15639n = componentCallbacks2C5403c;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: s */
    public static void m17367s(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        m17368t(context, new C5404d(), generatedAppGlideModule);
    }

    @VisibleForTesting
    /* renamed from: y */
    public static void m17369y() {
        synchronized (ComponentCallbacks2C5403c.class) {
            try {
                if (f15639n != null) {
                    f15639n.m17378j().getApplicationContext().unregisterComponentCallbacks(f15639n);
                    f15639n.f15641a.m17848m();
                }
                f15639n = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: z */
    public static void m17370z(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* renamed from: B */
    public void m17372B(ComponentCallbacks2C5415k componentCallbacks2C5415k) {
        synchronized (this.f15648h) {
            try {
                if (!this.f15648h.contains(componentCallbacks2C5415k)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f15648h.remove(componentCallbacks2C5415k);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    /* renamed from: g */
    public InterfaceC5444b m17375g() {
        return this.f15645e;
    }

    @NonNull
    /* renamed from: h */
    public InterfaceC5447e m17376h() {
        return this.f15642b;
    }

    /* renamed from: i */
    public InterfaceC5550d m17377i() {
        return this.f15647g;
    }

    @NonNull
    /* renamed from: j */
    public Context m17378j() {
        return this.f15644d.getBaseContext();
    }

    @NonNull
    /* renamed from: k */
    public C5409e m17379k() {
        return this.f15644d;
    }

    @NonNull
    /* renamed from: n */
    public Registry m17380n() {
        return this.f15644d.m17484i();
    }

    @NonNull
    /* renamed from: o */
    public C5564r m17381o() {
        return this.f15646f;
    }

    /* renamed from: v */
    public void m17383v(ComponentCallbacks2C5415k componentCallbacks2C5415k) {
        synchronized (this.f15648h) {
            try {
                if (this.f15648h.contains(componentCallbacks2C5415k)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f15648h.add(componentCallbacks2C5415k);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public boolean m17384w(@NonNull InterfaceC41863p<?> interfaceC41863p) {
        synchronized (this.f15648h) {
            try {
                Iterator<ComponentCallbacks2C5415k> it = this.f15648h.iterator();
                while (it.hasNext()) {
                    if (it.next().m17586Y(interfaceC41863p)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ComponentCallbacks2C5403c(@NonNull Context context, @NonNull C5468i c5468i, @NonNull InterfaceC38081j interfaceC38081j, @NonNull InterfaceC5447e interfaceC5447e, @NonNull InterfaceC5444b interfaceC5444b, @NonNull C5564r c5564r, @NonNull InterfaceC5550d interfaceC5550d, int i11, @NonNull a aVar, @NonNull Map<Class<?>, AbstractC5416l<?, ?>> map, @NonNull List<InterfaceC5575g<Object>> list, @NonNull List<InterfaceC41288c> list2, @Nullable AbstractC41286a abstractC41286a, @NonNull C5410f c5410f) {
        this.f15641a = c5468i;
        this.f15642b = interfaceC5447e;
        this.f15645e = interfaceC5444b;
        this.f15643c = interfaceC38081j;
        this.f15646f = c5564r;
        this.f15647g = interfaceC5550d;
        this.f15649i = aVar;
        this.f15644d = new C5409e(context, interfaceC5444b, C5413i.m17516d(this, list2, abstractC41286a), new C41858k(), aVar, map, list, c5468i, c5410f, i11);
    }

    @NonNull
    @Deprecated
    /* renamed from: C */
    public static ComponentCallbacks2C5415k m17352C(@NonNull Activity activity) {
        return m17364p(activity).m18185j(activity);
    }

    @NonNull
    @Deprecated
    /* renamed from: D */
    public static ComponentCallbacks2C5415k m17353D(@NonNull Fragment fragment) {
        return m17364p(fragment.getActivity()).m18186k(fragment);
    }

    @NonNull
    /* renamed from: E */
    public static ComponentCallbacks2C5415k m17354E(@NonNull Context context) {
        return m17364p(context).m18187l(context);
    }

    @NonNull
    /* renamed from: F */
    public static ComponentCallbacks2C5415k m17355F(@NonNull View view) {
        return m17364p(view.getContext()).m18188m(view);
    }

    @NonNull
    /* renamed from: G */
    public static ComponentCallbacks2C5415k m17356G(@NonNull androidx.fragment.app.Fragment fragment) {
        return m17364p(fragment.getContext()).m18189n(fragment);
    }

    @NonNull
    /* renamed from: H */
    public static ComponentCallbacks2C5415k m17357H(@NonNull FragmentActivity fragmentActivity) {
        return m17364p(fragmentActivity).m18190o(fragmentActivity);
    }

    @VisibleForTesting
    /* renamed from: d */
    public static void m17359d() {
        C5506b0.m17968d().m17979l();
    }

    @Nullable
    /* renamed from: m */
    public static File m17363m(@NonNull Context context, @NonNull String str) {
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
    public static void m17365q(@NonNull Context context, @NonNull C5404d c5404d) {
        GeneratedAppGlideModule generatedAppGlideModuleM17361f = m17361f(context);
        synchronized (ComponentCallbacks2C5403c.class) {
            try {
                if (f15639n != null) {
                    m17369y();
                }
                m17368t(context, c5404d, generatedAppGlideModuleM17361f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @GuardedBy("Glide.class")
    /* renamed from: t */
    public static void m17368t(@NonNull Context context, @NonNull C5404d c5404d, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        C5564r.b bVarMo17316e;
        Context applicationContext = context.getApplicationContext();
        List<InterfaceC41288c> listM167089a = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo17319c()) {
            listM167089a = new C41290e(applicationContext).m167089a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo17315d().isEmpty()) {
            Set<Class<?>> setMo17315d = generatedAppGlideModule.mo17315d();
            Iterator<InterfaceC41288c> it = listM167089a.iterator();
            while (it.hasNext()) {
                InterfaceC41288c next = it.next();
                if (setMo17315d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<InterfaceC41288c> it2 = listM167089a.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        if (generatedAppGlideModule != null) {
            bVarMo17316e = generatedAppGlideModule.mo17316e();
        } else {
            bVarMo17316e = null;
        }
        c5404d.m17405t(bVarMo17316e);
        Iterator<InterfaceC41288c> it3 = listM167089a.iterator();
        while (it3.hasNext()) {
            it3.next().mo17317a(applicationContext, c5404d);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo17317a(applicationContext, c5404d);
        }
        ComponentCallbacks2C5403c componentCallbacks2C5403cM17387b = c5404d.m17387b(applicationContext, listM167089a, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(componentCallbacks2C5403cM17387b);
        f15639n = componentCallbacks2C5403cM17387b;
    }

    /* renamed from: A */
    public void m17371A(int i11) {
        C3116n.m5085b();
        synchronized (this.f15648h) {
            try {
                Iterator<ComponentCallbacks2C5415k> it = this.f15648h.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f15643c.mo156787a(i11);
        this.f15642b.mo17712a(i11);
        this.f15645e.mo17693a(i11);
    }

    /* renamed from: b */
    public void m17373b() {
        C3116n.m5084a();
        this.f15641a.m17841e();
    }

    /* renamed from: c */
    public void m17374c() {
        C3116n.m5085b();
        this.f15643c.mo156793b();
        this.f15642b.mo17713b();
        this.f15645e.mo17694b();
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m17374c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        m17371A(i11);
    }

    @NonNull
    /* renamed from: x */
    public MemoryCategory m17385x(@NonNull MemoryCategory memoryCategory) {
        C3116n.m5085b();
        this.f15643c.mo156794c(memoryCategory.getMultiplier());
        this.f15642b.mo17714c(memoryCategory.getMultiplier());
        MemoryCategory memoryCategory2 = this.f15650j;
        this.f15650j = memoryCategory;
        return memoryCategory2;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
