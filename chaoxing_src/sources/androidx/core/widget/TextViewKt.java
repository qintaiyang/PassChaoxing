package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39216r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,97:1\n65#1:98\n77#1,4:99\n93#1,3:103\n65#1,16:106\n93#1,3:122\n65#1,16:125\n93#1,3:141\n*S KotlinDebug\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n35#1:98\n35#1:99,4\n35#1:103,3\n49#1:106,16\n49#1:122,3\n58#1:125,16\n58#1:141,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TextViewKt {
    @NotNull
    public static final TextWatcher addTextChangedListener(@NotNull TextView textView, @NotNull InterfaceC39216r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C35487h2> interfaceC39216r, @NotNull InterfaceC39216r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C35487h2> interfaceC39216r2, @NotNull InterfaceC39210l<? super Editable, C35487h2> interfaceC39210l) {
        TextViewKt$addTextChangedListener$textWatcher$1 textViewKt$addTextChangedListener$textWatcher$1 = new TextViewKt$addTextChangedListener$textWatcher$1(interfaceC39210l, interfaceC39216r, interfaceC39216r2);
        textView.addTextChangedListener(textViewKt$addTextChangedListener$textWatcher$1);
        return textViewKt$addTextChangedListener$textWatcher$1;
    }

    public static /* synthetic */ TextWatcher addTextChangedListener$default(TextView textView, InterfaceC39216r interfaceC39216r, InterfaceC39216r interfaceC39216r2, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39216r = new InterfaceC39216r<CharSequence, Integer, Integer, Integer, C35487h2>() { // from class: androidx.core.widget.TextViewKt.addTextChangedListener.1
                public final void invoke(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
                }

                @Override // q50.InterfaceC39216r
                public /* bridge */ /* synthetic */ C35487h2 invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
                    invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 2) != 0) {
            interfaceC39216r2 = new InterfaceC39216r<CharSequence, Integer, Integer, Integer, C35487h2>() { // from class: androidx.core.widget.TextViewKt.addTextChangedListener.2
                public final void invoke(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
                }

                @Override // q50.InterfaceC39216r
                public /* bridge */ /* synthetic */ C35487h2 invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
                    invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 4) != 0) {
            interfaceC39210l = new InterfaceC39210l<Editable, C35487h2>() { // from class: androidx.core.widget.TextViewKt.addTextChangedListener.3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Editable editable) {
                }

                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Editable editable) {
                    invoke2(editable);
                    return C35487h2.f133515a;
                }
            };
        }
        TextViewKt$addTextChangedListener$textWatcher$1 textViewKt$addTextChangedListener$textWatcher$1 = new TextViewKt$addTextChangedListener$textWatcher$1(interfaceC39210l, interfaceC39216r, interfaceC39216r2);
        textView.addTextChangedListener(textViewKt$addTextChangedListener$textWatcher$1);
        return textViewKt$addTextChangedListener$textWatcher$1;
    }

    @NotNull
    public static final TextWatcher doAfterTextChanged(@NotNull TextView textView, @NotNull final InterfaceC39210l<? super Editable, C35487h2> interfaceC39210l) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
                interfaceC39210l.invoke(editable);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }

    @NotNull
    public static final TextWatcher doBeforeTextChanged(@NotNull TextView textView, @NotNull final InterfaceC39216r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C35487h2> interfaceC39216r) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
                interfaceC39216r.invoke(charSequence, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }

    @NotNull
    public static final TextWatcher doOnTextChanged(@NotNull TextView textView, @NotNull final InterfaceC39216r<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C35487h2> interfaceC39216r) {
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
                interfaceC39216r.invoke(charSequence, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence charSequence, int i11, int i12, int i13) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }
}
