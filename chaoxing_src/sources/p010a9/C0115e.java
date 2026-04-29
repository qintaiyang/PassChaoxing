package p010a9;

import android.content.ClipData;
import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a9.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0115e {
    /* renamed from: b */
    public static List<String> m578b(String text) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(text)) {
            try {
                Matcher matcher = Pattern.compile("\\b(https?|ftp|file)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|]").matcher(text);
                while (matcher.find()) {
                    arrayList.add(matcher.group());
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22943e0(e11);
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m577a(Context context, String text) {
        C32778a.m133243c(context).m133251i(ClipData.newPlainText(null, text));
    }
}
