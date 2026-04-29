package org.commonmark.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class BlockContent {
    private int lineCount;

    /* renamed from: sb */
    private final StringBuilder f141291sb;

    public BlockContent() {
        this.lineCount = 0;
        this.f141291sb = new StringBuilder();
    }

    public void add(CharSequence charSequence) {
        if (this.lineCount != 0) {
            this.f141291sb.append('\n');
        }
        this.f141291sb.append(charSequence);
        this.lineCount++;
    }

    public String getString() {
        return this.f141291sb.toString();
    }

    public BlockContent(String str) {
        this.lineCount = 0;
        this.f141291sb = new StringBuilder(str);
    }
}
