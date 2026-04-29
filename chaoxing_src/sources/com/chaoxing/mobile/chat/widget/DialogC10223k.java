package com.chaoxing.mobile.chat.widget;

import android.app.Dialog;
import android.content.ClipData;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ImInviteCodeInfo;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.widget.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC10223k extends Dialog {

    /* renamed from: a */
    public Context f34626a;

    /* renamed from: b */
    public TextView f34627b;

    /* renamed from: c */
    public ImageView f34628c;

    /* renamed from: d */
    public CircleProgressBar f34629d;

    /* renamed from: e */
    public ImInviteCodeInfo f34630e;

    /* renamed from: f */
    public TextView f34631f;

    /* renamed from: g */
    public ImageView f34632g;

    /* renamed from: h */
    public e f34633h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.k$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (DialogC10223k.this.f34633h != null) {
                DialogC10223k.this.f34633h.mo38602a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.k$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC10223k.this.m39056j();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.k$c */
    public class c implements View.OnLongClickListener {
        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(DialogC10223k.this.f34626a, DialogC10223k.this.f34630e.getInviteCode());
            C6518a.m23606k(DialogC10223k.this.f34626a, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.k$d */
    public class d extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f34637d;

        public d(final String val$imagePath) {
            this.f34637d = val$imagePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            DialogC10223k.this.f34629d.setVisibility(8);
            if (resource == null) {
                DialogC10223k.this.f34631f.setVisibility(0);
            } else {
                DialogC10223k.this.f34628c.setImageBitmap(resource);
                C26119y.m106935m0(resource, this.f34637d);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            DialogC10223k.this.f34628c.setImageResource(C8207R.drawable.ic_default_image);
            DialogC10223k.this.f34629d.setVisibility(0);
            DialogC10223k.this.f34631f.setVisibility(8);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            DialogC10223k.this.f34629d.setVisibility(8);
            DialogC10223k.this.f34631f.setVisibility(0);
            if (C26117w.m106865q(this.f34637d)) {
                return;
            }
            File file = new File(this.f34637d);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.k$e */
    public interface e {
        /* renamed from: a */
        void mo38602a();
    }

    public DialogC10223k(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f34626a = context;
        mo39060n();
    }

    /* renamed from: i */
    public final void m39055i() {
        ImInviteCodeInfo imInviteCodeInfo = this.f34630e;
        String inviteCode = imInviteCodeInfo != null ? imInviteCodeInfo.getInviteCode() : null;
        if (C33960f.m137127c(inviteCode)) {
            return;
        }
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, inviteCode));
        C6518a.m23605j(getContext(), C8207R.string.mine_invite_code_copied).m23623s();
    }

    /* renamed from: j */
    public final void m39056j() {
        ImInviteCodeInfo imInviteCodeInfo = this.f34630e;
        if (imInviteCodeInfo == null || C26117w.m106865q(imInviteCodeInfo.getCode2Url())) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        if (!C26117w.m106865q(this.f34630e.getInviteCode())) {
            this.f34627b.setText(this.f34630e.getInviteCode());
        }
        m39059m();
        String code2Url = this.f34630e.getCode2Url();
        String strM4697f = C3030c.m4697f(code2Url);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            code2Url = Uri.fromFile(new File(strM4697f)).toString();
        }
        ComponentCallbacks2C5403c.m17354E(this.f34626a).mo17592t().load(code2Url).m17544j1(new d(strM4697f));
    }

    @LayoutRes
    /* renamed from: k */
    public int mo39057k() {
        return C8207R.layout.dialog_chat_qrcode_view;
    }

    /* renamed from: l */
    public void mo39058l(ImInviteCodeInfo imInviteCodeInfo, e listener) {
        this.f34630e = imInviteCodeInfo;
        this.f34633h = listener;
        m39056j();
    }

    /* renamed from: m */
    public final void m39059m() {
        this.f34627b.setOnLongClickListener(new c());
    }

    /* renamed from: a */
    public static /* synthetic */ void m39047a(DialogC10223k dialogC10223k, View view) {
        dialogC10223k.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC10223k.m39055i();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: n */
    public void mo39060n() {
        setContentView(mo39057k());
        this.f34627b = (TextView) findViewById(C8207R.id.tvInviteCode);
        this.f34628c = (ImageView) findViewById(C8207R.id.ivQRCode);
        CircleProgressBar circleProgressBar = (CircleProgressBar) findViewById(C8207R.id.pbLoading);
        this.f34629d = circleProgressBar;
        circleProgressBar.setVisibility(8);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivShare);
        this.f34632g = imageView;
        imageView.setVisibility(0);
        this.f34632g.setOnClickListener(new a());
        TextView textView = (TextView) findViewById(C8207R.id.tvReloadQRCode);
        this.f34631f = textView;
        textView.setVisibility(8);
        this.f34631f.setOnClickListener(new b());
        findViewById(C8207R.id.iv_copy).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC10223k.m39047a(this.f34624a, view);
            }
        });
    }
}
