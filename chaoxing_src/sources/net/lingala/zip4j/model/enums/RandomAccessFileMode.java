package net.lingala.zip4j.model.enums;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum RandomAccessFileMode {
    READ("r"),
    WRITE("rw");

    private String value;

    public String getValue() {
        return this.value;
    }

    RandomAccessFileMode(String str) {
        this.value = str;
    }
}
