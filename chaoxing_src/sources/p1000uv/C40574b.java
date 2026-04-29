package p1000uv;

import com.chaoxing.android.log.C6335d;
import com.fanzhou.bookstore.util.Link;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.SAXException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40574b {

    /* renamed from: g */
    public static String f147993g;

    /* renamed from: a */
    public String f147994a;

    /* renamed from: b */
    public String f147995b;

    /* renamed from: c */
    public String f147996c;

    /* renamed from: d */
    public String f147997d;

    /* renamed from: e */
    public List<C40573a> f147998e = new ArrayList();

    /* renamed from: f */
    public Link f147999f;

    /* renamed from: h */
    public void m165080h(InputStream is2, boolean isFirst) throws ParserConfigurationException, SAXException, IOException {
        List<C40573a> listM165135a = null;
        if (isFirst) {
            this.f147997d = null;
            this.f147996c = null;
        }
        if (this.f147999f != null) {
            this.f147999f = null;
        }
        try {
            SAXParser sAXParserNewSAXParser = SAXParserFactory.newInstance().newSAXParser();
            C40581i c40581i = new C40581i(isFirst);
            sAXParserNewSAXParser.parse(is2, c40581i);
            listM165135a = c40581i.m165135a();
            if (listM165135a != null && !listM165135a.isEmpty()) {
                this.f147999f = c40581i.m165136b();
                if (isFirst) {
                    this.f147997d = c40581i.m165137c();
                    String strM165138d = c40581i.m165138d();
                    this.f147996c = strM165138d;
                    if (strM165138d == null) {
                        this.f147996c = m165077e();
                    }
                }
                this.f147994a = c40581i.m165140f();
                this.f147995b = c40581i.m165139e();
                C6335d.m22919d().mo22910v("OPDS", this.f147995b);
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (ParserConfigurationException e12) {
            e12.printStackTrace();
        } catch (SAXException e13) {
            e13.printStackTrace();
        }
        this.f147998e.clear();
        if (listM165135a != null) {
            this.f147998e.addAll(listM165135a);
        }
    }

    /* renamed from: a */
    public List<C40573a> m165073a() {
        return this.f147998e;
    }

    /* renamed from: b */
    public Link m165074b() {
        return this.f147999f;
    }

    /* renamed from: c */
    public String m165075c() {
        return f147993g;
    }

    /* renamed from: d */
    public String m165076d() {
        return this.f147996c;
    }

    /* renamed from: e */
    public String m165077e() throws ParserConfigurationException, SAXException, IOException {
        if (this.f147997d == null) {
            return null;
        }
        try {
            SAXParser sAXParserNewSAXParser = SAXParserFactory.newInstance().newSAXParser();
            C40579g c40579g = new C40579g();
            InputStream inputStreamM165123a = C40580h.m165123a(this.f147997d);
            if (inputStreamM165123a != null) {
                sAXParserNewSAXParser.parse(inputStreamM165123a, c40579g);
                return c40579g.m165121a();
            }
        } catch (ParserConfigurationException e11) {
            e11.printStackTrace();
        } catch (SAXException e12) {
            e12.printStackTrace();
        } catch (Exception e13) {
            e13.printStackTrace();
        }
        return null;
    }

    /* renamed from: f */
    public String m165078f() {
        return this.f147995b;
    }

    /* renamed from: g */
    public String m165079g() {
        return this.f147994a;
    }

    /* renamed from: i */
    public void m165081i(List<C40573a> entrys) {
        this.f147998e = entrys;
    }

    /* renamed from: j */
    public void m165082j(Link nextpage) {
        this.f147999f = nextpage;
    }

    /* renamed from: k */
    public void m165083k(String path) {
        f147993g = path;
    }

    /* renamed from: l */
    public void m165084l(String searchUrl) {
        this.f147996c = searchUrl;
    }

    /* renamed from: m */
    public void m165085m(String subtitle) {
        this.f147995b = subtitle;
    }

    /* renamed from: n */
    public void m165086n(String title) {
        this.f147994a = title;
    }
}
