package com.bumptech.glide.disklrucache;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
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
public final class C4880b implements Closeable {

    /* renamed from: o */
    public static final String f13946o = "journal";

    /* renamed from: p */
    public static final String f13947p = "journal.tmp";

    /* renamed from: q */
    public static final String f13948q = "journal.bkp";

    /* renamed from: r */
    public static final String f13949r = "libcore.io.DiskLruCache";

    /* renamed from: s */
    public static final String f13950s = "1";

    /* renamed from: t */
    public static final long f13951t = -1;

    /* renamed from: u */
    public static final String f13952u = "CLEAN";

    /* renamed from: v */
    public static final String f13953v = "DIRTY";

    /* renamed from: w */
    public static final String f13954w = "REMOVE";

    /* renamed from: x */
    public static final String f13955x = "READ";

    /* renamed from: a */
    public final File f13956a;

    /* renamed from: b */
    public final File f13957b;

    /* renamed from: c */
    public final File f13958c;

    /* renamed from: d */
    public final File f13959d;

    /* renamed from: e */
    public final int f13960e;

    /* renamed from: f */
    public long f13961f;

    /* renamed from: g */
    public final int f13962g;

    /* renamed from: i */
    public Writer f13964i;

    /* renamed from: k */
    public int f13966k;

    /* renamed from: h */
    public long f13963h = 0;

    /* renamed from: j */
    public final LinkedHashMap<String, d> f13965j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l */
    public long f13967l = 0;

