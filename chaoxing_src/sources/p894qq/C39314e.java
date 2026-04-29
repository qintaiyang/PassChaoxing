package p894qq;

import android.os.Build;
import android.os.LocaleList;
import com.chaoxing.reader.CReader;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39314e {

    /* renamed from: a */
    public static final String f142976a = System.getProperty("http.agent");

    /* renamed from: a */
    public static String m160026a() {
        return Build.VERSION.SDK_INT >= 24 ? LocaleList.getAdjustedDefault().get(0).toString() : Locale.getDefault().toString();
    }

    /* renamed from: b */
    public static String m160027b() {
        if (CReader.get().getUserAgent() != null) {
            return CReader.get().getUserAgent();
        }
        return f142976a;
    }
}
