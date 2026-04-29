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
import p667iz.C34992a;
import p667iz.InterfaceC34995d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33723a implements InterfaceC28851d, C34992a.a, InterfaceC34995d {

    /* renamed from: a */
    public final C34992a f129072a;

    public AbstractC33723a(C34992a c34992a) {
        this.f129072a = c34992a;
        c34992a.m138961h(this);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectEnd(@NonNull C28854g c28854g, int i11, int i12, @NonNull Map<String, List<String>> map) {
        this.f129072a.m138956a(c28854g);
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: d */
    public void mo136588d(boolean z11) {
        this.f129072a.mo136588d(z11);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void downloadFromBeginning(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause) {
        this.f129072a.m138958e(c28854g, c32918c, resumeFailedCause);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void downloadFromBreakpoint(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        this.f129072a.m138959f(c28854g, c32918c);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchProgress(@NonNull C28854g c28854g, int i11, long j11) {
        this.f129072a.m138960g(c28854g, j11);
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: k */
    public boolean mo136589k() {
        return this.f129072a.mo136589k();
    }

    @Override // p667iz.InterfaceC34995d
    /* renamed from: m */
    public void mo136590m(boolean z11) {
        this.f129072a.mo136590m(z11);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public final void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
        this.f129072a.m138962i(c28854g, endCause, exc);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public final void taskStart(@NonNull C28854g c28854g) {
        this.f129072a.m138963j(c28854g);
    }

    public AbstractC33723a() {
        this(new C34992a());
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectTrialStart(@NonNull C28854g c28854g, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectStart(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectTrialEnd(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchEnd(@NonNull C28854g c28854g, int i11, long j11) {
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchStart(@NonNull C28854g c28854g, int i11, long j11) {
    }
}
