package com.baidu.platform.comapi.logstatistics;

import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.base.logstatistics.NALogStatistics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.logstatistics.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5159d {

    /* renamed from: a */
    private NALogStatistics f14730a;

    /* renamed from: b */
    private ArrayList<InterfaceC5158c> f14731b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.logstatistics.d$b */
    public static class b {

        /* renamed from: a */
        private static final C5159d f14732a = new C5159d();
    }

    /* renamed from: a */
    public void m16252a() {
        NALogStatistics nALogStatistics = this.f14730a;
        if (nALogStatistics != null) {
            nALogStatistics.dispose();
            this.f14730a = null;
        }
    }

    private C5159d() {
        this.f14730a = null;
        this.f14731b = new ArrayList<>();
        m16251c();
    }

    /* renamed from: c */
    private boolean m16251c() {
        if (this.f14730a != null) {
            return true;
        }
        this.f14730a = new NALogStatistics();
        return true;
    }

    /* renamed from: b */
    public static C5159d m16250b() {
        return b.f14732a;
    }

    /* renamed from: a */
    public void m16253a(int i11, int i12, String str, Map<String, Object> map) {
        String json;
        if (map == null || map.size() <= 0) {
            json = null;
        } else {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.object();
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                if (obj != null) {
                    jsonBuilder.key(str2).value(obj);
                }
            }
            jsonBuilder.endObject();
            json = jsonBuilder.getJson();
        }
        m16254a(i11, i12, str, json);
    }

    /* renamed from: a */
    public boolean m16254a(int i11, int i12, String str, String str2) {
        if (this.f14730a == null) {
            return false;
        }
        if (JNIInitializer.isDebug() || JNIInitializer.isBaseLineRelease()) {
            m16255a(new C5157b(i11, i12, str, str2));
        }
        return this.f14730a.m16577a(i11, i12, SysOSUtil.getInstance().getNetType(), str, str2);
    }

    /* renamed from: a */
    public boolean m16255a(C5157b c5157b) {
        ArrayList<InterfaceC5158c> arrayList = this.f14731b;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<InterfaceC5158c> it = this.f14731b.iterator();
        while (it.hasNext()) {
            it.next().m16249a(c5157b);
        }
        return false;
    }
}
