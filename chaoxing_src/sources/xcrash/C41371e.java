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
public class C41371e {

    /* renamed from: m */
    public static final C41371e f150442m = new C41371e();

    /* renamed from: a */
    public String f150443a = "placeholder";

    /* renamed from: b */
    public String f150444b = ".clean.xcrash";

    /* renamed from: c */
    public String f150445c = ".dirty.xcrash";

    /* renamed from: d */
    public String f150446d = null;

    /* renamed from: e */
    public int f150447e = 0;

    /* renamed from: f */
    public int f150448f = 0;

    /* renamed from: g */
    public int f150449g = 0;

    /* renamed from: h */
    public int f150450h = 1;

    /* renamed from: i */
    public int f150451i = 0;

    /* renamed from: j */
    public int f150452j = 0;

    /* renamed from: k */
    public int f150453k = 0;

    /* renamed from: l */
    public AtomicInteger f150454l = new AtomicInteger();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$a */
    public class a implements FilenameFilter {
        public a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C41371e.this.f150443a);
            sb2.append("_");
            return str.startsWith(sb2.toString()) && str.endsWith(C41371e.this.f150445c);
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
            C41371e.this.m167510h();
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
            C41371e.this.m167510h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$d */
    public class d implements FilenameFilter {
        public d() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C41371e.this.f150443a);
            sb2.append("_");
            return str.startsWith(sb2.toString()) && str.endsWith(C41371e.this.f150444b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$e */
    public class e implements FilenameFilter {
        public e() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C41371e.this.f150443a);
            sb2.append("_");
            return str.startsWith(sb2.toString()) && str.endsWith(C41371e.this.f150444b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$f */
    public class f implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String f150458a;

        public f(String str) {
            this.f150458a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith("tombstone_") && str.endsWith(this.f150458a);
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
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C41371e.this.f150443a);
            sb2.append("_");
            return str.startsWith(sb2.toString()) && str.endsWith(C41371e.this.f150444b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$i */
    public class i implements FilenameFilter {
        public i() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C41371e.this.f150443a);
            sb2.append("_");
            return str.startsWith(sb2.toString()) && str.endsWith(C41371e.this.f150445c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.e$j */
    public class j implements FilenameFilter {
        public j() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C41371e.this.f150443a);
            sb2.append("_");
            return str.startsWith(sb2.toString()) && str.endsWith(C41371e.this.f150444b);
        }
    }

    /* renamed from: e */
    public boolean m167507e(String str, String str2) throws Throwable {
        Exception exc;
        Throwable th2;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(str, "rws");
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Exception e11) {
            exc = e11;
        }
        try {
            long j11 = 0;
            if (randomAccessFile.length() > 0) {
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                long length = randomAccessFile.length();
                while (length > 0 && map.get(((int) length) - 1) == 0) {
                    length--;
                }
                j11 = length;
            }
            randomAccessFile.seek(j11);
            randomAccessFile.write(str2.getBytes("UTF-8"));
            try {
                randomAccessFile.close();
            } catch (Exception unused) {
            }
            return true;
        } catch (Exception e12) {
            exc = e12;
            randomAccessFile2 = randomAccessFile;
            C41379m.m167577d().mo167497e("xcrash", "FileManager appendText failed", exc);
            if (randomAccessFile2 == null) {
                return false;
            }
            try {
                randomAccessFile2.close();
                return false;
            } catch (Exception unused2) {
                return false;
            }
        } catch (Throwable th4) {
            th2 = th4;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 == null) {
                throw th2;
            }
            try {
                randomAccessFile2.close();
                throw th2;
            } catch (Exception unused3) {
                throw th2;
            }
        }
    }

