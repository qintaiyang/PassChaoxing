package org.scilab.forge.jlatexmath;

import com.umeng.analytics.pro.C30777bt;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import v80.AbstractC40698a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class GlueSettingsParser {
    private static final String RESOURCE_NAME = "GlueSettings.xml";
    private Glue[] glueTypes;
    private Element root;
    private final Map<String, Integer> typeMappings = new HashMap();
    private final Map<String, Integer> glueTypeMappings = new HashMap();
    private final Map<String, Integer> styleMappings = new HashMap();

    public GlueSettingsParser() throws ResourceParseException {
        try {
            setTypeMappings();
            setStyleMappings();
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setIgnoringElementContentWhitespace(true);
            documentBuilderFactoryNewInstance.setIgnoringComments(true);
            this.root = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(AbstractC40698a.m165539b(RESOURCE_NAME)).getDocumentElement();
            parseGlueTypes();
        } catch (Exception e11) {
            throw new XMLResourceParseException(RESOURCE_NAME, e11);
        }
    }

    private static void checkMapping(Object obj, String str, String str2, String str3) throws ResourceParseException {
        if (obj != null) {
            return;
        }
        throw new XMLResourceParseException(RESOURCE_NAME, str, str2, "has an unknown value '" + str3 + "'!");
    }

    private Glue createGlue(Element element, String str) throws ResourceParseException {
        String[] strArr = {"space", "stretch", "shrink"};
        float[] fArr = new float[3];
        for (int i11 = 0; i11 < 3; i11++) {
            String attribute = null;
            try {
                attribute = element.getAttribute(strArr[i11]);
                fArr[i11] = (float) (!attribute.equals("") ? Double.parseDouble(attribute) : 0.0d);
            } catch (NumberFormatException unused) {
                throw new XMLResourceParseException(RESOURCE_NAME, "GlueType", strArr[i11], "has an invalid real value '" + attribute + "'!");
            }
        }
        return new Glue(fArr[0], fArr[1], fArr[2], str);
    }

    private void parseGlueTypes() throws ResourceParseException {
        int i11;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        Element element = (Element) this.root.getElementsByTagName("GlueTypes").item(0);
        int i13 = -1;
        if (element != null) {
            NodeList elementsByTagName = element.getElementsByTagName("GlueType");
            i11 = 0;
            for (int i14 = 0; i14 < elementsByTagName.getLength(); i14++) {
                Element element2 = (Element) elementsByTagName.item(i14);
                String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("name", element2);
                Glue glueCreateGlue = createGlue(element2, attrValueAndCheckIfNotNull);
                if (attrValueAndCheckIfNotNull.equalsIgnoreCase("default")) {
                    i13 = i11;
                }
                arrayList.add(glueCreateGlue);
                i11++;
            }
        } else {
            i11 = 0;
        }
        if (i13 < 0) {
            arrayList.add(new Glue(0.0f, 0.0f, 0.0f, "default"));
            i13 = i11;
        }
        Glue[] glueArr = (Glue[]) arrayList.toArray(new Glue[arrayList.size()]);
        this.glueTypes = glueArr;
        if (i13 > 0) {
            Glue glue = glueArr[i13];
            glueArr[i13] = glueArr[0];
            glueArr[0] = glue;
        }
        while (true) {
            Glue[] glueArr2 = this.glueTypes;
            if (i12 >= glueArr2.length) {
                return;
            }
            this.glueTypeMappings.put(glueArr2[i12].getName(), Integer.valueOf(i12));
            i12++;
        }
    }

    private void setStyleMappings() {
        this.styleMappings.put("display", 0);
        this.styleMappings.put("text", 1);
        this.styleMappings.put("script", 2);
        this.styleMappings.put("script_script", 3);
    }

    private void setTypeMappings() {
        this.typeMappings.put("ord", 0);
        this.typeMappings.put("op", 1);
        this.typeMappings.put("bin", 2);
        this.typeMappings.put("rel", 3);
        this.typeMappings.put("open", 4);
        this.typeMappings.put("close", 5);
        this.typeMappings.put("punct", 6);
        this.typeMappings.put(C30777bt.f117951aA, 7);
    }

    public int[][][] createGlueTable() throws ResourceParseException {
        int size = this.typeMappings.size();
        int[][][] iArr = (int[][][]) Array.newInstance((Class<?>) Integer.TYPE, size, size, this.styleMappings.size());
        Element element = (Element) this.root.getElementsByTagName("GlueTable").item(0);
        if (element != null) {
            NodeList elementsByTagName = element.getElementsByTagName("Glue");
            int i11 = 0;
            while (i11 < elementsByTagName.getLength()) {
                Element element2 = (Element) elementsByTagName.item(i11);
                String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("lefttype", element2);
                String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("righttype", element2);
                String attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("gluetype", element2);
                NodeList elementsByTagName2 = element2.getElementsByTagName("Style");
                int i12 = 0;
                while (i12 < elementsByTagName2.getLength()) {
                    String attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull("name", (Element) elementsByTagName2.item(i12));
                    int[][][] iArr2 = iArr;
                    Integer num = this.typeMappings.get(attrValueAndCheckIfNotNull);
                    NodeList nodeList = elementsByTagName;
                    Integer num2 = this.typeMappings.get(attrValueAndCheckIfNotNull2);
                    int i13 = i11;
                    Integer num3 = this.styleMappings.get(attrValueAndCheckIfNotNull4);
                    NodeList nodeList2 = elementsByTagName2;
                    Integer num4 = this.glueTypeMappings.get(attrValueAndCheckIfNotNull3);
                    checkMapping(num, "Glue", "lefttype", attrValueAndCheckIfNotNull);
                    checkMapping(num2, "Glue", "righttype", attrValueAndCheckIfNotNull2);
                    checkMapping(num4, "Glue", "gluetype", attrValueAndCheckIfNotNull3);
                    checkMapping(num3, "Style", "name", attrValueAndCheckIfNotNull4);
                    iArr2[num.intValue()][num2.intValue()][num3.intValue()] = num4.intValue();
                    i12++;
                    iArr = iArr2;
                    elementsByTagName = nodeList;
                    i11 = i13;
                    elementsByTagName2 = nodeList2;
                }
                i11++;
            }
        }
        return iArr;
    }

    public Glue[] getGlueTypes() {
        return this.glueTypes;
    }

    private static String getAttrValueAndCheckIfNotNull(String str, Element element) throws ResourceParseException {
        String attribute = element.getAttribute(str);
        if (!attribute.equals("")) {
            return attribute;
        }
        throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), str, null);
    }
}
