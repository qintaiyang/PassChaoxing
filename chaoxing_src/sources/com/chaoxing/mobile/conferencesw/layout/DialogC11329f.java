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
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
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
/* renamed from: com.chaoxing.mobile.conferencesw.layout.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC11329f extends Dialog {

    /* renamed from: a */
    public Context f38408a;

    /* renamed from: b */
    public TextView f38409b;

    /* renamed from: c */
    public ImageView f38410c;

    /* renamed from: d */
    public CircleProgressBar f38411d;

    /* renamed from: e */
    public View f38412e;

    /* renamed from: f */
    public TextView f38413f;

    /* renamed from: g */
    public String f38414g;

    /* renamed from: h */
    public String f38415h;

    /* renamed from: i */
    public AttWebPage f38416i;

    /* renamed from: j */
    public TextView f38417j;

    /* renamed from: k */
    public TextView f38418k;

    /* renamed from: l */
    public TextView f38419l;

    /* renamed from: m */
    public TextView f38420m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.f$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC11329f dialogC11329f = DialogC11329f.this;
            dialogC11329f.m43445j(dialogC11329f.f38414g, DialogC11329f.this.f38415h);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.f$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C26117w.m106850b(DialogC11329f.this.f38408a, DialogC11329f.this.f38417j.getText().toString());
            C6518a.m23606k(DialogC11329f.this.f38408a, DialogC11329f.this.f38408a.getString(C8207R.string.copy_success)).m23623s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.f$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC11329f.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.f$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C26117w.m106850b(DialogC11329f.this.f38408a, DialogC11329f.this.f38409b.getText().toString());
            C6518a.m23606k(DialogC11329f.this.f38408a, DialogC11329f.this.f38408a.getString(C8207R.string.copy_success)).m23623s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.f$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC11329f.this.m43446k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.f$f */
    public class f implements View.OnLongClickListener {
        public f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(DialogC11329f.this.f38408a, DialogC11329f.this.f38409b.getText().toString());
            C6518a.m23606k(DialogC11329f.this.f38408a, DialogC11329f.this.f38408a.getString(C8207R.string.copy_success)).m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.layout.f$g */
    public class g extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f38427d;

        public g(final String val$imagePath) {
            this.f38427d = val$imagePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            DialogC11329f.this.f38411d.setVisibility(8);
            if (resource == null) {
                DialogC11329f.this.f38413f.setVisibility(0);
            } else {
                DialogC11329f.this.f38410c.setImageBitmap(resource);
                C26119y.m106935m0(resource, this.f38427d);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            DialogC11329f.this.f38410c.setImageResource(C8207R.drawable.ic_default_image);
            DialogC11329f.this.f38411d.setVisibility(0);
            DialogC11329f.this.f38413f.setVisibility(8);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            DialogC11329f.this.f38411d.setVisibility(8);
            DialogC11329f.this.f38413f.setVisibility(0);
            if (C26117w.m106865q(this.f38427d)) {
                return;
            }
            File file = new File(this.f38427d);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public DialogC11329f(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f38408a = context;
        m43448m();
    }

    /* renamed from: j */
    public void m43445j(String inviteCode, String imageUrl) {
        this.f38414g = inviteCode;
        this.f38415h = imageUrl;
        if (!C26117w.m106865q(inviteCode)) {
            this.f38409b.setText("  " + inviteCode);
        }
        if (C26117w.m106865q(imageUrl)) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        String strM4697f = C3030c.m4697f(imageUrl);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            imageUrl = Uri.fromFile(new File(strM4697f)).toString();
        }
        ComponentCallbacks2C5403c.m17354E(this.f38408a).mo17592t().load(imageUrl).m17544j1(new g(strM4697f));
    }

    /* renamed from: k */
    public final void m43446k() {
        AttWebPage attWebPage = this.f38416i;
        if (attWebPage == null) {
            return;
        }
        Attachment attachmentM51848i = C13449m.m51848i(attWebPage);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachmentM51848i);
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: l */
    public final void m43447l() {
        this.f38417j.setOnClickListener(new b());
        this.f38412e.setOnClickListener(new c());
        this.f38419l.setOnClickListener(new d());
        this.f38418k.setOnClickListener(new e());
        this.f38409b.setOnLongClickListener(new f());
    }

    /* renamed from: m */
    public final void m43448m() {
        super.setContentView(C8207R.layout.dialog_meeting_qrcode_view);
        this.f38409b = (TextView) findViewById(C8207R.id.tvInvitCode);
        this.f38410c = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f38411d = (CircleProgressBar) findViewById(C8207R.id.pbLoading);
        this.f38412e = findViewById(C8207R.id.ivClose);
        this.f38417j = (TextView) findViewById(C8207R.id.tvUrl);
        this.f38420m = (TextView) findViewById(C8207R.id.tvTip);
        if (LessonOnlineManager.m41732W3(getContext()).m42107i5() || LessonOnlineManager.m41732W3(getContext()).m42195s5()) {
            this.f38420m.setVisibility(8);
        } else {
            this.f38420m.setVisibility(8);
        }
        String strM41896J4 = LessonOnlineManager.m41732W3(getContext()).m41896J4();
        if (C26117w.m106867s(strM41896J4)) {
            this.f38417j.setVisibility(8);
        } else {
            this.f38417j.setText(strM41896J4);
            this.f38417j.setVisibility(0);
        }
        this.f38418k = (TextView) findViewById(C8207R.id.tvForward);
        this.f38419l = (TextView) findViewById(C8207R.id.tvCopy);
        m43447l();
        this.f38411d.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tvReloadQRCode);
        this.f38413f = textView;
        textView.setVisibility(8);
        this.f38413f.setOnClickListener(new a());
    }

    /* renamed from: n */
    public void m43449n(AttWebPage attWebPage) {
        this.f38416i = attWebPage;
    }
}
