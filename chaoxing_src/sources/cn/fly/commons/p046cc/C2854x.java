package cn.fly.commons.p046cc;

import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import cn.fly.commons.p043a.C2797l;
import cn.fly.commons.p046cc.C2853w;
import cn.fly.commons.p046cc.C2855y;
import cn.fly.commons.p046cc.C2856z;
import com.alibaba.android.arouter.utils.C3209b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;

/* renamed from: cn.fly.commons.cc.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2854x {

    /* renamed from: a */
    public int f3273a;

    /* renamed from: b */
    public String f3274b;

    /* renamed from: c */
    public int f3275c;

    /* renamed from: d */
    public String f3276d;

    /* renamed from: e */
    public String f3277e;

    /* renamed from: f */
    public String f3278f;

    /* renamed from: g */
    public int f3279g;

    /* renamed from: h */
    public String f3280h;

    /* renamed from: i */
    public int f3281i;

    /* renamed from: j */
    public int f3282j;

    /* renamed from: k */
    public int f3283k;

    /* renamed from: l */
    public String f3284l;

    /* renamed from: m */
    public Object[] f3285m;

    /* renamed from: n */
    public String f3286n;

    /* renamed from: o */
    public String[] f3287o;

    /* renamed from: p */
    public String f3288p;

    /* renamed from: q */
    public Object f3289q;

    /* renamed from: r */
    public int f3290r;

    /* renamed from: s */
    public int f3291s;

    /* renamed from: cn.fly.commons.cc.x$a */
    public static class a {

        /* renamed from: a */
        public int f3292a;

        /* renamed from: b */
        public C2848r f3293b;

        /* renamed from: c */
        public List<Object> f3294c;

        /* renamed from: d */
        public boolean f3295d;

        /* renamed from: e */
        public boolean f3296e;

        /* renamed from: f */
        public ArrayList<C2854x> f3297f;

        /* renamed from: g */
        public ArrayList<Object> f3298g;

        /* renamed from: a */
        public Object m3456a() {
            return this.f3293b.m3391a();
        }

        /* renamed from: b */
        public Object m3460b(String str) {
            return this.f3293b.m3393a(str);
        }

        /* renamed from: a */
        public void m3457a(Object obj) {
            this.f3293b.m3394a(obj);
        }

        /* renamed from: b */
        public void m3461b(String str, Object obj) {
            this.f3293b.m3396a(str, obj);
        }

        /* renamed from: a */
        public Class<?> m3455a(String str) {
            return this.f3293b.m3400b(str);
        }

        /* renamed from: a */
        public void m3458a(String str, Class<?> cls) {
            this.f3293b.m3395a(str, cls);
        }

        /* renamed from: a */
        public void m3459a(String str, Object obj) {
            this.f3293b.m3401b(str, obj);
        }
    }

    public C2854x(int i9) {
        this.f3273a = i9;
    }

    /* renamed from: a */
    public void m3447a(C2853w.a aVar) throws Throwable {
        int i9 = 0;
        switch (this.f3273a) {
            case 1:
                this.f3280h = (String) aVar.mo3426b();
                aVar.mo3424a();
                break;
            case 2:
                this.f3289q = aVar.mo3426b();
                break;
            case 3:
                this.f3280h = (String) aVar.mo3426b();
                break;
            case 4:
                this.f3283k = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 5:
                this.f3283k = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 6:
                this.f3291s = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 7:
                this.f3290r = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 9:
                this.f3280h = (String) aVar.mo3426b();
                break;
            case 10:
                this.f3276d = (String) aVar.mo3426b();
                this.f3277e = (String) aVar.mo3426b();
                break;
            case 11:
                this.f3284l = (String) aVar.mo3426b();
                break;
            case 12:
                this.f3288p = (String) aVar.mo3426b();
                this.f3281i = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 13:
                this.f3286n = (String) aVar.mo3426b();
                this.f3284l = (String) aVar.mo3426b();
                break;
            case 14:
                this.f3286n = (String) aVar.mo3426b();
                this.f3288p = (String) aVar.mo3426b();
                this.f3281i = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 16:
                this.f3281i = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 17:
                this.f3286n = (String) aVar.mo3426b();
                break;
            case 18:
                this.f3286n = (String) aVar.mo3426b();
                this.f3281i = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 19:
                this.f3280h = (String) aVar.mo3426b();
                break;
            case 20:
                this.f3278f = (String) aVar.mo3426b();
                break;
            case 21:
                this.f3278f = (String) aVar.mo3426b();
                int iIntValue = ((Integer) aVar.mo3426b()).intValue();
                this.f3279g = iIntValue;
                this.f3279g = iIntValue + aVar.m3427c();
                break;
            case 22:
                this.f3278f = (String) aVar.mo3426b();
                int iIntValue2 = ((Integer) aVar.mo3426b()).intValue();
                this.f3279g = iIntValue2;
                this.f3279g = iIntValue2 + aVar.m3427c();
                break;
            case 24:
                this.f3284l = (String) aVar.mo3426b();
                break;
            case 26:
                this.f3286n = (String) aVar.mo3426b();
                this.f3284l = (String) aVar.mo3426b();
                break;
            case 27:
                this.f3286n = (String) aVar.mo3426b();
                break;
            case 29:
                this.f3280h = (String) aVar.mo3426b();
                this.f3281i = ((Integer) aVar.mo3426b()).intValue();
                int iIntValue3 = ((Integer) aVar.mo3426b()).intValue();
                this.f3282j = iIntValue3;
                this.f3282j = iIntValue3 + aVar.m3427c();
                break;
            case 31:
                this.f3280h = (String) aVar.mo3426b();
                this.f3281i = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 32:
                this.f3281i = ((Integer) aVar.mo3426b()).intValue();
                break;
            case 35:
                this.f3276d = (String) aVar.mo3426b();
                this.f3277e = (String) aVar.mo3426b();
                break;
            case 36:
                int iIntValue4 = ((Integer) aVar.mo3426b()).intValue();
                this.f3287o = new String[iIntValue4];
                while (i9 < iIntValue4) {
                    this.f3287o[i9] = (String) aVar.mo3426b();
                    aVar.mo3424a();
                    i9++;
                }
                break;
            case 37:
                int iIntValue5 = ((Integer) aVar.mo3426b()).intValue();
                this.f3285m = new Object[iIntValue5];
                while (i9 < iIntValue5) {
                    this.f3285m[i9] = aVar.mo3426b();
                    i9++;
                }
                break;
            case 38:
                int iIntValue6 = ((Integer) aVar.mo3426b()).intValue();
                this.f3287o = new String[iIntValue6];
                while (i9 < iIntValue6) {
                    this.f3287o[i9] = (String) aVar.mo3426b();
                    i9++;
                }
                break;
        }
    }

    /* renamed from: b */
    public void m3454b(Object obj, C2848r c2848r) throws Throwable {
        Field declaredField;
        Object objM3391a = c2848r.m3391a();
        if (obj instanceof Map) {
            ((Map) obj).put(this.f3284l, objM3391a);
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.f3284l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(obj, objM3391a);
                return;
            }
        }
        C2854x c2854x = new C2854x(12);
        c2854x.f3274b = this.f3274b;
        c2854x.f3275c = this.f3275c;
        c2854x.f3288p = "set" + Character.toUpperCase(this.f3284l.charAt(0)) + this.f3284l.substring(1);
        c2854x.f3281i = 1;
        c2854x.m3452a(obj, new Object[]{objM3391a}, c2848r);
    }

    public C2854x() {
    }

    /* renamed from: b */
    public void m3453b(Class<?> cls, C2848r c2848r) throws Throwable {
        Field declaredField;
        Object objM3391a = c2848r.m3391a();
        while (cls != null) {
            try {
                declaredField = cls.getDeclaredField(this.f3284l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(null, objM3391a);
                return;
            }
            cls = cls.getSuperclass();
        }
        C2854x c2854x = new C2854x(14);
        c2854x.f3274b = this.f3274b;
        c2854x.f3275c = this.f3275c;
        c2854x.f3286n = this.f3286n;
        c2854x.f3288p = "set" + Character.toUpperCase(this.f3284l.charAt(0)) + this.f3284l.substring(1);
        c2854x.f3281i = 1;
        c2854x.m3450a(cls, new Object[]{objM3391a}, c2848r);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0a6d A[LOOP:13: B:461:0x0a6a->B:463:0x0a6d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0a7a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3448a(a aVar) throws Throwable {
        Object bigDecimal;
        Object objValueOf;
        InputStream byteArrayInputStream;
        boolean z9;
        OutputStream fileOutputStream;
        int i9;
        int length;
        int iIntValue;
        Object objSubstring;
        Object c2855y;
        int i10 = 0;
        int i11 = 0;
        try {
            switch (this.f3273a) {
                case 1:
                    aVar.m3461b(this.f3280h, aVar.m3456a());
                    return;
                case 2:
                    aVar.m3457a(this.f3289q);
                    return;
                case 3:
                    aVar.m3457a(aVar.m3460b(this.f3280h));
                    return;
                case 4:
                    Object objM3456a = aVar.m3456a();
                    Object objM3456a2 = aVar.m3456a();
                    switch (this.f3283k) {
                        case 12:
                            if (objM3456a == null) {
                                if (objM3456a2 == null) {
                                    aVar.m3457a(Boolean.TRUE);
                                    return;
                                } else {
                                    aVar.m3457a(Boolean.FALSE);
                                    return;
                                }
                            }
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                aVar.m3457a(Boolean.valueOf(((Number) objM3456a).doubleValue() == ((Number) objM3456a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3457a(Boolean.valueOf(objM3456a.equals(objM3456a2)));
                                return;
                            }
                        case 13:
                            if (objM3456a == null) {
                                if (objM3456a2 == null) {
                                    aVar.m3457a(Boolean.FALSE);
                                    return;
                                } else {
                                    aVar.m3457a(Boolean.TRUE);
                                    return;
                                }
                            }
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                aVar.m3457a(Boolean.valueOf(((Number) objM3456a).doubleValue() != ((Number) objM3456a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3457a(Boolean.valueOf(!objM3456a.equals(objM3456a2)));
                                return;
                            }
                        case 14:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                aVar.m3457a(Boolean.valueOf(((Number) objM3456a).doubleValue() < ((Number) objM3456a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3457a(Boolean.valueOf(((Comparable) objM3456a).compareTo(objM3456a2) < 0));
                                return;
                            }
                        case 15:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                aVar.m3457a(Boolean.valueOf(((Number) objM3456a).doubleValue() > ((Number) objM3456a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3457a(Boolean.valueOf(((Comparable) objM3456a).compareTo(objM3456a2) > 0));
                                return;
                            }
                        case 16:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                aVar.m3457a(Boolean.valueOf(((Number) objM3456a).doubleValue() <= ((Number) objM3456a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3457a(Boolean.valueOf(((Comparable) objM3456a).compareTo(objM3456a2) <= 0));
                                return;
                            }
                        case 17:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                aVar.m3457a(Boolean.valueOf(((Number) objM3456a).doubleValue() >= ((Number) objM3456a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3457a(Boolean.valueOf(((Comparable) objM3456a).compareTo(objM3456a2) >= 0));
                                return;
                            }
                        case 18:
                            if (String.class.equals(objM3456a2)) {
                                aVar.m3457a(objM3456a == null ? null : String.valueOf(objM3456a));
                                return;
                            }
                            if (Number.class.equals(objM3456a2)) {
                                String strValueOf = String.valueOf(objM3456a);
                                if (strValueOf.contains(C3209b.f5673h)) {
                                    try {
                                        try {
                                            objValueOf = Float.valueOf(Float.parseFloat(strValueOf));
                                        } catch (Throwable unused) {
                                            bigDecimal = new BigDecimal(strValueOf);
                                            objValueOf = bigDecimal;
                                            aVar.m3457a(objValueOf);
                                            return;
                                        }
                                    } catch (Throwable unused2) {
                                        objValueOf = Double.valueOf(Double.parseDouble(strValueOf));
                                    }
                                } else {
                                    try {
                                        try {
                                            objValueOf = Integer.valueOf(Integer.parseInt(strValueOf));
                                        } catch (Throwable unused3) {
                                            objValueOf = Long.valueOf(Long.parseLong(strValueOf));
                                        }
                                    } catch (Throwable unused4) {
                                        bigDecimal = new BigInteger(strValueOf);
                                        objValueOf = bigDecimal;
                                        aVar.m3457a(objValueOf);
                                        return;
                                    }
                                }
                                aVar.m3457a(objValueOf);
                                return;
                            }
                            if (!Double.class.equals(objM3456a2) && !Double.TYPE.equals(objM3456a2)) {
                                if (!Float.class.equals(objM3456a2) && !Float.TYPE.equals(objM3456a2)) {
                                    if (!Integer.class.equals(objM3456a2) && !Integer.TYPE.equals(objM3456a2)) {
                                        if (!Long.class.equals(objM3456a2) && !Long.TYPE.equals(objM3456a2)) {
                                            if (!Short.class.equals(objM3456a2) && !Short.TYPE.equals(objM3456a2)) {
                                                if (!Character.class.equals(objM3456a2) && !Character.TYPE.equals(objM3456a2)) {
                                                    if (!Byte.class.equals(objM3456a2) && !Byte.TYPE.equals(objM3456a2)) {
                                                        if (!Boolean.class.equals(objM3456a2)) {
                                                            if (BigInteger.class.equals(objM3456a2)) {
                                                                aVar.m3457a(new BigInteger(String.valueOf(objM3456a)));
                                                                return;
                                                            } else if (BigDecimal.class.equals(objM3456a2)) {
                                                                aVar.m3457a(new BigDecimal(String.valueOf(objM3456a)));
                                                                return;
                                                            } else {
                                                                aVar.m3457a(((Class) objM3456a2).cast(objM3456a));
                                                                return;
                                                            }
                                                        }
                                                        if (objM3456a == null) {
                                                            aVar.m3457a(Boolean.FALSE);
                                                            return;
                                                        }
                                                        if (objM3456a instanceof Number) {
                                                            aVar.m3457a(Boolean.valueOf(Double.valueOf(objM3456a.toString()).doubleValue() == 0.0d));
                                                            return;
                                                        }
                                                        if (objM3456a instanceof String) {
                                                            aVar.m3457a(Boolean.valueOf(((String) objM3456a).trim().toLowerCase().equals(C2797l.m3050a("004jAekehTg"))));
                                                            return;
                                                        } else if (objM3456a instanceof Boolean) {
                                                            aVar.m3457a(objM3456a);
                                                            return;
                                                        } else {
                                                            aVar.m3457a(Boolean.TRUE);
                                                            return;
                                                        }
                                                    }
                                                    aVar.m3457a(Byte.valueOf(Double.valueOf(String.valueOf(objM3456a)).byteValue()));
                                                    return;
                                                }
                                                if (objM3456a instanceof Integer) {
                                                    aVar.m3457a(Character.valueOf((char) ((Integer) objM3456a).intValue()));
                                                    return;
                                                }
                                                if (objM3456a instanceof Long) {
                                                    aVar.m3457a(Character.valueOf((char) ((Long) objM3456a).longValue()));
                                                    return;
                                                }
                                                if (objM3456a instanceof Short) {
                                                    aVar.m3457a(Character.valueOf((char) ((Short) objM3456a).shortValue()));
                                                    return;
                                                }
                                                if (objM3456a instanceof Byte) {
                                                    aVar.m3457a(Character.valueOf((char) ((Byte) objM3456a).byteValue()));
                                                    return;
                                                }
                                                if (objM3456a instanceof Double) {
                                                    aVar.m3457a(Character.valueOf((char) ((Double) objM3456a).doubleValue()));
                                                    return;
                                                }
                                                if (objM3456a instanceof Float) {
                                                    aVar.m3457a(Character.valueOf((char) ((Float) objM3456a).floatValue()));
                                                    return;
                                                }
                                                throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                                            }
                                            aVar.m3457a(Short.valueOf(Double.valueOf(String.valueOf(objM3456a)).shortValue()));
                                            return;
                                        }
                                        aVar.m3457a(Long.valueOf(Double.valueOf(String.valueOf(objM3456a)).longValue()));
                                        return;
                                    }
                                    aVar.m3457a(Integer.valueOf(Double.valueOf(String.valueOf(objM3456a)).intValue()));
                                    return;
                                }
                                aVar.m3457a(Float.valueOf(Double.valueOf(String.valueOf(objM3456a)).floatValue()));
                                return;
                            }
                            aVar.m3457a(Double.valueOf(String.valueOf(objM3456a)));
                            return;
                        case 19:
                            aVar.m3457a(Boolean.valueOf(((Class) objM3456a2).isInstance(objM3456a)));
                            return;
                        case 20:
                            if (objM3456a instanceof Collection) {
                                if (objM3456a2 instanceof Collection) {
                                    ((Collection) objM3456a).addAll((Collection) objM3456a2);
                                    return;
                                } else {
                                    ((Collection) objM3456a).add(objM3456a2);
                                    return;
                                }
                            }
                            if ((objM3456a instanceof Map) && (objM3456a2 instanceof Map)) {
                                ((Map) objM3456a).putAll((Map) objM3456a2);
                                return;
                            }
                            if (objM3456a2 instanceof String) {
                                byteArrayInputStream = new ByteArrayInputStream(((String) objM3456a2).getBytes("utf-8"));
                            } else if (objM3456a2 instanceof byte[]) {
                                byteArrayInputStream = new ByteArrayInputStream((byte[]) objM3456a2);
                            } else if (objM3456a2 instanceof File) {
                                byteArrayInputStream = new FileInputStream((File) objM3456a2);
                            } else {
                                if (objM3456a2 instanceof InputStream) {
                                    byteArrayInputStream = (InputStream) objM3456a2;
                                    z9 = false;
                                    if (!(objM3456a instanceof File)) {
                                        File file = (File) objM3456a;
                                        if (!file.getParentFile().exists()) {
                                            file.getParentFile().mkdirs();
                                        }
                                        fileOutputStream = new FileOutputStream(file, true);
                                    } else if (objM3456a instanceof OutputStream) {
                                        fileOutputStream = (OutputStream) objM3456a;
                                        z9 = false;
                                    } else {
                                        throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                                    }
                                    byte[] bArr = new byte[1024];
                                    for (i9 = byteArrayInputStream.read(bArr); i9 != -1; i9 = byteArrayInputStream.read(bArr)) {
                                        fileOutputStream.write(bArr, 0, i9);
                                    }
                                    fileOutputStream.flush();
                                    if (z9) {
                                        byteArrayInputStream.close();
                                    }
                                    fileOutputStream.close();
                                    return;
                                }
                                if (objM3456a2 instanceof Serializable) {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    objectOutputStream.writeObject(objM3456a2);
                                    objectOutputStream.flush();
                                    objectOutputStream.close();
                                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                } else {
                                    throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                                }
                            }
                            z9 = true;
                            if (!(objM3456a instanceof File)) {
                            }
                            byte[] bArr2 = new byte[1024];
                            while (i9 != -1) {
                            }
                            fileOutputStream.flush();
                            if (z9) {
                            }
                            fileOutputStream.close();
                            return;
                        case 21:
                            if (objM3456a == null) {
                                objM3456a = "null";
                            }
                            if (objM3456a2 == null) {
                                objM3456a2 = "null";
                            }
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                if (!(objM3456a instanceof Double) && !(objM3456a2 instanceof Double)) {
                                    if (!(objM3456a instanceof Float) && !(objM3456a2 instanceof Float)) {
                                        if (!(objM3456a instanceof Long) && !(objM3456a2 instanceof Long)) {
                                            if (!(objM3456a instanceof Integer) && !(objM3456a2 instanceof Integer)) {
                                                if (!(objM3456a instanceof Short) && !(objM3456a2 instanceof Short)) {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).byteValue() + ((Number) objM3456a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).shortValue() + ((Number) objM3456a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3457a(Integer.valueOf(((Number) objM3456a).intValue() + ((Number) objM3456a2).intValue()));
                                            return;
                                        }
                                        aVar.m3457a(Long.valueOf(((Number) objM3456a).longValue() + ((Number) objM3456a2).longValue()));
                                        return;
                                    }
                                    aVar.m3457a(Float.valueOf(((Number) objM3456a).floatValue() + ((Number) objM3456a2).floatValue()));
                                    return;
                                }
                                aVar.m3457a(Double.valueOf(((Number) objM3456a).doubleValue() + ((Number) objM3456a2).doubleValue()));
                                return;
                            }
                            aVar.m3457a(String.valueOf(objM3456a) + String.valueOf(objM3456a2));
                            return;
                        case 22:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                if (!(objM3456a instanceof Double) && !(objM3456a2 instanceof Double)) {
                                    if (!(objM3456a instanceof Float) && !(objM3456a2 instanceof Float)) {
                                        if (!(objM3456a instanceof Long) && !(objM3456a2 instanceof Long)) {
                                            if (!(objM3456a instanceof Integer) && !(objM3456a2 instanceof Integer)) {
                                                if (!(objM3456a instanceof Short) && !(objM3456a2 instanceof Short)) {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).byteValue() - ((Number) objM3456a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).shortValue() - ((Number) objM3456a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3457a(Integer.valueOf(((Number) objM3456a).intValue() - ((Number) objM3456a2).intValue()));
                                            return;
                                        }
                                        aVar.m3457a(Long.valueOf(((Number) objM3456a).longValue() - ((Number) objM3456a2).longValue()));
                                        return;
                                    }
                                    aVar.m3457a(Float.valueOf(((Number) objM3456a).floatValue() - ((Number) objM3456a2).floatValue()));
                                    return;
                                }
                                aVar.m3457a(Double.valueOf(((Number) objM3456a).doubleValue() - ((Number) objM3456a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                        case 23:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                if (!(objM3456a instanceof Double) && !(objM3456a2 instanceof Double)) {
                                    if (!(objM3456a instanceof Float) && !(objM3456a2 instanceof Float)) {
                                        if (!(objM3456a instanceof Long) && !(objM3456a2 instanceof Long)) {
                                            if (!(objM3456a instanceof Integer) && !(objM3456a2 instanceof Integer)) {
                                                if (!(objM3456a instanceof Short) && !(objM3456a2 instanceof Short)) {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).byteValue() * ((Number) objM3456a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).shortValue() * ((Number) objM3456a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3457a(Integer.valueOf(((Number) objM3456a).intValue() * ((Number) objM3456a2).intValue()));
                                            return;
                                        }
                                        aVar.m3457a(Long.valueOf(((Number) objM3456a).longValue() * ((Number) objM3456a2).longValue()));
                                        return;
                                    }
                                    aVar.m3457a(Float.valueOf(((Number) objM3456a).floatValue() * ((Number) objM3456a2).floatValue()));
                                    return;
                                }
                                aVar.m3457a(Double.valueOf(((Number) objM3456a).doubleValue() * ((Number) objM3456a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                        case 24:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                if (!(objM3456a instanceof Double) && !(objM3456a2 instanceof Double)) {
                                    if (!(objM3456a instanceof Float) && !(objM3456a2 instanceof Float)) {
                                        if (!(objM3456a instanceof Long) && !(objM3456a2 instanceof Long)) {
                                            if (!(objM3456a instanceof Integer) && !(objM3456a2 instanceof Integer)) {
                                                if (!(objM3456a instanceof Short) && !(objM3456a2 instanceof Short)) {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).byteValue() / ((Number) objM3456a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).shortValue() / ((Number) objM3456a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3457a(Integer.valueOf(((Number) objM3456a).intValue() / ((Number) objM3456a2).intValue()));
                                            return;
                                        }
                                        aVar.m3457a(Long.valueOf(((Number) objM3456a).longValue() / ((Number) objM3456a2).longValue()));
                                        return;
                                    }
                                    aVar.m3457a(Float.valueOf(((Number) objM3456a).floatValue() / ((Number) objM3456a2).floatValue()));
                                    return;
                                }
                                aVar.m3457a(Double.valueOf(((Number) objM3456a).doubleValue() / ((Number) objM3456a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                        case 25:
                            if ((objM3456a instanceof Number) && (objM3456a2 instanceof Number)) {
                                if (!(objM3456a instanceof Double) && !(objM3456a2 instanceof Double)) {
                                    if (!(objM3456a instanceof Float) && !(objM3456a2 instanceof Float)) {
                                        if (!(objM3456a instanceof Long) && !(objM3456a2 instanceof Long)) {
                                            if (!(objM3456a instanceof Integer) && !(objM3456a2 instanceof Integer)) {
                                                if (!(objM3456a instanceof Short) && !(objM3456a2 instanceof Short)) {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).byteValue() % ((Number) objM3456a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3457a(Integer.valueOf(((Number) objM3456a).shortValue() % ((Number) objM3456a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3457a(Integer.valueOf(((Number) objM3456a).intValue() % ((Number) objM3456a2).intValue()));
                                            return;
                                        }
                                        aVar.m3457a(Long.valueOf(((Number) objM3456a).longValue() % ((Number) objM3456a2).longValue()));
                                        return;
                                    }
                                    aVar.m3457a(Float.valueOf(((Number) objM3456a).floatValue() % ((Number) objM3456a2).floatValue()));
                                    return;
                                }
                                aVar.m3457a(Double.valueOf(((Number) objM3456a).doubleValue() % ((Number) objM3456a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                        default:
                            throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                    }
                case 5:
                    Object objM3456a3 = aVar.m3456a();
                    if (this.f3283k == 26) {
                        aVar.m3457a(Boolean.valueOf(!((Boolean) objM3456a3).booleanValue()));
                        return;
                    }
                    throw new RuntimeException("Bad operator at line: " + this.f3274b + "(" + this.f3275c + ")");
                case 6:
                    ArrayList arrayList = new ArrayList();
                    if (this.f3291s == 1) {
                        Object objM3456a4 = aVar.m3456a();
                        if (objM3456a4 != null && objM3456a4.getClass().isArray()) {
                            int length2 = Array.getLength(objM3456a4);
                            for (int i12 = 0; i12 < length2; i12++) {
                                arrayList.add(Array.get(objM3456a4, i12));
                            }
                        } else {
                            arrayList.add(objM3456a4);
                        }
                    } else {
                        for (int i13 = 0; i13 < this.f3291s; i13++) {
                            arrayList.add(aVar.m3456a());
                        }
                    }
                    aVar.m3457a(arrayList);
                    return;
                case 7:
                    HashMap map = new HashMap();
                    for (int i14 = 0; i14 < this.f3290r; i14++) {
                        map.put(aVar.m3456a(), aVar.m3456a());
                    }
                    aVar.m3457a(map);
                    return;
                case 8:
                    Object objM3456a5 = aVar.m3456a();
                    Object objM3456a6 = aVar.m3456a();
                    if (objM3456a5 instanceof List) {
                        List list = (List) objM3456a5;
                        if (objM3456a6 instanceof C2856z) {
                            Number[] numberArrM3471b = ((C2856z) objM3456a6).m3471b();
                            int iIntValue2 = numberArrM3471b[0].intValue();
                            if (iIntValue2 < 0) {
                                iIntValue2 += list.size();
                            }
                            int iIntValue3 = numberArrM3471b[1].intValue();
                            if (iIntValue3 < 0) {
                                iIntValue3 += list.size();
                            }
                            objSubstring = list.subList(iIntValue2, iIntValue3);
                        } else {
                            int iIntValue4 = ((Integer) objM3456a6).intValue();
                            if (iIntValue4 < 0) {
                                iIntValue4 += list.size();
                            }
                            objSubstring = list.get(iIntValue4);
                        }
                    } else if (objM3456a5 instanceof Map) {
                        objSubstring = ((Map) objM3456a5).get(objM3456a6);
                    } else if (objM3456a5.getClass().isArray()) {
                        if (objM3456a6 instanceof C2856z) {
                            int length3 = Array.getLength(objM3456a5);
                            Number[] numberArrM3471b2 = ((C2856z) objM3456a6).m3471b();
                            int iIntValue5 = numberArrM3471b2[0].intValue();
                            if (iIntValue5 < 0) {
                                iIntValue5 += length3;
                            }
                            int iIntValue6 = numberArrM3471b2[1].intValue();
                            if (iIntValue6 < 0) {
                                iIntValue6 += length3;
                            }
                            int i15 = iIntValue6 - iIntValue5;
                            Object objNewInstance = Array.newInstance(objM3456a5.getClass().getComponentType(), i15);
                            System.arraycopy(objM3456a5, iIntValue5, objNewInstance, 0, i15);
                            objSubstring = objNewInstance;
                        } else {
                            int iIntValue7 = ((Integer) objM3456a6).intValue();
                            if (iIntValue7 < 0) {
                                iIntValue7 += Array.getLength(objM3456a5);
                            }
                            objSubstring = Array.get(objM3456a5, iIntValue7);
                        }
                    } else if (objM3456a5 instanceof String) {
                        String str = (String) objM3456a5;
                        if (objM3456a6 instanceof C2856z) {
                            Number[] numberArrM3471b3 = ((C2856z) objM3456a6).m3471b();
                            iIntValue = numberArrM3471b3[0].intValue();
                            length = numberArrM3471b3[1].intValue();
                        } else {
                            length = str.length();
                            iIntValue = ((Integer) objM3456a6).intValue();
                        }
                        if (iIntValue < 0) {
                            iIntValue += str.length();
                        }
                        if (length < 0) {
                            length += str.length();
                        }
                        objSubstring = str.substring(iIntValue, length);
                    } else {
                        throw new IllegalArgumentException(objM3456a5.getClass().getName() + " is not entry");
                    }
                    aVar.m3457a(objSubstring);
                    return;
                case 9:
                    aVar.m3457a(aVar.m3455a(this.f3280h));
                    return;
                case 10:
                    aVar.m3458a(this.f3277e, Class.forName(this.f3276d));
                    return;
                case 11:
                    m3451a(aVar.m3456a(), aVar.f3293b);
                    return;
                case 12:
                    Object objM3456a7 = aVar.m3456a();
                    Object[] objArr = new Object[this.f3281i];
                    for (int i16 = 0; i16 < this.f3281i; i16++) {
                        objArr[i16] = aVar.m3456a();
                    }
                    m3452a(objM3456a7, objArr, aVar.f3293b);
                    return;
                case 13:
                    m3449a(aVar.m3455a(this.f3286n), aVar.f3293b);
                    return;
                case 14:
                    Class<?> clsM3455a = aVar.m3455a(this.f3286n);
                    Object[] objArr2 = new Object[this.f3281i];
                    for (int i17 = 0; i17 < this.f3281i; i17++) {
                        objArr2[i17] = aVar.m3456a();
                    }
                    m3450a(clsM3455a, objArr2, aVar.f3293b);
                    return;
                case 15:
                    Object objM3456a8 = aVar.m3456a();
                    C2854x c2854x = new C2854x(11);
                    c2854x.f3274b = this.f3274b;
                    c2854x.f3275c = this.f3275c;
                    c2854x.f3284l = (String) aVar.m3456a();
                    c2854x.m3451a(objM3456a8, aVar.f3293b);
                    return;
                case 16:
                    Object objM3456a9 = aVar.m3456a();
                    C2854x c2854x2 = new C2854x(12);
                    c2854x2.f3274b = this.f3274b;
                    c2854x2.f3275c = this.f3275c;
                    c2854x2.f3288p = (String) aVar.m3456a();
                    c2854x2.f3281i = this.f3281i;
                    Object[] objArr3 = new Object[this.f3281i];
                    for (int i18 = 0; i18 < this.f3281i; i18++) {
                        objArr3[i18] = aVar.m3456a();
                    }
                    c2854x2.m3452a(objM3456a9, objArr3, aVar.f3293b);
                    return;
                case 17:
                    Class<?> clsM3455a2 = aVar.m3455a(this.f3286n);
                    C2854x c2854x3 = new C2854x(13);
                    c2854x3.f3274b = this.f3274b;
                    c2854x3.f3275c = this.f3275c;
                    c2854x3.f3284l = (String) aVar.m3456a();
                    c2854x3.m3449a(clsM3455a2, aVar.f3293b);
                    return;
                case 18:
                    Class<?> clsM3455a3 = aVar.m3455a(this.f3286n);
                    C2854x c2854x4 = new C2854x(14);
                    c2854x4.f3274b = this.f3274b;
                    c2854x4.f3275c = this.f3275c;
                    c2854x4.f3286n = this.f3286n;
                    c2854x4.f3288p = (String) aVar.m3456a();
                    c2854x4.f3281i = this.f3281i;
                    Object[] objArr4 = new Object[this.f3281i];
                    for (int i19 = 0; i19 < this.f3281i; i19++) {
                        objArr4[i19] = aVar.m3456a();
                    }
                    c2854x4.m3450a(clsM3455a3, objArr4, aVar.f3293b);
                    return;
                case 19:
                    aVar.m3459a(this.f3280h, aVar.m3456a());
                    return;
                case 20:
                default:
                    return;
                case 21:
                    if (((Boolean) aVar.m3456a()).booleanValue()) {
                        return;
                    }
                    aVar.f3292a = this.f3279g;
                    return;
                case 22:
                    aVar.f3292a = this.f3279g;
                    return;
                case 23:
                    Object objM3456a10 = aVar.m3456a();
                    Object objM3456a11 = aVar.m3456a();
                    Object objM3456a12 = aVar.m3456a();
                    if (objM3456a10 instanceof List) {
                        List list2 = (List) objM3456a10;
                        int iIntValue8 = ((Integer) objM3456a11).intValue();
                        if (iIntValue8 < 0) {
                            iIntValue8 += list2.size();
                        }
                        list2.set(iIntValue8, objM3456a12);
                        return;
                    }
                    if (objM3456a10 instanceof Map) {
                        ((Map) objM3456a10).put(objM3456a11, objM3456a12);
                        return;
                    }
                    if (objM3456a10.getClass().isArray()) {
                        int iIntValue9 = ((Integer) objM3456a11).intValue();
                        if (iIntValue9 < 0) {
                            iIntValue9 += Array.getLength(objM3456a10);
                        }
                        Array.set(objM3456a10, iIntValue9, objM3456a12);
                        return;
                    }
                    throw new IllegalArgumentException(objM3456a10.getClass().getName() + " is not entry");
                case 24:
                    m3454b(aVar.m3456a(), aVar.f3293b);
                    return;
                case 25:
                    Object objM3456a13 = aVar.m3456a();
                    C2854x c2854x5 = new C2854x(24);
                    c2854x5.f3274b = this.f3274b;
                    c2854x5.f3275c = this.f3275c;
                    c2854x5.f3284l = (String) aVar.m3456a();
                    c2854x5.m3454b(objM3456a13, aVar.f3293b);
                    return;
                case 26:
                    m3453b(aVar.m3455a(this.f3286n), aVar.f3293b);
                    return;
                case 27:
                    Class<?> clsM3455a4 = aVar.m3455a(this.f3286n);
                    C2854x c2854x6 = new C2854x(26);
                    c2854x6.f3274b = this.f3274b;
                    c2854x6.f3275c = this.f3275c;
                    c2854x6.f3284l = (String) aVar.m3456a();
                    c2854x6.m3453b(clsM3455a4, aVar.f3293b);
                    return;
                case 28:
                    List<Object> list3 = aVar.f3294c;
                    if (list3 != null) {
                        list3.add(aVar.m3456a());
                    }
                    aVar.f3295d = true;
                    aVar.f3296e = true;
                    return;
                case 29:
                    int i20 = aVar.f3292a;
                    int i21 = this.f3282j;
                    if (i21 > 0) {
                        aVar.f3292a = i21;
                    } else {
                        int i22 = i20 + 1;
                        int i23 = 1;
                        i21 = i20;
                        while (i23 > 0) {
                            int i24 = aVar.f3297f.get(i22).f3273a;
                            if (i24 == 29) {
                                i23++;
                            } else if (i24 == 30) {
                                i23--;
                            }
                            if (i23 == 0) {
                                aVar.f3292a = i22;
                                i21 = i22;
                            }
                            i22++;
                        }
                    }
                    int i25 = i21;
                    int i26 = i20 + 1;
                    if (i26 == i25) {
                        c2855y = C2855y.m3462a(this.f3280h, this.f3281i, aVar.f3297f, aVar.f3298g, i26, i25, aVar.f3293b);
                    } else {
                        c2855y = new C2855y(this.f3280h, this.f3281i, aVar.f3297f, aVar.f3298g, i26, i25, aVar.f3293b);
                    }
                    String str2 = this.f3280h;
                    if (str2 != null) {
                        aVar.m3461b(str2, c2855y);
                        return;
                    } else {
                        aVar.m3457a(c2855y);
                        return;
                    }
                case 30:
                    aVar.f3296e = true;
                    return;
                case 31:
                    Object objM3460b = aVar.m3460b(this.f3280h);
                    if (objM3460b instanceof C2855y) {
                        C2855y c2855y2 = (C2855y) objM3460b;
                        Object[] objArr5 = new Object[this.f3281i];
                        for (int i27 = 0; i27 < this.f3281i; i27++) {
                            objArr5[i27] = aVar.m3456a();
                        }
                        LinkedList<Object> linkedListMo3466b = c2855y2.mo3466b(objArr5);
                        if (linkedListMo3466b.size() > 0) {
                            aVar.m3457a(linkedListMo3466b.get(0));
                            return;
                        }
                        return;
                    }
                    if (objM3460b instanceof Method) {
                        aVar.f3293b.m3397a((Method) objM3460b, this.f3281i);
                        return;
                    }
                    throw new NoSuchMethodException(this.f3280h + " at line: " + this.f3274b + "(" + this.f3275c + ")");
                case 32:
                    Object objM3456a14 = aVar.m3456a();
                    if (objM3456a14 instanceof C2855y) {
                        C2855y c2855y3 = (C2855y) objM3456a14;
                        Object[] objArr6 = new Object[this.f3281i];
                        for (int i28 = 0; i28 < this.f3281i; i28++) {
                            objArr6[i28] = aVar.m3456a();
                        }
                        LinkedList<Object> linkedListMo3466b2 = c2855y3.mo3466b(objArr6);
                        if (linkedListMo3466b2.size() > 0) {
                            aVar.m3457a(linkedListMo3466b2.get(0));
                            return;
                        }
                        return;
                    }
                    if (objM3456a14 instanceof Method) {
                        aVar.f3293b.m3397a((Method) objM3456a14, this.f3281i);
                        return;
                    }
                    throw new RuntimeException("at line: " + this.f3274b + "(" + this.f3275c + ")");
                case 33:
                    aVar.f3293b = aVar.f3293b.m3399b();
                    return;
                case 34:
                    aVar.f3293b = aVar.f3293b.m3402c();
                    return;
                case 35:
                    aVar.m3458a(this.f3277e, aVar.m3455a(this.f3276d));
                    return;
                case 36:
                    while (true) {
                        String[] strArr = this.f3287o;
                        if (i11 >= strArr.length) {
                            return;
                        }
                        aVar.m3461b(strArr[i11], aVar.m3456a());
                        i11++;
                    }
                case 37:
                    while (true) {
                        Object[] objArr7 = this.f3285m;
                        if (i10 >= objArr7.length) {
                            return;
                        }
                        aVar.m3457a(objArr7[i10]);
                        i10++;
                    }
                case 38:
                    for (String str3 : this.f3287o) {
                        aVar.m3457a(aVar.m3460b(str3));
                    }
                    return;
            }
        } catch (Throwable unused5) {
        }
    }

    /* renamed from: a */
    public void m3451a(Object obj, C2848r c2848r) throws Throwable {
        Field declaredField;
        if (obj instanceof Map) {
            c2848r.m3394a(((Map) obj).get(this.f3284l));
            return;
        }
        if (C2797l.m3050a("006hgf4fk5ji").equals(this.f3284l) && obj.getClass().isArray()) {
            c2848r.m3394a(Integer.valueOf(Array.getLength(obj)));
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.f3284l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                c2848r.m3394a(declaredField.get(obj));
                return;
            }
        }
        C2854x c2854x = new C2854x(12);
        c2854x.f3274b = this.f3274b;
        c2854x.f3275c = this.f3275c;
        c2854x.f3288p = C2797l.m3050a("003Rfk-gj") + Character.toUpperCase(this.f3284l.charAt(0)) + this.f3284l.substring(1);
        c2854x.f3281i = 0;
        c2854x.m3452a(obj, new Object[0], c2848r);
    }

    /* renamed from: a */
    public void m3449a(Class<?> cls, C2848r c2848r) throws Throwable {
        Field declaredField;
        while (true) {
            if (cls != null) {
                if (InstrumentationResultPrinter.REPORT_KEY_NAME_CLASS.equals(this.f3284l)) {
                    c2848r.m3394a(cls);
                    return;
                }
                if (cls.equals(C2853w.class) && C2797l.m3050a("007EeeJg$ekgjejel.f").equals(this.f3284l)) {
                    c2848r.m3394a((Object) 70);
                    return;
                }
                if (cls.isEnum()) {
                    Object[] enumConstants = cls.getEnumConstants();
                    if (enumConstants != null) {
                        for (Object obj : enumConstants) {
                            if (((Enum) obj).name().equals(this.f3284l)) {
                                c2848r.m3394a(obj);
                                return;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    try {
                        declaredField = cls.getDeclaredField(this.f3284l);
                    } catch (Throwable unused) {
                        declaredField = null;
                    }
                    if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                        declaredField.setAccessible(true);
                        c2848r.m3394a(declaredField.get(null));
                        return;
                    }
                    cls = cls.getSuperclass();
                }
            } else {
                C2854x c2854x = new C2854x(14);
                c2854x.f3274b = this.f3274b;
                c2854x.f3275c = this.f3275c;
                c2854x.f3286n = this.f3286n;
                c2854x.f3288p = C2797l.m3050a("003Mfk+gj") + Character.toUpperCase(this.f3284l.charAt(0)) + this.f3284l.substring(1);
                c2854x.f3281i = 1;
                c2854x.m3450a(cls, new Object[0], c2848r);
                return;
            }
        }
    }

    /* renamed from: a */
    public void m3450a(Class<?> cls, Object[] objArr, C2848r c2848r) throws Throwable {
        Map map;
        Object obj;
        List arrayList;
        if ("new".equals(this.f3288p)) {
            if (List.class.isAssignableFrom(cls) && objArr.length == 1 && (obj = objArr[0]) != null && obj.getClass().isArray()) {
                int length = Array.getLength(objArr[0]);
                if (cls.equals(List.class)) {
                    arrayList = new ArrayList(length);
                } else {
                    arrayList = (List) cls.newInstance();
                }
                for (int i9 = 0; i9 < length; i9++) {
                    arrayList.add(Array.get(objArr[0], i9));
                }
                c2848r.m3394a(arrayList);
                return;
            }
            if (Map.class.isAssignableFrom(cls) && objArr.length == 1 && objArr[0] != null) {
                if (cls.equals(Map.class)) {
                    map = new HashMap();
                } else {
                    map = (Map) cls.newInstance();
                }
                Object obj2 = objArr[0];
                if (obj2 instanceof Map) {
                    map.putAll((Map) obj2);
                } else {
                    Class<?> cls2 = Class.forName("org.json.JSONObject");
                    m3446a(map, m3442a(objArr[0], cls2), cls2, JSONArray.class);
                }
                c2848r.m3394a(map);
                return;
            }
            if (cls.equals(C2856z.class)) {
                if (objArr.length == 2) {
                    c2848r.m3394a(new C2856z((Number) objArr[0], (Number) objArr[1], null));
                    return;
                }
                if (objArr.length == 3) {
                    c2848r.m3394a(new C2856z((Number) objArr[0], (Number) objArr[1], (Number) objArr[2]));
                    return;
                }
                throw new NoSuchMethodException("method name: new at line: " + this.f3274b + "(" + this.f3275c + ")");
            }
            boolean[][] zArr = new boolean[2][];
            Constructor constructorM3409a = c2848r.m3406g().m3409a(cls, objArr, zArr);
            if (constructorM3409a != null) {
                Object[] objArrM3414a = !zArr[1][0] ? c2848r.m3406g().m3414a(c2848r, constructorM3409a.getParameterTypes(), objArr, zArr[0]) : objArr;
                constructorM3409a.setAccessible(true);
                c2848r.m3394a(constructorM3409a.newInstance(objArrM3414a));
                return;
            }
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                boolean[] zArr2 = new boolean[1];
                boolean[] zArrM3415a = c2848r.m3406g().m3415a(parameterTypes, objArr, zArr2);
                if (zArrM3415a != null) {
                    Object[] objArrM3414a2 = !zArr2[0] ? c2848r.m3406g().m3414a(c2848r, parameterTypes, objArr, zArrM3415a) : objArr;
                    constructor.setAccessible(true);
                    c2848r.m3394a(constructor.newInstance(objArrM3414a2));
                    return;
                }
            }
            throw new NoSuchMethodException("method name: new at line: " + this.f3274b + "(" + this.f3275c + ")");
        }
        if ("fromJson".equals(this.f3288p) && Map.class.isAssignableFrom(cls) && objArr.length == 1 && objArr[0] != null) {
            this.f3288p = "new";
            m3450a(cls, objArr, c2848r);
            return;
        }
        if (cls.equals(Array.class)) {
            if (this.f3288p.equals(C2797l.m3050a("011fg.ghffEf8gj%jefdg")) && objArr.length == 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof Integer) {
                    c2848r.m3394a(Array.newInstance((Class<?>) objArr[0], ((Integer) obj3).intValue()));
                    return;
                }
            }
            if ("copy".equals(this.f3288p)) {
                int i10 = this.f3281i;
                if (i10 == 5) {
                    System.arraycopy(objArr[0], Integer.parseInt(String.valueOf(objArr[1])), objArr[2], Integer.parseInt(String.valueOf(objArr[3])), Integer.parseInt(String.valueOf(objArr[44])));
                    return;
                }
                if (i10 == 2) {
                    Object obj4 = objArr[0];
                    System.arraycopy(obj4, 0, objArr[1], 0, Math.min(Array.getLength(obj4), Array.getLength(objArr[1])));
                    return;
                }
                throw new NoSuchMethodException("method name: copy at line: " + this.f3274b + "(" + this.f3275c + ")");
            }
        } else if ("quit".equals(this.f3288p) && cls.equals(C2853w.class)) {
            c2848r.m3404e();
            return;
        }
        if (c2848r.m3406g().m3413a((Object) null, cls, this.f3288p, objArr, c2848r)) {
            return;
        }
        Class<?> superclass = cls;
        while (true) {
            Class<?> cls3 = Void.TYPE;
            if (superclass != null) {
                boolean[][] zArr3 = new boolean[2][];
                Method methodM3410a = c2848r.m3406g().m3410a(superclass, this.f3288p, true, objArr, zArr3);
                if (methodM3410a != null) {
                    Object[] objArrM3414a3 = !zArr3[1][0] ? c2848r.m3406g().m3414a(c2848r, methodM3410a.getParameterTypes(), objArr, zArr3[0]) : objArr;
                    methodM3410a.setAccessible(true);
                    if (methodM3410a.getReturnType() == cls3) {
                        methodM3410a.invoke(null, objArrM3414a3);
                        return;
                    } else {
                        c2848r.m3394a(methodM3410a.invoke(null, objArrM3414a3));
                        return;
                    }
                }
                superclass = superclass.getSuperclass();
            } else {
                for (Class<?> superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                    for (Method method : superclass2.getDeclaredMethods()) {
                        if (method.getName().equals(this.f3288p) && Modifier.isStatic(method.getModifiers())) {
                            Class<?>[] parameterTypes2 = method.getParameterTypes();
                            boolean[] zArr4 = new boolean[1];
                            boolean[] zArrM3415a2 = c2848r.m3406g().m3415a(parameterTypes2, objArr, zArr4);
                            if (zArrM3415a2 != null) {
                                Object[] objArrM3414a4 = !zArr4[0] ? c2848r.m3406g().m3414a(c2848r, parameterTypes2, objArr, zArrM3415a2) : objArr;
                                method.setAccessible(true);
                                if (method.getReturnType() == cls3) {
                                    method.invoke(null, objArrM3414a4);
                                    return;
                                } else {
                                    c2848r.m3394a(method.invoke(null, objArrM3414a4));
                                    return;
                                }
                            }
                        }
                    }
                }
                throw new NoSuchMethodException("method name: " + this.f3288p + " at line: " + this.f3274b + "(" + this.f3275c + ")");
            }
        }
    }

    /* renamed from: a */
    private Object m3442a(Object obj, Class<?> cls) throws Throwable {
        if (obj instanceof ByteArrayOutputStream) {
            return m3442a(((ByteArrayOutputStream) obj).toByteArray(), cls);
        }
        if (obj instanceof byte[]) {
            return m3442a(new String((byte[]) obj, "utf-8"), cls);
        }
        if (!(obj instanceof StringBuffer) && !(obj instanceof StringBuilder)) {
            if (obj instanceof String) {
                return cls.getConstructor(String.class).newInstance(obj);
            }
            if (obj.getClass().equals(cls)) {
                return obj;
            }
            throw new ClassCastException("Failed to cast " + obj + " to be " + cls.getName() + " at line: " + this.f3274b + "(" + this.f3275c + ")");
        }
        return m3442a(obj.toString(), cls);
    }

    /* renamed from: a */
    private void m3446a(Map map, Object obj, Class<?> cls, Class<?> cls2) throws Throwable {
        Field declaredField = cls.getDeclaredField("nameValuePairs");
        declaredField.setAccessible(true);
        Map map2 = (Map) declaredField.get(obj);
        Field declaredField2 = cls.getDeclaredField("NULL");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(null);
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), m3443a(entry.getValue(), obj2, cls, cls2));
        }
    }

    /* renamed from: a */
    private Object m3443a(Object obj, Object obj2, Class<?> cls, Class<?> cls2) throws Throwable {
        if (obj == null || obj2.equals(obj)) {
            return null;
        }
        if (obj.getClass().equals(cls)) {
            HashMap map = new HashMap();
            m3446a((Map) map, obj, cls, cls2);
            return map;
        }
        if (!obj.getClass().equals(cls2)) {
            return obj;
        }
        Field declaredField = cls2.getDeclaredField("values");
        declaredField.setAccessible(true);
        List list = (List) declaredField.get(obj);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m3443a(it.next(), obj2, cls, cls2));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x05c6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3452a(Object obj, Object[] objArr, C2848r c2848r) throws Throwable {
        byte[] bArr;
        String[] strArr;
        C2855y c2855y;
        String strValueOf;
        Object obj2;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] zArrM3415a;
        Object obj3;
        Class<?>[] clsArr;
        int i9 = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj4 = map.get(this.f3288p);
            if (obj4 != null) {
                if (obj4 instanceof C2855y) {
                    LinkedList<Object> linkedListMo3466b = ((C2855y) obj4).mo3466b(objArr);
                    if (linkedListMo3466b.size() > 0) {
                        c2848r.m3394a(linkedListMo3466b.get(0));
                        return;
                    }
                    return;
                }
                if (obj4 instanceof Method) {
                    c2848r.m3398a((Method) obj4, objArr);
                    return;
                }
            } else {
                if ((C2797l.m3050a("005kYekelfjfd").equals(this.f3288p) || C2797l.m3050a("011ZehMf)gj6e.fgRgShmekelfjfd").equals(this.f3288p)) && objArr.length == 1 && (obj3 = objArr[0]) != null) {
                    if (obj3 instanceof Class) {
                        clsArr = new Class[]{(Class) obj3};
                    } else if (obj3 instanceof List) {
                        List list = (List) obj3;
                        clsArr = (Class[]) list.toArray(new Class[list.size()]);
                    } else {
                        throw new NoSuchMethodException("method name: " + this.f3288p + " at line: " + this.f3274b + "(" + this.f3275c + ")");
                    }
                    c2848r.m3394a(c2848r.m3392a(obj, C2797l.m3050a("005k8ekelfjfd").equals(this.f3288p), clsArr));
                    return;
                }
                if ("iterator".equals(this.f3288p) && objArr.length == 0) {
                    c2848r.m3394a(map.entrySet().iterator());
                    return;
                } else if ("toJson".equals(this.f3288p) && objArr.length == 0) {
                    c2848r.m3394a(Class.forName("org.json.JSONObject").getDeclaredConstructor(Map.class).newInstance(obj));
                    return;
                }
            }
        } else if (obj instanceof C2855y) {
            C2855y c2855y2 = (C2855y) obj;
            if (C2797l.m3050a("004jgDgj^j").equals(this.f3288p)) {
                c2848r.m3394a(c2855y2.m3464a(objArr));
                return;
            } else if (C2797l.m3050a("008dCehekekfdejRf%fk").equals(this.f3288p)) {
                c2848r.m3394a(c2855y2.m3465a(c2848r, this.f3274b, this.f3275c));
                return;
            }
        } else if (obj instanceof Method) {
            if (C2797l.m3050a("004jgJgjPj").equals(this.f3288p)) {
                C2855y.a aVar = new C2855y.a();
                C2848r c2848rM3399b = c2848r.m3399b();
                try {
                    c2848rM3399b.m3398a((Method) obj, objArr);
                    aVar.f3306b = c2848rM3399b.m3391a();
                } catch (Throwable th) {
                    aVar.f3305a = th;
                }
                c2848r.m3394a(aVar);
                return;
            }
            if (C2797l.m3050a("013.gj3gj[ge ddg>gjgjejgg8hg").equals(this.f3288p) && objArr.length == 1) {
                ((Method) obj).setAccessible(((Boolean) objArr[0]).booleanValue());
                return;
            }
        } else if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            int size = collection.size();
            if ("toArray".equals(this.f3288p) && objArr.length == 1 && (obj2 = objArr[0]) != null && (obj2 instanceof Class)) {
                Object objNewInstance = Array.newInstance((Class<?>) obj2, size);
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Array.set(objNewInstance, i9, it.next());
                    i9++;
                }
                c2848r.m3394a(objNewInstance);
                return;
            }
            if ("filter".equals(this.f3288p) && objArr.length == 1 && (objArr[0] instanceof String)) {
                ArrayList arrayList = new ArrayList();
                String str = (String) objArr[0];
                for (Object obj5 : collection) {
                    if ((obj5 instanceof String) && ((String) obj5).matches(str)) {
                        arrayList.add(obj5);
                    }
                }
                c2848r.m3394a(arrayList);
                return;
            }
            if ("replace".equals(this.f3288p) && objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
                ArrayList arrayList2 = new ArrayList();
                String str2 = (String) objArr[0];
                String str3 = (String) objArr[1];
                for (Object obj6 : collection) {
                    if (obj6 instanceof String) {
                        arrayList2.add(((String) obj6).replace(str2, str3));
                    } else {
                        arrayList2.add(obj6);
                    }
                }
                c2848r.m3394a(arrayList2);
                return;
            }
        } else if (obj.getClass().isArray()) {
            if ("iterator".equals(this.f3288p) && objArr.length == 0) {
                ArrayList arrayList3 = new ArrayList();
                int length = Array.getLength(obj);
                while (i9 < length) {
                    arrayList3.add(Array.get(obj, i9));
                    i9++;
                }
                c2848r.m3394a(arrayList3.iterator());
                return;
            }
            if ("toList".equals(this.f3288p) && objArr.length == 0) {
                ArrayList arrayList4 = new ArrayList();
                int length2 = Array.getLength(obj);
                while (i9 < length2) {
                    arrayList4.add(Array.get(obj, i9));
                    i9++;
                }
                c2848r.m3394a(arrayList4);
                return;
            }
            if (obj.getClass().getComponentType() == Byte.TYPE) {
                if (C2797l.m3050a("003@egedij").equals(this.f3288p) && objArr.length == 0) {
                    byte[] bArr2 = (byte[]) obj;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2, 0, bArr2.length);
                    Object objM3444a = m3444a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    c2848r.m3394a(objM3444a);
                    return;
                }
                if ("hex".equals(this.f3288p) && objArr.length == 0) {
                    c2848r.m3394a(m3445a((byte[]) obj));
                    return;
                } else if ("sha".equals(this.f3288p) && objArr.length == 1) {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) objArr[0]);
                    messageDigest.update((byte[]) obj);
                    c2848r.m3394a(messageDigest.digest());
                    return;
                }
            }
        } else if (Iterator.class.isAssignableFrom(obj.getClass())) {
            if ("hasNext".equals(this.f3288p)) {
                c2848r.m3394a(Boolean.valueOf(((Iterator) obj).hasNext()));
                return;
            } else if ("next".equals(this.f3288p)) {
                c2848r.m3394a(((Iterator) obj).next());
                return;
            } else if ("remove".equals(this.f3288p)) {
                ((Iterator) obj).remove();
                return;
            }
        } else if (obj instanceof C2856z.a) {
            if ("hasNext".equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(Boolean.valueOf(((C2856z.a) obj).m3474a()));
                return;
            } else if ("next".equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(((C2856z.a) obj).m3475b());
                return;
            }
        } else if (obj instanceof C2856z) {
            if ("iterator".equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(((C2856z) obj).m3468a());
                return;
            }
            if ("isInRange".equals(this.f3288p) && objArr.length == 1) {
                c2848r.m3394a(Boolean.valueOf(((C2856z) obj).m3469a((Number) objArr[0])));
                return;
            }
            if ("contains".equals(this.f3288p) && objArr.length == 1) {
                c2848r.m3394a(Boolean.valueOf(((C2856z) obj).m3470b((Number) objArr[0])));
                return;
            } else if ("boundary".equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(((C2856z) obj).m3471b());
                return;
            }
        } else if (obj instanceof String) {
            if ("getBytes".equals(this.f3288p)) {
                if (objArr.length == 0) {
                    c2848r.m3394a(((String) obj).getBytes());
                    return;
                } else if (objArr.length == 1) {
                    Object obj7 = objArr[0];
                    if (obj7 instanceof String) {
                        c2848r.m3394a(((String) obj).getBytes((String) obj7));
                        return;
                    }
                }
            } else if ("input".equals(this.f3288p)) {
                if (objArr.length == 0) {
                    c2848r.m3394a(new FileInputStream((String) obj));
                    return;
                } else if (objArr.length == 1 && (objArr[0] instanceof C2855y)) {
                    FileInputStream fileInputStream = new FileInputStream((String) obj);
                    ((C2855y) objArr[0]).mo3466b(fileInputStream);
                    fileInputStream.close();
                    return;
                }
            } else if ("output".equals(this.f3288p)) {
                if (objArr.length == 0) {
                    c2848r.m3394a(new FileOutputStream((String) obj));
                    return;
                } else if (objArr.length == 1 && (objArr[0] instanceof C2855y)) {
                    FileOutputStream fileOutputStream = new FileOutputStream((String) obj);
                    ((C2855y) objArr[0]).mo3466b(fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                }
            } else {
                File file = null;
                String strValueOf2 = null;
                String strValueOf3 = null;
                FileInputStream fileInputStream2 = null;
                arrayList = null;
                Collection arrayList5 = null;
                file = null;
                if (C2797l.m3050a("012*ek*ge3edhdekeleghdejYhg").equals(this.f3288p)) {
                    if (objArr.length == 0) {
                        strValueOf2 = "utf-8";
                    } else if (objArr.length == 1) {
                        strValueOf2 = String.valueOf(objArr[0]);
                    }
                    if (strValueOf2 != null) {
                        FileInputStream fileInputStream3 = new FileInputStream((String) obj);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[4096];
                        for (int i10 = fileInputStream3.read(bArr3); i10 != -1; i10 = fileInputStream3.read(bArr3)) {
                            byteArrayOutputStream.write(bArr3, 0, i10);
                        }
                        fileInputStream3.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        c2848r.m3394a(new String(byteArrayOutputStream.toByteArray(), strValueOf2));
                        return;
                    }
                } else if (C2797l.m3050a("011$ghekej1jg3gdelhdej*hg").equals(this.f3288p)) {
                    if (objArr.length == 1) {
                        strValueOf3 = String.valueOf(objArr[0]);
                        strValueOf = "utf-8";
                    } else if (objArr.length == 2) {
                        strValueOf3 = String.valueOf(objArr[0]);
                        strValueOf = String.valueOf(objArr[1]);
                    } else {
                        strValueOf = null;
                    }
                    if (strValueOf3 != null) {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(strValueOf3);
                        fileOutputStream2.write(((String) obj).getBytes(strValueOf));
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        return;
                    }
                } else if (C2797l.m3050a("009(ekZge,edgfej6fgNgj").equals(this.f3288p)) {
                    String str4 = "utf-8";
                    if (objArr.length == 0) {
                        c2855y = null;
                        fileInputStream2 = new FileInputStream((String) obj);
                    } else if (objArr.length == 1) {
                        Object obj8 = objArr[0];
                        if (obj8 instanceof String) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str4 = (String) objArr[0];
                            c2855y = null;
                        } else if (obj8 instanceof C2855y) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            c2855y = (C2855y) objArr[0];
                        } else {
                            c2855y = null;
                        }
                    } else if (objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof C2855y)) {
                        fileInputStream2 = new FileInputStream((String) obj);
                        str4 = (String) objArr[0];
                        c2855y = (C2855y) objArr[1];
                    }
                    if (fileInputStream2 != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, str4));
                        String line = bufferedReader.readLine();
                        if (c2855y == null) {
                            ArrayList arrayList6 = new ArrayList();
                            while (line != null) {
                                arrayList6.add(line);
                                line = bufferedReader.readLine();
                            }
                            c2848r.m3394a(arrayList6);
                        } else {
                            while (line != null) {
                                c2855y.mo3466b(line);
                                line = bufferedReader.readLine();
                            }
                        }
                        bufferedReader.close();
                        return;
                    }
                } else if (C2797l.m3050a("010TghekejPjgYgfej5fgGgj").equals(this.f3288p)) {
                    String str5 = "utf-8";
                    if (objArr.length >= 1) {
                        if (objArr.length == 2) {
                            Object obj9 = objArr[1];
                            if (obj9 instanceof String) {
                                str5 = (String) obj9;
                            }
                        }
                        Object obj10 = objArr[0];
                        if (obj10 instanceof String) {
                            arrayList5 = new ArrayList();
                            arrayList5.add(objArr[0]);
                        } else if (obj10 instanceof Collection) {
                            arrayList5 = (Collection) obj10;
                        } else if (obj10.getClass().isArray()) {
                            arrayList5 = new ArrayList();
                            int length3 = Array.getLength(objArr[0]);
                            for (int i11 = 0; i11 < length3; i11++) {
                                arrayList5.add(Array.get(objArr[0], i11));
                            }
                        }
                    }
                    if (arrayList5 != null) {
                        FileOutputStream fileOutputStream3 = new FileOutputStream((String) obj);
                        Iterator it2 = arrayList5.iterator();
                        while (it2.hasNext()) {
                            fileOutputStream3.write((it2.next() + "\r\n").getBytes(str5));
                        }
                        fileOutputStream3.flush();
                        fileOutputStream3.close();
                        return;
                    }
                } else if (C2797l.m3050a("004gGfjWgd").equals(this.f3288p)) {
                    if (objArr.length == 0) {
                        c2848r.m3394a(Runtime.getRuntime().exec((String) obj));
                        return;
                    }
                    if (objArr.length == 1 || objArr.length == 2) {
                        Object obj11 = objArr[0];
                        if (obj11 instanceof String[]) {
                            strArr = (String[]) obj11;
                        } else if (obj11 instanceof List) {
                            List list2 = (List) obj11;
                            int size2 = list2.size();
                            String[] strArr2 = new String[size2];
                            for (int i12 = 0; i12 < size2; i12++) {
                                Object obj12 = list2.get(i12);
                                strArr2[i12] = obj12 == null ? null : String.valueOf(obj12);
                            }
                            strArr = strArr2;
                        } else {
                            strArr = null;
                        }
                        if (objArr.length == 2) {
                            Object obj13 = objArr[1];
                            if (obj13 instanceof File) {
                                file = (File) obj13;
                            }
                        }
                        if (strArr != null) {
                            c2848r.m3394a(Runtime.getRuntime().exec((String) obj, strArr, file));
                            return;
                        }
                    }
                } else if (C2797l.m3050a("007Zfgekeleggl6g:fj").equals(this.f3288p) && objArr.length == 0) {
                    String str6 = (String) obj;
                    int length4 = str6.length();
                    if (length4 % 2 == 1) {
                        length4++;
                        bArr = new byte[length4 / 2];
                        str6 = "0" + str6;
                    } else {
                        bArr = new byte[length4 / 2];
                    }
                    int i13 = 0;
                    while (i9 < length4) {
                        int i14 = i9 + 2;
                        bArr[i13] = (byte) Integer.parseInt(str6.substring(i9, i14), 16);
                        i13++;
                        i9 = i14;
                    }
                    c2848r.m3394a(bArr);
                    return;
                }
            }
        } else if (obj instanceof InputStream) {
            if (C2797l.m3050a("017jAelgmDejeYffNfkZehFj.fmGjAek)geVeg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new DataInputStream((InputStream) obj));
                return;
            }
            if (C2797l.m3050a("021j;elgkehfgfg@gWek]gTedffMfkHehPj7fmOjOek;geYeg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new BufferedInputStream((InputStream) obj));
                return;
            }
            if (C2797l.m3050a("017jCeljejkffhmff*fkEeh>j7fmIjNek(ge-eg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new GZIPInputStream((InputStream) obj));
                return;
            } else if (C2797l.m3050a("019jEelhiggihEgdj[ff-fkReh*jLfm)jZek>ge eg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new ObjectInputStream((InputStream) obj));
                return;
            } else if (C2797l.m3050a("003Fegedij").equals(this.f3288p) && objArr.length == 0) {
                m3444a((InputStream) obj);
            }
        } else if (obj instanceof OutputStream) {
            if (C2797l.m3050a("018j$elgmLeje*hieh2jkPehSjFfmAjWekVgeQeg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new DataOutputStream((OutputStream) obj));
                return;
            }
            if (C2797l.m3050a("022j)elgkehfgfgZgMek2gEedhieh6jk9eh^j?fmWjNek6ge+eg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new BufferedOutputStream((OutputStream) obj));
                return;
            }
            if (C2797l.m3050a("018jJeljejkffhmhieh*jk2eh:jHfm_jOekNgeVeg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new GZIPOutputStream((OutputStream) obj));
                return;
            } else if (C2797l.m3050a("020j3elhiggih+gdj8hiehBjk$eh1jCfmPj6ek^geFeg").equals(this.f3288p) && objArr.length == 0) {
                c2848r.m3394a(new ObjectOutputStream((OutputStream) obj));
                return;
            }
        } else if (obj instanceof Class) {
            if (C2797l.m3050a("006@ejegQk)elekDj").equals(this.f3288p)) {
                if (objArr.length == 0) {
                    Class<?> cls = (Class) obj;
                    c2848r.m3395a(cls.getSimpleName(), cls);
                    return;
                } else if (objArr.length == 1) {
                    Object obj14 = objArr[0];
                    if (obj14 instanceof String) {
                        c2848r.m3395a((String) obj14, (Class<?>) obj);
                        return;
                    }
                }
            }
        } else if (obj instanceof Throwable) {
            if (C2797l.m3050a("005ji(ekelgh").equals(this.f3288p) && objArr.length == 0) {
                throw ((Throwable) obj);
            }
        } else if (obj instanceof BufferedReader) {
            if ("filter".equals(this.f3288p) && objArr.length > 0) {
                Object obj15 = objArr[0];
                if (obj15 instanceof String) {
                    String str7 = (String) obj15;
                    boolean z9 = objArr.length == 2 && Boolean.TRUE.equals(objArr[1]);
                    ArrayList arrayList7 = new ArrayList();
                    BufferedReader bufferedReader2 = (BufferedReader) obj;
                    String line2 = bufferedReader2.readLine();
                    while (line2 != null) {
                        if (line2.matches(str7)) {
                            if (z9) {
                                line2 = line2.trim();
                            }
                            arrayList7.add(line2);
                        }
                        line2 = bufferedReader2.readLine();
                    }
                    c2848r.m3394a(arrayList7);
                    return;
                }
            }
        } else if (AccessibleObject.class.isAssignableFrom(obj.getClass()) && C2797l.m3050a("013VgjOgj3geJddg^gjgjejggLhg").equals(this.f3288p) && objArr.length == 1) {
            ((AccessibleObject) obj).setAccessible(((Boolean) objArr[0]).booleanValue());
            return;
        }
        if (C2797l.m3050a("004h:elRd>fi").equals(this.f3288p) && objArr.length > 0 && (objArr[0] instanceof C2855y)) {
            synchronized (obj) {
                try {
                    C2855y c2855y3 = (C2855y) objArr[0];
                    int length5 = objArr.length - 1;
                    Object[] objArr2 = new Object[length5];
                    if (objArr.length > 1) {
                        System.arraycopy(objArr, 1, objArr2, 0, length5);
                    }
                    LinkedList<Object> linkedListMo3466b2 = c2855y3.mo3466b(objArr2);
                    if (!linkedListMo3466b2.isEmpty()) {
                        c2848r.m3394a(linkedListMo3466b2.get(0));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        if (c2848r.m3406g().m3413a(obj, obj.getClass(), this.f3288p, objArr, c2848r)) {
            return;
        }
        for (Class<?> superclass = r2; superclass != null; superclass = superclass.getSuperclass()) {
            boolean[][] zArr2 = new boolean[2][];
            Method methodM3410a = c2848r.m3406g().m3410a(superclass, this.f3288p, false, objArr, zArr2);
            if (methodM3410a != null) {
                Object[] objArrM3414a = !zArr2[1][0] ? c2848r.m3406g().m3414a(c2848r, methodM3410a.getParameterTypes(), objArr, zArr2[0]) : objArr;
                methodM3410a.setAccessible(true);
                if (methodM3410a.getReturnType() == Void.TYPE) {
                    methodM3410a.invoke(obj, objArrM3414a);
                    return;
                } else {
                    c2848r.m3394a(methodM3410a.invoke(obj, objArrM3414a));
                    return;
                }
            }
        }
        for (Class<?> superclass2 = r2; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
            for (Method method : superclass2.getDeclaredMethods()) {
                if (method.getName().equals(this.f3288p) && !Modifier.isStatic(method.getModifiers()) && (zArrM3415a = c2848r.m3406g().m3415a((parameterTypes = method.getParameterTypes()), objArr, (zArr = new boolean[1]))) != null) {
                    Object[] objArrM3414a2 = !zArr[0] ? c2848r.m3406g().m3414a(c2848r, parameterTypes, objArr, zArrM3415a) : objArr;
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(obj, objArrM3414a2);
                        return;
                    } else {
                        c2848r.m3394a(method.invoke(obj, objArrM3414a2));
                        return;
                    }
                }
            }
        }
        throw new NoSuchMethodException("method name: " + this.f3288p + " at line: " + this.f3274b + "(" + this.f3275c + ")");
    }

    /* renamed from: a */
    private String m3444a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(C2797l.m3050a("003Hidgmij"));
        int i9 = inputStream.read(bArr);
        while (i9 != -1) {
            messageDigest.update(bArr, 0, i9);
            i9 = inputStream.read(bArr);
        }
        return m3445a(messageDigest.digest());
    }

    /* renamed from: a */
    private String m3445a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return stringBuffer.toString();
    }
}