    /* renamed from: q */
    public boolean m167518q(File file) {
        if (file == null) {
            return false;
        }
        if (this.f150446d == null || this.f150451i <= 0) {
            try {
                return file.delete();
            } catch (Exception unused) {
                return false;
            }
        }
        try {
            File[] fileArrListFiles = new File(this.f150446d).listFiles(new e());
            if (fileArrListFiles != null && fileArrListFiles.length >= this.f150451i) {
                try {
                    return file.delete();
                } catch (Exception unused2) {
                    return false;
                }
            }
            File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.f150446d, this.f150443a, Long.valueOf((new Date().getTime() * 1000) + m167514m()), this.f150445c));
            if (file.renameTo(file2)) {
                return m167508f(file2);
            }
            try {
                return file.delete();
            } catch (Exception unused3) {
                return false;
            }
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "FileManager recycleLogFile failed", e11);
            try {
                return file.delete();
            } catch (Exception unused4) {
                return false;
            }
        }
    }

    /* renamed from: l */
    public static C41371e m167506l() {
        return f150442m;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc A[Catch: Exception -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x00a9, blocks: (B:37:0x00bc, B:30:0x00a5), top: B:55:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m167508f(File file) throws Throwable {
        File file2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        boolean zRenameTo = false;
        try {
            try {
                byte[] bArr = new byte[1024];
                Arrays.fill(bArr, (byte) 0);
                long j11 = this.f150452j;
                long length = file.length();
                if (length > this.f150452j * 1024) {
                    j11 = length / 1024;
                    if (length % 1024 != 0) {
                        j11++;
                    }
                }
                fileOutputStream = new FileOutputStream(file.getAbsoluteFile(), false);
                int i11 = 0;
                while (i11 < j11) {
                    i11++;
                    if (i11 == j11) {
                        try {
                            try {
                                if (length % 1024 != 0) {
                                    fileOutputStream.write(bArr, 0, (int) (length % 1024));
                                }
                            } catch (Exception e11) {
                                e = e11;
                                file2 = file;
                                fileOutputStream2 = fileOutputStream;
                                C41379m.m167577d().mo167497e("xcrash", "FileManager cleanTheDirtyFile failed", e);
                                if (fileOutputStream2 != null) {
                                }
                                if (!zRenameTo) {
                                }
                                return zRenameTo;
                            }
                        } catch (Throwable th2) {
                            th = th2;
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
            } catch (Exception e12) {
                e = e12;
                file2 = file;
            }
            try {
                zRenameTo = file2.renameTo(new File(String.format(Locale.US, "%s/%s_%020d%s", this.f150446d, this.f150443a, Long.valueOf((new Date().getTime() * 1000) + m167514m()), this.f150444b)));
                fileOutputStream.close();
            } catch (Exception e13) {
                e = e13;
                fileOutputStream2 = fileOutputStream;
                C41379m.m167577d().mo167497e("xcrash", "FileManager cleanTheDirtyFile failed", e);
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
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File m167509g(String str) {
        String str2 = this.f150446d;
        if (str2 == null || !C41377k.m167545a(str2)) {
            return null;
        }
        File file = new File(str);
        File[] fileArrListFiles = new File(this.f150446d).listFiles(new d());
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            while (true) {
                if (length > 0) {
                    File file2 = fileArrListFiles[length - 1];
                    try {
                    } catch (Exception e11) {
                        C41379m.m167577d().mo167497e("xcrash", "FileManager createLogFile by renameTo failed", e11);
                    }
                    if (file2.renameTo(file)) {
                        break;
                    }
                    file2.delete();
                    length--;
                } else {
                    try {
                        if (!file.createNewFile()) {
                            C41379m.m167577d().mo167496e("xcrash", "FileManager createLogFile by createNewFile failed, file already exists");
                            return null;
                        }
                    } catch (Exception e12) {
                        C41379m.m167577d().mo167497e("xcrash", "FileManager createLogFile by createNewFile failed", e12);
                        return null;
                    }
                }
            }
        }
        return file;
    }

    /* renamed from: h */
    public final void m167510h() {
        if (C41377k.m167545a(this.f150446d)) {
            File file = new File(this.f150446d);
            try {
                m167512j(file);
            } catch (Exception e11) {
                C41379m.m167577d().mo167497e("xcrash", "FileManager doMaintainTombstone failed", e11);
            }
            try {
                m167511i(file);
            } catch (Exception e12) {
                C41379m.m167577d().mo167497e("xcrash", "FileManager doMaintainPlaceholder failed", e12);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009c A[EDGE_INSN: B:55:0x009c->B:32:0x009c BREAK  A[LOOP:0: B:9:0x0021->B:56:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[LOOP:0: B:9:0x0021->B:56:?, LOOP_END, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m167511i(File file) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2 = file.listFiles(new h());
        if (fileArrListFiles2 == null || (fileArrListFiles = file.listFiles(new i())) == null) {
            return;
        }
        int length = fileArrListFiles2.length;
        int length2 = fileArrListFiles.length;
        int i11 = 0;
        while (length < this.f150451i) {
            if (length2 > 0) {
                if (m167508f(fileArrListFiles[length2 - 1])) {
                    length++;
                }
                length2--;
            } else {
                try {
                } catch (Exception unused) {
                    i11++;
                    if (i11 > this.f150451i * 2) {
                    }
                }
                try {
                    File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.f150446d, this.f150443a, Long.valueOf((new Date().getTime() * 1000) + m167514m()), this.f150445c));
                    if (file2.createNewFile() && m167508f(file2)) {
                        length++;
                    }
                } catch (Exception unused2) {
                    i11++;
                    if (i11 > this.f150451i * 2) {
                    }
                }
            }
            i11++;
            if (i11 > this.f150451i * 2) {
                break;
            }
        }
        if (i11 > 0) {
            fileArrListFiles2 = file.listFiles(new j());
            fileArrListFiles = file.listFiles(new a());
        }
        if (fileArrListFiles2 != null && fileArrListFiles2.length > this.f150451i) {
            for (int i12 = 0; i12 < fileArrListFiles2.length - this.f150451i; i12++) {
                fileArrListFiles2[i12].delete();
            }
        }
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                file3.delete();
            }
        }
    }

    /* renamed from: j */
    public final void m167512j(File file) {
        m167513k(file, C41377k.f150496m, this.f150448f);
        m167513k(file, C41377k.f150495l, this.f150447e);
        m167513k(file, C41377k.f150497n, this.f150449g);
        m167513k(file, C41377k.f150498o, this.f150450h);
    }

    /* renamed from: k */
    public final boolean m167513k(File file, String str, int i11) {
        File[] fileArrListFiles = file.listFiles(new f(str));
        boolean z11 = true;
        if (fileArrListFiles != null && fileArrListFiles.length > i11) {
            if (i11 > 0) {
                Arrays.sort(fileArrListFiles, new g());
            }
            for (int i12 = 0; i12 < fileArrListFiles.length - i11; i12++) {
                if (!m167518q(fileArrListFiles[i12])) {
                    z11 = false;
                }
            }
        }
        return z11;
    }

    /* renamed from: m */
    public final int m167514m() {
        int iIncrementAndGet = this.f150454l.incrementAndGet();
        if (iIncrementAndGet >= 999) {
            this.f150454l.set(0);
        }
        return iIncrementAndGet;
    }

    /* renamed from: n */
    public void m167515n(String str, int i11, int i12, int i13, int i14, int i15, int i16) {
        File[] fileArrListFiles;
        this.f150446d = str;
        this.f150447e = i11;
        this.f150448f = i12;
        this.f150449g = i13;
        this.f150451i = i14;
        this.f150452j = i15;
        this.f150453k = i16;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        if (!name.startsWith("tombstone_")) {
                            if (name.startsWith(this.f150443a + "_")) {
                                if (name.endsWith(this.f150444b)) {
                                    i22++;
                                } else if (name.endsWith(this.f150445c)) {
                                    i23++;
                                }
                            }
                        } else if (name.endsWith(C41377k.f150495l)) {
                            i17++;
                        } else if (name.endsWith(C41377k.f150496m)) {
                            i18++;
                        } else if (name.endsWith(C41377k.f150497n)) {
                            i19++;
                        } else if (name.endsWith(C41377k.f150498o)) {
                            i21++;
                        }
                    }
                }
                int i24 = this.f150447e;
                if (i17 <= i24 && i18 <= this.f150448f && i19 <= this.f150449g && i21 <= this.f150450h && i22 == this.f150451i && i23 == 0) {
                    this.f150453k = -1;
                    return;
                }
                if (i17 <= i24 + 10) {
                    int i25 = this.f150448f;
                    if (i18 <= i25 + 10) {
                        int i26 = this.f150449g;
                        if (i19 <= i26 + 10) {
                            int i27 = this.f150450h;
                            if (i21 <= i27 + 10) {
                                int i28 = this.f150451i;
                                if (i22 <= i28 + 10 && i23 <= 10) {
                                    if (i17 > i24 || i18 > i25 || i19 > i26 || i21 > i27 || i22 > i28 || i23 > 0) {
                                        this.f150453k = 0;
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
                m167510h();
                this.f150453k = -1;
            }
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "FileManager init failed", e11);
        }
    }

    /* renamed from: o */
    public void m167516o() {
        int i11;
        if (this.f150446d == null || (i11 = this.f150453k) < 0) {
            return;
        }
        try {
            if (i11 == 0) {
                new Thread(new b(), "xcrash_file_mgr").start();
            } else {
                new Timer("xcrash_file_mgr").schedule(new c(), this.f150453k);
            }
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "FileManager maintain start failed", e11);
        }
    }

    /* renamed from: p */
    public boolean m167517p() {
        if (!C41377k.m167545a(this.f150446d)) {
            return false;
        }
        try {
            return m167513k(new File(this.f150446d), C41377k.f150497n, this.f150449g);
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "FileManager maintainAnr failed", e11);
            return false;
        }
    }
}
