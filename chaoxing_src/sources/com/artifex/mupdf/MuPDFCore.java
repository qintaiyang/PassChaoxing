package com.artifex.mupdf;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Xml;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MuPDFCore {
    private static float outputHeight;
    private static float outputWidth;
    private Document dom;
    public float pageHeight;
    public float pageWidth;
    private int pageNum = -1;
    private int numPages = -1;

    private static native int countPagesInternal();

    private synchronized int countPagesSynchronized() {
        return countPagesInternal();
    }

    public static native void destroying();

    public static native void drawPage(Bitmap bitmap, int pageW, int pageH, int patchX, int patchY, int patchW, int patchH);

    public static native OutlineItem[] getOutlineInternal();

    private static native float getPageHeight();

    private static native float getPageWidth();

    private static native void gotoPageInternal(int localActionPageNum);

    public static native boolean hasOutlineInternal();

    private static native int openFile(String filename);

    @Deprecated
    public synchronized RectF[] CalcSelRect(int page, float x02, float y02, float x12, float y12, int width, int height) {
        return new RectF[0];
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Deprecated
    public synchronized String GetSelText(int page, float x02, float y02, float x12, float y12, int pageW, int pageH) {
        return "";
    }

    public synchronized void drawPage(int page, Bitmap bitmap, int pageW, int pageH, int patchX, int patchY, int patchW, int patchH) {
        gotoPage(page);
        drawPage(bitmap, pageW, pageH, patchX, patchY, patchW, patchH);
    }

    public synchronized OutlineItem[] getOutline() {
        return getOutlineInternal();
    }

    public synchronized PointF getPageSize(int page) {
        gotoPage(page);
        return new PointF(this.pageWidth, this.pageHeight);
    }

    @Deprecated
    public synchronized PageWordInfo getPageWordInfo(int page, int width, int height) {
        return new PageWordInfo();
    }

    public synchronized boolean hasOutline() {
        return hasOutlineInternal();
    }

    public boolean hasThirdLevel(OutlineItem[] trees, int start, int end) {
        for (int i11 = 0; i11 < trees.length; i11++) {
            if (i11 < end && i11 > start && trees[i11].level == 2) {
                return true;
            }
        }
        return false;
    }

    public synchronized void onDestroy() {
        destroying();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:7|8|(2:55|9)|(5:57|10|47|11|12)|49|13|36|37) */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0054 A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:12:0x0032, B:13:0x0035, B:39:0x005e, B:41:0x0063, B:42:0x0066, B:33:0x0054), top: B:51:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005e A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:12:0x0032, B:13:0x0035, B:39:0x005e, B:41:0x0063, B:42:0x0066, B:33:0x0054), top: B:51:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0035 A[EXC_TOP_SPLITTER, PHI: r3
  0x0035: PHI (r3v7 java.io.FileOutputStream) = (r3v6 java.io.FileOutputStream), (r3v11 java.io.FileOutputStream) binds: [B:34:0x0057, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void save(String path) {
        Transformer transformerNewTransformer;
        FileOutputStream fileOutputStream;
        Throwable th2;
        Exception e11;
        if (this.dom == null) {
            return;
        }
        File file = new File(path);
        try {
            transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
        } catch (Exception e12) {
            e = e12;
            transformerNewTransformer = null;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            transformerNewTransformer = null;
            fileOutputStream = null;
        }
        try {
            DOMSource dOMSource = new DOMSource(this.dom);
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    StreamResult streamResult = new StreamResult(fileOutputStream);
                    transformerNewTransformer.setOutputProperty("encoding", "UTF-8");
                    transformerNewTransformer.transform(dOMSource, streamResult);
                    transformerNewTransformer.reset();
                } catch (Exception e13) {
                    e11 = e13;
                    e11.printStackTrace();
                    if (transformerNewTransformer != null) {
                        transformerNewTransformer.reset();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                if (transformerNewTransformer != null) {
                    transformerNewTransformer.reset();
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                }
                throw th2;
            }
        } catch (Exception e14) {
            e = e14;
            fileOutputStream = null;
            e11 = e;
            e11.printStackTrace();
            if (transformerNewTransformer != null) {
            }
            if (fileOutputStream != null) {
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            th2 = th;
            if (transformerNewTransformer != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th2;
        }
        fileOutputStream.close();
    }

    @Deprecated
    public int setReadMode(int mode, float lightval) {
        return -1;
    }

    static {
        System.loadLibrary("mupdf1");
    }

    public static float getOutputHeight() {
        return outputHeight;
    }

    public static float getOutputWidth() {
        return outputWidth;
    }

    public static void setOutputHeight(float outputHeight2) {
        outputHeight = outputHeight2;
    }

    public static void setOutputWidth(float outputWidth2) {
        outputWidth = outputWidth2;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c2 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x01cd, blocks: (B:73:0x01c2, B:67:0x01b7), top: B:83:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addCatxml(String catPath) throws IOException {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Map<String, Object> map;
        String str;
        List<Map<String, Object>> list;
        Element elementAddElement;
        String str2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        String str3 = "indexnum";
        OutlineItem[] outline = getOutline();
        if (outline != null) {
            try {
                if (outline.length == 0) {
                    return;
                }
                try {
                    DocumentBuilder documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                    FileInputStream fileInputStream3 = new FileInputStream(new File(catPath));
                    try {
                        Document document = documentBuilderNewDocumentBuilder.parse(fileInputStream3);
                        this.dom = document;
                        if (document != null) {
                            boolean z11 = false;
                            Element element = (Element) document.getElementsByTagName("treeview").item(0);
                            List<Map<String, Object>> list2 = getlevlItem(outline, 0, -1, outline.length);
                            int i11 = 0;
                            while (i11 < list2.size()) {
                                Map<String, Object> map2 = list2.get(i11);
                                int length = outline.length;
                                i11++;
                                if (list2.size() > i11) {
                                    try {
                                        map = list2.get(i11);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileInputStream = fileInputStream3;
                                        try {
                                            th.printStackTrace();
                                            if (fileInputStream == null) {
                                                fileInputStream.close();
                                            }
                                            return;
                                        } catch (Throwable th3) {
                                            if (fileInputStream != null) {
                                                try {
                                                    fileInputStream.close();
                                                } catch (Exception unused) {
                                                }
                                            }
                                            throw th3;
                                        }
                                    }
                                } else {
                                    map = null;
                                }
                                String str4 = "p" + i11;
                                Element elementAddElement2 = addElement(this.dom, (OutlineItem) map2.get("node"), str4, z11);
                                element.appendChild(elementAddElement2);
                                int i12 = Integer.parseInt(map2.get(str3).toString());
                                if (map != null) {
                                    length = Integer.parseInt(map.get(str3).toString());
                                }
                                if (length != i12 + 1 && i12 != outline.length - 1) {
                                    List<Map<String, Object>> list3 = getlevlItem(outline, 1, i12, length);
                                    int i13 = 0;
                                    while (i13 < list3.size()) {
                                        Map<String, Object> map3 = list3.get(i13);
                                        Element element2 = element;
                                        i13++;
                                        Map<String, Object> map4 = list3.size() > i13 ? list3.get(i13) : null;
                                        fileInputStream2 = fileInputStream3;
                                        try {
                                            int i14 = Integer.parseInt(map3.get(str3).toString());
                                            int i15 = map4 != null ? Integer.parseInt(map4.get(str3).toString()) : length;
                                            String str5 = str3;
                                            String str6 = str4 + str2 + i13;
                                            if (hasThirdLevel(outline, i12, length)) {
                                                str = str4;
                                                list = list2;
                                                elementAddElement = addElement(this.dom, (OutlineItem) map3.get("node"), str6, false);
                                            } else {
                                                str = str4;
                                                list = list2;
                                                elementAddElement = addElement(this.dom, (OutlineItem) map3.get("node"), str6, true);
                                            }
                                            elementAddElement2.appendChild(elementAddElement);
                                            if (i15 != i14 + 1 && i14 != length - 1) {
                                                List<Map<String, Object>> list4 = getlevlItem(outline, 2, i14, i15);
                                                int i16 = 0;
                                                while (i16 < list4.size()) {
                                                    Map<String, Object> map5 = list4.get(i16);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(str6);
                                                    sb2.append(str2);
                                                    i16++;
                                                    sb2.append(i16);
                                                    elementAddElement.appendChild(addElement(this.dom, (OutlineItem) map5.get("node"), sb2.toString(), true));
                                                    str2 = str2;
                                                    str6 = str6;
                                                }
                                            }
                                            element = element2;
                                            str3 = str5;
                                            fileInputStream3 = fileInputStream2;
                                            str4 = str;
                                            list2 = list;
                                            str2 = str2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            fileInputStream = fileInputStream2;
                                            th.printStackTrace();
                                            if (fileInputStream == null) {
                                            }
                                        }
                                    }
                                }
                                element = element;
                                str3 = str3;
                                fileInputStream3 = fileInputStream3;
                                list2 = list2;
                                str2 = str2;
                                z11 = false;
                            }
                            fileInputStream2 = fileInputStream3;
                            save(catPath);
                        } else {
                            fileInputStream2 = fileInputStream3;
                        }
                        fileInputStream2.close();
                    } catch (Throwable th5) {
                        th = th5;
                        fileInputStream2 = fileInputStream3;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileInputStream = null;
                }
            } catch (Exception unused2) {
            }
        }
    }

    public Element addElement(Document dom, OutlineItem tree, String id2, boolean isnode) throws DOMException {
        Element elementCreateElement = isnode ? dom.createElement("node") : dom.createElement("tree");
        elementCreateElement.setAttribute("id", id2);
        elementCreateElement.setAttribute("Caption", tree.title);
        elementCreateElement.setAttribute("PageNumber", String.valueOf(tree.page + 1));
        elementCreateElement.setAttribute("InsertPageNumber", "0");
        elementCreateElement.setAttribute("PageType", "6");
        return elementCreateElement;
    }

    public int countPages() {
        if (this.numPages < 0) {
            this.numPages = countPagesSynchronized();
        }
        return this.numPages;
    }

    public List<Map<String, Object>> getlevlItem(OutlineItem[] trees, int level, int start, int end) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < trees.length; i11++) {
            if (trees[i11].level == level && i11 > start && i11 < end) {
                HashMap map = new HashMap();
                map.put("indexnum", String.valueOf(i11));
                map.put("node", trees[i11]);
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public void gotoPage(int page) {
        int i11 = this.numPages;
        if (page > i11 - 1) {
            page = i11 - 1;
        } else if (page < 0) {
            page = 0;
        }
        if (this.pageNum == page) {
            return;
        }
        gotoPageInternal(page);
        this.pageNum = page;
        this.pageWidth = getPageWidth();
        this.pageHeight = getPageHeight();
    }

    public String initializeTxt() {
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        try {
            xmlSerializerNewSerializer.setOutput(stringWriter);
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            xmlSerializerNewSerializer.startTag("", "treeview");
            xmlSerializerNewSerializer.endTag("", "treeview");
            xmlSerializerNewSerializer.endDocument();
            return stringWriter.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    public MuPDFCore(String filename) throws Exception {
        if (openFile(filename) > 0) {
            return;
        }
        throw new Exception("Failed to open " + filename);
    }

    public boolean creatCatxml(String path) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        if (hasOutline()) {
            String strInitializeTxt = initializeTxt();
            if (TextUtils.isEmpty(strInitializeTxt)) {
                return false;
            }
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                try {
                    outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(path)));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                e = e11;
            }
            try {
                outputStreamWriter.write(strInitializeTxt);
                outputStreamWriter.flush();
                outputStreamWriter.close();
                return true;
            } catch (IOException e12) {
                e = e12;
                outputStreamWriter2 = outputStreamWriter;
                e.printStackTrace();
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException unused) {
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter2 = outputStreamWriter;
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        }
        return false;
    }
}
