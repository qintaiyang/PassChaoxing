package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26118x;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;
import p688jk.C35159e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewNoticeItem extends LinearLayout {

    /* renamed from: A */
    public CheckBox f72340A;

    /* renamed from: B */
    public boolean f72341B;

    /* renamed from: C */
    public TextView f72342C;

    /* renamed from: D */
    public TextView f72343D;

    /* renamed from: E */
    public int f72344E;

    /* renamed from: F */
    public String f72345F;

    /* renamed from: G */
    public TextView f72346G;

    /* renamed from: H */
    public int f72347H;

    /* renamed from: I */
    public int f72348I;

    /* renamed from: J */
    public int f72349J;

    /* renamed from: K */
    public int f72350K;

    /* renamed from: L */
    public Paint f72351L;

    /* renamed from: M */
    public int f72352M;

    /* renamed from: N */
    public int f72353N;

    /* renamed from: O */
    public int f72354O;

    /* renamed from: P */
    public String f72355P;

    /* renamed from: a */
    public LayoutInflater f72356a;

    /* renamed from: b */
    public Context f72357b;

    /* renamed from: c */
    public ImageView f72358c;

    /* renamed from: d */
    public ImageView f72359d;

    /* renamed from: e */
    public LinearLayout f72360e;

    /* renamed from: f */
    public NoticeListItemView f72361f;

    /* renamed from: g */
    public ImageView f72362g;

    /* renamed from: h */
    public TextView f72363h;

    /* renamed from: i */
    public TextView f72364i;

    /* renamed from: j */
    public TextView f72365j;

    /* renamed from: k */
    public TextView f72366k;

    /* renamed from: l */
    public TextView f72367l;

    /* renamed from: m */
    public TextView f72368m;

    /* renamed from: n */
    public TextView f72369n;

    /* renamed from: o */
    public TextView f72370o;

    /* renamed from: p */
    public TextView f72371p;

    /* renamed from: q */
    public TextView f72372q;

    /* renamed from: r */
    public View f72373r;

    /* renamed from: s */
    public LinearLayout f72374s;

    /* renamed from: t */
    public TextView f72375t;

    /* renamed from: u */
    public TextView f72376u;

    /* renamed from: v */
    public TextView f72377v;

    /* renamed from: w */
    public TextView f72378w;

    /* renamed from: x */
    public ImageView f72379x;

    /* renamed from: y */
    public C24207u f72380y;

    /* renamed from: z */
    public InterfaceC19711h f72381z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$a */
    public class ViewOnClickListenerC19704a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72382a;

        public ViewOnClickListenerC19704a(final NoticeInfo val$noticeInfo) {
            this.f72382a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewNoticeItem.this.f72381z != null && !ViewNoticeItem.this.f72341B) {
                if (this.f72382a.getTop() == 1) {
                    ViewNoticeItem.this.f72381z.mo75721b1(this.f72382a);
                } else {
                    ViewNoticeItem.this.f72381z.mo75723i0(this.f72382a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$b */
    public class ViewOnClickListenerC19705b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72384a;

        public ViewOnClickListenerC19705b(final NoticeInfo val$noticeInfo) {
            this.f72384a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewNoticeItem.this.f72381z != null) {
                ViewNoticeItem viewNoticeItem = ViewNoticeItem.this;
                if (!viewNoticeItem.f72341B) {
                    if (viewNoticeItem.f72344E == 4001) {
                        viewNoticeItem.f72381z.mo75726y4(this.f72384a);
                    } else {
                        viewNoticeItem.f72381z.mo75712A1(this.f72384a);
                    }
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$c */
    public class ViewOnClickListenerC19706c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72386a;

        public ViewOnClickListenerC19706c(final NoticeInfo val$noticeInfo) {
            this.f72386a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewNoticeItem.this.f72381z != null) {
                ViewNoticeItem viewNoticeItem = ViewNoticeItem.this;
                if (!viewNoticeItem.f72341B) {
                    viewNoticeItem.f72381z.mo75722h5(this.f72386a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$d */
    public class ViewOnClickListenerC19707d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72388a;

        public ViewOnClickListenerC19707d(final NoticeInfo val$noticeInfo) {
            this.f72388a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewNoticeItem.this.f72381z != null) {
                ViewNoticeItem viewNoticeItem = ViewNoticeItem.this;
                if (!viewNoticeItem.f72341B) {
                    viewNoticeItem.f72381z.mo75725w0(this.f72388a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$e */
    public class ViewOnClickListenerC19708e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72390a;

        public ViewOnClickListenerC19708e(final NoticeInfo val$noticeInfo) {
            this.f72390a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewNoticeItem.this.f72381z != null) {
                ViewNoticeItem viewNoticeItem = ViewNoticeItem.this;
                if (!viewNoticeItem.f72341B) {
                    viewNoticeItem.f72381z.mo75724l1(this.f72390a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$f */
    public class ViewOnClickListenerC19709f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72392a;

        public ViewOnClickListenerC19709f(final NoticeInfo val$noticeInfo) {
            this.f72392a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ViewNoticeItem.this.f72381z != null) {
                ViewNoticeItem viewNoticeItem = ViewNoticeItem.this;
                if (!viewNoticeItem.f72341B) {
                    viewNoticeItem.f72381z.mo75715H0(this.f72392a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$g */
    public class ViewOnClickListenerC19710g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f72394a;

        public ViewOnClickListenerC19710g(final String val$uid) {
            this.f72394a = val$uid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoticeItem.this.getContext().startActivity(C24702w.m101055b(ViewNoticeItem.this.getContext(), null, this.f72394a));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeItem$h */
    public interface InterfaceC19711h {
        /* renamed from: A1 */
        void mo75712A1(NoticeInfo noticeInfo);

        /* renamed from: H0 */
        void mo75715H0(NoticeInfo noticeInfo);

        /* renamed from: b1 */
        void mo75721b1(NoticeInfo noticeInfo);

        /* renamed from: h5 */
        void mo75722h5(NoticeInfo noticeInfo);

        /* renamed from: i0 */
        void mo75723i0(NoticeInfo noticeInfo);

        /* renamed from: l1 */
        void mo75724l1(NoticeInfo noticeInfo);

        /* renamed from: w0 */
        void mo75725w0(NoticeInfo noticeInfo);

        /* renamed from: y4 */
        void mo75726y4(NoticeInfo noticeInfo);
    }

    public ViewNoticeItem(Context context) {
        super(context);
        this.f72349J = 0;
        this.f72350K = 0;
        m77629c(context);
    }

    /* renamed from: b */
    public final boolean m77628b(String target) {
        if (target == null || target.length() == 0) {
            return true;
        }
        return !Pattern.compile("\\S").matcher(target).find();
    }

    /* renamed from: g */
    public void m77633g(ImageView img_cover, int shape, int forceDark) {
        if (shape == 1) {
            if (forceDark == 2) {
                img_cover.setBackgroundResource(C26118x.m106878d(getContext(), C8207R.drawable.fg_group_head_dark));
                return;
            } else {
                img_cover.setBackgroundResource(C26118x.m106878d(getContext(), C25727R.drawable.fg_group_head));
                return;
            }
        }
        if (shape == 2) {
            if (forceDark == 2) {
                img_cover.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round_night));
                setBackgroundColor(-1);
            } else {
                img_cover.setImageResource(C26118x.m106878d(getContext(), C8207R.drawable.bg_conversation_head_round_new));
                setBackgroundColor(-1);
            }
        }
    }

    /* renamed from: h */
    public void m77634h(ImageView img1, String imageUrl) {
        m77635i(img1, imageUrl, 0);
    }

    public void setNoticeInfo(final NoticeInfo noticeInfo) {
        long j11;
        NoticeInfo noticeInfo2;
        if (this.f72341B) {
            this.f72340A.setVisibility(0);
        } else {
            this.f72340A.setVisibility(8);
        }
        this.f72361f.setNum(0);
        if (this.f72354O == 0) {
            this.f72346G.setVisibility(8);
            if ((noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) && noticeInfo.getRedDot() == 0 && this.f72344E != C10883e.f36861j) {
                this.f72369n.setVisibility(0);
            } else {
                this.f72369n.setVisibility(8);
            }
        } else if (noticeInfo.getFoldId() <= 0 || !((noticeInfo.getFoldTag() == 0 || this.f72348I == 4) && noticeInfo.getSendTag() == 0)) {
            this.f72346G.setVisibility(8);
            if ((noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) && noticeInfo.getRedDot() == 0 && this.f72344E != C10883e.f36861j) {
                this.f72369n.setVisibility(0);
                this.f72346G.setVisibility(8);
            } else {
                this.f72369n.setVisibility(8);
            }
        } else {
            int allCount = noticeInfo.getAllCount();
            int unReadCount = noticeInfo.getUnReadCount();
            if (unReadCount <= 0) {
                if (this.f72347H != 5) {
                    this.f72361f.setNum(allCount);
                }
                this.f72369n.setVisibility(8);
                this.f72346G.setVisibility(8);
            } else if (allCount <= 1) {
                this.f72346G.setVisibility(8);
                this.f72369n.setVisibility(0);
            } else if (this.f72347H == 5) {
                this.f72346G.setVisibility(8);
                if ((noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) && noticeInfo.getRedDot() == 0 && this.f72344E != C10883e.f36861j) {
                    this.f72369n.setVisibility(0);
                } else {
                    this.f72369n.setVisibility(8);
                }
            } else {
                this.f72361f.setNum(allCount);
                this.f72346G.setVisibility(0);
                this.f72369n.setVisibility(8);
                this.f72346G.setText(unReadCount + "");
            }
        }
        String strReplaceAll = "【附件】";
        if (noticeInfo.getSourceType() == 3) {
            m77631e(noticeInfo);
            noticeInfo2 = noticeInfo;
            j11 = 0;
        } else {
            LinearLayout linearLayout = this.f72374s;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            this.f72373r.setVisibility(0);
            j11 = 0;
            this.f72364i.setText(C10025l.m38274g(noticeInfo.getInsertTime(), this.f72357b));
            this.f72364i.setContentDescription(C10025l.m38286s(noticeInfo.getInsertTime()));
            C22796u.m91479f(this.f72361f, m77628b(noticeInfo.getTitle()) ? !TextUtils.isEmpty(this.f72345F) ? "无标题" : !m77628b(noticeInfo.getContent()) ? noticeInfo.getContent().trim().replaceAll("[\r|\n]", " ") : ((noticeInfo.getImgs() == null || noticeInfo.getImgs().isEmpty()) && (TextUtils.isEmpty(noticeInfo.getImgStr()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo.getImgStr()) || "null".equals(noticeInfo.getImgStr()))) ? (TextUtils.isEmpty(noticeInfo.getAttachment()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo.getAttachment())) ? "【未命名】" : "【附件】" : "【图片】" : noticeInfo.getTitle().trim());
            if (noticeInfo.getSendTag() == 0) {
                String strM74968c = C19065e.m74966a().m74968c(noticeInfo.getCreaterPuid() + "");
                if (TextUtils.isEmpty(strM74968c)) {
                    C24207u c24207u = this.f72380y;
                    if (c24207u != null) {
                        strM74968c = c24207u.m98813Z(noticeInfo.getCreaterPuid() + "", noticeInfo.getCreaterName());
                    } else {
                        strM74968c = noticeInfo.getCreaterName();
                    }
                }
                if (noticeInfo.getStatus() == -1) {
                    if (noticeInfo.getSourceType() == 10000 || noticeInfo.getSourceType() == 20000) {
                        this.f72365j.setVisibility(8);
                        this.f72367l.setVisibility(8);
                    } else if (noticeInfo.getCount_read() == 0) {
                        this.f72365j.setVisibility(0);
                        this.f72367l.setVisibility(8);
                        this.f72365j.setText(strM74968c);
                    } else {
                        this.f72365j.setVisibility(0);
                        this.f72367l.setVisibility(8);
                        this.f72367l.setText("");
                        this.f72365j.setText(strM74968c);
                    }
                } else if (noticeInfo.getSourceType() == 10000 || noticeInfo.getSourceType() == 20000) {
                    this.f72365j.setVisibility(8);
                    this.f72367l.setVisibility(8);
                } else if (noticeInfo.getCount_read() == 0) {
                    this.f72365j.setVisibility(0);
                    this.f72367l.setVisibility(8);
                    this.f72367l.setText("");
                    this.f72365j.setText(strM74968c);
                } else {
                    this.f72365j.setVisibility(0);
                    this.f72367l.setVisibility(8);
                    this.f72367l.setText("");
                    this.f72365j.setText(strM74968c);
                }
                noticeInfo2 = noticeInfo;
            } else {
                noticeInfo2 = noticeInfo;
                String strM74973h = C19065e.m74966a().m74973h(noticeInfo2);
                if (TextUtils.isEmpty(strM74973h)) {
                    strM74973h = (noticeInfo2.getReceiverArray() == null || noticeInfo2.getReceiverStr() == null) ? noticeInfo2.getNames() : noticeInfo2.getReceiverStr();
                }
                if (noticeInfo2.getStatus() == -1) {
                    this.f72365j.setText(this.f72355P + strM74973h);
                    this.f72367l.setVisibility(8);
                    this.f72367l.setText("");
                } else {
                    this.f72365j.setVisibility(0);
                    this.f72367l.setVisibility(8);
                    this.f72367l.setText("");
                    this.f72365j.setText(this.f72355P + strM74973h);
                }
            }
        }
        if (!TextUtils.isEmpty(this.f72345F)) {
            if (!m77628b(noticeInfo2.getContent())) {
                strReplaceAll = noticeInfo2.getContent().trim().replaceAll("[\r|\n]", " ");
            } else if ((noticeInfo2.getImgs() != null && !noticeInfo2.getImgs().isEmpty()) || (!TextUtils.isEmpty(noticeInfo2.getImgStr()) && !HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo2.getImgStr()) && !"null".equals(noticeInfo2.getImgStr()))) {
                strReplaceAll = "【图片】";
            } else if (TextUtils.isEmpty(noticeInfo2.getAttachment()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(noticeInfo2.getAttachment())) {
                strReplaceAll = null;
            }
            if (TextUtils.isEmpty(strReplaceAll)) {
                this.f72366k.setVisibility(8);
            } else {
                this.f72366k.setVisibility(0);
                Rect rect = new Rect();
                this.f72351L.getTextBounds(strReplaceAll, 0, strReplaceAll.length(), rect);
                int iWidth = rect.width();
                int iIndexOf = strReplaceAll.indexOf(this.f72345F);
                this.f72366k.setEllipsize(TextUtils.TruncateAt.END);
                if (this.f72349J >= iWidth || iIndexOf <= 2) {
                    C22796u.m91479f(this.f72366k, strReplaceAll);
                } else {
                    String str = C35212b.f133044f + strReplaceAll.substring(iIndexOf - 2);
                    this.f72351L.getTextBounds(str, 0, str.length(), rect);
                    if (rect.width() < this.f72349J) {
                        this.f72366k.setEllipsize(TextUtils.TruncateAt.START);
                        C22796u.m91479f(this.f72366k, strReplaceAll);
                    } else {
                        C22796u.m91479f(this.f72366k, str);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(noticeInfo2.getUu_id())) {
            m77634h(this.f72358c, noticeInfo2.getLogo());
        } else {
            if (noticeInfo2.getSourceType() == 1000) {
                m77637k(this.f72358c, C8207R.drawable.znxh);
            } else {
                m77637k(this.f72358c, C8207R.drawable.f26733tz);
            }
            this.f72367l.setVisibility(8);
            if (TextUtils.isEmpty(noticeInfo2.getToNameStr())) {
                this.f72365j.setVisibility(8);
            } else {
                this.f72365j.setText(this.f72357b.getString(C8207R.string.pcenter_message_Tosomeone_d) + noticeInfo2.getToNameStr());
            }
            this.f72369n.setVisibility(8);
            this.f72346G.setVisibility(8);
        }
        if (noticeInfo2.getExtendParam() != null && noticeInfo2.getExtendParam().getShowRead() == 1) {
            this.f72367l.setVisibility(8);
        }
        setWidth(noticeInfo);
        if (noticeInfo2.getTop() != 1 || this.f72347H == 5) {
            this.f72363h.setVisibility(8);
        } else {
            this.f72363h.setVisibility(0);
        }
        if (noticeInfo2.getDraft_type() == 1) {
            this.f72379x.setVisibility(0);
            if (noticeInfo2.getSend_status() == 1) {
                this.f72379x.setBackgroundResource(C8207R.drawable.ic_notice_sending);
            } else {
                this.f72379x.setBackgroundResource(C8207R.drawable.ic_notice_send_failed);
            }
        } else if (noticeInfo2.getIsProcess() == 1) {
            this.f72379x.setVisibility(0);
            this.f72379x.measure(0, 0);
        } else {
            this.f72379x.setVisibility(8);
        }
        if (this.f72367l.getVisibility() == 0) {
            this.f72367l.measure(0, 0);
            this.f72350K = (int) (this.f72350K - (this.f72367l.getMeasuredWidth() + C6514d.m23592a(getContext(), 15.0f)));
        }
        this.f72365j.setMaxWidth(this.f72350K);
        setListener(noticeInfo);
        C6784m.m24779o(this.f72362g, noticeInfo2.getSendTime() > j11);
        if (noticeInfo2.getSendTime() <= j11) {
            this.f72364i.setTextColor(this.f72353N);
            return;
        }
        this.f72364i.setTextColor(this.f72352M);
        C6784m.m24777m(this.f72364i, DateUtils.getTimedSendTime(new Date(noticeInfo2.getSendTime())) + " 发出");
    }

    private void setListener(NoticeInfo noticeInfo) {
        this.f72372q.setOnClickListener(new ViewOnClickListenerC19704a(noticeInfo));
        this.f72370o.setOnClickListener(new ViewOnClickListenerC19705b(noticeInfo));
        this.f72371p.setOnClickListener(new ViewOnClickListenerC19706c(noticeInfo));
        this.f72342C.setOnClickListener(new ViewOnClickListenerC19707d(noticeInfo));
        this.f72343D.setOnClickListener(new ViewOnClickListenerC19708e(noticeInfo));
        this.f72368m.setOnClickListener(new ViewOnClickListenerC19709f(noticeInfo));
    }

    private void setWidth(NoticeInfo noticeInfo) {
        int i11;
        int i12;
        int i13;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f72360e.getLayoutParams();
        if (this.f72344E == C10883e.f36861j) {
            this.f72372q.setVisibility(8);
            this.f72370o.setVisibility(8);
            this.f72371p.setVisibility(8);
            this.f72342C.setVisibility(8);
            this.f72368m.setVisibility(8);
            layoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f72357b, 0)) - 1.0f);
            this.f72360e.setLayoutParams(layoutParams);
            return;
        }
        if (TextUtils.isEmpty(noticeInfo.getUu_id())) {
            int i14 = this.f72344E;
            if (i14 == 4000 || i14 == 4001 || i14 == C10883e.f36853f) {
                this.f72372q.setVisibility(8);
                i11 = 0;
            } else {
                this.f72372q.setVisibility(0);
                if (noticeInfo.getTop() == 0) {
                    this.f72372q.setText(this.f72357b.getString(C8207R.string.grouplist_Top));
                    this.f72372q.getLayoutParams().width = (int) C6514d.m23592a(this.f72357b, 56.0f);
                    i11 = 56;
                } else {
                    this.f72372q.setText(this.f72357b.getString(C8207R.string.grouplist_Unpin));
                    this.f72372q.getLayoutParams().width = (int) C6514d.m23592a(this.f72357b, 86.0f);
                    i11 = 86;
                }
            }
            if (this.f72344E == 4001) {
                C6784m.m24777m(this.f72370o, getContext().getString(C8207R.string.recover));
            } else {
                C6784m.m24777m(this.f72370o, getContext().getString(C8207R.string.message_notice_recall));
            }
            if (((noticeInfo.getSendTag() != 1 || noticeInfo.getStatus() == 1) && this.f72344E != 4001) || this.f72344E == 4000) {
                this.f72370o.setVisibility(8);
            } else {
                this.f72370o.setVisibility(0);
                i11 += 56;
            }
            if (noticeInfo.getSendTag() == 1 || (i13 = this.f72344E) == C10883e.f36826J || i13 == 4001 || i13 == 4000 || i13 == C10883e.f36853f) {
                this.f72342C.setVisibility(8);
            } else {
                this.f72342C.setVisibility(0);
                i11 += 56;
            }
            if (noticeInfo.getSendTag() != 0 || noticeInfo.getRedDot() != 1 || (i12 = this.f72344E) == 4001 || i12 == 4000) {
                this.f72343D.setVisibility(8);
            } else {
                this.f72343D.setVisibility(0);
                i11 += 86;
                if (noticeInfo.getRedDot() == 0) {
                    this.f72343D.setText("标记已读");
                } else {
                    this.f72343D.setText(this.f72357b.getString(C8207R.string.sign_notice_unread));
                }
            }
            if (this.f72344E == 4000) {
                this.f72371p.setVisibility(0);
                i11 += 86;
            } else {
                this.f72371p.setVisibility(8);
            }
        } else {
            this.f72372q.setVisibility(8);
            this.f72370o.setVisibility(8);
            this.f72371p.setVisibility(8);
            this.f72342C.setVisibility(8);
            i11 = 0;
        }
        if (this.f72347H == 5) {
            this.f72372q.setVisibility(8);
            this.f72370o.setVisibility(8);
            this.f72342C.setVisibility(8);
            this.f72343D.setVisibility(8);
            this.f72371p.setVisibility(8);
            i11 = 0;
        }
        this.f72368m.setVisibility(0);
        layoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f72357b, i11 + 56)) - 1.0f);
        this.f72360e.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public final void m77629c(Context context) {
        this.f72357b = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f72356a = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8207R.layout.item_notice, this);
        this.f72358c = (ImageView) findViewById(C8207R.id.iv_icon);
        this.f72359d = (ImageView) findViewById(C8207R.id.iv_cover);
        this.f72360e = (LinearLayout) findViewById(C8207R.id.itemContainer);
        this.f72361f = (NoticeListItemView) findViewById(C8207R.id.tvName);
        this.f72362g = (ImageView) findViewById(C8207R.id.iv_sendTime);
        this.f72363h = (TextView) findViewById(C8207R.id.tv_top);
        this.f72364i = (TextView) findViewById(C8207R.id.tvTime);
        this.f72365j = (TextView) findViewById(C8207R.id.tvContent);
        this.f72366k = (TextView) findViewById(C8207R.id.search_content);
        this.f72367l = (TextView) findViewById(C8207R.id.tvUnread);
        this.f72368m = (TextView) findViewById(C8207R.id.tvDelete);
        this.f72370o = (TextView) findViewById(C8207R.id.tvRecall);
        this.f72371p = (TextView) findViewById(C8207R.id.tvUnFavorite);
        this.f72372q = (TextView) findViewById(C8207R.id.tvStick);
        this.f72369n = (TextView) findViewById(C8207R.id.tv_unread_count);
        this.f72346G = (TextView) findViewById(C8207R.id.red_tv_unread_count);
        this.f72373r = findViewById(C8207R.id.vNoticeBody);
        this.f72379x = (ImageView) findViewById(C8207R.id.iv_sign);
        this.f72340A = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f72342C = (TextView) findViewById(C8207R.id.tvMove);
        this.f72343D = (TextView) findViewById(C8207R.id.tvRead);
        if (C22002o.m87784a().m87790f(getContext())) {
            m77633g(this.f72359d, 2, 2);
        } else {
            m77633g(this.f72359d, 2, 1);
        }
        C35159e.m139539l(this.f72357b);
        if (C35159e.f132785j) {
            this.f72349J = C35159e.f132778c;
            this.f72350K = C35159e.f132779d;
            this.f72351L = C35159e.f132780e;
            this.f72352M = C35159e.f132781f;
            this.f72353N = C35159e.f132782g;
            this.f72354O = C35159e.f132783h;
            this.f72355P = C35159e.f132784i;
            return;
        }
        this.f72355P = this.f72357b.getString(C8207R.string.pcenter_message_Tosomeone_d);
        this.f72354O = C22775j0.m91364c(this.f72357b, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
        this.f72353N = this.f72357b.getResources().getColor(C25727R.color.color_999999);
        this.f72352M = this.f72357b.getResources().getColor(C25727R.color.blue_0099ff);
        Paint paint = new Paint();
        this.f72351L = paint;
        paint.setTextSize(C6514d.m23595d(this.f72357b, 14.0f));
        this.f72349J = (int) (C6515e.m23597b(C6515e.m23600e(this.f72357b)).getWidth() - C6514d.m23592a(this.f72357b, 80.0f));
        this.f72350K = (int) (C6515e.m23597b(C6515e.m23600e(this.f72357b)).getWidth() - C6514d.m23592a(this.f72357b, 110.0f));
    }

    /* renamed from: d */
    public final void m77630d() {
        View viewInflate;
        if (this.f72374s != null || (viewInflate = ((ViewStub) findViewById(C8207R.id.viewStub_notice_reward)).inflate()) == null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.vReward);
        this.f72374s = linearLayout;
        this.f72375t = (TextView) linearLayout.findViewById(C8207R.id.tvRewardUserName);
        this.f72376u = (TextView) this.f72374s.findViewById(C8207R.id.tvSubjectName);
        this.f72377v = (TextView) this.f72374s.findViewById(C8207R.id.tvRewardMoney);
        this.f72378w = (TextView) this.f72374s.findViewById(C8207R.id.tvRewardTime);
    }

    /* renamed from: e */
    public void m77631e(final NoticeInfo noticeInfo) {
        if (this.f72374s == null) {
            m77630d();
        }
        this.f72373r.setVisibility(8);
        this.f72374s.setVisibility(0);
        try {
            JSONObject jSONObject = new JSONObject(noticeInfo.getContent());
            this.f72375t.setText(jSONObject.optString("name"));
            this.f72376u.setText(jSONObject.optString("sepcialName"));
            this.f72377v.setText(jSONObject.optString("money"));
            this.f72378w.setText(C10025l.m38270c(noticeInfo.getInsertTime(), this.f72357b));
            this.f72375t.setOnClickListener(new ViewOnClickListenerC19710g(jSONObject.optString("uid")));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m77635i(ImageView img1, String imageUrl, int defaultIcon) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(imageUrl)) {
            arrayList.add(imageUrl);
        }
        if (defaultIcon != 0) {
            m77637k(img1, defaultIcon);
        }
        m77636j(img1, arrayList);
    }

    /* renamed from: j */
    public void m77636j(ImageView img1, List<String> imageUrls) {
        if (imageUrls == null || imageUrls.isEmpty()) {
            m77637k(img1, C25727R.drawable.ic_group_head_item);
        } else if (imageUrls.size() == 1) {
            m77632f(img1, imageUrls.get(0));
            img1.setVisibility(0);
        }
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f72341B = choiceModel;
    }

    public void setDeleteItemListener(InterfaceC19711h deleteItemListener) {
        this.f72381z = deleteItemListener;
    }

    public void setFrom(int from) {
        this.f72344E = from;
    }

    public void setIsShow(int isShow) {
        this.f72348I = isShow;
    }

    public void setKeyword(String keyword) {
        this.f72345F = keyword;
    }

    public void setNotice_fold_mode_show(int notice_fold_mode_show) {
        this.f72347H = notice_fold_mode_show;
    }

    public void setNotice_session_mode(int notice_session_mode) {
        this.f72354O = notice_session_mode;
    }

    /* renamed from: f */
    public final void m77632f(ImageView ivAvatar, String imageUrl) {
        C26119y.m106942q(getContext(), ImageUrlBuilder.m98169l(imageUrl).m98180k(120).m98171b(), ivAvatar, C25727R.drawable.ic_group_head_item);
    }

    /* renamed from: k */
    public void m77637k(ImageView img, int id2) {
        img.setImageResource(id2);
        img.setVisibility(0);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (C22002o.m87784a().m87790f(getContext())) {
            m77633g(this.f72359d, 2, 2);
        } else {
            m77633g(this.f72359d, 2, 1);
        }
    }

    public ViewNoticeItem(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f72349J = 0;
        this.f72350K = 0;
        this.f72380y = C24207u.m98746M(context);
        m77629c(context);
    }
}
