package com.umeng.message.inapp;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.connect.common.Constants;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.proguard.AbstractC31173m8;
import com.umeng.message.proguard.AbstractC31222r2;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.C31034b5;
import com.umeng.message.proguard.C31040bb;
import com.umeng.message.proguard.C31056c1;
import com.umeng.message.proguard.C31286x0;
import com.umeng.message.proguard.RunnableC31027az;
import com.umeng.message.proguard.ViewOnClickListenerC31017ap;
import com.umeng.message.proguard.ViewOnClickListenerC31018aq;
import com.umeng.message.proguard.ViewOnClickListenerC31019ar;
import com.umeng.message.proguard.ViewOnClickListenerC31020as;
import com.umeng.message.proguard.ViewOnClickListenerC31021at;
import com.umeng.message.proguard.ViewOnClickListenerC31022au;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class UmengCardMessage extends DialogFragment {

    /* renamed from: a */
    public Activity f119628a;

    /* renamed from: b */
    public UInAppMessage f119629b;

    /* renamed from: c */
    public Bitmap f119630c;

    /* renamed from: d */
    public FrameLayout f119631d;

    /* renamed from: e */
    public int f119632e;

    /* renamed from: f */
    public int f119633f;

    /* renamed from: g */
    public int f119634g;

    /* renamed from: h */
    public int f119635h;

    /* renamed from: i */
    public UInAppHandler f119636i;

    /* renamed from: j */
    public IUmengInAppMsgCloseCallback f119637j;

    /* renamed from: k */
    public boolean f119638k = false;

    /* renamed from: l */
    public boolean f119639l = false;

    /* renamed from: m */
    public boolean f119640m = false;

    /* renamed from: n */
    public boolean f119641n = false;

    /* renamed from: o */
    public String[] f119642o = {"18", Constants.VIA_REPORT_TYPE_START_WAP, Constants.VIA_REPORT_TYPE_START_WAP};

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Rect rect;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            rect = new Rect();
            window.getDecorView().getWindowVisibleDisplayFrame(rect);
            int iHeight = rect.height() - AbstractC31222r2.m126806a(65.0f);
            this.f119633f = iHeight;
            this.f119632e = (int) (iHeight * 1.2d);
            int iWidth = rect.width() - AbstractC31222r2.m126806a(70.0f);
            this.f119634g = iWidth;
            this.f119635h = (iWidth / 2) * 3;
        } else {
            rect = null;
        }
        int i11 = this.f119629b.msg_type;
        if (i11 == 2 || i11 == 3) {
            RelativeLayout relativeLayout = new RelativeLayout(this.f119628a);
            relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            relativeLayout.setBackgroundColor(Color.parseColor("#33000000"));
            RelativeLayout.LayoutParams layoutParams = getResources().getConfiguration().orientation == 1 ? new RelativeLayout.LayoutParams(-1, -2) : this.f119629b.msg_type == 2 ? new RelativeLayout.LayoutParams(this.f119632e, this.f119633f) : new RelativeLayout.LayoutParams(-2, -1);
            int iM126806a = AbstractC31222r2.m126806a(30.0f);
            int iM126806a2 = AbstractC31222r2.m126806a(15.0f);
            layoutParams.setMargins(iM126806a, iM126806a2, iM126806a, iM126806a2);
            layoutParams.addRule(13);
            FrameLayout frameLayout = new FrameLayout(this.f119628a);
            this.f119631d = frameLayout;
            frameLayout.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            int iM126806a3 = AbstractC31222r2.m126806a(12.0f);
            layoutParams2.setMargins(iM126806a3, iM126806a3, iM126806a3, iM126806a3);
            ImageView imageView = new ImageView(this.f119628a);
            imageView.setLayoutParams(layoutParams2);
            imageView.setAdjustViewBounds(true);
            imageView.setId(AbstractC31273v9.m126860a());
            imageView.setImageBitmap(this.f119630c);
            this.f119631d.addView(imageView);
            int iM126806a4 = AbstractC31222r2.m126806a(24.0f);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iM126806a4, iM126806a4, 5);
            C31056c1 c31056c1 = new C31056c1(this.f119628a);
            c31056c1.setLayoutParams(layoutParams3);
            this.f119631d.addView(c31056c1);
            relativeLayout.addView(this.f119631d);
            imageView.setOnClickListener(new ViewOnClickListenerC31017ap(this));
            c31056c1.setOnClickListener(new ViewOnClickListenerC31018aq(this));
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return relativeLayout;
        }
        if (i11 == 4) {
            C31034b5 c31034b5 = C31034b5.f119786f;
            if (c31034b5.f119790d == null) {
                try {
                    c31034b5.f119790d = Class.forName(c31034b5.m126671a() + ".R$layout");
                } catch (ClassNotFoundException e11) {
                    UPLog.m126629w("R2", UPLog.getStackTrace(e11));
                }
            }
            View viewInflate = layoutInflater.inflate(c31034b5.m126670a(c31034b5.f119790d, "umeng_custom_card_message"), viewGroup, false);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(C31034b5.m126668b("umeng_card_message_image"));
            Button button = (Button) viewInflate.findViewById(C31034b5.m126668b("umeng_card_message_ok"));
            Button button2 = (Button) viewInflate.findViewById(C31034b5.m126668b("umeng_card_message_close"));
            imageView2.setImageBitmap(this.f119630c);
            imageView2.setOnClickListener(new ViewOnClickListenerC31020as(this));
            button.setOnClickListener(new ViewOnClickListenerC31021at(this));
            button2.setOnClickListener(new ViewOnClickListenerC31022au(this));
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        if ((i11 != 5 && i11 != 6) || rect == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        RelativeLayout relativeLayout2 = new RelativeLayout(this.f119628a);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout2.setBackgroundColor(Color.parseColor("#33000000"));
        if (getResources().getConfiguration().orientation == 1) {
            int iWidth2 = rect.width() - AbstractC31222r2.m126806a(70.0f);
            this.f119634g = iWidth2;
            if (this.f119629b.msg_type == 5) {
                this.f119635h = (iWidth2 / 6) * 5;
            } else {
                this.f119635h = (iWidth2 / 2) * 3;
            }
        } else {
            int iHeight2 = rect.height() - AbstractC31222r2.m126806a(65.0f);
            this.f119635h = iHeight2;
            this.f119634g = (iHeight2 / 5) * 6;
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(this.f119634g, this.f119635h);
        layoutParams4.addRule(13);
        LinearLayout linearLayout = new LinearLayout(this.f119628a);
        linearLayout.setLayoutParams(layoutParams4);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int iM126806a5 = AbstractC31222r2.m126806a(20.0f);
        layoutParams5.setMargins(iM126806a5, iM126806a5, iM126806a5, iM126806a5);
        TextView textView = new TextView(this.f119628a);
        textView.setLayoutParams(layoutParams5);
        textView.setGravity(17);
        textView.setText(this.f119629b.title);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        textView.setTextSize(Integer.parseInt(this.f119642o[0]));
        textView.setTextColor(Color.parseColor("#000000"));
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams6.setMargins(iM126806a5, 0, iM126806a5, 0);
        layoutParams6.weight = 1.0f;
        ScrollView scrollView = new ScrollView(this.f119628a);
        scrollView.setLayoutParams(layoutParams6);
        scrollView.setScrollBarStyle(16777216);
        scrollView.setVerticalScrollBarEnabled(false);
        TextView textView2 = new TextView(this.f119628a);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView2.setText(this.f119629b.content);
        textView2.setTextSize(Integer.parseInt(this.f119642o[1]));
        textView2.setTextColor(Color.parseColor("#000000"));
        scrollView.addView(textView2);
        linearLayout.addView(scrollView);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(AbstractC31222r2.m126806a(1.0f), Color.parseColor("#D8D8D8"));
        gradientDrawable.setCornerRadius(20.0f);
        gradientDrawable.setColor(-1);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, AbstractC31222r2.m126806a(35.0f));
        layoutParams7.setMargins(iM126806a5, AbstractC31222r2.m126806a(30.0f), iM126806a5, iM126806a5);
        TextView textView3 = new TextView(this.f119628a);
        textView3.setLayoutParams(layoutParams7);
        textView3.setGravity(17);
        textView3.setBackgroundColor(Color.parseColor("#FFFFFF"));
        textView3.setText(this.f119629b.button_text);
        textView3.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        textView3.setTextSize(Integer.parseInt(this.f119642o[2]));
        textView3.setTextColor(Color.parseColor("#000000"));
        textView3.setBackgroundDrawable(gradientDrawable);
        linearLayout.addView(textView3);
        relativeLayout2.addView(linearLayout);
        textView3.setOnClickListener(new ViewOnClickListenerC31019ar(this));
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return relativeLayout2;
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        RelativeLayout.LayoutParams layoutParams;
        super.onConfigurationChanged(configuration);
        if (this.f119631d != null) {
            if (configuration.orientation == 1) {
                layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            } else {
                layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            }
            int iM126806a = AbstractC31222r2.m126806a(30.0f);
            int iM126806a2 = AbstractC31222r2.m126806a(15.0f);
            layoutParams.setMargins(iM126806a, iM126806a2, iM126806a, iM126806a2);
            layoutParams.addRule(13);
            this.f119631d.setLayoutParams(layoutParams);
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        String[] strArrSplit;
        super.onCreate(bundle);
        setStyle(2, R.style.Theme.NoTitleBar);
        setRetainInstance(true);
        try {
            this.f119628a = getActivity();
            Bundle arguments = getArguments();
            this.f119629b = new UInAppMessage(new JSONObject(arguments.getString("msg")));
            arguments.getString("label");
            byte[] byteArray = arguments.getByteArray("bitmapByte");
            if (byteArray != null) {
                this.f119630c = NBSBitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length);
            }
            this.f119636i = InAppMessageManager.getInstance(this.f119628a).getInAppHandler();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        int i11 = this.f119629b.msg_type;
        if (i11 == 5 || i11 == 6) {
            String strM126871a = C31286x0.m126871a(InAppMessageManager.getInstance(this.f119628a).f119627d.m126875a("KEY_PLAIN_TEXT_SIZE"), "");
            if (!TextUtils.isEmpty(strM126871a)) {
                strArrSplit = strM126871a.split(",");
            } else {
                strArrSplit = null;
            }
            if (strArrSplit != null) {
                this.f119642o = strArrSplit;
            }
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C31040bb c31040bbM126673a = C31040bb.m126673a(this.f119628a);
        UInAppMessage uInAppMessage = this.f119629b;
        String str = uInAppMessage.msg_id;
        int i11 = uInAppMessage.msg_type;
        boolean z11 = this.f119639l;
        boolean z12 = this.f119641n;
        boolean z13 = this.f119640m;
        c31040bbM126673a.getClass();
        AbstractC31173m8.m126779a(new RunnableC31027az(c31040bbM126673a, str, i11, 0, z11 ? 1 : 0, 0, 0, z12 ? 1 : 0, 0, z13 ? 1 : 0));
        this.f119641n = false;
        this.f119639l = false;
        this.f119640m = false;
        this.f119638k = false;
        IUmengInAppMsgCloseCallback iUmengInAppMsgCloseCallback = this.f119637j;
        if (iUmengInAppMsgCloseCallback != null) {
            iUmengInAppMsgCloseCallback.onClose();
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        if (getDialog() != null && getRetainInstance()) {
            getDialog().setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // android.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        if (!this.f119638k) {
            C31040bb c31040bbM126673a = C31040bb.m126673a(this.f119628a);
            UInAppMessage uInAppMessage = this.f119629b;
            String str = uInAppMessage.msg_id;
            int i11 = uInAppMessage.msg_type;
            c31040bbM126673a.getClass();
            AbstractC31173m8.m126779a(new RunnableC31027az(c31040bbM126673a, str, i11, 1, 0, 0, 0, 0, 0, 0));
        }
        this.f119638k = true;
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // android.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
