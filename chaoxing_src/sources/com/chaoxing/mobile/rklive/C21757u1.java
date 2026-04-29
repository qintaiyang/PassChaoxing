package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26099e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import java.io.File;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rklive.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21757u1 {

    /* renamed from: a */
    public static final ExecutorService f80256a = Executors.newCachedThreadPool();

    /* renamed from: b */
    public static final Set<String> f80257b = new CopyOnWriteArraySet();

    /* renamed from: c */
    public static final Handler f80258c = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.rklive.u1$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$dest;
        final /* synthetic */ b val$onRkZipListener;
        final /* synthetic */ String val$password;
        final /* synthetic */ String val$tag;
        final /* synthetic */ File val$zipFile;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.rklive.u1$a$a, reason: collision with other inner class name */
        public class RunnableC42148a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42148a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b bVar = a.this.val$onRkZipListener;
                if (bVar != null) {
                    bVar.onStart();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.rklive.u1$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                b bVar = aVar.val$onRkZipListener;
                if (bVar != null) {
                    bVar.mo85612a(aVar.val$tag);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.rklive.u1$a$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                b bVar = aVar.val$onRkZipListener;
                if (bVar != null) {
                    bVar.onError(aVar.val$tag);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final b val$onRkZipListener, final File val$zipFile, final String val$password, final String val$dest, final String val$tag, final Context val$context) {
            this.val$onRkZipListener = val$onRkZipListener;
            this.val$zipFile = val$zipFile;
            this.val$password = val$password;
            this.val$dest = val$dest;
            this.val$tag = val$tag;
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] fileArrM91561f;
            NBSRunnableInstrumentation.preRunMethod(this);
            C21757u1.f80258c.post(new RunnableC42148a());
            String strM86090d = "";
            try {
                strM86090d = C21757u1.m86090d(this.val$zipFile.getPath());
                if (!TextUtils.isEmpty(this.val$password) && (fileArrM91561f = C22803x0.m91561f(this.val$zipFile, this.val$dest, this.val$password)) != null && fileArrM91561f.length > 0) {
                    this.val$zipFile.delete();
                }
                C21757u1.f80257b.remove(this.val$tag);
                C21757u1.f80258c.post(new b());
            } catch (ZipException e11) {
                MobclickAgent.reportError(this.val$context.getApplicationContext(), "puid: " + AccountManager.m97946E().m97969F().getPuid() + "\nname: " + AccountManager.m97946E().m97969F().getName() + "\ncourse_chapter: " + this.val$tag + "\npwd: " + this.val$password + "\n" + Log.getStackTraceString(e11));
                this.val$zipFile.delete();
                C26099e.m106604b(new File(strM86090d));
                C21757u1.f80257b.remove(this.val$tag);
                C21757u1.f80258c.post(new c());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.u1$b */
    public interface b {
        /* renamed from: a */
        void mo85612a(String tag);

        void onError(String tag);

        void onStart();
    }

    /* renamed from: e */
    public static boolean m86091e(String tag) {
        return f80257b.contains(tag);
    }

    /* renamed from: f */
    public static void m86092f(final Context context, File zipFile, String dest, String password, String tag, b onRkZipListener) {
        Set<String> set = f80257b;
        if (set.contains(tag)) {
            return;
        }
        set.add(tag);
        f80256a.execute(new a(onRkZipListener, zipFile, password, dest, tag, context));
    }

    /* renamed from: d */
    public static String m86090d(String filename) {
        int iLastIndexOf;
        if (!TextUtils.isEmpty(filename) && (iLastIndexOf = filename.lastIndexOf(46)) > -1 && iLastIndexOf < filename.length()) {
            return filename.substring(0, iLastIndexOf);
        }
        return filename;
    }
}
