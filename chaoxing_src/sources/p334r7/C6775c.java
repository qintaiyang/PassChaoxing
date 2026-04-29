package p334r7;

import a5.b;
import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aivoiceui.p176ui.chat.panel.translation.TranslationHistory;
import com.chaoxing.aivoiceui.p176ui.chat.panel.writing.WritingHistory;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6775c {

    /* renamed from: a */
    public static final String f20340a = "cx_ai_operation_history_";

    /* renamed from: b */
    public static final String f20341b = "history_writing";

    /* renamed from: c */
    public static final String f20342c = "history_translation";

    /* renamed from: b */
    public static TranslationHistory m22205b() {
        try {
            String string = SharedPreferencesC5136g.m15555h(b.f().g(), m22204a()).getString(f20342c, null);
            if (!TextUtils.isEmpty(string)) {
                return (TranslationHistory) C7905a.m26113a(string, TranslationHistory.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: c */
    public static WritingHistory m22206c() {
        try {
            String string = SharedPreferencesC5136g.m15555h(b.f().g(), m22204a()).getString(f20341b, null);
            if (!TextUtils.isEmpty(string)) {
                return (WritingHistory) C7905a.m26113a(string, WritingHistory.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static String m22204a() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_operation_history__" + uid;
        }
        return f20340a;
    }

    /* renamed from: d */
    public static void m22207d(TranslationHistory translationHistory) {
        try {
            SharedPreferencesC5136g.m15555h(b.f().g(), m22204a()).edit().putString(f20342c, C7905a.m26119g(translationHistory)).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public static void m22208e(WritingHistory writingHistory) {
        try {
            SharedPreferencesC5136g.m15555h(b.f().g(), m22204a()).edit().putString(f20341b, C7905a.m26119g(writingHistory)).apply();
        } catch (Exception unused) {
        }
    }
}
