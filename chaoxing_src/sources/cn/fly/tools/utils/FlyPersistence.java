package cn.fly.tools.utils;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import cn.fly.commons.C3388o;
import cn.fly.commons.C3391r;
import cn.fly.commons.C3395v;
import cn.fly.commons.InterfaceC3394u;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.EverythingKeeper;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p929rq.C39598f;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FlyPersistence {

    /* renamed from: h */
    private static final int f5980h = Process.myPid();

    /* renamed from: i */
    private static volatile HashSet<String> f5981i = new HashSet<>();

    /* renamed from: a */
    private final C3492i f5982a;

    /* renamed from: b */
    private final ScheduledExecutorService f5983b;

    /* renamed from: c */
    private final Map<String, C3493j> f5984c = new HashMap();

    /* renamed from: d */
    private final ReentrantReadWriteLock f5985d;

    /* renamed from: e */
    private final ReentrantReadWriteLock.WriteLock f5986e;

    /* renamed from: f */
    private final ReentrantReadWriteLock.ReadLock f5987f;

    /* renamed from: g */
    private final C3489f f5988g;

    public static final class KVEntry<T> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -1538971823189206429L;
        private String key;
        private T value;

        public String getKey() {
            return this.key;
        }

        public T getValue() {
            return this.value;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setValue(T t11) {
            this.value = t11;
        }

        public KVEntry(String str, T t11) {
            this.key = str;
            this.value = t11;
        }
    }

    public static class NoValidDataException extends Exception {
        public NoValidDataException() {
            this(C3388o.m6899a("019+egdkifddOdg=didcifdcSdid'ifefdkdgAeXdc"));
        }

        public NoValidDataException(String str) {
            super(str);
        }
    }

    public static final class SerializableParcel<T extends Parcelable> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -2769878423373647357L;
        private Class<T> clazz;
        private byte[] data;

        private byte[] parcelable2Byte(Parcelable parcelable) {
            if (parcelable == null) {
                return new byte[0];
            }
            Parcel parcelObtain = Parcel.obtain();
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        }

        private T byte2Parcelable(byte[] bArr, Class<T> cls, T t11) {
            if (bArr != null && bArr.length != 0) {
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    return (T) ((Parcelable.Creator) cls.getDeclaredField(C3388o.m6899a("007Vedgjgifdfcghgj")).get(null)).createFromParcel(parcelObtain);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
            return t11;
        }

        private void setClazz(Class cls) {
            this.clazz = cls;
        }

        private void setData(byte[] bArr) {
            this.data = bArr;
        }

        public Class getClazz() {
            return this.clazz;
        }

        public byte[] getData() {
            return this.data;
        }

        public T getParcel(T t11) {
            return (T) byte2Parcelable(this.data, this.clazz, t11);
        }

        public SerializableParcel(Parcelable parcelable) {
            this.clazz = (Class<T>) parcelable.getClass();
            this.data = parcelable2Byte(parcelable);
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$a */
    public static final class C3484a<T> {

        /* renamed from: a */
        private String f5991a;

        /* renamed from: b */
        private T f5992b;

        /* renamed from: a */
        public T m8003a() {
            return this.f5992b;
        }

        /* renamed from: b */
        public HashMap<Byte, Object> m8004b() {
            HashMap<Byte, Object> map = new HashMap<>();
            map.put((byte) 0, this.f5991a);
            map.put((byte) 1, this.f5992b);
            return map;
        }

        public C3484a(String str, T t11) {
            this.f5991a = str;
            this.f5992b = t11;
        }

        /* renamed from: a */
        public static <T> C3484a<T> m8001a(HashMap<Byte, Object> map) {
            if (map != null) {
                return new C3484a<>((String) map.get((byte) 0), map.get((byte) 1));
            }
            return null;
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$b */
    public static final class C3485b<T extends Parcelable> {

        /* renamed from: a */
        private Class<T> f5993a;

        /* renamed from: b */
        private byte[] f5994b;

        public C3485b(Parcelable parcelable) {
            this.f5993a = (Class<T>) parcelable.getClass();
            this.f5994b = m8007b(parcelable);
        }

        /* renamed from: a */
        public Class m8009a() {
            return this.f5993a;
        }

        /* renamed from: b */
        public HashMap<Byte, Object> m8010b() {
            HashMap<Byte, Object> map = new HashMap<>();
            map.put((byte) 0, this.f5993a);
            map.put((byte) 1, this.f5994b);
            return map;
        }

        /* renamed from: a */
        public T m8008a(T t11) {
            return (T) m8005a(this.f5994b, this.f5993a, t11);
        }

        /* renamed from: a */
        public static <T extends Parcelable> C3485b<T> m8006a(HashMap<Byte, Object> map) {
            if (map != null) {
                return new C3485b<>((Class) map.get((byte) 0), (byte[]) map.get((byte) 1));
            }
            return null;
        }

        public C3485b(Class<T> cls, byte[] bArr) {
            this.f5993a = cls;
            this.f5994b = bArr;
        }

        /* renamed from: b */
        private byte[] m8007b(Parcelable parcelable) {
            if (parcelable == null) {
                return new byte[0];
            }
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelable.writeToParcel(parcelObtain, 0);
                return parcelObtain.marshall();
            } finally {
                parcelObtain.recycle();
            }
        }

        /* renamed from: a */
        private T m8005a(byte[] bArr, Class<T> cls, T t11) {
            if (bArr == null || bArr.length == 0) {
                return t11;
            }
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                Field declaredField = cls.getDeclaredField(C3388o.m6899a("007Nedgjgifdfcghgj"));
                declaredField.setAccessible(true);
                return cls.cast(((Parcelable.Creator) declaredField.get(null)).createFromParcel(parcelObtain));
            } catch (Throwable th2) {
                try {
                    FlyLog.getInstance().m7919d("Failed to convert bytes to Parcelable", th2);
                    return t11;
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$c */
    public static final class C3486c {

        /* renamed from: a */
        private long f5995a;

        /* renamed from: b */
        private Object f5996b;

        private C3486c(long j11, Object obj) {
            this.f5995a = j11;
            this.f5996b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m8012a() {
            long j11 = this.f5995a;
            return j11 != 0 && j11 <= System.currentTimeMillis();
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$e */
    public static class C3488e<T> {

        /* renamed from: a */
        private String f5998a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public T mo8014a(Object obj) {
            return obj;
        }

        /* renamed from: a */
        public String m8015a() {
            return this.f5998a;
        }

        public C3488e(String str) {
            this.f5998a = str;
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$f */
    public static final class C3489f {

        /* renamed from: a */
        private byte[] f5999a;

        /* renamed from: b */
        private final boolean f6000b;

        /* renamed from: b */
        private static Object m8021b(byte[] bArr) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th2;
            ObjectInputStream objectInputStream;
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        Object object = objectInputStream.readObject();
                        C3391r.m6924a(objectInputStream, byteArrayInputStream);
                        return object;
                    } catch (Throwable th3) {
                        th2 = th3;
                        C3391r.m6924a(objectInputStream, byteArrayInputStream);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    objectInputStream = null;
                }
            } catch (Throwable th5) {
                byteArrayInputStream = null;
                th2 = th5;
                objectInputStream = null;
            }
        }

        private C3489f(String str) {
            if (TextUtils.isEmpty(str)) {
                this.f6000b = false;
                return;
            }
            this.f6000b = true;
            try {
                this.f5999a = str.getBytes("utf-8");
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public Object m8018a(byte[] bArr, Object obj) {
            try {
                return m8017a(bArr);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return obj;
            }
        }

        /* renamed from: a */
        private Object m8017a(byte[] bArr) throws Throwable {
            if (bArr == null || bArr.length == 0) {
                return null;
            }
            if (this.f6000b) {
                if (bArr.length % 16 == 0) {
                    try {
                        return m8021b(Data.paddingDecode(this.f5999a, bArr));
                    } catch (Throwable unused) {
                        FlyPersistence.m7995d("decode fail ", "ENCIPER");
                        return m8021b(bArr);
                    }
                }
                return m8021b(bArr);
            }
            return m8021b(bArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public byte[] m8020a(Object obj) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            ObjectOutputStream objectOutputStream;
            if (obj != null) {
                ObjectOutputStream objectOutputStream2 = null;
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
                try {
                    objectOutputStream.writeObject(obj);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (!this.f6000b) {
                        C3391r.m6924a(objectOutputStream, byteArrayOutputStream);
                        return byteArray;
                    }
                    byte[] bArrAES128Encode = Data.AES128Encode(this.f5999a, byteArray);
                    C3391r.m6924a(objectOutputStream, byteArrayOutputStream);
                    return bArrAES128Encode;
                } catch (Throwable th4) {
                    th = th4;
                    objectOutputStream2 = objectOutputStream;
                    C3391r.m6924a(objectOutputStream2, byteArrayOutputStream);
                    throw th;
                }
            }
            return new byte[0];
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$g */
    public static final class C3490g {

        /* renamed from: a */
        private final byte[] f6001a;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C3490g.class != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.f6001a, ((C3490g) obj).f6001a);
        }

        public int hashCode() {
            return Arrays.hashCode(this.f6001a);
        }

        public C3490g(byte[] bArr) {
            this.f6001a = bArr;
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$h */
    public static final class C3491h {

        /* renamed from: a */
        private final int f6002a;

        /* renamed from: b */
        private volatile LinkedHashMap<C3490g, C3486c> f6003b;

        private C3491h(int i11) {
            this.f6002a = i11;
            this.f6003b = new LinkedHashMap<C3490g, C3486c>(i11, 0.75f, true) { // from class: cn.fly.tools.utils.FlyPersistence.h.1
                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry<C3490g, C3486c> entry) {
                    if (size() > C3491h.this.f6002a) {
                        return true;
                    }
                    return false;
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m8029b(C3490g c3490g) {
            this.f6003b.remove(c3490g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public C3486c m8022a(C3490g c3490g) {
            return this.f6003b.get(c3490g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m8025a(C3490g c3490g, C3486c c3486c) {
            this.f6003b.put(c3490g, c3486c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m8024a() {
            this.f6003b.clear();
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$i */
    public static class C3492i {

        /* renamed from: a */
        private final ReentrantReadWriteLock f6005a;

        /* renamed from: b */
        private final ReentrantReadWriteLock.WriteLock f6006b;

        /* renamed from: c */
        private final ReentrantReadWriteLock.ReadLock f6007c;

        /* renamed from: d */
        private File f6008d;

        /* renamed from: e */
        private volatile RandomAccessFile f6009e;

        /* renamed from: f */
        private volatile long f6010f;

        /* renamed from: g */
        private volatile LinkedList<a> f6011g;

        /* renamed from: h */
        private volatile HashMap<C3490g, a> f6012h;

        /* renamed from: i */
        private final Context f6013i;

        /* renamed from: j */
        private final String f6014j;

        /* renamed from: k */
        private final File f6015k;

        /* renamed from: l */
        private final C3489f f6016l;

        /* renamed from: m */
        private final C3491h f6017m;

        /* renamed from: cn.fly.tools.utils.FlyPersistence$i$a */
        public static class a implements Comparable<a> {

            /* renamed from: a */
            private int f6035a;

            /* renamed from: b */
            private byte f6036b;

            /* renamed from: c */
            private byte[] f6037c;

            /* renamed from: d */
            private long f6038d;

            /* renamed from: e */
            private long f6039e;

            /* renamed from: f */
            private long f6040f;

            /* renamed from: g */
            private long f6041g;

            /* renamed from: e */
            public boolean m8111e() {
                return m8110d() != 0 && m8110d() <= System.currentTimeMillis();
            }

            /* renamed from: f */
            public void m8112f() {
                this.f6036b = (byte) 1;
                this.f6037c = null;
                this.f6040f = -1L;
                this.f6038d = 0L;
                this.f6039e = 0L;
            }

            public a(int i11) {
                this.f6035a = i11;
                this.f6041g = (i11 * 41) + 1024;
            }

            /* renamed from: b */
            public long m8108b() {
                return this.f6038d;
            }

            /* renamed from: c */
            public long m8109c() {
                return this.f6039e;
            }

            /* renamed from: d */
            public long m8110d() {
                return this.f6040f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public void m8094b(long j11) {
                this.f6039e = j11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public void m8097c(long j11) {
                this.f6040f = j11;
            }

            /* renamed from: a */
            public long m8106a() {
                return this.f6041g;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m8087a(byte b11) {
                this.f6036b = b11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m8092a(byte[] bArr) {
                this.f6037c = bArr;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m8088a(long j11) {
                this.f6038d = j11;
            }

            /* renamed from: a */
            public void m8107a(byte b11, byte[] bArr, long j11, long j12) {
                this.f6036b = b11;
                this.f6037c = bArr;
                this.f6039e = j11;
                this.f6040f = j12;
            }

            @Override // java.lang.Comparable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compareTo(a aVar) {
                return Long.compare(m8108b(), aVar.m8108b());
            }
        }

        /* renamed from: d */
        private long m8058d(long j11) throws Throwable {
            try {
                this.f6009e.seek(j11 + 33);
                return this.f6009e.readLong();
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, m8077a());
                return 0L;
            }
        }

        /* renamed from: f */
        private void m8064f() {
            this.f6006b.lock();
            try {
                FlyPersistence.f5981i.add(this.f6014j);
                C3395v.m6950a(this.f6015k.getAbsolutePath(), true, 1500L, 50L, new InterfaceC3394u() { // from class: cn.fly.tools.utils.FlyPersistence.i.1
                    @Override // cn.fly.commons.InterfaceC3394u
                    /* renamed from: a */
                    public boolean mo6237a(FileLocker fileLocker) {
                        try {
                            if (C3492i.this.f6013i == null) {
                                return false;
                            }
                            C3492i.this.f6008d = new File(FlyPersistence.m7980a(C3492i.this.f6013i), C3492i.this.f6014j);
                            if (!C3492i.this.f6008d.getParentFile().exists()) {
                                C3492i.this.f6008d.getParentFile().mkdirs();
                            }
                            if (C3492i.this.f6008d.exists() && C3492i.this.f6008d.length() < 43008) {
                                FlyPersistence.m7993c("Del dirty, size: " + C3492i.this.f6008d.length() + ", min: 43008", C3492i.this.f6014j);
                                C3492i.this.f6008d.delete();
                            }
                            if (!C3492i.this.f6008d.exists()) {
                                C3492i.this.f6008d.createNewFile();
                                C3492i.this.f6009e = new RandomAccessFile(C3492i.this.f6008d, C3388o.m6899a("002Hdjfg"));
                                C3492i.this.m8049b(1024);
                                return false;
                            }
                            C3492i.this.f6009e = new RandomAccessFile(C3492i.this.f6008d, C3388o.m6899a("002Ydjfg"));
                            C3492i.this.m8071i();
                            FlyPersistence.m7995d("ava sz " + C3492i.this.f6011g.size() + " useds " + C3492i.this.f6012h.size(), C3492i.this.f6014j);
                            return false;
                        } catch (Throwable th2) {
                            FlyPersistence.m7989b(th2, C3492i.this.f6014j);
                            return false;
                        }
                    }
                });
            } finally {
                this.f6006b.unlock();
            }
        }

        /* renamed from: g */
        private void m8066g() throws Throwable {
            long jM8109c;
            FlyPersistence.m7995d(" [trim] try ", this.f6014j);
            long size = ((this.f6012h.size() + this.f6011g.size()) * 41) + 1024;
            long length = this.f6009e.length();
            double dM8109c = 0.0d;
            while (this.f6012h.values().iterator().hasNext()) {
                dM8109c += r4.next().m8109c();
            }
            long j11 = length - size;
            if (dM8109c / j11 <= 0.5d) {
                Iterator<a> it = m8069h().iterator();
                long j12 = size;
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.m8111e()) {
                        m8062e(next);
                    } else {
                        if (next.m8108b() == j12) {
                            jM8109c = next.m8109c();
                        } else if (next.m8108b() > j12) {
                            m8040a(next, j12);
                            jM8109c = next.m8109c();
                        }
                        j12 += jM8109c;
                    }
                }
                this.f6009e.setLength(j12);
                FlyPersistence.m7995d(" [trim] real over  before dataBlockSize " + j11 + " cur " + (j12 - size), this.f6014j);
            }
        }

        /* renamed from: h */
        private ArrayList<a> m8069h() {
            ArrayList<a> arrayList = new ArrayList<>(this.f6012h.values());
            Collections.sort(arrayList);
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public boolean m8071i() throws Throwable {
            boolean[] zArr = {false};
            long jM8075l = m8075l();
            if (jM8075l != this.f6010f) {
                this.f6006b.lock();
                try {
                    this.f6017m.m8024a();
                    this.f6010f = jM8075l;
                    this.f6011g = new LinkedList<>();
                    this.f6012h = new HashMap<>();
                    int iM8084c = m8084c();
                    for (int i11 = 0; i11 < iM8084c; i11++) {
                        a aVar = new a(i11);
                        if (m8082b(aVar) == 1) {
                            this.f6011g.add(aVar);
                        } else {
                            m8080a(aVar);
                            this.f6012h.put(new C3490g(aVar.f6037c), aVar);
                        }
                    }
                    FlyPersistence.m7995d("update lstt " + this.f6010f + " a " + this.f6011g.size() + " u " + this.f6012h.size(), this.f6014j);
                    zArr[0] = true;
                    this.f6006b.unlock();
                } catch (Throwable th2) {
                    this.f6006b.unlock();
                    throw th2;
                }
            }
            return zArr[0];
        }

        /* renamed from: j */
        private void m8073j() throws Throwable {
            int iM8084c = m8084c();
            int i11 = iM8084c + 1024;
            FlyPersistence.m7995d("[exp] old " + iM8084c + " new " + i11, this.f6014j);
            long j11 = (((long) i11) * 41) + 1024;
            if (((this.f6012h.size() + this.f6011g.size()) * 41) + 1024 < j11) {
                Iterator<a> it = m8069h().iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.m8108b() >= j11) {
                        break;
                    }
                    long jM8108b = next.m8108b() + next.m8109c();
                    if (next.m8111e()) {
                        m8062e(next);
                    } else {
                        m8040a(next, this.f6009e.length());
                    }
                    if (jM8108b >= j11) {
                        break;
                    }
                }
            }
            this.f6009e.seek(j11);
            for (int i12 = iM8084c - 1; i12 < i11; i12++) {
                a aVar = new a(i12);
                this.f6011g.add(aVar);
                m8079a(aVar.f6041g, (byte) 1);
            }
            FlyPersistence.m7995d("[exp] ovr", this.f6014j);
            m8078a(i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m8074k() throws Throwable {
            if (new Random().nextInt(10) < 1) {
                m8066g();
            }
            this.f6010f = System.currentTimeMillis();
            this.f6009e.seek(0L);
            this.f6009e.writeLong(this.f6010f);
        }

        /* renamed from: l */
        private long m8075l() throws Throwable {
            this.f6009e.seek(0L);
            return this.f6009e.readLong();
        }

        /* renamed from: e */
        public List<byte[]> m8086e() {
            this.f6006b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                C3395v.m6950a(this.f6015k.getAbsolutePath(), true, 1500L, 50L, new InterfaceC3394u() { // from class: cn.fly.tools.utils.FlyPersistence.i.5
                    @Override // cn.fly.commons.InterfaceC3394u
                    /* renamed from: a */
                    public boolean mo6237a(FileLocker fileLocker) {
                        try {
                            C3492i.this.m8071i();
                            if (C3492i.this.f6012h == null) {
                                return false;
                            }
                            Iterator it = C3492i.this.f6012h.values().iterator();
                            while (it.hasNext()) {
                                arrayList.add(C3492i.this.m8065f((a) it.next()));
                            }
                            return false;
                        } catch (Throwable th2) {
                            FlyPersistence.m7989b(th2, C3492i.this.m8077a());
                            return false;
                        }
                    }
                });
                return arrayList;
            } finally {
                this.f6006b.unlock();
            }
        }

        public C3492i(Context context, String str, C3489f c3489f) {
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.f6005a = reentrantReadWriteLock;
            this.f6006b = reentrantReadWriteLock.writeLock();
            this.f6007c = reentrantReadWriteLock.readLock();
            this.f6013i = context;
            this.f6014j = str;
            this.f6015k = C3395v.m6947a(C3395v.f5143h + str);
            this.f6016l = c3489f;
            this.f6017m = new C3491h(60);
            m8064f();
        }

        /* renamed from: c */
        private long m8053c(long j11) throws Throwable {
            try {
                this.f6009e.seek(j11 + 25);
                return this.f6009e.readLong();
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, m8077a());
                return -1L;
            }
        }

        /* renamed from: b */
        public ReentrantReadWriteLock.WriteLock m8083b() {
            return this.f6006b;
        }

        /* renamed from: b */
        private long m8046b(long j11) throws Throwable {
            try {
                this.f6009e.seek(j11 + 17);
                return this.f6009e.readLong();
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, m8077a());
                return -1L;
            }
        }

        /* renamed from: d */
        public boolean m8085d() {
            this.f6006b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                C3395v.m6950a(this.f6015k.getAbsolutePath(), true, 1500L, 50L, new InterfaceC3394u() { // from class: cn.fly.tools.utils.FlyPersistence.i.3
                    @Override // cn.fly.commons.InterfaceC3394u
                    /* renamed from: a */
                    public boolean mo6237a(FileLocker fileLocker) {
                        try {
                            for (a aVar : C3492i.this.f6012h.values()) {
                                C3492i.this.f6009e.seek(aVar.m8106a());
                                C3492i.this.f6009e.writeByte(1);
                                aVar.m8112f();
                            }
                            C3492i.this.f6011g.addAll(C3492i.this.f6012h.values());
                            C3492i.this.f6012h.clear();
                            C3492i.this.f6009e.setLength((C3492i.this.f6011g.size() * 41) + 1024);
                            zArr[0] = true;
                            C3492i.this.m8074k();
                            FlyPersistence.m7995d("Clear done, new size: ", C3492i.this.f6014j);
                        } catch (Throwable th2) {
                            FlyPersistence.m7989b(th2, C3492i.this.f6014j);
                        }
                        return false;
                    }
                });
                this.f6006b.unlock();
                return zArr[0];
            } catch (Throwable th2) {
                this.f6006b.unlock();
                throw th2;
            }
        }

        /* renamed from: c */
        public int m8084c() {
            try {
                this.f6009e.seek(8L);
                return this.f6009e.readInt();
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, this.f6014j);
                return 0;
            }
        }

        /* renamed from: e */
        private void m8062e(a aVar) throws Throwable {
            this.f6012h.remove(new C3490g(aVar.f6037c));
            this.f6009e.seek(aVar.m8106a());
            this.f6009e.writeByte(1);
            this.f6011g.add(aVar);
            aVar.m8112f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public byte[] m8065f(a aVar) throws Throwable {
            this.f6009e.seek(aVar.m8108b());
            byte[] bArr = new byte[(int) aVar.f6039e];
            this.f6009e.readFully(bArr);
            return bArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m8049b(int i11) throws Throwable {
            this.f6011g = new LinkedList<>();
            this.f6012h = new HashMap<>();
            m8038a(0, i11);
            m8078a(i11);
            this.f6010f = System.currentTimeMillis();
            this.f6009e.seek(0L);
            this.f6009e.writeLong(this.f6010f);
            FlyPersistence.m7995d("new a " + this.f6011g.size() + " u " + this.f6012h.size(), this.f6014j);
        }

        /* renamed from: c */
        private void m8055c(int i11) {
            if (i11 >= 0) {
                int iM8084c = m8084c();
                if (i11 >= iM8084c) {
                    throw new IndexOutOfBoundsException(m8048b(i11, iM8084c));
                }
            } else {
                throw new IllegalArgumentException("index : " + i11);
            }
        }

        /* renamed from: a */
        public String m8077a() {
            return this.f6014j;
        }

        /* renamed from: a */
        public void m8080a(a aVar) {
            try {
                m8055c(aVar.f6035a);
                this.f6009e.seek(aVar.m8106a());
                aVar.m8087a(this.f6009e.readByte());
                aVar.m8092a(m8045a(aVar.f6041g));
                aVar.m8088a(m8046b(aVar.f6041g));
                aVar.m8094b(m8053c(aVar.f6041g));
                aVar.m8097c(m8058d(aVar.f6041g));
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, this.f6014j);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public boolean m8056c(a aVar) {
            try {
                byte[] bArr = new byte[41];
                bArr[0] = 0;
                System.arraycopy(aVar.f6037c, 0, bArr, 1, 16);
                m8039a(aVar.f6038d, bArr, 17);
                m8039a(aVar.f6039e, bArr, 25);
                m8039a(aVar.f6040f, bArr, 33);
                this.f6009e.seek(aVar.f6041g);
                this.f6009e.write(bArr);
                return true;
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, this.f6014j);
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m8059d(a aVar) throws Throwable {
            this.f6006b.lock();
            try {
                m8062e(aVar);
                m8074k();
            } finally {
                this.f6006b.unlock();
            }
        }

        /* renamed from: b */
        public byte m8082b(a aVar) throws Throwable {
            try {
                this.f6009e.seek(aVar.f6041g);
                return this.f6009e.readByte();
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, this.f6014j);
                return (byte) 0;
            }
        }

        /* renamed from: a */
        private byte[] m8045a(long j11) throws Throwable {
            byte[] bArr = new byte[16];
            this.f6009e.seek(j11 + 1);
            this.f6009e.read(bArr, 0, 16);
            return bArr;
        }

        /* renamed from: b */
        private String m8048b(int i11, int i12) {
            return "Index: " + i11 + ", Size: " + i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public boolean m8050b(C3490g c3490g) {
            try {
                m8071i();
                a aVar = this.f6012h.get(c3490g);
                if (aVar != null) {
                    m8059d(aVar);
                }
                this.f6017m.m8029b(c3490g);
                return true;
            } catch (Throwable th2) {
                FlyPersistence.m7989b(th2, m8077a());
                return false;
            }
        }

        /* renamed from: a */
        private void m8040a(a aVar, long j11) throws Throwable {
            byte[] bArr = new byte[(int) aVar.f6039e];
            this.f6009e.seek(aVar.f6038d);
            this.f6009e.readFully(bArr);
            this.f6009e.seek(j11);
            this.f6009e.write(bArr);
            this.f6009e.seek(aVar.f6041g + 17);
            this.f6009e.writeLong(j11);
            aVar.m8088a(j11);
            this.f6012h.put(new C3490g(aVar.f6037c), aVar);
        }

        /* renamed from: a */
        public void m8078a(int i11) {
            if (i11 > 0) {
                try {
                    this.f6009e.seek(8L);
                    this.f6009e.writeInt(i11);
                    return;
                } catch (Throwable th2) {
                    try {
                        FlyPersistence.m7989b(th2, this.f6014j);
                        return;
                    } catch (Throwable th3) {
                        FlyPersistence.m7989b(th3, this.f6014j);
                        return;
                    }
                }
            }
            throw new IllegalArgumentException("indexNum : " + i11);
        }

        /* renamed from: a */
        private void m8038a(int i11, int i12) {
            while (i11 < i12) {
                a aVar = new a(i11);
                this.f6011g.add(aVar);
                m8079a(aVar.f6041g, (byte) 1);
                i11++;
            }
        }

        /* renamed from: a */
        public void m8079a(long j11, byte b11) {
            try {
                this.f6009e.seek(j11);
                this.f6009e.writeByte(b11);
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m8041a(a aVar, C3493j c3493j) throws Throwable {
            FileOutputStream fileOutputStream;
            byte[] bArrM8020a = this.f6016l.m8020a(new C3484a(c3493j.m8121a(), c3493j.mo8123c()).m8004b());
            long length = this.f6009e.length();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream(this.f6009e.getFD());
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                    try {
                        this.f6009e.seek(length);
                        bufferedOutputStream2.write(bArrM8020a);
                        bufferedOutputStream2.flush();
                        fileOutputStream.getFD().sync();
                        C3391r.m6924a(bufferedOutputStream2, fileOutputStream);
                        aVar.m8107a((byte) 0, c3493j.f6045d, bArrM8020a.length, c3493j.f6044c);
                        aVar.f6038d = length;
                        m8056c(aVar);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = bufferedOutputStream2;
                        C3391r.m6924a(bufferedOutputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public a m8031a(C3490g c3490g) throws Throwable {
            a aVar = this.f6012h.get(c3490g);
            if (aVar != null) {
                return aVar;
            }
            if (this.f6011g.isEmpty()) {
                m8073j();
            }
            a aVarRemoveFirst = this.f6011g.removeFirst();
            aVarRemoveFirst.m8087a((byte) 0);
            this.f6012h.put(c3490g, aVarRemoveFirst);
            return aVarRemoveFirst;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public List<C3493j> m8037a(final List<C3493j> list) {
            this.f6006b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                C3395v.m6950a(this.f6015k.getAbsolutePath(), true, C23470c.f86893b, 50L, new InterfaceC3394u() { // from class: cn.fly.tools.utils.FlyPersistence.i.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // cn.fly.commons.InterfaceC3394u
                    /* renamed from: a */
                    public boolean mo6237a(FileLocker fileLocker) {
                        long j11;
                        ThreadFactoryC34831 threadFactoryC34831;
                        FileOutputStream fileOutputStream;
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C3492i.this.m8071i();
                            if (list.size() > 1) {
                                LinkedList linkedList = new LinkedList();
                                int size = list.size();
                                byte[][] bArr = new byte[size][];
                                int size2 = list.size();
                                int i11 = 0;
                                while (true) {
                                    threadFactoryC34831 = null;
                                    if (i11 >= size2) {
                                        break;
                                    }
                                    C3493j c3493j = (C3493j) list.get(i11);
                                    C3490g c3490g = new C3490g(c3493j.f6045d);
                                    byte[] bArrM8020a = C3492i.this.f6016l.m8020a(new C3484a(c3493j.m8121a(), c3493j.mo8123c()).m8004b());
                                    a aVarM8031a = C3492i.this.m8031a(c3490g);
                                    aVarM8031a.m8107a((byte) 0, c3493j.f6045d, bArrM8020a.length, c3493j.f6044c);
                                    LinkedList linkedList2 = linkedList;
                                    C3492i.this.f6017m.m8025a(new C3490g(c3493j.m8120f()), new C3486c(c3493j.f6044c, c3493j.f6043b));
                                    linkedList2.add(aVarM8031a);
                                    bArr[i11] = bArrM8020a;
                                    i11++;
                                    linkedList = linkedList2;
                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                }
                                j11 = jCurrentTimeMillis;
                                LinkedList linkedList3 = linkedList;
                                long length = C3492i.this.f6009e.length();
                                try {
                                    fileOutputStream = new FileOutputStream(C3492i.this.f6009e.getFD());
                                    try {
                                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                        try {
                                            C3492i.this.f6009e.seek(C3492i.this.f6009e.length());
                                            for (int i12 = 0; i12 < size; i12++) {
                                                byte[] bArr2 = bArr[i12];
                                                bufferedOutputStream.write(bArr2, 0, bArr2.length);
                                            }
                                            bufferedOutputStream.flush();
                                            fileOutputStream.getFD().sync();
                                            C3391r.m6924a(bufferedOutputStream, fileOutputStream);
                                            for (int i13 = 0; i13 < size2; i13++) {
                                                a aVar = (a) linkedList3.get(i13);
                                                aVar.f6038d = length;
                                                if (C3492i.this.m8056c(aVar)) {
                                                    length += bArr[i13].length;
                                                } else {
                                                    C3492i.this.m8059d(aVar);
                                                    arrayList.add(list.get(i13));
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            threadFactoryC34831 = bufferedOutputStream;
                                            try {
                                                FlyPersistence.m7989b(th, C3492i.this.f6014j);
                                                FlyPersistence.m7993c("sta err sz " + list.size(), C3492i.this.f6014j);
                                                Iterator it = linkedList3.iterator();
                                                while (it.hasNext()) {
                                                    a aVar2 = (a) it.next();
                                                    if (aVar2.f6036b == 0) {
                                                        C3492i.this.m8059d(aVar2);
                                                    }
                                                }
                                                arrayList.addAll(list);
                                                C3391r.m6924a(threadFactoryC34831, fileOutputStream);
                                                linkedList3.clear();
                                                C3492i.this.m8074k();
                                                FlyPersistence.m7995d(" all cost " + (System.currentTimeMillis() - j11) + " size " + list.size(), C3492i.this.f6014j);
                                                return false;
                                            } finally {
                                                C3391r.m6924a(threadFactoryC34831, fileOutputStream);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileOutputStream = null;
                                }
                                linkedList3.clear();
                            } else {
                                j11 = jCurrentTimeMillis;
                                C3493j c3493j2 = (C3493j) list.get(0);
                                a aVarM8031a2 = C3492i.this.m8031a(new C3490g(c3493j2.f6045d));
                                try {
                                    C3492i.this.m8041a(aVarM8031a2, c3493j2);
                                } catch (Throwable th5) {
                                    FlyPersistence.m7995d("set fail " + th5, C3492i.this.f6014j);
                                    C3492i.this.m8059d(aVarM8031a2);
                                    arrayList.add(c3493j2);
                                }
                            }
                            C3492i.this.m8074k();
                            FlyPersistence.m7995d(" all cost " + (System.currentTimeMillis() - j11) + " size " + list.size(), C3492i.this.f6014j);
                            return false;
                        } catch (Throwable th6) {
                            FlyPersistence.m7989b(th6, C3492i.this.f6014j);
                            return false;
                        }
                    }
                });
                return arrayList;
            } finally {
                this.f6006b.unlock();
            }
        }

        /* renamed from: a */
        private void m8039a(long j11, byte[] bArr, int i11) {
            for (int i12 = i11 + 7; i12 >= i11; i12--) {
                bArr[i12] = (byte) (255 & j11);
                j11 >>= 8;
            }
        }

        /* renamed from: a */
        public <T> T m8076a(final C3490g c3490g, C3488e<T> c3488e) throws Throwable {
            C3484a c3484aM8001a;
            final byte[][] bArr = new byte[1][];
            final long[] jArr = new long[1];
            final int[] iArr = new int[1];
            final Object[] objArr = new Object[1];
            this.f6006b.lock();
            try {
                C3395v.m6950a(this.f6015k.getAbsolutePath(), true, 1500L, 50L, new InterfaceC3394u() { // from class: cn.fly.tools.utils.FlyPersistence.i.4
                    @Override // cn.fly.commons.InterfaceC3394u
                    /* renamed from: a */
                    public boolean mo6237a(FileLocker fileLocker) {
                        C3486c c3486cM8022a;
                        try {
                            if (!C3492i.this.m8071i() && (c3486cM8022a = C3492i.this.f6017m.m8022a(c3490g)) != null && c3486cM8022a.f5996b != null) {
                                if (c3486cM8022a.m8012a()) {
                                    C3492i.this.m8081a(c3490g, false);
                                    iArr[0] = 2;
                                } else {
                                    iArr[0] = 4;
                                    objArr[0] = c3486cM8022a.f5996b;
                                }
                            }
                            a aVar = (a) C3492i.this.f6012h.get(c3490g);
                            if (aVar == null) {
                                iArr[0] = 1;
                            } else if (aVar.m8111e()) {
                                C3492i.this.m8059d(aVar);
                                iArr[0] = 2;
                            } else {
                                jArr[0] = aVar.f6040f;
                                bArr[0] = C3492i.this.m8065f(aVar);
                                iArr[0] = 3;
                            }
                        } catch (Throwable th2) {
                            FlyPersistence.m7989b(th2, C3492i.this.f6014j);
                        }
                        return false;
                    }
                });
                this.f6006b.unlock();
                int i11 = iArr[0];
                if (i11 == 4) {
                    return (T) objArr[0];
                }
                if (i11 == 3) {
                    Object objM8018a = this.f6016l.m8018a(bArr[0], (Object) null);
                    if (objM8018a instanceof KVEntry) {
                        KVEntry kVEntry = (KVEntry) objM8018a;
                        c3484aM8001a = new C3484a(kVEntry.getKey(), kVEntry.getValue());
                    } else {
                        c3484aM8001a = C3484a.m8001a((HashMap<Byte, Object>) objM8018a);
                    }
                    if (c3484aM8001a != null) {
                        T tMo8014a = c3488e.mo8014a(c3484aM8001a.m8003a());
                        this.f6017m.m8025a(c3490g, new C3486c(jArr[0], tMo8014a));
                        return tMo8014a;
                    }
                    throw new NoValidDataException();
                }
                throw new NoValidDataException();
            } catch (Throwable th2) {
                this.f6006b.unlock();
                throw th2;
            }
        }

        /* renamed from: a */
        public boolean m8081a(final C3490g c3490g, boolean z11) {
            this.f6006b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                if (z11) {
                    C3395v.m6950a(this.f6015k.getAbsolutePath(), true, 1500L, 50L, new InterfaceC3394u() { // from class: cn.fly.tools.utils.FlyPersistence.i.6
                        @Override // cn.fly.commons.InterfaceC3394u
                        /* renamed from: a */
                        public boolean mo6237a(FileLocker fileLocker) {
                            zArr[0] = C3492i.this.m8050b(c3490g);
                            return false;
                        }
                    });
                } else {
                    zArr[0] = m8050b(c3490g);
                }
                this.f6006b.unlock();
                return zArr[0];
            } catch (Throwable th2) {
                this.f6006b.unlock();
                throw th2;
            }
        }
    }

    /* renamed from: cn.fly.tools.utils.FlyPersistence$j */
    public static class C3493j {

        /* renamed from: a */
        private String f6042a;

        /* renamed from: b */
        private Object f6043b;

        /* renamed from: c */
        private long f6044c;

        /* renamed from: d */
        private byte[] f6045d;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public byte[] m8120f() {
            return this.f6045d;
        }

        /* renamed from: b */
        public Object m8122b() {
            return this.f6043b;
        }

        /* renamed from: c */
        public Object mo8123c() {
            return this.f6043b;
        }

        /* renamed from: d */
        public long m8124d() {
            return this.f6044c;
        }

        /* renamed from: e */
        public boolean m8125e() {
            return m8124d() != 0 && m8124d() <= System.currentTimeMillis();
        }

        public C3493j(String str, Object obj, long j11) {
            this.f6042a = str;
            this.f6043b = obj;
            this.f6044c = j11;
        }

        /* renamed from: a */
        public String m8121a() {
            return this.f6042a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m8115a(byte[] bArr) {
            this.f6045d = bArr;
        }
    }

    @NBSInstrumented
    /* renamed from: cn.fly.tools.utils.FlyPersistence$d */
    public class RunnableC3487d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC3487d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00aa A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #11 {all -> 0x00dd, blocks: (B:33:0x009a, B:35:0x00aa, B:43:0x00d3, B:46:0x00df, B:47:0x00eb, B:36:0x00b3, B:37:0x00b7, B:39:0x00bd), top: B:94:0x009a, outer: #6, inners: #1 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            ScheduledExecutorService scheduledExecutorService;
            TimeUnit timeUnit;
            ArrayList arrayList;
            Throwable th2;
            List<C3493j> listM8037a;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                try {
                    FlyPersistence.this.f5986e.lock();
                    ArrayList arrayList2 = null;
                    try {
                        if (!FlyPersistence.this.f5984c.isEmpty()) {
                            arrayList = new ArrayList(FlyPersistence.this.f5984c.values());
                            try {
                                FlyPersistence.this.f5984c.clear();
                                if (!arrayList.isEmpty()) {
                                    FlyPersistence.this.f5982a.m8083b().lock();
                                }
                                arrayList2 = arrayList;
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    FlyPersistence.m7989b(th2, FlyPersistence.this.f5982a.f6014j);
                                    try {
                                        FlyPersistence.this.f5986e.unlock();
                                    } catch (Throwable th4) {
                                        FlyPersistence.m7989b(th4, FlyPersistence.this.f5982a.f6014j);
                                    }
                                    arrayList2 = arrayList;
                                    if (arrayList2 != null) {
                                        try {
                                            listM8037a = FlyPersistence.this.f5982a.m8037a(arrayList2);
                                            if (!listM8037a.isEmpty()) {
                                            }
                                            FlyPersistence.this.f5982a.m8083b().unlock();
                                        } catch (Throwable th5) {
                                            FlyPersistence.this.f5982a.m8083b().unlock();
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            throw th5;
                                        }
                                    }
                                    scheduledExecutorService = FlyPersistence.this.f5983b;
                                    timeUnit = TimeUnit.MILLISECONDS;
                                    scheduledExecutorService.schedule(this, 3000L, timeUnit);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                } finally {
                                }
                            }
                        }
                        try {
                            FlyPersistence.this.f5986e.unlock();
                        } catch (Throwable th6) {
                            FlyPersistence.m7989b(th6, FlyPersistence.this.f5982a.f6014j);
                        }
                    } catch (Throwable th7) {
                        arrayList = null;
                        th2 = th7;
                    }
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        listM8037a = FlyPersistence.this.f5982a.m8037a(arrayList2);
                        if (!listM8037a.isEmpty()) {
                            FlyPersistence.this.f5986e.lock();
                            try {
                                for (C3493j c3493j : listM8037a) {
                                    FlyPersistence.this.f5984c.put(c3493j.f6042a, c3493j);
                                }
                                FlyPersistence.this.f5986e.unlock();
                            } catch (Throwable th8) {
                                FlyPersistence.this.f5986e.unlock();
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th8;
                            }
                        }
                        FlyPersistence.this.f5982a.m8083b().unlock();
                    }
                    scheduledExecutorService = FlyPersistence.this.f5983b;
                    timeUnit = TimeUnit.MILLISECONDS;
                } catch (Throwable th9) {
                    FlyPersistence.m7989b(th9, FlyPersistence.this.f5982a.f6014j);
                }
            } catch (Throwable th10) {
                try {
                    FlyPersistence.m7989b(th10, FlyPersistence.this.f5982a.f6014j);
                    scheduledExecutorService = FlyPersistence.this.f5983b;
                    timeUnit = TimeUnit.MILLISECONDS;
                } catch (Throwable th11) {
                    try {
                        FlyPersistence.this.f5983b.schedule(this, 3000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th12) {
                        FlyPersistence.m7989b(th12, FlyPersistence.this.f5982a.f6014j);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th11;
                }
            }
            scheduledExecutorService.schedule(this, 3000L, timeUnit);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m7995d(String str, String str2) {
        m7983a(str, false, str2);
    }

    public FlyPersistence(Context context, final String str, String str2) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f5985d = reentrantReadWriteLock;
        this.f5986e = reentrantReadWriteLock.writeLock();
        this.f5987f = reentrantReadWriteLock.readLock();
        C3489f c3489f = new C3489f(str2);
        this.f5988g = c3489f;
        this.f5982a = new C3492i(context, str, c3489f);
        if (str != null && str.startsWith(C3734b.f7400h) && str.length() > 1) {
            str = str.substring(1);
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: cn.fly.tools.utils.FlyPersistence.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "M-PL-MP-" + str);
            }
        });
        this.f5983b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new RunnableC3487d(), 3000L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: b */
    public static boolean m7990b(Context context, String str) {
        String str2;
        boolean zDelete;
        if (!f5981i.contains(str)) {
            File file = new File(m7980a(context), str);
            if (file.exists()) {
                zDelete = file.delete();
                str2 = zDelete ? "succ" : "fail";
            } else {
                zDelete = true;
                str2 = "not exist";
            }
        } else {
            str2 = "oped";
            zDelete = false;
        }
        FlyLog.getInstance().m7919d("[CKCMP] try del mpf '" + str + "': " + str2, new Object[0]);
        return zDelete;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m7993c(String str, String str2) {
        m7983a(str, true, str2);
    }

    /* renamed from: a */
    public static boolean m7986a(Context context, String str) {
        File file = new File(m7980a(context), str);
        return file.exists() && file.length() > 0;
    }

    /* renamed from: a */
    public static File m7980a(Context context) {
        return new File(context.getFilesDir(), C3388o.m6899a("004>gl5fKdjfi"));
    }

    /* renamed from: a */
    public void m7997a(C3493j c3493j) {
        if (c3493j != null) {
            String strM8121a = c3493j.m8121a();
            long jM8124d = c3493j.m8124d();
            if (!TextUtils.isEmpty(strM8121a) && jM8124d >= 0) {
                c3493j.m8115a(Data.rawMD5(strM8121a));
                this.f5986e.lock();
                try {
                    this.f5984c.put(strM8121a, c3493j);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Key: " + strM8121a + ", expAt: " + jM8124d);
        }
        throw new IllegalArgumentException("dataEntry is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.os.Parcelable[]] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.Map] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, Object> m8000b() {
        List<byte[]> listM8086e;
        C3484a c3484aM8001a;
        Parcelable parcelableM8008a;
        ?? map;
        ?? arrayList;
        HashMap map2 = new HashMap();
        this.f5987f.lock();
        try {
            if (!this.f5984c.isEmpty()) {
                Iterator<Map.Entry<String, C3493j>> it = this.f5984c.entrySet().iterator();
                while (it.hasNext()) {
                    C3493j value = it.next().getValue();
                    if (!value.m8125e()) {
                        map2.put(value.m8121a(), value.m8122b());
                    }
                }
            }
        } finally {
            try {
                HashMap<String, Object> map3 = new HashMap<>();
                HashMap map4 = new HashMap();
                listM8086e = this.f5982a.m8086e();
                if (listM8086e.size() > 0) {
                }
                map3.putAll(map4);
                map3.putAll(map2);
                m7995d("GetA done: " + map3.size(), this.f5982a.f6014j);
                return map3;
            } finally {
            }
        }
        HashMap<String, Object> map32 = new HashMap<>();
        HashMap map42 = new HashMap();
        listM8086e = this.f5982a.m8086e();
        if (listM8086e.size() > 0) {
            Iterator<byte[]> it2 = listM8086e.iterator();
            while (it2.hasNext()) {
                Object objM8018a = this.f5988g.m8018a(it2.next(), (Object) null);
                if (objM8018a instanceof KVEntry) {
                    KVEntry kVEntry = (KVEntry) objM8018a;
                    c3484aM8001a = new C3484a(kVEntry.getKey(), kVEntry.getValue());
                } else {
                    c3484aM8001a = C3484a.m8001a((HashMap<Byte, Object>) objM8018a);
                }
                Object objM8003a = c3484aM8001a.m8003a();
                if (objM8003a != null) {
                    try {
                        parcelableM8008a = ((C3485b) objM8003a).m8008a((C3485b) null);
                    } catch (Throwable unused) {
                    }
                } else {
                    parcelableM8008a = null;
                }
                if (objM8003a != null && parcelableM8008a == null) {
                    try {
                        C3485b[] c3485bArr = (C3485b[]) objM8003a;
                        if (c3485bArr.length > 0) {
                            ?? r102 = (Parcelable[]) Array.newInstance((Class<?>) c3485bArr[0].m8009a(), c3485bArr.length);
                            for (int i11 = 0; i11 < r102.length; i11++) {
                                r102[i11] = c3485bArr[i11].m8008a((C3485b) null);
                            }
                            parcelableM8008a = r102;
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (objM8003a != null && parcelableM8008a == null) {
                    try {
                        List list = (List) objM8003a;
                        if (!list.isEmpty()) {
                            if (!(list instanceof ArrayList) && (list instanceof LinkedList)) {
                                arrayList = new LinkedList();
                            } else {
                                arrayList = new ArrayList();
                            }
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((C3485b) it3.next()).m8008a((C3485b) null));
                            }
                            parcelableM8008a = arrayList;
                        }
                    } catch (Throwable unused3) {
                    }
                }
                if (objM8003a != null && parcelableM8008a == null) {
                    try {
                        Map map5 = (Map) objM8003a;
                        if (!map5.isEmpty()) {
                            if (map5 instanceof HashMap) {
                                map = new HashMap();
                            } else if (map5 instanceof Hashtable) {
                                map = new Hashtable();
                            } else if (map5 instanceof TreeMap) {
                                map = new TreeMap();
                            } else {
                                map = new HashMap();
                            }
                            for (Map.Entry entry : map5.entrySet()) {
                                map.put(entry.getKey(), ((C3485b) entry.getValue()).m8008a((C3485b) null));
                            }
                            parcelableM8008a = map;
                        }
                    } catch (Throwable unused4) {
                    }
                }
                if (parcelableM8008a != null) {
                    objM8003a = parcelableM8008a;
                }
                map42.put(c3484aM8001a.f5991a, objM8003a);
            }
        }
        map32.putAll(map42);
        map32.putAll(map2);
        m7995d("GetA done: " + map32.size(), this.f5982a.f6014j);
        return map32;
    }

    /* renamed from: a */
    public boolean m7999a(String str) {
        if (!TextUtils.isEmpty(str)) {
            byte[] bArrRawMD5 = Data.rawMD5(str);
            boolean[] zArr = {false};
            String[] strArr = {C39598f.f143720f};
            this.f5986e.lock();
            try {
                if (!this.f5984c.isEmpty() && this.f5984c.containsKey(str)) {
                    this.f5984c.remove(str);
                    zArr[0] = true;
                    strArr[0] = NBSSpanMetricUnit.Minute;
                }
            } finally {
                try {
                    zArr[0] = this.f5982a.m8081a(new C3490g(bArrRawMD5), true);
                    m7995d("rmv: " + str + ", from: " + strArr[0] + ", succ is " + zArr[0], this.f5982a.f6014j);
                    return zArr[0];
                } finally {
                }
            }
            zArr[0] = this.f5982a.m8081a(new C3490g(bArrRawMD5), true);
            m7995d("rmv: " + str + ", from: " + strArr[0] + ", succ is " + zArr[0], this.f5982a.f6014j);
            return zArr[0];
        }
        throw new IllegalArgumentException("Key: " + str);
    }

    /* renamed from: a */
    public boolean m7998a() {
        m7995d("cln", this.f5982a.f6014j);
        this.f5986e.lock();
        try {
            if (!this.f5984c.isEmpty()) {
                this.f5984c.clear();
            }
        } finally {
            try {
                return this.f5982a.m8085d();
            } finally {
            }
        }
        return this.f5982a.m8085d();
    }

    /* renamed from: a */
    public <T> T m7996a(C3488e<T> c3488e) throws NoValidDataException {
        if (c3488e != null) {
            String strM8015a = c3488e.m8015a();
            if (!TextUtils.isEmpty(strM8015a)) {
                this.f5987f.lock();
                try {
                    try {
                        if (!this.f5984c.isEmpty() && this.f5984c.containsKey(strM8015a)) {
                            C3493j c3493j = this.f5984c.get(strM8015a);
                            if (!c3493j.m8125e()) {
                                return (T) c3493j.m8122b();
                            }
                            this.f5984c.remove(strM8015a);
                            m7995d("Get done, exp-m: " + strM8015a, this.f5982a.f6014j);
                            throw new NoValidDataException();
                        }
                    } finally {
                        this.f5987f.unlock();
                    }
                } catch (NoValidDataException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    m7989b(th2, this.f5982a.f6014j);
                }
                return (T) this.f5982a.m8076a(new C3490g(Data.rawMD5(strM8015a)), c3488e);
            }
            throw new IllegalArgumentException("Key: " + strM8015a);
        }
        throw new IllegalArgumentException("deserializer is null");
    }

    /* renamed from: a */
    private static void m7985a(Throwable th2, boolean z11, String str) {
        if (z11) {
            String str2 = "[MPF][" + f5980h + "]";
            if (str != null) {
                str2 = str2 + "[" + str + "]";
            }
            FlyLog.getInstance().m7921d(th2, str2, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m7989b(Throwable th2, String str) {
        m7985a(th2, true, str);
    }

    /* renamed from: a */
    private static void m7983a(String str, boolean z11, String str2) {
        if (z11) {
            String str3 = "[MPF][" + f5980h + "]";
            if (str2 != null) {
                str3 = str3 + "[" + str2 + "]";
            }
            FlyLog.getInstance().m7919d(str3 + str, new Object[0]);
        }
    }
}
