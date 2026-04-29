package com.baidu.p088b.p090b;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.p088b.C4098h;
import com.baidu.p088b.p089a.C4050d;
import com.baidu.p088b.p089a.C4051e;
import com.baidu.p088b.p090b.AbstractC4059a;
import com.baidu.p088b.p096d.C4089b;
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
public class C4063e extends AbstractC4059a {

    /* renamed from: d */
    private Context f8312d;

    /* renamed from: e */
    private f f8313e;

    /* renamed from: com.baidu.b.b.e$a */
    public static final class a implements Comparable {

        /* renamed from: a */
        private static final String[] f8314a = {"read0", "read1", "read2", "read3", "access0", "access1", "access2", "access3", "sync0", "sync1", "sync2", "sync3", "open0", "open1", "open2", "open3"};

        /* renamed from: b */
        private final int f8315b;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f8315b - aVar.f8315b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && this.f8315b == ((a) obj).f8315b;
        }

        /* renamed from: a */
        public static a m9159a(byte b2, boolean z9) {
            return m9160a(z9 ? (b2 & 255) >> 4 : b2 & 15);
        }

        /* renamed from: b */
        public byte m9163b() {
            return (byte) this.f8315b;
        }

        public int hashCode() {
            return this.f8315b;
        }

        private a(int i9) {
            this.f8315b = i9;
        }

        /* renamed from: a */
        public static a m9160a(int i9) {
            if (i9 >= 0 && i9 < 16) {
                return new a(i9);
            }
            throw new IllegalArgumentException("invalid idx " + i9);
        }

