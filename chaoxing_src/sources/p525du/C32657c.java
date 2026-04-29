package p525du;

import android.text.TextUtils;
import ie.C33960f;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: du.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32657c implements InterfaceC32658d {
    /* renamed from: d */
    public static String m132791d(int width, int height) {
        return String.format("style=\\\\\"max-width:100%%;height:0;padding-bottom:%.2f%%\\\\\"", Float.valueOf((height * 100.0f) / width));
    }

    @Override // p525du.InterfaceC32658d
    /* renamed from: a */
    public String mo132781a(String convert) {
        return null;
    }

    /* renamed from: e */
    public final int m132792e(String img) {
        Matcher matcher = Pattern.compile(".*data-height\\s*=\\s*\"(\\d+)\".*?").matcher(img);
        if (!matcher.find()) {
            return 0;
        }
        String strTrim = matcher.group(1).trim();
        if (TextUtils.isDigitsOnly(strTrim)) {
            return Integer.parseInt(strTrim);
        }
        return 0;
    }

    /* renamed from: f */
    public final int m132793f(String img) {
        Matcher matcher = Pattern.compile(".*data-width\\s*=\\s*\"(\\d+)\".*?").matcher(img);
        if (!matcher.find()) {
            return 0;
        }
        String strTrim = matcher.group(1).trim();
        if (TextUtils.isDigitsOnly(strTrim)) {
            return Integer.parseInt(strTrim);
        }
        return 0;
    }

    /* renamed from: c */
    public static String m132790c(int type) {
        return String.format("atttype=\\\\\"%d\\\\\"", Integer.valueOf(type));
    }

    @Override // p525du.InterfaceC32658d
    /* renamed from: b */
    public String mo132782b(String content) {
        if (C33960f.m137127c(content)) {
            return "";
        }
        Matcher matcher = Pattern.compile("<img[^>]*?>").matcher(content);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group();
            String strM132791d = m132791d(m132793f(strGroup), m132792e(strGroup));
            String strM132790c = m132790c(2);
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(strGroup).replace("<img", "<div " + strM132791d + strM132790c + "><ui-attachment").replace("</img>", "</ui-attachment></div>"));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }
}
