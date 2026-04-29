package cn.fly.tools.p037a;

import cn.fly.commons.C2787m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: cn.fly.tools.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2842g implements InterfaceC2836a {
    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3814a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2) throws Throwable {
        Method method = (Method) Class.class.getDeclaredMethod(C2787m.m3318a("017Agl-hk9hnIheif(flUh+feje8hkjIfmfe"), String.class, Class[].class).invoke(cls, str, clsArr);
        method.setAccessible(true);
        return (T) method.invoke(obj, objArr);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: b */
    public Class mo3819b(String str) throws Throwable {
        return (Class) Class.class.getDeclaredMethod(C2787m.m3318a("007Nghfmflgi0fGfh)h"), String.class).invoke(null, str);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3816a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls) throws Throwable {
        return (T) mo3814a((Class) Class.class.getDeclaredMethod(C2787m.m3318a("007'ghfmflgiEf@fhPh"), String.class).invoke(null, str), obj, str2, clsArr, objArr, cls);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3815a(String str) throws Throwable {
        return (T) Class.class.getDeclaredMethod(C2787m.m3318a("011gh1higgLg0hkHkfgeh"), null).invoke((Class) Class.class.getDeclaredMethod(C2787m.m3318a("007HghfmflgiQf;fh3h"), String.class).invoke(null, str), null);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3817a(String str, String str2, Object obj, Class<?> cls) throws Throwable {
        Field field = (Field) Class.class.getDeclaredMethod(C2787m.m3318a("016)glThk.hnJheifHfl8h!feiefk(hiQfe"), String.class).invoke((Class) Class.class.getDeclaredMethod(C2787m.m3318a("007Fghfmflgi!fIfhLh"), String.class).invoke(null, str), str2);
        field.setAccessible(true);
        return (T) field.get(obj);
    }

    @Override // cn.fly.tools.p037a.InterfaceC2836a
    /* renamed from: a */
    public <T> T mo3818a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        if (clsArr != null && clsArr.length != 0 && objArr != null && objArr.length != 0) {
            Constructor constructor = (Constructor) Class.class.getDeclaredMethod(C2787m.m3318a("022NglChkQhn+heifVfl+hKfegffm>gJhkUk'flfi0ekKfmfl"), Class[].class).invoke((Class) Class.class.getDeclaredMethod(C2787m.m3318a("0075ghfmflgiRfGfhKh"), String.class).invoke(null, str), clsArr);
            constructor.setAccessible(true);
            return (T) constructor.newInstance(objArr);
        }
        return (T) mo3815a(str);
    }
}
