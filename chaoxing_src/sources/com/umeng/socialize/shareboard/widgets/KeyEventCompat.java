package com.umeng.socialize.shareboard.widgets;

import android.annotation.TargetApi;
import android.view.KeyEvent;
import p501d1.C32365n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class KeyEventCompat {
    private static final KeyEventVersionImpl IMPL = new HoneycombKeyEventVersionImpl();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BaseKeyEventVersionImpl implements KeyEventVersionImpl {
        private static final int META_ALL_MASK = 247;
        private static final int META_MODIFIER_MASK = 247;

        private BaseKeyEventVersionImpl() {
        }

        private static int metaStateFilterDirectionalModifiers(int i11, int i12, int i13, int i14, int i15) {
            int i16;
            boolean z11 = (i12 & i13) != 0;
            int i17 = i14 | i15;
            boolean z12 = (i12 & i17) != 0;
            if (z11) {
                if (z12) {
                    throw new IllegalArgumentException("bad arguments");
                }
                i16 = ~i17;
            } else {
                if (!z12) {
                    return i11;
                }
                i16 = ~i13;
            }
            return i11 & i16;
        }

        private int normalizeMetaState(int i11) {
            if ((i11 & 192) != 0) {
                i11 |= 1;
            }
            if ((i11 & 48) != 0) {
                i11 |= 2;
            }
            return i11 & C32365n.f125065l;
        }

        @Override // com.umeng.socialize.shareboard.widgets.KeyEventCompat.KeyEventVersionImpl
        public boolean metaStateHasModifiers(int i11, int i12) {
            if (metaStateFilterDirectionalModifiers(metaStateFilterDirectionalModifiers(normalizeMetaState(i11) & C32365n.f125065l, i12, 1, 64, 128), i12, 2, 16, 32) == i12) {
                return true;
            }
            return false;
        }

        @Override // com.umeng.socialize.shareboard.widgets.KeyEventCompat.KeyEventVersionImpl
        public boolean metaStateHasNoModifiers(int i11) {
            if ((normalizeMetaState(i11) & C32365n.f125065l) == 0) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface KeyEventVersionImpl {
        boolean metaStateHasModifiers(int i11, int i12);

        boolean metaStateHasNoModifiers(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(11)
    public static class HoneycombKeyEventVersionImpl extends BaseKeyEventVersionImpl {
        private HoneycombKeyEventVersionImpl() {
            super();
        }

        @Override // com.umeng.socialize.shareboard.widgets.KeyEventCompat.BaseKeyEventVersionImpl, com.umeng.socialize.shareboard.widgets.KeyEventCompat.KeyEventVersionImpl
        public boolean metaStateHasModifiers(int i11, int i12) {
            return KeyEvent.metaStateHasModifiers(i11, i12);
        }

        @Override // com.umeng.socialize.shareboard.widgets.KeyEventCompat.BaseKeyEventVersionImpl, com.umeng.socialize.shareboard.widgets.KeyEventCompat.KeyEventVersionImpl
        public boolean metaStateHasNoModifiers(int i11) {
            return KeyEvent.metaStateHasNoModifiers(i11);
        }
    }

    public static boolean hasModifiers(KeyEvent keyEvent, int i11) {
        return IMPL.metaStateHasModifiers(keyEvent.getMetaState(), i11);
    }

    public static boolean hasNoModifiers(KeyEvent keyEvent) {
        return IMPL.metaStateHasNoModifiers(keyEvent.getMetaState());
    }
}
