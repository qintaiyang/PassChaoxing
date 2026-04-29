package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31893ay;
import com.xiaomi.push.C32051gu;
import com.xiaomi.push.C32052gv;
import com.xiaomi.push.C32053gw;
import com.xiaomi.push.C32057h;
import com.xiaomi.push.C32058ha;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32064hg;
import com.xiaomi.push.C32065hh;
import com.xiaomi.push.C32066hi;
import com.xiaomi.push.C32068hk;
import com.xiaomi.push.C32070hm;
import com.xiaomi.push.C32072ho;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.InterfaceC32074hq;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31860r {
    /* renamed from: a */
    public static <T extends InterfaceC32074hq<T, ?>> C32059hb m128475a(Context context, T t11, EnumC32036gf enumC32036gf) {
        return m128476a(context, t11, enumC32036gf, !enumC32036gf.equals(EnumC32036gf.Registration), context.getPackageName(), C31844b.m128356a(context).m128360a());
    }

    /* renamed from: b */
    public static <T extends InterfaceC32074hq<T, ?>> C32059hb m128480b(Context context, T t11, EnumC32036gf enumC32036gf, boolean z11, String str, String str2) {
        return m128477a(context, t11, enumC32036gf, z11, str, str2, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.r$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f121859a;

        static {
            int[] iArr = new int[EnumC32036gf.values().length];
            f121859a = iArr;
            try {
                iArr[EnumC32036gf.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121859a[EnumC32036gf.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f121859a[EnumC32036gf.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f121859a[EnumC32036gf.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f121859a[EnumC32036gf.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f121859a[EnumC32036gf.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f121859a[EnumC32036gf.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f121859a[EnumC32036gf.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f121859a[EnumC32036gf.Notification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f121859a[EnumC32036gf.Command.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: a */
    public static <T extends InterfaceC32074hq<T, ?>> C32059hb m128476a(Context context, T t11, EnumC32036gf enumC32036gf, boolean z11, String str, String str2) {
        return m128477a(context, t11, enumC32036gf, z11, str, str2, true);
    }

    /* renamed from: a */
    public static <T extends InterfaceC32074hq<T, ?>> C32059hb m128477a(Context context, T t11, EnumC32036gf enumC32036gf, boolean z11, String str, String str2, boolean z12) {
        byte[] bArrM130448a = C32073hp.m130448a(t11);
        if (bArrM130448a == null) {
            AbstractC31818b.m128227a("invoke convertThriftObjectToBytes method, return null.");
            return null;
        }
        C32059hb c32059hb = new C32059hb();
        if (z11) {
            String strM128377d = C31844b.m128356a(context).m128377d();
            if (TextUtils.isEmpty(strM128377d)) {
                AbstractC31818b.m128227a("regSecret is empty, return null");
                return null;
            }
            try {
                bArrM130448a = C32057h.m130123b(C31893ay.m128721a(strM128377d), bArrM130448a);
            } catch (Exception unused) {
                AbstractC31818b.m128241d("encryption error. ");
            }
        }
        C32051gu c32051gu = new C32051gu();
        c32051gu.f123287a = 5L;
        c32051gu.f123288a = "fakeid";
        c32059hb.m130148a(c32051gu);
        c32059hb.m130150a(ByteBuffer.wrap(bArrM130448a));
        c32059hb.m130146a(enumC32036gf);
        c32059hb.m130159b(z12);
        c32059hb.m130158b(str);
        c32059hb.m130151a(z11);
        c32059hb.m130149a(str2);
        return c32059hb;
    }

    /* renamed from: a */
    public static InterfaceC32074hq m128478a(Context context, C32059hb c32059hb) {
        byte[] bArrM130157a;
        if (c32059hb.m130162b()) {
            byte[] bArrM128426a = C31848f.m128426a(context, c32059hb, EnumC31846d.ASSEMBLE_PUSH_FCM);
            if (bArrM128426a == null) {
                bArrM128426a = C31893ay.m128721a(C31844b.m128356a(context).m128377d());
            }
            try {
                bArrM130157a = C32057h.m130122a(bArrM128426a, c32059hb.m130157a());
            } catch (Exception e11) {
                throw new C31854l("the aes decrypt failed.", e11);
            }
        } else {
            bArrM130157a = c32059hb.m130157a();
        }
        InterfaceC32074hq interfaceC32074hqM128479a = m128479a(c32059hb.m130144a(), c32059hb.f123429b);
        if (interfaceC32074hqM128479a != null) {
            C32073hp.m130447a(interfaceC32074hqM128479a, bArrM130157a);
        }
        return interfaceC32074hqM128479a;
    }

    /* renamed from: a */
    private static InterfaceC32074hq m128479a(EnumC32036gf enumC32036gf, boolean z11) {
        switch (AnonymousClass1.f121859a[enumC32036gf.ordinal()]) {
            case 1:
                return new C32064hg();
            case 2:
                return new C32070hm();
            case 3:
                return new C32068hk();
            case 4:
                return new C32072ho();
            case 5:
                return new C32066hi();
            case 6:
                return new C32052gv();
            case 7:
                return new C32058ha();
            case 8:
                return new C32065hh();
            case 9:
                if (z11) {
                    return new C32062he();
                }
                C32053gw c32053gw = new C32053gw();
                c32053gw.m130067a(true);
                return c32053gw;
            case 10:
                return new C32058ha();
            default:
                return null;
        }
    }
}
