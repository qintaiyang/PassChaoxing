package com.tencent.connect.avatar;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.UserInfo;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.p451b.C30396h;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageActivity extends Activity {

    /* renamed from: a */
    RelativeLayout f115460a;

    /* renamed from: b */
    private QQToken f115461b;

    /* renamed from: c */
    private String f115462c;

    /* renamed from: d */
    private Handler f115463d;

    /* renamed from: e */
    private C30337c f115464e;

    /* renamed from: f */
    private Button f115465f;

    /* renamed from: g */
    private Button f115466g;

    /* renamed from: h */
    private C30336b f115467h;

    /* renamed from: i */
    private TextView f115468i;

    /* renamed from: j */
    private ProgressBar f115469j;

    /* renamed from: r */
    private String f115477r;

    /* renamed from: s */
    private Bitmap f115478s;

    /* renamed from: k */
    private int f115470k = 0;

    /* renamed from: l */
    private boolean f115471l = false;

    /* renamed from: m */
    private long f115472m = 0;

    /* renamed from: n */
    private int f115473n = 0;

    /* renamed from: o */
    private final int f115474o = 640;

    /* renamed from: p */
    private final int f115475p = 640;

    /* renamed from: q */
    private Rect f115476q = new Rect();

    /* renamed from: t */
    private final View.OnClickListener f115479t = new View.OnClickListener() { // from class: com.tencent.connect.avatar.ImageActivity.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ImageActivity.this.f115469j.setVisibility(0);
            ImageActivity.this.f115466g.setEnabled(false);
            ImageActivity.this.f115466g.setTextColor(Color.rgb(21, 21, 21));
            ImageActivity.this.f115465f.setEnabled(false);
            ImageActivity.this.f115465f.setTextColor(Color.rgb(36, 94, 134));
            new Thread(new Runnable() { // from class: com.tencent.connect.avatar.ImageActivity.2.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ImageActivity.this.m122883c();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }).start();
            if (ImageActivity.this.f115471l) {
                ImageActivity.this.m122900a("10657", 0L);
            } else {
                ImageActivity.this.m122900a("10655", System.currentTimeMillis() - ImageActivity.this.f115472m);
                if (ImageActivity.this.f115464e.f115500b) {
                    ImageActivity.this.m122900a("10654", 0L);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    /* renamed from: u */
    private final View.OnClickListener f115480u = new View.OnClickListener() { // from class: com.tencent.connect.avatar.ImageActivity.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ImageActivity.this.m122900a("10656", System.currentTimeMillis() - ImageActivity.this.f115472m);
            ImageActivity.this.setResult(0);
            ImageActivity.this.m122887d();
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    /* renamed from: v */
    private final IUiListener f115481v = new DefaultUiListener() { // from class: com.tencent.connect.avatar.ImageActivity.5
        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            ImageActivity.this.f115466g.setEnabled(true);
            int i11 = -1;
            ImageActivity.this.f115466g.setTextColor(-1);
            ImageActivity.this.f115465f.setEnabled(true);
            ImageActivity.this.f115465f.setTextColor(-1);
            ImageActivity.this.f115469j.setVisibility(8);
            JSONObject jSONObject = (JSONObject) obj;
            try {
                i11 = jSONObject.getInt(SpeechUtility.TAG_RESOURCE_RET);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (i11 != 0) {
                ImageActivity.this.m122873a("设置出错了，请重新登录再尝试下呢：）", 1);
                C30393e.m123074a().m123076a(ImageActivity.this.f115461b.getOpenId(), ImageActivity.this.f115461b.getAppId(), Constants.VIA_SET_AVATAR_SUCCEED, "12", Constants.VIA_ACT_TYPE_NINETEEN, "1");
                return;
            }
            ImageActivity.this.m122873a("设置成功", 0);
            ImageActivity.this.m122900a("10658", 0L);
            C30393e.m123074a().m123076a(ImageActivity.this.f115461b.getOpenId(), ImageActivity.this.f115461b.getAppId(), Constants.VIA_SET_AVATAR_SUCCEED, "12", "3", "0");
            ImageActivity imageActivity = ImageActivity.this;
            if (imageActivity.f115462c != null && !"".equals(ImageActivity.this.f115462c)) {
                Intent intent = new Intent();
                intent.setClassName(imageActivity, ImageActivity.this.f115462c);
                if (imageActivity.getPackageManager().resolveActivity(intent, 0) != null) {
                    imageActivity.startActivity(intent);
                }
            }
            ImageActivity.this.m122869a(0, jSONObject.toString(), null, null);
            ImageActivity.this.m122887d();
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            ImageActivity.this.f115466g.setEnabled(true);
            ImageActivity.this.f115466g.setTextColor(-1);
            ImageActivity.this.f115465f.setEnabled(true);
            ImageActivity.this.f115465f.setTextColor(-1);
            ImageActivity.this.f115465f.setText("重试");
            ImageActivity.this.f115469j.setVisibility(8);
            ImageActivity.this.f115471l = true;
            ImageActivity.this.m122873a(uiError.errorMessage, 1);
            ImageActivity.this.m122900a("10660", 0L);
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
        }
    };

    /* renamed from: w */
    private final IUiListener f115482w = new DefaultUiListener() { // from class: com.tencent.connect.avatar.ImageActivity.6
        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            m122901a(0);
        }

        /* renamed from: a */
        private void m122901a(int i11) {
            if (ImageActivity.this.f115470k < 2) {
                ImageActivity.this.m122889e();
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            int i11 = -1;
            try {
                i11 = jSONObject.getInt(SpeechUtility.TAG_RESOURCE_RET);
                if (i11 == 0) {
                    final String string = jSONObject.getString("nickname");
                    ImageActivity.this.f115463d.post(new Runnable() { // from class: com.tencent.connect.avatar.ImageActivity.6.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            ImageActivity.this.m122884c(string);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    ImageActivity.this.m122900a("10659", 0L);
                } else {
                    ImageActivity.this.m122900a("10661", 0L);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (i11 != 0) {
                m122901a(i11);
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class QQAvatarImp extends BaseApi {
        public QQAvatarImp(QQToken qQToken) {
            super(qQToken);
        }

        public void setAvator(Bitmap bitmap, IUiListener iUiListener) {
            Bundle bundleM122924a = m122924a();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 40, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            bitmap.recycle();
            BaseApi.TempRequestListener tempRequestListener = new BaseApi.TempRequestListener(iUiListener);
            bundleM122924a.putByteArray("picture", byteArray);
            HttpUtils.requestAsync(this.f115527c, C30420h.m123213a(), "user/set_user_face", bundleM122924a, "POST", tempRequestListener);
            C30393e.m123074a().m123076a(this.f115527c.getOpenId(), this.f115527c.getAppId(), Constants.VIA_SET_AVATAR_SUCCEED, "12", Constants.VIA_ACT_TYPE_NINETEEN, "0");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.connect.avatar.ImageActivity$a */
    public class C30334a extends View {
        public C30334a(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void m122902a(Button button) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawableM122877b = ImageActivity.this.m122877b("com.tencent.plus.blue_normal.png");
            Drawable drawableM122877b2 = ImageActivity.this.m122877b("com.tencent.plus.blue_down.png");
            Drawable drawableM122877b3 = ImageActivity.this.m122877b("com.tencent.plus.blue_disable.png");
            stateListDrawable.addState(View.PRESSED_ENABLED_STATE_SET, drawableM122877b2);
            stateListDrawable.addState(View.ENABLED_FOCUSED_STATE_SET, drawableM122877b);
            stateListDrawable.addState(View.ENABLED_STATE_SET, drawableM122877b);
            stateListDrawable.addState(View.FOCUSED_STATE_SET, drawableM122877b);
            stateListDrawable.addState(View.EMPTY_STATE_SET, drawableM122877b3);
            button.setBackgroundDrawable(stateListDrawable);
        }

        /* renamed from: b */
        public void m122903b(Button button) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawableM122877b = ImageActivity.this.m122877b("com.tencent.plus.gray_normal.png");
            Drawable drawableM122877b2 = ImageActivity.this.m122877b("com.tencent.plus.gray_down.png");
            Drawable drawableM122877b3 = ImageActivity.this.m122877b("com.tencent.plus.gray_disable.png");
            stateListDrawable.addState(View.PRESSED_ENABLED_STATE_SET, drawableM122877b2);
            stateListDrawable.addState(View.ENABLED_FOCUSED_STATE_SET, drawableM122877b);
            stateListDrawable.addState(View.ENABLED_STATE_SET, drawableM122877b);
            stateListDrawable.addState(View.FOCUSED_STATE_SET, drawableM122877b);
            stateListDrawable.addState(View.EMPTY_STATE_SET, drawableM122877b3);
            button.setBackgroundDrawable(stateListDrawable);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        setResult(0);
        m122887d();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws NumberFormatException, IOException {
        requestWindowFeature(1);
        super.onCreate(bundle);
        setRequestedOrientation(1);
        setContentView(m122867a());
        this.f115463d = new Handler();
        Bundle bundleExtra = getIntent().getBundleExtra(Constants.KEY_PARAMS);
        this.f115477r = bundleExtra.getString("picture");
        this.f115462c = bundleExtra.getString("return_activity");
        String string = bundleExtra.getString("appid");
        String string2 = bundleExtra.getString("access_token");
        long j11 = bundleExtra.getLong("expires_in");
        String string3 = bundleExtra.getString("openid");
        this.f115473n = bundleExtra.getInt("exitAnim");
        QQToken qQToken = new QQToken(string);
        this.f115461b = qQToken;
        qQToken.setAccessToken(string2, ((j11 - System.currentTimeMillis()) / 1000) + "");
        this.f115461b.setOpenId(string3);
        m122878b();
        m122889e();
        this.f115472m = System.currentTimeMillis();
        m122900a("10653", 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m122883c() {
        float fWidth = this.f115476q.width();
        Matrix imageMatrix = this.f115464e.getImageMatrix();
        float[] fArr = new float[9];
        imageMatrix.getValues(fArr);
        float f11 = fArr[2];
        float f12 = fArr[5];
        float f13 = fArr[0];
        float f14 = 640.0f / fWidth;
        Rect rect = this.f115476q;
        int i11 = (int) ((rect.left - f11) / f13);
        int i12 = i11 < 0 ? 0 : i11;
        int i13 = (int) ((rect.top - f12) / f13);
        int i14 = i13 < 0 ? 0 : i13;
        Matrix matrix = new Matrix();
        matrix.set(imageMatrix);
        matrix.postScale(f14, f14);
        int i15 = (int) (650.0f / f13);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f115478s, i12, i14, Math.min(this.f115478s.getWidth() - i12, i15), Math.min(this.f115478s.getHeight() - i14, i15), matrix, true);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, 640, 640);
            bitmapCreateBitmap.recycle();
            m122870a(bitmapCreateBitmap2);
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            m122873a(Constants.MSG_IMAGE_ERROR, 1);
            m122869a(-5, null, Constants.MSG_IMAGE_ERROR, e11.getMessage());
            m122887d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m122887d() {
        finish();
        int i11 = this.f115473n;
        if (i11 != 0) {
            overridePendingTransition(0, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m122889e() {
        this.f115470k++;
        new UserInfo(this, this.f115461b).getUserInfo(this.f115482w);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f115464e.setImageBitmap(null);
        Bitmap bitmap = this.f115478s;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f115478s.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Drawable m122877b(String str) {
        return C30426n.m123270a(str, this);
    }

    /* renamed from: b */
    private void m122878b() throws IOException {
        Bitmap bitmapM122864a;
        try {
            bitmapM122864a = m122864a(this.f115477r);
            this.f115478s = bitmapM122864a;
        } catch (IOException e11) {
            e11.printStackTrace();
            m122873a(Constants.MSG_IMAGE_ERROR, 1);
            m122869a(-5, null, Constants.MSG_IMAGE_ERROR, e11.getMessage());
            m122887d();
        }
        if (bitmapM122864a != null) {
            this.f115464e.setImageBitmap(bitmapM122864a);
            this.f115465f.setOnClickListener(this.f115479t);
            this.f115466g.setOnClickListener(this.f115480u);
            this.f115460a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tencent.connect.avatar.ImageActivity.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    ImageActivity.this.f115460a.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    ImageActivity imageActivity = ImageActivity.this;
                    imageActivity.f115476q = imageActivity.f115467h.m122909a();
                    ImageActivity.this.f115464e.m122917a(ImageActivity.this.f115476q);
                }
            });
            return;
        }
        throw new IOException("cannot read picture: '" + this.f115477r + "'!");
    }

    /* renamed from: d */
    private String m122886d(String str) {
        return str.replaceAll("&gt;", ">").replaceAll("&lt;", "<").replaceAll("&quot;", "\"").replaceAll("&#39;", "'").replaceAll("&amp;", "&");
    }

    /* renamed from: a */
    private Bitmap m122864a(String str) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i11 = 1;
        options.inJustDecodeBounds = true;
        Uri uri = Uri.parse(str);
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream, null, options);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
        }
        inputStreamOpenInputStream.close();
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        while (i12 * i13 > 4194304) {
            i12 /= 2;
            i13 /= 2;
            i11 *= 2;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        try {
            return NBSBitmapFactoryInstrumentation.decodeStream(getContentResolver().openInputStream(uri), null, options);
        } catch (OutOfMemoryError e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m122881b(String str, int i11) {
        Toast toastMakeText = Toast.makeText(this, str, 1);
        LinearLayout linearLayout = (LinearLayout) toastMakeText.getView();
        ((TextView) linearLayout.getChildAt(0)).setPadding(8, 0, 0, 0);
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(C30335a.m122907a(this, 16.0f), C30335a.m122907a(this, 16.0f)));
        if (i11 == 0) {
            imageView.setImageDrawable(m122877b("com.tencent.plus.ic_success.png"));
        } else {
            imageView.setImageDrawable(m122877b("com.tencent.plus.ic_error.png"));
        }
        linearLayout.addView(imageView, 0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        toastMakeText.setView(linearLayout);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
    }

    /* renamed from: a */
    private View m122867a() {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
        ViewGroup.LayoutParams layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f115460a = relativeLayout;
        relativeLayout.setLayoutParams(layoutParams);
        this.f115460a.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        relativeLayout2.setLayoutParams(layoutParams3);
        this.f115460a.addView(relativeLayout2);
        C30337c c30337c = new C30337c(this);
        this.f115464e = c30337c;
        c30337c.setLayoutParams(layoutParams2);
        this.f115464e.setScaleType(ImageView.ScaleType.MATRIX);
        relativeLayout2.addView(this.f115464e);
        this.f115467h = new C30336b(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(layoutParams2);
        layoutParams4.addRule(14, -1);
        layoutParams4.addRule(15, -1);
        this.f115467h.setLayoutParams(layoutParams4);
        relativeLayout2.addView(this.f115467h);
        LinearLayout linearLayout = new LinearLayout(this);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, C30335a.m122907a(this, 80.0f));
        layoutParams5.addRule(14, -1);
        linearLayout.setLayoutParams(layoutParams5);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        this.f115460a.addView(linearLayout);
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(C30335a.m122907a(this, 24.0f), C30335a.m122907a(this, 24.0f)));
        imageView.setImageDrawable(m122877b("com.tencent.plus.logo.png"));
        linearLayout.addView(imageView);
        this.f115468i = new TextView(this);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(layoutParams3);
        layoutParams6.leftMargin = C30335a.m122907a(this, 7.0f);
        this.f115468i.setLayoutParams(layoutParams6);
        this.f115468i.setEllipsize(TextUtils.TruncateAt.END);
        this.f115468i.setSingleLine();
        this.f115468i.setTextColor(-1);
        this.f115468i.setTextSize(24.0f);
        this.f115468i.setVisibility(8);
        linearLayout.addView(this.f115468i);
        RelativeLayout relativeLayout3 = new RelativeLayout(this);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, C30335a.m122907a(this, 60.0f));
        layoutParams7.addRule(12, -1);
        layoutParams7.addRule(9, -1);
        relativeLayout3.setLayoutParams(layoutParams7);
        relativeLayout3.setBackgroundDrawable(m122877b("com.tencent.plus.bar.png"));
        int iM122907a = C30335a.m122907a(this, 10.0f);
        relativeLayout3.setPadding(iM122907a, iM122907a, iM122907a, 0);
        this.f115460a.addView(relativeLayout3);
        C30334a c30334a = new C30334a(this);
        int iM122907a2 = C30335a.m122907a(this, 14.0f);
        int iM122907a3 = C30335a.m122907a(this, 7.0f);
        this.f115466g = new Button(this);
        this.f115466g.setLayoutParams(new RelativeLayout.LayoutParams(C30335a.m122907a(this, 78.0f), C30335a.m122907a(this, 45.0f)));
        this.f115466g.setText(EditorForHtmlFragment.f41743O1);
        this.f115466g.setTextColor(-1);
        this.f115466g.setTextSize(18.0f);
        this.f115466g.setPadding(iM122907a2, iM122907a3, iM122907a2, iM122907a3);
        c30334a.m122903b(this.f115466g);
        relativeLayout3.addView(this.f115466g);
        this.f115465f = new Button(this);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(C30335a.m122907a(this, 78.0f), C30335a.m122907a(this, 45.0f));
        layoutParams8.addRule(11, -1);
        this.f115465f.setLayoutParams(layoutParams8);
        this.f115465f.setTextColor(-1);
        this.f115465f.setTextSize(18.0f);
        this.f115465f.setPadding(iM122907a2, iM122907a3, iM122907a2, iM122907a3);
        this.f115465f.setText("选取");
        c30334a.m122902a(this.f115465f);
        relativeLayout3.addView(this.f115465f);
        TextView textView = new TextView(this);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(layoutParams3);
        layoutParams9.addRule(13, -1);
        textView.setLayoutParams(layoutParams9);
        textView.setText("移动和缩放");
        textView.setPadding(0, C30335a.m122907a(this, 3.0f), 0, 0);
        textView.setTextSize(18.0f);
        textView.setTextColor(-1);
        relativeLayout3.addView(textView);
        this.f115469j = new ProgressBar(this);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(layoutParams3);
        layoutParams10.addRule(14, -1);
        layoutParams10.addRule(15, -1);
        this.f115469j.setLayoutParams(layoutParams10);
        this.f115469j.setVisibility(8);
        this.f115460a.addView(this.f115469j);
        return this.f115460a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m122884c(String str) {
        String strM122886d = m122886d(str);
        if ("".equals(strM122886d)) {
            return;
        }
        this.f115468i.setText(strM122886d);
        this.f115468i.setVisibility(0);
    }

    /* renamed from: a */
    private void m122870a(Bitmap bitmap) {
        new QQAvatarImp(this.f115461b).setAvator(bitmap, this.f115481v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m122873a(final String str, final int i11) {
        this.f115463d.post(new Runnable() { // from class: com.tencent.connect.avatar.ImageActivity.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ImageActivity.this.m122881b(str, i11);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m122869a(int i11, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.putExtra(Constants.KEY_ERROR_CODE, i11);
        intent.putExtra(Constants.KEY_ERROR_MSG, str2);
        intent.putExtra(Constants.KEY_ERROR_DETAIL, str3);
        intent.putExtra(Constants.KEY_RESPONSE, str);
        setResult(-1, intent);
    }

    /* renamed from: a */
    public void m122900a(String str, long j11) {
        m122874a(str, j11, this.f115461b.getAppId());
    }

    /* renamed from: a */
    public static void m122874a(String str, long j11, String str2) {
        HashMap map = new HashMap();
        map.put("strValue", str2);
        map.put("nValue", str);
        map.put("qver", Constants.SDK_VERSION);
        if (j11 != 0) {
            map.put("elt", String.valueOf(j11));
        }
        C30396h.m123085a().m123090a("https://cgi.qplus.com/report/report", map);
    }
}
