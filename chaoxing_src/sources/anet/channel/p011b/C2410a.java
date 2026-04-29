package anet.channel.p011b;

import android.support.v4.media.session.PlaybackStateCompat;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import anetwork.channel.cache.Cache;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2410a implements Cache {

    /* renamed from: a */
    private static boolean f1297a = true;

    /* renamed from: b */
    private static Object f1298b;

    /* renamed from: c */
    private static Object f1299c;

    /* renamed from: d */
    private static Object f1300d;

    static {
        try {
            Class.forName("com.taobao.alivfssdk.cache.AVFSCacheManager");
            f1298b = new C2411b();
            f1299c = new C2412c();
            f1300d = new C2413d();
        } catch (ClassNotFoundException unused) {
            f1297a = false;
            ALog.m1721w("anet.AVFSCacheImpl", "no alivfs sdk!", null, new Object[0]);
        }
    }

    /* renamed from: a */
    public void m1448a() {
        AVFSCache aVFSCacheCacheForModule;
        if (f1297a && (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("networksdk.httpcache")) != null) {
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = 5242880L;
            aVFSCacheConfig.fileMemMaxSize = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
        }
    }

    @Override // anetwork.channel.cache.Cache
    public void clear() {
        if (f1297a) {
            try {
                IAVFSCache iAVFSCacheM1447b = m1447b();
                if (iAVFSCacheM1447b != null) {
                    iAVFSCacheM1447b.removeAllObject((IAVFSCache.OnAllObjectRemoveCallback) f1300d);
                }
            } catch (Exception e10) {
                ALog.m1717e("anet.AVFSCacheImpl", "clear cache failed", null, e10, new Object[0]);
            }
        }
    }

    @Override // anetwork.channel.cache.Cache
    public Cache.Entry get(String str) {
        if (!f1297a) {
            return null;
        }
        try {
            IAVFSCache iAVFSCacheM1447b = m1447b();
            if (iAVFSCacheM1447b != null) {
                return (Cache.Entry) iAVFSCacheM1447b.objectForKey(StringUtils.md5ToHex(str));
            }
        } catch (Exception e10) {
            ALog.m1717e("anet.AVFSCacheImpl", "get cache failed", null, e10, new Object[0]);
        }
        return null;
    }

    @Override // anetwork.channel.cache.Cache
    public void put(String str, Cache.Entry entry) {
        if (f1297a) {
            try {
                IAVFSCache iAVFSCacheM1447b = m1447b();
                if (iAVFSCacheM1447b != null) {
                    iAVFSCacheM1447b.setObjectForKey(StringUtils.md5ToHex(str), entry, (IAVFSCache.OnObjectSetCallback) f1298b);
                }
            } catch (Exception e10) {
                ALog.m1717e("anet.AVFSCacheImpl", "put cache failed", null, e10, new Object[0]);
            }
        }
    }

    @Override // anetwork.channel.cache.Cache
    public void remove(String str) {
        if (f1297a) {
            try {
                IAVFSCache iAVFSCacheM1447b = m1447b();
                if (iAVFSCacheM1447b != null) {
                    iAVFSCacheM1447b.removeObjectForKey(StringUtils.md5ToHex(str), (IAVFSCache.OnObjectRemoveCallback) f1299c);
                }
            } catch (Exception e10) {
                ALog.m1717e("anet.AVFSCacheImpl", "remove cache failed", null, e10, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    private IAVFSCache m1447b() {
        AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("networksdk.httpcache");
        if (aVFSCacheCacheForModule != null) {
            return aVFSCacheCacheForModule.getFileCache();
        }
        return null;
    }
}
