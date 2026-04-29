package io.noties.markwon.ext.latex;

import org.commonmark.node.Block;
import org.commonmark.parser.block.AbstractBlockParser;
import org.commonmark.parser.block.AbstractBlockParserFactory;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34208f extends AbstractBlockParser {

    /* renamed from: a */
    public final C34206d f129640a = new C34206d();

    /* renamed from: b */
    public final StringBuilder f129641b = new StringBuilder();

    /* renamed from: c */
    public boolean f129642c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.ext.latex.f$a */
    public static class a extends AbstractBlockParserFactory {
        @Override // org.commonmark.parser.block.BlockParserFactory
        public BlockStart tryStart(ParserState parserState, MatchedBlockParser matchedBlockParser) {
            int length;
            CharSequence line = parserState.getLine();
            if (line != null) {
                length = line.length();
            } else {
                length = 0;
            }
            if (length > 1 && '$' == line.charAt(0) && '$' == line.charAt(1)) {
                return BlockStart.m158101of(new C34208f()).atIndex(parserState.getIndex() + 2);
            }
            return BlockStart.none();
        }
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void addLine(CharSequence charSequence) {
        if (this.f129641b.length() > 0) {
            this.f129641b.append('\n');
        }
        this.f129641b.append(charSequence);
        int length = this.f129641b.length();
        if (length > 1) {
            boolean z11 = '$' == this.f129641b.charAt(length + (-1)) && '$' == this.f129641b.charAt(length + (-2));
            this.f129642c = z11;
            if (z11) {
                this.f129641b.replace(length - 2, length, "");
            }
        }
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void closeBlock() {
        this.f129640a.m137511d(this.f129642c);
        this.f129640a.m137510c(this.f129641b.toString());
    }

    @Override // org.commonmark.parser.block.BlockParser
    public Block getBlock() {
        return this.f129640a;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public BlockContinue tryContinue(ParserState parserState) {
        return this.f129642c ? BlockContinue.finished() : BlockContinue.atIndex(parserState.getIndex());
    }
}
