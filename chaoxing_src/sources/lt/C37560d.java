package lt;

import com.chaoxing.video.document.VideoSeriesInfo;
import ht.C33688c;
import java.util.ArrayList;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37560d extends DefaultHandler {

    /* renamed from: a */
    public VideoSeriesInfo f138552a;

    /* renamed from: b */
    public StringBuffer f138553b = new StringBuffer();

    /* renamed from: c */
    public ArrayList<VideoSeriesInfo> f138554c;

    /* renamed from: a */
    public ArrayList<VideoSeriesInfo> m154441a() {
        return this.f138554c;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f138553b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        VideoSeriesInfo videoSeriesInfo;
        if (localName.equals("seriesitem") && (videoSeriesInfo = this.f138552a) != null) {
            this.f138554c.add(videoSeriesInfo);
            this.f138552a = null;
        }
        if (this.f138552a != null) {
            if (localName.equals("id")) {
                this.f138552a.setSerid(this.f138553b.toString());
            } else if (localName.equals("title")) {
                this.f138552a.setTitle(this.f138553b.toString());
            } else if (localName.equals("owner")) {
                this.f138552a.setKeySpeaker(this.f138553b.toString());
            } else if (localName.equals("catename")) {
                this.f138552a.setSubject(this.f138553b.toString());
            } else if (localName.equals("coverurl")) {
                this.f138552a.setCover(this.f138553b.toString());
            } else if (localName.equals(C33688c.d.f128924q)) {
                this.f138552a.setScore(this.f138553b.toString());
            } else if (localName.equals("scorecount")) {
                this.f138552a.setScoreCount(this.f138553b.toString());
            } else if (localName.equals("date")) {
                this.f138552a.setDate(this.f138553b.toString());
            } else if (localName.equals("ownerintro")) {
                this.f138552a.setAbstracts(this.f138553b.toString());
            } else if (localName.equals(C33688c.d.f128922o)) {
                this.f138552a.setPlaytimes(this.f138553b.toString());
            } else if (localName.equals("ownerphoto")) {
                this.f138552a.setSpeakerPhoto(this.f138553b.toString());
            }
            this.f138553b.setLength(0);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.f138554c = new ArrayList<>();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
        if (localName.equals("seriesitem")) {
            this.f138552a = new VideoSeriesInfo();
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void error(SAXParseException e11) {
        e11.getMessage();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException e11) {
        e11.getMessage();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
    }
}
