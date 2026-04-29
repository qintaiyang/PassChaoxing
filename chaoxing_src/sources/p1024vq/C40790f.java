package p1024vq;

import android.text.TextUtils;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.reader.pdz.document.BookMeta;
import gr.C33381a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p522dr.C32644a;
import p929rq.C39599g;
import p929rq.C39600h;
import p949sq.AbstractC40083b;
import p949sq.C40085d;
import p949sq.C40086e;
import p967tq.C40339b;
import p967tq.C40341d;
import p996uq.C40558f;
import p996uq.InterfaceC40555c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40790f extends AbstractC40083b {
    @Override // p949sq.AbstractC40083b
    /* renamed from: a */
    public boolean mo162935a() throws SAXException, IOException {
        Book bookM160721c = this.f146081a.m160721c();
        if (TextUtils.isEmpty(bookM160721c.getUniqueId())) {
            return false;
        }
        String cert = C40085d.m162949a().m162952d().getCert(bookM160721c.getBookPath(), "0", bookM160721c.getUniqueId());
        if (TextUtils.isEmpty(cert)) {
            return false;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C40339b c40339b = new C40339b();
            xMLReader.setContentHandler(c40339b);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(cert.getBytes())));
            C32644a c32644aM163789a = c40339b.m163789a();
            if (c32644aM163789a != null && !TextUtils.isEmpty(c32644aM163789a.m132652b())) {
                bookM160721c.setBookKey(c32644aM163789a.m132652b());
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: e */
    public InterfaceC40555c mo162939e() {
        return new C40558f(this.f146081a);
    }

    public C40790f(C39599g bookStorage) {
        super(bookStorage);
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: c */
    public boolean mo162937c() throws SAXException, IOException {
        BookMeta bookMetaM163796a;
        String metaDataEx = C40085d.m162949a().m162952d().getMetaDataEx(this.f146081a.m160721c().getBookPath());
        if (metaDataEx != null && metaDataEx.length() >= 4) {
            try {
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                C40341d c40341d = new C40341d();
                xMLReader.setContentHandler(c40341d);
                xMLReader.parse(new InputSource(new ByteArrayInputStream(metaDataEx.getBytes())));
                bookMetaM163796a = c40341d.m163796a();
            } catch (Exception e11) {
                e11.printStackTrace();
                bookMetaM163796a = null;
            }
            Book bookM160721c = this.f146081a.m160721c();
            if (bookMetaM163796a != null) {
                bookM160721c.setSsId(bookMetaM163796a.ssid);
                bookM160721c.setTitle(bookMetaM163796a.title);
                bookM160721c.setAuthor(bookMetaM163796a.author);
                bookM160721c.setPublisher(bookMetaM163796a.publisher);
                bookM160721c.setPublishdate(bookMetaM163796a.publishdate);
                this.f146081a.m160712L(bookMetaM163796a.pageNum);
                return true;
            }
        }
        return false;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: d */
    public boolean mo162938d() {
        int iM160733o;
        int iM160737s;
        int[] pageInfo = C40085d.m162949a().m162952d().getPageInfo();
        if (pageInfo == null || pageInfo.length == 0) {
            return false;
        }
        int i11 = pageInfo[0];
        pageInfo[0] = i11 - 1;
        if (i11 - 2 < 1) {
            pageInfo[0] = 1;
        }
        this.f146081a.m160715O(pageInfo[0]);
        if (this.f146081a.m160733o() > 0) {
            iM160733o = this.f146081a.m160733o();
        } else {
            iM160733o = pageInfo[6];
        }
        pageInfo[6] = iM160733o;
        ArrayList arrayList = new ArrayList();
        for (int i12 = 1; i12 <= 9; i12++) {
            C39600h c39600h = new C39600h();
            c39600h.m160750f(pageInfo[i12]);
            c39600h.m160751g(i12);
            if (i12 == 6) {
                iM160737s = this.f146081a.m160737s();
            } else {
                iM160737s = 1;
            }
            c39600h.m160752h(iM160737s);
            c39600h.m160749e(C33381a.m135252h(i12));
            arrayList.add(c39600h);
        }
        this.f146081a.m160713M(arrayList);
        return true;
    }

    @Override // p949sq.AbstractC40083b
    /* renamed from: h */
    public C40086e mo162942h() {
        if (!m162936b()) {
            return C40086e.m162957c("图书不存在");
        }
        if (!mo162935a()) {
            return C40086e.m162957c("获取图书key失败");
        }
        if (!mo162937c()) {
            return C40086e.m162957c("获取图书mate数据异常");
        }
        if (!mo162938d()) {
            return C40086e.m162957c("解析图书page信息异常");
        }
        return C40086e.m162960f(this.f146081a);
    }
}
