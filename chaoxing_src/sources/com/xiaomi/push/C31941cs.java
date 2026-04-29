package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cs */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31941cs {
    /* renamed from: a */
    public static int m129060a(InterfaceC32074hq interfaceC32074hq, EnumC32036gf enumC32036gf) {
        int iM129394a;
        switch (AnonymousClass1.f122213a[enumC32036gf.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return C31968ds.m129394a(enumC32036gf.m129849a());
            case 11:
                iM129394a = C31968ds.m129394a(enumC32036gf.m129849a());
                if (interfaceC32074hq != null) {
                    try {
                        if (interfaceC32074hq instanceof C32053gw) {
                            String str = ((C32053gw) interfaceC32074hq).f123354d;
                            if (!TextUtils.isEmpty(str) && C31968ds.m129395a(C31968ds.m129402a(str)) != -1) {
                                return C31968ds.m129395a(C31968ds.m129402a(str));
                            }
                        } else if (interfaceC32074hq instanceof C32062he) {
                            String str2 = ((C32062he) interfaceC32074hq).f123462d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (C31968ds.m129395a(C31968ds.m129402a(str2)) != -1) {
                                    iM129394a = C31968ds.m129395a(C31968ds.m129402a(str2));
                                }
                                if (EnumC32046gp.UploadTinyData.equals(C31968ds.m129402a(str2))) {
                                    return -1;
                                }
                                return iM129394a;
                            }
                        }
                    } catch (Exception unused) {
                        AbstractC31818b.m128241d("PERF_ERROR : parse Notification type error");
                    }
                }
                return iM129394a;
            case 12:
                iM129394a = C31968ds.m129394a(enumC32036gf.m129849a());
                if (interfaceC32074hq != null) {
                    try {
                        if (interfaceC32074hq instanceof C32058ha) {
                            String strM130131b = ((C32058ha) interfaceC32074hq).m130131b();
                            if (!TextUtils.isEmpty(strM130131b) && EnumC31980ed.m129475a(strM130131b) != -1) {
                                return EnumC31980ed.m129475a(strM130131b);
                            }
                        } else if (interfaceC32074hq instanceof C32056gz) {
                            String strM130100a = ((C32056gz) interfaceC32074hq).m130100a();
                            if (!TextUtils.isEmpty(strM130100a) && EnumC31980ed.m129475a(strM130100a) != -1) {
                                return EnumC31980ed.m129475a(strM130100a);
                            }
                        }
                    } catch (Exception unused2) {
                        AbstractC31818b.m128241d("PERF_ERROR : parse Command type error");
                        break;
                    }
                }
                return iM129394a;
            default:
                return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.cs$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f122213a;

        static {
            int[] iArr = new int[EnumC32036gf.values().length];
            f122213a = iArr;
            try {
                iArr[EnumC32036gf.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122213a[EnumC32036gf.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122213a[EnumC32036gf.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122213a[EnumC32036gf.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f122213a[EnumC32036gf.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f122213a[EnumC32036gf.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f122213a[EnumC32036gf.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f122213a[EnumC32036gf.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f122213a[EnumC32036gf.MultiConnectionBroadcast.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f122213a[EnumC32036gf.MultiConnectionResult.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f122213a[EnumC32036gf.Notification.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f122213a[EnumC32036gf.Command.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: a */
    public static int m129058a(Context context, int i11) {
        int iM129789a = C32029fz.m129789a(context);
        if (-1 == iM129789a) {
            return -1;
        }
        return (i11 * (iM129789a == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a */
    public static int m129059a(EnumC32036gf enumC32036gf) {
        return C31968ds.m129394a(enumC32036gf.m129849a());
    }

    /* renamed from: a */
    public static void m129064a(String str, Context context, byte[] bArr) {
        if (context == null || bArr == null || bArr.length <= 0) {
            return;
        }
        C32059hb c32059hb = new C32059hb();
        try {
            C32073hp.m130447a(c32059hb, bArr);
            m129062a(str, context, c32059hb, bArr.length);
        } catch (C32078hu unused) {
            AbstractC31818b.m128227a("fail to convert bytes to container");
        }
    }

    /* renamed from: a */
    public static void m129062a(String str, Context context, C32059hb c32059hb, int i11) {
        EnumC32036gf enumC32036gfM130144a;
        if (context == null || c32059hb == null || (enumC32036gfM130144a = c32059hb.m130144a()) == null) {
            return;
        }
        int iM129059a = m129059a(enumC32036gfM130144a);
        if (i11 <= 0) {
            byte[] bArrM130448a = C32073hp.m130448a(c32059hb);
            i11 = bArrM130448a != null ? bArrM130448a.length : 0;
        }
        m129061a(str, context, iM129059a, i11);
    }

    /* renamed from: a */
    public static void m129061a(String str, Context context, int i11, int i12) {
        if (i11 <= 0 || i12 <= 0) {
            return;
        }
        int iM129058a = m129058a(context, i12);
        if (i11 != C31968ds.m129395a(EnumC32046gp.UploadTinyData)) {
            C31969dt.m129410a(context.getApplicationContext()).m129412a(str, i11, 1L, iM129058a);
        }
    }

    /* renamed from: a */
    public static void m129063a(String str, Context context, InterfaceC32074hq interfaceC32074hq, EnumC32036gf enumC32036gf, int i11) {
        m129061a(str, context, m129060a(interfaceC32074hq, enumC32036gf), i11);
    }
}