    /* renamed from: m */
    public final ThreadPoolExecutor f13968m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* renamed from: n */
    public final Callable<Void> f13969n = new a();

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
            synchronized (C4880b.this) {
                try {
                    if (C4880b.this.f13964i == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    C4880b.this.m14158D0();
                    if (C4880b.this.m14167u0()) {
                        C4880b.this.m14171z0();
                        C4880b.this.f13966k = 0;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                } catch (Throwable th) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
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
        public final d f13970a;

        /* renamed from: b */
        public final boolean[] f13971b;

        /* renamed from: c */
        public boolean f13972c;

        public /* synthetic */ c(C4880b c4880b, d dVar, a aVar) {
            this(dVar);
        }

        /* renamed from: i */
        public void m14180i(int i9, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(m14177f(i9)), C4882d.f13996b);
                try {
                    outputStreamWriter2.write(str);
                    C4882d.m14203a(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    C4882d.m14203a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public c(d dVar) {
            this.f13970a = dVar;
            this.f13971b = dVar.f13978e ? null : new boolean[C4880b.this.f13962g];
        }

        /* renamed from: a */
        public void m14174a() throws IOException {
            C4880b.this.m14160i0(this, false);
        }

        /* renamed from: b */
        public void m14175b() {
            if (this.f13972c) {
                return;
            }
            try {
                m14174a();
            } catch (IOException unused) {
            }
        }

        /* renamed from: e */
        public void m14176e() throws IOException {
            C4880b.this.m14160i0(this, true);
            this.f13972c = true;
        }

        /* renamed from: f */
        public File m14177f(int i9) throws IOException {
            File fileM14191k;
            synchronized (C4880b.this) {
                try {
                    if (this.f13970a.f13979f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f13970a.f13978e) {
                        this.f13971b[i9] = true;
                    }
                    fileM14191k = this.f13970a.m14191k(i9);
                    C4880b.this.f13956a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileM14191k;
        }

        /* renamed from: h */
        public final InputStream m14179h(int i9) throws IOException {
            synchronized (C4880b.this) {
                if (this.f13970a.f13979f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f13970a.f13978e) {
                    return null;
                }
                try {
                    return new FileInputStream(this.f13970a.m14190j(i9));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        /* renamed from: g */
        public String m14178g(int i9) throws IOException {
            InputStream inputStreamM14179h = m14179h(i9);
            if (inputStreamM14179h != null) {
                return C4880b.m14153t0(inputStreamM14179h);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.b$d */
    public final class d {

        /* renamed from: a */
        public final String f13974a;

        /* renamed from: b */
        public final long[] f13975b;

        /* renamed from: c */
        public File[] f13976c;

        /* renamed from: d */
        public File[] f13977d;

        /* renamed from: e */
        public boolean f13978e;

        /* renamed from: f */
        public c f13979f;

        /* renamed from: g */
        public long f13980g;

        public /* synthetic */ d(C4880b c4880b, String str, a aVar) {
            this(str);
        }

        /* renamed from: n */
        public final void m14194n(String[] strArr) throws IOException {
            if (strArr.length != C4880b.this.f13962g) {
                throw m14193m(strArr);
            }
            for (int i9 = 0; i9 < strArr.length; i9++) {
                try {
                    this.f13975b[i9] = Long.parseLong(strArr[i9]);
                } catch (NumberFormatException unused) {
                    throw m14193m(strArr);
                }
            }
        }

        public d(String str) {
            this.f13974a = str;
            this.f13975b = new long[C4880b.this.f13962g];
            this.f13976c = new File[C4880b.this.f13962g];
            this.f13977d = new File[C4880b.this.f13962g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i9 = 0; i9 < C4880b.this.f13962g; i9++) {
                sb.append(i9);
                this.f13976c[i9] = new File(C4880b.this.f13956a, sb.toString());
                sb.append(".tmp");
                this.f13977d[i9] = new File(C4880b.this.f13956a, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: j */
        public File m14190j(int i9) {
            return this.f13976c[i9];
        }

        /* renamed from: k */
        public File m14191k(int i9) {
            return this.f13977d[i9];
        }

        /* renamed from: l */
        public String m14192l() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j9 : this.f13975b) {
                sb.append(' ');
                sb.append(j9);
            }
            return sb.toString();
        }

        /* renamed from: m */
        public final IOException m14193m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.disklrucache.b$e */
    public final class e {

        /* renamed from: a */
        public final String f13982a;

        /* renamed from: b */
        public final long f13983b;

        /* renamed from: c */
        public final long[] f13984c;

        /* renamed from: d */
        public final File[] f13985d;

        public /* synthetic */ e(C4880b c4880b, String str, long j9, File[] fileArr, long[] jArr, a aVar) {
            this(str, j9, fileArr, jArr);
        }

        public e(String str, long j9, File[] fileArr, long[] jArr) {
            this.f13982a = str;
            this.f13983b = j9;
            this.f13985d = fileArr;
            this.f13984c = jArr;
        }

        /* renamed from: a */
        public c m14195a() throws IOException {
            return C4880b.this.m14163o0(this.f13982a, this.f13983b);
        }

        /* renamed from: b */
        public File m14196b(int i9) {
            return this.f13985d[i9];
        }

        /* renamed from: c */
        public long m14197c(int i9) {
            return this.f13984c[i9];
        }

        /* renamed from: d */
        public String m14198d(int i9) throws IOException {
            return C4880b.m14153t0(new FileInputStream(this.f13985d[i9]));
        }
    }

    /* renamed from: A0 */
    public synchronized boolean m14156A0(String str) throws IOException {
        try {
            m14159c0();
            d dVar = this.f13965j.get(str);
            if (dVar != null && dVar.f13979f == null) {
                for (int i9 = 0; i9 < this.f13962g; i9++) {
                    File fileM14190j = dVar.m14190j(i9);
                    if (fileM14190j.exists() && !fileM14190j.delete()) {
                        throw new IOException("failed to delete " + fileM14190j);
                    }
                    this.f13963h -= dVar.f13975b[i9];
                    dVar.f13975b[i9] = 0;
                }
                this.f13966k++;
                this.f13964i.append((CharSequence) f13954w);
                this.f13964i.append(' ');
                this.f13964i.append((CharSequence) str);
                this.f13964i.append('\n');
                this.f13965j.remove(str);
                if (m14167u0()) {
                    this.f13968m.submit(this.f13969n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    /* renamed from: C0 */
    public synchronized void m14157C0(long j9) {
        this.f13961f = j9;
        this.f13968m.submit(this.f13969n);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f13964i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f13965j.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f13979f != null) {
                    dVar.f13979f.m14174a();
                }
            }
            m14158D0();
            m14144f0(this.f13964i);
            this.f13964i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        m14159c0();
        m14158D0();
        m14151p0(this.f13964i);
    }

    /* renamed from: i0 */
    public final synchronized void m14160i0(c cVar, boolean z9) throws IOException {
        d dVar = cVar.f13970a;
        if (dVar.f13979f != cVar) {
            throw new IllegalStateException();
        }
        if (z9 && !dVar.f13978e) {
            for (int i9 = 0; i9 < this.f13962g; i9++) {
                if (!cVar.f13971b[i9]) {
                    cVar.m14174a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i9);
                }
                if (!dVar.m14191k(i9).exists()) {
                    cVar.m14174a();
                    return;
                }
            }
        }
        for (int i10 = 0; i10 < this.f13962g; i10++) {
            File fileM14191k = dVar.m14191k(i10);
            if (!z9) {
                m14149m0(fileM14191k);
            } else if (fileM14191k.exists()) {
                File fileM14190j = dVar.m14190j(i10);
                fileM14191k.renameTo(fileM14190j);
                long j9 = dVar.f13975b[i10];
                long length = fileM14190j.length();
                dVar.f13975b[i10] = length;
                this.f13963h = (this.f13963h - j9) + length;
            }
        }
        this.f13966k++;
        dVar.f13979f = null;
        if (dVar.f13978e || z9) {
            dVar.f13978e = true;
            this.f13964i.append((CharSequence) f13952u);
            this.f13964i.append(' ');
            this.f13964i.append((CharSequence) dVar.f13974a);
            this.f13964i.append((CharSequence) dVar.m14192l());
            this.f13964i.append('\n');
            if (z9) {
                long j10 = this.f13967l;
                this.f13967l = 1 + j10;
                dVar.f13980g = j10;
            }
        } else {
            this.f13965j.remove(dVar.f13974a);
            this.f13964i.append((CharSequence) f13954w);
            this.f13964i.append(' ');
            this.f13964i.append((CharSequence) dVar.f13974a);
            this.f13964i.append('\n');
        }
        m14151p0(this.f13964i);
        if (this.f13963h > this.f13961f || m14167u0()) {
            this.f13968m.submit(this.f13969n);
        }
    }

    public synchronized boolean isClosed() {
        return this.f13964i == null;
    }

    /* renamed from: o0 */
    public final synchronized c m14163o0(String str, long j9) throws IOException {
        m14159c0();
        d dVar = this.f13965j.get(str);
        a aVar = null;
        if (j9 != -1 && (dVar == null || dVar.f13980g != j9)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f13965j.put(str, dVar);
        } else if (dVar.f13979f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f13979f = cVar;
        this.f13964i.append((CharSequence) f13953v);
        this.f13964i.append(' ');
        this.f13964i.append((CharSequence) str);
        this.f13964i.append('\n');
        m14151p0(this.f13964i);
        return cVar;
    }

    /* renamed from: q0 */
    public synchronized e m14164q0(String str) throws IOException {
        Throwable th;
        try {
            try {
                m14159c0();
                d dVar = this.f13965j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f13978e) {
                    return null;
                }
                for (File file : dVar.f13976c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f13966k++;
                this.f13964i.append((CharSequence) f13955x);
                this.f13964i.append(' ');
                this.f13964i.append((CharSequence) str);
                this.f13964i.append('\n');
                if (m14167u0()) {
                    this.f13968m.submit(this.f13969n);
                }
                return new e(this, str, dVar.f13980g, dVar.f13976c, dVar.f13975b, null);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* renamed from: s0 */
    public synchronized long m14166s0() {
        return this.f13961f;
    }

    public synchronized long size() {
        return this.f13963h;
    }

    /* renamed from: z0 */
    public final synchronized void m14171z0() throws IOException {
        try {
            Writer writer = this.f13964i;
            if (writer != null) {
                m14144f0(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13958c), C4882d.f13995a));
            try {
                bufferedWriter.write(f13949r);
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f13960e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f13962g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f13965j.values()) {
                    if (dVar.f13979f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f13974a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f13974a + dVar.m14192l() + '\n');
                    }
                }
                m14144f0(bufferedWriter);
                if (this.f13957b.exists()) {
                    m14140B0(this.f13957b, this.f13959d, true);
                }
                m14140B0(this.f13958c, this.f13957b, false);
                this.f13959d.delete();
                this.f13964i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13957b, true), C4882d.f13995a));
            } catch (Throwable th) {
                m14144f0(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C4880b(File file, int i9, int i10, long j9) {
        this.f13956a = file;
        this.f13960e = i9;
        this.f13957b = new File(file, f13946o);
        this.f13958c = new File(file, f13947p);
        this.f13959d = new File(file, f13948q);
        this.f13962g = i10;
        this.f13961f = j9;
    }

    /* renamed from: B0 */
    public static void m14140B0(File file, File file2, boolean z9) throws IOException {
        if (z9) {
            m14149m0(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* renamed from: f0 */
    public static void m14144f0(Writer writer) throws IOException {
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
    public static void m14151p0(Writer writer) throws IOException {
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
    public static String m14153t0(InputStream inputStream) throws IOException {
        return C4882d.m14205c(new InputStreamReader(inputStream, C4882d.f13996b));
    }

    /* renamed from: v0 */
    public static C4880b m14155v0(File file, int i9, int i10, long j9) throws IOException {
        if (j9 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, f13948q);
        if (file2.exists()) {
            File file3 = new File(file, f13946o);
            if (file3.exists()) {
                file2.delete();
            } else {
                m14140B0(file2, file3, false);
            }
        }
        C4880b c4880b = new C4880b(file, i9, i10, j9);
        if (c4880b.f13957b.exists()) {
            try {
                c4880b.m14169x0();
                c4880b.m14168w0();
                return c4880b;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                c4880b.m14161l0();
            }
        }
        file.mkdirs();
        C4880b c4880b2 = new C4880b(file, i9, i10, j9);
        c4880b2.m14171z0();
        return c4880b2;
    }

    /* renamed from: D0 */
    public final void m14158D0() throws IOException {
        while (this.f13963h > this.f13961f) {
            m14156A0(this.f13965j.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: c0 */
    public final void m14159c0() {
        if (this.f13964i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: n0 */
    public c m14162n0(String str) throws IOException {
        return m14163o0(str, -1L);
    }

    /* renamed from: r0 */
    public File m14165r0() {
        return this.f13956a;
    }

    /* renamed from: u0 */
    public final boolean m14167u0() {
        int i9 = this.f13966k;
        return i9 >= 2000 && i9 >= this.f13965j.size();
    }

    /* renamed from: w0 */
    public final void m14168w0() throws IOException {
        m14149m0(this.f13958c);
        Iterator<d> it = this.f13965j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i9 = 0;
            if (next.f13979f == null) {
                while (i9 < this.f13962g) {
                    this.f13963h += next.f13975b[i9];
                    i9++;
                }
            } else {
                next.f13979f = null;
                while (i9 < this.f13962g) {
                    m14149m0(next.m14190j(i9));
                    m14149m0(next.m14191k(i9));
                    i9++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: x0 */
    public final void m14169x0() throws IOException {
        C4881c c4881c = new C4881c(new FileInputStream(this.f13957b), C4882d.f13995a);
        try {
            String strM14202i = c4881c.m14202i();
            String strM14202i2 = c4881c.m14202i();
            String strM14202i3 = c4881c.m14202i();
            String strM14202i4 = c4881c.m14202i();
            String strM14202i5 = c4881c.m14202i();
            if (!f13949r.equals(strM14202i) || !"1".equals(strM14202i2) || !Integer.toString(this.f13960e).equals(strM14202i3) || !Integer.toString(this.f13962g).equals(strM14202i4) || !"".equals(strM14202i5)) {
                throw new IOException("unexpected journal header: [" + strM14202i + ", " + strM14202i2 + ", " + strM14202i4 + ", " + strM14202i5 + "]");
            }
            int i9 = 0;
            while (true) {
                try {
                    m14170y0(c4881c.m14202i());
                    i9++;
                } catch (EOFException unused) {
                    this.f13966k = i9 - this.f13965j.size();
                    if (c4881c.m14201h()) {
                        m14171z0();
                    } else {
                        this.f13964i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f13957b, true), C4882d.f13995a));
                    }
                    C4882d.m14203a(c4881c);
                    return;
                }
            }
        } catch (Throwable th) {
            C4882d.m14203a(c4881c);
            throw th;
        }
    }

    /* renamed from: y0 */
    public final void m14170y0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i9 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i9);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i9);
            if (iIndexOf == 6 && str.startsWith(f13954w)) {
                this.f13965j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i9, iIndexOf2);
        }
        d dVar = this.f13965j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f13965j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(f13952u)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f13978e = true;
            dVar.f13979f = null;
            dVar.m14194n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(f13953v)) {
            dVar.f13979f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith(f13955x)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: m0 */
    public static void m14149m0(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: l0 */
    public void m14161l0() throws IOException {
        close();
        C4882d.m14204b(this.f13956a);
    }
}
