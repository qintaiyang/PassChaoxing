package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.ArrayList;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.br */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public enum EnumC25616br {
    BOOLEAN(4, 1),
    CHAR(5, 2),
    FLOAT(6, 4),
    DOUBLE(7, 8),
    BYTE(8, 1),
    SHORT(9, 2),
    INT(10, 4),
    LONG(11, 8);


    /* renamed from: k */
    @NotNull
    public static final a f97883k = new a(0 == true ? 1 : 0);

    /* renamed from: m */
    @NotNull
    private static final Map<Integer, Integer> f97885m;

    /* renamed from: n */
    @NotNull
    private static final Map<Integer, EnumC25616br> f97886n;

    /* renamed from: i */
    public final int f97887i;

    /* renamed from: j */
    public final int f97888j;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.br$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC25616br[] enumC25616brArrValues = values();
        ArrayList arrayList = new ArrayList(enumC25616brArrValues.length);
        for (EnumC25616br enumC25616br : enumC25616brArrValues) {
            arrayList.add(C35632j1.m144207a(Integer.valueOf(enumC25616br.f97887i), Integer.valueOf(enumC25616br.f97888j)));
        }
        f97885m = C35391k1.m142601B0(arrayList);
        EnumC25616br[] enumC25616brArrValues2 = values();
        ArrayList arrayList2 = new ArrayList(enumC25616brArrValues2.length);
        for (EnumC25616br enumC25616br2 : enumC25616brArrValues2) {
            arrayList2.add(C35632j1.m144207a(Integer.valueOf(enumC25616br2.f97887i), enumC25616br2));
        }
        f97886n = C35391k1.m142601B0(arrayList2);
    }

    EnumC25616br(int i11, int i12) {
        this.f97887i = i11;
        this.f97888j = i12;
    }
}
