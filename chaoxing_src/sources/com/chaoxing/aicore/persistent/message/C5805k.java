package com.chaoxing.aicore.persistent.message;

import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.data.AiSearchTextResult;
import java.util.List;
import p978u5.AbstractC40442a;
import p978u5.AbstractC40454m;
import p978u5.AbstractC40462u;
import p978u5.C40446e;
import p978u5.C40461t;
import p978u5.C40463v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5805k {
    /* renamed from: a */
    public static String m19372a(AbstractC40454m message) {
        if (message instanceof C40461t) {
            return ((C40461t) message).m164531w0().getAnswer();
        }
        if (message instanceof C40463v) {
            return ((C40463v) message).m164532A0().getContent();
        }
        return null;
    }

    /* renamed from: c */
    public static String m19374c(AbstractC40454m message) {
        if (message instanceof C40446e) {
            return m19373b((C40446e) message);
        }
        if (message instanceof AbstractC40442a) {
            return m19372a(message);
        }
        return null;
    }

    /* renamed from: d */
    public static List<AiSearchTextResult> m19375d(AbstractC40454m message) {
        if (message instanceof C40461t) {
            return ((C40461t) message).m164531w0().getRefSources();
        }
        return null;
    }

    /* renamed from: e */
    public static List<AiRelationQuestion> m19376e(AbstractC40454m message) {
        if (message instanceof C40461t) {
            return ((C40461t) message).m164531w0().getRelQuestions();
        }
        if (message instanceof AbstractC40462u) {
            return ((AbstractC40462u) message).m164532A0().getFollowupList();
        }
        return null;
    }

    /* renamed from: f */
    public static void m19377f(AbstractC40454m message, List<AiRelationQuestion> questionList) {
        if (message instanceof C40461t) {
            ((C40461t) message).m164531w0().setRelQuestions(questionList);
        } else if (message instanceof AbstractC40462u) {
            ((AbstractC40462u) message).m164532A0().setFollowupList(questionList);
        }
    }

    /* renamed from: b */
    public static String m19373b(C40446e message) {
        return message.mo164391w0();
    }
}
