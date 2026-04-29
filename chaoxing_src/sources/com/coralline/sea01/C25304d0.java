package com.coralline.sea01;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25304d0 {

    /* renamed from: a */
    public static List<String> f96337a = new ArrayList();

    /* renamed from: b */
    public static List<String> f96338b = new ArrayList();

    /* renamed from: c */
    public static boolean f96339c = true;

    /* renamed from: a */
    public static synchronized List<String> m103493a() {
        if (f96338b.size() == 0) {
            return null;
        }
        return new ArrayList(f96338b);
    }

    /* renamed from: b */
    public static synchronized void m103496b(String str, int i11) {
        f96337a.add(str + Constants.COLON_SEPARATOR + i11);
    }

    /* renamed from: a */
    public static synchronized void m103494a(String str, int i11) {
        f96338b.add(str + Constants.COLON_SEPARATOR + i11);
    }

    /* renamed from: b */
    public static synchronized void m103497b(String[] strArr) {
        f96337a = new ArrayList(Arrays.asList(strArr));
    }

    /* renamed from: a */
    public static synchronized void m103495a(String[] strArr) {
        f96339c = false;
        f96338b = new ArrayList(Arrays.asList(strArr));
    }

    /* renamed from: b */
    public static synchronized boolean m103498b() {
        return f96339c;
    }
}
