package com.chaoxing.mobile.notify.widget;

import ae.C0133a;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.util.C22796u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewSummaryItem extends LinearLayout {

    /* renamed from: A */
    public int f72407A;

    /* renamed from: B */
    public String f72408B;

    /* renamed from: a */
    public LayoutInflater f72409a;

    /* renamed from: b */
    public Context f72410b;

    /* renamed from: c */
    public GroupAvatar f72411c;

    /* renamed from: d */
    public LinearLayout f72412d;

    /* renamed from: e */
    public TextView f72413e;

    /* renamed from: f */
    public TextView f72414f;

    /* renamed from: g */
    public TextView f72415g;

    /* renamed from: h */
    public TextView f72416h;

    /* renamed from: i */
    public TextView f72417i;

    /* renamed from: j */
    public TextView f72418j;

    /* renamed from: k */
    public TextView f72419k;

    /* renamed from: l */
    public TextView f72420l;

    /* renamed from: m */
    public TextView f72421m;

    /* renamed from: n */
    public TextView f72422n;

    /* renamed from: o */
    public View f72423o;

    /* renamed from: p */
    public LinearLayout f72424p;

    /* renamed from: q */
    public TextView f72425q;

    /* renamed from: r */
    public TextView f72426r;

    /* renamed from: s */
    public TextView f72427s;

    /* renamed from: t */
    public TextView f72428t;

    /* renamed from: u */
    public ImageView f72429u;

    /* renamed from: v */
    public InterfaceC19717c f72430v;

    /* renamed from: w */
    public CheckBox f72431w;

    /* renamed from: x */
    public boolean f72432x;

    /* renamed from: y */
    public TextView f72433y;

    /* renamed from: z */
    public TextView f72434z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewSummaryItem$a */
    public class C19715a extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C19715a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewSummaryItem$b */
    public class ViewOnClickListenerC19716b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f72436a;

        public ViewOnClickListenerC19716b(final Note val$note) {
            this.f72436a = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewSummaryItem.this.f72430v != null) {
                ViewSummaryItem viewSummaryItem = ViewSummaryItem.this;
                if (!viewSummaryItem.f72432x) {
                    viewSummaryItem.f72430v.mo77361E4(this.f72436a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewSummaryItem$c */
    public interface InterfaceC19717c {
        /* renamed from: E4 */
        void mo77361E4(Note note);
    }

    public ViewSummaryItem(Context context) {
        super(context);
        m77669d(context);
    }

    /* renamed from: b */
    public final boolean m77667b(String target) {
        if (target == null || target.length() == 0) {
            return true;
        }
        return !Pattern.compile("\\S").matcher(target).find();
    }

    private void setListener(Note note) {
        this.f72419k.setOnClickListener(new ViewOnClickListenerC19716b(note));
    }

    /* renamed from: d */
    public final void m77669d(Context context) {
        this.f72410b = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f72409a = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8207R.layout.item_notice, this);
        this.f72411c = (GroupAvatar) findViewById(C8207R.id.iv_icon);
        this.f72412d = (LinearLayout) findViewById(C8207R.id.itemContainer);
        this.f72413e = (TextView) findViewById(C8207R.id.tvName);
        this.f72414f = (TextView) findViewById(C8207R.id.tv_top);
        this.f72415g = (TextView) findViewById(C8207R.id.tvTime);
        this.f72416h = (TextView) findViewById(C8207R.id.tvContent);
        this.f72417i = (TextView) findViewById(C8207R.id.search_content);
        this.f72418j = (TextView) findViewById(C8207R.id.tvUnread);
        this.f72419k = (TextView) findViewById(C8207R.id.tvDelete);
        this.f72421m = (TextView) findViewById(C8207R.id.tvRecall);
        this.f72422n = (TextView) findViewById(C8207R.id.tvStick);
        this.f72420l = (TextView) findViewById(C8207R.id.tv_unread_count);
        this.f72423o = findViewById(C8207R.id.vNoticeBody);
        this.f72429u = (ImageView) findViewById(C8207R.id.iv_sign);
        this.f72431w = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f72433y = (TextView) findViewById(C8207R.id.tvMove);
        this.f72434z = (TextView) findViewById(C8207R.id.tvRead);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.vReward);
        this.f72424p = linearLayout;
        this.f72425q = (TextView) linearLayout.findViewById(C8207R.id.tvRewardUserName);
        this.f72426r = (TextView) this.f72424p.findViewById(C8207R.id.tvSubjectName);
        this.f72427s = (TextView) this.f72424p.findViewById(C8207R.id.tvRewardMoney);
        this.f72428t = (TextView) this.f72424p.findViewById(C8207R.id.tvRewardTime);
        this.f72411c.mo38551e(1);
    }

    /* renamed from: e */
    public final void m77670e() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f72412d.getLayoutParams();
        this.f72422n.setVisibility(8);
        this.f72421m.setVisibility(8);
        this.f72433y.setVisibility(8);
        this.f72419k.setVisibility(0);
        layoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f72410b, 56)) - 1.0f);
        this.f72412d.setLayoutParams(layoutParams);
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f72432x = choiceModel;
    }

    public void setDeleteItemListener(InterfaceC19717c deleteItemListener) {
        this.f72430v = deleteItemListener;
    }

    public void setFrom(int from) {
        this.f72407A = from;
    }

    public void setKeyword(String keyword) {
        this.f72408B = keyword;
    }

    public void setNote(final Note note) {
        if (this.f72432x) {
            this.f72431w.setVisibility(0);
        } else {
            this.f72431w.setVisibility(8);
        }
        this.f72420l.setVisibility(8);
        this.f72424p.setVisibility(8);
        this.f72423o.setVisibility(0);
        this.f72415g.setText(C10025l.m38274g(note.getUpdateTime(), this.f72410b));
        C22796u.m91479f(this.f72413e, m77667b(note.getTitle()) ? !TextUtils.isEmpty(this.f72408B) ? "无标题" : !m77667b(note.getContent()) ? note.getContent().trim() : ((note.getImgs() == null || note.getImgs().isEmpty()) && (TextUtils.isEmpty(note.getImgsStr()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(note.getImgsStr()) || "null".equals(note.getImgsStr()))) ? (TextUtils.isEmpty(note.getAttachments()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(note.getAttachments())) ? "【未命名】" : "【附件】" : "【图片】" : note.getTitle().trim());
        this.f72416h.setVisibility(0);
        this.f72418j.setVisibility(8);
        this.f72411c.setImageResource(C8207R.drawable.icon_summary);
        String strM77668c = m77668c(note.getExtension());
        if (TextUtils.isEmpty(strM77668c)) {
            this.f72416h.setVisibility(8);
        } else {
            this.f72416h.setText(this.f72410b.getString(C8207R.string.pcenter_message_Tosomeone_d) + strM77668c);
            this.f72416h.setVisibility(0);
        }
        this.f72420l.setVisibility(8);
        m77670e();
        this.f72414f.setVisibility(8);
        this.f72429u.setVisibility(8);
        setListener(note);
    }

    public ViewSummaryItem(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m77669d(context);
    }

    /* renamed from: c */
    public final String m77668c(String extention) {
        if (TextUtils.isEmpty(extention)) {
            return null;
        }
        try {
            String strOptString = new JSONObject(extention).optString("receiveParams");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            ArrayList arrayList = (ArrayList) C0133a.m638c(strOptString, new C19715a().m2969g());
            if (C33960f.m137131g(arrayList)) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                NoticePersonnelInfo noticePersonnelInfo = (NoticePersonnelInfo) it.next();
                if (noticePersonnelInfo.getType() == 1) {
                    sb2.append(noticePersonnelInfo.getName());
                    sb2.append("、");
                }
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return sb2.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
