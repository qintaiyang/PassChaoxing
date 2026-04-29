package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32214t {

    /* renamed from: a */
    private static final Set<String> f124246a = Collections.synchronizedSet(new HashSet());

    /* renamed from: a */
    private Context f124247a;

    /* renamed from: a */
    private RandomAccessFile f124248a;

    /* renamed from: a */
    private String f124249a;

    /* renamed from: a */
    private FileLock f124250a;

    /* renamed from: a */
    public static C32214t m131242a(Context context, File file) throws IOException {
        AbstractC31818b.m128239c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        Set<String> set = f124246a;
        if (!set.add(str)) {
            throw new IOException("abtain lock failure");
        }
        C32214t c32214t = new C32214t(context);
        c32214t.f124249a = str;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            c32214t.f124248a = randomAccessFile;
            c32214t.f124250a = randomAccessFile.getChannel().lock();
            AbstractC31818b.m128239c("Locked: " + str + " :" + c32214t.f124250a);
            if (c32214t.f124250a == null) {
                RandomAccessFile randomAccessFile2 = c32214t.f124248a;
                if (randomAccessFile2 != null) {
                    C32217w.m131249a(randomAccessFile2);
                }
                set.remove(c32214t.f124249a);
            }
            return c32214t;
        } catch (Throwable th2) {
            if (c32214t.f124250a == null) {
                RandomAccessFile randomAccessFile3 = c32214t.f124248a;
                if (randomAccessFile3 != null) {
                    C32217w.m131249a(randomAccessFile3);
                }
                f124246a.remove(c32214t.f124249a);
            }
            throw th2;
        }
    }

    private C32214t(Context context) {
        this.f124247a = context;
    }

    /* renamed from: a */
    public void m131243a() throws IOException {
        AbstractC31818b.m128239c("unLock: " + this.f124250a);
        FileLock fileLock = this.f124250a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f124250a.release();
            } catch (IOException unused) {
            }
            this.f124250a = null;
        }
        RandomAccessFile randomAccessFile = this.f124248a;
        if (randomAccessFile != null) {
            C32217w.m131249a(randomAccessFile);
        }
        f124246a.remove(this.f124249a);
    }
}
