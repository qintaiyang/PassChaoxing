package lt;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.video.database.SSVideoPlayListBean;
import ht.C33688c;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37558b extends DefaultHandler implements ContentHandler {

    /* renamed from: q */
    public static final int f138535q = 1;

    /* renamed from: a */
    public String f138536a;

    /* renamed from: b */
    public String f138537b;

    /* renamed from: c */
    public String f138538c;

    /* renamed from: d */
    public String f138539d;

    /* renamed from: e */
    public String f138540e;

    /* renamed from: f */
    public String f138541f;

    /* renamed from: g */
    public String f138542g;

    /* renamed from: h */
    public String f138543h;

    /* renamed from: i */
    public String f138544i;

    /* renamed from: j */
    public String f138545j;

    /* renamed from: k */
    public String f138546k;

    /* renamed from: l */
    public String f138547l;

    /* renamed from: m */
    public String f138548m;

    /* renamed from: n */
    public String f138549n;

    /* renamed from: o */
    public String f138550o = "System.out";

    /* renamed from: p */
    public InterfaceC37559c f138551p;

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) throws SAXException {
        if (this.f138549n.equals("id")) {
            this.f138536a = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("title")) {
            this.f138537b = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("owner")) {
            this.f138542g = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("seriesid")) {
            this.f138541f = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("series")) {
            this.f138540e = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("url1")) {
            this.f138544i = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("cateid")) {
            this.f138538c = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("catename")) {
            this.f138539d = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals("coverurl")) {
            this.f138543h = new String(ch2, start, length);
            return;
        }
        if (this.f138549n.equals(C33688c.d.f128924q)) {
            this.f138546k = new String(ch2, start, length);
        } else if (this.f138549n.equals("scorecount")) {
            this.f138547l = new String(ch2, start, length);
        } else if (this.f138549n.equals(C33688c.d.f128922o)) {
            this.f138548m = new String(ch2, start, length);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.f138551p.mo102054a();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if (localName.equals("videoitem")) {
            SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
            sSVideoPlayListBean.setnCurrentPlay(1);
            sSVideoPlayListBean.setnCurrentPlayTime(0);
            sSVideoPlayListBean.setnVideoType(1);
            sSVideoPlayListBean.setStrM3u8Url(this.f138545j);
            sSVideoPlayListBean.setStrPlayTimes(this.f138548m);
            sSVideoPlayListBean.setStrRemoteCoverUrl(this.f138543h);
            sSVideoPlayListBean.setStrScore(this.f138546k);
            sSVideoPlayListBean.setStrScoreCount(this.f138547l);
            sSVideoPlayListBean.setStrSeriesId(this.f138541f);
            sSVideoPlayListBean.setStrSpeaker(this.f138542g);
            sSVideoPlayListBean.setStrCateId(this.f138538c);
            sSVideoPlayListBean.setStrVideoId(this.f138536a);
            sSVideoPlayListBean.setStrVideoName(this.f138540e);
            sSVideoPlayListBean.setStrVideoFileName(this.f138537b);
            sSVideoPlayListBean.setStrVideoRemoteUrl(this.f138544i);
            this.f138551p.mo102055b(sSVideoPlayListBean);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        this.f138549n = localName;
        if (localName.equals("videoitem")) {
            for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                C6335d.m22919d().mo22909i(this.f138550o, attributes.getLocalName(i11) + "=" + attributes.getValue(i11));
            }
        }
    }

    public C37558b(InterfaceC37559c listener) {
        this.f138551p = listener;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
    }
}
