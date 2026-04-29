package m40;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.regex.Pattern;
import k40.AbstractC35256g;
import k40.C35258i;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m40.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37636f {
    @NonNull
    /* renamed from: a */
    public static C35258i.a m154696a(@NonNull C35258i c35258i) {
        C35258i.a aVarM140307c = C35258i.m140307c("inside", C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("\\."))));
        C35258i.a aVarM140292e = AbstractC35256g.m140292e(AbstractC35256g.m140299l(c35258i, "clike"), "csharp", C35258i.m140316m("keyword", C35258i.m140310g(Pattern.compile("\\b(?:abstract|add|alias|as|ascending|async|await|base|bool|break|byte|case|catch|char|checked|class|const|continue|decimal|default|delegate|descending|do|double|dynamic|else|enum|event|explicit|extern|false|finally|fixed|float|for|foreach|from|get|global|goto|group|if|implicit|in|int|interface|internal|into|is|join|let|lock|long|namespace|new|null|object|operator|orderby|out|override|params|partial|private|protected|public|readonly|ref|remove|return|sbyte|sealed|select|set|short|sizeof|stackalloc|static|string|struct|switch|this|throw|true|try|typeof|uint|ulong|unchecked|unsafe|ushort|using|value|var|virtual|void|volatile|where|while|yield)\\b"))), C35258i.m140316m(TypedValues.Custom.S_STRING, C35258i.m140312i(Pattern.compile("@(\"|')(?:\\1\\1|\\\\[\\s\\S]|(?!\\1)[^\\\\])*\\1"), false, true), C35258i.m140312i(Pattern.compile("(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*?\\1"), false, true)), C35258i.m140316m("class-name", C35258i.m140314k(Pattern.compile("\\b[A-Z]\\w*(?:\\.\\w+)*\\b(?=\\s+\\w+)"), false, false, null, aVarM140307c), C35258i.m140314k(Pattern.compile("(\\[)[A-Z]\\w*(?:\\.\\w+)*\\b"), true, false, null, aVarM140307c), C35258i.m140314k(Pattern.compile("(\\b(?:class|interface)\\s+[A-Z]\\w*(?:\\.\\w+)*\\s*:\\s*)[A-Z]\\w*(?:\\.\\w+)*\\b"), true, false, null, aVarM140307c), C35258i.m140314k(Pattern.compile("((?:\\b(?:class|interface|new)\\s+)|(?:catch\\s+\\())[A-Z]\\w*(?:\\.\\w+)*\\b"), true, false, null, aVarM140307c)), C35258i.m140316m(OPPOHomeBader.f139275e, C35258i.m140310g(Pattern.compile("\\b0x[\\da-f]+\\b|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)f?", 2))));
        AbstractC35256g.m140296i(aVarM140292e, "class-name", C35258i.m140316m("generic-method", C35258i.m140314k(Pattern.compile("\\w+\\s*<[^>\\r\\n]+?>\\s*(?=\\()"), false, false, null, C35258i.m140307c("inside", C35258i.m140316m("function", C35258i.m140310g(Pattern.compile("^\\w+"))), C35258i.m140316m("class-name", C35258i.m140314k(Pattern.compile("\\b[A-Z]\\w*(?:\\.\\w+)*\\b"), false, false, null, aVarM140307c)), AbstractC35256g.m140294g(aVarM140292e, "keyword"), C35258i.m140316m("punctuation", C35258i.m140310g(Pattern.compile("[<>(),.:]")))))), C35258i.m140316m("preprocessor", C35258i.m140314k(Pattern.compile("(^\\s*)#.*", 8), true, false, "property", C35258i.m140307c("inside", C35258i.m140316m("directive", C35258i.m140313j(Pattern.compile("(\\s*#)\\b(?:define|elif|else|endif|endregion|error|if|line|pragma|region|undef|warning)\\b"), true, false, "keyword"))))));
        return aVarM140292e;
    }
}
