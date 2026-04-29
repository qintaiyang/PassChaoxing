package com.networkbench.agent.impl.kshark;

import java.util.ArrayList;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum PrimitiveType {
    BOOLEAN(4, 1),
    CHAR(5, 2),
    FLOAT(6, 4),
    DOUBLE(7, 8),
    BYTE(8, 1),
    SHORT(9, 2),
    INT(10, 4),
    LONG(11, 8);


    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int REFERENCE_HPROF_TYPE = 2;

    @NotNull
    private static final Map<Integer, Integer> byteSizeByHprofType;

    @NotNull
    private static final Map<Integer, PrimitiveType> primitiveTypeByHprofType;
    private final int byteSize;
    private final int hprofType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<Integer, Integer> getByteSizeByHprofType() {
            return PrimitiveType.byteSizeByHprofType;
        }

        @NotNull
        public final Map<Integer, PrimitiveType> getPrimitiveTypeByHprofType() {
            return PrimitiveType.primitiveTypeByHprofType;
        }
    }

    static {
        PrimitiveType[] primitiveTypeArrValues = values();
        ArrayList arrayList = new ArrayList(primitiveTypeArrValues.length);
        for (PrimitiveType primitiveType : primitiveTypeArrValues) {
            arrayList.add(C35632j1.m144207a(Integer.valueOf(primitiveType.hprofType), Integer.valueOf(primitiveType.byteSize)));
        }
        byteSizeByHprofType = C35391k1.m142601B0(arrayList);
        PrimitiveType[] primitiveTypeArrValues2 = values();
        ArrayList arrayList2 = new ArrayList(primitiveTypeArrValues2.length);
        for (PrimitiveType primitiveType2 : primitiveTypeArrValues2) {
            arrayList2.add(C35632j1.m144207a(Integer.valueOf(primitiveType2.hprofType), primitiveType2));
        }
        primitiveTypeByHprofType = C35391k1.m142601B0(arrayList2);
    }

    public final int getByteSize() {
        return this.byteSize;
    }

    public final int getHprofType() {
        return this.hprofType;
    }

    PrimitiveType(int i11, int i12) {
        this.hprofType = i11;
        this.byteSize = i12;
    }
}
