package cn.fly.commons.p079cc;

import cn.fly.commons.C3386m;

/* renamed from: cn.fly.commons.cc.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3353g implements InterfaceC3365s<C3352f> {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6648a(C3352f c3352f, Class<C3352f> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("new".equals(str) && objArr.length == 2) {
            objArr2[0] = new C3352f((String) objArr[0], ((Integer) objArr[1]).intValue());
        } else if (C3386m.m6881a("009l$fiMk2gnEk0flfk9g>gl").equals(str) && objArr.length == 2) {
            c3352f.m6658a((String) objArr[0], (String) objArr[1]);
        } else if (C3386m.m6881a("009(gl)hk_gnQk3flfk?gRgl").equals(str) && objArr.length == 2) {
            objArr2[0] = c3352f.m6662b((String) objArr[0], (String) objArr[1]);
        } else if (C3386m.m6881a("010l5fi;kEhlfmfmFihfg").equals(str) && objArr.length == 2) {
            Object obj = objArr[1];
            if (obj instanceof Boolean) {
                c3352f.m6659a((String) objArr[0], ((Boolean) obj).booleanValue());
            }
        } else if (C3386m.m6881a("010.gl_hk-hlfmfm<ihfg").equals(str) && objArr.length == 2) {
            Object obj2 = objArr[1];
            if (obj2 instanceof Boolean) {
                objArr2[0] = Boolean.valueOf(c3352f.m6663b((String) objArr[0], ((Boolean) obj2).booleanValue()));
            }
        } else if (C3386m.m6881a("007l)fi0kMhgfmQg4gl").equals(str) && objArr.length == 2) {
            Object obj3 = objArr[1];
            if (obj3 instanceof Long) {
                c3352f.m6656a((String) objArr[0], ((Long) obj3).longValue());
            }
        } else if (C3386m.m6881a("007Qgl+hk1hgfm<gOgl").equals(str) && objArr.length == 2) {
            Object obj4 = objArr[1];
            if (obj4 instanceof Long) {
                objArr2[0] = Long.valueOf(c3352f.m6661b((String) objArr[0], ((Long) obj4).longValue()));
            }
        } else if (C3386m.m6881a("006lPfiLkLggGgk").equals(str) && objArr.length == 2) {
            Object obj5 = objArr[1];
            if (obj5 instanceof Integer) {
                c3352f.m6655a((String) objArr[0], ((Integer) obj5).intValue());
            }
        } else if (C3386m.m6881a("006LglKhkGggTgk").equals(str) && objArr.length == 2) {
            objArr2[0] = Integer.valueOf(c3352f.m6660b((String) objArr[0], ((Integer) objArr[1]).intValue()));
        } else if (C3386m.m6881a("006l1fiCkGijhhji").equals(str) && objArr.length == 2) {
            c3352f.m6657a((String) objArr[0], objArr[1]);
        } else if (C3386m.m6881a("0060glAhkOijhhji").equals(str) && objArr.length == 1) {
            objArr2[0] = c3352f.m6653a((String) objArr[0]);
        } else {
            if (!"clr".equals(str)) {
                return false;
            }
            c3352f.m6654a();
        }
        return true;
    }
}
