package org.commonmark.ext.gfm.tables.internal;

import com.chaoxing.fanya.common.model.StudyStatistics;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Node;
import org.commonmark.renderer.html.HtmlNodeRendererContext;
import org.commonmark.renderer.html.HtmlWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TableHtmlNodeRenderer extends TableNodeRenderer {
    private final HtmlNodeRendererContext context;
    private final HtmlWriter htmlWriter;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.commonmark.ext.gfm.tables.internal.TableHtmlNodeRenderer$1 */
    public static /* synthetic */ class C383841 {
        static final /* synthetic */ int[] $SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment;

        static {
            int[] iArr = new int[TableCell.Alignment.values().length];
            $SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment = iArr;
            try {
                iArr[TableCell.Alignment.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment[TableCell.Alignment.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment[TableCell.Alignment.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static String getAlignValue(TableCell.Alignment alignment) {
        int i11 = C383841.$SwitchMap$org$commonmark$ext$gfm$tables$TableCell$Alignment[alignment.ordinal()];
        if (i11 == 1) {
            return StudyStatistics.LEFT;
        }
        if (i11 == 2) {
            return "center";
        }
        if (i11 == 3) {
            return StudyStatistics.RIGHT;
        }
        throw new IllegalStateException("Unknown alignment: " + alignment);
    }

    private Map<String, String> getAttributes(Node node, String str) {
        return this.context.extendAttributes(node, str, Collections.EMPTY_MAP);
    }

    @Override // org.commonmark.ext.gfm.tables.internal.TableNodeRenderer
    public void renderBlock(TableBlock tableBlock) throws IOException {
        this.htmlWriter.line();
        this.htmlWriter.tag("table", getAttributes(tableBlock, "table"));
        renderChildren(tableBlock);
        this.htmlWriter.tag("/table");
        this.htmlWriter.line();
    }

    @Override // org.commonmark.ext.gfm.tables.internal.TableNodeRenderer
    public void renderBody(TableBody tableBody) throws IOException {
        this.htmlWriter.line();
        this.htmlWriter.tag("tbody", getAttributes(tableBody, "tbody"));
        renderChildren(tableBody);
        this.htmlWriter.tag("/tbody");
        this.htmlWriter.line();
    }

    @Override // org.commonmark.ext.gfm.tables.internal.TableNodeRenderer
    public void renderHead(TableHead tableHead) throws IOException {
        this.htmlWriter.line();
        this.htmlWriter.tag("thead", getAttributes(tableHead, "thead"));
        renderChildren(tableHead);
        this.htmlWriter.tag("/thead");
        this.htmlWriter.line();
    }

    @Override // org.commonmark.ext.gfm.tables.internal.TableNodeRenderer
    public void renderRow(TableRow tableRow) throws IOException {
        this.htmlWriter.line();
        this.htmlWriter.tag("tr", getAttributes(tableRow, "tr"));
        renderChildren(tableRow);
        this.htmlWriter.tag("/tr");
        this.htmlWriter.line();
    }

    public TableHtmlNodeRenderer(HtmlNodeRendererContext htmlNodeRendererContext) {
        this.htmlWriter = htmlNodeRendererContext.getWriter();
        this.context = htmlNodeRendererContext;
    }

    private Map<String, String> getCellAttributes(TableCell tableCell, String str) {
        if (tableCell.getAlignment() != null) {
            return this.context.extendAttributes(tableCell, str, Collections.singletonMap("align", getAlignValue(tableCell.getAlignment())));
        }
        return this.context.extendAttributes(tableCell, str, Collections.EMPTY_MAP);
    }

    private void renderChildren(Node node) {
        Node firstChild = node.getFirstChild();
        while (firstChild != null) {
            Node next = firstChild.getNext();
            this.context.render(firstChild);
            firstChild = next;
        }
    }

    @Override // org.commonmark.ext.gfm.tables.internal.TableNodeRenderer, org.commonmark.renderer.NodeRenderer
    public /* bridge */ /* synthetic */ Set getNodeTypes() {
        return super.getNodeTypes();
    }

    @Override // org.commonmark.ext.gfm.tables.internal.TableNodeRenderer, org.commonmark.renderer.NodeRenderer
    public /* bridge */ /* synthetic */ void render(Node node) {
        super.render(node);
    }

    @Override // org.commonmark.ext.gfm.tables.internal.TableNodeRenderer
    public void renderCell(TableCell tableCell) throws IOException {
        String str;
        if (tableCell.isHeader()) {
            str = "th";
        } else {
            str = TimeDisplaySetting.TIME_DISPLAY;
        }
        this.htmlWriter.line();
        this.htmlWriter.tag(str, getCellAttributes(tableCell, str));
        renderChildren(tableCell);
        this.htmlWriter.tag("/" + str);
        this.htmlWriter.line();
    }
}
