package org.commonmark.internal;

import org.commonmark.node.Text;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Bracket {
    public boolean allowed = true;
    public boolean bracketAfter = false;
    public final boolean image;
    public final int index;
    public final Text node;
    public final Bracket previous;
    public final Delimiter previousDelimiter;

    public static Bracket image(Text text, int i11, Bracket bracket, Delimiter delimiter) {
        return new Bracket(text, i11, bracket, delimiter, true);
    }

    public static Bracket link(Text text, int i11, Bracket bracket, Delimiter delimiter) {
        return new Bracket(text, i11, bracket, delimiter, false);
    }

    private Bracket(Text text, int i11, Bracket bracket, Delimiter delimiter, boolean z11) {
        this.node = text;
        this.index = i11;
        this.image = z11;
        this.previous = bracket;
        this.previousDelimiter = delimiter;
    }
}
