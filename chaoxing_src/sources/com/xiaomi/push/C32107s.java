package com.xiaomi.push;

import android.os.Looper;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32107s {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.s$a */
    public static class a {

        /* renamed from: a */
        private final String f123820a;

        /* renamed from: a */
        private final StringBuilder f123821a;

        /* renamed from: b */
        private final String f123822b;

        public a() {
            this(Constants.COLON_SEPARATOR, ",");
        }

        public a(String str, String str2) {
            this.f123821a = new StringBuilder();
            this.f123820a = str;
            this.f123822b = str2;
        }

        public String toString() {
            return this.f123821a.toString();
        }

        /* renamed from: a */
        public a m130611a(String str, Object obj) {
            if (!TextUtils.isEmpty(str)) {
                if (this.f123821a.length() > 0) {
                    this.f123821a.append(this.f123822b);
                }
                StringBuilder sb2 = this.f123821a;
                sb2.append(str);
                sb2.append(this.f123820a);
                sb2.append(obj);
            }
            return this;
        }
    }

    /* renamed from: a */
    public static int m130606a(String str, int i11) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return i11;
    }

    /* renamed from: a */
    public static long m130607a(String str, long j11) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (Exception unused) {
            }
        }
        return j11;
    }

    /* renamed from: b */
    public static int m130610b(String str, int i11) {
        if (!TextUtils.isEmpty(str)) {
            return ((str.hashCode() / 10) * 10) + i11;
        }
        return i11;
    }

    /* renamed from: a */
    public static boolean m130609a(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    /* renamed from: a */
    public static boolean m130608a() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
