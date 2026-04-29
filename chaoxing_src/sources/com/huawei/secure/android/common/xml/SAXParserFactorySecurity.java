package com.huawei.secure.android.common.xml;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SAXParserFactorySecurity {
    public static SAXParserFactory getInstance() throws SAXNotRecognizedException, SAXNotSupportedException, ParserConfigurationException, NullPointerException {
        SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/namespaces", true);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/namespace-prefixes", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/validation", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/string-interning", true);
        return sAXParserFactoryNewInstance;
    }
}
