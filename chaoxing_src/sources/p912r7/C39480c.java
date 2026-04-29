package p912r7;

import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aivoiceui.p209ui.chat.panel.translation.TranslationHistory;
import com.chaoxing.aivoiceui.p209ui.chat.panel.writing.WritingHistory;
import p006a5.C0092b;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39480c {

    /* renamed from: a */
    public static final String f143217a = "cx_ai_operation_history_";

    /* renamed from: b */
    public static final String f143218b = "history_writing";

    /* renamed from: c */
    public static final String f143219c = "history_translation";

    /* renamed from: b */
    public static TranslationHistory m160268b() {
        try {
            String string = SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m160267a()).getString(f143219c, null);
            if (!TextUtils.isEmpty(string)) {
                return (TranslationHistory) C41869a.m169301a(string, TranslationHistory.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: c */
    public static WritingHistory m160269c() {
        try {
            String string = SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m160267a()).getString(f143218b, null);
            if (!TextUtils.isEmpty(string)) {
                return (WritingHistory) C41869a.m169301a(string, WritingHistory.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static String m160267a() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_operation_history__" + uid;
        }
        return f143217a;
    }

    /* renamed from: d */
    public static void m160270d(TranslationHistory translationHistory) {
        try {
            SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m160267a()).edit().putString(f143219c, C41869a.m169307g(translationHistory)).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public static void m160271e(WritingHistory writingHistory) {
        try {
            SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m160267a()).edit().putString(f143218b, C41869a.m169307g(writingHistory)).apply();
        } catch (Exception unused) {
        }
    }
}
