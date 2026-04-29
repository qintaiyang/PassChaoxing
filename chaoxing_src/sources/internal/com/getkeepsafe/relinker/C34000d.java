package internal.com.getkeepsafe.relinker;

import android.content.Context;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import internal.com.getkeepsafe.relinker.C33999c;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import v30.C40639f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: internal.com.getkeepsafe.relinker.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C34000d {

    /* renamed from: g */
    public static final String f129509g = "lib";

    /* renamed from: a */
    public final Set<String> f129510a;

    /* renamed from: b */
    public final C33999c.b f129511b;

    /* renamed from: c */
    public final C33999c.a f129512c;

    /* renamed from: d */
    public boolean f129513d;

    /* renamed from: e */
    public boolean f129514e;

    /* renamed from: f */
    public C33999c.d f129515f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: internal.com.getkeepsafe.relinker.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$library;
        final /* synthetic */ C33999c.c val$listener;
        final /* synthetic */ String val$version;

        public a(Context context, String str, String str2, C33999c.c cVar) {
            this.val$context = context;
            this.val$library = str;
            this.val$version = str2;
            this.val$listener = cVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C34000d.this.m137310j(this.val$context, this.val$library, this.val$version);
                this.val$listener.m137299a();
            } catch (MissingLibraryException e11) {
                this.val$listener.m137300b(e11);
            } catch (UnsatisfiedLinkError e12) {
                this.val$listener.m137300b(e12);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: internal.com.getkeepsafe.relinker.d$b */
    public class b implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String f129516a;

        public b(String str) {
            this.f129516a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f129516a);
        }
    }

    public C34000d() {
        this(new C34001e(), new C33997a());
    }

    /* renamed from: c */
    public C34000d m137303c() {
        this.f129513d = true;
        return this;
    }

    /* renamed from: f */
    public void m137306f(Context context, String str) {
        m137309i(context, str, null, null);
    }

    /* renamed from: g */
    public void m137307g(Context context, String str, C33999c.c cVar) {
        m137309i(context, str, null, cVar);
    }

    /* renamed from: h */
    public void m137308h(Context context, String str, String str2) {
        m137309i(context, str, str2, null);
    }

    /* renamed from: n */
    public C34000d m137314n() {
        this.f129514e = true;
        return this;
    }

    public C34000d(C33999c.b bVar, C33999c.a aVar) {
        this.f129510a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f129511b = bVar;
        this.f129512c = aVar;
    }

    /* renamed from: d */
    public File m137304d(Context context) {
        return context.getDir("lib", 0);
    }

    /* renamed from: e */
    public File m137305e(Context context, String str, String str2) {
        String strMo137298d = this.f129511b.mo137298d(str);
        if (C34002f.m137315a(str2)) {
            return new File(m137304d(context), strMo137298d);
        }
        return new File(m137304d(context), strMo137298d + C3734b.f7400h + str2);
    }

    /* renamed from: i */
    public void m137309i(Context context, String str, String str2, C33999c.c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (C34002f.m137315a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        m137313m("Beginning load of %s...", str);
        if (cVar == null) {
            m137310j(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    /* renamed from: j */
    public final void m137310j(Context context, String str, String str2) throws Throwable {
        C34000d c34000d;
        Context context2;
        C40639f c40639f;
        if (this.f129510a.contains(str) && !this.f129513d) {
            m137313m("%s already loaded previously!", str);
            return;
        }
        try {
            this.f129511b.loadLibrary(str);
            this.f129510a.add(str);
            m137313m("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e11) {
            m137313m("Loading the library normally failed: %s", Log.getStackTraceString(e11));
            m137313m("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileM137305e = m137305e(context, str, str2);
            if (!fileM137305e.exists() || this.f129513d) {
                if (this.f129513d) {
                    m137313m("Forcing a re-link of %s (%s)...", str, str2);
                }
                m137302b(context, str, str2);
                c34000d = this;
                context2 = context;
                this.f129512c.mo137282a(context2, this.f129511b.mo137296b(), this.f129511b.mo137298d(str), fileM137305e, c34000d);
            } else {
                c34000d = this;
                context2 = context;
            }
            try {
                if (c34000d.f129514e) {
                    try {
                        c40639f = new C40639f(fileM137305e);
                    } catch (Throwable th2) {
                        th = th2;
                        c40639f = null;
                    }
                    try {
                        List<String> listM165320h = c40639f.m165320h();
                        c40639f.close();
                        Iterator<String> it = listM165320h.iterator();
                        while (it.hasNext()) {
                            m137306f(context2, c34000d.f129511b.mo137295a(it.next()));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Throwable th4 = th;
                        c40639f.close();
                        throw th4;
                    }
                }
            } catch (IOException unused) {
            }
            c34000d.f129511b.mo137297c(fileM137305e.getAbsolutePath());
            c34000d.f129510a.add(str);
            m137313m("%s (%s) was re-linked!", str, str2);
        }
    }

    /* renamed from: k */
    public C34000d m137311k(C33999c.d dVar) {
        this.f129515f = dVar;
        return this;
    }

    /* renamed from: l */
    public void m137312l(String str) {
        C33999c.d dVar = this.f129515f;
        if (dVar != null) {
            dVar.log(str);
        }
    }

    /* renamed from: m */
    public void m137313m(String str, Object... objArr) {
        m137312l(String.format(Locale.US, str, objArr));
    }

    /* renamed from: b */
    public void m137302b(Context context, String str, String str2) {
        File fileM137304d = m137304d(context);
        File fileM137305e = m137305e(context, str, str2);
        File[] fileArrListFiles = fileM137304d.listFiles(new b(this.f129511b.mo137298d(str)));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (this.f129513d || !file.getAbsolutePath().equals(fileM137305e.getAbsolutePath())) {
                    file.delete();
                }
            }
        }
    }
}
