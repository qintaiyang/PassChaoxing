package pl.droidsonroids.relinker;

import android.content.Context;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import pl.droidsonroids.relinker.C39110d;
import q80.C39253f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39111e {

    /* renamed from: g */
    public static final String f142223g = "lib";

    /* renamed from: a */
    public final Set<String> f142224a;

    /* renamed from: b */
    public final C39110d.b f142225b;

    /* renamed from: c */
    public final C39110d.a f142226c;

    /* renamed from: d */
    public boolean f142227d;

    /* renamed from: e */
    public boolean f142228e;

    /* renamed from: f */
    public C39110d.d f142229f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: pl.droidsonroids.relinker.e$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$library;
        final /* synthetic */ C39110d.c val$listener;
        final /* synthetic */ String val$version;

        public a(Context context, String str, String str2, C39110d.c cVar) {
            this.val$context = context;
            this.val$library = str;
            this.val$version = str2;
            this.val$listener = cVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39111e.this.m159260j(this.val$context, this.val$library, this.val$version);
                this.val$listener.m159249a();
            } catch (UnsatisfiedLinkError e11) {
                this.val$listener.m159250b(e11);
            } catch (MissingLibraryException e12) {
                this.val$listener.m159250b(e12);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.e$b */
    public class b implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String f142230a;

        public b(String str) {
            this.f142230a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f142230a);
        }
    }

    public C39111e() {
        this(new C39112f(), new C39107a());
    }

    /* renamed from: c */
    public C39111e m159253c() {
        this.f142227d = true;
        return this;
    }

    /* renamed from: f */
    public void m159256f(Context context, String str) {
        m159258h(context, str, null, null);
    }

    /* renamed from: g */
    public void m159257g(Context context, String str, String str2) {
        m159258h(context, str, str2, null);
    }

    /* renamed from: i */
    public void m159259i(Context context, String str, C39110d.c cVar) {
        m159258h(context, str, null, cVar);
    }

    /* renamed from: n */
    public C39111e m159264n() {
        this.f142228e = true;
        return this;
    }

    public C39111e(C39110d.b bVar, C39110d.a aVar) {
        this.f142224a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f142225b = bVar;
        this.f142226c = aVar;
    }

    /* renamed from: d */
    public File m159254d(Context context) {
        return context.getDir("lib", 0);
    }

    /* renamed from: e */
    public File m159255e(Context context, String str, String str2) {
        String strMo159248d = this.f142225b.mo159248d(str);
        if (C39113g.m159265a(str2)) {
            return new File(m159254d(context), strMo159248d);
        }
        return new File(m159254d(context), strMo159248d + C3734b.f7400h + str2);
    }

    /* renamed from: h */
    public void m159258h(Context context, String str, String str2, C39110d.c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (C39113g.m159265a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        m159263m("Beginning load of %s...", str);
        if (cVar == null) {
            m159260j(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    /* renamed from: j */
    public final void m159260j(Context context, String str, String str2) throws Throwable {
        C39111e c39111e;
        Context context2;
        C39253f c39253f;
        if (this.f142224a.contains(str) && !this.f142227d) {
            m159263m("%s already loaded previously!", str);
            return;
        }
        try {
            this.f142225b.loadLibrary(str);
            this.f142224a.add(str);
            m159263m("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e11) {
            m159263m("Loading the library normally failed: %s", Log.getStackTraceString(e11));
            m159263m("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileM159255e = m159255e(context, str, str2);
            if (!fileM159255e.exists() || this.f142227d) {
                if (this.f142227d) {
                    m159263m("Forcing a re-link of %s (%s)...", str, str2);
                }
                m159252b(context, str, str2);
                c39111e = this;
                context2 = context;
                this.f142226c.mo159232a(context2, this.f142225b.mo159246b(), this.f142225b.mo159248d(str), fileM159255e, c39111e);
            } else {
                c39111e = this;
                context2 = context;
            }
            try {
                if (c39111e.f142228e) {
                    try {
                        c39253f = new C39253f(fileM159255e);
                    } catch (Throwable th2) {
                        th = th2;
                        c39253f = null;
                    }
                    try {
                        List<String> listM159693h = c39253f.m159693h();
                        c39253f.close();
                        Iterator<String> it = listM159693h.iterator();
                        while (it.hasNext()) {
                            m159256f(context2, c39111e.f142225b.mo159245a(it.next()));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Throwable th4 = th;
                        c39253f.close();
                        throw th4;
                    }
                }
            } catch (IOException unused) {
            }
            c39111e.f142225b.mo159247c(fileM159255e.getAbsolutePath());
            c39111e.f142224a.add(str);
            m159263m("%s (%s) was re-linked!", str, str2);
        }
    }

    /* renamed from: k */
    public C39111e m159261k(C39110d.d dVar) {
        this.f142229f = dVar;
        return this;
    }

    /* renamed from: l */
    public void m159262l(String str) {
        C39110d.d dVar = this.f142229f;
        if (dVar != null) {
            dVar.log(str);
        }
    }

    /* renamed from: m */
    public void m159263m(String str, Object... objArr) {
        m159262l(String.format(Locale.US, str, objArr));
    }

    /* renamed from: b */
    public void m159252b(Context context, String str, String str2) {
        File fileM159254d = m159254d(context);
        File fileM159255e = m159255e(context, str, str2);
        File[] fileArrListFiles = fileM159254d.listFiles(new b(this.f142225b.mo159248d(str)));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (this.f142227d || !file.getAbsolutePath().equals(fileM159255e.getAbsolutePath())) {
                    file.delete();
                }
            }
        }
    }
}
