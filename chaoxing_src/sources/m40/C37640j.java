package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.rongkecloud.chat.p437db.table.ChatRequests;
import java.util.regex.Pattern;
import k40.C35258i;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37640j {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154700a(@NonNull C35258i c35258i) {
        return C35258i.m140307c("git", C35258i.m140316m(Cookie2.COMMENT, C35258i.m140310g(Pattern.compile("^#.*", 8))), C35258i.m140316m(LabelVersions.DELETED, C35258i.m140310g(Pattern.compile("^[-–].*", 8))), C35258i.m140316m("inserted", C35258i.m140310g(Pattern.compile("^\\+.*", 8))), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140310g(Pattern.compile("(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1", 8))), C35258i.m140316m("command", C35258i.m140314k(Pattern.compile("^.*\\$ git .*$", 8), false, false, null, C35258i.m140307c("inside", C35258i.m140316m(ChatRequests.PARAMETER, C35258i.m140310g(Pattern.compile("\\s--?\\w+", 8)))))), C35258i.m140316m("coord", C35258i.m140310g(Pattern.compile("^@@.*@@$", 8))), C35258i.m140316m("commit_sha1", C35258i.m140310g(Pattern.compile("^commit \\w{40}$", 8))));
    }
}
