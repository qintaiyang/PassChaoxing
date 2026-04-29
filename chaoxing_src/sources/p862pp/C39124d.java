package p862pp;

import android.util.LruCache;
import com.chaoxing.mobile.webapp.preload.PreloadTask;
import com.chaoxing.mobile.webapp.preload.internal.C23287c;
import com.chaoxing.mobile.webapp.preload.internal.PreloadDispatcher;
import com.chaoxing.mobile.webapp.preload.internal.RealPreloadTask;
import com.chaoxing.mobile.webapp.preload.persistence.C23290c;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pp.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39124d {

    /* renamed from: c */
    public static volatile C39124d f142252c;

    /* renamed from: b */
    public LruCache<String, RealPreloadTask> f142254b = new LruCache<>(1024);

    /* renamed from: a */
    public PreloadDispatcher f142253a = new PreloadDispatcher(new C39122b().m159280d(4).m159279c(10));

    /* renamed from: d */
    public static C39124d m159282d() {
        if (f142252c == null) {
            synchronized (C39124d.class) {
                try {
                    if (f142252c == null) {
                        f142252c = new C39124d();
                    }
                } finally {
                }
            }
        }
        return f142252c;
    }

    /* renamed from: c */
    public final void m159284c() {
        new Thread(new Runnable() { // from class: pp.c
            @Override // java.lang.Runnable
            public final void run() {
                C23290c.m93291f().m93293c(System.currentTimeMillis() - 2592000000L);
            }
        }).start();
    }

    /* renamed from: b */
    public void m159283b(PreloadTask newTask) {
        try {
            if (C23287c.m93288c()) {
                String strM93287b = C23287c.m93287b(newTask);
                if (C33960f.m137137m(strM93287b)) {
                    RealPreloadTask realPreloadTask = this.f142254b.get(strM93287b);
                    if (realPreloadTask == null) {
                        this.f142254b.put(strM93287b, this.f142253a.m93283d(newTask));
                    } else if (newTask.mo93277a(realPreloadTask.getTask()) == 1 || realPreloadTask.isNeedReload()) {
                        realPreloadTask.setTask(newTask);
                        this.f142253a.m93281b(realPreloadTask);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m159285e() {
        m159284c();
    }
}
