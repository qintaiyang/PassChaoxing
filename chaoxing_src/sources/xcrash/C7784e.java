package xcrash;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7784e {

    /* renamed from: m */
    public static final C7784e f24089m = new C7784e();

    /* renamed from: a */
    public String f24090a = "placeholder";

    /* renamed from: b */
    public String f24091b = ".clean.xcrash";

    /* renamed from: c */
    public String f24092c = ".dirty.xcrash";

    /* renamed from: d */
    public String f24093d = null;

    /* renamed from: e */
    public int f24094e = 0;

    /* renamed from: f */
    public int f24095f = 0;

    /* renamed from: g */
    public int f24096g = 0;

    /* renamed from: h */
    public int f24097h = 1;

    /* renamed from: i */
    public int f24098i = 0;

    /* renamed from: j */
    public int f24099j = 0;

    /* renamed from: k */
    public int f24100k = 0;

    /* renamed from: l */
    public AtomicInteger f24101l = new AtomicInteger();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$a */
    public class a implements FilenameFilter {
        public a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(C7784e.this.f24090a);
            sb.append("_");
            return str.startsWith(sb.toString()) && str.endsWith(C7784e.this.f24092c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: xcrash.e$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7784e.this.m25623h();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$c */
    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C7784e.this.m25623h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$d */
    public class d implements FilenameFilter {
        public d() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(C7784e.this.f24090a);
            sb.append("_");
            return str.startsWith(sb.toString()) && str.endsWith(C7784e.this.f24091b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$e */
    public class e implements FilenameFilter {
        public e() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(C7784e.this.f24090a);
            sb.append("_");
            return str.startsWith(sb.toString()) && str.endsWith(C7784e.this.f24091b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$f */
    public class f implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String f24105a;

        public f(String str) {
            this.f24105a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith("tombstone_") && str.endsWith(this.f24105a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$g */
    public class g implements Comparator<File> {
        public g() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return file.getName().compareTo(file2.getName());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$h */
    public class h implements FilenameFilter {
        public h() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(C7784e.this.f24090a);
            sb.append("_");
            return str.startsWith(sb.toString()) && str.endsWith(C7784e.this.f24091b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$i */
    public class i implements FilenameFilter {
        public i() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(C7784e.this.f24090a);
            sb.append("_");
            return str.startsWith(sb.toString()) && str.endsWith(C7784e.this.f24092c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$j */
    public class j implements FilenameFilter {
        public j() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(C7784e.this.f24090a);
            sb.append("_");
            return str.startsWith(sb.toString()) && str.endsWith(C7784e.this.f24091b);
        }
    }

    /* renamed from: e */
    public boolean m25620e(String str, String str2) throws Throwable {
        Exception exc;
        Throwable th;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "rws");
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            exc = e10;
        }
        try {
            long j9 = 0;
            if (randomAccessFile.length() > 0) {
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                long length = randomAccessFile.length();
                while (length > 0 && map.get(((int) length) - 1) == 0) {
                    length--;
                }
                j9 = length;
            }
            randomAccessFile.seek(j9);
            randomAccessFile.write(str2.getBytes("UTF-8"));
            try {
                randomAccessFile.close();
            } catch (Exception unused) {
            }
            return true;
        } catch (Exception e11) {
            exc = e11;
            randomAccessFile2 = randomAccessFile;
            C7792m.m25690d().mo25610e("xcrash", "FileManager appendText failed", exc);
            if (randomAccessFile2 == null) {
                return false;
            }
            try {
                randomAccessFile2.close();
                return false;
            } catch (Exception unused2) {
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 == null) {
                throw th;
            }
            try {
                randomAccessFile2.close();
                throw th;
            } catch (Exception unused3) {
                throw th;
            }
        }
    }

    /* renamed from: q */
    public boolean m25631q(File file) {
        if (file == null) {
            return false;
        }
        if (this.f24093d == null || this.f24098i <= 0) {
            try {
                return file.delete();
            } catch (Exception unused) {
                return false;
            }
        }
        try {
            File[] fileArrListFiles = new File(this.f24093d).listFiles(new e());
            if (fileArrListFiles != null && fileArrListFiles.length >= this.f24098i) {
                try {
                    return file.delete();
                } catch (Exception unused2) {
                    return false;
                }
            }
            File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.f24093d, this.f24090a, Long.valueOf((new Date().getTime() * 1000) + m25627m()), this.f24092c));
            if (file.renameTo(file2)) {
                return m25621f(file2);
            }
            try {
                return file.delete();
            } catch (Exception unused3) {
                return false;
            }
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "FileManager recycleLogFile failed", e10);
            try {
                return file.delete();
            } catch (Exception unused4) {
                return false;
            }
        }
    }

    /* renamed from: l */
    public static C7784e m25619l() {
        return f24089m;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc A[Catch: Exception -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x00a9, blocks: (B:37:0x00bc, B:30:0x00a5), top: B:55:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m25621f(File file) throws Throwable {
        File file2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        boolean zRenameTo = false;
        try {
            try {
                byte[] bArr = new byte[1024];
                Arrays.fill(bArr, (byte) 0);
                long j9 = this.f24099j;
                long length = file.length();
                if (length > this.f24099j * 1024) {
                    j9 = length / 1024;
                    if (length % 1024 != 0) {
                        j9++;
                    }
                }
                fileOutputStream = new FileOutputStream(file.getAbsoluteFile(), false);
                int i9 = 0;
                while (i9 < j9) {
                    i9++;
                    if (i9 == j9) {
                        try {
                            try {
                                if (length % 1024 != 0) {
                                    fileOutputStream.write(bArr, 0, (int) (length % 1024));
                                }
                            } catch (Exception e10) {
                                e = e10;
                                file2 = file;
                                fileOutputStream2 = fileOutputStream;
                                C7792m.m25690d().mo25610e("xcrash", "FileManager cleanTheDirtyFile failed", e);
                                if (fileOutputStream2 != null) {
                                }
                                if (!zRenameTo) {
                                }
                                return zRenameTo;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    fileOutputStream.write(bArr);
                }
                fileOutputStream.flush();
                file2 = file;
            } catch (Exception e11) {
                e = e11;
                file2 = file;
            }
            try {
                zRenameTo = file2.renameTo(new File(String.format(Locale.US, "%s/%s_%020d%s", this.f24093d, this.f24090a, Long.valueOf((new Date().getTime() * 1000) + m25627m()), this.f24091b)));
                fileOutputStream.close();
            } catch (Exception e12) {
                e = e12;
                fileOutputStream2 = fileOutputStream;
                C7792m.m25690d().mo25610e("xcrash", "FileManager cleanTheDirtyFile failed", e);
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                if (!zRenameTo) {
                }
                return zRenameTo;
            }
            if (!zRenameTo) {
                try {
                    file2.delete();
                } catch (Exception unused2) {
                }
            }
            return zRenameTo;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File m25622g(String str) {
        String str2 = this.f24093d;
        if (str2 == null || !C7790k.m25658a(str2)) {
            return null;
        }
        File file = new File(str);
        File[] fileArrListFiles = new File(this.f24093d).listFiles(new d());
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            while (true) {
                if (length > 0) {
                    File file2 = fileArrListFiles[length - 1];
                    try {
                    } catch (Exception e10) {
                        C7792m.m25690d().mo25610e("xcrash", "FileManager createLogFile by renameTo failed", e10);
                    }
                    if (file2.renameTo(file)) {
                        break;
                    }
                    file2.delete();
                    length--;
                } else {
                    try {
                        if (!file.createNewFile()) {
                            C7792m.m25690d().mo25609e("xcrash", "FileManager createLogFile by createNewFile failed, file already exists");
                            return null;
                        }
                    } catch (Exception e11) {
                        C7792m.m25690d().mo25610e("xcrash", "FileManager createLogFile by createNewFile failed", e11);
                        return null;
                    }
                }
            }
        }
        return file;
    }

    /* renamed from: h */
    public final void m25623h() {
        if (C7790k.m25658a(this.f24093d)) {
            File file = new File(this.f24093d);
            try {
                m25625j(file);
            } catch (Exception e10) {
                C7792m.m25690d().mo25610e("xcrash", "FileManager doMaintainTombstone failed", e10);
            }
            try {
                m25624i(file);
            } catch (Exception e11) {
                C7792m.m25690d().mo25610e("xcrash", "FileManager doMaintainPlaceholder failed", e11);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009c A[EDGE_INSN: B:55:0x009c->B:32:0x009c BREAK  A[LOOP:0: B:9:0x0021->B:56:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[LOOP:0: B:9:0x0021->B:56:?, LOOP_END, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m25624i(File file) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2 = file.listFiles(new h());
        if (fileArrListFiles2 == null || (fileArrListFiles = file.listFiles(new i())) == null) {
            return;
        }
        int length = fileArrListFiles2.length;
        int length2 = fileArrListFiles.length;
        int i9 = 0;
        while (length < this.f24098i) {
            if (length2 > 0) {
                if (m25621f(fileArrListFiles[length2 - 1])) {
                    length++;
                }
                length2--;
            } else {
                try {
                } catch (Exception unused) {
                    i9++;
                    if (i9 > this.f24098i * 2) {
                    }
                }
                try {
                    File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.f24093d, this.f24090a, Long.valueOf((new Date().getTime() * 1000) + m25627m()), this.f24092c));
                    if (file2.createNewFile() && m25621f(file2)) {
                        length++;
                    }
                } catch (Exception unused2) {
                    i9++;
                    if (i9 > this.f24098i * 2) {
                    }
                }
            }
            i9++;
            if (i9 > this.f24098i * 2) {
                break;
            }
        }
        if (i9 > 0) {
            fileArrListFiles2 = file.listFiles(new j());
            fileArrListFiles = file.listFiles(new a());
        }
        if (fileArrListFiles2 != null && fileArrListFiles2.length > this.f24098i) {
            for (int i10 = 0; i10 < fileArrListFiles2.length - this.f24098i; i10++) {
                fileArrListFiles2[i10].delete();
            }
        }
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                file3.delete();
            }
        }
    }

    /* renamed from: j */
    public final void m25625j(File file) {
        m25626k(file, C7790k.f24143m, this.f24095f);
        m25626k(file, C7790k.f24142l, this.f24094e);
        m25626k(file, C7790k.f24144n, this.f24096g);
        m25626k(file, C7790k.f24145o, this.f24097h);
    }

    /* renamed from: k */
    public final boolean m25626k(File file, String str, int i9) {
        File[] fileArrListFiles = file.listFiles(new f(str));
        boolean z9 = true;
        if (fileArrListFiles != null && fileArrListFiles.length > i9) {
            if (i9 > 0) {
                Arrays.sort(fileArrListFiles, new g());
            }
            for (int i10 = 0; i10 < fileArrListFiles.length - i9; i10++) {
                if (!m25631q(fileArrListFiles[i10])) {
                    z9 = false;
                }
            }
        }
        return z9;
    }

    /* renamed from: m */
    public final int m25627m() {
        int iIncrementAndGet = this.f24101l.incrementAndGet();
        if (iIncrementAndGet >= 999) {
            this.f24101l.set(0);
        }
        return iIncrementAndGet;
    }

    /* renamed from: n */
    public void m25628n(String str, int i9, int i10, int i11, int i12, int i13, int i14) {
        File[] fileArrListFiles;
        this.f24093d = str;
        this.f24094e = i9;
        this.f24095f = i10;
        this.f24096g = i11;
        this.f24098i = i12;
        this.f24099j = i13;
        this.f24100k = i14;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        if (!name.startsWith("tombstone_")) {
                            if (name.startsWith(this.f24090a + "_")) {
                                if (name.endsWith(this.f24091b)) {
                                    i19++;
                                } else if (name.endsWith(this.f24092c)) {
                                    i20++;
                                }
                            }
                        } else if (name.endsWith(C7790k.f24142l)) {
                            i15++;
                        } else if (name.endsWith(C7790k.f24143m)) {
                            i16++;
                        } else if (name.endsWith(C7790k.f24144n)) {
                            i17++;
                        } else if (name.endsWith(C7790k.f24145o)) {
                            i18++;
                        }
                    }
                }
                int i21 = this.f24094e;
                if (i15 <= i21 && i16 <= this.f24095f && i17 <= this.f24096g && i18 <= this.f24097h && i19 == this.f24098i && i20 == 0) {
                    this.f24100k = -1;
                    return;
                }
                if (i15 <= i21 + 10) {
                    int i22 = this.f24095f;
                    if (i16 <= i22 + 10) {
                        int i23 = this.f24096g;
                        if (i17 <= i23 + 10) {
                            int i24 = this.f24097h;
                            if (i18 <= i24 + 10) {
                                int i25 = this.f24098i;
                                if (i19 <= i25 + 10 && i20 <= 10) {
                                    if (i15 > i21 || i16 > i22 || i17 > i23 || i18 > i24 || i19 > i25 || i20 > 0) {
                                        this.f24100k = 0;
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
                m25623h();
                this.f24100k = -1;
            }
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "FileManager init failed", e10);
        }
    }

    /* renamed from: o */
    public void m25629o() {
        int i9;
        if (this.f24093d == null || (i9 = this.f24100k) < 0) {
            return;
        }
        try {
            if (i9 == 0) {
                new Thread(new b(), "xcrash_file_mgr").start();
            } else {
                new Timer("xcrash_file_mgr").schedule(new c(), this.f24100k);
            }
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "FileManager maintain start failed", e10);
        }
    }

    /* renamed from: p */
    public boolean m25630p() {
        if (!C7790k.m25658a(this.f24093d)) {
            return false;
        }
        try {
            return m25626k(new File(this.f24093d), C7790k.f24144n, this.f24096g);
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "FileManager maintainAnr failed", e10);
            return false;
        }
    }
}
