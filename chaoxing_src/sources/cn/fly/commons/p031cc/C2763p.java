package cn.fly.commons.p031cc;

/* renamed from: cn.fly.commons.cc.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2763p implements InterfaceC2766s<ServiceConnectionC2762o> {
    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(ServiceConnectionC2762o serviceConnectionC2762o, Class<ServiceConnectionC2762o> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C2759l)) {
            return false;
        }
        serviceConnectionC2762o.m3100a((C2759l) obj);
        return true;
    }
}
