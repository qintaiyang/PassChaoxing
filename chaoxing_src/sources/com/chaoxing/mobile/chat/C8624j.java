package com.chaoxing.mobile.chat;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26099e;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8624j extends C8620f {

    /* renamed from: d */
    public static final int f28202d = -5;

    /* renamed from: e */
    public static final Pattern f28203e = Pattern.compile("^点击\\[(http.+)\\]查看表情$");

    /* renamed from: b */
    public LifecycleOwner f28204b;

    /* renamed from: c */
    public Observer<TData<File>> f28205c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.j$a */
    public class a implements Observer<TData<File>> {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f28206a;

        /* renamed from: b */
        public final /* synthetic */ int f28207b;

        public a(final CharSequence val$text, final int val$newCursorPosition) {
            this.f28206a = val$text;
            this.f28207b = val$newCursorPosition;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<File> fileTData) {
            File data;
            C8624j.this.f28205c.onChanged(fileTData);
            if (fileTData == null || (data = fileTData.getData()) == null || !data.isFile()) {
                C8624j.super.commitText(this.f28206a, this.f28207b);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence text, int newCursorPosition) {
        if (this.f28205c != null && text != null) {
            Matcher matcher = f28203e.matcher(text);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                if (strGroup.startsWith("http://pinyin.cn/")) {
                    return super.commitText(text, newCursorPosition);
                }
                String strM4697f = C3030c.m4697f(strGroup);
                File file = new File(strM4697f);
                if (file.isFile()) {
                    TData<File> tData = new TData<>();
                    tData.setResult(1);
                    tData.setData(file);
                    this.f28205c.onChanged(tData);
                    return false;
                }
                LiveData<TData<File>> liveDataM106607e = C26099e.m106607e(strGroup, strM4697f, 10000L);
                if (liveDataM106607e != null) {
                    TData<File> tData2 = new TData<>();
                    tData2.setResult(-5);
                    this.f28205c.onChanged(tData2);
                    liveDataM106607e.observe(this.f28204b, new a(text, newCursorPosition));
                    return false;
                }
            }
        }
        return super.commitText(text, newCursorPosition);
    }

    /* renamed from: d */
    public void m32548d(Observer<TData<File>> observer) {
        this.f28205c = observer;
    }

    public C8624j(InputConnection target, boolean mutable, LifecycleOwner lifecycleOwner) {
        super(target, mutable);
        this.f28204b = lifecycleOwner;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String action, Bundle data) {
        return super.performPrivateCommand(action, data);
    }
}
