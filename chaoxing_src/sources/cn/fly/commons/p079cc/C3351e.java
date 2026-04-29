package cn.fly.commons.p079cc;

import android.content.Intent;
import android.content.pm.PackageManager;
import cn.fly.commons.C3387n;

/* renamed from: cn.fly.commons.cc.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3351e implements InterfaceC3365s<PackageManager> {
    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(PackageManager packageManager, Class<PackageManager> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (C3387n.m6897a("019Wbcbe!dJbhcacc5cgdcg2cj4dMbhbbbgVad'dg").equals(str) && objArr.length == 2) {
            Object obj = objArr[0];
            if (obj instanceof Intent) {
                Object obj2 = objArr[1];
                if (obj2 instanceof Integer) {
                    objArr2[0] = packageManager.queryIntentServices((Intent) obj, ((Integer) obj2).intValue());
                    return true;
                }
            }
        }
        if (C3387n.m6897a("025XchZdg?dc+bKbe!cafUccCcgdcg7eabibhejCbaNcf(b5chLd").equals(str) && objArr.length == 1) {
            Object obj3 = objArr[0];
            if (obj3 instanceof String) {
                objArr2[0] = packageManager.getLaunchIntentForPackage((String) obj3);
                return true;
            }
        }
        if (C3387n.m6897a("015Hbh5d?dgbi$e.bb(d5dbEag1bgbbbg=g>ca").equals(str) && objArr.length == 2) {
            Object obj4 = objArr[0];
            if (obj4 instanceof Integer) {
                Object obj5 = objArr[1];
                if (obj5 instanceof Integer) {
                    objArr2[0] = packageManager.resolveActivity((Intent) obj4, ((Integer) obj5).intValue());
                    return true;
                }
            }
        }
        return false;
    }
}
