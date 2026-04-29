package org.commonmark.internal;

import org.commonmark.internal.util.Parsing;
import org.commonmark.node.Block;
import org.commonmark.node.BulletList;
import org.commonmark.node.ListBlock;
import org.commonmark.node.ListItem;
import org.commonmark.node.OrderedList;
import org.commonmark.parser.block.AbstractBlockParser;
import org.commonmark.parser.block.AbstractBlockParserFactory;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockParser;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ListBlockParser extends AbstractBlockParser {
    private final ListBlock block;
    private boolean hadBlankLine;
    private int linesAfterBlank;

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public boolean isContainer() {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Factory extends AbstractBlockParserFactory {
        @Override // org.commonmark.parser.block.BlockParserFactory
        public BlockStart tryStart(ParserState parserState, MatchedBlockParser matchedBlockParser) {
            boolean z11;
            BlockParser matchedBlockParser2 = matchedBlockParser.getMatchedBlockParser();
            if (parserState.getIndent() >= Parsing.CODE_BLOCK_INDENT) {
                return BlockStart.none();
            }
            int nextNonSpaceIndex = parserState.getNextNonSpaceIndex();
            int column = parserState.getColumn() + parserState.getIndent();
            if (matchedBlockParser.getParagraphContent() != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            ListData list = ListBlockParser.parseList(parserState.getLine(), nextNonSpaceIndex, column, z11);
            if (list == null) {
                return BlockStart.none();
            }
            int i11 = list.contentColumn;
            ListItemParser listItemParser = new ListItemParser(i11 - parserState.getColumn());
            if ((matchedBlockParser2 instanceof ListBlockParser) && ListBlockParser.listsMatch((ListBlock) matchedBlockParser2.getBlock(), list.listBlock)) {
                return BlockStart.m158101of(listItemParser).atColumn(i11);
            }
            ListBlockParser listBlockParser = new ListBlockParser(list.listBlock);
            list.listBlock.setTight(true);
            return BlockStart.m158101of(listBlockParser, listItemParser).atColumn(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ListData {
        final int contentColumn;
        final ListBlock listBlock;

        public ListData(ListBlock listBlock, int i11) {
            this.listBlock = listBlock;
            this.contentColumn = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ListMarkerData {
        final int indexAfterMarker;
        final ListBlock listBlock;

        public ListMarkerData(ListBlock listBlock, int i11) {
            this.listBlock = listBlock;
            this.indexAfterMarker = i11;
        }
    }

    private static boolean equals(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean listsMatch(ListBlock listBlock, ListBlock listBlock2) {
        if ((listBlock instanceof BulletList) && (listBlock2 instanceof BulletList)) {
            return equals(Character.valueOf(((BulletList) listBlock).getBulletMarker()), Character.valueOf(((BulletList) listBlock2).getBulletMarker()));
        }
        if ((listBlock instanceof OrderedList) && (listBlock2 instanceof OrderedList)) {
            return equals(Character.valueOf(((OrderedList) listBlock).getDelimiter()), Character.valueOf(((OrderedList) listBlock2).getDelimiter()));
        }
        return false;
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public boolean canContain(Block block) {
        if (!(block instanceof ListItem)) {
            return false;
        }
        if (this.hadBlankLine && this.linesAfterBlank == 1) {
            this.block.setTight(false);
            this.hadBlankLine = false;
        }
        return true;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public Block getBlock() {
        return this.block;
    }

    public ListBlockParser(ListBlock listBlock) {
        this.block = listBlock;
    }

    private static boolean isSpaceTabOrEnd(CharSequence charSequence, int i11) {
        char cCharAt;
        if (i11 >= charSequence.length() || (cCharAt = charSequence.charAt(i11)) == '\t' || cCharAt == ' ') {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ListData parseList(CharSequence charSequence, int i11, int i12, boolean z11) {
        boolean z12;
        ListMarkerData listMarker = parseListMarker(charSequence, i11);
        if (listMarker == null) {
            return null;
        }
        ListBlock listBlock = listMarker.listBlock;
        int i13 = listMarker.indexAfterMarker;
        int i14 = i12 + (i13 - i11);
        int length = charSequence.length();
        int iColumnsToNextTabStop = i14;
        while (true) {
            if (i13 < length) {
                char cCharAt = charSequence.charAt(i13);
                if (cCharAt == '\t') {
                    iColumnsToNextTabStop += Parsing.columnsToNextTabStop(iColumnsToNextTabStop);
                } else if (cCharAt == ' ') {
                    iColumnsToNextTabStop++;
                } else {
                    z12 = true;
                    break;
                }
                i13++;
            } else {
                z12 = false;
                break;
            }
        }
        if (z11 && (((listBlock instanceof OrderedList) && ((OrderedList) listBlock).getStartNumber() != 1) || !z12)) {
            return null;
        }
        if (!z12 || iColumnsToNextTabStop - i14 > Parsing.CODE_BLOCK_INDENT) {
            iColumnsToNextTabStop = i14 + 1;
        }
        return new ListData(listBlock, iColumnsToNextTabStop);
    }

    private static ListMarkerData parseListMarker(CharSequence charSequence, int i11) {
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return parseOrderedList(charSequence, i11);
        }
        int i12 = i11 + 1;
        if (isSpaceTabOrEnd(charSequence, i12)) {
            BulletList bulletList = new BulletList();
            bulletList.setBulletMarker(cCharAt);
            return new ListMarkerData(bulletList, i12);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ListMarkerData parseOrderedList(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        for (int i13 = i11; i13 < length; i13++) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt != ')' && cCharAt != '.') {
                switch (cCharAt) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        i12++;
                        if (i12 > 9) {
                            return null;
                        }
                    default:
                        return null;
                }
                while (i13 < length) {
                }
            } else {
                if (i12 >= 1) {
                    int i14 = i13 + 1;
                    if (isSpaceTabOrEnd(charSequence, i14)) {
                        String string = charSequence.subSequence(i11, i13).toString();
                        OrderedList orderedList = new OrderedList();
                        orderedList.setStartNumber(Integer.parseInt(string));
                        orderedList.setDelimiter(cCharAt);
                        return new ListMarkerData(orderedList, i14);
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public BlockContinue tryContinue(ParserState parserState) {
        if (parserState.isBlank()) {
            this.hadBlankLine = true;
            this.linesAfterBlank = 0;
        } else if (this.hadBlankLine) {
            this.linesAfterBlank++;
        }
        return BlockContinue.atIndex(parserState.getIndex());
    }
}
