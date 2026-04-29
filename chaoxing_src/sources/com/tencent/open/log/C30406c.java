package com.tencent.open.log;

import com.chaoxing.mobile.office.utils.C20074a;
import com.tencent.connect.common.Constants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.log.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30406c {

    /* renamed from: a */
    public static int f115759a = 60;

    /* renamed from: b */
    public static int f115760b = 60;

    /* renamed from: c */
    public static String f115761c = "OpenSDK.Client.File.Tracer";

    /* renamed from: d */
    public static String f115762d;

    /* renamed from: e */
    public static String f115763e;

    /* renamed from: f */
    public static long f115764f;

    /* renamed from: g */
    public static int f115765g;

    /* renamed from: h */
    public static int f115766h;

    /* renamed from: i */
    public static int f115767i;

    /* renamed from: j */
    public static String f115768j;

    /* renamed from: k */
    public static String f115769k;

    /* renamed from: l */
    public static String f115770l;

    /* renamed from: m */
    public static int f115771m;

    /* renamed from: n */
    public static long f115772n;

    /* renamed from: o */
    public static String f115773o;

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Tencent");
        String str = File.separator;
        sb2.append(str);
        sb2.append("msflogs");
        sb2.append(str);
        sb2.append("com");
        sb2.append(str);
        sb2.append(SocializeProtocolConstants.PROTOCOL_KEY_TENCENT);
        sb2.append(str);
        sb2.append("mobileqq");
        sb2.append(str);
        f115762d = sb2.toString();
        f115763e = ".log";
        f115764f = 8388608L;
        f115765g = 262144;
        f115766h = 1024;
        f115767i = 10000;
        f115768j = "debug.file.blockcount";
        f115769k = "debug.file.keepperiod";
        f115770l = "debug.file.tracelevel";
        f115771m = 24;
        f115772n = C20074a.f73703d;
        f115773o = Constants.APP_SPECIFIC_ROOT + str + "logs";
    }
}
