package com.chaoxing.mobile.note.p238ui;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import ca.C3168a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.util.StorageUnit;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.connect.share.QzonePublish;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p20.C38876c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoSelectActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: o */
    public static final int f66411o = 100;

    /* renamed from: p */
    public static final int f66412p = 2;

    /* renamed from: a */
    public ListView f66413a;

    /* renamed from: b */
    public View f66414b;

    /* renamed from: c */
    public TextView f66415c;

    /* renamed from: d */
    public Button f66416d;

    /* renamed from: e */
    public Button f66417e;

    /* renamed from: f */
    public ArrayList<File> f66418f;

    /* renamed from: g */
    public C18527j2 f66419g;

    /* renamed from: h */
    public Context f66420h;

    /* renamed from: i */
    public View f66421i;

    /* renamed from: j */
    public ArrayList<File> f66422j;

    /* renamed from: k */
    public ArrayList<File> f66423k;

    /* renamed from: l */
    public boolean f66424l = true;

    /* renamed from: m */
    public boolean f66425m = true;

    /* renamed from: n */
    public final String[] f66426n = {"video/mp4", "video/3gpp", "video/x-flv"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoSelectActivity$a */
    public class C18461a implements InterfaceC40499d<List<File>> {
        public C18461a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<File> videoFiles) {
            VideoSelectActivity.this.f66418f.clear();
            VideoSelectActivity.this.f66418f.addAll(videoFiles);
            VideoSelectActivity.this.f66422j.clear();
            VideoSelectActivity.this.f66423k.clear();
            VideoSelectActivity.this.f66422j.addAll(VideoSelectActivity.this.f66418f);
            VideoSelectActivity.this.f66413a.addFooterView(VideoSelectActivity.this.f66421i);
            VideoSelectActivity.this.f66419g.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    private void init() {
        this.f66418f = new ArrayList<>();
        this.f66422j = new ArrayList<>();
        this.f66423k = new ArrayList<>();
        C18527j2 c18527j2 = new C18527j2(this.f66418f, this);
        this.f66419g = c18527j2;
        this.f66413a.setAdapter((ListAdapter) c18527j2);
        this.f66414b.setVisibility(8);
        m72417i5();
    }

    /* renamed from: b */
    public void m72414b() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22693f(this.f66426n).m22694g(1).m22692e(StorageUnit.MEGABYTES.toBytez(200L)).m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 2);
    }

    /* renamed from: f5 */
    public boolean m72415f5(File file) {
        Iterator<File> it = this.f66422j.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(file.getPath(), it.next().getPath())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g5 */
    public final void m72416g5(String path) {
        Intent intent = new Intent();
        intent.putExtra("video_uri", path);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m72405T4(VideoSelectActivity videoSelectActivity, Boolean bool) {
        videoSelectActivity.getClass();
        if (bool.booleanValue()) {
            videoSelectActivity.init();
        } else {
            C6518a.m23605j(videoSelectActivity, C25727R.string.fz_permission_write_external_storage).m23623s();
            videoSelectActivity.finish();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ List m72406U4(VideoSelectActivity videoSelectActivity) {
        Cursor cursorQuery;
        videoSelectActivity.getClass();
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = videoSelectActivity.f66420h.getContentResolver();
        if (videoSelectActivity.f66420h != null && (cursorQuery = contentResolver.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, null, null, null, "date_modified desc")) != null) {
            while (cursorQuery.moveToNext()) {
                File file = new File(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")));
                if (file.exists()) {
                    arrayList.add(file);
                }
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: h5 */
    private void m72413h5() {
        this.f66421i = getLayoutInflater().inflate(C8207R.layout.video_list_footer, (ViewGroup) null);
        this.f66413a = (ListView) findViewById(C8207R.id.f26739lv);
        this.f66414b = findViewById(C8207R.id.pbWait);
        this.f66415c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f66416d = (Button) findViewById(C8207R.id.btnLeft);
        this.f66417e = (Button) findViewById(C8207R.id.btnRight);
        this.f66415c.setText("相册视频");
        this.f66416d.setVisibility(0);
        this.f66417e.setVisibility(8);
        this.f66416d.setOnClickListener(this);
        this.f66417e.setOnClickListener(this);
        this.f66417e.setText(getString(C8207R.string.comment_done));
        this.f66417e.setClickable(false);
        this.f66417e.setTextColor(getResources().getColor(C8207R.color.normal_gray));
        this.f66413a.setOnItemClickListener(this);
        this.f66421i.setOnClickListener(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m72417i5() {
        C40496a.m164885a().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.note.ui.k2
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return VideoSelectActivity.m72406U4(this.f66972a);
            }
        }).mo31204a(this, new C18461a());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        boolean z11;
        Parcelable[] parcelableArrayExtra;
        super.onActivityResult(requestCode, resultCode, data);
        boolean z12 = false;
        if (requestCode == 2) {
            if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                ArrayList arrayList = new ArrayList();
                for (CxFile cxFile : cxFileArr) {
                    arrayList.add(cxFile.uri());
                }
                Uri uri = (Uri) arrayList.get(0);
                if (this.f66424l) {
                    Intent intent = new Intent(this, (Class<?>) CompressActivity.class);
                    intent.putExtra("video_path", uri.getPath());
                    startActivityForResult(intent, 100);
                    return;
                }
                m72416g5(uri.getPath());
                return;
            }
            return;
        }
        if (resultCode == -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (data != null) {
            z12 = true;
        }
        if (z11 & z12) {
            m72416g5(data.getStringExtra(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f66416d) {
            setResult(0);
            finish();
        } else if (v11 == this.f66421i) {
            m72414b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"CheckResult"})
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f66420h = this;
        setContentView(C8207R.layout.activity_video_file_select);
        this.f66424l = getIntent().getBooleanExtra("compress", true);
        this.f66425m = getIntent().getBooleanExtra("limitVideoSize", true);
        m72413h5();
        new C38876c(this).m158743q("android.permission.READ_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.note.ui.l2
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                VideoSelectActivity.m72405T4(this.f66979a, (Boolean) obj);
            }
        });
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        File file = (File) this.f66413a.getItemAtPosition(position);
        if (file != null && file.isFile()) {
            long jM5384c = C3168a.m5384c(this, Uri.fromFile(file), 540);
            if (this.f66425m && jM5384c > 209715200) {
                C6518a.m23606k(this, "文件大小超过上限！").m23623s();
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (this.f66424l) {
                Intent intent = new Intent(this, (Class<?>) CompressActivity.class);
                intent.putExtra("video_path", file.getPath());
                startActivityForResult(intent, 100);
            } else {
                m72416g5(file.getPath());
            }
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        NBSActionInstrumentation.onItemClickExit();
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
