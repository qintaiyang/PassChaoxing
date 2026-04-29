package com.chaoxing.aicore.persistent.message;

import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.data.AiSearchTextResult;
import java.util.List;
import p363u5.AbstractC7372a;
import p363u5.AbstractC7384m;
import p363u5.AbstractC7392u;
import p363u5.C7376e;
import p363u5.C7391t;
import p363u5.C7393v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5279k {
    /* renamed from: a */
    public static String m16112a(AbstractC7384m message) {
        if (message instanceof C7391t) {
            return ((C7391t) message).m24753w0().getAnswer();
        }
        if (message instanceof C7393v) {
            return ((C7393v) message).m24754A0().getContent();
        }
        return null;
    }

    /* renamed from: c */
    public static String m16114c(AbstractC7384m message) {
        if (message instanceof C7376e) {
            return m16113b((C7376e) message);
        }
        if (message instanceof AbstractC7372a) {
            return m16112a(message);
        }
        return null;
    }

    /* renamed from: d */
    public static List<AiSearchTextResult> m16115d(AbstractC7384m message) {
        if (message instanceof C7391t) {
            return ((C7391t) message).m24753w0().getRefSources();
        }
        return null;
    }

    /* renamed from: e */
    public static List<AiRelationQuestion> m16116e(AbstractC7384m message) {
        if (message instanceof C7391t) {
            return ((C7391t) message).m24753w0().getRelQuestions();
        }
        if (message instanceof AbstractC7392u) {
            return ((AbstractC7392u) message).m24754A0().getFollowupList();
        }
        return null;
    }

    /* renamed from: f */
    public static void m16117f(AbstractC7384m message, List<AiRelationQuestion> questionList) {
        if (message instanceof C7391t) {
            ((C7391t) message).m24753w0().setRelQuestions(questionList);
        } else if (message instanceof AbstractC7392u) {
            ((AbstractC7392u) message).m24754A0().setFollowupList(questionList);
        }
    }

    /* renamed from: b */
    public static String m16113b(C7376e message) {
        return message.mo24613w0();
    }
}
