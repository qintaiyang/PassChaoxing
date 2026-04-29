package m40;

import androidx.annotation.NonNull;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.xiaomi.mipush.sdk.Constants;
import java.util.regex.Pattern;
import k40.C35258i;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37631a {
    /* renamed from: a */
    public static C35258i.a m154691a(@NonNull C35258i c35258i) {
        return C35258i.m140307c("brainfuck", C35258i.m140316m("pointer", C35258i.m140313j(Pattern.compile("<|>"), false, false, "keyword")), C35258i.m140316m("increment", C35258i.m140313j(Pattern.compile("\\+"), false, false, "inserted")), C35258i.m140316m("decrement", C35258i.m140313j(Pattern.compile(Constants.ACCEPT_TIME_SEPARATOR_SERVER), false, false, LabelVersions.DELETED)), C35258i.m140316m("branching", C35258i.m140313j(Pattern.compile("\\[|\\]"), false, false, "important")), C35258i.m140316m("operator", C35258i.m140310g(Pattern.compile("[.,]"))), C35258i.m140316m(Cookie2.COMMENT, C35258i.m140310g(Pattern.compile("\\S+"))));
    }
}
