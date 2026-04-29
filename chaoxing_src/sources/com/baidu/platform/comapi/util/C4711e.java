package com.baidu.platform.comapi.util;

import android.os.Build;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.p168vi.VIContext;
import com.baidu.platform.comjni.map.commonmemcache.NACommonMemCache;
import p264l2.C6120a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4711e {

    /* renamed from: a */
    private static NACommonMemCache f13530a = new NACommonMemCache();

    /* renamed from: b */
    public static NACommonMemCache m13282b() {
        return f13530a;
    }

    /* renamed from: c */
    private static void m13283c() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        f13530a.m13331b(SyncSysInfo.initPhoneInfo());
        m13284d();
        jsonBuilder.reset();
        jsonBuilder.object();
        jsonBuilder.putStringValue("cuid", SyncSysInfo.getCid());
        jsonBuilder.putStringValue("app", "1");
        jsonBuilder.putStringValue("path", VIContext.getContext().getCacheDir().getAbsolutePath() + "/");
        jsonBuilder.putStringValue(DispatchConstants.DOMAIN, "");
        jsonBuilder.endObject();
        f13530a.m13332b("longlink", jsonBuilder.getJson());
    }

    /* renamed from: d */
    public static void m13284d() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.key("sw").value(SysOSUtil.getInstance().getScreenWidth());
        jsonBuilder.key("sh").value(SysOSUtil.getInstance().getScreenHeight());
        jsonBuilder.putStringValue("ver", "2");
        jsonBuilder.putStringValue("pd", "mapsdk");
        jsonBuilder.putStringValue("os", "android");
        jsonBuilder.putStringValue(C6120a.f18908q, SyncSysInfo.getSoftWareVer());
        jsonBuilder.putStringValue("ov", "Android" + Build.VERSION.SDK_INT);
        jsonBuilder.putStringValue("cuid", SyncSysInfo.getCid());
        jsonBuilder.putStringValue("ch", "mapsdk");
        jsonBuilder.putStringValue("channel", "mapsdk");
        jsonBuilder.putStringValue("mb", SyncSysInfo.getPhoneType());
        jsonBuilder.putStringValue("path", SysOSUtil.getInstance().getExternalFilesDir());
        jsonBuilder.endObject();
        f13530a.m13332b("logstatistics", jsonBuilder.getJson());
    }

    /* renamed from: a */
    public static void m13281a() {
        m13283c();
    }
}
