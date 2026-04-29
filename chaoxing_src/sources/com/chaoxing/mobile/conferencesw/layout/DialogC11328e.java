package com.chaoxing.mobile.conferencesw.layout;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.conferencesw.layout.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC11328e extends Dialog {

    /* renamed from: a */
    public Context f38396a;

    /* renamed from: b */
    public TextView f38397b;

    /* renamed from: c */
    public ImageView f38398c;

    /* renamed from: d */
    public CircleProgressBar f38399d;

    /* renamed from: e */
    public View f38400e;

    /* renamed from: f */
    public TextView f38401f;

    /* renamed from: g */
    public String f38402g;

    /* renamed from: h */
    public String f38403h;

    /* renamed from: i */
    public TextView f38404i;

    /* renamed from: j */
    public Attachment f38405j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.e$a */
    public class a extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f38406d;

        public a(final String val$imagePath) {
            this.f38406d = val$imagePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            DialogC11328e.this.f38399d.setVisibility(8);
            if (resource == null) {
                DialogC11328e.this.f38401f.setVisibility(0);
            } else {
                DialogC11328e.this.f38398c.setImageBitmap(resource);
                C26119y.m106935m0(resource, this.f38406d);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            DialogC11328e.this.f38398c.setImageResource(C8207R.drawable.ic_default_image);
            DialogC11328e.this.f38399d.setVisibility(0);
            DialogC11328e.this.f38401f.setVisibility(8);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            DialogC11328e.this.f38399d.setVisibility(8);
            DialogC11328e.this.f38401f.setVisibility(0);
            if (C26117w.m106865q(this.f38406d)) {
                return;
            }
            File file = new File(this.f38406d);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public DialogC11328e(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f38396a = context;
        m43432k();
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m43422a(DialogC11328e dialogC11328e, View view) {
        C26117w.m106850b(dialogC11328e.f38396a, dialogC11328e.f38397b.getText().toString());
        Context context = dialogC11328e.f38396a;
        C6518a.m23606k(context, context.getString(C8207R.string.course_online_clipboard_tip)).m23623s();
        return true;
    }

    /* renamed from: h */
    public void m43429h(String inviteCode, String imageUrl) {
        this.f38402g = inviteCode;
        this.f38403h = imageUrl;
        if (!C26117w.m106865q(inviteCode)) {
            this.f38397b.setText("  " + inviteCode);
        }
        if (C26117w.m106865q(imageUrl)) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        String strM4697f = C3030c.m4697f(imageUrl);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            imageUrl = Uri.fromFile(new File(strM4697f)).toString();
        }
        ComponentCallbacks2C5403c.m17354E(this.f38396a).mo17592t().load(imageUrl).m17544j1(new a(strM4697f));
    }

    /* renamed from: i */
    public final void m43430i() {
        if (this.f38405j == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(this.f38405j);
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: j */
    public final void m43431j() {
        this.f38400e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.layout.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC11328e.m43425d(this.f38394a, view);
            }
        });
        this.f38397b.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chaoxing.mobile.conferencesw.layout.d
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return DialogC11328e.m43422a(this.f38395a, view);
            }
        });
    }

    /* renamed from: k */
    public final void m43432k() {
        super.setContentView(C8207R.layout.dialog_live_qrcode_view);
        this.f38397b = (TextView) findViewById(C8207R.id.tvInvitCode);
        this.f38404i = (TextView) findViewById(C8207R.id.tv_link);
        this.f38398c = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f38399d = (CircleProgressBar) findViewById(C8207R.id.pbLoading);
        this.f38400e = findViewById(C8207R.id.ivForward);
        m43431j();
        this.f38399d.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tvReloadQRCode);
        this.f38401f = textView;
        textView.setVisibility(8);
        this.f38401f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.layout.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC11328e.m43423b(this.f38392a, view);
            }
        });
        findViewById(C8207R.id.iv_copy_link).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.layout.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC11328e.m43424c(this.f38393a, view);
            }
        });
    }

    /* renamed from: l */
    public void m43433l(Attachment attWebPage) {
        this.f38405j = attWebPage;
    }

    /* renamed from: m */
    public void m43434m(String liveUrl) {
        C6784m.m24777m(this.f38404i, liveUrl);
    }

    /* renamed from: b */
    public static /* synthetic */ void m43423b(DialogC11328e dialogC11328e, View view) {
        dialogC11328e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC11328e.m43429h(dialogC11328e.f38402g, dialogC11328e.f38403h);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m43424c(DialogC11328e dialogC11328e, View view) {
        dialogC11328e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26117w.m106850b(dialogC11328e.f38396a, dialogC11328e.f38404i.getText().toString());
        Context context = dialogC11328e.f38396a;
        C6518a.m23606k(context, context.getString(C8207R.string.course_online_clipboard_tip)).m23623s();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m43425d(DialogC11328e dialogC11328e, View view) {
        dialogC11328e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC11328e.m43430i();
        NBSActionInstrumentation.onClickEventExit();
    }
}
