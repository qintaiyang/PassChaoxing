package top.zibin.luban;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: top.zibin.luban.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C40334e implements Handler.Callback {

    /* renamed from: i */
    public static final String f146923i = "Luban";

    /* renamed from: j */
    public static final String f146924j = "luban_disk_cache";

    /* renamed from: k */
    public static final int f146925k = 0;

    /* renamed from: l */
    public static final int f146926l = 1;

    /* renamed from: m */
    public static final int f146927m = 2;

    /* renamed from: a */
    public String f146928a;

    /* renamed from: b */
    public boolean f146929b;

    /* renamed from: c */
    public int f146930c;

    /* renamed from: d */
    public InterfaceC40336g f146931d;

    /* renamed from: e */
    public InterfaceC40335f f146932e;

    /* renamed from: f */
    public InterfaceC40331b f146933f;

    /* renamed from: g */
    public List<InterfaceC40333d> f146934g;

    /* renamed from: h */
    public Handler f146935h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: top.zibin.luban.e$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ InterfaceC40333d val$path;

        public a(Context context, InterfaceC40333d interfaceC40333d) {
            this.val$context = context;
            this.val$path = interfaceC40333d;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C40334e.this.f146935h.sendMessage(C40334e.this.f146935h.obtainMessage(1));
                C40334e.this.f146935h.sendMessage(C40334e.this.f146935h.obtainMessage(0, C40334e.this.m163748f(this.val$context, this.val$path)));
            } catch (IOException e11) {
                C40334e.this.f146935h.sendMessage(C40334e.this.f146935h.obtainMessage(2, e11));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: top.zibin.luban.e$b */
    public static class b {

        /* renamed from: a */
        public Context f146936a;

        /* renamed from: b */
        public String f146937b;

        /* renamed from: c */
        public boolean f146938c;

        /* renamed from: e */
        public InterfaceC40336g f146940e;

        /* renamed from: f */
        public InterfaceC40335f f146941f;

        /* renamed from: g */
        public InterfaceC40331b f146942g;

        /* renamed from: d */
        public int f146939d = 100;

        /* renamed from: h */
        public List<InterfaceC40333d> f146943h = new ArrayList();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$a */
        public class a implements InterfaceC40333d {

            /* renamed from: a */
            public final /* synthetic */ File f146944a;

            public a(File file) {
                this.f146944a = file;
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public String getPath() {
                return this.f146944a.getAbsolutePath();
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public InputStream open() throws IOException {
                return new FileInputStream(this.f146944a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$b, reason: collision with other inner class name */
        public class C42319b implements InterfaceC40333d {

            /* renamed from: a */
            public final /* synthetic */ String f146946a;

            public C42319b(String str) {
                this.f146946a = str;
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public String getPath() {
                return this.f146946a;
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public InputStream open() throws IOException {
                return new FileInputStream(this.f146946a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$c */
        public class c implements InterfaceC40333d {

            /* renamed from: a */
            public final /* synthetic */ Uri f146948a;

            public c(Uri uri) {
                this.f146948a = uri;
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public String getPath() {
                return this.f146948a.getPath();
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public InputStream open() throws IOException {
                return b.this.f146936a.getContentResolver().openInputStream(this.f146948a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$d */
        public class d implements InterfaceC40333d {

            /* renamed from: a */
            public final /* synthetic */ String f146950a;

            public d(String str) {
                this.f146950a = str;
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public String getPath() {
                return this.f146950a;
            }

            @Override // top.zibin.luban.InterfaceC40333d
            public InputStream open() throws IOException {
                return new FileInputStream(this.f146950a);
            }
        }

        /* renamed from: h */
        public final C40334e m163762h() {
            return new C40334e(this, null);
        }

        /* renamed from: i */
        public b m163763i(InterfaceC40331b interfaceC40331b) {
            this.f146942g = interfaceC40331b;
            return this;
        }

        /* renamed from: l */
        public b m163766l(int i11) {
            this.f146939d = i11;
            return this;
        }

        /* renamed from: n */
        public b m163768n(Uri uri) {
            this.f146943h.add(new c(uri));
            return this;
        }

        /* renamed from: o */
        public b m163769o(File file) {
            this.f146943h.add(new a(file));
            return this;
        }

        /* renamed from: p */
        public b m163770p(String str) {
            this.f146943h.add(new C42319b(str));
            return this;
        }

        /* renamed from: r */
        public b m163772r(InterfaceC40333d interfaceC40333d) {
            this.f146943h.add(interfaceC40333d);
            return this;
        }

        /* renamed from: t */
        public b m163774t(InterfaceC40335f interfaceC40335f) {
            this.f146941f = interfaceC40335f;
            return this;
        }

        /* renamed from: u */
        public b m163775u(boolean z11) {
            this.f146938c = z11;
            return this;
        }

        /* renamed from: v */
        public b m163776v(InterfaceC40336g interfaceC40336g) {
            this.f146940e = interfaceC40336g;
            return this;
        }

        /* renamed from: w */
        public b m163777w(String str) {
            this.f146937b = str;
            return this;
        }

        public b(Context context) {
            this.f146936a = context;
        }

        /* renamed from: j */
        public File m163764j(String str) throws IOException {
            return m163762h().m163749g(new d(str), this.f146936a);
        }

        /* renamed from: k */
        public List<File> m163765k() throws IOException {
            return m163762h().m163750h(this.f146936a);
        }

        /* renamed from: m */
        public void m163767m() {
            m163762h().m163754m(this.f146936a);
        }

        /* renamed from: q */
        public <T> b m163771q(List<T> list) {
            for (T t11 : list) {
                if (t11 instanceof String) {
                    m163770p((String) t11);
                } else if (t11 instanceof File) {
                    m163769o((File) t11);
                } else if (t11 instanceof Uri) {
                    m163768n((Uri) t11);
                } else {
                    throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                }
            }
            return this;
        }

        /* renamed from: s */
        public b m163773s(int i11) {
            return this;
        }
    }

    public /* synthetic */ C40334e(b bVar, a aVar) {
        this(bVar);
    }

    public C40334e(b bVar) {
        this.f146928a = bVar.f146937b;
        this.f146931d = bVar.f146940e;
        this.f146934g = bVar.f146943h;
        this.f146932e = bVar.f146941f;
        this.f146930c = bVar.f146939d;
        this.f146933f = bVar.f146942g;
        this.f146935h = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: n */
    public static b m163747n(Context context) {
        return new b(context);
    }

    /* renamed from: f */
    public final File m163748f(Context context, InterfaceC40333d interfaceC40333d) throws IOException {
        Checker checker = Checker.SINGLE;
        File fileM163752k = m163752k(context, checker.extSuffix(interfaceC40333d));
        InterfaceC40336g interfaceC40336g = this.f146931d;
        if (interfaceC40336g != null) {
            fileM163752k = m163753l(context, interfaceC40336g.m163779a(interfaceC40333d.getPath()));
        }
        InterfaceC40331b interfaceC40331b = this.f146933f;
        return interfaceC40331b != null ? (interfaceC40331b.m163737d(interfaceC40333d.getPath()) && checker.needCompress(this.f146930c, interfaceC40333d.getPath())) ? new C40332c(interfaceC40333d, fileM163752k, this.f146929b).m163738a() : new File(interfaceC40333d.getPath()) : checker.needCompress(this.f146930c, interfaceC40333d.getPath()) ? new C40332c(interfaceC40333d, fileM163752k, this.f146929b).m163738a() : new File(interfaceC40333d.getPath());
    }

    /* renamed from: g */
    public final File m163749g(InterfaceC40333d interfaceC40333d, Context context) throws IOException {
        return new C40332c(interfaceC40333d, m163752k(context, Checker.SINGLE.extSuffix(interfaceC40333d)), this.f146929b).m163738a();
    }

    /* renamed from: h */
    public final List<File> m163750h(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC40333d> it = this.f146934g.iterator();
        while (it.hasNext()) {
            arrayList.add(m163748f(context, it.next()));
            it.remove();
        }
        return arrayList;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        InterfaceC40335f interfaceC40335f = this.f146932e;
        if (interfaceC40335f == null) {
            return false;
        }
        int i11 = message.what;
        if (i11 == 0) {
            interfaceC40335f.m163778a((File) message.obj);
        } else if (i11 == 1) {
            interfaceC40335f.onStart();
        } else if (i11 == 2) {
            interfaceC40335f.onError((Throwable) message.obj);
        }
        return false;
    }

    /* renamed from: i */
    public final File m163751i(Context context) {
        return m163746j(context, f146924j);
    }

    /* renamed from: k */
    public final File m163752k(Context context, String str) {
        if (TextUtils.isEmpty(this.f146928a)) {
            this.f146928a = m163751i(context).getAbsolutePath();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f146928a);
        sb2.append("/");
        sb2.append(System.currentTimeMillis());
        sb2.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = C19747o.f72588d;
        }
        sb2.append(str);
        return new File(sb2.toString());
    }

    /* renamed from: l */
    public final File m163753l(Context context, String str) {
        if (TextUtils.isEmpty(this.f146928a)) {
            this.f146928a = m163751i(context).getAbsolutePath();
        }
        return new File(this.f146928a + "/" + str);
    }

    /* renamed from: m */
    public final void m163754m(Context context) {
        List<InterfaceC40333d> list = this.f146934g;
        if (list == null || (list.size() == 0 && this.f146932e != null)) {
            this.f146932e.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<InterfaceC40333d> it = this.f146934g.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new a(context, it.next()));
            it.remove();
        }
    }

    /* renamed from: j */
    public static File m163746j(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (!file.mkdirs() && (!file.exists() || !file.isDirectory())) {
                return null;
            }
            return file;
        }
        if (Log.isLoggable(f146923i, 6)) {
            Log.e(f146923i, "default disk cache dir is null");
        }
        return null;
    }
}
