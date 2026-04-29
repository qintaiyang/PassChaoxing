package top.zibin.luban;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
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
public class C7335e implements Handler.Callback {

    /* renamed from: i */
    public static final String f22859i = "Luban";

    /* renamed from: j */
    public static final String f22860j = "luban_disk_cache";

    /* renamed from: k */
    public static final int f22861k = 0;

    /* renamed from: l */
    public static final int f22862l = 1;

    /* renamed from: m */
    public static final int f22863m = 2;

    /* renamed from: a */
    public String f22864a;

    /* renamed from: b */
    public boolean f22865b;

    /* renamed from: c */
    public int f22866c;

    /* renamed from: d */
    public InterfaceC7337g f22867d;

    /* renamed from: e */
    public InterfaceC7336f f22868e;

    /* renamed from: f */
    public InterfaceC7332b f22869f;

    /* renamed from: g */
    public List<InterfaceC7334d> f22870g;

    /* renamed from: h */
    public Handler f22871h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: top.zibin.luban.e$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ InterfaceC7334d val$path;

        public a(Context context, InterfaceC7334d interfaceC7334d) {
            this.val$context = context;
            this.val$path = interfaceC7334d;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C7335e.this.f22871h.sendMessage(C7335e.this.f22871h.obtainMessage(1));
                C7335e.this.f22871h.sendMessage(C7335e.this.f22871h.obtainMessage(0, C7335e.this.m24503f(this.val$context, this.val$path)));
            } catch (IOException e10) {
                C7335e.this.f22871h.sendMessage(C7335e.this.f22871h.obtainMessage(2, e10));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: top.zibin.luban.e$b */
    public static class b {

        /* renamed from: a */
        public Context f22872a;

        /* renamed from: b */
        public String f22873b;

        /* renamed from: c */
        public boolean f22874c;

        /* renamed from: e */
        public InterfaceC7337g f22876e;

        /* renamed from: f */
        public InterfaceC7336f f22877f;

        /* renamed from: g */
        public InterfaceC7332b f22878g;

        /* renamed from: d */
        public int f22875d = 100;

        /* renamed from: h */
        public List<InterfaceC7334d> f22879h = new ArrayList();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$a */
        public class a implements InterfaceC7334d {

            /* renamed from: a */
            public final /* synthetic */ File f22880a;

            public a(File file) {
                this.f22880a = file;
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public String getPath() {
                return this.f22880a.getAbsolutePath();
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public InputStream open() throws IOException {
                return new FileInputStream(this.f22880a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$b, reason: collision with other inner class name */
        public class C8031b implements InterfaceC7334d {

            /* renamed from: a */
            public final /* synthetic */ String f22882a;

            public C8031b(String str) {
                this.f22882a = str;
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public String getPath() {
                return this.f22882a;
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public InputStream open() throws IOException {
                return new FileInputStream(this.f22882a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$c */
        public class c implements InterfaceC7334d {

            /* renamed from: a */
            public final /* synthetic */ Uri f22884a;

            public c(Uri uri) {
                this.f22884a = uri;
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public String getPath() {
                return this.f22884a.getPath();
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public InputStream open() throws IOException {
                return b.this.f22872a.getContentResolver().openInputStream(this.f22884a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: top.zibin.luban.e$b$d */
        public class d implements InterfaceC7334d {

            /* renamed from: a */
            public final /* synthetic */ String f22886a;

            public d(String str) {
                this.f22886a = str;
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public String getPath() {
                return this.f22886a;
            }

            @Override // top.zibin.luban.InterfaceC7334d
            public InputStream open() throws IOException {
                return new FileInputStream(this.f22886a);
            }
        }

        /* renamed from: h */
        public final C7335e m24517h() {
            return new C7335e(this, null);
        }

        /* renamed from: i */
        public b m24518i(InterfaceC7332b interfaceC7332b) {
            this.f22878g = interfaceC7332b;
            return this;
        }

        /* renamed from: l */
        public b m24521l(int i9) {
            this.f22875d = i9;
            return this;
        }

        /* renamed from: n */
        public b m24523n(Uri uri) {
            this.f22879h.add(new c(uri));
            return this;
        }

        /* renamed from: o */
        public b m24524o(File file) {
            this.f22879h.add(new a(file));
            return this;
        }

        /* renamed from: p */
        public b m24525p(String str) {
            this.f22879h.add(new C8031b(str));
            return this;
        }

        /* renamed from: r */
        public b m24527r(InterfaceC7334d interfaceC7334d) {
            this.f22879h.add(interfaceC7334d);
            return this;
        }

        /* renamed from: t */
        public b m24529t(InterfaceC7336f interfaceC7336f) {
            this.f22877f = interfaceC7336f;
            return this;
        }

        /* renamed from: u */
        public b m24530u(boolean z9) {
            this.f22874c = z9;
            return this;
        }

        /* renamed from: v */
        public b m24531v(InterfaceC7337g interfaceC7337g) {
            this.f22876e = interfaceC7337g;
            return this;
        }

        /* renamed from: w */
        public b m24532w(String str) {
            this.f22873b = str;
            return this;
        }

        public b(Context context) {
            this.f22872a = context;
        }

        /* renamed from: j */
        public File m24519j(String str) throws IOException {
            return m24517h().m24504g(new d(str), this.f22872a);
        }

        /* renamed from: k */
        public List<File> m24520k() throws IOException {
            return m24517h().m24505h(this.f22872a);
        }

        /* renamed from: m */
        public void m24522m() {
            m24517h().m24509m(this.f22872a);
        }

        /* renamed from: q */
        public <T> b m24526q(List<T> list) {
            for (T t9 : list) {
                if (t9 instanceof String) {
                    m24525p((String) t9);
                } else if (t9 instanceof File) {
                    m24524o((File) t9);
                } else if (t9 instanceof Uri) {
                    m24523n((Uri) t9);
                } else {
                    throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                }
            }
            return this;
        }

        /* renamed from: s */
        public b m24528s(int i9) {
            return this;
        }
    }

    public /* synthetic */ C7335e(b bVar, a aVar) {
        this(bVar);
    }

    public C7335e(b bVar) {
        this.f22864a = bVar.f22873b;
        this.f22867d = bVar.f22876e;
        this.f22870g = bVar.f22879h;
        this.f22868e = bVar.f22877f;
        this.f22866c = bVar.f22875d;
        this.f22869f = bVar.f22878g;
        this.f22871h = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: n */
    public static b m24502n(Context context) {
        return new b(context);
    }

    /* renamed from: f */
    public final File m24503f(Context context, InterfaceC7334d interfaceC7334d) throws IOException {
        Checker checker = Checker.SINGLE;
        File fileM24507k = m24507k(context, checker.extSuffix(interfaceC7334d));
        InterfaceC7337g interfaceC7337g = this.f22867d;
        if (interfaceC7337g != null) {
            fileM24507k = m24508l(context, interfaceC7337g.m24534a(interfaceC7334d.getPath()));
        }
        InterfaceC7332b interfaceC7332b = this.f22869f;
        return interfaceC7332b != null ? (interfaceC7332b.m24492d(interfaceC7334d.getPath()) && checker.needCompress(this.f22866c, interfaceC7334d.getPath())) ? new C7333c(interfaceC7334d, fileM24507k, this.f22865b).m24493a() : new File(interfaceC7334d.getPath()) : checker.needCompress(this.f22866c, interfaceC7334d.getPath()) ? new C7333c(interfaceC7334d, fileM24507k, this.f22865b).m24493a() : new File(interfaceC7334d.getPath());
    }

    /* renamed from: g */
    public final File m24504g(InterfaceC7334d interfaceC7334d, Context context) throws IOException {
        return new C7333c(interfaceC7334d, m24507k(context, Checker.SINGLE.extSuffix(interfaceC7334d)), this.f22865b).m24493a();
    }

    /* renamed from: h */
    public final List<File> m24505h(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC7334d> it = this.f22870g.iterator();
        while (it.hasNext()) {
            arrayList.add(m24503f(context, it.next()));
            it.remove();
        }
        return arrayList;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        InterfaceC7336f interfaceC7336f = this.f22868e;
        if (interfaceC7336f == null) {
            return false;
        }
        int i9 = message.what;
        if (i9 == 0) {
            interfaceC7336f.m24533a((File) message.obj);
        } else if (i9 == 1) {
            interfaceC7336f.onStart();
        } else if (i9 == 2) {
            interfaceC7336f.onError((Throwable) message.obj);
        }
        return false;
    }

    /* renamed from: i */
    public final File m24506i(Context context) {
        return m24501j(context, f22860j);
    }

    /* renamed from: k */
    public final File m24507k(Context context, String str) {
        if (TextUtils.isEmpty(this.f22864a)) {
            this.f22864a = m24506i(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f22864a);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    /* renamed from: l */
    public final File m24508l(Context context, String str) {
        if (TextUtils.isEmpty(this.f22864a)) {
            this.f22864a = m24506i(context).getAbsolutePath();
        }
        return new File(this.f22864a + "/" + str);
    }

    /* renamed from: m */
    public final void m24509m(Context context) {
        List<InterfaceC7334d> list = this.f22870g;
        if (list == null || (list.size() == 0 && this.f22868e != null)) {
            this.f22868e.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<InterfaceC7334d> it = this.f22870g.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new a(context, it.next()));
            it.remove();
        }
    }

    /* renamed from: j */
    public static File m24501j(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (!file.mkdirs() && (!file.exists() || !file.isDirectory())) {
                return null;
            }
            return file;
        }
        if (Log.isLoggable(f22859i, 6)) {
            Log.e(f22859i, "default disk cache dir is null");
        }
        return null;
    }
}
