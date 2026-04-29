package anet.channel.util;

import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2718d {

    /* renamed from: a */
    public static C2718d f2442a;

    /* renamed from: b */
    private final Proxy f2443b;

    /* renamed from: c */
    private final String f2444c;

    /* renamed from: d */
    private final String f2445d;

    /* renamed from: a */
    public static C2718d m2662a() {
        return f2442a;
    }

    /* renamed from: b */
    public Proxy m2663b() {
        return this.f2443b;
    }

    /* renamed from: c */
    public String m2664c() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f2444c);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(this.f2445d);
        String strEncodeToString = Base64.encodeToString(sb2.toString().getBytes(), 0);
        StringBuilder sb3 = new StringBuilder(64);
        sb3.append("Basic ");
        sb3.append(strEncodeToString);
        return sb3.toString();
    }

    public C2718d(String str, int i11, String str2, String str3) {
        this.f2443b = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i11));
        this.f2444c = str2;
        this.f2445d = str3;
    }
}
