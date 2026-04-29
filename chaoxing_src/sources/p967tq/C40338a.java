package p967tq;

import android.text.TextUtils;
import com.huawei.hms.push.AttributionReporter;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;
import p522dr.C32646c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40338a extends DefaultHandler {

    /* renamed from: a */
    public C32646c f146960a = new C32646c();

    /* renamed from: b */
    public StringBuffer f146961b = new StringBuffer();

    /* renamed from: a */
    public C32646c m163788a() {
        return this.f146960a;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f146961b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        String string;
        if (localName.equals("expdate")) {
            this.f146960a.m132683g(this.f146961b.toString());
        } else if (localName.equals("username")) {
            this.f146960a.m132688D(this.f146961b.toString());
        } else if (localName.equals("userid")) {
            this.f146960a.m132687C(this.f146961b.toString());
        } else if (localName.equals("createdate")) {
            this.f146960a.m132703w(this.f146961b.toString());
        } else if (localName.equals("ssid")) {
            this.f146960a.m132686B(this.f146961b.toString());
        } else if (localName.equals("key")) {
            this.f146960a.m132682f(this.f146961b.toString());
        } else if (localName.equals("auth")) {
            this.f146960a.m132681e(this.f146961b.toString());
        } else if (localName.equals("reserve")) {
            this.f146960a.m132684h(this.f146961b.toString());
        } else if (localName.equals("availabletime")) {
            String string2 = this.f146961b.toString();
            if (string2 != null && !TextUtils.isEmpty(string2)) {
                this.f146960a.m132700t(Integer.valueOf(string2).intValue());
            }
        } else if (localName.equals("encrypt")) {
            String string3 = this.f146961b.toString();
            if (string3 != null && !TextUtils.isEmpty(string3)) {
                this.f146960a.m132705y(Integer.valueOf(string3).intValue());
            }
        } else if (localName.equals("binddingtype") && (string = this.f146961b.toString()) != null && !TextUtils.isEmpty(string)) {
            this.f146960a.m132701u(Integer.valueOf(string).intValue());
        }
        this.f146961b.setLength(0);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
        String value;
        if (localName.equals("copy")) {
            String value2 = atts.getValue(AttributionReporter.SYSTEM_PERMISSION);
            if (value2 == null || TextUtils.isEmpty(value2)) {
                return;
            }
            this.f146960a.m132702v(Integer.valueOf(value2).intValue());
            return;
        }
        if (localName.equals("print")) {
            String value3 = atts.getValue(AttributionReporter.SYSTEM_PERMISSION);
            if (value3 == null || TextUtils.isEmpty(value3)) {
                return;
            }
            this.f146960a.m132706z(Integer.valueOf(value3).intValue());
            return;
        }
        if (localName.equals("download")) {
            String value4 = atts.getValue(AttributionReporter.SYSTEM_PERMISSION);
            if (value4 == null || TextUtils.isEmpty(value4)) {
                return;
            }
            this.f146960a.m132704x(Integer.valueOf(value4).intValue());
            return;
        }
        if (!localName.equals("spread") || (value = atts.getValue(AttributionReporter.SYSTEM_PERMISSION)) == null || TextUtils.isEmpty(value)) {
            return;
        }
        this.f146960a.m132685A(Integer.valueOf(value).intValue());
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void error(SAXParseException e11) {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException e11) {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
    }
}
