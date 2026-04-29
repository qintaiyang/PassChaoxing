package cn.fly.commons.p079cc;

import cn.fly.commons.C3386m;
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
public class C3369w {

    /* renamed from: cn.fly.commons.cc.w$a */
    public static class a {

        /* renamed from: a */
        protected ArrayList<Object> f4970a;

        /* renamed from: b */
        protected DataInputStream f4971b;

        /* renamed from: c */
        protected int f4972c;

        /* renamed from: a */
        public void mo6715a() throws Throwable {
            this.f4971b.readShort();
        }

        private a(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i11) {
            this.f4970a = arrayList;
            this.f4971b = dataInputStream;
            this.f4972c = i11;
        }

        /* renamed from: a */
        public void mo6716a(C3370x c3370x) throws Throwable {
            c3370x.f4981b = (String) this.f4970a.get(this.f4971b.readShort());
            c3370x.f4982c = this.f4971b.readShort();
        }

        /* renamed from: b */
        public <T> T mo6717b() throws Throwable {
            return (T) this.f4970a.get(this.f4971b.readShort());
        }

        /* renamed from: c */
        public int m6718c() {
            return this.f4972c;
        }
    }

    /* renamed from: cn.fly.commons.cc.w$b */
    public static class b extends a {
        @Override // cn.fly.commons.p079cc.C3369w.a
        /* renamed from: a */
        public void mo6715a() throws Throwable {
            this.f4971b.readInt();
        }

        private b(ArrayList<Object> arrayList, DataInputStream dataInputStream, int i11) {
            super(arrayList, dataInputStream, i11);
        }

        @Override // cn.fly.commons.p079cc.C3369w.a
        /* renamed from: a */
        public void mo6716a(C3370x c3370x) throws Throwable {
            c3370x.f4981b = (String) this.f4970a.get(this.f4971b.readInt());
            c3370x.f4982c = this.f4971b.readInt();
        }

        @Override // cn.fly.commons.p079cc.C3369w.a
        /* renamed from: b */
        public <T> T mo6717b() throws Throwable {
            return (T) this.f4970a.get(this.f4971b.readInt());
        }
    }

    /* renamed from: cn.fly.commons.cc.w$c */
    public static class c {

        /* renamed from: a */
        private d f4973a;

        /* renamed from: a */
        public c m6719a(Object obj) {
            this.f4973a.m6727a(obj);
            return this;
        }

        private c(Object obj) {
            this.f4973a = new d(obj);
        }

        /* renamed from: a */
        public d m6721a(String str, Object obj) {
            return this.f4973a.m6731a(str, obj);
        }

        /* renamed from: a */
        public d m6720a(String str, Class<?> cls) {
            return this.f4973a.m6730a(str, cls);
        }

        /* renamed from: a */
        public void m6722a() throws Throwable {
            this.f4973a.m6732a();
        }
    }

    /* renamed from: cn.fly.commons.cc.w$d */
    public static class d {

        /* renamed from: a */
        private ArrayList<Object> f4974a;

        /* renamed from: b */
        private ArrayList<Object> f4975b;

        /* renamed from: c */
        private HashMap<String, Object> f4976c;

        /* renamed from: d */
        private HashMap<String, Object> f4977d;

        /* renamed from: e */
        private String f4978e;

        /* renamed from: f */
        private HashMap<Class<?>, Class<? extends InterfaceC3365s<?>>> f4979f;

