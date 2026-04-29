package kotlin.time;

import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36700v0;
import kotlin.time.Instant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36729n
/* renamed from: kotlin.time.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36738w {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.w$a */
    public static final class a implements InterfaceC36738w {

        /* renamed from: a */
        @NotNull
        public final String f136650a;

        /* renamed from: b */
        @NotNull
        public final CharSequence f136651b;

        @Override // kotlin.time.InterfaceC36738w
        @Nullable
        /* renamed from: a */
        public Instant mo150820a() {
            return null;
        }

        public a(@NotNull String error, @NotNull CharSequence input) {
            C35645f0.m144276p(error, "error");
            C35645f0.m144276p(input, "input");
            this.f136650a = error;
            this.f136651b = input;
        }

        @NotNull
        /* renamed from: b */
        public final String m150821b() {
            return this.f136650a;
        }

        @NotNull
        /* renamed from: c */
        public final CharSequence m150822c() {
            return this.f136651b;
        }

        @Override // kotlin.time.InterfaceC36738w
        @NotNull
        public Instant toInstant() {
            throw new InstantFormatException(this.f136650a + " when parsing an Instant from \"" + C36737v.m150793D(this.f136651b, 64) + C36700v0.f136558b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.time.w$b */
    public static final class b implements InterfaceC36738w {

        /* renamed from: a */
        public final long f136652a;

        /* renamed from: b */
        public final int f136653b;

        @Override // kotlin.time.InterfaceC36738w
        @Nullable
        /* renamed from: a */
        public Instant mo150820a() {
            long j11 = this.f136652a;
            Instant.C36708a c36708a = Instant.Companion;
            if (j11 < c36708a.m150570h().getEpochSeconds() || this.f136652a > c36708a.m150569g().getEpochSeconds()) {
                return null;
            }
            return c36708a.m150565b(this.f136652a, this.f136653b);
        }

        /* renamed from: b */
        public final long m150823b() {
            return this.f136652a;
        }

        /* renamed from: c */
        public final int m150824c() {
            return this.f136653b;
        }

        @Override // kotlin.time.InterfaceC36738w
        @NotNull
        public Instant toInstant() {
            long j11 = this.f136652a;
            Instant.C36708a c36708a = Instant.Companion;
            if (j11 >= c36708a.m150570h().getEpochSeconds() && this.f136652a <= c36708a.m150569g().getEpochSeconds()) {
                return c36708a.m150565b(this.f136652a, this.f136653b);
            }
            throw new InstantFormatException("The parsed date is outside the range representable by Instant (Unix epoch second " + this.f136652a + ')');
        }

        public b(long j11, int i11) {
            this.f136652a = j11;
            this.f136653b = i11;
        }
    }

    @Nullable
    /* renamed from: a */
    Instant mo150820a();

    @NotNull
    Instant toInstant();
}
