package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveHeJiNoteItem extends LinearLayout {

    /* renamed from: a */
    public TextView f68440a;

    /* renamed from: b */
    public NoteInfo f68441b;

    /* renamed from: c */
    public View f68442c;

    /* renamed from: d */
    public View f68443d;

    /* renamed from: e */
    public CheckBox f68444e;

    /* renamed from: f */
    public Context f68445f;

    /* renamed from: g */
    public InterfaceC18789b f68446g;

    /* renamed from: h */
    public RelativeLayout f68447h;

    /* renamed from: i */
    public boolean f68448i;

    /* renamed from: j */
    public ImageView f68449j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.MoveHeJiNoteItem$a */
    public class ViewOnClickListenerC18788a implements View.OnClickListener {
        public ViewOnClickListenerC18788a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (MoveHeJiNoteItem.this.f68446g != null) {
                MoveHeJiNoteItem.this.f68446g.mo69671o4(MoveHeJiNoteItem.this.f68441b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.MoveHeJiNoteItem$b */
    public interface InterfaceC18789b {
        /* renamed from: o4 */
        void mo69671o4(NoteInfo note);
    }

    public MoveHeJiNoteItem(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m74191c() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_note_heji_move, this);
        this.f68442c = findViewById(C8207R.id.itemContainer);
        this.f68440a = (TextView) findViewById(C8207R.id.tvName);
        this.f68443d = findViewById(C8207R.id.viewFront);
        this.f68444e = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f68449j = (ImageView) findViewById(C8207R.id.iv_sort);
        this.f68447h = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
    }

    public MoveHeJiNoteItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68445f = context;
        m74191c();
    }

    /* renamed from: d */
    public boolean m74192d() {
        return this.f68448i;
    }

    /* renamed from: f */
    public final void m74193f() {
        this.f68447h.setOnClickListener(new ViewOnClickListenerC18788a());
    }

    /* renamed from: g */
    public void m74194g(boolean show) {
        this.f68449j.setVisibility(show ? 0 : 8);
    }

    public NoteInfo getNote() {
        return this.f68441b;
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f68448i = choiceModel;
    }

    public void setNote(NoteInfo note) {
        ArrayList<Attachment> attachment;
        this.f68441b = note;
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
                this.f68440a.setText("未命名标题");
            } else if (TextUtils.equals("[附件]", textContent) || TextUtils.equals("[图片]", textContent)) {
                this.f68440a.setText(textContent);
            } else {
                C22796u.m91479f(this.f68440a, textContent);
            }
        } else {
            C22796u.m91479f(this.f68440a, title);
        }
        if (this.f68448i) {
            this.f68447h.setVisibility(0);
        } else {
            this.f68447h.setVisibility(0);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68440a.getLayoutParams();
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
            this.f68440a.setLayoutParams(marginLayoutParams);
        }
        m74193f();
    }

    public void setOnNoteHeJiClickListener(InterfaceC18789b onHeJiClickListener) {
        this.f68446g = onHeJiClickListener;
    }

    /* renamed from: e */
    public static String m74190e(String str) {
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
