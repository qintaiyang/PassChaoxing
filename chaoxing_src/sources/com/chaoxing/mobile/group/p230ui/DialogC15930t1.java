package com.chaoxing.mobile.group.p230ui;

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
import com.chaoxing.mobile.group.Group;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.ui.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC15930t1 extends Dialog {

    /* renamed from: a */
    public Context f56637a;

    /* renamed from: b */
    public TextView f56638b;

    /* renamed from: c */
    public ImageView f56639c;

    /* renamed from: d */
    public CircleProgressBar f56640d;

    /* renamed from: e */
    public ImageView f56641e;

    /* renamed from: f */
    public Group f56642f;

    /* renamed from: g */
    public TextView f56643g;

    /* renamed from: h */
    public TextView f56644h;

    /* renamed from: i */
    public TextView f56645i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t1$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC15930t1.this.m61517h();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.t1$b */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(DialogC15930t1.this.f56637a, DialogC15930t1.this.f56642f.getInviteCode());
            C6518a.m23606k(DialogC15930t1.this.f56637a, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.t1$c */
    public class c extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f56648d;

        public c(final String val$imagePath) {
            this.f56648d = val$imagePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            DialogC15930t1.this.f56640d.setVisibility(8);
            if (resource == null) {
                DialogC15930t1.this.f56643g.setVisibility(0);
            } else {
                DialogC15930t1.this.f56639c.setImageBitmap(resource);
                C26119y.m106935m0(resource, this.f56648d);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            DialogC15930t1.this.f56639c.setImageResource(C8207R.drawable.ic_default_image);
            DialogC15930t1.this.f56640d.setVisibility(0);
            DialogC15930t1.this.f56643g.setVisibility(8);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            DialogC15930t1.this.f56640d.setVisibility(8);
            DialogC15930t1.this.f56643g.setVisibility(0);
            if (C26117w.m106865q(this.f56648d)) {
                return;
            }
            File file = new File(this.f56648d);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public DialogC15930t1(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f56637a = context;
        m61520k();
    }

    /* renamed from: h */
    public final void m61517h() {
        Group group = this.f56642f;
        if (group == null || C26117w.m106865q(group.getQrcode_img())) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        if (!C26117w.m106865q(this.f56642f.getInviteCode())) {
            this.f56638b.setText(this.f56642f.getInviteCode());
        }
        m61519j();
        String qrcode_img = this.f56642f.getQrcode_img();
        String strM4697f = C3030c.m4697f(qrcode_img);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            qrcode_img = Uri.fromFile(new File(strM4697f)).toString();
        }
        ComponentCallbacks2C5403c.m17354E(this.f56637a).mo17592t().load(qrcode_img).m17544j1(new c(strM4697f));
        Group group2 = this.f56642f;
        if (group2 == null || group2.getExpireTime() <= 0) {
            this.f56644h.setVisibility(8);
            return;
        }
        String str = new SimpleDateFormat(Locale.getDefault().getLanguage().equals(SocializeProtocolConstants.PROTOCOL_KEY_EN) ? "MM.dd" : "MM月dd日", Locale.getDefault()).format(new Date(this.f56642f.getExpireTime()));
        this.f56644h.setVisibility(0);
        this.f56644h.setText(this.f56637a.getString(C8207R.string.invitation_code_valid_before, str));
    }

    /* renamed from: i */
    public void m61518i(Group group) {
        this.f56642f = group;
        m61517h();
    }

    /* renamed from: j */
    public final void m61519j() {
        this.f56638b.setOnLongClickListener(new b());
    }

    /* renamed from: k */
    public final void m61520k() {
        super.setContentView(C8207R.layout.dialog_group_qrcode_view);
        this.f56638b = (TextView) findViewById(C8207R.id.tvInvitCode);
        this.f56639c = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f56640d = (CircleProgressBar) findViewById(C8207R.id.pbLoading);
        this.f56645i = (TextView) findViewById(C8207R.id.tv_edit_time);
        this.f56640d.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tvReloadQRCode);
        this.f56643g = textView;
        textView.setVisibility(8);
        this.f56643g.setOnClickListener(new a());
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_copy);
        this.f56641e = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC15930t1.m61510a(this.f56595a, view);
            }
        });
        this.f56644h = (TextView) findViewById(C8207R.id.tv_effectiveTime);
    }

    /* renamed from: l */
    public Dialog m61521l(boolean show, View.OnClickListener onClickListener) {
        C6784m.m24779o(this.f56645i, show);
        C6784m.m24774j(this.f56645i, onClickListener);
        return this;
    }

    /* renamed from: m */
    public void m61522m(String text) {
        C6784m.m24779o(this.f56644h, true);
        C6784m.m24777m(this.f56644h, text);
    }

    /* renamed from: a */
    public static /* synthetic */ void m61510a(DialogC15930t1 dialogC15930t1, View view) {
        dialogC15930t1.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26117w.m106850b(dialogC15930t1.f56637a, dialogC15930t1.f56638b.getText().toString().trim());
        C6518a.m23606k(dialogC15930t1.f56637a, "邀请码已复制到粘贴板").m23623s();
        NBSActionInstrumentation.onClickEventExit();
    }
}
