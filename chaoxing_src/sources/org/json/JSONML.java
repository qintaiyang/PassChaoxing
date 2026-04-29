package org.json;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.util.Iterator;
import kotlin.text.C36700v0;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JSONML {
    public static JSONArray toJSONArray(String str) throws JSONException {
        return toJSONArray(new XMLTokener(str));
    }

    public static JSONObject toJSONObject(XMLTokener xMLTokener) throws JSONException {
        return (JSONObject) parse(xMLTokener, false, null);
    }

    public static String toString(JSONArray jSONArray) throws JSONException {
        int i11;
        StringBuffer stringBuffer = new StringBuffer();
        String string = jSONArray.getString(0);
        XML.noSpace(string);
        String strEscape = XML.escape(string);
        stringBuffer.append(C36700v0.f136561e);
        stringBuffer.append(strEscape);
        Object objOpt = jSONArray.opt(1);
        if (objOpt instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) objOpt;
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string2 = itKeys.next().toString();
                XML.noSpace(string2);
                String strOptString = jSONObject.optString(string2);
                if (strOptString != null) {
                    stringBuffer.append(C34207e.f129636e);
                    stringBuffer.append(XML.escape(string2));
                    stringBuffer.append(C32947a.f126952h);
                    stringBuffer.append(C36700v0.f136558b);
                    stringBuffer.append(XML.escape(strOptString));
                    stringBuffer.append(C36700v0.f136558b);
                }
            }
            i11 = 2;
        } else {
            i11 = 1;
        }
        int length = jSONArray.length();
        if (i11 >= length) {
            stringBuffer.append('/');
            stringBuffer.append(C36700v0.f136562f);
        } else {
            stringBuffer.append(C36700v0.f136562f);
            do {
                Object obj = jSONArray.get(i11);
                i11++;
                if (obj != null) {
                    if (obj instanceof String) {
                        stringBuffer.append(XML.escape(obj.toString()));
                    } else if (obj instanceof JSONObject) {
                        stringBuffer.append(toString((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        stringBuffer.append(toString((JSONArray) obj));
                    }
                }
            } while (i11 < length);
            stringBuffer.append(C36700v0.f136561e);
            stringBuffer.append('/');
            stringBuffer.append(strEscape);
            stringBuffer.append(C36700v0.f136562f);
        }
        return stringBuffer.toString();
    }

    public static JSONArray toJSONArray(XMLTokener xMLTokener) throws JSONException {
        return (JSONArray) parse(xMLTokener, true, null);
    }

    public static JSONObject toJSONObject(String str) throws JSONException {
        return toJSONObject(new XMLTokener(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x017e, code lost:
    
        throw r9.syntaxError("Reserved attribute.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0187, code lost:
    
        r7 = r9.nextToken();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x018d, code lost:
    
        if ((r7 instanceof java.lang.String) == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01a1, code lost:
    
        throw r9.syntaxError("Missing value");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        throw r9.syntaxError("Expected 'CDATA['");
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x013e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x013f, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Object parse(XMLTokener xMLTokener, boolean z11, JSONArray jSONArray) throws JSONException, IOException {
        String str;
        Object objNextToken;
        loop0: while (true) {
            Object objNextContent = xMLTokener.nextContent();
            if (objNextContent == XML.f141328LT) {
                Object objNextToken2 = xMLTokener.nextToken();
                if (objNextToken2 instanceof Character) {
                    if (objNextToken2 == XML.SLASH) {
                        Object objNextToken3 = xMLTokener.nextToken();
                        if (objNextToken3 instanceof String) {
                            if (xMLTokener.nextToken() == XML.f141327GT) {
                                return objNextToken3;
                            }
                            throw xMLTokener.syntaxError("Misshaped close tag");
                        }
                        throw new JSONException("Expected a closing name instead of '" + objNextToken3 + "'.");
                    }
                    if (objNextToken2 == XML.BANG) {
                        char next = xMLTokener.next();
                        if (next == '-') {
                            if (xMLTokener.next() == '-') {
                                xMLTokener.skipPast("-->");
                            }
                            xMLTokener.back();
                        } else if (next == '[') {
                            if (!xMLTokener.nextToken().equals("CDATA") || xMLTokener.next() != '[') {
                                break;
                            }
                            if (jSONArray != null) {
                                jSONArray.put(xMLTokener.nextCDATA());
                            }
                        } else {
                            int i11 = 1;
                            do {
                                Object objNextMeta = xMLTokener.nextMeta();
                                if (objNextMeta != null) {
                                    if (objNextMeta == XML.f141328LT) {
                                        i11++;
                                    } else if (objNextMeta == XML.f141327GT) {
                                        i11--;
                                    }
                                } else {
                                    throw xMLTokener.syntaxError("Missing '>' after '<!'.");
                                }
                            } while (i11 > 0);
                        }
                    } else if (objNextToken2 == XML.QUEST) {
                        xMLTokener.skipPast("?>");
                    } else {
                        throw xMLTokener.syntaxError("Misshaped tag");
                    }
                } else if (objNextToken2 instanceof String) {
                    String str2 = (String) objNextToken2;
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    if (z11) {
                        jSONArray2.put(str2);
                        if (jSONArray != null) {
                            jSONArray.put(jSONArray2);
                        }
                    } else {
                        jSONObject.put("tagName", str2);
                        if (jSONArray != null) {
                            jSONArray.put(jSONObject);
                        }
                    }
                    while (true) {
                        Object objNextToken4 = null;
                        while (true) {
                            if (objNextToken4 == null) {
                                objNextToken4 = xMLTokener.nextToken();
                            }
                            if (objNextToken4 != null) {
                                if (!(objNextToken4 instanceof String)) {
                                    if (z11 && jSONObject.length() > 0) {
                                        jSONArray2.put(jSONObject);
                                    }
                                    if (objNextToken4 == XML.SLASH) {
                                        if (xMLTokener.nextToken() == XML.f141327GT) {
                                            if (jSONArray == null) {
                                                if (z11) {
                                                }
                                            }
                                        } else {
                                            throw xMLTokener.syntaxError("Misshaped tag");
                                        }
                                    } else if (objNextToken4 == XML.f141327GT) {
                                        String str3 = (String) parse(xMLTokener, z11, jSONArray2);
                                        if (str3 == null) {
                                            continue;
                                        } else if (str3.equals(str2)) {
                                            if (!z11 && jSONArray2.length() > 0) {
                                                jSONObject.put("childNodes", jSONArray2);
                                            }
                                            if (jSONArray == null) {
                                                if (z11) {
                                                }
                                            }
                                        } else {
                                            throw xMLTokener.syntaxError("Mismatched '" + str2 + "' and '" + str3 + "'");
                                        }
                                    } else {
                                        throw xMLTokener.syntaxError("Misshaped tag");
                                    }
                                } else {
                                    str = (String) objNextToken4;
                                    if (!z11 && (str == "tagName" || str == "childNode")) {
                                        break loop0;
                                    }
                                    Object objNextToken5 = xMLTokener.nextToken();
                                    if (objNextToken5 == XML.f141326EQ) {
                                        break;
                                    }
                                    jSONObject.accumulate(str, "");
                                    objNextToken4 = objNextToken5;
                                }
                            } else {
                                throw xMLTokener.syntaxError("Misshaped tag");
                            }
                        }
                        jSONObject.accumulate(str, JSONObject.stringToValue((String) objNextToken));
                    }
                } else {
                    throw xMLTokener.syntaxError("Bad tagName '" + objNextToken2 + "'.");
                }
            } else if (jSONArray != null) {
                if (objNextContent instanceof String) {
                    objNextContent = JSONObject.stringToValue((String) objNextContent);
                }
                jSONArray.put(objNextContent);
            }
        }
    }

    public static String toString(JSONObject jSONObject) throws JSONException {
        StringBuffer stringBuffer = new StringBuffer();
        String strOptString = jSONObject.optString("tagName");
        if (strOptString == null) {
            return XML.escape(jSONObject.toString());
        }
        XML.noSpace(strOptString);
        String strEscape = XML.escape(strOptString);
        stringBuffer.append(C36700v0.f136561e);
        stringBuffer.append(strEscape);
        Iterator itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            if (!string.equals("tagName") && !string.equals("childNodes")) {
                XML.noSpace(string);
                String strOptString2 = jSONObject.optString(string);
                if (strOptString2 != null) {
                    stringBuffer.append(C34207e.f129636e);
                    stringBuffer.append(XML.escape(string));
                    stringBuffer.append(C32947a.f126952h);
                    stringBuffer.append(C36700v0.f136558b);
                    stringBuffer.append(XML.escape(strOptString2));
                    stringBuffer.append(C36700v0.f136558b);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childNodes");
        if (jSONArrayOptJSONArray == null) {
            stringBuffer.append('/');
            stringBuffer.append(C36700v0.f136562f);
        } else {
            stringBuffer.append(C36700v0.f136562f);
            int length = jSONArrayOptJSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                Object obj = jSONArrayOptJSONArray.get(i11);
                if (obj != null) {
                    if (obj instanceof String) {
                        stringBuffer.append(XML.escape(obj.toString()));
                    } else if (obj instanceof JSONObject) {
                        stringBuffer.append(toString((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        stringBuffer.append(toString((JSONArray) obj));
                    }
                }
            }
            stringBuffer.append(C36700v0.f136561e);
            stringBuffer.append('/');
            stringBuffer.append(strEscape);
            stringBuffer.append(C36700v0.f136562f);
        }
        return stringBuffer.toString();
    }
}
