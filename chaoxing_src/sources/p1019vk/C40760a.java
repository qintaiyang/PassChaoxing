package p1019vk;

import android.text.TextUtils;
import java.util.Map;
import p774n2.C37850f;
import p774n2.C37853i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40760a {

    /* renamed from: a */
    public String f148452a;

    /* renamed from: b */
    public String f148453b;

    /* renamed from: c */
    public String f148454c;

    /* renamed from: a */
    public final String m165630a(String content, String key) {
        String str = key + "={";
        return content.substring(content.indexOf(str) + str.length(), content.lastIndexOf(C37850f.f139769d));
    }

    /* renamed from: b */
    public String m165631b() {
        return this.f148454c;
    }

    /* renamed from: c */
    public String m165632c() {
        return this.f148453b;
    }

    /* renamed from: d */
    public String m165633d() {
        return this.f148452a;
    }

    public String toString() {
        return "resultStatus={" + this.f148452a + "};memo={" + this.f148454c + "};result={" + this.f148453b + C37850f.f139769d;
    }

    public C40760a(Map<String, String> rawResult) {
        if (rawResult != null) {
            for (String str : rawResult.keySet()) {
                if (TextUtils.equals(str, C37853i.f139777a)) {
                    this.f148452a = rawResult.get(str);
                } else if (TextUtils.equals(str, "result")) {
                    this.f148453b = rawResult.get(str);
                } else if (TextUtils.equals(str, C37853i.f139778b)) {
                    this.f148454c = rawResult.get(str);
                }
            }
        }
    }
}
