package p624he;

import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: he.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33630f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: he.f$a */
    public class a implements InterfaceC33966l<LinkedHashMap<String, String>> {

        /* renamed from: a */
        public final /* synthetic */ String f128462a;

        public a(final String val$query) {
            this.f128462a = val$query;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LinkedHashMap<String, String> run() throws Throwable {
            String[] strArrSplit;
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            if (C33960f.m137137m(this.f128462a) && (strArrSplit = this.f128462a.split("&")) != null) {
                for (String str : strArrSplit) {
                    int iIndexOf = str.indexOf("=");
                    String strTrim = (iIndexOf > 0 ? str.substring(0, iIndexOf) : str).trim();
                    String strDecode = null;
                    if (iIndexOf > 0) {
                        try {
                            int i11 = iIndexOf + 1;
                            if (str.length() > i11) {
                                strDecode = URLDecoder.decode(str.substring(i11), "UTF-8");
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (C33960f.m137137m(strTrim)) {
                        linkedHashMap.put(strTrim, strDecode);
                    }
                }
            }
            return linkedHashMap;
        }
    }

    /* renamed from: a */
    public static Map<String, String> m135969a(String query) {
        return (Map) C33968n.m137220a(new LinkedHashMap(), new a(query));
    }

    /* renamed from: b */
    public static Map<String, String> m135970b(final URL url) {
        Map<String, String> mapM135969a = url != null ? m135969a(url.getQuery()) : null;
        return mapM135969a == null ? new LinkedHashMap() : mapM135969a;
    }
}
