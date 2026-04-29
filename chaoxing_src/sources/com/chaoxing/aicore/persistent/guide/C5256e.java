package com.chaoxing.aicore.persistent.guide;

import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import java.util.List;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.guide.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5256e {

    /* renamed from: a */
    public static final String f15293a = "cx_ai_voice_guide";

    /* renamed from: b */
    public static final String f15294b = "guide_recommend";

    /* renamed from: c */
    public static final String f15295c = "multimodal_channel_";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.e$a */
    public class a extends ax.a<List<AiGuideQuestion>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.e$b */
    public class b extends ax.a<List<AiGuideCategory>> {
    }

    /* renamed from: a */
    public static String m16046a(String uid) {
        return f15295c + uid;
    }

    /* renamed from: d */
    public static void m16049d(String uid, List<AiGuideCategory> categoryList) {
        if (categoryList == null) {
            return;
        }
        try {
            SharedPreferencesC5136g.m15555h(a5.b.f().g(), f15293a).edit().putString(m16046a(uid), C7905a.m26119g(categoryList)).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public static void m16050e(List<AiGuideQuestion> questionList) {
        if (questionList == null) {
            return;
        }
        try {
            SharedPreferencesC5136g.m15555h(a5.b.f().g(), f15293a).edit().putString(f15294b, C7905a.m26119g(questionList)).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static List<AiGuideCategory> m16047b(String uid) {
        try {
            String string = SharedPreferencesC5136g.m15555h(a5.b.f().g(), f15293a).getString(m16046a(uid), "");
            if (!TextUtils.isEmpty(string)) {
                return (List) C7905a.m26114b(string, new b().g());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static List<AiGuideQuestion> m16048c() {
        try {
            String string = SharedPreferencesC5136g.m15555h(a5.b.f().g(), f15293a).getString(f15294b, "");
            if (!TextUtils.isEmpty(string)) {
                return (List) C7905a.m26114b(string, new a().g());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
