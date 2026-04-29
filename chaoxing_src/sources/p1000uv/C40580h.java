package p1000uv;

import com.chaoxing.mobile.C19747o;
import com.fanzhou.bookstore.util.Link;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.InputStream;
import java.net.URLEncoder;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpProtocolParams;
import p941s4.C39983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: uv.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40580h {
    /* renamed from: a */
    public static InputStream m165123a(String path) {
        if (path != null) {
            try {
                BasicHttpParams basicHttpParams = new BasicHttpParams();
                HttpConnectionParams.setConnectionTimeout(basicHttpParams, 10000);
                HttpProtocolParams.setUserAgent(basicHttpParams, C26107m.f100226a);
                return NBSInstrumentationHttpClient.execute(new DefaultHttpClient(basicHttpParams), new HttpGet(path)).getEntity().getContent();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m165124b() {
        String strReplace = C40574b.f147993g.replace("http://", "");
        int iIndexOf = strReplace.indexOf("/");
        if (iIndexOf != -1) {
            return "http://" + strReplace.substring(0, iIndexOf);
        }
        return "http://" + strReplace;
    }

    /* renamed from: c */
    public static String m165125c(String path) {
        int iIndexOf = path.indexOf(63) + 1;
        String strSubstring = path.substring(0, iIndexOf);
        String[] strArrSplit = path.substring(iIndexOf).split("&");
        String strSubstring2 = "";
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                String str = strArrSplit[i11];
                if (str.indexOf(61) > 0) {
                    int iIndexOf2 = str.indexOf(61);
                    String strSubstring3 = str.substring(0, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring4.indexOf(58) > 0) {
                        int iIndexOf3 = strSubstring4.indexOf(58) + 1;
                        strArrSplit[i11] = strSubstring3 + "=" + (strSubstring4.substring(0, iIndexOf3) + URLEncoder.encode(strSubstring4.substring(iIndexOf3), "UTF-8"));
                    } else {
                        strArrSplit[i11] = strSubstring3 + "=" + URLEncoder.encode(strSubstring4, "UTF-8");
                    }
                }
                strSubstring2 = strSubstring2 + strArrSplit[i11] + "&";
            } catch (Exception unused) {
                return path;
            }
        }
        if (strSubstring2.endsWith("&")) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.lastIndexOf("&"));
        }
        return strSubstring + strSubstring2;
    }

    /* renamed from: d */
    public static String m165126d() {
        String str = C40574b.f147993g;
        return str.substring(0, str.lastIndexOf("/"));
    }

    /* renamed from: e */
    public static boolean m165127e(Link link) {
        return link.linktype.trim().equals(C39983e.f145869y);
    }

    /* renamed from: h */
    public static boolean m165130h(Link link) {
        return link.linktype.trim().equals("application/txt");
    }

    /* renamed from: k */
    public static boolean m165133k(Link link) {
        return link.linktype.trim().equals(C39983e.f145868x);
    }

    /* renamed from: l */
    public static boolean m165134l(Link link) {
        return link.linktype.trim().equals("application/pdf");
    }

    /* renamed from: f */
    public static boolean m165128f(Link link) {
        String linkhref = link.getLinkhref();
        if (linkhref != null && linkhref.endsWith("signup")) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m165129g(Link link) {
        String linktype = link.getLinktype();
        String linkrel = link.getLinkrel();
        String linkhref = link.getLinkhref();
        String title = link.getTitle();
        if (linktype.contains("application/atom+xml") && linkhref.startsWith("http")) {
            if ((linkrel.contains("alternate") || linkrel.contains("related")) && !title.contains("Full entry") && !title.equals("")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m165131i(Link link) {
        String linktype = link.getLinktype();
        String linkrel = link.getLinkrel();
        String linkhref = link.getLinkhref();
        if (linktype.contains("application/atom+xml") && linkhref.startsWith("http") && !linkrel.contains("relate")) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m165132j(Link link) {
        String linktype = link.getLinktype();
        link.getLinkrel();
        String linkhref = link.getLinkhref();
        if ((linkhref.startsWith("http") && (linkhref.endsWith(C19747o.f72588d) || linkhref.endsWith(".png") || linkhref.endsWith(".jpeg"))) || linktype.contains("image/png")) {
            return true;
        }
        return false;
    }
}
