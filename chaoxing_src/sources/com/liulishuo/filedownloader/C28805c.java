package com.liulishuo.filedownloader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.List;
import java.util.Map;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28805c implements InterfaceC28851d {

    /* renamed from: a */
    @NonNull
    public final C28806d f108362a;

    /* renamed from: a */
    public static C28805c m114784a(@NonNull AbstractC28813k abstractC28813k) {
        return new C28805c(new C28806d(new C28804b(abstractC28813k)));
    }

    @NonNull
    /* renamed from: b */
    public C28806d m114785b() {
        return this.f108362a;
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectStart(@NonNull C28854g c28854g, int i11, @NonNull Map<String, List<String>> map) {
        this.f108362a.m114787b(c28854g);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void downloadFromBeginning(@NonNull C28854g c28854g, @NonNull C32918c c32918c, @NonNull ResumeFailedCause resumeFailedCause) {
        this.f108362a.m114800o(false);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void downloadFromBreakpoint(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        this.f108362a.m114800o(true);
        this.f108362a.m114799n(c32918c.m133877g());
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void fetchProgress(@NonNull C28854g c28854g, int i11, long j11) {
        this.f108362a.m114788c(c28854g, j11);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
        this.f108362a.m114801p(c28854g, endCause, exc);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void taskStart(@NonNull C28854g c28854g) {
        this.f108362a.m114802q(c28854g);
    }

    public C28805c(@NonNull C28806d c28806d) {
        this.f108362a = c28806d;
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectTrialStart(@NonNull C28854g c28854g, @NonNull Map<String, List<String>> map) {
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

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void connectEnd(@NonNull C28854g c28854g, int i11, int i12, @NonNull Map<String, List<String>> map) {
    }
}
