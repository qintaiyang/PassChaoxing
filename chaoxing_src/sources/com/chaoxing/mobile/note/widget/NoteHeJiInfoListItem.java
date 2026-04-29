package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoListItem extends LinearLayout {

    /* renamed from: a */
    public TextView f68783a;

    /* renamed from: b */
    public Note f68784b;

    /* renamed from: c */
    public View f68785c;

    /* renamed from: d */
    public View f68786d;

    /* renamed from: e */
    public CheckBox f68787e;

    /* renamed from: f */
    public Context f68788f;

    /* renamed from: g */
    public InterfaceC18860d f68789g;

    /* renamed from: h */
    public RelativeLayout f68790h;

    /* renamed from: i */
    public boolean f68791i;

    /* renamed from: j */
    public TextView f68792j;

    /* renamed from: k */
    public TextView f68793k;

    /* renamed from: l */
    public int f68794l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem$a */
    public class ViewOnClickListenerC18857a implements View.OnClickListener {
        public ViewOnClickListenerC18857a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteHeJiInfoListItem.this.f68789g != null) {
                NoteHeJiInfoListItem.this.f68789g.mo70322q3(NoteHeJiInfoListItem.this.f68784b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem$b */
    public class ViewOnClickListenerC18858b implements View.OnClickListener {
        public ViewOnClickListenerC18858b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteHeJiInfoListItem.this.f68789g != null) {
                NoteHeJiInfoListItem.this.f68789g.mo70300P8(NoteHeJiInfoListItem.this.f68784b, NoteHeJiInfoListItem.this.f68794l);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem$c */
    public class ViewOnClickListenerC18859c implements View.OnClickListener {
        public ViewOnClickListenerC18859c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteHeJiInfoListItem.this.f68789g != null) {
                NoteHeJiInfoListItem.this.f68789g.mo70290B6(NoteHeJiInfoListItem.this.f68784b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem$d */
    public interface InterfaceC18860d {
        /* renamed from: B6 */
        void mo70290B6(Note note);

        /* renamed from: P8 */
        void mo70300P8(Note note, int position);

        /* renamed from: q3 */
        void mo70322q3(Note note);
    }

    public NoteHeJiInfoListItem(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m74395c() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_note_heji_info, this);
        this.f68785c = findViewById(C8207R.id.itemContainer);
        this.f68783a = (TextView) findViewById(C8207R.id.tvName);
        this.f68786d = findViewById(C8207R.id.viewFront);
        this.f68787e = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f68792j = (TextView) findViewById(C8207R.id.tvInsert);
        this.f68793k = (TextView) findViewById(C8207R.id.tvDelete);
        this.f68790h = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
    }

    public NoteHeJiInfoListItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68788f = context;
        m74395c();
    }

    /* renamed from: d */
    public boolean m74396d() {
        return this.f68791i;
    }

    /* renamed from: f */
    public final void m74397f() {
        this.f68790h.setOnClickListener(new ViewOnClickListenerC18857a());
        this.f68792j.setOnClickListener(new ViewOnClickListenerC18858b());
        this.f68793k.setOnClickListener(new ViewOnClickListenerC18859c());
    }

    /* renamed from: g */
    public void m74398g(Note note, int positon) {
        ArrayList<Attachment> attachment;
        this.f68784b = note;
        this.f68794l = positon;
        String title = note.getTitle();
        if (TextUtils.isEmpty(title)) {
            String textContent = note.getTextContent();
            if (textContent != null) {
                textContent = textContent.trim();
            }
            if (TextUtils.isEmpty(textContent) && (attachment = note.getAttachment()) != null && !attachment.isEmpty()) {
                Attachment attachment2 = attachment.get(0);
                if (attachment2 != null) {
                    textContent = C14130c.m54319o(attachment2);
                }
                if (TextUtils.isEmpty(textContent)) {
                    textContent = "[附件]";
                }
            }
            if (TextUtils.isEmpty(textContent) && note.getImgs() != null && !note.getImgs().isEmpty()) {
                textContent = "[图片]";
            }
            if (TextUtils.isEmpty(textContent)) {
                this.f68783a.setText("未命名标题");
            } else if (TextUtils.equals("[附件]", textContent) || TextUtils.equals("[图片]", textContent)) {
                this.f68783a.setText(textContent);
            } else {
                C22796u.m91479f(this.f68783a, textContent);
            }
        } else {
            C22796u.m91479f(this.f68783a, title);
        }
        if (this.f68791i) {
            this.f68790h.setVisibility(0);
        } else {
            this.f68790h.setVisibility(8);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68783a.getLayoutParams();
        if (marginLayoutParams != null) {
            if (note.getHejiLevel() == 1) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 15.0f);
            } else if (note.getHejiLevel() == 2) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 33.0f);
            } else if (note.getHejiLevel() == 3) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 51.0f);
            } else if (note.getHejiLevel() == 4) {
                marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 69.0f);
            }
            this.f68783a.setLayoutParams(marginLayoutParams);
        }
        m74397f();
    }

    public Note getNote() {
        return this.f68784b;
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f68791i = choiceModel;
    }

    public void setOnNoteHeJiClickListener(InterfaceC18860d onHeJiClickListener) {
        this.f68789g = onHeJiClickListener;
    }

    /* renamed from: e */
    public static String m74394e(String str) {
        if (C26117w.m106867s(str)) {
            return "";
        }
        String strTrim = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n").trim();
        if (C26117w.m106867s(strTrim)) {
            return "";
        }
        return strTrim;
    }
}
