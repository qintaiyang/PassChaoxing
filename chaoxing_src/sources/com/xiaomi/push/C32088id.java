package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.id */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32088id {

    /* renamed from: a */
    private static int f123773a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static void m130541a(AbstractC32085ia abstractC32085ia, byte b11) {
        m130542a(abstractC32085ia, b11, f123773a);
    }

    /* renamed from: a */
    public static void m130542a(AbstractC32085ia abstractC32085ia, byte b11, int i11) throws C32078hu {
        if (i11 <= 0) {
            throw new C32078hu("Maximum skip depth exceeded");
        }
        int i12 = 0;
        switch (b11) {
            case 2:
                abstractC32085ia.mo130496a();
                return;
            case 3:
                abstractC32085ia.mo130471a();
                return;
            case 4:
                abstractC32085ia.mo130472a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                abstractC32085ia.mo130483a();
                return;
            case 8:
                abstractC32085ia.mo130473a();
                return;
            case 10:
                abstractC32085ia.mo130474a();
                return;
            case 11:
                abstractC32085ia.mo130482a();
                return;
            case 12:
                abstractC32085ia.mo130479a();
                while (true) {
                    byte b12 = abstractC32085ia.mo130475a().f123754a;
                    if (b12 == 0) {
                        abstractC32085ia.mo130503f();
                        return;
                    } else {
                        m130542a(abstractC32085ia, b12, i11 - 1);
                        abstractC32085ia.mo130504g();
                    }
                }
            case 13:
                C32083hz c32083hzMo130477a = abstractC32085ia.mo130477a();
                while (i12 < c32083hzMo130477a.f123760a) {
                    int i13 = i11 - 1;
                    m130542a(abstractC32085ia, c32083hzMo130477a.f123759a, i13);
                    m130542a(abstractC32085ia, c32083hzMo130477a.f123761b, i13);
                    i12++;
                }
                abstractC32085ia.mo130505h();
                return;
            case 14:
                C32089ie c32089ieMo130478a = abstractC32085ia.mo130478a();
                while (i12 < c32089ieMo130478a.f123775a) {
                    m130542a(abstractC32085ia, c32089ieMo130478a.f123774a, i11 - 1);
                    i12++;
                }
                abstractC32085ia.mo130507j();
                return;
            case 15:
                C32082hy c32082hyMo130476a = abstractC32085ia.mo130476a();
                while (i12 < c32082hyMo130476a.f123758a) {
                    m130542a(abstractC32085ia, c32082hyMo130476a.f123757a, i11 - 1);
                    i12++;
                }
                abstractC32085ia.mo130506i();
                return;
        }
    }
}
