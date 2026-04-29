package com.chaoxing.reader;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC23718f extends Dialog {

    /* renamed from: a */
    public final View.OnClickListener f88406a;

    /* renamed from: b */
    public final String f88407b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.f$a */
    public static class a {

        /* renamed from: a */
        public final View.OnClickListener f88408a;

        /* renamed from: b */
        public final Context f88409b;

        /* renamed from: c */
        public String f88410c;

        /* renamed from: c */
        public DialogC23718f m95822c() {
            return new DialogC23718f(this.f88409b, this);
        }

        /* renamed from: e */
        public a m95824e(String message) {
            this.f88410c = message;
            return this;
        }

        public a(Context context, View.OnClickListener mOnClickListener) {
            this.f88409b = context;
            this.f88408a = mOnClickListener;
        }

        /* renamed from: d */
        public a m95823d(boolean have) {
            return this;
        }

        /* renamed from: f */
        public a m95825f(String title) {
            return this;
        }
    }

    public DialogC23718f(@NonNull Context context, a builder) {
        super(context, C23502R.style.lib_reader_dialog_style);
        this.f88407b = builder.f88410c;
        this.f88406a = builder.f88408a;
    }

    /* renamed from: a */
    public final void m95819a() {
        TextView textView = (TextView) findViewById(C23502R.id.tv_confirm);
        TextView textView2 = (TextView) findViewById(C23502R.id.tv_message);
        TextView textView3 = (TextView) findViewById(C23502R.id.tv_cancel);
        View.OnClickListener onClickListener = this.f88406a;
        if (onClickListener != null) {
            textView.setOnClickListener(onClickListener);
            textView3.setOnClickListener(this.f88406a);
        }
        if (TextUtils.isEmpty(this.f88407b)) {
            return;
        }
        textView2.setText(this.f88407b);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C23502R.layout.lib_reader_delete_dialog);
        m95819a();
    }
}
