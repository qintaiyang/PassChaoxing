package com.efs.sdk.base.core.config;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.core.p280a.C25488a;
import com.efs.sdk.base.core.util.C25541c;
import com.efs.sdk.base.protocol.file.section.AbsSection;
import com.efs.sdk.base.protocol.file.section.KVSection;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.taobao.accs.common.Constants;
import com.umeng.ccg.C30869a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p056c2.C3087b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GlobalInfo {

    /* renamed from: a */
    private Map<String, Object> f97179a = new ConcurrentHashMap();

    /* renamed from: a */
    public final void m104297a(String str, Object obj) {
        if (obj != null) {
            this.f97179a.put(str, obj);
        }
    }

    /* renamed from: b */
    public final Object m104298b(String str, Object obj) {
        Object obj2 = this.f97179a.get(str);
        return (obj2 != null || this.f97179a.containsKey(str)) ? obj2 : obj;
    }

    public Map<String, Object> getGlobalInfoMap() {
        HashMap map = new HashMap(this.f97179a);
        C25488a.m104239a();
        map.put("ctime", Long.valueOf(C25488a.m104242b() / 1000));
        C25488a.m104239a();
        map.put("w_tm", Long.valueOf(C25488a.m104242b() / 1000));
        return map;
    }

    public List<AbsSection> getGlobalSectionList(String str) {
        ArrayList arrayList = new ArrayList();
        KVSection kVSection = new KVSection("global_head");
        KVSection kVSectionPut = kVSection.put("type", str).put("appid", this.f97179a.get("appid")).put("wid", this.f97179a.get("wid")).put("pid", this.f97179a.get("pid")).put("pkg", this.f97179a.get("pkg")).put("ver", this.f97179a.get("ver")).put("vcode", this.f97179a.get("vcode")).put("ps", this.f97179a.get("ps")).put("stime", this.f97179a.get("stime"));
        C25488a.m104239a();
        KVSection kVSectionPut2 = kVSectionPut.put("ctime", Long.valueOf(C25488a.m104242b() / 1000));
        C25488a.m104239a();
        kVSectionPut2.put("w_tm", Long.valueOf(C25488a.m104242b() / 1000)).put("sdk_ver", this.f97179a.get("sdk_ver"));
        String strValueOf = String.valueOf(m104298b("uid", ""));
        if (!TextUtils.isEmpty(strValueOf)) {
            kVSection.put("uid", strValueOf);
        }
        arrayList.add(kVSection);
        KVSection kVSection2 = new KVSection(StatsConstant.FUNCTION_DEVICEINFO);
        kVSection2.put("lang", this.f97179a.get("lang")).put("brand", this.f97179a.get("brand")).put(Constants.KEY_MODEL, this.f97179a.get(Constants.KEY_MODEL)).put("build_model", this.f97179a.get("build_model")).put("rom", this.f97179a.get("rom")).put(C30869a.f118770u, this.f97179a.get(C30869a.f118770u)).put("dsp_h", this.f97179a.get("dsp_h")).put("dsp_w", this.f97179a.get("dsp_w")).put("tzone", this.f97179a.get("tzone")).put(C3087b.f3580k, this.f97179a.get(C3087b.f3580k)).put(SocializeProtocolConstants.PROTOCOL_KEY_FR, this.f97179a.get(SocializeProtocolConstants.PROTOCOL_KEY_FR));
        try {
            if (this.f97179a.containsKey(UMCrash.KEY_HEADER_ACCESS)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS, this.f97179a.get(UMCrash.KEY_HEADER_ACCESS));
            }
            if (this.f97179a.containsKey(UMCrash.KEY_HEADER_ACCESS_SUBTYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, this.f97179a.get(UMCrash.KEY_HEADER_ACCESS_SUBTYPE));
            }
            if (this.f97179a.containsKey(UMCrash.KEY_HEADER_NETWORK_TYPE)) {
                kVSection2.put(UMCrash.KEY_HEADER_NETWORK_TYPE, this.f97179a.get(UMCrash.KEY_HEADER_NETWORK_TYPE));
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        arrayList.add(kVSection2);
        return arrayList;
    }

    public String getUUID(Context context) {
        String strValueOf = String.valueOf(m104298b("wid", ""));
        if (!TextUtils.isEmpty(strValueOf)) {
            return strValueOf;
        }
        String strM104395a = C25541c.m104395a(context);
        m104297a("wid", strM104395a);
        return strM104395a;
    }
}
