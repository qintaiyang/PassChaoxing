package p525du;

import com.chaoxing.android.log.C6335d;
import ie.C33960f;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: du.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32655a implements InterfaceC32658d {
    /* renamed from: d */
    public final C32656b m132783d(String iframe) {
        if (iframe.contains("insertVoice.html")) {
            return null;
        }
        if (iframe.contains("insertVideo.html")) {
            C32656b c32656b = new C32656b();
            c32656b.m132788e("style=\\\\\"width:100%;height:0;padding-bottom:56.25%;margin:5px 0;display:block;\\\\\"");
            c32656b.m132789f(m132780c(1, UUID.randomUUID().toString()));
            return c32656b;
        }
        if (!iframe.contains("attach-module") || !iframe.contains("attach-insert")) {
            return null;
        }
        C32656b c32656b2 = new C32656b();
        c32656b2.m132789f(m132780c(3, UUID.randomUUID().toString()));
        c32656b2.m132788e("style=\\\\\"width:100%;height:74px;margin:5px 0;display:block;\\\\\"");
        return c32656b2;
    }

    /* renamed from: c */
    public static String m132780c(int type, String attId) {
        return String.format("atttype=\\\\\"%d\\\\\" attid=\\\\\"%s\\\\\"", Integer.valueOf(type), attId);
    }

    @Override // p525du.InterfaceC32658d
    /* renamed from: a */
    public String mo132781a(String convert) {
        if (C33960f.m137127c(convert)) {
            return "";
        }
        Matcher matcher = Pattern.compile("<\\s*span[^>]*?><ui-attachment[^>]*?>\\s*</ui-attachment></span>", 2).matcher(convert);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(matcher.group()).replaceAll("(?i)<\\s*span[^>]*?><ui-attachment", "<iframe").replaceAll("(?i)</ui-attachment></span>", "</iframe>"));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    @Override // p525du.InterfaceC32658d
    /* renamed from: b */
    public String mo132782b(String content) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C33960f.m137127c(content)) {
            return "";
        }
        Matcher matcher = Pattern.compile("<iframe[^>]*?>.*?</iframe>", 2).matcher(content);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group();
            C32656b c32656bM132783d = m132783d(strGroup);
            if (c32656bM132783d != null) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(strGroup).replaceAll("(?i)<iframe", Matcher.quoteReplacement("<span " + c32656bM132783d.m132785b() + c32656bM132783d.m132786c() + "><ui-attachment")).replaceAll("(?i)</iframe>", "</ui-attachment></span>"));
            }
        }
        matcher.appendTail(stringBuffer);
        C6335d.m22919d().mo22905d("ssss:", (System.currentTimeMillis() - jCurrentTimeMillis) + "");
        return stringBuffer.toString();
    }
}
