package p802o5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p584ft.C33144d;
import p639hz.AbstractC33723a;
import p667iz.C34992a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38097d {

    /* renamed from: b */
    public static final String f140687b = "agent_downloader";

    /* renamed from: a */
    public C28854g f140688a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o5.d$a */
    public static class a extends AbstractC33723a {

        /* renamed from: b */
        public C38096c f140689b;

        @Override // p667iz.C34992a.a
        /* renamed from: a */
        public void mo85607a(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C34992a.b model) {
            String message;
            if (cause == EndCause.COMPLETED) {
                File file = new File(this.f140689b.m156837a(), C38097d.m156845e(this.f140689b.m156838b()));
                if (file.exists()) {
                    file.renameTo(new File(this.f140689b.m156837a(), this.f140689b.m156838b()));
                    C38095b.m156824e().m156833j(this.f140689b);
                    C6335d.m22919d().m23008u().mo22905d(C38097d.f140687b, "taskEnd success");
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
            C38095b.m156824e().m156830g(this.f140689b, responseCode, message);
            C6335d.m22919d().m23008u().mo22905d(C38097d.f140687b, "taskEnd failed:" + responseCode + C33144d.f127409i + message);
        }

        public a(C38096c param) {
            this.f140689b = param;
        }

        @Override // p667iz.C34992a.a
        /* renamed from: c */
        public void mo85609c(@NonNull C28854g task, @NonNull ResumeFailedCause cause) {
            C38095b.m156824e().m156830g(this.f140689b, -1, cause.name());
            C6335d.m22919d().m23008u().mo22905d(C38097d.f140687b, "retry download:" + cause.name());
        }

        @Override // p639hz.AbstractC33723a, com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g task, int blockIndex, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
            super.connectEnd(task, blockIndex, responseCode, responseHeaderFields);
        }

        @Override // p667iz.C34992a.a
        /* renamed from: e */
        public void mo85610e(@NonNull C28854g task, @NonNull C34992a.b model) {
            C38095b.m156824e().m156832i(this.f140689b);
        }

        @Override // p667iz.C34992a.a
        /* renamed from: f */
        public void mo85611f(@NonNull C28854g task, long currentOffset, long totalLength) {
            C38095b.m156824e().m156831h(this.f140689b, currentOffset, totalLength);
        }

        @Override // p667iz.C34992a.a
        /* renamed from: b */
        public void mo85608b(@NonNull C28854g task, int blockCount, long currentOffset, long totalLength) {
        }
    }

    /* renamed from: c */
    public static File m156843c(String dir) {
        File file = new File(dir);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: d */
    public static Map<String, List<String>> m156844d(String dir, String name) {
        HashMap map = new HashMap();
        long jM156846f = m156846f(dir, name);
        if (jM156846f > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("bytes=" + jM156846f + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            map.put("rang", arrayList);
        }
        return map;
    }

    /* renamed from: e */
    public static String m156845e(String name) {
        return name + ".temp";
    }

    /* renamed from: f */
    public static long m156846f(String dir, String name) {
        File file = new File(dir, name);
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    /* renamed from: a */
    public void m156847a() {
        C28854g c28854g = this.f140688a;
        if (c28854g != null) {
            c28854g.m115293m();
        }
    }

    /* renamed from: b */
    public void m156848b(C38096c param) {
        String strM156837a = param.m156837a();
        String strM156838b = param.m156838b();
        C28854g c28854gM115306b = new C28854g.a(param.m156839c(), m156843c(strM156837a)).m115309e(m156845e(strM156838b)).m115312h(m156844d(strM156837a, strM156838b)).m115313i(20).m115308d(1).m115314j(false).m115306b();
        this.f140688a = c28854gM115306b;
        c28854gM115306b.m115295p(new a(param));
        C6335d.m22919d().m23008u().mo22905d(f140687b, "start download:" + param.m156839c());
    }
}
