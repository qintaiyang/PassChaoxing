package pl.droidsonroids.relinker;

import android.content.Context;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3209b;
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
import pl.droidsonroids.relinker.C6660d;
import q80.C6720f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6661e {

    /* renamed from: g */
    public static final String f20095g = "lib";

    /* renamed from: a */
    public final Set<String> f20096a;

    /* renamed from: b */
    public final C6660d.b f20097b;

    /* renamed from: c */
    public final C6660d.a f20098c;

    /* renamed from: d */
    public boolean f20099d;

    /* renamed from: e */
    public boolean f20100e;

    /* renamed from: f */
    public C6660d.d f20101f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: pl.droidsonroids.relinker.e$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$library;
        final /* synthetic */ C6660d.c val$listener;
        final /* synthetic */ String val$version;

        public a(Context context, String str, String str2, C6660d.c cVar) {
            this.val$context = context;
            this.val$library = str;
            this.val$version = str2;
            this.val$listener = cVar;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6661e.this.m21996j(this.val$context, this.val$library, this.val$version);
                this.val$listener.m21985a();
            } catch (UnsatisfiedLinkError e10) {
                this.val$listener.m21986b(e10);
            } catch (MissingLibraryException e11) {
                this.val$listener.m21986b(e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.e$b */
    public class b implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String f20102a;

        public b(String str) {
            this.f20102a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f20102a);
        }
    }

    public C6661e() {
        this(new C6662f(), new C6657a());
    }

    /* renamed from: c */
    public C6661e m21989c() {
        this.f20099d = true;
        return this;
    }

    /* renamed from: f */
    public void m21992f(Context context, String str) {
        m21994h(context, str, null, null);
    }

    /* renamed from: g */
    public void m21993g(Context context, String str, String str2) throws IOException {
        m21994h(context, str, str2, null);
    }

    /* renamed from: i */
    public void m21995i(Context context, String str, C6660d.c cVar) throws IOException {
        m21994h(context, str, null, cVar);
    }

    /* renamed from: n */
    public C6661e m22000n() {
        this.f20100e = true;
        return this;
    }

    public C6661e(C6660d.b bVar, C6660d.a aVar) {
        this.f20096a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f20097b = bVar;
        this.f20098c = aVar;
    }

    /* renamed from: d */
    public File m21990d(Context context) {
        return context.getDir(f20095g, 0);
    }

    /* renamed from: e */
    public File m21991e(Context context, String str, String str2) {
        String strMo21984d = this.f20097b.mo21984d(str);
        if (C6663g.m22001a(str2)) {
            return new File(m21990d(context), strMo21984d);
        }
        return new File(m21990d(context), strMo21984d + C3209b.f5673h + str2);
    }

    /* renamed from: h */
    public void m21994h(Context context, String str, String str2, C6660d.c cVar) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (C6663g.m22001a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        m21999m("Beginning load of %s...", str);
        if (cVar == null) {
            m21996j(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    /* renamed from: j */
    public final void m21996j(Context context, String str, String str2) throws IOException {
        C6661e c6661e;
        Context context2;
        C6720f c6720f;
        if (this.f20096a.contains(str) && !this.f20099d) {
            m21999m("%s already loaded previously!", str);
            return;
        }
        try {
            this.f20097b.loadLibrary(str);
            this.f20096a.add(str);
            m21999m("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e10) {
            m21999m("Loading the library normally failed: %s", Log.getStackTraceString(e10));
            m21999m("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileM21991e = m21991e(context, str, str2);
            if (!fileM21991e.exists() || this.f20099d) {
                if (this.f20099d) {
                    m21999m("Forcing a re-link of %s (%s)...", str, str2);
                }
                m21988b(context, str, str2);
                c6661e = this;
                context2 = context;
                this.f20098c.mo21968a(context2, this.f20097b.mo21982b(), this.f20097b.mo21984d(str), fileM21991e, c6661e);
            } else {
                c6661e = this;
                context2 = context;
            }
            try {
                if (c6661e.f20100e) {
                    try {
                        c6720f = new C6720f(fileM21991e);
                    } catch (Throwable th) {
                        th = th;
                        c6720f = null;
                    }
                    try {
                        List<String> listM22126h = c6720f.m22126h();
                        c6720f.close();
                        Iterator<String> it = listM22126h.iterator();
                        while (it.hasNext()) {
                            m21992f(context2, c6661e.f20097b.mo21981a(it.next()));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        c6720f.close();
                        throw th3;
                    }
                }
            } catch (IOException unused) {
            }
            c6661e.f20097b.mo21983c(fileM21991e.getAbsolutePath());
            c6661e.f20096a.add(str);
            m21999m("%s (%s) was re-linked!", str, str2);
        }
    }

    /* renamed from: k */
    public C6661e m21997k(C6660d.d dVar) {
        this.f20101f = dVar;
        return this;
    }

    /* renamed from: l */
    public void m21998l(String str) {
        C6660d.d dVar = this.f20101f;
        if (dVar != null) {
            dVar.log(str);
        }
    }

    /* renamed from: m */
    public void m21999m(String str, Object... objArr) {
        m21998l(String.format(Locale.US, str, objArr));
    }

    /* renamed from: b */
    public void m21988b(Context context, String str, String str2) {
        File fileM21990d = m21990d(context);
        File fileM21991e = m21991e(context, str, str2);
        File[] fileArrListFiles = fileM21990d.listFiles(new b(this.f20097b.mo21984d(str)));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (this.f20099d || !file.getAbsolutePath().equals(fileM21991e.getAbsolutePath())) {
                    file.delete();
                }
            }
        }
    }
}
