package cn.fly.commons.p079cc;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import cn.fly.commons.C3387n;
import cn.fly.commons.p079cc.C3371y;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: cn.fly.commons.cc.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3366t {

    /* renamed from: a */
    private static final HashMap<String, Class<?>> f4964a;

    /* renamed from: b */
    private final HashMap<String, HashMap<String, String[][]>> f4965b = new HashMap<>();

    /* renamed from: c */
    private final HashMap<Class<?>, InterfaceC3365s<?>> f4966c = new HashMap<>();

    /* renamed from: a */
    public void m6703a(byte[] bArr) throws Throwable {
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), "utf-8"));
        try {
            try {
                HashMap<String, String[][]> map = null;
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    String strSubstring = line.substring(0, 2);
                    String strSubstring2 = line.substring(2);
                    if (":P".equals(strSubstring)) {
                        arrayList.addAll(Arrays.asList(strSubstring2.split("#")));
                    } else if (":C".equals(strSubstring)) {
                        String str = (String) arrayList.get(Integer.parseInt(strSubstring2));
                        map = this.f4965b.get(str);
                        if (map == null) {
                            map = new HashMap<>();
                            this.f4965b.put(str, map);
                        }
                    } else {
                        String[] strArrSplit = strSubstring2.split("#");
                        String str2 = (String) arrayList.get(Integer.parseInt(strArrSplit[0]));
                        String[][] strArr = new String[Integer.parseInt(strArrSplit[1])][];
                        for (int i11 = 2; i11 < strArrSplit.length; i11++) {
                            String str3 = strArrSplit[i11].startsWith("+") ? "+" : null;
                            if (strArrSplit[i11].length() > 1) {
                                String[] strArrSplit2 = strArrSplit[i11].substring(1).split(",");
                                String[] strArr2 = new String[strArrSplit2.length + 1];
                                strArr2[0] = str3;
                                int i12 = 0;
                                while (i12 < strArrSplit2.length) {
                                    int i13 = i12 + 1;
                                    strArr2[i13] = (String) arrayList.get(Integer.parseInt(strArrSplit2[i12]));
                                    i12 = i13;
                                }
                                strArr[i11 - 2] = strArr2;
                            } else {
                                strArr[i11 - 2] = new String[]{str3};
                            }
                        }
                        map.put(str2, strArr);
                    }
                }
            } catch (Throwable unused) {
                this.f4965b.clear();
            }
        } finally {
            bufferedReader.close();
        }
    }

    static {
        HashMap<String, Class<?>> map = new HashMap<>();
        f4964a = map;
        map.put(C3387n.m6897a("003NbgHcg"), Integer.TYPE);
        map.put(C3387n.m6897a("0067babibedd1ed"), Double.TYPE);
        map.put("long", Long.TYPE);
        map.put(C3387n.m6897a("005 cdQeQbi'bg"), Float.TYPE);
        map.put(TypedValues.Custom.S_BOOLEAN, Boolean.TYPE);
        map.put("short", Short.TYPE);
        map.put("byte", Byte.TYPE);
        map.put(C3387n.m6897a("004afbVbh"), Character.TYPE);
        map.put("void", Void.TYPE);
    }

    /* renamed from: b */
    private boolean m6699b(Class<?> cls, Class<?> cls2) {
        if (cls == Byte.TYPE && cls2 == Byte.class) {
            return true;
        }
        if (cls == Short.TYPE && (cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Character.TYPE && (cls2 == Character.class || cls2 == Short.class || cls2 == Byte.class)) {
            return true;
        }
        if (cls == Integer.TYPE && (cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Long.TYPE && (cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Float.TYPE && (cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        if (cls == Double.TYPE && (cls2 == Double.class || cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) {
            return true;
        }
        return cls == Boolean.TYPE && cls2 == Boolean.class;
    }

    public C3366t() {
        m6702a(C3371y.a.class, C3371y.a.class);
    }

    /* renamed from: a */
    public void m6702a(Class<?> cls, Class<? extends InterfaceC3365s<?>> cls2) {
        try {
            InterfaceC3365s<?> interfaceC3365sNewInstance = cls2.getDeclaredConstructor(null).newInstance(null);
            if (this.f4966c.get(cls) == null) {
                this.f4966c.put(cls, interfaceC3365sNewInstance);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m6704a(Object obj, Class<?> cls, String str, Object[] objArr, C3364r c3364r) throws Throwable {
        InterfaceC3365s<?> interfaceC3365s = null;
        for (Class<?> superclass = cls; interfaceC3365s == null && superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            interfaceC3365s = this.f4966c.get(superclass);
        }
        if (interfaceC3365s == null) {
            return false;
        }
        boolean[] zArr = new boolean[1];
        Object[] objArr2 = new Object[1];
        Throwable[] thArr = new Throwable[1];
        boolean zMo6648a = interfaceC3365s.mo6648a(obj, cls, str, objArr, zArr, objArr2, thArr);
        if (zMo6648a) {
            Throwable th2 = thArr[0];
            if (th2 == null) {
                if (!zArr[0]) {
                    c3364r.m6685a(objArr2[0]);
                    return zMo6648a;
                }
            } else {
                throw th2;
            }
        }
        return zMo6648a;
    }

    /* renamed from: a */
    public boolean[] m6706a(Class<?>[] clsArr, Object[] objArr, boolean[] zArr) {
        zArr[0] = true;
        if (clsArr.length != objArr.length) {
            return null;
        }
        boolean[] zArr2 = new boolean[clsArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj != null) {
                Class<?> cls = clsArr[i11];
                if (cls.isInterface() && (obj instanceof C3371y)) {
                    zArr2[i11] = true;
                    zArr[0] = false;
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (!m6699b(cls, cls2) && !cls.isAssignableFrom(cls2)) {
                        return null;
                    }
                    zArr2[i11] = false;
                }
            }
        }
        return zArr2;
    }

    /* renamed from: a */
    public Object[] m6705a(C3364r c3364r, Class<?>[] clsArr, Object[] objArr, boolean[] zArr) {
        Object[] objArr2 = new Object[zArr.length];
        for (int i11 = 0; i11 < zArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj != null) {
                if (zArr[i11]) {
                    objArr2[i11] = c3364r.m6683a(obj, true, clsArr[i11]);
                } else {
                    objArr2[i11] = obj;
                }
            }
        }
        return objArr2;
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    /* renamed from: a */
    public java.lang.reflect.Constructor m6700a(java.lang.Class<?> r12, java.lang.Object[] r13, boolean[][] r14) throws java.lang.Throwable {
        /*
            r11 = this;
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String[][]>> r0 = r11.f4965b
            java.lang.String r1 = r12.getName()
            java.lang.Object r0 = r0.get(r1)
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 == 0) goto L53
            java.lang.String r1 = "006Rgcbg8cMbg2g9ge"
            java.lang.String r1 = cn.fly.commons.C3387n.m6897a(r1)
            java.lang.Object r0 = r0.get(r1)
            java.lang.String[][] r0 = (java.lang.String[][]) r0
            if (r0 == 0) goto L53
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L20:
            if (r3 >= r1) goto L53
            r4 = r0[r3]
            int r5 = r4.length
            r6 = 1
            int r5 = r5 - r6
            int r7 = r13.length
            if (r5 != r7) goto L50
            int r5 = r13.length
            java.lang.Class[] r7 = new java.lang.Class[r5]
            r8 = 0
        L2e:
            if (r8 >= r5) goto L3f
            int r9 = r8 + 1
            r10 = r4[r9]
            java.lang.Class r10 = r11.m6698a(r10)
            r7[r8] = r10
            if (r10 != 0) goto L3d
            goto L50
        L3d:
            r8 = r9
            goto L2e
        L3f:
            boolean[] r4 = new boolean[r6]
            boolean[] r5 = r11.m6706a(r7, r13, r4)
            if (r5 == 0) goto L50
            r14[r2] = r5
            r14[r6] = r4
            java.lang.reflect.Constructor r12 = r12.getDeclaredConstructor(r7)
            return r12
        L50:
            int r3 = r3 + 1
            goto L20
        L53:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.p079cc.C3366t.m6700a(java.lang.Class, java.lang.Object[], boolean[][]):java.lang.reflect.Constructor");
    }

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    /* renamed from: a */
    public java.lang.reflect.Method m6701a(java.lang.Class<?> r15, java.lang.String r16, boolean r17, java.lang.Object[] r18, boolean[][] r19) throws java.lang.Throwable {
        /*
            r14 = this;
            r0 = r16
            r1 = r18
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String[][]>> r2 = r14.f4965b
            java.lang.String r3 = r15.getName()
            java.lang.Object r2 = r2.get(r3)
            java.util.HashMap r2 = (java.util.HashMap) r2
            if (r2 == 0) goto L5c
            java.lang.Object r2 = r2.get(r0)
            java.lang.String[][] r2 = (java.lang.String[][]) r2
            if (r2 == 0) goto L5c
            int r3 = r2.length
            r4 = 0
            r5 = 0
        L1d:
            if (r5 >= r3) goto L5c
            r6 = r2[r5]
            r7 = r6[r4]
            r8 = 1
            if (r7 == 0) goto L2a
            r9 = 1
        L27:
            r7 = r17
            goto L2c
        L2a:
            r9 = 0
            goto L27
        L2c:
            if (r7 != r9) goto L59
            int r9 = r6.length
            int r9 = r9 - r8
            int r10 = r1.length
            if (r9 != r10) goto L59
            int r9 = r1.length
            java.lang.Class[] r10 = new java.lang.Class[r9]
            r11 = 0
        L37:
            if (r11 >= r9) goto L48
            int r12 = r11 + 1
            r13 = r6[r12]
            java.lang.Class r13 = r14.m6698a(r13)
            r10[r11] = r13
            if (r13 != 0) goto L46
            goto L59
        L46:
            r11 = r12
            goto L37
        L48:
            boolean[] r6 = new boolean[r8]
            boolean[] r9 = r14.m6706a(r10, r1, r6)
            if (r9 == 0) goto L59
            r19[r4] = r9
            r19[r8] = r6
            java.lang.reflect.Method r15 = r15.getDeclaredMethod(r0, r10)
            return r15
        L59:
            int r5 = r5 + 1
            goto L1d
        L5c:
            r15 = 0
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.p079cc.C3366t.m6701a(java.lang.Class, java.lang.String, boolean, java.lang.Object[], boolean[][]):java.lang.reflect.Method");
    }

    /* renamed from: a */
    private Class<?> m6698a(String str) {
        Class<?> cls = f4964a.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
