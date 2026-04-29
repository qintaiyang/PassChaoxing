package okhttp3.internal.http2;

import androidx.core.view.PointerIconCompat;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.IOException;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import okhttp3.internal.Util;
import okio.BufferedSource;
import okio.ByteString;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.C32365n;
import p732l3.C37313d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Huffman {

    @NotNull
    private static final byte[] CODE_BIT_COUNTS;

    @NotNull
    private static final Node root;

    @NotNull
    public static final Huffman INSTANCE = new Huffman();

    @NotNull
    private static final int[] CODES = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, 4090, 8185, 21, C32365n.f125066m, 2042, PointerIconCompat.TYPE_ZOOM_IN, 1019, C37313d.f137844j, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, C32365n.f125067n, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, C32365n.f125068o, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Node {

        @Nullable
        private final Node[] children;
        private final int symbol;
        private final int terminalBitCount;

        public Node() {
            this.children = new Node[256];
            this.symbol = 0;
            this.terminalBitCount = 0;
        }

        @Nullable
        public final Node[] getChildren() {
            return this.children;
        }

        public final int getSymbol() {
            return this.symbol;
        }

        public final int getTerminalBitCount() {
            return this.terminalBitCount;
        }

        public Node(int i11, int i12) {
            this.children = null;
            this.symbol = i11;
            int i13 = i12 & 7;
            this.terminalBitCount = i13 == 0 ? 8 : i13;
        }
    }

    static {
        byte[] bArr = {13, CommPackage.ETB, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, CommPackage.ETB, 22, CommPackage.ETB, CommPackage.ETB, CommPackage.ETB, CommPackage.ETB, CommPackage.ETB, 24, CommPackage.ETB, 24, 24, 22, CommPackage.ETB, 24, CommPackage.ETB, CommPackage.ETB, CommPackage.ETB, CommPackage.ETB, 21, 22, CommPackage.ETB, 22, CommPackage.ETB, CommPackage.ETB, 24, 22, 21, 20, 22, 22, CommPackage.ETB, CommPackage.ETB, 21, CommPackage.ETB, 22, 22, 24, 21, 22, CommPackage.ETB, CommPackage.ETB, 21, 21, 22, 21, CommPackage.ETB, 22, CommPackage.ETB, CommPackage.ETB, 20, 22, 22, 22, CommPackage.ETB, 22, 22, CommPackage.ETB, 26, 26, 20, 19, 22, CommPackage.ETB, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, CommPackage.ETB, 22, 22, 25, 25, 24, 24, 26, CommPackage.ETB, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        CODE_BIT_COUNTS = bArr;
        root = new Node();
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            INSTANCE.addCode(i11, CODES[i11], CODE_BIT_COUNTS[i11]);
        }
    }

    private final void addCode(int i11, int i12, int i13) {
        Node node = new Node(i11, i13);
        Node node2 = root;
        while (i13 > 8) {
            i13 -= 8;
            int i14 = (i12 >>> i13) & 255;
            Node[] children = node2.getChildren();
            C35645f0.m144273m(children);
            Node node3 = children[i14];
            if (node3 == null) {
                node3 = new Node();
                children[i14] = node3;
            }
            node2 = node3;
        }
        int i15 = 8 - i13;
        int i16 = (i12 << i15) & 255;
        Node[] children2 = node2.getChildren();
        C35645f0.m144273m(children2);
        C35407q.m142901M1(children2, node, i16, (1 << i15) + i16);
    }

    public final void decode(@NotNull BufferedSource source, long j11, @NotNull InterfaceC38226m sink) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(sink, "sink");
        Node node = root;
        int iAnd = 0;
        int terminalBitCount = 0;
        for (long j12 = 0; j12 < j11; j12++) {
            iAnd = (iAnd << 8) | Util.and(source.readByte(), 255);
            terminalBitCount += 8;
            while (terminalBitCount >= 8) {
                Node[] children = node.getChildren();
                C35645f0.m144273m(children);
                node = children[(iAnd >>> (terminalBitCount - 8)) & 255];
                C35645f0.m144273m(node);
                if (node.getChildren() == null) {
                    sink.writeByte(node.getSymbol());
                    terminalBitCount -= node.getTerminalBitCount();
                    node = root;
                } else {
                    terminalBitCount -= 8;
                }
            }
        }
        while (terminalBitCount > 0) {
            Node[] children2 = node.getChildren();
            C35645f0.m144273m(children2);
            Node node2 = children2[(iAnd << (8 - terminalBitCount)) & 255];
            C35645f0.m144273m(node2);
            if (node2.getChildren() != null || node2.getTerminalBitCount() > terminalBitCount) {
                return;
            }
            sink.writeByte(node2.getSymbol());
            terminalBitCount -= node2.getTerminalBitCount();
            node = root;
        }
    }

    public final void encode(@NotNull ByteString source, @NotNull InterfaceC38226m sink) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(sink, "sink");
        int size = source.size();
        long j11 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            int iAnd = Util.and(source.getByte(i12), 255);
            int i13 = CODES[iAnd];
            byte b11 = CODE_BIT_COUNTS[iAnd];
            j11 = (j11 << b11) | i13;
            i11 += b11;
            while (i11 >= 8) {
                i11 -= 8;
                sink.writeByte((int) (j11 >> i11));
            }
        }
        if (i11 > 0) {
            sink.writeByte((int) ((j11 << (8 - i11)) | (255 >>> i11)));
        }
    }

    public final int encodedLength(@NotNull ByteString bytes) {
        C35645f0.m144276p(bytes, "bytes");
        long j11 = 0;
        for (int i11 = 0; i11 < bytes.size(); i11++) {
            j11 += CODE_BIT_COUNTS[Util.and(bytes.getByte(i11), 255)];
        }
        return (int) ((j11 + 7) >> 3);
    }

    private Huffman() {
    }
}
