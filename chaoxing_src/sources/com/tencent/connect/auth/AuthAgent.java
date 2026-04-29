package com.tencent.connect.auth;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.PaintDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieSyncManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.lib_calculator.C7649b;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.C30317a;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.connect.p445a.C30318a;
import com.tencent.open.TDialog;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30422j;
import com.tencent.open.utils.C30423k;
import com.tencent.open.utils.C30424l;
import com.tencent.open.utils.C30425m;
import com.tencent.open.utils.C30426n;
import com.tencent.open.utils.HttpUtils;
import com.tencent.open.web.security.JniInterface;
import com.tencent.tauth.DefaultUiListener;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.net.URLDecoder;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p501d1.C32365n;
import tv.cjump.jni.DeviceUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AuthAgent extends BaseApi {
    public static final String KEY_FORCE_QR_LOGIN = "KEY_FORCE_QR_LOGIN";
    public static final String SECURE_LIB_ARM64_FILE_NAME = "libwbsafeedit_64";
    public static final String SECURE_LIB_ARM_FILE_NAME = "libwbsafeedit";
    public static String SECURE_LIB_FILE_NAME = "libwbsafeedit";
    public static String SECURE_LIB_NAME = null;
    public static final int SECURE_LIB_VERSION = 5;
    public static final String SECURE_LIB_X86_64_FILE_NAME = "libwbsafeedit_x86_64";
    public static final String SECURE_LIB_X86_FILE_NAME = "libwbsafeedit_x86";

    /* renamed from: a */
    private IUiListener f115378a;

    /* renamed from: d */
    private String f115379d;

    /* renamed from: e */
    private WeakReference<Activity> f115380e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.connect.auth.AuthAgent$a */
    public class C30321a extends DefaultUiListener {

        /* renamed from: a */
        IUiListener f115386a;

        public C30321a(IUiListener iUiListener) {
            this.f115386a = iUiListener;
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f115386a;
            if (iUiListener != null) {
                iUiListener.onCancel();
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            if (obj == null) {
                SLog.m123116e("openSDK_LOG.AuthAgent", "CheckLoginListener response data is null");
                return;
            }
            JSONObject jSONObject = (JSONObject) obj;
            try {
                int i11 = jSONObject.getInt(SpeechUtility.TAG_RESOURCE_RET);
                String string = i11 == 0 ? "success" : jSONObject.getString("msg");
                IUiListener iUiListener = this.f115386a;
                if (iUiListener != null) {
                    iUiListener.onComplete(new JSONObject().put(SpeechUtility.TAG_RESOURCE_RET, i11).put("msg", string));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                SLog.m123116e("openSDK_LOG.AuthAgent", "CheckLoginListener response data format error");
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            IUiListener iUiListener = this.f115386a;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.connect.auth.AuthAgent$b */
    public class C30322b extends DefaultUiListener {

        /* renamed from: a */
        WeakReference<IUiListener> f115388a;

        /* renamed from: c */
        private final String f115390c = "sendinstall";

        /* renamed from: d */
        private final String f115391d = "installwording";

        /* renamed from: e */
        private final String f115392e = "https://appsupport.qq.com/cgi-bin/qzapps/mapp_addapp.cgi";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.tencent.connect.auth.AuthAgent$b$a */
        public abstract class a implements View.OnClickListener {

            /* renamed from: d */
            Dialog f115402d;

            public a(Dialog dialog) {
                this.f115402d = dialog;
            }
        }

        /* renamed from: a */
        private void m122797a(String str, final IUiListener iUiListener, final Object obj) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo;
            if (AuthAgent.this.f115380e == null) {
                SLog.m123118i("openSDK_LOG.AuthAgent", "showFeedConfrimDialog mActivity null and return");
                return;
            }
            Activity activity = (Activity) AuthAgent.this.f115380e.get();
            if (activity == null) {
                SLog.m123118i("openSDK_LOG.AuthAgent", "showFeedConfrimDialog mActivity.get() null and return");
                return;
            }
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            PackageManager packageManager = activity.getPackageManager();
            try {
                packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e11) {
                SLog.m123116e("openSDK_LOG.AuthAgent", "showFeedConfrimDialog exception:" + e11.getStackTrace().toString());
                packageInfo = null;
            }
            Drawable drawableLoadIcon = packageInfo != null ? packageInfo.applicationInfo.loadIcon(packageManager) : null;
            View.OnClickListener onClickListener = new a(dialog) { // from class: com.tencent.connect.auth.AuthAgent.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    C30322b.this.m122798a();
                    Dialog dialog2 = this.f115402d;
                    if (dialog2 != null && dialog2.isShowing()) {
                        this.f115402d.dismiss();
                    }
                    IUiListener iUiListener2 = iUiListener;
                    if (iUiListener2 != null) {
                        iUiListener2.onComplete(obj);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            };
            View.OnClickListener onClickListener2 = new a(dialog) { // from class: com.tencent.connect.auth.AuthAgent.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    Dialog dialog2 = this.f115402d;
                    if (dialog2 != null && dialog2.isShowing()) {
                        this.f115402d.dismiss();
                    }
                    IUiListener iUiListener2 = iUiListener;
                    if (iUiListener2 != null) {
                        iUiListener2.onComplete(obj);
                    }
                    NBSActionInstrumentation.onClickEventExit();
                }
            };
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setAlpha(0);
            dialog.getWindow().setBackgroundDrawable(colorDrawable);
            dialog.setContentView(m122796a(activity, drawableLoadIcon, str, onClickListener, onClickListener2));
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tencent.connect.auth.AuthAgent.b.3
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    IUiListener iUiListener2 = iUiListener;
                    if (iUiListener2 != null) {
                        iUiListener2.onComplete(obj);
                    }
                }
            });
            if (activity.isFinishing()) {
                return;
            }
            dialog.show();
        }

        public C30322b(IUiListener iUiListener) {
            this.f115388a = new WeakReference<>(iUiListener);
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
            if (this.f115388a.get() != null) {
                this.f115388a.get().onCancel();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onComplete(Object obj) throws PackageManager.NameNotFoundException {
            boolean z11;
            String string;
            IUiListener iUiListener;
            if (obj != null) {
                JSONObject jSONObject = (JSONObject) obj;
                boolean zSaveSession = false;
                try {
                    z11 = jSONObject.getInt("sendinstall") == 1;
                } catch (JSONException unused) {
                    z11 = false;
                }
                try {
                    string = jSONObject.getString("installwording");
                } catch (JSONException unused2) {
                    SLog.m123124w("openSDK_LOG.AuthAgent", "FeedConfirmListener onComplete There is no value for sendinstall.");
                    string = "";
                    String strDecode = URLDecoder.decode(string);
                    SLog.m123118i("openSDK_LOG.AuthAgent", " WORDING = " + strDecode + "xx,showConfirmDialog=" + z11);
                    if (!z11) {
                    }
                    iUiListener = this.f115388a.get();
                    if (iUiListener != null) {
                    }
                }
                String strDecode2 = URLDecoder.decode(string);
                SLog.m123118i("openSDK_LOG.AuthAgent", " WORDING = " + strDecode2 + "xx,showConfirmDialog=" + z11);
                if (!z11 && !TextUtils.isEmpty(strDecode2)) {
                    m122797a(strDecode2, this.f115388a.get(), obj);
                    SLog.m123118i("openSDK_LOG.AuthAgent", " WORDING is not empty and return");
                    return;
                }
                iUiListener = this.f115388a.get();
                if (iUiListener != null) {
                    SLog.m123118i("openSDK_LOG.AuthAgent", " userListener is null");
                    return;
                }
                if (((BaseApi) AuthAgent.this).f115527c != null) {
                    zSaveSession = ((BaseApi) AuthAgent.this).f115527c.saveSession(jSONObject);
                    SLog.m123118i("openSDK_LOG.AuthAgent", " saveSession saveSuccess=" + zSaveSession);
                }
                if (zSaveSession) {
                    iUiListener.onComplete(obj);
                } else {
                    iUiListener.onError(new UiError(-6, Constants.MSG_PERSISTENCE_FAIL, null));
                }
            }
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            if (this.f115388a.get() != null) {
                this.f115388a.get().onError(uiError);
            }
        }

        /* renamed from: a */
        private Drawable m122795a(String str, Context context) throws IOException {
            InputStream inputStreamOpen;
            Bitmap bitmapDecodeStream;
            Drawable drawableCreateFromStream = null;
            try {
                inputStreamOpen = context.getApplicationContext().getAssets().open(str);
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            if (inputStreamOpen == null) {
                return null;
            }
            if (str.endsWith(".9.png")) {
                try {
                    bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
                } catch (OutOfMemoryError e12) {
                    e12.printStackTrace();
                    bitmapDecodeStream = null;
                }
                if (bitmapDecodeStream == null) {
                    return null;
                }
                byte[] ninePatchChunk = bitmapDecodeStream.getNinePatchChunk();
                NinePatch.isNinePatchChunk(ninePatchChunk);
                return new NinePatchDrawable(bitmapDecodeStream, ninePatchChunk, new Rect(), null);
            }
            drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, str);
            inputStreamOpen.close();
            return drawableCreateFromStream;
        }

        /* renamed from: a */
        private View m122796a(Context context, Drawable drawable, String str, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            float f11 = displayMetrics.density;
            RelativeLayout relativeLayout = new RelativeLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setId(1);
            int i11 = (int) (60.0f * f11);
            int i12 = (int) (f11 * 14.0f);
            int i13 = (int) (18.0f * f11);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i11, i11);
            layoutParams.addRule(9);
            layoutParams.setMargins(0, i13, (int) (6.0f * f11), i13);
            relativeLayout.addView(imageView, layoutParams);
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextSize(14.0f);
            textView.setGravity(3);
            textView.setIncludeFontPadding(false);
            textView.setPadding(0, 0, 0, 0);
            textView.setLines(2);
            textView.setId(5);
            textView.setMinWidth((int) (185.0f * f11));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(1, 1);
            layoutParams2.addRule(6, 1);
            float f12 = 5.0f * f11;
            layoutParams2.setMargins(0, 0, (int) f12, 0);
            relativeLayout.addView(textView, layoutParams2);
            View view = new View(context);
            view.setBackgroundColor(Color.rgb(214, 214, 214));
            view.setId(3);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, 2);
            layoutParams3.addRule(3, 1);
            layoutParams3.addRule(5, 1);
            layoutParams3.addRule(7, 5);
            int i14 = (int) (12.0f * f11);
            layoutParams3.setMargins(0, 0, 0, i14);
            relativeLayout.addView(view, layoutParams3);
            LinearLayout linearLayout = new LinearLayout(context);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5, 1);
            layoutParams4.addRule(7, 5);
            layoutParams4.addRule(3, 3);
            Button button = new Button(context);
            button.setText("跳过");
            button.setBackgroundDrawable(m122795a("buttonNegt.png", context));
            button.setTextColor(Color.rgb(36, 97, 131));
            button.setTextSize(20.0f);
            button.setOnClickListener(onClickListener2);
            button.setId(4);
            int i15 = (int) (45.0f * f11);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, i15);
            layoutParams5.rightMargin = i12;
            int i16 = (int) (4.0f * f11);
            layoutParams5.leftMargin = i16;
            layoutParams5.weight = 1.0f;
            linearLayout.addView(button, layoutParams5);
            Button button2 = new Button(context);
            button2.setText(C7649b.f24733I);
            button2.setTextSize(20.0f);
            button2.setTextColor(Color.rgb(255, 255, 255));
            button2.setBackgroundDrawable(m122795a("buttonPost.png", context));
            button2.setOnClickListener(onClickListener);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, i15);
            layoutParams6.weight = 1.0f;
            layoutParams6.rightMargin = i16;
            linearLayout.addView(button2, layoutParams6);
            relativeLayout.addView(linearLayout, layoutParams4);
            ViewGroup.LayoutParams layoutParams7 = new FrameLayout.LayoutParams((int) (279.0f * f11), (int) (f11 * 163.0f));
            relativeLayout.setPadding(i12, 0, i14, i14);
            relativeLayout.setLayoutParams(layoutParams7);
            relativeLayout.setBackgroundColor(Color.rgb(C32365n.f125065l, C32365n.f125067n, C32365n.f125065l));
            PaintDrawable paintDrawable = new PaintDrawable(Color.rgb(C32365n.f125065l, C32365n.f125067n, C32365n.f125065l));
            paintDrawable.setCornerRadius(f12);
            relativeLayout.setBackgroundDrawable(paintDrawable);
            return relativeLayout;
        }

        /* renamed from: a */
        public void m122798a() {
            Activity activity;
            Bundle bundleM122934b = AuthAgent.this.m122934b();
            if (AuthAgent.this.f115380e == null || (activity = (Activity) AuthAgent.this.f115380e.get()) == null) {
                return;
            }
            HttpUtils.requestAsync(((BaseApi) AuthAgent.this).f115527c, activity, "https://appsupport.qq.com/cgi-bin/qzapps/mapp_addapp.cgi", bundleM122934b, "POST", null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.connect.auth.AuthAgent$c */
    public class C30323c extends DefaultUiListener {

        /* renamed from: b */
        private final IUiListener f115405b;

        /* renamed from: c */
        private final boolean f115406c;

        /* renamed from: d */
        private final Context f115407d;

        public C30323c(Context context, IUiListener iUiListener, boolean z11, boolean z12) {
            this.f115407d = context;
            this.f115405b = iUiListener;
            this.f115406c = z11;
            SLog.m123114d("openSDK_LOG.AuthAgent", "OpenUi, TokenListener()");
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onCancel() {
            SLog.m123114d("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onCancel");
            this.f115405b.onCancel();
            SLog.release();
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onComplete(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            SLog.m123114d("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onComplete");
            JSONObject jSONObject = (JSONObject) obj;
            try {
                String string = jSONObject.getString("access_token");
                String string2 = jSONObject.getString("expires_in");
                String string3 = jSONObject.getString("openid");
                if (string != null && ((BaseApi) AuthAgent.this).f115527c != null && string3 != null) {
                    ((BaseApi) AuthAgent.this).f115527c.setAccessToken(string, string2);
                    ((BaseApi) AuthAgent.this).f115527c.setOpenId(string3);
                    C30318a.m122769d(this.f115407d, ((BaseApi) AuthAgent.this).f115527c);
                }
                String string4 = jSONObject.getString("pf");
                if (string4 != null) {
                    try {
                        this.f115407d.getSharedPreferences(Constants.PREFERENCE_PF, 0).edit().putString("pf", string4).commit();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        SLog.m123117e("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onComplete error", e11);
                    }
                }
                if (this.f115406c) {
                    CookieSyncManager.getInstance().sync();
                }
            } catch (JSONException e12) {
                e12.printStackTrace();
                SLog.m123117e("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onComplete error", e12);
            }
            this.f115405b.onComplete(jSONObject);
            AuthAgent.this.releaseResource();
            SLog.release();
        }

        @Override // com.tencent.tauth.DefaultUiListener, com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            SLog.m123114d("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onError");
            this.f115405b.onError(uiError);
            SLog.release();
        }
    }

    @Override // com.tencent.connect.common.BaseApi
    public void releaseResource() {
        this.f115378a = null;
    }

    static {
        SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
        String str = Build.CPU_ABI;
        if (str == null || str.equals("")) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_ARM_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            SLog.m123118i("openSDK_LOG.AuthAgent", "is arm(default) architecture");
            return;
        }
        if (str.equalsIgnoreCase("arm64-v8a")) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_ARM64_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            SLog.m123118i("openSDK_LOG.AuthAgent", "is arm64-v8a architecture");
            return;
        }
        if (str.equalsIgnoreCase(DeviceUtils.ABI_X86)) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_X86_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            SLog.m123118i("openSDK_LOG.AuthAgent", "is x86 architecture");
            return;
        }
        if (str.equalsIgnoreCase("x86_64")) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_X86_64_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            SLog.m123118i("openSDK_LOG.AuthAgent", "is x86_64 architecture");
            return;
        }
        SECURE_LIB_FILE_NAME = SECURE_LIB_ARM_FILE_NAME;
        SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
        SLog.m123118i("openSDK_LOG.AuthAgent", "is arm(default) architecture");
    }

    /* renamed from: b */
    private String m122781b(Map<String, Object> map) {
        if (map == null) {
            return "";
        }
        Object obj = map.get(Constants.KEY_ADD_LOGIN_ACCOUNT);
        return obj instanceof String ? ((String) obj).trim() : "";
    }

    public int doLogin(Activity activity, String str, IUiListener iUiListener, boolean z11, Fragment fragment, boolean z12, Map<String, Object> map) {
        if (C30317a.m122763a("openSDK_LOG.AuthAgent", iUiListener)) {
            return -1;
        }
        this.f115379d = str;
        this.f115380e = new WeakReference<>(activity);
        this.f115378a = iUiListener;
        Object[] objArr = new Object[2];
        Intent intent = activity.getIntent();
        boolean z13 = intent != null && intent.getBooleanExtra(KEY_FORCE_QR_LOGIN, false);
        boolean zM123234b = C30422j.m123224a(activity, this.f115527c.getAppId()).m123234b("C_LoginWeb");
        SLog.m123118i("openSDK_LOG.AuthAgent", "doLogin needForceQrLogin=" + z13 + ", toWebLogin=" + zM123234b);
        if (!z13 && !zM123234b && m122778a(activity, fragment, map, z11, objArr)) {
            SLog.m123118i("openSDK_LOG.AuthAgent", "OpenUi, showUi, return Constants.UI_ACTIVITY");
            C30393e.m123074a().m123077a(this.f115527c.getOpenId(), this.f115527c.getAppId(), "2", "1", "5", (String) objArr[0], "0", "0");
            return ((Integer) objArr[1]).intValue();
        }
        C30393e.m123074a().m123077a(this.f115527c.getOpenId(), this.f115527c.getAppId(), "2", "1", "5", "1", "0", "0");
        SLog.m123124w("openSDK_LOG.AuthAgent", "doLogin startActivity fail show dialog.");
        C30322b c30322b = new C30322b(this.f115378a);
        this.f115378a = c30322b;
        return m122773a(z11, c30322b, z12, map);
    }

    public AuthAgent(QQToken qQToken) {
        super(qQToken);
    }

    /* renamed from: a */
    public int m122792a(Activity activity, String str, IUiListener iUiListener, boolean z11, Fragment fragment, boolean z12) {
        return doLogin(activity, str, iUiListener, z11, fragment, z12, null);
    }

    /* renamed from: a */
    private int m122773a(boolean z11, IUiListener iUiListener, boolean z12, Map<String, Object> map) {
        CookieSyncManager.createInstance(C30420h.m123213a());
        Bundle bundleM122924a = m122924a();
        if (z11) {
            bundleM122924a.putString("isadd", "1");
        }
        bundleM122924a.putString(Constants.PARAM_SCOPE, this.f115379d);
        bundleM122924a.putString(Constants.PARAM_CLIENT_ID, this.f115527c.getAppId());
        if (BaseApi.isOEM) {
            bundleM122924a.putString("pf", "desktop_m_qq-" + BaseApi.installChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + "android" + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + BaseApi.registerChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + BaseApi.businessId);
        } else {
            bundleM122924a.putString("pf", Constants.DEFAULT_PF);
        }
        String str = (System.currentTimeMillis() / 1000) + "";
        bundleM122924a.putString("sign", C30424l.m123250b(C30420h.m123213a(), str));
        bundleM122924a.putString("time", str);
        bundleM122924a.putString("display", "mobile");
        bundleM122924a.putString("response_type", "token");
        bundleM122924a.putString("redirect_uri", "auth://tauth.qq.com/");
        bundleM122924a.putString("cancel_display", "1");
        bundleM122924a.putString("switch", "1");
        bundleM122924a.putString("compat_v", "1");
        if (z12) {
            bundleM122924a.putString("style", "qr");
        }
        String strM122781b = m122781b(map);
        SLog.m123118i("openSDK_LOG.AuthAgent", "OpenUI, showDialog addLoginAccount: " + strM122781b);
        if (strM122781b != null && !strM122781b.isEmpty()) {
            bundleM122924a.putString("uin", strM122781b);
        }
        boolean zM122779a = m122779a(map);
        bundleM122924a.putString("show_download_ui", Boolean.toString(zM122779a));
        SLog.m123118i("openSDK_LOG.AuthAgent", "OpenUi, showDialog -- start, isShowDownloadUi=" + zM122779a);
        final String str2 = C30423k.m123235a().m123236a(C30420h.m123213a(), "https://openmobile.qq.com/oauth2.0/m_authorize?") + HttpUtils.encodeUrl(bundleM122924a);
        final C30323c c30323c = new C30323c(C30420h.m123213a(), iUiListener, true, false);
        SLog.m123114d("openSDK_LOG.AuthAgent", "OpenUi, showDialog TDialog");
        C30425m.m123265b(new Runnable() { // from class: com.tencent.connect.auth.AuthAgent.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                C30424l.m123248a(AuthAgent.SECURE_LIB_FILE_NAME, AuthAgent.SECURE_LIB_NAME, 5);
                JniInterface.loadSo();
                if (AuthAgent.this.f115380e == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                final Activity activity = (Activity) AuthAgent.this.f115380e.get();
                if (activity != null) {
                    activity.runOnUiThread(new Runnable() { // from class: com.tencent.connect.auth.AuthAgent.1.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (JniInterface.isJniOk) {
                                Activity activity2 = activity;
                                RunnableC303201 runnableC303201 = RunnableC303201.this;
                                DialogC30325a dialogC30325a = new DialogC30325a(activity2, "action_login", str2, c30323c, ((BaseApi) AuthAgent.this).f115527c);
                                if (!activity.isFinishing()) {
                                    dialogC30325a.show();
                                }
                            } else {
                                SLog.m123124w("openSDK_LOG.AuthAgent", "OpenUi, secure so load failed, goto download QQ.");
                                Activity activity3 = activity;
                                String strM122925a = AuthAgent.this.m122925a("");
                                RunnableC303201 runnableC3032012 = RunnableC303201.this;
                                TDialog tDialog = new TDialog(activity3, "", strM122925a, c30323c, ((BaseApi) AuthAgent.this).f115527c);
                                if (!activity.isFinishing()) {
                                    tDialog.show();
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        SLog.m123118i("openSDK_LOG.AuthAgent", "OpenUi, showDialog -- end");
        return 2;
    }

    /* renamed from: b */
    private void m122782b(Bundle bundle, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (!bundle.containsKey(entry.getKey())) {
                    if (value instanceof String) {
                        bundle.putString(entry.getKey(), C30426n.m123320k((String) value));
                    } else if (value instanceof Boolean) {
                        bundle.putBoolean(entry.getKey(), ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        bundle.putInt(entry.getKey(), ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        bundle.putString(entry.getKey(), (String) value);
                    }
                }
            }
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.AuthAgent", "putOutMap", e11);
        }
    }

    /* renamed from: b */
    public void m122794b(IUiListener iUiListener) {
        Bundle bundleM122924a = m122924a();
        bundleM122924a.putString("reqType", "checkLogin");
        HttpUtils.requestAsync(this.f115527c, C30420h.m123213a(), "https://openmobile.qq.com/v3/user/get_info", bundleM122924a, "GET", new BaseApi.TempRequestListener(new C30321a(iUiListener)));
    }

    /* renamed from: a */
    private boolean m122779a(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            Object obj = map.get(Constants.KEY_ENABLE_SHOW_DOWNLOAD_URL);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return true;
    }

    /* renamed from: a */
    private boolean m122778a(Activity activity, Fragment fragment, Map<String, Object> map, boolean z11, Object[] objArr) {
        SLog.m123118i("openSDK_LOG.AuthAgent", "startActionActivity() -- start");
        Intent intentM122935c = m122935c();
        if (intentM122935c != null) {
            Bundle bundleM122924a = m122924a();
            if (z11) {
                bundleM122924a.putString("isadd", "1");
            }
            bundleM122924a.putString(Constants.PARAM_SCOPE, this.f115379d);
            bundleM122924a.putString(Constants.PARAM_CLIENT_ID, this.f115527c.getAppId());
            if (BaseApi.isOEM) {
                bundleM122924a.putString("pf", "desktop_m_qq-" + BaseApi.installChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + "android" + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + BaseApi.registerChannel + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + BaseApi.businessId);
            } else {
                bundleM122924a.putString("pf", Constants.DEFAULT_PF);
            }
            bundleM122924a.putString("need_pay", "1");
            m122777a(bundleM122924a, map);
            bundleM122924a.putString(Constants.KEY_APP_NAME, C30424l.m123242a(C30420h.m123213a()));
            intentM122935c.putExtra(Constants.KEY_ACTION, "action_login");
            intentM122935c.putExtra(Constants.KEY_PARAMS, bundleM122924a);
            intentM122935c.putExtra("appid", this.f115527c.getAppId());
            bundleM122924a.putString(Constants.KEY_PPSTS, C30424l.m123241a(activity, m122775a(bundleM122924a)));
            try {
                this.f115378a = new C30322b(this.f115378a);
                UIListenerManager.getInstance().setListenerWithRequestcode(11101, this.f115378a);
                if (fragment != null) {
                    SLog.m123114d("openSDK_LOG.AuthAgent", "startAssitActivity fragment");
                    m122930a(fragment, intentM122935c, 11101, map);
                } else {
                    SLog.m123114d("openSDK_LOG.AuthAgent", "startAssitActivity activity");
                    m122928a(activity, intentM122935c, 11101, map);
                }
                SLog.m123118i("openSDK_LOG.AuthAgent", "startActionActivity() -- end, found activity for loginIntent");
                C30393e.m123074a().m123075a(0, "LOGIN_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), "", Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "");
                objArr[0] = "0";
                objArr[1] = 1;
                return true;
            } catch (Exception e11) {
                SLog.m123117e("openSDK_LOG.AuthAgent", "startActionActivity() exception", e11);
            }
        }
        C30393e.m123074a().m123075a(1, "LOGIN_CHECK_SDK", Constants.DEFAULT_UIN, this.f115527c.getAppId(), "", Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "startActionActivity fail");
        SLog.m123118i("openSDK_LOG.AuthAgent", "startActionActivity() -- end, no target activity for loginIntent");
        return false;
    }

    /* renamed from: a */
    private void m122777a(Bundle bundle, Map<String, Object> map) {
        m122782b(bundle, map);
        String strM122781b = m122781b(map);
        if (strM122781b == null || strM122781b.isEmpty()) {
            return;
        }
        bundle.putString(Constants.KEY_ADD_LOGIN_ACCOUNT, strM122781b);
    }

    /* renamed from: a */
    private String m122775a(Bundle bundle) {
        String string = bundle.getString("status_os");
        String string2 = bundle.getString("status_machine");
        String string3 = bundle.getString("status_version");
        String string4 = bundle.getString(SocializeProtocolConstants.PROTOCOL_KEY_VERSION);
        String string5 = bundle.getString(Constants.PARAM_CLIENT_ID);
        String string6 = bundle.getString("need_pay");
        String string7 = bundle.getString("pf");
        SLog.m123114d("openSDK_LOG.AuthAgent", "os=" + string + ", machine=" + string2 + ", version=" + string3 + ", sdkv=" + string4 + ", appId=" + string5 + ", needPay=" + string6 + ", pf=" + string7);
        StringBuilder sb2 = new StringBuilder();
        if (string == null) {
            string = "";
        }
        sb2.append(string);
        if (string2 == null) {
            string2 = "";
        }
        sb2.append(string2);
        if (string3 == null) {
            string3 = "";
        }
        sb2.append(string3);
        if (string4 == null) {
            string4 = "";
        }
        sb2.append(string4);
        if (string5 == null) {
            string5 = "";
        }
        sb2.append(string5);
        if (string6 == null) {
            string6 = "";
        }
        sb2.append(string6);
        if (string7 == null) {
            string7 = "";
        }
        sb2.append(string7);
        return sb2.toString();
    }

    /* renamed from: a */
    public void m122793a(IUiListener iUiListener) throws NoSuchAlgorithmException {
        String strM123312g;
        SLog.m123118i("openSDK_LOG.AuthAgent", "reportDAU() -- start");
        String accessToken = this.f115527c.getAccessToken();
        String openId = this.f115527c.getOpenId();
        String appId = this.f115527c.getAppId();
        if (!TextUtils.isEmpty(accessToken) && !TextUtils.isEmpty(openId) && !TextUtils.isEmpty(appId)) {
            strM123312g = C30426n.m123312g("tencent&sdk&qazxc***14969%%" + accessToken + appId + openId + "qzone3.4");
        } else {
            strM123312g = "";
        }
        if (TextUtils.isEmpty(strM123312g)) {
            SLog.m123116e("openSDK_LOG.AuthAgent", "reportDAU -- encrytoken is null");
            return;
        }
        Bundle bundleM122924a = m122924a();
        bundleM122924a.putString("encrytoken", strM123312g);
        HttpUtils.requestAsync(this.f115527c, C30420h.m123213a(), "https://openmobile.qq.com/user/user_login_statis", bundleM122924a, "POST", null);
        SLog.m123118i("openSDK_LOG.AuthAgent", "reportDAU() -- end");
    }
}
