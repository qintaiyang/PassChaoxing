package kotlin.p721io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "2.1")
@InterfaceC35689k2(markerClass = {InterfaceC35590r.class})
/* renamed from: kotlin.io.path.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35594s {
    /* renamed from: a */
    void mo144114a(@NotNull InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC39214p);

    /* renamed from: b */
    void mo144115b(@NotNull InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC39214p);

    /* renamed from: c */
    void mo144116c(@NotNull InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC39214p);

    /* renamed from: d */
    void mo144117d(@NotNull InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC39214p);
}
