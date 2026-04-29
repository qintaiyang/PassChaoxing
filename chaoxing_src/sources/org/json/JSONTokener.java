package org.json;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JSONTokener {
    private int index;
    private char lastChar;
    private Reader reader;
    private boolean useLastChar;

    public JSONTokener(Reader reader) {
        this.reader = reader.markSupported() ? reader : new BufferedReader(reader);
        this.useLastChar = false;
        this.index = 0;
    }

    public char next() throws JSONException, IOException {
        if (this.useLastChar) {
            this.useLastChar = false;
            char c11 = this.lastChar;
            if (c11 != 0) {
                this.index++;
            }
            return c11;
        }
        try {
            int i11 = this.reader.read();
            if (i11 <= 0) {
                this.lastChar = (char) 0;
                return (char) 0;
            }
            this.index++;
            char c12 = (char) i11;
            this.lastChar = c12;
            return c12;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public String nextTo(char c11) throws JSONException, IOException {
        char next;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            next = next();
            if (next == c11 || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            stringBuffer.append(next);
        }
        if (next != 0) {
            back();
        }
        return stringBuffer.toString().trim();
    }

    public static int dehexchar(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'A' && c11 <= 'F') {
            return c11 - '7';
        }
        if (c11 < 'a' || c11 > 'f') {
            return -1;
        }
        return c11 - 'W';
    }

    public void back() throws JSONException {
        int i11;
        if (this.useLastChar || (i11 = this.index) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.index = i11 - 1;
        this.useLastChar = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0085, code lost:
    
        throw syntaxError("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String nextString(char c11) throws JSONException, IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            char next = next();
            if (next == 0 || next == '\n' || next == '\r') {
                break;
            }
            if (next == '\\') {
                char next2 = next();
                if (next2 == 'b') {
                    stringBuffer.append('\b');
                } else if (next2 == 'f') {
                    stringBuffer.append('\f');
                } else if (next2 == 'n') {
                    stringBuffer.append('\n');
                } else if (next2 == 'r') {
                    stringBuffer.append('\r');
                } else if (next2 == 'x') {
                    stringBuffer.append((char) Integer.parseInt(next(2), 16));
                } else if (next2 == 't') {
                    stringBuffer.append('\t');
                } else if (next2 != 'u') {
                    stringBuffer.append(next2);
                } else {
                    stringBuffer.append((char) Integer.parseInt(next(4), 16));
                }
            } else {
                if (next == c11) {
                    return stringBuffer.toString();
                }
                stringBuffer.append(next);
            }
        }
    }

    public char skipTo(char c11) throws JSONException, IOException {
        char next;
        try {
            int i11 = this.index;
            this.reader.mark(Integer.MAX_VALUE);
            do {
                next = next();
                if (next == 0) {
                    this.reader.reset();
                    this.index = i11;
                    return next;
                }
            } while (next != c11);
            back();
            return next;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public JSONException syntaxError(String str) {
        return new JSONException(str + toString());
    }

    public String toString() {
        return " at character " + this.index;
    }

    public boolean more() throws JSONException {
        if (next() == 0) {
            return false;
        }
        back();
        return true;
    }

    public char nextClean() throws JSONException {
        char next;
        do {
            next = next();
            if (next == 0) {
                break;
            }
        } while (next <= ' ');
        return next;
    }

    public Object nextValue() throws JSONException, IOException {
        char cNextClean = nextClean();
        if (cNextClean != '\"') {
            if (cNextClean != '[') {
                if (cNextClean != '{') {
                    if (cNextClean != '\'') {
                        if (cNextClean != '(') {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (cNextClean >= ' ' && ",:]}/\\\"[{;=#".indexOf(cNextClean) < 0) {
                                stringBuffer.append(cNextClean);
                                cNextClean = next();
                            }
                            back();
                            String strTrim = stringBuffer.toString().trim();
                            if (!strTrim.equals("")) {
                                return JSONObject.stringToValue(strTrim);
                            }
                            throw syntaxError("Missing value");
                        }
                    }
                } else {
                    back();
                    return new JSONObject(this);
                }
            }
            back();
            return new JSONArray(this);
        }
        return nextString(cNextClean);
    }

    public JSONTokener(String str) {
        this(new StringReader(str));
    }

    public String nextTo(String str) throws JSONException, IOException {
        char next;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            next = next();
            if (str.indexOf(next) >= 0 || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            stringBuffer.append(next);
        }
        if (next != 0) {
            back();
        }
        return stringBuffer.toString().trim();
    }

    public char next(char c11) throws JSONException, IOException {
        char next = next();
        if (next == c11) {
            return next;
        }
        throw syntaxError("Expected '" + c11 + "' and instead saw '" + next + "'");
    }

    public String next(int i11) throws JSONException, IOException {
        if (i11 == 0) {
            return "";
        }
        char[] cArr = new char[i11];
        int i12 = 0;
        if (this.useLastChar) {
            this.useLastChar = false;
            cArr[0] = this.lastChar;
            i12 = 1;
        }
        while (i12 < i11) {
            try {
                int i13 = this.reader.read(cArr, i12, i11 - i12);
                if (i13 == -1) {
                    break;
                }
                i12 += i13;
            } catch (IOException e11) {
                throw new JSONException(e11);
            }
        }
        this.index += i12;
        if (i12 >= i11) {
            this.lastChar = cArr[i11 - 1];
            return new String(cArr);
        }
        throw syntaxError("Substring bounds error");
    }
}
