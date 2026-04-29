package com.networkbench.agent.impl.harvest.p406a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29419l {

    /* renamed from: a */
    public static boolean f111126a = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.harvest.a.l$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f111127a;

        static {
            int[] iArr = new int[EnumC29425r.values().length];
            f111127a = iArr;
            try {
                iArr[EnumC29425r.REDIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f111127a[EnumC29425r.INIT_MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f111127a[EnumC29425r.METIRC_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f111127a[EnumC29425r.ACTION_SELECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f111127a[EnumC29425r.UPDATE_HINT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f111127a[EnumC29425r.USER_ACTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f111127a[EnumC29425r.USER_PROFILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f111127a[EnumC29425r.CONTROLLER_DATA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f111127a[EnumC29425r.CRASH_DATA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f111127a[EnumC29425r.ANR_DATA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f111127a[EnumC29425r.RESOURE_HOST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f111127a[EnumC29425r.EXTENSION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f111127a[EnumC29425r.EXTENSION_SEND.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f111127a[EnumC29425r.TRANSACTION_SPAN_DATA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f111127a[EnumC29425r.VIDEO_CAPTURE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f111127a[EnumC29425r.LOG_TASK_URL.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* renamed from: a */
    public static AbstractC29415h m118432a(EnumC29425r enumC29425r, String str, boolean z11) {
        if (enumC29425r == null) {
            throw new IllegalArgumentException("error uploadData");
        }
        switch (AnonymousClass1.f111127a[enumC29425r.ordinal()]) {
            case 1:
                return new C29421n(str, z11);
            case 2:
                return new C29412e(str, z11);
            case 3:
                return new C29411d(str, z11);
            case 4:
                return new C29404a(str, z11);
            case 5:
                return new C29424q(str, z11);
            case 6:
                return new C29426s(str, z11);
            case 7:
                return new C29427t(str, z11);
            case 8:
                return new C29413f(str, z11);
            case 9:
                return new C29414g(str, z11);
            case 10:
                return new C29409b(str, z11);
            case 11:
                return new C29422o(str, z11);
            case 12:
                return new C29417j(str, z11);
            case 13:
                return new C29416i(str, z11);
            case 14:
                return new C29423p(str, z11);
            case 15:
                return new C29428u(str, z11);
            case 16:
                return new C29418k(str, z11);
            default:
                return null;
        }
    }
}
