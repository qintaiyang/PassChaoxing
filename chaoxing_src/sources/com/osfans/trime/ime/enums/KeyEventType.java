package com.osfans.trime.ime.enums;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum KeyEventType {
    COMPOSING,
    HAS_MENU,
    PAGING,
    COMBO,
    ASCII,
    CLICK,
    LONG_CLICK,
    LONG_CLICK2,
    SWIPE_UP,
    SWIPE_DOWN,
    SWIPE_LEFT,
    SWIPE_RIGHT,
    EXTRA;

    public static KeyEventType valueOf(int i11) {
        return (i11 < 0 || i11 >= values().length) ? EXTRA : values()[i11];
    }
}
