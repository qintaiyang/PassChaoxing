package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Table {

    /* renamed from: bb */
    protected ByteBuffer f1639bb;
    protected int bb_pos;
    Utf8 utf8 = Utf8.getDefault();
    private int vtable_size;
    private int vtable_start;

    public static int compareStrings(int i11, int i12, ByteBuffer byteBuffer) {
        int i13 = i11 + byteBuffer.getInt(i11);
        int i14 = i12 + byteBuffer.getInt(i12);
        int i15 = byteBuffer.getInt(i13);
        int i16 = byteBuffer.getInt(i14);
        int i17 = i13 + 4;
        int i18 = i14 + 4;
        int iMin = Math.min(i15, i16);
        for (int i19 = 0; i19 < iMin; i19++) {
            int i21 = i19 + i17;
            int i22 = i19 + i18;
            if (byteBuffer.get(i21) != byteBuffer.get(i22)) {
                return byteBuffer.get(i21) - byteBuffer.get(i22);
            }
        }
        return i15 - i16;
    }

    public int __indirect(int i11) {
        return i11 + this.f1639bb.getInt(i11);
    }

    public int __offset(int i11) {
        if (i11 < this.vtable_size) {
            return this.f1639bb.getShort(this.vtable_start + i11);
        }
        return 0;
    }

    public void __reset(int i11, ByteBuffer byteBuffer) {
        this.f1639bb = byteBuffer;
        if (byteBuffer == null) {
            this.bb_pos = 0;
            this.vtable_start = 0;
            this.vtable_size = 0;
        } else {
            this.bb_pos = i11;
            int i12 = i11 - byteBuffer.getInt(i11);
            this.vtable_start = i12;
            this.vtable_size = this.f1639bb.getShort(i12);
        }
    }

    public String __string(int i11) {
        return __string(i11, this.f1639bb, this.utf8);
    }

    public Table __union(Table table, int i11) {
        return __union(table, i11, this.f1639bb);
    }

    public int keysCompare(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return 0;
    }

    public void sortTables(int[] iArr, final ByteBuffer byteBuffer) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            numArr[i11] = Integer.valueOf(iArr[i11]);
        }
        Arrays.sort(numArr, new Comparator<Integer>() { // from class: androidx.emoji2.text.flatbuffer.Table.1
            @Override // java.util.Comparator
            public int compare(Integer num, Integer num2) {
                return Table.this.keysCompare(num, num2, byteBuffer);
            }
        });
        for (int i12 = 0; i12 < iArr.length; i12++) {
            iArr[i12] = numArr[i12].intValue();
        }
    }

    public static int __indirect(int i11, ByteBuffer byteBuffer) {
        return i11 + byteBuffer.getInt(i11);
    }

    public static int __offset(int i11, int i12, ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity() - i12;
        return byteBuffer.getShort((i11 + iCapacity) - byteBuffer.getInt(iCapacity)) + iCapacity;
    }

    public static String __string(int i11, ByteBuffer byteBuffer, Utf8 utf8) {
        int i12 = i11 + byteBuffer.getInt(i11);
        return utf8.decodeUtf8(byteBuffer, i12 + 4, byteBuffer.getInt(i12));
    }

    public static Table __union(Table table, int i11, ByteBuffer byteBuffer) {
        table.__reset(__indirect(i11, byteBuffer), byteBuffer);
        return table;
    }

    public int __vector(int i11) {
        int i12 = i11 + this.bb_pos;
        return i12 + this.f1639bb.getInt(i12) + 4;
    }

    public int __vector_len(int i11) {
        int i12 = i11 + this.bb_pos;
        return this.f1639bb.getInt(i12 + this.f1639bb.getInt(i12));
    }

    public ByteBuffer getByteBuffer() {
        return this.f1639bb;
    }

    public static boolean __has_identifier(ByteBuffer byteBuffer, String str) {
        if (str.length() == 4) {
            for (int i11 = 0; i11 < 4; i11++) {
                if (str.charAt(i11) != ((char) byteBuffer.get(byteBuffer.position() + 4 + i11))) {
                    return false;
                }
            }
            return true;
        }
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    }

    public ByteBuffer __vector_as_bytebuffer(int i11, int i12) {
        int i__offset = __offset(i11);
        if (i__offset == 0) {
            return null;
        }
        ByteBuffer byteBufferOrder = this.f1639bb.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i__vector = __vector(i__offset);
        byteBufferOrder.position(i__vector);
        byteBufferOrder.limit(i__vector + (__vector_len(i__offset) * i12));
        return byteBufferOrder;
    }

    public ByteBuffer __vector_in_bytebuffer(ByteBuffer byteBuffer, int i11, int i12) {
        int i__offset = __offset(i11);
        if (i__offset == 0) {
            return null;
        }
        int i__vector = __vector(i__offset);
        byteBuffer.rewind();
        byteBuffer.limit((__vector_len(i__offset) * i12) + i__vector);
        byteBuffer.position(i__vector);
        return byteBuffer;
    }

    public static int compareStrings(int i11, byte[] bArr, ByteBuffer byteBuffer) {
        int i12 = i11 + byteBuffer.getInt(i11);
        int i13 = byteBuffer.getInt(i12);
        int length = bArr.length;
        int i14 = i12 + 4;
        int iMin = Math.min(i13, length);
        for (int i15 = 0; i15 < iMin; i15++) {
            int i16 = i15 + i14;
            if (byteBuffer.get(i16) != bArr[i15]) {
                return byteBuffer.get(i16) - bArr[i15];
            }
        }
        return i13 - length;
    }

    public void __reset() {
        __reset(0, null);
    }
}
