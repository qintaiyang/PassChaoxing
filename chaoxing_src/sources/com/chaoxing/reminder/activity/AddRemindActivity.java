package com.chaoxing.reminder.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.adapter.AttImgAdapter;
import com.chaoxing.reminder.bean.Attachment;
import com.chaoxing.reminder.bean.TopicImage;
import com.chaoxing.reminder.dialog.DateTimeDialog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yancy.imageselector.C32233a;
import com.yancy.imageselector.ImageConfig;
import com.yancy.imageselector.ImageLoader;
import com.yancy.imageselector.ImageSelectorActivity;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kr.C37255b;
import lr.ViewOnClickListenerC37550a;
import nr.C37996a;
import nr.C37999d;
import nr.C38001f;
import nr.C38002g;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AddRemindActivity extends AppCompatActivity implements View.OnClickListener, AttImgAdapter.InterfaceC23962b, AttImgAdapter.InterfaceC23963c {

    /* renamed from: B */
    public static final int f90112B = 62241;

    /* renamed from: C */
    public static final int f90113C = 62242;

    /* renamed from: D */
    public static final int f90114D = 62243;

    /* renamed from: E */
    public static final int f90115E = 62244;

    /* renamed from: A */
    public File f90116A;

    /* renamed from: a */
    public ImageView f90117a;

    /* renamed from: b */
    public ImageView f90118b;

    /* renamed from: c */
    public ImageView f90119c;

    /* renamed from: d */
    public ImageView f90120d;

    /* renamed from: e */
    public TextView f90121e;

    /* renamed from: f */
    public TextView f90122f;

    /* renamed from: g */
    public TextView f90123g;

    /* renamed from: h */
    public TextView f90124h;

    /* renamed from: i */
    public EditText f90125i;

    /* renamed from: j */
    public LinearLayout f90126j;

    /* renamed from: k */
    public LinearLayout f90127k;

    /* renamed from: l */
    public ImageView f90128l;

    /* renamed from: m */
    public ImageView f90129m;

    /* renamed from: n */
    public TextView f90130n;

    /* renamed from: o */
    public TextView f90131o;

    /* renamed from: p */
    public TextView f90132p;

    /* renamed from: q */
    public Switch f90133q;

    /* renamed from: r */
    public RecyclerView f90134r;

    /* renamed from: s */
    public String f90135s;

    /* renamed from: t */
    public Long f90136t;

    /* renamed from: u */
    public Long f90137u;

    /* renamed from: v */
    public RemindBean f90138v;

    /* renamed from: w */
    public int f90139w;

    /* renamed from: y */
    public AttImgAdapter f90141y;

    /* renamed from: x */
    public ArrayList<AttImage> f90140x = new ArrayList<>();

    /* renamed from: z */
    public CompoundButton.OnCheckedChangeListener f90142z = new C23933a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class GlideLoader implements ImageLoader {
        public GlideLoader() {
        }

        @Override // com.yancy.imageselector.ImageLoader
        public void displayImage(Context context, String str, ImageView imageView) {
            ComponentCallbacks2C5403c.m17354E(context).mo17582U(C5576h.m18372m1(C23932R.mipmap.imageselector_photo).mo18308f()).load(str).m17547m1(imageView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.AddRemindActivity$a */
    public class C23933a implements CompoundButton.OnCheckedChangeListener {
        public C23933a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            AddRemindActivity.this.f90126j.setVisibility(z11 ? 0 : 8);
            ((InputMethodManager) AddRemindActivity.this.getSystemService("input_method")).hideSoftInputFromWindow(AddRemindActivity.this.f90125i.getWindowToken(), 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.AddRemindActivity$b */
    public class C23934b implements DateTimeDialog.InterfaceC23973a {
        @Override // com.chaoxing.reminder.dialog.DateTimeDialog.InterfaceC23973a
        /* renamed from: a */
        public void mo76683a(Date date) {
            date.setSeconds(0);
            if (date.getTime() < System.currentTimeMillis()) {
                AddRemindActivity addRemindActivity = AddRemindActivity.this;
                new ViewOnClickListenerC37550a(addRemindActivity, addRemindActivity.getResources().getString(C23932R.string.remind_time_illegal));
                return;
            }
            AddRemindActivity.this.f90123g.setText(C37996a.f140406a.format(date));
            AddRemindActivity.this.f90136t = Long.valueOf(date.getTime());
            if (AddRemindActivity.this.f90136t.longValue() >= System.currentTimeMillis()) {
                AddRemindActivity.this.f90121e.setTextColor(Color.parseColor("#0099ff"));
                AddRemindActivity.this.f90123g.setTextColor(Color.parseColor("#0099ff"));
            } else {
                AddRemindActivity.this.f90121e.setTextColor(Color.parseColor("#000000"));
                AddRemindActivity.this.f90123g.setTextColor(Color.parseColor("#000000"));
            }
        }

        public C23934b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.AddRemindActivity$c */
    public class ViewOnClickListenerC23935c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f90147a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f90148b;

        public ViewOnClickListenerC23935c(int i11, PopupWindow popupWindow) {
            this.f90147a = i11;
            this.f90148b = popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AddRemindActivity.this.f90140x.remove(this.f90147a);
            AddRemindActivity.this.f90141y.m97706r(AddRemindActivity.this.f90140x);
            AddRemindActivity.this.f90141y.notifyDataSetChanged();
            this.f90148b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class FullyGridLayoutManager extends GridLayoutManager {

        /* renamed from: a */
        public int[] f90143a;

        public FullyGridLayoutManager(Context context, int i11) {
            super(context, i11);
            this.f90143a = new int[2];
        }

        /* renamed from: n */
        public final void m97654n(RecyclerView.Recycler recycler, int i11, int i12, int i13, int[] iArr) {
            if (i11 < getItemCount()) {
                try {
                    View viewForPosition = recycler.getViewForPosition(0);
                    if (viewForPosition != null) {
                        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewForPosition.getLayoutParams();
                        viewForPosition.measure(ViewGroup.getChildMeasureSpec(i12, getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i13, getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height));
                        iArr[0] = viewForPosition.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        iArr[1] = viewForPosition.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        recycler.recycleView(viewForPosition);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            int size = View.MeasureSpec.getSize(i11);
            int size2 = View.MeasureSpec.getSize(i12);
            int itemCount = getItemCount();
            int spanCount = getSpanCount();
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < itemCount; i15++) {
                m97654n(recycler, i15, View.MeasureSpec.makeMeasureSpec(i15, 0), View.MeasureSpec.makeMeasureSpec(i15, 0), this.f90143a);
                if (getOrientation() == 0) {
                    if (i15 % spanCount == 0) {
                        i13 += this.f90143a[0];
                    }
                    if (i15 == 0) {
                        i14 = this.f90143a[1];
                    }
                } else {
                    if (i15 % spanCount == 0) {
                        i14 += this.f90143a[1];
                    }
                    if (i15 == 0) {
                        i13 = this.f90143a[0];
                    }
                }
            }
            if (mode != 1073741824) {
                size = i13;
            }
            if (mode2 != 1073741824) {
                size2 = i14;
            }
            setMeasuredDimension(size, size2);
        }

        public FullyGridLayoutManager(Context context, int i11, int i12, boolean z11) {
            super(context, i11, i12, z11);
            this.f90143a = new int[2];
        }
    }

    /* renamed from: h5 */
    private void m97647h5() throws IOException {
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        File file = new File(C39258a.m159707i(this, "reminder", new String[0]).getDirectory(), "ReminderIMG/");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(C39258a.m159707i(this, "reminder", new String[0]).getDirectory(), "ReminderIMG/.nomedia");
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
            }
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd HHmmss");
        this.f90116A = new File(C39258a.m159705g(this, "image", new String[0]).getDirectory(), simpleDateFormat.format(new Date()) + C19747o.f72588d);
        Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".appFileProvider", this.f90116A);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 62241);
    }

    @Override // com.chaoxing.reminder.adapter.AttImgAdapter.InterfaceC23962b
    /* renamed from: a */
    public void mo97648a(View view, int i11) {
        Intent intent = new Intent(this, (Class<?>) ImgEditGalleryActivity.class);
        intent.putParcelableArrayListExtra("imgDatas", this.f90140x);
        intent.putExtra("curPosition", i11);
        startActivityForResult(intent, 62244);
    }

    /* renamed from: c5 */
    public void m97649c5() {
        List<AttImage> listM153210e = new C37255b(this).m153210e(this.f90138v.getId());
        if (listM153210e == null || listM153210e.size() <= 0) {
            return;
        }
        ArrayList<AttImage> arrayList = (ArrayList) listM153210e;
        this.f90140x = arrayList;
        this.f90141y.m97706r(arrayList);
    }

    /* renamed from: e5 */
    public void m97650e5() {
        C32233a.m131315b(this, new ImageConfig.Builder(new GlideLoader()).steepToolBarColor(getResources().getColor(C23932R.color.black)).titleBgColor(getResources().getColor(C23932R.color.black)).titleSubmitTextColor(getResources().getColor(C23932R.color.white)).titleTextColor(getResources().getColor(C23932R.color.white)).mutiSelect().mutiSelectMaxSize(9).build(this));
    }

    /* renamed from: f5 */
    public void m97651f5(int i11) {
        C37255b c37255b = new C37255b(this);
        c37255b.m153207b(i11);
        ArrayList<AttImage> arrayList = this.f90140x;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Iterator<AttImage> it = this.f90140x.iterator();
        while (it.hasNext()) {
            it.next().setReminderId(i11);
        }
        c37255b.m153209d(this.f90140x);
    }

    /* renamed from: g5 */
    public void m97652g5() {
        Date date = new Date(this.f90136t.longValue());
        date.setSeconds(0);
        new DateTimeDialog(this, date, new C23934b()).show();
    }

    public void initView() {
        this.f90117a = (ImageView) findViewById(C23932R.id.actionbar_iv_left);
        this.f90118b = (ImageView) findViewById(C23932R.id.iv_camera_use);
        this.f90119c = (ImageView) findViewById(C23932R.id.iv_voice_use);
        this.f90120d = (ImageView) findViewById(C23932R.id.iv_picker_pic);
        this.f90121e = (TextView) findViewById(C23932R.id.actionbar_tv_right);
        this.f90122f = (TextView) findViewById(C23932R.id.actionbar_tv_mid);
        this.f90123g = (TextView) findViewById(C23932R.id.tv_time_happen);
        this.f90124h = (TextView) findViewById(C23932R.id.repeat_time);
        this.f90125i = (EditText) findViewById(C23932R.id.et_remind_content);
        this.f90133q = (Switch) findViewById(C23932R.id.time_switch);
        this.f90126j = (LinearLayout) findViewById(C23932R.id.time_picker_zone);
        this.f90127k = (LinearLayout) findViewById(C23932R.id.edit_reminder_att_container);
        this.f90128l = (ImageView) findViewById(C23932R.id.attachment_img_iv);
        this.f90129m = (ImageView) findViewById(C23932R.id.att_delete_iv);
        this.f90130n = (TextView) findViewById(C23932R.id.att_title_tv);
        this.f90131o = (TextView) findViewById(C23932R.id.att_content_tv);
        this.f90132p = (TextView) findViewById(C23932R.id.att_from_tv);
        this.f90134r = (RecyclerView) findViewById(C23932R.id.add_img_container);
        this.f90117a.setOnClickListener(this);
        this.f90118b.setOnClickListener(this);
        this.f90119c.setOnClickListener(this);
        this.f90120d.setOnClickListener(this);
        this.f90121e.setOnClickListener(this);
        this.f90123g.setOnClickListener(this);
        this.f90124h.setOnClickListener(this);
        this.f90133q.setOnCheckedChangeListener(this.f90142z);
        this.f90121e.setText(getResources().getString(C23932R.string.remind_save));
        this.f90134r.setLayoutManager(new FullyGridLayoutManager(this, 4));
        AttImgAdapter attImgAdapter = new AttImgAdapter(this, this.f90140x);
        this.f90141y = attImgAdapter;
        attImgAdapter.m97707s(this);
        this.f90141y.m97708t(this);
        this.f90134r.setAdapter(this.f90141y);
    }

    @Override // com.chaoxing.reminder.adapter.AttImgAdapter.InterfaceC23963c
    /* renamed from: m */
    public void mo97653m(View view, int i11) {
        PopupWindow popupWindow = new PopupWindow();
        TextView textView = new TextView(this);
        textView.setText("删除");
        textView.setHeight((int) C6514d.m23592a(this, 14.0f));
        textView.setBackgroundResource(C23932R.drawable.reminder_att_pic_del);
        textView.setTextColor(-1);
        popupWindow.setContentView(textView);
        popupWindow.setWidth((int) C6514d.m23592a(this, 54.0f));
        popupWindow.setHeight(-2);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        popupWindow.showAtLocation(view, 0, iArr[0] + 70, iArr[1] - 70);
        textView.setOnClickListener(new ViewOnClickListenerC23935c(i11, popupWindow));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        ArrayList<AttImage> parcelableArrayListExtra;
        super.onActivityResult(i11, i12, intent);
        if (i11 == 62243) {
            if (intent != null) {
                this.f90137u = Long.valueOf(intent.getLongExtra("repeatTime", 0L));
                this.f90124h.setText(intent.getStringExtra("repeatName"));
                return;
            }
            return;
        }
        if (i11 == 62241) {
            if (i12 == -1 && this.f90116A.exists()) {
                this.f90140x.add(new AttImage(0, 0, 0, this.f90116A.getPath(), ""));
                this.f90141y.m97706r(this.f90140x);
                return;
            }
            return;
        }
        if (i11 == 1002 && i12 == -1 && intent != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(ImageSelectorActivity.f124275h);
            if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                Iterator<String> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    this.f90140x.add(new AttImage(0, 0, 0, it.next(), ""));
                }
                this.f90141y.m97706r(this.f90140x);
                return;
            }
            return;
        }
        if (i11 == 62244 && intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("imgDatasBack")) != null) {
            this.f90140x = parcelableArrayListExtra;
            this.f90141y.m97706r(parcelableArrayListExtra);
            this.f90141y.notifyDataSetChanged();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C23932R.id.actionbar_iv_left) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f90125i.getWindowToken(), 0);
            finish();
        } else if (id2 == C23932R.id.iv_camera_use) {
            m97647h5();
        } else if (id2 == C23932R.id.iv_picker_pic) {
            m97650e5();
        } else if (id2 != C23932R.id.iv_voice_use) {
            if (id2 == C23932R.id.tv_time_happen) {
                m97652g5();
            } else if (id2 == C23932R.id.actionbar_tv_right) {
                if (this.f90133q.isChecked() && this.f90136t.longValue() < System.currentTimeMillis()) {
                    new ViewOnClickListenerC37550a(this, getResources().getString(C23932R.string.remind_time_illegal));
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                int i11 = this.f90139w;
                if (1 == i11) {
                    RemindBean remindBean = new RemindBean(0, Long.valueOf(System.currentTimeMillis()), this.f90136t, this.f90137u, this.f90125i.getText().toString(), 0);
                    remindBean.setNeedNoti(this.f90133q.isChecked() ? 1 : 0);
                    remindBean.setLocalImgs(this.f90140x);
                    Intent intent = new Intent();
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("reminder", remindBean);
                    intent.putExtras(bundle);
                    setResult(-1, intent);
                } else if (2 != i11 && 3 != i11) {
                    C38002g c38002g = new C38002g(this);
                    RemindBean remindBean2 = new RemindBean(0, Long.valueOf(System.currentTimeMillis()), this.f90136t, this.f90137u, this.f90125i.getText().toString().trim(), 0);
                    remindBean2.setNoteJsonString(this.f90135s);
                    remindBean2.setNeedNoti(this.f90133q.isChecked() ? 1 : 0);
                    remindBean2.setLocalImgs(this.f90140x);
                    if (!this.f90133q.isChecked()) {
                        remindBean2.setHappenTime(Long.valueOf(System.currentTimeMillis()));
                    }
                    this.f90138v = c38002g.m156529m(remindBean2);
                    setResult(-1, new Intent());
                } else {
                    this.f90138v.setHappenTime(this.f90136t);
                    RemindBean remindBean3 = this.f90138v;
                    remindBean3.setCreatTime(remindBean3.getCreatTime());
                    this.f90138v.setRemindTime(this.f90137u);
                    this.f90138v.setIsRead(0);
                    this.f90138v.setRemindContent(this.f90125i.getText().toString().trim());
                    this.f90138v.setNeedNoti(this.f90133q.isChecked() ? 1 : 0);
                    this.f90138v.setLocalImgs(this.f90140x);
                    if (!this.f90133q.isChecked()) {
                        this.f90138v.setHappenTime(Long.valueOf(System.currentTimeMillis()));
                    }
                    new C38002g(this).m156531o(this.f90138v);
                }
                RemindBean remindBean4 = this.f90138v;
                if (remindBean4 != null) {
                    m97651f5(remindBean4.getId());
                }
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f90125i.getWindowToken(), 0);
                finish();
            } else if (id2 == C23932R.id.repeat_time) {
                startActivityForResult(new Intent(this, (Class<?>) RepeatChooseActivity.class), f90114D);
            } else if (id2 == C23932R.id.att_delete_iv) {
                this.f90135s = "";
                this.f90127k.removeAllViews();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z11;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_new_remind);
        initView();
        this.f90135s = getIntent().getStringExtra("attachmentJson");
        this.f90139w = getIntent().getIntExtra("fromFlag", 0);
        RemindBean remindBean = (RemindBean) getIntent().getParcelableExtra("remind");
        this.f90138v = remindBean;
        if (remindBean != null) {
            this.f90136t = remindBean.getHappenTime();
            this.f90137u = this.f90138v.getRemindTime();
            this.f90125i.setText(this.f90138v.getRemindContent());
            this.f90125i.setSelection(this.f90138v.getRemindContent().length());
            this.f90123g.setText(C37996a.f140406a.format(new Date(this.f90138v.getHappenTime().longValue())));
            this.f90124h.setText(C37999d.m156514b(this, this.f90137u));
            this.f90135s = this.f90138v.getNoteJsonString();
            this.f90121e.setTextColor(Color.parseColor("#0099ff"));
            this.f90123g.setTextColor(Color.parseColor("#0099ff"));
            Switch r12 = this.f90133q;
            if (this.f90138v.getNeedNoti() == 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            r12.setChecked(z11);
            m97649c5();
        } else {
            Date date = new Date();
            date.setSeconds(0);
            this.f90136t = Long.valueOf(date.getTime() + C37996a.f140408c.longValue());
            this.f90123g.setText(C37996a.f140406a.format(new Date(this.f90136t.longValue())));
            this.f90124h.setText(getResources().getString(C23932R.string.remind_never));
            this.f90137u = 0L;
            this.f90121e.setTextColor(Color.parseColor("#0099ff"));
            this.f90123g.setTextColor(Color.parseColor("#0099ff"));
        }
        int i11 = this.f90139w;
        if (2 == i11) {
            this.f90122f.setText(C6929b.f21821g);
        } else if (3 == i11) {
            this.f90122f.setText(getResources().getString(C23932R.string.remind_update));
        } else {
            this.f90122f.setText(getResources().getString(C23932R.string.remind_new_event));
        }
        if (!TextUtils.isEmpty(this.f90135s)) {
            this.f90127k.removeAllViews();
            View viewInflate = LayoutInflater.from(this).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C23932R.id.att_title_tv);
            TextView textView2 = (TextView) viewInflate.findViewById(C23932R.id.att_content_tv);
            TextView textView3 = (TextView) viewInflate.findViewById(C23932R.id.att_from_tv);
            ImageView imageView = (ImageView) viewInflate.findViewById(C23932R.id.att_img_iv);
            ((ImageView) viewInflate.findViewById(C23932R.id.att_delete_iv)).setOnClickListener(this);
            Attachment attachmentFromJson = Attachment.getAttachmentFromJson(this.f90135s);
            if (attachmentFromJson.getAttachmentType() == 1) {
                String title = attachmentFromJson.getAtt_topic().getTitle();
                String content = attachmentFromJson.getAtt_topic().getContent();
                List<String> images = attachmentFromJson.getAtt_topic().getImages();
                if (images != null && images.size() > 0 && !TextUtils.isEmpty(images.get(0))) {
                    imageView.setVisibility(0);
                    C38001f.m156516a(this, imageView, images.get(0));
                } else {
                    imageView.setVisibility(8);
                }
                if (TextUtils.isEmpty(title)) {
                    title = "话题";
                }
                textView.setText(title);
                textView2.setText(content);
                textView3.setText("来自-" + attachmentFromJson.getAtt_topic().getAtt_group().getName() + "-小组");
                this.f90127k.addView(viewInflate);
            } else if (attachmentFromJson.getAttachmentType() == 2) {
                String title2 = attachmentFromJson.getAtt_note().getTitle();
                String contentTxt = attachmentFromJson.getAtt_note().getContentTxt();
                List<String> images2 = attachmentFromJson.getAtt_note().getImages();
                if (images2 != null && images2.size() > 0 && !TextUtils.isEmpty(images2.get(0))) {
                    imageView.setVisibility(0);
                    C38001f.m156516a(this, imageView, images2.get(0));
                } else {
                    imageView.setVisibility(8);
                }
                if (TextUtils.isEmpty(title2)) {
                    title2 = "笔记";
                }
                textView.setText(title2);
                textView2.setText(contentTxt);
                textView3.setText("来自—" + attachmentFromJson.getAtt_note().getCreatorName() + "-的笔记");
                this.f90127k.addView(viewInflate);
            } else if (attachmentFromJson.getAttachmentType() == 8) {
                String title3 = attachmentFromJson.getAtt_notice().getTitle();
                String content2 = attachmentFromJson.getAtt_notice().getContent();
                List<TopicImage> imgs = attachmentFromJson.getAtt_notice().getImgs();
                if (imgs != null && imgs.size() > 0 && !TextUtils.isEmpty(imgs.get(0).getImgUrl())) {
                    imageView.setVisibility(0);
                    C38001f.m156516a(this, imageView, imgs.get(0).getImgUrl());
                } else {
                    imageView.setVisibility(8);
                }
                if (TextUtils.isEmpty(title3)) {
                    title3 = "通知";
                }
                textView.setText(title3);
                textView2.setText(content2);
                textView3.setText("来自通知");
                imageView.setVisibility(8);
                this.f90127k.addView(viewInflate);
            }
        }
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
