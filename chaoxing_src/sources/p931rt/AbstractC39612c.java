package p931rt;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.videoplayer.cache2.VideoCache;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p897qt.C39321a;
import pt.C39134c;
import yt.C41765c;
import yt.C41771i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC39612c implements InterfaceC39614e {

    /* renamed from: a */
    public final ExecutorService f143788a = Executors.newSingleThreadExecutor();

    /* renamed from: f */
    public abstract boolean mo160815f(File file, long totalSize, int totalCount);

    @Override // p931rt.InterfaceC39614e
    /* renamed from: a */
    public void mo160812a(final Context context) {
        this.f143788a.submit(new Callable() { // from class: rt.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC39612c.m160810e(context);
            }
        });
    }

    /* renamed from: d */
    public static /* synthetic */ Void m160809d(AbstractC39612c abstractC39612c, Context context, VideoCache videoCache) {
        abstractC39612c.getClass();
        try {
            abstractC39612c.m160816h(context, videoCache);
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static /* synthetic */ Void m160810e(Context context) {
        C39134c.m159354k().mo158607c(context);
        C39321a.m160038d().m160040b(context);
        return null;
    }

    /* renamed from: g */
    public static long m160811g(File file) {
        File[] fileArrListFiles;
        if (file.isFile()) {
            return file.length();
        }
        int i11 = 0;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            int length = fileArrListFiles.length;
            int iM160811g = 0;
            while (i11 < length) {
                iM160811g = (int) (iM160811g + m160811g(fileArrListFiles[i11]));
                i11++;
            }
            i11 = iM160811g;
        }
        return i11;
    }

    @Override // p931rt.InterfaceC39614e
    /* renamed from: b */
    public void mo160813b(Context context, final VideoCache cache) {
        final Context applicationContext = context.getApplicationContext();
        this.f143788a.submit(new Callable() { // from class: rt.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC39612c.m160809d(this.f143785a, applicationContext, cache);
            }
        });
    }

    @Override // p931rt.InterfaceC39614e
    /* renamed from: c */
    public long mo160814c(Context context) {
        try {
            return m160811g(new File(C41771i.m168980c(context.getApplicationContext())));
        } catch (Throwable th2) {
            th2.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: h */
    public final void m160816h(Context context, VideoCache cache) {
        long j11 = 0;
        int i11 = 0;
        for (VideoCache videoCache : C39321a.m160038d().m160042e(context)) {
            if (cache == null || !TextUtils.equals(cache.getCacheId(), videoCache.getCacheId())) {
                String cacheDir = videoCache.getCacheDir();
                if (!TextUtils.isEmpty(cacheDir)) {
                    File file = new File(cacheDir);
                    long jM160811g = m160811g(file);
                    j11 += jM160811g;
                    int i12 = i11 + 1;
                    if (!mo160815f(file, j11, i12)) {
                        C41765c.m168907a(file);
                        C39321a.m160038d().m160041c(context, videoCache.getCacheId());
                        j11 -= jM160811g;
                    } else {
                        i11 = i12;
                    }
                }
            }
        }
    }
}
