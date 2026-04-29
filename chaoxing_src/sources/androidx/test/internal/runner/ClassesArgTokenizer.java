package androidx.test.internal.runner;

import android.text.TextUtils;
import androidx.test.internal.runner.RunnerArgs;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ClassesArgTokenizer {
    private static final String TAG = "ClassesArgTokenizer";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ClassTokenizerState extends TokenizerState {
        private ClassTokenizerState(List<RunnerArgs.TestArg> testArgs, String input, int pos) {
            super(testArgs, input, pos);
        }

        @Override // androidx.test.internal.runner.ClassesArgTokenizer.TokenizerState
        public TokenizerState parse() {
            while (this.pos < this.input.length()) {
                if (this.input.charAt(this.pos) == '#') {
                    return new MethodTokenizerState(this.testArgs, this.input, this.pos + 1, this.input.substring(this.startTokenPos, this.pos)).parse();
                }
                if (this.input.charAt(this.pos) == ',') {
                    this.testArgs.add(new RunnerArgs.TestArg(this.input.substring(this.startTokenPos, this.pos)));
                    return new ClassTokenizerState(this.testArgs, this.input, this.pos + 1);
                }
                this.pos++;
            }
            int i11 = this.pos;
            int i12 = this.startTokenPos;
            if (i11 <= i12) {
                return null;
            }
            this.testArgs.add(new RunnerArgs.TestArg(this.input.substring(i12, i11)));
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MethodTokenizerState extends TokenizerState {
        private final String className;

        @Override // androidx.test.internal.runner.ClassesArgTokenizer.TokenizerState
        public TokenizerState parse() {
            while (true) {
                if (this.pos >= this.input.length()) {
                    int i11 = this.pos;
                    int i12 = this.startTokenPos;
                    if (i11 > i12) {
                        this.testArgs.add(new RunnerArgs.TestArg(this.className, this.input.substring(i12, i11)));
                    }
                    return null;
                }
                if (this.input.charAt(this.pos) == ',') {
                    this.testArgs.add(new RunnerArgs.TestArg(this.className, this.input.substring(this.startTokenPos, this.pos)));
                    return new ClassTokenizerState(this.testArgs, this.input, this.pos + 1).parse();
                }
                if (this.input.charAt(this.pos) == '[') {
                    int iIndexOf = this.input.indexOf(93, this.pos);
                    this.pos = iIndexOf;
                    if (iIndexOf <= 0) {
                        throw new IllegalStateException("Could not find closing param ] in input " + this.input);
                    }
                }
                if (this.input.charAt(this.pos) == '(') {
                    int iIndexOf2 = this.input.indexOf(41, this.pos);
                    this.pos = iIndexOf2;
                    if (iIndexOf2 <= 0) {
                        throw new IllegalStateException("Could not find closing param ) in input " + this.input);
                    }
                }
                this.pos++;
            }
        }

        public MethodTokenizerState(List<RunnerArgs.TestArg> testArgs, String input, int pos, String className) {
            super(testArgs, input, pos);
            this.className = className;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class TokenizerState {
        protected final String input;
        protected int pos;
        protected final int startTokenPos;
        protected final List<RunnerArgs.TestArg> testArgs;

        public abstract TokenizerState parse();

        public TokenizerState(List<RunnerArgs.TestArg> testArgs, String input, int pos) {
            this.testArgs = testArgs;
            this.input = input;
            this.pos = pos;
            this.startTokenPos = pos;
        }
    }

    public static List<RunnerArgs.TestArg> parse(String input) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(input)) {
            for (TokenizerState classTokenizerState = new ClassTokenizerState(arrayList, input, 0); classTokenizerState != null; classTokenizerState = classTokenizerState.parse()) {
            }
        }
        return arrayList;
    }

    private ClassesArgTokenizer() {
    }
}
