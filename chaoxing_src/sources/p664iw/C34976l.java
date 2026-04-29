package p664iw;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import bi.C2983h;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.InterfaceC26090f;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.io.File;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p20.C38875b;
import p20.C38876c;
import p636hw.C33700b;
import p878q9.C39258a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iw.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C34976l extends C34965a {

    /* renamed from: p */
    public static final String f132345p = "file";

    /* renamed from: q */
    public static final String f132346q = "image";

    /* renamed from: r */
    public static final String f132347r = "image_file";

    /* renamed from: h */
    public final String f132348h = "image/*";

    /* renamed from: i */
    public final String f132349i = "video/*";

    /* renamed from: j */
    public final String f132350j = "audio/*";

    /* renamed from: k */
    public Activity f132351k;

    /* renamed from: l */
    public ViewGroup f132352l;

    /* renamed from: m */
    public int f132353m;

    /* renamed from: n */
    public int f132354n;

    /* renamed from: o */
    public WebChromeClient.CustomViewCallback f132355o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.l$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f132356a;

        public a(final JsResult val$result) {
            this.f132356a = val$result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f132356a.confirm();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.l$b */
    public class b implements ValueCallback<Uri> {

        /* renamed from: a */
        public final /* synthetic */ ValueCallback f132358a;

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(Uri value) {
            try {
                Uri[] uriArr = new Uri[0];
                if (value != null) {
                    uriArr = new Uri[]{value};
                }
                this.f132358a.onReceiveValue(uriArr);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public b(final ValueCallback val$filePathCallback) {
            this.f132358a = val$filePathCallback;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.l$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f132360a;

        public c(final JsResult val$result) {
            this.f132360a = val$result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f132360a.cancel();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.l$d */
    public class d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f132362a;

        public d(final JsResult val$result) {
            this.f132362a = val$result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f132362a.confirm();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.l$e */
    public class e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f132364a;

        public e(final JsResult val$result) {
            this.f132364a = val$result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f132364a.confirm();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.l$f */
    public class f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f132366a;

        public f(final JsResult val$result) {
            this.f132366a = val$result;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f132366a.cancel();
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
        callback.invoke(origin, true, false);
        super.onGeolocationPermissionsShowPrompt(origin, callback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView view, String url, String message, final JsResult result) {
        try {
            JSONObject jSONObject = new JSONObject(message);
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("btnOk");
            String strOptString3 = jSONObject.optString("btnCancel");
            if (C26117w.m106865q(strOptString2)) {
                strOptString2 = this.f132351k.getString(C25727R.string.ok_button);
            }
            if (C26117w.m106865q(strOptString3)) {
                strOptString3 = this.f132351k.getString(C25727R.string.cancel);
            }
            CustomerDialog customerDialog = new CustomerDialog(this.f132351k);
            customerDialog.m24858C(strOptString).m24869N(strOptString2, new d(result)).m24864I(strOptString3, new c(result)).show();
            customerDialog.setCanceledOnTouchOutside(false);
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            Activity parent = this.f132351k.getParent();
            if (parent == null) {
                parent = this.f132351k;
            }
            CustomerDialog customerDialog2 = new CustomerDialog(parent);
            customerDialog2.m24858C(message);
            customerDialog2.m24867L(R.string.ok, new e(result));
            customerDialog2.m24862G(R.string.no, new f(result));
            customerDialog2.setCancelable(false);
            customerDialog2.show();
            return true;
        }
    }

    @Override // android.webkit.WebChromeClient
    @TargetApi(21)
    public boolean onShowFileChooser(WebView webView, final ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        try {
            m138893H(new b(filePathCallback), fileChooserParams.getAcceptTypes()[0]);
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.l$g */
    public static class g extends FrameLayout {
        public g(Context ctx) {
            super(ctx);
            setBackgroundColor(ctx.getResources().getColor(R.color.black));
        }
    }

    /* renamed from: A */
    public void m138886A() {
        Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("audio/*");
        Intent intentM138905x = m138905x(m138906y());
        intentM138905x.putExtra("android.intent.extra.INTENT", intent);
        this.f132351k.startActivityForResult(intentM138905x, 12);
    }

    /* renamed from: B */
    public void m138887B() {
        if (ContextCompat.checkSelfPermission(this.f132351k, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f132351k, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f132351k, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        File file = new File(C39258a.m159705g(this.f132351k, "image", new String[0]).getDirectory(), System.currentTimeMillis() + C19747o.f72588d);
        this.f132326c = file.getAbsolutePath();
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this.f132351k, C0112b.m560a() + ".appFileProvider", file);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        this.f132351k.startActivityForResult(intent, 12);
    }

    /* renamed from: C */
    public void m138888C() {
        this.f132351k.startActivityForResult(m138902u(), 12);
    }

    /* renamed from: D */
    public void m138889D() {
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("video/*");
        Intent intentM138905x = m138905x(m138903v());
        intentM138905x.putExtra("android.intent.extra.INTENT", intent);
        this.f132351k.startActivityForResult(intentM138905x, 12);
    }

    /* renamed from: E */
    public void m138890E() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        this.f132351k.startActivityForResult(intent, 12);
    }

    /* renamed from: F */
    public void m138891F() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent intentM138905x = m138905x(m138904w(), m138903v(), m138906y());
        intentM138905x.putExtra("android.intent.extra.INTENT", intent);
        this.f132351k.startActivityForResult(intentM138905x, 12);
    }

    /* renamed from: G */
    public void m138892G(ValueCallback<Uri> uploadMsg) {
        m138893H(uploadMsg, "");
    }

    /* renamed from: H */
    public void m138893H(ValueCallback<Uri> uploadMsg, String acceptType) {
        if (this.f132327d != null) {
            return;
        }
        this.f132327d = uploadMsg;
        this.f132326c = null;
        m138900s(acceptType);
    }

    /* renamed from: J */
    public final void m138895J() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        Intent intentM138905x = m138905x(m138904w());
        intentM138905x.putExtra("android.intent.extra.INTENT", intent);
        this.f132351k.startActivityForResult(intentM138905x, 12);
    }

    /* renamed from: K */
    public final void m138896K(final PermissionRequest request) {
        new C38876c((FragmentActivity) this.f132351k).m158743q("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: iw.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C34976l.m138885q(this.f132333a, request, (Boolean) obj);
            }
        });
    }

    /* renamed from: L */
    public final void m138897L(final PermissionRequest request) {
        new C38876c((FragmentActivity) this.f132351k).m158745s("android.permission.CAMERA", "android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: iw.j
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C34976l.m138878j(this.f132341a, request, (C38875b) obj);
            }
        });
    }

    /* renamed from: M */
    public final void m138898M(final PermissionRequest request) {
        new C38876c((FragmentActivity) this.f132351k).m158743q("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: iw.k
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C34976l.m138882n(this.f132343a, request, (Boolean) obj);
            }
        });
    }

    @Override // android.webkit.WebChromeClient
    @Nullable
    public Bitmap getDefaultVideoPoster() {
        try {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        } catch (Exception unused) {
            return super.getDefaultVideoPoster();
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        if (this.f132352l == null) {
            return;
        }
        AbstractC34985u abstractC34985u = this.f132329f;
        if (abstractC34985u != null && abstractC34985u.mo138929a() != null) {
            this.f132329f.mo138929a().setVisibility(0);
        }
        FrameLayout frameLayout = (FrameLayout) this.f132351k.getWindow().getDecorView();
        this.f132352l.removeAllViews();
        frameLayout.setBackgroundColor(0);
        frameLayout.removeView(this.f132352l);
        this.f132352l = null;
        this.f132351k.getWindow().getDecorView().setSystemUiVisibility(this.f132353m);
        this.f132351k.setRequestedOrientation(this.f132354n);
        this.f132355o = null;
        InterfaceC26090f interfaceC26090f = this.f132330g;
        if (interfaceC26090f != null) {
            interfaceC26090f.mo67645b();
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView view, String url, String message, final JsResult result) {
        Activity parent = this.f132351k.getParent();
        if (parent == null) {
            parent = this.f132351k;
        }
        CustomerDialog customerDialog = new CustomerDialog(parent);
        customerDialog.m24858C(message);
        customerDialog.m24867L(R.string.ok, new a(result));
        customerDialog.setCancelable(false);
        customerDialog.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        if (this.f132352l != null) {
            WebChromeClient.CustomViewCallback customViewCallback = this.f132355o;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
                return;
            } else {
                onHideCustomView();
                return;
            }
        }
        InterfaceC26090f interfaceC26090f = this.f132330g;
        if (interfaceC26090f != null) {
            interfaceC26090f.mo67644a(view);
        }
        this.f132352l = new g(view.getContext());
        this.f132353m = this.f132351k.getWindow().getDecorView().getSystemUiVisibility();
        this.f132354n = this.f132351k.getRequestedOrientation();
        this.f132355o = callback;
        AbstractC34985u abstractC34985u = this.f132329f;
        if (abstractC34985u != null && abstractC34985u.mo138929a() != null) {
            this.f132329f.mo138929a().setVisibility(8);
        }
        FrameLayout frameLayout = (FrameLayout) this.f132351k.getWindow().getDecorView();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        if (C2983h.m4438g(this.f132351k)) {
            layoutParams2.leftMargin = C2983h.m4433b(this.f132351k);
        }
        this.f132352l.addView(view, layoutParams2);
        this.f132352l.setBackgroundColor(-16777216);
        frameLayout.addView(this.f132352l, layoutParams);
        this.f132351k.getWindow().getDecorView().setSystemUiVisibility(MyAndFriendsSubDataFragment.f78747H1);
        this.f132351k.setRequestedOrientation(0);
    }

    /* renamed from: r */
    public final void m138899r() {
        ValueCallback<Uri> valueCallback = this.f132327d;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.f132327d = null;
        }
    }

    /* renamed from: t */
    public final void m138901t() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        Intent intentM138905x = m138905x(new Intent[0]);
        intentM138905x.putExtra("android.intent.extra.INTENT", intent);
        this.f132351k.startActivityForResult(intentM138905x, 12);
    }

    /* renamed from: u */
    public final Intent m138902u() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        Intent intentM138905x = m138905x(m138904w());
        intentM138905x.putExtra("android.intent.extra.INTENT", intent);
        return intentM138905x;
    }

    /* renamed from: v */
    public final Intent m138903v() {
        return new Intent("android.media.action.VIDEO_CAPTURE");
    }

    /* renamed from: w */
    public final Intent m138904w() {
        if (ContextCompat.checkSelfPermission(this.f132351k, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f132351k, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f132351k, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return null;
        }
        File file = new File(C39258a.m159705g(this.f132351k, "image", new String[0]).getDirectory(), System.currentTimeMillis() + C19747o.f72588d);
        this.f132326c = file.getAbsolutePath();
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this.f132351k, C0112b.m560a() + ".appFileProvider", file);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        return intent;
    }

    /* renamed from: x */
    public final Intent m138905x(Intent... intents) {
        Intent intent = new Intent("android.intent.action.CHOOSER");
        intent.putExtra("android.intent.extra.INITIAL_INTENTS", intents);
        intent.putExtra("android.intent.extra.TITLE", "File Chooser");
        return intent;
    }

    /* renamed from: y */
    public final Intent m138906y() {
        return new Intent("android.provider.MediaStore.RECORD_SOUND");
    }

    /* renamed from: z */
    public void m138907z() {
        WebChromeClient.CustomViewCallback customViewCallback = this.f132355o;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }

    public C34976l(Activity activity) {
        this.f132351k = activity;
    }

    /* renamed from: i */
    public static /* synthetic */ void m138877i(C34976l c34976l, Boolean bool) {
        c34976l.getClass();
        if (bool.booleanValue()) {
            c34976l.m138888C();
            return;
        }
        Activity activity = c34976l.f132351k;
        C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_file_chooser)).m23623s();
        c34976l.m138899r();
    }

    /* renamed from: j */
    public static /* synthetic */ void m138878j(C34976l c34976l, PermissionRequest permissionRequest, C38875b c38875b) {
        c34976l.getClass();
        if (c38875b.f141759b) {
            permissionRequest.grant(permissionRequest.getResources());
        } else {
            Activity activity = c34976l.f132351k;
            C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_get_permission_fail_tip)).m23623s();
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m138879k(C34976l c34976l, Boolean bool) {
        c34976l.getClass();
        if (bool.booleanValue()) {
            c34976l.m138895J();
            return;
        }
        Activity activity = c34976l.f132351k;
        C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_file_chooser)).m23623s();
        c34976l.m138899r();
    }

    /* renamed from: l */
    public static /* synthetic */ void m138880l(C34976l c34976l, C38875b c38875b) {
        c34976l.getClass();
        if (c38875b.f141759b) {
            c34976l.m138886A();
            return;
        }
        Activity activity = c34976l.f132351k;
        C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
        c34976l.m138899r();
    }

    /* renamed from: m */
    public static /* synthetic */ void m138881m(C34976l c34976l, Boolean bool) {
        c34976l.getClass();
        if (bool.booleanValue()) {
            c34976l.m138891F();
            return;
        }
        Activity activity = c34976l.f132351k;
        C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_file_chooser2)).m23623s();
        c34976l.m138899r();
    }

    /* renamed from: n */
    public static /* synthetic */ void m138882n(C34976l c34976l, PermissionRequest permissionRequest, Boolean bool) {
        c34976l.getClass();
        if (bool.booleanValue()) {
            permissionRequest.grant(permissionRequest.getResources());
        } else {
            Activity activity = c34976l.f132351k;
            C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_camera)).m23623s();
        }
    }

    /* renamed from: o */
    public static /* synthetic */ void m138883o(C34976l c34976l, Boolean bool) {
        c34976l.getClass();
        if (bool.booleanValue()) {
            c34976l.m138888C();
            return;
        }
        Activity activity = c34976l.f132351k;
        C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_file_chooser)).m23623s();
        c34976l.m138899r();
    }

    /* renamed from: p */
    public static /* synthetic */ void m138884p(C34976l c34976l, C38875b c38875b) {
        c34976l.getClass();
        if (c38875b.f141759b) {
            c34976l.m138889D();
            return;
        }
        Activity activity = c34976l.f132351k;
        C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_camera)).m23623s();
        c34976l.m138899r();
    }

    /* renamed from: q */
    public static /* synthetic */ void m138885q(C34976l c34976l, PermissionRequest permissionRequest, Boolean bool) {
        c34976l.getClass();
        if (bool.booleanValue()) {
            permissionRequest.grant(permissionRequest.getResources());
        } else {
            Activity activity = c34976l.f132351k;
            C6518a.m23606k(activity, activity.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
        }
    }

    /* renamed from: I */
    public void m138894I(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        m138893H(uploadMsg, acceptType);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest request) {
        String[] resources = request.getResources();
        if (C33960f.m137138n(resources)) {
            List listAsList = Arrays.asList(resources);
            if (listAsList.contains("android.webkit.resource.VIDEO_CAPTURE") && listAsList.contains("android.webkit.resource.AUDIO_CAPTURE")) {
                m138897L(request);
            } else if (listAsList.contains("android.webkit.resource.VIDEO_CAPTURE")) {
                m138898M(request);
            } else if (listAsList.contains("android.webkit.resource.AUDIO_CAPTURE")) {
                m138896K(request);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest request) {
        super.onPermissionRequestCanceled(request);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView view, int newProgress) {
        if (C33700b.m136435a().m136436b() != null) {
            C33700b.m136435a().m136436b().mo136434b(view, newProgress);
        }
        super.onProgressChanged(view, newProgress);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView view, String webTitle) {
        C6335d.m22919d().mo22952m("web title: " + webTitle);
        if (webTitle != null) {
            try {
                String url = view.getUrl();
                if (!webTitle.equals(url)) {
                    if (webTitle.equals(url.substring(new URL(url).getProtocol().length() + 3))) {
                        webTitle = "";
                    }
                } else {
                    webTitle = "";
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        super.onReceivedTitle(view, webTitle);
        if (this.f132328e != null && C33960f.m137129e(this.f132324a) && !C33960f.m137129e(webTitle)) {
            this.f132328e.onReceivedTitle(view, webTitle);
        }
    }

    /* renamed from: s */
    public final void m138900s(String mimeType) {
        if (C26117w.m106867s(mimeType) && C26117w.m106867s(this.f132325b)) {
            m138890E();
            return;
        }
        if (!C26117w.m106867s(this.f132325b)) {
            if (this.f132325b.equals("image")) {
                new C38876c((FragmentActivity) this.f132351k).m158743q("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: iw.d
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C34976l.m138883o(this.f132335a, (Boolean) obj);
                    }
                });
                return;
            }
            if (this.f132325b.equals("image_file")) {
                new C38876c((FragmentActivity) this.f132351k).m158743q("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: iw.e
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C34976l.m138879k(this.f132336a, (Boolean) obj);
                    }
                });
                return;
            } else if (this.f132325b.equals("file")) {
                m138901t();
                return;
            } else {
                new C38876c((FragmentActivity) this.f132351k).m158743q("android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: iw.f
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C34976l.m138881m(this.f132337a, (Boolean) obj);
                    }
                });
                return;
            }
        }
        if (C26117w.m106867s(this.f132325b) && !C26117w.m106867s(mimeType)) {
            if (C26117w.m106852d("image/*", mimeType)) {
                new C38876c((FragmentActivity) this.f132351k).m158743q("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: iw.g
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C34976l.m138877i(this.f132338a, (Boolean) obj);
                    }
                });
                return;
            }
            if (C26117w.m106852d("video/*", mimeType)) {
                new C38876c((FragmentActivity) this.f132351k).m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: iw.h
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C34976l.m138884p(this.f132339a, (C38875b) obj);
                    }
                });
            } else if (C26117w.m106852d("audio/*", mimeType)) {
                new C38876c((FragmentActivity) this.f132351k).m158744r("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: iw.i
                    @Override // r40.InterfaceC39432g
                    public final void accept(Object obj) {
                        C34976l.m138880l(this.f132340a, (C38875b) obj);
                    }
                });
            } else {
                m138890E();
            }
        }
    }
}
