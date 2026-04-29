package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bw.C3029b;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.bean.ReportItem;
import com.chaoxing.mobile.group.p230ui.ReportImageAdapter;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.mine.C24703x;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.MultipartBody;
import p047bk.C2986a;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p744lj.InterfaceC37470d;
import q50.InterfaceC39210l;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupReportActivity extends BaseActivity {

    /* renamed from: A */
    public static final int f52551A = 65489;

    /* renamed from: B */
    public static final int f52552B = 65490;

    /* renamed from: C */
    public static final int f52553C = 1080;

    /* renamed from: D */
    public static final int f52554D = 500;

    /* renamed from: E */
    public static final String f52555E = "clouddisk";

    /* renamed from: b */
    public CToolbar f52557b;

    /* renamed from: c */
    public View f52558c;

    /* renamed from: d */
    public LinearLayout f52559d;

    /* renamed from: e */
    public RecyclerView f52560e;

    /* renamed from: f */
    public View f52561f;

    /* renamed from: g */
    public EditText f52562g;

    /* renamed from: h */
    public TextView f52563h;

    /* renamed from: i */
    public String f52564i;

    /* renamed from: j */
    public String f52565j;

    /* renamed from: k */
    public String f52566k;

    /* renamed from: l */
    public String f52567l;

    /* renamed from: m */
    public long f52568m;

    /* renamed from: r */
    public ReportImageAdapter f52573r;

    /* renamed from: s */
    public List<ReportItem> f52574s;

    /* renamed from: t */
    public List<ReportItem> f52575t;

    /* renamed from: u */
    public C40279a f52576u;

    /* renamed from: w */
    public ArrayList<String> f52578w;

    /* renamed from: x */
    public ReportItem f52579x;

    /* renamed from: a */
    public int f52556a = 9;

    /* renamed from: n */
    public String f52569n = "";

    /* renamed from: o */
    public String f52570o = "";

    /* renamed from: p */
    public String[] f52571p = null;

    /* renamed from: q */
    public View[] f52572q = null;

    /* renamed from: v */
    public Handler f52577v = new Handler();

    /* renamed from: y */
    public CToolbar.InterfaceC8173c f52580y = new C15070c();

    /* renamed from: z */
    public boolean f52581z = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$a */
    public class RunnableC15068a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15068a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ((LinearLayoutManager) GroupReportActivity.this.f52560e.getLayoutManager()).smoothScrollToPosition(GroupReportActivity.this.f52560e, null, GroupReportActivity.this.f52573r.getItemCount());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$b */
    public class C15069b extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f52582a;

        public C15069b(final String val$phoneNumber) {
            this.f52582a = val$phoneNumber;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C24703x.m101058b(GroupReportActivity.this, this.f52582a);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$c */
    public class C15070c implements CToolbar.InterfaceC8173c {
        public C15070c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (cToolbar.getLeftAction() == view) {
                GroupReportActivity.this.onBackPressed();
                C26119y.m106911a0(GroupReportActivity.this.getApplicationContext(), GroupReportActivity.this.f52561f);
            } else if (cToolbar.getRightAction() == view) {
                GroupReportActivity.this.m58356c6();
                C26119y.m106911a0(GroupReportActivity.this.getApplicationContext(), GroupReportActivity.this.f52561f);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$d */
    public class ViewOnTouchListenerC15071d implements View.OnTouchListener {
        public ViewOnTouchListenerC15071d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (v11.getId() == C8207R.id.etInputText) {
                GroupReportActivity groupReportActivity = GroupReportActivity.this;
                if (groupReportActivity.m58341F5(groupReportActivity.f52562g)) {
                    v11.getParent().requestDisallowInterceptTouchEvent(true);
                    if (event.getAction() == 1) {
                        v11.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$e */
    public class C15072e implements TextWatcher {
        public C15072e() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            GroupReportActivity.this.f52563h.setText(s11.length() + "/500");
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$f */
    public class ViewOnClickListenerC15073f implements View.OnClickListener {
        public ViewOnClickListenerC15073f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupReportActivity.this.f52581z = true;
            GroupReportActivity.this.m58358e6();
            GroupReportActivity.this.m58353Y5(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$g */
    public class C15074g implements ReportImageAdapter.InterfaceC15303c {
        public C15074g() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReportImageAdapter.InterfaceC15303c
        /* renamed from: b */
        public void mo58362b() {
            GroupReportActivity.this.m58325g6();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReportImageAdapter.InterfaceC15303c
        public void onDelete(int position) {
            GroupReportActivity.this.m58343H5(position);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ReportImageAdapter.InterfaceC15303c
        /* renamed from: a */
        public void mo58361a(int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$h */
    public class C15075h implements C40279a.h {
        public C15075h() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (Objects.equals(GroupReportActivity.this.getResources().getString(C8207R.string.choose_camera), item)) {
                GroupReportActivity.this.m58328i6();
            } else if (Objects.equals(GroupReportActivity.this.getResources().getString(C8207R.string.choose_pick), item)) {
                GroupReportActivity.this.m58351W5();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$i */
    public class C15076i implements Observer<CallData<List<ReportItem>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$i$a */
        public class a implements Observer<C32518b<ResponseResult<String>>> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<ResponseResult<String>> response) {
                if (response.m132376g()) {
                    GroupReportActivity.this.m58352X5(response.f125855c);
                }
            }
        }

        public C15076i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<List<ReportItem>> callData) {
            MultipartBody multipartBodyM58345K5;
            if (callData == null || !callData.isSuccess() || (multipartBodyM58345K5 = GroupReportActivity.this.m58345K5(callData.getData())) == null) {
                return;
            }
            GroupReportActivity.this.f52557b.getRightAction().setEnabled(false);
            GroupReportActivity.this.f52558c.setVisibility(0);
            ((InterfaceC37470d) C32535s.m132432d(C2986a.f3179e, true).m160426g(InterfaceC37470d.class)).m153993m(multipartBodyM58345K5).observe(GroupReportActivity.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupReportActivity$j */
    public class C15077j implements InterfaceC10812g {
        public C15077j() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: G5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m58342G5(Uri uri) throws Throwable {
        Throwable th2;
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        int i11;
        Bitmap bitmapDecodeFileDescriptor = null;
        try {
            try {
                parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                    return bitmapDecodeFileDescriptor;
                }
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    int i12 = options.outWidth;
                    int i13 = options.outHeight;
                    if (i13 < i12) {
                        i11 = i13 > 1080 ? i13 / 1080 : 1;
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i11;
                        options.inPurgeable = true;
                        options.inInputShareable = true;
                        bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    } else {
                        if (i12 > 1080) {
                            i11 = i12 / 1080;
                        }
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i11;
                        options.inPurgeable = true;
                        options.inInputShareable = true;
                        bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    }
                } catch (Exception e11) {
                    e = e11;
                    e.printStackTrace();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    return null;
                }
                return bitmapDecodeFileDescriptor;
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return bitmapDecodeFileDescriptor;
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            } catch (Throwable th3) {
                th2 = th3;
                parcelFileDescriptor = uri;
                if (parcelFileDescriptor != 0) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (Exception e15) {
            e = e15;
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th4) {
            th2 = th4;
            parcelFileDescriptor = 0;
            if (parcelFileDescriptor != 0) {
            }
            throw th2;
        }
    }

    /* renamed from: I5 */
    public final String m58344I5(AlbumItem image) {
        if (image != null && !C33960f.m137127c(image.getMediaPath())) {
            String mediaPath = image.getMediaPath();
            if (mediaPath.startsWith("file://")) {
                mediaPath = mediaPath.substring(7);
            }
            if (!C33960f.m137127c(mediaPath) && new File(mediaPath).exists()) {
                return mediaPath;
            }
        }
        return null;
    }

    /* renamed from: Y5 */
    public final void m58353Y5(View clickView) {
        int i11 = 0;
        while (true) {
            View[] viewArr = this.f52572q;
            if (i11 >= viewArr.length) {
                return;
            }
            View view = viewArr[i11];
            TextView textView = (TextView) view.findViewById(C8207R.id.tvReport);
            ImageView imageView = (ImageView) view.findViewById(C8207R.id.ivReport);
            if (clickView == view) {
                imageView.setVisibility(0);
                this.f52564i = textView.getText().toString();
            } else {
                imageView.setVisibility(8);
            }
            i11++;
        }
    }

    /* renamed from: A5 */
    private void m58310A5(MultipartBody.Builder builder, List<ReportItem> selectedImages) throws Exception {
        this.f52578w = new ArrayList<>();
        Iterator<ReportItem> it = selectedImages.iterator();
        while (it.hasNext()) {
            String compressPath = it.next().getCompressPath();
            if (!C33960f.m137127c(compressPath) && new File(compressPath).exists()) {
                File file = new File(compressPath);
                C10816k c10816k = new C10816k(file, new C15077j());
                this.f52578w.add(compressPath);
                builder.addFormDataPart("files", file.getName(), c10816k);
            }
        }
    }

    /* renamed from: J5 */
    private List<String> m58311J5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_camera));
        arrayList.add(getResources().getString(C8207R.string.choose_pick));
        return arrayList;
    }

    /* renamed from: T4 */
    public static /* synthetic */ List m58312T4(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFile = (UriFile) it.next();
            ReportItem reportItemCreateImage = ReportItem.createImage(uriFile.getUri());
            reportItemCreateImage.setName(uriFile.getName());
            arrayList.add(reportItemCreateImage);
        }
        return arrayList;
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m58314U4(GroupReportActivity groupReportActivity, List list) {
        if (list == null) {
            groupReportActivity.getClass();
            return;
        }
        groupReportActivity.f52575t.clear();
        groupReportActivity.f52574s.clear();
        groupReportActivity.m58360z5(list);
    }

    /* renamed from: U5 */
    private void m58315U5(JCameraResult result) {
        if (result == null || result.getOptMode() != 1) {
            return;
        }
        List<Uri> imageUris = C33960f.m137131g(result.getMediaUris()) ? result.getImageUris() : result.getMediaUris();
        if (imageUris == null || imageUris.isEmpty()) {
            return;
        }
        m58339C5(imageUris).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.x1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupReportActivity.m58316W4(this.f56762a, (List) obj);
            }
        });
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m58316W4(GroupReportActivity groupReportActivity, List list) {
        if (list != null) {
            groupReportActivity.m58360z5(list);
        } else {
            groupReportActivity.getClass();
        }
    }

    /* renamed from: a6 */
    private Bitmap m58319a6(Bitmap photoBM) {
        if (photoBM == null || photoBM.isRecycled()) {
            return null;
        }
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        return height < width ? height > 1080 ? C26097c.m106592r(photoBM, 1080) : photoBM : width > 1080 ? C26097c.m106594t(photoBM, 1080) : photoBM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g6 */
    public void m58325g6() {
        if (this.f52576u == null) {
            C40279a c40279a = new C40279a();
            this.f52576u = c40279a;
            c40279a.m163559i(this, m58311J5());
            this.f52576u.m163574x(new C15075h());
        }
        this.f52576u.m163576z(this.f52561f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m58328i6() {
        int size = this.f52574s.size();
        int i11 = this.f52556a;
        if (size >= i11) {
            C6518a.m23606k(this, "亲，您添加的图片数量已经达到限制了哦~").m23623s();
        } else {
            m58350V5(i11 - this.f52574s.size());
        }
    }

    private void initView() {
        this.f52561f = findViewById(C8207R.id.parentView);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f52557b = cToolbar;
        cToolbar.setTitle(C8207R.string.topic_Report);
        this.f52557b.getRightAction().setText(C8207R.string.submit);
        this.f52557b.getRightAction().setTextSize(14.0f);
        this.f52557b.getRightAction().setEnabled(false);
        this.f52557b.getRightAction().setTextColor(Color.parseColor("#999999"));
        this.f52557b.getRightAction().setVisibility(0);
        this.f52557b.setOnActionClickListener(this.f52580y);
        this.f52558c = findViewById(C8207R.id.viewLoading);
        this.f52571p = getResources().getStringArray(C8207R.array.type_report);
        this.f52559d = (LinearLayout) findViewById(C8207R.id.llReportType);
        this.f52560e = (RecyclerView) findViewById(C8207R.id.rvSelectedImage);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.f52560e.setLayoutManager(linearLayoutManager);
        EditText editText = (EditText) findViewById(C8207R.id.etInputText);
        this.f52562g = editText;
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(500)});
        this.f52563h = (TextView) findViewById(C8207R.id.tvTextCount);
        TextView textView = (TextView) findViewById(C8207R.id.tvImgUploadTip);
        String string = getString(C8207R.string.report_uploadimg_tag);
        int iIndexOf = string.indexOf("（");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), iIndexOf, string.length(), 33);
        int iIndexOf2 = string.indexOf("*");
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFF0000")), iIndexOf2, iIndexOf2 + 1, 33);
        textView.setText(spannableString);
        m58357d6();
        m58349R5();
        m58347O5();
        m58348P5();
    }

    /* renamed from: E5 */
    public final LiveData<CallData<List<ReportItem>>> m58340E5(final List<ReportItem> reportItemList) {
        return C40729a.m165576b(new InterfaceC40731c() { // from class: com.chaoxing.mobile.group.ui.w1
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return GroupReportActivity.m58317X4(this.f56747a, reportItemList);
            }
        }).execute();
    }

    /* renamed from: H5 */
    public final void m58343H5(int position) {
        this.f52574s.remove(position);
        this.f52575t.clear();
        this.f52575t.addAll(this.f52574s);
        if (this.f52575t.size() < this.f52556a) {
            this.f52575t.add(this.f52579x);
        }
        this.f52573r.notifyDataSetChanged();
        m58358e6();
    }

    /* renamed from: K5 */
    public final MultipartBody m58345K5(List<ReportItem> reportItems) {
        try {
            String string = this.f52562g.getText().toString();
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            if (C33960f.m137127c(this.f52566k)) {
                type.addFormDataPart("uid", this.f52565j + "");
            } else {
                type.addFormDataPart("puid", this.f52566k + "");
            }
            type.addFormDataPart("type", this.f52567l);
            int iM58346L5 = m58346L5(this.f52564i);
            if (C33960f.m137129e(this.f52570o)) {
                type.addFormDataPart("sourceId", this.f52568m + "");
            } else {
                type.addFormDataPart("sourceIdstr", this.f52570o);
            }
            if (!C33960f.m137129e(this.f52569n)) {
                type.addFormDataPart("sourceContent", this.f52569n);
            }
            type.addFormDataPart("reportType", iM58346L5 + "");
            if (iM58346L5 == 0 && C33960f.m137127c(string)) {
                string = this.f52564i;
            }
            type.addFormDataPart("reportDescribe", string);
            m58310A5(type, reportItems);
            return type.build();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: O5 */
    public final void m58347O5() {
        this.f52574s = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f52575t = arrayList;
        arrayList.add(this.f52579x);
        ReportImageAdapter reportImageAdapter = new ReportImageAdapter(this, this.f52575t);
        this.f52573r = reportImageAdapter;
        reportImageAdapter.m59109o(new C15074g());
        this.f52560e.setAdapter(this.f52573r);
    }

    /* renamed from: P5 */
    public final void m58348P5() {
        TextView textView = (TextView) findViewById(C8207R.id.tvReportPhone);
        SpannableString spannableString = new SpannableString("违法和不良信息举报电话：4008609980");
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#999999")), 0, 12, 33);
        spannableString.setSpan(new C15069b("4008609980"), 12, 22, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    /* renamed from: R5 */
    public final void m58349R5() {
        this.f52572q = new View[this.f52571p.length];
        for (int i11 = 0; i11 < this.f52571p.length; i11++) {
            View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.item_reporttype_view, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C8207R.id.tvReport)).setText(this.f52571p[i11]);
            viewInflate.setOnClickListener(new ViewOnClickListenerC15073f());
            if (i11 == 0) {
                viewInflate.findViewById(C8207R.id.divideLine).setVisibility(8);
            }
            this.f52559d.addView(viewInflate);
            this.f52572q[i11] = viewInflate;
        }
    }

    /* renamed from: V5 */
    public final void m58350V5(int takeCount) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(takeCount);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(this, c13697b.m52626a(), f52552B);
    }

    /* renamed from: W5 */
    public final void m58351W5() {
        ArrayList arrayList = new ArrayList();
        for (ReportItem reportItem : this.f52574s) {
            if (reportItem.getData() != null) {
                arrayList.add(reportItem.getData());
            }
        }
        AlbumSelector.m27593c().m27601d(0).m27604g(this.f52556a).m27603f(arrayList).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, f52551A);
    }

    /* renamed from: X5 */
    public final void m58352X5(ResponseResult<String> data) {
        this.f52558c.setVisibility(8);
        this.f52557b.getRightAction().setEnabled(true);
        ArrayList<String> arrayList = this.f52578w;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < this.f52578w.size(); i11++) {
                File file = new File(this.f52578w.get(i11));
                if (file.exists()) {
                    file.delete();
                }
            }
        }
        if (data.getResult() != 1) {
            String errorMsg = data.getErrorMsg();
            if (C33960f.m137127c(errorMsg)) {
                errorMsg = "举报失败";
            }
            C6518a.m23606k(this, errorMsg).m23623s();
            return;
        }
        String msg = data.getMsg();
        if (C33960f.m137127c(msg)) {
            msg = "举报成功";
        }
        C6518a.m23606k(this, msg).m23623s();
        setResult(-1);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* renamed from: Z5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m58354Z5(Uri imageUri) throws Throwable {
        OutOfMemoryError e11;
        Bitmap bitmapM58342G5;
        String string = new File(C3029b.m4691j().m4686e("images"), System.currentTimeMillis() + C19747o.f72588d).toString();
        Bitmap bitmap = null;
        try {
            bitmapM58342G5 = m58342G5(imageUri);
            try {
                try {
                    bitmapM58342G5 = m58319a6(bitmapM58342G5);
                    if (!C26119y.m106933l0(bitmapM58342G5, string, Bitmap.CompressFormat.JPEG, 80)) {
                        string = null;
                    }
                    if (bitmapM58342G5 != null) {
                        bitmapM58342G5.recycle();
                    }
                    return string;
                } catch (OutOfMemoryError e12) {
                    e11 = e12;
                    e11.printStackTrace();
                    System.gc();
                    if (bitmapM58342G5 != null) {
                        bitmapM58342G5.recycle();
                    }
                    return string;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmap = bitmapM58342G5;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                throw th;
            }
        } catch (OutOfMemoryError e13) {
            e11 = e13;
            bitmapM58342G5 = null;
        } catch (Throwable th3) {
            th = th3;
            if (bitmap != null) {
            }
            throw th;
        }
    }

    /* renamed from: b6 */
    public final void m58355b6() {
        this.f52577v.postDelayed(new RunnableC15068a(), 200L);
    }

    /* renamed from: c6 */
    public final void m58356c6() {
        if (C33960f.m137127c(this.f52564i)) {
            C6518a.m23606k(this, "请先选择您要举报的原因").m23623s();
            return;
        }
        List<ReportItem> list = this.f52574s;
        if (list == null || list.isEmpty()) {
            return;
        }
        m58340E5(this.f52574s).observe(this, new C15076i());
    }

    /* renamed from: d6 */
    public final void m58357d6() {
        this.f52562g.setOnTouchListener(new ViewOnTouchListenerC15071d());
        this.f52562g.addTextChangedListener(new C15072e());
    }

    /* renamed from: e6 */
    public final void m58358e6() {
        List<ReportItem> list = this.f52574s;
        if (list == null || list.isEmpty() || !this.f52581z) {
            this.f52557b.getRightAction().setEnabled(false);
            this.f52557b.getRightAction().setTextColor(Color.parseColor("#999999"));
        } else {
            if (this.f52557b.getRightAction().isEnabled()) {
                return;
            }
            this.f52557b.getRightAction().setEnabled(true);
            this.f52557b.getRightAction().setTextColor(Color.parseColor("#0099ff"));
        }
    }

    /* renamed from: y5 */
    public final void m58359y5(ReportItem selectedImage) {
        this.f52574s.add(selectedImage);
        this.f52575t.clear();
        this.f52575t.addAll(this.f52574s);
        if (this.f52575t.size() < this.f52556a) {
            this.f52575t.add(this.f52579x);
        }
        this.f52573r.notifyDataSetChanged();
        m58355b6();
        m58358e6();
    }

    /* renamed from: T5 */
    private void m58313T5(AlbumResult result) {
        List<Uri> selectedList = result.getSelectedList();
        if (selectedList.isEmpty()) {
            return;
        }
        m58339C5(selectedList).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.v1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupReportActivity.m58314U4(this.f56725a, (List) obj);
            }
        });
    }

    /* renamed from: X4 */
    public static /* synthetic */ List m58317X4(GroupReportActivity groupReportActivity, List list) throws Throwable {
        groupReportActivity.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReportItem reportItem = (ReportItem) it.next();
            String strM58354Z5 = groupReportActivity.m58354Z5(reportItem.getData());
            if (!C33960f.m137127c(strM58354Z5) && new File(strM58354Z5).exists()) {
                reportItem.setCompressPath(strM58354Z5);
                arrayList.add(reportItem);
            }
        }
        return arrayList;
    }

    /* renamed from: C5 */
    public final LiveData<List<ReportItem>> m58339C5(List<Uri> uriList) {
        return Transformations.map(UriFile.factory().mo22841d().mo22829b(this, uriList), new InterfaceC39210l() { // from class: com.chaoxing.mobile.group.ui.u1
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return GroupReportActivity.m58312T4((List) obj);
            }
        });
    }

    /* renamed from: F5 */
    public final boolean m58341F5(EditText editText) {
        int scrollY = editText.getScrollY();
        int height = editText.getLayout().getHeight() - ((editText.getHeight() - editText.getCompoundPaddingTop()) - editText.getCompoundPaddingBottom());
        if (height == 0) {
            return false;
        }
        if (scrollY <= 0 && scrollY >= height - 1) {
            return false;
        }
        return true;
    }

    /* renamed from: L5 */
    public final int m58346L5(String content) {
        if (C33960f.m137127c(content)) {
            return 0;
        }
        if (content.equals(getString(C8207R.string.group_report_sq))) {
            return 1;
        }
        if (content.equals(getString(C8207R.string.group_report_sr))) {
            return 2;
        }
        if (content.equals(getString(C8207R.string.group_report_gg))) {
            return 3;
        }
        if (content.equals(getString(C8207R.string.group_report_fd))) {
            return 4;
        }
        if (content.equals(getString(C8207R.string.group_report_copy))) {
            return 5;
        }
        if (content.equals(getString(C8207R.string.group_report_bl))) {
            return 6;
        }
        if (content.equals(getString(C8207R.string.group_report_rsgj))) {
            return 7;
        }
        if (!content.equals(getString(C8207R.string.group_report_jjzp))) {
            return 0;
        }
        return 8;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65489) {
            if (resultCode == -1 && data != null) {
                m58313T5(AlbumSelector.m27595e(data));
                return;
            }
            return;
        }
        if (requestCode == 65490 && resultCode == -1 && data != null) {
            m58315U5((JCameraResult) data.getParcelableExtra("data"));
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        DataHolder dataHolderM31229e;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_report);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra == null) {
            C6518a.m23606k(this, "举报失败").m23623s();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f52565j = bundleExtra.getString("uid");
        this.f52566k = bundleExtra.getString("puid");
        this.f52567l = bundleExtra.getString("type");
        this.f52568m = bundleExtra.getLong("sourceId");
        this.f52570o = bundleExtra.getString("sourceIdstr");
        this.f52569n = bundleExtra.getString("sourceContent");
        String string = bundleExtra.getString("sourceContent_holderId");
        if (!TextUtils.isEmpty(string) && (dataHolderM31229e = DataHolder.m31229e(string, String.class)) != null) {
            this.f52569n = (String) dataHolderM31229e.m31236f();
        }
        this.f52579x = ReportItem.createAdd();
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

    /* renamed from: z5 */
    public final void m58360z5(List<ReportItem> selectedList) {
        if (selectedList.size() > 0) {
            if (this.f52575t.contains(this.f52579x)) {
                this.f52575t.remove(this.f52579x);
            }
            this.f52574s.addAll(selectedList);
            this.f52575t.addAll(selectedList);
            if (this.f52574s.size() < this.f52556a) {
                this.f52575t.add(this.f52579x);
            }
            this.f52573r.notifyDataSetChanged();
            m58355b6();
            m58358e6();
        }
    }
}
