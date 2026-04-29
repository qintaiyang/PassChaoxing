package cn.fly.commons.p031cc;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import cn.fly.commons.p028a.C2714l;
import cn.fly.commons.p031cc.C2770w;
import cn.fly.commons.p031cc.C2772y;
import cn.fly.commons.p031cc.C2773z;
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
public class C2771x {

    /* renamed from: a */
    public int f3031a;

    /* renamed from: b */
    public String f3032b;

    /* renamed from: c */
    public int f3033c;

    /* renamed from: d */
    public String f3034d;

    /* renamed from: e */
    public String f3035e;

    /* renamed from: f */
    public String f3036f;

    /* renamed from: g */
    public int f3037g;

    /* renamed from: h */
    public String f3038h;

    /* renamed from: i */
    public int f3039i;

    /* renamed from: j */
    public int f3040j;

    /* renamed from: k */
    public int f3041k;

    /* renamed from: l */
    public String f3042l;

    /* renamed from: m */
    public Object[] f3043m;

    /* renamed from: n */
    public String f3044n;

    /* renamed from: o */
    public String[] f3045o;

    /* renamed from: p */
    public String f3046p;

    /* renamed from: q */
    public Object f3047q;

    /* renamed from: r */
    public int f3048r;

    /* renamed from: s */
    public int f3049s;

    /* renamed from: cn.fly.commons.cc.x$a */
    public static class a {

        /* renamed from: a */
        public int f3050a;

        /* renamed from: b */
        public C2765r f3051b;

        /* renamed from: c */
        public List<Object> f3052c;

        /* renamed from: d */
        public boolean f3053d;

        /* renamed from: e */
        public boolean f3054e;

        /* renamed from: f */
        public ArrayList<C2771x> f3055f;

        /* renamed from: g */
        public ArrayList<Object> f3056g;

        /* renamed from: a */
        public Object m3177a() {
            return this.f3051b.m3112a();
        }

        /* renamed from: b */
        public Object m3181b(String str) {
            return this.f3051b.m3114a(str);
        }

        /* renamed from: a */
        public void m3178a(Object obj) {
            this.f3051b.m3115a(obj);
        }

        /* renamed from: b */
        public void m3182b(String str, Object obj) {
            this.f3051b.m3117a(str, obj);
        }

        /* renamed from: a */
        public Class<?> m3176a(String str) {
            return this.f3051b.m3121b(str);
        }

        /* renamed from: a */
        public void m3179a(String str, Class<?> cls) {
            this.f3051b.m3116a(str, cls);
        }

        /* renamed from: a */
        public void m3180a(String str, Object obj) {
            this.f3051b.m3122b(str, obj);
        }
    }

    public C2771x(int i2) {
        this.f3031a = i2;
    }

    /* renamed from: a */
    public void m3168a(C2770w.a aVar) throws Throwable {
        int i2 = 0;
        switch (this.f3031a) {
            case 1:
                this.f3038h = (String) aVar.mo3147b();
                aVar.mo3145a();
                break;
            case 2:
                this.f3047q = aVar.mo3147b();
                break;
            case 3:
                this.f3038h = (String) aVar.mo3147b();
                break;
            case 4:
                this.f3041k = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 5:
                this.f3041k = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 6:
                this.f3049s = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 7:
                this.f3048r = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 9:
                this.f3038h = (String) aVar.mo3147b();
                break;
            case 10:
                this.f3034d = (String) aVar.mo3147b();
                this.f3035e = (String) aVar.mo3147b();
                break;
            case 11:
                this.f3042l = (String) aVar.mo3147b();
                break;
            case 12:
                this.f3046p = (String) aVar.mo3147b();
                this.f3039i = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 13:
                this.f3044n = (String) aVar.mo3147b();
                this.f3042l = (String) aVar.mo3147b();
                break;
            case 14:
                this.f3044n = (String) aVar.mo3147b();
                this.f3046p = (String) aVar.mo3147b();
                this.f3039i = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 16:
                this.f3039i = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 17:
                this.f3044n = (String) aVar.mo3147b();
                break;
            case 18:
                this.f3044n = (String) aVar.mo3147b();
                this.f3039i = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 19:
                this.f3038h = (String) aVar.mo3147b();
                break;
            case 20:
                this.f3036f = (String) aVar.mo3147b();
                break;
            case 21:
                this.f3036f = (String) aVar.mo3147b();
                int iIntValue = ((Integer) aVar.mo3147b()).intValue();
                this.f3037g = iIntValue;
                this.f3037g = iIntValue + aVar.m3148c();
                break;
            case 22:
                this.f3036f = (String) aVar.mo3147b();
                int iIntValue2 = ((Integer) aVar.mo3147b()).intValue();
                this.f3037g = iIntValue2;
                this.f3037g = iIntValue2 + aVar.m3148c();
                break;
            case 24:
                this.f3042l = (String) aVar.mo3147b();
                break;
            case 26:
                this.f3044n = (String) aVar.mo3147b();
                this.f3042l = (String) aVar.mo3147b();
                break;
            case 27:
                this.f3044n = (String) aVar.mo3147b();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                this.f3038h = (String) aVar.mo3147b();
                this.f3039i = ((Integer) aVar.mo3147b()).intValue();
                int iIntValue3 = ((Integer) aVar.mo3147b()).intValue();
                this.f3040j = iIntValue3;
                this.f3040j = iIntValue3 + aVar.m3148c();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                this.f3038h = (String) aVar.mo3147b();
                this.f3039i = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 32:
                this.f3039i = ((Integer) aVar.mo3147b()).intValue();
                break;
            case 35:
                this.f3034d = (String) aVar.mo3147b();
                this.f3035e = (String) aVar.mo3147b();
                break;
            case 36:
                int iIntValue4 = ((Integer) aVar.mo3147b()).intValue();
                this.f3045o = new String[iIntValue4];
                while (i2 < iIntValue4) {
                    this.f3045o[i2] = (String) aVar.mo3147b();
                    aVar.mo3145a();
                    i2++;
                }
                break;
            case 37:
                int iIntValue5 = ((Integer) aVar.mo3147b()).intValue();
                this.f3043m = new Object[iIntValue5];
                while (i2 < iIntValue5) {
                    this.f3043m[i2] = aVar.mo3147b();
                    i2++;
                }
                break;
            case 38:
                int iIntValue6 = ((Integer) aVar.mo3147b()).intValue();
                this.f3045o = new String[iIntValue6];
                while (i2 < iIntValue6) {
                    this.f3045o[i2] = (String) aVar.mo3147b();
                    i2++;
                }
                break;
        }
    }

