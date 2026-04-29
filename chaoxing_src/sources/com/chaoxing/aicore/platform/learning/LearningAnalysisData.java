package com.chaoxing.aicore.platform.learning;

import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningAnalysisData {

    /* renamed from: a */
    public List<LearningClazz> f17124a;

    /* renamed from: b */
    public LearningSource f17125b;

    /* renamed from: c */
    public LearningSpecial f17126c;

    /* renamed from: d */
    public LearningSource f17127d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DataVersion {
        built_in(1),
        common_question(2),
        auto_match(3);

        public final int dataVersion;

        DataVersion(int dataVersion) {
            this.dataVersion = dataVersion;
        }
    }

    /* renamed from: a */
    public List<LearningClazz> m19546a() {
        return this.f17124a;
    }

    /* renamed from: b */
    public LearningSource m19547b() {
        return this.f17127d;
    }

    /* renamed from: c */
    public DataVersion m19548c() {
        return this.f17125b != null ? DataVersion.built_in : this.f17126c != null ? DataVersion.built_in : this.f17127d != null ? DataVersion.common_question : DataVersion.auto_match;
    }

    /* renamed from: d */
    public LearningSource m19549d() {
        return this.f17125b;
    }

    /* renamed from: e */
    public LearningSpecial m19550e() {
        return this.f17126c;
    }

    /* renamed from: g */
    public void m19552g(List<LearningClazz> clazzList) {
        this.f17124a = clazzList;
    }

    /* renamed from: h */
    public void m19553h(LearningSource commonQuestion) {
        this.f17127d = commonQuestion;
    }

    /* renamed from: i */
    public void m19554i(LearningSource learnSource) {
        this.f17125b = learnSource;
    }

    /* renamed from: j */
    public void m19555j(LearningSpecial special) {
        this.f17126c = special;
    }

    /* renamed from: f */
    public void m19551f(LearningAnalysisData data) {
        this.f17124a = data.m19546a();
        this.f17125b = data.m19549d();
        this.f17126c = data.m19550e();
        this.f17127d = data.m19547b();
    }
}
