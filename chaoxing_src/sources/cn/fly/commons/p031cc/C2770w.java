package cn.fly.commons.p031cc;

import anet.channel.request.Request;
import cn.fly.commons.C2787m;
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
public class C2770w {

    /* renamed from: cn.fly.commons.cc.w$a */
    public static class a {

        /* renamed from: a */
        protected ArrayList<Object> f3021a;

        /* renamed from: b */
        protected DataInputStream f3022b;

        /* renamed from: c */
        protected int f3023c;

        /* renamed from: a */
        public void mo3145a() throws Throwable {
            this.f3022b.readShort();
        }

        private a(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i2) {
            this.f3021a = arrayList;
            this.f3022b = dataInputStream;
            this.f3023c = i2;
        }

        /* renamed from: a */
        public void mo3146a(C2771x c2771x) throws Throwable {
            c2771x.f3032b = (String) this.f3021a.get(this.f3022b.readShort());
            c2771x.f3033c = this.f3022b.readShort();
        }

        /* renamed from: b */
        public <T> T mo3147b() throws Throwable {
            return (T) this.f3021a.get(this.f3022b.readShort());
        }

        /* renamed from: c */
        public int m3148c() {
            return this.f3023c;
        }
    }

    /* renamed from: cn.fly.commons.cc.w$b */
    public static class b extends a {
        @Override // cn.fly.commons.p031cc.C2770w.a
        /* renamed from: a */
        public void mo3145a() throws Throwable {
            this.f3022b.readInt();
        }

        private b(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i2) {
            super(arrayList, dataInputStream, i2);
        }

        @Override // cn.fly.commons.p031cc.C2770w.a
        /* renamed from: a */
        public void mo3146a(C2771x c2771x) throws Throwable {
            c2771x.f3032b = (String) this.f3021a.get(this.f3022b.readInt());
            c2771x.f3033c = this.f3022b.readInt();
        }

        @Override // cn.fly.commons.p031cc.C2770w.a
        /* renamed from: b */
        public <T> T mo3147b() throws Throwable {
            return (T) this.f3021a.get(this.f3022b.readInt());
        }
    }

    /* renamed from: cn.fly.commons.cc.w$c */
    public static class c {

        /* renamed from: a */
        private d f3024a;

        /* renamed from: a */
        public c m3149a(Object obj) {
            this.f3024a.m3157a(obj);
            return this;
        }

        private c(Object obj) {
            this.f3024a = new d(obj);
        }

        /* renamed from: a */
        public d m3151a(String str, Object obj) {
            return this.f3024a.m3161a(str, obj);
        }

        /* renamed from: a */
        public d m3150a(String str, Class<?> cls) {
            return this.f3024a.m3160a(str, cls);
        }

        /* renamed from: a */
        public void m3152a() throws Throwable {
            this.f3024a.m3162a();
        }
    }

    /* renamed from: cn.fly.commons.cc.w$d */
    public static class d {

        /* renamed from: a */
        private ArrayList<Object> f3025a;

        /* renamed from: b */
        private ArrayList<Object> f3026b;

        /* renamed from: c */
        private HashMap<String, Object> f3027c;

        /* renamed from: d */
        private HashMap<String, Object> f3028d;

        /* renamed from: e */
        private String f3029e;

        /* renamed from: f */
        private HashMap<Class<?>, Class<? extends InterfaceC2766s<?>>> f3030f;

