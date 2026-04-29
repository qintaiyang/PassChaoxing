package com.chaoxing.aicore.persistent.guide;

import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import java.util.List;
import p006a5.C0092b;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.guide.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5782e {

    /* renamed from: a */
    public static final String f17020a = "cx_ai_voice_guide";

    /* renamed from: b */
    public static final String f17021b = "guide_recommend";

    /* renamed from: c */
    public static final String f17022c = "multimodal_channel_";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.e$a */
    public class a extends C2815a<List<AiGuideQuestion>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.e$b */
    public class b extends C2815a<List<AiGuideCategory>> {
    }

    /* renamed from: a */
    public static String m19306a(String uid) {
        return f17022c + uid;
    }

    /* renamed from: d */
    public static void m19309d(String uid, List<AiGuideCategory> categoryList) {
        if (categoryList == null) {
            return;
        }
        try {
            SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f17020a).edit().putString(m19306a(uid), C41869a.m169307g(categoryList)).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public static void m19310e(List<AiGuideQuestion> questionList) {
        if (questionList == null) {
            return;
        }
        try {
            SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f17020a).edit().putString(f17021b, C41869a.m169307g(questionList)).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static List<AiGuideCategory> m19307b(String uid) {
        try {
            String string = SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f17020a).getString(m19306a(uid), "");
            if (!TextUtils.isEmpty(string)) {
                return (List) C41869a.m169302b(string, new b().m2969g());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static List<AiGuideQuestion> m19308c() {
        try {
            String string = SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f17020a).getString(f17021b, "");
            if (!TextUtils.isEmpty(string)) {
                return (List) C41869a.m169302b(string, new a().m2969g());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
