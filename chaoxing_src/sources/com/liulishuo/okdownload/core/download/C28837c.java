package com.liulishuo.okdownload.core.download;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.liulishuo.okdownload.core.exception.DownloadSecurityException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p559ez.C32918c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.download.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28837c {

    /* renamed from: h */
    public static final String f108525h = "ConnectTrial";

    /* renamed from: i */
    public static final Pattern f108526i = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");

    /* renamed from: j */
    public static final Pattern f108527j = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");

    /* renamed from: a */
    @NonNull
    public final C28854g f108528a;

    /* renamed from: b */
    @NonNull
    public final C32918c f108529b;

    /* renamed from: c */
    public boolean f108530c;

    /* renamed from: d */
    @IntRange(from = -1)
    public long f108531d;

    /* renamed from: e */
    @Nullable
    public String f108532e;

    /* renamed from: f */
    @Nullable
    public String f108533f;

    /* renamed from: g */
    public int f108534g;

    @Nullable
    /* renamed from: n */
    public static String m115174n(String str) throws IOException {
        String strGroup;
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = f108526i.matcher(str);
            if (matcher.find()) {
                strGroup = matcher.group(1);
            } else {
                Matcher matcher2 = f108527j.matcher(str);
                strGroup = matcher2.find() ? matcher2.group(1) : null;
            }
            if (strGroup != null && strGroup.contains("../")) {
                throw new DownloadSecurityException("The filename [" + strGroup + "] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability");
            }
            return strGroup;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public static String m115170b(InterfaceC28831a.a aVar) {
        return aVar.mo115099c(C28829c.f108471g);
    }

    @Nullable
    /* renamed from: c */
    public static String m115171c(InterfaceC28831a.a aVar) throws IOException {
        return m115174n(aVar.mo115099c("Content-Disposition"));
    }

    /* renamed from: d */
    public static long m115172d(InterfaceC28831a.a aVar) {
        long jM115175o = m115175o(aVar.mo115099c("Content-Range"));
        if (jM115175o != -1) {
            return jM115175o;
        }
        if (!m115176p(aVar.mo115099c("Transfer-Encoding"))) {
            C28829c.m115066F(f108525h, "Transfer-Encoding isn't chunked but there is no valid instance length found either!");
        }
        return -1L;
    }

    /* renamed from: o */
    public static long m115175o(@Nullable String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException unused) {
                C28829c.m115066F(f108525h, "parse instance length failed with " + str);
            }
        }
        return -1L;
    }

    /* renamed from: p */
    public static boolean m115176p(@Nullable String str) {
        return str != null && str.equals("chunked");
    }

    /* renamed from: e */
    public long m115178e() {
        return this.f108531d;
    }

    /* renamed from: f */
    public int m115179f() {
        return this.f108534g;
    }

    @Nullable
    /* renamed from: g */
    public String m115180g() {
        return this.f108532e;
    }

    @Nullable
    /* renamed from: h */
    public String m115181h() {
        return this.f108533f;
    }

    /* renamed from: i */
    public boolean m115182i() {
        return this.f108530c;
    }

    /* renamed from: k */
    public boolean m115183k() {
        return this.f108531d == -1;
    }

    /* renamed from: l */
    public boolean m115184l() {
        return (this.f108529b.m133877g() == null || this.f108529b.m133877g().equals(this.f108532e)) ? false : true;
    }

    /* renamed from: m */
    public boolean m115185m(long j11, @NonNull InterfaceC28831a.a aVar) {
        String strMo115099c;
        if (j11 != -1) {
            return false;
        }
        String strMo115099c2 = aVar.mo115099c("Content-Range");
        return (strMo115099c2 == null || strMo115099c2.length() <= 0) && !m115176p(aVar.mo115099c("Transfer-Encoding")) && (strMo115099c = aVar.mo115099c("Content-Length")) != null && strMo115099c.length() > 0;
    }

    public C28837c(@NonNull C28854g c28854g, @NonNull C32918c c32918c) {
        this.f108528a = c28854g;
        this.f108529b = c32918c;
    }

    /* renamed from: j */
    public static boolean m115173j(@NonNull InterfaceC28831a.a aVar) throws IOException {
        if (aVar.getResponseCode() == 206) {
            return true;
        }
        return "bytes".equals(aVar.mo115099c("Accept-Ranges"));
    }

    /* renamed from: a */
    public void m115177a() throws IOException {
        C28856i.m115325l().m115331f().m115212g(this.f108528a);
        C28856i.m115325l().m115331f().m115211f();
        InterfaceC28831a interfaceC28831aCreate = C28856i.m115325l().m115328c().create(this.f108528a.mo115046h());
        try {
            if (!C28829c.m115087u(this.f108529b.m133877g())) {
                interfaceC28831aCreate.addHeader("If-Match", this.f108529b.m133877g());
            }
            interfaceC28831aCreate.addHeader("Range", "bytes=0-0");
            Map<String, List<String>> mapM115301w = this.f108528a.m115301w();
            if (mapM115301w != null) {
                C28829c.m115069c(mapM115301w, interfaceC28831aCreate);
            }
            InterfaceC28851d interfaceC28851dM115116a = C28856i.m115325l().m115327b().m115116a();
            interfaceC28851dM115116a.connectTrialStart(this.f108528a, interfaceC28831aCreate.mo115101e());
            InterfaceC28831a.a aVarExecute = interfaceC28831aCreate.execute();
            this.f108528a.m115287c0(aVarExecute.mo115097a());
            C28829c.m115075i(f108525h, "task[" + this.f108528a.mo115043c() + "] redirect location: " + this.f108528a.m115269F());
            this.f108534g = aVarExecute.getResponseCode();
            this.f108530c = m115173j(aVarExecute);
            this.f108531d = m115172d(aVarExecute);
            this.f108532e = m115170b(aVarExecute);
            this.f108533f = m115171c(aVarExecute);
            Map<String, List<String>> mapMo115098b = aVarExecute.mo115098b();
            if (mapMo115098b == null) {
                mapMo115098b = new HashMap<>();
            }
            interfaceC28851dM115116a.connectTrialEnd(this.f108528a, this.f108534g, mapMo115098b);
            boolean zM115185m = m115185m(this.f108531d, aVarExecute);
            interfaceC28831aCreate.release();
            if (zM115185m) {
                m115186q();
            }
        } catch (Throwable th2) {
            interfaceC28831aCreate.release();
            throw th2;
        }
    }

    /* renamed from: q */
    public void m115186q() throws IOException {
        InterfaceC28831a interfaceC28831aCreate = C28856i.m115325l().m115328c().create(this.f108528a.mo115046h());
        InterfaceC28851d interfaceC28851dM115116a = C28856i.m115325l().m115327b().m115116a();
        try {
            interfaceC28831aCreate.mo115100d("HEAD");
            Map<String, List<String>> mapM115301w = this.f108528a.m115301w();
            if (mapM115301w != null) {
                C28829c.m115069c(mapM115301w, interfaceC28831aCreate);
            }
            interfaceC28851dM115116a.connectTrialStart(this.f108528a, interfaceC28831aCreate.mo115101e());
            InterfaceC28831a.a aVarExecute = interfaceC28831aCreate.execute();
            interfaceC28851dM115116a.connectTrialEnd(this.f108528a, aVarExecute.getResponseCode(), aVarExecute.mo115098b());
            this.f108531d = C28829c.m115061A(aVarExecute.mo115099c("Content-Length"));
            interfaceC28831aCreate.release();
        } catch (Throwable th2) {
            interfaceC28831aCreate.release();
            throw th2;
        }
    }
}
