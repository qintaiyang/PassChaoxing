package com.chaoxing.libspeechrecognizer.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.chaoxing.libspeechrecognizer.C8176R;
import com.chaoxing.libspeechrecognizer.C8180d;
import com.chaoxing.libspeechrecognizer.InterfaceC8181e;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC8195a extends Dialog {

    /* renamed from: a */
    public RecordPanelView f26676a;

    /* renamed from: b */
    public boolean f26677b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.a$a */
    public class a implements DialogInterface.OnKeyListener {
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
            return i11 == 4 && keyEvent.getRepeatCount() == 0;
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.a$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final Rect f26679a = new Rect();

        /* renamed from: b */
        public final int f26680b;

        /* renamed from: c */
        public final /* synthetic */ View f26681c;

        public b(View view) {
            this.f26681c = view;
            this.f26680b = Math.round(C8180d.m31364a(DialogC8195a.this.getContext(), 100.0f));
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f26681c.getWindowVisibleDisplayFrame(this.f26679a);
            boolean z11 = this.f26679a.height() - this.f26681c.getRootView().getHeight() > this.f26680b;
            if (z11 == DialogC8195a.this.f26677b) {
                return;
            }
            DialogC8195a.this.f26677b = z11;
            DialogC8195a.this.f26676a.m31419s(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libspeechrecognizer.widget.a$c */
    public class c implements InterfaceC8181e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC8181e f26683a;

        public c(InterfaceC8181e interfaceC8181e) {
            this.f26683a = interfaceC8181e;
        }

        @Override // com.chaoxing.libspeechrecognizer.InterfaceC8181e
        /* renamed from: a */
        public void mo31375a() {
            this.f26683a.mo31375a();
        }

        @Override // com.chaoxing.libspeechrecognizer.InterfaceC8181e
        /* renamed from: b */
        public void mo31376b(Throwable th2) {
            this.f26683a.mo31376b(th2);
        }

        @Override // com.chaoxing.libspeechrecognizer.InterfaceC8181e
        /* renamed from: c */
        public void mo31377c(File file, String str, long j11) {
            this.f26683a.mo31377c(file, str, j11);
        }
    }

    public DialogC8195a(Context context) {
        super(context, C8176R.style.record_recognizer_dialog);
        RecordPanelView recordPanelView = new RecordPanelView(context);
        this.f26676a = recordPanelView;
        setContentView(recordPanelView);
    }

    /* renamed from: d */
    public RecordPanelView m31442d() {
        return this.f26676a;
    }

    /* renamed from: e */
    public void m31443e(InterfaceC8181e interfaceC8181e) {
        if (interfaceC8181e != null) {
            this.f26676a.setOnRecognizerListener(new c(interfaceC8181e));
        } else {
            this.f26676a.setOnRecognizerListener(null);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!isShowing()) {
            return;
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        setOnKeyListener(new a());
        View decorView = getWindow().getDecorView();
        if (decorView == null) {
            return;
        }
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new b(decorView));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }
}
