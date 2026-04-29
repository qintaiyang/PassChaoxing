package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.office.bean.AbNormalDialogParams;
import com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20090f;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.widget.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20230w0 extends AbstractDialogC20209m {

    /* renamed from: c */
    public final String f74555c;

    /* renamed from: d */
    public AutoClearInputBox f74556d;

    /* renamed from: e */
    public ImageView f74557e;

    /* renamed from: f */
    public ImageView f74558f;

    /* renamed from: g */
    public ImageView f74559g;

    /* renamed from: h */
    public final Object f74560h;

    /* renamed from: i */
    public final AbNormalDialogParams f74561i;

    /* renamed from: j */
    public final C20090f f74562j;

    /* renamed from: k */
    public final d f74563k;

    /* renamed from: l */
    public final Context f74564l;

    /* renamed from: m */
    public ScrollView f74565m;

    /* renamed from: n */
    public boolean f74566n;

    /* renamed from: o */
    public final AbstractViewOnClickListenerC20080b1 f74567o;

    /* renamed from: p */
    public final InterfaceC10351d0 f74568p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.w0$a */
    public class a extends AbstractViewOnClickListenerC20080b1 {
        public a() {
        }

        @Override // com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1
        /* renamed from: a */
        public void mo78339a(View v11) {
            boolean z11;
            if (v11.getId() == C8207R.id.show_head_icon_iv && DialogC20230w0.this.m80092p() && DialogC20230w0.this.f74562j.m79305f()) {
                DialogC20230w0 dialogC20230w0 = DialogC20230w0.this;
                dialogC20230w0.m80096t(dialogC20230w0.f74564l, DialogC20230w0.this.f74562j.m79306g().getAbsolutePath());
                return;
            }
            if (v11.getId() == C8207R.id.take_photo_iv) {
                if (DialogC20230w0.this.f74561i != null && DialogC20230w0.this.f74561i.isViewRemark()) {
                    if (!C26117w.m106867s(DialogC20230w0.this.f74561i.getPicture())) {
                        DialogC20230w0 dialogC20230w02 = DialogC20230w0.this;
                        dialogC20230w02.m80096t(dialogC20230w02.f74564l, DialogC20230w0.this.f74561i.getPicture());
                        return;
                    }
                    return;
                }
                DialogC20230w0.this.f74562j.m79314o();
                return;
            }
            if (v11.getId() == C8207R.id.delete_iv) {
                DialogC20230w0.this.m80094r();
                DialogC20230w0.this.m80097u();
                return;
            }
            if (v11.getId() == C8207R.id.tv_cancel) {
                DialogC20230w0.this.m80094r();
                DialogC20230w0.this.dismiss();
                return;
            }
            if (v11.getId() == C8207R.id.tv_confirm) {
                if (DialogC20230w0.this.m80092p() && DialogC20230w0.this.f74562j.m79305f()) {
                    if (DialogC20230w0.this.f74563k != null) {
                        DialogC20230w0.this.f74563k.mo78081b();
                    }
                    C10807b.m41066p().m41067A(Uri.fromFile(DialogC20230w0.this.f74562j.m79306g()), DialogC20230w0.this.f74568p);
                } else if (DialogC20230w0.this.f74563k != null) {
                    DialogC20230w0.this.m80094r();
                    d dVar = DialogC20230w0.this.f74563k;
                    String strM80091o = DialogC20230w0.this.m80091o();
                    if (DialogC20230w0.this.f74561i != null && DialogC20230w0.this.f74561i.isAbnormalPunch()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    dVar.mo78082c(strM80091o, "", z11);
                    DialogC20230w0.this.dismiss();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.w0$b */
    public class b implements InterfaceC10351d0 {
        public b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result != null) {
                if (result.getStatus() == 1) {
                    DialogC20230w0.this.m80094r();
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                    if (C20086d1.m79259b(DialogC20230w0.this.f74563k)) {
                        DialogC20230w0.this.f74563k.mo78082c(DialogC20230w0.this.m80091o(), cloudDiskFile1.getObjectId(), DialogC20230w0.this.f74561i != null && DialogC20230w0.this.f74561i.isAbnormalPunch());
                    }
                    DialogC20230w0.this.dismiss();
                    return;
                }
            }
            if (result == null || result.getStatus() != 0) {
                return;
            }
            DialogC20230w0.this.m80094r();
            if (DialogC20230w0.this.f74563k != null) {
                DialogC20230w0.this.f74563k.mo78080a();
                DialogC20230w0.this.dismiss();
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.w0$c */
    public static class c {

        /* renamed from: a */
        public final Context f74571a;

        /* renamed from: b */
        public String f74572b;

        /* renamed from: c */
        public Object f74573c;

        /* renamed from: d */
        public AbNormalDialogParams f74574d;

        /* renamed from: e */
        public C20090f f74575e;

        /* renamed from: f */
        public d f74576f;

        /* renamed from: g */
        public boolean f74577g;

        /* renamed from: g */
        public DialogC20230w0 m80104g() {
            return new DialogC20230w0(this.f74571a, this, null);
        }

        /* renamed from: h */
        public c m80105h(AbNormalDialogParams params) {
            this.f74574d = params;
            return this;
        }

        /* renamed from: i */
        public c m80106i(C20090f faceCameraTools) {
            this.f74575e = faceCameraTools;
            return this;
        }

        /* renamed from: j */
        public c m80107j(String message) {
            this.f74572b = message;
            return this;
        }

        /* renamed from: k */
        public c m80108k(boolean normalPunchRemark) {
            this.f74577g = normalPunchRemark;
            return this;
        }

        /* renamed from: l */
        public c m80109l(Object o11) {
            this.f74573c = o11;
            return this;
        }

        /* renamed from: m */
        public c m80110m(d onUploadFileListener) {
            this.f74576f = onUploadFileListener;
            return this;
        }

        public c(Context context) {
            this.f74571a = context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.w0$d */
    public interface d {
        /* renamed from: a */
        void mo78080a();

        /* renamed from: b */
        void mo78081b();

        /* renamed from: c */
        void mo78082c(String remark, String objectId, boolean abnormalPunch);
    }

    public /* synthetic */ DialogC20230w0(Context context, c cVar, a aVar) {
        this(context, cVar);
    }

    public DialogC20230w0(@NonNull Context context, c builder) {
        super(context);
        this.f74567o = new a();
        this.f74568p = new b();
        this.f74564l = context;
        this.f74555c = builder.f74572b;
        this.f74560h = builder.f74573c;
        this.f74561i = builder.f74574d;
        this.f74562j = builder.f74575e;
        this.f74563k = builder.f74576f;
        this.f74566n = builder.f74577g;
    }

    @Override // com.chaoxing.mobile.office.widget.AbstractDialogC20209m
    /* renamed from: a */
    public int mo80048a() {
        return this.f74565m.getHeight();
    }

    /* renamed from: o */
    public final String m80091o() {
        return this.f74556d.getText().toString();
    }

    /* renamed from: p */
    public final boolean m80092p() {
        return this.f74558f.getVisibility() == 0;
    }

    /* renamed from: q */
    public final void m80093q() {
        int i11;
        Resources resources;
        int i12;
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) findViewById(C8207R.id.tv_cancel);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_message);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_confirm);
        TextView textView4 = (TextView) findViewById(C8207R.id.tv_title);
        this.f74565m = (ScrollView) findViewById(C8207R.id.root_scrollview);
        this.f74557e = (ImageView) findViewById(C8207R.id.take_photo_iv);
        this.f74558f = (ImageView) findViewById(C8207R.id.delete_iv);
        this.f74559g = (ImageView) findViewById(C8207R.id.show_head_icon_iv);
        AutoClearInputBox autoClearInputBox = (AutoClearInputBox) findViewById(C8207R.id.et_remark);
        this.f74556d = autoClearInputBox;
        autoClearInputBox.m79645e(false);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.iconLayout);
        TextView textView5 = (TextView) findViewById(C8207R.id.punchTimeTv);
        TextView textView6 = (TextView) findViewById(C8207R.id.wifiNameTv);
        TextView textView7 = (TextView) findViewById(C8207R.id.labelWiFiTv);
        TextView textView8 = (TextView) findViewById(C8207R.id.labelPunchAddressTv);
        TextView textView9 = (TextView) findViewById(C8207R.id.labelBluetoothTv);
        TextView textView10 = (TextView) findViewById(C8207R.id.bluetoothNameTv);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(C8207R.id.abNormalLayout);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.laterPunchLayout);
        TextView textView11 = (TextView) findViewById(C8207R.id.punchAddressTv);
        ImageView imageView = (ImageView) findViewById(C8207R.id.remarkDividerIv);
        AbNormalDialogParams abNormalDialogParams = this.f74561i;
        linearLayout.setVisibility((abNormalDialogParams == null || !abNormalDialogParams.isAbnormalPunch()) ? 8 : 0);
        Object obj = this.f74560h;
        if (obj != null && (obj instanceof SpannableString)) {
            textView2.setText((SpannableString) obj);
        }
        AbNormalDialogParams abNormalDialogParams2 = this.f74561i;
        if (abNormalDialogParams2 != null && (abNormalDialogParams2.isLaterPunch() || this.f74561i.isViewRemark())) {
            if (this.f74561i.isViewRemark()) {
                resources = this.f74564l.getResources();
                i12 = C8207R.string.view_remark;
            } else {
                resources = this.f74564l.getResources();
                i12 = C8207R.string.later_punch_remark;
            }
            textView4.setText(resources.getString(i12));
            relativeLayout.setVisibility(0);
            linearLayout2.setVisibility(8);
            if (this.f74561i.isViewRemark()) {
                textView.setVisibility(8);
                textView3.setVisibility(8);
                this.f74556d.setViewMode(true);
                this.f74556d.setEnabled(false);
                this.f74557e.setVisibility(8);
                imageView.setVisibility(4);
                this.f74556d.setText(C26117w.m106867s(this.f74561i.getRemark()) ? " " : this.f74561i.getRemark());
                this.f74557e.setImageResource(C8207R.drawable.bg_img_default_att_header);
                if (!C26117w.m106867s(this.f74561i.getPicture())) {
                    this.f74557e.setVisibility(0);
                    ComponentCallbacks2C5403c.m17354E(getContext()).load(this.f74561i.getPicture()).mo17535b(new C5576h().mo18336x0(C8207R.drawable.bg_img_default_att_header).mo18337y(C8207R.drawable.bg_img_default_att_header).mo18257A(C8207R.drawable.bg_img_default_att_header)).m17547m1(this.f74557e);
                }
            }
        } else if (this.f74566n) {
            relativeLayout.setVisibility(0);
            linearLayout2.setVisibility(8);
            textView4.setText(this.f74564l.getResources().getString(C8207R.string.normal_punch_remark_title));
            textView4.setTextColor(Color.parseColor("#26A555"));
        } else {
            textView4.setText(this.f74564l.getResources().getString(C8207R.string.bind_unit_dialog_title));
            textView4.setTextColor(Color.parseColor("#F7A923"));
            relativeLayout.setVisibility(8);
            linearLayout2.setVisibility(0);
        }
        AbNormalDialogParams abNormalDialogParams3 = this.f74561i;
        if (abNormalDialogParams3 != null) {
            textView5.setText(abNormalDialogParams3.getClockTime());
            if (!this.f74561i.isWifiPunch() || C26117w.m106867s(this.f74561i.getWifiName())) {
                i11 = 0;
            } else {
                i11 = 0;
                textView7.setVisibility(0);
                textView6.setVisibility(0);
                textView6.setText(this.f74561i.getWifiName());
            }
            if (!C26117w.m106867s(this.f74561i.getLocation())) {
                textView11.setVisibility(i11);
                textView8.setVisibility(i11);
                textView11.setText(this.f74561i.getLocation());
            }
            if (this.f74561i.getBluetoothInfoBean() != null) {
                textView9.setVisibility(i11);
                textView10.setVisibility(i11);
                textView10.setText(this.f74561i.getBluetoothInfoBean().getBluetoothName());
            }
        }
        this.f74558f.setOnClickListener(this.f74567o);
        this.f74557e.setOnClickListener(this.f74567o);
        this.f74559g.setOnClickListener(this.f74567o);
        textView3.setOnClickListener(this.f74567o);
        textView.setOnClickListener(this.f74567o);
    }

    /* renamed from: r */
    public final void m80094r() {
        if (C20086d1.m79259b(this.f74562j)) {
            this.f74562j.m79304e();
        }
    }

    /* renamed from: s */
    public void m80095s(Bitmap bitmap) {
        this.f74557e.setVisibility(8);
        this.f74559g.setVisibility(0);
        this.f74558f.setVisibility(0);
        this.f74559g.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f74559g.setImageBitmap(bitmap);
    }

    /* renamed from: t */
    public final void m80096t(Context context, String path) {
        ArrayList arrayList = new ArrayList();
        TopicImage topicImage = new TopicImage();
        topicImage.setPosition(0);
        if (C26117w.m106867s(path) || !path.contains("http")) {
            topicImage.setLocalPath(path);
        } else {
            topicImage.setImgUrl(path);
        }
        arrayList.add(topicImage);
        TopicImageViewerActivity.m60140L5(context, arrayList, 0, false);
    }

    /* renamed from: u */
    public final void m80097u() {
        this.f74557e.setVisibility(0);
        this.f74559g.setVisibility(8);
        this.f74558f.setVisibility(8);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.wifi_punch_abnormal_dialog);
        m80093q();
    }
}
