package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39216r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n*L\n1#1,97:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TextViewKt$addTextChangedListener$textWatcher$1 implements TextWatcher {
    final /* synthetic */ InterfaceC39210l<Editable, C35487h2> $afterTextChanged;
    final /* synthetic */ InterfaceC39216r<CharSequence, Integer, Integer, Integer, C35487h2> $beforeTextChanged;
    final /* synthetic */ InterfaceC39216r<CharSequence, Integer, Integer, Integer, C35487h2> $onTextChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public TextViewKt$addTextChangedListener$textWatcher$1(InterfaceC39210l<? super Editable, C35487h2> interfaceC39210l, InterfaceC39216r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C35487h2> interfaceC39216r, InterfaceC39216r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C35487h2> interfaceC39216r2) {
        this.$afterTextChanged = interfaceC39210l;
        this.$beforeTextChanged = interfaceC39216r;
        this.$onTextChanged = interfaceC39216r2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@Nullable Editable editable) {
        this.$afterTextChanged.invoke(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
        this.$beforeTextChanged.invoke(charSequence, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
        this.$onTextChanged.invoke(charSequence, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
    }
}
