package kotlin.p721io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.path.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35598t implements InterfaceC35594s {

    /* renamed from: a */
    @Nullable
    public InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> f133599a;

    /* renamed from: b */
    @Nullable
    public InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> f133600b;

    /* renamed from: c */
    @Nullable
    public InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> f133601c;

    /* renamed from: d */
    @Nullable
    public InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> f133602d;

    /* renamed from: e */
    public boolean f133603e;

    @Override // kotlin.p721io.path.InterfaceC35594s
    /* renamed from: a */
    public void mo144114a(@NotNull InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> function) {
        C35645f0.m144276p(function, "function");
        m144122f();
        m144123g(this.f133602d, "onPostVisitDirectory");
        this.f133602d = function;
    }

    @Override // kotlin.p721io.path.InterfaceC35594s
    /* renamed from: b */
    public void mo144115b(@NotNull InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> function) {
        C35645f0.m144276p(function, "function");
        m144122f();
        m144123g(this.f133600b, "onVisitFile");
        this.f133600b = function;
    }

    @Override // kotlin.p721io.path.InterfaceC35594s
    /* renamed from: c */
    public void mo144116c(@NotNull InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> function) {
        C35645f0.m144276p(function, "function");
        m144122f();
        m144123g(this.f133599a, "onPreVisitDirectory");
        this.f133599a = function;
    }

    @Override // kotlin.p721io.path.InterfaceC35594s
    /* renamed from: d */
    public void mo144117d(@NotNull InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> function) {
        C35645f0.m144276p(function, "function");
        m144122f();
        m144123g(this.f133601c, "onVisitFileFailed");
        this.f133601c = function;
    }

    /* renamed from: f */
    public final void m144122f() {
        if (this.f133603e) {
            throw new IllegalStateException("This builder was already built");
        }
    }

    /* renamed from: g */
    public final void m144123g(Object obj, String str) {
        if (obj == null) {
            return;
        }
        throw new IllegalStateException(str + " was already defined");
    }

    @NotNull
    /* renamed from: e */
    public final FileVisitor<Path> m144121e() {
        m144122f();
        this.f133603e = true;
        return C35548h.m143977a(new C35606v(this.f133599a, this.f133600b, this.f133601c, this.f133602d));
    }
}
