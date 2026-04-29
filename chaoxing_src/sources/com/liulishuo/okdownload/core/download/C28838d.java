package com.liulishuo.okdownload.core.download;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.FileBusyAfterRunException;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import com.liulishuo.okdownload.core.exception.ResumeFailedException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import com.liulishuo.okdownload.core.file.C28849f;
import java.io.IOException;
import java.net.SocketException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.download.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28838d {

    /* renamed from: a */
    public String f108535a;

    /* renamed from: b */
    public final C28849f f108536b;

    /* renamed from: c */
    public volatile boolean f108537c;

    /* renamed from: d */
    public volatile boolean f108538d;

    /* renamed from: e */
    public volatile boolean f108539e;

    /* renamed from: f */
    public volatile boolean f108540f;

    /* renamed from: g */
    public volatile boolean f108541g;

    /* renamed from: h */
    public volatile boolean f108542h;

    /* renamed from: i */
    public volatile IOException f108543i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.download.d$a */
    public static class a extends C28838d {
        public a(IOException iOException) {
            super(null);
            m115204r(iOException);
        }
    }

    public C28838d(@NonNull C28849f c28849f) {
        this.f108536b = c28849f;
    }

    /* renamed from: m */
    public void m115199m() {
        this.f108541g = true;
    }

    /* renamed from: n */
    public void m115200n(IOException iOException) {
        this.f108542h = true;
        this.f108543i = iOException;
    }

    /* renamed from: o */
    public void m115201o(IOException iOException) {
        this.f108537c = true;
        this.f108543i = iOException;
    }

    /* renamed from: q */
    public void m115203q(IOException iOException) {
        this.f108539e = true;
        this.f108543i = iOException;
    }

    /* renamed from: r */
    public void m115204r(IOException iOException) {
        this.f108540f = true;
        this.f108543i = iOException;
    }

    /* renamed from: s */
    public void m115205s() {
        this.f108538d = true;
    }

    @NonNull
    /* renamed from: b */
    public C28849f m115188b() {
        C28849f c28849f = this.f108536b;
        if (c28849f != null) {
            return c28849f;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: c */
    public IOException m115189c() {
        return this.f108543i;
    }

    /* renamed from: d */
    public String m115190d() {
        return this.f108535a;
    }

    /* renamed from: e */
    public ResumeFailedCause m115191e() {
        return ((ResumeFailedException) this.f108543i).getResumeFailedCause();
    }

    /* renamed from: f */
    public boolean m115192f() {
        return this.f108541g;
    }

    /* renamed from: g */
    public boolean m115193g() {
        return this.f108537c || this.f108538d || this.f108539e || this.f108540f || this.f108541g || this.f108542h;
    }

    /* renamed from: h */
    public boolean m115194h() {
        return this.f108542h;
    }

    /* renamed from: i */
    public boolean m115195i() {
        return this.f108537c;
    }

    /* renamed from: j */
    public boolean m115196j() {
        return this.f108539e;
    }

    /* renamed from: k */
    public boolean m115197k() {
        return this.f108540f;
    }

    /* renamed from: l */
    public boolean m115198l() {
        return this.f108538d;
    }

    /* renamed from: p */
    public void m115202p(String str) {
        this.f108535a = str;
    }

    public C28838d() {
        this.f108536b = null;
    }

    /* renamed from: a */
    public void m115187a(IOException iOException) {
        if (!m115198l()) {
            if (iOException instanceof ResumeFailedException) {
                m115201o(iOException);
                return;
            }
            if (iOException instanceof ServerCanceledException) {
                m115203q(iOException);
                return;
            }
            if (iOException == FileBusyAfterRunException.SIGNAL) {
                m115199m();
                return;
            }
            if (iOException instanceof PreAllocateException) {
                m115200n(iOException);
                return;
            }
            if (iOException != InterruptException.SIGNAL) {
                m115204r(iOException);
                if (!(iOException instanceof SocketException)) {
                    C28829c.m115075i("DownloadCache", "catch unknown error " + iOException);
                }
            }
        }
    }
}
