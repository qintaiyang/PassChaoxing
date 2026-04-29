package org.json;

import java.io.IOException;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class XMLTokener extends JSONTokener {
    public static final HashMap entity;

    static {
        HashMap map = new HashMap(8);
        entity = map;
        map.put("amp", XML.AMP);
        map.put("apos", XML.APOS);
        map.put("gt", XML.f141327GT);
        map.put("lt", XML.f141328LT);
        map.put("quot", XML.QUOT);
    }

    public String nextCDATA() throws JSONException, IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            char next = next();
            if (next == 0) {
                throw syntaxError("Unclosed CDATA");
            }
            stringBuffer.append(next);
            int length = stringBuffer.length();
            int i11 = length - 3;
            if (i11 >= 0 && stringBuffer.charAt(i11) == ']' && stringBuffer.charAt(length - 2) == ']' && stringBuffer.charAt(length - 1) == '>') {
                stringBuffer.setLength(i11);
                return stringBuffer.toString();
            }
        }
    }

    public Object nextEntity(char c11) throws JSONException, IOException {
        char next;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            next = next();
            if (!Character.isLetterOrDigit(next) && next != '#') {
                break;
            }
            stringBuffer.append(Character.toLowerCase(next));
        }
        if (next != ';') {
            throw syntaxError("Missing ';' in XML entity: &" + ((Object) stringBuffer));
        }
        String string = stringBuffer.toString();
        Object obj = entity.get(string);
        if (obj != null) {
            return obj;
        }
        return c11 + string + ";";
    }

    public XMLTokener(String str) {
        super(str);
    }

    public Object nextContent() throws JSONException, IOException {
        char next;
        do {
            next = next();
        } while (Character.isWhitespace(next));
        if (next == 0) {
            return null;
        }
        if (next == '<') {
            return XML.f141328LT;
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (next != '<' && next != 0) {
            if (next == '&') {
                stringBuffer.append(nextEntity(next));
            } else {
                stringBuffer.append(next);
            }
            next = next();
        }
        back();
        return stringBuffer.toString().trim();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003a, code lost:
    
        back();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003f, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object nextMeta() throws JSONException, IOException {
        char next;
        char next2;
        do {
            next = next();
        } while (Character.isWhitespace(next));
        if (next != 0) {
            if (next != '\'') {
                if (next != '/') {
                    if (next != '!') {
                        if (next != '\"') {
                            switch (next) {
                                case '<':
                                    return XML.f141328LT;
                                case '=':
                                    return XML.f141326EQ;
                                case '>':
                                    return XML.f141327GT;
                                case '?':
                                    return XML.QUEST;
                            }
                            while (true) {
                                char next3 = next();
                                if (Character.isWhitespace(next3)) {
                                    return Boolean.TRUE;
                                }
                                if (next3 != 0 && next3 != '\'' && next3 != '/' && next3 != '!' && next3 != '\"') {
                                    switch (next3) {
                                    }
                                }
                            }
                        }
                    } else {
                        return XML.BANG;
                    }
                } else {
                    return XML.SLASH;
                }
            }
            do {
                next2 = next();
                if (next2 == 0) {
                    throw syntaxError("Unterminated string");
                }
            } while (next2 != next);
            return Boolean.TRUE;
        }
        throw syntaxError("Misshaped meta tag");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
    
        back();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0053, code lost:
    
        return r5.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object nextToken() throws JSONException, IOException {
        char next;
        do {
            next = next();
        } while (Character.isWhitespace(next));
        if (next != 0) {
            if (next != '\'') {
                if (next != '/') {
                    if (next != '!') {
                        if (next != '\"') {
                            switch (next) {
                                case '<':
                                    throw syntaxError("Misplaced '<'");
                                case '=':
                                    return XML.f141326EQ;
                                case '>':
                                    return XML.f141327GT;
                                case '?':
                                    return XML.QUEST;
                                default:
                                    StringBuffer stringBuffer = new StringBuffer();
                                    while (true) {
                                        stringBuffer.append(next);
                                        next = next();
                                        if (Character.isWhitespace(next)) {
                                            return stringBuffer.toString();
                                        }
                                        if (next != 0) {
                                            if (next != '\'') {
                                                if (next == '/' || next == '[' || next == ']' || next == '!') {
                                                    break;
                                                } else if (next != '\"') {
                                                    switch (next) {
                                                    }
                                                }
                                            }
                                        } else {
                                            return stringBuffer.toString();
                                        }
                                    }
                                    throw syntaxError("Bad character in a name");
                            }
                        }
                    } else {
                        return XML.BANG;
                    }
                } else {
                    return XML.SLASH;
                }
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            while (true) {
                char next2 = next();
                if (next2 != 0) {
                    if (next2 == next) {
                        return stringBuffer2.toString();
                    }
                    if (next2 == '&') {
                        stringBuffer2.append(nextEntity(next2));
                    } else {
                        stringBuffer2.append(next2);
                    }
                } else {
                    throw syntaxError("Unterminated string");
                }
            }
        } else {
            throw syntaxError("Misshaped element");
        }
    }

    public boolean skipPast(String str) throws JSONException, IOException {
        int length = str.length();
        char[] cArr = new char[length];
        for (int i11 = 0; i11 < length; i11++) {
            char next = next();
            if (next == 0) {
                return false;
            }
            cArr[i11] = next;
        }
        int i12 = 0;
        while (true) {
            int i13 = i12;
            for (int i14 = 0; i14 < length; i14++) {
                if (cArr[i13] != str.charAt(i14)) {
                    char next2 = next();
                    if (next2 == 0) {
                        return false;
                    }
                    cArr[i12] = next2;
                    i12++;
                    if (i12 >= length) {
                        i12 -= length;
                    }
                } else {
                    i13++;
                    if (i13 >= length) {
                        i13 -= length;
                    }
                }
            }
            return true;
        }
    }
}
