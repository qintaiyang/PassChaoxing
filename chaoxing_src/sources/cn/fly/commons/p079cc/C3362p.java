package cn.fly.commons.p079cc;

/* renamed from: cn.fly.commons.cc.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3362p implements InterfaceC3365s<ServiceConnectionC3361o> {
    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(ServiceConnectionC3361o serviceConnectionC3361o, Class<ServiceConnectionC3361o> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof C3358l)) {
            return false;
        }
        serviceConnectionC3361o.m6670a((C3358l) obj);
        return true;
    }
}
