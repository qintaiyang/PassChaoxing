package com.chaoxing.reader.util;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.Xml;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.document.HighLightInfo;
import com.chaoxing.reader.note.NoteLayer;
import com.chaoxing.reader.note.PdfNoteView;
import com.chaoxing.reader.note.TagLayer;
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
import org.xml.sax.SAXException;
import org.xmlpull.v1.XmlSerializer;
import p637hx.C33715o;
import p643i2.AbstractC33807e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23891p {

    /* renamed from: f */
    public Document f89687f;

    /* renamed from: g */
    public String f89688g;

    /* renamed from: h */
    public ArrayList<NoteLayer> f89689h;

    /* renamed from: i */
    public ArrayList<TagLayer> f89690i;

    /* renamed from: j */
    public File f89691j;

    /* renamed from: k */
    public String f89692k;

    /* renamed from: l */
    public DocumentBuilderFactory f89693l;

    /* renamed from: m */
    public DocumentBuilder f89694m;

    /* renamed from: n */
    public PdfNoteView f89695n;

    /* renamed from: o */
    public Paint f89696o;

    /* renamed from: p */
    public String f89697p;

    /* renamed from: q */
    public String f89698q;

    /* renamed from: a */
    public final String f89682a = "Note4XmlParserPdf";

    /* renamed from: b */
    public SimpleDateFormat f89683b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: c */
    public final String f89684c = "_txt.ann";

    /* renamed from: d */
    public final String f89685d = "_txt.temp";

    /* renamed from: e */
    public final int f89686e = 1024;

    /* renamed from: r */
    public boolean f89699r = false;

    /* renamed from: s */
    public final String f89700s = "HighLight";

    /* renamed from: t */
    public boolean f89701t = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.util.p$a */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C23891p.this.f89701t = true;
            C23891p.this.m97214t();
            C23891p.this.f89701t = false;
        }
    }

    /* renamed from: d */
    public int m97198d(int srcColor) {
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

    /* JADX WARN: Removed duplicated region for block: B:46:0x0080 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:12:0x0011, B:26:0x0057, B:27:0x005a, B:44:0x007a, B:46:0x0080, B:51:0x008b, B:53:0x0090, B:54:0x0093, B:41:0x0074), top: B:67:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #9 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:12:0x0011, B:26:0x0057, B:27:0x005a, B:44:0x007a, B:46:0x0080, B:51:0x008b, B:53:0x0090, B:54:0x0093, B:41:0x0074), top: B:67:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m97214t() {
        FileOutputStream fileOutputStream;
        if (this.f89687f == null) {
            return;
        }
        if (this.f89697p != null && this.f89698q != null) {
            File file = new File(this.f89698q);
            File file2 = new File(this.f89697p);
            Transformer transformer = null;
            try {
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                try {
                    DOMSource dOMSource = new DOMSource(this.f89687f);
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
                            m97202h(e, "save");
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

    /* renamed from: A */
    public void m97194A(Element parent, Element self, float startX, float startY) throws DOMException {
        if (parent != null && self != null) {
            self.setAttribute("StartX", String.valueOf(startX));
            self.setAttribute("StartY", String.valueOf(startY));
        }
        m97197c();
    }

    /* renamed from: B */
    public void m97195B(Element parent, Element self, String noteText) throws DOMException {
        if (parent != null && self != null && noteText != null) {
            self.setAttribute("NoteText", noteText);
            float fM97221a = C23892q.m97221a(self.getAttribute("EndX"));
            float fM97221a2 = C23892q.m97221a(self.getAttribute("EndY"));
            if (fM97221a < 0.0f && fM97221a2 < 0.0f) {
                if (noteText.length() <= 0) {
                    try {
                        m97211q(parent, self);
                    } catch (Exception unused) {
                    }
                } else {
                    if (noteText.length() > 20) {
                        noteText = noteText.substring(0, 20);
                    }
                    self.setAttribute("TipTxt", noteText);
                }
            }
        }
        m97197c();
    }

    /* renamed from: b */
    public void m97196b(HighLightInfo hli, String pageNo, String pageType, String pageWidth, String pageHeight) throws DOMException {
        if (this.f89687f == null || pageNo == null || "".equals(pageNo)) {
            return;
        }
        NodeList elementsByTagName = this.f89687f.getElementsByTagName("Page");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            Element elementM97201g = m97201g(pageNo, pageType, pageWidth, pageHeight);
            m97207m().appendChild(elementM97201g);
            m97199e(hli, elementM97201g, pageWidth, pageHeight);
        } else {
            boolean z11 = false;
            for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                Element element = (Element) elementsByTagName.item(i11);
                if (pageNo.equals(element.getAttribute("PageNum")) && pageType.equals(element.getAttribute("Type"))) {
                    m97199e(hli, element, pageWidth, pageHeight);
                    z11 = true;
                }
            }
            if (!z11) {
                Element elementM97201g2 = m97201g(pageNo, pageType, pageWidth, pageHeight);
                m97207m().appendChild(elementM97201g2);
                m97199e(hli, elementM97201g2, pageWidth, pageHeight);
            }
        }
        m97197c();
    }

    /* renamed from: c */
    public void m97197c() {
        if (this.f89701t) {
            return;
        }
        new a().start();
    }

    /* renamed from: e */
    public final void m97199e(HighLightInfo hli, Element pageElement, String pageWidth, String pageHeight) throws DOMException {
        Element elementCreateElement;
        if (this.f89695n.getNoteType() == 1) {
            hli.mXmlParent = pageElement;
            elementCreateElement = this.f89687f.createElement("HighLight");
            elementCreateElement.setAttribute("NoteType", String.valueOf(1));
            m97215u(hli, this.f89683b, elementCreateElement, pageWidth, pageHeight);
        } else if (this.f89695n.getNoteType() == 2) {
            hli.mXmlParent = pageElement;
            Element elementCreateElement2 = this.f89687f.createElement("HighLight");
            elementCreateElement2.setAttribute("NoteType", String.valueOf(2));
            elementCreateElement2.setAttribute("NoteText", this.f89695n.getNoteText());
            m97215u(hli, this.f89683b, elementCreateElement2, pageWidth, pageHeight);
            elementCreateElement = elementCreateElement2;
        } else {
            elementCreateElement = null;
        }
        if (elementCreateElement != null) {
            pageElement.appendChild(elementCreateElement);
        }
    }

    /* renamed from: f */
    public final String m97200f() throws IllegalStateException, IOException, IllegalArgumentException {
        XmlSerializer xmlSerializerNewSerializer;
        StringWriter stringWriter;
        if (this.f89688g == null) {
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
                xmlSerializerNewSerializer.attribute("", "value", this.f89688g);
                xmlSerializerNewSerializer.endTag("", "SSnum");
                xmlSerializerNewSerializer.startTag("", "BookType");
                xmlSerializerNewSerializer.attribute("", "value", "pdf");
                xmlSerializerNewSerializer.endTag("", "BookType");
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
            } catch (Exception e13) {
                e = e13;
                stringWriter = stringWriter;
                m97202h(e, "onCreate");
                if (xmlSerializerNewSerializer != null) {
                    try {
                        xmlSerializerNewSerializer.flush();
                    } catch (IOException e14) {
                        m97202h(e14, "onCreate");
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
            xmlSerializerNewSerializer = null;
            stringWriter = null;
        }
    }

    /* renamed from: g */
    public Element m97201g(String pageNo, String pageType, String pageWidth, String pageHeight) throws DOMException {
        Element elementCreateElement = this.f89687f.createElement("Page");
        elementCreateElement.setAttribute("Type", pageType);
        elementCreateElement.setAttribute("PageNum", pageNo);
        elementCreateElement.setAttribute("Insert", "0");
        elementCreateElement.setAttribute("Width", pageWidth);
        elementCreateElement.setAttribute("Height", pageHeight);
        Element element = (Element) this.f89687f.getElementsByTagName("TotalPage").item(0);
        element.setAttribute("NUM", String.valueOf(Integer.parseInt(element.getAttribute("NUM")) + 1));
        return elementCreateElement;
    }

    /* renamed from: h */
    public final void m97202h(Exception e11, String methodNm) {
        try {
            C6335d.m22919d().mo22908e("Note4XmlParserPdf", methodNm, e11);
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                C6335d.m22919d().mo22907e("Note4XmlParserPdf", methodNm + ": " + stackTraceElement.toString());
            }
        } catch (Exception e12) {
            C6335d.m22919d().mo22908e("Note4XmlParserPdf", "errorPrinter", e12);
        }
    }

    /* renamed from: i */
    public File m97203i() {
        return this.f89691j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Map<String, Object>> m97204j() throws NumberFormatException {
        NodeList nodeList;
        int i11;
        C23891p c23891p = this;
        if (c23891p.f89687f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        NodeList elementsByTagName = c23891p.f89687f.getElementsByTagName("Page");
        if (elementsByTagName != null && elementsByTagName.getLength() != 0) {
            int i12 = 0;
            while (i12 < elementsByTagName.getLength()) {
                Element element = (Element) elementsByTagName.item(i12);
                String attribute = element.getAttribute("PageNum");
                String attribute2 = element.getAttribute("Type");
                float fM97222b = C23892q.m97222b(element.getAttribute("Height"));
                if (fM97222b == 0.0f) {
                    nodeList = elementsByTagName;
                } else {
                    float f11 = 103.0f / fM97222b;
                    if (attribute2 != null && !"".equals(attribute2)) {
                        int i13 = Integer.parseInt(attribute2);
                        NodeList childNodes = element.getChildNodes();
                        if (childNodes != null && childNodes.getLength() != 0) {
                            HashMap map = new HashMap();
                            ArrayList arrayList2 = new ArrayList();
                            long j11 = 0;
                            int i14 = 0;
                            while (i14 < childNodes.getLength()) {
                                Node nodeItem = childNodes.item(i14);
                                NodeList nodeList2 = elementsByTagName;
                                if (nodeItem instanceof Element) {
                                    Element element2 = (Element) nodeItem;
                                    i11 = i14;
                                    if ("HighLight".equals(element2.getTagName())) {
                                        HighLightInfo highLightInfo = new HighLightInfo();
                                        highLightInfo.mXmlParent = element;
                                        highLightInfo.mXmlSelf = element2;
                                        highLightInfo.noteType = C23892q.m97222b(element2.getAttribute("NoteType"));
                                        highLightInfo.imgWidth = C23892q.m97222b(element2.getAttribute("ImgWidth"));
                                        highLightInfo.imgHeight = C23892q.m97222b(element2.getAttribute("ImgHeight"));
                                        highLightInfo.pageType = C23892q.m97222b(attribute2);
                                        highLightInfo.pageNo = C23892q.m97222b(attribute);
                                        highLightInfo.tipText = element2.getAttribute("TipTxt");
                                        highLightInfo.startX = Float.parseFloat(element2.getAttribute("StartX"));
                                        highLightInfo.endX = Float.parseFloat(element2.getAttribute("EndX"));
                                        highLightInfo.startY = Float.parseFloat(element2.getAttribute("StartY"));
                                        highLightInfo.endY = Float.parseFloat(element2.getAttribute("EndY"));
                                        highLightInfo.color = Integer.parseInt(element2.getAttribute("Color"));
                                        try {
                                            long time = c23891p.f89683b.parse(element2.getAttribute(ExifInterface.TAG_DATETIME)).getTime();
                                            if (time > j11) {
                                                j11 = time;
                                            }
                                            highLightInfo.dateTime = time;
                                        } catch (ParseException e11) {
                                            e11.printStackTrace();
                                        }
                                        if (highLightInfo.noteType == 2) {
                                            highLightInfo.noteText = element2.getAttribute("NoteText");
                                        }
                                        arrayList2.add(highLightInfo);
                                    }
                                } else {
                                    i11 = i14;
                                }
                                i14 = i11 + 1;
                                c23891p = this;
                                elementsByTagName = nodeList2;
                            }
                            nodeList = elementsByTagName;
                            if (arrayList2.size() > 0) {
                                map.put("pageNum", attribute);
                                map.put("pageType", Integer.valueOf(i13));
                                map.put("t_HIGH", arrayList2);
                                map.put("zoomValue", Float.valueOf(f11));
                                map.put("datetime", Long.valueOf(j11));
                            }
                            if (map.size() > 0) {
                                arrayList.add(map);
                            }
                        }
                    }
                }
                i12++;
                c23891p = this;
                elementsByTagName = nodeList;
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public final Element m97205k(String pageNo, String pageType) {
        NodeList elementsByTagName;
        Document document = this.f89687f;
        if (document != null && (elementsByTagName = document.getElementsByTagName("Page")) != null && elementsByTagName.getLength() != 0) {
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

    /* renamed from: l */
    public String m97206l() {
        return this.f89692k;
    }

    /* renamed from: m */
    public Element m97207m() {
        NodeList elementsByTagName = this.f89687f.getElementsByTagName("Notation");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            return null;
        }
        return (Element) elementsByTagName.item(0);
    }

    /* renamed from: n */
    public boolean m97208n() {
        return this.f89699r;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd A[Catch: Exception -> 0x00e9, TRY_ENTER, TryCatch #5 {Exception -> 0x00e9, blocks: (B:37:0x00a7, B:39:0x00ac, B:40:0x00af, B:54:0x00cd, B:56:0x00d2, B:24:0x0078), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d2 A[Catch: Exception -> 0x00e9, TRY_LEAVE, TryCatch #5 {Exception -> 0x00e9, blocks: (B:37:0x00a7, B:39:0x00ac, B:40:0x00af, B:54:0x00cd, B:56:0x00d2, B:24:0x0078), top: B:72:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0 A[Catch: Exception -> 0x00e8, TryCatch #7 {Exception -> 0x00e8, blocks: (B:61:0x00db, B:63:0x00e0, B:65:0x00e5), top: B:75:0x00db }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5 A[Catch: Exception -> 0x00e8, TRY_LEAVE, TryCatch #7 {Exception -> 0x00e8, blocks: (B:61:0x00db, B:63:0x00e0, B:65:0x00e5), top: B:75:0x00db }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m97209o(String path) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        if (path == null || "".equals(path)) {
            return;
        }
        this.f89697p = path;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(path);
                this.f89698q = file.getParent() + File.separator + this.f89688g + "_txt.temp";
                if (!file.exists() || file.length() == 0) {
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        outputStreamWriter = new OutputStreamWriter(fileOutputStream, "gb2312");
                        try {
                            String strM97200f = m97200f();
                            if (strM97200f == null) {
                                fileOutputStream.close();
                                outputStreamWriter.close();
                                return;
                            } else {
                                outputStreamWriter.write(strM97200f);
                                fileOutputStream.flush();
                                outputStreamWriter.flush();
                            }
                        } catch (Exception e11) {
                            e = e11;
                            fileInputStream = null;
                            fileOutputStream2 = fileOutputStream;
                            e = e;
                            try {
                                m97202h(e, "loadDom");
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
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                    } catch (Exception unused) {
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
                        } catch (Throwable th3) {
                            th = th3;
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
                    } catch (Exception e12) {
                        e = e12;
                        outputStreamWriter = null;
                        fileInputStream = null;
                        fileOutputStream2 = fileOutputStream;
                        e = e;
                        m97202h(e, "loadDom");
                        if (fileOutputStream2 != null) {
                        }
                        if (outputStreamWriter != null) {
                        }
                        if (fileInputStream == null) {
                        }
                        fileInputStream.close();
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
                } else {
                    fileOutputStream = null;
                    outputStreamWriter = null;
                }
                fileInputStream = new FileInputStream(file);
            } catch (Exception unused2) {
                return;
            }
        } catch (Exception e13) {
            e = e13;
            outputStreamWriter = null;
            fileInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStreamWriter = null;
            fileInputStream = null;
        }
        try {
            try {
                this.f89687f = this.f89694m.parse(fileInputStream);
            } catch (SAXException unused3) {
                this.f89687f = null;
            }
            this.f89699r = true;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            if (outputStreamWriter != null) {
                outputStreamWriter.close();
            }
        } catch (Exception e14) {
            fileOutputStream2 = fileOutputStream;
            e = e14;
            m97202h(e, "loadDom");
            if (fileOutputStream2 != null) {
            }
            if (outputStreamWriter != null) {
            }
            if (fileInputStream == null) {
            }
            fileInputStream.close();
        } catch (Throwable th6) {
            fileOutputStream2 = fileOutputStream;
            th = th6;
            if (fileOutputStream2 != null) {
            }
            if (outputStreamWriter != null) {
            }
            if (fileInputStream != null) {
            }
            throw th;
        }
        fileInputStream.close();
    }

    /* renamed from: p */
    public void m97210p(ArrayList<HighLightInfo> hlLists, String pageNo, String pageType) {
        NodeList elementsByTagName;
        Document document = this.f89687f;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
            return;
        }
        for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
            Element element = (Element) elementsByTagName.item(i11);
            String attribute = element.getAttribute("PageNum");
            String attribute2 = element.getAttribute("Type");
            int iM97222b = C23892q.m97222b(attribute2);
            int iM97222b2 = C23892q.m97222b(attribute);
            if (pageNo.equals(attribute) && pageType.equals(attribute2)) {
                NodeList childNodes = element.getChildNodes();
                if (childNodes == null || childNodes.getLength() == 0) {
                    return;
                }
                float fM97222b = C23892q.m97222b(element.getAttribute("Width"));
                float fM97222b2 = C23892q.m97222b(element.getAttribute("Height"));
                if (fM97222b != 0.0f && fM97222b2 != 0.0f) {
                    int length = childNodes.getLength();
                    for (int i12 = 0; i12 < length; i12++) {
                        Node nodeItem = childNodes.item(i12);
                        if (nodeItem instanceof Element) {
                            Element element2 = (Element) nodeItem;
                            if ("HighLight".equals(element2.getTagName())) {
                                HighLightInfo highLightInfo = new HighLightInfo();
                                highLightInfo.pageType = iM97222b;
                                highLightInfo.pageNo = iM97222b2;
                                highLightInfo.mXmlParent = element;
                                highLightInfo.mXmlSelf = element2;
                                highLightInfo.noteType = C23892q.m97222b(element2.getAttribute("NoteType"));
                                highLightInfo.imgWidth = C23892q.m97222b(element2.getAttribute("ImgWidth"));
                                highLightInfo.imgHeight = C23892q.m97222b(element2.getAttribute("ImgHeight"));
                                highLightInfo.color = C23892q.m97222b(element2.getAttribute("Color"));
                                highLightInfo.noteText = element2.getAttribute("NoteText");
                                highLightInfo.startX = C23892q.m97221a(element2.getAttribute("StartX"));
                                highLightInfo.startY = C23892q.m97221a(element2.getAttribute("StartY"));
                                highLightInfo.endX = C23892q.m97221a(element2.getAttribute("EndX"));
                                highLightInfo.endY = C23892q.m97221a(element2.getAttribute("EndY"));
                                hlLists.add(highLightInfo);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: q */
    public void m97211q(Element parent, Element self) throws DOMException {
        if (parent != null && self != null) {
            parent.removeChild(self);
        }
        m97197c();
    }

    /* renamed from: r */
    public void m97212r() throws DOMException {
        NodeList elementsByTagName;
        Document document = this.f89687f;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null) {
            return;
        }
        int length = elementsByTagName.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            Node nodeItem = elementsByTagName.item(i11);
            nodeItem.getParentNode().removeChild(nodeItem);
        }
        ((Element) this.f89687f.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", "0");
        m97197c();
    }

    /* renamed from: s */
    public void m97213s(String pageNo, String pageType) throws DOMException {
        NodeList elementsByTagName;
        Document document = this.f89687f;
        if (document == null || (elementsByTagName = document.getElementsByTagName("Page")) == null || elementsByTagName.getLength() == 0) {
            return;
        }
        for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
            Element element = (Element) elementsByTagName.item(i11);
            String attribute = element.getAttribute("PageNum");
            String attribute2 = element.getAttribute("Type");
            if (pageNo.equals(attribute) && pageType.equals(attribute2)) {
                element.getParentNode().removeChild(element);
            }
        }
        ((Element) this.f89687f.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", String.valueOf(Integer.parseInt(r7.getAttribute("NUM")) - 1));
        m97197c();
    }

    /* renamed from: u */
    public final void m97215u(HighLightInfo hli, SimpleDateFormat dateFormat, Element child, String pageWidth, String pageHeight) throws DOMException {
        hli.mXmlSelf = child;
        PointF startPos = this.f89695n.getStartPos();
        child.setAttribute("StartX", String.valueOf(startPos.x));
        child.setAttribute("StartY", String.valueOf(startPos.y));
        hli.startX = startPos.x;
        hli.startY = startPos.y;
        PointF endPos = this.f89695n.getEndPos();
        child.setAttribute("EndX", String.valueOf(endPos.x));
        child.setAttribute("EndY", String.valueOf(endPos.y));
        hli.endX = endPos.x;
        hli.endY = endPos.y;
        child.setAttribute("ImgWidth", pageWidth);
        child.setAttribute("ImgHeight", pageHeight);
        int color = this.f89695n.getColor();
        hli.color = color;
        child.setAttribute("Color", String.valueOf(color));
        String selectedText = this.f89695n.getSelectedText();
        if (selectedText == null) {
            selectedText = this.f89695n.getNoteText();
            if (selectedText == null) {
                selectedText = "";
            } else if (selectedText.length() > 20) {
                selectedText = selectedText.substring(0, 20);
            }
        } else if (selectedText.length() > 20) {
            selectedText = selectedText.substring(0, 20);
        }
        child.setAttribute("TipTxt", selectedText);
        child.setAttribute(ExifInterface.TAG_DATETIME, dateFormat.format(new Date()));
    }

    /* renamed from: v */
    public void m97216v(File homeFolder) {
        this.f89691j = homeFolder;
    }

    /* renamed from: w */
    public void m97217w(boolean isLoaded) {
        this.f89699r = isLoaded;
    }

    /* renamed from: x */
    public void m97218x(String publicDir) {
        this.f89692k = publicDir;
    }

    /* renamed from: z */
    public void m97220z(Element parent, Element self, int color) throws DOMException {
        if (parent != null && self != null) {
            self.setAttribute("Color", String.valueOf(color));
        }
        m97197c();
    }

    public C23891p(Context c11, PdfNoteView noteView, String ssid) {
        this.f89695n = noteView;
        Paint paint = new Paint();
        this.f89696o = paint;
        paint.setAntiAlias(true);
        this.f89696o.setDither(false);
        this.f89696o.setStrokeJoin(Paint.Join.ROUND);
        this.f89696o.setStyle(Paint.Style.FILL);
        this.f89688g = ssid;
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            this.f89693l = documentBuilderFactoryNewInstance;
            this.f89694m = documentBuilderFactoryNewInstance.newDocumentBuilder();
        } catch (ParserConfigurationException e11) {
            m97202h(e11, "Note4XmlParser-constructor");
        }
        this.f89695n.setNoteXmlParser(this);
    }

    /* renamed from: y */
    public void m97219y(String pageNo, String pageType) throws DOMException {
        Element elementM97205k = m97205k(pageNo, pageType);
        if (elementM97205k != null) {
            if (elementM97205k.hasChildNodes()) {
                if (elementM97205k.getLastChild().getNodeName() == null) {
                    return;
                }
                if (!elementM97205k.hasChildNodes()) {
                    elementM97205k.getParentNode().removeChild(elementM97205k);
                    ((Element) this.f89687f.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", String.valueOf(Integer.parseInt(r2.getAttribute("NUM")) - 1));
                }
            }
            m97197c();
        }
    }
}
