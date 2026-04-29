package lc;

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
import lc.InterfaceC37433b;
import org.apache.http.HttpHeaders;
import p639hz.AbstractC33723a;
import p667iz.C34992a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37432a implements InterfaceC37433b {

    /* renamed from: a */
    public String f138147a;

    /* renamed from: b */
    public String f138148b;

    /* renamed from: c */
    public String f138149c;

    /* renamed from: d */
    public C28854g f138150d;

    /* renamed from: e */
    public a f138151e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lc.a$a */
    public class a extends AbstractC33723a {

        /* renamed from: b */
        public InterfaceC37433b.a f138152b;

        public a() {
        }

        @Override // p667iz.C34992a.a
        /* renamed from: a */
        public void mo85607a(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull C34992a.b bVar) {
            InterfaceC37433b.a aVar;
            if (endCause != EndCause.COMPLETED) {
                if (exc == null || (aVar = this.f138152b) == null) {
                    return;
                }
                aVar.mo28473b(C37432a.this.f138147a, exc.getMessage());
                return;
            }
            File file = new File(C37432a.this.f138148b, C37432a.this.m153766j());
            if (file.exists()) {
                File file2 = new File(C37432a.this.f138148b, C37432a.this.f138149c);
                file.renameTo(file2);
                InterfaceC37433b.a aVar2 = this.f138152b;
                if (aVar2 != null) {
                    aVar2.mo28474c(C37432a.this.f138147a, file2);
                }
            }
        }

        @Override // p667iz.C34992a.a
        /* renamed from: c */
        public void mo85609c(@NonNull C28854g c28854g, @NonNull ResumeFailedCause resumeFailedCause) {
            InterfaceC37433b.a aVar;
            if (resumeFailedCause == null || (aVar = this.f138152b) == null) {
                return;
            }
            aVar.mo28473b(C37432a.this.f138147a, resumeFailedCause.name());
        }

        @Override // p667iz.C34992a.a
        /* renamed from: e */
        public void mo85610e(@NonNull C28854g c28854g, @NonNull C34992a.b bVar) {
            InterfaceC37433b.a aVar = this.f138152b;
            if (aVar != null) {
                aVar.mo28475e(C37432a.this.f138147a);
            }
        }

        @Override // p667iz.C34992a.a
        /* renamed from: f */
        public void mo85611f(@NonNull C28854g c28854g, long j11, long j12) {
            InterfaceC37433b.a aVar = this.f138152b;
            if (aVar != null) {
                aVar.mo28472a(C37432a.this.f138147a, j11, j12);
            }
        }

        /* renamed from: g */
        public void m153769g(InterfaceC37433b.a aVar) {
            this.f138152b = aVar;
        }

        @Override // p639hz.AbstractC33723a, com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g c28854g, int i11, int i12, @NonNull Map<String, List<String>> map) {
            super.connectEnd(c28854g, i11, i12, map);
        }

        @Override // p667iz.C34992a.a
        /* renamed from: b */
        public void mo85608b(@NonNull C28854g c28854g, int i11, long j11, long j12) {
        }
    }

    @Override // lc.InterfaceC37433b
    /* renamed from: a */
    public void mo153761a(String str) {
        this.f138147a = str;
    }

    @Override // lc.InterfaceC37433b
    /* renamed from: b */
    public void mo153762b(String str) {
        this.f138149c = str;
    }

    @Override // lc.InterfaceC37433b
    /* renamed from: c */
    public void mo153763c(String str) {
        this.f138148b = str;
    }

    @Override // lc.InterfaceC37433b
    public void cancel() {
        a aVar = this.f138151e;
        if (aVar != null) {
            aVar.m153769g(null);
        }
        C28854g c28854g = this.f138150d;
        if (c28854g != null) {
            c28854g.m115293m();
        }
    }

    @Override // lc.InterfaceC37433b
    /* renamed from: d */
    public void mo153764d(InterfaceC37433b.a aVar) {
        this.f138150d = new C28854g.a(this.f138147a, m153765i()).m115309e(m153766j()).m115312h(m153767k()).m115313i(20).m115314j(false).m115306b();
        a aVar2 = new a();
        this.f138151e = aVar2;
        aVar2.m153769g(aVar);
        this.f138150d.m115295p(this.f138151e);
    }

    /* renamed from: i */
    public final File m153765i() {
        File file = new File(this.f138148b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: j */
    public final String m153766j() {
        return this.f138149c + ".temp";
    }

    /* renamed from: k */
    public final Map<String, List<String>> m153767k() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C32522f.m132401h());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        long jM153768l = m153768l();
        if (jM153768l > 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("bytes=" + jM153768l + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            map.put("rang", arrayList3);
        }
        return map;
    }

    /* renamed from: l */
    public final long m153768l() {
        File file = new File(this.f138148b, m153766j());
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }
}
