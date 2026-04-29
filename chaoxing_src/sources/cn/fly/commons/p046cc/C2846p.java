package cn.fly.commons.p046cc;

/* renamed from: cn.fly.commons.cc.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2846p implements InterfaceC2849s<ServiceConnectionC2845o> {
    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(ServiceConnectionC2845o serviceConnectionC2845o, Class<ServiceConnectionC2845o> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C2842l)) {
            return false;
        }
        serviceConnectionC2845o.m3379a((C2842l) obj);
        return true;
    }
}
