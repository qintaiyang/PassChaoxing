package p607gx;

import com.google.zxing.client.result.ParsedResultType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC33446q {

    /* renamed from: a */
    public final ParsedResultType f128162a;

    /* renamed from: a */
    public abstract String mo135393a();

    /* renamed from: c */
    public static void m135523c(String str, StringBuilder sb2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append('\n');
        }
        sb2.append(str);
    }

    /* renamed from: d */
    public static void m135524d(String[] strArr, StringBuilder sb2) {
        if (strArr != null) {
            for (String str : strArr) {
                m135523c(str, sb2);
            }
        }
    }

    /* renamed from: b */
    public final ParsedResultType m135525b() {
        return this.f128162a;
    }

    public AbstractC33446q(ParsedResultType parsedResultType) {
        this.f128162a = parsedResultType;
    }

    public final String toString() {
        return mo135393a();
    }
}
