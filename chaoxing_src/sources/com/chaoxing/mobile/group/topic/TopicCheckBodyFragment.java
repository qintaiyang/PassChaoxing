package com.chaoxing.mobile.group.topic;

import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.util.C22806z;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1017vh.C40753p;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicCheckBodyFragment extends BaseFragment {

    /* renamed from: A */
    public static final int f49537A = 65281;

    /* renamed from: B */
    public static final int f49538B = 65282;

    /* renamed from: z */
    public static final int f49539z = 65280;

    /* renamed from: e */
    public TopicCheck f49540e;

    /* renamed from: f */
    public Group f49541f;

    /* renamed from: g */
    public TextView f49542g;

    /* renamed from: h */
    public View f49543h;

    /* renamed from: i */
    public CircleImageView f49544i;

    /* renamed from: j */
    public TextView f49545j;

    /* renamed from: k */
    public TextView f49546k;

    /* renamed from: l */
    public TextView f49547l;

    /* renamed from: m */
    public TextView f49548m;

    /* renamed from: n */
    public TextView f49549n;

    /* renamed from: o */
    public TextView f49550o;

    /* renamed from: p */
    public LinearLayout f49551p;

    /* renamed from: q */
    public TextView f49552q;

    /* renamed from: r */
    public AttachmentViewLayout f49553r;

    /* renamed from: s */
    public Context f49554s;

    /* renamed from: t */
    public int f49555t;

    /* renamed from: u */
    public TopicBody f49556u;

    /* renamed from: v */
    public View f49557v;

    /* renamed from: w */
    public View f49558w;

    /* renamed from: x */
    public RelativeLayout f49559x;

    /* renamed from: y */
    public DataLoader.OnCompleteListener f49560y = new C14339b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$a */
    public class ViewOnClickListenerC14338a implements View.OnClickListener {
        public ViewOnClickListenerC14338a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicCheckBodyFragment.this.m55445H9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$b */
    public class C14339b implements DataLoader.OnCompleteListener {
        public C14339b() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId == 65280) {
                DataParser.parseObject(applicationContext, result, TopicBody.class);
                TopicBody topicBody = (TopicBody) result.getData();
                if (topicBody != null) {
                    TopicCheckBodyFragment topicCheckBodyFragment = TopicCheckBodyFragment.this;
                    topicCheckBodyFragment.m55476W9(topicBody, topicCheckBodyFragment.f49540e);
                    return;
                }
                return;
            }
            if (loaderId != 65282 && loaderId != 65281) {
                return;
            }
            DataParser.parseResultStatus(applicationContext, result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$c */
    public class DialogInterfaceOnClickListenerC14340c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49563a;

        public DialogInterfaceOnClickListenerC14340c(final TopicCheck val$topic) {
            this.f49563a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicCheckBodyFragment.this.m55479z9(this.f49563a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$d */
    public class ViewOnClickListenerC14341d implements View.OnClickListener {
        public ViewOnClickListenerC14341d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckBodyFragment.this.f49540e != null && TopicCheckBodyFragment.this.f49541f != null) {
                C14125v.m54295j(TopicCheckBodyFragment.this.getActivity(), TopicCheckBodyFragment.this.f49541f);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$e */
    public class C14342e implements C26101g.d {
        public C14342e() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
            TopicCheckBodyFragment.this.m55465K9(email);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(TopicCheckBodyFragment.this.f49554s, link);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
            TopicCheckBodyFragment.this.m55466L9(phone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$f */
    public class C14343f implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ String f49567a;

        public C14343f(final String val$phone) {
            this.f49567a = val$phone;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            TopicCheckBodyFragment.this.m55463y9(this.f49567a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            TopicCheckBodyFragment.this.m55478x9(this.f49567a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$g */
    public class C14344g implements C26101g.d {
        public C14344g() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
            TopicCheckBodyFragment.this.m55465K9(email);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(TopicCheckBodyFragment.this.f49554s, link);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
            TopicCheckBodyFragment.this.m55463y9(phone);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$h */
    public class C14345h extends ClickableSpan {
        public C14345h() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$i */
    public class C14346i extends ClickableSpan {
        public C14346i() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            widget.getTag(C25727R.id.tag_on_long_clicked);
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$j */
    public class C14347j implements AttachmentViewLayout.InterfaceC8393h {
        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            return false;
        }

        public C14347j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$k */
    public class ViewOnLongClickListenerC14348k implements View.OnLongClickListener {
        public ViewOnLongClickListenerC14348k() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$l */
    public class ViewOnClickListenerC14349l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f49574a;

        /* renamed from: b */
        public final /* synthetic */ int f49575b;

        public ViewOnClickListenerC14349l(final List val$images, final int val$offset) {
            this.f49574a = val$images;
            this.f49575b = val$offset;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicImageViewerActivity.m60135G5(TopicCheckBodyFragment.this.f49554s, this.f49574a, this.f49575b, true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$m */
    public class ViewOnClickListenerC14350m implements View.OnClickListener {
        public ViewOnClickListenerC14350m() {
        }

        public /* synthetic */ ViewOnClickListenerC14350m(TopicCheckBodyFragment topicCheckBodyFragment, ViewOnClickListenerC14341d viewOnClickListenerC14341d) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                TopicCheckBodyFragment.this.getActivity().onBackPressed();
            } else if (id2 == C8207R.id.ivAvatar) {
                TopicCheckBodyFragment topicCheckBodyFragment = TopicCheckBodyFragment.this;
                topicCheckBodyFragment.m55477j8(topicCheckBodyFragment.f49540e.getCreate_puid());
            } else if (id2 == C8207R.id.tvDelete) {
                TopicCheckBodyFragment topicCheckBodyFragment2 = TopicCheckBodyFragment.this;
                topicCheckBodyFragment2.m55475V9(topicCheckBodyFragment2.f49540e);
            } else if (id2 == C8207R.id.tvRelease) {
                TopicCheckBodyFragment topicCheckBodyFragment3 = TopicCheckBodyFragment.this;
                topicCheckBodyFragment3.m55467M9(topicCheckBodyFragment3.f49540e);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckBodyFragment$n */
    public class C14351n implements LoaderManager.LoaderCallbacks<Result> {
        public C14351n() {
        }

        public /* synthetic */ C14351n(TopicCheckBodyFragment topicCheckBodyFragment, ViewOnClickListenerC14341d viewOnClickListenerC14341d) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        @NonNull
        public Loader<Result> onCreateLoader(int id2, @Nullable Bundle args) {
            DataLoader dataLoader = new DataLoader(TopicCheckBodyFragment.this.f49554s, args);
            dataLoader.setOnCompleteListener(TopicCheckBodyFragment.this.f49560y);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(@NonNull Loader<Result> loader, Result data) throws Resources.NotFoundException {
            int id2 = loader.getId();
            TopicCheckBodyFragment.this.getLoaderManager().destroyLoader(id2);
            TopicCheckBodyFragment.this.f49558w.setVisibility(8);
            if (id2 == 65280) {
                TopicCheckBodyFragment.this.m55464C9(data);
            } else if (id2 == 65281 || id2 == 65282) {
                TopicCheckBodyFragment.this.m55440B9(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NonNull Loader<Result> loader) {
        }
    }

    /* renamed from: A9 */
    private String m55439A9(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: D9 */
    private void m55441D9() {
        this.f49555t = (int) (C6515e.m23597b(C6515e.m23600e(this.f49554s)).getWidth() - C6514d.m23592a(this.f49554s, 24.0f));
        m55471Q9();
    }

    /* renamed from: E9 */
    private void m55442E9() {
        ViewOnClickListenerC14341d viewOnClickListenerC14341d = null;
        this.f49543h.setOnClickListener(new ViewOnClickListenerC14350m(this, viewOnClickListenerC14341d));
        this.f49544i.setOnClickListener(new ViewOnClickListenerC14350m(this, viewOnClickListenerC14341d));
        this.f49548m.setOnClickListener(new ViewOnClickListenerC14350m(this, viewOnClickListenerC14341d));
        this.f49549n.setOnClickListener(new ViewOnClickListenerC14350m(this, viewOnClickListenerC14341d));
    }

    /* renamed from: G9 */
    private void m55444G9(View rootView) {
        this.f49542g = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f49559x = (RelativeLayout) rootView.findViewById(C8207R.id.rlContent);
        View viewFindViewById = rootView.findViewById(C8207R.id.btnLeft);
        this.f49543h = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f49544i = (CircleImageView) rootView.findViewById(C8207R.id.ivAvatar);
        this.f49545j = (TextView) rootView.findViewById(C8207R.id.tvAuthor);
        this.f49546k = (TextView) rootView.findViewById(C8207R.id.tvOrganization);
        this.f49547l = (TextView) rootView.findViewById(C8207R.id.tvPublishTime);
        this.f49548m = (TextView) rootView.findViewById(C8207R.id.tvDelete);
        this.f49549n = (TextView) rootView.findViewById(C8207R.id.tvRelease);
        this.f49550o = (TextView) rootView.findViewById(C8207R.id.tvContentTitle);
        this.f49552q = (TextView) rootView.findViewById(C8207R.id.tvContent);
        this.f49551p = (LinearLayout) rootView.findViewById(C8207R.id.llImage);
        this.f49553r = (AttachmentViewLayout) rootView.findViewById(C8207R.id.attachmentLayout);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.reload);
        this.f49557v = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = rootView.findViewById(C8207R.id.pbWait);
        this.f49558w = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m55445H9() {
        this.f49557v.setVisibility(8);
        this.f49558w.setVisibility(0);
        getLoaderManager().destroyLoader(65280);
        String strM86619B8 = C21883s.m86619B8(AccountManager.m97946E().m97969F().getPuid(), this.f49540e.getUuid(), this.f49555t, 0, this.f49540e.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86619B8);
        getLoaderManager().initLoader(65280, bundle, new C14351n(this, null));
    }

    /* renamed from: I9 */
    public static TopicCheckBodyFragment m55446I9(Bundle data) {
        TopicCheckBodyFragment topicCheckBodyFragment = new TopicCheckBodyFragment();
        topicCheckBodyFragment.setArguments(data);
        return topicCheckBodyFragment;
    }

    /* renamed from: R9 */
    private void m55448R9() throws Resources.NotFoundException {
        TopicBody topicBody = this.f49556u;
        if (topicBody == null) {
            return;
        }
        C26119y.m106942q(this.f49554s, ImageUrlBuilder.m98169l(topicBody.getPhoto()).m98180k(120).m98171b(), this.f49544i, C25727R.drawable.icon_user_head_portrait);
        this.f49545j.setText(this.f49556u.getCreaterName());
        this.f49546k.setText(this.f49556u.getCreaterFacility());
        this.f49547l.setText(m55439A9(this.f49556u.getCreate_time()));
        m55474U9();
        m55472S9();
        m55469O9();
        m55473T9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m55463y9(String text) {
        C32778a.m133243c(this.f49554s).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this.f49554s, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: L9 */
    public void m55466L9(final String phone) {
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f49554s);
        viewOnClickListenerC18493b0.m72525a(this.f49554s.getResources().getString(C8207R.string.chat_phone_call));
        viewOnClickListenerC18493b0.m72528d(this.f49554s.getResources().getString(C8207R.string.chat_phone_copy));
        viewOnClickListenerC18493b0.m72527c(new C14343f(phone));
        viewOnClickListenerC18493b0.showAtLocation(this.f49550o, 80, 0, 0);
        C6778g.m24682d().m24684b(viewOnClickListenerC18493b0);
    }

    /* renamed from: M9 */
    public final void m55467M9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        this.f49558w.setVisibility(0);
        getLoaderManager().destroyLoader(65282);
        String strM87128k7 = C21883s.m87128k7(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87128k7);
        getLoaderManager().initLoader(65282, bundle, new C14351n(this, null));
    }

    /* renamed from: N9 */
    public final void m55468N9(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        if (atToList == null || atToList.isEmpty()) {
            return;
        }
        for (AtToInfo atToInfo : atToList) {
            if (atToInfo != null) {
                for (String str : atToInfo.getDisplayNames()) {
                    int length = 0;
                    while (length < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, length)) >= 0) {
                        ss2.setSpan(new C14346i(), iIndexOf, str.length() + iIndexOf, 33);
                        length = iIndexOf + str.length();
                    }
                }
            }
        }
    }

    /* renamed from: O9 */
    public final void m55469O9() throws Resources.NotFoundException {
        if (this.f49540e.getAttachment() == null || this.f49540e.getAttachment().isEmpty()) {
            this.f49553r.setVisibility(8);
            return;
        }
        this.f49553r.setVisibility(0);
        this.f49553r.setShowTailView(false);
        this.f49553r.setAttachmentList(this.f49540e.getAttachment());
        this.f49553r.setOnItemLongClickListener(new C14347j());
    }

    /* renamed from: P9 */
    public final void m55470P9(final int offset, final ImageView ivImage, final String imageUrl, List<TopicImage> images) {
        ivImage.setOnClickListener(new ViewOnClickListenerC14349l(images, offset));
        C26119y.m106944r(this.f49554s, imageUrl, ivImage, 0, C8207R.drawable.bg_img_default);
    }

    /* renamed from: Q9 */
    public void m55471Q9() {
        boolean z11;
        String name = this.f49541f.getName();
        String str = "[" + getString(C8207R.string.my_group) + "] ";
        this.f49542g.setVisibility(0);
        Group group = this.f49541f;
        if (group != null && group.getDeptId() != 0) {
            this.f49542g.setTextSize(17.0f);
            this.f49542g.setText(name);
            this.f49542g.setOnClickListener(null);
            return;
        }
        String str2 = str + name;
        if (str2.length() > 12) {
            this.f49542g.setTextSize(14.0f);
            z11 = true;
        } else {
            this.f49542g.setTextSize(17.0f);
            z11 = false;
        }
        SpannableString spannableString = new SpannableString(str2);
        int length = str.length();
        int length2 = str2.length();
        if (length >= length2) {
            this.f49542g.setText(spannableString);
            return;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0099ff")), length, length2, 33);
        spannableString.setSpan(new AbsoluteSizeSpan((int) C6514d.m23595d(this.f49554s, z11 ? 10.0f : 13.0f)), 0, length, 33);
        this.f49542g.setText(spannableString);
        this.f49542g.setOnClickListener(new ViewOnClickListenerC14341d());
    }

    /* renamed from: S9 */
    public final void m55472S9() {
        PrefixItem.PrefixFolder prefixFolder;
        List<PrefixItem> prefix = this.f49540e.getPrefix();
        this.f49552q.setVisibility(8);
        String text_content = this.f49556u.getText_content();
        if (prefix == null || prefix.isEmpty() || prefix.get(0) == null || prefix.get(0).getPrefixType() != 1) {
            prefixFolder = null;
        } else {
            prefixFolder = prefix.get(0).getPrefixFolder();
            text_content = prefixFolder.folderName + text_content;
        }
        if (C26117w.m106865q(text_content)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text_content);
        m55468N9(spannableStringBuilder, this.f49556u.getAtTo());
        C26101g.m106626d(spannableStringBuilder, new C14344g(), C22806z.f84259a);
        if (prefixFolder != null && !C26117w.m106867s(prefixFolder.folderName)) {
            int iIndexOf = text_content.indexOf(prefixFolder.folderName);
            if (iIndexOf < 0) {
                return;
            } else {
                spannableStringBuilder.setSpan(new C14345h(), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
            }
        }
        this.f49552q.setText(spannableStringBuilder);
        this.f49552q.setMovementMethod(LinkMovementMethod.getInstance());
        this.f49552q.setVisibility(0);
    }

    /* renamed from: T9 */
    public final void m55473T9() {
        List<TopicImage> img_data = this.f49540e.getTopicBody().getImg_data();
        ArrayList arrayList = new ArrayList();
        this.f49551p.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f49554s);
        int width = (int) (C6515e.m23597b(C6515e.m23600e(this.f49554s)).getWidth() - C6514d.m23592a(this.f49554s, 24.0f));
        if (img_data != null && img_data.size() > 0) {
            for (int i11 = 0; i11 < img_data.size(); i11++) {
                TopicImage topicImage = img_data.get(i11);
                View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.topic_image, (ViewGroup) null);
                if (i11 == img_data.size() - 1) {
                    viewInflate.findViewById(C8207R.id.ivLine).setVisibility(8);
                }
                this.f49551p.addView(viewInflate);
                ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.ivImage);
                imageView.setOnLongClickListener(new ViewOnLongClickListenerC14348k());
                float litHeight = (topicImage.getLitHeight() / topicImage.getLitWidth()) * width;
                if (topicImage.getLitHeight() > 0) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if ((width <= topicImage.getLitWidth() || topicImage.getLitWidth() <= width / 3) && width >= topicImage.getLitWidth()) {
                        layoutParams.width = topicImage.getLitWidth();
                        layoutParams.height = topicImage.getLitHeight();
                    } else {
                        layoutParams.width = width;
                        layoutParams.height = (int) litHeight;
                    }
                    imageView.setLayoutParams(layoutParams);
                }
                PreviewConfig previewConfig = new PreviewConfig();
                previewConfig.setEdit(1);
                previewConfig.setShowOpt(1);
                topicImage.setConfig(previewConfig);
                arrayList.add(topicImage);
                m55470P9(i11, imageView, topicImage.getLitimg(), arrayList);
            }
        }
        if (img_data == null || img_data.isEmpty()) {
            this.f49551p.setVisibility(8);
        } else {
            this.f49551p.setVisibility(0);
        }
    }

    /* renamed from: U9 */
    public final void m55474U9() {
        this.f49550o.setVisibility(8);
        String title = this.f49556u.getTitle();
        if (C26117w.m106865q(title)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(title);
        m55468N9(spannableStringBuilder, this.f49556u.getAtTo());
        C26101g.m106626d(spannableStringBuilder, new C14342e(), C22806z.f84259a);
        this.f49550o.setText(spannableStringBuilder);
        this.f49550o.setMovementMethod(LinkMovementMethod.getInstance());
        this.f49550o.setVisibility(0);
    }

    /* renamed from: V9 */
    public final void m55475V9(TopicCheck topic) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49554s);
        customerDialog.m24858C(getString(C8207R.string.common_delete_message));
        customerDialog.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC14340c(topic)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: x9 */
    public final void m55478x9(String mphone) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mphone));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    /* renamed from: z9 */
    public final void m55479z9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        this.f49558w.setVisibility(0);
        getLoaderManager().destroyLoader(65281);
        String strM86862S3 = C21883s.m86862S3(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86862S3);
        getLoaderManager().initLoader(65281, bundle, new C14351n(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m55440B9(Result data) {
        if (data.getStatus() == 1) {
            if (!isAdded()) {
                return;
            }
            m55447J9();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putParcelable("topic", this.f49540e);
            intent.putExtras(bundle);
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
        C6518a.m23606k(this.f49554s, data.getMessage()).m23623s();
    }

    /* renamed from: F9 */
    private boolean m55443F9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        TopicCheck topicCheck = (TopicCheck) arguments.getParcelable("topic");
        this.f49540e = topicCheck;
        if (topicCheck == null) {
            return false;
        }
        Group group = (Group) arguments.getParcelable("group");
        this.f49541f = group;
        if (group == null) {
            return false;
        }
        return true;
    }

    /* renamed from: J9 */
    private void m55447J9() {
        EventBus.getDefault().post(new C40753p());
    }

    /* renamed from: C9 */
    public final void m55464C9(Result data) throws Resources.NotFoundException {
        if (data.getStatus() == 1) {
            this.f49556u = (TopicBody) data.getData();
            m55448R9();
        } else {
            this.f49559x.setVisibility(8);
            this.f49557v.setVisibility(0);
            this.f49557v.setOnClickListener(new ViewOnClickListenerC14338a());
            C6518a.m23606k(this.f49554s, data.getMessage()).m23623s();
        }
    }

    /* renamed from: K9 */
    public void m55465K9(String email) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{email});
        startActivity(Intent.createChooser(intent, "发送"));
    }

    /* renamed from: W9 */
    public final void m55476W9(TopicBody topicBody, TopicCheck topic) {
        topic.setTopicBody(topicBody);
        topic.setChoice(topicBody.getChoice());
        topic.setContent(topicBody.getText_content());
        topic.setContent_imgs(topicBody.getImg_data());
        topic.setCreaterId(topicBody.getCreaterId());
        topic.setCreaterName(topicBody.getCreaterName());
        topic.setCreate_time(topicBody.getCreate_time());
        topic.setId(topicBody.getId());
        topic.setIsPraise(topicBody.getIsPraise());
        topic.setPhoto(topicBody.getPhoto());
        topic.setPraise_count(topicBody.getPraise_count());
        topic.setReply_count(topicBody.getReply_count());
        topic.setTitle(topicBody.getTitle());
        topic.setTop(topicBody.getTop());
        topic.setCreaterFacility(topicBody.getCreaterFacility());
        topic.setIsRepost(topicBody.getIsRepost());
        topic.setType(topicBody.getType());
        topic.setAttachment(topicBody.getAttachment());
        topic.setReadPersonCount(topicBody.getReadPersonCount());
        topic.setShareUrl(topicBody.getShareUrl());
        topic.setUserAuth(topicBody.getUserAuth());
        topic.setScore(topicBody.getScore());
    }

    /* renamed from: j8 */
    public void m55477j8(String userPuId) {
        startActivityForResult(C24702w.m101054a(getContext(), userPuId), 65027);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f49554s = context;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_check_body, (ViewGroup) null);
        if (!m55443F9()) {
            getActivity().onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        m55444G9(viewInflate);
        m55441D9();
        m55442E9();
        m55445H9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
