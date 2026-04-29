package com.chaoxing.reader.util;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Xml;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.bookreader.InterfaceC23515h;
import com.chaoxing.reader.note.C23762d;
import com.chaoxing.reader.note.C23764f;
import com.chaoxing.reader.note.C23765g;
import com.chaoxing.reader.note.NoteContainer;
import com.chaoxing.reader.note.NoteLayer;
import com.chaoxing.reader.note.NotePopViewContainer;
import com.chaoxing.reader.note.NoteView;
import com.chaoxing.reader.note.TagLayer;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xmlpull.v1.XmlSerializer;
import p1059wq.C41225c;
import p637hx.C33715o;
import p643i2.AbstractC33807e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23889n {

    /* renamed from: b */
    public InterfaceC23515h f89628b;

    /* renamed from: f */
    public Document f89632f;

    /* renamed from: g */
    public String f89633g;

    /* renamed from: h */
    public ArrayList<NoteLayer> f89634h;

    /* renamed from: i */
    public ArrayList<TagLayer> f89635i;

    /* renamed from: j */
    public File f89636j;

    /* renamed from: k */
    public String f89637k;

    /* renamed from: l */
    public Context f89638l;

    /* renamed from: m */
    public DocumentBuilderFactory f89639m;

    /* renamed from: n */
    public DocumentBuilder f89640n;

    /* renamed from: o */
    public NoteContainer f89641o;

    /* renamed from: p */
    public NotePopViewContainer f89642p;

    /* renamed from: q */
    public NoteView f89643q;

    /* renamed from: r */
    public Paint f89644r;

    /* renamed from: s */
    public String f89645s;

    /* renamed from: t */
    public String f89646t;

    /* renamed from: v */
    public float f89648v;

    /* renamed from: a */
    public final String f89627a = "Note4XmlParser";

    /* renamed from: c */
    public final String f89629c = C41225c.f149684w;

    /* renamed from: d */
    public final String f89630d = ".temp";

    /* renamed from: e */
    public final int f89631e = 1024;

    /* renamed from: u */
    public boolean f89647u = false;

    /* renamed from: w */
    public float f89649w = 1.0f;

    /* renamed from: x */
    public final String f89650x = "Line";

    /* renamed from: y */
    public final String f89651y = "HighLight";

    /* renamed from: z */
    public final String f89652z = "Note";

    /* renamed from: A */
    public final String f89622A = "FreedomLine";

    /* renamed from: B */
    public final String f89623B = "Link";

    /* renamed from: C */
    public float f89624C = 5.0f;

    /* renamed from: D */
    public SimpleDateFormat f89625D = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: E */
    public boolean f89626E = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.util.n$a */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C23889n.this.f89626E = true;
            C23889n.this.m97119D();
            C23889n.this.f89626E = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.util.n$b */
    public class b extends Thread {
        final /* synthetic */ int val$sleepNum;

        public b(final int val$sleepNum) {
            this.val$sleepNum = val$sleepNum;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C23889n.this.f89626E = true;
            C23889n.this.m97119D();
            C23889n.this.f89626E = false;
            C23889n.this.f89628b.onSaveNoteComplete(true, this.val$sleepNum);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0080 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:12:0x0011, B:26:0x0057, B:27:0x005a, B:44:0x007a, B:46:0x0080, B:51:0x008b, B:53:0x0090, B:54:0x0093, B:41:0x0074), top: B:67:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:12:0x0011, B:26:0x0057, B:27:0x005a, B:44:0x007a, B:46:0x0080, B:51:0x008b, B:53:0x0090, B:54:0x0093, B:41:0x0074), top: B:67:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m97119D() {
        FileOutputStream fileOutputStream;
        if (this.f89632f == null) {
            return;
        }
        if (this.f89645s != null && this.f89646t != null) {
            File file = new File(this.f89646t);
            File file2 = new File(this.f89645s);
            Transformer transformer = null;
            try {
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                try {
                    DOMSource dOMSource = new DOMSource(this.f89632f);
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        StreamResult streamResult = new StreamResult(fileOutputStream);
                        transformerNewTransformer.setOutputProperty("encoding", C33715o.f129071g);
                        transformerNewTransformer.transform(dOMSource, streamResult);
                        transformerNewTransformer.reset();
                    } catch (Exception e11) {
                        e = e11;
                        transformer = transformerNewTransformer;
                        try {
                            m97142o(e, "save");
                            file.delete();
                            if (transformer != null) {
                                transformer.reset();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (file.exists()) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (transformer != null) {
                                transformer.reset();
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        transformer = transformerNewTransformer;
                        if (transformer != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
            } catch (Exception e13) {
                e = e13;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
            try {
                fileOutputStream.close();
            } catch (Exception unused2) {
            }
            if (file.exists()) {
                file2.delete();
                file.renameTo(file2);
            }
        }
    }

    /* renamed from: f */
    public int m97133f(int srcColor) {
        int[] iArr = new int[3];
        for (int i11 = 0; i11 < 3; i11++) {
            iArr[i11] = (srcColor >> (i11 * 8)) & 255;
        }
        int i12 = Integer.MIN_VALUE;
        for (int i13 = 0; i13 < 3; i13++) {
            i12 += iArr[i13] << ((2 - i13) * 8);
        }
        return i12;
    }

    /* renamed from: A */
    public void m97116A(NoteLayer noteLayer, TagLayer tagLayer) {
        Element element;
        Element element2;
        Element element3;
        Element element4;
        if (noteLayer != null && (element3 = noteLayer.f88551s) != null && (element4 = noteLayer.f88552t) != null) {
            element4.removeChild(element3);
        }
        if (tagLayer != null && (element = tagLayer.f88836p) != null && (element2 = tagLayer.f88837q) != null) {
            element2.removeChild(element);
        }
        m97131d();
    }

    /* renamed from: B */
    public void m97117B() throws DOMException {
        NodeList elementsByTagName;
        Document document = this.f89632f;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null) {
            return;
        }
        int length = elementsByTagName.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            Node nodeItem = elementsByTagName.item(i11);
            nodeItem.getParentNode().removeChild(nodeItem);
        }
        this.f89641o.setVisibility(8);
        this.f89641o.m95889e();
        ((Element) this.f89632f.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", "0");
        m97131d();
    }

    /* renamed from: C */
    public void m97118C(String pageNo, String pageType) throws DOMException, NumberFormatException {
        NodeList elementsByTagName;
        Document document = this.f89632f;
        if (document == null || this.f89641o == null || this.f89643q == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
            return;
        }
        for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
            Element element = (Element) elementsByTagName.item(i11);
            String attribute = element.getAttribute("PageNum");
            String attribute2 = element.getAttribute("Type");
            if (pageNo.equals(attribute) && pageType.equals(attribute2)) {
                element.getParentNode().removeChild(element);
                int i12 = Integer.parseInt(pageNo);
                int i13 = Integer.parseInt(pageType);
                NoteContainer noteContainer = this.f89641o;
                if (i13 == noteContainer.f88503t && i12 == noteContainer.f88502s) {
                    noteContainer.setVisibility(8);
                    this.f89641o.m95889e();
                }
            }
        }
        ((Element) this.f89632f.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", String.valueOf(Integer.parseInt(r8.getAttribute("NUM")) - 1));
        m97131d();
    }

    /* renamed from: E */
    public final void m97120E(NoteLayer noteLayer, SimpleDateFormat dateFormat, Element child, String pageWidth, String pageHeight) throws DOMException {
        float strokeWidth = noteLayer.f88542j - noteLayer.f88540h;
        float strokeWidth2 = noteLayer.f88543k - noteLayer.f88541i;
        child.setAttribute("Relative", "0," + pageWidth + "," + pageHeight);
        int strokeWidth3 = (int) noteLayer.f88540h;
        int strokeWidth4 = (int) noteLayer.f88541i;
        if (noteLayer.f88539g == 1) {
            strokeWidth3 = (int) (strokeWidth3 - ((noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue()) / 2.0f));
            strokeWidth4 = (int) (strokeWidth4 - ((noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue()) / 2.0f));
            strokeWidth += noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue();
            strokeWidth2 += noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue();
        }
        child.setAttribute("X", String.valueOf(strokeWidth3));
        child.setAttribute("Y", String.valueOf(strokeWidth4));
        if (strokeWidth != 0.0f) {
            child.setAttribute("Width", String.valueOf(strokeWidth));
        } else if (noteLayer.f88539g == 3) {
            child.setAttribute("Width", "0");
        } else {
            child.setAttribute("Width", child.getAttribute("PenWidth"));
        }
        if (strokeWidth2 != 0.0f) {
            child.setAttribute("Height", String.valueOf(strokeWidth2));
        } else if (noteLayer.f88539g == 3) {
            child.setAttribute("Height", "0");
        } else {
            child.setAttribute("Height", child.getAttribute("PenWidth"));
        }
        child.setAttribute("Color", String.valueOf(m97133f(noteLayer.f88548p.getColor())));
        child.setAttribute("datetime", dateFormat.format(new Date()));
    }

    /* renamed from: F */
    public void m97121F(File homeFolder) {
        this.f89636j = homeFolder;
    }

    /* renamed from: G */
    public void m97122G(boolean isLoaded) {
        this.f89647u = isLoaded;
    }

    /* renamed from: H */
    public final void m97123H(Element pageElement, Element elmt, float sx2, float sy2, float ex2, float ey2, NoteLayer noteLayer) {
        noteLayer.f88551s = elmt;
        noteLayer.f88552t = pageElement;
        noteLayer.m95903a(sx2, sy2, ex2, ey2, this.f89643q, this.f89644r, this.f89641o, this.f89642p);
        this.f89641o.f88495l.add(noteLayer);
        noteLayer.m95908f(this.f89648v, 0.0f, 0.0f);
    }

    /* renamed from: I */
    public void m97124I(InterfaceC23515h mNoteListener) {
        this.f89628b = mNoteListener;
    }

    /* renamed from: J */
    public final void m97125J(Element elmt) {
        String attribute = elmt.getAttribute("PenWidth");
        String attribute2 = elmt.getAttribute("Color");
        if (attribute == null || "".equals(attribute)) {
            this.f89644r.setStrokeWidth(5.0f);
        } else {
            float f11 = Float.parseFloat(attribute) * (this.f89649w != 1.0f ? 0.5f : 1.0f);
            this.f89624C = f11;
            this.f89644r.setStrokeWidth(f11);
        }
        if (attribute2 == null || "".equals(attribute2)) {
            this.f89644r.setColor(-2147483393);
        } else {
            this.f89644r.setColor(m97133f(Integer.parseInt(attribute2)));
        }
    }

    /* renamed from: K */
    public void m97126K(String publicDir) {
        this.f89637k = publicDir;
    }

    /* renamed from: M */
    public void m97128M(NoteLayer noteLayer, TagLayer tagLayer, PointF left) {
        C23889n c23889n;
        Element element;
        Element element2;
        if (noteLayer == null || (element = noteLayer.f88551s) == null) {
            c23889n = this;
            element = null;
        } else {
            if (element == null) {
                return;
            }
            element.setAttribute("PenWidth", String.valueOf(noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue()));
            c23889n = this;
            c23889n.m97120E(noteLayer, this.f89625D, element, String.valueOf(this.f89641o.getmPageWidth()), String.valueOf(this.f89641o.getmPageHeight()));
            int i11 = noteLayer.f88539g;
            if (i11 == 5) {
                m97129b(element, noteLayer);
            } else if (i11 == 6) {
                C23765g c23765g = noteLayer.getmNoteLink();
                if (c23765g.m96180h() == 3) {
                    element.removeAttribute("Hyperlink");
                    element.setAttribute("PageNum", String.valueOf(c23765g.m96177e()));
                    element.setAttribute("PageType", String.valueOf(c23765g.m96178f()));
                } else if (c23765g.m96180h() == 0) {
                    element.removeAttribute("PageNum");
                    element.removeAttribute("PageType");
                    element.setAttribute("Hyperlink", String.valueOf(c23765g.m96181i()));
                }
            }
        }
        if (tagLayer != null && (element2 = tagLayer.f88836p) != null) {
            if (element2 == null) {
                return;
            }
            element2.setAttribute("Text", tagLayer.f88823c);
            element2.setAttribute("Relative", "0," + c23889n.f89641o.getmPageWidth() + "," + c23889n.f89641o.getmPageHeight());
            element2.setAttribute("Color", String.valueOf(m97133f(tagLayer.f88821a.getTextColors().getDefaultColor())));
            element = element2;
        }
        if (element == null) {
            return;
        }
        element.setAttribute("X", String.valueOf(left.x));
        element.setAttribute("Y", String.valueOf(left.y));
        m97131d();
    }

    /* renamed from: c */
    public void m97130c(NoteLayer noteLayer, TagLayer tagLayer, String pageNo, String pageType, String pageWidth, String pageHeight) {
        if (this.f89632f == null) {
            return;
        }
        if ((noteLayer == null && tagLayer == null) || pageNo == null || "".equals(pageNo)) {
            return;
        }
        if (noteLayer == null || noteLayer.f88533a) {
            if (tagLayer == null || tagLayer.f88835o) {
                NodeList elementsByTagName = this.f89632f.getElementsByTagName("Page");
                if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
                    Element elementM97141n = m97141n(pageNo, pageType, pageWidth, pageHeight);
                    m97149v().appendChild(elementM97141n);
                    m97137j(noteLayer, tagLayer, elementM97141n, pageWidth, pageHeight);
                } else {
                    boolean z11 = false;
                    for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                        Element element = (Element) elementsByTagName.item(i11);
                        if (pageNo.equals(element.getAttribute("PageNum")) && pageType.equals(element.getAttribute("Type"))) {
                            m97137j(noteLayer, tagLayer, element, pageWidth, pageHeight);
                            z11 = true;
                        }
                    }
                    if (!z11) {
                        Element elementM97141n2 = m97141n(pageNo, pageType, pageWidth, pageHeight);
                        m97149v().appendChild(elementM97141n2);
                        m97137j(noteLayer, tagLayer, elementM97141n2, pageWidth, pageHeight);
                    }
                }
                m97131d();
            }
        }
    }

    /* renamed from: d */
    public void m97131d() {
        if (this.f89626E) {
            return;
        }
        new a().start();
    }

    /* renamed from: e */
    public void m97132e(final int sleepNum) {
        if (this.f89626E) {
            this.f89628b.onSaveNoteComplete(false, sleepNum);
        } else {
            new b(sleepNum).start();
        }
    }

    /* renamed from: h */
    public final boolean m97135h(File newFile) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f89636j.getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(this.f89633g);
        sb2.append(str);
        sb2.append("note.ann");
        File file = new File(sb2.toString());
        if (!file.exists()) {
            return false;
        }
        C23762d.m96128d(file, newFile.getParentFile(), newFile.getName());
        C23762d.m96128d(file, new File(this.f89637k + str + "note"), newFile.getName());
        C23762d.m96132h(file);
        return true;
    }

    /* renamed from: i */
    public final boolean m97136i(File newFile) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f89637k);
        String str = File.separator;
        sb2.append(str);
        sb2.append("note");
        sb2.append(str);
        sb2.append(this.f89633g);
        sb2.append(C41225c.f149684w);
        File file = new File(sb2.toString());
        if (!file.exists()) {
            return false;
        }
        C23762d.m96128d(file, newFile.getParentFile(), newFile.getName());
        return true;
    }

    /* renamed from: j */
    public final void m97137j(NoteLayer noteLayer, TagLayer tagLayer, Element pageElement, String pageWidth, String pageHeight) throws DOMException {
        Element elementM97140m;
        if (noteLayer != null) {
            int i11 = noteLayer.f88539g;
            if (i11 == 3) {
                elementM97140m = this.f89632f.createElement("Line");
                elementM97140m.setAttribute("PenWidth", String.valueOf(noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue()));
                m97120E(noteLayer, this.f89625D, elementM97140m, pageWidth, pageHeight);
            } else if (i11 == 1) {
                elementM97140m = this.f89632f.createElement("HighLight");
                elementM97140m.setAttribute("PenWidth", String.valueOf(noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue()));
                m97120E(noteLayer, this.f89625D, elementM97140m, pageWidth, pageHeight);
                elementM97140m.setAttribute("Y", String.valueOf(noteLayer.f88541i - (Float.parseFloat(elementM97140m.getAttribute("PenWidth")) / 2.0f)));
            } else if (i11 == 4) {
                elementM97140m = this.f89632f.createElement("HighLight");
                m97120E(noteLayer, this.f89625D, elementM97140m, pageWidth, pageHeight);
            } else if (i11 == 5) {
                elementM97140m = m97139l(noteLayer, this.f89625D, pageWidth, pageHeight);
                if (elementM97140m != null) {
                    m97129b(elementM97140m, noteLayer);
                }
            } else {
                elementM97140m = i11 == 6 ? m97140m(noteLayer, this.f89625D, pageWidth, pageHeight) : null;
            }
            if (elementM97140m != null) {
                pageElement.appendChild(elementM97140m);
                noteLayer.f88551s = elementM97140m;
                noteLayer.f88552t = pageElement;
            }
        }
        if (tagLayer != null) {
            Element elementCreateElement = this.f89632f.createElement("Note");
            elementCreateElement.setAttribute("Relative", "0," + pageWidth + "," + pageHeight);
            elementCreateElement.setAttribute("X", String.valueOf(tagLayer.f88824d));
            elementCreateElement.setAttribute("Y", String.valueOf(tagLayer.f88825e));
            elementCreateElement.setAttribute("Width", "72");
            elementCreateElement.setAttribute("Height", "72");
            elementCreateElement.setAttribute("Color", String.valueOf(m97133f(this.f89643q.f88626a)));
            elementCreateElement.setAttribute("datetime", this.f89625D.format(new Date()));
            elementCreateElement.setAttribute("Text", tagLayer.f88823c);
            pageElement.appendChild(elementCreateElement);
            tagLayer.f88836p = elementCreateElement;
            tagLayer.f88837q = pageElement;
        }
    }

    /* renamed from: k */
    public final String m97138k() throws IllegalStateException, IOException, IllegalArgumentException {
        XmlSerializer xmlSerializerNewSerializer;
        StringWriter stringWriter;
        if (this.f89633g == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            xmlSerializerNewSerializer = Xml.newSerializer();
            try {
                stringWriter = new StringWriter();
                try {
                    xmlSerializerNewSerializer.setOutput(stringWriter);
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
                stringWriter = null;
            }
        } catch (Exception e13) {
            e = e13;
            xmlSerializerNewSerializer = null;
            stringWriter = null;
        }
        try {
            xmlSerializerNewSerializer.startDocument("gb2312", Boolean.TRUE);
            xmlSerializerNewSerializer.startTag("", "Notation");
            xmlSerializerNewSerializer.attribute("", AbstractC33807e.f129178g, "1.0");
            xmlSerializerNewSerializer.startTag("", "Book");
            xmlSerializerNewSerializer.startTag("", "BookName");
            xmlSerializerNewSerializer.attribute("", "value", "");
            xmlSerializerNewSerializer.endTag("", "BookName");
            xmlSerializerNewSerializer.startTag("", "Author");
            xmlSerializerNewSerializer.attribute("", "value", "");
            xmlSerializerNewSerializer.endTag("", "Author");
            xmlSerializerNewSerializer.startTag("", "Publisher");
            xmlSerializerNewSerializer.attribute("", "value", "");
            xmlSerializerNewSerializer.endTag("", "Publisher");
            xmlSerializerNewSerializer.startTag("", "PublishTime");
            xmlSerializerNewSerializer.attribute("", "value", "");
            xmlSerializerNewSerializer.endTag("", "PublishTime");
            xmlSerializerNewSerializer.startTag("", "SSnum");
            xmlSerializerNewSerializer.attribute("", "value", this.f89633g);
            xmlSerializerNewSerializer.endTag("", "SSnum");
            xmlSerializerNewSerializer.endTag("", "Book");
            xmlSerializerNewSerializer.startTag("", "Noter");
            xmlSerializerNewSerializer.startTag("", "UserID");
            xmlSerializerNewSerializer.attribute("", "value", "");
            xmlSerializerNewSerializer.endTag("", "UserID");
            xmlSerializerNewSerializer.startTag("", "CreateTime");
            xmlSerializerNewSerializer.attribute("", "value", simpleDateFormat.format(new Date()));
            xmlSerializerNewSerializer.endTag("", "CreateTime");
            xmlSerializerNewSerializer.startTag("", "ModifyTime");
            xmlSerializerNewSerializer.attribute("", "value", "");
            xmlSerializerNewSerializer.endTag("", "ModifyTime");
            xmlSerializerNewSerializer.endTag("", "Noter");
            xmlSerializerNewSerializer.startTag("", "TotalPage");
            xmlSerializerNewSerializer.attribute("", "NUM", "0");
            xmlSerializerNewSerializer.endTag("", "TotalPage");
            xmlSerializerNewSerializer.endTag("", "Notation");
            xmlSerializerNewSerializer.endDocument();
            return stringWriter.toString();
        } catch (Exception e14) {
            e = e14;
            stringWriter = stringWriter;
            m97142o(e, "onCreate");
            if (xmlSerializerNewSerializer != null) {
                try {
                    xmlSerializerNewSerializer.flush();
                } catch (IOException e15) {
                    m97142o(e15, "onCreate");
                    return null;
                }
            }
            if (stringWriter != null) {
                stringWriter.flush();
                stringWriter.close();
            }
            return null;
        }
    }

    /* renamed from: l */
    public Element m97139l(NoteLayer noteLayer, SimpleDateFormat dateFormat, String pageWidth, String pageHeight) throws DOMException {
        Element elementCreateElement = this.f89632f.createElement("FreedomLine");
        elementCreateElement.setAttribute("PenWidth", String.valueOf(noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue()));
        elementCreateElement.setAttribute("Relative", "0," + pageWidth + "," + pageHeight);
        elementCreateElement.setAttribute("X", String.valueOf(noteLayer.f88540h));
        elementCreateElement.setAttribute("Y", String.valueOf(noteLayer.f88541i));
        elementCreateElement.setAttribute("Width", String.valueOf(noteLayer.f88542j - noteLayer.f88540h));
        elementCreateElement.setAttribute("Height", String.valueOf(noteLayer.f88543k - noteLayer.f88541i));
        elementCreateElement.setAttribute("Color", String.valueOf(m97133f(noteLayer.f88548p.getColor())));
        elementCreateElement.setAttribute("datetime", dateFormat.format(new Date()));
        return elementCreateElement;
    }

    /* renamed from: n */
    public Element m97141n(String pageNo, String pageType, String pageWidth, String pageHeight) throws DOMException {
        Element elementCreateElement = this.f89632f.createElement("Page");
        elementCreateElement.setAttribute("Type", pageType);
        elementCreateElement.setAttribute("PageNum", pageNo);
        elementCreateElement.setAttribute("Insert", "0");
        elementCreateElement.setAttribute("Width", pageWidth);
        elementCreateElement.setAttribute("Height", pageHeight);
        Element element = (Element) this.f89632f.getElementsByTagName("TotalPage").item(0);
        element.setAttribute("NUM", String.valueOf(Integer.parseInt(element.getAttribute("NUM")) + 1));
        return elementCreateElement;
    }

    /* renamed from: o */
    public final void m97142o(Exception e11, String methodNm) {
        try {
            C6335d.m22919d().mo22908e("Note4XmlParser", methodNm, e11);
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                C6335d.m22919d().mo22907e("Note4XmlParser", methodNm + ": " + stackTraceElement.toString());
            }
        } catch (Exception e12) {
            C6335d.m22919d().mo22908e("Note4XmlParser", "errorPrinter", e12);
        }
    }

    /* renamed from: p */
    public File m97143p() {
        return this.f89636j;
    }

    /* renamed from: q */
    public final C23764f m97144q(Element elmt, float sx2, float sy2) throws NumberFormatException {
        C23764f c23764f = new C23764f();
        String attribute = elmt.getAttribute("POINTX");
        String attribute2 = elmt.getAttribute("POINTY");
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = attribute.split(",");
        String[] strArrSplit2 = attribute2.split(",");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i11 = 0; i11 < iMin && !TextUtils.isEmpty(strArrSplit[i11]) && !TextUtils.isEmpty(strArrSplit2[i11]); i11++) {
            float f13 = Float.parseFloat(strArrSplit[i11]);
            float f14 = Float.parseFloat(strArrSplit2[i11]);
            if (Math.abs(f11 - f13) >= 5.0f || Math.abs(f12 - f14) >= 5.0f) {
                float f15 = this.f89649w;
                arrayList.add(new PointF(f13 * f15, f15 * f14));
                f11 = f13;
                f12 = f14;
            }
        }
        if (arrayList.size() > 0) {
            c23764f.m96171y(arrayList.get(0).x - sx2);
            c23764f.m96172z(arrayList.get(0).y - sy2);
        }
        c23764f.m96145B(arrayList);
        return c23764f;
    }

    /* renamed from: r */
    public final C23765g m97145r(Element elmt) {
        C23765g c23765g = new C23765g(this.f89638l);
        c23765g.m96182j(elmt.getAttribute("Hyperlink"), C23892q.m97222b(elmt.getAttribute("PageType")), C23892q.m97222b(elmt.getAttribute("PageNum")));
        c23765g.m96183k(this.f89643q.getmNoteHandler());
        return c23765g;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m97146s(List<Map<String, Object>> noteList, Handler handler) throws NumberFormatException {
        NodeList elementsByTagName;
        NodeList nodeList;
        int i11;
        int i12;
        String str;
        float f11;
        Document document = this.f89632f;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
            return;
        }
        int i13 = 0;
        while (i13 < elementsByTagName.getLength()) {
            Element element = (Element) elementsByTagName.item(i13);
            Object attribute = element.getAttribute("PageNum");
            String attribute2 = element.getAttribute("Type");
            if (attribute2 == null || "".equals(attribute2)) {
                nodeList = elementsByTagName;
                i11 = i13;
            } else {
                int i14 = Integer.parseInt(attribute2);
                String str2 = "Height";
                float fM97222b = C23892q.m97222b(element.getAttribute("Height"));
                if (fM97222b != 0.0f) {
                    float f12 = 103.0f / fM97222b;
                    Map<String, Object> map = new HashMap<>();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    nodeList = elementsByTagName;
                    ArrayList arrayList5 = new ArrayList();
                    i11 = i13;
                    NodeList childNodes = element.getChildNodes();
                    if (childNodes != null && childNodes.getLength() != 0) {
                        long j11 = 0;
                        int i15 = 0;
                        while (true) {
                            float f13 = fM97222b;
                            if (i15 >= childNodes.getLength()) {
                                break;
                            }
                            Node nodeItem = childNodes.item(i15);
                            NodeList nodeList2 = childNodes;
                            if (nodeItem instanceof Element) {
                                Element element2 = (Element) nodeItem;
                                float fM97221a = C23892q.m97221a(element2.getAttribute("X"));
                                float fM97221a2 = C23892q.m97221a(element2.getAttribute("Y"));
                                float fM97221a3 = fM97221a + C23892q.m97221a(element2.getAttribute("Width"));
                                float fM97221a4 = fM97221a2 + C23892q.m97221a(element2.getAttribute(str2));
                                try {
                                    long time = this.f89625D.parse(element2.getAttribute("datetime")).getTime();
                                    if (time > j11) {
                                        j11 = time;
                                    }
                                } catch (ParseException e11) {
                                    e11.printStackTrace();
                                }
                                String[] strArrSplit = element2.getAttribute("Relative").split(",");
                                if (strArrSplit != null && strArrSplit.length == 3) {
                                    float fM97221a5 = C23892q.m97221a(strArrSplit[2]);
                                    if (fM97221a5 != 0.0f) {
                                        if (fM97221a5 != f13) {
                                            float f14 = (f13 / fM97221a5) * 2.0f;
                                            fM97221a *= f14;
                                            fM97221a2 *= f14;
                                            fM97221a3 *= f14;
                                            fM97221a4 *= f14;
                                        }
                                    }
                                    i12 = i15;
                                    str = str2;
                                    f11 = f12;
                                }
                                float f15 = fM97221a;
                                float f16 = fM97221a2;
                                i12 = i15;
                                HashMap map2 = new HashMap();
                                str = str2;
                                f11 = f12;
                                map2.put("sx", Float.valueOf(f15));
                                map2.put("sy", Float.valueOf(f16));
                                map2.put("ex", Float.valueOf(fM97221a3));
                                map2.put("ey", Float.valueOf(fM97221a4));
                                String attribute3 = element2.getAttribute("PenWidth");
                                String attribute4 = element2.getAttribute("Color");
                                if (attribute3 != null && !"".equals(attribute3)) {
                                    map2.put("penWidth", Float.valueOf(Float.parseFloat(attribute3)));
                                }
                                if (attribute4 != null && !"".equals(attribute4)) {
                                    map2.put("penColor", Integer.valueOf(m97133f(Integer.parseInt(attribute4))));
                                }
                                if ("Line".equals(element2.getTagName())) {
                                    arrayList.add(map2);
                                } else if ("HighLight".equals(element2.getTagName())) {
                                    arrayList3.add(map2);
                                } else if ("FreedomLine".equals(element2.getTagName())) {
                                    C23764f c23764fM97144q = m97144q(element2, f15, f16);
                                    if (c23764fM97144q != null) {
                                        map2.put("liberalL", c23764fM97144q);
                                        arrayList2.add(map2);
                                    }
                                } else if ("Link".equals(element2.getTagName())) {
                                    map2.put("link", m97145r(element2));
                                    arrayList5.add(map2);
                                } else if ("Note".equals(element2.getTagName())) {
                                    map2.put("content", element2.getAttribute("Text"));
                                    arrayList4.add(map2);
                                }
                            } else {
                                i12 = i15;
                                str = str2;
                                f11 = f12;
                            }
                            i15 = i12 + 1;
                            fM97222b = f13;
                            childNodes = nodeList2;
                            str2 = str;
                            f12 = f11;
                        }
                        map.put("pageNum", attribute);
                        map.put("pageType", Integer.valueOf(i14));
                        map.put("zoomValue", Float.valueOf(f12));
                        map.put("lines", arrayList);
                        map.put("liberalLs", arrayList2);
                        map.put("highLts", arrayList3);
                        map.put("notes", arrayList4);
                        map.put(SocializeProtocolConstants.LINKS, arrayList5);
                        map.put("haszoomimg", Boolean.TRUE);
                        map.put("datetime", Long.valueOf(j11));
                        noteList.add(map);
                        if (handler != null) {
                            handler.sendEmptyMessage(0);
                        }
                    }
                }
            }
            i13 = i11 + 1;
            elementsByTagName = nodeList;
        }
    }

    /* renamed from: t */
    public final Element m97147t(String pageNo, String pageType) {
        NodeList elementsByTagName;
        Document document = this.f89632f;
        if (document != null && this.f89641o != null && this.f89643q != null && (elementsByTagName = document.getElementsByTagName("Page")) != null && elementsByTagName.getLength() != 0) {
            for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                Element element = (Element) elementsByTagName.item(i11);
                String attribute = element.getAttribute("PageNum");
                String attribute2 = element.getAttribute("Type");
                if (pageNo.equals(attribute) && pageType.equals(attribute2)) {
                    return element;
                }
            }
        }
        return null;
    }

    /* renamed from: u */
    public String m97148u() {
        return this.f89637k;
    }

    /* renamed from: v */
    public Element m97149v() {
        NodeList elementsByTagName = this.f89632f.getElementsByTagName("Notation");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            return null;
        }
        return (Element) elementsByTagName.item(0);
    }

    /* renamed from: w */
    public boolean m97150w() {
        return this.f89647u;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:6|(2:72|7)|(11:9|(1:11)|38|39|75|40|47|(1:49)|(1:51)|52|87)|16|(8:18|(1:20)|21|80|22|83|23|(2:25|26)(1:27))(1:38)|39|75|40|47|(0)|(0)|52|87) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:6|72|7|(11:9|(1:11)|38|39|75|40|47|(1:49)|(1:51)|52|87)|16|(8:18|(1:20)|21|80|22|83|23|(2:25|26)(1:27))(1:38)|39|75|40|47|(0)|(0)|52|87) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
    
        r0 = r8;
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b5, code lost:
    
        r0 = r8;
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b9, code lost:
    
        r7.f89632f = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0 A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4 A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d9 A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e7 A[Catch: Exception -> 0x00ef, TryCatch #1 {Exception -> 0x00ef, blocks: (B:63:0x00e2, B:65:0x00e7, B:67:0x00ec), top: B:73:0x00e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ec A[Catch: Exception -> 0x00ef, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ef, blocks: (B:63:0x00e2, B:65:0x00e7, B:67:0x00ec), top: B:73:0x00e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m97151x(String path) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        FileInputStream fileInputStream;
        File file;
        FileOutputStream fileOutputStream;
        if (path == null || "".equals(path)) {
            return;
        }
        this.f89645s = path;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                file = new File(path);
                this.f89646t = file.getParent() + File.separator + this.f89633g + ".temp";
            } catch (Exception unused) {
                return;
            }
        } catch (Exception e11) {
            e = e11;
            outputStreamWriter = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            outputStreamWriter = null;
            fileInputStream = null;
        }
        if (file.exists()) {
            if (file.length() == 0) {
            }
            fileOutputStream = null;
            outputStreamWriter = null;
            fileInputStream = new FileInputStream(file);
            this.f89632f = this.f89640n.parse(fileInputStream);
            this.f89647u = true;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            if (outputStreamWriter != null) {
                outputStreamWriter.close();
            }
            fileInputStream.close();
        }
        if (m97134g(file)) {
            fileOutputStream = null;
            outputStreamWriter = null;
        } else {
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            file.createNewFile();
            fileOutputStream = new FileOutputStream(file);
            try {
                outputStreamWriter = new OutputStreamWriter(fileOutputStream, "gb2312");
            } catch (Exception e12) {
                e = e12;
                outputStreamWriter = null;
                fileInputStream = null;
                fileOutputStream2 = fileOutputStream;
                e = e;
                try {
                    m97142o(e, "loadDom");
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    if (outputStreamWriter != null) {
                        outputStreamWriter.close();
                    }
                    if (fileInputStream == null) {
                        return;
                    }
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th = th3;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception unused2) {
                            throw th;
                        }
                    }
                    if (outputStreamWriter != null) {
                        outputStreamWriter.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                outputStreamWriter = null;
                fileInputStream = null;
                fileOutputStream2 = fileOutputStream;
                th = th;
                if (fileOutputStream2 != null) {
                }
                if (outputStreamWriter != null) {
                }
                if (fileInputStream != null) {
                }
                throw th;
            }
            try {
                String strM97138k = m97138k();
                if (strM97138k == null) {
                    fileOutputStream.close();
                    outputStreamWriter.close();
                    return;
                } else {
                    outputStreamWriter.write(strM97138k);
                    fileOutputStream.flush();
                    outputStreamWriter.flush();
                }
            } catch (Exception e13) {
                e = e13;
                fileInputStream = null;
                fileOutputStream2 = fileOutputStream;
                e = e;
                m97142o(e, "loadDom");
                if (fileOutputStream2 != null) {
                }
                if (outputStreamWriter != null) {
                }
                if (fileInputStream == null) {
                }
                fileInputStream.close();
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = null;
                fileOutputStream2 = fileOutputStream;
                th = th;
                if (fileOutputStream2 != null) {
                }
                if (outputStreamWriter != null) {
                }
                if (fileInputStream != null) {
                }
                throw th;
            }
        }
        fileInputStream = new FileInputStream(file);
        this.f89632f = this.f89640n.parse(fileInputStream);
        this.f89647u = true;
        if (fileOutputStream != null) {
        }
        if (outputStreamWriter != null) {
        }
        fileInputStream.close();
    }

    /* renamed from: y */
    public final NoteLayer m97152y() {
        if (this.f89641o.f88493j.empty()) {
            this.f89641o.m95885a();
        }
        return this.f89641o.f88493j.pop();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016c  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m97153z(String pageNo, String pageType, int curPageWidth, int curPageHeight) {
        NodeList elementsByTagName;
        int i11;
        float f11;
        NodeList nodeList;
        C23889n c23889n = this;
        Document document = c23889n.f89632f;
        if (document == null || c23889n.f89641o == null || c23889n.f89643q == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
            return;
        }
        int i12 = 0;
        while (i12 < elementsByTagName.getLength()) {
            Element element = (Element) elementsByTagName.item(i12);
            String attribute = element.getAttribute("PageNum");
            String attribute2 = element.getAttribute("Type");
            if (pageNo.equals(attribute) && pageType.equals(attribute2)) {
                NodeList childNodes = element.getChildNodes();
                if (childNodes == null || childNodes.getLength() == 0) {
                    return;
                }
                float fM97222b = C23892q.m97222b(element.getAttribute("Width"));
                float fM97222b2 = C23892q.m97222b(element.getAttribute("Height"));
                if (fM97222b != 0.0f && fM97222b2 != 0.0f) {
                    float f12 = curPageHeight / fM97222b2;
                    c23889n.f89648v = f12;
                    c23889n.f89641o.setmPageWidth((int) fM97222b);
                    c23889n.f89641o.setmPageHeight((int) fM97222b2);
                    c23889n.f89648v = f12;
                    c23889n.f89643q.setmZoomCurValue(f12);
                    int i13 = 0;
                    while (i13 < childNodes.getLength()) {
                        Node nodeItem = childNodes.item(i13);
                        if (nodeItem instanceof Element) {
                            Element element2 = (Element) nodeItem;
                            float fM97221a = C23892q.m97221a(element2.getAttribute("X"));
                            float fM97221a2 = C23892q.m97221a(element2.getAttribute("Y"));
                            float fM97221a3 = fM97221a + C23892q.m97221a(element2.getAttribute("Width"));
                            float fM97221a4 = fM97221a2 + C23892q.m97221a(element2.getAttribute("Height"));
                            Element element3 = element;
                            String[] strArrSplit = element2.getAttribute("Relative").split(",");
                            i11 = i13;
                            if (strArrSplit == null || strArrSplit.length != 3) {
                                float f13 = fM97221a;
                                c23889n.m97125J(element2);
                                if ("Line".equals(element2.getTagName())) {
                                    f11 = fM97222b2;
                                    nodeList = elementsByTagName;
                                    element = element3;
                                    if ("HighLight".equals(element2.getTagName())) {
                                        c23889n.f89644r.setStyle(Paint.Style.FILL);
                                        c23889n.f89644r.setStrokeCap(Paint.Cap.ROUND);
                                        NoteLayer noteLayerM97152y = c23889n.m97152y();
                                        noteLayerM97152y.f88539g = 4;
                                        c23889n.m97123H(element, element2, f13, fM97221a2, fM97221a3, fM97221a4, noteLayerM97152y);
                                    } else {
                                        float f14 = fM97221a3;
                                        float f15 = fM97221a4;
                                        if ("FreedomLine".equals(element2.getTagName())) {
                                            c23889n.f89644r.setStyle(Paint.Style.STROKE);
                                            c23889n.f89644r.setStrokeCap(Paint.Cap.ROUND);
                                            C23764f c23764fM97144q = c23889n.m97144q(element2, f13, fM97221a2);
                                            if (c23764fM97144q != null) {
                                                NoteLayer noteLayerM97152y2 = c23889n.m97152y();
                                                noteLayerM97152y2.f88539g = 5;
                                                noteLayerM97152y2.setmLiberalLine(c23764fM97144q);
                                                c23889n = this;
                                                c23889n.m97123H(element, element2, f13, fM97221a2, f14, f15, noteLayerM97152y2);
                                            }
                                        } else if ("Link".equals(element2.getTagName())) {
                                            c23889n.f89644r.setStyle(Paint.Style.STROKE);
                                            c23889n.f89644r.setStrokeCap(Paint.Cap.ROUND);
                                            C23765g c23765gM97145r = c23889n.m97145r(element2);
                                            NoteLayer noteLayerM97152y3 = c23889n.m97152y();
                                            noteLayerM97152y3.f88539g = 6;
                                            noteLayerM97152y3.setmNoteLink(c23765gM97145r);
                                            c23889n = this;
                                            c23889n.m97123H(element, element2, f13, fM97221a2, f14, f15, noteLayerM97152y3);
                                        } else if ("Note".equals(element2.getTagName())) {
                                            String attribute3 = element2.getAttribute("Text");
                                            if (c23889n.f89641o.f88494k.empty()) {
                                                c23889n.f89641o.m95887c();
                                            }
                                            TagLayer tagLayerPop = c23889n.f89641o.f88494k.pop();
                                            tagLayerPop.f88836p = element2;
                                            tagLayerPop.f88837q = element;
                                            tagLayerPop.m96113a(f13, fM97221a2, f13 + C6514d.m23592a(c23889n.f89638l, 40.0f), fM97221a2 + C6514d.m23592a(c23889n.f89638l, 40.0f), c23889n.f89648v, attribute3, c23889n.f89641o, c23889n.f89642p, c23889n.f89643q);
                                            tagLayerPop.f88823c = attribute3;
                                            tagLayerPop.f88821a.setTextColor(c23889n.f89644r.getColor() | (-16777216));
                                            c23889n.f89641o.f88496m.add(tagLayerPop);
                                            tagLayerPop.m96115g(c23889n.f89648v, 0.0f, 0.0f);
                                        }
                                    }
                                } else {
                                    if (Math.abs(fM97221a3 - f13) > Math.abs(fM97221a4 - fM97221a2)) {
                                        fM97221a4 = fM97221a2;
                                    } else {
                                        fM97221a3 = f13;
                                    }
                                    c23889n.f89644r.setStyle(Paint.Style.STROKE);
                                    c23889n.f89644r.setStrokeCap(Paint.Cap.ROUND);
                                    NoteLayer noteLayerM97152y4 = c23889n.m97152y();
                                    noteLayerM97152y4.f88539g = 3;
                                    f11 = fM97222b2;
                                    nodeList = elementsByTagName;
                                    element = element3;
                                    c23889n.m97123H(element, element2, f13, fM97221a2, fM97221a3, fM97221a4, noteLayerM97152y4);
                                }
                            } else {
                                float f16 = Float.parseFloat(strArrSplit[2]);
                                if (f16 == 0.0f) {
                                    f11 = fM97222b2;
                                    nodeList = elementsByTagName;
                                    element = element3;
                                } else {
                                    if (f16 != fM97222b2) {
                                        float f17 = (fM97222b2 / f16) * 2.0f;
                                        c23889n.f89649w = f17;
                                        fM97221a *= f17;
                                        fM97221a2 *= f17;
                                        fM97221a3 *= f17;
                                        fM97221a4 *= f17;
                                    } else {
                                        c23889n.f89649w = 1.0f;
                                    }
                                    float f132 = fM97221a;
                                    c23889n.m97125J(element2);
                                    if ("Line".equals(element2.getTagName())) {
                                    }
                                }
                            }
                            i13 = i11 + 1;
                            elementsByTagName = nodeList;
                            fM97222b2 = f11;
                        } else {
                            i11 = i13;
                            f11 = fM97222b2;
                            nodeList = elementsByTagName;
                        }
                        i13 = i11 + 1;
                        elementsByTagName = nodeList;
                        fM97222b2 = f11;
                    }
                }
            }
            i12++;
            elementsByTagName = elementsByTagName;
        }
    }

    public C23889n(Context c11, NoteView noteView, NoteContainer container, NotePopViewContainer popContainer, String ssid) {
        this.f89638l = c11;
        this.f89641o = container;
        this.f89642p = popContainer;
        this.f89643q = noteView;
        Paint paint = new Paint();
        this.f89644r = paint;
        paint.setAntiAlias(true);
        this.f89644r.setDither(false);
        this.f89644r.setStrokeJoin(Paint.Join.ROUND);
        this.f89644r.setStyle(Paint.Style.FILL);
        this.f89633g = ssid;
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            this.f89639m = documentBuilderFactoryNewInstance;
            this.f89640n = documentBuilderFactoryNewInstance.newDocumentBuilder();
        } catch (ParserConfigurationException e11) {
            m97142o(e11, "Note4XmlParser-constructor");
        }
    }

    /* renamed from: L */
    public void m97127L(String pageNo, String pageType) {
        Element elementM97147t = m97147t(pageNo, pageType);
        if (elementM97147t != null) {
            if (elementM97147t.hasChildNodes()) {
                Node lastChild = elementM97147t.getLastChild();
                if (lastChild.getNodeName() == null) {
                    return;
                }
                if (lastChild.getNodeName().equals("Note")) {
                    this.f89641o.f88496m.getLast().mo95904b();
                } else {
                    this.f89641o.f88495l.getLast().mo95904b();
                }
                if (!elementM97147t.hasChildNodes()) {
                    elementM97147t.getParentNode().removeChild(elementM97147t);
                    ((Element) this.f89632f.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", String.valueOf(Integer.parseInt(r2.getAttribute("NUM")) - 1));
                }
            }
            m97131d();
        }
    }

    /* renamed from: b */
    public final void m97129b(Element liberalLine, NoteLayer noteLayer) throws DOMException {
        String str = "";
        String str2 = "";
        for (PointF pointF : noteLayer.getmLiberalLine().m96161o()) {
            String str3 = str + String.valueOf(pointF.x) + ",";
            str2 = str2 + String.valueOf(pointF.y) + ",";
            str = str3;
        }
        liberalLine.setAttribute("POINTX", str);
        liberalLine.setAttribute("POINTY", str2);
    }

    /* renamed from: g */
    public final boolean m97134g(File file) {
        if (m97136i(file)) {
            return true;
        }
        return m97135h(file);
    }

    /* renamed from: m */
    public final Element m97140m(NoteLayer noteLayer, SimpleDateFormat dateFormat, String pageWidth, String pageHeight) throws DOMException {
        C23765g c23765g = noteLayer.getmNoteLink();
        if (c23765g == null) {
            return null;
        }
        Element elementCreateElement = this.f89632f.createElement("Link");
        m97120E(noteLayer, dateFormat, elementCreateElement, pageWidth, pageHeight);
        elementCreateElement.setAttribute("PenWidth", String.valueOf(noteLayer.f88548p.getStrokeWidth() / noteLayer.getmZoomCurValue()));
        if (c23765g.m96180h() != 0 && c23765g.m96180h() != 1) {
            if (c23765g.m96180h() == 3) {
                elementCreateElement.setAttribute("PageNum", String.valueOf(c23765g.m96177e()));
                elementCreateElement.setAttribute("PageType", String.valueOf(c23765g.m96178f()));
            }
            return elementCreateElement;
        }
        elementCreateElement.setAttribute("Hyperlink", c23765g.m96181i());
        return elementCreateElement;
    }
}
