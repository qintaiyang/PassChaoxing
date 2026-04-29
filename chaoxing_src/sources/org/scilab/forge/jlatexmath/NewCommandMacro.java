package org.scilab.forge.jlatexmath;

import java.util.HashMap;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class NewCommandMacro {
    protected static HashMap<String, String> macrocode = new HashMap<>();
    protected static HashMap<String, String> macroreplacement = new HashMap<>();

    public static void addNewCommand(String str, String str2, int i11) throws ParseException {
        macrocode.put(str, str2);
        MacroInfo.Commands.put(str, new MacroInfo("org.scilab.forge.jlatexmath.NewCommandMacro", "executeMacro", i11));
    }

    public static void addReNewCommand(String str, String str2, int i11) {
        if (macrocode.get(str) != null) {
            macrocode.put(str, str2);
            MacroInfo.Commands.put(str, new MacroInfo("org.scilab.forge.jlatexmath.NewCommandMacro", "executeMacro", i11));
        } else {
            throw new ParseException("Command " + str + " is not defined ! Use newcommand instead ...");
        }
    }

    public static boolean isMacro(String str) {
        return macrocode.containsKey(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041 A[LOOP:0: B:9:0x003f->B:10:0x0041, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String executeMacro(TeXParser teXParser, String[] strArr) {
        int i11 = 0;
        String strReplaceAll = macrocode.get(strArr[0]);
        int length = strArr.length;
        int i12 = length - 11;
        String str = strArr[length - 10];
        if (str == null) {
            if (macroreplacement.get(strArr[0]) != null) {
                strReplaceAll = strReplaceAll.replaceAll("#1", Matcher.quoteReplacement(macroreplacement.get(strArr[0])));
            }
            for (int i13 = 1; i13 <= i12; i13++) {
                strReplaceAll = strReplaceAll.replaceAll("#" + (i13 + i11), Matcher.quoteReplacement(strArr[i13]));
            }
            return strReplaceAll;
        }
        strReplaceAll = strReplaceAll.replaceAll("#1", Matcher.quoteReplacement(str));
        i11 = 1;
        while (i13 <= i12) {
        }
        return strReplaceAll;
    }

    public static void addNewCommand(String str, String str2, int i11, String str3) throws ParseException {
        if (macrocode.get(str) == null) {
            macrocode.put(str, str2);
            macroreplacement.put(str, str3);
            MacroInfo.Commands.put(str, new MacroInfo("org.scilab.forge.jlatexmath.NewCommandMacro", "executeMacro", i11, 1.0f));
        } else {
            throw new ParseException("Command " + str + " already exists ! Use renewcommand instead ...");
        }
    }
}
