package com.baidu.platform.comapi.util;

import android.os.Build;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.p201vi.VIContext;
import com.baidu.platform.comjni.map.commonmemcache.NACommonMemCache;
import com.ksyun.media.player.p329d.C28264d;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5237e {

    /* renamed from: a */
    private static NACommonMemCache f15257a = new NACommonMemCache();

    /* renamed from: b */
    public static NACommonMemCache m16563b() {
        return f15257a;
    }

    /* renamed from: c */
    private static void m16564c() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        f15257a.m16612b(SyncSysInfo.initPhoneInfo());
        m16565d();
        jsonBuilder.reset();
        jsonBuilder.object();
        jsonBuilder.putStringValue("cuid", SyncSysInfo.getCid());
        jsonBuilder.putStringValue("app", "1");
        jsonBuilder.putStringValue("path", VIContext.getContext().getCacheDir().getAbsolutePath() + "/");
        jsonBuilder.putStringValue("domain", "");
        jsonBuilder.endObject();
        f15257a.m16613b("longlink", jsonBuilder.getJson());
    }

    /* renamed from: d */
    public static void m16565d() {
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.object();
        jsonBuilder.key(C28264d.f106600ap).value(SysOSUtil.getInstance().getScreenWidth());
        jsonBuilder.key("sh").value(SysOSUtil.getInstance().getScreenHeight());
        jsonBuilder.putStringValue("ver", "2");
        jsonBuilder.putStringValue(AdvanceSettingEx.PRIORITY_DISPLAY, "mapsdk");
        jsonBuilder.putStringValue("os", "android");
        jsonBuilder.putStringValue(C37307a.f137772q, SyncSysInfo.getSoftWareVer());
        jsonBuilder.putStringValue("ov", "Android" + Build.VERSION.SDK_INT);
        jsonBuilder.putStringValue("cuid", SyncSysInfo.getCid());
        jsonBuilder.putStringValue("ch", "mapsdk");
        jsonBuilder.putStringValue("channel", "mapsdk");
        jsonBuilder.putStringValue("mb", SyncSysInfo.getPhoneType());
        jsonBuilder.putStringValue("path", SysOSUtil.getInstance().getExternalFilesDir());
        jsonBuilder.endObject();
        f15257a.m16613b("logstatistics", jsonBuilder.getJson());
    }

    /* renamed from: a */
    public static void m16562a() {
        m16564c();
    }
}
