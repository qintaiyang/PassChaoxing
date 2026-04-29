package org.commonmark.internal;

import java.util.ArrayList;
import java.util.List;
import org.commonmark.internal.util.Escaping;
import org.commonmark.internal.util.LinkScanner;
import org.commonmark.internal.util.Parsing;
import org.commonmark.node.LinkReferenceDefinition;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class LinkReferenceDefinitionParser {
    private String destination;
    private StringBuilder label;
    private String normalizedLabel;
    private StringBuilder title;
    private char titleDelimiter;
    private State state = State.START_DEFINITION;
    private final StringBuilder paragraph = new StringBuilder();
    private final List<LinkReferenceDefinition> definitions = new ArrayList();
    private boolean referenceValid = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        START_DEFINITION,
        LABEL,
        DESTINATION,
        START_TITLE,
        TITLE,
        PARAGRAPH
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.commonmark.internal.LinkReferenceDefinitionParser$1 */
    public static /* synthetic */ class C383861 {

        /* renamed from: $SwitchMap$org$commonmark$internal$LinkReferenceDefinitionParser$State */
        static final /* synthetic */ int[] f141292x496a1d35;

        static {
            int[] iArr = new int[State.values().length];
            f141292x496a1d35 = iArr;
            try {
                iArr[State.PARAGRAPH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f141292x496a1d35[State.START_DEFINITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f141292x496a1d35[State.LABEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f141292x496a1d35[State.DESTINATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f141292x496a1d35[State.START_TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f141292x496a1d35[State.TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private void finishReference() {
        if (this.referenceValid) {
            String strUnescapeString = Escaping.unescapeString(this.destination);
            StringBuilder sb2 = this.title;
            this.definitions.add(new LinkReferenceDefinition(this.normalizedLabel, strUnescapeString, sb2 != null ? Escaping.unescapeString(sb2.toString()) : null));
            this.label = null;
            this.referenceValid = false;
            this.normalizedLabel = null;
            this.destination = null;
            this.title = null;
        }
    }

    private int title(CharSequence charSequence, int i11) {
        int iScanLinkTitleContent = LinkScanner.scanLinkTitleContent(charSequence, i11, this.titleDelimiter);
        if (iScanLinkTitleContent == -1) {
            return -1;
        }
        this.title.append(charSequence.subSequence(i11, iScanLinkTitleContent));
        if (iScanLinkTitleContent >= charSequence.length()) {
            this.title.append('\n');
            return iScanLinkTitleContent;
        }
        int iSkipSpaceTab = Parsing.skipSpaceTab(charSequence, iScanLinkTitleContent + 1, charSequence.length());
        if (iSkipSpaceTab != charSequence.length()) {
            return -1;
        }
        this.referenceValid = true;
        finishReference();
        this.paragraph.setLength(0);
        this.state = State.START_DEFINITION;
        return iSkipSpaceTab;
    }

    public CharSequence getParagraphContent() {
        return this.paragraph;
    }

    public State getState() {
        return this.state;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[LOOP:0: B:6:0x0015->B:23:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parse(CharSequence charSequence) {
        if (this.paragraph.length() != 0) {
            this.paragraph.append('\n');
        }
        this.paragraph.append(charSequence);
        int iStartDefinition = 0;
        while (iStartDefinition < charSequence.length()) {
            switch (C383861.f141292x496a1d35[this.state.ordinal()]) {
                case 1:
                    return;
                case 2:
                    iStartDefinition = startDefinition(charSequence, iStartDefinition);
                    if (iStartDefinition != -1) {
                        this.state = State.PARAGRAPH;
                        return;
                    }
                case 3:
                    iStartDefinition = label(charSequence, iStartDefinition);
                    if (iStartDefinition != -1) {
                    }
                    break;
                case 4:
                    iStartDefinition = destination(charSequence, iStartDefinition);
                    if (iStartDefinition != -1) {
                    }
                    break;
                case 5:
                    iStartDefinition = startTitle(charSequence, iStartDefinition);
                    if (iStartDefinition != -1) {
                    }
                    break;
                case 6:
                    iStartDefinition = title(charSequence, iStartDefinition);
                    if (iStartDefinition != -1) {
                    }
                    break;
                default:
                    if (iStartDefinition != -1) {
                    }
                    break;
            }
        }
    }

    private int destination(CharSequence charSequence, int i11) {
        String string;
        int iSkipSpaceTab = Parsing.skipSpaceTab(charSequence, i11, charSequence.length());
        int iScanLinkDestination = LinkScanner.scanLinkDestination(charSequence, iSkipSpaceTab);
        if (iScanLinkDestination == -1) {
            return -1;
        }
        if (charSequence.charAt(iSkipSpaceTab) == '<') {
            string = charSequence.subSequence(iSkipSpaceTab + 1, iScanLinkDestination - 1).toString();
        } else {
            string = charSequence.subSequence(iSkipSpaceTab, iScanLinkDestination).toString();
        }
        this.destination = string;
        int iSkipSpaceTab2 = Parsing.skipSpaceTab(charSequence, iScanLinkDestination, charSequence.length());
        if (iSkipSpaceTab2 >= charSequence.length()) {
            this.referenceValid = true;
            this.paragraph.setLength(0);
        } else if (iSkipSpaceTab2 == iScanLinkDestination) {
            return -1;
        }
        this.state = State.START_TITLE;
        return iSkipSpaceTab2;
    }

    private int label(CharSequence charSequence, int i11) {
        int i12;
        int iScanLinkLabelContent = LinkScanner.scanLinkLabelContent(charSequence, i11);
        if (iScanLinkLabelContent == -1) {
            return -1;
        }
        this.label.append(charSequence, i11, iScanLinkLabelContent);
        if (iScanLinkLabelContent >= charSequence.length()) {
            this.label.append('\n');
            return iScanLinkLabelContent;
        }
        if (charSequence.charAt(iScanLinkLabelContent) != ']' || (i12 = iScanLinkLabelContent + 1) >= charSequence.length() || charSequence.charAt(i12) != ':' || this.label.length() > 999) {
            return -1;
        }
        String strNormalizeLabelContent = Escaping.normalizeLabelContent(this.label.toString());
        if (strNormalizeLabelContent.isEmpty()) {
            return -1;
        }
        this.normalizedLabel = strNormalizeLabelContent;
        this.state = State.DESTINATION;
        return Parsing.skipSpaceTab(charSequence, iScanLinkLabelContent + 2, charSequence.length());
    }

    private int startDefinition(CharSequence charSequence, int i11) {
        int iSkipSpaceTab = Parsing.skipSpaceTab(charSequence, i11, charSequence.length());
        if (iSkipSpaceTab < charSequence.length() && charSequence.charAt(iSkipSpaceTab) == '[') {
            this.state = State.LABEL;
            this.label = new StringBuilder();
            int i12 = iSkipSpaceTab + 1;
            if (i12 >= charSequence.length()) {
                this.label.append('\n');
            }
            return i12;
        }
        return -1;
    }

    private int startTitle(CharSequence charSequence, int i11) {
        int iSkipSpaceTab = Parsing.skipSpaceTab(charSequence, i11, charSequence.length());
        if (iSkipSpaceTab >= charSequence.length()) {
            this.state = State.START_DEFINITION;
            return iSkipSpaceTab;
        }
        this.titleDelimiter = (char) 0;
        char cCharAt = charSequence.charAt(iSkipSpaceTab);
        if (cCharAt != '\"' && cCharAt != '\'') {
            if (cCharAt == '(') {
                this.titleDelimiter = ')';
            }
        } else {
            this.titleDelimiter = cCharAt;
        }
        if (this.titleDelimiter != 0) {
            this.state = State.TITLE;
            this.title = new StringBuilder();
            int i12 = iSkipSpaceTab + 1;
            if (i12 == charSequence.length()) {
                this.title.append('\n');
            }
            return i12;
        }
        finishReference();
        this.state = State.START_DEFINITION;
        return iSkipSpaceTab;
    }

    public List<LinkReferenceDefinition> getDefinitions() {
        finishReference();
        return this.definitions;
    }
}
