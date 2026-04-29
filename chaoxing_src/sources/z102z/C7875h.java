package z102z;

import android.content.Context;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.FileDownloadListener;
import java.util.HashMap;
import java.util.Map;
import k90.InterfaceC6109a;
import m90.C6252a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7875h {

    /* renamed from: k */
    public static C7875h f24568k;

    /* renamed from: d */
    public Context f24572d;

    /* renamed from: e */
    public C7873f f24573e;

    /* renamed from: f */
    public final String f24574f = "download_uri";

    /* renamed from: g */
    public final String f24575g = "file_path";

    /* renamed from: h */
    public final String f24576h = "file_md5";

    /* renamed from: i */
    public Object f24577i = new Object();

    /* renamed from: j */
    public InterfaceC6109a f24578j = new a();

    /* renamed from: a */
    public HashMap<Long, C6252a> f24569a = new HashMap<>();

    /* renamed from: c */
    public HashMap<Long, String> f24571c = new HashMap<>();

    /* renamed from: b */
    public HashMap<Long, FileDownloadListener> f24570b = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z102z.h$a */
    public class a implements InterfaceC6109a {
        public a() {
        }
    }

    /* renamed from: c */
    public static C7875h m26007c(Context context) {
        if (f24568k == null) {
            f24568k = new C7875h(context);
        }
        return f24568k;
    }

    /* renamed from: b */
    public final long m26009b(String str, String str2, String str3) {
        synchronized (this.f24577i) {
            try {
                for (Map.Entry<Long, C6252a> entry : this.f24569a.entrySet()) {
                    long jLongValue = entry.getKey().longValue();
                    C6252a value = entry.getValue();
                    if (value.m20749c("download_uri").equals(str) && value.m20749c("file_path").equals(str2) && value.m20749c("file_md5").equals(str3)) {
                        return jLongValue;
                    }
                }
                return 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C7875h(Context context) {
        this.f24573e = null;
        this.f24572d = context;
        this.f24573e = C7873f.m25989d(this.f24572d);
    }

    /* renamed from: a */
    public int m26008a(String str, String str2, String str3, FileDownloadListener fileDownloadListener) {
        long jM26009b = m26009b(str, str2, str3);
        if (this.f24569a.size() > 0 && jM26009b != 0) {
            this.f24570b.put(Long.valueOf(jM26009b), fileDownloadListener);
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (fileDownloadListener != null) {
            this.f24570b.put(Long.valueOf(jCurrentTimeMillis), fileDownloadListener);
        }
        C6252a c6252a = new C6252a();
        c6252a.m20758n("download_uri", str);
        c6252a.m20758n("file_path", str2);
        c6252a.m20758n("file_md5", str3);
        this.f24569a.put(Long.valueOf(jCurrentTimeMillis), c6252a);
        DebugLog.LogD("tempFile:" + this.f24573e.m25993c(str, null));
        return 0;
    }
}
