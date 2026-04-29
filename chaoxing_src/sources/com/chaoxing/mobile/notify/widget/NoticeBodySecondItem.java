package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.p239ui.NoticePraiseUserActivity;
import com.chaoxing.mobile.notify.widget.ViewNoticeBody;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33668q;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeBodySecondItem extends LinearLayout {

    /* renamed from: a */
    public Context f72162a;

    /* renamed from: b */
    public RelativeLayout f72163b;

    /* renamed from: c */
    public ConstraintLayout f72164c;

    /* renamed from: d */
    public TextView f72165d;

    /* renamed from: e */
    public TextView f72166e;

    /* renamed from: f */
    public Button f72167f;

    /* renamed from: g */
    public View f72168g;

    /* renamed from: h */
    public ImageView f72169h;

    /* renamed from: i */
    public View f72170i;

    /* renamed from: j */
    public TextView f72171j;

    /* renamed from: k */
    public ViewNoticeBody.InterfaceC19698n f72172k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeBodySecondItem$a */
    public class ViewOnClickListenerC19670a implements View.OnClickListener {
        public ViewOnClickListenerC19670a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoticeBodySecondItem.this.f72172k != null) {
                NoticeBodySecondItem.this.f72172k.mo77314c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeBodySecondItem$b */
    public class ViewOnClickListenerC19671b implements View.OnClickListener {
        public ViewOnClickListenerC19671b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoticeBodySecondItem.this.f72172k != null) {
                NoticeBodySecondItem.this.f72172k.mo77315d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeBodySecondItem$c */
    public class ViewOnClickListenerC19672c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72175a;

        public ViewOnClickListenerC19672c(final NoticeInfo val$noticeInfo) {
            this.f72175a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            String s_praisecount = this.f72175a.getS_praisecount();
            if ((NoticeBodySecondItem.this.f72162a instanceof BaseActivity) && !C26117w.m106867s(s_praisecount) && !"0".equals(s_praisecount)) {
                Intent intent = new Intent(NoticeBodySecondItem.this.f72162a, (Class<?>) NoticePraiseUserActivity.class);
                intent.putExtra(C33668q.f128738h, this.f72175a.getId());
                intent.putExtra("s_praisecount", s_praisecount);
                v11.getContext().startActivity(intent);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public NoticeBodySecondItem(Context context) {
        super(context);
        m77530e(context);
    }

    /* renamed from: d */
    public void m77529d() {
        setOrientation(1);
        LayoutInflater.from(this.f72162a).inflate(C8207R.layout.view_notice_body_new_header2, this);
        this.f72163b = (RelativeLayout) findViewById(C8207R.id.rlPraiseUser);
        this.f72164c = (ConstraintLayout) findViewById(C8207R.id.llPraiseUser);
        this.f72165d = (TextView) findViewById(C8207R.id.tvPraiseUser);
        this.f72166e = (TextView) findViewById(C8207R.id.tvPraiseCount);
        this.f72167f = (Button) findViewById(C8207R.id.btnReplyOrder);
        this.f72168g = findViewById(C8207R.id.viewLoadAll);
        this.f72169h = (ImageView) findViewById(C8207R.id.ivPraiseBottomLine);
        this.f72170i = findViewById(C8207R.id.rlReplyBar);
        this.f72171j = (TextView) findViewById(C8207R.id.tvEditTip);
        this.f72167f.setOnClickListener(new ViewOnClickListenerC19670a());
        this.f72168g.setOnClickListener(new ViewOnClickListenerC19671b());
    }

    public void setReplyOrder(int order) {
        if (order == 0) {
            this.f72167f.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_topic_reply_order_asc), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f72167f.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_topic_reply_order_desc), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: c */
    public final String m77528c(String countStr, boolean isSmallCount) {
        if (isSmallCount) {
            return countStr + this.f72162a.getString(C8207R.string.pcenter_contents_peoplelikethis1);
        }
        return this.f72162a.getString(C8207R.string.pcenter_contents_and) + " " + countStr + " " + this.f72162a.getString(C8207R.string.pcenter_contents_peoplelikethis);
    }

    /* renamed from: e */
    public final void m77530e(Context context) {
        this.f72162a = context;
        m77529d();
    }

    public void setLoadAllVisibility(int visibility) {
        View view = this.f72168g;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void setNoticeBodyListener(ViewNoticeBody.InterfaceC19698n noticeBodyListener) {
        this.f72172k = noticeBodyListener;
    }

    public void setPraisePanelVisiable(int visibility) {
        this.f72164c.setVisibility(visibility);
    }

    public void setPraiseUsers(final NoticeInfo noticeInfo) {
        boolean z11;
        String strM77528c = "";
        if (noticeInfo == null || noticeInfo.getPraise_users() == null || noticeInfo.getPraise_users().isEmpty() || C26117w.m106865q(noticeInfo.getS_praisecount()) || !noticeInfo.isShowPraise()) {
            this.f72165d.setText("");
            this.f72166e.setText("");
            this.f72164c.setVisibility(8);
            return;
        }
        if (noticeInfo.isClickPraise()) {
            this.f72166e.setTextColor(Color.parseColor("#FF0099ff"));
            this.f72163b.setOnClickListener(new ViewOnClickListenerC19672c(noticeInfo));
        } else {
            this.f72166e.setTextColor(Color.parseColor("#FF666666"));
        }
        List<PraiseUser> praise_users = noticeInfo.getPraise_users();
        String str = "";
        int i11 = 0;
        while (true) {
            z11 = true;
            if (i11 >= praise_users.size() || i11 >= 3) {
                break;
            }
            PraiseUser praiseUser = praise_users.get(i11);
            String strM74968c = C19065e.m74966a().m74968c(praiseUser.getPuid() + "");
            if (C26117w.m106867s(strM74968c)) {
                strM74968c = C24207u.m98746M(this.f72162a).m98813Z(praiseUser.getPuid() + "", praiseUser.getUname());
            }
            if (strM74968c != null) {
                if (i11 >= 2 || i11 >= praise_users.size() - 1) {
                    str = str + strM74968c;
                } else {
                    str = str + strM74968c + "、";
                }
            }
            i11++;
        }
        String str2 = str + " ";
        String s_praisecount = noticeInfo.getS_praisecount();
        try {
            if (!C26117w.m106867s(s_praisecount)) {
                if (s_praisecount.endsWith("+")) {
                    strM77528c = m77528c(s_praisecount, false);
                } else {
                    if (Integer.parseInt(s_praisecount) > 3) {
                        z11 = false;
                    }
                    strM77528c = m77528c(s_praisecount, z11);
                }
            }
        } catch (NumberFormatException unused) {
            strM77528c = m77528c(s_praisecount, false);
        }
        this.f72165d.setText(str2);
        this.f72166e.setText(strM77528c);
        this.f72164c.setVisibility(0);
    }

    public void setReplyBarVisible(int visibility) {
        View view = this.f72170i;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void setReplyOrderEnable(boolean enable) {
        this.f72167f.setEnabled(enable);
    }

    public void setReplyOrderVisiable(int visibility) {
        this.f72167f.setVisibility(visibility);
    }

    public void setRlPraiseUserVisibility(int visibility) {
        RelativeLayout relativeLayout = this.f72163b;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(visibility);
        }
    }

    public NoticeBodySecondItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        m77530e(context);
    }

    public void setData(final NoticeInfo noticeInfo) {
        setPraiseUsers(noticeInfo);
        this.f72169h.setVisibility(0);
        if (noticeInfo != null && !C26117w.m106865q(noticeInfo.getUpdateText())) {
            this.f72171j.setText(noticeInfo.getUpdateText());
            this.f72171j.setVisibility(0);
        } else {
            this.f72171j.setVisibility(8);
        }
    }
}
