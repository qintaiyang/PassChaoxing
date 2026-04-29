package com.chaoxing.reminder.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.bean.Attachment;
import com.chaoxing.reminder.bean.TopicImage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kr.C37255b;
import mr.C37805b;
import nr.C37996a;
import nr.C37999d;
import nr.C38001f;
import nr.C38002g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RemindDetailActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f90216a;

    /* renamed from: b */
    public ImageView f90217b;

    /* renamed from: c */
    public LinearLayout f90218c;

    /* renamed from: d */
    public LinearLayout f90219d;

    /* renamed from: e */
    public LinearLayout f90220e;

    /* renamed from: f */
    public LinearLayout f90221f;

    /* renamed from: g */
    public TextView f90222g;

    /* renamed from: h */
    public TextView f90223h;

    /* renamed from: i */
    public TextView f90224i;

    /* renamed from: j */
    public TextView f90225j;

    /* renamed from: k */
    public TextView f90226k;

    /* renamed from: l */
    public TextView f90227l;

    /* renamed from: m */
    public Button f90228m;

    /* renamed from: n */
    public Button f90229n;

    /* renamed from: o */
    public RemindBean f90230o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$a */
    public class ViewOnClickListenerC23950a implements View.OnClickListener {
        public ViewOnClickListenerC23950a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b c37805bM155475a = C37805b.m155475a();
            RemindDetailActivity remindDetailActivity = RemindDetailActivity.this;
            c37805bM155475a.m155476b(remindDetailActivity, remindDetailActivity.f90230o.getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$b */
    public class ViewOnClickListenerC23951b implements View.OnClickListener {
        public ViewOnClickListenerC23951b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b c37805bM155475a = C37805b.m155475a();
            RemindDetailActivity remindDetailActivity = RemindDetailActivity.this;
            c37805bM155475a.m155476b(remindDetailActivity, remindDetailActivity.f90230o.getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$c */
    public class ViewOnClickListenerC23952c implements View.OnClickListener {
        public ViewOnClickListenerC23952c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b c37805bM155475a = C37805b.m155475a();
            RemindDetailActivity remindDetailActivity = RemindDetailActivity.this;
            c37805bM155475a.m155476b(remindDetailActivity, remindDetailActivity.f90230o.getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$d */
    public class ViewOnClickListenerC23953d implements View.OnClickListener {
        public ViewOnClickListenerC23953d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b c37805bM155475a = C37805b.m155475a();
            RemindDetailActivity remindDetailActivity = RemindDetailActivity.this;
            c37805bM155475a.m155477c(remindDetailActivity, remindDetailActivity.f90230o.getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$e */
    public class DialogInterfaceOnClickListenerC23954e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23954e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$f */
    public class DialogInterfaceOnClickListenerC23955f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23955f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            RemindDetailActivity.this.m97693Q4();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$g */
    public class ViewOnClickListenerC23956g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f90237a;

        public ViewOnClickListenerC23956g(List list) {
            this.f90237a = list;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList<String> arrayList;
            NBSActionInstrumentation.onClickEventEnter(view);
            int iIntValue = ((Integer) view.getTag(C23932R.string.app_name)).intValue();
            List list = this.f90237a;
            if (list != null && list.size() > 0) {
                arrayList = new ArrayList<>();
                Iterator it = this.f90237a.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AttImage) it.next()).getLocalUrl());
                }
            } else {
                arrayList = null;
            }
            Intent intent = new Intent(RemindDetailActivity.this, (Class<?>) ImgDetailGalleryActivity.class);
            intent.putStringArrayListExtra("imgUrls", arrayList);
            intent.putExtra("curPosition", iIntValue);
            RemindDetailActivity.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.activity.RemindDetailActivity$h */
    public class ViewOnTouchListenerC23957h implements View.OnTouchListener {

        /* renamed from: a */
        public int f90239a = 0;

        /* renamed from: b */
        public int f90240b = 0;

        /* renamed from: c */
        public int f90241c = 0;

        public ViewOnTouchListenerC23957h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int i11 = this.f90239a + 1;
                this.f90239a = i11;
                if (i11 == 1) {
                    this.f90240b = (int) System.currentTimeMillis();
                } else if (i11 == 2) {
                    int iCurrentTimeMillis = (int) System.currentTimeMillis();
                    this.f90241c = iCurrentTimeMillis;
                    if (iCurrentTimeMillis - this.f90240b < 1000 && RemindDetailActivity.this.f90230o.isRead == 0) {
                        Intent intent = new Intent(RemindDetailActivity.this, (Class<?>) AddRemindActivity.class);
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("remind", RemindDetailActivity.this.f90230o);
                        intent.putExtras(bundle);
                        intent.putExtra("fromFlag", 3);
                        RemindDetailActivity.this.startActivity(intent);
                        RemindDetailActivity.this.finish();
                    }
                    this.f90239a = 0;
                    this.f90240b = 0;
                    this.f90241c = 0;
                }
            }
            return true;
        }
    }

    /* renamed from: Q4 */
    public void m97693Q4() {
        new C38002g(this).m156520d(this.f90230o);
        finish();
    }

    /* renamed from: T4 */
    public void m97694T4() {
        List<AttImage> listM153210e = new C37255b(this).m153210e(this.f90230o.getId());
        if (listM153210e == null || listM153210e.size() <= 0) {
            return;
        }
        int size = listM153210e.size();
        ImageView[] imageViewArr = new ImageView[size];
        for (int i11 = 0; i11 < listM153210e.size(); i11++) {
            ImageView imageView = new ImageView(this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 0, 0, 10);
            imageView.setLayoutParams(layoutParams);
            C38001f.m156516a(this, imageView, listM153210e.get(i11).getLocalUrl());
            imageViewArr[i11] = imageView;
            this.f90220e.addView(imageView, layoutParams);
        }
        for (int i12 = 0; i12 <= size - 1; i12++) {
            imageViewArr[i12].setTag(C23932R.string.app_name, Integer.valueOf(i12));
            imageViewArr[i12].setOnClickListener(new ViewOnClickListenerC23956g(listM153210e));
        }
    }

    /* renamed from: U4 */
    public void m97695U4() {
        new AlertDialog.Builder(this).setTitle("提示").setMessage("真的要删除该提醒吗？").setPositiveButton(C7649b.f24733I, new DialogInterfaceOnClickListenerC23955f()).setNegativeButton(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC23954e()).show();
    }

    public void initView() {
        this.f90216a = (ImageView) findViewById(C23932R.id.actionbar_iv_left);
        this.f90217b = (ImageView) findViewById(C23932R.id.actionbar_iv_add);
        this.f90223h = (TextView) findViewById(C23932R.id.actionbar_tv_right);
        this.f90222g = (TextView) findViewById(C23932R.id.actionbar_tv_mid);
        this.f90224i = (TextView) findViewById(C23932R.id.detail_time_happen);
        this.f90226k = (TextView) findViewById(C23932R.id.detail_happen_time_hint);
        this.f90225j = (TextView) findViewById(C23932R.id.repeat_reminde);
        this.f90227l = (TextView) findViewById(C23932R.id.detail_remind_content);
        this.f90219d = (LinearLayout) findViewById(C23932R.id.detail_noti_time_zone);
        this.f90218c = (LinearLayout) findViewById(C23932R.id.detail_att_container);
        this.f90220e = (LinearLayout) findViewById(C23932R.id.detail_img_container);
        this.f90221f = (LinearLayout) findViewById(C23932R.id.detail_all_content);
        this.f90228m = (Button) findViewById(C23932R.id.remind_delete);
        this.f90229n = (Button) findViewById(C23932R.id.set_done);
        this.f90223h.setVisibility(4);
        this.f90217b.setVisibility(0);
        this.f90217b.setImageResource(C23932R.mipmap.reminder_share_img);
        this.f90222g.setText(getResources().getString(C23932R.string.remind_detail));
        this.f90216a.setOnClickListener(this);
        this.f90217b.setOnClickListener(this);
        this.f90228m.setOnClickListener(this);
        this.f90229n.setOnClickListener(this);
        this.f90221f.setOnClickListener(this);
        m97694T4();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C23932R.id.actionbar_iv_left) {
            finish();
        } else if (id2 == C23932R.id.remind_delete) {
            m97695U4();
        } else if (id2 == C23932R.id.set_done) {
            C38002g c38002g = new C38002g(this);
            if (this.f90230o.getRemindTime().longValue() > 0) {
                c38002g.m156529m(new RemindBean(0, Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.f90230o.getHappenTime().longValue() + this.f90230o.getRemindTime().longValue()), this.f90230o.getRemindTime(), this.f90230o.getRemindContent(), 0));
            }
            c38002g.m156522f(this.f90230o, 1);
            finish();
        } else if (id2 == C23932R.id.actionbar_iv_add) {
            C37805b.m155475a().m155480f(this, this.f90230o);
        } else if (id2 == C23932R.id.detail_all_content && this.f90230o.isRead == 0) {
            Intent intent = new Intent(this, (Class<?>) AddRemindActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("remind", this.f90230o);
            intent.putExtras(bundle);
            intent.putExtra("fromFlag", 3);
            startActivity(intent);
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int i11;
        int i12;
        Resources resources;
        int i13;
        String str;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_remind_detail);
        this.f90230o = (RemindBean) getIntent().getParcelableExtra("remind");
        initView();
        RemindBean remindBean = this.f90230o;
        if (remindBean != null) {
            Button button = this.f90229n;
            if (remindBean.isRead == 1) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            button.setVisibility(i11);
            this.f90227l.setText(this.f90230o.getRemindContent());
            LinearLayout linearLayout = this.f90219d;
            if (this.f90230o.getNeedNoti() == 0) {
                i12 = 8;
            } else {
                i12 = 0;
            }
            linearLayout.setVisibility(i12);
            this.f90225j.setText(C37999d.m156514b(this, this.f90230o.getRemindTime()));
            if (System.currentTimeMillis() > this.f90230o.getHappenTime().longValue()) {
                resources = getResources();
                i13 = C23932R.color.detailTimeColor;
            } else {
                resources = getResources();
                i13 = C23932R.color.contentTextColor;
            }
            int color = resources.getColor(i13);
            this.f90226k.setTextColor(color);
            this.f90224i.setTextColor(color);
            TextView textView = this.f90224i;
            if (0 != this.f90230o.getHappenTime().longValue()) {
                str = C37996a.f140406a.format(new Date(this.f90230o.getHappenTime().longValue()));
            } else {
                str = "未知";
            }
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(this.f90230o.getNoteJsonString())) {
            this.f90218c.removeAllViews();
            View viewInflate = LayoutInflater.from(this).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
            TextView textView2 = (TextView) viewInflate.findViewById(C23932R.id.att_title_tv);
            TextView textView3 = (TextView) viewInflate.findViewById(C23932R.id.att_content_tv);
            TextView textView4 = (TextView) viewInflate.findViewById(C23932R.id.att_from_tv);
            ImageView imageView = (ImageView) viewInflate.findViewById(C23932R.id.att_img_iv);
            ((ImageView) viewInflate.findViewById(C23932R.id.att_delete_iv)).setVisibility(8);
            Attachment attachmentFromJson = Attachment.getAttachmentFromJson(this.f90230o.getNoteJsonString());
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
                textView2.setText(title);
                textView3.setText(content);
                textView4.setText("来自-" + attachmentFromJson.getAtt_topic().getAtt_group().getName() + "-小组");
                this.f90218c.addView(viewInflate);
                viewInflate.setOnClickListener(new ViewOnClickListenerC23950a());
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
                textView2.setText(title2);
                textView3.setText(contentTxt);
                textView4.setText("来自—" + attachmentFromJson.getAtt_note().getCreatorName() + "-的笔记");
                this.f90218c.addView(viewInflate);
                viewInflate.setOnClickListener(new ViewOnClickListenerC23951b());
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
                textView2.setText(title3);
                textView3.setText(content2);
                textView4.setText("来自通知");
                imageView.setVisibility(8);
                this.f90218c.addView(viewInflate);
                viewInflate.setOnClickListener(new ViewOnClickListenerC23952c());
            } else if (attachmentFromJson.getAttachmentType() == 66) {
                View viewInflate2 = LayoutInflater.from(this).inflate(C23932R.layout.layout_att_live, (ViewGroup) null);
                ((TextView) viewInflate2.findViewById(C23932R.id.att_live_anchor)).setText(attachmentFromJson.getAtt_live().getUserName());
                this.f90218c.addView(viewInflate2);
                viewInflate2.setOnClickListener(new ViewOnClickListenerC23953d());
            }
        }
        new C38002g(this).m156528l(this.f90230o.getId(), 0);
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
