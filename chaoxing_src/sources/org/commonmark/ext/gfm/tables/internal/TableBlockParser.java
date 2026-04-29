package org.commonmark.ext.gfm.tables.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Block;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.block.AbstractBlockParser;
import org.commonmark.parser.block.AbstractBlockParserFactory;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TableBlockParser extends AbstractBlockParser {
    private final TableBlock block;
    private final List<CharSequence> bodyLines;
    private final List<TableCell.Alignment> columns;
    private final List<String> headerCells;
    private boolean nextIsSeparatorLine;

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public boolean canHaveLazyContinuationLines() {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Factory extends AbstractBlockParserFactory {
        @Override // org.commonmark.parser.block.BlockParserFactory
        public BlockStart tryStart(ParserState parserState, MatchedBlockParser matchedBlockParser) {
            List separator;
            CharSequence line = parserState.getLine();
            CharSequence paragraphContent = matchedBlockParser.getParagraphContent();
            if (paragraphContent != null && paragraphContent.toString().contains("|") && !paragraphContent.toString().contains("\n") && (separator = TableBlockParser.parseSeparator(line.subSequence(parserState.getIndex(), line.length()))) != null && !separator.isEmpty()) {
                List listSplit = TableBlockParser.split(paragraphContent);
                if (separator.size() >= listSplit.size()) {
                    return BlockStart.m158101of(new TableBlockParser(separator, listSplit)).atIndex(parserState.getIndex()).replaceActiveBlockParser();
                }
            }
            return BlockStart.none();
        }
    }

    private TableBlockParser(List<TableCell.Alignment> list, List<String> list2) {
        this.block = new TableBlock();
        this.bodyLines = new ArrayList();
        this.nextIsSeparatorLine = true;
        this.columns = list;
        this.headerCells = list2;
    }

    private static TableCell.Alignment getAlignment(boolean z11, boolean z12) {
        if (z11 && z12) {
            return TableCell.Alignment.CENTER;
        }
        if (z11) {
            return TableCell.Alignment.LEFT;
        }
        if (z12) {
            return TableCell.Alignment.RIGHT;
        }
        return null;
    }

    private TableCell parseCell(String str, int i11, InlineParser inlineParser) {
        TableCell tableCell = new TableCell();
        if (i11 < this.columns.size()) {
            tableCell.setAlignment(this.columns.get(i11));
        }
        inlineParser.parse(str.trim(), tableCell);
        return tableCell;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<TableCell.Alignment> parseSeparator(CharSequence charSequence) {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        boolean z12 = false;
        while (true) {
            int i12 = 0;
            while (i11 < charSequence.length()) {
                char cCharAt = charSequence.charAt(i11);
                if (cCharAt == '\t' || cCharAt == ' ') {
                    i11++;
                } else {
                    boolean z13 = true;
                    if (cCharAt == '-' || cCharAt == ':') {
                        if (i12 == 0 && !arrayList.isEmpty()) {
                            return null;
                        }
                        if (cCharAt == ':') {
                            i11++;
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z14 = false;
                        while (i11 < charSequence.length() && charSequence.charAt(i11) == '-') {
                            i11++;
                            z14 = true;
                        }
                        if (!z14) {
                            return null;
                        }
                        if (i11 >= charSequence.length() || charSequence.charAt(i11) != ':') {
                            z13 = false;
                        } else {
                            i11++;
                        }
                        arrayList.add(getAlignment(z11, z13));
                    } else {
                        if (cCharAt != '|') {
                            return null;
                        }
                        i11++;
                        i12++;
                        if (i12 > 1) {
                            return null;
                        }
                        z12 = true;
                    }
                }
            }
            if (z12) {
                return arrayList;
            }
            return null;
        }
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void addLine(CharSequence charSequence) {
        if (this.nextIsSeparatorLine) {
            this.nextIsSeparatorLine = false;
        } else {
            this.bodyLines.add(charSequence);
        }
    }

    @Override // org.commonmark.parser.block.BlockParser
    public Block getBlock() {
        return this.block;
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void parseInlines(InlineParser inlineParser) {
        int size = this.headerCells.size();
        TableHead tableHead = new TableHead();
        this.block.appendChild(tableHead);
        TableRow tableRow = new TableRow();
        tableHead.appendChild(tableRow);
        for (int i11 = 0; i11 < size; i11++) {
            TableCell cell = parseCell(this.headerCells.get(i11), i11, inlineParser);
            cell.setHeader(true);
            tableRow.appendChild(cell);
        }
        Iterator<CharSequence> it = this.bodyLines.iterator();
        TableBody tableBody = null;
        while (it.hasNext()) {
            List<String> listSplit = split(it.next());
            TableRow tableRow2 = new TableRow();
            int i12 = 0;
            while (i12 < size) {
                tableRow2.appendChild(parseCell(i12 < listSplit.size() ? listSplit.get(i12) : "", i12, inlineParser));
                i12++;
            }
            if (tableBody == null) {
                tableBody = new TableBody();
                this.block.appendChild(tableBody);
            }
            tableBody.appendChild(tableRow2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> split(CharSequence charSequence) {
        String strTrim = charSequence.toString().trim();
        if (strTrim.startsWith("|")) {
            strTrim = strTrim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < strTrim.length()) {
            char cCharAt = strTrim.charAt(i11);
            if (cCharAt != '\\') {
                if (cCharAt != '|') {
                    sb2.append(cCharAt);
                } else {
                    arrayList.add(sb2.toString());
                    sb2.setLength(0);
                }
            } else {
                int i12 = i11 + 1;
                if (i12 < strTrim.length() && strTrim.charAt(i12) == '|') {
                    sb2.append('|');
                    i11 = i12;
                } else {
                    sb2.append('\\');
                }
            }
            i11++;
        }
        if (sb2.length() > 0) {
            arrayList.add(sb2.toString());
        }
        return arrayList;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public BlockContinue tryContinue(ParserState parserState) {
        if (parserState.getLine().toString().contains("|")) {
            return BlockContinue.atIndex(parserState.getIndex());
        }
        return BlockContinue.none();
    }
}
