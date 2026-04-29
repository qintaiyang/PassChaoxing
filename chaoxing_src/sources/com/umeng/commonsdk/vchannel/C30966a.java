package com.umeng.commonsdk.vchannel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.vchannel.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30966a {

    /* renamed from: a */
    public static String f119476a = "https://pslog.umeng.com";

    /* renamed from: b */
    public static String f119477b = "https://pslog.umeng.com/";

    /* renamed from: c */
    public static String f119478c = "explog";

    /* renamed from: d */
    public static final String f119479d = "analytics";

    /* renamed from: e */
    public static final String f119480e = "ekv";

    /* renamed from: f */
    public static final String f119481f = "id";

    /* renamed from: g */
    public static final String f119482g = "ts";

    /* renamed from: h */
    public static final String f119483h = "ds";

    /* renamed from: i */
    public static final String f119484i = "pn";

    /* renamed from: j */
    public static String f119485j = "";

    static {
        String str = "SUB" + System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(String.format("%0" + (32 - str.length()) + "d", 0));
        f119485j = sb2.toString();
    }
}
