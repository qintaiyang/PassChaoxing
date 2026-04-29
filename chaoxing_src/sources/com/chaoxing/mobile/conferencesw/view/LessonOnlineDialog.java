package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.fanzhou.C25727R;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonOnlineDialog extends BaseDialog {

    /* renamed from: b */
    public Context f38598b;

    /* renamed from: c */
    public GridView f38599c;

    /* renamed from: d */
    public GridView f38600d;

    /* renamed from: e */
    public ImageView f38601e;

    /* renamed from: f */
    public View f38602f;

    /* renamed from: g */
    public List<String> f38603g;

    /* renamed from: h */
    public List<String> f38604h;

    /* renamed from: i */
    public InterfaceC11366d f38605i;

    /* renamed from: j */
    public C11365c f38606j;

    /* renamed from: k */
    public C11365c f38607k;

    /* renamed from: l */
    public LinearLayout f38608l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.LessonOnlineDialog$a */
    public class C11363a implements AdapterView.OnItemClickListener {
        public C11363a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            String str = (String) LessonOnlineDialog.this.f38603g.get(position);
            LessonOnlineDialog.this.dismiss();
            if (LessonOnlineDialog.this.f38605i != null) {
                LessonOnlineDialog.this.f38605i.mo42532D0(str);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.LessonOnlineDialog$b */
    public class C11364b implements AdapterView.OnItemClickListener {
        public C11364b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            String str = (String) LessonOnlineDialog.this.f38604h.get(position);
            if (LessonOnlineDialog.this.f38605i != null) {
                LessonOnlineDialog.this.f38605i.mo42532D0(str);
            }
            LessonOnlineDialog.this.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.LessonOnlineDialog$c */
    public class C11365c extends BaseAdapter {

        /* renamed from: a */
        public List<String> f38611a;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public C11365c(List<String> strings) {
            this.f38611a = strings;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<String> list = this.f38611a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            List<String> list = this.f38611a;
            if (list == null) {
                return null;
            }
            return list.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate;
            C11367e c11367e;
            if (convertView == null) {
                c11367e = new C11367e(null);
                viewInflate = LayoutInflater.from(LessonOnlineDialog.this.f21063a).inflate(C8207R.layout.lesson_online_dialog_item, parent, false);
                c11367e.f38613a = (TextView) viewInflate.findViewById(C8207R.id.tv_unread);
                c11367e.f38614b = (TextView) viewInflate.findViewById(C8207R.id.tv_title);
                c11367e.f38615c = (ImageView) viewInflate.findViewById(C8207R.id.icon);
                viewInflate.setTag(c11367e);
            } else {
                viewInflate = convertView;
                c11367e = (C11367e) convertView.getTag();
            }
            String str = this.f38611a.get(position);
            c11367e.f38613a.setVisibility(8);
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_task_sign), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_sign);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_task_vote), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_vote);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_task_select_person), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_selectperson);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_task_topic_discuss), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_topic_discuss);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.attach_test_mission), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_test_mission);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_task_question), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_task_question);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_online_group_talk), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_group_talk);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_task_active_list), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_task_active);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_online_chat), str)) {
                c11367e.f38614b.setText(str);
                LessonOnlineDialog.this.m43675E(c11367e.f38613a);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_chat);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.group_live), str)) {
                c11367e.f38614b.setText(str);
                if (LessonOnlineManager.m41732W3(LessonOnlineDialog.this.f38598b).f37294v1) {
                    c11367e.f38615c.setImageResource(C8207R.drawable.ic_meet_liveing);
                    return viewInflate;
                }
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_live);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_online_audio_request), str)) {
                C6784m.m24779o(c11367e.f38613a, LessonOnlineManager.m41732W3(LessonOnlineDialog.this.f38598b).f37297w1);
                C6784m.m24777m(c11367e.f38613a, "");
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_audio_request);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_online_record), str)) {
                LessonOnlineDialog.this.m43674D(c11367e.f38614b, c11367e.f38615c);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_online_person_compare), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_compare);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.common_feedback), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_feedback);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.common_setting), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_setting);
                return viewInflate;
            }
            if (TextUtils.equals("虚拟背景", str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_setting);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.common_float_view), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_float_view);
                return viewInflate;
            }
            if (TextUtils.equals(LessonOnlineDialog.this.f21063a.getString(C8207R.string.course_online_activity), str)) {
                c11367e.f38614b.setText(str);
                c11367e.f38615c.setImageResource(C8207R.drawable.lesson_online_dialog_activity);
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.LessonOnlineDialog$d */
    public interface InterfaceC11366d {
        /* renamed from: D0 */
        void mo42532D0(String text);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.LessonOnlineDialog$e */
    public static class C11367e {

        /* renamed from: a */
        public TextView f38613a;

        /* renamed from: b */
        public TextView f38614b;

        /* renamed from: c */
        public ImageView f38615c;

        public C11367e() {
        }

        public /* synthetic */ C11367e(C11363a c11363a) {
            this();
        }
    }

    public LessonOnlineDialog(@NonNull Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f38603g = new ArrayList();
        this.f38604h = new ArrayList();
        this.f38598b = context;
        m43670y();
    }

    /* renamed from: y */
    private void m43670y() {
        setContentView(C8207R.layout.lesson_online_dialog);
        this.f38608l = (LinearLayout) findViewById(C8207R.id.ll_container);
        this.f38599c = (GridView) findViewById(C8207R.id.gv_class);
        this.f38600d = (GridView) findViewById(C8207R.id.gv_setting);
        this.f38602f = findViewById(C8207R.id.line);
        this.f38601e = (ImageView) findViewById(C8207R.id.iv_arrow);
        this.f38599c.setOnItemClickListener(new C11363a());
        this.f38600d.setOnItemClickListener(new C11364b());
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setDimAmount(0.0f);
        window.setGravity(85);
        attributes.x = (int) C6514d.m23592a(this.f38598b, 10.0f);
        attributes.y = (int) C6514d.m23592a(this.f38598b, 64.0f);
        window.setAttributes(attributes);
    }

    /* renamed from: A */
    public void m43671A(InterfaceC11366d listener) {
        this.f38605i = listener;
    }

    /* renamed from: B */
    public void m43672B(List<String> settingList) {
        this.f38604h = settingList;
    }

    /* renamed from: C */
    public void m43673C() {
        C11365c c11365c = this.f38607k;
        if (c11365c != null) {
            c11365c.notifyDataSetChanged();
        }
    }

    /* renamed from: D */
    public void m43674D(TextView tv_record, ImageView icon) {
        if (LessonOnlineManager.m41732W3(this.f38598b).f37209Q != null) {
            tv_record.setVisibility(8);
            C6335d.m22919d().mo22905d("LessonOnlineDialog", "updateRecordButton tokenInfo null");
            return;
        }
        if (LessonOnlineManager.m41732W3(this.f38598b).f37212R0 != 1) {
            tv_record.setTextColor(-1);
            if (LessonOnlineManager.m41732W3(this.f38598b).m42133l4() != null) {
                icon.setImageResource(C8207R.drawable.icon_meeting_end_record);
                tv_record.setText(C8207R.string.course_online_endrecord);
                C6335d.m22919d().mo22905d("LessonOnlineDialog", "updateRecordButton 4");
                return;
            } else if (LessonOnlineManager.m41732W3(this.f38598b).m41831B4() == 1 || LessonOnlineManager.m41732W3(this.f38598b).m41831B4() == 3) {
                icon.setImageResource(C8207R.drawable.icon_meeting_recording);
                tv_record.setText(C8207R.string.course_online_endrecord);
                C6335d.m22919d().mo22905d("LessonOnlineDialog", "updateRecordButton 5");
                return;
            } else {
                icon.setImageResource(C8207R.drawable.icon_meeting_start_record);
                tv_record.setText(C8207R.string.course_online_record);
                C6335d.m22919d().mo22905d("LessonOnlineDialog", "updateRecordButton 6");
                return;
            }
        }
        if (LessonOnlineManager.m41732W3(this.f38598b).m42133l4() != null) {
            icon.setImageResource(C8207R.drawable.icon_lesson_online_recording_disabled);
            tv_record.setText(C8207R.string.course_online_endrecord);
            tv_record.setTextColor(-7829368);
            C6335d.m22919d().mo22905d("LessonOnlineDialog", "updateRecordButton 1");
            return;
        }
        if (LessonOnlineManager.m41732W3(this.f38598b).m41831B4() != 1 && LessonOnlineManager.m41732W3(this.f38598b).m41831B4() != 3) {
            icon.setImageResource(C8207R.drawable.icon_meeting_start_record);
            tv_record.setText(C8207R.string.course_online_record);
            C6335d.m22919d().mo22905d("LessonOnlineDialog", "updateRecordButton 3");
        } else {
            icon.setImageResource(C8207R.drawable.icon_lesson_online_recording_disabled);
            tv_record.setText(C8207R.string.course_online_endrecord);
            tv_record.setTextColor(-7829368);
            C6335d.m22919d().mo22905d("LessonOnlineDialog", "updateRecordButton 2");
        }
    }

    /* renamed from: E */
    public final void m43675E(TextView textView) {
        String str = LessonOnlineManager.m41732W3(this.f38598b).f37286t;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str);
        if (conversation == null) {
            textView.setVisibility(8);
            return;
        }
        int unreadMsgCount = conversation.getUnreadMsgCount();
        if (unreadMsgCount <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(unreadMsgCount > 99 ? "99+" : String.valueOf(unreadMsgCount));
            textView.setVisibility(0);
        }
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog
    public void show() {
        int iMax;
        List<String> list = this.f38603g;
        if (list == null || list.isEmpty()) {
            this.f38599c.setVisibility(8);
            iMax = 0;
        } else {
            iMax = this.f38603g.size();
            C11365c c11365c = new C11365c(this.f38603g);
            this.f38606j = c11365c;
            this.f38599c.setAdapter((ListAdapter) c11365c);
            this.f38599c.setVisibility(0);
        }
        List<String> list2 = this.f38604h;
        if (list2 == null || list2.isEmpty()) {
            this.f38602f.setVisibility(8);
            this.f38600d.setVisibility(8);
        } else {
            if (iMax == 0) {
                this.f38602f.setVisibility(8);
            } else {
                this.f38602f.setVisibility(0);
            }
            iMax = Math.max(iMax, this.f38604h.size());
            C11365c c11365c2 = new C11365c(this.f38604h);
            this.f38607k = c11365c2;
            this.f38600d.setAdapter((ListAdapter) c11365c2);
            this.f38600d.setVisibility(0);
        }
        int i11 = 240;
        if (iMax < 4) {
            this.f38599c.setNumColumns(iMax);
            this.f38600d.setNumColumns(iMax);
            i11 = 240 - ((4 - iMax) * 60);
        } else {
            this.f38599c.setNumColumns(4);
            this.f38600d.setNumColumns(4);
        }
        C11365c c11365c3 = this.f38606j;
        if (c11365c3 != null) {
            c11365c3.notifyDataSetChanged();
        }
        C11365c c11365c4 = this.f38607k;
        if (c11365c4 != null) {
            c11365c4.notifyDataSetChanged();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f38608l.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.width = (int) C6514d.m23592a(getContext(), i11);
            this.f38608l.setLayoutParams(marginLayoutParams);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f38602f.getLayoutParams();
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.width = (int) C6514d.m23592a(getContext(), i11 - 20);
        }
        super.show();
    }

    /* renamed from: z */
    public void m43676z(List<String> classList) {
        this.f38603g = classList;
    }

    public LessonOnlineDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f38603g = new ArrayList();
        this.f38604h = new ArrayList();
        this.f38598b = context;
        m43670y();
    }
}
