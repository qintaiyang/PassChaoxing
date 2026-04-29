package anet.channel.security;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.security.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2468c {

    /* renamed from: a */
    private static volatile ISecurityFactory f1502a;

    /* renamed from: a */
    public static ISecurityFactory m1584a() {
        if (f1502a == null) {
            f1502a = new C2469d();
        }
        return f1502a;
    }
}
