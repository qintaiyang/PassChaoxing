package org.jsoup.nodes;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;
import javax.annotation.Nullable;
import kotlin.text.C36700v0;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.CharacterReader;
import org.jsoup.parser.Parser;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Entities {

    @Nullable
    private static Document.OutputSettings DefaultOutput = null;
    static final int codepointRadix = 36;
    private static final int empty = -1;
    private static final String emptyName = "";
    private static final char[] codeDelims = {',', ';'};
    private static final HashMap<String, String> multipoints = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CoreCharset {
        ascii,
        utf,
        fallback;

        public static CoreCharset byName(String str) {
            return str.equals("US-ASCII") ? ascii : str.startsWith("UTF-") ? utf : fallback;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EscapeMode {
        xhtml(EntitiesData.xmlPoints, 4),
        base(EntitiesData.basePoints, 106),
        extended(EntitiesData.fullPoints, 2125);

        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        private int size() {
            return this.nameKeys.length;
        }

        public int codepointForName(String str) {
            int iBinarySearch = Arrays.binarySearch(this.nameKeys, str);
            if (iBinarySearch >= 0) {
                return this.codeVals[iBinarySearch];
            }
            return -1;
        }

        public String nameForCodepoint(int i11) {
            int iBinarySearch = Arrays.binarySearch(this.codeKeys, i11);
            if (iBinarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (iBinarySearch < strArr.length - 1) {
                int i12 = iBinarySearch + 1;
                if (this.codeKeys[i12] == i11) {
                    return strArr[i12];
                }
            }
            return strArr[iBinarySearch];
        }

        EscapeMode(String str, int i11) {
            Entities.load(this, str, i11);
        }
    }

    public static String escape(String str, Document.OutputSettings outputSettings) {
        if (str == null) {
            return "";
        }
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        try {
            escape(sbBorrowBuilder, str, outputSettings, false, false, false, false);
            return StringUtil.releaseBuilder(sbBorrowBuilder);
        } catch (IOException e11) {
            throw new SerializationException(e11);
        }
    }

    public static String unescape(String str) {
        return unescape(str, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.jsoup.nodes.Entities$1 */
    public static /* synthetic */ class C384351 {
        static final /* synthetic */ int[] $SwitchMap$org$jsoup$nodes$Entities$CoreCharset;

        static {
            int[] iArr = new int[CoreCharset.values().length];
            $SwitchMap$org$jsoup$nodes$Entities$CoreCharset = iArr;
            try {
                iArr[CoreCharset.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$jsoup$nodes$Entities$CoreCharset[CoreCharset.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static boolean canEncode(CoreCharset coreCharset, char c11, CharsetEncoder charsetEncoder) {
        int i11 = C384351.$SwitchMap$org$jsoup$nodes$Entities$CoreCharset[coreCharset.ordinal()];
        if (i11 == 1) {
            return c11 < 128;
        }
        if (i11 != 2) {
            return charsetEncoder.canEncode(c11);
        }
        return true;
    }

    public static int codepointsForName(String str, int[] iArr) {
        String str2 = multipoints.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int iCodepointForName = EscapeMode.extended.codepointForName(str);
        if (iCodepointForName == -1) {
            return 0;
        }
        iArr[0] = iCodepointForName;
        return 1;
    }

    public static String getByName(String str) {
        String str2 = multipoints.get(str);
        if (str2 != null) {
            return str2;
        }
        int iCodepointForName = EscapeMode.extended.codepointForName(str);
        return iCodepointForName != -1 ? new String(new int[]{iCodepointForName}, 0, 1) : "";
    }

    public static boolean isBaseNamedEntity(String str) {
        return EscapeMode.base.codepointForName(str) != -1;
    }

    public static boolean isNamedEntity(String str) {
        return EscapeMode.extended.codepointForName(str) != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void load(EscapeMode escapeMode, String str, int i11) {
        int i12;
        escapeMode.nameKeys = new String[i11];
        escapeMode.codeVals = new int[i11];
        escapeMode.codeKeys = new int[i11];
        escapeMode.nameVals = new String[i11];
        CharacterReader characterReader = new CharacterReader(str);
        int i13 = 0;
        while (!characterReader.isEmpty()) {
            try {
                String strConsumeTo = characterReader.consumeTo(C32947a.f126952h);
                characterReader.advance();
                int i14 = Integer.parseInt(characterReader.consumeToAny(codeDelims), 36);
                char cCurrent = characterReader.current();
                characterReader.advance();
                if (cCurrent == ',') {
                    i12 = Integer.parseInt(characterReader.consumeTo(';'), 36);
                    characterReader.advance();
                } else {
                    i12 = -1;
                }
                int i15 = Integer.parseInt(characterReader.consumeTo(C36700v0.f136560d), 36);
                characterReader.advance();
                escapeMode.nameKeys[i13] = strConsumeTo;
                escapeMode.codeVals[i13] = i14;
                escapeMode.codeKeys[i15] = i14;
                escapeMode.nameVals[i15] = strConsumeTo;
                if (i12 != -1) {
                    multipoints.put(strConsumeTo, new String(new int[]{i14, i12}, 0, 2));
                }
                i13++;
            } catch (Throwable th2) {
                characterReader.close();
                throw th2;
            }
        }
        Validate.isTrue(i13 == i11, "Unexpected count of entities loaded");
        characterReader.close();
    }

    public static String unescape(String str, boolean z11) {
        return Parser.unescapeEntities(str, z11);
    }

    private Entities() {
    }

    private static void appendEncoded(Appendable appendable, EscapeMode escapeMode, int i11) throws IOException {
        String strNameForCodepoint = escapeMode.nameForCodepoint(i11);
        if (!"".equals(strNameForCodepoint)) {
            appendable.append(C36700v0.f136560d).append(strNameForCodepoint).append(';');
        } else {
            appendable.append("&#x").append(Integer.toHexString(i11)).append(';');
        }
    }

    public static String escape(String str) {
        if (DefaultOutput == null) {
            DefaultOutput = new Document.OutputSettings();
        }
        return escape(str, DefaultOutput);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void escape(Appendable appendable, String str, Document.OutputSettings outputSettings, boolean z11, boolean z12, boolean z13, boolean z14) throws IOException {
        EscapeMode escapeMode = outputSettings.escapeMode();
        CharsetEncoder charsetEncoderEncoder = outputSettings.encoder();
        CoreCharset coreCharset = outputSettings.coreCharset;
        int length = str.length();
        int iCharCount = 0;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (z12) {
                if (!StringUtil.isWhitespace(iCodePointAt)) {
                    if (z15) {
                        appendable.append(C34207e.f129636e);
                        z15 = false;
                    }
                    z16 = true;
                    z17 = false;
                    if (iCodePointAt >= 65536) {
                    }
                } else if ((!z13 || z16) && !z17) {
                    if (z14) {
                        z15 = true;
                    } else {
                        appendable.append(C34207e.f129636e);
                        z17 = true;
                    }
                }
            } else if (iCodePointAt >= 65536) {
                char c11 = (char) iCodePointAt;
                if (c11 == '\t' || c11 == '\n' || c11 == '\r') {
                    appendable.append(c11);
                } else if (c11 != '\"') {
                    if (c11 == '&') {
                        appendable.append("&amp;");
                    } else if (c11 != '<') {
                        if (c11 != '>') {
                            if (c11 != 160) {
                                if (c11 >= ' ' && canEncode(coreCharset, c11, charsetEncoderEncoder)) {
                                    appendable.append(c11);
                                } else {
                                    appendEncoded(appendable, escapeMode, iCodePointAt);
                                }
                            } else if (escapeMode != EscapeMode.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (!z11) {
                            appendable.append("&gt;");
                        } else {
                            appendable.append(c11);
                        }
                    } else if (z11 && escapeMode != EscapeMode.xhtml && outputSettings.syntax() != Document.OutputSettings.Syntax.xml) {
                        appendable.append(c11);
                    } else {
                        appendable.append("&lt;");
                    }
                } else if (z11) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c11);
                }
            } else {
                String str2 = new String(Character.toChars(iCodePointAt));
                if (charsetEncoderEncoder.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    appendEncoded(appendable, escapeMode, iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }
}
