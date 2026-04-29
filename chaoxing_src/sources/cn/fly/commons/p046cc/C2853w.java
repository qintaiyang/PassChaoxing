package cn.fly.commons.p046cc;

import cn.fly.commons.C2870m;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.StringWriter;
import java.math.BigInteger;
import java.net.UnknownHostException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: cn.fly.commons.cc.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2853w {

    /* renamed from: cn.fly.commons.cc.w$a */
    public static class a {

        /* renamed from: a */
        protected ArrayList<Object> f3263a;

        /* renamed from: b */
        protected DataInputStream f3264b;

        /* renamed from: c */
        protected int f3265c;

        /* renamed from: a */
        public void mo3424a() throws Throwable {
            this.f3264b.readShort();
        }

        private a(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i9) {
            this.f3263a = arrayList;
            this.f3264b = dataInputStream;
            this.f3265c = i9;
        }

        /* renamed from: a */
        public void mo3425a(C2854x c2854x) throws Throwable {
            c2854x.f3274b = (String) this.f3263a.get(this.f3264b.readShort());
            c2854x.f3275c = this.f3264b.readShort();
        }

        /* renamed from: b */
        public <T> T mo3426b() throws Throwable {
            return (T) this.f3263a.get(this.f3264b.readShort());
        }

        /* renamed from: c */
        public int m3427c() {
            return this.f3265c;
        }
    }

    /* renamed from: cn.fly.commons.cc.w$b */
    public static class b extends a {
        @Override // cn.fly.commons.p046cc.C2853w.a
        /* renamed from: a */
        public void mo3424a() throws Throwable {
            this.f3264b.readInt();
        }

        private b(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i9) {
            super(arrayList, dataInputStream, i9);
        }

        @Override // cn.fly.commons.p046cc.C2853w.a
        /* renamed from: a */
        public void mo3425a(C2854x c2854x) throws Throwable {
            c2854x.f3274b = (String) this.f3263a.get(this.f3264b.readInt());
            c2854x.f3275c = this.f3264b.readInt();
        }

        @Override // cn.fly.commons.p046cc.C2853w.a
        /* renamed from: b */
        public <T> T mo3426b() throws Throwable {
            return (T) this.f3263a.get(this.f3264b.readInt());
        }
    }

    /* renamed from: cn.fly.commons.cc.w$c */
    public static class c {

        /* renamed from: a */
        private d f3266a;

        /* renamed from: a */
        public c m3428a(Object obj) {
            this.f3266a.m3436a(obj);
            return this;
        }

        private c(Object obj) {
            this.f3266a = new d(obj);
        }

        /* renamed from: a */
        public d m3430a(String str, Object obj) {
            return this.f3266a.m3440a(str, obj);
        }

        /* renamed from: a */
        public d m3429a(String str, Class<?> cls) {
            return this.f3266a.m3439a(str, cls);
        }

        /* renamed from: a */
        public void m3431a() throws Throwable {
            this.f3266a.m3441a();
        }
    }

    /* renamed from: cn.fly.commons.cc.w$d */
    public static class d {

        /* renamed from: a */
        private ArrayList<Object> f3267a;

        /* renamed from: b */
        private ArrayList<Object> f3268b;

        /* renamed from: c */
        private HashMap<String, Object> f3269c;

        /* renamed from: d */
        private HashMap<String, Object> f3270d;

        /* renamed from: e */
        private String f3271e;

        /* renamed from: f */
        private HashMap<Class<?>, Class<? extends InterfaceC2849s<?>>> f3272f;

        private d(Object obj) {
            ArrayList<Object> arrayList = new ArrayList<>();
            this.f3267a = arrayList;
            arrayList.add(obj);
            this.f3268b = new ArrayList<>();
            this.f3269c = new HashMap<>();
            this.f3270d = new HashMap<>();
            this.f3272f = new HashMap<>();
            this.f3269c.put("t_map", this.f3270d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m3436a(Object obj) {
            this.f3267a.add(obj);
        }

        /* renamed from: a */
        public d m3440a(String str, Object obj) {
            this.f3269c.put(str, obj);
            return this;
        }

        /* renamed from: a */
        public d m3439a(String str, Class<?> cls) {
            C2852v.f3260a.put(str, cls);
            return this;
        }

        /* renamed from: a */
        public d m3438a(String str) {
            this.f3271e = str;
            return this;
        }

        /* renamed from: a */
        public <T> d m3437a(Class<T> cls, Class<? extends InterfaceC2849s<T>> cls2) {
            this.f3272f.put(cls, cls2);
            return this;
        }

        /* renamed from: a */
        public void m3441a() throws Throwable {
            byte[] bytes;
            InputStream byteArrayInputStream;
            ArrayList<C2854x> arrayList = new ArrayList<>();
            String str = this.f3271e;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
                System.arraycopy(bytes, 0, new byte[16], 0, Math.min(bytes.length, 16));
            } else {
                bytes = null;
            }
            try {
                C2850t c2850t = new C2850t();
                Iterator<Object> it = this.f3267a.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof String) {
                        byteArrayInputStream = new FileInputStream((String) next);
                    } else if (next instanceof byte[]) {
                        byteArrayInputStream = new ByteArrayInputStream((byte[]) next);
                    } else {
                        throw new ClassCastException("program is not string or byte array");
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    m3435a(byteArrayInputStream, arrayList, c2850t);
                    this.f3270d.put("l_t", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                for (Map.Entry<Class<?>, Class<? extends InterfaceC2849s<?>>> entry : this.f3272f.entrySet()) {
                    c2850t.m3411a(entry.getKey(), entry.getValue());
                }
                new C2852v(arrayList, this.f3268b).m3419a(this.f3269c, c2850t);
            } catch (Throwable th) {
                th = th;
                if (bytes != null) {
                    String string = th.getMessage() == null ? th.getClass().toString() : th.getMessage();
                    if (th instanceof C2851u) {
                        th = th.getCause();
                    }
                    throw new C2851u(m3433a(bytes, string + " " + m3432a(th)), th);
                }
                throw th;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0016, code lost:
        
            r0 = new java.io.StringWriter();
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
        
            r1 = new java.io.PrintWriter(r0);
            r5.printStackTrace(r1);
            r1.flush();
            r1.close();
            r5 = r0.toString();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        
            r0.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
        
            r5 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
        
            r2 = r0;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private String m3432a(Throwable th) {
            String string;
            if (th == null) {
                return "";
            }
            Throwable cause = th;
            while (true) {
                StringWriter stringWriter = null;
                if (cause == null) {
                    break;
                }
                try {
                    if (cause instanceof UnknownHostException) {
                        return "";
                    }
                    cause = cause.getCause();
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
                try {
                    if (th instanceof OutOfMemoryError) {
                        String strM3590a = C2870m.m3590a("023 gl*hkWgn[kfe*gjhefl9feh-gn:kBflfkOg*glkhfmfmfh");
                        if (stringWriter != null) {
                            try {
                                stringWriter.close();
                            } catch (Throwable unused) {
                            }
                        }
                        return strM3590a;
                    }
                    String message = th.getMessage();
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return message;
                } catch (Throwable th3) {
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th3;
                }
            }
            return string;
        }

        /* renamed from: a */
        private String m3433a(byte[] bArr, String str) {
            Cipher cipher;
            if (bArr == null) {
                return str;
            }
            try {
                byte[] bytes = str.getBytes("UTF-8");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C2870m.m3590a("0036hfikgn"));
                StringBuilder sb = new StringBuilder();
                sb.append(C2870m.m3590a("003%hfikgn"));
                sb.append(C2870m.m3590a("003nJikgf"));
                sb.append(C2870m.m3590a("008Uhl,nHinkegfgnkmin"));
                sb.append(C2870m.m3590a("006fRfefefkVg-gl"));
                Provider provider = Security.getProvider(C2870m.m3590a("002]hlgf"));
                if (provider != null) {
                    cipher = Cipher.getInstance(sb.toString(), provider);
                } else {
                    cipher = Cipher.getInstance(sb.toString(), C2870m.m3590a("002_hlgf"));
                }
                Cipher cipher2 = cipher;
                cipher2.init(1, secretKeySpec);
                byte[] bArr2 = new byte[cipher2.getOutputSize(bytes.length)];
                cipher2.doFinal(bArr2, cipher2.update(bytes, 0, bytes.length, bArr2, 0));
                return new BigInteger(1, bArr2).toString(16);
            } catch (Throwable unused) {
                return "";
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [cn.fly.commons.cc.w$1] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* renamed from: a */
        private void m3435a(InputStream inputStream, ArrayList<C2854x> arrayList, C2850t c2850t) throws Throwable {
            long jCurrentTimeMillis;
            int i9;
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            a aVar;
            ByteArrayInputStream byteArrayInputStream;
            ByteArrayInputStream byteArrayInputStream2;
            if (inputStream.read() != 70) {
                inputStream.close();
                return;
            }
            ?? r12 = 0;
            dataInputStream = null;
            DataInputStream dataInputStream2 = null;
            dataInputStream = null;
            DataInputStream dataInputStream3 = null;
            r12 = 0;
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                i9 = inputStream.read();
                if (i9 == 1 || i9 == 2) {
                    inputStream = new GZIPInputStream(inputStream);
                }
                bufferedInputStream = new BufferedInputStream(inputStream, 4096);
                try {
                    dataInputStream = new DataInputStream(bufferedInputStream);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(null);
                int i10 = dataInputStream.readInt();
                for (int i11 = 0; i11 < i10; i11++) {
                    arrayList2.add(Integer.valueOf(dataInputStream.readInt()));
                }
                int i12 = dataInputStream.readInt();
                for (int i13 = 0; i13 < i12; i13++) {
                    arrayList2.add(Long.valueOf(dataInputStream.readLong()));
                }
                int i14 = dataInputStream.readInt();
                for (int i15 = 0; i15 < i14; i15++) {
                    arrayList2.add(Float.valueOf(dataInputStream.readFloat()));
                }
                int i16 = dataInputStream.readInt();
                for (int i17 = 0; i17 < i16; i17++) {
                    arrayList2.add(Double.valueOf(dataInputStream.readDouble()));
                }
                int i18 = dataInputStream.readInt();
                for (int i19 = 0; i19 < i18; i19++) {
                    arrayList2.add(Boolean.valueOf(dataInputStream.readBoolean()));
                }
                int i20 = dataInputStream.readInt();
                if (i9 == 2) {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    dataInputStream.readFully(bArr);
                    try {
                        byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                        try {
                            DataInputStream dataInputStream4 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(byteArrayInputStream2), 2048));
                            for (int i21 = 0; i21 < i20; i21++) {
                                try {
                                    arrayList2.add(dataInputStream4.readUTF());
                                } catch (Throwable th3) {
                                    th = th3;
                                    dataInputStream2 = dataInputStream4;
                                    if (dataInputStream2 != null) {
                                        dataInputStream2.close();
                                    } else if (byteArrayInputStream2 != null) {
                                        byteArrayInputStream2.close();
                                    }
                                    throw th;
                                }
                            }
                            dataInputStream4.close();
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        byteArrayInputStream2 = null;
                    }
                } else {
                    for (int i22 = 0; i22 < i20; i22++) {
                        arrayList2.add(dataInputStream.readUTF());
                    }
                }
                if (dataInputStream.readByte() == 15) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.f3270d.put("lc_t", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                    if (dataInputStream.readBoolean()) {
                        aVar = new b(arrayList2, dataInputStream, arrayList.size());
                    } else {
                        aVar = new a(arrayList2, dataInputStream, arrayList.size());
                    }
                    int i23 = dataInputStream.readInt();
                    boolean z9 = dataInputStream.readBoolean();
                    if (dataInputStream.readByte() == 25) {
                        for (int i24 = 0; i24 < i23; i24++) {
                            C2854x c2854x = new C2854x();
                            c2854x.f3273a = dataInputStream.readByte();
                            if (z9) {
                                aVar.mo3425a(c2854x);
                            }
                            c2854x.m3447a(aVar);
                            arrayList.add(c2854x);
                        }
                        if (dataInputStream.readByte() == 39) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            this.f3270d.put("lcmd_t", Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                            try {
                                byte[] bArr2 = new byte[dataInputStream.readInt()];
                                dataInputStream.readFully(bArr2);
                                if (i9 == 2) {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            DataInputStream dataInputStream5 = new DataInputStream(new GZIPInputStream(byteArrayInputStream));
                                            try {
                                                byte[] bArr3 = new byte[dataInputStream5.readInt()];
                                                dataInputStream5.readFully(bArr3);
                                                dataInputStream5.close();
                                                bArr2 = bArr3;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                dataInputStream3 = dataInputStream5;
                                                if (dataInputStream3 != null) {
                                                    dataInputStream3.close();
                                                } else if (byteArrayInputStream != null) {
                                                    byteArrayInputStream.close();
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        byteArrayInputStream = null;
                                    }
                                }
                                c2850t.m3412a(bArr2);
                                this.f3270d.put("mreg_t", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
                            } catch (Throwable unused) {
                            }
                            try {
                                dataInputStream.close();
                                return;
                            } catch (Throwable unused2) {
                                return;
                            }
                        }
                        throw new RuntimeException("data has offset in pos 3");
                    }
                    throw new RuntimeException("data has offset in pos 2");
                }
                throw new RuntimeException("data has offset in pos 1");
            } catch (Throwable th9) {
                th = th9;
                r12 = dataInputStream;
                inputStream = bufferedInputStream;
                try {
                    if (r12 != 0) {
                        r12.close();
                    } else {
                        inputStream.close();
                    }
                } catch (Throwable unused3) {
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static int m3420a() {
        return 70;
    }

    /* renamed from: a */
    public static c m3422a(String... strArr) {
        return m3421a((Object[]) strArr);
    }

    private C2853w() {
    }

    /* renamed from: a */
    public static c m3423a(byte[]... bArr) {
        return m3421a((Object[]) bArr);
    }

    /* renamed from: a */
    private static c m3421a(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        c cVar = new c(objArr[0]);
        for (int i9 = 1; i9 < objArr.length; i9++) {
            cVar.m3428a(objArr[i9]);
        }
        return cVar;
    }
}
