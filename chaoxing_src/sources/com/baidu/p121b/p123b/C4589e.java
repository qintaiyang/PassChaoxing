package com.baidu.p121b.p123b;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.p121b.C4624h;
import com.baidu.p121b.p122a.C4576d;
import com.baidu.p121b.p122a.C4577e;
import com.baidu.p121b.p123b.AbstractC4585a;
import com.baidu.p121b.p129d.C4615b;
import com.baidu.speech.utils.cuid.util.DeviceId;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.baidu.b.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4589e extends AbstractC4585a {

    /* renamed from: d */
    private Context f10039d;

    /* renamed from: e */
    private f f10040e;

    /* renamed from: com.baidu.b.b.e$a */
    public static final class a implements Comparable {

        /* renamed from: a */
        private static final String[] f10041a = {"read0", "read1", "read2", "read3", "access0", "access1", "access2", "access3", "sync0", "sync1", "sync2", "sync3", "open0", "open1", "open2", "open3"};

        /* renamed from: b */
        private final int f10042b;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f10042b - aVar.f10042b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && this.f10042b == ((a) obj).f10042b;
        }

        /* renamed from: a */
        public static a m12440a(byte b11, boolean z11) {
            return m12441a(z11 ? (b11 & 255) >> 4 : b11 & 15);
        }

        /* renamed from: b */
        public byte m12444b() {
            return (byte) this.f10042b;
        }

        public int hashCode() {
            return this.f10042b;
        }

        private a(int i11) {
            this.f10042b = i11;
        }

        /* renamed from: a */
        public static a m12441a(int i11) {
            if (i11 >= 0 && i11 < 16) {
                return new a(i11);
            }
            throw new IllegalArgumentException("invalid idx " + i11);
        }

        /* renamed from: a */
        public String m12443a() {
            return f10041a[this.f10042b];
        }
    }

    /* renamed from: com.baidu.b.b.e$b */
    public class b {

        /* renamed from: b */
        private int f10044b = 33;

        /* renamed from: c */
        private a[] f10045c = new a[33];

        /* renamed from: d */
        private int f10046d;

        /* renamed from: b */
        private void m12445b(int i11) {
            a[] aVarArr = this.f10045c;
            if (i11 - aVarArr.length > 0) {
                int length = aVarArr.length;
                int i12 = length + (length >> 1);
                if (i12 - i11 >= 0) {
                    i11 = i12;
                }
                this.f10045c = (a[]) Arrays.copyOf(aVarArr, i11);
            }
        }

        /* renamed from: a */
        public int m12446a() {
            return this.f10046d;
        }

        public b() {
        }

        /* renamed from: a */
        public a m12447a(int i11) {
            if (i11 < this.f10046d) {
                return this.f10045c[i11];
            }
            throw new IndexOutOfBoundsException("idx " + i11 + " size " + this.f10046d);
        }

        /* renamed from: b */
        public byte[] m12449b() {
            int i11;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i12 = 0;
            while (true) {
                i11 = this.f10046d;
                if (i12 >= i11 / 2) {
                    break;
                }
                int i13 = i12 * 2;
                byteArrayOutputStream.write((byte) (((m12447a(i13 + 1).m12444b() & 255) << 4) | (m12447a(i13).m12444b() & 255)));
                i12++;
            }
            if (i11 % 2 != 0) {
                byteArrayOutputStream.write((byte) (m12447a(i11 - 1).m12444b() & 255));
            }
            return byteArrayOutputStream.toByteArray();
        }

        /* renamed from: a */
        public void m12448a(a aVar) {
            m12445b(this.f10046d + 1);
            a[] aVarArr = this.f10045c;
            int i11 = this.f10046d;
            this.f10046d = i11 + 1;
            aVarArr[i11] = aVar;
        }
    }

    /* renamed from: com.baidu.b.b.e$c */
    public static class c {

        /* renamed from: a */
        private List f10047a = new ArrayList();

        /* renamed from: com.baidu.b.b.e$c$a */
        public static class a {

            /* renamed from: a */
            private int f10048a;

            /* renamed from: b */
            private a f10049b;

            /* renamed from: a */
            public void m12454a() {
                this.f10048a++;
            }

            public a(a aVar) {
                this.f10049b = aVar;
            }
        }

        /* renamed from: a */
        public List m12450a() {
            ArrayList arrayList = new ArrayList(this.f10047a);
            Collections.sort(arrayList, new C4590f(this));
            return arrayList;
        }

        /* renamed from: a */
        public void m12451a(a aVar) {
            this.f10047a.add(new a(aVar));
        }
    }

    /* renamed from: com.baidu.b.b.e$d */
    public static class d {

        /* renamed from: a */
        byte[] f10050a;

        /* renamed from: b */
        byte f10051b;

        /* renamed from: c */
        byte[] f10052c;

        /* renamed from: a */
        public C4624h.a m12455a() {
            try {
                String strM12549a = C4615b.m12549a(this.f10050a, "", true);
                String str = new String(new byte[]{this.f10051b}, "UTF-8");
                byte[] bArr = this.f10052c;
                return C4624h.m12592a(strM12549a, str, bArr != null ? new String(bArr, "UTF-8") : null);
            } catch (Exception unused) {
                return null;
            }
        }

        public d(byte[] bArr, byte b11, byte[] bArr2) {
            this.f10050a = bArr;
            this.f10051b = b11;
            this.f10052c = bArr2;
        }
    }

    /* renamed from: com.baidu.b.b.e$e */
    public static class e {

        /* renamed from: a */
        public int f10053a;

        /* renamed from: b */
        public int f10054b;

        /* renamed from: c */
        public int f10055c = 16;

        public String toString() {
            return "";
        }
    }

    /* renamed from: com.baidu.b.b.e$f */
    public static class f {

        /* renamed from: a */
        private Method f10056a;

        /* renamed from: b */
        private Method f10057b;

        /* renamed from: c */
        private Method f10058c;

        /* renamed from: d */
        private Method f10059d;

        /* renamed from: e */
        private Method f10060e;

        /* renamed from: a */
        public int m12456a(Context context, Uri uri, int i11, int i12, int i13) throws C4577e.a {
            try {
                return ((Integer) this.f10056a.invoke(context, uri, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13))).intValue();
            } catch (Exception e11) {
                throw new C4577e.a(e11);
            }
        }

        /* renamed from: a */
        public void m12457a() {
            try {
                String strM12384a = C4577e.m12384a(C4576d.m12379d());
                Class cls = Integer.TYPE;
                this.f10056a = C4577e.m12385a(Context.class, strM12384a, new Class[]{Uri.class, cls, cls, cls});
                this.f10057b = C4577e.m12385a(Context.class, C4577e.m12384a(C4576d.m12380e()), new Class[]{String.class, Uri.class, cls});
                this.f10058c = C4577e.m12385a(ContentResolver.class, C4577e.m12384a(C4576d.m12381f()), new Class[]{Uri.class, cls});
                this.f10059d = C4577e.m12385a(Context.class, C4577e.m12384a(C4576d.m12382g()), new Class[]{Uri.class, cls});
                this.f10060e = C4577e.m12385a(ContentResolver.class, C4577e.m12384a(C4576d.m12383h()), new Class[]{Uri.class, cls});
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.baidu.p121b.p123b.AbstractC4585a
    /* renamed from: a */
    public AbstractC4585a.e mo12405a(String str, AbstractC4585a.d dVar) throws PackageManager.NameNotFoundException {
        int packageUid;
        byte[] bArrM12449b;
        char c11;
        C4589e c4589e;
        Byte bValueOf;
        C4589e c4589e2 = this;
        String str2 = str;
        if (Build.VERSION.SDK_INT < 26) {
            return AbstractC4585a.e.m12415a();
        }
        boolean z11 = false;
        try {
            packageUid = c4589e2.f10039d.getPackageManager().getPackageUid(str2, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageUid = -1;
        }
        if (packageUid < 0) {
            return AbstractC4585a.e.m12415a();
        }
        e eVar = new e();
        b bVar = c4589e2.new b();
        c cVar = new c();
        c cVar2 = new c();
        for (int i11 = 0; i11 < 16; i11++) {
            a aVarM12441a = a.m12441a(i11);
            if (c4589e2.m12439a(str2, aVarM12441a, packageUid)) {
                cVar.m12451a(aVarM12441a);
            } else {
                cVar2.m12451a(aVarM12441a);
            }
        }
        int i12 = 0;
        while (i12 < 32) {
            a aVarM12434a = c4589e2.m12434a(str2, i12, cVar.m12450a(), packageUid, eVar);
            if (aVarM12434a == null) {
                aVarM12434a = m12434a(str, i12, cVar2.m12450a(), packageUid, eVar);
            }
            if (aVarM12434a == null) {
                return AbstractC4585a.e.m12415a();
            }
            bVar.m12448a(aVarM12434a);
            i12++;
            c4589e2 = this;
            str2 = str;
        }
        byte[] bArrM12449b2 = bVar.m12449b();
        boolean z12 = true;
        byte[] bArr = {"0".getBytes()[0], DeviceId.CUIDInfo.I_FIXED.getBytes()[0], ExifInterface.GPS_MEASUREMENT_INTERRUPTED.getBytes()[0]};
        int i13 = 0;
        while (true) {
            bArrM12449b = null;
            if (i13 >= 3) {
                c11 = 0;
                c4589e = this;
                bValueOf = null;
                break;
            }
            byte b11 = bArr[i13];
            a aVarM12440a = a.m12440a(b11, z11);
            c11 = 0;
            if (m12438a(str, 32, aVarM12440a, packageUid, eVar)) {
                a aVarM12440a2 = a.m12440a(b11, true);
                c4589e = this;
                if (c4589e.m12438a(str, 33, aVarM12440a2, packageUid, eVar)) {
                    b bVar2 = c4589e.new b();
                    bVar2.m12448a(aVarM12440a);
                    bVar2.m12448a(aVarM12440a2);
                    bValueOf = Byte.valueOf(bVar2.m12449b()[0]);
                    break;
                }
            }
            i13++;
            z11 = false;
        }
        if (bValueOf == null) {
            b bVar3 = c4589e.new b();
            for (int i14 = 32; i14 < 34; i14++) {
                a aVarM12434a2 = c4589e.m12434a(str, i14, cVar.m12450a(), packageUid, eVar);
                if (aVarM12434a2 == null) {
                    c4589e = this;
                    aVarM12434a2 = c4589e.m12434a(str, i14, cVar2.m12450a(), packageUid, eVar);
                } else {
                    c4589e = this;
                }
                if (aVarM12434a2 == null) {
                    return AbstractC4585a.e.m12415a();
                }
                bVar3.m12448a(aVarM12434a2);
            }
            bValueOf = Byte.valueOf(bVar3.m12449b()[c11]);
        } else {
            z12 = false;
        }
        Byte b12 = bValueOf;
        if (z12) {
            b bVar4 = c4589e.new b();
            int i15 = 34;
            while (i15 < 94) {
                a aVarM12434a3 = c4589e.m12434a(str, i15, cVar.m12450a(), packageUid, eVar);
                if (aVarM12434a3 == null) {
                    aVarM12434a3 = m12434a(str, i15, cVar2.m12450a(), packageUid, eVar);
                }
                if (aVarM12434a3 == null) {
                    break;
                }
                bVar4.m12448a(aVarM12434a3);
                i15++;
                c4589e = this;
            }
            if (bVar4.m12446a() > 0) {
                bArrM12449b = bVar4.m12449b();
            }
        }
        return AbstractC4585a.e.m12417a(new d(bArrM12449b2, b12.byteValue(), bArrM12449b).m12455a());
    }

    public C4589e() {
        super("upc", 9000000L);
        f fVar = new f();
        this.f10040e = fVar;
        fVar.m12457a();
    }

    /* renamed from: a */
    private a m12434a(String str, int i11, List list, int i12, e eVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c.a aVar = (c.a) it.next();
            String str2 = str;
            int i13 = i11;
            int i14 = i12;
            e eVar2 = eVar;
            if (m12438a(str2, i13, aVar.f10049b, i14, eVar2)) {
                aVar.m12454a();
                return aVar.f10049b;
            }
            str = str2;
            i11 = i13;
            i12 = i14;
            eVar = eVar2;
        }
        return null;
    }

    /* renamed from: a */
    private String m12435a(String str) {
        return str + ".cesium";
    }

    /* renamed from: a */
    private String m12436a(String str, int i11, a aVar) {
        return String.format("content://%s/dat/v1/i%d/%s", m12435a(str), Integer.valueOf(i11), aVar.m12443a());
    }

    /* renamed from: a */
    private String m12437a(String str, a aVar) {
        return String.format("content://%s/dic/v1/%s", m12435a(str), aVar.m12443a());
    }

    @Override // com.baidu.p121b.p123b.AbstractC4585a
    /* renamed from: a */
    public void mo12408a(AbstractC4585a.c cVar) {
        this.f10039d = this.f10007b.f10011a;
    }

    /* renamed from: a */
    private boolean m12438a(String str, int i11, a aVar, int i12, e eVar) throws InterruptedException {
        int iM12456a;
        int i13;
        Uri uri = Uri.parse(m12436a(str, i11, aVar));
        int i14 = 0;
        while (true) {
            if (i14 >= 2) {
                iM12456a = -1;
                break;
            }
            if (eVar != null) {
                try {
                    eVar.f10053a++;
                } catch (Throwable unused) {
                    i13 = i12;
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused2) {
                    }
                    i14++;
                    i12 = i13;
                }
            }
            i13 = i12;
            try {
                iM12456a = this.f10040e.m12456a(this.f10039d, uri, 0, i13, 1);
                break;
            } catch (Throwable unused3) {
                Thread.sleep(5L);
                i14++;
                i12 = i13;
            }
            i14++;
            i12 = i13;
        }
        if (iM12456a == 0) {
            return true;
        }
        if (eVar != null) {
            eVar.f10054b++;
        }
        return false;
    }

    /* renamed from: a */
    private boolean m12439a(String str, a aVar, int i11) throws InterruptedException {
        int iM12456a;
        int i12;
        Uri uri = Uri.parse(m12437a(str, aVar));
        int i13 = 0;
        while (true) {
            if (i13 >= 2) {
                iM12456a = -1;
                break;
            }
            try {
                i12 = i11;
            } catch (Throwable unused) {
                i12 = i11;
            }
            try {
                iM12456a = this.f10040e.m12456a(this.f10039d, uri, 0, i12, 1);
                break;
            } catch (Throwable unused2) {
                try {
                    Thread.sleep(5L);
                } catch (Exception unused3) {
                }
                i13++;
                i11 = i12;
            }
            i13++;
            i11 = i12;
        }
        return iM12456a == 0;
    }
}
