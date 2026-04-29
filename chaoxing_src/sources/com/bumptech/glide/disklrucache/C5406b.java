package com.bumptech.glide.disklrucache;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.ext.latex.C34207e;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.disklrucache.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5406b implements Closeable {

    /* renamed from: o */
    public static final String f15673o = "journal";

    /* renamed from: p */
    public static final String f15674p = "journal.tmp";

    /* renamed from: q */
    public static final String f15675q = "journal.bkp";

    /* renamed from: r */
    public static final String f15676r = "libcore.io.DiskLruCache";

    /* renamed from: s */
    public static final String f15677s = "1";

    /* renamed from: t */
    public static final long f15678t = -1;

    /* renamed from: u */
    public static final String f15679u = "CLEAN";

    /* renamed from: v */
    public static final String f15680v = "DIRTY";

    /* renamed from: w */
    public static final String f15681w = "REMOVE";

    /* renamed from: x */
    public static final String f15682x = "READ";

    /* renamed from: a */
    public final File f15683a;

    /* renamed from: b */
    public final File f15684b;

    /* renamed from: c */
    public final File f15685c;

    /* renamed from: d */
    public final File f15686d;

    /* renamed from: e */
    public final int f15687e;

    /* renamed from: f */
    public long f15688f;

    /* renamed from: g */
    public final int f15689g;

    /* renamed from: i */
    public Writer f15691i;

    /* renamed from: k */
    public int f15693k;

    /* renamed from: h */
    public long f15690h = 0;

    /* renamed from: j */
    public final LinkedHashMap<String, d> f15692j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    public long f15694l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f15695m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: n */
    public final Callable<Void> f15696n = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.disklrucache.b$a */
    public class a implements Callable<Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidCall2;
        }

        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public Void call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (C5406b.this) {
                try {
                    if (C5406b.this.f15691i == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    C5406b.this.m17428D0();
                    if (C5406b.this.m17437u0()) {
                        C5406b.this.m17441z0();
                        C5406b.this.f15693k = 0;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.b$b */
    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.b$c */
    public final class c {

        /* renamed from: a */
        public final d f15697a;

        /* renamed from: b */
        public final boolean[] f15698b;

        /* renamed from: c */
        public boolean f15699c;

        public /* synthetic */ c(C5406b c5406b, d dVar, a aVar) {
            this(dVar);
        }

        /* renamed from: i */
        public void m17450i(int i11, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(m17447f(i11)), C5408d.f15723b);
                try {
                    outputStreamWriter2.write(str);
                    C5408d.m17473a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    C5408d.m17473a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public c(d dVar) {
            this.f15697a = dVar;
            this.f15698b = dVar.f15705e ? null : new boolean[C5406b.this.f15689g];
        }

        /* renamed from: a */
        public void m17444a() throws IOException {
            C5406b.this.m17430i0(this, false);
        }

        /* renamed from: b */
        public void m17445b() {
            if (this.f15699c) {
                return;
            }
            try {
                m17444a();
            } catch (IOException unused) {
            }
        }

        /* renamed from: e */
        public void m17446e() throws IOException {
            C5406b.this.m17430i0(this, true);
            this.f15699c = true;
        }

        /* renamed from: f */
        public File m17447f(int i11) throws IOException {
            File fileM17461k;
            synchronized (C5406b.this) {
                try {
                    if (this.f15697a.f15706f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f15697a.f15705e) {
                        this.f15698b[i11] = true;
                    }
                    fileM17461k = this.f15697a.m17461k(i11);
                    C5406b.this.f15683a.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fileM17461k;
        }

        /* renamed from: h */
        public final InputStream m17449h(int i11) throws IOException {
            synchronized (C5406b.this) {
                if (this.f15697a.f15706f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f15697a.f15705e) {
                    return null;
                }
                try {
                    return new FileInputStream(this.f15697a.m17460j(i11));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        /* renamed from: g */
        public String m17448g(int i11) throws IOException {
            InputStream inputStreamM17449h = m17449h(i11);
            if (inputStreamM17449h != null) {
                return C5406b.m17423t0(inputStreamM17449h);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.b$d */
    public final class d {

        /* renamed from: a */
        public final String f15701a;

        /* renamed from: b */
        public final long[] f15702b;

        /* renamed from: c */
        public File[] f15703c;

        /* renamed from: d */
        public File[] f15704d;

        /* renamed from: e */
        public boolean f15705e;

        /* renamed from: f */
        public c f15706f;

        /* renamed from: g */
        public long f15707g;

        public /* synthetic */ d(C5406b c5406b, String str, a aVar) {
            this(str);
        }

        /* renamed from: n */
        public final void m17464n(String[] strArr) throws IOException {
            if (strArr.length != C5406b.this.f15689g) {
                throw m17463m(strArr);
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                try {
                    this.f15702b[i11] = Long.parseLong(strArr[i11]);
                } catch (NumberFormatException unused) {
                    throw m17463m(strArr);
                }
            }
        }

        public d(String str) {
            this.f15701a = str;
            this.f15702b = new long[C5406b.this.f15689g];
            this.f15703c = new File[C5406b.this.f15689g];
            this.f15704d = new File[C5406b.this.f15689g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < C5406b.this.f15689g; i11++) {
                sb2.append(i11);
                this.f15703c[i11] = new File(C5406b.this.f15683a, sb2.toString());
                sb2.append(".tmp");
                this.f15704d[i11] = new File(C5406b.this.f15683a, sb2.toString());
                sb2.setLength(length);
            }
        }

        /* renamed from: j */
        public File m17460j(int i11) {
            return this.f15703c[i11];
        }

        /* renamed from: k */
        public File m17461k(int i11) {
            return this.f15704d[i11];
        }

        /* renamed from: l */
        public String m17462l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j11 : this.f15702b) {
                sb2.append(C34207e.f129636e);
                sb2.append(j11);
            }
            return sb2.toString();
        }

        /* renamed from: m */
        public final IOException m17463m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.b$e */
    public final class e {

        /* renamed from: a */
        public final String f15709a;

        /* renamed from: b */
        public final long f15710b;

        /* renamed from: c */
        public final long[] f15711c;

        /* renamed from: d */
        public final File[] f15712d;

        public /* synthetic */ e(C5406b c5406b, String str, long j11, File[] fileArr, long[] jArr, a aVar) {
            this(str, j11, fileArr, jArr);
        }

        public e(String str, long j11, File[] fileArr, long[] jArr) {
            this.f15709a = str;
            this.f15710b = j11;
            this.f15712d = fileArr;
            this.f15711c = jArr;
        }

        /* renamed from: a */
        public c m17465a() throws IOException {
            return C5406b.this.m17433o0(this.f15709a, this.f15710b);
        }

        /* renamed from: b */
        public File m17466b(int i11) {
            return this.f15712d[i11];
        }

        /* renamed from: c */
        public long m17467c(int i11) {
            return this.f15711c[i11];
        }

        /* renamed from: d */
        public String m17468d(int i11) throws IOException {
            return C5406b.m17423t0(new FileInputStream(this.f15712d[i11]));
        }
    }

    /* renamed from: A0 */
    public synchronized boolean m17426A0(String str) throws IOException {
        try {
            m17429c0();
            d dVar = this.f15692j.get(str);
            if (dVar != null && dVar.f15706f == null) {
                for (int i11 = 0; i11 < this.f15689g; i11++) {
                    File fileM17460j = dVar.m17460j(i11);
                    if (fileM17460j.exists() && !fileM17460j.delete()) {
                        throw new IOException("failed to delete " + fileM17460j);
                    }
                    this.f15690h -= dVar.f15702b[i11];
                    dVar.f15702b[i11] = 0;
                }
                this.f15693k++;
                this.f15691i.append((CharSequence) f15681w);
                this.f15691i.append(C34207e.f129636e);
                this.f15691i.append((CharSequence) str);
                this.f15691i.append('\n');
                this.f15692j.remove(str);
                if (m17437u0()) {
                    this.f15695m.submit(this.f15696n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    /* renamed from: C0 */
    public synchronized void m17427C0(long j11) {
        this.f15688f = j11;
        this.f15695m.submit(this.f15696n);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f15691i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f15692j.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f15706f != null) {
                    dVar.f15706f.m17444a();
                }
            }
            m17428D0();
            m17414f0(this.f15691i);
            this.f15691i = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void flush() throws IOException {
        m17429c0();
        m17428D0();
        m17421p0(this.f15691i);
    }

    /* renamed from: i0 */
    public final synchronized void m17430i0(c cVar, boolean z11) throws IOException {
        d dVar = cVar.f15697a;
        if (dVar.f15706f != cVar) {
            throw new IllegalStateException();
        }
        if (z11 && !dVar.f15705e) {
            for (int i11 = 0; i11 < this.f15689g; i11++) {
                if (!cVar.f15698b[i11]) {
                    cVar.m17444a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!dVar.m17461k(i11).exists()) {
                    cVar.m17444a();
                    return;
                }
            }
        }
        for (int i12 = 0; i12 < this.f15689g; i12++) {
            File fileM17461k = dVar.m17461k(i12);
            if (!z11) {
                m17419m0(fileM17461k);
            } else if (fileM17461k.exists()) {
                File fileM17460j = dVar.m17460j(i12);
                fileM17461k.renameTo(fileM17460j);
                long j11 = dVar.f15702b[i12];
                long length = fileM17460j.length();
                dVar.f15702b[i12] = length;
                this.f15690h = (this.f15690h - j11) + length;
            }
        }
        this.f15693k++;
        dVar.f15706f = null;
        if (dVar.f15705e || z11) {
            dVar.f15705e = true;
            this.f15691i.append((CharSequence) f15679u);
            this.f15691i.append(C34207e.f129636e);
            this.f15691i.append((CharSequence) dVar.f15701a);
            this.f15691i.append((CharSequence) dVar.m17462l());
            this.f15691i.append('\n');
            if (z11) {
                long j12 = this.f15694l;
                this.f15694l = 1 + j12;
                dVar.f15707g = j12;
            }
        } else {
            this.f15692j.remove(dVar.f15701a);
            this.f15691i.append((CharSequence) f15681w);
            this.f15691i.append(C34207e.f129636e);
            this.f15691i.append((CharSequence) dVar.f15701a);
            this.f15691i.append('\n');
        }
        m17421p0(this.f15691i);
        if (this.f15690h > this.f15688f || m17437u0()) {
            this.f15695m.submit(this.f15696n);
        }
    }

    public synchronized boolean isClosed() {
        return this.f15691i == null;
    }

    /* renamed from: o0 */
    public final synchronized c m17433o0(String str, long j11) throws IOException {
        m17429c0();
        d dVar = this.f15692j.get(str);
        a aVar = null;
        if (j11 != -1 && (dVar == null || dVar.f15707g != j11)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f15692j.put(str, dVar);
        } else if (dVar.f15706f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f15706f = cVar;
        this.f15691i.append((CharSequence) f15680v);
        this.f15691i.append(C34207e.f129636e);
        this.f15691i.append((CharSequence) str);
        this.f15691i.append('\n');
        m17421p0(this.f15691i);
        return cVar;
    }

    /* renamed from: q0 */
    public synchronized e m17434q0(String str) throws IOException {
        Throwable th2;
        try {
            try {
                m17429c0();
                d dVar = this.f15692j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f15705e) {
                    return null;
                }
                for (File file : dVar.f15703c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                this.f15693k++;
                this.f15691i.append((CharSequence) f15682x);
                this.f15691i.append(C34207e.f129636e);
                this.f15691i.append((CharSequence) str);
                this.f15691i.append('\n');
                if (m17437u0()) {
                    this.f15695m.submit(this.f15696n);
                }
                return new e(this, str, dVar.f15707g, dVar.f15703c, dVar.f15702b, null);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* renamed from: s0 */
    public synchronized long m17436s0() {
        return this.f15688f;
    }

    public synchronized long size() {
        return this.f15690h;
    }

    /* renamed from: z0 */
    public final synchronized void m17441z0() throws IOException {
        try {
            Writer writer = this.f15691i;
            if (writer != null) {
                m17414f0(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f15685c), C5408d.f15722a));
            try {
                bufferedWriter.write(f15676r);
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f15687e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f15689g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f15692j.values()) {
                    if (dVar.f15706f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f15701a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f15701a + dVar.m17462l() + '\n');
                    }
                }
                m17414f0(bufferedWriter);
                if (this.f15684b.exists()) {
                    m17410B0(this.f15684b, this.f15686d, true);
                }
                m17410B0(this.f15685c, this.f15684b, false);
                this.f15686d.delete();
                this.f15691i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f15684b, true), C5408d.f15722a));
            } catch (Throwable th2) {
                m17414f0(bufferedWriter);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public C5406b(File file, int i11, int i12, long j11) {
        this.f15683a = file;
        this.f15687e = i11;
        this.f15684b = new File(file, f15673o);
        this.f15685c = new File(file, f15674p);
        this.f15686d = new File(file, f15675q);
        this.f15689g = i12;
        this.f15688f = j11;
    }

    /* renamed from: B0 */
    public static void m17410B0(File file, File file2, boolean z11) throws IOException {
        if (z11) {
            m17419m0(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* renamed from: f0 */
    public static void m17414f0(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @TargetApi(26)
    /* renamed from: p0 */
    public static void m17421p0(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: t0 */
    public static String m17423t0(InputStream inputStream) throws IOException {
        return C5408d.m17475c(new InputStreamReader(inputStream, C5408d.f15723b));
    }

    /* renamed from: v0 */
    public static C5406b m17425v0(File file, int i11, int i12, long j11) throws IOException {
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, f15675q);
        if (file2.exists()) {
            File file3 = new File(file, f15673o);
            if (file3.exists()) {
                file2.delete();
            } else {
                m17410B0(file2, file3, false);
            }
        }
        C5406b c5406b = new C5406b(file, i11, i12, j11);
        if (c5406b.f15684b.exists()) {
            try {
                c5406b.m17439x0();
                c5406b.m17438w0();
                return c5406b;
            } catch (IOException e11) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e11.getMessage() + ", removing");
                c5406b.m17431l0();
            }
        }
        file.mkdirs();
        C5406b c5406b2 = new C5406b(file, i11, i12, j11);
        c5406b2.m17441z0();
        return c5406b2;
    }

    /* renamed from: D0 */
    public final void m17428D0() throws IOException {
        while (this.f15690h > this.f15688f) {
            m17426A0(this.f15692j.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: c0 */
    public final void m17429c0() {
        if (this.f15691i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: n0 */
    public c m17432n0(String str) throws IOException {
        return m17433o0(str, -1L);
    }

    /* renamed from: r0 */
    public File m17435r0() {
        return this.f15683a;
    }

    /* renamed from: u0 */
    public final boolean m17437u0() {
        int i11 = this.f15693k;
        return i11 >= 2000 && i11 >= this.f15692j.size();
    }

    /* renamed from: w0 */
    public final void m17438w0() throws IOException {
        m17419m0(this.f15685c);
        Iterator<d> it = this.f15692j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i11 = 0;
            if (next.f15706f == null) {
                while (i11 < this.f15689g) {
                    this.f15690h += next.f15702b[i11];
                    i11++;
                }
            } else {
                next.f15706f = null;
                while (i11 < this.f15689g) {
                    m17419m0(next.m17460j(i11));
                    m17419m0(next.m17461k(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: x0 */
    public final void m17439x0() throws IOException {
        C5407c c5407c = new C5407c(new FileInputStream(this.f15684b), C5408d.f15722a);
        try {
            String strM17472i = c5407c.m17472i();
            String strM17472i2 = c5407c.m17472i();
            String strM17472i3 = c5407c.m17472i();
            String strM17472i4 = c5407c.m17472i();
            String strM17472i5 = c5407c.m17472i();
            if (!f15676r.equals(strM17472i) || !"1".equals(strM17472i2) || !Integer.toString(this.f15687e).equals(strM17472i3) || !Integer.toString(this.f15689g).equals(strM17472i4) || !"".equals(strM17472i5)) {
                throw new IOException("unexpected journal header: [" + strM17472i + ", " + strM17472i2 + ", " + strM17472i4 + ", " + strM17472i5 + "]");
            }
            int i11 = 0;
            while (true) {
                try {
                    m17440y0(c5407c.m17472i());
                    i11++;
                } catch (EOFException unused) {
                    this.f15693k = i11 - this.f15692j.size();
                    if (c5407c.m17471h()) {
                        m17441z0();
                    } else {
                        this.f15691i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f15684b, true), C5408d.f15722a));
                    }
                    C5408d.m17473a(c5407c);
                    return;
                }
            }
        } catch (Throwable th2) {
            C5408d.m17473a(c5407c);
            throw th2;
        }
    }

    /* renamed from: y0 */
    public final void m17440y0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i11 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i11);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i11);
            if (iIndexOf == 6 && str.startsWith(f15681w)) {
                this.f15692j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iIndexOf2);
        }
        d dVar = this.f15692j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f15692j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(f15679u)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f15705e = true;
            dVar.f15706f = null;
            dVar.m17464n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(f15680v)) {
            dVar.f15706f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith(f15682x)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: m0 */
    public static void m17419m0(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: l0 */
    public void m17431l0() throws IOException {
        close();
        C5408d.m17474b(this.f15683a);
    }
}
