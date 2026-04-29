package p849p3;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p058c4.C3114l;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38883g implements InterfaceC37612b {

    /* renamed from: j */
    public static final String f141810j = "@#&=*+-_.,:!?()/~'%;$";

    /* renamed from: c */
    public final InterfaceC38884h f141811c;

    /* renamed from: d */
    @Nullable
    public final URL f141812d;

    /* renamed from: e */
    @Nullable
    public final String f141813e;

    /* renamed from: f */
    @Nullable
    public String f141814f;

    /* renamed from: g */
    @Nullable
    public URL f141815g;

    /* renamed from: h */
    @Nullable
    public volatile byte[] f141816h;

    /* renamed from: i */
    public int f141817i;

    public C38883g(URL url) {
        this(url, InterfaceC38884h.f141819b);
    }

    public C38883g(String str) {
        this(str, InterfaceC38884h.f141819b);
    }

    /* renamed from: c */
    public String m158778c() {
        String str = this.f141813e;
        return str != null ? str : ((URL) C3114l.m5082d(this.f141812d)).toString();
    }

    /* renamed from: d */
    public final byte[] m158779d() {
        if (this.f141816h == null) {
            this.f141816h = m158778c().getBytes(InterfaceC37612b.f138636b);
        }
        return this.f141816h;
    }

    /* renamed from: e */
    public Map<String, String> m158780e() {
        return this.f141811c.mo158785a();
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C38883g) {
            C38883g c38883g = (C38883g) obj;
            if (m158778c().equals(c38883g.m158778c()) && this.f141811c.equals(c38883g.f141811c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m158781f() {
        if (TextUtils.isEmpty(this.f141814f)) {
            String string = this.f141813e;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) C3114l.m5082d(this.f141812d)).toString();
            }
            this.f141814f = Uri.encode(string, f141810j);
        }
        return this.f141814f;
    }

    /* renamed from: g */
    public final URL m158782g() throws MalformedURLException {
        if (this.f141815g == null) {
            this.f141815g = new URL(m158781f());
        }
        return this.f141815g;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        if (this.f141817i == 0) {
            int iHashCode = m158778c().hashCode();
            this.f141817i = iHashCode;
            this.f141817i = (iHashCode * 31) + this.f141811c.hashCode();
        }
        return this.f141817i;
    }

    public C38883g(URL url, InterfaceC38884h interfaceC38884h) {
        this.f141812d = (URL) C3114l.m5082d(url);
        this.f141813e = null;
        this.f141811c = (InterfaceC38884h) C3114l.m5082d(interfaceC38884h);
    }

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(m158779d());
    }

    /* renamed from: h */
    public String m158783h() {
        return m158781f();
    }

    /* renamed from: i */
    public URL m158784i() throws MalformedURLException {
        return m158782g();
    }

    public String toString() {
        return m158778c();
    }

    public C38883g(String str, InterfaceC38884h interfaceC38884h) {
        this.f141812d = null;
        this.f141813e = C3114l.m5080b(str);
        this.f141811c = (InterfaceC38884h) C3114l.m5082d(interfaceC38884h);
    }
}
