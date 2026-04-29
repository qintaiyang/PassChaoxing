package com.liulishuo.okdownload.core.download;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.io.File;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.download.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28835a {

    /* renamed from: a */
    public boolean f108512a;

    /* renamed from: b */
    public boolean f108513b;

    /* renamed from: c */
    public boolean f108514c;

    /* renamed from: d */
    public boolean f108515d;

    /* renamed from: e */
    public final C28854g f108516e;

    /* renamed from: f */
    public final C32918c f108517f;

    /* renamed from: g */
    public final long f108518g;

    @NonNull
    /* renamed from: b */
    public ResumeFailedCause m115157b() {
        if (!this.f108514c) {
            return ResumeFailedCause.INFO_DIRTY;
        }
        if (!this.f108513b) {
            return ResumeFailedCause.FILE_NOT_EXIST;
        }
        if (!this.f108515d) {
            return ResumeFailedCause.OUTPUT_STREAM_NOT_SUPPORT;
        }
        throw new IllegalStateException("No cause find with dirty: " + this.f108512a);
    }

    /* renamed from: c */
    public boolean m115158c() {
        return this.f108512a;
    }

    /* renamed from: d */
    public boolean m115159d() {
        Uri uriM115276O = this.f108516e.m115276O();
        if (C28829c.m115090x(uriM115276O)) {
            return C28829c.m115082p(uriM115276O) > 0;
        }
        File fileM115298t = this.f108516e.m115298t();
        return fileM115298t != null && fileM115298t.exists();
    }

    /* renamed from: e */
    public boolean m115160e() {
        int iM133876f = this.f108517f.m133876f();
        if (iM133876f <= 0 || this.f108517f.m133885o() || this.f108517f.m133878h() == null) {
            return false;
        }
        if (!this.f108517f.m133878h().equals(this.f108516e.m115298t()) || this.f108517f.m133878h().length() > this.f108517f.m133882l()) {
            return false;
        }
        if (this.f108518g > 0 && this.f108517f.m133882l() != this.f108518g) {
            return false;
        }
        for (int i11 = 0; i11 < iM133876f; i11++) {
            if (this.f108517f.m133875e(i11).m133859b() <= 0) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "fileExist[" + this.f108513b + "] infoRight[" + this.f108514c + "] outputStreamSupport[" + this.f108515d + "] " + super.toString();
    }

    public C28835a(@NonNull C28854g c28854g, @NonNull C32918c c32918c, long j11) {
        this.f108516e = c28854g;
        this.f108517f = c32918c;
        this.f108518g = j11;
    }

    /* renamed from: a */
    public void m115156a() {
        boolean z11;
        this.f108513b = m115159d();
        this.f108514c = m115160e();
        boolean zM115161f = m115161f();
        this.f108515d = zM115161f;
        if (this.f108514c && this.f108513b && zM115161f) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f108512a = z11;
    }

    /* renamed from: f */
    public boolean m115161f() {
        if (C28856i.m115325l().m115333h().mo3043c()) {
            return true;
        }
        if (this.f108517f.m133876f() == 1 && !C28856i.m115325l().m115334i().m115260e(this.f108516e)) {
            return true;
        }
        return false;
    }
}
