package io.noties.markwon.ext.latex;

import androidx.annotation.NonNull;
import org.commonmark.internal.util.Parsing;
import org.commonmark.node.Block;
import org.commonmark.parser.block.AbstractBlockParser;
import org.commonmark.parser.block.AbstractBlockParserFactory;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34207e extends AbstractBlockParser {

    /* renamed from: d */
    public static final char f129635d = '$';

    /* renamed from: e */
    public static final char f129636e = ' ';

    /* renamed from: a */
    public final C34206d f129637a = new C34206d();

    /* renamed from: b */
    public final StringBuilder f129638b = new StringBuilder();

    /* renamed from: c */
    public final int f129639c;

    /* renamed from: b */
    public static int m137513b(char c11, @NonNull CharSequence charSequence, int i11, int i12) {
        for (int i13 = i11; i13 < i12; i13++) {
            if (c11 != charSequence.charAt(i13)) {
                return i13 - i11;
            }
        }
        return i12 - i11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.e$a */
    public static class a extends AbstractBlockParserFactory {
        @Override // org.commonmark.parser.block.BlockParserFactory
        public BlockStart tryStart(ParserState parserState, MatchedBlockParser matchedBlockParser) {
            if (parserState.getIndent() >= Parsing.CODE_BLOCK_INDENT) {
                return BlockStart.none();
            }
            int nextNonSpaceIndex = parserState.getNextNonSpaceIndex();
            CharSequence line = parserState.getLine();
            int length = line.length();
            int iM137513b = C34207e.m137513b('$', line, nextNonSpaceIndex, length);
            if (iM137513b < 2) {
                return BlockStart.none();
            }
            if (Parsing.skip(C34207e.f129636e, line, nextNonSpaceIndex + iM137513b, length) != length) {
                return BlockStart.none();
            }
            return BlockStart.m158101of(new C34207e(iM137513b)).atIndex(length + 1);
        }
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void addLine(CharSequence charSequence) {
        this.f129638b.append(charSequence);
        this.f129638b.append('\n');
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void closeBlock() {
        this.f129637a.m137510c(this.f129638b.toString());
    }

    @Override // org.commonmark.parser.block.BlockParser
    public Block getBlock() {
        return this.f129637a;
    }

    public C34207e(int i11) {
        this.f129639c = i11;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public BlockContinue tryContinue(ParserState parserState) {
        int nextNonSpaceIndex = parserState.getNextNonSpaceIndex();
        CharSequence line = parserState.getLine();
        int length = line.length();
        if (parserState.getIndent() < Parsing.CODE_BLOCK_INDENT) {
            int iM137513b = m137513b('$', line, nextNonSpaceIndex, length);
            int i11 = this.f129639c;
            if (iM137513b == i11 && Parsing.skip(f129636e, line, nextNonSpaceIndex + i11, length) == length) {
                return BlockContinue.finished();
            }
        }
        return BlockContinue.atIndex(parserState.getIndex());
    }
}
