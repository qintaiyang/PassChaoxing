package cn.fly.tools.xcrash;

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
import xcrash.C41377k;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class FileManager {
    private static final FileManager INSTANCE = new FileManager();
    private String placeholderPrefix = "placeholder";
    private String placeholderCleanSuffix = ".clean.xcrash";
    private String placeholderDirtySuffix = ".dirty.xcrash";
    private String logDir = null;
    private int javaLogCountMax = 0;
    private int nativeLogCountMax = 0;
    private int traceLogCountMax = 1;
    private int placeholderCountMax = 0;
    private int placeholderSizeKb = 0;
    private int delayMs = 0;
    private AtomicInteger unique = new AtomicInteger();

    public boolean appendText(String str, String str2) throws Throwable {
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
            XCrash.getLogger().m8344e("NCRASH", "FileManager appendText failed", exc);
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

    public boolean recycleLogFile(File file) {
        if (file == null) {
            return false;
        }
        if (this.logDir == null || this.placeholderCountMax <= 0) {
            try {
                return file.delete();
            } catch (Exception unused) {
                return false;
            }
        }
        try {
            File[] fileArrListFiles = new File(this.logDir).listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.FileManager.3
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(FileManager.this.placeholderPrefix);
                    sb2.append("_");
                    return str.startsWith(sb2.toString()) && str.endsWith(FileManager.this.placeholderCleanSuffix);
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length >= this.placeholderCountMax) {
                try {
                    return file.delete();
                } catch (Exception unused2) {
                    return false;
                }
            }
            File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.logDir, this.placeholderPrefix, Long.valueOf((new Date().getTime() * 1000) + getNextUnique()), this.placeholderDirtySuffix));
            if (file.renameTo(file2)) {
                return cleanTheDirtyFile(file2);
            }
            try {
                return file.delete();
            } catch (Exception unused3) {
                return false;
            }
        } catch (Exception e11) {
            XCrash.getLogger().m8344e("NCRASH", "FileManager recycleLogFile failed", e11);
            try {
                return file.delete();
            } catch (Exception unused4) {
                return false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc A[Catch: Exception -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x00a9, blocks: (B:37:0x00bc, B:30:0x00a5), top: B:55:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean cleanTheDirtyFile(File file) throws Throwable {
        File file2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        boolean zRenameTo = false;
        try {
            try {
                byte[] bArr = new byte[1024];
                Arrays.fill(bArr, (byte) 0);
                long j11 = this.placeholderSizeKb;
                long length = file.length();
                if (length > this.placeholderSizeKb * 1024) {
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
                                XCrash.getLogger().m8344e("NCRASH", "FileManager cleanTheDirtyFile failed", e);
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
                zRenameTo = file2.renameTo(new File(String.format(Locale.US, "%s/%s_%020d%s", this.logDir, this.placeholderPrefix, Long.valueOf((new Date().getTime() * 1000) + getNextUnique()), this.placeholderCleanSuffix)));
                fileOutputStream.close();
            } catch (Exception e13) {
                e = e13;
                fileOutputStream2 = fileOutputStream;
                XCrash.getLogger().m8344e("NCRASH", "FileManager cleanTheDirtyFile failed", e);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void doMaintain() {
        if (Util.checkAndCreateDir(this.logDir)) {
            File file = new File(this.logDir);
            try {
                doMaintainTombstone(file);
            } catch (Exception e11) {
                XCrash.getLogger().m8344e("NCRASH", "FileManager doMaintainTombstone failed", e11);
            }
            try {
                doMaintainPlaceholder(file);
            } catch (Exception e12) {
                XCrash.getLogger().m8344e("NCRASH", "FileManager doMaintainPlaceholder failed", e12);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009c A[EDGE_INSN: B:55:0x009c->B:32:0x009c BREAK  A[LOOP:0: B:9:0x0021->B:56:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[LOOP:0: B:9:0x0021->B:56:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void doMaintainPlaceholder(File file) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.FileManager.6
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(FileManager.this.placeholderPrefix);
                sb2.append("_");
                return str.startsWith(sb2.toString()) && str.endsWith(FileManager.this.placeholderCleanSuffix);
            }
        });
        if (fileArrListFiles2 == null || (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.FileManager.7
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(FileManager.this.placeholderPrefix);
                sb2.append("_");
                return str.startsWith(sb2.toString()) && str.endsWith(FileManager.this.placeholderDirtySuffix);
            }
        })) == null) {
            return;
        }
        int length = fileArrListFiles2.length;
        int length2 = fileArrListFiles.length;
        int i11 = 0;
        while (length < this.placeholderCountMax) {
            if (length2 > 0) {
                if (cleanTheDirtyFile(fileArrListFiles[length2 - 1])) {
                    length++;
                }
                length2--;
            } else {
                try {
                } catch (Exception unused) {
                    i11++;
                    if (i11 > this.placeholderCountMax * 2) {
                    }
                }
                try {
                    File file2 = new File(String.format(Locale.US, "%s/%s_%020d%s", this.logDir, this.placeholderPrefix, Long.valueOf((new Date().getTime() * 1000) + getNextUnique()), this.placeholderDirtySuffix));
                    if (file2.createNewFile() && cleanTheDirtyFile(file2)) {
                        length++;
                    }
                } catch (Exception unused2) {
                    i11++;
                    if (i11 > this.placeholderCountMax * 2) {
                    }
                }
            }
            i11++;
            if (i11 > this.placeholderCountMax * 2) {
                break;
            }
        }
        if (i11 > 0) {
            fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.FileManager.8
                @Override // java.io.FilenameFilter
                public boolean accept(File file3, String str) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(FileManager.this.placeholderPrefix);
                    sb2.append("_");
                    return str.startsWith(sb2.toString()) && str.endsWith(FileManager.this.placeholderCleanSuffix);
                }
            });
            fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.FileManager.9
                @Override // java.io.FilenameFilter
                public boolean accept(File file3, String str) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(FileManager.this.placeholderPrefix);
                    sb2.append("_");
                    return str.startsWith(sb2.toString()) && str.endsWith(FileManager.this.placeholderDirtySuffix);
                }
            });
        }
        if (fileArrListFiles2 != null && fileArrListFiles2.length > this.placeholderCountMax) {
            for (int i12 = 0; i12 < fileArrListFiles2.length - this.placeholderCountMax; i12++) {
                fileArrListFiles2[i12].delete();
            }
        }
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                file3.delete();
            }
        }
    }

    private void doMaintainTombstone(File file) {
        doMaintainTombstoneType(file, C41377k.f150496m, this.nativeLogCountMax);
        doMaintainTombstoneType(file, C41377k.f150495l, this.javaLogCountMax);
        doMaintainTombstoneType(file, C41377k.f150498o, this.traceLogCountMax);
    }

    private boolean doMaintainTombstoneType(File file, final String str, int i11) {
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.FileManager.4
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                return str2.startsWith("tombstone_") && str2.endsWith(str);
            }
        });
        boolean z11 = true;
        if (fileArrListFiles != null && fileArrListFiles.length > i11) {
            if (i11 > 0) {
                Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: cn.fly.tools.xcrash.FileManager.5
                    @Override // java.util.Comparator
                    public int compare(File file2, File file3) {
                        return file2.getName().compareTo(file3.getName());
                    }
                });
            }
            for (int i12 = 0; i12 < fileArrListFiles.length - i11; i12++) {
                if (!recycleLogFile(fileArrListFiles[i12])) {
                    z11 = false;
                }
            }
        }
        return z11;
    }

    public static FileManager getInstance() {
        return INSTANCE;
    }

    private int getNextUnique() {
        int iIncrementAndGet = this.unique.incrementAndGet();
        if (iIncrementAndGet >= 999) {
            this.unique.set(0);
        }
        return iIncrementAndGet;
    }

    public void initialize(String str, int i11, int i12, int i13, int i14, int i15) {
        File[] fileArrListFiles;
        this.logDir = str;
        this.javaLogCountMax = i11;
        this.nativeLogCountMax = i12;
        this.placeholderCountMax = i13;
        this.placeholderSizeKb = i14;
        this.delayMs = i15;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i21 = 0;
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        if (!name.startsWith("tombstone_")) {
                            if (name.startsWith(this.placeholderPrefix + "_")) {
                                if (name.endsWith(this.placeholderCleanSuffix)) {
                                    i19++;
                                } else if (name.endsWith(this.placeholderDirtySuffix)) {
                                    i21++;
                                }
                            }
                        } else if (name.endsWith(C41377k.f150495l)) {
                            i16++;
                        } else if (name.endsWith(C41377k.f150496m)) {
                            i17++;
                        } else if (!name.endsWith(C41377k.f150497n) && name.endsWith(C41377k.f150498o)) {
                            i18++;
                        }
                    }
                }
                int i22 = this.javaLogCountMax;
                if (i16 <= i22 && i17 <= this.nativeLogCountMax && i18 <= this.traceLogCountMax && i19 == this.placeholderCountMax && i21 == 0) {
                    this.delayMs = -1;
                    return;
                }
                if (i16 <= i22 + 10) {
                    int i23 = this.nativeLogCountMax;
                    if (i17 <= i23 + 10) {
                        int i24 = this.traceLogCountMax;
                        if (i18 <= i24 + 10) {
                            int i25 = this.placeholderCountMax;
                            if (i19 <= i25 + 10 && i21 <= 10) {
                                if (i16 > i22 || i17 > i23 || i18 > i24 || i19 > i25 || i21 > 0) {
                                    this.delayMs = 0;
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                doMaintain();
                this.delayMs = -1;
            }
        } catch (Exception e11) {
            XCrash.getLogger().m8344e("NCRASH", "FileManager init failed", e11);
        }
    }

    public void maintain() {
        int i11;
        if (this.logDir == null || (i11 = this.delayMs) < 0) {
            return;
        }
        try {
            if (i11 == 0) {
                new Thread(new Runnable() { // from class: cn.fly.tools.xcrash.FileManager.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        FileManager.this.doMaintain();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, "xcrash_file_mgr").start();
            } else {
                new Timer("xcrash_file_mgr").schedule(new TimerTask() { // from class: cn.fly.tools.xcrash.FileManager.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        FileManager.this.doMaintain();
                    }
                }, this.delayMs);
            }
        } catch (Exception e11) {
            XCrash.getLogger().m8344e("NCRASH", "FileManager maintain start failed", e11);
        }
    }

    private FileManager() {
    }
}
