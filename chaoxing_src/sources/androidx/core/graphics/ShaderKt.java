package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Shader;
import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ShaderKt {
    public static final void transform(@NotNull Shader shader, @NotNull InterfaceC39210l<? super Matrix, C35487h2> interfaceC39210l) {
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        interfaceC39210l.invoke(matrix);
        shader.setLocalMatrix(matrix);
    }
}
