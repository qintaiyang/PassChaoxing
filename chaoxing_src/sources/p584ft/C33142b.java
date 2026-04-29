package p584ft;

import com.chaoxing.core.util.C6782k;
import com.chaoxing.document.BookCertJC;
import com.huawei.hms.push.AttributionReporter;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33142b extends DefaultHandler {

    /* renamed from: a */
    public BookCertJC f127399a = new BookCertJC();

    /* renamed from: b */
    public StringBuffer f127400b = new StringBuffer();

    /* renamed from: a */
    public BookCertJC m134566a() {
        return this.f127399a;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch2, int start, int length) {
        this.f127400b.append(ch2, start, length);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
        String string;
        if (localName.equals("expdate")) {
            this.f127399a.setCertExpdate(this.f127400b.toString());
        } else if (localName.equals("username")) {
            this.f127399a.setUserName(this.f127400b.toString());
        } else if (localName.equals("userid")) {
            this.f127399a.setUserId(this.f127400b.toString());
        } else if (localName.equals("createdate")) {
            this.f127399a.setCreateDate(this.f127400b.toString());
        } else if (localName.equals("ssid")) {
            this.f127399a.setSsid(this.f127400b.toString());
        } else if (localName.equals("key")) {
            this.f127399a.setBookKey(this.f127400b.toString());
        } else if (localName.equals("auth")) {
            this.f127399a.setAuth(this.f127400b.toString());
        } else if (localName.equals("reserve")) {
            this.f127399a.setReserve(this.f127400b.toString());
        } else if (localName.equals("availabletime")) {
            String string2 = this.f127400b.toString();
            if (string2 != null && !C6782k.m24737l(string2)) {
                this.f127399a.setAvailableTime(Integer.valueOf(string2).intValue());
            }
        } else if (localName.equals("encrypt")) {
            String string3 = this.f127400b.toString();
            if (string3 != null && !C6782k.m24737l(string3)) {
                this.f127399a.setEncrypt(Integer.valueOf(string3).intValue());
            }
        } else if (localName.equals("binddingtype") && (string = this.f127400b.toString()) != null && !C6782k.m24737l(string)) {
            this.f127399a.setBinddingType(Integer.valueOf(string).intValue());
        }
        this.f127400b.setLength(0);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
        String value;
        if (localName.equals("copy")) {
            String value2 = atts.getValue(AttributionReporter.SYSTEM_PERMISSION);
            if (value2 == null || C6782k.m24737l(value2)) {
                return;
            }
            this.f127399a.setCopyPermission(Integer.valueOf(value2).intValue());
            return;
        }
        if (localName.equals("print")) {
            String value3 = atts.getValue(AttributionReporter.SYSTEM_PERMISSION);
            if (value3 == null || C6782k.m24737l(value3)) {
                return;
            }
            this.f127399a.setPrintPermission(Integer.valueOf(value3).intValue());
            return;
        }
        if (localName.equals("download")) {
            String value4 = atts.getValue(AttributionReporter.SYSTEM_PERMISSION);
            if (value4 == null || C6782k.m24737l(value4)) {
                return;
            }
            this.f127399a.setDownloadPermission(Integer.valueOf(value4).intValue());
            return;
        }
        if (!localName.equals("spread") || (value = atts.getValue(AttributionReporter.SYSTEM_PERMISSION)) == null || C6782k.m24737l(value)) {
            return;
        }
        this.f127399a.setSpreadPermission(Integer.valueOf(value).intValue());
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
