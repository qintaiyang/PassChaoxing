package io.noties.markwon;

import android.content.Context;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.core.C34195a;
import java.util.List;
import je.C35139a;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class AbstractC34197e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.e$a */
    public interface a {
        @NonNull
        /* renamed from: a */
        a mo137483a(@NonNull InterfaceC34296i interfaceC34296i);

        @NonNull
        /* renamed from: b */
        a mo137484b(@NonNull Iterable<? extends InterfaceC34296i> iterable);

        @NonNull
        AbstractC34197e build();

        @NonNull
        /* renamed from: c */
        a mo137485c(@NonNull TextView.BufferType bufferType);

        @NonNull
        /* renamed from: d */
        a mo137486d(@NonNull b bVar);

        @NonNull
        /* renamed from: e */
        a mo137487e(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.e$b */
    public interface b {
        /* renamed from: a */
        void mo137488a(@NonNull TextView textView, @NonNull Spanned spanned, @NonNull TextView.BufferType bufferType, @NonNull Runnable runnable);
    }

    @NonNull
    /* renamed from: c */
    public abstract C34216g mo137473c();

    @Nullable
    /* renamed from: e */
    public abstract <P extends InterfaceC34296i> P mo137474e(@NonNull Class<P> cls);

    @NonNull
    /* renamed from: f */
    public abstract List<? extends InterfaceC34296i> mo137475f();

    /* renamed from: g */
    public abstract boolean mo137476g(@NonNull Class<? extends InterfaceC34296i> cls);

    @NonNull
    /* renamed from: h */
    public abstract Node mo137477h(@NonNull String str);

    @NonNull
    /* renamed from: i */
    public abstract Spanned mo137478i(@NonNull Node node, C35139a c35139a);

    @NonNull
    /* renamed from: j */
    public abstract <P extends InterfaceC34296i> P mo137479j(@NonNull Class<P> cls);

    /* renamed from: k */
    public abstract void mo137480k(@NonNull TextView textView, @NonNull String str);

    /* renamed from: l */
    public abstract void mo137481l(@NonNull TextView textView, @NonNull Spanned spanned);

    @NonNull
    /* renamed from: m */
    public abstract Spanned mo137482m(@NonNull String str);

    @NonNull
    /* renamed from: a */
    public static a m137470a(@NonNull Context context) {
        return new C34215f(context).mo137483a(C34195a.m137444t());
    }

    @NonNull
    /* renamed from: b */
    public static a m137471b(@NonNull Context context) {
        return new C34215f(context);
    }

    @NonNull
    /* renamed from: d */
    public static AbstractC34197e m137472d(@NonNull Context context) {
        return m137470a(context).mo137483a(C34195a.m137444t()).build();
    }
}
