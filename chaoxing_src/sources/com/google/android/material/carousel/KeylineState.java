package com.google.android.material.carousel;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p1029vw.InterfaceC40814a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class KeylineState {
    private final int firstFocalKeylineIndex;
    private final float itemSize;
    private final List<Keyline> keylines;
    private final int lastFocalKeylineIndex;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {
        private static final int NO_INDEX = -1;
        private static final float UNKNOWN_LOC = Float.MIN_VALUE;
        private final float availableSpace;
        private final float itemSize;
        private Keyline tmpFirstFocalKeyline;
        private Keyline tmpLastFocalKeyline;
        private final List<Keyline> tmpKeylines = new ArrayList();
        private int firstFocalKeylineIndex = -1;
        private int lastFocalKeylineIndex = -1;
        private float lastKeylineMaskedSize = 0.0f;
        private int latestAnchorKeylineIndex = -1;

        private static float calculateKeylineLocationForItemPosition(float f11, float f12, int i11, int i12) {
            return (f11 - (i11 * f12)) + (i12 * f12);
        }

        @NonNull
        @InterfaceC40814a
        public Builder addAnchorKeyline(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13) {
            return addKeyline(f11, f12, f13, false, true);
        }

        @NonNull
        @InterfaceC40814a
        public Builder addKeyline(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13, boolean z11) {
            return addKeyline(f11, f12, f13, z11, false);
        }

        @NonNull
        @InterfaceC40814a
        public Builder addKeylineRange(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13, int i11) {
            return addKeylineRange(f11, f12, f13, i11, false);
        }

        @NonNull
        @InterfaceC40814a
        public Builder addKeyline(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13) {
            return addKeyline(f11, f12, f13, false);
        }

        @NonNull
        @InterfaceC40814a
        public Builder addKeylineRange(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13, int i11, boolean z11) {
            if (i11 > 0 && f13 > 0.0f) {
                for (int i12 = 0; i12 < i11; i12++) {
                    addKeyline((i12 * f13) + f11, f12, f13, z11);
                }
            }
            return this;
        }

        @NonNull
        public KeylineState build() {
            if (this.tmpFirstFocalKeyline == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.tmpKeylines.size(); i11++) {
                Keyline keyline = this.tmpKeylines.get(i11);
                arrayList.add(new Keyline(calculateKeylineLocationForItemPosition(this.tmpFirstFocalKeyline.locOffset, this.itemSize, this.firstFocalKeylineIndex, i11), keyline.locOffset, keyline.mask, keyline.maskedItemSize, keyline.isAnchor, keyline.cutoff, keyline.leftOrTopPaddingShift, keyline.rightOrBottomPaddingShift));
            }
            return new KeylineState(this.itemSize, arrayList, this.firstFocalKeylineIndex, this.lastFocalKeylineIndex);
        }

        public Builder(float f11, float f12) {
            this.itemSize = f11;
            this.availableSpace = f12;
        }

        @NonNull
        @InterfaceC40814a
        public Builder addKeyline(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13, boolean z11, boolean z12, float f14, float f15, float f16) {
            if (f13 <= 0.0f) {
                return this;
            }
            if (z12) {
                if (!z11) {
                    int i11 = this.latestAnchorKeylineIndex;
                    if (i11 != -1 && i11 != 0) {
                        throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                    }
                    this.latestAnchorKeylineIndex = this.tmpKeylines.size();
                } else {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
            }
            Keyline keyline = new Keyline(Float.MIN_VALUE, f11, f12, f13, z12, f14, f15, f16);
            if (z11) {
                if (this.tmpFirstFocalKeyline == null) {
                    this.tmpFirstFocalKeyline = keyline;
                    this.firstFocalKeylineIndex = this.tmpKeylines.size();
                }
                if (this.lastFocalKeylineIndex != -1 && this.tmpKeylines.size() - this.lastFocalKeylineIndex > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f13 == this.tmpFirstFocalKeyline.maskedItemSize) {
                    this.tmpLastFocalKeyline = keyline;
                    this.lastFocalKeylineIndex = this.tmpKeylines.size();
                } else {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
            } else {
                if (this.tmpFirstFocalKeyline == null && keyline.maskedItemSize < this.lastKeylineMaskedSize) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.tmpLastFocalKeyline != null && keyline.maskedItemSize > this.lastKeylineMaskedSize) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.lastKeylineMaskedSize = keyline.maskedItemSize;
            this.tmpKeylines.add(keyline);
            return this;
        }

        @NonNull
        @InterfaceC40814a
        public Builder addKeyline(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13, boolean z11, boolean z12, float f14) {
            return addKeyline(f11, f12, f13, z11, z12, f14, 0.0f, 0.0f);
        }

        @NonNull
        @InterfaceC40814a
        public Builder addKeyline(float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, float f13, boolean z11, boolean z12) {
            Builder builder;
            float f14;
            float f15;
            float f16;
            boolean z13;
            boolean z14;
            float f17;
            float fAbs;
            float f18 = f13 / 2.0f;
            float f19 = f11 - f18;
            float f21 = f18 + f11;
            float f22 = this.availableSpace;
            if (f21 > f22) {
                fAbs = Math.abs(f21 - Math.max(f21 - f13, f22));
            } else if (f19 < 0.0f) {
                fAbs = Math.abs(f19 - Math.min(f19 + f13, 0.0f));
            } else {
                builder = this;
                f14 = f11;
                f15 = f12;
                f16 = f13;
                z13 = z11;
                z14 = z12;
                f17 = 0.0f;
                return builder.addKeyline(f14, f15, f16, z13, z14, f17);
            }
            builder = this;
            f14 = f11;
            f15 = f12;
            f16 = f13;
            z13 = z11;
            z14 = z12;
            f17 = fAbs;
            return builder.addKeyline(f14, f15, f16, z13, z14, f17);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Keyline {
        final float cutoff;
        final boolean isAnchor;
        final float leftOrTopPaddingShift;
        final float loc;
        final float locOffset;
        final float mask;
        final float maskedItemSize;
        final float rightOrBottomPaddingShift;

        public Keyline(float f11, float f12, float f13, float f14) {
            this(f11, f12, f13, f14, false, 0.0f, 0.0f, 0.0f);
        }

        public Keyline(float f11, float f12, float f13, float f14, boolean z11, float f15, float f16, float f17) {
            this.loc = f11;
            this.locOffset = f12;
            this.mask = f13;
            this.maskedItemSize = f14;
            this.isAnchor = z11;
            this.cutoff = f15;
            this.leftOrTopPaddingShift = f16;
            this.rightOrBottomPaddingShift = f17;
        }

        public static Keyline lerp(Keyline keyline, Keyline keyline2, @FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
            return new Keyline(AnimationUtils.lerp(keyline.loc, keyline2.loc, f11), AnimationUtils.lerp(keyline.locOffset, keyline2.locOffset, f11), AnimationUtils.lerp(keyline.mask, keyline2.mask, f11), AnimationUtils.lerp(keyline.maskedItemSize, keyline2.maskedItemSize, f11));
        }
    }

    @Nullable
    public Keyline getFirstNonAnchorKeyline() {
        for (int i11 = 0; i11 < this.keylines.size(); i11++) {
            Keyline keyline = this.keylines.get(i11);
            if (!keyline.isAnchor) {
                return keyline;
            }
        }
        return null;
    }

    private KeylineState(float f11, List<Keyline> list, int i11, int i12) {
        this.itemSize = f11;
        this.keylines = Collections.unmodifiableList(list);
        this.firstFocalKeylineIndex = i11;
        this.lastFocalKeylineIndex = i12;
    }

    public static KeylineState reverse(KeylineState keylineState, float f11) {
        Builder builder = new Builder(keylineState.getItemSize(), f11);
        float f12 = (f11 - keylineState.getLastKeyline().locOffset) - (keylineState.getLastKeyline().maskedItemSize / 2.0f);
        int size = keylineState.getKeylines().size() - 1;
        while (size >= 0) {
            Keyline keyline = keylineState.getKeylines().get(size);
            builder.addKeyline((keyline.maskedItemSize / 2.0f) + f12, keyline.mask, keyline.maskedItemSize, size >= keylineState.getFirstFocalKeylineIndex() && size <= keylineState.getLastFocalKeylineIndex(), keyline.isAnchor);
            f12 += keyline.maskedItemSize;
            size--;
        }
        return builder.build();
    }

    public Keyline getFirstFocalKeyline() {
        return this.keylines.get(this.firstFocalKeylineIndex);
    }

    public int getFirstFocalKeylineIndex() {
        return this.firstFocalKeylineIndex;
    }

    public Keyline getFirstKeyline() {
        return this.keylines.get(0);
    }

    public List<Keyline> getFocalKeylines() {
        return this.keylines.subList(this.firstFocalKeylineIndex, this.lastFocalKeylineIndex + 1);
    }

    public float getItemSize() {
        return this.itemSize;
    }

    public List<Keyline> getKeylines() {
        return this.keylines;
    }

    public Keyline getLastFocalKeyline() {
        return this.keylines.get(this.lastFocalKeylineIndex);
    }

    public int getLastFocalKeylineIndex() {
        return this.lastFocalKeylineIndex;
    }

    public Keyline getLastKeyline() {
        return this.keylines.get(r0.size() - 1);
    }

    @Nullable
    public Keyline getLastNonAnchorKeyline() {
        for (int size = this.keylines.size() - 1; size >= 0; size--) {
            Keyline keyline = this.keylines.get(size);
            if (!keyline.isAnchor) {
                return keyline;
            }
        }
        return null;
    }

    public int getNumberOfNonAnchorKeylines() {
        Iterator<Keyline> it = this.keylines.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().isAnchor) {
                i11++;
            }
        }
        return this.keylines.size() - i11;
    }

    public static KeylineState lerp(KeylineState keylineState, KeylineState keylineState2, float f11) {
        if (keylineState.getItemSize() == keylineState2.getItemSize()) {
            List<Keyline> keylines = keylineState.getKeylines();
            List<Keyline> keylines2 = keylineState2.getKeylines();
            if (keylines.size() == keylines2.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < keylineState.getKeylines().size(); i11++) {
                    arrayList.add(Keyline.lerp(keylines.get(i11), keylines2.get(i11), f11));
                }
                return new KeylineState(keylineState.getItemSize(), arrayList, AnimationUtils.lerp(keylineState.getFirstFocalKeylineIndex(), keylineState2.getFirstFocalKeylineIndex(), f11), AnimationUtils.lerp(keylineState.getLastFocalKeylineIndex(), keylineState2.getLastFocalKeylineIndex(), f11));
            }
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
    }
}
