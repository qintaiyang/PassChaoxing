package com.chaoxing.mobile.mobileoa.schedule;

import ae.C0133a;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttScheduleInfo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17260l;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17262n;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17263o;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import ne.C37913i;
import ne.C37914j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleDetailActivity extends BaseActivity implements View.OnClickListener, DialogC17260l.b, DialogC17263o.a, DialogC17262n.b {

    /* renamed from: A */
    public DialogC17262n f61504A;

    /* renamed from: B */
    public DialogC17260l f61505B;

    /* renamed from: C */
    public boolean f61506C;

    /* renamed from: D */
    public boolean f61507D;

    /* renamed from: a */
    public Button f61508a;

    /* renamed from: b */
    public Button f61509b;

    /* renamed from: c */
    public Button f61510c;

    /* renamed from: d */
    public ImageView f61511d;

    /* renamed from: e */
    public ImageView f61512e;

    /* renamed from: f */
    public RelativeLayout f61513f;

    /* renamed from: g */
    public RelativeLayout f61514g;

    /* renamed from: h */
    public RelativeLayout f61515h;

    /* renamed from: i */
    public RelativeLayout f61516i;

    /* renamed from: j */
    public TextView f61517j;

    /* renamed from: k */
    public TextView f61518k;

    /* renamed from: l */
    public TextView f61519l;

    /* renamed from: m */
    public TextView f61520m;

    /* renamed from: n */
    public EditText f61521n;

    /* renamed from: o */
    public EditText f61522o;

    /* renamed from: p */
    public ImageView f61523p;

    /* renamed from: q */
    public ImageView f61524q;

    /* renamed from: r */
    public ScrollView f61525r;

    /* renamed from: s */
    public AttachmentViewLayout f61526s;

    /* renamed from: u */
    public int f61528u;

    /* renamed from: v */
    public int f61529v;

    /* renamed from: x */
    public String f61531x;

    /* renamed from: y */
    public String f61532y;

    /* renamed from: z */
    public DialogC17263o f61533z;

    /* renamed from: t */
    public ScheduleInfo f61527t = new ScheduleInfo();

    /* renamed from: w */
    public List<Attachment> f61530w = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$a */
    public class RunnableC17210a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$msgTitle;

        public RunnableC17210a(final String val$msgTitle) {
            this.val$msgTitle = val$msgTitle;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            float width = ScheduleDetailActivity.this.f61521n.getWidth() - C6514d.m23592a(ScheduleDetailActivity.this, 20.0f);
            float textSize = ScheduleDetailActivity.this.f61521n.getTextSize();
            if (ScheduleDetailActivity.this.m66727T4(this.val$msgTitle, textSize) < width) {
                ScheduleDetailActivity.this.f61521n.setText(this.val$msgTitle);
                ScheduleDetailActivity.this.f61521n.setSelection(this.val$msgTitle.length());
            } else {
                int i11 = 15;
                while (true) {
                    if (i11 >= this.val$msgTitle.length()) {
                        break;
                    }
                    if (ScheduleDetailActivity.this.m66727T4(this.val$msgTitle.substring(0, i11) + C35212b.f133044f, textSize) > width) {
                        EditText editText = ScheduleDetailActivity.this.f61521n;
                        StringBuilder sb2 = new StringBuilder();
                        int i12 = i11 - 1;
                        sb2.append(this.val$msgTitle.substring(0, i12));
                        sb2.append(C35212b.f133044f);
                        editText.setText(sb2.toString());
                        ScheduleDetailActivity.this.f61521n.setSelection((this.val$msgTitle.substring(0, i12) + C35212b.f133044f).length());
                        break;
                    }
                    i11++;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$b */
    public class ViewOnClickListenerC17211b implements View.OnClickListener {
        public ViewOnClickListenerC17211b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ScheduleDetailActivity.this.f61522o.setFocusable(true);
            ScheduleDetailActivity.this.f61522o.setFocusableInTouchMode(true);
            ScheduleDetailActivity.this.f61522o.requestFocus();
            ScheduleDetailActivity scheduleDetailActivity = ScheduleDetailActivity.this;
            scheduleDetailActivity.m66730W4(scheduleDetailActivity.f61522o);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$c */
    public class DialogInterfaceOnClickListenerC17212c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17212c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$d */
    public class DialogInterfaceOnClickListenerC17213d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17213d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ScheduleDetailActivity.this.finish();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$e */
    public class DialogInterfaceOnClickListenerC17214e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17214e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$f */
    public class DialogInterfaceOnClickListenerC17215f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17215f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intent = new Intent();
            intent.putExtra("FORWARD_SCHEDULE_STATE", false);
            ScheduleDetailActivity.this.setResult(-1, intent);
            ScheduleDetailActivity.this.finish();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$g */
    public class C17216g implements AttachmentViewLayout.InterfaceC8394i {
        public C17216g() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8394i
        /* renamed from: a */
        public void mo31955a(Attachment attachment) {
            ScheduleDetailActivity scheduleDetailActivity = ScheduleDetailActivity.this;
            scheduleDetailActivity.f61531x = "";
            scheduleDetailActivity.f61530w.remove(attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$h */
    public class C17217h implements AttachmentViewLayout.InterfaceC8392g {
        public C17217h() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8392g
        /* renamed from: a */
        public void mo31953a(boolean supported, AttachmentView attachmentView) {
            AttNote att_note;
            Attachment attachment = attachmentView.getAttachment();
            int attachmentType = attachment.getAttachmentType();
            if (attachmentType == 8) {
                C37913i.m155958S(ScheduleDetailActivity.this, attachment);
                return;
            }
            if (attachmentType == 2 && (att_note = attachment.getAtt_note()) != null) {
                Intent intent = new Intent(ScheduleDetailActivity.this, (Class<?>) ShowNoteActivity.class);
                intent.putExtra(C10883e.f36843a, C10883e.f36891y);
                intent.putExtra("notebookCid", att_note.getNoteBookCid());
                intent.putExtra("notebookName", att_note.getNoteBookName());
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, att_note.isCooperateNote());
                intent.putExtra("noteId", att_note.getCid());
                ScheduleDetailActivity.this.startActivity(intent);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleDetailActivity$i */
    public class RunnableC17218i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17218i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ((InputMethodManager) ScheduleDetailActivity.this.getSystemService("input_method")).toggleSoftInput(0, 2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17260l.b
    /* renamed from: V0 */
    public void mo66729V0(long j11, boolean z11, long j12) {
        this.f61507D = true;
        if (j11 != 0) {
            this.f61527t.setHappentime(j11);
            this.f61518k.setText(C17268t.m66918a(this, j11));
        } else {
            this.f61527t.setHappentime(j11);
            this.f61518k.setText(getResources().getString(C8207R.string.schedule_unset));
        }
        this.f61527t.setRemindtime(j12);
        this.f61527t.setRemindState(z11 ? 1 : 0);
        this.f61527t.setReadstate(0);
    }

    /* renamed from: T4 */
    public float m66727T4(String text, float textSize) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(textSize);
        return textPaint.measureText(text);
    }

    /* renamed from: W4 */
    public void m66730W4(EditText et2) {
        new Handler().postDelayed(new RunnableC17218i(), 300L);
    }

    /* renamed from: X4 */
    public String m66731X4(String str) {
        return str != null ? Pattern.compile("\\s*|\t|\r|\n").matcher(str).replaceAll("") : "";
    }

    /* renamed from: a5 */
    public void m66732a5() {
        int iM66802L;
        ScheduleLabelInfo scheduleLabelInfoM66837s;
        if (C26117w.m106865q(this.f61521n.getText().toString().trim())) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.schedule_title_empty_tip)).m23623s();
            return;
        }
        if (!C26117w.m106865q(this.f61527t.getLable()) && (scheduleLabelInfoM66837s = C17255g.m66790i(this).m66837s(this.f61527t.getLable(), AccountManager.m97946E().m97969F().getUid())) != null) {
            this.f61527t.setLableId(scheduleLabelInfoM66837s.getSid());
        }
        if (this.f61529v != 0) {
            this.f61527t.setCreattime(System.currentTimeMillis());
        }
        if (!this.f61507D && this.f61527t.getHappentime() == 0 && this.f61529v == 0 && !C26117w.m106852d(this.f61521n.getText().toString().trim(), this.f61527t.getTitle())) {
            try {
                this.f61527t.setHappentime(C17268t.m66926i(this.f61521n.getText().toString().trim()));
            } catch (Exception unused) {
                this.f61527t.setHappentime(0L);
            }
        }
        this.f61527t.setTitle(this.f61521n.getText().toString().trim());
        this.f61527t.setContent(this.f61522o.getText().toString().trim());
        this.f61527t.setAttContent(this.f61531x);
        int i11 = this.f61529v;
        if (i11 == 0) {
            C17266r.m66897e(this).m66905i(this.f61527t);
        } else if (i11 == 1) {
            MobclickAgent.onEvent(getApplicationContext(), "addTODO");
            C17270v.m66930a();
            this.f61527t.setAccount(AccountManager.m97946E().m97969F().getUid());
            C17266r.m66897e(this).m66904h(this, this.f61527t);
            C6518a.m23606k(this, getResources().getString(C8207R.string.schedule_add_success)).m23623s();
        } else if (i11 == -1) {
            MobclickAgent.onEvent(getApplicationContext(), "addTODO");
            C17270v.m66930a();
            this.f61527t.setTitle(this.f61521n.getText().toString());
            this.f61527t.setContent(this.f61522o.getText().toString());
            this.f61527t.setAccount(AccountManager.m97946E().m97969F().getUid());
            this.f61527t.setAttContent(this.f61531x);
            C17266r.m66897e(this).m66904h(this, this.f61527t);
            C6518a.m23606k(this, getResources().getString(C8207R.string.schedule_add_success)).m23623s();
        } else if (i11 == -2) {
            MobclickAgent.onEvent(getApplicationContext(), "addTODO");
            C17270v.m66930a();
            if (this.f61527t.lableId != 0) {
                ScheduleLabelInfo scheduleLabelInfo = new ScheduleLabelInfo(this.f61527t.getLable());
                scheduleLabelInfo.setCreattime(System.currentTimeMillis());
                iM66802L = C17255g.m66790i(this).m66802L(scheduleLabelInfo);
            } else {
                iM66802L = 0;
            }
            this.f61527t.setTitle(this.f61521n.getText().toString());
            this.f61527t.setContent(this.f61522o.getText().toString());
            this.f61527t.setAccount(AccountManager.m97946E().m97969F().getUid());
            this.f61527t.setAttContent(this.f61531x);
            this.f61527t.setLableId(iM66802L);
            C17266r.m66897e(this).m66904h(this, this.f61527t);
            C6518a.m23606k(this, getResources().getString(C8207R.string.schedule_add_success)).m23623s();
        }
        Intent intent = new Intent();
        intent.putExtra("FORWARD_SCHEDULE_STATE", true);
        setResult(-1, intent);
        finish();
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17262n.b
    /* renamed from: b2 */
    public void mo66733b2(int labelSId, String label) {
        this.f61527t.setLableId(labelSId);
        this.f61527t.setLable(label);
        if (C26117w.m106865q(label)) {
            this.f61519l.setText("未设置");
        } else {
            this.f61519l.setText(label);
        }
    }

    /* renamed from: b5 */
    public void m66734b5(boolean z11) {
        this.f61506C = z11;
        this.f61521n.setTextColor(z11 ? Color.parseColor("#999999") : Color.parseColor("#000000"));
        this.f61522o.setTextColor(this.f61506C ? Color.parseColor("#999999") : Color.parseColor("#000000"));
        this.f61511d.setImageResource(this.f61506C ? C8207R.drawable.detail_done_icon_grey : C8207R.drawable.detail_done_icon_blue);
        this.f61527t.setDonestate(this.f61506C ? 1 : 0);
        if (this.f61506C) {
            C17270v.m66932c();
        }
    }

    /* renamed from: c5 */
    public void m66735c5() {
        AttScheduleInfo attScheduleInfo = (AttScheduleInfo) C0133a.m637b(C0133a.m642g(this.f61527t), AttScheduleInfo.class);
        Attachment attachment = new Attachment();
        attachment.setAtt_schedule(attScheduleInfo);
        SourceData sourceData = new SourceData();
        sourceData.setChatAttachment(attachment);
        attachment.setAttachmentType(45);
        sourceData.setSourceType(45);
        C13449m.m51824N(this, sourceData, 45);
    }

    /* renamed from: e5 */
    public final void m66736e5() throws Resources.NotFoundException {
        if (this.f61530w.isEmpty()) {
            this.f61526s.setVisibility(8);
            return;
        }
        this.f61526s.setShowTailView(false);
        this.f61526s.setEditMode(true);
        this.f61526s.setAttachmentList(this.f61530w);
        this.f61526s.setVisibility(0);
        this.f61526s.setOnItemRemovedListener(new C17216g());
        this.f61526s.setOnItemClickListener(new C17217h());
    }

    public void initData() throws Resources.NotFoundException {
        Attachment attachmentM156009a;
        this.f61522o.setText(this.f61527t.getContent());
        this.f61521n.setText(this.f61527t.getTitle());
        this.f61521n.setSelection(this.f61527t.getTitle().length());
        this.f61521n.requestFocus();
        this.f61518k.setText(this.f61527t.getHappentime() == 0 ? getResources().getString(C8207R.string.schedule_unset) : C17268t.m66918a(this, this.f61527t.getHappentime()));
        if (this.f61527t.getPrioritynew() == 2) {
            this.f61520m.setText("高");
            this.f61520m.setTextColor(Color.parseColor("#ff3b30"));
            this.f61523p.setImageResource(C8207R.drawable.schedule_edit_priority_high);
        } else if (this.f61527t.getPrioritynew() == 1) {
            this.f61520m.setText("中");
            this.f61520m.setTextColor(Color.parseColor("#ff8d30"));
            this.f61523p.setImageResource(C8207R.drawable.schedule_edit_priority_mid);
        } else {
            this.f61520m.setText("低");
            this.f61520m.setTextColor(Color.parseColor("#0099ff"));
            this.f61523p.setImageResource(C8207R.drawable.schedule_edit_priority_no);
        }
        if (C26117w.m106865q(this.f61527t.getLable())) {
            this.f61519l.setText("未设置");
        } else {
            this.f61519l.setText(this.f61527t.getLable());
        }
        this.f61531x = this.f61527t.getAttContent();
        int iM23592a = (int) C6514d.m23592a(this, 15.0f);
        int iM23592a2 = (int) C6514d.m23592a(this, 12.0f);
        if (C26117w.m106865q(this.f61531x)) {
            this.f61521n.setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
        } else {
            this.f61521n.setPadding(iM23592a2, iM23592a, iM23592a, iM23592a);
        }
        this.f61524q.setVisibility(8);
        if (C26117w.m106865q(this.f61531x) || (attachmentM156009a = C37914j.m156009a(this.f61531x)) == null) {
            return;
        }
        if (attachmentM156009a.getAttachmentType() == 8) {
            this.f61530w.add(attachmentM156009a);
            m66736e5();
        } else if (attachmentM156009a.getAttachmentType() == 42) {
            this.f61530w.add(attachmentM156009a);
            m66736e5();
        } else if (attachmentM156009a.getAttachmentType() == 2) {
            this.f61530w.add(attachmentM156009a);
            m66736e5();
        }
    }

    public void initView() {
        this.f61521n = (EditText) findViewById(C8207R.id.schedule_detail_title);
        this.f61522o = (EditText) findViewById(C8207R.id.schedule_detail_content);
        this.f61517j = (TextView) findViewById(C8207R.id.tvTitle);
        this.f61508a = (Button) findViewById(C8207R.id.btnLeft);
        this.f61509b = (Button) findViewById(C8207R.id.btnRight);
        this.f61510c = (Button) findViewById(C8207R.id.btnRight2);
        this.f61511d = (ImageView) findViewById(C8207R.id.detail_done_icon);
        this.f61510c.setVisibility(8);
        this.f61510c.setOnClickListener(this);
        this.f61510c.setBackgroundResource(C8207R.drawable.iv_zhuanfa);
        this.f61513f = (RelativeLayout) findViewById(C8207R.id.schedule_detail_set_remindtime);
        this.f61515h = (RelativeLayout) findViewById(C8207R.id.schedule_detail_set_priority);
        this.f61518k = (TextView) findViewById(C8207R.id.schedule_detail_remind_time);
        this.f61519l = (TextView) findViewById(C8207R.id.schedule_detail_label);
        this.f61523p = (ImageView) findViewById(C8207R.id.schedule_detail_priority);
        this.f61526s = (AttachmentViewLayout) findViewById(C8207R.id.schedule_add_attachment);
        this.f61514g = (RelativeLayout) findViewById(C8207R.id.detail_label_zone);
        this.f61524q = (ImageView) findViewById(C8207R.id.schedule_detail_onekey_type);
        this.f61516i = (RelativeLayout) findViewById(C8207R.id.beizhu_zone);
        this.f61520m = (TextView) findViewById(C8207R.id.schedule_detail_priority_category);
        this.f61525r = (ScrollView) findViewById(C8207R.id.schedule_detail_sv);
        this.f61512e = (ImageView) findViewById(C8207R.id.schedule_detail_img_icon);
        this.f61517j.setText(C8207R.string.schedule_detail_title);
        this.f61509b.setText(C8207R.string.schedule_text_confirm);
        this.f61509b.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f61508a.setVisibility(0);
        this.f61509b.setVisibility(0);
        this.f61508a.setOnClickListener(this);
        this.f61509b.setOnClickListener(this);
        this.f61513f.setOnClickListener(this);
        this.f61514g.setOnClickListener(this);
        this.f61515h.setOnClickListener(this);
        this.f61523p.setOnClickListener(this);
        this.f61511d.setOnClickListener(this);
        this.f61512e.setOnClickListener(this);
        this.f61516i.setOnClickListener(new ViewOnClickListenerC17211b());
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17263o.a
    /* renamed from: k1 */
    public void mo66737k1(int priority) {
        this.f61527t.setPriority(priority);
        this.f61527t.setPrioritynew(priority);
        String str = "高";
        this.f61527t.setPriorityname(priority == 0 ? "低" : priority == 1 ? "中" : "高");
        this.f61520m.setTextColor(Color.parseColor(priority == 0 ? "#0099ff" : priority == 1 ? "#ff8d30" : "#ff3b30"));
        TextView textView = this.f61520m;
        if (priority == 0) {
            str = "低";
        } else if (priority == 1) {
            str = "中";
        }
        textView.setText(str);
        this.f61523p.setImageResource(priority == 0 ? C8207R.drawable.schedule_edit_priority_no : priority == 1 ? C8207R.drawable.schedule_edit_priority_mid : C8207R.drawable.schedule_edit_priority_high);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f61529v != 0) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24883z(C8207R.string.schedule_cancle_dialog_tip_1);
            customerDialog.setCancelable(false);
            customerDialog.m24862G(C8207R.string.schedule_cancle_text, new DialogInterfaceOnClickListenerC17214e());
            customerDialog.m24867L(C8207R.string.schedule_text_confirm, new DialogInterfaceOnClickListenerC17215f()).show();
            return;
        }
        this.f61527t.setTitle(this.f61521n.getText().toString().trim());
        this.f61527t.setContent(this.f61522o.getText().toString().trim());
        if (m66728U4(C17255g.m66790i(this).m66834p(this.f61528u), this.f61527t)) {
            finish();
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(this);
        customerDialog2.m24883z(C8207R.string.schedule_cancle_dialog_tip_1);
        customerDialog2.setCancelable(false);
        customerDialog2.m24862G(C8207R.string.schedule_cancle_text, new DialogInterfaceOnClickListenerC17212c());
        customerDialog2.m24867L(C8207R.string.schedule_text_confirm, new DialogInterfaceOnClickListenerC17213d()).show();
    }

    /* renamed from: U4 */
    public boolean m66728U4(ScheduleInfo object1, ScheduleInfo object2) {
        return C26117w.m106852d(object1.toString(), object2.toString());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalStateException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m66732a5();
        } else if (id2 == C8207R.id.schedule_detail_set_remindtime) {
            DialogC17260l dialogC17260l = this.f61505B;
            if (dialogC17260l != null) {
                dialogC17260l.show();
            } else {
                DialogC17260l dialogC17260l2 = new DialogC17260l(this, this.f61527t);
                this.f61505B = dialogC17260l2;
                dialogC17260l2.m66866g(this);
                this.f61505B.show();
            }
        } else if (id2 == C8207R.id.detail_label_zone) {
            DialogC17262n dialogC17262n = new DialogC17262n(this);
            this.f61504A = dialogC17262n;
            dialogC17262n.m66877g(this.f61527t.getLableId());
            if (C26117w.m106865q(this.f61527t.getLable())) {
                this.f61504A.m66878h("");
            } else {
                this.f61504A.m66878h(this.f61527t.getLable());
            }
            this.f61504A.m66879i(this);
            this.f61504A.show();
        } else if (id2 == C8207R.id.schedule_detail_set_priority) {
            DialogC17263o dialogC17263o = this.f61533z;
            if (dialogC17263o != null) {
                dialogC17263o.show();
            } else {
                DialogC17263o dialogC17263o2 = new DialogC17263o(this);
                this.f61533z = dialogC17263o2;
                dialogC17263o2.m66883d(this);
                this.f61533z.show();
            }
            this.f61533z.m66882c(this.f61527t.getPriority());
        } else if (id2 == C8207R.id.btnRight2) {
            m66735c5();
        } else if (id2 == C8207R.id.detail_done_icon) {
            this.f61527t.setCreattime(System.currentTimeMillis());
            this.f61527t.setOrderposition(0);
            m66734b5(!this.f61506C);
            C17266r.m66897e(this).m66905i(this.f61527t);
            C17249a.m66774a(this);
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Throwable {
        String str;
        String str2;
        String str3;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.fragment_oa_schedule_detail);
        boolean z11 = false;
        C8121c.m31110c(this).m31129n(false);
        this.f61528u = getIntent().getIntExtra("scheduleID", 0);
        this.f61529v = getIntent().getIntExtra("typeFrom", 0);
        this.f61531x = getIntent().getStringExtra("attContent");
        this.f61532y = getIntent().getStringExtra("contentText");
        initView();
        int i11 = this.f61529v;
        if (i11 == 0) {
            ScheduleInfo scheduleInfoM66834p = C17255g.m66790i(this).m66834p(this.f61528u);
            this.f61527t = scheduleInfoM66834p;
            if (scheduleInfoM66834p != null && scheduleInfoM66834p.getReadstate() == 0 && this.f61527t.getHappentime() != 0 && this.f61527t.getHappentime() < System.currentTimeMillis()) {
                this.f61527t.setReadstate(1);
                C17266r.m66897e(this).m66905i(this.f61527t);
            }
            initData();
            this.f61511d.setVisibility(0);
            if (this.f61527t.getDonestate() == 1) {
                z11 = true;
            }
            m66734b5(z11);
        } else if (i11 == 1) {
            this.f61511d.setVisibility(8);
            if (C26117w.m106865q(this.f61531x)) {
                this.f61524q.setVisibility(8);
                C6518a.m23606k(this, "附件参数为空").m23623s();
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            this.f61524q.setVisibility(8);
            int iM23592a = (int) C6514d.m23592a(this, 15.0f);
            int iM23592a2 = (int) C6514d.m23592a(this, 12.0f);
            if (!C26117w.m106865q(this.f61531x)) {
                this.f61521n.setPadding(iM23592a2, iM23592a, iM23592a, iM23592a);
            } else {
                this.f61521n.setPadding(iM23592a, iM23592a, iM23592a, iM23592a);
            }
            Attachment attachmentM156009a = C37914j.m156009a(this.f61531x);
            if (attachmentM156009a == null) {
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            if (attachmentM156009a.getAttachmentType() == 8) {
                String title = attachmentM156009a.getAtt_notice().getTitle();
                if (attachmentM156009a.getAtt_notice().getSourceType() == 1000) {
                    if (C26117w.m106865q(title)) {
                        str3 = "【" + attachmentM156009a.getAtt_notice().getCreaterName() + "】 站内信函";
                    } else {
                        str3 = "【" + attachmentM156009a.getAtt_notice().getCreaterName() + "】 " + title;
                    }
                    this.f61524q.setImageResource(C8207R.drawable.schedule_onekey_type_zhannei);
                } else if (attachmentM156009a.getAtt_notice().getSourceType() == 4000) {
                    if (C26117w.m106865q(title)) {
                        str3 = "【" + attachmentM156009a.getAtt_notice().getCreaterName() + "】 审批";
                    } else {
                        str3 = "【" + attachmentM156009a.getAtt_notice().getCreaterName() + "】 " + title;
                    }
                    this.f61524q.setImageResource(C8207R.drawable.schedule_onekey_type_shenpi);
                } else {
                    if (C26117w.m106865q(title)) {
                        str3 = "【" + attachmentM156009a.getAtt_notice().getCreaterName() + "】 通知";
                    } else {
                        str3 = "【" + attachmentM156009a.getAtt_notice().getCreaterName() + "】 " + title;
                    }
                    this.f61524q.setImageResource(C8207R.drawable.schedule_onekey_type_notice);
                }
                this.f61521n.setText(str3);
                this.f61522o.requestFocus();
                this.f61530w.add(attachmentM156009a);
                m66736e5();
                m66730W4(this.f61522o);
            } else if (attachmentM156009a.getAttachmentType() == 42) {
                if (C26117w.m106865q(attachmentM156009a.getAtt_chat_message().getMessageContent())) {
                    str2 = "【" + attachmentM156009a.getAtt_chat_message().getConversationName() + "】聊天消息";
                } else {
                    str2 = "【" + attachmentM156009a.getAtt_chat_message().getConversationName() + "】" + attachmentM156009a.getAtt_chat_message().getMessageContent();
                    str2.getClass();
                }
                new Handler().postDelayed(new RunnableC17210a(m66731X4(str2)), 100L);
                this.f61524q.setImageResource(C8207R.drawable.schedule_onekey_type_xiaoxi);
                this.f61522o.setText(attachmentM156009a.getAtt_chat_message().getMessageContent());
                this.f61530w.add(attachmentM156009a);
                m66736e5();
            } else if (attachmentM156009a.getAttachmentType() == 2) {
                if (C26117w.m106865q(attachmentM156009a.getAtt_note().getTitle())) {
                    str = "【" + attachmentM156009a.getAtt_note().getCreatorName() + "】 笔记";
                } else {
                    str = "【" + attachmentM156009a.getAtt_note().getCreatorName() + "】 " + attachmentM156009a.getAtt_note().getTitle();
                }
                this.f61521n.setText(str);
                this.f61524q.setImageResource(C8207R.drawable.schedule_onekey_type_note);
                this.f61522o.requestFocus();
                this.f61530w.add(attachmentM156009a);
                m66736e5();
                m66730W4(this.f61522o);
            }
            if (!C26117w.m106865q(this.f61532y)) {
                this.f61522o.setText(this.f61532y);
                this.f61522o.setSelection(this.f61532y.length());
            }
        } else if (i11 == -1) {
            this.f61511d.setVisibility(8);
            this.f61521n.requestFocus();
            m66730W4(this.f61522o);
        } else if (i11 == -2) {
            this.f61511d.setVisibility(8);
            ScheduleInfo scheduleInfo = (ScheduleInfo) getIntent().getExtras().getParcelable("cardInfo");
            if (scheduleInfo != null) {
                this.f61527t = scheduleInfo;
                initData();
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
