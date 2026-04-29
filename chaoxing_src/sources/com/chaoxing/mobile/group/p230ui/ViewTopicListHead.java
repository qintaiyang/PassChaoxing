package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupImage;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewTopicListHead extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public Context f55659a;

    /* renamed from: b */
    public TextView f55660b;

    /* renamed from: c */
    public TextView f55661c;

    /* renamed from: d */
    public TextView f55662d;

    /* renamed from: e */
    public TextView f55663e;

    /* renamed from: f */
    public TextView f55664f;

    /* renamed from: g */
    public View f55665g;

    /* renamed from: h */
    public ImageView f55666h;

    /* renamed from: i */
    public View f55667i;

    /* renamed from: j */
    public View f55668j;

    /* renamed from: k */
    public InterfaceC15834a f55669k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicListHead$a */
    public interface InterfaceC15834a {
        /* renamed from: a */
        void m61065a();

        /* renamed from: b */
        void m61066b();

        /* renamed from: c */
        void m61067c();

        /* renamed from: d */
        void m61068d();

        /* renamed from: e */
        void m61069e();
    }

    public ViewTopicListHead(Context context) {
        super(context);
        m61063c(context);
    }

    /* renamed from: b */
    public final int m61062b(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    private int getScreenWidth() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) this.f55659a).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: c */
    public final void m61063c(Context context) {
        this.f55659a = context;
        LayoutInflater.from(context).inflate(C8207R.layout.view_topiclist_head, (ViewGroup) this, true);
        this.f55660b = (TextView) findViewById(C8207R.id.tvResource);
        this.f55661c = (TextView) findViewById(C8207R.id.tvMember);
        this.f55662d = (TextView) findViewById(C8207R.id.tvAnnouncement);
        this.f55663e = (TextView) findViewById(C8207R.id.tvNotice);
        this.f55664f = (TextView) findViewById(C8207R.id.tvChat);
        this.f55665g = findViewById(C8207R.id.llBtns);
        this.f55666h = (ImageView) findViewById(C8207R.id.ivGroupHead);
        this.f55667i = findViewById(C8207R.id.rlHeadImg);
        this.f55668j = findViewById(C8207R.id.rldefault);
        int screenWidth = (getScreenWidth() - (((m61062b(this.f55660b) + m61062b(this.f55661c)) + m61062b(this.f55663e)) + m61062b(this.f55664f))) / 5;
        m61064d(this.f55660b, screenWidth);
        m61064d(this.f55661c, screenWidth);
        m61064d(this.f55662d, screenWidth);
        m61064d(this.f55663e, screenWidth);
        m61064d(this.f55664f, screenWidth);
    }

    /* renamed from: d */
    public final void m61064d(TextView textView, int leftMargin) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = leftMargin;
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(this);
    }

    public void setGroupData(Group mGroup) {
        if (mGroup == null) {
            return;
        }
        if (mGroup.getStatus_join() == 1 || mGroup.getIsCheck() != 1) {
            this.f55668j.setVisibility(0);
            this.f55666h.setVisibility(0);
            if (m61061a(mGroup)) {
                if (mGroup.getLogo_img() == null || C26117w.m106865q(mGroup.getLogo_img().getImgUrl())) {
                    this.f55666h.setVisibility(8);
                } else {
                    int screenWidth = getScreenWidth();
                    int iM23592a = (int) C6514d.m23592a(this.f55659a, 146.0f);
                    GroupImage logo_img = mGroup.getLogo_img();
                    String imgUrl = logo_img.getImgUrl();
                    if (logo_img.getWidth() > screenWidth && logo_img.getHeight() > iM23592a) {
                        imgUrl = ImageUrlBuilder.m98169l(imgUrl).m98180k(screenWidth).m98174e(iM23592a).m98171b();
                    }
                    C26119y.m106940p(this.f55659a, imgUrl, this.f55666h);
                }
            }
            GroupAuth groupAuth = mGroup.getGroupAuth();
            if (groupAuth == null) {
                return;
            }
            if (groupAuth.getShowAnnouncement() != 1 && groupAuth.getShowDataFolder() != 1 && groupAuth.getShowCmem() != 1 && groupAuth.getShowGroupChat() != 1) {
                this.f55665g.setVisibility(8);
                return;
            }
            if (groupAuth.getShowAnnouncement() == 1) {
                this.f55662d.setVisibility(0);
            } else {
                this.f55662d.setVisibility(8);
            }
            if (groupAuth.getShowNotice() == 1) {
                this.f55663e.setVisibility(0);
            } else {
                this.f55663e.setVisibility(8);
            }
            if (groupAuth.getShowDataFolder() == 1) {
                this.f55660b.setVisibility(0);
            } else {
                this.f55660b.setVisibility(8);
            }
            if (groupAuth.getShowCmem() == 1) {
                this.f55661c.setVisibility(0);
            } else {
                this.f55661c.setVisibility(8);
            }
            if (groupAuth.getShowGroupChat() == 1 && mGroup.getShowGroupChat() == 1) {
                this.f55664f.setVisibility(0);
            } else {
                this.f55664f.setVisibility(8);
            }
        }
    }

    public void setOnCateItemClickListener(InterfaceC15834a onCateItemClickListener) {
        this.f55669k = onCateItemClickListener;
    }

    public ViewTopicListHead(Context context, AttributeSet attrs) {
        super(context, attrs);
        m61063c(context);
    }

    /* renamed from: a */
    public final boolean m61061a(Group mGroup) {
        boolean z11 = true;
        if (mGroup.getShowPic() != 1) {
            z11 = false;
        }
        if (z11) {
            this.f55667i.setVisibility(0);
            return z11;
        }
        this.f55667i.setVisibility(8);
        return z11;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC15834a interfaceC15834a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f55660b) {
            InterfaceC15834a interfaceC15834a2 = this.f55669k;
            if (interfaceC15834a2 != null) {
                interfaceC15834a2.m61065a();
            }
        } else if (v11 == this.f55661c) {
            InterfaceC15834a interfaceC15834a3 = this.f55669k;
            if (interfaceC15834a3 != null) {
                interfaceC15834a3.m61069e();
            }
        } else if (v11 == this.f55662d) {
            InterfaceC15834a interfaceC15834a4 = this.f55669k;
            if (interfaceC15834a4 != null) {
                interfaceC15834a4.m61066b();
            }
        } else if (v11 == this.f55663e) {
            InterfaceC15834a interfaceC15834a5 = this.f55669k;
            if (interfaceC15834a5 != null) {
                interfaceC15834a5.m61068d();
            }
        } else if (v11 == this.f55664f && (interfaceC15834a = this.f55669k) != null) {
            interfaceC15834a.m61067c();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
