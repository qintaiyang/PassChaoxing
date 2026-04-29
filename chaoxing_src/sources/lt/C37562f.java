package lt;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import ht.C33688c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.apache.http.util.ByteArrayBuffer;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p694jt.C35201c;
import p694jt.C35202d;
import p724kt.C37264a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lt.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37562f {

    /* renamed from: i */
    public static final String f138555i = "ParserTopRecommend";

    /* renamed from: c */
    public String f138558c;

    /* renamed from: d */
    public VideoSeriesInfo f138559d;

    /* renamed from: f */
    public ByteArrayBuffer f138561f;

    /* renamed from: e */
    public ArrayList<VideoSeriesInfo> f138560e = null;

    /* renamed from: g */
    public C35201c f138562g = null;

    /* renamed from: h */
    public ArrayList<C35202d> f138563h = null;

    /* renamed from: a */
    public int f138556a = -1;

    /* renamed from: b */
    public int f138557b = 0;

    /* renamed from: a */
    public final void m154445a() throws XmlPullParserException, IOException {
        if (this.f138558c == null) {
            this.f138556a = 1;
            return;
        }
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(this.f138558c.getBytes()), "UTF-8");
        try {
            String str = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (name.equals("count")) {
                        this.f138557b = 0;
                    }
                    str = name;
                } else if (eventType == 4) {
                    String text = xmlPullParserNewPullParser.getText();
                    if (str.equals("count")) {
                        this.f138557b = Integer.valueOf(text).intValue();
                        return;
                    }
                } else {
                    continue;
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (XmlPullParserException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m154446b() throws XmlPullParserException, IOException {
        if (this.f138558c == null) {
            this.f138556a = 1;
            return;
        }
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(this.f138558c.getBytes()), "UTF-8");
        try {
            String name = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 0) {
                    this.f138560e = new ArrayList<>();
                } else if (eventType == 2) {
                    name = xmlPullParserNewPullParser.getName();
                    if (name.equals("seriesitem")) {
                        this.f138559d = new VideoSeriesInfo();
                    }
                } else if (eventType == 3) {
                    if (xmlPullParserNewPullParser.getName().equals("seriesitem")) {
                        this.f138560e.add(this.f138559d);
                        this.f138559d = null;
                    }
                } else if (eventType == 4) {
                    String text = xmlPullParserNewPullParser.getText();
                    if (name.equals("id")) {
                        this.f138559d.setSerid(text);
                    } else if (name.equals("title")) {
                        this.f138559d.setTitle(text);
                    } else if (name.equals("owner")) {
                        this.f138559d.setKeySpeaker(text);
                    } else if (name.equals("catename")) {
                        this.f138559d.setSubject(text);
                    } else if (name.equals("coverurl")) {
                        this.f138559d.setCover(text);
                    } else if (name.equals(C33688c.d.f128924q)) {
                        this.f138559d.setScore(text);
                    } else if (name.equals("scorecount")) {
                        this.f138559d.setScoreCount(text);
                    } else if (name.equals("date")) {
                        this.f138559d.setDate(text);
                    } else if (name.equals("ownerintro")) {
                        this.f138559d.setAbstracts(text);
                    } else if (name.equals(C33688c.d.f128922o)) {
                        this.f138559d.setPlaytimes(text);
                    } else if (name.equals("ownerphoto")) {
                        this.f138559d.setSpeakerPhoto(text);
                    }
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (XmlPullParserException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        r7.f138557b = java.lang.Integer.valueOf(r3).intValue();
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m154447c() throws XmlPullParserException, IOException {
        if (this.f138558c == null) {
            this.f138556a = 1;
            return 0;
        }
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(this.f138558c.getBytes()), "UTF-8");
        try {
            int eventType = xmlPullParserNewPullParser.getEventType();
            String str = null;
            while (true) {
                if (eventType == 1) {
                    break;
                }
                if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (name.equals("count")) {
                        this.f138557b = 0;
                    }
                    str = name;
                } else if (eventType == 4) {
                    String text = xmlPullParserNewPullParser.getText();
                    if (str.equals("count")) {
                        break;
                    }
                } else {
                    continue;
                }
                eventType = xmlPullParserNewPullParser.next();
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        } catch (XmlPullParserException e12) {
            e12.printStackTrace();
        }
        return this.f138557b;
    }

    /* renamed from: d */
    public ArrayList<C35202d> m154448d() {
        if (this.f138558c == "") {
            this.f138556a = 2;
            return null;
        }
        try {
            m154456l();
            this.f138556a = 0;
            return this.f138563h;
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f138556a = 3;
            return null;
        }
    }

    /* renamed from: e */
    public void m154449e(String surl) {
        C37264a c37264a = new C37264a();
        c37264a.m153226h(surl);
        c37264a.m153223e();
        this.f138558c = c37264a.m153225g();
        if (c37264a.m153224f() != 200) {
            this.f138556a = 1;
        } else {
            this.f138556a = 0;
        }
    }

    /* renamed from: f */
    public int m154450f() {
        return this.f138556a;
    }

    /* renamed from: g */
    public int m154451g() throws IOException {
        if (this.f138558c == "") {
            this.f138556a = 2;
            return 0;
        }
        try {
            m154445a();
            this.f138556a = 0;
            return this.f138557b;
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
            this.f138556a = 3;
            return 0;
        }
    }

    /* renamed from: h */
    public ArrayList<VideoSeriesInfo> m154452h() {
        return this.f138560e;
    }

    /* renamed from: i */
    public ArrayList<VideoSeriesInfo> m154453i() throws IOException {
        if (this.f138558c == "") {
            this.f138556a = 2;
            return null;
        }
        try {
            m154446b();
            this.f138556a = 0;
            return this.f138560e;
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
            this.f138556a = 3;
            return null;
        }
    }

    /* renamed from: j */
    public ArrayList<VideoSeriesInfo> m154454j() {
        if (this.f138558c == "") {
            this.f138556a = 2;
            return null;
        }
        try {
            m154460p();
        } catch (IOException e11) {
            e11.printStackTrace();
            this.f138556a = 3;
        } catch (ParserConfigurationException e12) {
            e12.printStackTrace();
        } catch (SAXException e13) {
            e13.printStackTrace();
        }
        this.f138556a = 0;
        return this.f138560e;
    }

    /* renamed from: k */
    public C35201c m154455k() {
        if (this.f138558c == "") {
            this.f138556a = 2;
            return null;
        }
        try {
            m154459o();
            this.f138556a = 0;
            return this.f138562g;
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f138556a = 3;
            return null;
        }
    }

    /* renamed from: l */
    public final void m154456l() throws Exception {
        if (this.f138558c == null) {
            return;
        }
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(this.f138558c.getBytes()), "UTF-8");
        C35202d c35202d = null;
        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
            if (eventType == 0) {
                this.f138563h = new ArrayList<>();
            } else if (eventType == 2) {
                String name = xmlPullParserNewPullParser.getName();
                if (name.equals("cateitem")) {
                    c35202d = new C35202d();
                }
                if (c35202d != null) {
                    if (name.equals("id")) {
                        c35202d.m140016i(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("name")) {
                        c35202d.m140023p(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("level")) {
                        c35202d.m140022o(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("parentid")) {
                        c35202d.m140020m(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("seriescount")) {
                        c35202d.m140021n(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("subcategory")) {
                        c35202d.m140019l(new String(xmlPullParserNewPullParser.nextText()));
                    }
                }
            } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("cateitem")) {
                this.f138563h.add(c35202d);
            }
        }
    }

    /* renamed from: m */
    public ArrayList<SSVideoPlayListBean> m154457m() throws Exception {
        ArrayList<SSVideoPlayListBean> arrayList = null;
        if (this.f138558c == null) {
            return null;
        }
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(this.f138558c.getBytes()), "UTF-8");
        SSVideoPlayListBean sSVideoPlayListBean = null;
        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
            if (eventType == 0) {
                arrayList = new ArrayList<>();
            } else if (eventType == 2) {
                String name = xmlPullParserNewPullParser.getName();
                if (name.equals("videoitem")) {
                    sSVideoPlayListBean = new SSVideoPlayListBean();
                }
                if (sSVideoPlayListBean != null) {
                    if (name.equals("id")) {
                        sSVideoPlayListBean.setStrVideoId(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("cateid")) {
                        sSVideoPlayListBean.setStrCateId(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("title")) {
                        sSVideoPlayListBean.setStrVideoFileName(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("owner")) {
                        sSVideoPlayListBean.setStrSpeaker(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("seriesid")) {
                        sSVideoPlayListBean.setStrSeriesId(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("series")) {
                        sSVideoPlayListBean.setStrVideoName(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("coverurl")) {
                        sSVideoPlayListBean.setStrRemoteCoverUrl(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("url1")) {
                        sSVideoPlayListBean.setStrVideoRemoteUrl(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("m3u8")) {
                        sSVideoPlayListBean.setStrM3u8Url(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("catename")) {
                        sSVideoPlayListBean.setStrCateName(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals(C33688c.d.f128924q)) {
                        sSVideoPlayListBean.setStrScore(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("scorecount")) {
                        sSVideoPlayListBean.setStrScoreCount(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals(C33688c.d.f128922o)) {
                        sSVideoPlayListBean.setStrPlayTimes(new String(xmlPullParserNewPullParser.nextText()));
                    }
                }
            } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("videoitem")) {
                arrayList.add(sSVideoPlayListBean);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public ArrayList<VideoSeriesInfo> m154458n() throws Exception {
        if (this.f138558c == null) {
            return null;
        }
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(this.f138558c.getBytes()), "UTF-8");
        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
            if (eventType == 0) {
                this.f138560e = new ArrayList<>();
            } else if (eventType == 2) {
                String name = xmlPullParserNewPullParser.getName();
                if (name.equals("seriesitem")) {
                    this.f138559d = new VideoSeriesInfo();
                }
                if (this.f138559d != null) {
                    if (name.equals("id")) {
                        this.f138559d.setSerid(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("title")) {
                        this.f138559d.setTitle(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("owner")) {
                        this.f138559d.setKeySpeaker(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("catename")) {
                        this.f138559d.setSubject(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("coverurl")) {
                        this.f138559d.setCover(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("ownerintro")) {
                        this.f138559d.setAbstracts(new String(xmlPullParserNewPullParser.nextText()));
                    }
                    if (name.equals("ownerphoto")) {
                        this.f138559d.setSpeakerPhoto(new String(xmlPullParserNewPullParser.nextText()));
                    }
                }
            } else if (eventType == 3 && xmlPullParserNewPullParser.getName().equals("seriesitem")) {
                this.f138560e.add(this.f138559d);
            }
        }
        return this.f138560e;
    }

    /* renamed from: o */
    public final void m154459o() throws Exception {
        if (this.f138558c == null) {
            this.f138556a = 1;
            return;
        }
        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
        xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(this.f138558c.getBytes()), "UTF-8");
        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
            if (eventType == 2) {
                String name = xmlPullParserNewPullParser.getName();
                if ("user".equals(name)) {
                    this.f138562g = new C35201c();
                }
                if (this.f138562g != null) {
                    if ("status".equals(name)) {
                        this.f138562g.m140006j(Integer.valueOf(xmlPullParserNewPullParser.nextText()).intValue());
                    }
                    if ("xingbi".equals(name)) {
                        this.f138562g.m140003g(Integer.valueOf(xmlPullParserNewPullParser.nextText()));
                    }
                    if ("ismb".equals(name)) {
                        this.f138562g.m140004h(Integer.valueOf(xmlPullParserNewPullParser.nextText()).intValue());
                    }
                    if ("usertype".equals(name)) {
                        this.f138562g.m140007k(new String(xmlPullParserNewPullParser.nextText()));
                    }
                }
            }
        }
    }

    /* renamed from: p */
    public final void m154460p() throws ParserConfigurationException, SAXException, IOException {
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C37560d c37560d = new C37560d();
            xMLReader.setContentHandler(c37560d);
            InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(this.f138561f.toByteArray()), "UTF-8");
            xMLReader.parse(new InputSource(inputStreamReader));
            this.f138560e = c37560d.m154441a();
            inputStreamReader.close();
        } catch (IOException e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22905d(f138555i, e11.toString());
        } catch (ParserConfigurationException e12) {
            e12.printStackTrace();
            C6335d.m22919d().mo22905d(f138555i, e12.toString());
        } catch (SAXException e13) {
            e13.printStackTrace();
            C6335d.m22919d().mo22905d(f138555i, e13.toString());
        }
    }

    /* renamed from: s */
    public void m154463s(String xml) {
        this.f138558c = xml;
    }

    /* renamed from: q */
    public ArrayList<VideoSeriesInfo> m154461q() throws Exception {
        SAXParser sAXParserNewSAXParser = SAXParserFactory.newInstance().newSAXParser();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f138558c.getBytes());
        C37560d c37560d = new C37560d();
        sAXParserNewSAXParser.parse(byteArrayInputStream, c37560d);
        byteArrayInputStream.close();
        return c37560d.m154441a();
    }

    /* renamed from: r */
    public ArrayList<VideoSeriesInfo> m154462r() throws Exception {
        SAXParser sAXParserNewSAXParser = SAXParserFactory.newInstance().newSAXParser();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f138558c.getBytes());
        C37560d c37560d = new C37560d();
        sAXParserNewSAXParser.parse(byteArrayInputStream, c37560d);
        byteArrayInputStream.close();
        return c37560d.m154441a();
    }
}
