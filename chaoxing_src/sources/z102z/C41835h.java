package z102z;

import android.content.Context;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.FileDownloadListener;
import java.util.HashMap;
import java.util.Map;
import k90.InterfaceC35292a;
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41835h {

    /* renamed from: k */
    public static C41835h f151842k;

    /* renamed from: d */
    public Context f151846d;

    /* renamed from: e */
    public C41833f f151847e;

    /* renamed from: f */
    public final String f151848f = "download_uri";

    /* renamed from: g */
    public final String f151849g = "file_path";

    /* renamed from: h */
    public final String f151850h = "file_md5";

    /* renamed from: i */
    public Object f151851i = new Object();

    /* renamed from: j */
    public InterfaceC35292a f151852j = new a();

    /* renamed from: a */
    public HashMap<Long, C37700a> f151843a = new HashMap<>();

    /* renamed from: c */
    public HashMap<Long, String> f151845c = new HashMap<>();

    /* renamed from: b */
    public HashMap<Long, FileDownloadListener> f151844b = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z102z.h$a */
    public class a implements InterfaceC35292a {
        public a() {
        }
    }

    /* renamed from: c */
    public static C41835h m169195c(Context context) {
        if (f151842k == null) {
            f151842k = new C41835h(context);
        }
        return f151842k;
    }

    /* renamed from: b */
    public final long m169197b(String str, String str2, String str3) {
        synchronized (this.f151851i) {
            try {
                for (Map.Entry<Long, C37700a> entry : this.f151843a.entrySet()) {
                    long jLongValue = entry.getKey().longValue();
                    C37700a value = entry.getValue();
                    if (value.m154840c("download_uri").equals(str) && value.m154840c("file_path").equals(str2) && value.m154840c("file_md5").equals(str3)) {
                        return jLongValue;
                    }
                }
                return 0L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C41835h(Context context) {
        this.f151847e = null;
        this.f151846d = context;
        this.f151847e = C41833f.m169177d(this.f151846d);
    }

    /* renamed from: a */
    public int m169196a(String str, String str2, String str3, FileDownloadListener fileDownloadListener) {
        long jM169197b = m169197b(str, str2, str3);
        if (this.f151843a.size() > 0 && jM169197b != 0) {
            this.f151844b.put(Long.valueOf(jM169197b), fileDownloadListener);
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (fileDownloadListener != null) {
            this.f151844b.put(Long.valueOf(jCurrentTimeMillis), fileDownloadListener);
        }
        C37700a c37700a = new C37700a();
        c37700a.m154849n("download_uri", str);
        c37700a.m154849n("file_path", str2);
        c37700a.m154849n("file_md5", str3);
        this.f151843a.put(Long.valueOf(jCurrentTimeMillis), c37700a);
        DebugLog.LogD("tempFile:" + this.f151847e.m169181c(str, null));
        return 0;
    }
}
