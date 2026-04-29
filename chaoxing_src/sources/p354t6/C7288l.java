package p354t6;

import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t6.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7288l {
    /* renamed from: a */
    public static InterfaceC7287k m24470a(Class<? extends InterfaceC7287k> clazz, Object... params) throws SecurityException {
        Constructor<?> constructor;
        if (clazz == null) {
            return null;
        }
        try {
            Constructor<?>[] constructors = clazz.getConstructors();
            if (constructors != null && constructors.length != 0) {
                int length = constructors.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i9];
                    if (constructor.getParameterTypes().length == params.length) {
                        break;
                    }
                    i9++;
                }
                if (constructor == null) {
                    return null;
                }
                return (InterfaceC7287k) constructor.newInstance(params);
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
