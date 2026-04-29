package com.chaoxing.mobile.notify.widget;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import bi.C2979d;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.p230ui.ViewTopicBody;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22789q0;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p047bk.C2986a;
import p054c0.C3046g;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewNoticeBody extends ViewTopicBody {

    /* renamed from: A1 */
    public View f72259A1;

    /* renamed from: B1 */
    public TextView f72260B1;

    /* renamed from: C1 */
    public TextView f72261C1;

    /* renamed from: D1 */
    public TextView f72262D1;

    /* renamed from: E1 */
    public Button f72263E1;

    /* renamed from: F1 */
    public TextView f72264F1;

    /* renamed from: G1 */
    public int f72265G1;

    /* renamed from: H1 */
    public TextView f72266H1;

    /* renamed from: I1 */
    public LinearLayout f72267I1;

    /* renamed from: J1 */
    public ImageView f72268J1;

    /* renamed from: K1 */
    public View f72269K1;

    /* renamed from: c1 */
    public Context f72270c1;

    /* renamed from: d1 */
    public View f72271d1;

    /* renamed from: e1 */
    public TextView f72272e1;

    /* renamed from: f1 */
    public TextView f72273f1;

    /* renamed from: g1 */
    public TextView f72274g1;

    /* renamed from: h1 */
    public TextView f72275h1;

    /* renamed from: i1 */
    public TextView f72276i1;

    /* renamed from: j1 */
    public TextView f72277j1;

    /* renamed from: k1 */
    public TextView f72278k1;

    /* renamed from: l1 */
    public TextView f72279l1;

    /* renamed from: m1 */
    public TextView f72280m1;

    /* renamed from: n1 */
    public View f72281n1;

    /* renamed from: o1 */
    public View f72282o1;

    /* renamed from: p1 */
    public View f72283p1;

    /* renamed from: q1 */
    public LinearLayout f72284q1;

    /* renamed from: r1 */
    public LayoutInflater f72285r1;

    /* renamed from: s1 */
    public ArrayList<String> f72286s1;

    /* renamed from: t1 */
    public InterfaceC19698n f72287t1;

    /* renamed from: u1 */
    public NoticeInfo f72288u1;

    /* renamed from: v1 */
    public AttachmentViewLayout f72289v1;

    /* renamed from: w1 */
    public int f72290w1;

    /* renamed from: x1 */
    public int f72291x1;

    /* renamed from: y1 */
    public String f72292y1;

    /* renamed from: z1 */
    public boolean f72293z1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$a */
    public class C19685a extends C22789q0.b {
        public C19685a() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            ViewNoticeBody.this.f72293z1 = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$b */
    public class C19686b extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f72295a;

        public C19686b(final String val$puid) {
            this.f72295a = val$puid;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ViewNoticeBody.this.m77618y0(this.f72295a);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$c */
    public class C19687c implements Observer<C32518b<TData<NoticeSendAuthInfo>>> {
        public C19687c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeSendAuthInfo>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<NoticeSendAuthInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        NoticeSendAuthInfo data = tData.getData();
                        if ((data.getShowEmailRemindSet() == 0 && data.getShowSmsRemindSet() == 0 && data.getShowVoiceRemindSet() == 0 && data.getShowAppRemindSet() == 0 && data.getShowWxRemindSet() == 0) || ViewNoticeBody.this.f72288u1.isGrayReadTag()) {
                            ViewNoticeBody.this.f72262D1.setVisibility(8);
                        } else if (ViewNoticeBody.this.f72288u1.getSourceType() <= 4002) {
                            if (ViewNoticeBody.this.f72288u1.getSend_sign() != 1 || ViewNoticeBody.this.f72288u1.getStatus() == 1 || ViewNoticeBody.this.f72288u1.getCount_read() == ViewNoticeBody.this.f72288u1.getCount_all()) {
                                ViewNoticeBody.this.f72262D1.setVisibility(8);
                            } else {
                                ViewNoticeBody.this.f72262D1.setVisibility(0);
                            }
                        }
                        ViewNoticeBody.this.m77603A0();
                        return;
                    }
                    C6518a.m23606k(ViewNoticeBody.this.f72270c1, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && tDataApiResponse.f125856d != null) {
                C6518a.m23606k(ViewNoticeBody.this.f72270c1, tDataApiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$d */
    public class ViewOnClickListenerC19688d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f72298a;

        public ViewOnClickListenerC19688d(final int val$offset) {
            this.f72298a = val$offset;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoticeBody viewNoticeBody = ViewNoticeBody.this;
            viewNoticeBody.m77604B0(this.f72298a, viewNoticeBody.f72286s1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$e */
    public class ViewTreeObserverOnGlobalLayoutListenerC19689e implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC19689e() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewNoticeBody.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$f */
    public class ViewOnLongClickListenerC19690f implements View.OnLongClickListener {
        public ViewOnLongClickListenerC19690f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewNoticeBody.this.m77608N();
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$g */
    public class ViewOnClickListenerC19691g implements View.OnClickListener {
        public ViewOnClickListenerC19691g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ViewNoticeBody.this.f72287t1 != null) {
                ViewNoticeBody.this.f72287t1.mo77314c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$h */
    public class ViewOnClickListenerC19692h implements View.OnClickListener {
        public ViewOnClickListenerC19692h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewNoticeBody.this.f72287t1 != null) {
                ViewNoticeBody.this.f72287t1.mo77313b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$i */
    public class ViewOnClickListenerC19693i implements View.OnClickListener {
        public ViewOnClickListenerC19693i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewNoticeBody.this.f72287t1 != null) {
                ViewNoticeBody.this.f72287t1.mo77315d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$j */
    public class C19694j implements PopupWindow.OnDismissListener {
        public C19694j() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ViewNoticeBody.this.f72272e1.setBackgroundColor(-1);
            ViewNoticeBody.this.f72273f1.setBackgroundColor(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$k */
    public class ViewOnClickListenerC19695k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f72306a;

        public ViewOnClickListenerC19695k(final PopupWindow val$pw) {
            this.f72306a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f72306a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f72306a.dismiss();
            }
            ViewNoticeBody.this.m77616x();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$l */
    public class ViewOnClickListenerC19696l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f72308a;

        public ViewOnClickListenerC19696l(final PopupWindow val$pw) {
            this.f72308a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f72308a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f72308a.dismiss();
            }
            if (ViewNoticeBody.this.f72287t1 != null) {
                ViewNoticeBody.this.f72287t1.mo77318g();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$m */
    public class ViewOnClickListenerC19697m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72310a;

        public ViewOnClickListenerC19697m(final NoticeInfo val$noticeInfo) {
            this.f72310a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoticeBody.this.m77618y0(this.f72310a.getCreaterPuid() + "");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewNoticeBody$n */
    public interface InterfaceC19698n {
        /* renamed from: a */
        void mo77312a();

        /* renamed from: b */
        void mo77313b();

        /* renamed from: c */
        void mo77314c();

        /* renamed from: d */
        void mo77315d();

        /* renamed from: e */
        void mo77316e();

        /* renamed from: f */
        void mo77317f();

        /* renamed from: g */
        void mo77318g();
    }

    public ViewNoticeBody(Context context) {
        super(context);
        this.f72293z1 = false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody
    public void setPraiseState(int state) {
        if (state == 0) {
            this.f72263E1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f72263E1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: t0 */
    public final ArrayList<NoticePersonnelInfo> m77612t0(ArrayList<NoticePersonnelInfo> list) {
        if (!C33960f.m137131g(list)) {
            Iterator<NoticePersonnelInfo> it = list.iterator();
            while (it.hasNext()) {
                NoticePersonnelInfo next = it.next();
                String strM74968c = C19065e.m74966a().m74968c(next.getPuid());
                if (!C26117w.m106867s(strM74968c)) {
                    next.setName(strM74968c);
                }
            }
        }
        return list;
    }

    /* renamed from: u0 */
    public final CharSequence m77613u0(ArrayList<NoticePersonnelInfo> infoList) {
        if (C33960f.m137131g(infoList)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator<NoticePersonnelInfo> it = infoList.iterator();
        while (it.hasNext()) {
            NoticePersonnelInfo next = it.next();
            if (next != null) {
                String name = next.getName();
                int type = next.getType();
                String puid = next.getPuid();
                if (name != null) {
                    if (type != 1 || C26117w.m106867s(puid)) {
                        spannableStringBuilder.append((CharSequence) name).append((CharSequence) "、");
                    } else {
                        spannableStringBuilder.append((CharSequence) m77611s0(puid, name)).append((CharSequence) "、");
                    }
                }
            }
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        SpannableString spannableString = new SpannableString(spannableStringBuilder);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C25727R.color.color_999999)), 0, spannableString.length(), 33);
        return spannableString;
    }

    /* renamed from: A0 */
    public final void m77603A0() {
        this.f72274g1.setMaxWidth(((((((int) (C6515e.m23597b(C6515e.m23600e(this.f72270c1)).getWidth() - C6514d.m23592a(this.f72270c1, 30.0f))) - m77614v0(this.f72275h1, 8.0f)) - m77614v0(this.f72267I1, 8.0f)) - m77614v0(this.f72260B1, 8.0f)) - m77614v0(this.f72261C1, 18.0f)) - m77614v0(this.f72262D1, 18.0f));
    }

    /* renamed from: B0 */
    public final void m77604B0(int offset, ArrayList<String> imageUrlList) {
        if (CommonUtils.isFastClick(C23470c.f86893b)) {
            return;
        }
        TopicImageViewerActivity.m60133E5(this.f72270c1, imageUrlList, offset, true);
    }

    /* renamed from: C0 */
    public final void m77605C0() throws Resources.NotFoundException {
        ArrayList<Attachment> list_attachment = this.f72288u1.getList_attachment();
        if (list_attachment == null) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C17351f.m67375k(this.f72289v1, !C26117w.m106852d(puid, this.f72288u1.getCreaterPuid() + ""));
        this.f72289v1.setShowTailView(false);
        this.f72289v1.setAttachmentList(list_attachment);
    }

    @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody
    /* renamed from: G */
    public void mo61021G(Context context) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f72270c1 = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f72285r1 = layoutInflaterFrom;
        this.f72271d1 = layoutInflaterFrom.inflate(C8207R.layout.view_notify_body, (ViewGroup) null);
        addView(this.f72271d1, new RelativeLayout.LayoutParams(-1, -2));
        this.f72265G1 = (int) (C6515e.m23597b(C6515e.m23600e(this.f72270c1)).getWidth() - C6514d.m23592a(this.f72270c1, 24.0f));
        m77607H(this.f72271d1);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC19689e());
    }

    /* renamed from: H */
    public final void m77607H(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f72272e1 = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f72263E1 = (Button) view.findViewById(C8207R.id.btnPraise);
        this.f72264F1 = (TextView) view.findViewById(C8207R.id.tv_praise_count);
        this.f72272e1.setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f72273f1 = textView;
        textView.setOnClickListener(this);
        this.f72274g1 = (TextView) view.findViewById(C8207R.id.tv_sender_name);
        this.f72275h1 = (TextView) view.findViewById(C8207R.id.tv_sender_time);
        this.f72281n1 = view.findViewById(C8207R.id.vg_reader_count);
        this.f72282o1 = view.findViewById(C8207R.id.vg_send_name);
        this.f72283p1 = view.findViewById(C8207R.id.vg_send_name_cs);
        this.f72276i1 = (TextView) view.findViewById(C8207R.id.tv_reader_count);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_reader_names);
        this.f72277j1 = textView2;
        textView2.setMovementMethod(C19725a.m77689a());
        this.f72277j1.setHighlightColor(0);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tv_reader_names_cs);
        this.f72278k1 = textView3;
        textView3.setMovementMethod(C19725a.m77689a());
        this.f72278k1.setHighlightColor(0);
        this.f72266H1 = (TextView) view.findViewById(C8207R.id.tv_sender);
        this.f72267I1 = (LinearLayout) view.findViewById(C8207R.id.ll_read);
        this.f72279l1 = (TextView) view.findViewById(C8207R.id.tv_send);
        this.f72280m1 = (TextView) view.findViewById(C8207R.id.tv_send_cs);
        this.f72260B1 = (TextView) view.findViewById(C8207R.id.tv_edit);
        this.f72261C1 = (TextView) view.findViewById(C8207R.id.tv_retracement);
        this.f72262D1 = (TextView) view.findViewById(C8207R.id.tv_unread_reminder);
        this.f72268J1 = (ImageView) view.findViewById(C8207R.id.ivPraiseTopLine);
        this.f72269K1 = view.findViewById(C8207R.id.dividerLine);
        this.f72289v1 = (AttachmentViewLayout) C6783l.m24761k(this, C8207R.id.view_attachments);
        this.f72260B1.setOnClickListener(this);
        this.f72261C1.setOnClickListener(this);
        this.f72262D1.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C8207R.id.llImage);
        this.f72284q1 = linearLayout;
        linearLayout.setOnLongClickListener(new ViewOnLongClickListenerC19690f());
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlPraiseUser);
        this.f55580n = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f55581o = (TextView) view.findViewById(C8207R.id.tvPraiseUser);
        m77609q0();
        m77610r0();
        this.f72281n1.setOnClickListener(this);
        Button button = (Button) view.findViewById(C8207R.id.btnReplyOrder);
        this.f55592z = button;
        button.setOnClickListener(new ViewOnClickListenerC19691g());
        this.f72263E1.setOnClickListener(new ViewOnClickListenerC19692h());
        View viewFindViewById = view.findViewById(C8207R.id.viewLoadAll);
        this.f72259A1 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f72259A1.setOnClickListener(new ViewOnClickListenerC19693i());
    }

    /* renamed from: N */
    public final void m77608N() {
        ViewTopicBody.InterfaceC15816l0 interfaceC15816l0 = this.f55585s;
        if (interfaceC15816l0 != null) {
            interfaceC15816l0.mo59587h();
        }
        if (this.f72288u1 == null) {
            return;
        }
        this.f72273f1.setBackgroundColor(Color.parseColor("#FF999999"));
        View viewInflate = this.f72285r1.inflate(C8207R.layout.pw_toolbar_2, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f72270c1.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C19694j());
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText("复制");
        button.setOnClickListener(new ViewOnClickListenerC19695k(popupWindow));
        if (AccountManager.m97946E().m97969F().getPuid().equals(this.f72288u1.getCreaterPuid() + "") && this.f72288u1.getStatus() != 1 && this.f72288u1.getSourceType() <= 4000) {
            viewInflate.findViewById(C8207R.id.deliverline).setVisibility(0);
            Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn1);
            button2.setVisibility(0);
            button2.setText(this.f72270c1.getString(C8207R.string.message_notice_recall));
            button2.setOnClickListener(new ViewOnClickListenerC19696l(popupWindow));
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (this.f72273f1.getVisibility() == 0) {
            this.f72273f1.getGlobalVisibleRect(rect);
        } else if (this.f72284q1.getVisibility() == 0) {
            popupWindow.showAsDropDown(this.f72273f1, (C6515e.m23597b(C6515e.m23600e(this.f72270c1)).getWidth() / 2) - (measuredWidth / 2), -measuredHeight);
            C6778g.m24682d().m24684b(popupWindow);
            return;
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(this, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody
    /* renamed from: c0 */
    public void mo61041c0(int count) {
        if (count <= 0) {
            this.f72264F1.setVisibility(8);
        } else {
            this.f72264F1.setText(C2979d.m4410a(count));
            this.f72264F1.setVisibility(8);
        }
    }

    /* renamed from: q0 */
    public void m77609q0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this.f72273f1, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    /* renamed from: r0 */
    public void m77610r0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this.f72272e1, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    /* renamed from: s0 */
    public final SpannableString m77611s0(String puid, String userName) {
        SpannableString spannableString = new SpannableString(userName);
        spannableString.setSpan(new C19686b(puid), 0, userName.length(), 33);
        return spannableString;
    }

    public void setClazzId(String clazzId) {
        this.f72292y1 = clazzId;
    }

    public void setData(final NoticeInfo noticeInfo) {
        this.f72288u1 = noticeInfo;
        if (noticeInfo == null) {
            return;
        }
        if (!C26117w.m106865q(noticeInfo.getTitle())) {
            this.f72272e1.setText(noticeInfo.getTitle());
        } else if (noticeInfo.getSourceType() == 1000) {
            this.f72272e1.setText(C8207R.string.pcenter_letter);
        } else {
            this.f72272e1.setText(getResources().getString(C8207R.string.message_notice));
        }
        if (noticeInfo.getSend_sign() == 1) {
            this.f72260B1.setVisibility(0);
            if (noticeInfo.getStatus() == 1) {
                this.f72261C1.setVisibility(8);
                this.f72262D1.setVisibility(8);
            } else {
                this.f72261C1.setVisibility(0);
                m77617x0();
            }
        } else {
            this.f72260B1.setVisibility(8);
            this.f72261C1.setVisibility(8);
            this.f72262D1.setVisibility(8);
        }
        if (noticeInfo.getSourceType() == 4001 || noticeInfo.getSourceType() == 4002) {
            if (noticeInfo.getSend_sign() != 1 || noticeInfo.getStatus() == 1) {
                this.f72262D1.setVisibility(8);
            } else {
                m77617x0();
            }
            this.f72273f1.setVisibility(8);
            this.f72284q1.setVisibility(8);
            this.f72289v1.setVisibility(8);
            this.f72269K1.setVisibility(8);
        }
        NoticeInfo noticeInfo2 = this.f72288u1;
        if (noticeInfo2 == null || noticeInfo2.getReceiverArray() == null || this.f72288u1.getReceiverArray().size() != 1 || this.f72288u1.getSend_sign() != 1) {
            this.f72277j1.setTextColor(-10066330);
        }
        NoticeInfo noticeInfo3 = this.f72288u1;
        if (noticeInfo3 == null || noticeInfo3.getTocc() == null || this.f72288u1.getTocc().size() != 1 || this.f72288u1.getSend_sign() != 1) {
            this.f72278k1.setTextColor(-10066330);
        }
        if (noticeInfo.getCount_read() > 100000) {
            this.f72266H1.setText("100000+");
        } else {
            this.f72266H1.setText(noticeInfo.getCount_read() + "");
        }
        String strM98813Z = C24207u.m98746M(this.f72270c1).m98813Z(noticeInfo.getCreaterPuid() + "", noticeInfo.getCreaterName());
        if (noticeInfo.getSourceType() == 10000 || noticeInfo.getSourceType() == 20000) {
            this.f72274g1.setVisibility(8);
            this.f72282o1.setVisibility(8);
            this.f72283p1.setVisibility(8);
            this.f72281n1.setVisibility(8);
            this.f72267I1.setVisibility(0);
            this.f72275h1.setTextSize(14.0f);
        } else {
            if (this.f72291x1 == C10883e.f36891y) {
                if ((noticeInfo.getCreaterPuid() + "").equals(AccountManager.m97946E().m97969F().getPuid())) {
                    this.f72281n1.setVisibility(0);
                    this.f72282o1.setVisibility(0);
                    this.f72283p1.setVisibility(0);
                } else {
                    this.f72281n1.setVisibility(8);
                    this.f72282o1.setVisibility(8);
                    this.f72283p1.setVisibility(8);
                }
            } else {
                this.f72281n1.setVisibility(0);
                this.f72282o1.setVisibility(0);
                this.f72283p1.setVisibility(0);
            }
            NoticeInfo noticeInfo4 = this.f72288u1;
            if (noticeInfo4 == null || noticeInfo4.getReceiverArray() == null || C26117w.m106867s(noticeInfo.getReceiverStr())) {
                this.f72282o1.setVisibility(8);
            } else {
                this.f72277j1.setText(m77613u0(m77612t0(this.f72288u1.getReceiverArray())));
            }
            NoticeInfo noticeInfo5 = this.f72288u1;
            if (noticeInfo5 == null || noticeInfo5.getTocc() == null || C26117w.m106867s(noticeInfo.getToccName())) {
                this.f72283p1.setVisibility(8);
            } else {
                this.f72278k1.setText(m77613u0(m77612t0(this.f72288u1.getTocc())));
            }
            this.f72274g1.setVisibility(0);
            this.f72276i1.setText(noticeInfo.getCount_read() + "/" + noticeInfo.getCount_all());
            this.f72267I1.setVisibility(8);
        }
        if (noticeInfo.getExtendParam() != null && noticeInfo.getExtendParam().getShowRead() == 1) {
            this.f72281n1.setVisibility(8);
        }
        this.f72274g1.setText(strM98813Z);
        this.f72274g1.setOnClickListener(new ViewOnClickListenerC19697m(noticeInfo));
        this.f72275h1.setText(C10025l.m38273f(noticeInfo.getInsertTime()));
        if (C26117w.m106865q(noticeInfo.getContent())) {
            this.f72273f1.setVisibility(8);
        } else {
            String strReplaceAll = noticeInfo.getContent().replaceAll(C3046g.f3414d, "\n");
            noticeInfo.setContent(strReplaceAll);
            SpannableString spannableString = new SpannableString(strReplaceAll);
            if (noticeInfo.getSourceType() == 3007) {
                m77606D0(strReplaceAll, spannableString);
            }
            C22789q0.m91452e(getContext(), this.f72273f1, spannableString, new C19685a());
            this.f72273f1.setVisibility(0);
        }
        if (this.f72288u1.getIsPraise() == 0) {
            this.f72263E1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f72263E1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (noticeInfo.getStatus() == 0 || noticeInfo.getStatus() == 1) {
            this.f72276i1.setText(noticeInfo.getCount_read() + "/" + noticeInfo.getCount_all());
            this.f72281n1.setClickable(true);
        } else {
            this.f72276i1.setText(noticeInfo.getCount_read() + "");
            this.f72281n1.setClickable(false);
        }
        if (this.f72288u1.isGrayReadTag()) {
            this.f72281n1.setClickable(false);
            this.f72276i1.setTextColor(Color.parseColor("#999999"));
        }
        m77603A0();
        m77615w0(noticeInfo.getImgs());
        m77605C0();
        mo61041c0(this.f72288u1.getPraise_count());
    }

    public void setFrom(int mFrom) {
        this.f72290w1 = mFrom;
    }

    public void setFrom2(int mFrom2) {
        this.f72291x1 = mFrom2;
    }

    @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody
    public void setLoadAllVisibility(int visibility) {
        View view = this.f72259A1;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void setNoticeBodyListener(InterfaceC19698n noticeBodyListener) {
        this.f72287t1 = noticeBodyListener;
    }

    /* renamed from: w0 */
    public final void m77615w0(List<TopicImage> imgData) {
        int i11;
        int i12;
        this.f72286s1 = new ArrayList<>();
        this.f72284q1.removeAllViews();
        if (imgData != null && imgData.size() > 0) {
            for (int i13 = 0; i13 < imgData.size(); i13++) {
                TopicImage topicImage = imgData.get(i13);
                View viewInflate = this.f72285r1.inflate(C8207R.layout.topic_image, (ViewGroup) null);
                this.f72284q1.addView(viewInflate);
                ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.ivImage);
                if (topicImage.getLitHeight() > 0) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int litWidth = topicImage.getLitWidth();
                    int i14 = this.f72265G1;
                    if (litWidth > i14 / 3) {
                        layoutParams.width = i14;
                        layoutParams.height = (i14 * topicImage.getLitHeight()) / topicImage.getLitWidth();
                    } else {
                        layoutParams.width = topicImage.getLitWidth();
                        layoutParams.height = topicImage.getLitHeight();
                    }
                    if (layoutParams.height > C22802x.m91548m()) {
                        layoutParams.height = C22802x.m91548m();
                        layoutParams.width = (topicImage.getLitWidth() * layoutParams.height) / topicImage.getLitHeight();
                    }
                    if (layoutParams.height == 0) {
                        layoutParams.height = 1;
                    }
                    int i15 = layoutParams.width;
                    int i16 = layoutParams.height;
                    imageView.setLayoutParams(layoutParams);
                    i12 = i16;
                    i11 = i15;
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                this.f72286s1.add(topicImage.getImgUrl());
                m77619z0(i13, imageView, topicImage.getLitimg(), i11, i12);
            }
        }
        if (imgData == null || imgData.isEmpty()) {
            this.f72284q1.setVisibility(8);
        } else {
            this.f72284q1.setVisibility(0);
        }
    }

    /* renamed from: x */
    public final void m77616x() {
        C32778a.m133243c(this.f72270c1).m133251i(ClipData.newPlainText(null, this.f72273f1.getText().toString()));
        C6518a.m23605j(this.f72270c1, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: x0 */
    public final void m77617x0() {
        String strM91367f = C22775j0.m91367f(this.f72270c1, "ds", null);
        String strM91367f2 = C22775j0.m91367f(this.f72270c1, "noticeId_s", null);
        String strM91367f3 = C22775j0.m91367f(this.f72270c1, "noticeUUID_s", "");
        String strM91367f4 = C22775j0.m91367f(this.f72270c1, "idCode_s", "");
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74847o(AccountManager.m97946E().m97969F().getPuid(), TextUtils.isEmpty(strM91367f) ? null : "14", strM91367f2, strM91367f4, strM91367f3).observe((LifecycleOwner) this.f72270c1, new C19687c());
        }
    }

    public ViewNoticeBody(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72293z1 = false;
    }

    @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f72281n1) {
            InterfaceC19698n interfaceC19698n = this.f72287t1;
            if (interfaceC19698n != null) {
                interfaceC19698n.mo77317f();
            }
        } else if (v11 == this.f72260B1) {
            if (this.f72293z1) {
                this.f72293z1 = false;
            } else {
                InterfaceC19698n interfaceC19698n2 = this.f72287t1;
                if (interfaceC19698n2 != null) {
                    interfaceC19698n2.mo77316e();
                }
            }
        } else if (v11 == this.f72261C1) {
            InterfaceC19698n interfaceC19698n3 = this.f72287t1;
            if (interfaceC19698n3 != null) {
                interfaceC19698n3.mo77318g();
            }
        } else if (v11 == this.f72262D1) {
            if (this.f72287t1 != null) {
                if (this.f72288u1.getCount_read() == this.f72288u1.getCount_all()) {
                    C6518a.m23605j(this.f72270c1, C8207R.string.message_notice_NoUnreadContactsReminder).m23623s();
                } else {
                    this.f72287t1.mo77312a();
                }
            }
        } else if (v11 == this.f72273f1) {
            InterfaceC19698n interfaceC19698n4 = this.f72287t1;
            if (interfaceC19698n4 != null) {
                interfaceC19698n4.mo77316e();
            }
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v0 */
    public final int m77614v0(View view, float margin) {
        if (view.getVisibility() != 0) {
            return 0;
        }
        view.measure(0, 0);
        return (int) (view.getMeasuredWidth() + C6514d.m23592a(this.f72270c1, margin));
    }

    /* renamed from: y0 */
    public void m77618y0(String puid) {
        getContext().startActivity(C24702w.m101054a(getContext(), puid));
    }

    /* renamed from: z0 */
    public final void m77619z0(final int offset, final ImageView ivImage, final String imageUrl, int width, int height) {
        C26119y.m106946s(getContext(), imageUrl, ivImage, C8207R.drawable.ic_notice_img_default, 0, width, height);
        ivImage.setOnClickListener(new ViewOnClickListenerC19688d(offset));
    }

    public ViewNoticeBody(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f72293z1 = false;
    }

    /* renamed from: D0 */
    public final void m77606D0(String content, SpannableString spannableString) {
    }
}
