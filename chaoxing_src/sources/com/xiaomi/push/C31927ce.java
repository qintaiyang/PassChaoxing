package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ce */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31927ce {

    /* renamed from: a */
    private int f122140a;

    /* renamed from: a */
    private String f122141a;

    /* renamed from: a */
    public int m128944a() {
        return this.f122140a;
    }

    /* renamed from: a */
    public String m128945a() {
        return this.f122141a;
    }

    public String toString() {
        if (this.f122140a <= 0) {
            return this.f122141a;
        }
        return this.f122141a + Constants.COLON_SEPARATOR + this.f122140a;
    }

    public C31927ce(String str, int i11) {
        this.f122141a = str;
        this.f122140a = i11;
    }

    /* renamed from: a */
    public static C31927ce m128942a(String str, int i11) throws NumberFormatException {
        int iLastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf != -1) {
            String strSubstring = str.substring(0, iLastIndexOf);
            try {
                int i12 = Integer.parseInt(str.substring(iLastIndexOf + 1));
                if (i12 > 0) {
                    i11 = i12;
                }
            } catch (NumberFormatException unused) {
            }
            str = strSubstring;
        }
        return new C31927ce(str, i11);
    }

    /* renamed from: a */
    public static InetSocketAddress m128943a(String str, int i11) throws NumberFormatException {
        C31927ce c31927ceM128942a = m128942a(str, i11);
        return new InetSocketAddress(c31927ceM128942a.m128945a(), c31927ceM128942a.m128944a());
    }
}
