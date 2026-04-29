package p310p3;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p028c4.C2669l;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6592g implements InterfaceC6223b {

    /* renamed from: j */
    public static final String f19910j = "@#&=*+-_.,:!?()/~'%;$";

    /* renamed from: c */
    public final InterfaceC6593h f19911c;

    /* renamed from: d */
    @Nullable
    public final URL f19912d;

    /* renamed from: e */
    @Nullable
    public final String f19913e;

    /* renamed from: f */
    @Nullable
    public String f19914f;

    /* renamed from: g */
    @Nullable
    public URL f19915g;

    /* renamed from: h */
    @Nullable
    public volatile byte[] f19916h;

    /* renamed from: i */
    public int f19917i;

    public C6592g(URL url) {
        this(url, InterfaceC6593h.f19919b);
    }

    public C6592g(String str) {
        this(str, InterfaceC6593h.f19919b);
    }

    /* renamed from: c */
    public String m21672c() {
        String str = this.f19913e;
        return str != null ? str : ((URL) C2669l.m2151d(this.f19912d)).toString();
    }

    /* renamed from: d */
    public final byte[] m21673d() {
        if (this.f19916h == null) {
            this.f19916h = m21672c().getBytes(InterfaceC6223b.f19139b);
        }
        return this.f19916h;
    }

    /* renamed from: e */
    public Map<String, String> m21674e() {
        return this.f19911c.mo21679a();
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C6592g) {
            C6592g c6592g = (C6592g) obj;
            if (m21672c().equals(c6592g.m21672c()) && this.f19911c.equals(c6592g.f19911c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m21675f() {
        if (TextUtils.isEmpty(this.f19914f)) {
            String string = this.f19913e;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) C2669l.m2151d(this.f19912d)).toString();
            }
            this.f19914f = Uri.encode(string, f19910j);
        }
        return this.f19914f;
    }

    /* renamed from: g */
    public final URL m21676g() throws MalformedURLException {
        if (this.f19915g == null) {
            this.f19915g = new URL(m21675f());
        }
        return this.f19915g;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        if (this.f19917i == 0) {
            int iHashCode = m21672c().hashCode();
            this.f19917i = iHashCode;
            this.f19917i = (iHashCode * 31) + this.f19911c.hashCode();
        }
        return this.f19917i;
    }

    public C6592g(URL url, InterfaceC6593h interfaceC6593h) {
        this.f19912d = (URL) C2669l.m2151d(url);
        this.f19913e = null;
        this.f19911c = (InterfaceC6593h) C2669l.m2151d(interfaceC6593h);
    }

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(m21673d());
    }

    /* renamed from: h */
    public String m21677h() {
        return m21675f();
    }

    /* renamed from: i */
    public URL m21678i() throws MalformedURLException {
        return m21676g();
    }

    public String toString() {
        return m21672c();
    }

    public C6592g(String str, InterfaceC6593h interfaceC6593h) {
        this.f19912d = null;
        this.f19913e = C2669l.m2149b(str);
        this.f19911c = (InterfaceC6593h) C2669l.m2151d(interfaceC6593h);
    }
}