        private d(Object obj) {
            ArrayList<Object> arrayList = new ArrayList<>();
            this.f4974a = arrayList;
            arrayList.add(obj);
            this.f4975b = new ArrayList<>();
            this.f4976c = new HashMap<>();
            this.f4977d = new HashMap<>();
            this.f4979f = new HashMap<>();
            this.f4976c.put("t_map", this.f4977d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m6727a(Object obj) {
            this.f4974a.add(obj);
        }

        /* renamed from: a */
        public d m6731a(String str, Object obj) {
            this.f4976c.put(str, obj);
            return this;
        }

        /* renamed from: a */
        public d m6730a(String str, Class<?> cls) {
            C3368v.f4967a.put(str, cls);
            return this;
        }

        /* renamed from: a */
        public d m6729a(String str) {
            this.f4978e = str;
            return this;
        }

        /* renamed from: a */
        public <T> d m6728a(Class<T> cls, Class<? extends InterfaceC3365s<T>> cls2) {
            this.f4979f.put(cls, cls2);
            return this;
        }

        /* renamed from: a */
        public void m6732a() throws Throwable {
            byte[] bytes;
            InputStream byteArrayInputStream;
            ArrayList<C3370x> arrayList = new ArrayList<>();
            String str = this.f4978e;
            if (str != null) {
                bytes = str.getBytes("UTF-8");
                System.arraycopy(bytes, 0, new byte[16], 0, Math.min(bytes.length, 16));
            } else {
                bytes = null;
            }
            try {
                C3366t c3366t = new C3366t();
                Iterator<Object> it = this.f4974a.iterator();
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
                    m6726a(byteArrayInputStream, arrayList, c3366t);
                    this.f4977d.put("l_t", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                for (Map.Entry<Class<?>, Class<? extends InterfaceC3365s<?>>> entry : this.f4979f.entrySet()) {
                    c3366t.m6702a(entry.getKey(), entry.getValue());
                }
                new C3368v(arrayList, this.f4975b).m6710a(this.f4976c, c3366t);
            } catch (Throwable th2) {
                th = th2;
                if (bytes != null) {
                    String string = th.getMessage() == null ? th.getClass().toString() : th.getMessage();
                    if (th instanceof C3367u) {
                        th = th.getCause();
                    }
                    throw new C3367u(m6724a(bytes, string + " " + m6723a(th)), th);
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
        private String m6723a(Throwable th2) {
            String string;
            if (th2 == null) {
                return "";
            }
            Throwable cause = th2;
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
                } catch (Throwable th3) {
                    th = th3;
                }
                th = th3;
                try {
                    if (th instanceof OutOfMemoryError) {
                        String strM6881a = C3386m.m6881a("023 gl*hkWgn[kfe*gjhefl9feh-gn:kBflfkOg*glkhfmfmfh");
                        if (stringWriter != null) {
                            try {
                                stringWriter.close();
                            } catch (Throwable unused) {
                            }
                        }
                        return strM6881a;
                    }
                    String message = th.getMessage();
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return message;
                } catch (Throwable th4) {
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th4;
                }
            }
            return string;
        }

        /* renamed from: a */
        private String m6724a(byte[] bArr, String str) {
            Cipher cipher;
            if (bArr == null) {
                return str;
            }
            try {
                byte[] bytes = str.getBytes("UTF-8");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C3386m.m6881a("0036hfikgn"));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C3386m.m6881a("003%hfikgn"));
                sb2.append(C3386m.m6881a("003nJikgf"));
                sb2.append(C3386m.m6881a("008Uhl,nHinkegfgnkmin"));
                sb2.append(C3386m.m6881a("006fRfefefkVg-gl"));
                Provider provider = Security.getProvider(C3386m.m6881a("002]hlgf"));
                if (provider != null) {
                    cipher = Cipher.getInstance(sb2.toString(), provider);
                } else {
                    cipher = Cipher.getInstance(sb2.toString(), C3386m.m6881a("002_hlgf"));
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
        private void m6726a(InputStream inputStream, ArrayList<C3370x> arrayList, C3366t c3366t) throws Throwable {
            long jCurrentTimeMillis;
            int i11;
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
                i11 = inputStream.read();
                if (i11 == 1 || i11 == 2) {
                    inputStream = new GZIPInputStream(inputStream);
                }
                bufferedInputStream = new BufferedInputStream(inputStream, 4096);
                try {
                    dataInputStream = new DataInputStream(bufferedInputStream);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(null);
                int i12 = dataInputStream.readInt();
                for (int i13 = 0; i13 < i12; i13++) {
                    arrayList2.add(Integer.valueOf(dataInputStream.readInt()));
                }
                int i14 = dataInputStream.readInt();
                for (int i15 = 0; i15 < i14; i15++) {
                    arrayList2.add(Long.valueOf(dataInputStream.readLong()));
                }
                int i16 = dataInputStream.readInt();
                for (int i17 = 0; i17 < i16; i17++) {
                    arrayList2.add(Float.valueOf(dataInputStream.readFloat()));
                }
                int i18 = dataInputStream.readInt();
                for (int i19 = 0; i19 < i18; i19++) {
                    arrayList2.add(Double.valueOf(dataInputStream.readDouble()));
                }
                int i21 = dataInputStream.readInt();
                for (int i22 = 0; i22 < i21; i22++) {
                    arrayList2.add(Boolean.valueOf(dataInputStream.readBoolean()));
                }
                int i23 = dataInputStream.readInt();
                if (i11 == 2) {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    dataInputStream.readFully(bArr);
                    try {
                        byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                        try {
                            DataInputStream dataInputStream4 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(byteArrayInputStream2), 2048));
                            for (int i24 = 0; i24 < i23; i24++) {
                                try {
                                    arrayList2.add(dataInputStream4.readUTF());
                                } catch (Throwable th4) {
                                    th = th4;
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
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        byteArrayInputStream2 = null;
                    }
                } else {
                    for (int i25 = 0; i25 < i23; i25++) {
                        arrayList2.add(dataInputStream.readUTF());
                    }
                }
                if (dataInputStream.readByte() == 15) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.f4977d.put("lc_t", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                    if (dataInputStream.readBoolean()) {
                        aVar = new b(arrayList2, dataInputStream, arrayList.size());
                    } else {
                        aVar = new a(arrayList2, dataInputStream, arrayList.size());
                    }
                    int i26 = dataInputStream.readInt();
                    boolean z11 = dataInputStream.readBoolean();
                    if (dataInputStream.readByte() == 25) {
                        for (int i27 = 0; i27 < i26; i27++) {
                            C3370x c3370x = new C3370x();
                            c3370x.f4980a = dataInputStream.readByte();
                            if (z11) {
                                aVar.mo6716a(c3370x);
                            }
                            c3370x.m6738a(aVar);
                            arrayList.add(c3370x);
                        }
                        if (dataInputStream.readByte() == 39) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            this.f4977d.put("lcmd_t", Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                            try {
                                byte[] bArr2 = new byte[dataInputStream.readInt()];
                                dataInputStream.readFully(bArr2);
                                if (i11 == 2) {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            DataInputStream dataInputStream5 = new DataInputStream(new GZIPInputStream(byteArrayInputStream));
                                            try {
                                                byte[] bArr3 = new byte[dataInputStream5.readInt()];
                                                dataInputStream5.readFully(bArr3);
                                                dataInputStream5.close();
                                                bArr2 = bArr3;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                dataInputStream3 = dataInputStream5;
                                                if (dataInputStream3 != null) {
                                                    dataInputStream3.close();
                                                } else if (byteArrayInputStream != null) {
                                                    byteArrayInputStream.close();
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        byteArrayInputStream = null;
                                    }
                                }
                                c3366t.m6703a(bArr2);
                                this.f4977d.put("mreg_t", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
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
            } catch (Throwable th10) {
                th = th10;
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
    public static int m6711a() {
        return 70;
    }

    /* renamed from: a */
    public static c m6713a(String... strArr) {
        return m6712a((Object[]) strArr);
    }

    private C3369w() {
    }

    /* renamed from: a */
    public static c m6714a(byte[]... bArr) {
        return m6712a((Object[]) bArr);
    }

    /* renamed from: a */
    private static c m6712a(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        c cVar = new c(objArr[0]);
        for (int i11 = 1; i11 < objArr.length; i11++) {
            cVar.m6719a(objArr[i11]);
        }
        return cVar;
    }
}
