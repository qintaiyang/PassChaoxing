package p1059wq;

import android.graphics.PointF;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import gr.C33383c;
import ie.C33960f;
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
import p1131yq.C41757d;
import p637hx.C33715o;
import p643i2.AbstractC33807e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wq.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41225c {

    /* renamed from: v */
    public static final String f149683v = "BookNoteXmlParser";

    /* renamed from: w */
    public static final String f149684w = ".ann";

    /* renamed from: x */
    public static final String f149685x = ".temp";

    /* renamed from: b */
    public String f149687b;

    /* renamed from: c */
    public String f149688c;

    /* renamed from: d */
    public File f149689d;

    /* renamed from: e */
    public String f149690e;

    /* renamed from: f */
    public String f149691f;

    /* renamed from: g */
    public Document f149692g;

    /* renamed from: h */
    public DocumentBuilderFactory f149693h;

    /* renamed from: i */
    public DocumentBuilder f149694i;

    /* renamed from: a */
    public final int f149686a = 1024;

    /* renamed from: j */
    public boolean f149695j = false;

    /* renamed from: k */
    public float f149696k = 1.0f;

    /* renamed from: l */
    public float f149697l = 1.0f;

    /* renamed from: m */
    public final String f149698m = "Line";

    /* renamed from: n */
    public final String f149699n = "HighLight";

    /* renamed from: o */
    public final String f149700o = "Note";

    /* renamed from: p */
    public final String f149701p = "FreedomLine";

    /* renamed from: q */
    public final String f149702q = "Link";

    /* renamed from: r */
    public float f149703r = 5.0f;

    /* renamed from: s */
    public SimpleDateFormat f149704s = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: t */
    public boolean f149705t = false;

    /* renamed from: u */
    public final Object f149706u = new Object();

    /* renamed from: d */
    public final int m166698d(int srcColor) {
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m166702h(Element pageElement, C41757d note) throws DOMException {
        Element elementCreateElement;
        Element elementM166705k;
        if (pageElement != null && note != null) {
            int i11 = note.f151406e;
            if (i11 != 1) {
                if (i11 == 2) {
                    elementM166705k = m166705k(pageElement, note);
                } else if (i11 == 3) {
                    elementCreateElement = this.f149692g.createElement("Line");
                    elementCreateElement.setAttribute("PenWidth", String.valueOf(note.f151408g));
                    m166718x(elementCreateElement, note);
                } else if (i11 == 4) {
                    elementCreateElement = this.f149692g.createElement("HighLight");
                    m166718x(elementCreateElement, note);
                } else if (i11 != 5) {
                    elementM166705k = null;
                } else {
                    elementCreateElement = m166704j(note);
                    if (elementCreateElement != null) {
                        m166696b(elementCreateElement, note);
                    }
                }
                if (elementM166705k != null) {
                    pageElement.appendChild(elementM166705k);
                    return true;
                }
            } else {
                elementCreateElement = this.f149692g.createElement("HighLight");
                elementCreateElement.setAttribute("PenWidth", String.valueOf(note.f151408g));
                m166718x(elementCreateElement, note);
                elementCreateElement.setAttribute("Y", String.valueOf(note.f151411j.y - (Float.parseFloat(elementCreateElement.getAttribute("PenWidth")) / 2.0f)));
            }
            elementM166705k = elementCreateElement;
            if (elementM166705k != null) {
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:7|8|(2:85|9)|(10:19|(8:21|(1:23)|24|94|25|97|26|(4:88|28|32|33)(1:34))|46|83|47|(1:55)|(1:57)|65|66|67)(1:14)|45|46|83|47|(0)|(0)|65|66|67) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0106, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0107, code lost:
    
        r0 = r8;
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x010c, code lost:
    
        r0 = r8;
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0110, code lost:
    
        p1059wq.C41226d.m166721a(r7.f149687b + "_" + r7.f149688c + " do create parse fail");
        r7.f149692g = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136 A[Catch: all -> 0x00ae, Exception -> 0x0154, TRY_ENTER, TryCatch #6 {Exception -> 0x0154, blocks: (B:55:0x0136, B:57:0x013b, B:65:0x0151, B:61:0x0147, B:63:0x014c), top: B:85:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013b A[Catch: all -> 0x00ae, Exception -> 0x0154, TRY_LEAVE, TryCatch #6 {Exception -> 0x0154, blocks: (B:55:0x0136, B:57:0x013b, B:65:0x0151, B:61:0x0147, B:63:0x014c), top: B:85:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147 A[Catch: all -> 0x00ae, Exception -> 0x0154, TRY_ENTER, TryCatch #6 {Exception -> 0x0154, blocks: (B:55:0x0136, B:57:0x013b, B:65:0x0151, B:61:0x0147, B:63:0x014c), top: B:85:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014c A[Catch: all -> 0x00ae, Exception -> 0x0154, TryCatch #6 {Exception -> 0x0154, blocks: (B:55:0x0136, B:57:0x013b, B:65:0x0151, B:61:0x0147, B:63:0x014c), top: B:85:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0151 A[Catch: all -> 0x00ae, Exception -> 0x0154, PHI: r3
  0x0151: PHI (r3v4 java.io.FileInputStream) = (r3v3 java.io.FileInputStream), (r3v13 java.io.FileInputStream), (r3v13 java.io.FileInputStream) binds: [B:64:0x014f, B:56:0x0139, B:57:0x013b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {Exception -> 0x0154, blocks: (B:55:0x0136, B:57:0x013b, B:65:0x0151, B:61:0x0147, B:63:0x014c), top: B:85:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015e A[Catch: all -> 0x00ae, Exception -> 0x0166, TryCatch #7 {, blocks: (B:4:0x0003, B:7:0x000e, B:55:0x0136, B:57:0x013b, B:65:0x0151, B:70:0x0159, B:72:0x015e, B:74:0x0163, B:75:0x0166, B:61:0x0147, B:63:0x014c, B:28:0x00a7), top: B:87:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0163 A[Catch: all -> 0x00ae, Exception -> 0x0166, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x0003, B:7:0x000e, B:55:0x0136, B:57:0x013b, B:65:0x0151, B:70:0x0159, B:72:0x015e, B:74:0x0163, B:75:0x0166, B:61:0x0147, B:63:0x014c, B:28:0x00a7), top: B:87:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m166713s(String path) {
        OutputStreamWriter outputStreamWriter;
        FileInputStream fileInputStream;
        File file;
        FileOutputStream fileOutputStream;
        if (path != null) {
            if (!"".equals(path)) {
                this.f149691f = path;
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        file = new File(path);
                    } catch (Exception unused) {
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
                if (!file.exists() || file.length() == 0) {
                    if (!m166699e(file)) {
                        C41226d.m166721a(this.f149687b + "_" + this.f149688c + " do create");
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
                                m166695a(e, "loadDom");
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                                if (outputStreamWriter != null) {
                                    outputStreamWriter.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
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
                            String strM166703i = m166703i();
                            if (strM166703i == null) {
                                try {
                                    fileOutputStream.close();
                                    outputStreamWriter.close();
                                } catch (Exception unused3) {
                                }
                                return;
                            } else {
                                outputStreamWriter.write(strM166703i);
                                fileOutputStream.flush();
                                outputStreamWriter.flush();
                            }
                        } catch (Exception e13) {
                            e = e13;
                            fileInputStream = null;
                            fileOutputStream2 = fileOutputStream;
                            e = e;
                            m166695a(e, "loadDom");
                            if (fileOutputStream2 != null) {
                            }
                            if (outputStreamWriter != null) {
                            }
                            if (fileInputStream != null) {
                            }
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
                    this.f149692g = this.f149694i.parse(fileInputStream);
                    this.f149695j = true;
                    C41226d.m166721a(this.f149687b + "_" + this.f149688c + " do create parse success");
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (outputStreamWriter != null) {
                        outputStreamWriter.close();
                    }
                    fileInputStream.close();
                }
                C41226d.m166721a(this.f149687b + "_" + this.f149688c + " do create exist file:" + file.length());
                fileOutputStream = null;
                outputStreamWriter = null;
                fileInputStream = new FileInputStream(file);
                this.f149692g = this.f149694i.parse(fileInputStream);
                this.f149695j = true;
                C41226d.m166721a(this.f149687b + "_" + this.f149688c + " do create parse success");
                if (fileOutputStream != null) {
                }
                if (outputStreamWriter != null) {
                }
                fileInputStream.close();
            }
        }
    }

    /* renamed from: t */
    public synchronized boolean m166714t(C41757d note) {
        synchronized (this.f149706u) {
            Element elementM166707m = m166707m(note);
            if (elementM166707m == null) {
                return false;
            }
            ((Element) elementM166707m.getParentNode()).removeChild(elementM166707m);
            return m166717w();
        }
    }

    /* renamed from: A */
    public final float m166692A(String str) {
        if (str == null || str.equals("")) {
            return 0.0f;
        }
        return Float.parseFloat(str);
    }

    /* renamed from: B */
    public final int m166693B(String str) {
        if (str == null || str.equals("")) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    /* renamed from: C */
    public boolean m166694C(C41757d note) {
        synchronized (this.f149706u) {
            try {
                Element elementM166707m = m166707m(note);
                if (elementM166707m == null) {
                    return false;
                }
                elementM166707m.setAttribute("PenWidth", String.valueOf(note.f151408g));
                m166718x(elementM166707m, note);
                int i11 = note.f151406e;
                if (i11 == 5) {
                    m166696b(elementM166707m, note);
                } else {
                    if (i11 == 6) {
                        return false;
                    }
                    if (i11 == 2) {
                        elementM166707m.setAttribute("Text", note.f151415n);
                        elementM166707m.setAttribute("Relative", "0," + note.f151404c + "," + note.f151405d);
                        elementM166707m.setAttribute("Color", String.valueOf(m166698d(note.f151416o)));
                    }
                }
                elementM166707m.setAttribute("X", String.valueOf(note.f151410i.x));
                elementM166707m.setAttribute("Y", String.valueOf(note.f151410i.y));
                return m166717w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final void m166695a(Exception e11, String methodNm) {
        Log.e(f149683v, methodNm, e11);
        try {
            Log.e("BookNoteXmlParser:" + methodNm, e11.getMessage());
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                Log.e("BookNoteXmlParser:" + methodNm, stackTraceElement.toString());
            }
        } catch (Exception e12) {
            Log.e(f149683v, ":error " + e12.getMessage());
        }
    }

    /* renamed from: b */
    public final void m166696b(Element liberalLine, C41757d note) throws DOMException {
        String str = "";
        String str2 = "";
        for (PointF pointF : note.f151414m) {
            String str3 = str + String.valueOf(pointF.x) + ",";
            str2 = str2 + String.valueOf(pointF.y) + ",";
            str = str3;
        }
        liberalLine.setAttribute("POINTX", str);
        liberalLine.setAttribute("POINTY", str2);
    }

    /* renamed from: c */
    public boolean m166697c(C41757d note) {
        synchronized (this.f149706u) {
            try {
                C41226d.m166721a(this.f149687b + "_" + this.f149688c + " append start");
                if (this.f149692g != null && note != null) {
                    if (!TextUtils.isEmpty(note.f151402a) && !TextUtils.isEmpty(note.f151403b)) {
                        NodeList elementsByTagName = this.f149692g.getElementsByTagName("Page");
                        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
                            Element elementM166706l = m166706l(note);
                            Element elementM166711q = m166711q();
                            if (elementM166711q == null) {
                                return false;
                            }
                            elementM166711q.appendChild(elementM166706l);
                            m166702h(elementM166706l, note);
                        } else {
                            int i11 = 0;
                            while (true) {
                                if (i11 < elementsByTagName.getLength()) {
                                    Element element = (Element) elementsByTagName.item(i11);
                                    if (note.f151402a.equals(element.getAttribute("PageNum")) && note.f151403b.equals(element.getAttribute("Type"))) {
                                        m166702h(element, note);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    Element elementM166706l2 = m166706l(note);
                                    Element elementM166711q2 = m166711q();
                                    if (elementM166711q2 == null) {
                                        return false;
                                    }
                                    elementM166711q2.appendChild(elementM166706l2);
                                    m166702h(elementM166706l2, note);
                                }
                            }
                        }
                        C41226d.m166721a(this.f149687b + "_" + this.f149688c + " append end");
                        return m166717w();
                    }
                    return false;
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: f */
    public final boolean m166700f(File newFile) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f149689d.getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(this.f149687b);
        sb2.append(str);
        sb2.append("note.ann");
        File file = new File(sb2.toString());
        if (!file.exists()) {
            return false;
        }
        C33383c.m135268d(file, newFile.getParentFile(), newFile.getName());
        C33383c.m135268d(file, new File(this.f149690e + str + "note"), newFile.getName());
        C33383c.m135272h(file);
        return true;
    }

    /* renamed from: g */
    public final boolean m166701g(File newFile) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f149690e);
        String str = File.separator;
        sb2.append(str);
        sb2.append("note");
        sb2.append(str);
        sb2.append(this.f149687b);
        sb2.append(f149684w);
        File file = new File(sb2.toString());
        if (!file.exists()) {
            return false;
        }
        C33383c.m135268d(file, newFile.getParentFile(), newFile.getName());
        return true;
    }

    /* renamed from: i */
    public final String m166703i() throws IllegalStateException, IOException, IllegalArgumentException {
        XmlSerializer xmlSerializerNewSerializer;
        StringWriter stringWriter;
        if (this.f149687b == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            xmlSerializerNewSerializer = Xml.newSerializer();
            try {
                stringWriter = new StringWriter();
                try {
                    xmlSerializerNewSerializer.setOutput(stringWriter);
                    try {
                        xmlSerializerNewSerializer.startDocument("gb2312", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag("", "Notation");
                        xmlSerializerNewSerializer.attribute("", AbstractC33807e.f129178g, "1.0");
                        xmlSerializerNewSerializer.startTag("", "Book");
                        xmlSerializerNewSerializer.startTag("", "BookName");
                        xmlSerializerNewSerializer.attribute("", "value", C33960f.m137137m(this.f149688c) ? this.f149688c : "");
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
                        xmlSerializerNewSerializer.attribute("", "value", this.f149687b);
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
                    } catch (Exception e11) {
                        e = e11;
                        stringWriter = stringWriter;
                        m166695a(e, "onCreate");
                        if (xmlSerializerNewSerializer != null) {
                            try {
                                xmlSerializerNewSerializer.flush();
                            } catch (IOException e12) {
                                m166695a(e12, "onCreate");
                                return null;
                            }
                        }
                        if (stringWriter != null) {
                            stringWriter.flush();
                            stringWriter.close();
                        }
                        return null;
                    }
                } catch (Exception e13) {
                    e = e13;
                }
            } catch (Exception e14) {
                e = e14;
                stringWriter = null;
            }
        } catch (Exception e15) {
            e = e15;
            xmlSerializerNewSerializer = null;
            stringWriter = null;
        }
    }

    /* renamed from: j */
    public final Element m166704j(C41757d note) throws DOMException {
        Element elementCreateElement = this.f149692g.createElement("FreedomLine");
        elementCreateElement.setAttribute("PenWidth", String.valueOf(note.f151408g));
        elementCreateElement.setAttribute("Relative", "0," + note.f151404c + "," + note.f151405d);
        elementCreateElement.setAttribute("X", String.valueOf(note.f151410i.x));
        elementCreateElement.setAttribute("Y", String.valueOf(note.f151410i.y));
        elementCreateElement.setAttribute("Width", String.valueOf(Math.abs(note.f151411j.x - note.f151410i.x)));
        elementCreateElement.setAttribute("Height", String.valueOf(Math.abs(note.f151411j.y - note.f151410i.y)));
        elementCreateElement.setAttribute("Color", String.valueOf(m166698d(note.f151409h)));
        String str = this.f149704s.format(new Date());
        note.f151417p = str;
        elementCreateElement.setAttribute("datetime", str);
        return elementCreateElement;
    }

    /* renamed from: k */
    public final Element m166705k(Element pageElement, C41757d note) throws DOMException {
        Element elementCreateElement = this.f149692g.createElement("Note");
        elementCreateElement.setAttribute("Relative", "0," + note.f151404c + "," + note.f151405d);
        elementCreateElement.setAttribute("X", String.valueOf(note.f151410i.x));
        elementCreateElement.setAttribute("Y", String.valueOf(note.f151410i.y));
        elementCreateElement.setAttribute("Width", "72");
        elementCreateElement.setAttribute("Height", "72");
        elementCreateElement.setAttribute("Color", String.valueOf(m166698d(note.f151409h)));
        String str = this.f149704s.format(new Date());
        note.f151417p = str;
        elementCreateElement.setAttribute("datetime", str);
        elementCreateElement.setAttribute("Text", note.f151415n);
        return elementCreateElement;
    }

    /* renamed from: l */
    public final Element m166706l(C41757d note) throws DOMException {
        Element elementCreateElement = this.f149692g.createElement("Page");
        elementCreateElement.setAttribute("Type", note.f151403b);
        elementCreateElement.setAttribute("PageNum", note.f151402a);
        elementCreateElement.setAttribute("Insert", "0");
        elementCreateElement.setAttribute("Width", note.f151404c);
        elementCreateElement.setAttribute("Height", note.f151405d);
        Element element = (Element) this.f149692g.getElementsByTagName("TotalPage").item(0);
        element.setAttribute("NUM", String.valueOf(Integer.parseInt(element.getAttribute("NUM")) + 1));
        return elementCreateElement;
    }

    /* renamed from: m */
    public final Element m166707m(C41757d note) {
        NodeList elementsByTagName;
        Document document = this.f149692g;
        Element element = null;
        if (document != null && note != null && (elementsByTagName = document.getElementsByTagName("Page")) != null && elementsByTagName.getLength() != 0) {
            int i11 = 0;
            while (true) {
                if (i11 >= elementsByTagName.getLength()) {
                    break;
                }
                Element element2 = (Element) elementsByTagName.item(i11);
                String attribute = element2.getAttribute("PageNum");
                String attribute2 = element2.getAttribute("Type");
                if (note.f151402a.equals(attribute) && note.f151403b.equals(attribute2)) {
                    NodeList childNodes = element2.getChildNodes();
                    if (childNodes != null && childNodes.getLength() != 0) {
                        for (int i12 = 0; i12 < childNodes.getLength(); i12++) {
                            Element element3 = (Element) childNodes.item(i12);
                            String tagName = element3.getTagName();
                            String attribute3 = element3.getAttribute("datetime");
                            if (note.f151407f.equals(tagName) && !TextUtils.isEmpty(note.f151417p) && note.f151417p.equals(attribute3)) {
                                element = element3;
                            }
                        }
                        return element;
                    }
                } else {
                    i11++;
                }
            }
        }
        return null;
    }

    /* renamed from: n */
    public final void m166708n(C41757d noteParser, Element elmt, float sx2, float sy2) throws NumberFormatException {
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
                arrayList.add(new PointF(f13, f14));
                f11 = f13;
                f12 = f14;
            }
        }
        if (arrayList.size() > 0) {
            noteParser.f151412k = ((PointF) arrayList.get(0)).x - sx2;
            noteParser.f151413l = ((PointF) arrayList.get(0)).y - sy2;
        }
        noteParser.f151414m = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<Map<String, Object>> m166709o() throws NumberFormatException {
        NodeList nodeList;
        int i11;
        ArrayList arrayList;
        int i12;
        String str;
        float f11;
        Document document = this.f149692g;
        ArrayList arrayList2 = null;
        if (document == null) {
            return null;
        }
        NodeList elementsByTagName = document.getElementsByTagName("Page");
        if (elementsByTagName != null && elementsByTagName.getLength() != 0) {
            arrayList2 = new ArrayList();
            int i13 = 0;
            while (i13 < elementsByTagName.getLength()) {
                Element element = (Element) elementsByTagName.item(i13);
                String attribute = element.getAttribute("PageNum");
                String attribute2 = element.getAttribute("Type");
                if (attribute2 == null || "".equals(attribute2)) {
                    nodeList = elementsByTagName;
                    i11 = i13;
                } else {
                    int i14 = Integer.parseInt(attribute2);
                    String str2 = "Height";
                    float fM166693B = m166693B(element.getAttribute("Height"));
                    if (fM166693B != 0.0f) {
                        float f12 = 103.0f / fM166693B;
                        HashMap map = new HashMap();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        nodeList = elementsByTagName;
                        ArrayList arrayList7 = new ArrayList();
                        i11 = i13;
                        NodeList childNodes = element.getChildNodes();
                        if (childNodes != null && childNodes.getLength() != 0) {
                            long j11 = 0;
                            int i15 = 0;
                            while (true) {
                                float f13 = fM166693B;
                                if (i15 >= childNodes.getLength()) {
                                    break;
                                }
                                Node nodeItem = childNodes.item(i15);
                                NodeList nodeList2 = childNodes;
                                if (nodeItem instanceof Element) {
                                    Element element2 = (Element) nodeItem;
                                    float fM166692A = m166692A(element2.getAttribute("X"));
                                    float fM166692A2 = m166692A(element2.getAttribute("Y"));
                                    float fM166692A3 = fM166692A + m166692A(element2.getAttribute("Width"));
                                    float fM166692A4 = fM166692A2 + m166692A(element2.getAttribute(str2));
                                    try {
                                        long time = this.f149704s.parse(element2.getAttribute("datetime")).getTime();
                                        if (time > j11) {
                                            j11 = time;
                                        }
                                    } catch (ParseException e11) {
                                        e11.printStackTrace();
                                    }
                                    String[] strArrSplit = element2.getAttribute("Relative").split(",");
                                    if (strArrSplit != null && strArrSplit.length == 3) {
                                        float fM166692A5 = m166692A(strArrSplit[2]);
                                        if (fM166692A5 != 0.0f) {
                                            if (fM166692A5 != f13) {
                                                float f14 = (f13 / fM166692A5) * 2.0f;
                                                fM166692A *= f14;
                                                fM166692A2 *= f14;
                                                fM166692A3 *= f14;
                                                fM166692A4 *= f14;
                                            }
                                        }
                                        arrayList = arrayList2;
                                        i12 = i15;
                                        str = str2;
                                        f11 = f12;
                                    }
                                    float f15 = fM166692A;
                                    float f16 = fM166692A2;
                                    i12 = i15;
                                    str = str2;
                                    float f17 = fM166692A3;
                                    float f18 = fM166692A4;
                                    f11 = f12;
                                    C41757d c41757d = new C41757d();
                                    arrayList = arrayList2;
                                    c41757d.f151410i = new PointF(f15, f16);
                                    c41757d.f151411j = new PointF(f17, f18);
                                    String attribute3 = element2.getAttribute("PenWidth");
                                    String attribute4 = element2.getAttribute("Color");
                                    if (attribute3 != null && !"".equals(attribute3)) {
                                        c41757d.f151408g = Float.parseFloat(attribute3);
                                    }
                                    if (attribute4 != null && !"".equals(attribute4)) {
                                        c41757d.f151409h = m166698d(Integer.parseInt(attribute4));
                                    }
                                    if ("Line".equals(element2.getTagName())) {
                                        arrayList3.add(c41757d);
                                    } else if ("HighLight".equals(element2.getTagName())) {
                                        arrayList5.add(c41757d);
                                    } else if ("FreedomLine".equals(element2.getTagName())) {
                                        m166708n(c41757d, element2, f15, f16);
                                        arrayList4.add(c41757d);
                                    } else if (!"Link".equals(element2.getTagName()) && "Note".equals(element2.getTagName())) {
                                        c41757d.f151415n = element2.getAttribute("Text");
                                        arrayList6.add(c41757d);
                                    }
                                } else {
                                    arrayList = arrayList2;
                                    i12 = i15;
                                    str = str2;
                                    f11 = f12;
                                }
                                i15 = i12 + 1;
                                fM166693B = f13;
                                childNodes = nodeList2;
                                str2 = str;
                                f12 = f11;
                                arrayList2 = arrayList;
                            }
                            map.put("pageNum", attribute);
                            map.put("pageType", Integer.valueOf(i14));
                            map.put("zoomValue", Float.valueOf(f12));
                            map.put("lines", arrayList3);
                            map.put("liberalLs", arrayList4);
                            map.put("highLts", arrayList5);
                            map.put("notes", arrayList6);
                            map.put(SocializeProtocolConstants.LINKS, arrayList7);
                            map.put("haszoomimg", Boolean.TRUE);
                            map.put("datetime", Long.valueOf(j11));
                            arrayList2 = arrayList2;
                            arrayList2.add(map);
                        }
                    }
                }
                i13 = i11 + 1;
                elementsByTagName = nodeList;
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0187  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<C41757d> m166710p(String pageNo, String pageType, int curPageWidth, int curPageHeight) throws NumberFormatException {
        String attribute;
        Document document = this.f149692g;
        if (document == null) {
            return null;
        }
        NodeList elementsByTagName = document.getElementsByTagName("Page");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            return new ArrayList();
        }
        int i11 = 0;
        for (int i12 = 0; i12 < elementsByTagName.getLength(); i12++) {
            Element element = (Element) elementsByTagName.item(i12);
            String attribute2 = element.getAttribute("PageNum");
            String attribute3 = element.getAttribute("Type");
            if (pageNo.equals(attribute2) && pageType.equals(attribute3)) {
                NodeList childNodes = element.getChildNodes();
                if (childNodes == null || childNodes.getLength() == 0) {
                    return new ArrayList();
                }
                float fM166693B = m166693B(element.getAttribute("Width"));
                float fM166693B2 = m166693B(element.getAttribute("Height"));
                if (fM166693B != 0.0f && fM166693B2 != 0.0f) {
                    float f11 = 1.0f;
                    this.f149696k = 1.0f;
                    ArrayList arrayList = new ArrayList();
                    while (i11 < childNodes.getLength()) {
                        Node nodeItem = childNodes.item(i11);
                        if (nodeItem instanceof Element) {
                            Element element2 = (Element) nodeItem;
                            float fM166692A = m166692A(element2.getAttribute("X"));
                            float fM166692A2 = m166692A(element2.getAttribute("Y"));
                            float fM166692A3 = m166692A(element2.getAttribute("Width")) + fM166692A;
                            float fM166692A4 = m166692A(element2.getAttribute("Height")) + fM166692A2;
                            String[] strArrSplit = element2.getAttribute("Relative").split(",");
                            if (strArrSplit == null || strArrSplit.length != 3) {
                                C41757d c41757d = new C41757d();
                                c41757d.f151410i = new PointF(fM166692A, fM166692A2);
                                c41757d.f151411j = new PointF(fM166692A3, fM166692A4);
                                attribute = element2.getAttribute("PenWidth");
                                String attribute4 = element2.getAttribute("Color");
                                c41757d.f151417p = element2.getAttribute("datetime");
                                if (TextUtils.isEmpty(attribute)) {
                                    c41757d.f151408g = (this.f149697l == 1.0f ? 1.0f : 0.5f) * Float.parseFloat(attribute);
                                } else {
                                    c41757d.f151408g = 5.0f;
                                }
                                if (TextUtils.isEmpty(attribute)) {
                                    c41757d.f151409h = m166698d(Integer.parseInt(attribute4));
                                } else {
                                    c41757d.f151409h = -2147483393;
                                }
                                if (!"Line".equals(element2.getTagName())) {
                                    if (Math.abs(fM166692A3 - fM166692A) > Math.abs(fM166692A4 - fM166692A2)) {
                                        fM166692A = fM166692A3;
                                    } else {
                                        fM166692A2 = fM166692A4;
                                    }
                                    c41757d.f151407f = "Line";
                                    PointF pointF = c41757d.f151411j;
                                    pointF.x = fM166692A;
                                    pointF.y = fM166692A2;
                                    arrayList.add(c41757d);
                                } else if ("HighLight".equals(element2.getTagName())) {
                                    c41757d.f151407f = "HighLight";
                                    float fAbs = Math.abs(fM166692A3 - fM166692A);
                                    float fAbs2 = Math.abs(fM166692A4 - fM166692A2);
                                    if (fAbs <= 20.0f || fAbs2 <= 20.0f) {
                                        if (fAbs > fAbs2) {
                                            fM166692A = fM166692A3;
                                        }
                                        PointF pointF2 = c41757d.f151411j;
                                        pointF2.x = fM166692A;
                                        pointF2.y = fM166692A2;
                                        arrayList.add(c41757d);
                                    } else {
                                        fM166692A = fM166692A3;
                                    }
                                    fM166692A2 = fM166692A4;
                                    PointF pointF22 = c41757d.f151411j;
                                    pointF22.x = fM166692A;
                                    pointF22.y = fM166692A2;
                                    arrayList.add(c41757d);
                                } else if ("FreedomLine".equals(element2.getTagName())) {
                                    c41757d.f151407f = "FreedomLine";
                                    m166708n(c41757d, element2, fM166692A, fM166692A2);
                                    arrayList.add(c41757d);
                                } else if (!"Link".equals(element2.getTagName()) && "Note".equals(element2.getTagName())) {
                                    c41757d.f151407f = "Note";
                                    c41757d.f151415n = element2.getAttribute("Text");
                                    c41757d.f151416o = c41757d.f151409h | (-16777216);
                                    arrayList.add(c41757d);
                                }
                            } else {
                                float f12 = Float.parseFloat(strArrSplit[2]);
                                if (f12 != 0.0f) {
                                    if (f12 != fM166693B2) {
                                        float f13 = (fM166693B2 / f12) * 2.0f;
                                        this.f149697l = f13;
                                        fM166692A *= f13;
                                        fM166692A2 *= f13;
                                        fM166692A3 *= f13;
                                        fM166692A4 *= f13;
                                    } else {
                                        this.f149697l = f11;
                                    }
                                    C41757d c41757d2 = new C41757d();
                                    c41757d2.f151410i = new PointF(fM166692A, fM166692A2);
                                    c41757d2.f151411j = new PointF(fM166692A3, fM166692A4);
                                    attribute = element2.getAttribute("PenWidth");
                                    String attribute42 = element2.getAttribute("Color");
                                    c41757d2.f151417p = element2.getAttribute("datetime");
                                    if (TextUtils.isEmpty(attribute)) {
                                    }
                                    if (TextUtils.isEmpty(attribute)) {
                                    }
                                    if (!"Line".equals(element2.getTagName())) {
                                    }
                                }
                            }
                        }
                        i11++;
                        f11 = 1.0f;
                    }
                    return arrayList;
                }
            }
        }
        return new ArrayList();
    }

    /* renamed from: q */
    public final Element m166711q() {
        NodeList elementsByTagName = this.f149692g.getElementsByTagName("Notation");
        if (elementsByTagName == null || elementsByTagName.getLength() == 0) {
            return null;
        }
        return (Element) elementsByTagName.item(0);
    }

    /* renamed from: r */
    public boolean m166712r() {
        return this.f149695j;
    }

    /* renamed from: u */
    public boolean m166715u() {
        synchronized (this.f149706u) {
            try {
                Document document = this.f149692g;
                if (document == null) {
                    return false;
                }
                NodeList elementsByTagName = document.getElementsByTagName("Page");
                if (elementsByTagName != null && elementsByTagName.getLength() != 0) {
                    int length = elementsByTagName.getLength();
                    for (int i11 = 0; i11 < length; i11++) {
                        Node nodeItem = elementsByTagName.item(i11);
                        nodeItem.getParentNode().removeChild(nodeItem);
                    }
                    ((Element) this.f149692g.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", "0");
                    return m166717w();
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: v */
    public boolean m166716v(String pageNo, String pageType) {
        synchronized (this.f149706u) {
            try {
                Document document = this.f149692g;
                if (document == null) {
                    return false;
                }
                NodeList elementsByTagName = document.getElementsByTagName("Page");
                if (elementsByTagName != null && elementsByTagName.getLength() != 0) {
                    for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                        Element element = (Element) elementsByTagName.item(i11);
                        String attribute = element.getAttribute("PageNum");
                        String attribute2 = element.getAttribute("Type");
                        if (pageNo.equals(attribute) && pageType.equals(attribute2)) {
                            element.getParentNode().removeChild(element);
                        }
                    }
                    ((Element) this.f149692g.getElementsByTagName("TotalPage").item(0)).setAttribute("NUM", String.valueOf(Integer.parseInt(r8.getAttribute("NUM")) - 1));
                    return m166717w();
                }
                return false;
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[Catch: all -> 0x009b, SYNTHETIC, TryCatch #11 {, blocks: (B:4:0x0003, B:6:0x002a, B:9:0x0030, B:21:0x0097, B:27:0x00a2, B:31:0x00aa, B:33:0x00d2, B:34:0x010e, B:30:0x00a7, B:26:0x009f, B:59:0x015f, B:64:0x0169, B:68:0x0171, B:67:0x016e, B:62:0x0164, B:47:0x0149, B:52:0x0153, B:56:0x015b, B:55:0x0158, B:50:0x014e, B:69:0x0172), top: B:86:0x0003, inners: #0, #1, #2, #5, #9, #12 }] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m166717w() {
        Transformer transformerNewTransformer;
        DOMSource dOMSource;
        FileOutputStream fileOutputStream;
        synchronized (this.f149706u) {
            C41226d.m166721a(this.f149687b + "_" + this.f149688c + " save start");
            if (this.f149692g != null && this.f149691f != null) {
                File file = new File(this.f149691f);
                File file2 = new File(file.getParent(), this.f149687b + "_" + System.currentTimeMillis() + ".temp");
                FileOutputStream fileOutputStream2 = null;
                try {
                    transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                    try {
                        try {
                            dOMSource = new DOMSource(this.f149692g);
                            if (!file2.exists()) {
                                file2.createNewFile();
                            }
                            fileOutputStream = new FileOutputStream(file2);
                        } catch (Exception e11) {
                            e = e11;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        StreamResult streamResult = new StreamResult(fileOutputStream);
                        transformerNewTransformer.setOutputProperty("encoding", C33715o.f129071g);
                        transformerNewTransformer.transform(dOMSource, streamResult);
                        try {
                            fileOutputStream.close();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                        try {
                            transformerNewTransformer.reset();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                        C41226d.m166721a(this.f149687b + "_" + this.f149688c + " save success");
                        if (file2.exists()) {
                            C41226d.m166721a(this.f149687b + "_" + this.f149688c + " delete old:" + file.length() + " new:" + file2.length());
                            file.delete();
                            file2.renameTo(file);
                        }
                        return true;
                    } catch (Exception e14) {
                        e = e14;
                        fileOutputStream2 = fileOutputStream;
                        m166695a(e, "save");
                        C41226d.m166721a(this.f149687b + "_" + this.f149688c + " save fail");
                        file2.delete();
                        if (fileOutputStream2 == null) {
                            if (transformerNewTransformer != null) {
                            }
                            return false;
                        }
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e15) {
                            e15.printStackTrace();
                        }
                        if (transformerNewTransformer != null) {
                            try {
                                transformerNewTransformer.reset();
                            } catch (Exception e16) {
                                e16.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (Exception e17) {
                                e17.printStackTrace();
                            }
                            if (transformerNewTransformer != null) {
                                throw th;
                            }
                            try {
                                transformerNewTransformer.reset();
                                throw th;
                            } catch (Exception e18) {
                                e18.printStackTrace();
                                throw th;
                            }
                        }
                        if (transformerNewTransformer != null) {
                        }
                    }
                } catch (Exception e19) {
                    e = e19;
                    transformerNewTransformer = null;
                } catch (Throwable th4) {
                    th = th4;
                    transformerNewTransformer = null;
                }
            }
            return false;
        }
    }

    /* renamed from: x */
    public final void m166718x(Element child, C41757d note) throws DOMException {
        float fAbs = Math.abs(note.f151411j.x - note.f151410i.x);
        float fAbs2 = Math.abs(note.f151411j.y - note.f151410i.y);
        child.setAttribute("Relative", "0," + note.f151404c + "," + note.f151405d);
        PointF pointF = note.f151410i;
        int i11 = (int) pointF.x;
        int i12 = (int) pointF.y;
        if (note.f151406e == 1) {
            float f11 = note.f151408g;
            i11 = (int) (i11 - (f11 / 2.0f));
            i12 = (int) (i12 - (f11 / 2.0f));
            fAbs += f11;
            fAbs2 += f11;
        }
        child.setAttribute("X", String.valueOf(i11));
        child.setAttribute("Y", String.valueOf(i12));
        if (fAbs != 0.0f) {
            child.setAttribute("Width", String.valueOf(fAbs));
        } else if (note.f151406e == 3) {
            child.setAttribute("Width", "0");
        } else {
            child.setAttribute("Width", child.getAttribute("PenWidth"));
        }
        if (fAbs2 != 0.0f) {
            child.setAttribute("Height", String.valueOf(fAbs2));
        } else if (note.f151406e == 3) {
            child.setAttribute("Height", "0");
        } else {
            child.setAttribute("Height", child.getAttribute("PenWidth"));
        }
        child.setAttribute("Color", String.valueOf(m166698d(note.f151409h)));
        String str = this.f149704s.format(new Date());
        note.f151417p = str;
        child.setAttribute("datetime", str);
    }

    /* renamed from: y */
    public void m166719y(File homeFolder) {
        this.f149689d = homeFolder;
    }

    /* renamed from: z */
    public void m166720z(String publicDir) {
        this.f149690e = publicDir;
    }

    public C41225c(String ssid, String bookName) {
        this.f149687b = ssid;
        this.f149688c = bookName;
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            this.f149693h = documentBuilderFactoryNewInstance;
            this.f149694i = documentBuilderFactoryNewInstance.newDocumentBuilder();
        } catch (ParserConfigurationException e11) {
            m166695a(e11, "constructor");
        }
    }

    /* renamed from: e */
    public final boolean m166699e(File file) {
        if (m166701g(file)) {
            return true;
        }
        return m166700f(file);
    }
}
