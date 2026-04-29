package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.C32052gv;
import com.xiaomi.push.C32053gw;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.bc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32177bc {
    /* renamed from: a */
    public static InterfaceC32074hq m130951a(Context context, C32059hb c32059hb) {
        if (c32059hb.m130162b()) {
            return null;
        }
        byte[] bArrM130157a = c32059hb.m130157a();
        InterfaceC32074hq interfaceC32074hqM130952a = m130952a(c32059hb.m130144a(), c32059hb.f123429b);
        if (interfaceC32074hqM130952a != null) {
            C32073hp.m130447a(interfaceC32074hqM130952a, bArrM130157a);
        }
        return interfaceC32074hqM130952a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.bc$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f124113a;

        static {
            int[] iArr = new int[EnumC32036gf.values().length];
            f124113a = iArr;
            try {
                iArr[EnumC32036gf.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f124113a[EnumC32036gf.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f124113a[EnumC32036gf.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f124113a[EnumC32036gf.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f124113a[EnumC32036gf.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f124113a[EnumC32036gf.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f124113a[EnumC32036gf.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f124113a[EnumC32036gf.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f124113a[EnumC32036gf.Notification.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f124113a[EnumC32036gf.Command.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: a */
    private static InterfaceC32074hq m130952a(EnumC32036gf enumC32036gf, boolean z11) {
        switch (AnonymousClass1.f124113a[enumC32036gf.ordinal()]) {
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
