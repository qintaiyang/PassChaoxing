package p1098xt;

import com.chaoxing.fanya.common.model.StudyStatistics;
import com.chaoxing.videoplayer.subtitles.format.FatalParsingException;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilderFactory;
import org.joda.time.DateTimeConstants;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xt.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41478f implements InterfaceC41482j {
    /* JADX WARN: Removed duplicated region for block: B:111:0x02df A[Catch: Exception -> 0x003b, TryCatch #1 {Exception -> 0x003b, blocks: (B:3:0x0015, B:5:0x0034, B:8:0x003e, B:10:0x004b, B:11:0x0051, B:13:0x005e, B:14:0x0064, B:15:0x0086, B:18:0x008f, B:20:0x00a9, B:21:0x00af, B:23:0x00b8, B:24:0x00be, B:26:0x00c4, B:28:0x00d0, B:29:0x00e4, B:31:0x00ed, B:32:0x00f7, B:34:0x0100, B:35:0x010a, B:37:0x0113, B:38:0x0119, B:40:0x0122, B:41:0x0128, B:44:0x0134, B:46:0x0141, B:49:0x0150, B:51:0x015a, B:52:0x015d, B:53:0x015f, B:55:0x0168, B:57:0x0175, B:58:0x0179, B:60:0x0183, B:61:0x0185, B:63:0x018e, B:69:0x01a5, B:71:0x01b5, B:72:0x01c7, B:73:0x01f6, B:75:0x01ff, B:77:0x020c, B:80:0x021a, B:82:0x0227, B:84:0x0231, B:85:0x0237, B:86:0x023c, B:88:0x0245, B:90:0x0252, B:91:0x0256, B:93:0x0263, B:94:0x0265, B:96:0x0271, B:98:0x0277, B:100:0x029d, B:101:0x02a9, B:103:0x02af, B:109:0x02d9, B:111:0x02df, B:113:0x02ed, B:114:0x02f0, B:115:0x0313, B:116:0x0318, B:119:0x0321, B:121:0x0332, B:125:0x0376, B:122:0x0352, B:124:0x0363, B:126:0x0379, B:130:0x038c, B:131:0x0390, B:133:0x039c, B:134:0x039f, B:104:0x02bc, B:106:0x02c5), top: B:143:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0321 A[Catch: Exception -> 0x003b, TRY_ENTER, TryCatch #1 {Exception -> 0x003b, blocks: (B:3:0x0015, B:5:0x0034, B:8:0x003e, B:10:0x004b, B:11:0x0051, B:13:0x005e, B:14:0x0064, B:15:0x0086, B:18:0x008f, B:20:0x00a9, B:21:0x00af, B:23:0x00b8, B:24:0x00be, B:26:0x00c4, B:28:0x00d0, B:29:0x00e4, B:31:0x00ed, B:32:0x00f7, B:34:0x0100, B:35:0x010a, B:37:0x0113, B:38:0x0119, B:40:0x0122, B:41:0x0128, B:44:0x0134, B:46:0x0141, B:49:0x0150, B:51:0x015a, B:52:0x015d, B:53:0x015f, B:55:0x0168, B:57:0x0175, B:58:0x0179, B:60:0x0183, B:61:0x0185, B:63:0x018e, B:69:0x01a5, B:71:0x01b5, B:72:0x01c7, B:73:0x01f6, B:75:0x01ff, B:77:0x020c, B:80:0x021a, B:82:0x0227, B:84:0x0231, B:85:0x0237, B:86:0x023c, B:88:0x0245, B:90:0x0252, B:91:0x0256, B:93:0x0263, B:94:0x0265, B:96:0x0271, B:98:0x0277, B:100:0x029d, B:101:0x02a9, B:103:0x02af, B:109:0x02d9, B:111:0x02df, B:113:0x02ed, B:114:0x02f0, B:115:0x0313, B:116:0x0318, B:119:0x0321, B:121:0x0332, B:125:0x0376, B:122:0x0352, B:124:0x0363, B:126:0x0379, B:130:0x038c, B:131:0x0390, B:133:0x039c, B:134:0x039f, B:104:0x02bc, B:106:0x02c5), top: B:143:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x038c A[Catch: Exception -> 0x003b, TryCatch #1 {Exception -> 0x003b, blocks: (B:3:0x0015, B:5:0x0034, B:8:0x003e, B:10:0x004b, B:11:0x0051, B:13:0x005e, B:14:0x0064, B:15:0x0086, B:18:0x008f, B:20:0x00a9, B:21:0x00af, B:23:0x00b8, B:24:0x00be, B:26:0x00c4, B:28:0x00d0, B:29:0x00e4, B:31:0x00ed, B:32:0x00f7, B:34:0x0100, B:35:0x010a, B:37:0x0113, B:38:0x0119, B:40:0x0122, B:41:0x0128, B:44:0x0134, B:46:0x0141, B:49:0x0150, B:51:0x015a, B:52:0x015d, B:53:0x015f, B:55:0x0168, B:57:0x0175, B:58:0x0179, B:60:0x0183, B:61:0x0185, B:63:0x018e, B:69:0x01a5, B:71:0x01b5, B:72:0x01c7, B:73:0x01f6, B:75:0x01ff, B:77:0x020c, B:80:0x021a, B:82:0x0227, B:84:0x0231, B:85:0x0237, B:86:0x023c, B:88:0x0245, B:90:0x0252, B:91:0x0256, B:93:0x0263, B:94:0x0265, B:96:0x0271, B:98:0x0277, B:100:0x029d, B:101:0x02a9, B:103:0x02af, B:109:0x02d9, B:111:0x02df, B:113:0x02ed, B:114:0x02f0, B:115:0x0313, B:116:0x0318, B:119:0x0321, B:121:0x0332, B:125:0x0376, B:122:0x0352, B:124:0x0363, B:126:0x0379, B:130:0x038c, B:131:0x0390, B:133:0x039c, B:134:0x039f, B:104:0x02bc, B:106:0x02c5), top: B:143:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03a8 A[SYNTHETIC] */
    @Override // p1098xt.InterfaceC41482j
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C41483k mo167865a(String fileName, InputStream is2) throws FatalParsingException, SAXException, IOException, NumberFormatException {
        boolean z11;
        Node namedItem;
        NodeList childNodes;
        int i11;
        C41483k c41483k = new C41483k();
        c41483k.f150811e = fileName;
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is2);
            document.getDocumentElement().normalize();
            Node nodeItem = document.getElementsByTagName("ttm:title").item(0);
            if (nodeItem != null) {
                c41483k.f150807a = nodeItem.getTextContent();
            }
            Node nodeItem2 = document.getElementsByTagName("ttm:copyright").item(0);
            if (nodeItem2 != null) {
                c41483k.f150809c = nodeItem2.getTextContent();
            }
            Node nodeItem3 = document.getElementsByTagName("ttm:desc").item(0);
            if (nodeItem3 != null) {
                c41483k.f150808b = nodeItem3.getTextContent();
            }
            NodeList elementsByTagName = document.getElementsByTagName("style");
            NodeList elementsByTagName2 = document.getElementsByTagName("p");
            c41483k.f150816j += "Styling attributes are only recognized inside a style definition, to be referenced later in the captions.\n\n";
            for (int i12 = 0; i12 < elementsByTagName.getLength(); i12++) {
                C41480h c41480h = new C41480h(C41480h.m167888a());
                NamedNodeMap attributes = elementsByTagName.item(i12).getAttributes();
                Node namedItem2 = attributes.getNamedItem("id");
                if (namedItem2 != null) {
                    c41480h.f150797a = namedItem2.getNodeValue();
                }
                Node namedItem3 = attributes.getNamedItem("xml:id");
                if (namedItem3 != null) {
                    c41480h.f150797a = namedItem3.getNodeValue();
                }
                Node namedItem4 = attributes.getNamedItem("style");
                if (namedItem4 != null && c41483k.f150813g.containsKey(namedItem4.getNodeValue())) {
                    c41480h = new C41480h(c41480h.f150797a, c41483k.f150813g.get(namedItem4.getNodeValue()));
                }
                Node namedItem5 = attributes.getNamedItem("tts:backgroundColor");
                if (namedItem5 != null) {
                    c41480h.f150801e = m167885c(namedItem5.getNodeValue(), c41483k);
                }
                Node namedItem6 = attributes.getNamedItem("tts:color");
                if (namedItem6 != null) {
                    c41480h.f150800d = m167885c(namedItem6.getNodeValue(), c41483k);
                }
                Node namedItem7 = attributes.getNamedItem("tts:fontFamily");
                if (namedItem7 != null) {
                    c41480h.f150798b = namedItem7.getNodeValue();
                }
                Node namedItem8 = attributes.getNamedItem("tts:fontSize");
                if (namedItem8 != null) {
                    c41480h.f150799c = namedItem8.getNodeValue();
                }
                Node namedItem9 = attributes.getNamedItem("tts:fontStyle");
                if (namedItem9 != null) {
                    if (namedItem9.getNodeValue().equalsIgnoreCase("italic") || namedItem9.getNodeValue().equalsIgnoreCase("oblique")) {
                        c41480h.f150803g = true;
                    } else if (namedItem9.getNodeValue().equalsIgnoreCase("normal")) {
                        c41480h.f150803g = false;
                    }
                }
                Node namedItem10 = attributes.getNamedItem("tts:fontWeight");
                if (namedItem10 != null) {
                    if (namedItem10.getNodeValue().equalsIgnoreCase("bold")) {
                        c41480h.f150804h = true;
                    } else if (namedItem10.getNodeValue().equalsIgnoreCase("normal")) {
                        c41480h.f150804h = false;
                    }
                }
                Node namedItem11 = attributes.getNamedItem("tts:opacity");
                if (namedItem11 != null) {
                    try {
                        float f11 = Float.parseFloat(namedItem11.getNodeValue());
                        if (f11 > 1.0f) {
                            f11 = 1.0f;
                        } else if (f11 < 0.0f) {
                            f11 = 0.0f;
                        }
                        String hexString = Integer.toHexString((int) (f11 * 255.0f));
                        if (hexString.length() < 2) {
                            hexString = "0" + hexString;
                        }
                        c41480h.f150800d = c41480h.f150800d.substring(0, 6) + hexString;
                        c41480h.f150801e = c41480h.f150801e.substring(0, 6) + hexString;
                    } catch (NumberFormatException unused) {
                    }
                }
                Node namedItem12 = attributes.getNamedItem("tts:textAlign");
                if (namedItem12 != null) {
                    if (namedItem12.getNodeValue().equalsIgnoreCase(StudyStatistics.LEFT) || namedItem12.getNodeValue().equalsIgnoreCase("start")) {
                        c41480h.f150802f = "bottom-left";
                    } else if (namedItem12.getNodeValue().equalsIgnoreCase(StudyStatistics.RIGHT) || namedItem12.getNodeValue().equalsIgnoreCase("end")) {
                        c41480h.f150802f = "bottom-right";
                    }
                }
                Node namedItem13 = attributes.getNamedItem("tts:textDecoration");
                if (namedItem13 != null) {
                    if (namedItem13.getNodeValue().equalsIgnoreCase("underline")) {
                        c41480h.f150805i = true;
                    } else if (namedItem13.getNodeValue().equalsIgnoreCase("noUnderline")) {
                        c41480h.f150805i = false;
                    }
                }
                c41483k.f150813g.put(c41480h.f150797a, c41480h);
            }
            for (int i13 = 0; i13 < elementsByTagName2.getLength(); i13++) {
                C41473a c41473a = new C41473a();
                c41473a.f150795e = "";
                Node nodeItem4 = elementsByTagName2.item(i13);
                NamedNodeMap attributes2 = nodeItem4.getAttributes();
                Node namedItem14 = attributes2.getNamedItem("begin");
                c41473a.f150793c = new C41481i("", "");
                c41473a.f150794d = new C41481i("", "");
                if (namedItem14 != null) {
                    c41473a.f150793c.f150806a = m167886d(namedItem14.getNodeValue(), c41483k, document);
                }
                Node namedItem15 = attributes2.getNamedItem("end");
                if (namedItem15 != null) {
                    c41473a.f150794d.f150806a = m167886d(namedItem15.getNodeValue(), c41483k, document);
                } else {
                    Node namedItem16 = attributes2.getNamedItem("dur");
                    if (namedItem16 != null) {
                        c41473a.f150794d.f150806a = c41473a.f150793c.f150806a + m167886d(namedItem16.getNodeValue(), c41483k, document);
                    } else {
                        z11 = false;
                        namedItem = attributes2.getNamedItem("style");
                        if (namedItem != null) {
                            C41480h c41480h2 = c41483k.f150813g.get(namedItem.getNodeValue());
                            if (c41480h2 != null) {
                                c41473a.f150791a = c41480h2;
                            } else {
                                c41483k.f150816j += "unrecoginzed style referenced: " + namedItem.getNodeValue() + "\n\n";
                            }
                        }
                        childNodes = nodeItem4.getChildNodes();
                        for (i11 = 0; i11 < childNodes.getLength(); i11++) {
                            if (childNodes.item(i11).getNodeName().equals("#text")) {
                                c41473a.f150795e += childNodes.item(i11).getTextContent().trim();
                            } else if (childNodes.item(i11).getNodeName().equals(BrightRemindSetting.BRIGHT_REMIND)) {
                                c41473a.f150795e += "<br />";
                            }
                        }
                        if (c41473a.f150795e.replaceAll("<br />", "").trim().isEmpty()) {
                            z11 = false;
                        }
                        if (!z11) {
                            int i14 = c41473a.f150793c.f150806a;
                            while (c41483k.f150815i.containsKey(Integer.valueOf(i14))) {
                                i14++;
                            }
                            c41483k.f150815i.put(Integer.valueOf(i14), c41473a);
                        }
                    }
                }
                z11 = true;
                namedItem = attributes2.getNamedItem("style");
                if (namedItem != null) {
                }
                childNodes = nodeItem4.getChildNodes();
                while (i11 < childNodes.getLength()) {
                }
                if (c41473a.f150795e.replaceAll("<br />", "").trim().isEmpty()) {
                }
                if (!z11) {
                }
            }
            c41483k.f150819m = true;
            return c41483k;
        } catch (Exception e11) {
            e11.printStackTrace();
            throw new FatalParsingException("Error during parsing: " + e11.getMessage());
        }
    }

    /* renamed from: c */
    public final String m167885c(String color, C41483k tto) throws NumberFormatException {
        if (color.startsWith("#")) {
            if (color.length() == 7) {
                return color.substring(1) + "ff";
            }
            if (color.length() == 9) {
                return color.substring(1);
            }
            tto.f150816j += "Unrecoginzed format: " + color + "\n\n";
            return "ffffffff";
        }
        if (!color.startsWith("rgb")) {
            String strM167889b = C41480h.m167889b("name", color);
            if (strM167889b != null && !strM167889b.isEmpty()) {
                return strM167889b;
            }
            tto.f150816j += "Unrecoginzed color: " + color + "\n\n";
            return "ffffffff";
        }
        boolean zStartsWith = color.startsWith("rgba");
        try {
            String[] strArrSplit = color.split("(")[1].split(",");
            int i11 = Integer.parseInt(strArrSplit[0]);
            int i12 = Integer.parseInt(strArrSplit[1]);
            int i13 = Integer.parseInt(strArrSplit[2].substring(0, 2));
            int i14 = zStartsWith ? Integer.parseInt(strArrSplit[3].substring(0, 2)) : 255;
            strArrSplit[0] = Integer.toHexString(i11);
            strArrSplit[1] = Integer.toHexString(i12);
            strArrSplit[2] = Integer.toHexString(i13);
            if (zStartsWith) {
                strArrSplit[2] = Integer.toHexString(i14);
            }
            String str = "";
            for (int i15 = 0; i15 < strArrSplit.length; i15++) {
                if (strArrSplit[i15].length() < 2) {
                    strArrSplit[i15] = "0" + strArrSplit[i15];
                }
                str = str + strArrSplit[i15];
            }
            if (zStartsWith) {
                return str;
            }
            return str + "ff";
        } catch (Exception unused) {
            tto.f150816j += "Unrecoginzed color: " + color + "\n\n";
            return "ffffffff";
        }
    }

    /* renamed from: d */
    public final int m167886d(String timeExpression, C41483k tto, Document doc) throws NumberFormatException {
        Node nodeItem;
        int i11;
        double d11;
        double d12;
        int i12;
        if (timeExpression.contains(Constants.COLON_SEPARATOR)) {
            String[] strArrSplit = timeExpression.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length == 3) {
                return (Integer.parseInt(strArrSplit[0]) * DateTimeConstants.MILLIS_PER_HOUR) + (Integer.parseInt(strArrSplit[1]) * 60000) + ((int) (Float.parseFloat(strArrSplit[2]) * 1000.0f));
            }
            if (strArrSplit.length != 4) {
                return 0;
            }
            Node nodeItem2 = doc.getElementsByTagName("ttp:frameRate").item(0);
            if (nodeItem2 != null) {
                try {
                    i12 = Integer.parseInt(nodeItem2.getNodeValue());
                } catch (NumberFormatException unused) {
                }
            } else {
                i12 = 25;
            }
            return (Integer.parseInt(strArrSplit[0]) * DateTimeConstants.MILLIS_PER_HOUR) + (Integer.parseInt(strArrSplit[1]) * 60000) + (Integer.parseInt(strArrSplit[2]) * 1000) + ((int) ((Float.parseFloat(strArrSplit[3]) * 1000.0f) / i12));
        }
        String strSubstring = timeExpression.substring(timeExpression.length() - 1);
        try {
            double d13 = Double.parseDouble(timeExpression.substring(0, timeExpression.length() - 1).replace(',', '.').trim());
            if (strSubstring.equalsIgnoreCase("h")) {
                d12 = 3600000.0d;
            } else {
                if (!strSubstring.equalsIgnoreCase(NBSSpanMetricUnit.Minute)) {
                    if (strSubstring.equalsIgnoreCase("s")) {
                        d11 = d13 * 1000.0d;
                    } else {
                        if (strSubstring.equalsIgnoreCase(NBSSpanMetricUnit.Millisecond)) {
                            return (int) d13;
                        }
                        if (strSubstring.equalsIgnoreCase(C39598f.f143720f)) {
                            Node nodeItem3 = doc.getElementsByTagName("ttp:frameRate").item(0);
                            if (nodeItem3 == null) {
                                return 0;
                            }
                            i11 = Integer.parseInt(nodeItem3.getNodeValue());
                        } else {
                            if (!strSubstring.equalsIgnoreCase("t") || (nodeItem = doc.getElementsByTagName("ttp:tickRate").item(0)) == null) {
                                return 0;
                            }
                            i11 = Integer.parseInt(nodeItem.getNodeValue());
                        }
                        d11 = (d13 * 1000.0d) / i11;
                    }
                    return (int) d11;
                }
                d12 = 60000.0d;
            }
            d11 = d13 * d12;
            return (int) d11;
        } catch (NumberFormatException unused2) {
            return 0;
        }
    }

    @Override // p1098xt.InterfaceC41482j
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public String[] mo167866b(C41483k tto) {
        String str;
        if (!tto.f150819m) {
            return null;
        }
        ArrayList arrayList = new ArrayList(tto.f150813g.size() + 30 + tto.f150815i.size());
        arrayList.add(0, "<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        arrayList.add(1, "<tt xml:lang=\"" + tto.f150812f + "\" xmlns=\"http://www.w3.org/ns/ttml\" xmlns:tts=\"http://www.w3.org/ns/ttml#styling\">");
        arrayList.add(2, "\t<head>");
        arrayList.add(3, "\t\t<metadata xmlns:ttm=\"http://www.w3.org/ns/ttml#metadata\">");
        String str2 = tto.f150807a;
        arrayList.add(4, "\t\t\t<ttm:title>" + ((str2 == null || str2.isEmpty()) ? tto.f150811e : tto.f150807a) + "</ttm:title>");
        String str3 = tto.f150809c;
        int i11 = 5;
        if (str3 != null && !str3.isEmpty()) {
            arrayList.add(5, "\t\t\t<ttm:copyright>" + tto.f150809c + "</ttm:copyright>");
            i11 = 6;
        }
        String str4 = tto.f150810d;
        String str5 = "Converted by the Online Subtitle Converter developed by J. David Requejo\n";
        if (str4 != null && !str4.isEmpty()) {
            str5 = "Converted by the Online Subtitle Converter developed by J. David Requejo\n\n Original file by: " + tto.f150810d + "\n";
        }
        String str6 = tto.f150808b;
        if (str6 != null && !str6.isEmpty()) {
            str5 = str5 + tto.f150808b + "\n";
        }
        arrayList.add(i11, "\t\t\t<ttm:desc>" + str5 + "\t\t\t</ttm:desc>");
        int i12 = i11 + 2;
        arrayList.add(i11 + 1, "\t\t</metadata>");
        int i13 = i11 + 3;
        arrayList.add(i12, "\t\t<styling>");
        for (C41480h c41480h : tto.f150813g.values()) {
            String str7 = "\t\t\t<style xml:id=\"" + c41480h.f150797a + "\"";
            if (c41480h.f150800d != null) {
                str7 = str7 + " tts:color=\"#" + c41480h.f150800d + "\"";
            }
            if (c41480h.f150801e != null) {
                str7 = str7 + " tts:backgroundColor=\"#" + c41480h.f150801e + "\"";
            }
            if (c41480h.f150798b != null) {
                str7 = str7 + " tts:fontFamily=\"" + c41480h.f150798b + "\"";
            }
            if (c41480h.f150799c != null) {
                str7 = str7 + " tts:fontSize=\"" + c41480h.f150799c + "\"";
            }
            if (c41480h.f150803g) {
                str7 = str7 + " tts:fontStyle=\"italic\"";
            }
            if (c41480h.f150804h) {
                str7 = str7 + " tts:fontWeight=\"bold\"";
            }
            String str8 = str7 + " tts:textAlign=\"";
            if (c41480h.f150802f.contains(StudyStatistics.LEFT)) {
                str = str8 + "left\"";
            } else if (c41480h.f150802f.contains(StudyStatistics.RIGHT)) {
                str = str8 + "rigth\"";
            } else {
                str = str8 + "center\"";
            }
            if (c41480h.f150805i) {
                str = str + " tts:textDecoration=\"underline\"";
            }
            arrayList.add(i13, str + " />");
            i13++;
        }
        arrayList.add(i13, "\t\t</styling>");
        arrayList.add(i13 + 1, "\t</head>");
        int i14 = i13 + 3;
        arrayList.add(i13 + 2, "\t<body>");
        int i15 = i13 + 4;
        arrayList.add(i14, "\t\t<div>");
        for (C41473a c41473a : tto.f150815i.values()) {
            String str9 = ("\t\t\t<p begin=\"" + c41473a.f150793c.m167890a("hh:mm:ss,ms").replace(',', '.') + "\"") + " end=\"" + c41473a.f150794d.m167890a("hh:mm:ss,ms").replace(',', '.') + "\"";
            if (c41473a.f150791a != null) {
                str9 = str9 + " style=\"" + c41473a.f150791a.f150797a + "\"";
            }
            arrayList.add(i15, str9 + " >" + c41473a.f150795e + "</p>\n");
            i15++;
        }
        arrayList.add(i15, "\t\t</div>");
        arrayList.add(i15 + 1, "\t</body>");
        arrayList.add(i15 + 2, "</tt>");
        arrayList.add(i15 + 3, "");
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i16 = 0; i16 < size; i16++) {
            strArr[i16] = (String) arrayList.get(i16);
        }
        return strArr;
    }
}
