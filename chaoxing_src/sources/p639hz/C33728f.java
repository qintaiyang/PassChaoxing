package p639hz;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hz.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33728f implements InterfaceC28851d {

    /* renamed from: a */
    @NonNull
    public final InterfaceC28851d[] f129075a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hz.f$a */
    public static class a {

        /* renamed from: a */
        public List<InterfaceC28851d> f129076a = new ArrayList();

        /* renamed from: a */
        public a m136607a(@Nullable InterfaceC28851d interfaceC28851d) {
            if (interfaceC28851d != null && !this.f129076a.contains(interfaceC28851d)) {
                this.f129076a.add(interfaceC28851d);
            }
            return this;
        }

        /* renamed from: b */
        public C33728f m136608b() {
            List<InterfaceC28851d> list = this.f129076a;
            return new C33728f((InterfaceC28851d[]) list.toArray(new InterfaceC28851d[list.size()]));
        }

        /* renamed from: c */
        public boolean m136609c(InterfaceC28851d interfaceC28851d) {
            return this.f129076a.remove(interfaceC28851d);
        }
    }

    /* renamed from: b */
    public int m136606b(InterfaceC28851d interfaceC28851d) {
        int i11 = 0;
        while (true) {
            InterfaceC28851d[] interfaceC28851dArr = this.f129075a;
            if (i11 >= interfaceC28851dArr.length) {
                return -1;
            }
            if (interfaceC28851dArr[i11] == interfaceC28851d) {
                return i11;
            }
            i11++;
        }
    }

    /* renamed from: a */
    public boolean m136605a(InterfaceC28851d interfaceC28851d) {
        for (InterfaceC28851d interfaceC28851d2 : this.f129075a) {
            if (interfaceC28851d2 == interfaceC28851d) {
                return true;
            }
        }
        return false;
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectEnd(@NonNull C28854g c28854g, int i11, int i12, @NonNull Map<String, List<String>> map) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.connectEnd(c28854g, i11, i12, map);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectStart(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.connectStart(c28854g, i11, map);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectTrialEnd(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.connectTrialEnd(c28854g, i11, map);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectTrialStart(@NonNull C28854g c28854g, @NonNull Map<String, List<String>> map) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.connectTrialStart(c28854g, map);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void downloadFromBeginning(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.downloadFromBeginning(c28854g, c32918c, resumeFailedCause);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void downloadFromBreakpoint(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.downloadFromBreakpoint(c28854g, c32918c);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchEnd(@NonNull C28854g c28854g, int i11, long j11) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.fetchEnd(c28854g, i11, j11);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchProgress(@NonNull C28854g c28854g, int i11, long j11) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.fetchProgress(c28854g, i11, j11);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchStart(@NonNull C28854g c28854g, int i11, long j11) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.fetchStart(c28854g, i11, j11);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.taskEnd(c28854g, endCause, exc);
        }
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void taskStart(@NonNull C28854g c28854g) {
        for (InterfaceC28851d interfaceC28851d : this.f129075a) {
            interfaceC28851d.taskStart(c28854g);
        }
    }

    public C33728f(@NonNull InterfaceC28851d[] interfaceC28851dArr) {
        this.f129075a = interfaceC28851dArr;
    }
}
