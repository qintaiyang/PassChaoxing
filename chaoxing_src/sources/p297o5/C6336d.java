package p297o5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import com.liulishuo.okdownload.g;
import iz.a;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6336d {

    /* renamed from: b */
    public static final String f19553b = "agent_downloader";

    /* renamed from: a */
    public g f19554a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o5.d$a */
    public static class a extends hz.a {

        /* renamed from: b */
        public C6335c f19555b;

        /* renamed from: a */
        public void m21142a(@NonNull g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull a.b model) {
            String message;
            if (cause == EndCause.COMPLETED) {
                File file = new File(this.f19555b.m21130a(), C6336d.m21138e(this.f19555b.m21131b()));
                if (file.exists()) {
                    file.renameTo(new File(this.f19555b.m21130a(), this.f19555b.m21131b()));
                    C6334b.m21117e().m21126j(this.f19555b);
                    d.d().u().d(C6336d.f19553b, "taskEnd success");
                    return;
                }
                return;
            }
            if (realCause != null) {
                responseCode = realCause instanceof ServerCanceledException ? ((ServerCanceledException) realCause).getResponseCode() : -1;
                message = realCause.getMessage();
            } else {
                message = "";
            }
            C6334b.m21117e().m21123g(this.f19555b, responseCode, message);
            d.d().u().d(C6336d.f19553b, "taskEnd failed:" + responseCode + "--" + message);
        }

        public a(C6335c param) {
            this.f19555b = param;
        }

        /* renamed from: c */
        public void m21144c(@NonNull g task, @NonNull ResumeFailedCause cause) {
            C6334b.m21117e().m21123g(this.f19555b, -1, cause.name());
            d.d().u().d(C6336d.f19553b, "retry download:" + cause.name());
        }

        public void connectEnd(@NonNull g task, int blockIndex, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
            super.connectEnd(task, blockIndex, responseCode, responseHeaderFields);
        }

        /* renamed from: e */
        public void m21145e(@NonNull g task, @NonNull a.b model) {
            C6334b.m21117e().m21125i(this.f19555b);
        }

        /* renamed from: f */
        public void m21146f(@NonNull g task, long currentOffset, long totalLength) {
            C6334b.m21117e().m21124h(this.f19555b, currentOffset, totalLength);
        }

        /* renamed from: b */
        public void m21143b(@NonNull g task, int blockCount, long currentOffset, long totalLength) {
        }
    }

    /* renamed from: c */
    public static File m21136c(String dir) {
        File file = new File(dir);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: d */
    public static Map<String, List<String>> m21137d(String dir, String name) {
        HashMap map = new HashMap();
        long jM21139f = m21139f(dir, name);
        if (jM21139f > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("bytes=" + jM21139f + "-");
            map.put("rang", arrayList);
        }
        return map;
    }

    /* renamed from: e */
    public static String m21138e(String name) {
        return name + ".temp";
    }

    /* renamed from: f */
    public static long m21139f(String dir, String name) {
        File file = new File(dir, name);
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    /* renamed from: a */
    public void m21140a() {
        g gVar = this.f19554a;
        if (gVar != null) {
            gVar.m();
        }
    }

    /* renamed from: b */
    public void m21141b(C6335c param) {
        String strM21130a = param.m21130a();
        String strM21131b = param.m21131b();
        g gVarB = new g.a(param.m21132c(), m21136c(strM21130a)).e(m21138e(strM21131b)).h(m21137d(strM21130a, strM21131b)).i(20).d(1).j(false).b();
        this.f19554a = gVarB;
        gVarB.p(new a(param));
        d.d().u().d(f19553b, "start download:" + param.m21132c());
    }
}
