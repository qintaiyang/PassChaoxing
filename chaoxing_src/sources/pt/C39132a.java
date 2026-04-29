package pt;

import android.content.Context;
import com.chaoxing.videoplayer.cache2.GlobalVideoCacheConfig;
import com.chaoxing.videoplayer.cache2.VideoCache;
import p931rt.C39613d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39132a {

    /* renamed from: a */
    public static final long f142282a = 2097152;

    /* renamed from: b */
    public static GlobalVideoCacheConfig f142283b = m159348c();

    /* renamed from: c */
    public static final C39613d f142284c = new C39613d();

    /* renamed from: a */
    public static void m159346a(Context context, VideoCache cache) {
        try {
            f142284c.mo160813b(context, cache);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m159347b(Context context) {
        f142284c.mo160812a(context);
    }

    /* renamed from: c */
    public static GlobalVideoCacheConfig m159348c() {
        GlobalVideoCacheConfig globalVideoCacheConfig = new GlobalVideoCacheConfig();
        globalVideoCacheConfig.setCacheSizeKB(2097152L);
        return globalVideoCacheConfig;
    }

    /* renamed from: d */
    public static long m159349d(Context context) {
        return f142284c.mo160814c(context);
    }

    /* renamed from: e */
    public static void m159350e(Context context, GlobalVideoCacheConfig config) {
        if (config != null) {
            f142283b = config;
        }
        f142284c.m160817i(f142283b.getCacheSizeKB());
        m159346a(context, null);
    }
}
