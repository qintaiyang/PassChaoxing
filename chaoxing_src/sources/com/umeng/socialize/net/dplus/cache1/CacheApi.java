package com.umeng.socialize.net.dplus.cache1;

import android.content.Context;
import android.os.Handler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CacheApi {

    /* renamed from: a */
    private static String f120790a = "CacheApi";

    /* renamed from: e */
    private static CacheApi f120791e;

    /* renamed from: b */
    private Handler f120792b;

    /* renamed from: c */
    private CacheExector f120793c = new CacheExector(m127143a());

    /* renamed from: d */
    private Context f120794d;

    /* renamed from: a */
    private String m127143a() {
        Context context = this.f120794d;
        if (context == null) {
            return null;
        }
        return context.getFilesDir().getPath();
    }

    public static CacheApi get(Context context) {
        if (f120791e == null) {
            f120791e = new CacheApi(context);
        }
        return f120791e;
    }

    public double checkSize(String str) {
        CacheExector cacheExector = this.f120793c;
        if (cacheExector == null) {
            return 0.0d;
        }
        return cacheExector.checkSize(str);
    }

    public boolean delete(String str) {
        CacheExector cacheExector = this.f120793c;
        if (cacheExector == null) {
            return false;
        }
        return cacheExector.deleteFile(str);
    }

    public IReader read(String str, Class cls) {
        CacheExector cacheExector = this.f120793c;
        if (cacheExector == null) {
            return null;
        }
        return cacheExector.readFile(str, cls);
    }

    public boolean save(String str, String str2) {
        CacheExector cacheExector = this.f120793c;
        if (cacheExector == null) {
            return false;
        }
        return cacheExector.save(str, str2);
    }

    private CacheApi(Context context) {
        this.f120794d = context;
    }
}
