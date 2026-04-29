package com.xiaomi.mipush.sdk;

import com.xiaomi.push.EnumC32041gk;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31849g {

    /* renamed from: a */
    private static HashMap<EnumC31846d, a> f121832a = new HashMap<>();

    /* renamed from: a */
    private static void m128437a(EnumC31846d enumC31846d, a aVar) {
        if (aVar != null) {
            f121832a.put(enumC31846d, aVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.g$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f121833a;

        static {
            int[] iArr = new int[EnumC31846d.values().length];
            f121833a = iArr;
            try {
                iArr[EnumC31846d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121833a[EnumC31846d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f121833a[EnumC31846d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f121833a[EnumC31846d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.g$a */
    public static class a {

        /* renamed from: a */
        public String f121834a;

        /* renamed from: b */
        public String f121835b;

        public a(String str, String str2) {
            this.f121834a = str;
            this.f121835b = str2;
        }
    }

    static {
        m128437a(EnumC31846d.ASSEMBLE_PUSH_HUAWEI, new a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        m128437a(EnumC31846d.ASSEMBLE_PUSH_FCM, new a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        m128437a(EnumC31846d.ASSEMBLE_PUSH_COS, new a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        m128437a(EnumC31846d.ASSEMBLE_PUSH_FTOS, new a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    /* renamed from: a */
    public static a m128434a(EnumC31846d enumC31846d) {
        return f121832a.get(enumC31846d);
    }

    /* renamed from: a */
    public static EnumC32041gk m128436a(EnumC31846d enumC31846d) {
        return EnumC32041gk.AggregatePushSwitch;
    }

    /* renamed from: a */
    public static EnumC31864v m128435a(EnumC31846d enumC31846d) {
        int i11 = AnonymousClass1.f121833a[enumC31846d.ordinal()];
        if (i11 == 1) {
            return EnumC31864v.UPLOAD_HUAWEI_TOKEN;
        }
        if (i11 == 2) {
            return EnumC31864v.UPLOAD_FCM_TOKEN;
        }
        if (i11 == 3) {
            return EnumC31864v.UPLOAD_COS_TOKEN;
        }
        if (i11 != 4) {
            return null;
        }
        return EnumC31864v.UPLOAD_FTOS_TOKEN;
    }
}
