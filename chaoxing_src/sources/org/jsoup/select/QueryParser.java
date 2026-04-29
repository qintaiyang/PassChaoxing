package org.jsoup.select;

import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.C36700v0;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.TokenQueue;
import org.jsoup.select.CombiningEvaluator;
import org.jsoup.select.Evaluator;
import org.jsoup.select.Selector;
import org.jsoup.select.StructuralEvaluator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class QueryParser {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final List<Evaluator> evals = new ArrayList();
    private final String query;

    /* renamed from: tq */
    private final TokenQueue f141351tq;
    private static final char[] combinators = {',', C36700v0.f136562f, '+', '~', C34207e.f129636e};
    private static final String[] AttributeEvals = {"=", "!=", "^=", "$=", "*=", "~="};
    private static final Pattern NTH_AB = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    private static final Pattern NTH_B = Pattern.compile("([+-])?(\\d+)");

    public static Evaluator parse(String str) {
        try {
            return new QueryParser(str).parse();
        } catch (IllegalArgumentException e11) {
            throw new Selector.SelectorParseException(e11.getMessage());
        }
    }

    private void allElements() {
        this.evals.add(new Evaluator.AllElements());
    }

    private void byAttribute() {
        TokenQueue tokenQueue = new TokenQueue(this.f141351tq.chompBalanced('[', ']'));
        String strConsumeToAny = tokenQueue.consumeToAny(AttributeEvals);
        Validate.notEmpty(strConsumeToAny);
        tokenQueue.consumeWhitespace();
        if (tokenQueue.isEmpty()) {
            if (strConsumeToAny.startsWith("^")) {
                this.evals.add(new Evaluator.AttributeStarting(strConsumeToAny.substring(1)));
                return;
            } else {
                this.evals.add(new Evaluator.Attribute(strConsumeToAny));
                return;
            }
        }
        if (tokenQueue.matchChomp("=")) {
            this.evals.add(new Evaluator.AttributeWithValue(strConsumeToAny, tokenQueue.remainder()));
            return;
        }
        if (tokenQueue.matchChomp("!=")) {
            this.evals.add(new Evaluator.AttributeWithValueNot(strConsumeToAny, tokenQueue.remainder()));
            return;
        }
        if (tokenQueue.matchChomp("^=")) {
            this.evals.add(new Evaluator.AttributeWithValueStarting(strConsumeToAny, tokenQueue.remainder()));
            return;
        }
        if (tokenQueue.matchChomp("$=")) {
            this.evals.add(new Evaluator.AttributeWithValueEnding(strConsumeToAny, tokenQueue.remainder()));
        } else if (tokenQueue.matchChomp("*=")) {
            this.evals.add(new Evaluator.AttributeWithValueContaining(strConsumeToAny, tokenQueue.remainder()));
        } else {
            if (!tokenQueue.matchChomp("~=")) {
                throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.query, tokenQueue.remainder());
            }
            this.evals.add(new Evaluator.AttributeWithValueMatching(strConsumeToAny, Pattern.compile(tokenQueue.remainder())));
        }
    }

    private void byClass() {
        String strConsumeCssIdentifier = this.f141351tq.consumeCssIdentifier();
        Validate.notEmpty(strConsumeCssIdentifier);
        this.evals.add(new Evaluator.Class(strConsumeCssIdentifier.trim()));
    }

    private void byId() {
        String strConsumeCssIdentifier = this.f141351tq.consumeCssIdentifier();
        Validate.notEmpty(strConsumeCssIdentifier);
        this.evals.add(new Evaluator.C38540Id(strConsumeCssIdentifier));
    }

    private void byTag() {
        String strNormalize = Normalizer.normalize(this.f141351tq.consumeElementSelector());
        Validate.notEmpty(strNormalize);
        if (strNormalize.startsWith("*|")) {
            this.evals.add(new CombiningEvaluator.C38539Or(new Evaluator.Tag(strNormalize.substring(2)), new Evaluator.TagEndsWith(strNormalize.replace("*|", Constants.COLON_SEPARATOR))));
        } else {
            if (strNormalize.contains("|")) {
                strNormalize = strNormalize.replace("|", Constants.COLON_SEPARATOR);
            }
            this.evals.add(new Evaluator.Tag(strNormalize));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void combinator(char c11) {
        Evaluator and;
        Evaluator evaluator;
        boolean z11;
        Evaluator and2;
        Evaluator evaluator2;
        CombiningEvaluator.C38539Or c38539Or;
        this.f141351tq.consumeWhitespace();
        Evaluator evaluator3 = parse(consumeSubQuery());
        if (this.evals.size() == 1) {
            and = this.evals.get(0);
            if ((and instanceof CombiningEvaluator.C38539Or) && c11 != ',') {
                evaluator = and;
                and = ((CombiningEvaluator.C38539Or) and).rightMostEvaluator();
                z11 = true;
            }
            this.evals.clear();
            if (c11 != ' ') {
                and2 = new CombiningEvaluator.And(new StructuralEvaluator.Parent(and), evaluator3);
            } else if (c11 == '>') {
                and2 = new CombiningEvaluator.And(new StructuralEvaluator.ImmediateParent(and), evaluator3);
            } else if (c11 == '~') {
                and2 = new CombiningEvaluator.And(new StructuralEvaluator.PreviousSibling(and), evaluator3);
            } else {
                if (c11 != '+') {
                    if (c11 != ',') {
                        throw new Selector.SelectorParseException("Unknown combinator '%s'", Character.valueOf(c11));
                    }
                    if (and instanceof CombiningEvaluator.C38539Or) {
                        c38539Or = (CombiningEvaluator.C38539Or) and;
                    } else {
                        CombiningEvaluator.C38539Or c38539Or2 = new CombiningEvaluator.C38539Or();
                        c38539Or2.add(and);
                        c38539Or = c38539Or2;
                    }
                    c38539Or.add(evaluator3);
                    evaluator2 = c38539Or;
                    if (z11) {
                        ((CombiningEvaluator.C38539Or) evaluator).replaceRightMostEvaluator(evaluator2);
                    } else {
                        evaluator = evaluator2;
                    }
                    this.evals.add(evaluator);
                }
                and2 = new CombiningEvaluator.And(new StructuralEvaluator.ImmediatePreviousSibling(and), evaluator3);
            }
            evaluator2 = and2;
            if (z11) {
            }
            this.evals.add(evaluator);
        }
        and = new CombiningEvaluator.And(this.evals);
        evaluator = and;
        z11 = false;
        this.evals.clear();
        if (c11 != ' ') {
        }
        evaluator2 = and2;
        if (z11) {
        }
        this.evals.add(evaluator);
    }

    private int consumeIndex() {
        String strTrim = this.f141351tq.chompTo(")").trim();
        Validate.isTrue(StringUtil.isNumeric(strTrim), "Index must be numeric");
        return Integer.parseInt(strTrim);
    }

    private void contains(boolean z11) {
        String str = z11 ? ":containsOwn" : ":contains";
        this.f141351tq.consume(str);
        String strUnescape = TokenQueue.unescape(this.f141351tq.chompBalanced('(', ')'));
        Validate.notEmpty(strUnescape, str + "(text) query must not be empty");
        this.evals.add(z11 ? new Evaluator.ContainsOwnText(strUnescape) : new Evaluator.ContainsText(strUnescape));
    }

    private void containsData() {
        this.f141351tq.consume(":containsData");
        String strUnescape = TokenQueue.unescape(this.f141351tq.chompBalanced('(', ')'));
        Validate.notEmpty(strUnescape, ":containsData(text) query must not be empty");
        this.evals.add(new Evaluator.ContainsData(strUnescape));
    }

    private void containsWholeText(boolean z11) {
        String str = z11 ? ":containsWholeOwnText" : ":containsWholeText";
        this.f141351tq.consume(str);
        String strUnescape = TokenQueue.unescape(this.f141351tq.chompBalanced('(', ')'));
        Validate.notEmpty(strUnescape, str + "(text) query must not be empty");
        this.evals.add(z11 ? new Evaluator.ContainsWholeOwnText(strUnescape) : new Evaluator.ContainsWholeText(strUnescape));
    }

    private void cssNthChild(boolean z11, boolean z12) throws NumberFormatException {
        String strNormalize = Normalizer.normalize(this.f141351tq.chompTo(")"));
        Matcher matcher = NTH_AB.matcher(strNormalize);
        Matcher matcher2 = NTH_B.matcher(strNormalize);
        int i11 = 2;
        int i12 = 1;
        if (!"odd".equals(strNormalize)) {
            if ("even".equals(strNormalize)) {
                i12 = 0;
            } else if (matcher.matches()) {
                int i13 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                i12 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                i11 = i13;
            } else {
                if (!matcher2.matches()) {
                    throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", strNormalize);
                }
                i12 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i11 = 0;
            }
        }
        if (z12) {
            if (z11) {
                this.evals.add(new Evaluator.IsNthLastOfType(i11, i12));
                return;
            } else {
                this.evals.add(new Evaluator.IsNthOfType(i11, i12));
                return;
            }
        }
        if (z11) {
            this.evals.add(new Evaluator.IsNthLastChild(i11, i12));
        } else {
            this.evals.add(new Evaluator.IsNthChild(i11, i12));
        }
    }

    private void findElements() throws NumberFormatException {
        if (this.f141351tq.matchChomp("#")) {
            byId();
            return;
        }
        if (this.f141351tq.matchChomp(C3734b.f7400h)) {
            byClass();
            return;
        }
        if (this.f141351tq.matchesWord() || this.f141351tq.matches("*|")) {
            byTag();
            return;
        }
        if (this.f141351tq.matches("[")) {
            byAttribute();
            return;
        }
        if (this.f141351tq.matchChomp("*")) {
            allElements();
            return;
        }
        if (this.f141351tq.matchChomp(":lt(")) {
            indexLessThan();
            return;
        }
        if (this.f141351tq.matchChomp(":gt(")) {
            indexGreaterThan();
            return;
        }
        if (this.f141351tq.matchChomp(":eq(")) {
            indexEquals();
            return;
        }
        if (this.f141351tq.matches(":has(")) {
            has();
            return;
        }
        if (this.f141351tq.matches(":contains(")) {
            contains(false);
            return;
        }
        if (this.f141351tq.matches(":containsOwn(")) {
            contains(true);
            return;
        }
        if (this.f141351tq.matches(":containsWholeText(")) {
            containsWholeText(false);
            return;
        }
        if (this.f141351tq.matches(":containsWholeOwnText(")) {
            containsWholeText(true);
            return;
        }
        if (this.f141351tq.matches(":containsData(")) {
            containsData();
            return;
        }
        if (this.f141351tq.matches(":matches(")) {
            matches(false);
            return;
        }
        if (this.f141351tq.matches(":matchesOwn(")) {
            matches(true);
            return;
        }
        if (this.f141351tq.matches(":matchesWholeText(")) {
            matchesWholeText(false);
            return;
        }
        if (this.f141351tq.matches(":matchesWholeOwnText(")) {
            matchesWholeText(true);
            return;
        }
        if (this.f141351tq.matches(":not(")) {
            not();
            return;
        }
        if (this.f141351tq.matchChomp(":nth-child(")) {
            cssNthChild(false, false);
            return;
        }
        if (this.f141351tq.matchChomp(":nth-last-child(")) {
            cssNthChild(true, false);
            return;
        }
        if (this.f141351tq.matchChomp(":nth-of-type(")) {
            cssNthChild(false, true);
            return;
        }
        if (this.f141351tq.matchChomp(":nth-last-of-type(")) {
            cssNthChild(true, true);
            return;
        }
        if (this.f141351tq.matchChomp(":first-child")) {
            this.evals.add(new Evaluator.IsFirstChild());
            return;
        }
        if (this.f141351tq.matchChomp(":last-child")) {
            this.evals.add(new Evaluator.IsLastChild());
            return;
        }
        if (this.f141351tq.matchChomp(":first-of-type")) {
            this.evals.add(new Evaluator.IsFirstOfType());
            return;
        }
        if (this.f141351tq.matchChomp(":last-of-type")) {
            this.evals.add(new Evaluator.IsLastOfType());
            return;
        }
        if (this.f141351tq.matchChomp(":only-child")) {
            this.evals.add(new Evaluator.IsOnlyChild());
            return;
        }
        if (this.f141351tq.matchChomp(":only-of-type")) {
            this.evals.add(new Evaluator.IsOnlyOfType());
            return;
        }
        if (this.f141351tq.matchChomp(":empty")) {
            this.evals.add(new Evaluator.IsEmpty());
        } else if (this.f141351tq.matchChomp(":root")) {
            this.evals.add(new Evaluator.IsRoot());
        } else {
            if (!this.f141351tq.matchChomp(":matchText")) {
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.query, this.f141351tq.remainder());
            }
            this.evals.add(new Evaluator.MatchText());
        }
    }

    private void has() {
        this.f141351tq.consume(":has");
        String strChompBalanced = this.f141351tq.chompBalanced('(', ')');
        Validate.notEmpty(strChompBalanced, ":has(selector) sub-select must not be empty");
        this.evals.add(new StructuralEvaluator.Has(parse(strChompBalanced)));
    }

    private void indexEquals() {
        this.evals.add(new Evaluator.IndexEquals(consumeIndex()));
    }

    private void indexGreaterThan() {
        this.evals.add(new Evaluator.IndexGreaterThan(consumeIndex()));
    }

    private void indexLessThan() {
        this.evals.add(new Evaluator.IndexLessThan(consumeIndex()));
    }

    private void matches(boolean z11) {
        String str = z11 ? ":matchesOwn" : ":matches";
        this.f141351tq.consume(str);
        String strChompBalanced = this.f141351tq.chompBalanced('(', ')');
        Validate.notEmpty(strChompBalanced, str + "(regex) query must not be empty");
        this.evals.add(z11 ? new Evaluator.MatchesOwn(Pattern.compile(strChompBalanced)) : new Evaluator.Matches(Pattern.compile(strChompBalanced)));
    }

    private void matchesWholeText(boolean z11) {
        String str = z11 ? ":matchesWholeOwnText" : ":matchesWholeText";
        this.f141351tq.consume(str);
        String strChompBalanced = this.f141351tq.chompBalanced('(', ')');
        Validate.notEmpty(strChompBalanced, str + "(regex) query must not be empty");
        this.evals.add(z11 ? new Evaluator.MatchesWholeOwnText(Pattern.compile(strChompBalanced)) : new Evaluator.MatchesWholeText(Pattern.compile(strChompBalanced)));
    }

    private void not() {
        this.f141351tq.consume(":not");
        String strChompBalanced = this.f141351tq.chompBalanced('(', ')');
        Validate.notEmpty(strChompBalanced, ":not(selector) subselect must not be empty");
        this.evals.add(new StructuralEvaluator.Not(parse(strChompBalanced)));
    }

    public String toString() {
        return this.query;
    }

    private QueryParser(String str) {
        Validate.notEmpty(str);
        String strTrim = str.trim();
        this.query = strTrim;
        this.f141351tq = new TokenQueue(strTrim);
    }

    private String consumeSubQuery() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        while (!this.f141351tq.isEmpty()) {
            if (this.f141351tq.matches("(")) {
                sbBorrowBuilder.append("(");
                sbBorrowBuilder.append(this.f141351tq.chompBalanced('(', ')'));
                sbBorrowBuilder.append(")");
            } else if (this.f141351tq.matches("[")) {
                sbBorrowBuilder.append("[");
                sbBorrowBuilder.append(this.f141351tq.chompBalanced('[', ']'));
                sbBorrowBuilder.append("]");
            } else if (this.f141351tq.matchesAny(combinators)) {
                if (sbBorrowBuilder.length() > 0) {
                    break;
                }
                this.f141351tq.consume();
            } else {
                sbBorrowBuilder.append(this.f141351tq.consume());
            }
        }
        return StringUtil.releaseBuilder(sbBorrowBuilder);
    }

    public Evaluator parse() throws NumberFormatException {
        this.f141351tq.consumeWhitespace();
        if (this.f141351tq.matchesAny(combinators)) {
            this.evals.add(new StructuralEvaluator.Root());
            combinator(this.f141351tq.consume());
        } else {
            findElements();
        }
        while (!this.f141351tq.isEmpty()) {
            boolean zConsumeWhitespace = this.f141351tq.consumeWhitespace();
            if (this.f141351tq.matchesAny(combinators)) {
                combinator(this.f141351tq.consume());
            } else if (zConsumeWhitespace) {
                combinator(C34207e.f129636e);
            } else {
                findElements();
            }
        }
        if (this.evals.size() == 1) {
            return this.evals.get(0);
        }
        return new CombiningEvaluator.And(this.evals);
    }
}
