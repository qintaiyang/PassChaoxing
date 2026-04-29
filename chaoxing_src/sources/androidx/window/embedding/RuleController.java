package androidx.window.embedding;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.XmlRes;
import androidx.window.embedding.EmbeddingBackend;
import java.io.IOException;
import java.util.Set;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParserException;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RuleController {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final EmbeddingBackend embeddingBackend;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @InterfaceC38930o
        @NotNull
        public final RuleController getInstance(@NotNull Context context) {
            C35645f0.m144276p(context, "context");
            Context applicationContext = context.getApplicationContext();
            EmbeddingBackend.Companion companion = EmbeddingBackend.Companion;
            C35645f0.m144275o(applicationContext, "applicationContext");
            return new RuleController(companion.getInstance(applicationContext));
        }

        @InterfaceC38930o
        @NotNull
        public final Set<EmbeddingRule> parseRules(@NotNull Context context, @XmlRes int i11) throws XmlPullParserException, Resources.NotFoundException, IOException {
            C35645f0.m144276p(context, "context");
            RuleParser ruleParser = RuleParser.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            C35645f0.m144275o(applicationContext, "context.applicationContext");
            Set<EmbeddingRule> rules$window_release = ruleParser.parseRules$window_release(applicationContext, i11);
            return rules$window_release == null ? C35424v1.m143436k() : rules$window_release;
        }
    }

    public RuleController(@NotNull EmbeddingBackend embeddingBackend) {
        C35645f0.m144276p(embeddingBackend, "embeddingBackend");
        this.embeddingBackend = embeddingBackend;
    }

    @InterfaceC38930o
    @NotNull
    public static final RuleController getInstance(@NotNull Context context) {
        return Companion.getInstance(context);
    }

    @InterfaceC38930o
    @NotNull
    public static final Set<EmbeddingRule> parseRules(@NotNull Context context, @XmlRes int i11) {
        return Companion.parseRules(context, i11);
    }

    public final void addRule(@NotNull EmbeddingRule rule) {
        C35645f0.m144276p(rule, "rule");
        this.embeddingBackend.addRule(rule);
    }

    public final void clearRules() {
        this.embeddingBackend.setRules(C35424v1.m143436k());
    }

    @NotNull
    public final Set<EmbeddingRule> getRules() {
        return this.embeddingBackend.getRules();
    }

    public final void removeRule(@NotNull EmbeddingRule rule) {
        C35645f0.m144276p(rule, "rule");
        this.embeddingBackend.removeRule(rule);
    }

    public final void setRules(@NotNull Set<? extends EmbeddingRule> rules) {
        C35645f0.m144276p(rules, "rules");
        this.embeddingBackend.setRules(rules);
    }
}
