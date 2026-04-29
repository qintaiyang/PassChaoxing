package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class NewEnvironmentMacro extends NewCommandMacro {
    public static void addNewEnvironment(String str, String str2, String str3, int i11) throws ParseException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(" #");
        int i12 = i11 + 1;
        sb2.append(i12);
        sb2.append(" ");
        sb2.append(str3);
        NewCommandMacro.addNewCommand(str + "@env", sb2.toString(), i12);
    }

    public static void addReNewEnvironment(String str, String str2, String str3, int i11) throws ParseException {
        if (NewCommandMacro.macrocode.get(str + "@env") == null) {
            throw new ParseException("Environment " + str + "is not defined ! Use newenvironment instead ...");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(" #");
        int i12 = i11 + 1;
        sb2.append(i12);
        sb2.append(" ");
        sb2.append(str3);
        NewCommandMacro.addReNewCommand(str + "@env", sb2.toString(), i12);
    }
}
