package anet.channel.util;

import android.util.Base64;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2523d {

    /* renamed from: a */
    public static C2523d f1712a;

    /* renamed from: b */
    private final Proxy f1713b;

    /* renamed from: c */
    private final String f1714c;

    /* renamed from: d */
    private final String f1715d;

    /* renamed from: a */
    public static C2523d m1726a() {
        return f1712a;
    }

    /* renamed from: b */
    public Proxy m1727b() {
        return this.f1713b;
    }

    /* renamed from: c */
    public String m1728c() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f1714c);
        sb.append(":");
        sb.append(this.f1715d);
        String strEncodeToString = Base64.encodeToString(sb.toString().getBytes(), 0);
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("Basic ");
        sb2.append(strEncodeToString);
        return sb2.toString();
    }

    public C2523d(String str, int i9, String str2, String str3) {
        this.f1713b = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i9));
        this.f1714c = str2;
        this.f1715d = str3;
    }
}
