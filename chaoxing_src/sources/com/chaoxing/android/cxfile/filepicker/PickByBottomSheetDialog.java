package com.chaoxing.android.cxfile.filepicker;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.android.cxfile.filepicker.PickByBottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PickByBottomSheetDialog extends BottomSheetDialog {

    /* renamed from: g */
    public static final int f19282g = 0;

    /* renamed from: h */
    public static final int f19283h = 1;

    /* renamed from: a */
    public int f19284a;

    /* renamed from: b */
    public InterfaceC6266a f19285b;

    /* renamed from: c */
    public TextView f19286c;

    /* renamed from: d */
    public ImageView f19287d;

    /* renamed from: e */
    public TextView f19288e;

    /* renamed from: f */
    public ImageView f19289f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.PickByBottomSheetDialog$a */
    public interface InterfaceC6266a {
        /* renamed from: a */
        void mo22581a(int i11);
    }

    public PickByBottomSheetDialog(@NonNull Context context) {
        super(context);
        this.f19284a = 0;
        m22683e();
    }

    /* renamed from: d */
    public final void m22682d() {
        if (this.f19284a == 0) {
            this.f19286c.setTextColor(-16737793);
            this.f19287d.setImageResource(C6273R.mipmap.cxfile_picker_checked_18);
            this.f19288e.setTextColor(-13421773);
            this.f19289f.setImageDrawable(null);
            return;
        }
        this.f19288e.setTextColor(-16737793);
        this.f19289f.setImageResource(C6273R.mipmap.cxfile_picker_checked_18);
        this.f19286c.setTextColor(-13421773);
        this.f19287d.setImageDrawable(null);
    }

    /* renamed from: f */
    public PickByBottomSheetDialog m22684f(InterfaceC6266a interfaceC6266a) {
        this.f19285b = interfaceC6266a;
        return this;
    }

    /* renamed from: g */
    public PickByBottomSheetDialog m22685g(int i11) {
        if (i11 != this.f19284a) {
            this.f19284a = i11;
            m22682d();
        }
        return this;
    }

    /* renamed from: b */
    public static /* synthetic */ void m22680b(PickByBottomSheetDialog pickByBottomSheetDialog, View view) {
        pickByBottomSheetDialog.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (pickByBottomSheetDialog.f19284a != 0) {
            pickByBottomSheetDialog.m22685g(0);
            pickByBottomSheetDialog.m22682d();
            pickByBottomSheetDialog.f19285b.mo22581a(pickByBottomSheetDialog.f19284a);
        }
        pickByBottomSheetDialog.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m22681c(PickByBottomSheetDialog pickByBottomSheetDialog, View view) {
        pickByBottomSheetDialog.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (pickByBottomSheetDialog.f19284a != 1) {
            pickByBottomSheetDialog.m22685g(1);
            pickByBottomSheetDialog.m22682d();
            pickByBottomSheetDialog.f19285b.mo22581a(pickByBottomSheetDialog.f19284a);
        }
        pickByBottomSheetDialog.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public void m22683e() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C6273R.layout.cxfile_picker_dialog_pick_by, (ViewGroup) null);
        this.f19286c = (TextView) viewInflate.findViewById(C6273R.id.tvByCategory);
        this.f19287d = (ImageView) viewInflate.findViewById(C6273R.id.ivByCategory);
        this.f19288e = (TextView) viewInflate.findViewById(C6273R.id.tvByPath);
        this.f19289f = (ImageView) viewInflate.findViewById(C6273R.id.ivByPath);
        this.f19286c.setOnClickListener(new View.OnClickListener() { // from class: g9.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PickByBottomSheetDialog.m22680b(this.f127751a, view);
            }
        });
        this.f19288e.setOnClickListener(new View.OnClickListener() { // from class: g9.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PickByBottomSheetDialog.m22681c(this.f127753a, view);
            }
        });
        setContentView(viewInflate);
        m22682d();
    }

    public PickByBottomSheetDialog(@NonNull Context context, int i11) {
        super(context, i11);
        this.f19284a = 0;
        m22683e();
    }

    public PickByBottomSheetDialog(@NonNull Context context, boolean z11, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z11, onCancelListener);
        this.f19284a = 0;
        m22683e();
    }
}
