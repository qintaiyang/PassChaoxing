package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Picture;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35639c0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PictureKt {
    @NotNull
    public static final Picture record(@NotNull Picture picture, int i11, int i12, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        Canvas canvasBeginRecording = picture.beginRecording(i11, i12);
        try {
            interfaceC39210l.invoke(canvasBeginRecording);
            return picture;
        } finally {
            C35639c0.m144233d(1);
            picture.endRecording();
            C35639c0.m144232c(1);
        }
    }
}
