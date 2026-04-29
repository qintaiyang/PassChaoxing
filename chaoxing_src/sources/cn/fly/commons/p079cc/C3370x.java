package cn.fly.commons.p079cc;

import cn.fly.commons.p076a.C3313l;
import cn.fly.commons.p079cc.C3369w;
import cn.fly.commons.p079cc.C3371y;
import cn.fly.commons.p079cc.C3372z;
import com.alibaba.android.arouter.utils.C3734b;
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
import uz.C40592d;

/* renamed from: cn.fly.commons.cc.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3370x {

    /* renamed from: a */
    public int f4980a;

    /* renamed from: b */
    public String f4981b;

    /* renamed from: c */
    public int f4982c;

    /* renamed from: d */
    public String f4983d;

    /* renamed from: e */
    public String f4984e;

    /* renamed from: f */
    public String f4985f;

    /* renamed from: g */
    public int f4986g;

    /* renamed from: h */
    public String f4987h;

    /* renamed from: i */
    public int f4988i;

    /* renamed from: j */
    public int f4989j;

    /* renamed from: k */
    public int f4990k;

    /* renamed from: l */
    public String f4991l;

    /* renamed from: m */
    public Object[] f4992m;

    /* renamed from: n */
    public String f4993n;

    /* renamed from: o */
    public String[] f4994o;

    /* renamed from: p */
    public String f4995p;

    /* renamed from: q */
    public Object f4996q;

    /* renamed from: r */
    public int f4997r;

    /* renamed from: s */
    public int f4998s;

    /* renamed from: cn.fly.commons.cc.x$a */
    public static class a {

        /* renamed from: a */
        public int f4999a;

        /* renamed from: b */
        public C3364r f5000b;

        /* renamed from: c */
        public List<Object> f5001c;

        /* renamed from: d */
        public boolean f5002d;

        /* renamed from: e */
        public boolean f5003e;

        /* renamed from: f */
        public ArrayList<C3370x> f5004f;

        /* renamed from: g */
        public ArrayList<Object> f5005g;

        /* renamed from: a */
        public Object m6747a() {
            return this.f5000b.m6682a();
        }

        /* renamed from: b */
        public Object m6751b(String str) {
            return this.f5000b.m6684a(str);
        }

        /* renamed from: a */
        public void m6748a(Object obj) {
            this.f5000b.m6685a(obj);
        }

        /* renamed from: b */
        public void m6752b(String str, Object obj) {
            this.f5000b.m6687a(str, obj);
        }

        /* renamed from: a */
        public Class<?> m6746a(String str) {
            return this.f5000b.m6691b(str);
        }

        /* renamed from: a */
        public void m6749a(String str, Class<?> cls) {
            this.f5000b.m6686a(str, cls);
        }

        /* renamed from: a */
        public void m6750a(String str, Object obj) {
            this.f5000b.m6692b(str, obj);
        }
    }

    public C3370x(int i11) {
        this.f4980a = i11;
    }

    /* renamed from: a */
    public void m6738a(C3369w.a aVar) throws Throwable {
        int i11 = 0;
        switch (this.f4980a) {
            case 1:
                this.f4987h = (String) aVar.mo6717b();
                aVar.mo6715a();
                break;
            case 2:
                this.f4996q = aVar.mo6717b();
                break;
            case 3:
                this.f4987h = (String) aVar.mo6717b();
                break;
            case 4:
                this.f4990k = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 5:
                this.f4990k = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 6:
                this.f4998s = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 7:
                this.f4997r = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 9:
                this.f4987h = (String) aVar.mo6717b();
                break;
            case 10:
                this.f4983d = (String) aVar.mo6717b();
                this.f4984e = (String) aVar.mo6717b();
                break;
            case 11:
                this.f4991l = (String) aVar.mo6717b();
                break;
            case 12:
                this.f4995p = (String) aVar.mo6717b();
                this.f4988i = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 13:
                this.f4993n = (String) aVar.mo6717b();
                this.f4991l = (String) aVar.mo6717b();
                break;
            case 14:
                this.f4993n = (String) aVar.mo6717b();
                this.f4995p = (String) aVar.mo6717b();
                this.f4988i = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 16:
                this.f4988i = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 17:
                this.f4993n = (String) aVar.mo6717b();
                break;
            case 18:
                this.f4993n = (String) aVar.mo6717b();
                this.f4988i = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 19:
                this.f4987h = (String) aVar.mo6717b();
                break;
            case 20:
                this.f4985f = (String) aVar.mo6717b();
                break;
            case 21:
                this.f4985f = (String) aVar.mo6717b();
                int iIntValue = ((Integer) aVar.mo6717b()).intValue();
                this.f4986g = iIntValue;
                this.f4986g = iIntValue + aVar.m6718c();
                break;
            case 22:
                this.f4985f = (String) aVar.mo6717b();
                int iIntValue2 = ((Integer) aVar.mo6717b()).intValue();
                this.f4986g = iIntValue2;
                this.f4986g = iIntValue2 + aVar.m6718c();
                break;
            case 24:
                this.f4991l = (String) aVar.mo6717b();
                break;
            case 26:
                this.f4993n = (String) aVar.mo6717b();
                this.f4991l = (String) aVar.mo6717b();
                break;
            case 27:
                this.f4993n = (String) aVar.mo6717b();
                break;
            case 29:
                this.f4987h = (String) aVar.mo6717b();
                this.f4988i = ((Integer) aVar.mo6717b()).intValue();
                int iIntValue3 = ((Integer) aVar.mo6717b()).intValue();
                this.f4989j = iIntValue3;
                this.f4989j = iIntValue3 + aVar.m6718c();
                break;
            case 31:
                this.f4987h = (String) aVar.mo6717b();
                this.f4988i = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 32:
                this.f4988i = ((Integer) aVar.mo6717b()).intValue();
                break;
            case 35:
                this.f4983d = (String) aVar.mo6717b();
                this.f4984e = (String) aVar.mo6717b();
                break;
            case 36:
                int iIntValue4 = ((Integer) aVar.mo6717b()).intValue();
                this.f4994o = new String[iIntValue4];
                while (i11 < iIntValue4) {
                    this.f4994o[i11] = (String) aVar.mo6717b();
                    aVar.mo6715a();
                    i11++;
                }
                break;
            case 37:
                int iIntValue5 = ((Integer) aVar.mo6717b()).intValue();
                this.f4992m = new Object[iIntValue5];
                while (i11 < iIntValue5) {
                    this.f4992m[i11] = aVar.mo6717b();
                    i11++;
                }
                break;
            case 38:
                int iIntValue6 = ((Integer) aVar.mo6717b()).intValue();
                this.f4994o = new String[iIntValue6];
                while (i11 < iIntValue6) {
                    this.f4994o[i11] = (String) aVar.mo6717b();
                    i11++;
                }
                break;
        }
    }

    /* renamed from: b */
    public void m6745b(Object obj, C3364r c3364r) throws Throwable {
        Field declaredField;
        Object objM6682a = c3364r.m6682a();
        if (obj instanceof Map) {
            ((Map) obj).put(this.f4991l, objM6682a);
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.f4991l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(obj, objM6682a);
                return;
            }
        }
        C3370x c3370x = new C3370x(12);
        c3370x.f4981b = this.f4981b;
        c3370x.f4982c = this.f4982c;
        c3370x.f4995p = C40592d.f148097h + Character.toUpperCase(this.f4991l.charAt(0)) + this.f4991l.substring(1);
        c3370x.f4988i = 1;
        c3370x.m6743a(obj, new Object[]{objM6682a}, c3364r);
    }

    public C3370x() {
    }

    /* renamed from: b */
    public void m6744b(Class<?> cls, C3364r c3364r) throws Throwable {
        Field declaredField;
        Object objM6682a = c3364r.m6682a();
        while (cls != null) {
            try {
                declaredField = cls.getDeclaredField(this.f4991l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(null, objM6682a);
                return;
            }
            cls = cls.getSuperclass();
        }
        C3370x c3370x = new C3370x(14);
        c3370x.f4981b = this.f4981b;
        c3370x.f4982c = this.f4982c;
        c3370x.f4993n = this.f4993n;
        c3370x.f4995p = C40592d.f148097h + Character.toUpperCase(this.f4991l.charAt(0)) + this.f4991l.substring(1);
        c3370x.f4988i = 1;
        c3370x.m6741a(cls, new Object[]{objM6682a}, c3364r);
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
    public void m6739a(a aVar) throws Throwable {
        Object bigDecimal;
        Object objValueOf;
        InputStream byteArrayInputStream;
        boolean z11;
        OutputStream fileOutputStream;
        int i11;
        int length;
        int iIntValue;
        Object objSubstring;
        Object c3371y;
        int i12 = 0;
        int i13 = 0;
        try {
            switch (this.f4980a) {
                case 1:
                    aVar.m6752b(this.f4987h, aVar.m6747a());
                    return;
                case 2:
                    aVar.m6748a(this.f4996q);
                    return;
                case 3:
                    aVar.m6748a(aVar.m6751b(this.f4987h));
                    return;
                case 4:
                    Object objM6747a = aVar.m6747a();
                    Object objM6747a2 = aVar.m6747a();
                    switch (this.f4990k) {
                        case 12:
                            if (objM6747a == null) {
                                if (objM6747a2 == null) {
                                    aVar.m6748a(Boolean.TRUE);
                                    return;
                                } else {
                                    aVar.m6748a(Boolean.FALSE);
                                    return;
                                }
                            }
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                aVar.m6748a(Boolean.valueOf(((Number) objM6747a).doubleValue() == ((Number) objM6747a2).doubleValue()));
                                return;
                            } else {
                                aVar.m6748a(Boolean.valueOf(objM6747a.equals(objM6747a2)));
                                return;
                            }
                        case 13:
                            if (objM6747a == null) {
                                if (objM6747a2 == null) {
                                    aVar.m6748a(Boolean.FALSE);
                                    return;
                                } else {
                                    aVar.m6748a(Boolean.TRUE);
                                    return;
                                }
                            }
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                aVar.m6748a(Boolean.valueOf(((Number) objM6747a).doubleValue() != ((Number) objM6747a2).doubleValue()));
                                return;
                            } else {
                                aVar.m6748a(Boolean.valueOf(!objM6747a.equals(objM6747a2)));
                                return;
                            }
                        case 14:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                aVar.m6748a(Boolean.valueOf(((Number) objM6747a).doubleValue() < ((Number) objM6747a2).doubleValue()));
                                return;
                            } else {
                                aVar.m6748a(Boolean.valueOf(((Comparable) objM6747a).compareTo(objM6747a2) < 0));
                                return;
                            }
                        case 15:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                aVar.m6748a(Boolean.valueOf(((Number) objM6747a).doubleValue() > ((Number) objM6747a2).doubleValue()));
                                return;
                            } else {
                                aVar.m6748a(Boolean.valueOf(((Comparable) objM6747a).compareTo(objM6747a2) > 0));
                                return;
                            }
                        case 16:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                aVar.m6748a(Boolean.valueOf(((Number) objM6747a).doubleValue() <= ((Number) objM6747a2).doubleValue()));
                                return;
                            } else {
                                aVar.m6748a(Boolean.valueOf(((Comparable) objM6747a).compareTo(objM6747a2) <= 0));
                                return;
                            }
                        case 17:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                aVar.m6748a(Boolean.valueOf(((Number) objM6747a).doubleValue() >= ((Number) objM6747a2).doubleValue()));
                                return;
                            } else {
                                aVar.m6748a(Boolean.valueOf(((Comparable) objM6747a).compareTo(objM6747a2) >= 0));
                                return;
                            }
                        case 18:
                            if (String.class.equals(objM6747a2)) {
                                aVar.m6748a(objM6747a == null ? null : String.valueOf(objM6747a));
                                return;
                            }
                            if (Number.class.equals(objM6747a2)) {
                                String strValueOf = String.valueOf(objM6747a);
                                if (strValueOf.contains(C3734b.f7400h)) {
                                    try {
                                        try {
                                            objValueOf = Float.valueOf(Float.parseFloat(strValueOf));
                                        } catch (Throwable unused) {
                                            bigDecimal = new BigDecimal(strValueOf);
                                            objValueOf = bigDecimal;
                                            aVar.m6748a(objValueOf);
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
                                        aVar.m6748a(objValueOf);
                                        return;
                                    }
                                }
                                aVar.m6748a(objValueOf);
                                return;
                            }
                            if (!Double.class.equals(objM6747a2) && !Double.TYPE.equals(objM6747a2)) {
                                if (!Float.class.equals(objM6747a2) && !Float.TYPE.equals(objM6747a2)) {
                                    if (!Integer.class.equals(objM6747a2) && !Integer.TYPE.equals(objM6747a2)) {
                                        if (!Long.class.equals(objM6747a2) && !Long.TYPE.equals(objM6747a2)) {
                                            if (!Short.class.equals(objM6747a2) && !Short.TYPE.equals(objM6747a2)) {
                                                if (!Character.class.equals(objM6747a2) && !Character.TYPE.equals(objM6747a2)) {
                                                    if (!Byte.class.equals(objM6747a2) && !Byte.TYPE.equals(objM6747a2)) {
                                                        if (!Boolean.class.equals(objM6747a2)) {
                                                            if (BigInteger.class.equals(objM6747a2)) {
                                                                aVar.m6748a(new BigInteger(String.valueOf(objM6747a)));
                                                                return;
                                                            } else if (BigDecimal.class.equals(objM6747a2)) {
                                                                aVar.m6748a(new BigDecimal(String.valueOf(objM6747a)));
                                                                return;
                                                            } else {
                                                                aVar.m6748a(((Class) objM6747a2).cast(objM6747a));
                                                                return;
                                                            }
                                                        }
                                                        if (objM6747a == null) {
                                                            aVar.m6748a(Boolean.FALSE);
                                                            return;
                                                        }
                                                        if (objM6747a instanceof Number) {
                                                            aVar.m6748a(Boolean.valueOf(Double.valueOf(objM6747a.toString()).doubleValue() == 0.0d));
                                                            return;
                                                        }
                                                        if (objM6747a instanceof String) {
                                                            aVar.m6748a(Boolean.valueOf(((String) objM6747a).trim().toLowerCase().equals(C3313l.m6341a("004jAekehTg"))));
                                                            return;
                                                        } else if (objM6747a instanceof Boolean) {
                                                            aVar.m6748a(objM6747a);
                                                            return;
                                                        } else {
                                                            aVar.m6748a(Boolean.TRUE);
                                                            return;
                                                        }
                                                    }
                                                    aVar.m6748a(Byte.valueOf(Double.valueOf(String.valueOf(objM6747a)).byteValue()));
                                                    return;
                                                }
                                                if (objM6747a instanceof Integer) {
                                                    aVar.m6748a(Character.valueOf((char) ((Integer) objM6747a).intValue()));
                                                    return;
                                                }
                                                if (objM6747a instanceof Long) {
                                                    aVar.m6748a(Character.valueOf((char) ((Long) objM6747a).longValue()));
                                                    return;
                                                }
                                                if (objM6747a instanceof Short) {
                                                    aVar.m6748a(Character.valueOf((char) ((Short) objM6747a).shortValue()));
                                                    return;
                                                }
                                                if (objM6747a instanceof Byte) {
                                                    aVar.m6748a(Character.valueOf((char) ((Byte) objM6747a).byteValue()));
                                                    return;
                                                }
                                                if (objM6747a instanceof Double) {
                                                    aVar.m6748a(Character.valueOf((char) ((Double) objM6747a).doubleValue()));
                                                    return;
                                                }
                                                if (objM6747a instanceof Float) {
                                                    aVar.m6748a(Character.valueOf((char) ((Float) objM6747a).floatValue()));
                                                    return;
                                                }
                                                throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                                            }
                                            aVar.m6748a(Short.valueOf(Double.valueOf(String.valueOf(objM6747a)).shortValue()));
                                            return;
                                        }
                                        aVar.m6748a(Long.valueOf(Double.valueOf(String.valueOf(objM6747a)).longValue()));
                                        return;
                                    }
                                    aVar.m6748a(Integer.valueOf(Double.valueOf(String.valueOf(objM6747a)).intValue()));
                                    return;
                                }
                                aVar.m6748a(Float.valueOf(Double.valueOf(String.valueOf(objM6747a)).floatValue()));
                                return;
                            }
                            aVar.m6748a(Double.valueOf(String.valueOf(objM6747a)));
                            return;
                        case 19:
                            aVar.m6748a(Boolean.valueOf(((Class) objM6747a2).isInstance(objM6747a)));
                            return;
                        case 20:
                            if (objM6747a instanceof Collection) {
                                if (objM6747a2 instanceof Collection) {
                                    ((Collection) objM6747a).addAll((Collection) objM6747a2);
                                    return;
                                } else {
                                    ((Collection) objM6747a).add(objM6747a2);
                                    return;
                                }
                            }
                            if ((objM6747a instanceof Map) && (objM6747a2 instanceof Map)) {
                                ((Map) objM6747a).putAll((Map) objM6747a2);
                                return;
                            }
                            if (objM6747a2 instanceof String) {
                                byteArrayInputStream = new ByteArrayInputStream(((String) objM6747a2).getBytes("utf-8"));
                            } else if (objM6747a2 instanceof byte[]) {
                                byteArrayInputStream = new ByteArrayInputStream((byte[]) objM6747a2);
                            } else if (objM6747a2 instanceof File) {
                                byteArrayInputStream = new FileInputStream((File) objM6747a2);
                            } else {
                                if (objM6747a2 instanceof InputStream) {
                                    byteArrayInputStream = (InputStream) objM6747a2;
                                    z11 = false;
                                    if (!(objM6747a instanceof File)) {
                                        File file = (File) objM6747a;
                                        if (!file.getParentFile().exists()) {
                                            file.getParentFile().mkdirs();
                                        }
                                        fileOutputStream = new FileOutputStream(file, true);
                                    } else if (objM6747a instanceof OutputStream) {
                                        fileOutputStream = (OutputStream) objM6747a;
                                        z11 = false;
                                    } else {
                                        throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                                    }
                                    byte[] bArr = new byte[1024];
                                    for (i11 = byteArrayInputStream.read(bArr); i11 != -1; i11 = byteArrayInputStream.read(bArr)) {
                                        fileOutputStream.write(bArr, 0, i11);
                                    }
                                    fileOutputStream.flush();
                                    if (z11) {
                                        byteArrayInputStream.close();
                                    }
                                    fileOutputStream.close();
                                    return;
                                }
                                if (objM6747a2 instanceof Serializable) {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    objectOutputStream.writeObject(objM6747a2);
                                    objectOutputStream.flush();
                                    objectOutputStream.close();
                                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                } else {
                                    throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                                }
                            }
                            z11 = true;
                            if (!(objM6747a instanceof File)) {
                            }
                            byte[] bArr2 = new byte[1024];
                            while (i11 != -1) {
                            }
                            fileOutputStream.flush();
                            if (z11) {
                            }
                            fileOutputStream.close();
                            return;
                        case 21:
                            if (objM6747a == null) {
                                objM6747a = "null";
                            }
                            if (objM6747a2 == null) {
                                objM6747a2 = "null";
                            }
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                if (!(objM6747a instanceof Double) && !(objM6747a2 instanceof Double)) {
                                    if (!(objM6747a instanceof Float) && !(objM6747a2 instanceof Float)) {
                                        if (!(objM6747a instanceof Long) && !(objM6747a2 instanceof Long)) {
                                            if (!(objM6747a instanceof Integer) && !(objM6747a2 instanceof Integer)) {
                                                if (!(objM6747a instanceof Short) && !(objM6747a2 instanceof Short)) {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).byteValue() + ((Number) objM6747a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).shortValue() + ((Number) objM6747a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m6748a(Integer.valueOf(((Number) objM6747a).intValue() + ((Number) objM6747a2).intValue()));
                                            return;
                                        }
                                        aVar.m6748a(Long.valueOf(((Number) objM6747a).longValue() + ((Number) objM6747a2).longValue()));
                                        return;
                                    }
                                    aVar.m6748a(Float.valueOf(((Number) objM6747a).floatValue() + ((Number) objM6747a2).floatValue()));
                                    return;
                                }
                                aVar.m6748a(Double.valueOf(((Number) objM6747a).doubleValue() + ((Number) objM6747a2).doubleValue()));
                                return;
                            }
                            aVar.m6748a(String.valueOf(objM6747a) + String.valueOf(objM6747a2));
                            return;
                        case 22:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                if (!(objM6747a instanceof Double) && !(objM6747a2 instanceof Double)) {
                                    if (!(objM6747a instanceof Float) && !(objM6747a2 instanceof Float)) {
                                        if (!(objM6747a instanceof Long) && !(objM6747a2 instanceof Long)) {
                                            if (!(objM6747a instanceof Integer) && !(objM6747a2 instanceof Integer)) {
                                                if (!(objM6747a instanceof Short) && !(objM6747a2 instanceof Short)) {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).byteValue() - ((Number) objM6747a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).shortValue() - ((Number) objM6747a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m6748a(Integer.valueOf(((Number) objM6747a).intValue() - ((Number) objM6747a2).intValue()));
                                            return;
                                        }
                                        aVar.m6748a(Long.valueOf(((Number) objM6747a).longValue() - ((Number) objM6747a2).longValue()));
                                        return;
                                    }
                                    aVar.m6748a(Float.valueOf(((Number) objM6747a).floatValue() - ((Number) objM6747a2).floatValue()));
                                    return;
                                }
                                aVar.m6748a(Double.valueOf(((Number) objM6747a).doubleValue() - ((Number) objM6747a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                        case 23:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                if (!(objM6747a instanceof Double) && !(objM6747a2 instanceof Double)) {
                                    if (!(objM6747a instanceof Float) && !(objM6747a2 instanceof Float)) {
                                        if (!(objM6747a instanceof Long) && !(objM6747a2 instanceof Long)) {
                                            if (!(objM6747a instanceof Integer) && !(objM6747a2 instanceof Integer)) {
                                                if (!(objM6747a instanceof Short) && !(objM6747a2 instanceof Short)) {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).byteValue() * ((Number) objM6747a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).shortValue() * ((Number) objM6747a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m6748a(Integer.valueOf(((Number) objM6747a).intValue() * ((Number) objM6747a2).intValue()));
                                            return;
                                        }
                                        aVar.m6748a(Long.valueOf(((Number) objM6747a).longValue() * ((Number) objM6747a2).longValue()));
                                        return;
                                    }
                                    aVar.m6748a(Float.valueOf(((Number) objM6747a).floatValue() * ((Number) objM6747a2).floatValue()));
                                    return;
                                }
                                aVar.m6748a(Double.valueOf(((Number) objM6747a).doubleValue() * ((Number) objM6747a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                        case 24:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                if (!(objM6747a instanceof Double) && !(objM6747a2 instanceof Double)) {
                                    if (!(objM6747a instanceof Float) && !(objM6747a2 instanceof Float)) {
                                        if (!(objM6747a instanceof Long) && !(objM6747a2 instanceof Long)) {
                                            if (!(objM6747a instanceof Integer) && !(objM6747a2 instanceof Integer)) {
                                                if (!(objM6747a instanceof Short) && !(objM6747a2 instanceof Short)) {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).byteValue() / ((Number) objM6747a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).shortValue() / ((Number) objM6747a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m6748a(Integer.valueOf(((Number) objM6747a).intValue() / ((Number) objM6747a2).intValue()));
                                            return;
                                        }
                                        aVar.m6748a(Long.valueOf(((Number) objM6747a).longValue() / ((Number) objM6747a2).longValue()));
                                        return;
                                    }
                                    aVar.m6748a(Float.valueOf(((Number) objM6747a).floatValue() / ((Number) objM6747a2).floatValue()));
                                    return;
                                }
                                aVar.m6748a(Double.valueOf(((Number) objM6747a).doubleValue() / ((Number) objM6747a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                        case 25:
                            if ((objM6747a instanceof Number) && (objM6747a2 instanceof Number)) {
                                if (!(objM6747a instanceof Double) && !(objM6747a2 instanceof Double)) {
                                    if (!(objM6747a instanceof Float) && !(objM6747a2 instanceof Float)) {
                                        if (!(objM6747a instanceof Long) && !(objM6747a2 instanceof Long)) {
                                            if (!(objM6747a instanceof Integer) && !(objM6747a2 instanceof Integer)) {
                                                if (!(objM6747a instanceof Short) && !(objM6747a2 instanceof Short)) {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).byteValue() % ((Number) objM6747a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m6748a(Integer.valueOf(((Number) objM6747a).shortValue() % ((Number) objM6747a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m6748a(Integer.valueOf(((Number) objM6747a).intValue() % ((Number) objM6747a2).intValue()));
                                            return;
                                        }
                                        aVar.m6748a(Long.valueOf(((Number) objM6747a).longValue() % ((Number) objM6747a2).longValue()));
                                        return;
                                    }
                                    aVar.m6748a(Float.valueOf(((Number) objM6747a).floatValue() % ((Number) objM6747a2).floatValue()));
                                    return;
                                }
                                aVar.m6748a(Double.valueOf(((Number) objM6747a).doubleValue() % ((Number) objM6747a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                        default:
                            throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                    }
                case 5:
                    Object objM6747a3 = aVar.m6747a();
                    if (this.f4990k == 26) {
                        aVar.m6748a(Boolean.valueOf(!((Boolean) objM6747a3).booleanValue()));
                        return;
                    }
                    throw new RuntimeException("Bad operator at line: " + this.f4981b + "(" + this.f4982c + ")");
                case 6:
                    ArrayList arrayList = new ArrayList();
                    if (this.f4998s == 1) {
                        Object objM6747a4 = aVar.m6747a();
                        if (objM6747a4 != null && objM6747a4.getClass().isArray()) {
                            int length2 = Array.getLength(objM6747a4);
                            for (int i14 = 0; i14 < length2; i14++) {
                                arrayList.add(Array.get(objM6747a4, i14));
                            }
                        } else {
                            arrayList.add(objM6747a4);
                        }
                    } else {
                        for (int i15 = 0; i15 < this.f4998s; i15++) {
                            arrayList.add(aVar.m6747a());
                        }
                    }
                    aVar.m6748a(arrayList);
                    return;
                case 7:
                    HashMap map = new HashMap();
                    for (int i16 = 0; i16 < this.f4997r; i16++) {
                        map.put(aVar.m6747a(), aVar.m6747a());
                    }
                    aVar.m6748a(map);
                    return;
                case 8:
                    Object objM6747a5 = aVar.m6747a();
                    Object objM6747a6 = aVar.m6747a();
                    if (objM6747a5 instanceof List) {
                        List list = (List) objM6747a5;
                        if (objM6747a6 instanceof C3372z) {
                            Number[] numberArrM6762b = ((C3372z) objM6747a6).m6762b();
                            int iIntValue2 = numberArrM6762b[0].intValue();
                            if (iIntValue2 < 0) {
                                iIntValue2 += list.size();
                            }
                            int iIntValue3 = numberArrM6762b[1].intValue();
                            if (iIntValue3 < 0) {
                                iIntValue3 += list.size();
                            }
                            objSubstring = list.subList(iIntValue2, iIntValue3);
                        } else {
                            int iIntValue4 = ((Integer) objM6747a6).intValue();
                            if (iIntValue4 < 0) {
                                iIntValue4 += list.size();
                            }
                            objSubstring = list.get(iIntValue4);
                        }
                    } else if (objM6747a5 instanceof Map) {
                        objSubstring = ((Map) objM6747a5).get(objM6747a6);
                    } else if (objM6747a5.getClass().isArray()) {
                        if (objM6747a6 instanceof C3372z) {
                            int length3 = Array.getLength(objM6747a5);
                            Number[] numberArrM6762b2 = ((C3372z) objM6747a6).m6762b();
                            int iIntValue5 = numberArrM6762b2[0].intValue();
                            if (iIntValue5 < 0) {
                                iIntValue5 += length3;
                            }
                            int iIntValue6 = numberArrM6762b2[1].intValue();
                            if (iIntValue6 < 0) {
                                iIntValue6 += length3;
                            }
                            int i17 = iIntValue6 - iIntValue5;
                            Object objNewInstance = Array.newInstance(objM6747a5.getClass().getComponentType(), i17);
                            System.arraycopy(objM6747a5, iIntValue5, objNewInstance, 0, i17);
                            objSubstring = objNewInstance;
                        } else {
                            int iIntValue7 = ((Integer) objM6747a6).intValue();
                            if (iIntValue7 < 0) {
                                iIntValue7 += Array.getLength(objM6747a5);
                            }
                            objSubstring = Array.get(objM6747a5, iIntValue7);
                        }
                    } else if (objM6747a5 instanceof String) {
                        String str = (String) objM6747a5;
                        if (objM6747a6 instanceof C3372z) {
                            Number[] numberArrM6762b3 = ((C3372z) objM6747a6).m6762b();
                            iIntValue = numberArrM6762b3[0].intValue();
                            length = numberArrM6762b3[1].intValue();
                        } else {
                            length = str.length();
                            iIntValue = ((Integer) objM6747a6).intValue();
                        }
                        if (iIntValue < 0) {
                            iIntValue += str.length();
                        }
                        if (length < 0) {
                            length += str.length();
                        }
                        objSubstring = str.substring(iIntValue, length);
                    } else {
                        throw new IllegalArgumentException(objM6747a5.getClass().getName() + " is not entry");
                    }
                    aVar.m6748a(objSubstring);
                    return;
                case 9:
                    aVar.m6748a(aVar.m6746a(this.f4987h));
                    return;
                case 10:
                    aVar.m6749a(this.f4984e, Class.forName(this.f4983d));
                    return;
                case 11:
                    m6742a(aVar.m6747a(), aVar.f5000b);
                    return;
                case 12:
                    Object objM6747a7 = aVar.m6747a();
                    Object[] objArr = new Object[this.f4988i];
                    for (int i18 = 0; i18 < this.f4988i; i18++) {
                        objArr[i18] = aVar.m6747a();
                    }
                    m6743a(objM6747a7, objArr, aVar.f5000b);
                    return;
                case 13:
                    m6740a(aVar.m6746a(this.f4993n), aVar.f5000b);
                    return;
                case 14:
                    Class<?> clsM6746a = aVar.m6746a(this.f4993n);
                    Object[] objArr2 = new Object[this.f4988i];
                    for (int i19 = 0; i19 < this.f4988i; i19++) {
                        objArr2[i19] = aVar.m6747a();
                    }
                    m6741a(clsM6746a, objArr2, aVar.f5000b);
                    return;
                case 15:
                    Object objM6747a8 = aVar.m6747a();
                    C3370x c3370x = new C3370x(11);
                    c3370x.f4981b = this.f4981b;
                    c3370x.f4982c = this.f4982c;
                    c3370x.f4991l = (String) aVar.m6747a();
                    c3370x.m6742a(objM6747a8, aVar.f5000b);
                    return;
                case 16:
                    Object objM6747a9 = aVar.m6747a();
                    C3370x c3370x2 = new C3370x(12);
                    c3370x2.f4981b = this.f4981b;
                    c3370x2.f4982c = this.f4982c;
                    c3370x2.f4995p = (String) aVar.m6747a();
                    c3370x2.f4988i = this.f4988i;
                    Object[] objArr3 = new Object[this.f4988i];
                    for (int i21 = 0; i21 < this.f4988i; i21++) {
                        objArr3[i21] = aVar.m6747a();
                    }
                    c3370x2.m6743a(objM6747a9, objArr3, aVar.f5000b);
                    return;
                case 17:
                    Class<?> clsM6746a2 = aVar.m6746a(this.f4993n);
                    C3370x c3370x3 = new C3370x(13);
                    c3370x3.f4981b = this.f4981b;
                    c3370x3.f4982c = this.f4982c;
                    c3370x3.f4991l = (String) aVar.m6747a();
                    c3370x3.m6740a(clsM6746a2, aVar.f5000b);
                    return;
                case 18:
                    Class<?> clsM6746a3 = aVar.m6746a(this.f4993n);
                    C3370x c3370x4 = new C3370x(14);
                    c3370x4.f4981b = this.f4981b;
                    c3370x4.f4982c = this.f4982c;
                    c3370x4.f4993n = this.f4993n;
                    c3370x4.f4995p = (String) aVar.m6747a();
                    c3370x4.f4988i = this.f4988i;
                    Object[] objArr4 = new Object[this.f4988i];
                    for (int i22 = 0; i22 < this.f4988i; i22++) {
                        objArr4[i22] = aVar.m6747a();
                    }
                    c3370x4.m6741a(clsM6746a3, objArr4, aVar.f5000b);
                    return;
                case 19:
                    aVar.m6750a(this.f4987h, aVar.m6747a());
                    return;
                case 20:
                default:
                    return;
                case 21:
                    if (((Boolean) aVar.m6747a()).booleanValue()) {
                        return;
                    }
                    aVar.f4999a = this.f4986g;
                    return;
                case 22:
                    aVar.f4999a = this.f4986g;
                    return;
                case 23:
                    Object objM6747a10 = aVar.m6747a();
                    Object objM6747a11 = aVar.m6747a();
                    Object objM6747a12 = aVar.m6747a();
                    if (objM6747a10 instanceof List) {
                        List list2 = (List) objM6747a10;
                        int iIntValue8 = ((Integer) objM6747a11).intValue();
                        if (iIntValue8 < 0) {
                            iIntValue8 += list2.size();
                        }
                        list2.set(iIntValue8, objM6747a12);
                        return;
                    }
                    if (objM6747a10 instanceof Map) {
                        ((Map) objM6747a10).put(objM6747a11, objM6747a12);
                        return;
                    }
                    if (objM6747a10.getClass().isArray()) {
                        int iIntValue9 = ((Integer) objM6747a11).intValue();
                        if (iIntValue9 < 0) {
                            iIntValue9 += Array.getLength(objM6747a10);
                        }
                        Array.set(objM6747a10, iIntValue9, objM6747a12);
                        return;
                    }
                    throw new IllegalArgumentException(objM6747a10.getClass().getName() + " is not entry");
                case 24:
                    m6745b(aVar.m6747a(), aVar.f5000b);
                    return;
                case 25:
                    Object objM6747a13 = aVar.m6747a();
                    C3370x c3370x5 = new C3370x(24);
                    c3370x5.f4981b = this.f4981b;
                    c3370x5.f4982c = this.f4982c;
                    c3370x5.f4991l = (String) aVar.m6747a();
                    c3370x5.m6745b(objM6747a13, aVar.f5000b);
                    return;
                case 26:
                    m6744b(aVar.m6746a(this.f4993n), aVar.f5000b);
                    return;
                case 27:
                    Class<?> clsM6746a4 = aVar.m6746a(this.f4993n);
                    C3370x c3370x6 = new C3370x(26);
                    c3370x6.f4981b = this.f4981b;
                    c3370x6.f4982c = this.f4982c;
                    c3370x6.f4991l = (String) aVar.m6747a();
                    c3370x6.m6744b(clsM6746a4, aVar.f5000b);
                    return;
                case 28:
                    List<Object> list3 = aVar.f5001c;
                    if (list3 != null) {
                        list3.add(aVar.m6747a());
                    }
                    aVar.f5002d = true;
                    aVar.f5003e = true;
                    return;
                case 29:
                    int i23 = aVar.f4999a;
                    int i24 = this.f4989j;
                    if (i24 > 0) {
                        aVar.f4999a = i24;
                    } else {
                        int i25 = i23 + 1;
                        int i26 = 1;
                        i24 = i23;
                        while (i26 > 0) {
                            int i27 = aVar.f5004f.get(i25).f4980a;
                            if (i27 == 29) {
                                i26++;
                            } else if (i27 == 30) {
                                i26--;
                            }
                            if (i26 == 0) {
                                aVar.f4999a = i25;
                                i24 = i25;
                            }
                            i25++;
                        }
                    }
                    int i28 = i24;
                    int i29 = i23 + 1;
                    if (i29 == i28) {
                        c3371y = C3371y.m6753a(this.f4987h, this.f4988i, aVar.f5004f, aVar.f5005g, i29, i28, aVar.f5000b);
                    } else {
                        c3371y = new C3371y(this.f4987h, this.f4988i, aVar.f5004f, aVar.f5005g, i29, i28, aVar.f5000b);
                    }
                    String str2 = this.f4987h;
                    if (str2 != null) {
                        aVar.m6752b(str2, c3371y);
                        return;
                    } else {
                        aVar.m6748a(c3371y);
                        return;
                    }
                case 30:
                    aVar.f5003e = true;
                    return;
                case 31:
                    Object objM6751b = aVar.m6751b(this.f4987h);
                    if (objM6751b instanceof C3371y) {
                        C3371y c3371y2 = (C3371y) objM6751b;
                        Object[] objArr5 = new Object[this.f4988i];
                        for (int i31 = 0; i31 < this.f4988i; i31++) {
                            objArr5[i31] = aVar.m6747a();
                        }
                        LinkedList<Object> linkedListMo6757b = c3371y2.mo6757b(objArr5);
                        if (linkedListMo6757b.size() > 0) {
                            aVar.m6748a(linkedListMo6757b.get(0));
                            return;
                        }
                        return;
                    }
                    if (objM6751b instanceof Method) {
                        aVar.f5000b.m6688a((Method) objM6751b, this.f4988i);
                        return;
                    }
                    throw new NoSuchMethodException(this.f4987h + " at line: " + this.f4981b + "(" + this.f4982c + ")");
                case 32:
                    Object objM6747a14 = aVar.m6747a();
                    if (objM6747a14 instanceof C3371y) {
                        C3371y c3371y3 = (C3371y) objM6747a14;
                        Object[] objArr6 = new Object[this.f4988i];
                        for (int i32 = 0; i32 < this.f4988i; i32++) {
                            objArr6[i32] = aVar.m6747a();
                        }
                        LinkedList<Object> linkedListMo6757b2 = c3371y3.mo6757b(objArr6);
                        if (linkedListMo6757b2.size() > 0) {
                            aVar.m6748a(linkedListMo6757b2.get(0));
                            return;
                        }
                        return;
                    }
                    if (objM6747a14 instanceof Method) {
                        aVar.f5000b.m6688a((Method) objM6747a14, this.f4988i);
                        return;
                    }
                    throw new RuntimeException("at line: " + this.f4981b + "(" + this.f4982c + ")");
                case 33:
                    aVar.f5000b = aVar.f5000b.m6690b();
                    return;
                case 34:
                    aVar.f5000b = aVar.f5000b.m6693c();
                    return;
                case 35:
                    aVar.m6749a(this.f4984e, aVar.m6746a(this.f4983d));
                    return;
                case 36:
                    while (true) {
                        String[] strArr = this.f4994o;
                        if (i13 >= strArr.length) {
                            return;
                        }
                        aVar.m6752b(strArr[i13], aVar.m6747a());
                        i13++;
                    }
                case 37:
                    while (true) {
                        Object[] objArr7 = this.f4992m;
                        if (i12 >= objArr7.length) {
                            return;
                        }
                        aVar.m6748a(objArr7[i12]);
                        i12++;
                    }
                case 38:
                    for (String str3 : this.f4994o) {
                        aVar.m6748a(aVar.m6751b(str3));
                    }
                    return;
            }
        } catch (Throwable unused5) {
        }
    }

    /* renamed from: a */
    public void m6742a(Object obj, C3364r c3364r) throws Throwable {
        Field declaredField;
        if (obj instanceof Map) {
            c3364r.m6685a(((Map) obj).get(this.f4991l));
            return;
        }
        if (C3313l.m6341a("006hgf4fk5ji").equals(this.f4991l) && obj.getClass().isArray()) {
            c3364r.m6685a(Integer.valueOf(Array.getLength(obj)));
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.f4991l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                c3364r.m6685a(declaredField.get(obj));
                return;
            }
        }
        C3370x c3370x = new C3370x(12);
        c3370x.f4981b = this.f4981b;
        c3370x.f4982c = this.f4982c;
        c3370x.f4995p = C3313l.m6341a("003Rfk-gj") + Character.toUpperCase(this.f4991l.charAt(0)) + this.f4991l.substring(1);
        c3370x.f4988i = 0;
        c3370x.m6743a(obj, new Object[0], c3364r);
    }

    /* renamed from: a */
    public void m6740a(Class<?> cls, C3364r c3364r) throws Throwable {
        Field declaredField;
        while (true) {
            if (cls != null) {
                if ("class".equals(this.f4991l)) {
                    c3364r.m6685a(cls);
                    return;
                }
                if (cls.equals(C3369w.class) && C3313l.m6341a("007EeeJg$ekgjejel.f").equals(this.f4991l)) {
                    c3364r.m6685a((Object) 70);
                    return;
                }
                if (cls.isEnum()) {
                    Object[] enumConstants = cls.getEnumConstants();
                    if (enumConstants != null) {
                        for (Object obj : enumConstants) {
                            if (((Enum) obj).name().equals(this.f4991l)) {
                                c3364r.m6685a(obj);
                                return;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    try {
                        declaredField = cls.getDeclaredField(this.f4991l);
                    } catch (Throwable unused) {
                        declaredField = null;
                    }
                    if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                        declaredField.setAccessible(true);
                        c3364r.m6685a(declaredField.get(null));
                        return;
                    }
                    cls = cls.getSuperclass();
                }
            } else {
                C3370x c3370x = new C3370x(14);
                c3370x.f4981b = this.f4981b;
                c3370x.f4982c = this.f4982c;
                c3370x.f4993n = this.f4993n;
                c3370x.f4995p = C3313l.m6341a("003Mfk+gj") + Character.toUpperCase(this.f4991l.charAt(0)) + this.f4991l.substring(1);
                c3370x.f4988i = 1;
                c3370x.m6741a(cls, new Object[0], c3364r);
                return;
            }
        }
    }

    /* renamed from: a */
    public void m6741a(Class<?> cls, Object[] objArr, C3364r c3364r) throws Throwable {
        Map map;
        Object obj;
        List arrayList;
        if ("new".equals(this.f4995p)) {
            if (List.class.isAssignableFrom(cls) && objArr.length == 1 && (obj = objArr[0]) != null && obj.getClass().isArray()) {
                int length = Array.getLength(objArr[0]);
                if (cls.equals(List.class)) {
                    arrayList = new ArrayList(length);
                } else {
                    arrayList = (List) cls.newInstance();
                }
                for (int i11 = 0; i11 < length; i11++) {
                    arrayList.add(Array.get(objArr[0], i11));
                }
                c3364r.m6685a(arrayList);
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
                    m6737a(map, m6733a(objArr[0], cls2), cls2, JSONArray.class);
                }
                c3364r.m6685a(map);
                return;
            }
            if (cls.equals(C3372z.class)) {
                if (objArr.length == 2) {
                    c3364r.m6685a(new C3372z((Number) objArr[0], (Number) objArr[1], null));
                    return;
                }
                if (objArr.length == 3) {
                    c3364r.m6685a(new C3372z((Number) objArr[0], (Number) objArr[1], (Number) objArr[2]));
                    return;
                }
                throw new NoSuchMethodException("method name: new at line: " + this.f4981b + "(" + this.f4982c + ")");
            }
            boolean[][] zArr = new boolean[2][];
            Constructor constructorM6700a = c3364r.m6697g().m6700a(cls, objArr, zArr);
            if (constructorM6700a != null) {
                Object[] objArrM6705a = !zArr[1][0] ? c3364r.m6697g().m6705a(c3364r, constructorM6700a.getParameterTypes(), objArr, zArr[0]) : objArr;
                constructorM6700a.setAccessible(true);
                c3364r.m6685a(constructorM6700a.newInstance(objArrM6705a));
                return;
            }
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                boolean[] zArr2 = new boolean[1];
                boolean[] zArrM6706a = c3364r.m6697g().m6706a(parameterTypes, objArr, zArr2);
                if (zArrM6706a != null) {
                    Object[] objArrM6705a2 = !zArr2[0] ? c3364r.m6697g().m6705a(c3364r, parameterTypes, objArr, zArrM6706a) : objArr;
                    constructor.setAccessible(true);
                    c3364r.m6685a(constructor.newInstance(objArrM6705a2));
                    return;
                }
            }
            throw new NoSuchMethodException("method name: new at line: " + this.f4981b + "(" + this.f4982c + ")");
        }
        if ("fromJson".equals(this.f4995p) && Map.class.isAssignableFrom(cls) && objArr.length == 1 && objArr[0] != null) {
            this.f4995p = "new";
            m6741a(cls, objArr, c3364r);
            return;
        }
        if (cls.equals(Array.class)) {
            if (this.f4995p.equals(C3313l.m6341a("011fg.ghffEf8gj%jefdg")) && objArr.length == 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof Integer) {
                    c3364r.m6685a(Array.newInstance((Class<?>) objArr[0], ((Integer) obj3).intValue()));
                    return;
                }
            }
            if ("copy".equals(this.f4995p)) {
                int i12 = this.f4988i;
                if (i12 == 5) {
                    System.arraycopy(objArr[0], Integer.parseInt(String.valueOf(objArr[1])), objArr[2], Integer.parseInt(String.valueOf(objArr[3])), Integer.parseInt(String.valueOf(objArr[44])));
                    return;
                }
                if (i12 == 2) {
                    Object obj4 = objArr[0];
                    System.arraycopy(obj4, 0, objArr[1], 0, Math.min(Array.getLength(obj4), Array.getLength(objArr[1])));
                    return;
                }
                throw new NoSuchMethodException("method name: copy at line: " + this.f4981b + "(" + this.f4982c + ")");
            }
        } else if ("quit".equals(this.f4995p) && cls.equals(C3369w.class)) {
            c3364r.m6695e();
            return;
        }
        if (c3364r.m6697g().m6704a((Object) null, cls, this.f4995p, objArr, c3364r)) {
            return;
        }
        Class<?> superclass = cls;
        while (true) {
            Class<?> cls3 = Void.TYPE;
            if (superclass != null) {
                boolean[][] zArr3 = new boolean[2][];
                Method methodM6701a = c3364r.m6697g().m6701a(superclass, this.f4995p, true, objArr, zArr3);
                if (methodM6701a != null) {
                    Object[] objArrM6705a3 = !zArr3[1][0] ? c3364r.m6697g().m6705a(c3364r, methodM6701a.getParameterTypes(), objArr, zArr3[0]) : objArr;
                    methodM6701a.setAccessible(true);
                    if (methodM6701a.getReturnType() == cls3) {
                        methodM6701a.invoke(null, objArrM6705a3);
                        return;
                    } else {
                        c3364r.m6685a(methodM6701a.invoke(null, objArrM6705a3));
                        return;
                    }
                }
                superclass = superclass.getSuperclass();
            } else {
                for (Class<?> superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                    for (Method method : superclass2.getDeclaredMethods()) {
                        if (method.getName().equals(this.f4995p) && Modifier.isStatic(method.getModifiers())) {
                            Class<?>[] parameterTypes2 = method.getParameterTypes();
                            boolean[] zArr4 = new boolean[1];
                            boolean[] zArrM6706a2 = c3364r.m6697g().m6706a(parameterTypes2, objArr, zArr4);
                            if (zArrM6706a2 != null) {
                                Object[] objArrM6705a4 = !zArr4[0] ? c3364r.m6697g().m6705a(c3364r, parameterTypes2, objArr, zArrM6706a2) : objArr;
                                method.setAccessible(true);
                                if (method.getReturnType() == cls3) {
                                    method.invoke(null, objArrM6705a4);
                                    return;
                                } else {
                                    c3364r.m6685a(method.invoke(null, objArrM6705a4));
                                    return;
                                }
                            }
                        }
                    }
                }
                throw new NoSuchMethodException("method name: " + this.f4995p + " at line: " + this.f4981b + "(" + this.f4982c + ")");
            }
        }
    }

    /* renamed from: a */
    private Object m6733a(Object obj, Class<?> cls) throws Throwable {
        if (obj instanceof ByteArrayOutputStream) {
            return m6733a(((ByteArrayOutputStream) obj).toByteArray(), cls);
        }
        if (obj instanceof byte[]) {
            return m6733a(new String((byte[]) obj, "utf-8"), cls);
        }
        if (!(obj instanceof StringBuffer) && !(obj instanceof StringBuilder)) {
            if (obj instanceof String) {
                return cls.getConstructor(String.class).newInstance(obj);
            }
            if (obj.getClass().equals(cls)) {
                return obj;
            }
            throw new ClassCastException("Failed to cast " + obj + " to be " + cls.getName() + " at line: " + this.f4981b + "(" + this.f4982c + ")");
        }
        return m6733a(obj.toString(), cls);
    }

    /* renamed from: a */
    private void m6737a(Map map, Object obj, Class<?> cls, Class<?> cls2) throws Throwable {
        Field declaredField = cls.getDeclaredField("nameValuePairs");
        declaredField.setAccessible(true);
        Map map2 = (Map) declaredField.get(obj);
        Field declaredField2 = cls.getDeclaredField("NULL");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(null);
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), m6734a(entry.getValue(), obj2, cls, cls2));
        }
    }

    /* renamed from: a */
    private Object m6734a(Object obj, Object obj2, Class<?> cls, Class<?> cls2) throws Throwable {
        if (obj == null || obj2.equals(obj)) {
            return null;
        }
        if (obj.getClass().equals(cls)) {
            HashMap map = new HashMap();
            m6737a((Map) map, obj, cls, cls2);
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
            arrayList.add(m6734a(it.next(), obj2, cls, cls2));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x05c6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m6743a(Object obj, Object[] objArr, C3364r c3364r) throws Throwable {
        byte[] bArr;
        String[] strArr;
        C3371y c3371y;
        String strValueOf;
        Object obj2;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] zArrM6706a;
        Object obj3;
        Class<?>[] clsArr;
        int i11 = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj4 = map.get(this.f4995p);
            if (obj4 != null) {
                if (obj4 instanceof C3371y) {
                    LinkedList<Object> linkedListMo6757b = ((C3371y) obj4).mo6757b(objArr);
                    if (linkedListMo6757b.size() > 0) {
                        c3364r.m6685a(linkedListMo6757b.get(0));
                        return;
                    }
                    return;
                }
                if (obj4 instanceof Method) {
                    c3364r.m6689a((Method) obj4, objArr);
                    return;
                }
            } else {
                if ((C3313l.m6341a("005kYekelfjfd").equals(this.f4995p) || C3313l.m6341a("011ZehMf)gj6e.fgRgShmekelfjfd").equals(this.f4995p)) && objArr.length == 1 && (obj3 = objArr[0]) != null) {
                    if (obj3 instanceof Class) {
                        clsArr = new Class[]{(Class) obj3};
                    } else if (obj3 instanceof List) {
                        List list = (List) obj3;
                        clsArr = (Class[]) list.toArray(new Class[list.size()]);
                    } else {
                        throw new NoSuchMethodException("method name: " + this.f4995p + " at line: " + this.f4981b + "(" + this.f4982c + ")");
                    }
                    c3364r.m6685a(c3364r.m6683a(obj, C3313l.m6341a("005k8ekelfjfd").equals(this.f4995p), clsArr));
                    return;
                }
                if ("iterator".equals(this.f4995p) && objArr.length == 0) {
                    c3364r.m6685a(map.entrySet().iterator());
                    return;
                } else if ("toJson".equals(this.f4995p) && objArr.length == 0) {
                    c3364r.m6685a(Class.forName("org.json.JSONObject").getDeclaredConstructor(Map.class).newInstance(obj));
                    return;
                }
            }
        } else if (obj instanceof C3371y) {
            C3371y c3371y2 = (C3371y) obj;
            if (C3313l.m6341a("004jgDgj^j").equals(this.f4995p)) {
                c3364r.m6685a(c3371y2.m6755a(objArr));
                return;
            } else if (C3313l.m6341a("008dCehekekfdejRf%fk").equals(this.f4995p)) {
                c3364r.m6685a(c3371y2.m6756a(c3364r, this.f4981b, this.f4982c));
                return;
            }
        } else if (obj instanceof Method) {
            if (C3313l.m6341a("004jgJgjPj").equals(this.f4995p)) {
                C3371y.a aVar = new C3371y.a();
                C3364r c3364rM6690b = c3364r.m6690b();
                try {
                    c3364rM6690b.m6689a((Method) obj, objArr);
                    aVar.f5013b = c3364rM6690b.m6682a();
                } catch (Throwable th2) {
                    aVar.f5012a = th2;
                }
                c3364r.m6685a(aVar);
                return;
            }
            if (C3313l.m6341a("013.gj3gj[ge ddg>gjgjejgg8hg").equals(this.f4995p) && objArr.length == 1) {
                ((Method) obj).setAccessible(((Boolean) objArr[0]).booleanValue());
                return;
            }
        } else if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            int size = collection.size();
            if ("toArray".equals(this.f4995p) && objArr.length == 1 && (obj2 = objArr[0]) != null && (obj2 instanceof Class)) {
                Object objNewInstance = Array.newInstance((Class<?>) obj2, size);
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Array.set(objNewInstance, i11, it.next());
                    i11++;
                }
                c3364r.m6685a(objNewInstance);
                return;
            }
            if ("filter".equals(this.f4995p) && objArr.length == 1 && (objArr[0] instanceof String)) {
                ArrayList arrayList = new ArrayList();
                String str = (String) objArr[0];
                for (Object obj5 : collection) {
                    if ((obj5 instanceof String) && ((String) obj5).matches(str)) {
                        arrayList.add(obj5);
                    }
                }
                c3364r.m6685a(arrayList);
                return;
            }
            if ("replace".equals(this.f4995p) && objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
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
                c3364r.m6685a(arrayList2);
                return;
            }
        } else if (obj.getClass().isArray()) {
            if ("iterator".equals(this.f4995p) && objArr.length == 0) {
                ArrayList arrayList3 = new ArrayList();
                int length = Array.getLength(obj);
                while (i11 < length) {
                    arrayList3.add(Array.get(obj, i11));
                    i11++;
                }
                c3364r.m6685a(arrayList3.iterator());
                return;
            }
            if ("toList".equals(this.f4995p) && objArr.length == 0) {
                ArrayList arrayList4 = new ArrayList();
                int length2 = Array.getLength(obj);
                while (i11 < length2) {
                    arrayList4.add(Array.get(obj, i11));
                    i11++;
                }
                c3364r.m6685a(arrayList4);
                return;
            }
            if (obj.getClass().getComponentType() == Byte.TYPE) {
                if (C3313l.m6341a("003@egedij").equals(this.f4995p) && objArr.length == 0) {
                    byte[] bArr2 = (byte[]) obj;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2, 0, bArr2.length);
                    Object objM6735a = m6735a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    c3364r.m6685a(objM6735a);
                    return;
                }
                if ("hex".equals(this.f4995p) && objArr.length == 0) {
                    c3364r.m6685a(m6736a((byte[]) obj));
                    return;
                } else if ("sha".equals(this.f4995p) && objArr.length == 1) {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) objArr[0]);
                    messageDigest.update((byte[]) obj);
                    c3364r.m6685a(messageDigest.digest());
                    return;
                }
            }
        } else if (Iterator.class.isAssignableFrom(obj.getClass())) {
            if ("hasNext".equals(this.f4995p)) {
                c3364r.m6685a(Boolean.valueOf(((Iterator) obj).hasNext()));
                return;
            } else if ("next".equals(this.f4995p)) {
                c3364r.m6685a(((Iterator) obj).next());
                return;
            } else if ("remove".equals(this.f4995p)) {
                ((Iterator) obj).remove();
                return;
            }
        } else if (obj instanceof C3372z.a) {
            if ("hasNext".equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(Boolean.valueOf(((C3372z.a) obj).m6765a()));
                return;
            } else if ("next".equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(((C3372z.a) obj).m6766b());
                return;
            }
        } else if (obj instanceof C3372z) {
            if ("iterator".equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(((C3372z) obj).m6759a());
                return;
            }
            if ("isInRange".equals(this.f4995p) && objArr.length == 1) {
                c3364r.m6685a(Boolean.valueOf(((C3372z) obj).m6760a((Number) objArr[0])));
                return;
            }
            if ("contains".equals(this.f4995p) && objArr.length == 1) {
                c3364r.m6685a(Boolean.valueOf(((C3372z) obj).m6761b((Number) objArr[0])));
                return;
            } else if ("boundary".equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(((C3372z) obj).m6762b());
                return;
            }
        } else if (obj instanceof String) {
            if ("getBytes".equals(this.f4995p)) {
                if (objArr.length == 0) {
                    c3364r.m6685a(((String) obj).getBytes());
                    return;
                } else if (objArr.length == 1) {
                    Object obj7 = objArr[0];
                    if (obj7 instanceof String) {
                        c3364r.m6685a(((String) obj).getBytes((String) obj7));
                        return;
                    }
                }
            } else if ("input".equals(this.f4995p)) {
                if (objArr.length == 0) {
                    c3364r.m6685a(new FileInputStream((String) obj));
                    return;
                } else if (objArr.length == 1 && (objArr[0] instanceof C3371y)) {
                    FileInputStream fileInputStream = new FileInputStream((String) obj);
                    ((C3371y) objArr[0]).mo6757b(fileInputStream);
                    fileInputStream.close();
                    return;
                }
            } else if ("output".equals(this.f4995p)) {
                if (objArr.length == 0) {
                    c3364r.m6685a(new FileOutputStream((String) obj));
                    return;
                } else if (objArr.length == 1 && (objArr[0] instanceof C3371y)) {
                    FileOutputStream fileOutputStream = new FileOutputStream((String) obj);
                    ((C3371y) objArr[0]).mo6757b(fileOutputStream);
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
                if (C3313l.m6341a("012*ek*ge3edhdekeleghdejYhg").equals(this.f4995p)) {
                    if (objArr.length == 0) {
                        strValueOf2 = "utf-8";
                    } else if (objArr.length == 1) {
                        strValueOf2 = String.valueOf(objArr[0]);
                    }
                    if (strValueOf2 != null) {
                        FileInputStream fileInputStream3 = new FileInputStream((String) obj);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[4096];
                        for (int i12 = fileInputStream3.read(bArr3); i12 != -1; i12 = fileInputStream3.read(bArr3)) {
                            byteArrayOutputStream.write(bArr3, 0, i12);
                        }
                        fileInputStream3.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        c3364r.m6685a(new String(byteArrayOutputStream.toByteArray(), strValueOf2));
                        return;
                    }
                } else if (C3313l.m6341a("011$ghekej1jg3gdelhdej*hg").equals(this.f4995p)) {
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
                } else if (C3313l.m6341a("009(ekZge,edgfej6fgNgj").equals(this.f4995p)) {
                    String str4 = "utf-8";
                    if (objArr.length == 0) {
                        c3371y = null;
                        fileInputStream2 = new FileInputStream((String) obj);
                    } else if (objArr.length == 1) {
                        Object obj8 = objArr[0];
                        if (obj8 instanceof String) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str4 = (String) objArr[0];
                            c3371y = null;
                        } else if (obj8 instanceof C3371y) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            c3371y = (C3371y) objArr[0];
                        } else {
                            c3371y = null;
                        }
                    } else if (objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof C3371y)) {
                        fileInputStream2 = new FileInputStream((String) obj);
                        str4 = (String) objArr[0];
                        c3371y = (C3371y) objArr[1];
                    }
                    if (fileInputStream2 != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, str4));
                        String line = bufferedReader.readLine();
                        if (c3371y == null) {
                            ArrayList arrayList6 = new ArrayList();
                            while (line != null) {
                                arrayList6.add(line);
                                line = bufferedReader.readLine();
                            }
                            c3364r.m6685a(arrayList6);
                        } else {
                            while (line != null) {
                                c3371y.mo6757b(line);
                                line = bufferedReader.readLine();
                            }
                        }
                        bufferedReader.close();
                        return;
                    }
                } else if (C3313l.m6341a("010TghekejPjgYgfej5fgGgj").equals(this.f4995p)) {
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
                            for (int i13 = 0; i13 < length3; i13++) {
                                arrayList5.add(Array.get(objArr[0], i13));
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
                } else if (C3313l.m6341a("004gGfjWgd").equals(this.f4995p)) {
                    if (objArr.length == 0) {
                        c3364r.m6685a(Runtime.getRuntime().exec((String) obj));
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
                            for (int i14 = 0; i14 < size2; i14++) {
                                Object obj12 = list2.get(i14);
                                strArr2[i14] = obj12 == null ? null : String.valueOf(obj12);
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
                            c3364r.m6685a(Runtime.getRuntime().exec((String) obj, strArr, file));
                            return;
                        }
                    }
                } else if (C3313l.m6341a("007Zfgekeleggl6g:fj").equals(this.f4995p) && objArr.length == 0) {
                    String str6 = (String) obj;
                    int length4 = str6.length();
                    if (length4 % 2 == 1) {
                        length4++;
                        bArr = new byte[length4 / 2];
                        str6 = "0" + str6;
                    } else {
                        bArr = new byte[length4 / 2];
                    }
                    int i15 = 0;
                    while (i11 < length4) {
                        int i16 = i11 + 2;
                        bArr[i15] = (byte) Integer.parseInt(str6.substring(i11, i16), 16);
                        i15++;
                        i11 = i16;
                    }
                    c3364r.m6685a(bArr);
                    return;
                }
            }
        } else if (obj instanceof InputStream) {
            if (C3313l.m6341a("017jAelgmDejeYffNfkZehFj.fmGjAek)geVeg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new DataInputStream((InputStream) obj));
                return;
            }
            if (C3313l.m6341a("021j;elgkehfgfg@gWek]gTedffMfkHehPj7fmOjOek;geYeg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new BufferedInputStream((InputStream) obj));
                return;
            }
            if (C3313l.m6341a("017jCeljejkffhmff*fkEeh>j7fmIjNek(ge-eg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new GZIPInputStream((InputStream) obj));
                return;
            } else if (C3313l.m6341a("019jEelhiggihEgdj[ff-fkReh*jLfm)jZek>ge eg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new ObjectInputStream((InputStream) obj));
                return;
            } else if (C3313l.m6341a("003Fegedij").equals(this.f4995p) && objArr.length == 0) {
                m6735a((InputStream) obj);
            }
        } else if (obj instanceof OutputStream) {
            if (C3313l.m6341a("018j$elgmLeje*hieh2jkPehSjFfmAjWekVgeQeg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new DataOutputStream((OutputStream) obj));
                return;
            }
            if (C3313l.m6341a("022j)elgkehfgfgZgMek2gEedhieh6jk9eh^j?fmWjNek6ge+eg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new BufferedOutputStream((OutputStream) obj));
                return;
            }
            if (C3313l.m6341a("018jJeljejkffhmhieh*jk2eh:jHfm_jOekNgeVeg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new GZIPOutputStream((OutputStream) obj));
                return;
            } else if (C3313l.m6341a("020j3elhiggih+gdj8hiehBjk$eh1jCfmPj6ek^geFeg").equals(this.f4995p) && objArr.length == 0) {
                c3364r.m6685a(new ObjectOutputStream((OutputStream) obj));
                return;
            }
        } else if (obj instanceof Class) {
            if (C3313l.m6341a("006@ejegQk)elekDj").equals(this.f4995p)) {
                if (objArr.length == 0) {
                    Class<?> cls = (Class) obj;
                    c3364r.m6686a(cls.getSimpleName(), cls);
                    return;
                } else if (objArr.length == 1) {
                    Object obj14 = objArr[0];
                    if (obj14 instanceof String) {
                        c3364r.m6686a((String) obj14, (Class<?>) obj);
                        return;
                    }
                }
            }
        } else if (obj instanceof Throwable) {
            if (C3313l.m6341a("005ji(ekelgh").equals(this.f4995p) && objArr.length == 0) {
                throw ((Throwable) obj);
            }
        } else if (obj instanceof BufferedReader) {
            if ("filter".equals(this.f4995p) && objArr.length > 0) {
                Object obj15 = objArr[0];
                if (obj15 instanceof String) {
                    String str7 = (String) obj15;
                    boolean z11 = objArr.length == 2 && Boolean.TRUE.equals(objArr[1]);
                    ArrayList arrayList7 = new ArrayList();
                    BufferedReader bufferedReader2 = (BufferedReader) obj;
                    String line2 = bufferedReader2.readLine();
                    while (line2 != null) {
                        if (line2.matches(str7)) {
                            if (z11) {
                                line2 = line2.trim();
                            }
                            arrayList7.add(line2);
                        }
                        line2 = bufferedReader2.readLine();
                    }
                    c3364r.m6685a(arrayList7);
                    return;
                }
            }
        } else if (AccessibleObject.class.isAssignableFrom(obj.getClass()) && C3313l.m6341a("013VgjOgj3geJddg^gjgjejggLhg").equals(this.f4995p) && objArr.length == 1) {
            ((AccessibleObject) obj).setAccessible(((Boolean) objArr[0]).booleanValue());
            return;
        }
        if (C3313l.m6341a("004h:elRd>fi").equals(this.f4995p) && objArr.length > 0 && (objArr[0] instanceof C3371y)) {
            synchronized (obj) {
                try {
                    C3371y c3371y3 = (C3371y) objArr[0];
                    int length5 = objArr.length - 1;
                    Object[] objArr2 = new Object[length5];
                    if (objArr.length > 1) {
                        System.arraycopy(objArr, 1, objArr2, 0, length5);
                    }
                    LinkedList<Object> linkedListMo6757b2 = c3371y3.mo6757b(objArr2);
                    if (!linkedListMo6757b2.isEmpty()) {
                        c3364r.m6685a(linkedListMo6757b2.get(0));
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return;
        }
        if (c3364r.m6697g().m6704a(obj, obj.getClass(), this.f4995p, objArr, c3364r)) {
            return;
        }
        for (Class<?> superclass = r2; superclass != null; superclass = superclass.getSuperclass()) {
            boolean[][] zArr2 = new boolean[2][];
            Method methodM6701a = c3364r.m6697g().m6701a(superclass, this.f4995p, false, objArr, zArr2);
            if (methodM6701a != null) {
                Object[] objArrM6705a = !zArr2[1][0] ? c3364r.m6697g().m6705a(c3364r, methodM6701a.getParameterTypes(), objArr, zArr2[0]) : objArr;
                methodM6701a.setAccessible(true);
                if (methodM6701a.getReturnType() == Void.TYPE) {
                    methodM6701a.invoke(obj, objArrM6705a);
                    return;
                } else {
                    c3364r.m6685a(methodM6701a.invoke(obj, objArrM6705a));
                    return;
                }
            }
        }
        for (Class<?> superclass2 = r2; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
            for (Method method : superclass2.getDeclaredMethods()) {
                if (method.getName().equals(this.f4995p) && !Modifier.isStatic(method.getModifiers()) && (zArrM6706a = c3364r.m6697g().m6706a((parameterTypes = method.getParameterTypes()), objArr, (zArr = new boolean[1]))) != null) {
                    Object[] objArrM6705a2 = !zArr[0] ? c3364r.m6697g().m6705a(c3364r, parameterTypes, objArr, zArrM6706a) : objArr;
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(obj, objArrM6705a2);
                        return;
                    } else {
                        c3364r.m6685a(method.invoke(obj, objArrM6705a2));
                        return;
                    }
                }
            }
        }
        throw new NoSuchMethodException("method name: " + this.f4995p + " at line: " + this.f4981b + "(" + this.f4982c + ")");
    }

    /* renamed from: a */
    private String m6735a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(C3313l.m6341a("003Hidgmij"));
        int i11 = inputStream.read(bArr);
        while (i11 != -1) {
            messageDigest.update(bArr, 0, i11);
            i11 = inputStream.read(bArr);
        }
        return m6736a(messageDigest.digest());
    }

    /* renamed from: a */
    private String m6736a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b11)));
        }
        return stringBuffer.toString();
    }
}
