package com.liulishuo.okdownload.core.download;

import android.net.ConnectivityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.C5552f;
import com.huawei.hms.utils.FileUtil;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.exception.NetworkPolicyException;
import com.liulishuo.okdownload.core.exception.ResumeFailedException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p559ez.C32916a;
import p559ez.C32918c;
import p559ez.InterfaceC32922g;
import p559ez.InterfaceC32924i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.download.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28841g {

    /* renamed from: c */
    public static final String f108544c = "DownloadStrategy";

    /* renamed from: d */
    public static final long f108545d = 1048576;

    /* renamed from: e */
    public static final long f108546e = 5242880;

    /* renamed from: f */
    public static final long f108547f = 52428800;

    /* renamed from: g */
    public static final long f108548g = 104857600;

    /* renamed from: h */
    public static final Pattern f108549h = Pattern.compile(".*\\\\|/([^\\\\|/|?]*)\\??");

    /* renamed from: a */
    public Boolean f108550a = null;

    /* renamed from: b */
    public ConnectivityManager f108551b = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.download.g$a */
    public static class a {

        /* renamed from: a */
        public volatile String f108552a;

        /* renamed from: b */
        public final boolean f108553b = false;

        public a() {
        }

        @Nullable
        /* renamed from: a */
        public String m115220a() {
            return this.f108552a;
        }

        /* renamed from: b */
        public boolean m115221b() {
            return this.f108553b;
        }

        /* renamed from: c */
        public void m115222c(@NonNull String str) {
            this.f108552a = str;
        }

        public int hashCode() {
            if (this.f108552a == null) {
                return 0;
            }
            return this.f108552a.hashCode();
        }

        public a(@NonNull String str) {
            this.f108552a = str;
        }

        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            if (this.f108552a == null) {
                if (((a) obj).f108552a == null) {
                    return true;
                }
                return false;
            }
            return this.f108552a.equals(((a) obj).f108552a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.download.g$b */
    public static class b {

        /* renamed from: a */
        @NonNull
        public InterfaceC28831a.a f108554a;

        /* renamed from: b */
        @NonNull
        public C32918c f108555b;

        /* renamed from: c */
        public int f108556c;

        /* renamed from: a */
        public void m115223a() throws IOException {
            C32916a c32916aM133875e = this.f108555b.m133875e(this.f108556c);
            int responseCode = this.f108554a.getResponseCode();
            ResumeFailedCause resumeFailedCauseM115208c = C28856i.m115325l().m115331f().m115208c(responseCode, c32916aM133875e.m133860c() != 0, this.f108555b, this.f108554a.mo115099c(C28829c.f108471g));
            if (resumeFailedCauseM115208c != null) {
                throw new ResumeFailedException(resumeFailedCauseM115208c);
            }
            if (C28856i.m115325l().m115331f().mo115213h(responseCode, c32916aM133875e.m133860c() != 0)) {
                throw new ServerCanceledException(responseCode, c32916aM133875e.m133860c());
            }
        }

        public b(@NonNull InterfaceC28831a.a aVar, int i11, @NonNull C32918c c32918c) {
            this.f108554a = aVar;
            this.f108555b = c32918c;
            this.f108556c = i11;
        }
    }

    /* renamed from: f */
    public void m115211f() throws UnknownHostException {
        if (this.f108550a == null) {
            this.f108550a = Boolean.valueOf(C28829c.m115071e(C5552f.f16373b));
        }
        if (this.f108550a.booleanValue()) {
            if (this.f108551b == null) {
                this.f108551b = (ConnectivityManager) C28856i.m115325l().m115329d().getSystemService("connectivity");
            }
            if (!C28829c.m115088v(this.f108551b)) {
                throw new UnknownHostException("network is not available!");
            }
        }
    }

    /* renamed from: g */
    public void m115212g(@NonNull C28854g c28854g) throws IOException {
        if (this.f108550a == null) {
            this.f108550a = Boolean.valueOf(C28829c.m115071e(C5552f.f16373b));
        }
        if (c28854g.m115280U()) {
            if (!this.f108550a.booleanValue()) {
                throw new IOException("required for access network state but don't have the permission of Manifest.permission.ACCESS_NETWORK_STATE, please declare this permission first on your AndroidManifest, so we can handle the case of downloading required wifi state.");
            }
            if (this.f108551b == null) {
                this.f108551b = (ConnectivityManager) C28856i.m115325l().m115329d().getSystemService("connectivity");
            }
            if (C28829c.m115089w(this.f108551b)) {
                throw new NetworkPolicyException();
            }
        }
    }

    /* renamed from: h */
    public boolean mo115213h(int i11, boolean z11) {
        if (i11 == 206 || i11 == 200) {
            return i11 == 200 && z11;
        }
        return true;
    }

    /* renamed from: j */
    public b m115215j(InterfaceC28831a.a aVar, int i11, C32918c c32918c) {
        return new b(aVar, i11, c32918c);
    }

    /* renamed from: k */
    public long m115216k() {
        return FileUtil.LOCAL_REPORT_FILE_MAX_SIZE;
    }

    /* renamed from: a */
    public int m115206a(@NonNull C28854g c28854g, long j11) {
        if (c28854g.m115270G() != null) {
            return c28854g.m115270G().intValue();
        }
        if (j11 < 1048576) {
            return 1;
        }
        if (j11 < f108546e) {
            return 2;
        }
        if (j11 < 52428800) {
            return 3;
        }
        if (j11 < f108548g) {
            return 4;
        }
        return 5;
    }

    /* renamed from: b */
    public String m115207b(@Nullable String str, @NonNull C28854g c28854g) throws IOException {
        if (C28829c.m115087u(str)) {
            String strMo115046h = c28854g.mo115046h();
            Matcher matcher = f108549h.matcher(strMo115046h);
            String strM115092z = null;
            while (matcher.find()) {
                strM115092z = matcher.group(1);
            }
            if (C28829c.m115087u(strM115092z)) {
                strM115092z = C28829c.m115092z(strMo115046h);
            }
            if (strM115092z != null) {
                return strM115092z;
            }
            throw new IOException("Can't find valid filename.");
        }
        return str;
    }

    @Nullable
    /* renamed from: c */
    public ResumeFailedCause m115208c(int i11, boolean z11, @NonNull C32918c c32918c, @Nullable String str) {
        String strM133877g = c32918c.m133877g();
        if (i11 == 412) {
            return ResumeFailedCause.RESPONSE_PRECONDITION_FAILED;
        }
        if (!C28829c.m115087u(strM133877g) && !C28829c.m115087u(str) && !str.equals(strM133877g)) {
            return ResumeFailedCause.RESPONSE_ETAG_CHANGED;
        }
        if (i11 == 201 && z11) {
            return ResumeFailedCause.RESPONSE_CREATED_RANGE_NOT_FROM_0;
        }
        if (i11 == 205 && z11) {
            return ResumeFailedCause.RESPONSE_RESET_RANGE_NOT_FROM_0;
        }
        return null;
    }

    /* renamed from: d */
    public boolean m115209d(@NonNull C28854g c28854g, @NonNull C32918c c32918c, long j11) {
        InterfaceC32922g interfaceC32922gM115326a;
        C32918c c32918cMo115054h;
        if (!c28854g.m115278R() || (c32918cMo115054h = (interfaceC32922gM115326a = C28856i.m115325l().m115326a()).mo115054h(c28854g, c32918c)) == null) {
            return false;
        }
        interfaceC32922gM115326a.remove(c32918cMo115054h.m133881k());
        if (c32918cMo115054h.m133883m() <= C28856i.m115325l().m115331f().m115216k()) {
            return false;
        }
        if ((c32918cMo115054h.m133877g() != null && !c32918cMo115054h.m133877g().equals(c32918c.m133877g())) || c32918cMo115054h.m133882l() != j11 || c32918cMo115054h.m133878h() == null || !c32918cMo115054h.m133878h().exists()) {
            return false;
        }
        c32918c.m133892v(c32918cMo115054h);
        C28829c.m115075i(f108544c, "Reuse another same info: " + c32918c);
        return true;
    }

    /* renamed from: e */
    public void m115210e(@NonNull String str, @NonNull C28854g c28854g) {
        if (C28829c.m115087u(c28854g.mo115042b())) {
            c28854g.m115299u().m115222c(str);
        }
    }

    /* renamed from: i */
    public boolean m115214i(boolean z11) {
        if (!C28856i.m115325l().m115333h().mo3043c()) {
            return false;
        }
        return z11;
    }

    /* renamed from: l */
    public void m115217l(@Nullable String str, @NonNull C28854g c28854g, @NonNull C32918c c32918c) throws IOException {
        if (C28829c.m115087u(c28854g.mo115042b())) {
            String strM115207b = m115207b(str, c28854g);
            if (C28829c.m115087u(c28854g.mo115042b())) {
                synchronized (c28854g) {
                    try {
                        if (C28829c.m115087u(c28854g.mo115042b())) {
                            c28854g.m115299u().m115222c(strM115207b);
                            c32918c.m133880j().m115222c(strM115207b);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* renamed from: m */
    public boolean m115218m(@NonNull C28854g c28854g) {
        String strMo115050d = C28856i.m115325l().m115326a().mo115050d(c28854g.mo115046h());
        if (strMo115050d == null) {
            return false;
        }
        c28854g.m115299u().m115222c(strMo115050d);
        return true;
    }

    /* renamed from: n */
    public void m115219n(@NonNull C28854g c28854g, @NonNull InterfaceC32924i interfaceC32924i) {
        long length;
        C32918c c32918cMo115052f = interfaceC32924i.mo115052f(c28854g.mo115043c());
        if (c32918cMo115052f == null) {
            c32918cMo115052f = new C32918c(c28854g.mo115043c(), c28854g.mo115046h(), c28854g.mo115044d(), c28854g.mo115042b());
            if (C28829c.m115090x(c28854g.m115276O())) {
                length = C28829c.m115082p(c28854g.m115276O());
            } else {
                File fileM115298t = c28854g.m115298t();
                if (fileM115298t == null) {
                    C28829c.m115066F(f108544c, "file is not ready on valid info for task on complete state " + c28854g);
                    length = 0;
                } else {
                    length = fileM115298t.length();
                }
            }
            long j11 = length;
            c32918cMo115052f.m133871a(new C32916a(0L, j11, j11));
        }
        C28854g.c.m115322b(c28854g, c32918cMo115052f);
    }
}