    /* renamed from: b */
    public void m3175b(Object obj, C2765r c2765r) throws Throwable {
        Field declaredField;
        Object objM3112a = c2765r.m3112a();
        if (obj instanceof Map) {
            ((Map) obj).put(this.f3042l, objM3112a);
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.f3042l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(obj, objM3112a);
                return;
            }
        }
        C2771x c2771x = new C2771x(12);
        c2771x.f3032b = this.f3032b;
        c2771x.f3033c = this.f3033c;
        c2771x.f3046p = "set" + Character.toUpperCase(this.f3042l.charAt(0)) + this.f3042l.substring(1);
        c2771x.f3039i = 1;
        c2771x.m3173a(obj, new Object[]{objM3112a}, c2765r);
    }

    public C2771x() {
    }

    /* renamed from: b */
    public void m3174b(Class<?> cls, C2765r c2765r) throws Throwable {
        Field declaredField;
        Object objM3112a = c2765r.m3112a();
        while (cls != null) {
            try {
                declaredField = cls.getDeclaredField(this.f3042l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(null, objM3112a);
                return;
            }
            cls = cls.getSuperclass();
        }
        C2771x c2771x = new C2771x(14);
        c2771x.f3032b = this.f3032b;
        c2771x.f3033c = this.f3033c;
        c2771x.f3044n = this.f3044n;
        c2771x.f3046p = "set" + Character.toUpperCase(this.f3042l.charAt(0)) + this.f3042l.substring(1);
        c2771x.f3039i = 1;
        c2771x.m3171a(cls, new Object[]{objM3112a}, c2765r);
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
    public void m3169a(a aVar) throws Throwable {
        Object bigDecimal;
        Object objValueOf;
        InputStream byteArrayInputStream;
        boolean z;
        OutputStream fileOutputStream;
        int i2;
        int length;
        int iIntValue;
        Object objSubstring;
        Object c2772y;
        int i3 = 0;
        int i4 = 0;
        try {
            switch (this.f3031a) {
                case 1:
                    aVar.m3182b(this.f3038h, aVar.m3177a());
                    return;
                case 2:
                    aVar.m3178a(this.f3047q);
                    return;
                case 3:
                    aVar.m3178a(aVar.m3181b(this.f3038h));
                    return;
                case 4:
                    Object objM3177a = aVar.m3177a();
                    Object objM3177a2 = aVar.m3177a();
                    switch (this.f3041k) {
                        case 12:
                            if (objM3177a == null) {
                                if (objM3177a2 == null) {
                                    aVar.m3178a(Boolean.TRUE);
                                    return;
                                } else {
                                    aVar.m3178a(Boolean.FALSE);
                                    return;
                                }
                            }
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                aVar.m3178a(Boolean.valueOf(((Number) objM3177a).doubleValue() == ((Number) objM3177a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3178a(Boolean.valueOf(objM3177a.equals(objM3177a2)));
                                return;
                            }
                        case 13:
                            if (objM3177a == null) {
                                if (objM3177a2 == null) {
                                    aVar.m3178a(Boolean.FALSE);
                                    return;
                                } else {
                                    aVar.m3178a(Boolean.TRUE);
                                    return;
                                }
                            }
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                aVar.m3178a(Boolean.valueOf(((Number) objM3177a).doubleValue() != ((Number) objM3177a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3178a(Boolean.valueOf(!objM3177a.equals(objM3177a2)));
                                return;
                            }
                        case 14:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                aVar.m3178a(Boolean.valueOf(((Number) objM3177a).doubleValue() < ((Number) objM3177a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3178a(Boolean.valueOf(((Comparable) objM3177a).compareTo(objM3177a2) < 0));
                                return;
                            }
                        case 15:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                aVar.m3178a(Boolean.valueOf(((Number) objM3177a).doubleValue() > ((Number) objM3177a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3178a(Boolean.valueOf(((Comparable) objM3177a).compareTo(objM3177a2) > 0));
                                return;
                            }
                        case 16:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                aVar.m3178a(Boolean.valueOf(((Number) objM3177a).doubleValue() <= ((Number) objM3177a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3178a(Boolean.valueOf(((Comparable) objM3177a).compareTo(objM3177a2) <= 0));
                                return;
                            }
                        case 17:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                aVar.m3178a(Boolean.valueOf(((Number) objM3177a).doubleValue() >= ((Number) objM3177a2).doubleValue()));
                                return;
                            } else {
                                aVar.m3178a(Boolean.valueOf(((Comparable) objM3177a).compareTo(objM3177a2) >= 0));
                                return;
                            }
                        case 18:
                            if (String.class.equals(objM3177a2)) {
                                aVar.m3178a(objM3177a == null ? null : String.valueOf(objM3177a));
                                return;
                            }
                            if (Number.class.equals(objM3177a2)) {
                                String strValueOf = String.valueOf(objM3177a);
                                if (strValueOf.contains(".")) {
                                    try {
                                        try {
                                            objValueOf = Float.valueOf(Float.parseFloat(strValueOf));
                                        } catch (Throwable unused) {
                                            bigDecimal = new BigDecimal(strValueOf);
                                            objValueOf = bigDecimal;
                                            aVar.m3178a(objValueOf);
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
                                        aVar.m3178a(objValueOf);
                                        return;
                                    }
                                }
                                aVar.m3178a(objValueOf);
                                return;
                            }
                            if (!Double.class.equals(objM3177a2) && !Double.TYPE.equals(objM3177a2)) {
                                if (!Float.class.equals(objM3177a2) && !Float.TYPE.equals(objM3177a2)) {
                                    if (!Integer.class.equals(objM3177a2) && !Integer.TYPE.equals(objM3177a2)) {
                                        if (!Long.class.equals(objM3177a2) && !Long.TYPE.equals(objM3177a2)) {
                                            if (!Short.class.equals(objM3177a2) && !Short.TYPE.equals(objM3177a2)) {
                                                if (!Character.class.equals(objM3177a2) && !Character.TYPE.equals(objM3177a2)) {
                                                    if (!Byte.class.equals(objM3177a2) && !Byte.TYPE.equals(objM3177a2)) {
                                                        if (!Boolean.class.equals(objM3177a2)) {
                                                            if (BigInteger.class.equals(objM3177a2)) {
                                                                aVar.m3178a(new BigInteger(String.valueOf(objM3177a)));
                                                                return;
                                                            } else if (BigDecimal.class.equals(objM3177a2)) {
                                                                aVar.m3178a(new BigDecimal(String.valueOf(objM3177a)));
                                                                return;
                                                            } else {
                                                                aVar.m3178a(((Class) objM3177a2).cast(objM3177a));
                                                                return;
                                                            }
                                                        }
                                                        if (objM3177a == null) {
                                                            aVar.m3178a(Boolean.FALSE);
                                                            return;
                                                        }
                                                        if (objM3177a instanceof Number) {
                                                            aVar.m3178a(Boolean.valueOf(Double.valueOf(objM3177a.toString()).doubleValue() == 0.0d));
                                                            return;
                                                        }
                                                        if (objM3177a instanceof String) {
                                                            aVar.m3178a(Boolean.valueOf(((String) objM3177a).trim().toLowerCase().equals(C2714l.m2750a("004jAekehTg"))));
                                                            return;
                                                        } else if (objM3177a instanceof Boolean) {
                                                            aVar.m3178a(objM3177a);
                                                            return;
                                                        } else {
                                                            aVar.m3178a(Boolean.TRUE);
                                                            return;
                                                        }
                                                    }
                                                    aVar.m3178a(Byte.valueOf(Double.valueOf(String.valueOf(objM3177a)).byteValue()));
                                                    return;
                                                }
                                                if (objM3177a instanceof Integer) {
                                                    aVar.m3178a(Character.valueOf((char) ((Integer) objM3177a).intValue()));
                                                    return;
                                                }
                                                if (objM3177a instanceof Long) {
                                                    aVar.m3178a(Character.valueOf((char) ((Long) objM3177a).longValue()));
                                                    return;
                                                }
                                                if (objM3177a instanceof Short) {
                                                    aVar.m3178a(Character.valueOf((char) ((Short) objM3177a).shortValue()));
                                                    return;
                                                }
                                                if (objM3177a instanceof Byte) {
                                                    aVar.m3178a(Character.valueOf((char) ((Byte) objM3177a).byteValue()));
                                                    return;
                                                }
                                                if (objM3177a instanceof Double) {
                                                    aVar.m3178a(Character.valueOf((char) ((Double) objM3177a).doubleValue()));
                                                    return;
                                                }
                                                if (objM3177a instanceof Float) {
                                                    aVar.m3178a(Character.valueOf((char) ((Float) objM3177a).floatValue()));
                                                    return;
                                                }
                                                throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                                            }
                                            aVar.m3178a(Short.valueOf(Double.valueOf(String.valueOf(objM3177a)).shortValue()));
                                            return;
                                        }
                                        aVar.m3178a(Long.valueOf(Double.valueOf(String.valueOf(objM3177a)).longValue()));
                                        return;
                                    }
                                    aVar.m3178a(Integer.valueOf(Double.valueOf(String.valueOf(objM3177a)).intValue()));
                                    return;
                                }
                                aVar.m3178a(Float.valueOf(Double.valueOf(String.valueOf(objM3177a)).floatValue()));
                                return;
                            }
                            aVar.m3178a(Double.valueOf(String.valueOf(objM3177a)));
                            return;
                        case 19:
                            aVar.m3178a(Boolean.valueOf(((Class) objM3177a2).isInstance(objM3177a)));
                            return;
                        case 20:
                            if (objM3177a instanceof Collection) {
                                if (objM3177a2 instanceof Collection) {
                                    ((Collection) objM3177a).addAll((Collection) objM3177a2);
                                    return;
                                } else {
                                    ((Collection) objM3177a).add(objM3177a2);
                                    return;
                                }
                            }
                            if ((objM3177a instanceof Map) && (objM3177a2 instanceof Map)) {
                                ((Map) objM3177a).putAll((Map) objM3177a2);
                                return;
                            }
                            if (objM3177a2 instanceof String) {
                                byteArrayInputStream = new ByteArrayInputStream(((String) objM3177a2).getBytes("utf-8"));
                            } else if (objM3177a2 instanceof byte[]) {
                                byteArrayInputStream = new ByteArrayInputStream((byte[]) objM3177a2);
                            } else if (objM3177a2 instanceof File) {
                                byteArrayInputStream = new FileInputStream((File) objM3177a2);
                            } else {
                                if (objM3177a2 instanceof InputStream) {
                                    byteArrayInputStream = (InputStream) objM3177a2;
                                    z = false;
                                    if (!(objM3177a instanceof File)) {
                                        File file = (File) objM3177a;
                                        if (!file.getParentFile().exists()) {
                                            file.getParentFile().mkdirs();
                                        }
                                        fileOutputStream = new FileOutputStream(file, true);
                                    } else if (objM3177a instanceof OutputStream) {
                                        fileOutputStream = (OutputStream) objM3177a;
                                        z = false;
                                    } else {
                                        throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                                    }
                                    byte[] bArr = new byte[1024];
                                    for (i2 = byteArrayInputStream.read(bArr); i2 != -1; i2 = byteArrayInputStream.read(bArr)) {
                                        fileOutputStream.write(bArr, 0, i2);
                                    }
                                    fileOutputStream.flush();
                                    if (z) {
                                        byteArrayInputStream.close();
                                    }
                                    fileOutputStream.close();
                                    return;
                                }
                                if (objM3177a2 instanceof Serializable) {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    objectOutputStream.writeObject(objM3177a2);
                                    objectOutputStream.flush();
                                    objectOutputStream.close();
                                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                } else {
                                    throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                                }
                            }
                            z = true;
                            if (!(objM3177a instanceof File)) {
                            }
                            byte[] bArr2 = new byte[1024];
                            while (i2 != -1) {
                            }
                            fileOutputStream.flush();
                            if (z) {
                            }
                            fileOutputStream.close();
                            return;
                        case 21:
                            if (objM3177a == null) {
                                objM3177a = "null";
                            }
                            if (objM3177a2 == null) {
                                objM3177a2 = "null";
                            }
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                if (!(objM3177a instanceof Double) && !(objM3177a2 instanceof Double)) {
                                    if (!(objM3177a instanceof Float) && !(objM3177a2 instanceof Float)) {
                                        if (!(objM3177a instanceof Long) && !(objM3177a2 instanceof Long)) {
                                            if (!(objM3177a instanceof Integer) && !(objM3177a2 instanceof Integer)) {
                                                if (!(objM3177a instanceof Short) && !(objM3177a2 instanceof Short)) {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).byteValue() + ((Number) objM3177a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).shortValue() + ((Number) objM3177a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3178a(Integer.valueOf(((Number) objM3177a).intValue() + ((Number) objM3177a2).intValue()));
                                            return;
                                        }
                                        aVar.m3178a(Long.valueOf(((Number) objM3177a).longValue() + ((Number) objM3177a2).longValue()));
                                        return;
                                    }
                                    aVar.m3178a(Float.valueOf(((Number) objM3177a).floatValue() + ((Number) objM3177a2).floatValue()));
                                    return;
                                }
                                aVar.m3178a(Double.valueOf(((Number) objM3177a).doubleValue() + ((Number) objM3177a2).doubleValue()));
                                return;
                            }
                            aVar.m3178a(String.valueOf(objM3177a) + String.valueOf(objM3177a2));
                            return;
                        case 22:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                if (!(objM3177a instanceof Double) && !(objM3177a2 instanceof Double)) {
                                    if (!(objM3177a instanceof Float) && !(objM3177a2 instanceof Float)) {
                                        if (!(objM3177a instanceof Long) && !(objM3177a2 instanceof Long)) {
                                            if (!(objM3177a instanceof Integer) && !(objM3177a2 instanceof Integer)) {
                                                if (!(objM3177a instanceof Short) && !(objM3177a2 instanceof Short)) {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).byteValue() - ((Number) objM3177a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).shortValue() - ((Number) objM3177a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3178a(Integer.valueOf(((Number) objM3177a).intValue() - ((Number) objM3177a2).intValue()));
                                            return;
                                        }
                                        aVar.m3178a(Long.valueOf(((Number) objM3177a).longValue() - ((Number) objM3177a2).longValue()));
                                        return;
                                    }
                                    aVar.m3178a(Float.valueOf(((Number) objM3177a).floatValue() - ((Number) objM3177a2).floatValue()));
                                    return;
                                }
                                aVar.m3178a(Double.valueOf(((Number) objM3177a).doubleValue() - ((Number) objM3177a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                        case 23:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                if (!(objM3177a instanceof Double) && !(objM3177a2 instanceof Double)) {
                                    if (!(objM3177a instanceof Float) && !(objM3177a2 instanceof Float)) {
                                        if (!(objM3177a instanceof Long) && !(objM3177a2 instanceof Long)) {
                                            if (!(objM3177a instanceof Integer) && !(objM3177a2 instanceof Integer)) {
                                                if (!(objM3177a instanceof Short) && !(objM3177a2 instanceof Short)) {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).byteValue() * ((Number) objM3177a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).shortValue() * ((Number) objM3177a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3178a(Integer.valueOf(((Number) objM3177a).intValue() * ((Number) objM3177a2).intValue()));
                                            return;
                                        }
                                        aVar.m3178a(Long.valueOf(((Number) objM3177a).longValue() * ((Number) objM3177a2).longValue()));
                                        return;
                                    }
                                    aVar.m3178a(Float.valueOf(((Number) objM3177a).floatValue() * ((Number) objM3177a2).floatValue()));
                                    return;
                                }
                                aVar.m3178a(Double.valueOf(((Number) objM3177a).doubleValue() * ((Number) objM3177a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                        case 24:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                if (!(objM3177a instanceof Double) && !(objM3177a2 instanceof Double)) {
                                    if (!(objM3177a instanceof Float) && !(objM3177a2 instanceof Float)) {
                                        if (!(objM3177a instanceof Long) && !(objM3177a2 instanceof Long)) {
                                            if (!(objM3177a instanceof Integer) && !(objM3177a2 instanceof Integer)) {
                                                if (!(objM3177a instanceof Short) && !(objM3177a2 instanceof Short)) {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).byteValue() / ((Number) objM3177a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).shortValue() / ((Number) objM3177a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3178a(Integer.valueOf(((Number) objM3177a).intValue() / ((Number) objM3177a2).intValue()));
                                            return;
                                        }
                                        aVar.m3178a(Long.valueOf(((Number) objM3177a).longValue() / ((Number) objM3177a2).longValue()));
                                        return;
                                    }
                                    aVar.m3178a(Float.valueOf(((Number) objM3177a).floatValue() / ((Number) objM3177a2).floatValue()));
                                    return;
                                }
                                aVar.m3178a(Double.valueOf(((Number) objM3177a).doubleValue() / ((Number) objM3177a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                        case 25:
                            if ((objM3177a instanceof Number) && (objM3177a2 instanceof Number)) {
                                if (!(objM3177a instanceof Double) && !(objM3177a2 instanceof Double)) {
                                    if (!(objM3177a instanceof Float) && !(objM3177a2 instanceof Float)) {
                                        if (!(objM3177a instanceof Long) && !(objM3177a2 instanceof Long)) {
                                            if (!(objM3177a instanceof Integer) && !(objM3177a2 instanceof Integer)) {
                                                if (!(objM3177a instanceof Short) && !(objM3177a2 instanceof Short)) {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).byteValue() % ((Number) objM3177a2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.m3178a(Integer.valueOf(((Number) objM3177a).shortValue() % ((Number) objM3177a2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.m3178a(Integer.valueOf(((Number) objM3177a).intValue() % ((Number) objM3177a2).intValue()));
                                            return;
                                        }
                                        aVar.m3178a(Long.valueOf(((Number) objM3177a).longValue() % ((Number) objM3177a2).longValue()));
                                        return;
                                    }
                                    aVar.m3178a(Float.valueOf(((Number) objM3177a).floatValue() % ((Number) objM3177a2).floatValue()));
                                    return;
                                }
                                aVar.m3178a(Double.valueOf(((Number) objM3177a).doubleValue() % ((Number) objM3177a2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                        default:
                            throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                    }
                case 5:
                    Object objM3177a3 = aVar.m3177a();
                    if (this.f3041k == 26) {
                        aVar.m3178a(Boolean.valueOf(!((Boolean) objM3177a3).booleanValue()));
                        return;
                    }
                    throw new RuntimeException("Bad operator at line: " + this.f3032b + "(" + this.f3033c + ")");
                case 6:
                    ArrayList arrayList = new ArrayList();
                    if (this.f3049s == 1) {
                        Object objM3177a4 = aVar.m3177a();
                        if (objM3177a4 != null && objM3177a4.getClass().isArray()) {
                            int length2 = Array.getLength(objM3177a4);
                            for (int i5 = 0; i5 < length2; i5++) {
                                arrayList.add(Array.get(objM3177a4, i5));
                            }
                        } else {
                            arrayList.add(objM3177a4);
                        }
                    } else {
                        for (int i6 = 0; i6 < this.f3049s; i6++) {
                            arrayList.add(aVar.m3177a());
                        }
                    }
                    aVar.m3178a(arrayList);
                    return;
                case 7:
                    HashMap map = new HashMap();
                    for (int i7 = 0; i7 < this.f3048r; i7++) {
                        map.put(aVar.m3177a(), aVar.m3177a());
                    }
                    aVar.m3178a(map);
                    return;
                case 8:
                    Object objM3177a5 = aVar.m3177a();
                    Object objM3177a6 = aVar.m3177a();
                    if (objM3177a5 instanceof List) {
                        List list = (List) objM3177a5;
                        if (objM3177a6 instanceof C2773z) {
                            Number[] numberArrM3192b = ((C2773z) objM3177a6).m3192b();
                            int iIntValue2 = numberArrM3192b[0].intValue();
                            if (iIntValue2 < 0) {
                                iIntValue2 += list.size();
                            }
                            int iIntValue3 = numberArrM3192b[1].intValue();
                            if (iIntValue3 < 0) {
                                iIntValue3 += list.size();
                            }
                            objSubstring = list.subList(iIntValue2, iIntValue3);
                        } else {
                            int iIntValue4 = ((Integer) objM3177a6).intValue();
                            if (iIntValue4 < 0) {
                                iIntValue4 += list.size();
                            }
                            objSubstring = list.get(iIntValue4);
                        }
                    } else if (objM3177a5 instanceof Map) {
                        objSubstring = ((Map) objM3177a5).get(objM3177a6);
                    } else if (objM3177a5.getClass().isArray()) {
                        if (objM3177a6 instanceof C2773z) {
                            int length3 = Array.getLength(objM3177a5);
                            Number[] numberArrM3192b2 = ((C2773z) objM3177a6).m3192b();
                            int iIntValue5 = numberArrM3192b2[0].intValue();
                            if (iIntValue5 < 0) {
                                iIntValue5 += length3;
                            }
                            int iIntValue6 = numberArrM3192b2[1].intValue();
                            if (iIntValue6 < 0) {
                                iIntValue6 += length3;
                            }
                            int i8 = iIntValue6 - iIntValue5;
                            Object objNewInstance = Array.newInstance(objM3177a5.getClass().getComponentType(), i8);
                            System.arraycopy(objM3177a5, iIntValue5, objNewInstance, 0, i8);
                            objSubstring = objNewInstance;
                        } else {
                            int iIntValue7 = ((Integer) objM3177a6).intValue();
                            if (iIntValue7 < 0) {
                                iIntValue7 += Array.getLength(objM3177a5);
                            }
                            objSubstring = Array.get(objM3177a5, iIntValue7);
                        }
                    } else if (objM3177a5 instanceof String) {
                        String str = (String) objM3177a5;
                        if (objM3177a6 instanceof C2773z) {
                            Number[] numberArrM3192b3 = ((C2773z) objM3177a6).m3192b();
                            iIntValue = numberArrM3192b3[0].intValue();
                            length = numberArrM3192b3[1].intValue();
                        } else {
                            length = str.length();
                            iIntValue = ((Integer) objM3177a6).intValue();
                        }
                        if (iIntValue < 0) {
                            iIntValue += str.length();
                        }
                        if (length < 0) {
                            length += str.length();
                        }
                        objSubstring = str.substring(iIntValue, length);
                    } else {
                        throw new IllegalArgumentException(objM3177a5.getClass().getName() + " is not entry");
                    }
                    aVar.m3178a(objSubstring);
                    return;
                case 9:
                    aVar.m3178a(aVar.m3176a(this.f3038h));
                    return;
                case 10:
                    aVar.m3179a(this.f3035e, Class.forName(this.f3034d));
                    return;
                case 11:
                    m3172a(aVar.m3177a(), aVar.f3051b);
                    return;
                case 12:
                    Object objM3177a7 = aVar.m3177a();
                    Object[] objArr = new Object[this.f3039i];
                    for (int i9 = 0; i9 < this.f3039i; i9++) {
                        objArr[i9] = aVar.m3177a();
                    }
                    m3173a(objM3177a7, objArr, aVar.f3051b);
                    return;
                case 13:
                    m3170a(aVar.m3176a(this.f3044n), aVar.f3051b);
                    return;
                case 14:
                    Class<?> clsM3176a = aVar.m3176a(this.f3044n);
                    Object[] objArr2 = new Object[this.f3039i];
                    for (int i10 = 0; i10 < this.f3039i; i10++) {
                        objArr2[i10] = aVar.m3177a();
                    }
                    m3171a(clsM3176a, objArr2, aVar.f3051b);
                    return;
                case 15:
                    Object objM3177a8 = aVar.m3177a();
                    C2771x c2771x = new C2771x(11);
                    c2771x.f3032b = this.f3032b;
                    c2771x.f3033c = this.f3033c;
                    c2771x.f3042l = (String) aVar.m3177a();
                    c2771x.m3172a(objM3177a8, aVar.f3051b);
                    return;
                case 16:
                    Object objM3177a9 = aVar.m3177a();
                    C2771x c2771x2 = new C2771x(12);
                    c2771x2.f3032b = this.f3032b;
                    c2771x2.f3033c = this.f3033c;
                    c2771x2.f3046p = (String) aVar.m3177a();
                    c2771x2.f3039i = this.f3039i;
                    Object[] objArr3 = new Object[this.f3039i];
                    for (int i11 = 0; i11 < this.f3039i; i11++) {
                        objArr3[i11] = aVar.m3177a();
                    }
                    c2771x2.m3173a(objM3177a9, objArr3, aVar.f3051b);
                    return;
                case 17:
                    Class<?> clsM3176a2 = aVar.m3176a(this.f3044n);
                    C2771x c2771x3 = new C2771x(13);
                    c2771x3.f3032b = this.f3032b;
                    c2771x3.f3033c = this.f3033c;
                    c2771x3.f3042l = (String) aVar.m3177a();
                    c2771x3.m3170a(clsM3176a2, aVar.f3051b);
                    return;
                case 18:
                    Class<?> clsM3176a3 = aVar.m3176a(this.f3044n);
                    C2771x c2771x4 = new C2771x(14);
                    c2771x4.f3032b = this.f3032b;
                    c2771x4.f3033c = this.f3033c;
                    c2771x4.f3044n = this.f3044n;
                    c2771x4.f3046p = (String) aVar.m3177a();
                    c2771x4.f3039i = this.f3039i;
                    Object[] objArr4 = new Object[this.f3039i];
                    for (int i12 = 0; i12 < this.f3039i; i12++) {
                        objArr4[i12] = aVar.m3177a();
                    }
                    c2771x4.m3171a(clsM3176a3, objArr4, aVar.f3051b);
                    return;
                case 19:
                    aVar.m3180a(this.f3038h, aVar.m3177a());
                    return;
                case 20:
                default:
                    return;
                case 21:
                    if (((Boolean) aVar.m3177a()).booleanValue()) {
                        return;
                    }
                    aVar.f3050a = this.f3037g;
                    return;
                case 22:
                    aVar.f3050a = this.f3037g;
                    return;
                case 23:
                    Object objM3177a10 = aVar.m3177a();
                    Object objM3177a11 = aVar.m3177a();
                    Object objM3177a12 = aVar.m3177a();
                    if (objM3177a10 instanceof List) {
                        List list2 = (List) objM3177a10;
                        int iIntValue8 = ((Integer) objM3177a11).intValue();
                        if (iIntValue8 < 0) {
                            iIntValue8 += list2.size();
                        }
                        list2.set(iIntValue8, objM3177a12);
                        return;
                    }
                    if (objM3177a10 instanceof Map) {
                        ((Map) objM3177a10).put(objM3177a11, objM3177a12);
                        return;
                    }
                    if (objM3177a10.getClass().isArray()) {
                        int iIntValue9 = ((Integer) objM3177a11).intValue();
                        if (iIntValue9 < 0) {
                            iIntValue9 += Array.getLength(objM3177a10);
                        }
                        Array.set(objM3177a10, iIntValue9, objM3177a12);
                        return;
                    }
                    throw new IllegalArgumentException(objM3177a10.getClass().getName() + " is not entry");
                case 24:
                    m3175b(aVar.m3177a(), aVar.f3051b);
                    return;
                case 25:
                    Object objM3177a13 = aVar.m3177a();
                    C2771x c2771x5 = new C2771x(24);
                    c2771x5.f3032b = this.f3032b;
                    c2771x5.f3033c = this.f3033c;
                    c2771x5.f3042l = (String) aVar.m3177a();
                    c2771x5.m3175b(objM3177a13, aVar.f3051b);
                    return;
                case 26:
                    m3174b(aVar.m3176a(this.f3044n), aVar.f3051b);
                    return;
                case 27:
                    Class<?> clsM3176a4 = aVar.m3176a(this.f3044n);
                    C2771x c2771x6 = new C2771x(26);
                    c2771x6.f3032b = this.f3032b;
                    c2771x6.f3033c = this.f3033c;
                    c2771x6.f3042l = (String) aVar.m3177a();
                    c2771x6.m3174b(clsM3176a4, aVar.f3051b);
                    return;
                case 28:
                    List<Object> list3 = aVar.f3052c;
                    if (list3 != null) {
                        list3.add(aVar.m3177a());
                    }
                    aVar.f3053d = true;
                    aVar.f3054e = true;
                    return;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    int i13 = aVar.f3050a;
                    int i14 = this.f3040j;
                    if (i14 > 0) {
                        aVar.f3050a = i14;
                    } else {
                        int i15 = i13 + 1;
                        int i16 = 1;
                        i14 = i13;
                        while (i16 > 0) {
                            int i17 = aVar.f3055f.get(i15).f3031a;
                            if (i17 == 29) {
                                i16++;
                            } else if (i17 == 30) {
                                i16--;
                            }
                            if (i16 == 0) {
                                aVar.f3050a = i15;
                                i14 = i15;
                            }
                            i15++;
                        }
                    }
                    int i18 = i14;
                    int i19 = i13 + 1;
                    if (i19 == i18) {
                        c2772y = C2772y.m3183a(this.f3038h, this.f3039i, aVar.f3055f, aVar.f3056g, i19, i18, aVar.f3051b);
                    } else {
                        c2772y = new C2772y(this.f3038h, this.f3039i, aVar.f3055f, aVar.f3056g, i19, i18, aVar.f3051b);
                    }
                    String str2 = this.f3038h;
                    if (str2 != null) {
                        aVar.m3182b(str2, c2772y);
                        return;
                    } else {
                        aVar.m3178a(c2772y);
                        return;
                    }
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_BIAS /* 30 */:
                    aVar.f3054e = true;
                    return;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    Object objM3181b = aVar.m3181b(this.f3038h);
                    if (objM3181b instanceof C2772y) {
                        C2772y c2772y2 = (C2772y) objM3181b;
                        Object[] objArr5 = new Object[this.f3039i];
                        for (int i20 = 0; i20 < this.f3039i; i20++) {
                            objArr5[i20] = aVar.m3177a();
                        }
                        LinkedList<Object> linkedListMo3187b = c2772y2.mo3187b(objArr5);
                        if (linkedListMo3187b.size() > 0) {
                            aVar.m3178a(linkedListMo3187b.get(0));
                            return;
                        }
                        return;
                    }
                    if (objM3181b instanceof Method) {
                        aVar.f3051b.m3118a((Method) objM3181b, this.f3039i);
                        return;
                    }
                    throw new NoSuchMethodException(this.f3038h + " at line: " + this.f3032b + "(" + this.f3033c + ")");
                case 32:
                    Object objM3177a14 = aVar.m3177a();
                    if (objM3177a14 instanceof C2772y) {
                        C2772y c2772y3 = (C2772y) objM3177a14;
                        Object[] objArr6 = new Object[this.f3039i];
                        for (int i21 = 0; i21 < this.f3039i; i21++) {
                            objArr6[i21] = aVar.m3177a();
                        }
                        LinkedList<Object> linkedListMo3187b2 = c2772y3.mo3187b(objArr6);
                        if (linkedListMo3187b2.size() > 0) {
                            aVar.m3178a(linkedListMo3187b2.get(0));
                            return;
                        }
                        return;
                    }
                    if (objM3177a14 instanceof Method) {
                        aVar.f3051b.m3118a((Method) objM3177a14, this.f3039i);
                        return;
                    }
                    throw new RuntimeException("at line: " + this.f3032b + "(" + this.f3033c + ")");
                case 33:
                    aVar.f3051b = aVar.f3051b.m3120b();
                    return;
                case 34:
                    aVar.f3051b = aVar.f3051b.m3123c();
                    return;
                case 35:
                    aVar.m3179a(this.f3035e, aVar.m3176a(this.f3034d));
                    return;
                case 36:
                    while (true) {
                        String[] strArr = this.f3045o;
                        if (i4 >= strArr.length) {
                            return;
                        }
                        aVar.m3182b(strArr[i4], aVar.m3177a());
                        i4++;
                    }
                case 37:
                    while (true) {
                        Object[] objArr7 = this.f3043m;
                        if (i3 >= objArr7.length) {
                            return;
                        }
                        aVar.m3178a(objArr7[i3]);
                        i3++;
                    }
                case 38:
                    for (String str3 : this.f3045o) {
                        aVar.m3178a(aVar.m3181b(str3));
                    }
                    return;
            }
        } catch (Throwable unused5) {
        }
    }

    /* renamed from: a */
    public void m3172a(Object obj, C2765r c2765r) throws Throwable {
        Field declaredField;
        if (obj instanceof Map) {
            c2765r.m3115a(((Map) obj).get(this.f3042l));
            return;
        }
        if (C2714l.m2750a("006hgf4fk5ji").equals(this.f3042l) && obj.getClass().isArray()) {
            c2765r.m3115a(Integer.valueOf(Array.getLength(obj)));
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.f3042l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                c2765r.m3115a(declaredField.get(obj));
                return;
            }
        }
        C2771x c2771x = new C2771x(12);
        c2771x.f3032b = this.f3032b;
        c2771x.f3033c = this.f3033c;
        c2771x.f3046p = C2714l.m2750a("003Rfk-gj") + Character.toUpperCase(this.f3042l.charAt(0)) + this.f3042l.substring(1);
        c2771x.f3039i = 0;
        c2771x.m3173a(obj, new Object[0], c2765r);
    }

    /* renamed from: a */
    public void m3170a(Class<?> cls, C2765r c2765r) throws Throwable {
        Field declaredField;
        while (true) {
            if (cls != null) {
                if (InstrumentationResultPrinter.REPORT_KEY_NAME_CLASS.equals(this.f3042l)) {
                    c2765r.m3115a(cls);
                    return;
                }
                if (cls.equals(C2770w.class) && C2714l.m2750a("007EeeJg$ekgjejel.f").equals(this.f3042l)) {
                    c2765r.m3115a((Object) 70);
                    return;
                }
                if (cls.isEnum()) {
                    Object[] enumConstants = cls.getEnumConstants();
                    if (enumConstants != null) {
                        for (Object obj : enumConstants) {
                            if (((Enum) obj).name().equals(this.f3042l)) {
                                c2765r.m3115a(obj);
                                return;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    try {
                        declaredField = cls.getDeclaredField(this.f3042l);
                    } catch (Throwable unused) {
                        declaredField = null;
                    }
                    if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                        declaredField.setAccessible(true);
                        c2765r.m3115a(declaredField.get(null));
                        return;
                    }
                    cls = cls.getSuperclass();
                }
            } else {
                C2771x c2771x = new C2771x(14);
                c2771x.f3032b = this.f3032b;
                c2771x.f3033c = this.f3033c;
                c2771x.f3044n = this.f3044n;
                c2771x.f3046p = C2714l.m2750a("003Mfk+gj") + Character.toUpperCase(this.f3042l.charAt(0)) + this.f3042l.substring(1);
                c2771x.f3039i = 1;
                c2771x.m3171a(cls, new Object[0], c2765r);
                return;
            }
        }
    }

    /* renamed from: a */
    public void m3171a(Class<?> cls, Object[] objArr, C2765r c2765r) throws Throwable {
        Map map;
        Object obj;
        List arrayList;
        if ("new".equals(this.f3046p)) {
            if (List.class.isAssignableFrom(cls) && objArr.length == 1 && (obj = objArr[0]) != null && obj.getClass().isArray()) {
                int length = Array.getLength(objArr[0]);
                if (cls.equals(List.class)) {
                    arrayList = new ArrayList(length);
                } else {
                    arrayList = (List) cls.newInstance();
                }
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(Array.get(objArr[0], i2));
                }
                c2765r.m3115a(arrayList);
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
                    m3167a(map, m3163a(objArr[0], cls2), cls2, JSONArray.class);
                }
                c2765r.m3115a(map);
                return;
            }
            if (cls.equals(C2773z.class)) {
                if (objArr.length == 2) {
                    c2765r.m3115a(new C2773z((Number) objArr[0], (Number) objArr[1], null));
                    return;
                }
                if (objArr.length == 3) {
                    c2765r.m3115a(new C2773z((Number) objArr[0], (Number) objArr[1], (Number) objArr[2]));
                    return;
                }
                throw new NoSuchMethodException("method name: new at line: " + this.f3032b + "(" + this.f3033c + ")");
            }
            boolean[][] zArr = new boolean[2][];
            Constructor constructorM3130a = c2765r.m3127g().m3130a(cls, objArr, zArr);
            if (constructorM3130a != null) {
                Object[] objArrM3135a = !zArr[1][0] ? c2765r.m3127g().m3135a(c2765r, constructorM3130a.getParameterTypes(), objArr, zArr[0]) : objArr;
                constructorM3130a.setAccessible(true);
                c2765r.m3115a(constructorM3130a.newInstance(objArrM3135a));
                return;
            }
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                boolean[] zArr2 = new boolean[1];
                boolean[] zArrM3136a = c2765r.m3127g().m3136a(parameterTypes, objArr, zArr2);
                if (zArrM3136a != null) {
                    Object[] objArrM3135a2 = !zArr2[0] ? c2765r.m3127g().m3135a(c2765r, parameterTypes, objArr, zArrM3136a) : objArr;
                    constructor.setAccessible(true);
                    c2765r.m3115a(constructor.newInstance(objArrM3135a2));
                    return;
                }
            }
            throw new NoSuchMethodException("method name: new at line: " + this.f3032b + "(" + this.f3033c + ")");
        }
        if ("fromJson".equals(this.f3046p) && Map.class.isAssignableFrom(cls) && objArr.length == 1 && objArr[0] != null) {
            this.f3046p = "new";
            m3171a(cls, objArr, c2765r);
            return;
        }
        if (cls.equals(Array.class)) {
            if (this.f3046p.equals(C2714l.m2750a("011fg.ghffEf8gj%jefdg")) && objArr.length == 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof Integer) {
                    c2765r.m3115a(Array.newInstance((Class<?>) objArr[0], ((Integer) obj3).intValue()));
                    return;
                }
            }
            if ("copy".equals(this.f3046p)) {
                int i3 = this.f3039i;
                if (i3 == 5) {
                    System.arraycopy(objArr[0], Integer.parseInt(String.valueOf(objArr[1])), objArr[2], Integer.parseInt(String.valueOf(objArr[3])), Integer.parseInt(String.valueOf(objArr[44])));
                    return;
                }
                if (i3 == 2) {
                    Object obj4 = objArr[0];
                    System.arraycopy(obj4, 0, objArr[1], 0, Math.min(Array.getLength(obj4), Array.getLength(objArr[1])));
                    return;
                }
                throw new NoSuchMethodException("method name: copy at line: " + this.f3032b + "(" + this.f3033c + ")");
            }
        } else if ("quit".equals(this.f3046p) && cls.equals(C2770w.class)) {
            c2765r.m3125e();
            return;
        }
        if (c2765r.m3127g().m3134a((Object) null, cls, this.f3046p, objArr, c2765r)) {
            return;
        }
        Class<?> superclass = cls;
        while (true) {
            Class<?> cls3 = Void.TYPE;
            if (superclass != null) {
                boolean[][] zArr3 = new boolean[2][];
                Method methodM3131a = c2765r.m3127g().m3131a(superclass, this.f3046p, true, objArr, zArr3);
                if (methodM3131a != null) {
                    Object[] objArrM3135a3 = !zArr3[1][0] ? c2765r.m3127g().m3135a(c2765r, methodM3131a.getParameterTypes(), objArr, zArr3[0]) : objArr;
                    methodM3131a.setAccessible(true);
                    if (methodM3131a.getReturnType() == cls3) {
                        methodM3131a.invoke(null, objArrM3135a3);
                        return;
                    } else {
                        c2765r.m3115a(methodM3131a.invoke(null, objArrM3135a3));
                        return;
                    }
                }
                superclass = superclass.getSuperclass();
            } else {
                for (Class<?> superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                    for (Method method : superclass2.getDeclaredMethods()) {
                        if (method.getName().equals(this.f3046p) && Modifier.isStatic(method.getModifiers())) {
                            Class<?>[] parameterTypes2 = method.getParameterTypes();
                            boolean[] zArr4 = new boolean[1];
                            boolean[] zArrM3136a2 = c2765r.m3127g().m3136a(parameterTypes2, objArr, zArr4);
                            if (zArrM3136a2 != null) {
                                Object[] objArrM3135a4 = !zArr4[0] ? c2765r.m3127g().m3135a(c2765r, parameterTypes2, objArr, zArrM3136a2) : objArr;
                                method.setAccessible(true);
                                if (method.getReturnType() == cls3) {
                                    method.invoke(null, objArrM3135a4);
                                    return;
                                } else {
                                    c2765r.m3115a(method.invoke(null, objArrM3135a4));
                                    return;
                                }
                            }
                        }
                    }
                }
                throw new NoSuchMethodException("method name: " + this.f3046p + " at line: " + this.f3032b + "(" + this.f3033c + ")");
            }
        }
    }

    /* renamed from: a */
    private Object m3163a(Object obj, Class<?> cls) throws Throwable {
        if (obj instanceof ByteArrayOutputStream) {
            return m3163a(((ByteArrayOutputStream) obj).toByteArray(), cls);
        }
        if (obj instanceof byte[]) {
            return m3163a(new String((byte[]) obj, "utf-8"), cls);
        }
        if (!(obj instanceof StringBuffer) && !(obj instanceof StringBuilder)) {
            if (obj instanceof String) {
                return cls.getConstructor(String.class).newInstance(obj);
            }
            if (obj.getClass().equals(cls)) {
                return obj;
            }
            throw new ClassCastException("Failed to cast " + obj + " to be " + cls.getName() + " at line: " + this.f3032b + "(" + this.f3033c + ")");
        }
        return m3163a(obj.toString(), cls);
    }

    /* renamed from: a */
    private void m3167a(Map map, Object obj, Class<?> cls, Class<?> cls2) throws Throwable {
        Field declaredField = cls.getDeclaredField("nameValuePairs");
        declaredField.setAccessible(true);
        Map map2 = (Map) declaredField.get(obj);
        Field declaredField2 = cls.getDeclaredField("NULL");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(null);
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), m3164a(entry.getValue(), obj2, cls, cls2));
        }
    }

    /* renamed from: a */
    private Object m3164a(Object obj, Object obj2, Class<?> cls, Class<?> cls2) throws Throwable {
        if (obj == null || obj2.equals(obj)) {
            return null;
        }
        if (obj.getClass().equals(cls)) {
            HashMap map = new HashMap();
            m3167a((Map) map, obj, cls, cls2);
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
            arrayList.add(m3164a(it.next(), obj2, cls, cls2));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x05c6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3173a(Object obj, Object[] objArr, C2765r c2765r) throws Throwable {
        byte[] bArr;
        String[] strArr;
        C2772y c2772y;
        String strValueOf;
        Object obj2;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] zArrM3136a;
        Object obj3;
        Class<?>[] clsArr;
        int i2 = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj4 = map.get(this.f3046p);
            if (obj4 != null) {
                if (obj4 instanceof C2772y) {
                    LinkedList<Object> linkedListMo3187b = ((C2772y) obj4).mo3187b(objArr);
                    if (linkedListMo3187b.size() > 0) {
                        c2765r.m3115a(linkedListMo3187b.get(0));
                        return;
                    }
                    return;
                }
                if (obj4 instanceof Method) {
                    c2765r.m3119a((Method) obj4, objArr);
                    return;
                }
            } else {
                if ((C2714l.m2750a("005kYekelfjfd").equals(this.f3046p) || C2714l.m2750a("011ZehMf)gj6e.fgRgShmekelfjfd").equals(this.f3046p)) && objArr.length == 1 && (obj3 = objArr[0]) != null) {
                    if (obj3 instanceof Class) {
                        clsArr = new Class[]{(Class) obj3};
                    } else if (obj3 instanceof List) {
                        List list = (List) obj3;
                        clsArr = (Class[]) list.toArray(new Class[list.size()]);
                    } else {
                        throw new NoSuchMethodException("method name: " + this.f3046p + " at line: " + this.f3032b + "(" + this.f3033c + ")");
                    }
                    c2765r.m3115a(c2765r.m3113a(obj, C2714l.m2750a("005k8ekelfjfd").equals(this.f3046p), clsArr));
                    return;
                }
                if ("iterator".equals(this.f3046p) && objArr.length == 0) {
                    c2765r.m3115a(map.entrySet().iterator());
                    return;
                } else if ("toJson".equals(this.f3046p) && objArr.length == 0) {
                    c2765r.m3115a(Class.forName("org.json.JSONObject").getDeclaredConstructor(Map.class).newInstance(obj));
                    return;
                }
            }
        } else if (obj instanceof C2772y) {
            C2772y c2772y2 = (C2772y) obj;
            if (C2714l.m2750a("004jgDgj^j").equals(this.f3046p)) {
                c2765r.m3115a(c2772y2.m3185a(objArr));
                return;
            } else if (C2714l.m2750a("008dCehekekfdejRf%fk").equals(this.f3046p)) {
                c2765r.m3115a(c2772y2.m3186a(c2765r, this.f3032b, this.f3033c));
                return;
            }
        } else if (obj instanceof Method) {
            if (C2714l.m2750a("004jgJgjPj").equals(this.f3046p)) {
                C2772y.a aVar = new C2772y.a();
                C2765r c2765rM3120b = c2765r.m3120b();
                try {
                    c2765rM3120b.m3119a((Method) obj, objArr);
                    aVar.f3064b = c2765rM3120b.m3112a();
                } catch (Throwable th) {
                    aVar.f3063a = th;
                }
                c2765r.m3115a(aVar);
                return;
            }
            if (C2714l.m2750a("013.gj3gj[ge ddg>gjgjejgg8hg").equals(this.f3046p) && objArr.length == 1) {
                ((Method) obj).setAccessible(((Boolean) objArr[0]).booleanValue());
                return;
            }
        } else if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            int size = collection.size();
            if ("toArray".equals(this.f3046p) && objArr.length == 1 && (obj2 = objArr[0]) != null && (obj2 instanceof Class)) {
                Object objNewInstance = Array.newInstance((Class<?>) obj2, size);
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Array.set(objNewInstance, i2, it.next());
                    i2++;
                }
                c2765r.m3115a(objNewInstance);
                return;
            }
            if ("filter".equals(this.f3046p) && objArr.length == 1 && (objArr[0] instanceof String)) {
                ArrayList arrayList = new ArrayList();
                String str = (String) objArr[0];
                for (Object obj5 : collection) {
                    if ((obj5 instanceof String) && ((String) obj5).matches(str)) {
                        arrayList.add(obj5);
                    }
                }
                c2765r.m3115a(arrayList);
                return;
            }
            if ("replace".equals(this.f3046p) && objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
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
                c2765r.m3115a(arrayList2);
                return;
            }
        } else if (obj.getClass().isArray()) {
            if ("iterator".equals(this.f3046p) && objArr.length == 0) {
                ArrayList arrayList3 = new ArrayList();
                int length = Array.getLength(obj);
                while (i2 < length) {
                    arrayList3.add(Array.get(obj, i2));
                    i2++;
                }
                c2765r.m3115a(arrayList3.iterator());
                return;
            }
            if ("toList".equals(this.f3046p) && objArr.length == 0) {
                ArrayList arrayList4 = new ArrayList();
                int length2 = Array.getLength(obj);
                while (i2 < length2) {
                    arrayList4.add(Array.get(obj, i2));
                    i2++;
                }
                c2765r.m3115a(arrayList4);
                return;
            }
            if (obj.getClass().getComponentType() == Byte.TYPE) {
                if (C2714l.m2750a("003@egedij").equals(this.f3046p) && objArr.length == 0) {
                    byte[] bArr2 = (byte[]) obj;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2, 0, bArr2.length);
                    Object objM3165a = m3165a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    c2765r.m3115a(objM3165a);
                    return;
                }
                if ("hex".equals(this.f3046p) && objArr.length == 0) {
                    c2765r.m3115a(m3166a((byte[]) obj));
                    return;
                } else if ("sha".equals(this.f3046p) && objArr.length == 1) {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) objArr[0]);
                    messageDigest.update((byte[]) obj);
                    c2765r.m3115a(messageDigest.digest());
                    return;
                }
            }
        } else if (Iterator.class.isAssignableFrom(obj.getClass())) {
            if ("hasNext".equals(this.f3046p)) {
                c2765r.m3115a(Boolean.valueOf(((Iterator) obj).hasNext()));
                return;
            } else if ("next".equals(this.f3046p)) {
                c2765r.m3115a(((Iterator) obj).next());
                return;
            } else if ("remove".equals(this.f3046p)) {
                ((Iterator) obj).remove();
                return;
            }
        } else if (obj instanceof C2773z.a) {
            if ("hasNext".equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(Boolean.valueOf(((C2773z.a) obj).m3195a()));
                return;
            } else if ("next".equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(((C2773z.a) obj).m3196b());
                return;
            }
        } else if (obj instanceof C2773z) {
            if ("iterator".equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(((C2773z) obj).m3189a());
                return;
            }
            if ("isInRange".equals(this.f3046p) && objArr.length == 1) {
                c2765r.m3115a(Boolean.valueOf(((C2773z) obj).m3190a((Number) objArr[0])));
                return;
            }
            if ("contains".equals(this.f3046p) && objArr.length == 1) {
                c2765r.m3115a(Boolean.valueOf(((C2773z) obj).m3191b((Number) objArr[0])));
                return;
            } else if ("boundary".equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(((C2773z) obj).m3192b());
                return;
            }
        } else if (obj instanceof String) {
            if ("getBytes".equals(this.f3046p)) {
                if (objArr.length == 0) {
                    c2765r.m3115a(((String) obj).getBytes());
                    return;
                } else if (objArr.length == 1) {
                    Object obj7 = objArr[0];
                    if (obj7 instanceof String) {
                        c2765r.m3115a(((String) obj).getBytes((String) obj7));
                        return;
                    }
                }
            } else if ("input".equals(this.f3046p)) {
                if (objArr.length == 0) {
                    c2765r.m3115a(new FileInputStream((String) obj));
                    return;
                } else if (objArr.length == 1 && (objArr[0] instanceof C2772y)) {
                    FileInputStream fileInputStream = new FileInputStream((String) obj);
                    ((C2772y) objArr[0]).mo3187b(fileInputStream);
                    fileInputStream.close();
                    return;
                }
            } else if ("output".equals(this.f3046p)) {
                if (objArr.length == 0) {
                    c2765r.m3115a(new FileOutputStream((String) obj));
                    return;
                } else if (objArr.length == 1 && (objArr[0] instanceof C2772y)) {
                    FileOutputStream fileOutputStream = new FileOutputStream((String) obj);
                    ((C2772y) objArr[0]).mo3187b(fileOutputStream);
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
                if (C2714l.m2750a("012*ek*ge3edhdekeleghdejYhg").equals(this.f3046p)) {
                    if (objArr.length == 0) {
                        strValueOf2 = "utf-8";
                    } else if (objArr.length == 1) {
                        strValueOf2 = String.valueOf(objArr[0]);
                    }
                    if (strValueOf2 != null) {
                        FileInputStream fileInputStream3 = new FileInputStream((String) obj);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[4096];
                        for (int i3 = fileInputStream3.read(bArr3); i3 != -1; i3 = fileInputStream3.read(bArr3)) {
                            byteArrayOutputStream.write(bArr3, 0, i3);
                        }
                        fileInputStream3.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        c2765r.m3115a(new String(byteArrayOutputStream.toByteArray(), strValueOf2));
                        return;
                    }
                } else if (C2714l.m2750a("011$ghekej1jg3gdelhdej*hg").equals(this.f3046p)) {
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
                } else if (C2714l.m2750a("009(ekZge,edgfej6fgNgj").equals(this.f3046p)) {
                    String str4 = "utf-8";
                    if (objArr.length == 0) {
                        c2772y = null;
                        fileInputStream2 = new FileInputStream((String) obj);
                    } else if (objArr.length == 1) {
                        Object obj8 = objArr[0];
                        if (obj8 instanceof String) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str4 = (String) objArr[0];
                            c2772y = null;
                        } else if (obj8 instanceof C2772y) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            c2772y = (C2772y) objArr[0];
                        } else {
                            c2772y = null;
                        }
                    } else if (objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof C2772y)) {
                        fileInputStream2 = new FileInputStream((String) obj);
                        str4 = (String) objArr[0];
                        c2772y = (C2772y) objArr[1];
                    }
                    if (fileInputStream2 != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, str4));
                        String line = bufferedReader.readLine();
                        if (c2772y == null) {
                            ArrayList arrayList6 = new ArrayList();
                            while (line != null) {
                                arrayList6.add(line);
                                line = bufferedReader.readLine();
                            }
                            c2765r.m3115a(arrayList6);
                        } else {
                            while (line != null) {
                                c2772y.mo3187b(line);
                                line = bufferedReader.readLine();
                            }
                        }
                        bufferedReader.close();
                        return;
                    }
                } else if (C2714l.m2750a("010TghekejPjgYgfej5fgGgj").equals(this.f3046p)) {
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
                            for (int i4 = 0; i4 < length3; i4++) {
                                arrayList5.add(Array.get(objArr[0], i4));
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
                } else if (C2714l.m2750a("004gGfjWgd").equals(this.f3046p)) {
                    if (objArr.length == 0) {
                        c2765r.m3115a(Runtime.getRuntime().exec((String) obj));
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
                            for (int i5 = 0; i5 < size2; i5++) {
                                Object obj12 = list2.get(i5);
                                strArr2[i5] = obj12 == null ? null : String.valueOf(obj12);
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
                            c2765r.m3115a(Runtime.getRuntime().exec((String) obj, strArr, file));
                            return;
                        }
                    }
                } else if (C2714l.m2750a("007Zfgekeleggl6g:fj").equals(this.f3046p) && objArr.length == 0) {
                    String str6 = (String) obj;
                    int length4 = str6.length();
                    if (length4 % 2 == 1) {
                        length4++;
                        bArr = new byte[length4 / 2];
                        str6 = "0" + str6;
                    } else {
                        bArr = new byte[length4 / 2];
                    }
                    int i6 = 0;
                    while (i2 < length4) {
                        int i7 = i2 + 2;
                        bArr[i6] = (byte) Integer.parseInt(str6.substring(i2, i7), 16);
                        i6++;
                        i2 = i7;
                    }
                    c2765r.m3115a(bArr);
                    return;
                }
            }
        } else if (obj instanceof InputStream) {
            if (C2714l.m2750a("017jAelgmDejeYffNfkZehFj.fmGjAek)geVeg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new DataInputStream((InputStream) obj));
                return;
            }
            if (C2714l.m2750a("021j;elgkehfgfg@gWek]gTedffMfkHehPj7fmOjOek;geYeg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new BufferedInputStream((InputStream) obj));
                return;
            }
            if (C2714l.m2750a("017jCeljejkffhmff*fkEeh>j7fmIjNek(ge-eg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new GZIPInputStream((InputStream) obj));
                return;
            } else if (C2714l.m2750a("019jEelhiggihEgdj[ff-fkReh*jLfm)jZek>ge eg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new ObjectInputStream((InputStream) obj));
                return;
            } else if (C2714l.m2750a("003Fegedij").equals(this.f3046p) && objArr.length == 0) {
                m3165a((InputStream) obj);
            }
        } else if (obj instanceof OutputStream) {
            if (C2714l.m2750a("018j$elgmLeje*hieh2jkPehSjFfmAjWekVgeQeg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new DataOutputStream((OutputStream) obj));
                return;
            }
            if (C2714l.m2750a("022j)elgkehfgfgZgMek2gEedhieh6jk9eh^j?fmWjNek6ge+eg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new BufferedOutputStream((OutputStream) obj));
                return;
            }
            if (C2714l.m2750a("018jJeljejkffhmhieh*jk2eh:jHfm_jOekNgeVeg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new GZIPOutputStream((OutputStream) obj));
                return;
            } else if (C2714l.m2750a("020j3elhiggih+gdj8hiehBjk$eh1jCfmPj6ek^geFeg").equals(this.f3046p) && objArr.length == 0) {
                c2765r.m3115a(new ObjectOutputStream((OutputStream) obj));
                return;
            }
        } else if (obj instanceof Class) {
            if (C2714l.m2750a("006@ejegQk)elekDj").equals(this.f3046p)) {
                if (objArr.length == 0) {
                    Class<?> cls = (Class) obj;
                    c2765r.m3116a(cls.getSimpleName(), cls);
                    return;
                } else if (objArr.length == 1) {
                    Object obj14 = objArr[0];
                    if (obj14 instanceof String) {
                        c2765r.m3116a((String) obj14, (Class<?>) obj);
                        return;
                    }
                }
            }
        } else if (obj instanceof Throwable) {
            if (C2714l.m2750a("005ji(ekelgh").equals(this.f3046p) && objArr.length == 0) {
                throw ((Throwable) obj);
            }
        } else if (obj instanceof BufferedReader) {
            if ("filter".equals(this.f3046p) && objArr.length > 0) {
                Object obj15 = objArr[0];
                if (obj15 instanceof String) {
                    String str7 = (String) obj15;
                    boolean z = objArr.length == 2 && Boolean.TRUE.equals(objArr[1]);
                    ArrayList arrayList7 = new ArrayList();
                    BufferedReader bufferedReader2 = (BufferedReader) obj;
                    String line2 = bufferedReader2.readLine();
                    while (line2 != null) {
                        if (line2.matches(str7)) {
                            if (z) {
                                line2 = line2.trim();
                            }
                            arrayList7.add(line2);
                        }
                        line2 = bufferedReader2.readLine();
                    }
                    c2765r.m3115a(arrayList7);
                    return;
                }
            }
        } else if (AccessibleObject.class.isAssignableFrom(obj.getClass()) && C2714l.m2750a("013VgjOgj3geJddg^gjgjejggLhg").equals(this.f3046p) && objArr.length == 1) {
            ((AccessibleObject) obj).setAccessible(((Boolean) objArr[0]).booleanValue());
            return;
        }
        if (C2714l.m2750a("004h:elRd>fi").equals(this.f3046p) && objArr.length > 0 && (objArr[0] instanceof C2772y)) {
            synchronized (obj) {
                try {
                    C2772y c2772y3 = (C2772y) objArr[0];
                    int length5 = objArr.length - 1;
                    Object[] objArr2 = new Object[length5];
                    if (objArr.length > 1) {
                        System.arraycopy(objArr, 1, objArr2, 0, length5);
                    }
                    LinkedList<Object> linkedListMo3187b2 = c2772y3.mo3187b(objArr2);
                    if (!linkedListMo3187b2.isEmpty()) {
                        c2765r.m3115a(linkedListMo3187b2.get(0));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        if (c2765r.m3127g().m3134a(obj, obj.getClass(), this.f3046p, objArr, c2765r)) {
            return;
        }
        for (Class<?> superclass = r2; superclass != null; superclass = superclass.getSuperclass()) {
            boolean[][] zArr2 = new boolean[2][];
            Method methodM3131a = c2765r.m3127g().m3131a(superclass, this.f3046p, false, objArr, zArr2);
            if (methodM3131a != null) {
                Object[] objArrM3135a = !zArr2[1][0] ? c2765r.m3127g().m3135a(c2765r, methodM3131a.getParameterTypes(), objArr, zArr2[0]) : objArr;
                methodM3131a.setAccessible(true);
                if (methodM3131a.getReturnType() == Void.TYPE) {
                    methodM3131a.invoke(obj, objArrM3135a);
                    return;
                } else {
                    c2765r.m3115a(methodM3131a.invoke(obj, objArrM3135a));
                    return;
                }
            }
        }
        for (Class<?> superclass2 = r2; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
            for (Method method : superclass2.getDeclaredMethods()) {
                if (method.getName().equals(this.f3046p) && !Modifier.isStatic(method.getModifiers()) && (zArrM3136a = c2765r.m3127g().m3136a((parameterTypes = method.getParameterTypes()), objArr, (zArr = new boolean[1]))) != null) {
                    Object[] objArrM3135a2 = !zArr[0] ? c2765r.m3127g().m3135a(c2765r, parameterTypes, objArr, zArrM3136a) : objArr;
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(obj, objArrM3135a2);
                        return;
                    } else {
                        c2765r.m3115a(method.invoke(obj, objArrM3135a2));
                        return;
                    }
                }
            }
        }
        throw new NoSuchMethodException("method name: " + this.f3046p + " at line: " + this.f3032b + "(" + this.f3033c + ")");
    }

    /* renamed from: a */
    private String m3165a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(C2714l.m2750a("003Hidgmij"));
        int i2 = inputStream.read(bArr);
        while (i2 != -1) {
            messageDigest.update(bArr, 0, i2);
            i2 = inputStream.read(bArr);
        }
        return m3166a(messageDigest.digest());
    }

    /* renamed from: a */
    private String m3166a(byte[] bArr) {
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
