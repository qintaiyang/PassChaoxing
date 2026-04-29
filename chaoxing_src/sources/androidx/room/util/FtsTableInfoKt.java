package androidx.room.util;

import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36707z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FtsTableInfoKt {
    public static final boolean equalsCommon(@NotNull FtsTableInfo ftsTableInfo, @Nullable Object obj) {
        C35645f0.m144276p(ftsTableInfo, "<this>");
        if (ftsTableInfo == obj) {
            return true;
        }
        if (!(obj instanceof FtsTableInfo)) {
            return false;
        }
        FtsTableInfo ftsTableInfo2 = (FtsTableInfo) obj;
        if (C35645f0.m144267g(ftsTableInfo.name, ftsTableInfo2.name) && C35645f0.m144267g(ftsTableInfo.columns, ftsTableInfo2.columns)) {
            return C35645f0.m144267g(ftsTableInfo.options, ftsTableInfo2.options);
        }
        return false;
    }

    public static final int hashCodeCommon(@NotNull FtsTableInfo ftsTableInfo) {
        C35645f0.m144276p(ftsTableInfo, "<this>");
        return (((ftsTableInfo.name.hashCode() * 31) + ftsTableInfo.columns.hashCode()) * 31) + ftsTableInfo.options.hashCode();
    }

    @NotNull
    public static final String toStringCommon(@NotNull FtsTableInfo ftsTableInfo) {
        C35645f0.m144276p(ftsTableInfo, "<this>");
        return C36707z.m150562x("\n            |FtsTableInfo {\n            |   name = '" + ftsTableInfo.name + "',\n            |   columns = {" + TableInfoKt.formatString(C35411r0.m143391v5(ftsTableInfo.columns)) + "\n            |   options = {" + TableInfoKt.formatString(C35411r0.m143391v5(ftsTableInfo.options)) + "\n            |}\n        ", null, 1, null);
    }
}
