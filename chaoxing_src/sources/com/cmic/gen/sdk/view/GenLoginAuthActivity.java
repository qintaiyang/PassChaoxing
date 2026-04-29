package com.cmic.gen.sdk.view;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.chaoxing.mobile.resource.p246ui.CourseQrCodeActivity;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.C25213c;
import com.cmic.gen.sdk.auth.C25207a;
import com.cmic.gen.sdk.auth.GenAuthnHelper;
import com.cmic.gen.sdk.auth.GenTokenListener;
import com.cmic.gen.sdk.auth.InterfaceC25208b;
import com.cmic.gen.sdk.p278d.C25238a;
import com.cmic.gen.sdk.p278d.C25240c;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25245d;
import com.cmic.gen.sdk.p279e.C25246e;
import com.cmic.gen.sdk.p279e.C25247f;
import com.cmic.gen.sdk.p279e.C25250i;
import com.cmic.gen.sdk.p279e.C25253l;
import com.cmic.gen.sdk.p279e.C25256o;
import com.cmic.gen.sdk.p279e.C25259r;
import com.cmic.gen.sdk.view.C25285b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GenLoginAuthActivity extends Activity implements View.OnClickListener {

    /* renamed from: a */
    protected static final String f96145a = "GenLoginAuthActivity";

    /* renamed from: A */
    private String f96146A;

    /* renamed from: C */
    private String f96148C;

    /* renamed from: E */
    private GenAuthThemeConfig f96150E;

    /* renamed from: F */
    private int f96151F;

    /* renamed from: G */
    private int f96152G;

    /* renamed from: H */
    private boolean f96153H;

    /* renamed from: I */
    private ImageView f96154I;

    /* renamed from: J */
    private Dialog f96155J;

    /* renamed from: b */
    RelativeLayout f96156b;

    /* renamed from: c */
    private Handler f96157c;

    /* renamed from: d */
    private Context f96158d;

    /* renamed from: e */
    private RelativeLayout f96159e;

    /* renamed from: f */
    private DialogC25287d f96160f;

    /* renamed from: g */
    private DialogC25287d f96161g;

    /* renamed from: h */
    private DialogC25287d f96162h;

    /* renamed from: i */
    private DialogC25287d f96163i;

    /* renamed from: j */
    private DialogC25287d f96164j;

    /* renamed from: k */
    private ArrayList<DialogC25287d> f96165k;

    /* renamed from: l */
    private ArrayList<String> f96166l;

    /* renamed from: m */
    private String[] f96167m;

    /* renamed from: n */
    private String[] f96168n;

    /* renamed from: o */
    private C25198a f96169o;

    /* renamed from: p */
    private C25207a f96170p;

    /* renamed from: r */
    private CheckBox f96172r;

    /* renamed from: s */
    private RelativeLayout f96173s;

    /* renamed from: t */
    private RelativeLayout f96174t;

    /* renamed from: x */
    private GenTokenListener f96178x;

    /* renamed from: z */
    private RelativeLayout f96180z;

    /* renamed from: q */
    private String f96171q = "";

    /* renamed from: u */
    private long f96175u = 0;

    /* renamed from: v */
    private int f96176v = 0;

    /* renamed from: w */
    private HandlerC25281a f96177w = null;

    /* renamed from: y */
    private boolean f96179y = true;

    /* renamed from: B */
    private String f96147B = "";

    /* renamed from: D */
    private String f96149D = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.cmic.gen.sdk.view.GenLoginAuthActivity$a */
    public static class HandlerC25281a extends Handler {

        /* renamed from: a */
        WeakReference<GenLoginAuthActivity> f96197a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC25281a(GenLoginAuthActivity genLoginAuthActivity) {
            this.f96197a = new WeakReference<>(genLoginAuthActivity);
        }

        /* renamed from: a */
        private void m103414a(Message message) {
            GenLoginAuthActivity genLoginAuthActivity = this.f96197a.get();
            if (genLoginAuthActivity == null || message.what != 1) {
                return;
            }
            genLoginAuthActivity.m103412c();
            genLoginAuthActivity.m103395l();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                m103414a(message);
            } catch (Exception e11) {
                C25240c.f95916b.add(e11);
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.view.GenLoginAuthActivity$b */
    public static class C25282b extends C25256o.a {

        /* renamed from: a */
        WeakReference<GenLoginAuthActivity> f96198a;

        /* renamed from: b */
        WeakReference<RunnableC25283c> f96199b;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public boolean m103416b() {
            RunnableC25283c runnableC25283c = this.f96199b.get();
            if (this.f96198a.get() == null || runnableC25283c == null) {
                return false;
            }
            return runnableC25283c.m103418a(false);
        }

        @Override // com.cmic.gen.sdk.p279e.C25256o.a
        /* renamed from: a */
        public void mo102968a() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
            final GenLoginAuthActivity genLoginAuthActivity = this.f96198a.get();
            genLoginAuthActivity.f96169o.m102898a("logintype", 1);
            C25250i.m103210a(true, false);
            genLoginAuthActivity.f96170p.m103002b(genLoginAuthActivity.f96169o, new InterfaceC25208b() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.b.1
                @Override // com.cmic.gen.sdk.auth.InterfaceC25208b
                /* renamed from: a */
                public void mo102993a(String str, String str2, C25198a c25198a, JSONObject jSONObject) throws InterruptedException {
                    if (C25282b.this.m103416b()) {
                        long jM102905b = c25198a.m102905b("loginTime", 0L);
                        String strM102907b = c25198a.m102907b("phonescrip");
                        if (jM102905b != 0) {
                            c25198a.m102899a("loginTime", System.currentTimeMillis() - jM102905b);
                        }
                        if (!"103000".equals(str) || TextUtils.isEmpty(strM102907b)) {
                            genLoginAuthActivity.f96179y = false;
                            C25238a.m103139a("authClickFailed");
                        } else {
                            C25238a.m103139a("authClickSuccess");
                            genLoginAuthActivity.f96179y = true;
                        }
                        genLoginAuthActivity.m103373a(str, str2, c25198a, jSONObject);
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                        genLoginAuthActivity.f96177w.sendEmptyMessage(1);
                    }
                }
            });
        }

        public C25282b(GenLoginAuthActivity genLoginAuthActivity, RunnableC25283c runnableC25283c) {
            this.f96198a = new WeakReference<>(genLoginAuthActivity);
            this.f96199b = new WeakReference<>(runnableC25283c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.cmic.gen.sdk.view.GenLoginAuthActivity$c */
    public class RunnableC25283c implements Runnable {

        /* renamed from: b */
        private C25198a f96203b;

        /* renamed from: c */
        private boolean f96204c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25283c(C25198a c25198a) {
            this.f96203b = c25198a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public synchronized boolean m103418a(boolean z11) {
            boolean z12;
            z12 = this.f96204c;
            this.f96204c = z11;
            return !z12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (m103418a(true)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(AbstractC30272b.JSON_ERRORCODE, "102507");
                    jSONObject.put("resultString", "请求超时");
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                GenLoginAuthActivity.this.f96179y = false;
                C25238a.m103139a("authClickFailed");
                GenLoginAuthActivity.this.f96177w.sendEmptyMessage(1);
                long jM102905b = this.f96203b.m102905b("loginTime", 0L);
                if (jM102905b != 0) {
                    this.f96203b.m102899a("loginTime", System.currentTimeMillis() - jM102905b);
                }
                GenLoginAuthActivity.this.m103373a("102507", "请求超时", this.f96203b, jSONObject);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m103369a(GenLoginAuthActivity genLoginAuthActivity, int i11) {
        int i12 = genLoginAuthActivity.f96176v + i11;
        genLoginAuthActivity.f96176v = i12;
        return i12;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.isCanceled() || keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (this.f96150E.getGenBackPressedListener() != null) {
            this.f96150E.getGenBackPressedListener().onBackPressed();
        }
        if (this.f96150E.getWindowWidth() != 0 && !this.f96150E.isBackButton()) {
            return true;
        }
        m103374a(false);
        return true;
    }

    /* renamed from: d */
    private void m103379d() {
        C25198a c25198aM103198d = C25247f.m103198d(getIntent().getStringExtra("traceId"));
        this.f96169o = c25198aM103198d;
        if (c25198aM103198d == null) {
            this.f96169o = new C25198a(0);
        }
        this.f96178x = C25247f.m103197c(this.f96169o.m102908b("traceId", ""));
        getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        this.f96157c = new Handler(getMainLooper());
        this.f96177w = new HandlerC25281a(this);
        this.f96171q = this.f96169o.m102907b("securityphone");
        String str = f96145a;
        C25244c.m103188b(str, "mSecurityPhone value is " + this.f96171q);
        String strM102908b = this.f96169o.m102908b("operatortype", "");
        C25244c.m103188b(str, "operator value is " + strM102908b);
        String strM103239b = C25253l.m103239b("operator1", "");
        String strM103239b2 = C25253l.m103239b("operator2", "");
        String strM103239b3 = C25253l.m103239b("operator3", "");
        String strM103239b4 = C25253l.m103239b("operator4", "");
        if (TextUtils.isEmpty(strM103239b) || TextUtils.isEmpty(strM103239b2) || TextUtils.isEmpty(strM103239b3) || TextUtils.isEmpty(strM103239b4)) {
            m103410a(strM102908b);
        } else {
            C25244c.m103188b(str, "读取接口协议配置缓存 ");
            try {
                JSONObject jSONObject = new JSONObject(C25253l.m103239b("operator" + strM102908b, ""));
                Iterator itKeys = jSONObject.keys();
                this.f96167m = new String[3];
                String[] strArr = new String[3];
                for (int i11 = 0; itKeys.hasNext() && i11 < 3; i11++) {
                    String str2 = (String) itKeys.next();
                    String str3 = f96145a;
                    C25244c.m103188b(str3, "读取接口协议 " + jSONObject.optString(str2).split("\\^")[0]);
                    C25244c.m103188b(str3, "读取接口协议url " + jSONObject.optString(str2).split("\\^")[1]);
                    this.f96167m[i11] = jSONObject.optString(str2).split("\\^")[0];
                    strArr[i11] = jSONObject.optString(str2).split("\\^")[1];
                }
                this.f96146A = this.f96167m[this.f96150E.getAppLanguageType()];
                this.f96147B = strArr[this.f96150E.getAppLanguageType()];
            } catch (Exception e11) {
                e11.printStackTrace();
                m103410a(strM102908b);
            }
        }
        int privacyDialogThemeId = this.f96150E.getPrivacyDialogThemeId();
        if (privacyDialogThemeId == -1) {
            privacyDialogThemeId = R.style.Theme.Translucent.NoTitleBar;
        }
        DialogC25287d dialogC25287d = new DialogC25287d(this.f96158d, privacyDialogThemeId, this.f96146A, this.f96147B);
        this.f96160f = dialogC25287d;
        dialogC25287d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.6
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i12, KeyEvent keyEvent) {
                if (i12 == 4 && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0) {
                    GenLoginAuthActivity.this.f96160f.m103445b();
                }
                return true;
            }
        });
        this.f96165k = new ArrayList<>();
        this.f96166l = new ArrayList<>();
        if (!TextUtils.isEmpty(this.f96150E.getClauseUrl())) {
            DialogC25287d dialogC25287d2 = new DialogC25287d(this.f96158d, privacyDialogThemeId, this.f96150E.getClauseName(), this.f96150E.getClauseUrl());
            this.f96161g = dialogC25287d2;
            dialogC25287d2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.7
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i12, KeyEvent keyEvent) {
                    if (i12 == 4 && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0) {
                        GenLoginAuthActivity.this.f96161g.m103445b();
                    }
                    return true;
                }
            });
            this.f96165k.add(this.f96161g);
            this.f96166l.add(this.f96150E.getClauseName());
        }
        if (!TextUtils.isEmpty(this.f96150E.getClauseUrl2())) {
            DialogC25287d dialogC25287d3 = new DialogC25287d(this.f96158d, privacyDialogThemeId, this.f96150E.getClauseName2(), this.f96150E.getClauseUrl2());
            this.f96162h = dialogC25287d3;
            dialogC25287d3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.8
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i12, KeyEvent keyEvent) {
                    if (i12 == 4 && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0) {
                        GenLoginAuthActivity.this.f96162h.m103445b();
                    }
                    return true;
                }
            });
            this.f96165k.add(this.f96162h);
            this.f96166l.add(this.f96150E.getClauseName2());
        }
        if (!TextUtils.isEmpty(this.f96150E.getClauseUrl3())) {
            DialogC25287d dialogC25287d4 = new DialogC25287d(this.f96158d, privacyDialogThemeId, this.f96150E.getClauseName3(), this.f96150E.getClauseUrl3());
            this.f96163i = dialogC25287d4;
            dialogC25287d4.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.9
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i12, KeyEvent keyEvent) {
                    if (i12 == 4 && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0) {
                        GenLoginAuthActivity.this.f96163i.m103445b();
                    }
                    return true;
                }
            });
            this.f96165k.add(this.f96163i);
            this.f96166l.add(this.f96150E.getClauseName3());
        }
        if (!TextUtils.isEmpty(this.f96150E.getClauseUrl4())) {
            DialogC25287d dialogC25287d5 = new DialogC25287d(this.f96158d, R.style.Theme.Translucent.NoTitleBar, this.f96150E.getClauseName4(), this.f96150E.getClauseUrl4());
            this.f96164j = dialogC25287d5;
            dialogC25287d5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.10
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i12, KeyEvent keyEvent) {
                    if (i12 == 4 && keyEvent.getAction() == 1 && keyEvent.getRepeatCount() == 0) {
                        GenLoginAuthActivity.this.f96164j.m103445b();
                    }
                    return true;
                }
            });
            this.f96165k.add(this.f96164j);
            this.f96166l.add(this.f96150E.getClauseName4());
        }
        m103393k();
        if (this.f96150E.isPrivacyBookSymbol()) {
            for (int i12 = 0; i12 < this.f96166l.size(); i12++) {
                String str4 = String.format("《%s》", this.f96166l.get(i12));
                this.f96148C = this.f96148C.replaceFirst(this.f96166l.get(i12), str4);
                this.f96166l.set(i12, str4);
            }
        }
        C25285b.m103432a().m103433a(new C25285b.a() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.11
            @Override // com.cmic.gen.sdk.view.C25285b.a
            /* renamed from: a */
            public void mo103413a() {
                GenLoginAuthActivity.this.f96157c.removeCallbacksAndMessages(null);
                if (GenLoginAuthActivity.this.f96160f != null && GenLoginAuthActivity.this.f96160f.isShowing()) {
                    GenLoginAuthActivity.this.f96160f.dismiss();
                }
                if (GenLoginAuthActivity.this.f96161g != null && GenLoginAuthActivity.this.f96161g.isShowing()) {
                    GenLoginAuthActivity.this.f96161g.dismiss();
                }
                GenLoginAuthActivity.this.m103374a(true);
            }
        });
    }

    /* renamed from: e */
    private void m103381e() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f96174t.getLayoutParams();
        if (this.f96150E.getNumFieldOffsetY() > 0 || this.f96150E.getNumFieldOffsetY_B() < 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            this.f96174t.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            String str = f96145a;
            C25244c.m103188b(str, "mPhoneLayout.getMeasuredHeight()=" + this.f96174t.getMeasuredHeight());
            if (this.f96150E.getNumFieldOffsetY() <= 0 || (this.f96151F - this.f96174t.getMeasuredHeight()) - C25288e.m103447a(this.f96158d, this.f96150E.getNumFieldOffsetY()) <= 0) {
                layoutParams.addRule(12, -1);
            } else {
                C25244c.m103188b(str, "numberField_top");
                layoutParams.addRule(10, -1);
                layoutParams.setMargins(0, C25288e.m103447a(this.f96158d, this.f96150E.getNumFieldOffsetY()), 0, 0);
            }
        } else if (this.f96150E.getNumFieldOffsetY_B() <= 0 || (this.f96151F - this.f96174t.getMeasuredHeight()) - C25288e.m103447a(this.f96158d, this.f96150E.getNumFieldOffsetY_B()) <= 0) {
            layoutParams.addRule(10, -1);
        } else {
            C25244c.m103188b(f96145a, "numberField_bottom");
            layoutParams.addRule(12, -1);
            layoutParams.setMargins(0, 0, 0, C25288e.m103447a(this.f96158d, this.f96150E.getNumFieldOffsetY_B()));
        }
        this.f96174t.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f96159e.getLayoutParams();
        int iMax = Math.max(this.f96150E.getLogBtnMarginLeft(), 0);
        int iMax2 = Math.max(this.f96150E.getLogBtnMarginRight(), 0);
        if (this.f96150E.getLogBtnOffsetY() > 0 || this.f96150E.getLogBtnOffsetY_B() < 0) {
            if (this.f96150E.getLogBtnOffsetY() <= 0 || this.f96151F - C25288e.m103447a(this.f96158d, this.f96150E.getLogBtnHeight() + this.f96150E.getLogBtnOffsetY()) <= 0) {
                layoutParams2.addRule(12, -1);
                layoutParams2.setMargins(C25288e.m103447a(this.f96158d, iMax), 0, C25288e.m103447a(this.f96158d, iMax2), 0);
            } else {
                C25244c.m103188b(f96145a, "logBtn_top");
                layoutParams2.addRule(10, -1);
                layoutParams2.setMargins(C25288e.m103447a(this.f96158d, iMax), C25288e.m103447a(this.f96158d, this.f96150E.getLogBtnOffsetY()), C25288e.m103447a(this.f96158d, iMax2), 0);
            }
        } else if (this.f96150E.getLogBtnOffsetY_B() <= 0 || this.f96151F - C25288e.m103447a(this.f96158d, this.f96150E.getLogBtnHeight() + this.f96150E.getLogBtnOffsetY_B()) <= 0) {
            layoutParams2.addRule(10, -1);
            layoutParams2.setMargins(C25288e.m103447a(this.f96158d, iMax), 0, C25288e.m103447a(this.f96158d, iMax2), 0);
        } else {
            C25244c.m103188b(f96145a, "logBtn_bottom");
            layoutParams2.addRule(12, -1);
            layoutParams2.setMargins(C25288e.m103447a(this.f96158d, iMax), 0, C25288e.m103447a(this.f96158d, iMax2), C25288e.m103447a(this.f96158d, this.f96150E.getLogBtnOffsetY_B()));
        }
        this.f96159e.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f96173s.getLayoutParams();
        int privacyMarginLeft = this.f96150E.getPrivacyMarginLeft() >= 0 ? this.f96150E.getCheckedImgWidth() > 30 ? this.f96150E.getPrivacyMarginLeft() : this.f96150E.getPrivacyMarginLeft() - (30 - this.f96150E.getCheckedImgWidth()) : this.f96150E.getCheckedImgWidth() > 30 ? 0 : -(30 - this.f96150E.getCheckedImgWidth());
        int iMax3 = Math.max(this.f96150E.getPrivacyMarginRight(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f96173s.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
        if (this.f96150E.getPrivacyOffsetY() > 0 || this.f96150E.getPrivacyOffsetY_B() < 0) {
            if (this.f96150E.getPrivacyOffsetY() <= 0 || (this.f96151F - this.f96173s.getMeasuredHeight()) - C25288e.m103447a(this.f96158d, this.f96150E.getPrivacyOffsetY()) <= 0) {
                C25244c.m103188b(f96145a, "privacy_bottom=" + privacyMarginLeft);
                layoutParams3.addRule(12, -1);
                layoutParams3.setMargins(C25288e.m103447a(this.f96158d, (float) privacyMarginLeft), 0, C25288e.m103447a(this.f96158d, (float) iMax3), 0);
            } else {
                C25244c.m103188b(f96145a, "privacy_top = " + this.f96173s.getMeasuredHeight());
                layoutParams3.addRule(10, -1);
                layoutParams3.setMargins(C25288e.m103447a(this.f96158d, (float) privacyMarginLeft), C25288e.m103447a(this.f96158d, (float) this.f96150E.getPrivacyOffsetY()), C25288e.m103447a(this.f96158d, (float) iMax3), 0);
            }
        } else if (this.f96150E.getPrivacyOffsetY_B() <= 0 || (this.f96151F - this.f96173s.getMeasuredHeight()) - C25288e.m103447a(this.f96158d, this.f96150E.getPrivacyOffsetY_B()) <= 0) {
            layoutParams3.addRule(10, -1);
            layoutParams3.setMargins(C25288e.m103447a(this.f96158d, privacyMarginLeft), 0, C25288e.m103447a(this.f96158d, iMax3), 0);
            C25244c.m103188b(f96145a, "privacy_top");
        } else {
            C25244c.m103188b(f96145a, "privacy_bottom=" + this.f96173s.getMeasuredHeight());
            layoutParams3.addRule(12, -1);
            layoutParams3.setMargins(C25288e.m103447a(this.f96158d, (float) privacyMarginLeft), 0, C25288e.m103447a(this.f96158d, (float) iMax3), C25288e.m103447a(this.f96158d, (float) this.f96150E.getPrivacyOffsetY_B()));
        }
        this.f96173s.setLayoutParams(layoutParams3);
    }

    /* renamed from: f */
    private void m103383f() {
        int i11 = Build.VERSION.SDK_INT;
        getWindow().addFlags(67108864);
        getWindow().addFlags(134217728);
        if (this.f96150E.getStatusBarColor() != 0) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().clearFlags(67108864);
            getWindow().setStatusBarColor(this.f96150E.getStatusBarColor());
            getWindow().setNavigationBarColor(this.f96150E.getStatusBarColor());
        }
        int i12 = (i11 < 23 || !this.f96150E.isLightColor()) ? 0 : 8192;
        if (this.f96150E.isNavHidden()) {
            i12 |= 4098;
        }
        getWindow().getDecorView().setSystemUiVisibility(i12);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f96156b = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        View contentView = this.f96150E.getContentView();
        if (contentView != null) {
            ViewParent parent = contentView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(contentView);
            }
            this.f96156b.addView(contentView);
        } else if (this.f96150E.getLayoutResID() != -1) {
            getLayoutInflater().inflate(this.f96150E.getLayoutResID(), this.f96156b);
        }
        setContentView(this.f96156b);
        int requestedOrientation = getRequestedOrientation();
        this.f96151F = C25288e.m103451b(this.f96158d);
        int iM103446a = C25288e.m103446a(this.f96158d);
        this.f96152G = iM103446a;
        if ((requestedOrientation == 1 && iM103446a > this.f96151F) || (requestedOrientation == 0 && iM103446a < this.f96151F)) {
            this.f96152G = this.f96151F;
            this.f96151F = iM103446a;
        }
        C25244c.m103188b(f96145a, "orientation = " + requestedOrientation + "--screenWidth = " + this.f96152G + "--screenHeight = " + this.f96151F);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (this.f96150E.getWindowWidth() != 0) {
            getWindow().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            getWindowManager().getDefaultDisplay().getSize(new Point());
            attributes.width = C25288e.m103447a(this.f96158d, this.f96150E.getWindowWidth());
            int iM103447a = C25288e.m103447a(this.f96158d, this.f96150E.getWindowHeight());
            attributes.height = iM103447a;
            this.f96152G = attributes.width;
            this.f96151F = iM103447a;
            attributes.x = C25288e.m103447a(this.f96158d, this.f96150E.getWindowX());
            if (this.f96150E.getWindowBottom() == 1) {
                getWindow().setGravity(80);
            } else {
                attributes.y = C25288e.m103447a(this.f96158d, this.f96150E.getWindowY());
            }
            getWindow().setAttributes(attributes);
        }
        this.f96156b.setFitsSystemWindows(this.f96150E.isFitsSystemWindows());
        this.f96156b.setClipToPadding(true);
        try {
            m103385g();
            m103387h();
            this.f96156b.addView(this.f96174t);
            this.f96156b.addView(m103388i());
            this.f96156b.addView(m103391j());
            m103381e();
            this.f96159e.setOnClickListener(this);
            this.f96180z.setOnClickListener(this);
            this.f96172r.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.12
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    if (GenLoginAuthActivity.this.f96150E.getGenCheckedChangeListener() != null) {
                        GenLoginAuthActivity.this.f96150E.getGenCheckedChangeListener().onCheckedChanged(z11);
                    }
                    if (z11) {
                        if (GenLoginAuthActivity.this.f96154I != null) {
                            GenLoginAuthActivity.this.f96154I.setVisibility(0);
                        }
                        GenLoginAuthActivity.this.f96159e.setEnabled(true);
                        try {
                            CheckBox checkBox = GenLoginAuthActivity.this.f96172r;
                            GenLoginAuthActivity genLoginAuthActivity = GenLoginAuthActivity.this;
                            checkBox.setBackgroundResource(C25286c.m103438b(genLoginAuthActivity, genLoginAuthActivity.f96150E.getCheckedImgPath()));
                        } catch (Exception unused) {
                            GenLoginAuthActivity.this.f96172r.setBackgroundResource(C25286c.m103438b(GenLoginAuthActivity.this, "umcsdk_check_image"));
                        }
                        GenLoginAuthActivity.this.f96172r.setContentDescription("复选框 已勾选 " + GenLoginAuthActivity.this.f96148C);
                        return;
                    }
                    if (GenLoginAuthActivity.this.f96154I != null) {
                        GenLoginAuthActivity.this.f96154I.setVisibility(4);
                    }
                    GenLoginAuthActivity.this.f96159e.setEnabled(GenLoginAuthActivity.this.m103401o());
                    try {
                        CheckBox checkBox2 = GenLoginAuthActivity.this.f96172r;
                        GenLoginAuthActivity genLoginAuthActivity2 = GenLoginAuthActivity.this;
                        checkBox2.setBackgroundResource(C25286c.m103438b(genLoginAuthActivity2, genLoginAuthActivity2.f96150E.getUncheckedImgPath()));
                    } catch (Exception unused2) {
                        GenLoginAuthActivity.this.f96172r.setBackgroundResource(C25286c.m103438b(GenLoginAuthActivity.this, "umcsdk_uncheck_image"));
                    }
                    GenLoginAuthActivity.this.f96172r.setContentDescription("复选框 请双击勾选 " + GenLoginAuthActivity.this.f96148C);
                }
            });
            m103395l();
            try {
                if (this.f96150E.isPrivacyState()) {
                    ImageView imageView = this.f96154I;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    this.f96172r.setChecked(true);
                    this.f96172r.setBackgroundResource(C25286c.m103438b(this, this.f96150E.getCheckedImgPath()));
                    this.f96159e.setEnabled(true);
                    this.f96172r.setContentDescription("复选框 已勾选 " + this.f96148C);
                    return;
                }
                this.f96172r.setChecked(false);
                ImageView imageView2 = this.f96154I;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
                this.f96159e.setEnabled(m103401o());
                this.f96172r.setBackgroundResource(C25286c.m103438b(this, this.f96150E.getUncheckedImgPath()));
                this.f96172r.setContentDescription("复选框 请双击勾选 " + this.f96148C);
            } catch (Exception unused) {
                this.f96172r.setChecked(false);
            }
        } catch (Exception e11) {
            C25240c.f95916b.add(e11);
            e11.printStackTrace();
            C25244c.m103186a(f96145a, e11.toString());
            m103373a("200040", "UI资源加载异常", this.f96169o, null);
        }
    }

    /* renamed from: g */
    private void m103385g() {
        final String strM103239b = C25253l.m103239b("imageUrl", "");
        String strM103239b2 = C25253l.m103239b("displayLogo", "");
        String str = f96145a;
        C25244c.m103189c(str, "logoimgUrl=" + strM103239b);
        C25244c.m103189c(str, "displaylogo=" + strM103239b2);
        C25244c.m103189c(str, "config.isDisplayLogo()=" + this.f96150E.isDisplayLogo());
        if (!TextUtils.isEmpty(strM103239b) && strM103239b2.equals("1") && this.f96150E.isDisplayLogo()) {
            ImageView imageView = new ImageView(this.f96158d);
            this.f96154I = imageView;
            imageView.setVisibility(4);
            C25256o.m103256a(new C25256o.a() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.13
                @Override // com.cmic.gen.sdk.p279e.C25256o.a
                /* renamed from: a */
                public void mo102968a() {
                    final Bitmap bitmapDecodeFile;
                    try {
                        File externalFilesDir = GenLoginAuthActivity.this.f96158d.getExternalFilesDir("LogoFile");
                        if (!externalFilesDir.exists()) {
                            String str2 = GenLoginAuthActivity.f96145a;
                            C25244c.m103189c(str2, "logo文件夹不存在");
                            if (!externalFilesDir.mkdirs()) {
                                C25244c.m103189c(str2, "logo文件夹创建失败");
                            }
                        }
                        String absolutePath = new File(externalFilesDir + "/" + C25245d.m103190a(strM103239b)).getAbsolutePath();
                        String str3 = GenLoginAuthActivity.f96145a;
                        C25244c.m103189c(str3, "logo文件路径" + absolutePath);
                        File file = new File(absolutePath);
                        if (file.isFile() && file.exists()) {
                            C25244c.m103189c(str3, "读取本地文件");
                            bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(absolutePath);
                        } else {
                            C25244c.m103189c(str3, "读取网络文件");
                            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(new URL(strM103239b).openStream());
                            try {
                                bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(absolutePath));
                                C25244c.m103189c(str3, "保存文件到本地");
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                            bitmapDecodeFile = bitmapDecodeStream;
                        }
                        GenLoginAuthActivity.this.f96156b.post(new Runnable() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.13.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            /* JADX WARN: Removed duplicated region for block: B:12:0x00e6  */
                            /* JADX WARN: Removed duplicated region for block: B:17:0x0118  */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x017a  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void run() {
                                int iM103447a;
                                int i11;
                                int iM103447a2;
                                NBSRunnableInstrumentation.preRunMethod(this);
                                GenLoginAuthActivity.this.f96154I.setImageBitmap(bitmapDecodeFile);
                                int logoOffsetX = GenLoginAuthActivity.this.f96150E.getLogoOffsetX();
                                int logoOffsetY = GenLoginAuthActivity.this.f96150E.getLogoOffsetY();
                                int logoOffsetY_B = GenLoginAuthActivity.this.f96150E.getLogoOffsetY_B();
                                int iM103447a3 = C25288e.m103447a(GenLoginAuthActivity.this.f96158d, GenLoginAuthActivity.this.f96150E.getLogoWidth());
                                int iM103447a4 = C25288e.m103447a(GenLoginAuthActivity.this.f96158d, GenLoginAuthActivity.this.f96150E.getLogoHeight());
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM103447a3, iM103447a4);
                                if (logoOffsetX >= 0) {
                                    float f11 = logoOffsetX;
                                    if ((GenLoginAuthActivity.this.f96152G - iM103447a3) - C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f11) > 0) {
                                        iM103447a = C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f11);
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(GenLoginAuthActivity.this.f96151F);
                                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                        sb2.append(iM103447a4);
                                        sb2.append(C33144d.f127409i);
                                        float f12 = logoOffsetY;
                                        sb2.append(C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f12));
                                        C25244c.m103188b("lyy", sb2.toString());
                                        if (logoOffsetY < 0) {
                                            if ((GenLoginAuthActivity.this.f96151F - iM103447a4) - C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f12) > 0) {
                                                iM103447a2 = C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f12);
                                                i11 = 0;
                                                layoutParams.setMargins(iM103447a, iM103447a2, 0, i11);
                                                GenLoginAuthActivity.this.f96154I.setLayoutParams(layoutParams);
                                                if (GenLoginAuthActivity.this.f96150E.getLogoScaleType() != null) {
                                                    GenLoginAuthActivity.this.f96154I.setScaleType(GenLoginAuthActivity.this.f96150E.getLogoScaleType());
                                                }
                                                GenLoginAuthActivity genLoginAuthActivity = GenLoginAuthActivity.this;
                                                genLoginAuthActivity.f96156b.addView(genLoginAuthActivity.f96154I);
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                            C25244c.m103188b(GenLoginAuthActivity.f96145a, "logo ALIGN_PARENT_BOTTOM");
                                            layoutParams.addRule(12);
                                        } else if (logoOffsetY_B >= 0) {
                                            float f13 = logoOffsetY_B;
                                            if ((GenLoginAuthActivity.this.f96151F - iM103447a4) - C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f13) > 0) {
                                                int iM103447a5 = C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f13);
                                                layoutParams.addRule(12);
                                                i11 = iM103447a5;
                                                iM103447a2 = 0;
                                                layoutParams.setMargins(iM103447a, iM103447a2, 0, i11);
                                                GenLoginAuthActivity.this.f96154I.setLayoutParams(layoutParams);
                                                if (GenLoginAuthActivity.this.f96150E.getLogoScaleType() != null) {
                                                }
                                                GenLoginAuthActivity genLoginAuthActivity2 = GenLoginAuthActivity.this;
                                                genLoginAuthActivity2.f96156b.addView(genLoginAuthActivity2.f96154I);
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                            C25244c.m103188b(GenLoginAuthActivity.f96145a, "logo ALIGN_PARENT_RIGHT");
                                            layoutParams.addRule(10);
                                        } else {
                                            C25244c.m103188b(GenLoginAuthActivity.f96145a, "log 默认样式");
                                            layoutParams.addRule(6, 13107);
                                        }
                                        iM103447a2 = 0;
                                        i11 = 0;
                                        layoutParams.setMargins(iM103447a, iM103447a2, 0, i11);
                                        GenLoginAuthActivity.this.f96154I.setLayoutParams(layoutParams);
                                        if (GenLoginAuthActivity.this.f96150E.getLogoScaleType() != null) {
                                        }
                                        GenLoginAuthActivity genLoginAuthActivity22 = GenLoginAuthActivity.this;
                                        genLoginAuthActivity22.f96156b.addView(genLoginAuthActivity22.f96154I);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                    C25244c.m103188b(GenLoginAuthActivity.f96145a, "logo ALIGN_PARENT_RIGHT");
                                    layoutParams.addRule(11);
                                } else {
                                    layoutParams.addRule(1, 13107);
                                }
                                iM103447a = 0;
                                StringBuilder sb22 = new StringBuilder();
                                sb22.append(GenLoginAuthActivity.this.f96151F);
                                sb22.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                sb22.append(iM103447a4);
                                sb22.append(C33144d.f127409i);
                                float f122 = logoOffsetY;
                                sb22.append(C25288e.m103447a(GenLoginAuthActivity.this.f96158d, f122));
                                C25244c.m103188b("lyy", sb22.toString());
                                if (logoOffsetY < 0) {
                                }
                                iM103447a2 = 0;
                                i11 = 0;
                                layoutParams.setMargins(iM103447a, iM103447a2, 0, i11);
                                GenLoginAuthActivity.this.f96154I.setLayoutParams(layoutParams);
                                if (GenLoginAuthActivity.this.f96150E.getLogoScaleType() != null) {
                                }
                                GenLoginAuthActivity genLoginAuthActivity222 = GenLoginAuthActivity.this;
                                genLoginAuthActivity222.f96156b.addView(genLoginAuthActivity222.f96154I);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
            });
        }
    }

    /* renamed from: h */
    private void m103387h() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f96174t = relativeLayout;
        relativeLayout.setId(13107);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.f96174t.setLayoutParams(layoutParams);
        TextView textView = new TextView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        textView.setGravity(15);
        int numberOffsetX = this.f96150E.getNumberOffsetX();
        if (numberOffsetX == 0) {
            layoutParams.addRule(13);
        } else if (numberOffsetX > 0) {
            float f11 = numberOffsetX;
            if ((this.f96152G - textView.getWidth()) - C25288e.m103447a(this.f96158d, f11) > 0) {
                layoutParams2.setMargins(C25288e.m103447a(this.f96158d, f11), 0, 0, 0);
            } else {
                C25244c.m103188b(f96145a, "RelativeLayout.ALIGN_PARENT_RIGHT");
                layoutParams2.addRule(11);
            }
        }
        try {
            textView.setTextSize(2, this.f96150E.getNumberSize());
            textView.setContentDescription(this.f96171q.replace("****", "星星星星").replaceAll("(.{1})", "$1 "));
        } catch (Exception unused) {
            textView.setTextSize(2, 18.0f);
        }
        C25246e.m103192a(textView, this.f96171q);
        if (this.f96150E.isNumberBold()) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        textView.setId(CourseQrCodeActivity.f78384B);
        this.f96174t.addView(textView, layoutParams2);
        try {
            textView.setTextColor(this.f96150E.getNumberColor());
        } catch (Exception unused2) {
            textView.setTextColor(-13421773);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f96174t.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        C25244c.m103188b(f96145a, "mPhoneLayout.getMeasuredHeight()=" + this.f96174t.getMeasuredHeight());
    }

    /* renamed from: i */
    private RelativeLayout m103388i() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f96159e = relativeLayout;
        relativeLayout.setId(17476);
        this.f96159e.setLayoutParams(new RelativeLayout.LayoutParams(C25288e.m103447a(this.f96158d, this.f96150E.getLogBtnWidth()), C25288e.m103447a(this.f96158d, this.f96150E.getLogBtnHeight())));
        TextView textView = new TextView(this);
        textView.setTextSize(2, this.f96150E.getLogBtnTextSize());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        textView.setLayoutParams(layoutParams);
        if (this.f96150E.isLogBtnTextBold()) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        this.f96159e.addView(textView);
        textView.setText(this.f96150E.getLogBtnText());
        try {
            textView.setTextColor(this.f96150E.getLogBtnTextColor());
        } catch (Exception unused) {
            textView.setTextColor(-1);
        }
        try {
            this.f96159e.setBackgroundResource(C25286c.m103438b(this.f96158d, this.f96150E.getLogBtnBackgroundPath()));
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f96159e.setBackgroundResource(C25286c.m103438b(this.f96158d, "umcsdk_login_btn_bg"));
        }
        return this.f96159e;
    }

    /* renamed from: j */
    private RelativeLayout m103391j() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f96173s = relativeLayout;
        relativeLayout.setHorizontalGravity(1);
        this.f96173s.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int checkedImgWidth = this.f96150E.getCheckedImgWidth();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C25288e.m103447a(this.f96158d, Math.max(checkedImgWidth, 30)), C25288e.m103447a(this.f96158d, Math.max(this.f96150E.getCheckedImgHeight(), 30)));
        if (this.f96150E.getCheckBoxLocation() == 1) {
            layoutParams.addRule(15, -1);
        }
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        this.f96180z = relativeLayout2;
        relativeLayout2.setId(34952);
        this.f96180z.setLayoutParams(layoutParams);
        CheckBox checkBox = new CheckBox(this);
        this.f96172r = checkBox;
        checkBox.setChecked(false);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C25288e.m103447a(this.f96158d, this.f96150E.getCheckedImgWidth()), C25288e.m103447a(this.f96158d, this.f96150E.getCheckedImgHeight()));
        layoutParams2.setMargins(C25288e.m103447a(this.f96158d, checkedImgWidth > 30 ? 0.0f : 30 - checkedImgWidth), 0, 0, 0);
        layoutParams2.addRule(11, -1);
        if (this.f96150E.getCheckBoxLocation() == 1) {
            layoutParams2.addRule(15, -1);
        }
        this.f96172r.setLayoutParams(layoutParams2);
        this.f96180z.addView(this.f96172r);
        this.f96173s.addView(this.f96180z);
        TextView textView = new TextView(this);
        textView.setTextSize(2, this.f96150E.getPrivacyTextSize());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(C25288e.m103447a(this.f96158d, 5.0f), 0, 0, C25288e.m103447a(this.f96158d, 5.0f));
        layoutParams3.addRule(1, 34952);
        textView.setLayoutParams(layoutParams3);
        this.f96173s.addView(textView);
        textView.setTextColor(this.f96150E.getClauseBaseColor());
        SpannableString spannableStringM103448a = C25288e.m103448a(this, this.f96148C, this.f96146A, this.f96147B, this.f96160f, this.f96165k, this.f96166l);
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
        for (int i11 = 0; i11 < this.f96148C.length(); i11++) {
            if (this.f96148C.charAt(i11) == 12289) {
                spannableStringM103448a.setSpan(new StyleSpan(typefaceDefaultFromStyle.getStyle()), i11, i11 + 1, 33);
            }
        }
        textView.setText(spannableStringM103448a);
        textView.setLineSpacing(8.0f, 1.0f);
        textView.setIncludeFontPadding(false);
        if (this.f96150E.isPrivacyTextBold()) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        if (this.f96150E.isPrivacyTextGravityCenter()) {
            textView.setGravity(17);
        }
        textView.setHighlightColor(getResources().getColor(R.color.transparent));
        this.f96173s.setOnClickListener(new View.OnClickListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                GenLoginAuthActivity.this.f96172r.setChecked(!GenLoginAuthActivity.this.f96172r.isChecked());
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        textView.setMovementMethod(new LinkMovementMethod() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.3
            @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
            public boolean onTouchEvent(TextView textView2, Spannable spannable, MotionEvent motionEvent) {
                boolean zOnTouchEvent = super.onTouchEvent(textView2, spannable, motionEvent);
                if (!zOnTouchEvent && motionEvent.getAction() == 1) {
                    ViewParent parent = textView2.getParent();
                    if (parent instanceof ViewGroup) {
                        return ((ViewGroup) parent).performClick();
                    }
                }
                return zOnTouchEvent;
            }
        });
        this.f96172r.setButtonDrawable(new ColorDrawable());
        try {
            this.f96172r.setBackgroundResource(C25286c.m103438b(this, this.f96150E.getUncheckedImgPath()));
        } catch (Exception unused) {
            this.f96172r.setBackgroundResource(C25286c.m103438b(this, "umcsdk_uncheck_image"));
        }
        return this.f96173s;
    }

    /* renamed from: k */
    private String m103393k() {
        this.f96148C = this.f96150E.getPrivacy();
        if (this.f96150E.isPrivacyBookSymbol()) {
            this.f96146A = String.format("《%s》", this.f96146A);
        }
        if (this.f96148C.contains(GenAuthThemeConfig.PLACEHOLDER)) {
            this.f96148C = this.f96148C.replace(GenAuthThemeConfig.PLACEHOLDER, this.f96146A);
        }
        return this.f96148C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m103395l() {
        this.f96159e.setClickable(true);
        this.f96172r.setClickable(true);
    }

    /* renamed from: m */
    private void m103397m() {
        this.f96159e.setClickable(false);
        this.f96172r.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m103398n() {
        try {
            if (this.f96176v >= 5) {
                Toast.makeText(this.f96158d, "网络不稳定,请返回重试其他登录方式", 1).show();
                this.f96159e.setClickable(true);
                return;
            }
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            StringBuilder sb2 = new StringBuilder();
            for (StackTraceElement stackTraceElement : stackTrace) {
                C25244c.m103186a("stack", stackTraceElement.getClassName());
                String className = stackTraceElement.getClassName();
                if (!TextUtils.isEmpty(className) && className.contains("com.cmic.gen.sdk.activity") && !sb2.toString().contains(className)) {
                    sb2.append(className);
                    sb2.append(";");
                }
            }
            this.f96169o.m102899a("loginTime", System.currentTimeMillis());
            String strM102908b = this.f96169o.m102908b("traceId", "");
            if (!TextUtils.isEmpty(strM102908b) && C25247f.m103195a(strM102908b)) {
                String strM103266c = C25259r.m103266c();
                this.f96169o.m102900a("traceId", strM103266c);
                C25247f.m103194a(strM103266c, this.f96178x);
            }
            m103411b();
            m103397m();
            RunnableC25283c runnableC25283c = new RunnableC25283c(this.f96169o);
            this.f96157c.postDelayed(runnableC25283c, GenAuthnHelper.getInstance((Context) this).getOverTime());
            C25256o.m103256a(new C25282b(this, runnableC25283c));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m103401o() {
        return (TextUtils.isEmpty(this.f96150E.getCheckTipText()) && this.f96150E.getGenCheckBoxListener() == null && this.f96150E.getPrivacyAnimation() == null && this.f96150E.getGenAuthLoginListener() == null) ? false : true;
    }

    /* renamed from: c */
    public void m103412c() {
        try {
            C25244c.m103186a(f96145a, "loginClickComplete");
            if (this.f96150E.getGenLoginClickListener() != null && this.f96153H) {
                this.f96153H = false;
                this.f96150E.getGenLoginClickListener().onLoginClickComplete(this.f96158d, null);
                return;
            }
            Dialog dialog = this.f96155J;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            this.f96155J.dismiss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        try {
            this.f96157c.removeCallbacksAndMessages(null);
            C25238a.m103140a("timeOnAuthPage", (System.currentTimeMillis() - this.f96175u) + "");
            if (this.f96172r.isChecked()) {
                C25238a.m103140a("authPrivacyState", "1");
            } else {
                C25238a.m103140a("authPrivacyState", "0");
            }
            C25238a.m103138a(this.f96158d.getApplicationContext(), this.f96169o);
            C25238a.m103137a();
            this.f96155J = null;
            C25285b.m103432a().m103435c();
            this.f96177w.removeCallbacksAndMessages(null);
        } catch (Exception e11) {
            C25244c.m103186a(f96145a, "GenLoginAuthActivity clear failed");
            C25240c.f95916b.add(e11);
            e11.printStackTrace();
        }
        super.onDestroy();
    }

    /* renamed from: b */
    public void m103411b() {
        C25244c.m103186a(f96145a, "loginClickStart");
        try {
            this.f96153H = true;
            if (this.f96150E.getGenLoginClickListener() != null) {
                this.f96150E.getGenLoginClickListener().onLoginClickStart(this.f96158d, null);
            } else {
                Dialog dialog = this.f96155J;
                if (dialog != null) {
                    dialog.show();
                    return;
                }
                AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
                this.f96155J = alertDialogCreate;
                alertDialogCreate.setCancelable(false);
                this.f96155J.setCanceledOnTouchOutside(false);
                this.f96155J.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.5
                    @Override // android.content.DialogInterface.OnKeyListener
                    public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
                        return i11 == 4;
                    }
                });
                RelativeLayout relativeLayout = new RelativeLayout(this.f96155J.getContext());
                relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                ImageView imageView = new ImageView(this.f96155J.getContext());
                imageView.setImageResource(C25286c.m103438b(this.f96158d, "umcsdk_dialog_loading"));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(80, 80);
                layoutParams.addRule(13, -1);
                relativeLayout.addView(imageView, layoutParams);
                if (this.f96155J.getWindow() != null) {
                    this.f96155J.getWindow().setDimAmount(0.0f);
                }
                this.f96155J.setContentView(relativeLayout);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C25244c.m103186a(f96145a, "loginClickStart");
    }

    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            int id2 = view.getId();
            if (id2 != 17476) {
                if (id2 != 26214) {
                    if (id2 == 34952) {
                        if (this.f96172r.isChecked()) {
                            this.f96172r.setChecked(false);
                        } else {
                            this.f96172r.setChecked(true);
                        }
                    }
                } else {
                    m103374a(false);
                }
            } else {
                if (!this.f96172r.isChecked()) {
                    if (this.f96150E.getGenAuthLoginListener() != null) {
                        C25238a.m103139a("PrivacyNotSelectedCustom");
                        this.f96150E.getGenAuthLoginListener().onAuthLoginListener(this.f96158d, new AuthLoginCallBack() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.4
                            @Override // com.cmic.gen.sdk.view.AuthLoginCallBack
                            public void onAuthLoginCallBack(boolean z11) {
                                if (z11) {
                                    GenLoginAuthActivity.this.f96172r.setChecked(true);
                                    GenLoginAuthActivity.m103369a(GenLoginAuthActivity.this, 1);
                                    GenLoginAuthActivity.this.m103398n();
                                }
                            }
                        });
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if (this.f96150E.getPrivacyAnimation() != null) {
                        C25238a.m103139a("PrivacyNotSelectedShake");
                        Context context = this.f96158d;
                        this.f96173s.startAnimation(AnimationUtils.loadAnimation(context, C25286c.m103439c(context, this.f96150E.getPrivacyAnimation())));
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if (this.f96150E.getGenCheckBoxListener() != null) {
                        C25238a.m103139a("PrivacyNotSelectedPopup");
                        this.f96150E.getGenCheckBoxListener().onLoginClick(this.f96158d, null);
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    } else if (!TextUtils.isEmpty(this.f96150E.getCheckTipText())) {
                        C25238a.m103139a("PrivacyNotSelectedToast");
                        Toast.makeText(this.f96158d, this.f96150E.getCheckTipText(), 1).show();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                }
                this.f96176v++;
                m103398n();
            }
        } catch (Exception e11) {
            C25240c.f95916b.add(e11);
            e11.printStackTrace();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            try {
                finish();
            } catch (Exception e11) {
                if (this.f96169o == null) {
                    this.f96169o = new C25198a(0);
                }
                this.f96169o.m102895a().f95890a.add(e11);
                C25244c.m103186a(f96145a, e11.toString());
                e11.printStackTrace();
                m103373a("200025", "发生未知错误", this.f96169o, null);
                return;
            }
        }
        this.f96158d = this;
        GenAuthThemeConfig authThemeConfig = GenAuthnHelper.getInstance((Context) this).getAuthThemeConfig();
        this.f96150E = authThemeConfig;
        if (authThemeConfig != null) {
            if (authThemeConfig.getThemeId() != -1) {
                setTheme(this.f96150E.getThemeId());
            }
            if (this.f96150E.getAuthPageActIn() != null && this.f96150E.getActivityOut() != null) {
                overridePendingTransition(C25286c.m103439c(this, this.f96150E.getAuthPageActIn()), C25286c.m103439c(this, this.f96150E.getActivityOut()));
            }
        }
        C25238a.m103139a("authPageIn");
        this.f96175u = System.currentTimeMillis();
        this.f96170p = C25207a.m102994a(this);
        m103379d();
        m103383f();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            RelativeLayout relativeLayout = this.f96159e;
            if (relativeLayout != null) {
                relativeLayout.postDelayed(new Runnable() { // from class: com.cmic.gen.sdk.view.GenLoginAuthActivity.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        GenLoginAuthActivity.this.setVisible(true);
                        int[] iArr = new int[2];
                        GenLoginAuthActivity.this.f96174t.getLocationOnScreen(iArr);
                        int i11 = iArr[1];
                        String str = GenLoginAuthActivity.f96145a;
                        C25244c.m103188b(str, "mPhoneLayout" + iArr[1]);
                        GenLoginAuthActivity.this.f96159e.getLocationOnScreen(iArr);
                        int i12 = iArr[1];
                        C25244c.m103188b(str, "mPhoneLayout" + iArr[1]);
                        GenLoginAuthActivity.this.f96173s.getLocationOnScreen(iArr);
                        int i13 = iArr[1];
                        C25244c.m103188b(str, "mPhoneLayout" + iArr[1]);
                        if (i11 <= i12 && i11 <= i13) {
                            GenLoginAuthActivity.this.f96174t.setFocusableInTouchMode(true);
                            GenLoginAuthActivity.this.f96174t.requestFocus();
                        } else if (i12 < i13) {
                            GenLoginAuthActivity.this.f96159e.setFocusableInTouchMode(true);
                            GenLoginAuthActivity.this.f96159e.requestFocus();
                        } else {
                            GenLoginAuthActivity.this.f96172r.setFocusableInTouchMode(true);
                            GenLoginAuthActivity.this.f96172r.requestFocus();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 500L);
            }
            C25198a c25198a = this.f96169o;
            if (c25198a != null) {
                c25198a.m102900a("loginMethod", "loginAuth");
            }
            GenAuthnHelper.getInstance((Context) this).loginPageInCallBack("200087");
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f96169o.m102895a().f95890a.add(e11);
            m103373a("200025", "发生未知错误", this.f96169o, null);
        }
    }

    /* renamed from: a */
    public void m103410a(String str) {
        if (this.f96150E.getAppLanguageType() == 1) {
            this.f96167m = C25213c.f95764b;
            this.f96168n = C25213c.f95767e;
            this.f96149D = C25213c.f95770h[1];
        } else if (this.f96150E.getAppLanguageType() == 2) {
            this.f96167m = C25213c.f95765c;
            this.f96168n = C25213c.f95768f;
            this.f96149D = C25213c.f95770h[2];
        } else {
            this.f96167m = C25213c.f95763a;
            this.f96168n = C25213c.f95766d;
            this.f96149D = C25213c.f95770h[0];
        }
        if (str.equals("1")) {
            this.f96146A = this.f96167m[0];
            this.f96147B = this.f96168n[0];
        } else if (str.equals("3")) {
            this.f96146A = this.f96167m[1];
            this.f96147B = this.f96168n[1];
        } else if (str.equals("2")) {
            this.f96146A = this.f96167m[2];
            this.f96147B = this.f96168n[2];
        } else {
            this.f96146A = this.f96167m[3];
            this.f96147B = this.f96168n[3];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m103374a(boolean z11) {
        try {
            C25238a.m103139a("authPageOut");
            m103373a("200020", "登录页面关闭", this.f96169o, null);
        } catch (Exception e11) {
            C25240c.f95916b.add(e11);
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m103373a(String str, String str2, C25198a c25198a, JSONObject jSONObject) {
        try {
            if (this.f96157c == null) {
                this.f96157c = new Handler(getMainLooper());
                this.f96177w = new HandlerC25281a(this);
            }
            this.f96157c.removeCallbacksAndMessages(null);
            if ("103000".equals(str)) {
                if (GenAuthnHelper.getInstance((Context) this) == null || C25247f.m103197c(c25198a.m102907b("traceId")) == null) {
                    return;
                }
                c25198a.m102901a("keepListener", true);
                GenAuthnHelper.getInstance((Context) this).callBackResult(str, str2, c25198a, jSONObject);
                return;
            }
            if ("200020".equals(str)) {
                if (GenAuthnHelper.getInstance((Context) this) != null) {
                    if (C25247f.m103197c(c25198a.m102907b("traceId")) != null) {
                        GenAuthnHelper.getInstance((Context) this).callBackResult(str, str2, c25198a, jSONObject);
                        m103409a();
                        return;
                    } else {
                        m103409a();
                        return;
                    }
                }
                return;
            }
            c25198a.m102901a("keepListener", true);
            GenAuthnHelper.getInstance((Context) this).callBackResult(str, str2, c25198a, jSONObject);
        } catch (Exception e11) {
            C25244c.m103186a(f96145a, "CallbackResult:未知错误");
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m103409a() {
        this.f96157c.removeCallbacksAndMessages(null);
        DialogC25287d dialogC25287d = this.f96160f;
        if (dialogC25287d != null && dialogC25287d.isShowing()) {
            this.f96160f.dismiss();
        }
        DialogC25287d dialogC25287d2 = this.f96161g;
        if (dialogC25287d2 != null && dialogC25287d2.isShowing()) {
            this.f96161g.dismiss();
        }
        m103412c();
        this.f96155J = null;
        RelativeLayout relativeLayout = this.f96173s;
        if (relativeLayout != null) {
            relativeLayout.clearAnimation();
        }
        C25285b.m103432a().f96219a = 0;
        finish();
        if (this.f96150E.getAuthPageActOut() == null || this.f96150E.getActivityIn() == null) {
            return;
        }
        overridePendingTransition(C25286c.m103439c(this, this.f96150E.getActivityIn()), C25286c.m103439c(this, this.f96150E.getAuthPageActOut()));
    }
}
