package com.yarolegovich.discretescrollview;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
enum Direction {
    START { // from class: com.yarolegovich.discretescrollview.Direction.1
        @Override // com.yarolegovich.discretescrollview.Direction
        public int applyTo(int i11) {
            return i11 * (-1);
        }

        @Override // com.yarolegovich.discretescrollview.Direction
        public boolean sameAs(int i11) {
            return i11 < 0;
        }
    },
    END { // from class: com.yarolegovich.discretescrollview.Direction.2
        @Override // com.yarolegovich.discretescrollview.Direction
        public boolean sameAs(int i11) {
            return i11 > 0;
        }

        @Override // com.yarolegovich.discretescrollview.Direction
        public int applyTo(int i11) {
            return i11;
        }
    };

    public abstract int applyTo(int i11);

    public abstract boolean sameAs(int i11);

    public static Direction fromDelta(int i11) {
        return i11 > 0 ? END : START;
    }
}
