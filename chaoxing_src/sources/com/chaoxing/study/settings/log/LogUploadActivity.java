package com.chaoxing.study.settings.log;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.view.C23499c;
import com.chaoxing.study.settings.SettingsViewModel;
import com.chaoxing.study.settings.log.LogImage;
import com.chaoxing.study.settings.log.LogImageAdapter;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26099e;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import l30.C37317b;
import org.json.JSONObject;
import p550em.C32844p;
import p878q9.C39258a;
import p878q9.C39260c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LogUploadActivity extends BaseActivity {

    /* renamed from: E */
    public static final int f94527E = 33281;

    /* renamed from: A */
    public SettingsViewModel f94528A;

    /* renamed from: a */
    public CToolbar f94532a;

    /* renamed from: b */
    public View f94533b;

    /* renamed from: c */
    public EditText f94534c;

    /* renamed from: d */
    public ImageView f94535d;

    /* renamed from: e */
    public TopicGridView f94536e;

    /* renamed from: f */
    public TextView f94537f;

    /* renamed from: g */
    public TextView f94538g;

    /* renamed from: h */
    public TextView f94539h;

    /* renamed from: i */
    public Button f94540i;

    /* renamed from: j */
    public View f94541j;

    /* renamed from: k */
    public ImageView f94542k;

    /* renamed from: l */
    public AppCompatTextView f94543l;

    /* renamed from: m */
    public AppCompatTextView f94544m;

    /* renamed from: n */
    public ProgressBar f94545n;

    /* renamed from: o */
    public Button f94546o;

    /* renamed from: p */
    public View f94547p;

    /* renamed from: s */
    public LogImageAdapter f94550s;

    /* renamed from: t */
    public LogImage f94551t;

    /* renamed from: x */
    public Date f94555x;

    /* renamed from: y */
    public Date f94556y;

    /* renamed from: z */
    public Date f94557z;

    /* renamed from: q */
    public List<LogImage> f94548q = new ArrayList();

    /* renamed from: r */
    public List<Uri> f94549r = new ArrayList();

    /* renamed from: u */
    public SimpleDateFormat f94552u = new SimpleDateFormat(C37317b.f137893b);

    /* renamed from: v */
    public SimpleDateFormat f94553v = new SimpleDateFormat(DateUtils.dateFormat_HHmm);

    /* renamed from: w */
    public SimpleDateFormat f94554w = new SimpleDateFormat("HH:mm:ss");

    /* renamed from: B */
    public TextWatcher f94529B = new C24873h();

    /* renamed from: C */
    public CToolbar.InterfaceC8173c f94530C = new C24874i();

    /* renamed from: D */
    public View.OnClickListener f94531D = new ViewOnClickListenerC24875j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$a */
    public class C24866a implements Observer<Object> {
        public C24866a() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) throws Throwable {
            LogUploadActivity.this.f94547p.setVisibility(8);
            StringBuilder sb2 = new StringBuilder();
            if (object instanceof List) {
                List list = (List) object;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    try {
                        JSONObject jSONObject = (JSONObject) list.get(i11);
                        if (i11 == list.size() - 1) {
                            sb2.append(jSONObject.get("objectid"));
                        } else {
                            sb2.append(jSONObject.get("objectid") + ",");
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            LogUploadActivity.this.m101696W5(sb2.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$b */
    public class C24867b implements C10808c.k {
        public C24867b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        /* renamed from: a */
        public void mo33984a(long bytesWritten, long contentLength, boolean done) {
            LogUploadActivity.this.f94545n.setMax((int) contentLength);
            LogUploadActivity.this.f94545n.setProgress((int) bytesWritten);
            LogUploadActivity.this.f94544m.setText(C10849w.m41364a(bytesWritten) + "/" + C10849w.m41364a(contentLength));
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        public void onStart() {
            LogUploadActivity.this.f94533b.setVisibility(8);
            LogUploadActivity.this.f94541j.setVisibility(0);
            LogUploadActivity.this.f94545n.setVisibility(0);
            LogUploadActivity.this.f94546o.setVisibility(8);
            LogUploadActivity.this.f94542k.setVisibility(8);
            LogUploadActivity.this.f94543l.setText("正在上传");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$c */
    public class C24868c implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f94560a;

        /* renamed from: b */
        public final /* synthetic */ File f94561b;

        public C24868c(final String val$imgObjectIds, final File val$uploadFile) {
            this.f94560a = val$imgObjectIds;
            this.f94561b = val$uploadFile;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) {
            if (object instanceof Result) {
                Result result = (Result) object;
                if (result.getStatus() == 1) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                    if (cloudDiskFile1 != null) {
                        LogUploadActivity.this.m101693P5(this.f94560a, cloudDiskFile1.getObjectId());
                    }
                } else {
                    LogUploadActivity.this.m101693P5(this.f94560a, "");
                }
            } else {
                LogUploadActivity.this.m101693P5(this.f94560a, "");
            }
            C26099e.m106604b(this.f94561b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$d */
    public class C24869d implements Observer<Boolean> {
        public C24869d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                return;
            }
            LogUploadActivity.this.f94541j.setVisibility(0);
            LogUploadActivity.this.f94546o.setVisibility(0);
            LogUploadActivity.this.f94545n.setVisibility(8);
            LogUploadActivity.this.f94542k.setVisibility(0);
            LogUploadActivity.this.f94543l.setText("上传日志完成");
            C6518a.m23606k(LogUploadActivity.this, "日志上传成功").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$e */
    public class C24870e implements Observer<List<UriFile>> {
        public C24870e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UriFile> uriFiles) {
            for (UriFile uriFile : uriFiles) {
                LogImage logImage = new LogImage();
                if (uriFile.getUri() != null) {
                    LogUploadActivity.this.f94549r.add(uriFile.getUri());
                    if (C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                        logImage.setImageType(LogImage.IMAGE_TYPE.TYPE_VIDEO.ordinal());
                    } else {
                        logImage.setImageType(LogImage.IMAGE_TYPE.TYPE_IMAGE.ordinal());
                    }
                    logImage.setImageUri(uriFile.getUri());
                    LogUploadActivity.this.f94548q.add(logImage);
                }
            }
            if (!LogUploadActivity.this.f94548q.contains(LogUploadActivity.this.f94551t)) {
                LogUploadActivity.this.f94548q.add(LogUploadActivity.this.f94551t);
            }
            LogUploadActivity.this.f94536e.setVisibility(0);
            LogUploadActivity.this.f94535d.setVisibility(8);
            LogUploadActivity.this.f94536e.m61871d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$f */
    public class C24871f implements LogImageAdapter.InterfaceC24864b {
        public C24871f() {
        }

        @Override // com.chaoxing.study.settings.log.LogImageAdapter.InterfaceC24864b
        /* renamed from: a */
        public void mo101655a(int position) {
            LogUploadActivity.this.f94548q.remove(position);
            LogUploadActivity.this.f94549r.remove(((LogImage) LogUploadActivity.this.f94548q.get(position)).getImageUri());
            LogUploadActivity.this.f94536e.m61871d();
            if (LogUploadActivity.this.f94548q.size() == 0) {
                LogUploadActivity.this.f94536e.setVisibility(8);
                LogUploadActivity.this.f94535d.setVisibility(0);
            } else {
                LogUploadActivity.this.f94536e.setVisibility(0);
                LogUploadActivity.this.f94535d.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$g */
    public class C24872g implements TopicGridView.InterfaceC15992d {
        public C24872g() {
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15992d
        /* renamed from: a */
        public void mo49206a(View v11, int position) {
            LogImage logImageM101652c = LogUploadActivity.this.f94550s.m101652c(position);
            if (logImageM101652c != null && logImageM101652c.getImageType() == LogImage.IMAGE_TYPE.TYPE_ADD.ordinal()) {
                LogUploadActivity.this.m101663J5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$h */
    public class C24873h implements TextWatcher {
        public C24873h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$i */
    public class C24874i implements CToolbar.InterfaceC8173c {
        public C24874i() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                LogUploadActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$j */
    public class ViewOnClickListenerC24875j implements View.OnClickListener {
        public ViewOnClickListenerC24875j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Throwable {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.ivImage) {
                LogUploadActivity.this.m101664R5();
            } else if (id2 == C8207R.id.btn_upload) {
                LogUploadActivity.this.m101695V5();
            } else if (id2 == C8207R.id.tvChooseTime) {
                C8162a.m31301a(LogUploadActivity.this.f94537f);
                LogUploadActivity.this.m101666T5();
            } else if (id2 == C8207R.id.tv_start) {
                C8162a.m31301a(LogUploadActivity.this.f94537f);
                LogUploadActivity.this.m101694U5(1);
            } else if (id2 == C8207R.id.tv_end) {
                C8162a.m31301a(LogUploadActivity.this.f94537f);
                LogUploadActivity.this.m101694U5(2);
            } else if (id2 == C8207R.id.btn_finish) {
                LogUploadActivity.this.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$k */
    public class C24876k implements C23499c.e {
        public C24876k() {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: a */
        public void mo56616a(int month) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: b */
        public void mo56617b(int year) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: c */
        public void mo56618c(int day) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$l */
    public class C24877l implements TimePickerView.InterfaceC23491b {

        /* renamed from: a */
        public final /* synthetic */ int f94571a;

        public C24877l(final int val$type) {
            this.f94571a = val$type;
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            int i11 = this.f94571a;
            if (i11 == 1) {
                if (LogUploadActivity.this.f94557z != null && date.getTime() > LogUploadActivity.this.f94557z.getTime()) {
                    C6518a.m23606k(LogUploadActivity.this, "请选择正确的开始时间").m23623s();
                    return;
                } else {
                    LogUploadActivity.this.f94556y = date;
                    LogUploadActivity.this.f94538g.setText(LogUploadActivity.this.f94553v.format(date));
                    return;
                }
            }
            if (i11 == 2) {
                if (LogUploadActivity.this.f94556y != null && date.getTime() < LogUploadActivity.this.f94556y.getTime()) {
                    C6518a.m23606k(LogUploadActivity.this, "请选择正确的结束时间").m23623s();
                } else {
                    LogUploadActivity.this.f94557z = date;
                    LogUploadActivity.this.f94539h.setText(LogUploadActivity.this.f94553v.format(date));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$m */
    public class C24878m implements C23499c.e {
        public C24878m() {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: a */
        public void mo56616a(int month) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: b */
        public void mo56617b(int year) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: c */
        public void mo56618c(int day) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.log.LogUploadActivity$n */
    public class C24879n implements TimePickerView.InterfaceC23491b {
        public C24879n() {
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            LogUploadActivity.this.f94555x = date;
            LogUploadActivity.this.f94537f.setText(LogUploadActivity.this.f94552u.format(date));
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f94532a = cToolbar;
        cToolbar.setTitle("上传日志");
        this.f94533b = findViewById(C8207R.id.upload_content_view);
        this.f94534c = (EditText) findViewById(C8207R.id.etContent);
        this.f94535d = (ImageView) findViewById(C8207R.id.ivImage);
        this.f94536e = (TopicGridView) findViewById(C8207R.id.imgGrid);
        this.f94537f = (TextView) findViewById(C8207R.id.tvChooseTime);
        this.f94538g = (TextView) findViewById(C8207R.id.tv_start);
        this.f94539h = (TextView) findViewById(C8207R.id.tv_end);
        this.f94540i = (Button) findViewById(C8207R.id.btn_upload);
        this.f94533b.setVisibility(0);
        this.f94541j = findViewById(C8207R.id.upload_view);
        this.f94542k = (ImageView) findViewById(C8207R.id.ivSuccess);
        this.f94543l = (AppCompatTextView) findViewById(C8207R.id.tv_upload_tip);
        this.f94544m = (AppCompatTextView) findViewById(C8207R.id.tv_upload_progress);
        this.f94545n = (ProgressBar) findViewById(C8207R.id.progress_bar);
        this.f94541j.setVisibility(8);
        this.f94546o = (Button) findViewById(C8207R.id.btn_finish);
        View viewFindViewById = findViewById(C8207R.id.upload_tips);
        this.f94547p = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f94532a.setOnActionClickListener(this.f94530C);
        this.f94535d.setOnClickListener(this.f94531D);
        this.f94534c.addTextChangedListener(this.f94529B);
        this.f94540i.setOnClickListener(this.f94531D);
        this.f94546o.setOnClickListener(this.f94531D);
        this.f94537f.setText(m101691L5());
        this.f94537f.setOnClickListener(this.f94531D);
        this.f94538g.setOnClickListener(this.f94531D);
        this.f94539h.setOnClickListener(this.f94531D);
        this.f94546o.setVisibility(8);
        this.f94538g.setText("00:00");
        this.f94539h.setText("23:59");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0075 A[Catch: IOException -> 0x0071, TRY_LEAVE, TryCatch #3 {IOException -> 0x0071, blocks: (B:33:0x006d, B:37:0x0075), top: B:41:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[SYNTHETIC] */
    /* renamed from: K5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File m101690K5(File logFile) throws Throwable {
        Throwable th2;
        FileChannel channel;
        Exception exc;
        FileChannel channel2;
        File file = new File(C39258a.m159705g(this, C39258a.f142641e, new String[0]).getDirectory().getAbsolutePath(), logFile.getName());
        FileChannel fileChannel = null;
        try {
            try {
                channel2 = new FileInputStream(logFile).getChannel();
                try {
                    channel = new FileOutputStream(file).getChannel();
                } catch (Exception e11) {
                    exc = e11;
                    channel = null;
                } catch (Throwable th3) {
                    th2 = th3;
                    channel = null;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
                return file;
            }
            try {
                channel.transferFrom(channel2, 0L, channel2.size());
                channel2.close();
                channel.close();
                return file;
            } catch (Exception e13) {
                exc = e13;
                fileChannel = channel2;
                try {
                    exc.printStackTrace();
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return file;
                } catch (Throwable th4) {
                    th2 = th4;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                            throw th2;
                        }
                    }
                    if (channel != null) {
                        throw th2;
                    }
                    channel.close();
                    throw th2;
                }
            } catch (Throwable th5) {
                th2 = th5;
                fileChannel = channel2;
                if (fileChannel != null) {
                }
                if (channel != null) {
                }
            }
        } catch (Exception e15) {
            exc = e15;
            channel = null;
        } catch (Throwable th6) {
            th2 = th6;
            channel = null;
        }
    }

    /* renamed from: L5 */
    public final String m101691L5() {
        this.f94555x = new Date();
        return new SimpleDateFormat(C37317b.f137893b).format(this.f94555x);
    }

    /* renamed from: O5 */
    public final void m101692O5() {
        LogImage logImage = new LogImage();
        this.f94551t = logImage;
        logImage.setImageType(LogImage.IMAGE_TYPE.TYPE_ADD.ordinal());
        LogImageAdapter logImageAdapter = new LogImageAdapter(this, this.f94548q);
        this.f94550s = logImageAdapter;
        logImageAdapter.m101654e(new C24871f());
        this.f94536e.setOnItemClickListener(new C24872g());
        this.f94536e.setAdpter(this.f94550s);
    }

    /* renamed from: P5 */
    public final void m101693P5(String imgObjectIds, String objectId) {
        HashMap<String, String> map = new HashMap<>();
        map.put("content", this.f94534c.getText().toString());
        String str = this.f94552u.format(this.f94555x);
        Date date = this.f94556y;
        map.put("startTimeStr", date == null ? this.f94554w.format(this.f94555x) : this.f94554w.format(date));
        Date date2 = this.f94557z;
        map.put("endTimeStr", date2 == null ? this.f94554w.format(this.f94555x) : this.f94554w.format(date2));
        map.put("dateStr", str);
        if (C33960f.m137139o(imgObjectIds)) {
            map.put("attachments", imgObjectIds);
        }
        map.put("clientLogs", objectId);
        map.put("mobileOs", "Android");
        map.put("mobileProduct", Build.MODEL);
        map.put("mobileApp", C32844p.m133655l(this));
        map.put("mobileAccess", C33960f.m137142r(this) ? "WIFI" : "MobileNetwork");
        this.f94528A.m101513d(map).observe(this, new C24869d());
    }

    /* renamed from: V5 */
    public final void m101695V5() throws Throwable {
        if (this.f94549r.isEmpty()) {
            m101696W5("");
        } else {
            m101697X5();
        }
    }

    /* renamed from: W5 */
    public final void m101696W5(String imgObjectIds) throws Throwable {
        File next;
        String str = new SimpleDateFormat("yyyyMMdd").format(this.f94555x) + ".cxlog";
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        calendar2.add(5, -6);
        Iterator<File> it = C6335d.m22918c(calendar2.getTimeInMillis(), calendar.getTimeInMillis()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Objects.equals(str, next.getName())) {
                    break;
                }
            }
        }
        if (next == null || !next.exists()) {
            m101693P5(imgObjectIds, "");
        } else {
            File fileM101690K5 = m101690K5(next);
            C10808c.m41099q().m41103D(this, new C24867b(), Uri.fromFile(fileM101690K5), new C24868c(imgObjectIds, fileM101690K5));
        }
    }

    /* renamed from: X5 */
    public final void m101697X5() {
        this.f94547p.setVisibility(0);
        C10808c.m41099q().m41108l(this, this.f94549r, new C24866a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m101663J5() {
        m101664R5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public void m101664R5() {
        AlbumSelector.m27593c().m27601d(2).m27607j(true).m27604g(10 - this.f94548q.size()).m27605h(true).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, f94527E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public void m101666T5() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        calendar2.add(5, -6);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(new Date());
        new TimePickerView.C23490a(this, new C24879n()).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY).m94382O(true).m94397d0(calendar2, calendar3).m94389V(calendar).m94383P(false).m94384Q(false).m94381N(17).m94407n0(getString(C8207R.string.pcenter_groupsetting_browseMode_time)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94395b0(new C24878m()).m94380M().m94443t();
    }

    /* renamed from: U5 */
    public final void m101694U5(int type) {
        String str;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        calendar2.add(5, -6);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(new Date());
        TimePickerView.C23490a c23490aM94381N = new TimePickerView.C23490a(this, new C24877l(type)).m94408o0(TimePickerView.Type.HOURS_MINS).m94382O(true).m94397d0(calendar2, calendar3).m94389V(calendar).m94383P(false).m94384Q(false).m94381N(17);
        if (type == 1) {
            str = "开始时间";
        } else {
            str = "结束时间";
        }
        c23490aM94381N.m94407n0(str).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94395b0(new C24876k()).m94380M().m94443t();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && data != null) {
            AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
            if (!albumResultM27595e.getSelectedList().isEmpty()) {
                UriFile.factory().mo22841d().mo22829b(this, albumResultM27595e.getSelectedList()).observe(this, new C24870e());
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_log_upload);
        this.f94528A = (SettingsViewModel) new ViewModelProvider(this).get(SettingsViewModel.class);
        initView();
        m101692O5();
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
