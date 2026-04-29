package p639hz;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.List;
import java.util.Map;
import p559ez.C32918c;
import p667iz.C34993b;
import p667iz.C34996e;
import p667iz.InterfaceC34995d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hz.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33726d implements InterfaceC28851d, C34993b.b, InterfaceC34995d {

    /* renamed from: a */
    public final C34993b f129074a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hz.d$a */
    public static class a implements C34996e.b<C34993b.c> {
        @Override // p667iz.C34996e.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C34993b.c mo136598c(int i11) {
            return new C34993b.c(i11);
        }
    }

    public AbstractC33726d(C34993b c34993b) {
        this.f129074a = c34993b;
        c34993b.m138971g(this);
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: d */
    public void mo136588d(boolean z11) {
        this.f129074a.mo136588d(z11);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public final void downloadFromBeginning(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause) {
        this.f129074a.m138969e(c28854g, c32918c, false);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public final void downloadFromBreakpoint(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        this.f129074a.m138969e(c28854g, c32918c, true);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchEnd(@NonNull C28854g c28854g, int i11, long j11) {
        this.f129074a.m138966a(c28854g, i11);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public final void fetchProgress(@NonNull C28854g c28854g, int i11, long j11) {
        this.f129074a.m138967b(c28854g, i11, j11);
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: k */
    public boolean mo136589k() {
        return this.f129074a.mo136589k();
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: m */
    public void mo136590m(boolean z11) {
        this.f129074a.mo136590m(z11);
    }

    /* renamed from: n */
    public void m136596n(@NonNull C34993b.a aVar) {
        this.f129074a.m138970f(aVar);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public final void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
        this.f129074a.m138972h(c28854g, endCause, exc);
    }

    public AbstractC33726d() {
        this(new C34993b(new a()));
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectTrialStart(@NonNull C28854g c28854g, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectTrialEnd(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchStart(@NonNull C28854g c28854g, int i11, long j11) {
    }
}
