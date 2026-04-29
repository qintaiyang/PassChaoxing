package org.scilab.forge.jlatexmath;

import com.chaoxing.fanya.common.model.StudyStatistics;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.lang.Character;
import java.util.HashSet;
import java.util.Set;
import org.android.spdy.SpdyProtocol;
import org.scilab.forge.jlatexmath.TeXFormula;
import p774n2.C37850f;
import w80.C41157c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TeXParser {
    private static final char BACKPRIME = 8245;
    private static final char DEGRE = 176;
    private static final char DOLLAR = '$';
    private static final char DQUOTE = '\"';
    private static final char ESCAPE = '\\';
    private static final char L_BRACK = '[';
    private static final char L_GROUP = '{';
    private static final char PERCENT = '%';
    private static final char PRIME = '\'';
    private static final char R_BRACK = ']';
    private static final char R_GROUP = '}';
    private static final char SUBEIGHT = 8328;
    private static final char SUBEQUAL = 8332;
    private static final char SUBFIVE = 8325;
    private static final char SUBFOUR = 8324;
    private static final char SUBLPAR = 8333;
    private static final char SUBMINUS = 8331;
    private static final char SUBNINE = 8329;
    private static final char SUBONE = 8321;
    private static final char SUBPLUS = 8330;
    private static final char SUBRPAR = 8334;
    private static final char SUBSEVEN = 8327;
    private static final char SUBSIX = 8326;
    private static final char SUBTHREE = 8323;
    private static final char SUBTWO = 8322;
    private static final char SUBZERO = 8320;
    private static final char SUB_SCRIPT = '_';
    private static final char SUPEIGHT = 8312;
    private static final char SUPEQUAL = 8316;
    private static final char SUPER_SCRIPT = '^';
    private static final char SUPFIVE = 8309;
    private static final char SUPFOUR = 8308;
    private static final char SUPLPAR = 8317;
    private static final char SUPMINUS = 8315;
    private static final char SUPN = 8319;
    private static final char SUPNINE = 8313;
    private static final char SUPONE = 185;
    private static final char SUPPLUS = 8314;
    private static final char SUPRPAR = 8318;
    private static final char SUPSEVEN = 8311;
    private static final char SUPSIX = 8310;
    private static final char SUPTHREE = 179;
    private static final char SUPTWO = 178;
    private static final char SUPZERO = 8304;
    protected static boolean isLoading;
    private static final Set<String> unparsedContents;
    private boolean arrayMode;
    private int atIsLetter;
    private int col;
    TeXFormula formula;
    private int group;
    private boolean ignoreWhiteSpace;
    private boolean insertion;
    private boolean isPartial;
    private int len;
    private int line;
    private StringBuffer parseString;
    private int pos;
    private int spos;

    public TeXParser(String str, TeXFormula teXFormula) {
        this(str, teXFormula, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0576  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void firstpass() throws ParseException {
        int i11;
        char cCharAt;
        if (this.len == 0) {
            return;
        }
        while (true) {
            int i12 = this.pos;
            if (i12 >= this.len) {
                this.pos = 0;
                this.len = this.parseString.length();
                return;
            }
            char cCharAt2 = this.parseString.charAt(i12);
            if (cCharAt2 == '%') {
                int i13 = this.pos;
                this.pos = i13 + 1;
                do {
                    int i14 = this.pos;
                    if (i14 < this.len) {
                        StringBuffer stringBuffer = this.parseString;
                        this.pos = i14 + 1;
                        cCharAt = stringBuffer.charAt(i14);
                        if (cCharAt != '\r') {
                        }
                    }
                    i11 = this.pos;
                    if (i11 < this.len) {
                        this.pos = i11 - 1;
                    }
                    this.parseString.replace(i13, this.pos, "");
                    this.len = this.parseString.length();
                    this.pos = i13;
                } while (cCharAt != '\n');
                i11 = this.pos;
                if (i11 < this.len) {
                }
                this.parseString.replace(i13, this.pos, "");
                this.len = this.parseString.length();
                this.pos = i13;
            } else if (cCharAt2 == '\\') {
                int length = this.pos;
                String command = getCommand();
                if ("newcommand".equals(command) || "renewcommand".equals(command)) {
                    try {
                        MacroInfo.Commands.get(command).invoke(this, getOptsArgs(2, 2));
                    } catch (ParseException e11) {
                        if (!this.isPartial) {
                            throw e11;
                        }
                    }
                    this.parseString.delete(length, this.pos);
                    this.len = this.parseString.length();
                    this.pos = length;
                } else if (NewCommandMacro.isMacro(command)) {
                    MacroInfo macroInfo = MacroInfo.Commands.get(command);
                    String[] optsArgs = getOptsArgs(macroInfo.nbArgs, macroInfo.hasOptions ? 1 : 0);
                    optsArgs[0] = command;
                    try {
                        this.parseString.replace(length, this.pos, (String) macroInfo.invoke(this, optsArgs));
                    } catch (ParseException e12) {
                        if (!this.isPartial) {
                            throw e12;
                        }
                        length += command.length() + 1;
                    }
                    this.len = this.parseString.length();
                    this.pos = length;
                } else if ("begin".equals(command)) {
                    String[] optsArgs2 = getOptsArgs(1, 0);
                    MacroInfo macroInfo2 = MacroInfo.Commands.get(optsArgs2[1] + "@env");
                    if (macroInfo2 != null) {
                        try {
                            String[] optsArgs3 = getOptsArgs(macroInfo2.nbArgs - 1, 0);
                            String group = getGroup("\\begin{" + optsArgs2[1] + C37850f.f139769d, "\\end{" + optsArgs2[1] + C37850f.f139769d);
                            String str = "{\\makeatletter \\" + optsArgs2[1] + "@env";
                            for (int i15 = 1; i15 <= macroInfo2.nbArgs - 1; i15++) {
                                str = str + "{" + optsArgs3[i15] + C37850f.f139769d;
                            }
                            this.parseString.replace(length, this.pos, str + "{" + group + "}\\makeatother}");
                            this.len = this.parseString.length();
                            this.pos = length;
                        } catch (ParseException e13) {
                            if (!this.isPartial) {
                                throw e13;
                            }
                        }
                    } else if (!this.isPartial) {
                        throw new ParseException("Unknown environment: " + optsArgs2[1] + " at position " + getLine() + Constants.COLON_SEPARATOR + getCol());
                    }
                } else if ("makeatletter".equals(command)) {
                    this.atIsLetter++;
                } else if ("makeatother".equals(command)) {
                    this.atIsLetter--;
                } else if (unparsedContents.contains(command)) {
                    getOptsArgs(1, 0);
                }
            } else if (cCharAt2 == 176) {
                StringBuffer stringBuffer2 = this.parseString;
                int i16 = this.pos;
                stringBuffer2.replace(i16, i16 + 1, "^{\\circ}");
                this.len = this.parseString.length();
                this.pos++;
            } else if (cCharAt2 == 185) {
                StringBuffer stringBuffer3 = this.parseString;
                int i17 = this.pos;
                stringBuffer3.replace(i17, i17 + 1, "\\jlatexmathcumsup{1}");
                this.len = this.parseString.length();
                this.pos++;
            } else if (cCharAt2 == 8304) {
                StringBuffer stringBuffer4 = this.parseString;
                int i18 = this.pos;
                stringBuffer4.replace(i18, i18 + 1, "\\jlatexmathcumsup{0}");
                this.len = this.parseString.length();
                this.pos++;
            } else if (cCharAt2 == 178) {
                StringBuffer stringBuffer5 = this.parseString;
                int i19 = this.pos;
                stringBuffer5.replace(i19, i19 + 1, "\\jlatexmathcumsup{2}");
                this.len = this.parseString.length();
                this.pos++;
            } else if (cCharAt2 != 179) {
                switch (cCharAt2) {
                    case 8308:
                        StringBuffer stringBuffer6 = this.parseString;
                        int i21 = this.pos;
                        stringBuffer6.replace(i21, i21 + 1, "\\jlatexmathcumsup{4}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8309:
                        StringBuffer stringBuffer7 = this.parseString;
                        int i22 = this.pos;
                        stringBuffer7.replace(i22, i22 + 1, "\\jlatexmathcumsup{5}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8310:
                        StringBuffer stringBuffer8 = this.parseString;
                        int i23 = this.pos;
                        stringBuffer8.replace(i23, i23 + 1, "\\jlatexmathcumsup{6}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8311:
                        StringBuffer stringBuffer9 = this.parseString;
                        int i24 = this.pos;
                        stringBuffer9.replace(i24, i24 + 1, "\\jlatexmathcumsup{7}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8312:
                        StringBuffer stringBuffer10 = this.parseString;
                        int i25 = this.pos;
                        stringBuffer10.replace(i25, i25 + 1, "\\jlatexmathcumsup{8}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8313:
                        StringBuffer stringBuffer11 = this.parseString;
                        int i26 = this.pos;
                        stringBuffer11.replace(i26, i26 + 1, "\\jlatexmathcumsup{9}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8314:
                        StringBuffer stringBuffer12 = this.parseString;
                        int i27 = this.pos;
                        stringBuffer12.replace(i27, i27 + 1, "\\jlatexmathcumsup{+}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8315:
                        StringBuffer stringBuffer13 = this.parseString;
                        int i28 = this.pos;
                        stringBuffer13.replace(i28, i28 + 1, "\\jlatexmathcumsup{-}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8316:
                        StringBuffer stringBuffer14 = this.parseString;
                        int i29 = this.pos;
                        stringBuffer14.replace(i29, i29 + 1, "\\jlatexmathcumsup{=}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8317:
                        StringBuffer stringBuffer15 = this.parseString;
                        int i31 = this.pos;
                        stringBuffer15.replace(i31, i31 + 1, "\\jlatexmathcumsup{(}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8318:
                        StringBuffer stringBuffer16 = this.parseString;
                        int i32 = this.pos;
                        stringBuffer16.replace(i32, i32 + 1, "\\jlatexmathcumsup{)}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8319:
                        StringBuffer stringBuffer17 = this.parseString;
                        int i33 = this.pos;
                        stringBuffer17.replace(i33, i33 + 1, "\\jlatexmathcumsup{n}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8320:
                        StringBuffer stringBuffer18 = this.parseString;
                        int i34 = this.pos;
                        stringBuffer18.replace(i34, i34 + 1, "\\jlatexmathcumsub{0}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8321:
                        StringBuffer stringBuffer19 = this.parseString;
                        int i35 = this.pos;
                        stringBuffer19.replace(i35, i35 + 1, "\\jlatexmathcumsub{1}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8322:
                        StringBuffer stringBuffer20 = this.parseString;
                        int i36 = this.pos;
                        stringBuffer20.replace(i36, i36 + 1, "\\jlatexmathcumsub{2}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8323:
                        StringBuffer stringBuffer21 = this.parseString;
                        int i37 = this.pos;
                        stringBuffer21.replace(i37, i37 + 1, "\\jlatexmathcumsub{3}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8324:
                        StringBuffer stringBuffer22 = this.parseString;
                        int i38 = this.pos;
                        stringBuffer22.replace(i38, i38 + 1, "\\jlatexmathcumsub{4}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8325:
                        StringBuffer stringBuffer23 = this.parseString;
                        int i39 = this.pos;
                        stringBuffer23.replace(i39, i39 + 1, "\\jlatexmathcumsub{5}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8326:
                        StringBuffer stringBuffer24 = this.parseString;
                        int i41 = this.pos;
                        stringBuffer24.replace(i41, i41 + 1, "\\jlatexmathcumsub{6}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8327:
                        StringBuffer stringBuffer25 = this.parseString;
                        int i42 = this.pos;
                        stringBuffer25.replace(i42, i42 + 1, "\\jlatexmathcumsub{7}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case SpdyProtocol.SSSL_1RTT_HTTP2 /* 8328 */:
                        StringBuffer stringBuffer26 = this.parseString;
                        int i43 = this.pos;
                        stringBuffer26.replace(i43, i43 + 1, "\\jlatexmathcumsub{8}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8329:
                        StringBuffer stringBuffer27 = this.parseString;
                        int i44 = this.pos;
                        stringBuffer27.replace(i44, i44 + 1, "\\jlatexmathcumsub{9}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8330:
                        StringBuffer stringBuffer28 = this.parseString;
                        int i45 = this.pos;
                        stringBuffer28.replace(i45, i45 + 1, "\\jlatexmathcumsub{+}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8331:
                        StringBuffer stringBuffer29 = this.parseString;
                        int i46 = this.pos;
                        stringBuffer29.replace(i46, i46 + 1, "\\jlatexmathcumsub{-}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8332:
                        StringBuffer stringBuffer30 = this.parseString;
                        int i47 = this.pos;
                        stringBuffer30.replace(i47, i47 + 1, "\\jlatexmathcumsub{=}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8333:
                        StringBuffer stringBuffer31 = this.parseString;
                        int i48 = this.pos;
                        stringBuffer31.replace(i48, i48 + 1, "\\jlatexmathcumsub{(}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    case 8334:
                        StringBuffer stringBuffer32 = this.parseString;
                        int i49 = this.pos;
                        stringBuffer32.replace(i49, i49 + 1, "\\jlatexmathcumsub{)}");
                        this.len = this.parseString.length();
                        this.pos++;
                        break;
                    default:
                        this.pos++;
                        break;
                }
            } else {
                StringBuffer stringBuffer33 = this.parseString;
                int i51 = this.pos;
                stringBuffer33.replace(i51, i51 + 1, "\\jlatexmathcumsup{3}");
                this.len = this.parseString.length();
                this.pos++;
            }
        }
    }

    public String getGroup(char c11, char c12) throws ParseException {
        int i11;
        int i12;
        int i13 = this.pos;
        if (i13 == this.len) {
            return null;
        }
        char cCharAt = this.parseString.charAt(i13);
        int i14 = this.pos;
        if (i14 >= this.len || cCharAt != c11) {
            throw new ParseException("missing '" + c11 + "'!");
        }
        int i15 = 1;
        while (true) {
            i11 = this.pos;
            if (i11 >= this.len - 1 || i15 == 0) {
                break;
            }
            int i16 = i11 + 1;
            this.pos = i16;
            char cCharAt2 = this.parseString.charAt(i16);
            if (cCharAt2 == c11) {
                i15++;
            } else if (cCharAt2 == c12) {
                i15--;
            } else if (cCharAt2 == '\\' && (i12 = this.pos) != this.len - 1) {
                this.pos = i12 + 1;
            }
        }
        int i17 = i11 + 1;
        this.pos = i17;
        return i15 != 0 ? this.parseString.substring(i14 + 1, i17) : this.parseString.substring(i14 + 1, i11);
    }

    public final boolean isValidName(String str) {
        char cCharAt = 0;
        if (str == null || "".equals(str) || str.charAt(0) != '\\') {
            return false;
        }
        int length = str.length();
        for (int i11 = 1; i11 < length; i11++) {
            cCharAt = str.charAt(i11);
            if (!Character.isLetter(cCharAt) && (this.atIsLetter == 0 || cCharAt != '@')) {
                break;
            }
        }
        return Character.isLetter(cCharAt);
    }

    static {
        HashSet hashSet = new HashSet(6);
        unparsedContents = hashSet;
        hashSet.add("jlmDynamic");
        hashSet.add("jlmText");
        hashSet.add("jlmTextit");
        hashSet.add("jlmTextbf");
        hashSet.add("jlmTextitbf");
        hashSet.add("jlmExternalFont");
    }

    public TeXParser(boolean z11, String str, TeXFormula teXFormula) throws ParseException {
        this(str, teXFormula, false);
        this.isPartial = z11;
        firstpass();
    }

    private static char convertToRomanNumber(char c11) {
        int i11;
        if (c11 == 1643) {
            return '.';
        }
        if (1632 <= c11 && c11 <= 1641) {
            i11 = c11 - 1584;
        } else if (1776 <= c11 && c11 <= 1785) {
            i11 = c11 - 1728;
        } else if (2406 <= c11 && c11 <= 2415) {
            i11 = c11 - 2358;
        } else if (2534 <= c11 && c11 <= 2543) {
            i11 = c11 - 2486;
        } else if (2662 <= c11 && c11 <= 2671) {
            i11 = c11 - 2614;
        } else if (2790 <= c11 && c11 <= 2799) {
            i11 = c11 - 2742;
        } else if (2918 <= c11 && c11 <= 2927) {
            i11 = c11 - 2870;
        } else if (3174 <= c11 && c11 <= 3183) {
            i11 = c11 - 3126;
        } else if (3430 <= c11 && c11 <= 3439) {
            i11 = c11 - 3382;
        } else if (3664 <= c11 && c11 <= 3673) {
            i11 = c11 - 3616;
        } else if (3792 <= c11 && c11 <= 3801) {
            i11 = c11 - 3744;
        } else if (3872 <= c11 && c11 <= 3881) {
            i11 = c11 - 3728;
        } else if (4160 <= c11 && c11 <= 4169) {
            i11 = c11 - 4112;
        } else if (6112 <= c11 && c11 <= 6121) {
            i11 = c11 - 6064;
        } else if (6160 <= c11 && c11 <= 6169) {
            i11 = c11 - 6112;
        } else if (6992 <= c11 && c11 <= 7001) {
            i11 = c11 - 6944;
        } else if (7088 <= c11 && c11 <= 7097) {
            i11 = c11 - 7040;
        } else if (7232 <= c11 && c11 <= 7241) {
            i11 = c11 - 7184;
        } else if (7248 <= c11 && c11 <= 7257) {
            i11 = c11 - 7200;
        } else {
            if (43216 > c11 || c11 > 43225) {
                return c11;
            }
            i11 = c11 - 43168;
        }
        return (char) i11;
    }

    private String getCommand() {
        int i11;
        int i12 = this.pos + 1;
        this.pos = i12;
        char cCharAt = 0;
        while (true) {
            int i13 = this.pos;
            if (i13 >= this.len || (((cCharAt = this.parseString.charAt(i13)) < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && (this.atIsLetter == 0 || cCharAt != '@')))) {
                break;
            }
            this.pos++;
        }
        if (cCharAt == 0) {
            return "";
        }
        int i14 = this.pos;
        if (i14 == i12) {
            this.pos = i14 + 1;
        }
        String strSubstring = this.parseString.substring(i12, this.pos);
        if ("cr".equals(strSubstring) && (i11 = this.pos) < this.len && this.parseString.charAt(i11) == ' ') {
            this.pos++;
        }
        return strSubstring;
    }

    private String getCommandWithArgs(String str) {
        if (str.equals(StudyStatistics.LEFT)) {
            return getGroup("\\left", "\\right");
        }
        MacroInfo macroInfo = MacroInfo.Commands.get(str);
        if (macroInfo == null) {
            return "\\" + str;
        }
        int i11 = 0;
        String[] optsArgs = getOptsArgs(macroInfo.nbArgs, macroInfo.hasOptions ? macroInfo.posOpts : 0);
        StringBuffer stringBuffer = new StringBuffer("\\");
        stringBuffer.append(str);
        for (int i12 = 0; i12 < macroInfo.posOpts; i12++) {
            String str2 = optsArgs[macroInfo.nbArgs + i12 + 1];
            if (str2 != null) {
                stringBuffer.append("[");
                stringBuffer.append(str2);
                stringBuffer.append("]");
            }
        }
        while (i11 < macroInfo.nbArgs) {
            i11++;
            String str3 = optsArgs[i11];
            if (str3 != null) {
                stringBuffer.append("{");
                stringBuffer.append(str3);
                stringBuffer.append(C37850f.f139769d);
            }
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Atom getScripts(char c11) throws ParseException {
        Atom argument;
        this.pos++;
        Atom argument2 = getArgument();
        int i11 = this.pos;
        char cCharAt = i11 < this.len ? this.parseString.charAt(i11) : (char) 0;
        if (c11 != '^' || cCharAt != '^') {
            if (c11 == '_' && cCharAt == '^') {
                this.pos++;
                argument = getArgument();
            } else if (c11 == '^' && cCharAt == '_') {
                this.pos++;
                argument2 = getArgument();
                argument = argument2;
            } else if (c11 != '^' || cCharAt == '_') {
                argument = null;
            } else {
                argument = argument2;
                argument2 = null;
            }
        }
        TeXFormula teXFormula = this.formula;
        Atom phantomAtom = teXFormula.root;
        if (phantomAtom instanceof RowAtom) {
            phantomAtom = ((RowAtom) phantomAtom).getLastAtom();
        } else if (phantomAtom == null) {
            phantomAtom = new PhantomAtom(new CharAtom('M', "mathnormal"), false, true, true);
        } else {
            teXFormula.root = null;
        }
        if (phantomAtom.getRightType() == 1) {
            return new BigOperatorAtom(phantomAtom, argument2, argument);
        }
        if (phantomAtom instanceof OverUnderDelimiter) {
            OverUnderDelimiter overUnderDelimiter = (OverUnderDelimiter) phantomAtom;
            if (overUnderDelimiter.isOver()) {
                if (argument != null) {
                    overUnderDelimiter.addScript(argument);
                    return new ScriptsAtom(phantomAtom, argument2, null);
                }
            } else if (argument2 != null) {
                overUnderDelimiter.addScript(argument2);
                return new ScriptsAtom(phantomAtom, null, argument);
            }
        }
        return new ScriptsAtom(phantomAtom, argument2, argument);
    }

    private void insert(int i11, int i12, String str) {
        this.parseString.replace(i11, i12, str);
        this.len = this.parseString.length();
        this.pos = i11;
        this.insertion = true;
    }

    private Atom processCommands(String str) throws ParseException {
        MacroInfo macroInfo = MacroInfo.Commands.get(str);
        String[] optsArgs = getOptsArgs(macroInfo.nbArgs, macroInfo.hasOptions ? macroInfo.posOpts : 0);
        optsArgs[0] = str;
        if (!NewCommandMacro.isMacro(str)) {
            return (Atom) macroInfo.invoke(this, optsArgs);
        }
        insert(this.spos, this.pos, (String) macroInfo.invoke(this, optsArgs));
        return null;
    }

    private Atom processEscape() throws ParseException {
        this.spos = this.pos;
        String command = getCommand();
        if (command.length() == 0) {
            return new EmptyAtom();
        }
        if (MacroInfo.Commands.get(command) != null) {
            return processCommands(command);
        }
        try {
            try {
                return TeXFormula.get(command).root;
            } catch (SymbolNotFoundException unused) {
                if (this.isPartial) {
                    return new ColorAtom(new RomanAtom(new TeXFormula("\\backslash " + command).root), (C41157c) null, C41157c.f149461k);
                }
                throw new ParseException("Unknown symbol or command or predefined TeXFormula: '" + command + "'");
            }
        } catch (FormulaNotFoundException unused2) {
            return SymbolAtom.get(command);
        }
    }

    private final void skipWhiteSpace() {
        while (true) {
            int i11 = this.pos;
            if (i11 >= this.len) {
                return;
            }
            char cCharAt = this.parseString.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r') {
                return;
            }
            if (cCharAt == '\n') {
                this.line++;
                this.col = this.pos;
            }
            this.pos++;
        }
    }

    public void addAtom(Atom atom) {
        this.formula.add(atom);
    }

    public void addRow() throws ParseException {
        if (!this.arrayMode) {
            throw new ParseException("You can add a row only in array mode !");
        }
        ((ArrayOfAtoms) this.formula).addRow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        r11 = r9.pos - 1;
        r9.pos = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Atom convertCharacter(char c11, boolean z11) throws ParseException {
        String str;
        String[] strArr;
        if (this.ignoreWhiteSpace) {
            if (c11 >= 945 && c11 <= 969) {
                return SymbolAtom.get(TeXFormula.symbolMappings[c11]);
            }
            if (c11 >= 913 && c11 <= 937) {
                return new TeXFormula(TeXFormula.symbolFormulaMappings[c11]).root;
            }
        }
        char cConvertToRomanNumber = convertToRomanNumber(c11);
        if ((cConvertToRomanNumber >= '0' && cConvertToRomanNumber <= '9') || ((cConvertToRomanNumber >= 'a' && cConvertToRomanNumber <= 'z') || (cConvertToRomanNumber >= 'A' && cConvertToRomanNumber <= 'Z'))) {
            TeXFormula.FontInfos fontInfos = TeXFormula.externalFontMap.get(Character.UnicodeBlock.BASIC_LATIN);
            if (fontInfos == null) {
                return new CharAtom(cConvertToRomanNumber, this.formula.textStyle, this.ignoreWhiteSpace);
            }
            if (z11) {
                return new JavaFontRenderingAtom(Character.toString(cConvertToRomanNumber), fontInfos);
            }
            int i11 = this.pos;
            this.pos = i11 + 1;
            int i12 = this.len - 1;
            while (true) {
                int i13 = this.pos;
                if (i13 >= this.len) {
                    break;
                }
                char cCharAt = this.parseString.charAt(i13);
                if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z'))) {
                    break;
                }
                this.pos++;
            }
            return new JavaFontRenderingAtom(this.parseString.substring(i11, i12 + 1), fontInfos);
        }
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(cConvertToRomanNumber);
        if (!isLoading && !DefaultTeXFont.loadedAlphabets.contains(unicodeBlockOf)) {
            DefaultTeXFont.addAlphabet(DefaultTeXFont.registeredAlphabets.get(unicodeBlockOf));
        }
        String str2 = TeXFormula.symbolMappings[cConvertToRomanNumber];
        if (str2 != null || ((strArr = TeXFormula.symbolFormulaMappings) != null && strArr[cConvertToRomanNumber] != null)) {
            if (!this.ignoreWhiteSpace && (str = TeXFormula.symbolTextMappings[cConvertToRomanNumber]) != null) {
                return SymbolAtom.get(str).setUnicode(cConvertToRomanNumber);
            }
            String[] strArr2 = TeXFormula.symbolFormulaMappings;
            if (strArr2 != null && strArr2[cConvertToRomanNumber] != null) {
                return new TeXFormula(TeXFormula.symbolFormulaMappings[cConvertToRomanNumber]).root;
            }
            try {
                return SymbolAtom.get(str2);
            } catch (SymbolNotFoundException e11) {
                throw new ParseException("The character '" + Character.toString(cConvertToRomanNumber) + "' was mapped to an unknown symbol with the name '" + str2 + "'!", e11);
            }
        }
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.BASIC_LATIN;
        boolean zEquals = unicodeBlock.equals(unicodeBlockOf);
        TeXFormula.FontInfos externalFont = (!(zEquals && TeXFormula.isRegisteredBlock(unicodeBlock)) && zEquals) ? null : TeXFormula.getExternalFont(unicodeBlockOf);
        if (externalFont == null) {
            if (this.isPartial) {
                return new ColorAtom(new RomanAtom(new TeXFormula("\\text{(Unknown char " + ((int) cConvertToRomanNumber) + ")}").root), (C41157c) null, C41157c.f149461k);
            }
            throw new ParseException("Unknown character : '" + Character.toString(cConvertToRomanNumber) + "' (or " + ((int) cConvertToRomanNumber) + ")");
        }
        if (z11) {
            return new JavaFontRenderingAtom(Character.toString(cConvertToRomanNumber), externalFont);
        }
        int i14 = this.pos;
        this.pos = i14 + 1;
        int i15 = this.len - 1;
        while (true) {
            int i16 = this.pos;
            if (i16 >= this.len) {
                break;
            }
            if (!Character.UnicodeBlock.of(this.parseString.charAt(i16)).equals(unicodeBlockOf)) {
                i15 = this.pos - 1;
                this.pos = i15;
                break;
            }
            this.pos++;
        }
        return new JavaFontRenderingAtom(this.parseString.substring(i14, i15 + 1), externalFont);
    }

    public void finish() {
        this.pos = this.parseString.length();
    }

    public int getCol() {
        return (this.pos - this.col) - 1;
    }

    public String getDollarGroup(char c11) throws ParseException {
        char cCharAt;
        int i11;
        int i12 = this.pos;
        do {
            StringBuffer stringBuffer = this.parseString;
            int i13 = this.pos;
            this.pos = i13 + 1;
            cCharAt = stringBuffer.charAt(i13);
            if (cCharAt == '\\') {
                this.pos++;
            }
            i11 = this.pos;
            if (i11 >= this.len) {
                break;
            }
        } while (cCharAt != c11);
        return cCharAt == c11 ? this.parseString.substring(i12, i11 - 1) : this.parseString.substring(i12, i11);
    }

    public Atom getFormulaAtom() {
        TeXFormula teXFormula = this.formula;
        Atom atom = teXFormula.root;
        teXFormula.root = null;
        return atom;
    }

    public boolean getIsPartial() {
        return this.isPartial;
    }

    public Atom getLastAtom() {
        TeXFormula teXFormula = this.formula;
        Atom atom = teXFormula.root;
        if (atom instanceof RowAtom) {
            return ((RowAtom) atom).getLastAtom();
        }
        teXFormula.root = null;
        return atom;
    }

    public float[] getLength() throws ParseException {
        if (this.pos == this.len) {
            return null;
        }
        skipWhiteSpace();
        int i11 = this.pos;
        char cCharAt = 0;
        while (true) {
            int i12 = this.pos;
            if (i12 >= this.len || cCharAt == ' ') {
                break;
            }
            StringBuffer stringBuffer = this.parseString;
            this.pos = i12 + 1;
            cCharAt = stringBuffer.charAt(i12);
        }
        skipWhiteSpace();
        return SpaceAtom.getLength(this.parseString.substring(i11, this.pos - 1));
    }

    public int getLine() {
        return this.line;
    }

    public String[] getOptsArgs(int i11, int i12) {
        String[] strArr = new String[i11 + 11];
        if (i11 != 0) {
            if (i12 == 1) {
                for (int i13 = i11 + 1; i13 < i11 + 11; i13++) {
                    try {
                        skipWhiteSpace();
                        strArr[i13] = getGroup(L_BRACK, R_BRACK);
                    } catch (ParseException unused) {
                        strArr[i13] = null;
                    }
                }
            }
            skipWhiteSpace();
            try {
                strArr[1] = getGroup(L_GROUP, R_GROUP);
            } catch (ParseException unused2) {
                if (this.parseString.charAt(this.pos) != '\\') {
                    strArr[1] = "" + this.parseString.charAt(this.pos);
                    this.pos = this.pos + 1;
                } else {
                    strArr[1] = getCommandWithArgs(getCommand());
                }
            }
            if (i12 == 2) {
                for (int i14 = i11 + 1; i14 < i11 + 11; i14++) {
                    try {
                        skipWhiteSpace();
                        strArr[i14] = getGroup(L_BRACK, R_BRACK);
                    } catch (ParseException unused3) {
                        strArr[i14] = null;
                    }
                }
            }
            for (int i15 = 2; i15 <= i11; i15++) {
                skipWhiteSpace();
                try {
                    strArr[i15] = getGroup(L_GROUP, R_GROUP);
                } catch (ParseException unused4) {
                    if (this.parseString.charAt(this.pos) != '\\') {
                        strArr[i15] = "" + this.parseString.charAt(this.pos);
                        this.pos = this.pos + 1;
                    } else {
                        strArr[i15] = getCommandWithArgs(getCommand());
                    }
                }
            }
            if (this.ignoreWhiteSpace) {
                skipWhiteSpace();
            }
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getOverArgument() throws ParseException {
        int i11;
        String strSubstring;
        int i12 = this.pos;
        if (i12 == this.len) {
            return null;
        }
        char c11 = 0;
        int i13 = 1;
        char cCharAt = 0;
        while (true) {
            i11 = this.pos;
            if (i11 >= this.len || i13 == 0) {
                break;
            }
            cCharAt = this.parseString.charAt(i11);
            if (cCharAt != '&') {
                if (cCharAt == '\\') {
                    int i14 = this.pos + 1;
                    this.pos = i14;
                    if (i14 < this.len && this.parseString.charAt(i14) == '\\' && i13 == 1) {
                        i13--;
                        this.pos--;
                    } else {
                        int i15 = this.pos;
                        if (i15 < this.len - 1 && this.parseString.charAt(i15) == 'c' && this.parseString.charAt(this.pos + 1) == 'r' && i13 == 1) {
                            i13--;
                            this.pos--;
                        }
                    }
                } else if (cCharAt == '{') {
                    i13++;
                } else if (cCharAt == '}') {
                    i13--;
                }
            } else if (i13 == 1) {
            }
            this.pos++;
        }
        if (i13 >= 2) {
            throw new ParseException("Illegal end,  missing '}' !");
        }
        if (i13 == 0) {
            strSubstring = this.parseString.substring(i12, i11 - 1);
            c11 = cCharAt;
        } else {
            strSubstring = this.parseString.substring(i12, i11);
        }
        if (c11 != '&' && c11 != '\\' && c11 != '}') {
            return strSubstring;
        }
        this.pos--;
        return strSubstring;
    }

    public int getPos() {
        return this.pos;
    }

    public String getStringFromCurrentPos() {
        return this.parseString.substring(this.pos);
    }

    public boolean isArrayMode() {
        return this.arrayMode;
    }

    public boolean isAtLetter() {
        return this.atIsLetter != 0;
    }

    public boolean isIgnoreWhiteSpace() {
        return this.ignoreWhiteSpace;
    }

    public boolean isMathMode() {
        return this.ignoreWhiteSpace;
    }

    public void makeAtLetter() {
        this.atIsLetter++;
    }

    public void makeAtOther() {
        this.atIsLetter--;
    }

    public void parse() throws ParseException {
        int i11;
        boolean z11;
        char cCharAt;
        if (this.len != 0) {
            while (true) {
                int i12 = this.pos;
                if (i12 >= this.len) {
                    break;
                }
                char cCharAt2 = this.parseString.charAt(i12);
                if (cCharAt2 != '\t') {
                    if (cCharAt2 == '\n') {
                        this.line++;
                        this.col = this.pos;
                    } else if (cCharAt2 != '\r') {
                        if (cCharAt2 == ' ') {
                            this.pos++;
                            if (!this.ignoreWhiteSpace) {
                                this.formula.add(new SpaceAtom());
                                this.formula.add(new BreakMarkAtom());
                                while (true) {
                                    int i13 = this.pos;
                                    if (i13 >= this.len || (cCharAt = this.parseString.charAt(i13)) != ' ' || cCharAt != '\t' || cCharAt != '\r') {
                                        break;
                                    } else {
                                        this.pos++;
                                    }
                                }
                            }
                        } else if (cCharAt2 == '\"') {
                            if (this.ignoreWhiteSpace) {
                                this.formula.add(new CumulativeScriptsAtom(getLastAtom(), null, SymbolAtom.get("prime")));
                                this.formula.add(new CumulativeScriptsAtom(getLastAtom(), null, SymbolAtom.get("prime")));
                            } else {
                                this.formula.add(convertCharacter(PRIME, true));
                                this.formula.add(convertCharacter(PRIME, true));
                            }
                            this.pos++;
                        } else if (cCharAt2 == '$') {
                            int i14 = this.pos + 1;
                            this.pos = i14;
                            if (!this.ignoreWhiteSpace) {
                                if (this.parseString.charAt(i14) == '$') {
                                    this.pos++;
                                    i11 = 0;
                                    z11 = true;
                                } else {
                                    i11 = 2;
                                    z11 = false;
                                }
                                this.formula.add(new MathAtom(new TeXFormula(this, getDollarGroup('$'), false).root, i11));
                                if (z11 && this.parseString.charAt(this.pos) == '$') {
                                    this.pos++;
                                }
                            }
                        } else if (cCharAt2 == '\\') {
                            Atom atomProcessEscape = processEscape();
                            this.formula.add(atomProcessEscape);
                            if (this.arrayMode && (atomProcessEscape instanceof HlineAtom)) {
                                ((ArrayOfAtoms) this.formula).addRow();
                            }
                            if (this.insertion) {
                                this.insertion = false;
                            }
                        } else if (cCharAt2 == '{') {
                            Atom argument = getArgument();
                            if (argument != null) {
                                argument.type = 0;
                            }
                            this.formula.add(argument);
                        } else if (cCharAt2 == 8245) {
                            if (this.ignoreWhiteSpace) {
                                this.formula.add(new CumulativeScriptsAtom(getLastAtom(), null, SymbolAtom.get("backprime")));
                            } else {
                                this.formula.add(convertCharacter(BACKPRIME, true));
                            }
                            this.pos++;
                        } else if (cCharAt2 != '&') {
                            if (cCharAt2 == '\'') {
                                if (this.ignoreWhiteSpace) {
                                    this.formula.add(new CumulativeScriptsAtom(getLastAtom(), null, SymbolAtom.get("prime")));
                                } else {
                                    this.formula.add(convertCharacter(PRIME, true));
                                }
                                this.pos++;
                            } else if (cCharAt2 == '^') {
                                this.formula.add(getScripts(cCharAt2));
                            } else if (cCharAt2 != '_') {
                                if (cCharAt2 == '}') {
                                    int i15 = this.group - 1;
                                    this.group = i15;
                                    this.pos++;
                                    if (i15 == -1) {
                                        throw new ParseException("Found a closing '}' without an opening '{'!");
                                    }
                                    return;
                                }
                                if (cCharAt2 != '~') {
                                    this.formula.add(convertCharacter(cCharAt2, false));
                                    this.pos++;
                                } else {
                                    this.formula.add(new SpaceAtom());
                                    this.pos++;
                                }
                            } else if (this.ignoreWhiteSpace) {
                                this.formula.add(getScripts(cCharAt2));
                            } else {
                                this.formula.add(new UnderscoreAtom());
                                this.pos++;
                            }
                        } else {
                            if (!this.arrayMode) {
                                throw new ParseException("Character '&' is only available in array mode !");
                            }
                            ((ArrayOfAtoms) this.formula).addCol();
                            this.pos++;
                        }
                    }
                }
                this.pos++;
            }
        }
        TeXFormula teXFormula = this.formula;
        if (teXFormula.root != null || this.arrayMode) {
            return;
        }
        teXFormula.add(new EmptyAtom());
    }

    public void reset(String str) throws ParseException {
        StringBuffer stringBuffer = new StringBuffer(str);
        this.parseString = stringBuffer;
        this.len = stringBuffer.length();
        this.formula.root = null;
        this.pos = 0;
        this.spos = 0;
        this.line = 0;
        this.col = 0;
        this.group = 0;
        this.insertion = false;
        this.atIsLetter = 0;
        this.arrayMode = false;
        this.ignoreWhiteSpace = true;
        firstpass();
    }

    public int rewind(int i11) {
        int i12 = this.pos - i11;
        this.pos = i12;
        return i12;
    }

    public void setArrayMode(boolean z11) {
        this.arrayMode = z11;
    }

    public Atom getArgument() throws ParseException {
        skipWhiteSpace();
        int i11 = this.pos;
        if (i11 < this.len) {
            char cCharAt = this.parseString.charAt(i11);
            if (cCharAt == '{') {
                TeXFormula teXFormula = new TeXFormula();
                TeXFormula teXFormula2 = this.formula;
                this.formula = teXFormula;
                this.pos++;
                this.group++;
                parse();
                this.formula = teXFormula2;
                if (teXFormula2.root == null) {
                    RowAtom rowAtom = new RowAtom();
                    rowAtom.add(teXFormula.root);
                    return rowAtom;
                }
                return teXFormula.root;
            }
            if (cCharAt == '\\') {
                Atom atomProcessEscape = processEscape();
                if (this.insertion) {
                    this.insertion = false;
                    return getArgument();
                }
                return atomProcessEscape;
            }
            Atom atomConvertCharacter = convertCharacter(cCharAt, true);
            this.pos++;
            return atomConvertCharacter;
        }
        return new EmptyAtom();
    }

    public final boolean isValidCharacterInCommand(char c11) {
        if (!Character.isLetter(c11)) {
            if (this.atIsLetter == 0 || c11 != '@') {
                return false;
            }
            return true;
        }
        return true;
    }

    public TeXParser(boolean z11, String str, TeXFormula teXFormula, boolean z12) throws ParseException {
        this.ignoreWhiteSpace = true;
        this.formula = teXFormula;
        this.isPartial = z11;
        if (str != null) {
            this.parseString = new StringBuffer(str);
            this.len = str.length();
            this.pos = 0;
            if (z12) {
                firstpass();
                return;
            }
            return;
        }
        this.parseString = null;
        this.pos = 0;
        this.len = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007a A[PHI: r8
  0x007a: PHI (r8v3 char) = (r8v2 char), (r8v2 char), (r8v14 char), (r8v14 char) binds: [B:7:0x003e, B:9:0x0042, B:16:0x006e, B:18:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getGroup(String str, String str2) throws ParseException {
        int length = str.length();
        int length2 = str2.length();
        boolean zIsValidCharacterInCommand = isValidCharacterInCommand(str.charAt(length - 1));
        boolean zIsValidCharacterInCommand2 = isValidCharacterInCommand(str2.charAt(length2 - 1));
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 1;
        int i12 = 0;
        char c11 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = this.pos;
            if (i15 >= this.len || i11 == 0) {
                break;
            }
            char cCharAt = this.parseString.charAt(i15);
            if (c11 == '\\' || cCharAt != ' ') {
                c11 = cCharAt;
            } else {
                while (true) {
                    int i16 = this.pos;
                    if (i16 >= this.len) {
                        break;
                    }
                    StringBuffer stringBuffer2 = this.parseString;
                    this.pos = i16 + 1;
                    if (stringBuffer2.charAt(i16) != ' ') {
                        break;
                    }
                    stringBuffer.append(C34207e.f129636e);
                }
                StringBuffer stringBuffer3 = this.parseString;
                int i17 = this.pos - 1;
                this.pos = i17;
                cCharAt = stringBuffer3.charAt(i17);
                if (isValidCharacterInCommand(c11) && isValidCharacterInCommand(cCharAt)) {
                    c11 = cCharAt;
                    i13 = 0;
                    i14 = 0;
                }
            }
            i13 = c11 == str.charAt(i13) ? i13 + 1 : 0;
            if (c11 == str2.charAt(i14)) {
                if (i14 == 0) {
                    i12 = this.pos;
                }
                i14++;
            } else {
                i14 = 0;
            }
            int i18 = this.pos;
            if (i18 + 1 < this.len) {
                char cCharAt2 = this.parseString.charAt(i18 + 1);
                if (i13 == length) {
                    if (!zIsValidCharacterInCommand || !isValidCharacterInCommand(cCharAt2)) {
                        i11++;
                    }
                    i13 = 0;
                }
                if (i14 == length2) {
                    if (!zIsValidCharacterInCommand2 || !isValidCharacterInCommand(cCharAt2)) {
                        i11--;
                    }
                } else {
                    stringBuffer.append(c11);
                    this.pos++;
                }
            } else {
                if (i13 == length) {
                    i11++;
                    i13 = 0;
                }
                if (i14 != length2) {
                    stringBuffer.append(c11);
                    this.pos++;
                }
                i11--;
            }
            i14 = 0;
            stringBuffer.append(c11);
            this.pos++;
        }
        if (i11 != 0) {
            if (this.isPartial) {
                return stringBuffer.toString();
            }
            throw new ParseException("The token " + str + " must be closed by " + str2);
        }
        return stringBuffer.substring(0, (stringBuffer.length() - this.pos) + i12);
    }

    public TeXParser(String str, TeXFormula teXFormula, boolean z11) {
        this(false, str, teXFormula, z11);
    }

    public TeXParser(boolean z11, String str, ArrayOfAtoms arrayOfAtoms, boolean z12) {
        this(z11, str, (TeXFormula) arrayOfAtoms, z12);
        this.arrayMode = true;
    }

    public TeXParser(boolean z11, String str, ArrayOfAtoms arrayOfAtoms, boolean z12, boolean z13) {
        this(z11, str, (TeXFormula) arrayOfAtoms, z12, z13);
        this.arrayMode = true;
    }

    public TeXParser(String str, ArrayOfAtoms arrayOfAtoms, boolean z11) {
        this(false, str, (TeXFormula) arrayOfAtoms, z11);
    }

    public TeXParser(boolean z11, String str, TeXFormula teXFormula, boolean z12, boolean z13) {
        this(z11, str, teXFormula, z12);
        this.ignoreWhiteSpace = z13;
    }

    public TeXParser(String str, TeXFormula teXFormula, boolean z11, boolean z12) {
        this(false, str, teXFormula, z11);
        this.ignoreWhiteSpace = z12;
    }
}
