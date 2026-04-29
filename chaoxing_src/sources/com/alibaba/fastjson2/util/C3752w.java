package com.alibaba.fastjson2.util;

import com.alibaba.android.arouter.utils.C3209b;
import com.alibaba.fastjson2.InterfaceC3331e;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3486i3;
import com.alibaba.fastjson2.reader.C3497j3;
import com.alibaba.fastjson2.reader.C3508k3;
import com.alibaba.fastjson2.reader.C3519l3;
import com.alibaba.fastjson2.reader.C3530m3;
import com.alibaba.fastjson2.reader.C3541n3;
import com.alibaba.fastjson2.reader.C3552o3;
import com.alibaba.fastjson2.reader.C3563p3;
import com.alibaba.fastjson2.reader.C3574q3;
import com.alibaba.fastjson2.reader.C3585r3;
import com.alibaba.fastjson2.reader.C3596s3;
import com.alibaba.fastjson2.reader.C3607t3;
import com.alibaba.fastjson2.reader.C3629v3;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p379w1.AbstractC7494e;
import p379w1.C7479c2;
import p379w1.C7488d2;
import p379w1.C7497e2;
import p379w1.C7505f2;
import p379w1.C7513g2;
import p379w1.C7521h2;
import p379w1.C7529i2;
import p379w1.C7537j2;
import p379w1.C7545k2;
import p379w1.C7553l2;
import p379w1.C7561m2;
import p379w1.C7569n2;
import p379w1.C7585p2;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3752w extends ClassLoader {

    /* renamed from: d */
    public static ProtectionDomain f7224d;

    /* renamed from: a */
    public final ClassLoader f7226a;

    /* renamed from: e */
    public static Map<String, Class<?>> f7225e = new HashMap();

    /* renamed from: b */
    public static final String f7222b = InterfaceC3331e.class.getPackage().getName() + C3209b.f5673h;

    /* renamed from: c */
    public static final ClassLoader f7223c = InterfaceC3331e.class.getClassLoader();

    public C3752w() {
        this(m7961c());
    }

    static {
        Class<?>[] clsArr = {Object.class, Type.class, C3753x.class, JSONReader.class, AbstractC3504k.class, InterfaceC3618u3.class, C3519l3.class, C3530m3.class, C3541n3.class, C3552o3.class, C3563p3.class, C3574q3.class, C3574q3.class, C3585r3.class, C3596s3.class, C3607t3.class, C3486i3.class, C3497j3.class, C3508k3.class, C3629v3.class, JSONWriter.class, JSONWriter.C3313a.class, AbstractC7494e.class, a1.y.class, a1.x.class, a1.v.class, a1.g0.class, InterfaceC7577o2.class, C7505f2.class, C7513g2.class, C7521h2.class, C7529i2.class, C7537j2.class, C7545k2.class, C7553l2.class, C7561m2.class, C7569n2.class, C7479c2.class, C7488d2.class, C7497e2.class, C7585p2.class, List.class, Map.class, C3748u.m7958a()};
        for (int i9 = 0; i9 < 44; i9++) {
            Class<?> cls = clsArr[i9];
            f7225e.put(cls.getName(), cls);
        }
        f7224d = (ProtectionDomain) AccessController.doPrivileged(new PrivilegedAction() { // from class: com.alibaba.fastjson2.util.v
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return C3752w.class.getProtectionDomain();
            }
        });
    }

    public C3752w(ClassLoader classLoader) {
        super(classLoader);
        this.f7226a = classLoader;
    }

    /* renamed from: b */
    public Class<?> m7962b(String str, byte[] bArr, int i9, int i10) throws ClassFormatError {
        return defineClass(str, bArr, i9, i10, f7224d);
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z9) throws ClassNotFoundException {
        Class<?> cls = f7225e.get(str);
        return cls != null ? cls : super.loadClass(str, z9);
    }

    /* renamed from: c */
    public static ClassLoader m7961c() throws ClassNotFoundException {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                contextClassLoader.loadClass(C3752w.class.getName());
                return contextClassLoader;
            } catch (ClassNotFoundException unused) {
            }
        }
        return C3752w.class.getClassLoader();
    }

    /* renamed from: d */
    public boolean m7963d(Class<?> cls) {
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
