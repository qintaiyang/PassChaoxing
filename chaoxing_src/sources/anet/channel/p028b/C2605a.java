package anet.channel.p028b;

import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import anetwork.channel.cache.Cache;
import com.liulishuo.okdownload.core.download.C28841g;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2605a implements Cache {

    /* renamed from: a */
    private static boolean f2027a = true;

    /* renamed from: b */
    private static Object f2028b;

    /* renamed from: c */
    private static Object f2029c;

    /* renamed from: d */
    private static Object f2030d;

    static {
        try {
            Class.forName("com.taobao.alivfssdk.cache.AVFSCacheManager");
            f2028b = new C2606b();
            f2029c = new C2607c();
            f2030d = new C2608d();
        } catch (ClassNotFoundException unused) {
            f2027a = false;
            ALog.m2657w("anet.AVFSCacheImpl", "no alivfs sdk!", null, new Object[0]);
        }
    }

    /* renamed from: a */
    public void m2384a() {
        AVFSCache aVFSCacheCacheForModule;
        if (f2027a && (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("networksdk.httpcache")) != null) {
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = Long.valueOf(C28841g.f108546e);
            aVFSCacheConfig.fileMemMaxSize = 1048576L;
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
        }
    }

    @Override // anetwork.channel.cache.Cache
    public void clear() {
        if (f2027a) {
            try {
                IAVFSCache iAVFSCacheM2383b = m2383b();
                if (iAVFSCacheM2383b != null) {
                    iAVFSCacheM2383b.removeAllObject((IAVFSCache.OnAllObjectRemoveCallback) f2030d);
                }
            } catch (Exception e11) {
                ALog.m2653e("anet.AVFSCacheImpl", "clear cache failed", null, e11, new Object[0]);
            }
        }
    }

    @Override // anetwork.channel.cache.Cache
    public Cache.Entry get(String str) {
        if (!f2027a) {
            return null;
        }
        try {
            IAVFSCache iAVFSCacheM2383b = m2383b();
            if (iAVFSCacheM2383b != null) {
                return (Cache.Entry) iAVFSCacheM2383b.objectForKey(StringUtils.md5ToHex(str));
            }
        } catch (Exception e11) {
            ALog.m2653e("anet.AVFSCacheImpl", "get cache failed", null, e11, new Object[0]);
        }
        return null;
    }

    @Override // anetwork.channel.cache.Cache
    public void put(String str, Cache.Entry entry) {
        if (f2027a) {
            try {
                IAVFSCache iAVFSCacheM2383b = m2383b();
                if (iAVFSCacheM2383b != null) {
                    iAVFSCacheM2383b.setObjectForKey(StringUtils.md5ToHex(str), entry, (IAVFSCache.OnObjectSetCallback) f2028b);
                }
            } catch (Exception e11) {
                ALog.m2653e("anet.AVFSCacheImpl", "put cache failed", null, e11, new Object[0]);
            }
        }
    }

    @Override // anetwork.channel.cache.Cache
    public void remove(String str) {
        if (f2027a) {
            try {
                IAVFSCache iAVFSCacheM2383b = m2383b();
                if (iAVFSCacheM2383b != null) {
                    iAVFSCacheM2383b.removeObjectForKey(StringUtils.md5ToHex(str), (IAVFSCache.OnObjectRemoveCallback) f2029c);
                }
            } catch (Exception e11) {
                ALog.m2653e("anet.AVFSCacheImpl", "remove cache failed", null, e11, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    private IAVFSCache m2383b() {
        AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("networksdk.httpcache");
        if (aVFSCacheCacheForModule != null) {
            return aVFSCacheCacheForModule.getFileCache();
        }
        return null;
    }
}
