package com.liulishuo.okdownload.core.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.FileBusyAfterRunException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import java.io.IOException;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.download.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28836b {

    /* renamed from: a */
    public boolean f108519a;

    /* renamed from: b */
    public boolean f108520b;

    /* renamed from: c */
    public ResumeFailedCause f108521c;

    /* renamed from: d */
    public long f108522d;

    /* renamed from: e */
    @NonNull
    public final C28854g f108523e;

    /* renamed from: f */
    @NonNull
    public final C32918c f108524f;

    /* renamed from: b */
    public C28837c m115163b() {
        return new C28837c(this.f108523e, this.f108524f);
    }

    @Nullable
    /* renamed from: c */
    public ResumeFailedCause m115164c() {
        return this.f108521c;
    }

    @NonNull
    /* renamed from: d */
    public ResumeFailedCause m115165d() {
        ResumeFailedCause resumeFailedCause = this.f108521c;
        if (resumeFailedCause != null) {
            return resumeFailedCause;
        }
        throw new IllegalStateException("No cause find with resumable: " + this.f108520b);
    }

    /* renamed from: e */
    public long m115166e() {
        return this.f108522d;
    }

    /* renamed from: f */
    public boolean m115167f() {
        return this.f108519a;
    }

    /* renamed from: g */
    public boolean m115168g() {
        return this.f108520b;
    }

    /* renamed from: h */
    public boolean m115169h(int i11, long j11, boolean z11) {
        return i11 == 416 && j11 >= 0 && z11;
    }

    public String toString() {
        return "acceptRange[" + this.f108519a + "] resumable[" + this.f108520b + "] failedCause[" + this.f108521c + "] instanceLength[" + this.f108522d + "] " + super.toString();
    }

    public C28836b(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        this.f108523e = c28854g;
        this.f108524f = c32918c;
    }

    /* renamed from: a */
    public void m115162a() throws IOException {
        boolean z11;
        boolean z12;
        C28841g c28841gM115331f = C28856i.m115325l().m115331f();
        C28837c c28837cM115163b = m115163b();
        c28837cM115163b.m115177a();
        boolean zM115182i = c28837cM115163b.m115182i();
        boolean zM115183k = c28837cM115163b.m115183k();
        long jM115178e = c28837cM115163b.m115178e();
        String strM115180g = c28837cM115163b.m115180g();
        String strM115181h = c28837cM115163b.m115181h();
        int iM115179f = c28837cM115163b.m115179f();
        c28841gM115331f.m115217l(strM115181h, this.f108523e, this.f108524f);
        this.f108524f.m133893w(zM115183k);
        this.f108524f.m133894x(strM115180g);
        if (!C28856i.m115325l().m115330e().m115153x(this.f108523e)) {
            boolean z13 = false;
            if (this.f108524f.m133883m() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            ResumeFailedCause resumeFailedCauseM115208c = c28841gM115331f.m115208c(iM115179f, z11, this.f108524f, strM115180g);
            if (resumeFailedCauseM115208c == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f108520b = z12;
            this.f108521c = resumeFailedCauseM115208c;
            this.f108522d = jM115178e;
            this.f108519a = zM115182i;
            if (!m115169h(iM115179f, jM115178e, z12)) {
                if (this.f108524f.m133883m() != 0) {
                    z13 = true;
                }
                if (c28841gM115331f.mo115213h(iM115179f, z13)) {
                    throw new ServerCanceledException(iM115179f, this.f108524f.m133883m());
                }
                return;
            }
            return;
        }
        throw FileBusyAfterRunException.SIGNAL;
    }
}
