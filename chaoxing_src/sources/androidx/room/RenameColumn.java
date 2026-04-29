package androidx.room;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import z40.InterfaceC41872c;
import z40.InterfaceC41873d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Target({ElementType.TYPE})
@InterfaceC41873d(allowedTargets = {AnnotationTarget.CLASS})
@InterfaceC41872c(AnnotationRetention.BINARY)
@Repeatable(Entries.class)
@Retention(RetentionPolicy.CLASS)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public @interface RenameColumn {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Target({ElementType.TYPE})
    @InterfaceC41873d(allowedTargets = {AnnotationTarget.CLASS})
    @InterfaceC41872c(AnnotationRetention.BINARY)
    @Retention(RetentionPolicy.CLASS)
    public @interface Entries {
        RenameColumn[] value();
    }

    String fromColumnName();

    String tableName();

    String toColumnName();
}
