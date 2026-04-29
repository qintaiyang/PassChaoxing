package p741lf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.xiaomi.mipush.sdk.Constants;
import de.C32522f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHeaders;
import p639hz.AbstractC33723a;
import p667iz.C34992a;
import p930rr.InterfaceC39606e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lf.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37455d implements InterfaceC39606e {

    /* renamed from: a */
    public String f138249a;

    /* renamed from: b */
    public String f138250b;

    /* renamed from: c */
    public String f138251c;

    /* renamed from: d */
    public C28854g f138252d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lf.d$a */
    public class a extends AbstractC33723a {

        /* renamed from: b */
        public InterfaceC39606e.a f138253b;

        public a(InterfaceC39606e.a callback) {
            this.f138253b = callback;
        }

        @Override // p667iz.C34992a.a
        /* renamed from: a */
        public void mo85607a(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause, @NonNull C34992a.b model) {
            InterfaceC39606e.a aVar;
            if (cause != EndCause.COMPLETED) {
                if (realCause == null || (aVar = this.f138253b) == null) {
                    return;
                }
                aVar.onError(realCause.getMessage());
                return;
            }
            File file = new File(C37455d.this.f138250b, C37455d.this.m153876i());
            if (file.exists()) {
                File file2 = new File(C37455d.this.f138250b, C37455d.this.f138251c);
                file.renameTo(file2);
                InterfaceC39606e.a aVar2 = this.f138253b;
                if (aVar2 != null) {
                    aVar2.mo40182b(file2);
                }
            }
        }

        @Override // p667iz.C34992a.a
        /* renamed from: c */
        public void mo85609c(@NonNull C28854g task, @NonNull ResumeFailedCause cause) {
            InterfaceC39606e.a aVar;
            if (cause == null || (aVar = this.f138253b) == null) {
                return;
            }
            aVar.onError(cause.name());
        }

        @Override // p667iz.C34992a.a
        /* renamed from: e */
        public void mo85610e(@NonNull C28854g task, @NonNull C34992a.b model) {
            InterfaceC39606e.a aVar = this.f138253b;
            if (aVar != null) {
                aVar.onStart();
            }
        }

        @Override // p667iz.C34992a.a
        /* renamed from: f */
        public void mo85611f(@NonNull C28854g task, long currentOffset, long totalLength) {
            InterfaceC39606e.a aVar = this.f138253b;
            if (aVar != null) {
                aVar.onProgress(currentOffset, totalLength);
            }
        }

        @Override // p639hz.AbstractC33723a, com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g task, int blockIndex, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
            super.connectEnd(task, blockIndex, responseCode, responseHeaderFields);
        }

        @Override // p667iz.C34992a.a
        /* renamed from: b */
        public void mo85608b(@NonNull C28854g task, int blockCount, long currentOffset, long totalLength) {
        }
    }

    @Override // p930rr.InterfaceC39606e
    /* renamed from: a */
    public void mo153871a(String downloadUrl) {
        this.f138249a = downloadUrl;
    }

    @Override // p930rr.InterfaceC39606e
    /* renamed from: b */
    public void mo153872b(String fileName) {
        this.f138251c = fileName;
    }

    @Override // p930rr.InterfaceC39606e
    /* renamed from: c */
    public void mo153873c(String parentPath) {
        this.f138250b = parentPath;
    }

    @Override // p930rr.InterfaceC39606e
    public void cancel() {
        C28854g c28854g = this.f138252d;
        if (c28854g != null) {
            c28854g.m115293m();
        }
    }

    @Override // p930rr.InterfaceC39606e
    /* renamed from: d */
    public void mo153874d(InterfaceC39606e.a callback) {
        C28854g c28854gM115306b = new C28854g.a(this.f138249a, m153875h()).m115309e(m153876i()).m115312h(m153877j()).m115313i(20).m115308d(1).m115314j(false).m115306b();
        this.f138252d = c28854gM115306b;
        c28854gM115306b.m115295p(new a(callback));
    }

    /* renamed from: h */
    public final File m153875h() {
        File file = new File(this.f138250b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: i */
    public final String m153876i() {
        return this.f138251c + ".temp";
    }

    /* renamed from: j */
    public final Map<String, List<String>> m153877j() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C32522f.m132401h());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        long jM153878k = m153878k();
        if (jM153878k > 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("bytes=" + jM153878k + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            map.put("rang", arrayList3);
        }
        return map;
    }

    /* renamed from: k */
    public final long m153878k() {
        File file = new File(this.f138250b, m153876i());
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }
}
