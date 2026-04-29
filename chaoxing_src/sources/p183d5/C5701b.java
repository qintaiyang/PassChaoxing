package p183d5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5701b {
    /* renamed from: a */
    public static String m19215a(String text) {
        Matcher matcher = Pattern.compile("([.!?。！？])\\s*([a-z])").matcher(text);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, matcher.group(1) + " " + matcher.group(2).toUpperCase());
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static String m19216b(String text) {
        Matcher matcher = Pattern.compile("(?<![\\w\\s])([a-z])", 2).matcher(text);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, matcher.group(1).toUpperCase());
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m19217c(String text) {
        return m19215a(m19216b(text.replaceAll("([a-zA-Z])。", "$1.").replaceAll("([a-zA-Z])，", "$1,").replaceAll("([a-zA-Z])！", "$1!").replaceAll("([a-zA-Z])？", "$1?")));
    }
}
