package p1000uv;

import com.fanzhou.bookstore.util.Link;
import java.util.ArrayList;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import p584ft.AbstractC33148h;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uv.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40581i extends DefaultHandler {

    /* renamed from: A */
    public static final String f148034A = "publisher";

    /* renamed from: s */
    public static final String f148035s = "feed";

    /* renamed from: t */
    public static final String f148036t = "entry";

    /* renamed from: u */
    public static final String f148037u = "title";

    /* renamed from: v */
    public static final String f148038v = "link";

    /* renamed from: w */
    public static final String f148039w = "author";

    /* renamed from: x */
    public static final String f148040x = "content";

    /* renamed from: y */
    public static final String f148041y = "summary";

    /* renamed from: z */
    public static final String f148042z = "issued";

    /* renamed from: i */
    public String f148051i;

    /* renamed from: j */
    public Link f148052j;

    /* renamed from: k */
    public boolean f148053k;

    /* renamed from: l */
    public String f148054l;

    /* renamed from: o */
    public List<Link> f148057o;

    /* renamed from: p */
    public boolean f148058p;

    /* renamed from: q */
    public boolean f148059q;

    /* renamed from: a */
    public boolean f148043a = false;

    /* renamed from: b */
    public List<C40573a> f148044b = null;

    /* renamed from: c */
    public C40573a f148045c = null;

    /* renamed from: d */
    public Link f148046d = null;

    /* renamed from: e */
    public Link f148047e = null;

    /* renamed from: f */
    public String f148048f = null;

    /* renamed from: g */
    public boolean f148049g = false;

    /* renamed from: h */
    public boolean f148050h = false;

    /* renamed from: m */
    public String f148055m = "";

    /* renamed from: n */
    public String f148056n = "";

    /* renamed from: r */
    public String f148060r = "";

    /* renamed from: a */
    public List<C40573a> m165135a() {
        return this.f148044b;
    }

    /* renamed from: b */
    public Link m165136b() {
        return this.f148052j;
    }

    /* renamed from: c */
    public String m165137c() {
        return this.f148054l;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) throws SAXException {
        String str = new String(ch2, start, length);
        if (this.f148048f.equals("title")) {
            if (this.f148043a) {
                StringBuilder sb2 = new StringBuilder();
                C40573a c40573a = this.f148045c;
                sb2.append(c40573a.f147979a);
                sb2.append(str);
                c40573a.f147979a = sb2.toString();
            } else {
                this.f148055m += str;
            }
        }
        if (this.f148059q) {
            StringBuilder sb3 = new StringBuilder();
            C40573a c40573a2 = this.f148045c;
            sb3.append(c40573a2.f147982d);
            sb3.append(str);
            c40573a2.f147982d = sb3.toString();
        }
        if (this.f148058p) {
            this.f148045c.f147980b = this.f148045c.f147980b + str;
        }
        if (this.f148048f.equals("summary")) {
            this.f148060r += str;
        }
        if (this.f148048f.equals(f148042z)) {
            StringBuilder sb4 = new StringBuilder();
            C40573a c40573a3 = this.f148045c;
            sb4.append(c40573a3.f147988j);
            sb4.append(str);
            c40573a3.f147988j = sb4.toString();
        }
        if (this.f148048f.equals("publisher")) {
            StringBuilder sb5 = new StringBuilder();
            C40573a c40573a4 = this.f148045c;
            sb5.append(c40573a4.f147989k);
            sb5.append(str);
            c40573a4.f147989k = sb5.toString();
        }
        if (this.f148048f.equals("subtitle")) {
            this.f148056n += str;
        }
    }

    /* renamed from: d */
    public String m165138d() {
        return this.f148051i;
    }

    /* renamed from: e */
    public String m165139e() {
        return this.f148056n;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if (localName.equals(f148036t)) {
            C40573a c40573a = this.f148045c;
            if (c40573a == null || c40573a.m165060f() == null) {
                return;
            }
            C40573a c40573a2 = this.f148045c;
            c40573a2.f147982d = c40573a2.f147982d.trim();
            C40573a c40573a3 = this.f148045c;
            c40573a3.f147979a = c40573a3.f147979a.trim();
            if (this.f148060r.length() > 10 && this.f148045c.f147980b.length() < 10) {
                this.f148045c.f147980b = this.f148060r;
            }
            this.f148044b.add(this.f148045c);
            this.f148045c = null;
            return;
        }
        if (localName.equals("link") && !this.f148043a) {
            Link link = this.f148047e;
            if (link != null) {
                if (link.linkrel.equals("next")) {
                    this.f148052j = this.f148047e;
                } else if (this.f148047e.linkrel.equals(C40097a.c.f146144f)) {
                    if (this.f148047e.linktype.contains("application/opensearchdescription+xml")) {
                        this.f148054l = this.f148047e.linkhref;
                    } else {
                        this.f148051i = this.f148047e.linkhref;
                    }
                }
                this.f148047e = null;
                return;
            }
            return;
        }
        if (!localName.equals("link") || !this.f148043a) {
            if (localName.equals("name") && this.f148043a) {
                this.f148059q = false;
                return;
            } else {
                if (localName.equals("content") && this.f148043a) {
                    this.f148058p = false;
                    return;
                }
                return;
            }
        }
        Link link2 = this.f148046d;
        if (link2 != null && this.f148045c != null) {
            if (C40580h.m165129g(link2)) {
                this.f148045c.f147984f.add(this.f148046d);
            } else if (C40580h.m165132j(this.f148046d)) {
                this.f148045c.m165066l(this.f148046d);
            } else if (!this.f148046d.linkrel.equals("alternate")) {
                if (C40580h.m165133k(this.f148046d)) {
                    this.f148045c.m165070p(this.f148046d);
                    this.f148050h = true;
                    this.f148049g = true;
                } else if (C40580h.m165134l(this.f148046d) && !this.f148050h) {
                    this.f148045c.m165070p(this.f148046d);
                    this.f148049g = true;
                } else if (C40580h.m165130h(this.f148046d) && !this.f148050h) {
                    this.f148045c.m165070p(this.f148046d);
                    this.f148049g = true;
                } else if (C40580h.m165131i(this.f148046d) && !this.f148049g) {
                    this.f148045c.m165070p(this.f148046d);
                    this.f148049g = true;
                } else if (C40580h.m165128f(this.f148046d) && !this.f148049g && AbstractC33148h.f127426J) {
                    this.f148045c.m165070p(this.f148046d);
                    this.f148049g = true;
                } else if (!this.f148049g && this.f148046d.linkrel.contains("http://opds-spec.org/acquisition")) {
                    this.f148045c.m165070p(this.f148046d);
                }
            }
        }
        this.f148046d = null;
    }

    /* renamed from: f */
    public String m165140f() {
        return this.f148055m;
    }

    /* renamed from: g */
    public boolean m165141g() {
        return this.f148053k;
    }

    /* renamed from: h */
    public void m165142h(List<C40573a> entrys) {
        this.f148044b = entrys;
    }

    /* renamed from: i */
    public void m165143i(boolean isFirst) {
        this.f148053k = isFirst;
    }

    /* renamed from: j */
    public void m165144j(Link nextlink) {
        this.f148052j = nextlink;
    }

    /* renamed from: k */
    public void m165145k(String openserachUrl) {
        this.f148054l = openserachUrl;
    }

    /* renamed from: l */
    public void m165146l(String searchUrl) {
        this.f148051i = searchUrl;
    }

    /* renamed from: m */
    public void m165147m(String subtitle) {
        this.f148056n = subtitle;
    }

    /* renamed from: n */
    public void m165148n(String xml_title) {
        this.f148055m = xml_title;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.f148044b = new ArrayList();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        if (localName.equals(f148035s)) {
            this.f148043a = false;
        } else if (localName.equals(f148036t)) {
            if (!this.f148043a) {
                this.f148043a = true;
            }
            this.f148060r = "";
            this.f148045c = new C40573a();
            this.f148057o = new ArrayList();
            this.f148049g = false;
            this.f148050h = false;
        } else if (localName.equals("name") && this.f148043a) {
            this.f148059q = true;
        } else if (localName.equals("content") && this.f148043a) {
            this.f148058p = true;
        } else if (localName.equals("link")) {
            String value = attributes.getValue("type") != null ? attributes.getValue("type") : " ";
            String value2 = attributes.getValue("rel") != null ? attributes.getValue("rel") : " ";
            String value3 = attributes.getValue("href") != null ? attributes.getValue("href") : " ";
            String value4 = attributes.getValue("title") != null ? attributes.getValue("title") : " ";
            if (!value3.startsWith("http")) {
                if (value3.startsWith("/")) {
                    value3 = C40580h.m165124b() + value3;
                } else {
                    value3 = C40580h.m165126d() + "/" + value3;
                }
            }
            if (this.f148043a) {
                Link link = new Link();
                this.f148046d = link;
                link.setLinkhref(value3);
                this.f148046d.setLinkrel(value2);
                this.f148046d.setLinktype(value);
                this.f148046d.setTitle(value4);
            } else if (value2.equals("next") && value.contains("application/atom+xml")) {
                this.f148047e = new Link(value3, value, value2);
            } else if (value2.equals(C40097a.c.f146144f) && this.f148053k) {
                this.f148047e = new Link(value3, value, value2);
            } else if (value3.equals(C40097a.c.f146144f) && this.f148053k) {
                this.f148047e = new Link(value3, value, value2);
            }
        }
        this.f148048f = localName;
    }

    public C40581i(boolean isfirst) {
        this.f148053k = isfirst;
    }
}
