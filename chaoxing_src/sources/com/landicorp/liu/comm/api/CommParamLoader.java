package com.landicorp.liu.comm.api;

import android.os.Build;
import android.util.Xml;
import com.landicorp.robert.comm.control.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CommParamLoader<T> {
    protected static final String ATTR_BOOTLOADER_STRING = "bootloader";
    protected static final String ATTR_BRAND_STRING = "brand";
    protected static final String ATTR_CLASS_STRING = "class";
    protected static final String ATTR_DEVICE_STRING = "device";
    protected static final String ATTR_HARDWARE_STRING = "hardware";
    protected static final String ATTR_ID_STRING = "id";
    protected static final String ATTR_MANUFACTURER_STRING = "manufacturer";
    protected static final String ATTR_MODEL_STRING = "model";
    protected static final String ATTR_PRODUCT_STRING = "product";
    protected static final String ATTR_SDK_STRING = "sdk";
    protected static final String ATTR_TYPE_STRING = "type";
    private static final String LOG_FILENAME = "I-CommParamLoader.txt";
    protected static final String PREFIX_METHOD_GET_STRING = "XCP_get";
    protected static final String PREFIX_METHOD_SET_STRING = "XCP_set";
    protected static final String TAG_AUDIO_STRING = "audio";
    protected static final String TAG_PARAMS_STRING = "params";
    protected static final String TAG_PHONE_STRING = "phone";
    private static final String TYPE_FLOAT = "float";
    private static final String TYPE_INT = "int";
    private static final String TYPE_SHORT = "short";
    protected static final String VAL_UNKNOWN_STRING = "unknown";
    private String mCommName;
    private String mManufacturer = Build.MANUFACTURER;
    private String mModel = Build.MODEL;
    private String mBrand = Build.BRAND;
    private String mSDK = Build.VERSION.SDK;
    private String mBootloader = Build.BOOTLOADER;
    private String mDevice = Build.DEVICE;
    private String mHardware = Build.HARDWARE;
    private String mProduct = Build.PRODUCT;
    private String mID = Build.ID;

    public T LoadFromFileSystem(String str) throws XmlPullParserException, IOException {
        FileInputStream fileInputStream;
        T xMLStream = null;
        if (str != null) {
            try {
                fileInputStream = new FileInputStream(new File(str));
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
                fileInputStream = null;
            }
            if (fileInputStream != null) {
                xMLStream = parseXMLStream(fileInputStream, this.mManufacturer, this.mModel);
                try {
                    fileInputStream.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        }
        return xMLStream;
    }

    private void loadParams(XmlPullParser xmlPullParser, T t11) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String name;
        if (t11 == null || xmlPullParser == null || xmlPullParser.getEventType() != 2 || (name = xmlPullParser.getName()) == null || !name.equals("phone")) {
            return;
        }
        int next = xmlPullParser.next();
        while (next != 1) {
            if (next == 2) {
                setParams(t11, xmlPullParser.getAttributeValue(null, "type"), xmlPullParser.getName(), xmlPullParser.nextText());
            } else if (next == 3 && xmlPullParser.getName().equals("phone")) {
                return;
            }
            next = xmlPullParser.next();
        }
    }

    private boolean saveParams(XmlSerializer xmlSerializer, T t11) throws IllegalStateException, SecurityException, IOException, IllegalArgumentException {
        try {
            for (Method method : t11.getClass().getMethods()) {
                String name = method.getName();
                if (name.length() > 7 && method.getParameterTypes().length == 0 && method.getReturnType().isPrimitive() && name.substring(0, 7).equals(PREFIX_METHOD_GET_STRING)) {
                    Class<?> returnType = method.getReturnType();
                    String strSubstring = method.getName().substring(7);
                    if (returnType == Integer.TYPE) {
                        xmlSerializer.startTag(null, strSubstring);
                        xmlSerializer.attribute(null, "type", TYPE_INT);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(method.invoke(t11, null));
                        xmlSerializer.text(sb2.toString());
                        xmlSerializer.endTag(null, strSubstring);
                    } else if (returnType == Short.TYPE) {
                        xmlSerializer.startTag(null, strSubstring);
                        xmlSerializer.attribute(null, "type", TYPE_SHORT);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(method.invoke(t11, null));
                        xmlSerializer.text(sb3.toString());
                        xmlSerializer.endTag(null, strSubstring);
                    } else if (returnType == Float.TYPE) {
                        xmlSerializer.startTag(null, strSubstring);
                        xmlSerializer.attribute(null, "type", "float");
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(method.invoke(t11, null));
                        xmlSerializer.text(sb4.toString());
                        xmlSerializer.endTag(null, strSubstring);
                    } else {
                        Logger.shareInstance().writeLog(LOG_FILENAME, "saveParams method return type unknow :" + returnType);
                    }
                }
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            Logger.shareInstance().writeLog(LOG_FILENAME, "saveParams exception:" + e11.getMessage());
            return false;
        }
    }

    private void setParams(Object obj, String str, String str2, String str3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (TYPE_INT.equals(str)) {
                obj.getClass().getMethod(PREFIX_METHOD_SET_STRING + str2, Integer.TYPE).invoke(obj, Integer.valueOf(Integer.parseInt(str3)));
                return;
            }
            if (TYPE_SHORT.equals(str)) {
                obj.getClass().getMethod(PREFIX_METHOD_SET_STRING + str2, Short.TYPE).invoke(obj, Short.valueOf(Short.parseShort(str3)));
                return;
            }
            if ("float".equals(str)) {
                obj.getClass().getMethod(PREFIX_METHOD_SET_STRING + str2, Float.TYPE).invoke(obj, Float.valueOf(Float.parseFloat(str3)));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            Logger.shareInstance().writeLog(LOG_FILENAME, "setParams exception:" + e11.getMessage());
        }
    }

    public T LoadFromResource(String str) throws XmlPullParserException, IOException {
        InputStream resourceAsStream;
        if (str == null || (resourceAsStream = CommParamLoader.class.getClassLoader().getResourceAsStream(str)) == null) {
            return null;
        }
        T xMLStream = parseXMLStream(resourceAsStream, this.mManufacturer, this.mModel);
        try {
            resourceAsStream.close();
            return xMLStream;
        } catch (IOException e11) {
            e11.printStackTrace();
            return xMLStream;
        }
    }

    public boolean SaveToFileSystem(String str, T t11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        FileOutputStream fileOutputStream;
        if (str == null) {
            return false;
        }
        try {
            fileOutputStream = new FileOutputStream(new File(str));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            fileOutputStream = null;
        }
        if (fileOutputStream == null) {
            return false;
        }
        boolean zBuildXMLStream = buildXMLStream(fileOutputStream, t11, this.mManufacturer, this.mModel);
        try {
            fileOutputStream.close();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
        return zBuildXMLStream;
    }

    public boolean buildXMLStream(OutputStream outputStream, T t11, String str, String str2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        try {
            xmlSerializerNewSerializer.setOutput(outputStream, "UTF-8");
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            xmlSerializerNewSerializer.startTag(null, "params");
            xmlSerializerNewSerializer.startTag(null, this.mCommName);
            xmlSerializerNewSerializer.attribute(null, "class", t11.getClass().getName());
            xmlSerializerNewSerializer.startTag(null, "phone");
            xmlSerializerNewSerializer.attribute(null, ATTR_MANUFACTURER_STRING, str);
            xmlSerializerNewSerializer.attribute(null, "model", str2);
            xmlSerializerNewSerializer.attribute(null, "brand", this.mBrand);
            xmlSerializerNewSerializer.attribute(null, ATTR_BOOTLOADER_STRING, this.mBootloader);
            xmlSerializerNewSerializer.attribute(null, "device", this.mDevice);
            xmlSerializerNewSerializer.attribute(null, ATTR_HARDWARE_STRING, this.mHardware);
            xmlSerializerNewSerializer.attribute(null, "id", this.mID);
            xmlSerializerNewSerializer.attribute(null, ATTR_PRODUCT_STRING, this.mProduct);
            xmlSerializerNewSerializer.attribute(null, "sdk", this.mSDK);
            saveParams(xmlSerializerNewSerializer, t11);
            xmlSerializerNewSerializer.endTag(null, "phone");
            xmlSerializerNewSerializer.endTag(null, this.mCommName);
            xmlSerializerNewSerializer.endTag(null, "params");
            xmlSerializerNewSerializer.endDocument();
            xmlSerializerNewSerializer.flush();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            Logger.shareInstance().writeLog(LOG_FILENAME, "buildXMLStream : IOException " + e11.getMessage());
            return true;
        } catch (IllegalArgumentException e12) {
            e12.printStackTrace();
            Logger.shareInstance().writeLog(LOG_FILENAME, "buildXMLStream : IllegalArgumentException " + e12.getMessage());
            return true;
        } catch (IllegalStateException e13) {
            e13.printStackTrace();
            Logger.shareInstance().writeLog(LOG_FILENAME, "buildXMLStream : IllegalStateException " + e13.getMessage());
            return true;
        }
    }

    public T parseXMLStream(InputStream inputStream, String str, String str2) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        T t11 = null;
        try {
            xmlPullParserNewPullParser.setInput(inputStream, "utf-8");
            T tExtracted = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType != 2) {
                    if (eventType != 3) {
                        continue;
                    } else {
                        try {
                            if (xmlPullParserNewPullParser.getName().equals(this.mCommName)) {
                                break;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            t11 = tExtracted;
                            e.printStackTrace();
                            Logger.shareInstance().writeLog(LOG_FILENAME, "parseXMLStream IOException : " + e.getMessage());
                            return t11;
                        } catch (XmlPullParserException e12) {
                            e = e12;
                            t11 = tExtracted;
                            e.printStackTrace();
                            Logger.shareInstance().writeLog(LOG_FILENAME, "parseXMLStream XmlPullParserException : " + e.getMessage());
                            return t11;
                        } catch (Exception e13) {
                            e = e13;
                            t11 = tExtracted;
                            e.printStackTrace();
                            Logger.shareInstance().writeLog(LOG_FILENAME, "parseXMLStream exception : " + e.getMessage());
                            return t11;
                        }
                    }
                } else {
                    String name = xmlPullParserNewPullParser.getName();
                    if (name.equals(this.mCommName)) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "class");
                        try {
                            tExtracted = extracted(Class.forName(attributeValue));
                        } catch (Exception e14) {
                            e14.printStackTrace();
                            Logger.shareInstance().writeLog(LOG_FILENAME, "parseXMLStream : Class.forName(" + attributeValue + ") Exception = " + e14.getMessage());
                        }
                    } else if (name.equals("phone")) {
                        String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, ATTR_MANUFACTURER_STRING);
                        if (str2.equalsIgnoreCase(xmlPullParserNewPullParser.getAttributeValue(null, "model")) && (attributeValue2 == null || str == null || attributeValue2.equalsIgnoreCase(str))) {
                            loadParams(xmlPullParserNewPullParser, tExtracted);
                            return tExtracted;
                        }
                    } else {
                        continue;
                    }
                }
            }
            return tExtracted;
        } catch (IOException e15) {
            e = e15;
        } catch (XmlPullParserException e16) {
            e = e16;
        } catch (Exception e17) {
            e = e17;
        }
    }

    public CommParamLoader(String str) {
        this.mCommName = null;
        this.mCommName = str;
        if (str != null) {
            return;
        }
        throw new IllegalArgumentException("CommParamLoader : Invalid Arguments,commName = " + str);
    }

    private T extracted(Class<?> cls) throws IllegalAccessException, InstantiationException {
        return (T) cls.newInstance();
    }
}
