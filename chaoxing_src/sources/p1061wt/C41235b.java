package p1061wt;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32534r;
import ie.C33960f;
import ie.C33964j;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import p1098xt.C41473a;
import p1098xt.C41483k;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import yt.C41771i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41235b {

    /* renamed from: d */
    public static volatile C41235b f149726d;

    /* renamed from: a */
    public volatile C41483k f149727a;

    /* renamed from: b */
    public volatile boolean f149728b = false;

    /* renamed from: c */
    public final Object f149729c = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wt.b$a */
    public class a implements Callback {

        /* renamed from: a */
        public final /* synthetic */ String f149730a;

        /* renamed from: b */
        public final /* synthetic */ Context f149731b;

        public a(final String val$path, final Context val$context) {
            this.f149730a = val$path;
            this.f149731b = val$context;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            if (response.isSuccessful()) {
                String strM166763p = C41235b.this.m166763p(response, this.f149730a);
                if (TextUtils.isEmpty(strM166763p)) {
                    C41235b.this.m166760m();
                } else {
                    C41235b.this.m166761n(this.f149731b, strM166763p);
                }
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wt.b$b */
    public class b implements InterfaceC40499d<C41483k> {
        public b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(C41483k value) {
            synchronized (C41235b.this.f149729c) {
                C41235b.this.f149727a = value;
                C41235b.this.f149728b = false;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            synchronized (C41235b.this.f149729c) {
                C41235b.this.f149728b = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: wt.b$c */
    public class c implements InterfaceC40498c<C41483k> {

        /* renamed from: a */
        public final /* synthetic */ String f149734a;

        /* renamed from: b */
        public final /* synthetic */ Context f149735b;

        public c(final String val$filePath, final Context val$context) {
            this.f149734a = val$filePath;
            this.f149735b = val$context;
        }

        /* renamed from: a */
        public C41483k m166765a() {
            C41483k c41483kM166747c;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f149734a.startsWith("assets://")) {
                c41483kM166747c = C41234a.m166745a(this.f149735b, this.f149734a);
            } else {
                c41483kM166747c = C41234a.m166747c(this.f149734a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c41483kM166747c;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ C41483k doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C41483k c41483kM166765a = m166765a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c41483kM166765a;
        }
    }

    /* renamed from: g */
    public static C41235b m166753g() {
        if (f149726d == null) {
            synchronized (C41235b.class) {
                try {
                    if (f149726d == null) {
                        f149726d = new C41235b();
                    }
                } finally {
                }
            }
        }
        return f149726d;
    }

    /* renamed from: f */
    public void m166754f() {
        synchronized (this.f149729c) {
            this.f149727a = null;
            this.f149728b = false;
        }
    }

    /* renamed from: i */
    public String m166756i(int currentTime) {
        C41483k c41483k = this.f149727a;
        if (c41483k != null) {
            for (C41473a c41473a : c41483k.f150815i.values()) {
                if (currentTime > c41473a.f150793c.f150806a && currentTime <= c41473a.f150794d.f150806a) {
                    return C33960f.m137127c(c41473a.f150795e) ? "" : c41473a.f150795e;
                }
                int i11 = c41473a.f150794d.f150806a;
            }
        }
        return "";
    }

    /* renamed from: j */
    public void m166757j(Context context, String url) {
        m166758k(context, url, "");
    }

    /* renamed from: l */
    public boolean m166759l() {
        return this.f149728b;
    }

    /* renamed from: n */
    public final void m166761n(Context context, String filePath) {
        synchronized (this.f149729c) {
            this.f149728b = true;
        }
        C40496a.m164887c().mo31222a(new c(filePath, context)).mo31205b(new b());
    }

    /* renamed from: o */
    public void m166762o() {
        synchronized (this.f149729c) {
            try {
                if (!this.f149728b) {
                    this.f149727a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public void m166755h(Context context, String url, final String path) {
        C32534r.m132426a().m133386b().newCall(new Request.Builder().url(url).build()).enqueue(new a(path, context));
    }

    /* renamed from: k */
    public void m166758k(Context context, String url, String name) {
        String str;
        boolean z11;
        if (!TextUtils.isEmpty(url)) {
            if (!url.startsWith("http") && !url.startsWith("https")) {
                str = url;
                z11 = true;
            } else {
                String strM137169c = C33964j.m137169c(url);
                if (C33960f.m137127c(name)) {
                    name = url.substring(url.lastIndexOf(C3734b.f7400h), url.length());
                }
                str = C41771i.m168979b(context) + strM137169c + name;
                z11 = false;
            }
            if (!new File(str).exists() && !url.startsWith("assets://")) {
                if (!z11) {
                    m166755h(context, url, str);
                    return;
                }
                return;
            }
            m166761n(context, str);
        }
    }

    /* renamed from: p */
    public final String m166763p(Response response, String path) throws IOException {
        try {
            InputStream inputStreamByteStream = response.body().byteStream();
            File file = new File(path);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStreamByteStream.read(bArr);
                if (i11 != -1) {
                    fileOutputStream.write(bArr, 0, i11);
                } else {
                    inputStreamByteStream.close();
                    fileOutputStream.close();
                    return path;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: m */
    public final void m166760m() {
    }
}
