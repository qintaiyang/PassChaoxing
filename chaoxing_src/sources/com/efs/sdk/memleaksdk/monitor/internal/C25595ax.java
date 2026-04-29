package com.efs.sdk.memleaksdk.monitor.internal;

import androidx.collection.C0990a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ax */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25595ax {

    /* renamed from: d */
    @NotNull
    public static final a f97655d = new a(0 == true ? 1 : 0);

    /* renamed from: f */
    private static final Map<String, EnumC25602bd> f97656f;

    /* renamed from: a */
    final int f97657a;

    /* renamed from: b */
    @NotNull
    public final EnumC25602bd f97658b;

    /* renamed from: c */
    public final int f97659c;

    /* renamed from: e */
    private final long f97660e;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ax$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C25595ax m104639a(@NotNull InterfaceC25668n source) throws IOException {
            C35645f0.m144276p(source, "source");
            if (source.mo105000b()) {
                throw new IllegalArgumentException("Source has no available bytes");
            }
            String strMo104994a = source.mo104994a(source.mo104991a((byte) 0));
            EnumC25602bd enumC25602bd = (EnumC25602bd) C25595ax.f97656f.get(strMo104994a);
            if (enumC25602bd != null) {
                source.mo105003c(1L);
                return new C25595ax(source.mo105006f(), enumC25602bd, source.mo105005e());
            }
            throw new IllegalStateException(("Unsupported Hprof version [" + strMo104994a + "] not in supported list " + C25595ax.f97656f.keySet()).toString());
        }
    }

    public C25595ax() {
        this(0L, null, 0, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        EnumC25602bd[] enumC25602bdArrValues = EnumC25602bd.values();
        ArrayList arrayList = new ArrayList(enumC25602bdArrValues.length);
        for (EnumC25602bd enumC25602bd : enumC25602bdArrValues) {
            arrayList.add(C35632j1.m144207a(enumC25602bd.f97795e, enumC25602bd));
        }
        f97656f = C35391k1.m142601B0(arrayList);
    }

    public C25595ax(long j11, @NotNull EnumC25602bd version, int i11) {
        C35645f0.m144276p(version, "version");
        this.f97660e = j11;
        this.f97658b = version;
        this.f97659c = i11;
        String str = version.f97795e;
        Charset charset = C36665e.f136435b;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str.getBytes(charset);
        C35645f0.m144275o(bytes, "(this as java.lang.String).getBytes(charset)");
        this.f97657a = bytes.length + 13;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25595ax)) {
            return false;
        }
        C25595ax c25595ax = (C25595ax) obj;
        return this.f97660e == c25595ax.f97660e && C35645f0.m144267g(this.f97658b, c25595ax.f97658b) && this.f97659c == c25595ax.f97659c;
    }

    public int hashCode() {
        int iM1535a = C0990a.m1535a(this.f97660e) * 31;
        EnumC25602bd enumC25602bd = this.f97658b;
        return ((iM1535a + (enumC25602bd != null ? enumC25602bd.hashCode() : 0)) * 31) + this.f97659c;
    }

    @NotNull
    public String toString() {
        return "HprofHeader(heapDumpTimestamp=" + this.f97660e + ", version=" + this.f97658b + ", identifierByteSize=" + this.f97659c + ")";
    }

    public /* synthetic */ C25595ax(long j11, EnumC25602bd enumC25602bd, int i11, int i12) {
        this((i12 & 1) != 0 ? System.currentTimeMillis() : j11, (i12 & 2) != 0 ? EnumC25602bd.ANDROID : enumC25602bd, (i12 & 4) != 0 ? 4 : i11);
    }
}
