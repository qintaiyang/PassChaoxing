package m40;

import androidx.annotation.NonNull;
import java.util.regex.Pattern;
import k40.C35258i;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC37650t {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154711a(@NonNull C35258i c35258i) {
        C35258i.f fVarM140316m = C35258i.m140316m("entity", C35258i.m140310g(Pattern.compile("&#?[\\da-z]{1,8};", 2)));
        return C35258i.m140307c("markup", C35258i.m140316m(Cookie2.COMMENT, C35258i.m140310g(Pattern.compile("<!--[\\s\\S]*?-->"))), C35258i.m140316m("prolog", C35258i.m140310g(Pattern.compile("<\\?[\\s\\S]+?\\?>"))), C35258i.m140316m("doctype", C35258i.m140310g(Pattern.compile("<!DOCTYPE[\\s\\S]+?>", 2))), C35258i.m140316m("cdata", C35258i.m140310g(Pattern.compile("<!\\[CDATA\\[[\\s\\S]*?]]>", 2))), C35258i.m140316m("tag", C35258i.m140314k(Pattern.compile("<\\/?(?!\\d)[^\\s>\\/=$<%]+(?:\\s+[^\\s>\\/=]+(?:=(?:(\"|')(?:\\\\[\\s\\S]|(?!\\1)[^\\\\])*\\1|[^\\s'\">=]+))?)*\\s*\\/?>", 2), false, true, null, C35258i.m140307c("inside", C35258i.m140316m("tag", C35258i.m140314k(Pattern.compile("^<\\/?[^\\s>\\/]+", 2), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("^<\\/?"))), C35258i.m140316m("namespace", C35258i.m140310g(Pattern.compile("^[^\\s>\\/:]+:")))))), C35258i.m140316m("attr-value", C35258i.m140314k(Pattern.compile("=(?:(\"|')(?:\\\\[\\s\\S]|(?!\\1)[^\\\\])*\\1|[^\\s'\">=]+)", 2), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("^=")), C35258i.m140311h(Pattern.compile("(^|[^\\\\])[\"']"), true)), fVarM140316m))), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("\\/?>"))), C35258i.m140316m("attr-name", C35258i.m140314k(Pattern.compile("[^\\s>\\/]+"), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("namespace", C35258i.m140310g(Pattern.compile("^[^\\s>\\/:]+:"))))))))), fVarM140316m);
    }
}
