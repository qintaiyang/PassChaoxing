package p949sq;

import android.text.TextUtils;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.util.PdgParserEx;
import gr.C33386f;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p522dr.C32649f;
import p929rq.C39599g;
import p967tq.C40342e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sq.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40088g {

    /* renamed from: a */
    public static volatile C40088g f146111a;

    /* renamed from: b */
    public static C40088g m162981b() {
        if (f146111a == null) {
            synchronized (C40088g.class) {
                try {
                    if (f146111a == null) {
                        f146111a = new C40088g();
                    }
                } finally {
                }
            }
        }
        return f146111a;
    }

    /* renamed from: a */
    public C40087f m162982a(C39599g bookStorage) throws SAXException, IOException {
        String pdgFileName;
        if (bookStorage.m160723e() == 50) {
            pdgFileName = C33386f.m135290d(6, bookStorage.m160737s(), 0);
        } else if (bookStorage.m160720b() == 51) {
            pdgFileName = C40085d.m162949a().m162951c().getPdgFileName(bookStorage.m160730l().getAbsolutePath(), 6, 1);
        } else {
            pdgFileName = "";
        }
        Book bookM160721c = bookStorage.m160721c();
        String bindingInfo = C40085d.m162949a().m162952d().getBindingInfo(bookM160721c.getBookPath() + File.separator + pdgFileName);
        if (!TextUtils.isEmpty(bindingInfo)) {
            int iM162983c = m162983c(bookStorage, bindingInfo);
            if (iM162983c == 0) {
                return C40087f.m162974d(2);
            }
            if (iM162983c == 1) {
                bookStorage.m160742x(1);
                PdgParserEx pdgParserExM162952d = C40085d.m162949a().m162952d();
                String cReaderBindingInfo = CReader.get().getCallback().getCReaderBindingInfo(bindingInfo, bookM160721c.getUniqueId());
                String cReaderUserNameAll = CReader.get().getCallback().getCReaderUserNameAll(bindingInfo, bookM160721c.getUniqueId());
                pdgParserExM162952d.setBindingInfo(cReaderBindingInfo);
                pdgParserExM162952d.setDid(bookM160721c.getUniqueId());
                pdgParserExM162952d.setUserName(cReaderUserNameAll);
                return C40087f.m162972b();
            }
            return C40087f.m162971a("用户绑定失败");
        }
        return C40087f.m162972b();
    }

    /* renamed from: c */
    public final int m162983c(C39599g bookStorage, String userName) throws SAXException, IOException {
        if (TextUtils.isEmpty(userName)) {
            return -1;
        }
        String cReaderUserLibInfo = CReader.get().getCallback().getCReaderUserLibInfo(userName, bookStorage.m160721c().getUniqueId());
        if (cReaderUserLibInfo == null) {
            return 0;
        }
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C40342e c40342e = new C40342e();
            xMLReader.setContentHandler(c40342e);
            xMLReader.parse(new InputSource(new ByteArrayInputStream(cReaderUserLibInfo.getBytes())));
            ArrayList<C32649f> arrayList = c40342e.f146968a;
            int size = arrayList.size();
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            for (int i11 = 0; i11 < size; i11++) {
                C32649f c32649f = arrayList.get(i11);
                iArr[i11] = c32649f.f126083a;
                iArr2[i11] = c32649f.f126084b;
            }
            bookStorage.m160710J(iArr);
            bookStorage.m160709I(iArr2);
            return 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }
}
