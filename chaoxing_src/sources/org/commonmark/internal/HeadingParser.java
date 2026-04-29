package org.commonmark.internal;

import org.commonmark.internal.util.Parsing;
import org.commonmark.node.Block;
import org.commonmark.node.Heading;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.block.AbstractBlockParser;
import org.commonmark.parser.block.AbstractBlockParserFactory;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HeadingParser extends AbstractBlockParser {
    private final Heading block;
    private final String content;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Factory extends AbstractBlockParserFactory {
        @Override // org.commonmark.parser.block.BlockParserFactory
        public BlockStart tryStart(ParserState parserState, MatchedBlockParser matchedBlockParser) {
            CharSequence paragraphContent;
            if (parserState.getIndent() >= Parsing.CODE_BLOCK_INDENT) {
                return BlockStart.none();
            }
            CharSequence line = parserState.getLine();
            int nextNonSpaceIndex = parserState.getNextNonSpaceIndex();
            HeadingParser atxHeading = HeadingParser.getAtxHeading(line, nextNonSpaceIndex);
            if (atxHeading == null) {
                int setextHeadingLevel = HeadingParser.getSetextHeadingLevel(line, nextNonSpaceIndex);
                if (setextHeadingLevel > 0 && (paragraphContent = matchedBlockParser.getParagraphContent()) != null) {
                    return BlockStart.m158101of(new HeadingParser(setextHeadingLevel, paragraphContent.toString())).atIndex(line.length()).replaceActiveBlockParser();
                }
                return BlockStart.none();
            }
            return BlockStart.m158101of(atxHeading).atIndex(line.length());
        }
    }

    @Override // org.commonmark.parser.block.BlockParser
    public Block getBlock() {
        return this.block;
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void parseInlines(InlineParser inlineParser) {
        inlineParser.parse(this.content, this.block);
    }

    public HeadingParser(int i11, String str) {
        Heading heading = new Heading();
        this.block = heading;
        heading.setLevel(i11);
        this.content = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HeadingParser getAtxHeading(CharSequence charSequence, int i11) {
        int iSkip = Parsing.skip('#', charSequence, i11, charSequence.length()) - i11;
        if (iSkip == 0 || iSkip > 6) {
            return null;
        }
        int i12 = i11 + iSkip;
        if (i12 >= charSequence.length()) {
            return new HeadingParser(iSkip, "");
        }
        char cCharAt = charSequence.charAt(i12);
        if (cCharAt != ' ' && cCharAt != '\t') {
            return null;
        }
        int iSkipSpaceTabBackwards = Parsing.skipSpaceTabBackwards(charSequence, charSequence.length() - 1, i12);
        int iSkipBackwards = Parsing.skipBackwards('#', charSequence, iSkipSpaceTabBackwards, i12);
        int iSkipSpaceTabBackwards2 = Parsing.skipSpaceTabBackwards(charSequence, iSkipBackwards, i12);
        if (iSkipSpaceTabBackwards2 != iSkipBackwards) {
            return new HeadingParser(iSkip, charSequence.subSequence(i12, iSkipSpaceTabBackwards2 + 1).toString());
        }
        return new HeadingParser(iSkip, charSequence.subSequence(i12, iSkipSpaceTabBackwards + 1).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getSetextHeadingLevel(CharSequence charSequence, int i11) {
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt != '-') {
            if (cCharAt == '=') {
                if (isSetextHeadingRest(charSequence, i11 + 1, C32947a.f126952h)) {
                    return 1;
                }
            } else {
                return 0;
            }
        }
        if (isSetextHeadingRest(charSequence, i11 + 1, '-')) {
            return 2;
        }
        return 0;
    }

    private static boolean isSetextHeadingRest(CharSequence charSequence, int i11, char c11) {
        if (Parsing.skipSpaceTab(charSequence, Parsing.skip(c11, charSequence, i11, charSequence.length()), charSequence.length()) >= charSequence.length()) {
            return true;
        }
        return false;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public BlockContinue tryContinue(ParserState parserState) {
        return BlockContinue.none();
    }
}
