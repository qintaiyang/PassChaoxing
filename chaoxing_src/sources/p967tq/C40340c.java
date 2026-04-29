package p967tq;

import com.chaoxing.reader.document.BookCertInfo;
import com.chaoxing.util.Security;
import gr.C33389i;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p522dr.C32646c;
import p522dr.C32647d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tq.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40340c {

    /* renamed from: a */
    public C32647d f146964a;

    /* renamed from: b */
    public C32646c f146965b;

    /* renamed from: a */
    public final int m163790a() {
        if (this.f146965b == null) {
            return -1;
        }
        StringBuilder sb2 = new StringBuilder();
        String strM132692l = this.f146965b.m132692l();
        if (strM132692l != null) {
            sb2.append(strM132692l);
        }
        String strM132679c = this.f146965b.m132679c();
        if (strM132679c != null) {
            sb2.append(strM132679c);
        }
        String strM132699s = this.f146965b.m132699s();
        if (strM132699s != null) {
            sb2.append(strM132699s);
        }
        String strM132698r = this.f146965b.m132698r();
        if (strM132698r != null) {
            sb2.append(strM132698r);
        }
        String strM132697q = this.f146965b.m132697q();
        if (strM132697q != null) {
            sb2.append(strM132697q);
        }
        String strM132678b = this.f146965b.m132678b();
        if (strM132678b != null) {
            sb2.append(strM132678b);
        }
        String strValueOf = String.valueOf(this.f146965b.m132693m());
        if (strValueOf != null) {
            sb2.append(strValueOf);
        }
        String strValueOf2 = String.valueOf(this.f146965b.m132695o());
        if (strValueOf2 != null) {
            sb2.append(strValueOf2);
        }
        String strValueOf3 = String.valueOf(this.f146965b.m132691k());
        if (strValueOf3 != null) {
            sb2.append(strValueOf3);
        }
        String strValueOf4 = String.valueOf(this.f146965b.m132696p());
        if (strValueOf4 != null) {
            sb2.append(strValueOf4);
        }
        String strValueOf5 = String.valueOf(this.f146965b.m132689i());
        if (strValueOf5 != null) {
            sb2.append(strValueOf5);
        }
        String strValueOf6 = String.valueOf(this.f146965b.m132694n());
        if (strValueOf6 != null) {
            sb2.append(strValueOf6);
        }
        String strValueOf7 = String.valueOf(this.f146965b.m132690j());
        if (strValueOf7 != null) {
            sb2.append(strValueOf7);
        }
        String strMakeAuthCodeV2 = new Security().MakeAuthCodeV2(sb2.toString());
        String strM132677a = this.f146965b.m132677a();
        if (strMakeAuthCodeV2 == null || strM132677a == null) {
            return -2;
        }
        return strMakeAuthCodeV2.compareToIgnoreCase(strM132677a) != 0 ? -3 : 0;
    }

    /* renamed from: b */
    public C32646c m163791b() {
        return this.f146965b;
    }

    /* renamed from: c */
    public String m163792c() {
        C32646c c32646c = this.f146965b;
        if (c32646c == null) {
            return null;
        }
        return c32646c.m132678b();
    }

    /* renamed from: d */
    public int m163793d(BookCertInfo bci) throws SAXException, IOException {
        String str;
        if (bci == null || (str = bci.certXml) == null || str.length() < 4) {
            return -10;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C40338a c40338a = new C40338a();
            xMLReader.setContentHandler(c40338a);
            InputSource inputSource = new InputSource(new ByteArrayInputStream(bci.certXml.getBytes()));
            inputSource.setEncoding("UTF-8");
            xMLReader.parse(inputSource);
            this.f146965b = c40338a.m163788a();
            return m163790a();
        } catch (Exception unused) {
            return -20;
        }
    }

    /* renamed from: e */
    public boolean m163794e(BookCertInfo bci) {
        String str;
        if (bci == null || (str = bci.certParam) == null || str.length() < 4) {
            return false;
        }
        if (this.f146964a == null) {
            this.f146964a = new C32647d();
        }
        C33389i c33389i = new C33389i();
        c33389i.m135308b(bci.certParam);
        m163795f(c33389i, "ver");
        m163795f(c33389i, "un");
        m163795f(c33389i, "type");
        m163795f(c33389i, "unit");
        return true;
    }

    /* renamed from: f */
    public final void m163795f(C33389i sp2, String Key) {
        String strM135307a;
        if (this.f146964a == null || Key == null || (strM135307a = sp2.m135307a(Key)) == null) {
            return;
        }
        if (Key.equalsIgnoreCase("ver")) {
            this.f146964a.m132714h(Integer.valueOf(strM135307a).intValue());
            return;
        }
        if (Key.equalsIgnoreCase("type")) {
            this.f146964a.m132711e(Integer.valueOf(strM135307a).intValue());
        } else if (Key.equalsIgnoreCase("unit")) {
            this.f146964a.m132712f(Integer.valueOf(strM135307a).intValue());
        } else if (Key.equalsIgnoreCase("un")) {
            this.f146964a.m132713g(strM135307a);
        }
    }
}
