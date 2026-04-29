package cn.fly.commons.p031cc;

import cn.fly.commons.C2787m;

/* renamed from: cn.fly.commons.cc.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2754g implements InterfaceC2766s<C2753f> {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo3078a(C2753f c2753f, Class<C2753f> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("new".equals(str) && objArr.length == 2) {
            objArr2[0] = new C2753f((String) objArr[0], ((Integer) objArr[1]).intValue());
        } else if (C2787m.m3318a("009l$fiMk2gnEk0flfk9g>gl").equals(str) && objArr.length == 2) {
            c2753f.m3088a((String) objArr[0], (String) objArr[1]);
        } else if (C2787m.m3318a("009(gl)hk_gnQk3flfk?gRgl").equals(str) && objArr.length == 2) {
            objArr2[0] = c2753f.m3092b((String) objArr[0], (String) objArr[1]);
        } else if (C2787m.m3318a("010l5fi;kEhlfmfmFihfg").equals(str) && objArr.length == 2) {
            Object obj = objArr[1];
            if (obj instanceof Boolean) {
                c2753f.m3089a((String) objArr[0], ((Boolean) obj).booleanValue());
            }
        } else if (C2787m.m3318a("010.gl_hk-hlfmfm<ihfg").equals(str) && objArr.length == 2) {
            Object obj2 = objArr[1];
            if (obj2 instanceof Boolean) {
                objArr2[0] = Boolean.valueOf(c2753f.m3093b((String) objArr[0], ((Boolean) obj2).booleanValue()));
            }
        } else if (C2787m.m3318a("007l)fi0kMhgfmQg4gl").equals(str) && objArr.length == 2) {
            Object obj3 = objArr[1];
            if (obj3 instanceof Long) {
                c2753f.m3086a((String) objArr[0], ((Long) obj3).longValue());
            }
        } else if (C2787m.m3318a("007Qgl+hk1hgfm<gOgl").equals(str) && objArr.length == 2) {
            Object obj4 = objArr[1];
            if (obj4 instanceof Long) {
                objArr2[0] = Long.valueOf(c2753f.m3091b((String) objArr[0], ((Long) obj4).longValue()));
            }
        } else if (C2787m.m3318a("006lPfiLkLggGgk").equals(str) && objArr.length == 2) {
            Object obj5 = objArr[1];
            if (obj5 instanceof Integer) {
                c2753f.m3085a((String) objArr[0], ((Integer) obj5).intValue());
            }
        } else if (C2787m.m3318a("006LglKhkGggTgk").equals(str) && objArr.length == 2) {
            objArr2[0] = Integer.valueOf(c2753f.m3090b((String) objArr[0], ((Integer) objArr[1]).intValue()));
        } else if (C2787m.m3318a("006l1fiCkGijhhji").equals(str) && objArr.length == 2) {
            c2753f.m3087a((String) objArr[0], objArr[1]);
        } else if (C2787m.m3318a("0060glAhkOijhhji").equals(str) && objArr.length == 1) {
            objArr2[0] = c2753f.m3083a((String) objArr[0]);
        } else {
            if (!"clr".equals(str)) {
                return false;
            }
            c2753f.m3084a();
        }
        return true;
    }
}
