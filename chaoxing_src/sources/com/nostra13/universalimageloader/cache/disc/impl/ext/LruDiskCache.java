package com.nostra13.universalimageloader.cache.disc.impl.ext;

import android.graphics.Bitmap;
import com.nostra13.universalimageloader.cache.disc.DiskCache;
import com.nostra13.universalimageloader.cache.disc.impl.ext.DiskLruCache;
import com.nostra13.universalimageloader.cache.disc.naming.FileNameGenerator;
import com.nostra13.universalimageloader.utils.C29838L;
import com.nostra13.universalimageloader.utils.IoUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LruDiskCache implements DiskCache {
    public static final int DEFAULT_BUFFER_SIZE = 32768;
    public static final Bitmap.CompressFormat DEFAULT_COMPRESS_FORMAT = Bitmap.CompressFormat.PNG;
    public static final int DEFAULT_COMPRESS_QUALITY = 100;
    private static final String ERROR_ARG_NEGATIVE = " argument must be positive number";
    private static final String ERROR_ARG_NULL = " argument must be not null";
    protected int bufferSize;
    protected DiskLruCache cache;
    protected Bitmap.CompressFormat compressFormat;
    protected int compressQuality;
    protected final FileNameGenerator fileNameGenerator;
    private File reserveCacheDir;

    public LruDiskCache(File file, FileNameGenerator fileNameGenerator, long j11) throws IOException {
        this(file, null, fileNameGenerator, j11, 0);
    }

    private void initCache(File file, File file2, long j11, int i11) throws IOException {
        LruDiskCache lruDiskCache;
        try {
            this.cache = DiskLruCache.open(file, 1, 1, j11, i11);
        } catch (IOException e11) {
            C29838L.m120757e(e11);
            if (file2 != null) {
                lruDiskCache = this;
                lruDiskCache.initCache(file2, null, j11, i11);
            } else {
                lruDiskCache = this;
            }
            if (lruDiskCache.cache == null) {
                throw e11;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.nostra13.universalimageloader.cache.disc.impl.ext.DiskLruCache$Snapshot] */
    @Override // com.nostra13.universalimageloader.cache.disc.DiskCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File get(String str) throws Throwable {
        Throwable th2;
        DiskLruCache.Snapshot snapshot;
        File file = null;
        try {
            try {
                snapshot = this.cache.get(getKey(str));
                if (snapshot != null) {
                    try {
                        file = snapshot.getFile(0);
                    } catch (IOException e11) {
                        e = e11;
                        C29838L.m120757e(e);
                        if (snapshot != null) {
                            snapshot.close();
                        }
                        return null;
                    }
                }
                if (snapshot != null) {
                    snapshot.close();
                }
                return file;
            } catch (Throwable th3) {
                th2 = th3;
                if (str != 0) {
                    str.close();
                }
                throw th2;
            }
        } catch (IOException e12) {
            e = e12;
            snapshot = null;
        } catch (Throwable th4) {
            th2 = th4;
            str = 0;
            if (str != 0) {
            }
            throw th2;
        }
    }

    @Override // com.nostra13.universalimageloader.cache.disc.DiskCache
    public boolean save(String str, InputStream inputStream, IoUtils.CopyListener copyListener) throws IOException {
        DiskLruCache.Editor editorEdit = this.cache.edit(getKey(str));
        if (editorEdit == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(editorEdit.newOutputStream(0), this.bufferSize);
        try {
            boolean zCopyStream = IoUtils.copyStream(inputStream, bufferedOutputStream, copyListener, this.bufferSize);
            IoUtils.closeSilently(bufferedOutputStream);
            if (zCopyStream) {
                editorEdit.commit();
                return zCopyStream;
            }
            editorEdit.abort();
            return zCopyStream;
        } catch (Throwable th2) {
            IoUtils.closeSilently(bufferedOutputStream);
            editorEdit.abort();
            throw th2;
        }
    }

    public LruDiskCache(File file, File file2, FileNameGenerator fileNameGenerator, long j11, int i11) throws IOException {
        this.bufferSize = 32768;
        this.compressFormat = DEFAULT_COMPRESS_FORMAT;
        this.compressQuality = 100;
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (j11 < 0) {
            throw new IllegalArgumentException("cacheMaxSize argument must be positive number");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("cacheMaxFileCount argument must be positive number");
        }
        if (fileNameGenerator == null) {
            throw new IllegalArgumentException("fileNameGenerator argument must be not null");
        }
        long j12 = j11 == 0 ? Long.MAX_VALUE : j11;
        int i12 = i11 == 0 ? Integer.MAX_VALUE : i11;
        this.reserveCacheDir = file2;
        this.fileNameGenerator = fileNameGenerator;
        initCache(file, file2, j12, i12);
    }

    private String getKey(String str) {
        return this.fileNameGenerator.generate(str);
    }

    @Override // com.nostra13.universalimageloader.cache.disc.DiskCache
    public void clear() {
        try {
            this.cache.delete();
        } catch (IOException e11) {
            C29838L.m120757e(e11);
        }
        try {
            initCache(this.cache.getDirectory(), this.reserveCacheDir, this.cache.getMaxSize(), this.cache.getMaxFileCount());
        } catch (IOException e12) {
            C29838L.m120757e(e12);
        }
    }

    @Override // com.nostra13.universalimageloader.cache.disc.DiskCache
    public void close() {
        try {
            this.cache.close();
        } catch (IOException e11) {
            C29838L.m120757e(e11);
        }
        this.cache = null;
    }

    @Override // com.nostra13.universalimageloader.cache.disc.DiskCache
    public File getDirectory() {
        return this.cache.getDirectory();
    }

    @Override // com.nostra13.universalimageloader.cache.disc.DiskCache
    public boolean remove(String str) {
        try {
            return this.cache.remove(getKey(str));
        } catch (IOException e11) {
            C29838L.m120757e(e11);
            return false;
        }
    }

    public void setBufferSize(int i11) {
        this.bufferSize = i11;
    }

    public void setCompressFormat(Bitmap.CompressFormat compressFormat) {
        this.compressFormat = compressFormat;
    }

    public void setCompressQuality(int i11) {
        this.compressQuality = i11;
    }

    @Override // com.nostra13.universalimageloader.cache.disc.DiskCache
    public boolean save(String str, Bitmap bitmap) throws IOException {
        DiskLruCache.Editor editorEdit = this.cache.edit(getKey(str));
        if (editorEdit == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(editorEdit.newOutputStream(0), this.bufferSize);
        try {
            boolean zCompress = bitmap.compress(this.compressFormat, this.compressQuality, bufferedOutputStream);
            if (zCompress) {
                editorEdit.commit();
                return zCompress;
            }
            editorEdit.abort();
            return zCompress;
        } finally {
            IoUtils.closeSilently(bufferedOutputStream);
        }
    }
}
