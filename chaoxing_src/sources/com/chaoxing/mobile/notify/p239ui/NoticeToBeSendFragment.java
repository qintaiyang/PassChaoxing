package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.PopupWindow;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DataListLoaderFragment2;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.C19736l;
import com.chaoxing.mobile.notify.widget.ViewNoticeItem;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeBackLayout;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import hk.C33654c;
import hk.C33658g;
import hk.C33665n;
import hk.C33668q;
import ie.C33960f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import junit.framework.C35212b;
import nr.C38004i;
import okhttp3.MultipartBody;
import org.apache.http.entity.mime.content.ContentBody;
import org.apache.http.entity.mime.content.StringBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p658ik.C33988j;
import p688jk.C35159e;
import p878q9.C39258a;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeToBeSendFragment extends DataListLoaderFragment2<Parcelable> implements View.OnClickListener, ViewNoticeItem.InterfaceC19711h {

    /* renamed from: G */
    public static final int f71026G = 65299;

    /* renamed from: H */
    public static final int f71027H = 6;

    /* renamed from: I */
    public static final int f71028I = 1080;

    /* renamed from: A */
    public Activity f71029A;

    /* renamed from: B */
    public ExecutorService f71030B = Executors.newSingleThreadExecutor();

    /* renamed from: C */
    public String f71031C = "";

    /* renamed from: D */
    public boolean f71032D;

    /* renamed from: E */
    public int f71033E;

    /* renamed from: F */
    public NoticeViewModel f71034F;

    /* renamed from: x */
    public String f71035x;

    /* renamed from: y */
    public int f71036y;

    /* renamed from: z */
    public C33658g f71037z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$a */
    public class C19395a implements Observer<C32518b<Result<String>>> {
        public C19395a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$b */
    public class C19396b implements InterfaceC10812g {
        public C19396b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$c */
    public class C19397c implements C7684a.d {

        /* renamed from: a */
        public final /* synthetic */ HashMap f71040a;

        /* renamed from: b */
        public final /* synthetic */ NoticeInfo f71041b;

        public C19397c(final HashMap val$hashMap, final NoticeInfo val$noticeInfo) {
            this.f71040a = val$hashMap;
            this.f71041b = val$noticeInfo;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: a */
        public void mo29111a(String content, List<String> imageList) {
            this.f71040a.put("rtf_content", content + "");
            if (imageList.size() > 0) {
                this.f71040a.put("files_url", NoticeToBeSendFragment.this.m76432Ga(imageList));
            }
            NoticeToBeSendFragment.this.m76504hb(this.f71040a, this.f71041b);
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: b */
        public void mo29112b() {
            NoticeToBeSendFragment.this.f36720l.setVisibility(8);
            C6518a.m23606k(NoticeToBeSendFragment.this.f71029A, NoticeToBeSendFragment.this.getString(C8207R.string.image_convert_failed_toast)).m23617m(1).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$d */
    public class C19398d implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71043a;

        public C19398d(final NoticeInfo val$noticeInfo) {
            this.f71043a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) throws InterruptedException {
            if (response.m132376g()) {
                NoticeToBeSendFragment.this.f36720l.setVisibility(8);
                NoticeToBeSendFragment.this.m76486Ja(this.f71043a, 0);
                TData<NoticeInfo> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        NoticeToBeSendFragment.this.f71037z.m136079u(this.f71043a.getUu_id());
                        NoticeToBeSendFragment.this.f36716h.remove(this.f71043a);
                        NoticeToBeSendFragment.this.f36724p.notifyDataSetChanged();
                        NoticeToBeSendFragment.this.m76502eb();
                        C6518a.m23606k(NoticeToBeSendFragment.this.f71029A, tData.getMsg()).m23623s();
                        return;
                    }
                    C6518a.m23606k(NoticeToBeSendFragment.this.f71029A, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                NoticeToBeSendFragment.this.f36720l.setVisibility(8);
                NoticeToBeSendFragment.this.m76486Ja(this.f71043a, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$e */
    public class C19399e extends C2815a<ArrayList<TopicImage>> {
        public C19399e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$f */
    public class DialogInterfaceOnClickListenerC19400f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19400f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            NoticeToBeSendFragment.this.f71037z.m136068i(1);
            NoticeToBeSendFragment.this.f36716h.clear();
            NoticeToBeSendFragment.this.m76485Ia();
            NoticeToBeSendFragment.this.f36724p.notifyDataSetChanged();
            NoticeToBeSendFragment.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$g */
    public class DialogInterfaceOnClickListenerC19401g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71047a;

        public DialogInterfaceOnClickListenerC19401g(final NoticeInfo val$noticeInfo) {
            this.f71047a = val$noticeInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            NoticeToBeSendFragment.this.f36719k.m107220N();
            if (this.f71047a != null) {
                NoticeToBeSendFragment.this.f71037z.m136079u(this.f71047a.getUu_id());
                NoticeToBeSendFragment.this.f36716h.remove(this.f71047a);
                if (NoticeToBeSendFragment.this.f36716h.size() <= 0) {
                    NoticeToBeSendFragment.this.onBackPressed();
                    return;
                }
                NoticeToBeSendFragment.this.f36724p.notifyDataSetChanged();
                NoticeToBeSendFragment.this.f36719k.m107075z(true, null);
                NoticeToBeSendFragment.this.m76485Ia();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$h */
    public class C19402h implements SwipeBackLayout.InterfaceC26159c {
        public C19402h() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            NoticeToBeSendFragment.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$i */
    public class C19403i implements AdapterView.OnItemClickListener {
        public C19403i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (NoticeToBeSendFragment.this.f71033E == 1) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NoticeInfo noticeInfo = (NoticeInfo) parent.getItemAtPosition(position);
            if (noticeInfo != null) {
                Intent intent = new Intent(NoticeToBeSendFragment.this.f71029A, (Class<?>) CreateNoticeActivity2.class);
                if (noticeInfo.getIsRtf() == 1) {
                    intent = new Intent(NoticeToBeSendFragment.this.f71029A, (Class<?>) CreateNoticeEditorActivity.class);
                }
                Bundle bundle = new Bundle();
                bundle.putInt(C10883e.f36843a, C10883e.f36848c0);
                C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(noticeInfo));
                intent.putExtras(bundle);
                NoticeToBeSendFragment.this.startActivityForResult(intent, 65299);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$j */
    public class RunnableC19404j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$mList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticeToBeSendFragment.this.f36719k.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC19404j(final List val$mList) {
            this.val$mList = val$mList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeToBeSendFragment.this.f36720l.setVisibility(8);
            NoticeToBeSendFragment.this.f36722n.setVisibility(8);
            NoticeToBeSendFragment.this.f36719k.m107125i();
            if (NoticeToBeSendFragment.this.f36716h.isEmpty()) {
                NoticeToBeSendFragment noticeToBeSendFragment = NoticeToBeSendFragment.this;
                noticeToBeSendFragment.f36724p = noticeToBeSendFragment.mo34600o9();
                NoticeToBeSendFragment.this.f36719k.setAdapter(NoticeToBeSendFragment.this.f36724p);
            }
            NoticeToBeSendFragment.this.f36719k.setHasMoreData(false);
            for (int i11 = 0; i11 < this.val$mList.size(); i11++) {
                NoticeToBeSendFragment.this.f36716h.add((NoticeInfo) this.val$mList.get(i11));
            }
            NoticeToBeSendFragment.this.m76485Ia();
            if (NoticeToBeSendFragment.this.f36716h.isEmpty()) {
                if (C26117w.m106867s(NoticeToBeSendFragment.this.f71035x)) {
                    NoticeToBeSendFragment.this.f36722n.setTipText(NoticeToBeSendFragment.this.getString(C8207R.string.no_cotent));
                } else {
                    NoticeToBeSendFragment.this.f36722n.setTipText(NoticeToBeSendFragment.this.getString(C25727R.string.common_no_search_result));
                }
                NoticeToBeSendFragment.this.f36722n.setVisibility(8);
                NoticeToBeSendFragment.this.f36719k.m107073x(false);
            } else {
                NoticeToBeSendFragment.this.f36724p.notifyDataSetChanged();
                NoticeToBeSendFragment.this.f36726r.postDelayed(new a(), 10L);
            }
            if (NoticeToBeSendFragment.this.f71032D && NoticeToBeSendFragment.this.f36716h.size() > 0) {
                NoticeToBeSendFragment.this.m76502eb();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$k */
    public class C19405k implements C7684a.d {

        /* renamed from: a */
        public final /* synthetic */ HashMap f71051a;

        /* renamed from: b */
        public final /* synthetic */ NoticeInfo f71052b;

        public C19405k(final HashMap val$hashMap, final NoticeInfo val$noticeInfo) {
            this.f71051a = val$hashMap;
            this.f71052b = val$noticeInfo;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: a */
        public void mo29111a(String content, List<String> imageList) {
            this.f71051a.put("rtf_content", content + "");
            if (imageList.size() > 0) {
                this.f71051a.put("files_url", NoticeToBeSendFragment.this.m76432Ga(imageList));
            }
            NoticeToBeSendFragment.this.m76507kb(this.f71051a, this.f71052b);
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: b */
        public void mo29112b() {
            NoticeToBeSendFragment.this.f36720l.setVisibility(8);
            NoticeToBeSendFragment.this.m76486Ja(this.f71052b, 0);
            C6518a.m23606k(NoticeToBeSendFragment.this.f71029A, NoticeToBeSendFragment.this.getString(C8207R.string.image_convert_failed_toast)).m23617m(1).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$l */
    public class C19406l implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71054a;

        public C19406l(final NoticeInfo val$noticeInfo) {
            this.f71054a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) throws InterruptedException {
            if (response.m132376g()) {
                NoticeToBeSendFragment.this.m76497Ya(response.f125855c, this.f71054a);
            } else if (response.m132373d()) {
                NoticeToBeSendFragment.this.f36720l.setVisibility(8);
                NoticeToBeSendFragment.this.m76486Ja(this.f71054a, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$m */
    public class C19407m implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71056a;

        public C19407m(final NoticeInfo val$noticeInfo) {
            this.f71056a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) throws InterruptedException {
            if (response.m132376g()) {
                NoticeToBeSendFragment.this.m76497Ya(response.f125855c, this.f71056a);
            } else if (response.m132373d()) {
                NoticeToBeSendFragment.this.f36720l.setVisibility(8);
                NoticeToBeSendFragment.this.m76486Ja(this.f71056a, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$n */
    public class C19408n implements C19736l.c {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71058a;

        /* renamed from: b */
        public final /* synthetic */ C19736l f71059b;

        public C19408n(final NoticeInfo val$noticeInfo, final C19736l val$verifyPwdPopup) {
            this.f71058a = val$noticeInfo;
            this.f71059b = val$verifyPwdPopup;
        }

        @Override // com.chaoxing.mobile.notify.widget.C19736l.c
        /* renamed from: a */
        public void mo75423a(String value) {
            NoticeToBeSendFragment.this.f71031C = value;
            NoticeToBeSendFragment.this.m76506jb(this.f71058a);
            this.f71059b.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$o */
    public class C19409o implements PopupWindow.OnDismissListener {
        public C19409o() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            NoticeToBeSendFragment.this.f71031C = "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$p */
    public class C19410p implements Observer<C32518b<TMsg<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f71062a;

        /* renamed from: b */
        public final /* synthetic */ NoticeInfo f71063b;

        /* renamed from: c */
        public final /* synthetic */ List f71064c;

        public C19410p(final int val$id, final NoticeInfo val$noticeInfo, final List val$attachmentReminds) {
            this.f71062a = val$id;
            this.f71063b = val$noticeInfo;
            this.f71064c = val$attachmentReminds;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<NoticeInfo>> response) {
            TMsg<NoticeInfo> tMsg;
            if (response.m132376g() && (tMsg = response.f125855c) != null) {
                if (tMsg.getResult() == 1) {
                    NoticeToBeSendFragment.this.m76501cb(this.f71062a, this.f71063b);
                    NoticeInfo msg = tMsg.getMsg();
                    if (!this.f71064c.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        String strM107913D = null;
                        for (Attachment attachment : this.f71064c) {
                            if (strM107913D == null) {
                                strM107913D = C41243d.m166798a().m107913D(C13449m.m51856q(msg));
                            }
                            AttRemind att_remind = attachment.getAtt_remind();
                            if (att_remind != null) {
                                if (att_remind.getRemindId() == 0) {
                                    if (att_remind.getRemindBean() != null) {
                                        this.f71064c.add(attachment);
                                        arrayList.add(att_remind.getRemindBean());
                                    }
                                } else {
                                    C38004i.m156559j(NoticeToBeSendFragment.this.f71029A, Long.valueOf(attachment.getAtt_remind().getCreatTime()), strM107913D);
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            List<RemindBean> listM156558i = C38004i.m156558i(NoticeToBeSendFragment.this.f71029A, arrayList, strM107913D);
                            Iterator it = this.f71064c.iterator();
                            while (it.hasNext()) {
                                AttRemind att_remind2 = ((Attachment) it.next()).getAtt_remind();
                                for (RemindBean remindBean : listM156558i) {
                                    if (remindBean == att_remind2.getRemindBean()) {
                                        att_remind2.setRemindId(remindBean.getId());
                                        att_remind2.setRemindBean(null);
                                    }
                                }
                            }
                        }
                    }
                }
                NoticeToBeSendFragment.this.m76500bb(this.f71063b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeToBeSendFragment$q */
    public final class C19411q implements LoaderManager.LoaderCallbacks<TData<NoticeInfo>> {

        /* renamed from: a */
        public NoticeInfo f71066a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<NoticeInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 != 6) {
                return null;
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
            map.put(C33668q.f128738h, this.f71066a.getId() + "");
            map.put("sid", this.f71066a.getIdCode());
            String title = this.f71066a.getTitle();
            if (TextUtils.isEmpty(title)) {
                map.put("title", "");
            } else {
                map.put("title", title);
            }
            String content = this.f71066a.getContent();
            if (TextUtils.isEmpty(content)) {
                map.put("content", "");
            } else {
                map.put("content", content);
            }
            map.put("letter_mode", this.f71066a.getLetterMode());
            map.put("allow_comments", this.f71066a.getAllowComments() + "");
            List listM76494Ua = NoticeToBeSendFragment.this.m76494Ua(this.f71066a);
            int size = listM76494Ua.size();
            ArrayList<AlbumItem> arrayList = new ArrayList();
            String str = "";
            for (int i11 = 0; i11 < size; i11++) {
                AlbumItem albumItem = (AlbumItem) listM76494Ua.get(i11);
                if (albumItem.isFromServer()) {
                    str = str + albumItem.getMediaUrl() + ";";
                } else {
                    arrayList.add((AlbumItem) listM76494Ua.get(i11));
                }
            }
            if (arrayList.size() > 0) {
                for (AlbumItem albumItem2 : arrayList) {
                    if (albumItem2.isUploadOriginal()) {
                        map2.put("files", new File(albumItem2.getMediaPath()));
                    } else {
                        File fileM76434Ha = NoticeToBeSendFragment.this.m76434Ha(albumItem2.getMediaPath());
                        if (fileM76434Ha != null) {
                            map2.put("files", fileM76434Ha);
                        }
                    }
                }
            }
            if (str.length() == 0) {
                str = ";";
            }
            if (TextUtils.isEmpty(str)) {
                map.put("files_url", "");
            } else {
                map.put("files_url", str);
            }
            ArrayList<Attachment> list_attachment = this.f71066a.getList_attachment();
            if (list_attachment != null) {
                String strM107913D = C41243d.m166798a().m107913D(list_attachment);
                if (!C26115u.m106829l(strM107913D)) {
                    map.put("attachment", strM107913D);
                }
            }
            args.putSerializable("fieldsMap", map);
            args.putSerializable("filesMap", map2);
            return new DepDataLoader(NoticeToBeSendFragment.this.f71029A, args, NoticeInfo.class);
        }

        public C19411q(NoticeInfo mNotice) {
            this.f71066a = mNotice;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<NoticeInfo>> loader, TData<NoticeInfo> data) throws InterruptedException {
            NoticeToBeSendFragment.this.f36717i.destroyLoader(6);
            NoticeToBeSendFragment.this.f36720l.setVisibility(8);
            NoticeToBeSendFragment.this.m76486Ja(this.f71066a, 0);
            if (data.getResult() != 1) {
                C6518a.m23606k(NoticeToBeSendFragment.this.f71029A, data.getErrorMsg()).m23623s();
                return;
            }
            NoticeToBeSendFragment.this.f71037z.m136079u(this.f71066a.getUu_id());
            NoticeToBeSendFragment.this.f36716h.remove(this.f71066a);
            NoticeToBeSendFragment.this.f36724p.notifyDataSetChanged();
            NoticeToBeSendFragment.this.m76502eb();
            C6518a.m23606k(NoticeToBeSendFragment.this.f71029A, data.getMsg()).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<NoticeInfo>> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public String m76432Ga(List<String> imageList) {
        int i11 = 0;
        while (i11 < imageList.size()) {
            String str = imageList.get(i11);
            if (!str.contains("http") && !str.contains("https")) {
                imageList.remove(str);
                i11--;
            }
            i11++;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < imageList.size(); i12++) {
            String str2 = imageList.get(i12);
            if (i12 == imageList.size() - 1) {
                stringBuffer.append(str2);
            } else {
                stringBuffer.append(str2 + ";");
            }
        }
        return String.valueOf(stringBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public File m76434Ha(String filePath) {
        try {
            Bitmap bitmapM76461db = m76461db(m76487La(filePath));
            if (bitmapM76461db == null) {
                return null;
            }
            File file = new File(C39258a.m159704f(requireContext()).getDirectory(), "image");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file.getAbsolutePath() + File.separator + System.currentTimeMillis() + C19747o.f72588d);
            try {
                bitmapM76461db.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            bitmapM76461db.recycle();
            return file2;
        } catch (OutOfMemoryError unused) {
            C6335d.m22919d().mo22907e("TopicUploadTask", "out of memory");
            System.gc();
            return null;
        }
    }

    /* renamed from: bb */
    public final void m76500bb(NoticeInfo noticeInfo) {
        m76486Ja(noticeInfo, 0);
        NoticeInfo noticeInfo2 = (NoticeInfo) C41243d.m166798a().m107935r(noticeInfo.getReplyStr(), NoticeInfo.class);
        EventBus.getDefault().post(new C33988j(noticeInfo2 != null ? noticeInfo2.getId() : 0));
        m76502eb();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        this.f71032D = false;
        return super.onBackPressed();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: p9 */
    public Class<Parcelable> mo34601p9() {
        return null;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: t9 */
    public String mo34603t9(String lastId, int pageSize) {
        return null;
    }

    /* renamed from: Fa */
    private void m76430Fa(MultipartBody.Builder builder, List<AlbumItem> selectedImages) {
        if (selectedImages == null || selectedImages.size() <= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (AlbumItem albumItem : selectedImages) {
            if (albumItem.isFromServer()) {
                sb2.append(albumItem.getMediaUrl());
                sb2.append(";");
            } else if (!TextUtils.isEmpty(albumItem.getMediaPath())) {
                File file = new File(albumItem.getMediaPath());
                if (!albumItem.isUploadOriginal() && albumItem.getSize() > 200) {
                    file = m76434Ha(albumItem.getMediaPath());
                }
                if (file != null && file.exists()) {
                    builder.addFormDataPart("files", file.getName(), new C10816k(file, new C19396b()));
                }
            }
        }
        if (sb2.length() > 0) {
            builder.addFormDataPart("files_url", sb2.toString());
        }
    }

    /* renamed from: Ka */
    private ByteArrayOutputStream m76438Ka(Bitmap photoBM) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        photoBM.compress(Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* renamed from: Na */
    private Set<String> m76442Na(SelPersonInfo SEL_PERSON_INFO) {
        HashSet hashSet = new HashSet();
        Iterator<ContactPersonInfo> it = SEL_PERSON_INFO.getList_person_all().iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (!StringUtils.isEmpty(next.getPuid())) {
                hashSet.add(next.getPuid());
            }
        }
        return hashSet;
    }

    /* renamed from: Oa */
    private Set<String> m76444Oa(SelPersonInfo SEL_PERSON_INFO) {
        HashSet hashSet = new HashSet();
        Iterator<ContactPersonInfo> it = SEL_PERSON_INFO.getList_person_all().iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (!StringUtils.isEmpty(next.getUid()) && StringUtils.isEmpty(next.getPuid())) {
                hashSet.add(next.getUid());
            }
        }
        return hashSet;
    }

    /* renamed from: gb */
    private ContentBody m76465gb(String str) {
        try {
            return new StringBody(str, Charset.forName("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: H0 */
    public void mo75715H0(NoticeInfo noticeInfo) {
        new CustomerDialog(this.f71029A).m24883z(C8207R.string.message_notice_delete_message).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.something_xuexitong_delete, new DialogInterfaceOnClickListenerC19401g(noticeInfo)).show();
    }

    /* renamed from: Ia */
    public final void m76485Ia() {
        List<T> list = this.f36716h;
        if (list == 0 || list.isEmpty()) {
            this.f36718j.f36800e.setTextColor(Color.parseColor(WheelView.f45510x));
            this.f36718j.f36800e.setEnabled(false);
        } else {
            this.f36718j.f36800e.setTextColor(Color.parseColor("#0099ff"));
            this.f36718j.f36800e.setEnabled(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: La */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m76487La(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 1080 ? i13 / 1080 : 1;
        } else if (i12 > 1080) {
            i11 = i12 / 1080;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: Ma */
    public final void m76488Ma() {
        new CustomerDialog(this.f71029A).m24883z(C8207R.string.note_draft_clear_notice).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.comment_clear, new DialogInterfaceOnClickListenerC19400f()).show();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f71035x = keyword;
        super.mo925N8(keyword);
    }

    /* renamed from: Pa */
    public final ArrayList<Attachment> m76489Pa(NoticeInfo noticeInfo) {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        ArrayList<Attachment> list_attachment = noticeInfo.getList_attachment();
        if (list_attachment != null) {
            Iterator<Attachment> it = list_attachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 15) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: Qa */
    public final List<Attachment> m76490Qa(NoticeInfo noticeInfo) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Attachment> list_attachment = noticeInfo.getList_attachment();
        if (list_attachment != null) {
            Iterator<Attachment> it = list_attachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 27) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Attachment attachment = (Attachment) it2.next();
                AttRemind att_remind = attachment.getAtt_remind();
                if (att_remind != null && att_remind.getRemindId() == 0 && att_remind.getRemindBean() != null) {
                    arrayList2.add(attachment);
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: Ta */
    public final SelPersonInfo m76493Ta(String string) {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        SelPersonInfo selPersonInfo2 = (SelPersonInfo) C40262a.m163448a(string, SelPersonInfo.class);
        return selPersonInfo2 != null ? selPersonInfo2 : selPersonInfo;
    }

    /* renamed from: Ua */
    public final List<AlbumItem> m76494Ua(NoticeInfo noticeInfo) {
        List list = (List) C41243d.m166798a().m107936s(noticeInfo.getImgStr(), new C19399e().m2969g());
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                AlbumItem albumItem = new AlbumItem();
                TopicImage topicImage = (TopicImage) list.get(i11);
                albumItem.setMediaUrl(topicImage.getImgUrl());
                albumItem.setMediaPath(topicImage.getLitimg());
                if (!TextUtils.isEmpty(topicImage.getImgUrl()) || (!TextUtils.isEmpty(topicImage.getLitimg()) && topicImage.getLitimg().startsWith("http"))) {
                    albumItem.setFromServer(true);
                }
                arrayList.add(albumItem);
            }
        }
        return arrayList;
    }

    /* renamed from: Wa */
    public final void m76495Wa(NoticeInfo noticeInfo) {
        HashMap<String, String> map = new HashMap<>();
        map.put("uid", AccountManager.m97946E().m97969F().getUid() + "");
        map.put(C33668q.f128738h, noticeInfo.getId() + "");
        map.put("sid", noticeInfo.getIdCode() + "");
        map.put("title", noticeInfo.getTitle() + "");
        map.put("content", noticeInfo.getContent() + "");
        map.put("letter_mode", noticeInfo.getLetterMode() + "");
        ArrayList<Attachment> list_attachment = noticeInfo.getList_attachment();
        if (!C33960f.m137131g(list_attachment)) {
            map.put("attachment", C41243d.m166798a().m107913D(list_attachment));
        }
        map.put("allow_comments", noticeInfo.getAllowComments() + "");
        map.put("isRtf", "1");
        if (!C26117w.m106867s(noticeInfo.getRtf_content())) {
            C7684a.m29093o(this.f71029A).m29098l(noticeInfo.getRtf_content(), new C19397c(map, noticeInfo));
        } else {
            map.put("rtf_content", "");
            m76504hb(map, noticeInfo);
        }
    }

    /* renamed from: Xa */
    public final void m76496Xa(NoticeInfo noticeInfo) {
        HashMap<String, String> map = new HashMap<>();
        SelPersonInfo selPersonInfoM76493Ta = m76493Ta(noticeInfo.getSelPersonInfo());
        SelPersonInfo selPersonInfoM76493Ta2 = m76493Ta(noticeInfo.getSelPersonInfoCs());
        selPersonInfoM76493Ta.updateData(true);
        selPersonInfoM76493Ta2.updateData(true);
        Set<String> setM76444Oa = m76444Oa(selPersonInfoM76493Ta);
        Set<String> setM76442Na = m76442Na(selPersonInfoM76493Ta);
        Iterator<String> it = setM76444Oa.iterator();
        String strSubstring = "";
        while (it.hasNext()) {
            strSubstring = strSubstring + it.next() + ",";
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        map.put("touids", strSubstring);
        Iterator<String> it2 = setM76442Na.iterator();
        String strSubstring2 = "";
        while (it2.hasNext()) {
            strSubstring2 = strSubstring2 + it2.next() + ",";
        }
        if (strSubstring2.length() > 0) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        map.put("topuids", strSubstring2);
        Iterator<Group> it3 = selPersonInfoM76493Ta.list_group.iterator();
        String strSubstring3 = "";
        while (it3.hasNext()) {
            strSubstring3 = strSubstring3 + it3.next().getId() + ",";
        }
        map.put("tobbsids", "");
        if (strSubstring3.length() > 0) {
            strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
        }
        map.put("tocircles", strSubstring3);
        Iterator it4 = new HashSet(selPersonInfoM76493Ta.list_clazz).iterator();
        String strSubstring4 = "";
        while (it4.hasNext()) {
            strSubstring4 = strSubstring4 + ((Clazz) it4.next()).f23564id + ",";
        }
        if (strSubstring4.length() > 0) {
            strSubstring4 = strSubstring4.substring(0, strSubstring4.length() - 1);
        }
        map.put("toclazzids", strSubstring4);
        map.put("todeptids", C35159e.m139529b(selPersonInfoM76493Ta));
        map.put("tozhuantiids", C35159e.m139531d(selPersonInfoM76493Ta));
        map.put("uid", AccountManager.m97946E().m97969F().getUid() + "");
        map.put("puid", AccountManager.m97946E().m97969F().getPuid() + "");
        map.put("title", noticeInfo.getTitle() + "");
        map.put("content", noticeInfo.getContent() + "");
        map.put("pcode", this.f71031C + "");
        NoticeInfo noticeInfo2 = (NoticeInfo) C41243d.m166798a().m107935r(noticeInfo.getReplyStr(), NoticeInfo.class);
        ArrayList arrayList = new ArrayList();
        if (noticeInfo2 != null) {
            arrayList.add(noticeInfo2);
            if (noticeInfo2.getReply() != null) {
                arrayList.addAll(noticeInfo2.getReply());
                noticeInfo2.setReply(null);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((NoticeInfo) it5.next()).getId() + "");
        }
        Collections.reverse(arrayList2);
        Iterator it6 = arrayList2.iterator();
        String strSubstring5 = "";
        while (it6.hasNext()) {
            strSubstring5 = strSubstring5 + ((String) it6.next()) + ",";
        }
        if (strSubstring5.length() > 0) {
            strSubstring5 = strSubstring5.substring(0, strSubstring5.length() - 1);
        }
        map.put("replyFloor", strSubstring5);
        if (!C33960f.m137131g(arrayList2)) {
            map.put("replyNoticeId", ((String) arrayList2.get(0)) + "");
        }
        map.put("users", C35159e.m139532e(selPersonInfoM76493Ta));
        map.put("tochatids", C35159e.m139528a(selPersonInfoM76493Ta));
        map.put("tocc", C35159e.m139534g(selPersonInfoM76493Ta2));
        map.put(C33654c.a.f128542f, noticeInfo.getSourceType() + "");
        map.put("tag", noticeInfo.getTag() + "");
        ArrayList<Attachment> list_attachment = noticeInfo.getList_attachment();
        if (!C33960f.m137131g(list_attachment)) {
            map.put("attachment", C41243d.m166798a().m107913D(list_attachment));
        }
        map.put("letter_mode", noticeInfo.getLetterMode() + "");
        map.put("orderly_receive", C35159e.m139537j(selPersonInfoM76493Ta));
        if (!selPersonInfoM76493Ta.list_common.isEmpty()) {
            map.put("togen", C41243d.m166798a().m107913D(selPersonInfoM76493Ta.list_common));
        }
        map.put("allow_comments", noticeInfo.getAllowComments() + "");
        if (!C26117w.m106867s(noticeInfo.getIssuingId())) {
            map.put(C33665n.f128634J, noticeInfo.getIssuingId() + "");
        }
        map.put("isRtf", "1");
        if (!TextUtils.isEmpty(noticeInfo.getRtf_content())) {
            C7684a.m29093o(this.f71029A).m29098l(noticeInfo.getRtf_content(), new C19405k(map, noticeInfo));
        } else {
            map.put("rtf_content", "");
            m76507kb(map, noticeInfo);
        }
    }

    /* renamed from: Ya */
    public final void m76497Ya(TData<NoticeInfo> tData, NoticeInfo noticeInfo) throws InterruptedException {
        if (C26119y.m106919e0(this.f71029A)) {
            return;
        }
        this.f36720l.setVisibility(8);
        boolean z11 = false;
        if (tData == null) {
            m76486Ja(noticeInfo, 0);
            return;
        }
        int result = tData.getResult();
        if (result != 1) {
            m76486Ja(noticeInfo, 0);
            String errorMsg = tData.getErrorMsg();
            if (result != -1 && result != -2) {
                C6518a.m23606k(this.f71029A, errorMsg).m23623s();
                return;
            }
            C19736l c19736l = new C19736l(this.f71029A);
            c19736l.m77739c();
            c19736l.m77743g(errorMsg);
            if (result == -2) {
                c19736l.m77742f();
            }
            c19736l.m77741e(new C19408n(noticeInfo, c19736l));
            c19736l.setOnDismissListener(new C19409o());
            c19736l.m77744h();
            return;
        }
        NoticeInfo data = tData.getData();
        int id2 = data.getId();
        String idCode = data.getIdCode();
        String uuid = data.getUuid();
        m76505ib(id2 + "", noticeInfo);
        this.f71037z.m136079u(noticeInfo.getUu_id());
        this.f36716h.remove(noticeInfo);
        this.f36724p.notifyDataSetChanged();
        SelPersonInfo selPersonInfoM76493Ta = m76493Ta(noticeInfo.getSelPersonInfo());
        SelPersonInfo selPersonInfoM76493Ta2 = m76493Ta(noticeInfo.getSelPersonInfoCs());
        if (id2 != 0 && (!selPersonInfoM76493Ta.list_clazz.isEmpty() || !selPersonInfoM76493Ta2.list_clazz.isEmpty() || !m76489Pa(noticeInfo).isEmpty())) {
            z11 = true;
        }
        List<Attachment> listM76490Qa = m76490Qa(noticeInfo);
        if (z11 || !listM76490Qa.isEmpty()) {
            m76498Za(id2, idCode, uuid, listM76490Qa, noticeInfo);
        } else {
            m76500bb(noticeInfo);
        }
    }

    /* renamed from: Za */
    public final void m76498Za(final int id2, String sid, String noticeUUID, final List<Attachment> attachmentReminds, NoticeInfo noticeInfo) {
        this.f71034F.m77479n(noticeInfo == null ? 0 : noticeInfo.getSendTag(), id2 + "", sid, noticeUUID, null, "1").observe(this, new C19410p(id2, noticeInfo, attachmentReminds));
    }

    /* renamed from: ab */
    public final void m76499ab(NoticeInfo noticeInfo) {
        this.f36720l.setVisibility(0);
        m76486Ja(noticeInfo, 1);
        if (noticeInfo.getIsRtf() == 1) {
            m76495Wa(noticeInfo);
            return;
        }
        try {
            this.f36717i.destroyLoader(6);
            String strM87239rd = C21883s.m87239rd(this.f71029A);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87239rd);
            this.f36717i.initLoader(6, bundle, new C19411q(noticeInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: eb */
    public final void m76502eb() {
        if (!this.f71032D || this.f36716h.size() <= 0) {
            onBackPressed();
            return;
        }
        NoticeInfo noticeInfo = (NoticeInfo) this.f36716h.get(0);
        if ("1".equals(noticeInfo.getType_notice())) {
            m76499ab(noticeInfo);
        } else {
            m76506jb(noticeInfo);
        }
    }

    /* renamed from: fb */
    public final MultipartBody m76503fb(NoticeInfo noticeInfo) {
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        SelPersonInfo selPersonInfoM76493Ta = m76493Ta(noticeInfo.getSelPersonInfo());
        SelPersonInfo selPersonInfoM76493Ta2 = m76493Ta(noticeInfo.getSelPersonInfoCs());
        selPersonInfoM76493Ta.updateData(true);
        selPersonInfoM76493Ta2.updateData(true);
        Set<String> setM76444Oa = m76444Oa(selPersonInfoM76493Ta);
        Set<String> setM76442Na = m76442Na(selPersonInfoM76493Ta);
        Iterator<String> it = setM76444Oa.iterator();
        String strSubstring = "";
        while (it.hasNext()) {
            strSubstring = strSubstring + it.next() + ",";
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        type.addFormDataPart("touids", strSubstring);
        Iterator<String> it2 = setM76442Na.iterator();
        String strSubstring2 = "";
        while (it2.hasNext()) {
            strSubstring2 = strSubstring2 + it2.next() + ",";
        }
        if (strSubstring2.length() > 0) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        type.addFormDataPart("topuids", strSubstring2);
        Iterator<Group> it3 = selPersonInfoM76493Ta.list_group.iterator();
        String strSubstring3 = "";
        while (it3.hasNext()) {
            strSubstring3 = strSubstring3 + it3.next().getId() + ",";
        }
        type.addFormDataPart("tobbsids", "");
        if (strSubstring3.length() > 0) {
            strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
        }
        type.addFormDataPart("tocircles", strSubstring3);
        Iterator<Clazz> it4 = selPersonInfoM76493Ta.list_clazz.iterator();
        String strSubstring4 = "";
        while (it4.hasNext()) {
            strSubstring4 = strSubstring4 + it4.next().f23564id + ",";
        }
        if (strSubstring4.length() > 0) {
            strSubstring4 = strSubstring4.substring(0, strSubstring4.length() - 1);
        }
        type.addFormDataPart("toclazzids", strSubstring4);
        type.addFormDataPart("todeptids", C35159e.m139529b(selPersonInfoM76493Ta));
        type.addFormDataPart("tozhuantiids", C35159e.m139531d(selPersonInfoM76493Ta));
        type.addFormDataPart("uid", AccountManager.m97946E().m97969F().getUid() + "");
        type.addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid() + "");
        type.addFormDataPart("title", noticeInfo.getTitle() + "");
        type.addFormDataPart("content", noticeInfo.getContent() + "");
        type.addFormDataPart("pcode", this.f71031C + "");
        NoticeInfo noticeInfo2 = (NoticeInfo) C41243d.m166798a().m107935r(noticeInfo.getReplyStr(), NoticeInfo.class);
        ArrayList arrayList = new ArrayList();
        if (noticeInfo2 != null) {
            arrayList.add(noticeInfo2);
            if (noticeInfo2.getReply() != null) {
                arrayList.addAll(noticeInfo2.getReply());
                noticeInfo2.setReply(null);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((NoticeInfo) it5.next()).getId() + "");
        }
        Collections.reverse(arrayList2);
        Iterator it6 = arrayList2.iterator();
        String strSubstring5 = "";
        while (it6.hasNext()) {
            strSubstring5 = strSubstring5 + ((String) it6.next()) + ",";
        }
        if (strSubstring5.length() > 0) {
            strSubstring5 = strSubstring5.substring(0, strSubstring5.length() - 1);
        }
        type.addFormDataPart("replyFloor", strSubstring5);
        if (!C33960f.m137131g(arrayList2)) {
            type.addFormDataPart("replyNoticeId", ((String) arrayList2.get(0)) + "");
        }
        type.addFormDataPart("users", C35159e.m139532e(selPersonInfoM76493Ta));
        type.addFormDataPart("tochatids", C35159e.m139528a(selPersonInfoM76493Ta));
        type.addFormDataPart("tocc", C35159e.m139534g(selPersonInfoM76493Ta2));
        type.addFormDataPart(C33654c.a.f128542f, noticeInfo.getSourceType() + "");
        type.addFormDataPart("tag", noticeInfo.getTag() + "");
        ArrayList<Attachment> list_attachment = noticeInfo.getList_attachment();
        if (!C33960f.m137131g(list_attachment)) {
            type.addFormDataPart("attachment", C41243d.m166798a().m107913D(list_attachment));
        }
        type.addFormDataPart("letter_mode", noticeInfo.getLetterMode() + "");
        type.addFormDataPart("orderly_receive", C35159e.m139537j(selPersonInfoM76493Ta));
        if (!selPersonInfoM76493Ta.list_common.isEmpty()) {
            type.addFormDataPart("togen", C41243d.m166798a().m107913D(selPersonInfoM76493Ta.list_common));
        }
        type.addFormDataPart("allow_comments", noticeInfo.getAllowComments() + "");
        if (!C26117w.m106867s(noticeInfo.getIssuingId())) {
            type.addFormDataPart(C33665n.f128634J, noticeInfo.getIssuingId() + "");
        }
        m76430Fa(type, m76494Ua(noticeInfo));
        return type.build();
    }

    /* renamed from: hb */
    public final void m76504hb(HashMap<String, String> hashMap, NoticeInfo noticeInfo) {
        this.f71034F.m77465R(hashMap).observe(this, new C19398d(noticeInfo));
    }

    /* renamed from: ib */
    public final void m76505ib(String id2, NoticeInfo noticeInfo) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Attachment> list_attachment = noticeInfo.getList_attachment();
        if (list_attachment != null) {
            Iterator<Attachment> it = list_attachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 19) {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(id2);
        redPaperParam.setName(m76452Va(noticeInfo));
        redPaperParam.setStype("5");
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AttRedPacket att_red_packet = ((Attachment) it2.next()).getAtt_red_packet();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", att_red_packet.getId());
                jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
                jSONArray.put(jSONObject);
            }
            if (jSONArray.length() > 0) {
                String strM87284ud = C21883s.m87284ud();
                HashMap map = new HashMap();
                map.put("redpacketAttach", jSONArray.toString());
                C18593k.m73108e(this, strM87284ud, map, null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: kb */
    public final void m76507kb(HashMap<String, String> hashMap, NoticeInfo noticeInfo) {
        this.f71034F.m77460M(hashMap).observe(this, new C19406l(noticeInfo));
    }

    /* renamed from: lb */
    public final void m76508lb(MultipartBody body, NoticeInfo noticeInfo) {
        ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74829X(body).observe(this, new C19407m(noticeInfo));
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: o9 */
    public BaseAdapter mo34600o9() {
        NoticeListAdapter noticeListAdapter = new NoticeListAdapter(this.f71029A, this.f36716h);
        noticeListAdapter.m75919g(this.f71036y);
        noticeListAdapter.m75918f(this);
        return noticeListAdapter;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: q9 */
    public int mo41437q9() {
        return C8207R.layout.fragment_notice_to_be_send;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: v9 */
    public void mo41439v9() {
        if (this.f27009e && C26117w.m106867s(this.f27011g)) {
            return;
        }
        this.f36726r.postDelayed(new RunnableC19404j(C26117w.m106867s(this.f71035x) ? this.f71037z.m136071l(1) : this.f71037z.m136080v(this.f71035x, 1, m76492Sa())), 500L);
    }

    /* renamed from: Va */
    private String m76452Va(NoticeInfo noticeInfo) {
        String title = noticeInfo.getTitle();
        if (!TextUtils.isEmpty(title)) {
            return title;
        }
        if (!TextUtils.isEmpty(noticeInfo.getContent())) {
            if (noticeInfo.getContent().length() > 30) {
                return noticeInfo.getContent().substring(0, 28) + C35212b.f133044f;
            }
            return noticeInfo.getContent();
        }
        List<AlbumItem> listM76494Ua = m76494Ua(noticeInfo);
        if (listM76494Ua != null && listM76494Ua.size() > 0) {
            return "[图片]";
        }
        ArrayList<Attachment> list_attachment = noticeInfo.getList_attachment();
        if (list_attachment != null && !list_attachment.isEmpty()) {
            Iterator<Attachment> it = list_attachment.iterator();
            while (it.hasNext()) {
                if (it.next().getAtt_red_packet() == null) {
                    return "[附件]";
                }
            }
            return "[红包]";
        }
        return "通知";
    }

    /* renamed from: db */
    private Bitmap m76461db(Bitmap photoBM) {
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        if (height < width) {
            if (height > 1080) {
                return C26097c.m106592r(photoBM, 1080);
            }
            return photoBM;
        }
        if (width > 1080) {
            return C26097c.m106594t(photoBM, 1080);
        }
        return photoBM;
    }

    /* renamed from: Ja */
    public final void m76486Ja(NoticeInfo noticeInfo, int status) {
        int i11;
        noticeInfo.setSend_status(status);
        this.f36724p.notifyDataSetChanged();
        SwipeListView swipeListView = this.f36719k;
        if (status == 1) {
            i11 = SwipeListView.f100639C0;
        } else {
            i11 = SwipeListView.f100641V0;
        }
        swipeListView.m107217F(i11);
        this.f71033E = status;
    }

    /* renamed from: Ra */
    public final String m76491Ra(int noticeId, NoticeInfo noticeInfo) {
        ArrayList<Attachment> arrayListM76489Pa = m76489Pa(noticeInfo);
        if (arrayListM76489Pa.isEmpty()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("noticeid", noticeId + "");
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it = arrayListM76489Pa.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("activeid", C8280a.m31746a(next));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("activeids", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: Sa */
    public final List<String> m76492Sa() {
        List<ContactPersonInfo> listM74970e = C19065e.m74966a().m74970e(this.f71035x);
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(listM74970e)) {
            for (ContactPersonInfo contactPersonInfo : listM74970e) {
                if (!C26117w.m106867s(contactPersonInfo.getPuid())) {
                    arrayList.add(contactPersonInfo.getPuid());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: cb */
    public final void m76501cb(int id2, NoticeInfo noticeInfo) {
        String strM76491Ra = m76491Ra(id2, noticeInfo);
        if (strM76491Ra != null) {
            this.f71034F.m77453F(strM76491Ra).observe(this, new C19395a());
        }
    }

    /* renamed from: jb */
    public final void m76506jb(NoticeInfo noticeInfo) {
        if (noticeInfo.getIsRtf() == 1) {
            this.f36720l.setVisibility(0);
            m76486Ja(noticeInfo, 1);
            m76496Xa(noticeInfo);
        } else {
            this.f36720l.setVisibility(0);
            m76486Ja(noticeInfo, 1);
            m76508lb(m76503fb(noticeInfo), noticeInfo);
        }
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36718j.f36798c.setText("待发送");
        this.f36718j.f36798c.setCompoundDrawables(null, null, null, null);
        this.f36718j.f36800e.setVisibility(8);
        this.f36718j.f36800e.setOnClickListener(this);
        this.f36718j.f36796a.setOnClickListener(this);
        if (!C26117w.m106867s(this.f71035x)) {
            this.f36718j.setVisibility(8);
        }
        this.f36719k.setCanRefresh(false);
        this.f36719k.m107217F(SwipeListView.f100641V0);
        this.f36719k.setOnItemClickListener(new C19403i());
        m76485Ia();
        this.f71034F = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65299) {
            this.f36716h.clear();
            List<NoticeInfo> listM136071l = this.f71037z.m136071l(1);
            for (int i11 = 0; i11 < listM136071l.size(); i11++) {
                this.f36716h.add(listM136071l.get(i11));
            }
            if (this.f36716h.size() > 0) {
                this.f36724p.notifyDataSetChanged();
                m76485Ia();
            } else {
                onBackPressed();
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f71029A = activity;
        this.f71037z = C33658g.m136067o(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71035x = arguments.getString("kw");
            this.f71036y = arguments.getInt(C10883e.f36843a, 0);
            this.f71032D = arguments.getBoolean("autoSend", false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        TitleBarView titleBarView = this.f36718j;
        if (v11 == titleBarView.f36800e) {
            m76488Ma();
        } else if (v11 == titleBarView.f36796a) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C19402h());
        View viewM107188m = swipeBackLayout.m107188m(viewOnCreateView);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: A1 */
    public void mo75712A1(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: b1 */
    public void mo75721b1(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: h5 */
    public void mo75722h5(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: i0 */
    public void mo75723i0(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: l1 */
    public void mo75724l1(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: w0 */
    public void mo75725w0(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: y4 */
    public void mo75726y4(NoticeInfo noticeInfo) {
    }
}
