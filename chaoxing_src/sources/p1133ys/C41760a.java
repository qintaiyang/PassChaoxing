package p1133ys;

import org.apache.commons.httpclient.ConnectMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ys.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41760a {

    /* renamed from: b */
    public static C41760a f151441b = new C41760a("SEND");

    /* renamed from: c */
    public static C41760a f151442c = new C41760a("SUBSCRIBE");

    /* renamed from: d */
    public static C41760a f151443d = new C41760a("UNSUBSCRIBE");

    /* renamed from: e */
    public static C41760a f151444e = new C41760a("BEGIN");

    /* renamed from: f */
    public static C41760a f151445f = new C41760a("COMMIT");

    /* renamed from: g */
    public static C41760a f151446g = new C41760a("ABORT");

    /* renamed from: h */
    public static C41760a f151447h = new C41760a("DISCONNECT");

    /* renamed from: i */
    public static C41760a f151448i = new C41760a(ConnectMethod.NAME);

    /* renamed from: j */
    public static C41760a f151449j = new C41760a("CONNECTED");

    /* renamed from: k */
    public static C41760a f151450k = new C41760a("MESSAGE");

    /* renamed from: l */
    public static C41760a f151451l = new C41760a("RECEIPT");

    /* renamed from: m */
    public static C41760a f151452m = new C41760a("ERROR");

    /* renamed from: n */
    public static C41760a f151453n = new C41760a("UNKNOWN");

    /* renamed from: a */
    public String f151454a;

    /* renamed from: a */
    public static C41760a m168867a(String str) {
        if (str != null) {
            String strTrim = str.trim();
            strTrim.getClass();
            switch (strTrim) {
                case "CONNECTED":
                    return f151449j;
                case "UNSUBSCRIBE":
                    return f151443d;
                case "SUBSCRIBE":
                    return f151442c;
                case "SEND":
                    return f151441b;
                case "ABORT":
                    return f151446g;
                case "BEGIN":
                    return f151444e;
                case "ERROR":
                    return f151452m;
                case "DISCONNECT":
                    return f151447h;
                case "CONNECT":
                    return f151448i;
                case "MESSAGE":
                    return f151450k;
                case "RECEIPT":
                    return f151451l;
                case "COMMIT":
                    return f151445f;
            }
        }
        return f151453n;
    }

    /* renamed from: b */
    public String m168868b() {
        return this.f151454a;
    }

    public C41760a(String str) {
        this.f151454a = str;
    }
}
