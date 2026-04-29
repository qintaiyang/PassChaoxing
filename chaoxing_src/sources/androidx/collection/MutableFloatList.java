package androidx.collection;

import androidx.annotation.IntRange;
import java.util.Arrays;
import kotlin.collections.C35340a0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n+ 2 FloatList.kt\nandroidx/collection/FloatList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13614#3,2:972\n1687#3,6:983\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MutableFloatList extends FloatList {
    public MutableFloatList() {
        this(0, 1, null);
    }

    public final boolean add(float f11) {
        ensureCapacity(this._size + 1);
        float[] fArr = this.content;
        int i11 = this._size;
        fArr[i11] = f11;
        this._size = i11 + 1;
        return true;
    }

    public final boolean addAll(@IntRange(from = 0) int i11, @NotNull float[] elements) {
        int i12;
        C35645f0.m144276p(elements, "elements");
        if (i11 < 0 || i11 > (i12 = this._size)) {
            throw new IndexOutOfBoundsException("Index " + i11 + " must be in 0.." + this._size);
        }
        if (elements.length == 0) {
            return false;
        }
        ensureCapacity(i12 + elements.length);
        float[] fArr = this.content;
        int i13 = this._size;
        if (i11 != i13) {
            C35407q.m143109y0(fArr, fArr, elements.length + i11, i11, i13);
        }
        C35407q.m142870H0(elements, fArr, i11, 0, 0, 12, null);
        this._size += elements.length;
        return true;
    }

    public final void clear() {
        this._size = 0;
    }

    public final void minusAssign(float f11) {
        remove(f11);
    }

    public final void plusAssign(@NotNull FloatList elements) {
        C35645f0.m144276p(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean removeAll(@NotNull float[] elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        for (float f11 : elements) {
            remove(f11);
        }
        return i11 != this._size;
    }

    public final boolean retainAll(@NotNull float[] elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        float[] fArr = this.content;
        int i12 = i11 - 1;
        while (true) {
            int i13 = 0;
            int i14 = -1;
            if (-1 >= i12) {
                break;
            }
            float f11 = fArr[i12];
            int length = elements.length;
            while (true) {
                if (i13 >= length) {
                    break;
                }
                if (elements[i13] == f11) {
                    i14 = i13;
                    break;
                }
                i13++;
            }
            if (i14 < 0) {
                removeAt(i12);
            }
            i12--;
        }
        return i11 != this._size;
    }

    public /* synthetic */ MutableFloatList(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 16 : i11);
    }

    public static /* synthetic */ void trim$default(MutableFloatList mutableFloatList, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = mutableFloatList._size;
        }
        mutableFloatList.trim(i11);
    }

    public final void ensureCapacity(int i11) {
        float[] fArr = this.content;
        if (fArr.length < i11) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Math.max(i11, (fArr.length * 3) / 2));
            C35645f0.m144275o(fArrCopyOf, "copyOf(this, newSize)");
            this.content = fArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(@NotNull float[] elements) {
        C35645f0.m144276p(elements, "elements");
        for (float f11 : elements) {
            remove(f11);
        }
    }

    public final void plusAssign(@NotNull float[] elements) {
        C35645f0.m144276p(elements, "elements");
        addAll(this._size, elements);
    }

    public final float removeAt(@IntRange(from = 0) int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this._size)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Index ");
            sb2.append(i11);
            sb2.append(" must be in 0..");
            sb2.append(this._size - 1);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        float[] fArr = this.content;
        float f11 = fArr[i11];
        if (i11 != i12 - 1) {
            C35407q.m143109y0(fArr, fArr, i11, i11 + 1, i12);
        }
        this._size--;
        return f11;
    }

    public final void removeRange(@IntRange(from = 0) int i11, @IntRange(from = 0) int i12) {
        int i13;
        if (i11 < 0 || i11 > (i13 = this._size) || i12 < 0 || i12 > i13) {
            throw new IndexOutOfBoundsException("Start (" + i11 + ") and end (" + i12 + ") must be in 0.." + this._size);
        }
        if (i12 >= i11) {
            if (i12 != i11) {
                if (i12 < i13) {
                    float[] fArr = this.content;
                    C35407q.m143109y0(fArr, fArr, i11, i12, i13);
                }
                this._size -= i12 - i11;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Start (" + i11 + ") is more than end (" + i12 + ')');
    }

    public final float set(@IntRange(from = 0) int i11, float f11) {
        if (i11 >= 0 && i11 < this._size) {
            float[] fArr = this.content;
            float f12 = fArr[i11];
            fArr[i11] = f11;
            return f12;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set index ");
        sb2.append(i11);
        sb2.append(" must be between 0 .. ");
        sb2.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final void sort() {
        C35407q.m142909N3(this.content, 0, this._size);
    }

    public final void sortDescending() {
        C35340a0.m141025Iu(this.content, 0, this._size);
    }

    public final void trim(int i11) {
        int iMax = Math.max(i11, this._size);
        float[] fArr = this.content;
        if (fArr.length > iMax) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, iMax);
            C35645f0.m144275o(fArrCopyOf, "copyOf(this, newSize)");
            this.content = fArrCopyOf;
        }
    }

    public MutableFloatList(int i11) {
        super(i11, null);
    }

    public final void plusAssign(float f11) {
        add(f11);
    }

    public final boolean remove(float f11) {
        int iIndexOf = indexOf(f11);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
            return true;
        }
        return false;
    }

    public final void add(@IntRange(from = 0) int i11, float f11) {
        int i12;
        if (i11 >= 0 && i11 <= (i12 = this._size)) {
            ensureCapacity(i12 + 1);
            float[] fArr = this.content;
            int i13 = this._size;
            if (i11 != i13) {
                C35407q.m143109y0(fArr, fArr, i11 + 1, i11, i13);
            }
            fArr[i11] = f11;
            this._size++;
            return;
        }
        throw new IndexOutOfBoundsException("Index " + i11 + " must be in 0.." + this._size);
    }

    public final void minusAssign(@NotNull FloatList elements) {
        C35645f0.m144276p(elements, "elements");
        float[] fArr = elements.content;
        int i11 = elements._size;
        for (int i12 = 0; i12 < i11; i12++) {
            remove(fArr[i12]);
        }
    }

    public final boolean removeAll(@NotNull FloatList elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        int i12 = elements._size - 1;
        if (i12 >= 0) {
            int i13 = 0;
            while (true) {
                remove(elements.get(i13));
                if (i13 == i12) {
                    break;
                }
                i13++;
            }
        }
        return i11 != this._size;
    }

    public final boolean retainAll(@NotNull FloatList elements) {
        C35645f0.m144276p(elements, "elements");
        int i11 = this._size;
        float[] fArr = this.content;
        for (int i12 = i11 - 1; -1 < i12; i12--) {
            if (!elements.contains(fArr[i12])) {
                removeAt(i12);
            }
        }
        return i11 != this._size;
    }

    public final boolean addAll(@IntRange(from = 0) int i11, @NotNull FloatList elements) {
        C35645f0.m144276p(elements, "elements");
        if (i11 >= 0 && i11 <= this._size) {
            if (elements.isEmpty()) {
                return false;
            }
            ensureCapacity(this._size + elements._size);
            float[] fArr = this.content;
            int i12 = this._size;
            if (i11 != i12) {
                C35407q.m143109y0(fArr, fArr, elements._size + i11, i11, i12);
            }
            C35407q.m143109y0(elements.content, fArr, i11, 0, elements._size);
            this._size += elements._size;
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i11 + " must be in 0.." + this._size);
    }

    public final boolean addAll(@NotNull FloatList elements) {
        C35645f0.m144276p(elements, "elements");
        return addAll(this._size, elements);
    }

    public final boolean addAll(@NotNull float[] elements) {
        C35645f0.m144276p(elements, "elements");
        return addAll(this._size, elements);
    }
}