        /* renamed from: a */
        public String m9162a() {
            return f8314a[this.f8315b];
        }
    }

    /* renamed from: com.baidu.b.b.e$b */
    public class b {

        /* renamed from: b */
        private int f8317b = 33;

        /* renamed from: c */
        private a[] f8318c = new a[33];

        /* renamed from: d */
        private int f8319d;

        /* renamed from: b */
        private void m9164b(int i9) {
            a[] aVarArr = this.f8318c;
            if (i9 - aVarArr.length > 0) {
                int length = aVarArr.length;
                int i10 = length + (length >> 1);
                if (i10 - i9 >= 0) {
                    i9 = i10;
                }
                this.f8318c = (a[]) Arrays.copyOf(aVarArr, i9);
            }
        }

        /* renamed from: a */
        public int m9165a() {
            return this.f8319d;
        }

        public b() {
        }

        /* renamed from: a */
        public a m9166a(int i9) {
            if (i9 < this.f8319d) {
                return this.f8318c[i9];
            }
            throw new IndexOutOfBoundsException("idx " + i9 + " size " + this.f8319d);
        }

        /* renamed from: b */
        public byte[] m9168b() {
            int i9;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i10 = 0;
            while (true) {
                i9 = this.f8319d;
                if (i10 >= i9 / 2) {
                    break;
                }
                int i11 = i10 * 2;
                byteArrayOutputStream.write((byte) (((m9166a(i11 + 1).m9163b() & 255) << 4) | (m9166a(i11).m9163b() & 255)));
                i10++;
            }
            if (i9 % 2 != 0) {
                byteArrayOutputStream.write((byte) (m9166a(i9 - 1).m9163b() & 255));
            }
            return byteArrayOutputStream.toByteArray();
        }

        /* renamed from: a */
        public void m9167a(a aVar) {
            m9164b(this.f8319d + 1);
            a[] aVarArr = this.f8318c;
            int i9 = this.f8319d;
            this.f8319d = i9 + 1;
            aVarArr[i9] = aVar;
        }
    }

    /* renamed from: com.baidu.b.b.e$c */
    public static class c {

        /* renamed from: a */
        private List f8320a = new ArrayList();

        /* renamed from: com.baidu.b.b.e$c$a */
        public static class a {

            /* renamed from: a */
            private int f8321a;

            /* renamed from: b */
            private a f8322b;

            /* renamed from: a */
            public void m9173a() {
                this.f8321a++;
            }

            public a(a aVar) {
                this.f8322b = aVar;
            }
        }

        /* renamed from: a */
        public List m9169a() {
            ArrayList arrayList = new ArrayList(this.f8320a);
            Collections.sort(arrayList, new C4064f(this));
            return arrayList;
        }

        /* renamed from: a */
        public void m9170a(a aVar) {
            this.f8320a.add(new a(aVar));
        }
    }

    /* renamed from: com.baidu.b.b.e$d */
    public static class d {

        /* renamed from: a */
        byte[] f8323a;

        /* renamed from: b */
        byte f8324b;

        /* renamed from: c */
        byte[] f8325c;

        /* renamed from: a */
        public C4098h.a m9174a() {
            try {
                String strM9268a = C4089b.m9268a(this.f8323a, "", true);
                String str = new String(new byte[]{this.f8324b}, "UTF-8");
                byte[] bArr = this.f8325c;
                return C4098h.m9311a(strM9268a, str, bArr != null ? new String(bArr, "UTF-8") : null);
            } catch (Exception unused) {
                return null;
            }
        }

        public d(byte[] bArr, byte b2, byte[] bArr2) {
            this.f8323a = bArr;
            this.f8324b = b2;
            this.f8325c = bArr2;
        }
    }

    /* renamed from: com.baidu.b.b.e$e */
    public static class e {

        /* renamed from: a */
        public int f8326a;

        /* renamed from: b */
        public int f8327b;

        /* renamed from: c */
        public int f8328c = 16;

        public String toString() {
            return "";
        }
    }

    /* renamed from: com.baidu.b.b.e$f */
    public static class f {

        /* renamed from: a */
        private Method f8329a;

        /* renamed from: b */
        private Method f8330b;

        /* renamed from: c */
        private Method f8331c;

        /* renamed from: d */
        private Method f8332d;

        /* renamed from: e */
        private Method f8333e;

        /* renamed from: a */
        public int m9175a(Context context, Uri uri, int i9, int i10, int i11) throws C4051e.a {
            try {
                return ((Integer) this.f8329a.invoke(context, uri, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11))).intValue();
            } catch (Exception e10) {
                throw new C4051e.a(e10);
            }
        }

        /* renamed from: a */
        public void m9176a() {
            try {
                String strM9103a = C4051e.m9103a(C4050d.m9098d());
                Class cls = Integer.TYPE;
                this.f8329a = C4051e.m9104a(Context.class, strM9103a, new Class[]{Uri.class, cls, cls, cls});
                this.f8330b = C4051e.m9104a(Context.class, C4051e.m9103a(C4050d.m9099e()), new Class[]{String.class, Uri.class, cls});
                this.f8331c = C4051e.m9104a(ContentResolver.class, C4051e.m9103a(C4050d.m9100f()), new Class[]{Uri.class, cls});
                this.f8332d = C4051e.m9104a(Context.class, C4051e.m9103a(C4050d.m9101g()), new Class[]{Uri.class, cls});
                this.f8333e = C4051e.m9104a(ContentResolver.class, C4051e.m9103a(C4050d.m9102h()), new Class[]{Uri.class, cls});
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.baidu.p088b.p090b.AbstractC4059a
    /* renamed from: a */
    public AbstractC4059a.e mo9124a(String str, AbstractC4059a.d dVar) throws PackageManager.NameNotFoundException {
        int packageUid;
        byte[] bArrM9168b;
        char c10;
        C4063e c4063e;
        Byte bValueOf;
        C4063e c4063e2 = this;
        String str2 = str;
        if (Build.VERSION.SDK_INT < 26) {
            return AbstractC4059a.e.m9134a();
        }
        boolean z9 = false;
        try {
            packageUid = c4063e2.f8312d.getPackageManager().getPackageUid(str2, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageUid = -1;
        }
        if (packageUid < 0) {
            return AbstractC4059a.e.m9134a();
        }
        e eVar = new e();
        b bVar = c4063e2.new b();
        c cVar = new c();
        c cVar2 = new c();
        for (int i9 = 0; i9 < 16; i9++) {
            a aVarM9160a = a.m9160a(i9);
            if (c4063e2.m9158a(str2, aVarM9160a, packageUid)) {
                cVar.m9170a(aVarM9160a);
            } else {
                cVar2.m9170a(aVarM9160a);
            }
        }
        int i10 = 0;
        while (i10 < 32) {
            a aVarM9153a = c4063e2.m9153a(str2, i10, cVar.m9169a(), packageUid, eVar);
            if (aVarM9153a == null) {
                aVarM9153a = m9153a(str, i10, cVar2.m9169a(), packageUid, eVar);
            }
            if (aVarM9153a == null) {
                return AbstractC4059a.e.m9134a();
            }
            bVar.m9167a(aVarM9153a);
            i10++;
            c4063e2 = this;
            str2 = str;
        }
        byte[] bArrM9168b2 = bVar.m9168b();
        boolean z10 = true;
        byte[] bArr = {"0".getBytes()[0], DeviceId.CUIDInfo.I_FIXED.getBytes()[0], ExifInterface.GPS_MEASUREMENT_INTERRUPTED.getBytes()[0]};
        int i11 = 0;
        while (true) {
            bArrM9168b = null;
            if (i11 >= 3) {
                c10 = 0;
                c4063e = this;
                bValueOf = null;
                break;
            }
            byte b2 = bArr[i11];
            a aVarM9159a = a.m9159a(b2, z9);
            c10 = 0;
            if (m9157a(str, 32, aVarM9159a, packageUid, eVar)) {
                a aVarM9159a2 = a.m9159a(b2, true);
                c4063e = this;
                if (c4063e.m9157a(str, 33, aVarM9159a2, packageUid, eVar)) {
                    b bVar2 = c4063e.new b();
                    bVar2.m9167a(aVarM9159a);
                    bVar2.m9167a(aVarM9159a2);
                    bValueOf = Byte.valueOf(bVar2.m9168b()[0]);
                    break;
                }
            }
            i11++;
            z9 = false;
        }
        if (bValueOf == null) {
            b bVar3 = c4063e.new b();
            for (int i12 = 32; i12 < 34; i12++) {
                a aVarM9153a2 = c4063e.m9153a(str, i12, cVar.m9169a(), packageUid, eVar);
                if (aVarM9153a2 == null) {
                    c4063e = this;
                    aVarM9153a2 = c4063e.m9153a(str, i12, cVar2.m9169a(), packageUid, eVar);
                } else {
                    c4063e = this;
                }
                if (aVarM9153a2 == null) {
                    return AbstractC4059a.e.m9134a();
                }
                bVar3.m9167a(aVarM9153a2);
            }
            bValueOf = Byte.valueOf(bVar3.m9168b()[c10]);
        } else {
            z10 = false;
        }
        Byte b10 = bValueOf;
        if (z10) {
            b bVar4 = c4063e.new b();
            int i13 = 34;
            while (i13 < 94) {
                a aVarM9153a3 = c4063e.m9153a(str, i13, cVar.m9169a(), packageUid, eVar);
                if (aVarM9153a3 == null) {
                    aVarM9153a3 = m9153a(str, i13, cVar2.m9169a(), packageUid, eVar);
                }
                if (aVarM9153a3 == null) {
                    break;
                }
                bVar4.m9167a(aVarM9153a3);
                i13++;
                c4063e = this;
            }
            if (bVar4.m9165a() > 0) {
                bArrM9168b = bVar4.m9168b();
            }
        }
        return AbstractC4059a.e.m9136a(new d(bArrM9168b2, b10.byteValue(), bArrM9168b).m9174a());
    }

    public C4063e() {
        super("upc", 9000000L);
        f fVar = new f();
        this.f8313e = fVar;
        fVar.m9176a();
    }

    /* renamed from: a */
    private a m9153a(String str, int i9, List list, int i10, e eVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c.a aVar = (c.a) it.next();
            String str2 = str;
            int i11 = i9;
            int i12 = i10;
            e eVar2 = eVar;
            if (m9157a(str2, i11, aVar.f8322b, i12, eVar2)) {
                aVar.m9173a();
                return aVar.f8322b;
            }
            str = str2;
            i9 = i11;
            i10 = i12;
            eVar = eVar2;
        }
        return null;
    }

    /* renamed from: a */
    private String m9154a(String str) {
        return str + ".cesium";
    }

    /* renamed from: a */
    private String m9155a(String str, int i9, a aVar) {
        return String.format("content://%s/dat/v1/i%d/%s", m9154a(str), Integer.valueOf(i9), aVar.m9162a());
    }

    /* renamed from: a */
    private String m9156a(String str, a aVar) {
        return String.format("content://%s/dic/v1/%s", m9154a(str), aVar.m9162a());
    }

    @Override // com.baidu.p088b.p090b.AbstractC4059a
    /* renamed from: a */
    public void mo9127a(AbstractC4059a.c cVar) {
        this.f8312d = this.f8280b.f8284a;
    }

    /* renamed from: a */
    private boolean m9157a(String str, int i9, a aVar, int i10, e eVar) throws InterruptedException {
        int iM9175a;
        int i11;
        Uri uri = Uri.parse(m9155a(str, i9, aVar));
        int i12 = 0;
        while (true) {
            if (i12 >= 2) {
                iM9175a = -1;
                break;
            }
            if (eVar != null) {
                try {
                    eVar.f8326a++;
                } catch (Throwable unused) {
                    i11 = i10;
                    try {
                        Thread.sleep(5L);
                    } catch (Exception unused2) {
                    }
                    i12++;
                    i10 = i11;
                }
            }
            i11 = i10;
            try {
                iM9175a = this.f8313e.m9175a(this.f8312d, uri, 0, i11, 1);
                break;
            } catch (Throwable unused3) {
                Thread.sleep(5L);
                i12++;
                i10 = i11;
            }
            i12++;
            i10 = i11;
        }
        if (iM9175a == 0) {
            return true;
        }
        if (eVar != null) {
            eVar.f8327b++;
        }
        return false;
    }

    /* renamed from: a */
    private boolean m9158a(String str, a aVar, int i9) throws InterruptedException {
        int iM9175a;
        int i10;
        Uri uri = Uri.parse(m9156a(str, aVar));
        int i11 = 0;
        while (true) {
            if (i11 >= 2) {
                iM9175a = -1;
                break;
            }
            try {
                i10 = i9;
            } catch (Throwable unused) {
                i10 = i9;
            }
            try {
                iM9175a = this.f8313e.m9175a(this.f8312d, uri, 0, i10, 1);
                break;
            } catch (Throwable unused2) {
                try {
                    Thread.sleep(5L);
                } catch (Exception unused3) {
                }
                i11++;
                i9 = i10;
            }
            i11++;
            i9 = i10;
        }
        return iM9175a == 0;
    }
}
