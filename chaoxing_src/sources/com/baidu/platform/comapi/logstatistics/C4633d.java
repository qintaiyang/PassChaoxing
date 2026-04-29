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
public class C4633d {

    /* renamed from: a */
    private NALogStatistics f13003a;

    /* renamed from: b */
    private ArrayList<InterfaceC4632c> f13004b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.logstatistics.d$b */
    public static class b {

        /* renamed from: a */
        private static final C4633d f13005a = new C4633d();
    }

    /* renamed from: a */
    public void m12971a() {
        NALogStatistics nALogStatistics = this.f13003a;
        if (nALogStatistics != null) {
            nALogStatistics.dispose();
            this.f13003a = null;
        }
    }

    private C4633d() {
        this.f13003a = null;
        this.f13004b = new ArrayList<>();
        m12970c();
    }

    /* renamed from: c */
    private boolean m12970c() {
        if (this.f13003a != null) {
            return true;
        }
        this.f13003a = new NALogStatistics();
        return true;
    }

    /* renamed from: b */
    public static C4633d m12969b() {
        return b.f13005a;
    }

    /* renamed from: a */
    public void m12972a(int i9, int i10, String str, Map<String, Object> map) {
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
        m12973a(i9, i10, str, json);
    }

    /* renamed from: a */
    public boolean m12973a(int i9, int i10, String str, String str2) {
        if (this.f13003a == null) {
            return false;
        }
        if (JNIInitializer.isDebug() || JNIInitializer.isBaseLineRelease()) {
            m12974a(new C4631b(i9, i10, str, str2));
        }
        return this.f13003a.m13296a(i9, i10, SysOSUtil.getInstance().getNetType(), str, str2);
    }

    /* renamed from: a */
    public boolean m12974a(C4631b c4631b) {
        ArrayList<InterfaceC4632c> arrayList = this.f13004b;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<InterfaceC4632c> it = this.f13004b.iterator();
        while (it.hasNext()) {
            it.next().m12968a(c4631b);
        }
        return false;
    }
}
