package kotlin.random;

import j50.C35071n;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC35673t0({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/Random\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1#2:388\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class Random {

    @NotNull
    public static final Default Default = new Default(null);

    @NotNull
    private static final Random defaultRandom = C35071n.f132556a.mo139110b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Default extends Random implements Serializable {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Serialized implements Serializable {

            @NotNull
            public static final Serialized INSTANCE = new Serialized();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return Random.Default;
            }

            private Serialized() {
            }
        }

        public /* synthetic */ Default(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // kotlin.random.Random
        @NotNull
        public byte[] nextBytes(@NotNull byte[] array) {
            C35645f0.m144276p(array, "array");
            return Random.defaultRandom.nextBytes(array);
        }

        @Override // kotlin.random.Random
        public double nextDouble() {
            return Random.defaultRandom.nextDouble();
        }

        @Override // kotlin.random.Random
        public int nextInt() {
            return Random.defaultRandom.nextInt();
        }

        @Override // kotlin.random.Random
        public long nextLong() {
            return Random.defaultRandom.nextLong();
        }

        private Default() {
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() {
            return Serialized.INSTANCE;
        }

        @Override // kotlin.random.Random
        @NotNull
        public byte[] nextBytes(int i11) {
            return Random.defaultRandom.nextBytes(i11);
        }

        @Override // kotlin.random.Random
        public double nextDouble(double d11) {
            return Random.defaultRandom.nextDouble(d11);
        }

        @Override // kotlin.random.Random
        public int nextInt(int i11) {
            return Random.defaultRandom.nextInt(i11);
        }

        @Override // kotlin.random.Random
        public long nextLong(long j11) {
            return Random.defaultRandom.nextLong(j11);
        }

        @Override // kotlin.random.Random
        public int nextBits(int i11) {
            return Random.defaultRandom.nextBits(i11);
        }

        @Override // kotlin.random.Random
        public boolean nextBoolean() {
            return Random.defaultRandom.nextBoolean();
        }

        @Override // kotlin.random.Random
        @NotNull
        public byte[] nextBytes(@NotNull byte[] array, int i11, int i12) {
            C35645f0.m144276p(array, "array");
            return Random.defaultRandom.nextBytes(array, i11, i12);
        }

        @Override // kotlin.random.Random
        public double nextDouble(double d11, double d12) {
            return Random.defaultRandom.nextDouble(d11, d12);
        }

        @Override // kotlin.random.Random
        public float nextFloat() {
            return Random.defaultRandom.nextFloat();
        }

        @Override // kotlin.random.Random
        public int nextInt(int i11, int i12) {
            return Random.defaultRandom.nextInt(i11, i12);
        }

        @Override // kotlin.random.Random
        public long nextLong(long j11, long j12) {
            return Random.defaultRandom.nextLong(j11, j12);
        }
    }

    public abstract int nextBits(int i11);

    public boolean nextBoolean() {
        return nextBits(1) != 0;
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] array, int i11, int i12) {
        C35645f0.m144276p(array, "array");
        if (i11 < 0 || i11 > array.length || i12 < 0 || i12 > array.length) {
            throw new IllegalArgumentException(("fromIndex (" + i11 + ") or toIndex (" + i12 + ") are out of range: 0.." + array.length + '.').toString());
        }
        if (i11 > i12) {
            throw new IllegalArgumentException(("fromIndex (" + i11 + ") must be not greater than toIndex (" + i12 + ").").toString());
        }
        int i13 = (i12 - i11) / 4;
        for (int i14 = 0; i14 < i13; i14++) {
            int iNextInt = nextInt();
            array[i11] = (byte) iNextInt;
            array[i11 + 1] = (byte) (iNextInt >>> 8);
            array[i11 + 2] = (byte) (iNextInt >>> 16);
            array[i11 + 3] = (byte) (iNextInt >>> 24);
            i11 += 4;
        }
        int i15 = i12 - i11;
        int iNextBits = nextBits(i15 * 8);
        for (int i16 = 0; i16 < i15; i16++) {
            array[i11 + i16] = (byte) (iNextBits >>> (i16 * 8));
        }
        return array;
    }

    public double nextDouble() {
        return C35717c.m144754d(nextBits(26), nextBits(27));
    }

    public int nextInt() {
        return nextBits(32);
    }

    public long nextLong() {
        return (nextInt() << 32) + nextInt();
    }

    public static /* synthetic */ byte[] nextBytes$default(Random random, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        return random.nextBytes(bArr, i11, i12);
    }

    public double nextDouble(double d11) {
        return nextDouble(0.0d, d11);
    }

    public float nextFloat() {
        return nextBits(24) / 1.6777216E7f;
    }

    public int nextInt(int i11) {
        return nextInt(0, i11);
    }

    public long nextLong(long j11) {
        return nextLong(0L, j11);
    }

    public double nextDouble(double d11, double d12) {
        double dNextDouble;
        C35718d.m144758d(d11, d12);
        double d13 = d12 - d11;
        if (Double.isInfinite(d13) && Math.abs(d11) <= Double.MAX_VALUE && Math.abs(d12) <= Double.MAX_VALUE) {
            double d14 = 2;
            double dNextDouble2 = nextDouble() * ((d12 / d14) - (d11 / d14));
            dNextDouble = d11 + dNextDouble2 + dNextDouble2;
        } else {
            dNextDouble = d11 + (nextDouble() * d13);
        }
        return dNextDouble >= d12 ? Math.nextAfter(d12, Double.NEGATIVE_INFINITY) : dNextDouble;
    }

    public int nextInt(int i11, int i12) {
        int iNextInt;
        int i13;
        int iNextBits;
        C35718d.m144759e(i11, i12);
        int i14 = i12 - i11;
        if (i14 > 0 || i14 == Integer.MIN_VALUE) {
            if (((-i14) & i14) == i14) {
                iNextBits = nextBits(C35718d.m144761g(i14));
            } else {
                do {
                    iNextInt = nextInt() >>> 1;
                    i13 = iNextInt % i14;
                } while ((iNextInt - i13) + (i14 - 1) < 0);
                iNextBits = i13;
            }
            return i11 + iNextBits;
        }
        while (true) {
            int iNextInt2 = nextInt();
            if (i11 <= iNextInt2 && iNextInt2 < i12) {
                return iNextInt2;
            }
        }
    }

    public long nextLong(long j11, long j12) {
        long jNextLong;
        long j13;
        long jNextBits;
        int iNextInt;
        C35718d.m144760f(j11, j12);
        long j14 = j12 - j11;
        if (j14 > 0) {
            if (((-j14) & j14) == j14) {
                int i11 = (int) j14;
                int i12 = (int) (j14 >>> 32);
                if (i11 != 0) {
                    iNextInt = nextBits(C35718d.m144761g(i11));
                } else if (i12 == 1) {
                    iNextInt = nextInt();
                } else {
                    jNextBits = (nextBits(C35718d.m144761g(i12)) << 32) + (nextInt() & 4294967295L);
                }
                jNextBits = iNextInt & 4294967295L;
            } else {
                do {
                    jNextLong = nextLong() >>> 1;
                    j13 = jNextLong % j14;
                } while ((jNextLong - j13) + (j14 - 1) < 0);
                jNextBits = j13;
            }
            return j11 + jNextBits;
        }
        while (true) {
            long jNextLong2 = nextLong();
            if (j11 <= jNextLong2 && jNextLong2 < j12) {
                return jNextLong2;
            }
        }
    }

    @NotNull
    public byte[] nextBytes(@NotNull byte[] array) {
        C35645f0.m144276p(array, "array");
        return nextBytes(array, 0, array.length);
    }

    @NotNull
    public byte[] nextBytes(int i11) {
        return nextBytes(new byte[i11]);
    }
}
