package com.chaoxing.mobile.resource.p246ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bw.C3029b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1135yv.C41774a;
import p1135yv.C41783j;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PublishResourceActivity extends BaseActivity {

    /* renamed from: n */
    public static final int f78951n = 65441;

    /* renamed from: o */
    public static final int f78952o = 65442;

    /* renamed from: p */
    public static final int f78953p = 65443;

    /* renamed from: q */
    public static final int f78954q = 65281;

    /* renamed from: r */
    public static final int f78955r = 1024;

    /* renamed from: s */
    public static final int f78956s = 180;

    /* renamed from: a */
    public View f78957a;

    /* renamed from: b */
    public RelativeLayout f78958b;

    /* renamed from: c */
    public Button f78959c;

    /* renamed from: d */
    public TextView f78960d;

    /* renamed from: e */
    public Button f78961e;

    /* renamed from: f */
    public CircleImageView f78962f;

    /* renamed from: g */
    public View f78963g;

    /* renamed from: h */
    public Resource f78964h;

    /* renamed from: i */
    public FolderInfo f78965i;

    /* renamed from: j */
    public C25836a f78966j = C25836a.m105597h();

    /* renamed from: k */
    public File f78967k;

    /* renamed from: l */
    public File f78968l;

    /* renamed from: m */
    public String f78969m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$a */
    public class DialogInterfaceOnClickListenerC21485a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78970a;

        public DialogInterfaceOnClickListenerC21485a(final CustomerDialog val$dialog) {
            this.f78970a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f78970a.dismiss();
            PublishResourceActivity.this.m84757l5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$b */
    public class DialogInterfaceOnClickListenerC21486b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78972a;

        public DialogInterfaceOnClickListenerC21486b(final CustomerDialog val$dialog) {
            this.f78972a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f78972a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$c */
    public class ViewOnClickListenerC21487c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f78974a;

        public ViewOnClickListenerC21487c(final PopupWindow val$pw) {
            this.f78974a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f78974a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f78974a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$d */
    public class ViewOnClickListenerC21488d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f78976a;

        public ViewOnClickListenerC21488d(final PopupWindow val$pw) {
            this.f78976a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f78976a.dismiss();
            PublishResourceActivity.this.m84758n5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$e */
    public class ViewOnClickListenerC21489e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f78978a;

        public ViewOnClickListenerC21489e(final PopupWindow val$pw) {
            this.f78978a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f78978a.dismiss();
            PublishResourceActivity.this.m84760g5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$f */
    public class ViewOnClickListenerC21490f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f78980a;

        public ViewOnClickListenerC21490f(final PopupWindow val$pw) {
            this.f78980a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            PopupWindow popupWindow = this.f78980a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f78980a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$g */
    public class C21491g extends C41783j {
        public C21491g() {
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View arg1, Bitmap bitmap) {
            if (bitmap != null) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i11 = 1024;
                if (width < 1024 || height < 1024) {
                    if (width > height) {
                        width = height;
                    }
                    i11 = 180;
                    if (width >= 180) {
                        i11 = width;
                    }
                }
                bitmap.recycle();
                PublishResourceActivity.this.m84759e5(imageUri, i11, 65442);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$h */
    public class ViewOnClickListenerC21492h implements View.OnClickListener {
        public ViewOnClickListenerC21492h() {
        }

        public /* synthetic */ ViewOnClickListenerC21492h(PublishResourceActivity publishResourceActivity, DialogInterfaceOnClickListenerC21485a dialogInterfaceOnClickListenerC21485a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btnLeft) {
                PublishResourceActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                PublishResourceActivity.this.m84762i5();
            } else if (id2 == C8207R.id.ivIcon || id2 == C8207R.id.rlContent) {
                PublishResourceActivity.this.m84763j5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.PublishResourceActivity$i */
    public class C21493i implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f78984a;

        /* renamed from: b */
        public HashMap<String, String> f78985b;

        /* renamed from: c */
        public HashMap<String, File> f78986c;

        public C21493i(int loaderId, HashMap<String, String> fieldsMap, HashMap<String, File> filesMap) {
            this.f78984a = loaderId;
            this.f78985b = fieldsMap;
            this.f78986c = filesMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            PublishResourceActivity.this.f78963g.setVisibility(8);
            PublishResourceActivity.this.getSupportLoaderManager().destroyLoader(this.f78984a);
            if (C26117w.m106865q(data.getRawData())) {
                C6518a.m23606k(PublishResourceActivity.this, data.getMessage()).m23623s();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    C6518a.m23606k(PublishResourceActivity.this, jSONObject.optString("errorMsg")).m23623s();
                } else {
                    C6518a.m23606k(PublishResourceActivity.this, jSONObject.optString("msg")).m23623s();
                    PublishResourceActivity.this.setResult(-1);
                    PublishResourceActivity.this.finish();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65281) {
                args.putSerializable("fieldsMap", this.f78985b);
                args.putSerializable("filesMap", this.f78986c);
                return new DataLoader(PublishResourceActivity.this, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        this.f78957a = findViewById(C8207R.id.viewContainer);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f78959c = button;
        DialogInterfaceOnClickListenerC21485a dialogInterfaceOnClickListenerC21485a = null;
        button.setOnClickListener(new ViewOnClickListenerC21492h(this, dialogInterfaceOnClickListenerC21485a));
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f78960d = textView;
        textView.setText("发布域");
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f78961e = button2;
        button2.setText("发布");
        this.f78961e.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f78961e.setVisibility(0);
        this.f78961e.setOnClickListener(new ViewOnClickListenerC21492h(this, dialogInterfaceOnClickListenerC21485a));
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rlContent);
        this.f78958b = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC21492h(this, dialogInterfaceOnClickListenerC21485a));
        CircleImageView circleImageView = (CircleImageView) findViewById(C8207R.id.ivIcon);
        this.f78962f = circleImageView;
        circleImageView.setOnClickListener(new ViewOnClickListenerC21492h(this, dialogInterfaceOnClickListenerC21485a));
        this.f78963g = findViewById(C8207R.id.viewLoading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m84757l5() {
        try {
            String strM86925Wa = C21883s.m86925Wa(this.f78965i.getCfid());
            HashMap map = new HashMap();
            map.put("circleName", this.f78965i.getFolderName());
            HashMap map2 = new HashMap();
            if (!C26117w.m106865q(this.f78969m) && new File(this.f78969m).exists()) {
                map2.put("file", new File(this.f78969m));
            }
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM86925Wa);
            this.f78963g.setVisibility(0);
            getSupportLoaderManager().initLoader(65281, bundle, new C21493i(65281, map, map2));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m84758n5() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        String strM84756f5 = m84756f5();
        if (strM84756f5 == null) {
            C6518a.m23605j(this, C8207R.string.msg_no_sdcard).m23623s();
            return;
        }
        File file = new File(strM84756f5, System.currentTimeMillis() + C19747o.f72588d);
        this.f78967k = file;
        if (!file.getParentFile().exists()) {
            this.f78967k.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this, C0112b.m560a() + ".appFileProvider", this.f78967k);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 65441);
    }

    /* renamed from: g5 */
    public final void m84760g5() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 65443);
    }

    /* renamed from: i5 */
    public final void m84762i5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("您的发布将提交至管理员审核\n审核通过后即可在域市场检索及收藏");
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21485a(customerDialog));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21486b(customerDialog));
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: f5 */
    private String m84756f5() {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return fileM4686e.toString();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m84759e5(String imageUri, int targetPx, int requestCode) {
        String strM84756f5 = m84756f5();
        if (strM84756f5 == null) {
            C6518a.m23606k(this, getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        this.f78968l = new File(strM84756f5, System.currentTimeMillis() + C19747o.f72588d);
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(Uri.parse(imageUri), "image/*");
        intent.putExtra(C41240a.f149741d, C40111a.f146200j);
        intent.putExtra(C41240a.f149743f, 1);
        intent.putExtra(C41240a.f149744g, 1);
        intent.putExtra("outputX", targetPx);
        intent.putExtra("outputY", targetPx);
        intent.putExtra("scale", true);
        intent.putExtra("return-data", false);
        intent.putExtra("output", Uri.fromFile(this.f78968l));
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: h5 */
    public final void m84761h5(File file) {
        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath());
        if (bitmapDecodeFile != null) {
            this.f78962f.setImageBitmap(bitmapDecodeFile);
        }
    }

    /* renamed from: j5 */
    public final void m84763j5() {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.pw_group_avatar_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC21487c(popupWindow));
        popupWindow.showAtLocation(this.f78957a, 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((TextView) viewInflate.findViewById(C8207R.id.btnTakePhoto)).setOnClickListener(new ViewOnClickListenerC21488d(popupWindow));
        ((TextView) viewInflate.findViewById(C8207R.id.btnSelectImage)).setOnClickListener(new ViewOnClickListenerC21489e(popupWindow));
        ((TextView) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC21490f(popupWindow));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        Uri data2;
        Uri uriFromFile;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65441) {
            File file = this.f78967k;
            if (file != null && file.exists()) {
                m84759e5(Uri.fromFile(this.f78967k).toString(), 1024, 65442);
                return;
            }
            return;
        }
        if (requestCode == 65442) {
            if (data != null && (uriFromFile = Uri.fromFile(this.f78968l)) != null) {
                String string = uriFromFile.toString();
                if (string.startsWith(CommonUtility.PREFIX_URI)) {
                    String[] strArr = {"_data"};
                    Cursor cursorQuery = getContentResolver().query(Uri.parse(string), strArr, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                            cursorQuery.moveToFirst();
                            string = cursorQuery.getString(columnIndexOrThrow);
                        }
                        cursorQuery.close();
                    }
                } else if (string.startsWith("file://")) {
                    string = string.substring(7);
                }
                if (string != null && !string.trim().equals("")) {
                    this.f78969m = string;
                    m84761h5(new File(this.f78969m));
                    return;
                } else {
                    C6518a.m23606k(this, getString(C8207R.string.message_upload_group_photo_error)).m23623s();
                    return;
                }
            }
            return;
        }
        if (requestCode == 65443 && data != null && (data2 = data.getData()) != null) {
            this.f78966j.m105604i(data2.toString(), new C41774a.b().m169018m(false).m169019n(false).m169017l(), new C21491g());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_publish_resource);
        Resource resource = (Resource) getIntent().getBundleExtra("args").getParcelable("resource");
        this.f78964h = resource;
        this.f78965i = ResourceClassBridge.m82692k(resource);
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
