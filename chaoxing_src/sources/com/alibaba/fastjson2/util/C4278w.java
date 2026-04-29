package com.alibaba.fastjson2.util;

import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3857e;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4012i3;
import com.alibaba.fastjson2.reader.C4023j3;
import com.alibaba.fastjson2.reader.C4034k3;
import com.alibaba.fastjson2.reader.C4045l3;
import com.alibaba.fastjson2.reader.C4056m3;
import com.alibaba.fastjson2.reader.C4067n3;
import com.alibaba.fastjson2.reader.C4078o3;
import com.alibaba.fastjson2.reader.C4089p3;
import com.alibaba.fastjson2.reader.C4100q3;
import com.alibaba.fastjson2.reader.C4111r3;
import com.alibaba.fastjson2.reader.C4122s3;
import com.alibaba.fastjson2.reader.C4133t3;
import com.alibaba.fastjson2.reader.C4155v3;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40912c2;
import p1035w1.C40921d2;
import p1035w1.C40930e2;
import p1035w1.C40938f2;
import p1035w1.C40946g2;
import p1035w1.C40954h2;
import p1035w1.C40962i2;
import p1035w1.C40970j2;
import p1035w1.C40978k2;
import p1035w1.C40986l2;
import p1035w1.C40994m2;
import p1035w1.C41002n2;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4278w extends ClassLoader {

    /* renamed from: d */
    public static ProtectionDomain f8951d;

    /* renamed from: a */
    public final ClassLoader f8953a;

    /* renamed from: e */
    public static Map<String, Class<?>> f8952e = new HashMap();

    /* renamed from: b */
    public static final String f8949b = InterfaceC3857e.class.getPackage().getName() + C3734b.f7400h;

    /* renamed from: c */
    public static final ClassLoader f8950c = InterfaceC3857e.class.getClassLoader();

    public C4278w() {
        this(m11243c());
    }

    static {
        Class<?>[] clsArr = {Object.class, Type.class, C4279x.class, JSONReader.class, AbstractC4030k.class, InterfaceC4144u3.class, C4045l3.class, C4056m3.class, C4067n3.class, C4078o3.class, C4089p3.class, C4100q3.class, C4100q3.class, C4111r3.class, C4122s3.class, C4133t3.class, C4012i3.class, C4023j3.class, C4034k3.class, C4155v3.class, JSONWriter.class, JSONWriter.C3839a.class, AbstractC40927e.class, InterfaceC0050y.class, InterfaceC0049x.class, InterfaceC0047v.class, InterfaceC0032g0.class, InterfaceC41010o2.class, C40938f2.class, C40946g2.class, C40954h2.class, C40962i2.class, C40970j2.class, C40978k2.class, C40986l2.class, C40994m2.class, C41002n2.class, C40912c2.class, C40921d2.class, C40930e2.class, C41018p2.class, List.class, Map.class, C4274u.m11240a()};
        for (int i11 = 0; i11 < 44; i11++) {
            Class<?> cls = clsArr[i11];
            f8952e.put(cls.getName(), cls);
        }
        f8951d = (ProtectionDomain) AccessController.doPrivileged(new PrivilegedAction() { // from class: com.alibaba.fastjson2.util.v
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return C4278w.class.getProtectionDomain();
            }
        });
    }

    public C4278w(ClassLoader classLoader) {
        super(classLoader);
        this.f8953a = classLoader;
    }

    /* renamed from: b */
    public Class<?> m11244b(String str, byte[] bArr, int i11, int i12) throws ClassFormatError {
        return defineClass(str, bArr, i11, i12, f8951d);
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z11) throws ClassNotFoundException {
        Class<?> cls = f8952e.get(str);
        return cls != null ? cls : super.loadClass(str, z11);
    }

    /* renamed from: c */
    public static ClassLoader m11243c() throws ClassNotFoundException {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                contextClassLoader.loadClass(C4278w.class.getName());
                return contextClassLoader;
            } catch (ClassNotFoundException unused) {
            }
        }
        return C4278w.class.getClassLoader();
    }

    /* renamed from: d */
    public boolean m11245d(Class<?> cls) {
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            return false;
        }
        for (ClassLoader parent = this; parent != null; parent = parent.getParent()) {
            if (parent == classLoader) {
                return false;
            }
        }
        return true;
    }
}
