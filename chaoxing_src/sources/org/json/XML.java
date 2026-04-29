package org.json;

import java.io.IOException;
import java.util.Iterator;
import kotlin.text.C36700v0;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class XML {
    public static final Character AMP = new Character(C36700v0.f136560d);
    public static final Character APOS = new Character('\'');
    public static final Character BANG = new Character('!');

    /* renamed from: EQ */
    public static final Character f141326EQ = new Character(C32947a.f126952h);

    /* renamed from: GT */
    public static final Character f141327GT = new Character(C36700v0.f136562f);

    /* renamed from: LT */
    public static final Character f141328LT = new Character(C36700v0.f136561e);
    public static final Character QUEST = new Character('?');
    public static final Character QUOT = new Character(C36700v0.f136558b);
    public static final Character SLASH = new Character('/');

    public static String toString(Object obj) throws JSONException {
        return toString(obj, null);
    }

    public static String escape(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\"') {
                stringBuffer.append("&quot;");
            } else if (cCharAt == '&') {
                stringBuffer.append("&amp;");
            } else if (cCharAt == '<') {
                stringBuffer.append("&lt;");
            } else if (cCharAt != '>') {
                stringBuffer.append(cCharAt);
            } else {
                stringBuffer.append("&gt;");
            }
        }
        return stringBuffer.toString();
    }

    public static JSONObject toJSONObject(String str) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        XMLTokener xMLTokener = new XMLTokener(str);
        while (xMLTokener.more() && xMLTokener.skipPast("<")) {
            parse(xMLTokener, jSONObject, null);
        }
        return jSONObject;
    }

    public static String toString(Object obj, String str) throws JSONException {
        StringBuffer stringBuffer = new StringBuffer();
        if (!(obj instanceof JSONObject)) {
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    stringBuffer.append(toString(jSONArray.opt(i11), str == null ? "array" : str));
                }
                return stringBuffer.toString();
            }
            String strEscape = obj == null ? "null" : escape(obj.toString());
            if (str == null) {
                return "\"" + strEscape + "\"";
            }
            if (strEscape.length() == 0) {
                return "<" + str + "/>";
            }
            return "<" + str + ">" + strEscape + "</" + str + ">";
        }
        if (str != null) {
            stringBuffer.append(C36700v0.f136561e);
            stringBuffer.append(str);
            stringBuffer.append(C36700v0.f136562f);
        }
        JSONObject jSONObject = (JSONObject) obj;
        Iterator itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            Object objOpt = jSONObject.opt(string);
            if (objOpt == null) {
                objOpt = "";
            }
            if (string.equals("content")) {
                if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) objOpt;
                    int length2 = jSONArray2.length();
                    for (int i12 = 0; i12 < length2; i12++) {
                        if (i12 > 0) {
                            stringBuffer.append('\n');
                        }
                        stringBuffer.append(escape(jSONArray2.get(i12).toString()));
                    }
                } else {
                    stringBuffer.append(escape(objOpt.toString()));
                }
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArray3 = (JSONArray) objOpt;
                int length3 = jSONArray3.length();
                for (int i13 = 0; i13 < length3; i13++) {
                    Object obj2 = jSONArray3.get(i13);
                    if (obj2 instanceof JSONArray) {
                        stringBuffer.append(C36700v0.f136561e);
                        stringBuffer.append(string);
                        stringBuffer.append(C36700v0.f136562f);
                        stringBuffer.append(toString(obj2));
                        stringBuffer.append("</");
                        stringBuffer.append(string);
                        stringBuffer.append(C36700v0.f136562f);
                    } else {
                        stringBuffer.append(toString(obj2, string));
                    }
                }
            } else if (objOpt.equals("")) {
                stringBuffer.append(C36700v0.f136561e);
                stringBuffer.append(string);
                stringBuffer.append("/>");
            } else {
                stringBuffer.append(toString(objOpt, string));
            }
        }
        if (str != null) {
            stringBuffer.append("</");
            stringBuffer.append(str);
            stringBuffer.append(C36700v0.f136562f);
        }
        return stringBuffer.toString();
    }

    public static void noSpace(String str) throws JSONException {
        int length = str.length();
        if (length != 0) {
            for (int i11 = 0; i11 < length; i11++) {
                if (Character.isWhitespace(str.charAt(i11))) {
                    throw new JSONException("'" + str + "' contains a space character.");
                }
            }
            return;
        }
        throw new JSONException("Empty string.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fb, code lost:
    
        r7 = r10.nextToken();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0101, code lost:
    
        if ((r7 instanceof java.lang.String) == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0114, code lost:
    
        throw r10.syntaxError("Missing value");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean parse(XMLTokener xMLTokener, JSONObject jSONObject, String str) throws JSONException, IOException {
        String str2;
        Object objNextToken;
        Object objNextToken2 = xMLTokener.nextToken();
        int i11 = 1;
        if (objNextToken2 == BANG) {
            char next = xMLTokener.next();
            if (next == '-') {
                if (xMLTokener.next() == '-') {
                    xMLTokener.skipPast("-->");
                    return false;
                }
                xMLTokener.back();
            } else if (next == '[') {
                if (xMLTokener.nextToken().equals("CDATA") && xMLTokener.next() == '[') {
                    String strNextCDATA = xMLTokener.nextCDATA();
                    if (strNextCDATA.length() > 0) {
                        jSONObject.accumulate("content", strNextCDATA);
                    }
                    return false;
                }
                throw xMLTokener.syntaxError("Expected 'CDATA['");
            }
            do {
                Object objNextMeta = xMLTokener.nextMeta();
                if (objNextMeta != null) {
                    if (objNextMeta == f141328LT) {
                        i11++;
                    } else if (objNextMeta == f141327GT) {
                        i11--;
                    }
                } else {
                    throw xMLTokener.syntaxError("Missing '>' after '<!'.");
                }
            } while (i11 > 0);
            return false;
        }
        if (objNextToken2 == QUEST) {
            xMLTokener.skipPast("?>");
            return false;
        }
        if (objNextToken2 == SLASH) {
            Object objNextToken3 = xMLTokener.nextToken();
            if (str != null) {
                if (objNextToken3.equals(str)) {
                    if (xMLTokener.nextToken() == f141327GT) {
                        return true;
                    }
                    throw xMLTokener.syntaxError("Misshaped close tag");
                }
                throw xMLTokener.syntaxError("Mismatched " + str + " and " + objNextToken3);
            }
            throw xMLTokener.syntaxError("Mismatched close tag" + objNextToken3);
        }
        if (!(objNextToken2 instanceof Character)) {
            String str3 = (String) objNextToken2;
            JSONObject jSONObject2 = new JSONObject();
            while (true) {
                Object objNextToken4 = null;
                while (true) {
                    if (objNextToken4 == null) {
                        objNextToken4 = xMLTokener.nextToken();
                    }
                    if (objNextToken4 instanceof String) {
                        str2 = (String) objNextToken4;
                        Object objNextToken5 = xMLTokener.nextToken();
                        if (objNextToken5 == f141326EQ) {
                            break;
                        }
                        jSONObject2.accumulate(str2, "");
                        objNextToken4 = objNextToken5;
                    } else {
                        if (objNextToken4 == SLASH) {
                            if (xMLTokener.nextToken() == f141327GT) {
                                jSONObject.accumulate(str3, jSONObject2);
                                return false;
                            }
                            throw xMLTokener.syntaxError("Misshaped tag");
                        }
                        if (objNextToken4 != f141327GT) {
                            throw xMLTokener.syntaxError("Misshaped tag");
                        }
                        while (true) {
                            Object objNextContent = xMLTokener.nextContent();
                            if (objNextContent == null) {
                                if (str3 == null) {
                                    return false;
                                }
                                throw xMLTokener.syntaxError("Unclosed tag " + str3);
                            }
                            if (objNextContent instanceof String) {
                                String str4 = (String) objNextContent;
                                if (str4.length() > 0) {
                                    jSONObject2.accumulate("content", JSONObject.stringToValue(str4));
                                }
                            } else if (objNextContent == f141328LT && parse(xMLTokener, jSONObject2, str3)) {
                                if (jSONObject2.length() == 0) {
                                    jSONObject.accumulate(str3, "");
                                } else if (jSONObject2.length() == 1 && jSONObject2.opt("content") != null) {
                                    jSONObject.accumulate(str3, jSONObject2.opt("content"));
                                } else {
                                    jSONObject.accumulate(str3, jSONObject2);
                                }
                                return false;
                            }
                        }
                    }
                }
                jSONObject2.accumulate(str2, JSONObject.stringToValue((String) objNextToken));
            }
        } else {
            throw xMLTokener.syntaxError("Misshaped tag");
        }
    }
}