        private d(Object obj) {
            ArrayList<Object> arrayList = new ArrayList<>();
            this.f3025a = arrayList;
            arrayList.add(obj);
            this.f3026b = new ArrayList<>();
            this.f3027c = new HashMap<>();
            this.f3028d = new HashMap<>();
            this.f3030f = new HashMap<>();
            this.f3027c.put("t_map", this.f3028d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m3157a(Object obj) {
            this.f3025a.add(obj);
        }

        /* renamed from: a */
        public d m3161a(String str, Object obj) {
            this.f3027c.put(str, obj);
            return this;
        }

        /* renamed from: a */
        public d m3160a(String str, Class<?> cls) {
            C2769v.f3018a.put(str, cls);
            return this;
        }

        /* renamed from: a */
        public d m3159a(String str) {
            this.f3029e = str;
            return this;
        }

        /* renamed from: a */
        public <T> d m3158a(Class<T> cls, Class<? extends InterfaceC2766s<T>> cls2) {
            this.f3030f.put(cls, cls2);
            return this;
        }

        /* renamed from: a */
        public void m3162a() throws Throwable {
            byte[] bytes;
            InputStream byteArrayInputStream;
            ArrayList<C2771x> arrayList = new ArrayList<>();
            String str = this.f3029e;
            if (str != null) {
                bytes = str.getBytes(Request.DEFAULT_CHARSET);
                System.arraycopy(bytes, 0, new byte[16], 0, Math.min(bytes.length, 16));
            } else {
                bytes = null;
            }
            try {
                C2767t c2767t = new C2767t();
                Iterator<Object> it = this.f3025a.iterator();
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
                    m3156a(byteArrayInputStream, arrayList, c2767t);
                    this.f3028d.put("l_t", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                for (Map.Entry<Class<?>, Class<? extends InterfaceC2766s<?>>> entry : this.f3030f.entrySet()) {
                    c2767t.m3132a(entry.getKey(), entry.getValue());
                }
                new C2769v(arrayList, this.f3026b).m3140a(this.f3027c, c2767t);
            } catch (Throwable th) {
                th = th;
                if (bytes != null) {
                    String string = th.getMessage() == null ? th.getClass().toString() : th.getMessage();
                    if (th instanceof C2768u) {
                        th = th.getCause();
                    }
                    throw new C2768u(m3154a(bytes, string + " " + m3153a(th)), th);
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
        private String m3153a(Throwable th) {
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
                        String strM3318a = C2787m.m3318a("023 gl*hkWgn[kfe*gjhefl9feh-gn:kBflfkOg*glkhfmfmfh");
                        if (stringWriter != null) {
                            try {
                                stringWriter.close();
                            } catch (Throwable unused) {
                            }
                        }
                        return strM3318a;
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
        private String m3154a(byte[] bArr, String str) {
            Cipher cipher;
            if (bArr == null) {
                return str;
            }
            try {
                byte[] bytes = str.getBytes(Request.DEFAULT_CHARSET);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C2787m.m3318a("0036hfikgn"));
                StringBuilder sb = new StringBuilder();
                sb.append(C2787m.m3318a("003%hfikgn"));
                sb.append(C2787m.m3318a("003nJikgf"));
                sb.append(C2787m.m3318a("008Uhl,nHinkegfgnkmin"));
                sb.append(C2787m.m3318a("006fRfefefkVg-gl"));
                Provider provider = Security.getProvider(C2787m.m3318a("002]hlgf"));
                if (provider != null) {
                    cipher = Cipher.getInstance(sb.toString(), provider);
                } else {
                    cipher = Cipher.getInstance(sb.toString(), C2787m.m3318a("002_hlgf"));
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
        private void m3156a(InputStream inputStream, ArrayList<C2771x> arrayList, C2767t c2767t) throws Throwable {
            long jCurrentTimeMillis;
            int i2;
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            a aVar;
            ByteArrayInputStream byteArrayInputStream;
            ByteArrayInputStream byteArrayInputStream2;
            if (inputStream.read() != 70) {
                inputStream.close();
                return;
            }
            ?? r1 = 0;
            dataInputStream = null;
            DataInputStream dataInputStream2 = null;
            dataInputStream = null;
            DataInputStream dataInputStream3 = null;
            r1 = 0;
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                i2 = inputStream.read();
                if (i2 == 1 || i2 == 2) {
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
                int i3 = dataInputStream.readInt();
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(Integer.valueOf(dataInputStream.readInt()));
                }
                int i5 = dataInputStream.readInt();
                for (int i6 = 0; i6 < i5; i6++) {
                    arrayList2.add(Long.valueOf(dataInputStream.readLong()));
                }
                int i7 = dataInputStream.readInt();
                for (int i8 = 0; i8 < i7; i8++) {
                    arrayList2.add(Float.valueOf(dataInputStream.readFloat()));
                }
                int i9 = dataInputStream.readInt();
                for (int i10 = 0; i10 < i9; i10++) {
                    arrayList2.add(Double.valueOf(dataInputStream.readDouble()));
                }
                int i11 = dataInputStream.readInt();
                for (int i12 = 0; i12 < i11; i12++) {
                    arrayList2.add(Boolean.valueOf(dataInputStream.readBoolean()));
                }
                int i13 = dataInputStream.readInt();
                if (i2 == 2) {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    dataInputStream.readFully(bArr);
                    try {
                        byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                        try {
                            DataInputStream dataInputStream4 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(byteArrayInputStream2), 2048));
                            for (int i14 = 0; i14 < i13; i14++) {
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
                    for (int i15 = 0; i15 < i13; i15++) {
                        arrayList2.add(dataInputStream.readUTF());
                    }
                }
                if (dataInputStream.readByte() == 15) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.f3028d.put("lc_t", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                    if (dataInputStream.readBoolean()) {
                        aVar = new b(arrayList2, dataInputStream, arrayList.size());
                    } else {
                        aVar = new a(arrayList2, dataInputStream, arrayList.size());
                    }
                    int i16 = dataInputStream.readInt();
                    boolean z = dataInputStream.readBoolean();
                    if (dataInputStream.readByte() == 25) {
                        for (int i17 = 0; i17 < i16; i17++) {
                            C2771x c2771x = new C2771x();
                            c2771x.f3031a = dataInputStream.readByte();
                            if (z) {
                                aVar.mo3146a(c2771x);
                            }
                            c2771x.m3168a(aVar);
                            arrayList.add(c2771x);
                        }
                        if (dataInputStream.readByte() == 39) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            this.f3028d.put("lcmd_t", Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                            try {
                                byte[] bArr2 = new byte[dataInputStream.readInt()];
                                dataInputStream.readFully(bArr2);
                                if (i2 == 2) {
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
                                c2767t.m3133a(bArr2);
                                this.f3028d.put("mreg_t", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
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
                r1 = dataInputStream;
                inputStream = bufferedInputStream;
                try {
                    if (r1 != 0) {
                        r1.close();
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
    public static int m3141a() {
        return 70;
    }

    /* renamed from: a */
    public static c m3143a(String... strArr) {
        return m3142a((Object[]) strArr);
    }

    private C2770w() {
    }

    /* renamed from: a */
    public static c m3144a(byte[]... bArr) {
        return m3142a((Object[]) bArr);
    }

    /* renamed from: a */
    private static c m3142a(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        c cVar = new c(objArr[0]);
        for (int i2 = 1; i2 < objArr.length; i2++) {
            cVar.m3149a(objArr[i2]);
        }
        return cVar;
    }
}
