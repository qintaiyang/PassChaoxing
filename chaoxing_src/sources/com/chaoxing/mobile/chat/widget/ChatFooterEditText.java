package com.chaoxing.mobile.chat.widget;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.C8620f;
import com.chaoxing.mobile.chat.C8624j;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.fanzhou.p294to.TData;
import java.io.File;
import org.greenrobot.eventbus.EventBus;
import p514df.C32542c;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatFooterEditText extends AppCompatEditText {

    /* renamed from: c */
    public static final int f33629c = 20;

    /* renamed from: d */
    public static final int f33630d = 16908333;

    /* renamed from: e */
    public static final int f33631e = 16908319;

    /* renamed from: f */
    public static final int f33632f = 16908320;

    /* renamed from: g */
    public static final int f33633g = 16908321;

    /* renamed from: h */
    public static final int f33634h = 16908322;

    /* renamed from: a */
    public Observer<TData<File>> f33635a;

    /* renamed from: b */
    public C8624j f33636b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatFooterEditText$a */
    public class C10052a implements C8620f.a {
        public C10052a() {
        }

        @Override // com.chaoxing.mobile.chat.C8620f.a
        /* renamed from: a */
        public boolean mo32539a() {
            ChatFooterEditText.this.onKeyDown(67, new KeyEvent(0, 67));
            return true;
        }
    }

    public ChatFooterEditText(Context context) {
        this(context, null);
    }

    public ChatFooterEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public InputConnection getInputConnection() {
        return this.f33636b;
    }

    public void setImageInputObserver(Observer<TData<File>> observer) {
        this.f33635a = observer;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        C8624j c8624j = new C8624j(super.onCreateInputConnection(outAttrs), false, (LifecycleOwner) getContext());
        this.f33636b = c8624j;
        c8624j.m32548d(this.f33635a);
        this.f33636b.m32538a(new C10052a());
        return this.f33636b;
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        C6335d.m22919d().mo22909i("ChatFooterEditText", "onKeyDown:" + keyCode);
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        if (h11 > oldh && oldh > 0) {
            EventBus.getDefault().post(new C32542c(getContext()));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        int iMax;
        CharSequence charSequenceCoerceToText;
        if (id2 == 16908322) {
            int length = getText().length();
            if (isFocused()) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                length = Math.max(0, Math.max(selectionStart, selectionEnd));
            } else {
                iMax = 0;
            }
            ClipData clipDataM133246d = C32778a.m133243c(getContext()).m133246d();
            if (clipDataM133246d != null && clipDataM133246d.getItemCount() > 0) {
                charSequenceCoerceToText = clipDataM133246d.getItemAt(0).coerceToText(getContext());
            } else {
                charSequenceCoerceToText = null;
            }
            if (charSequenceCoerceToText != null) {
                Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(getContext(), charSequenceCoerceToText, 20);
                Editable text = getText();
                Selection.setSelection(getText(), length);
                text.replace(iMax, length, smiledTextByIconSize);
                return true;
            }
            return true;
        }
        return super.onTextContextMenuItem(id2);
    }

    @Override // android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        return super.requestFocus(direction, previouslyFocusedRect);
    }
}
