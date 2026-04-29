package com.chaoxing.reader.util;

import android.graphics.Paint;
import android.graphics.PointF;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Xml;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.document.CurBookNotes;
import com.chaoxing.reader.document.NoteInfo;
import com.chaoxing.reader.epub.util.ColorHelper;
import com.chaoxing.reader.note.C23762d;
import com.chaoxing.reader.note.C23764f;
import com.chaoxing.reader.note.NoteContainer;
import com.chaoxing.reader.note.NoteLayer;
import com.chaoxing.reader.note.NotePopViewContainer;
import com.chaoxing.reader.note.NoteView;
import com.chaoxing.reader.note.TagEditor;
import com.chaoxing.reader.note.TagLayer;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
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
/* renamed from: com.chaoxing.reader.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23890o {

    /* renamed from: e */
    public Document f89660e;

    /* renamed from: f */
    public String f89661f;

    /* renamed from: g */
    public ArrayList<NoteLayer> f89662g;

    /* renamed from: h */
    public ArrayList<TagLayer> f89663h;

    /* renamed from: i */
    public File f89664i;

    /* renamed from: j */
    public String f89665j;

    /* renamed from: k */
    public DocumentBuilderFactory f89666k;

    /* renamed from: l */
    public DocumentBuilder f89667l;

    /* renamed from: m */
    public NoteContainer f89668m;

    /* renamed from: n */
    public NotePopViewContainer f89669n;

    /* renamed from: o */
    public NoteView f89670o;

    /* renamed from: p */
    public Paint f89671p;

    /* renamed from: q */
    public TagEditor f89672q;

    /* renamed from: r */
    public String f89673r;

    /* renamed from: s */
    public String f89674s;

    /* renamed from: u */
    public float f89676u;

    /* renamed from: a */
    public final String f89656a = "Note4XmlParserEpub";

    /* renamed from: b */
    public final String f89657b = C41225c.f149684w;

    /* renamed from: c */
    public final String f89658c = ".temp";

    /* renamed from: d */
    public final int f89659d = 1024;

    /* renamed from: t */
    public boolean f89675t = false;

    /* renamed from: v */
    public float f89677v = 1.0f;

    /* renamed from: w */
    public final String f89678w = "Line";

    /* renamed from: x */
    public final String f89679x = "HighLight";

    /* renamed from: y */
    public final String f89680y = "Note";

    /* renamed from: z */
    public final String f89681z = "FreedomLine";

    /* renamed from: A */
    public float f89653A = 5.0f;

    /* renamed from: B */
    public boolean f89654B = false;

    /* renamed from: C */
    public SimpleDateFormat f89655C = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.util.o$a */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C23890o.this.f89654B = true;
            C23890o.this.m97160F();
            C23890o.this.f89654B = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0080 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:12:0x0011, B:26:0x0057, B:27:0x005a, B:44:0x007a, B:46:0x0080, B:51:0x008b, B:53:0x0090, B:54:0x0093, B:41:0x0074), top: B:67:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:12:0x0011, B:26:0x0057, B:27:0x005a, B:44:0x007a, B:46:0x0080, B:51:0x008b, B:53:0x0090, B:54:0x0093, B:41:0x0074), top: B:67:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m97160F() {
        FileOutputStream fileOutputStream;
        if (this.f89660e == null) {
            return;
        }
        if (this.f89673r != null && this.f89674s != null) {
            File file = new File(this.f89674s);
            File file2 = new File(this.f89673r);
            Transformer transformer = null;
            try {
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                try {
                    DOMSource dOMSource = new DOMSource(this.f89660e);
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
                            m97178l(e, "save");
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

    /* renamed from: d */
    public int m97170d(int srcColor) {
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
    public final NoteLayer m97155A() {
        if (this.f89668m.f88493j.empty()) {
            this.f89668m.m95885a();
        }
        return this.f89668m.f88493j.pop();
    }

    /* renamed from: B */
    public void m97156B(String pageNo, String pageType, int curPageWidth, int curPageHeight) throws NumberFormatException {
        NodeList elementsByTagName;
        Element element;
        int i11;
        float f11;
        C23890o c23890o = this;
        Document document = c23890o.f89660e;
        if (document == null || c23890o.f89668m == null || c23890o.f89670o == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
            return;
        }
        for (int i12 = 0; i12 < elementsByTagName.getLength(); i12++) {
            Element element2 = (Element) elementsByTagName.item(i12);
            String attribute = element2.getAttribute("PageNum");
            String attribute2 = element2.getAttribute("Type");
            if (pageNo.equals(attribute) && pageType.equals(attribute2)) {
                NodeList childNodes = element2.getChildNodes();
                if (childNodes == null || childNodes.getLength() == 0) {
                    return;
                }
                float fM97222b = C23892q.m97222b(element2.getAttribute("Width"));
                float fM97222b2 = C23892q.m97222b(element2.getAttribute("Height"));
                float f12 = curPageHeight / fM97222b2;
                c23890o.f89676u = f12;
                c23890o.f89668m.setmPageWidth((int) fM97222b);
                c23890o.f89668m.setmPageHeight((int) fM97222b2);
                c23890o.f89676u = f12;
                c23890o.f89670o.setmZoomCurValue(f12);
                int i13 = 0;
                while (i13 < childNodes.getLength()) {
                    Node nodeItem = childNodes.item(i13);
                    if (nodeItem instanceof Element) {
                        Element element3 = (Element) nodeItem;
                        float fM97221a = C23892q.m97221a(element3.getAttribute("X"));
                        float fM97221a2 = C23892q.m97221a(element3.getAttribute("Y"));
                        float fM97221a3 = fM97221a + C23892q.m97221a(element3.getAttribute("Width"));
                        float fM97221a4 = fM97221a2 + C23892q.m97221a(element3.getAttribute("Height"));
                        element = element2;
                        String[] strArrSplit = element3.getAttribute("Relative").split(",");
                        i11 = i13;
                        if (strArrSplit != null && strArrSplit.length == 3) {
                            float f13 = Float.parseFloat(strArrSplit[2]);
                            if (f13 != fM97222b2) {
                                float f14 = (fM97222b2 / f13) * 2.0f;
                                c23890o.f89677v = f14;
                                fM97221a *= f14;
                                fM97221a2 *= f14;
                                fM97221a3 *= f14;
                                fM97221a4 *= f14;
                            } else {
                                c23890o.f89677v = 1.0f;
                            }
                        }
                        float f15 = fM97221a;
                        float f16 = fM97221a2;
                        float f17 = fM97221a4;
                        c23890o.m97165K(element3);
                        if ("Line".equals(element3.getTagName())) {
                            if (Math.abs(fM97221a3 - f15) > Math.abs(f17 - f16)) {
                                f17 = f16;
                            } else {
                                fM97221a3 = f15;
                            }
                            c23890o.f89671p.setStyle(Paint.Style.STROKE);
                            c23890o.f89671p.setStrokeCap(Paint.Cap.ROUND);
                            NoteLayer noteLayerM97155A = c23890o.m97155A();
                            noteLayerM97155A.f88539g = 3;
                            f11 = fM97222b2;
                            c23890o.m97164J(element, element3, f15, f16, fM97221a3, f17, noteLayerM97155A);
                        } else {
                            f11 = fM97222b2;
                            Element element4 = element;
                            if ("HighLight".equals(element3.getTagName())) {
                                c23890o.f89671p.setStyle(Paint.Style.FILL);
                                c23890o.f89671p.setStrokeCap(Paint.Cap.ROUND);
                                NoteLayer noteLayerM97155A2 = c23890o.m97155A();
                                noteLayerM97155A2.f88539g = 4;
                                c23890o.m97164J(element4, element3, f15, f16, fM97221a3, f17, noteLayerM97155A2);
                            } else {
                                float f18 = fM97221a3;
                                element = element4;
                                if ("FreedomLine".equals(element3.getTagName())) {
                                    c23890o.f89671p.setStyle(Paint.Style.STROKE);
                                    c23890o.f89671p.setStrokeCap(Paint.Cap.ROUND);
                                    C23764f c23764fM97181o = c23890o.m97181o(element3, f15, f16);
                                    if (c23764fM97181o != null) {
                                        NoteLayer noteLayerM97155A3 = c23890o.m97155A();
                                        noteLayerM97155A3.f88539g = 5;
                                        noteLayerM97155A3.setmLiberalLine(c23764fM97181o);
                                        c23890o = this;
                                        c23890o.m97164J(element, element3, f15, f16, f18, f17, noteLayerM97155A3);
                                    }
                                } else {
                                    element4 = element;
                                    if ("Note".equals(element3.getTagName())) {
                                        String attribute3 = element3.getAttribute("Text");
                                        if (c23890o.f89668m.f88494k.empty()) {
                                            c23890o.f89668m.m95887c();
                                        }
                                        TagLayer tagLayerPop = c23890o.f89668m.f88494k.pop();
                                        tagLayerPop.f88836p = element3;
                                        tagLayerPop.f88837q = element4;
                                        element = element4;
                                        tagLayerPop.m96113a(f15, f16, f15 + C6514d.m23592a(tagLayerPop.getContext(), 40.0f), f16 + C6514d.m23592a(tagLayerPop.getContext(), 40.0f), c23890o.f89676u, attribute3, c23890o.f89668m, c23890o.f89669n, c23890o.f89670o);
                                        tagLayerPop.f88823c = attribute3;
                                        c23890o.f89672q.setTitle(tagLayerPop);
                                        c23890o.f89672q.f88795a.setTextColor(c23890o.f89671p.getColor() | (-16777216));
                                        tagLayerPop.f88821a.setTextColor(c23890o.f89671p.getColor() | (-16777216));
                                        c23890o.f89668m.f88496m.add(tagLayerPop);
                                        tagLayerPop.m96115g(c23890o.f89676u, 0.0f, 0.0f);
                                    }
                                }
                            }
                            element = element4;
                        }
                    } else {
                        element = element2;
                        i11 = i13;
                        f11 = fM97222b2;
                    }
                    i13 = i11 + 1;
                    fM97222b2 = f11;
                    element2 = element;
                }
            }
        }
    }

    /* renamed from: C */
    public void m97157C() throws DOMException {
        NodeList elementsByTagName;
        Document document = this.f89660e;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null) {
            return;
        }
        int length = elementsByTagName.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            Node nodeItem = elementsByTagName.item(i11);
            nodeItem.getParentNode().removeChild(nodeItem);
        }
        this.f89668m.setVisibility(8);
        this.f89668m.m95889e();
        ((Element) this.f89660e.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", "0");
        m97169c();
    }

    /* renamed from: E */
    public void m97159E(String pageNo, String pageType) throws DOMException, NumberFormatException {
        NodeList elementsByTagName;
        Document document = this.f89660e;
        if (document == null || this.f89668m == null || this.f89670o == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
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
                NoteContainer noteContainer = this.f89668m;
                if (i13 == noteContainer.f88503t && i12 == noteContainer.f88502s) {
                    noteContainer.setVisibility(8);
                    this.f89668m.m95889e();
                }
            }
        }
        ((Element) this.f89660e.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", String.valueOf(Integer.parseInt(r8.getAttribute("NUM")) - 1));
        m97169c();
    }

    /* renamed from: G */
    public final void m97161G(NoteInfo pageNote, SimpleDateFormat dateFormat, Element child, boolean isEdit) throws DOMException {
        child.setAttribute("notetype", String.valueOf(pageNote.type));
        child.setAttribute("type", String.valueOf(pageNote.type));
        child.setAttribute(ColorHelper.f88171a, String.valueOf(pageNote.colorIndex));
        child.setAttribute("datetime", dateFormat.format(new Date()));
        if (!isEdit) {
            child.setAttribute("noteid", String.valueOf(pageNote.getNoteID()));
            child.setAttribute("fileId", String.valueOf(pageNote.getFileID()));
            child.setAttribute("s_contentID", String.valueOf(pageNote.s_contentID));
            child.setAttribute("s_offset", String.valueOf(pageNote.s_offset));
            child.setAttribute("e_contentID", String.valueOf(pageNote.e_contentID));
            child.setAttribute("e_offset", String.valueOf(pageNote.e_offset));
        }
        child.setAttribute("noteText", pageNote.getNoteTag());
    }

    /* renamed from: H */
    public void m97162H(File homeFolder) {
        this.f89664i = homeFolder;
    }

    /* renamed from: I */
    public void m97163I(boolean isLoaded) {
        this.f89675t = isLoaded;
    }

    /* renamed from: J */
    public final void m97164J(Element pageElement, Element elmt, float sx2, float sy2, float ex2, float ey2, NoteLayer noteLayer) {
        noteLayer.f88551s = elmt;
        noteLayer.f88552t = pageElement;
        noteLayer.m95903a(sx2, sy2, ex2, ey2, this.f89670o, this.f89671p, this.f89668m, this.f89669n);
        this.f89668m.f88495l.add(noteLayer);
        noteLayer.m95908f(this.f89676u, 0.0f, 0.0f);
    }

    /* renamed from: K */
    public final void m97165K(Element elmt) {
        String attribute = elmt.getAttribute("PenWidth");
        String attribute2 = elmt.getAttribute("Color");
        if (attribute == null || "".equals(attribute)) {
            this.f89671p.setStrokeWidth(5.0f);
        } else {
            float f11 = Float.parseFloat(attribute) * (this.f89677v != 1.0f ? 0.5f : 1.0f);
            this.f89653A = f11;
            this.f89671p.setStrokeWidth(f11);
        }
        if (attribute2 == null || "".equals(attribute2)) {
            this.f89671p.setColor(-2147483393);
        } else {
            this.f89671p.setColor(m97170d(Integer.parseInt(attribute2)));
        }
    }

    /* renamed from: L */
    public void m97166L(String publicDir) {
        this.f89665j = publicDir;
    }

    /* renamed from: c */
    public void m97169c() {
        if (this.f89654B) {
            return;
        }
        new a().start();
    }

    /* renamed from: f */
    public final boolean m97172f(File newFile) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f89664i.getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(this.f89661f);
        sb2.append(str);
        sb2.append("note.ann");
        File file = new File(sb2.toString());
        if (!file.exists()) {
            return false;
        }
        C23762d.m96128d(file, newFile.getParentFile(), newFile.getName());
        C23762d.m96128d(file, new File(this.f89665j + str + "note"), newFile.getName());
        C23762d.m96132h(file);
        return true;
    }

    /* renamed from: g */
    public final boolean m97173g(File newFile) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f89665j);
        String str = File.separator;
        sb2.append(str);
        sb2.append("note");
        sb2.append(str);
        sb2.append(this.f89661f);
        sb2.append(C41225c.f149684w);
        File file = new File(sb2.toString());
        if (!file.exists()) {
            return false;
        }
        C23762d.m96128d(file, newFile.getParentFile(), newFile.getName());
        return true;
    }

    /* renamed from: h */
    public final void m97174h(NoteInfo pageNote, Element pageElement) throws DOMException {
        Node node;
        int i11 = pageNote.type;
        if (i11 == 0 || i11 == 1) {
            Element elementCreateElement = this.f89660e.createElement("HighLight");
            m97161G(pageNote, this.f89655C, elementCreateElement, false);
            node = elementCreateElement;
        } else {
            node = null;
        }
        if (node != null) {
            pageElement.appendChild(node);
            m97169c();
        }
    }

    /* renamed from: i */
    public final String m97175i() throws IllegalStateException, IOException, IllegalArgumentException {
        StringWriter stringWriter;
        XmlSerializer xmlSerializerNewSerializer;
        if (this.f89661f == null) {
            return null;
        }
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
                xmlSerializerNewSerializer.attribute("", "value", this.f89661f);
                xmlSerializerNewSerializer.endTag("", "SSnum");
                xmlSerializerNewSerializer.endTag("", "Book");
                xmlSerializerNewSerializer.startTag("", "Noter");
                xmlSerializerNewSerializer.startTag("", "UserID");
                xmlSerializerNewSerializer.attribute("", "value", "");
                xmlSerializerNewSerializer.endTag("", "UserID");
                xmlSerializerNewSerializer.startTag("", "CreateTime");
                xmlSerializerNewSerializer.attribute("", "value", this.f89655C.format(new Date()));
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
            } catch (Exception e13) {
                e = e13;
                stringWriter = stringWriter;
                m97178l(e, "onCreate");
                if (xmlSerializerNewSerializer != null) {
                    try {
                        xmlSerializerNewSerializer.flush();
                    } catch (IOException e14) {
                        m97178l(e14, "onCreate");
                        return null;
                    }
                }
                if (stringWriter != null) {
                    stringWriter.flush();
                    stringWriter.close();
                }
                return null;
            }
        } catch (Exception e15) {
            e = e15;
            stringWriter = null;
            xmlSerializerNewSerializer = null;
        }
    }

    /* renamed from: j */
    public Element m97176j() throws DOMException {
        Element elementCreateElement = this.f89660e.createElement("Page");
        Element element = (Element) this.f89660e.getElementsByTagName("TotalPage").item(0);
        element.setAttribute("NUM", String.valueOf(Integer.parseInt(element.getAttribute("NUM")) + 1));
        return elementCreateElement;
    }

    /* renamed from: l */
    public final void m97178l(Exception e11, String methodNm) {
        try {
            C6335d.m22919d().mo22908e("Note4XmlParserEpub", methodNm, e11);
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                C6335d.m22919d().mo22907e("Note4XmlParserEpub", methodNm + ": " + stackTraceElement.toString());
            }
        } catch (Exception e12) {
            C6335d.m22919d().mo22908e("Note4XmlParserEpub", "errorPrinter", e12);
        }
    }

    /* renamed from: m */
    public CurBookNotes m97179m() {
        if (this.f89660e == null) {
            return null;
        }
        CurBookNotes curBookNotes = new CurBookNotes();
        ArrayList arrayList = new ArrayList();
        NodeList elementsByTagName = this.f89660e.getElementsByTagName("Page");
        if (elementsByTagName != null && elementsByTagName.getLength() > 0) {
            for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                m97186t((Element) elementsByTagName.item(i11), arrayList);
            }
        }
        curBookNotes.Notes = (NoteInfo[]) arrayList.toArray(new NoteInfo[arrayList.size()]);
        return curBookNotes;
    }

    /* renamed from: n */
    public File m97180n() {
        return this.f89664i;
    }

    /* renamed from: o */
    public final C23764f m97181o(Element elmt, float sx2, float sy2) throws NumberFormatException {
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
                float f15 = this.f89677v;
                arrayList.add(new PointF(f13 * f15, f15 * f14));
                f11 = f13;
                f12 = f14;
            }
        }
        c23764f.m96171y(arrayList.get(0).x - sx2);
        c23764f.m96172z(arrayList.get(0).y - sy2);
        c23764f.m96145B(arrayList);
        return c23764f;
    }

    /* renamed from: q */
    public final NoteInfo m97183q(Element nodeElement) {
        NoteInfo noteInfo = new NoteInfo();
        noteInfo.setType(Integer.parseInt(nodeElement.getAttribute("notetype")));
        noteInfo.setBookID(Integer.parseInt(nodeElement.getAttribute("noteid")));
        noteInfo.setNoteID(Integer.parseInt(nodeElement.getAttribute("noteid")));
        noteInfo.s_contentID = Integer.parseInt(nodeElement.getAttribute("s_contentID"));
        noteInfo.s_offset = Integer.parseInt(nodeElement.getAttribute("s_offset"));
        noteInfo.e_contentID = Integer.parseInt(nodeElement.getAttribute("e_contentID"));
        noteInfo.e_offset = Integer.parseInt(nodeElement.getAttribute("e_offset"));
        noteInfo.setColorIndex(Integer.parseInt(nodeElement.getAttribute(ColorHelper.f88171a)));
        noteInfo.setNoteTag(nodeElement.getAttribute("noteText"));
        noteInfo.setFileID(Integer.parseInt(nodeElement.getAttribute("fileId")));
        return noteInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019a  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m97184r(List<Map<String, Object>> noteList, Handler handler) throws NumberFormatException {
        NodeList elementsByTagName;
        NodeList nodeList;
        int i11;
        NodeList nodeList2;
        String str;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        HashMap map;
        String attribute;
        String attribute2;
        Document document = this.f89660e;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
            return;
        }
        int i12 = 0;
        while (i12 < elementsByTagName.getLength()) {
            Element element = (Element) elementsByTagName.item(i12);
            Object attribute3 = element.getAttribute("PageNum");
            String attribute4 = element.getAttribute("Type");
            if (attribute4 == null || "".equals(attribute4)) {
                nodeList = elementsByTagName;
                i11 = i12;
            } else {
                int i13 = Integer.parseInt(attribute4);
                String str2 = "Height";
                float fM97222b = C23892q.m97222b(element.getAttribute("Height"));
                float f16 = 103.0f / fM97222b;
                Map<String, Object> map2 = new HashMap<>();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                nodeList = elementsByTagName;
                Object arrayList5 = new ArrayList();
                NodeList childNodes = element.getChildNodes();
                if (childNodes == null || childNodes.getLength() == 0) {
                    i11 = i12;
                } else {
                    i11 = i12;
                    int i14 = 0;
                    while (i14 < childNodes.getLength()) {
                        Node nodeItem = childNodes.item(i14);
                        int i15 = i14;
                        if (nodeItem instanceof Element) {
                            Element element2 = (Element) nodeItem;
                            float fM97221a = C23892q.m97221a(element2.getAttribute("X"));
                            float fM97221a2 = C23892q.m97221a(element2.getAttribute("Y"));
                            float fM97221a3 = fM97221a + C23892q.m97221a(element2.getAttribute("Width"));
                            float fM97221a4 = fM97221a2 + C23892q.m97221a(element2.getAttribute(str2));
                            nodeList2 = childNodes;
                            String[] strArrSplit = element2.getAttribute("Relative").split(",");
                            if (strArrSplit == null || strArrSplit.length != 3) {
                                f13 = fM97221a;
                                f14 = fM97221a2;
                                f15 = fM97221a3;
                                str = str2;
                                map = new HashMap();
                                f11 = fM97222b;
                                f12 = f16;
                                map.put("sx", Float.valueOf(f13));
                                map.put("sy", Float.valueOf(f14));
                                map.put("ex", Float.valueOf(f15));
                                map.put("ey", Float.valueOf(fM97221a4));
                                attribute = element2.getAttribute("PenWidth");
                                attribute2 = element2.getAttribute("Color");
                                if (attribute != null && !"".equals(attribute)) {
                                    map.put("penWidth", Float.valueOf(Float.parseFloat(attribute)));
                                }
                                if (attribute2 != null && !"".equals(attribute2)) {
                                    map.put("penColor", Integer.valueOf(m97170d(Integer.parseInt(attribute2))));
                                }
                                if (!"Line".equals(element2.getTagName())) {
                                    arrayList.add(map);
                                } else if ("HighLight".equals(element2.getTagName())) {
                                    arrayList3.add(map);
                                } else if ("FreedomLine".equals(element2.getTagName())) {
                                    C23764f c23764fM97181o = m97181o(element2, f13, f14);
                                    if (c23764fM97181o != null) {
                                        map.put("liberalL", c23764fM97181o);
                                        arrayList2.add(map);
                                    }
                                } else if ("Note".equals(element2.getTagName())) {
                                    map.put("content", element2.getAttribute("Text"));
                                    arrayList4.add(map);
                                }
                            } else {
                                float fM97221a5 = C23892q.m97221a(strArrSplit[2]);
                                if (fM97221a5 != fM97222b) {
                                    float f17 = (fM97222b / fM97221a5) * 2.0f;
                                    float f18 = fM97221a2 * f17;
                                    f15 = fM97221a3 * f17;
                                    fM97221a4 *= f17;
                                    f13 = fM97221a * f17;
                                    f14 = f18;
                                }
                                str = str2;
                                map = new HashMap();
                                f11 = fM97222b;
                                f12 = f16;
                                map.put("sx", Float.valueOf(f13));
                                map.put("sy", Float.valueOf(f14));
                                map.put("ex", Float.valueOf(f15));
                                map.put("ey", Float.valueOf(fM97221a4));
                                attribute = element2.getAttribute("PenWidth");
                                attribute2 = element2.getAttribute("Color");
                                if (attribute != null) {
                                    map.put("penWidth", Float.valueOf(Float.parseFloat(attribute)));
                                }
                                if (attribute2 != null) {
                                    map.put("penColor", Integer.valueOf(m97170d(Integer.parseInt(attribute2))));
                                }
                                if (!"Line".equals(element2.getTagName())) {
                                }
                            }
                        } else {
                            nodeList2 = childNodes;
                            str = str2;
                            f11 = fM97222b;
                            f12 = f16;
                        }
                        i14 = i15 + 1;
                        str2 = str;
                        fM97222b = f11;
                        childNodes = nodeList2;
                        f16 = f12;
                    }
                    map2.put("pageNum", attribute3);
                    map2.put("pageType", Integer.valueOf(i13));
                    map2.put("zoomValue", Float.valueOf(f16));
                    map2.put("lines", arrayList);
                    map2.put("liberalLs", arrayList2);
                    map2.put("highLts", arrayList3);
                    map2.put("notes", arrayList4);
                    map2.put(SocializeProtocolConstants.LINKS, arrayList5);
                    noteList.add(map2);
                    if (handler != null) {
                        handler.sendEmptyMessage(0);
                    }
                }
            }
            i12 = i11 + 1;
            elementsByTagName = nodeList;
        }
    }

    /* renamed from: t */
    public final List<NoteInfo> m97186t(Element pageElement, List<NoteInfo> list_note) {
        NodeList elementsByTagName = pageElement.getElementsByTagName("HighLight");
        if (elementsByTagName != null && elementsByTagName.getLength() > 0) {
            for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                list_note.add(m97183q((Element) elementsByTagName.item(i11)));
            }
        }
        return list_note;
    }

    /* renamed from: u */
    public Element m97187u(NoteInfo pageNote) {
        NodeList elementsByTagName;
        Document document = this.f89660e;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() <= 0) {
            return null;
        }
        return (Element) elementsByTagName.item(0);
    }

    /* renamed from: v */
    public final Element m97188v(String pageNo, String pageType) {
        NodeList elementsByTagName;
        Document document = this.f89660e;
        if (document != null && this.f89668m != null && this.f89670o != null && (elementsByTagName = document.getElementsByTagName("Page")) != null && elementsByTagName.getLength() != 0) {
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

    /* renamed from: w */
    public String m97189w() {
        return this.f89665j;
    }

    /* renamed from: x */
    public Element m97190x() {
        NodeList elementsByTagName = this.f89660e.getElementsByTagName("Notation");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            return null;
        }
        return (Element) elementsByTagName.item(0);
    }

    /* renamed from: y */
    public boolean m97191y() {
        return this.f89675t;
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
    
        r7.f89660e = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0 A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4 A[Catch: Exception -> 0x00f0, TRY_ENTER, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d9 A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:49:0x00c0, B:51:0x00c5, B:52:0x00c8, B:56:0x00d4, B:58:0x00d9, B:25:0x007b), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e7 A[Catch: Exception -> 0x00ef, TryCatch #1 {Exception -> 0x00ef, blocks: (B:63:0x00e2, B:65:0x00e7, B:67:0x00ec), top: B:73:0x00e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ec A[Catch: Exception -> 0x00ef, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ef, blocks: (B:63:0x00e2, B:65:0x00e7, B:67:0x00ec), top: B:73:0x00e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m97192z(String path) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        FileInputStream fileInputStream;
        File file;
        FileOutputStream fileOutputStream;
        if (path == null || "".equals(path)) {
            return;
        }
        this.f89673r = path;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                file = new File(path);
                this.f89674s = file.getParent() + File.separator + this.f89661f + ".temp";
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
            this.f89660e = this.f89667l.parse(fileInputStream);
            this.f89675t = true;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            if (outputStreamWriter != null) {
                outputStreamWriter.close();
            }
            fileInputStream.close();
        }
        if (m97171e(file)) {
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
                    m97178l(e, "loadDom");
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
                String strM97175i = m97175i();
                if (strM97175i == null) {
                    fileOutputStream.close();
                    outputStreamWriter.close();
                    return;
                } else {
                    outputStreamWriter.write(strM97175i);
                    fileOutputStream.flush();
                    outputStreamWriter.flush();
                }
            } catch (Exception e13) {
                e = e13;
                fileInputStream = null;
                fileOutputStream2 = fileOutputStream;
                e = e;
                m97178l(e, "loadDom");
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
        this.f89660e = this.f89667l.parse(fileInputStream);
        this.f89675t = true;
        if (fileOutputStream != null) {
        }
        if (outputStreamWriter != null) {
        }
        fileInputStream.close();
    }

    public C23890o(String ssid) {
        Paint paint = new Paint();
        this.f89671p = paint;
        paint.setAntiAlias(true);
        this.f89671p.setDither(false);
        this.f89671p.setStrokeJoin(Paint.Join.ROUND);
        this.f89671p.setStyle(Paint.Style.FILL);
        this.f89661f = ssid;
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            this.f89666k = documentBuilderFactoryNewInstance;
            this.f89667l = documentBuilderFactoryNewInstance.newDocumentBuilder();
        } catch (ParserConfigurationException e11) {
            m97178l(e11, "Note4XmlParserEpub-constructor");
        }
    }

    /* renamed from: D */
    public void m97158D(NoteInfo pageNote) throws DOMException {
        Element elementM97182p = m97182p(pageNote);
        if (elementM97182p != null) {
            elementM97182p.getParentNode().removeChild(elementM97182p);
            m97169c();
        }
    }

    /* renamed from: M */
    public void m97167M(String pageNo, String pageType) throws DOMException {
        Element elementM97188v = m97188v(pageNo, pageType);
        if (elementM97188v != null) {
            if (elementM97188v.hasChildNodes()) {
                Node lastChild = elementM97188v.getLastChild();
                if (lastChild.getNodeName() == null) {
                    return;
                }
                if (lastChild.getNodeName().equals("Note")) {
                    this.f89668m.f88496m.getLast().mo95904b();
                } else {
                    this.f89668m.f88495l.getLast().mo95904b();
                }
                if (!elementM97188v.hasChildNodes()) {
                    elementM97188v.getParentNode().removeChild(elementM97188v);
                    ((Element) this.f89660e.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", String.valueOf(Integer.parseInt(r2.getAttribute("NUM")) - 1));
                }
            }
            m97169c();
        }
    }

    /* renamed from: b */
    public void m97168b(NoteInfo pageNote) throws DOMException {
        Element elementM97187u = m97187u(pageNote);
        if (elementM97187u == null) {
            elementM97187u = m97176j();
            m97190x().appendChild(elementM97187u);
        }
        m97174h(pageNote, elementM97187u);
    }

    /* renamed from: e */
    public final boolean m97171e(File file) {
        if (m97173g(file)) {
            return true;
        }
        return m97172f(file);
    }

    /* renamed from: k */
    public void m97177k(NoteInfo pageNote) throws DOMException {
        Element elementM97182p = m97182p(pageNote);
        if (elementM97182p != null) {
            m97161G(pageNote, this.f89655C, elementM97182p, true);
            m97169c();
        } else {
            m97168b(pageNote);
        }
    }

    /* renamed from: p */
    public Element m97182p(NoteInfo pageNote) {
        NodeList elementsByTagName;
        Element elementM97187u = m97187u(pageNote);
        if (elementM97187u != null && (elementsByTagName = elementM97187u.getElementsByTagName("HighLight")) != null && elementsByTagName.getLength() > 0) {
            for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                Element element = (Element) elementsByTagName.item(i11);
                if (String.valueOf(pageNote.getNoteID()).equals(element.getAttribute("noteid"))) {
                    return element;
                }
            }
        }
        return null;
    }

    /* renamed from: s */
    public String m97185s(NoteInfo noteInfo) {
        Element elementM97182p = m97182p(noteInfo);
        if (elementM97182p == null) {
            return null;
        }
        String attribute = elementM97182p.getAttribute("noteText");
        noteInfo.setNoteTag(attribute);
        return attribute;
    }
}
