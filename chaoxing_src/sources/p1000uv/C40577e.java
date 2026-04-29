package p1000uv;

import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uv.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40577e {

    /* renamed from: a */
    public String f148008a;

    /* renamed from: b */
    public String f148009b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uv.e$a */
    public class a extends DefaultHandler {

        /* renamed from: a */
        public boolean f148010a;

        /* renamed from: c */
        public boolean f148012c;

        /* renamed from: b */
        public String f148011b = "";

        /* renamed from: d */
        public String f148013d = null;

        public a() {
        }

        /* renamed from: a */
        public String m165111a() {
            return this.f148011b;
        }

        /* renamed from: b */
        public void m165112b(String sourecTitle) {
            this.f148011b = sourecTitle;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] ch2, int start, int length) throws SAXException {
            String str = new String(ch2, start, length);
            if (!this.f148013d.equals("title") || this.f148012c) {
                return;
            }
            m165112b(m165111a() + str);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
            if (localName.equals(C40581i.f148035s)) {
                this.f148010a = true;
            }
            localName.endsWith("title");
            if (localName.equals(C40581i.f148036t)) {
                this.f148012c = true;
            }
            this.f148013d = localName;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() throws SAXException {
            super.endDocument();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() throws SAXException {
            super.startDocument();
            this.f148010a = false;
            this.f148012c = false;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String uri, String localName, String qName) throws SAXException {
        }
    }

    /* renamed from: a */
    public String m165106a() {
        return this.f148009b;
    }

    /* renamed from: b */
    public String m165107b() {
        return this.f148008a;
    }

    /* renamed from: c */
    public void m165108c() throws ParserConfigurationException, SAXException, IOException {
        InputStream inputStreamM165123a = C40580h.m165123a(this.f148009b);
        if (inputStreamM165123a != null) {
            try {
                SAXParser sAXParserNewSAXParser = SAXParserFactory.newInstance().newSAXParser();
                a aVar = new a();
                sAXParserNewSAXParser.parse(inputStreamM165123a, aVar);
                this.f148008a = aVar.m165111a();
            } catch (ParserConfigurationException e11) {
                e11.printStackTrace();
            } catch (SAXException e12) {
                e12.printStackTrace();
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public void m165109d(String opds_path) {
        this.f148009b = opds_path;
    }

    /* renamed from: e */
    public void m165110e(String title) {
        this.f148008a = title;
    }
}
