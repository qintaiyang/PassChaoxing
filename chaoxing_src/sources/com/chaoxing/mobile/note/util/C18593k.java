package com.chaoxing.mobile.note.util;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.TDynamicRecommendData;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.CooperateResource;
import com.chaoxing.mobile.note.bean.LessonPlan;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.bean.TDataPageOffListNew;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse4Note;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26119y;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import okhttp3.RequestBody;
import p047bk.C2986a;
import p1063wv.C41243d;
import p548ek.C32824e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18593k {

    /* renamed from: a */
    public static final String f67407a = "word";

    /* renamed from: b */
    public static final String f67408b = "pdf";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$a */
    public class a implements Observer<C32518b<TDynamicRecommendData<DynamicRecommend>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67409a;

        /* renamed from: b */
        public final /* synthetic */ String f67410b;

        /* renamed from: c */
        public final /* synthetic */ int f67411c;

        public a(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67409a = val$observer;
            this.f67410b = val$request_tag;
            this.f67411c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDynamicRecommendData<DynamicRecommend>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67409a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67410b, this.f67411c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67409a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67410b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67409a) != null) {
                xVar.mo67987a(this.f67410b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$b */
    public class b implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67412a;

        /* renamed from: b */
        public final /* synthetic */ String f67413b;

        /* renamed from: c */
        public final /* synthetic */ int f67414c;

        public b(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67412a = val$observer;
            this.f67413b = val$request_tag;
            this.f67414c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67412a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67413b, this.f67414c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67412a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67413b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67412a) != null) {
                xVar.mo67987a(this.f67413b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$c */
    public class c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67415a;

        public c(final Observer val$observer) {
            this.f67415a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67415a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$d */
    public class d implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67416a;

        public d(final Observer val$observer) {
            this.f67416a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67416a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$e */
    public class e implements Observer<C32518b<TData<LessonPlan>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67417a;

        public e(final Observer val$observer) {
            this.f67417a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<LessonPlan>> apiResponse) {
            Observer observer = this.f67417a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$f */
    public class f implements Observer<C32518b<TData<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67418a;

        public f(final Observer val$observer) {
            this.f67418a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> apiResponse) {
            Observer observer = this.f67418a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$g */
    public class g implements Observer<C32518b<TMsg<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67419a;

        public g(final Observer val$observer) {
            this.f67419a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<NoteInfo>> apiResponse) {
            Observer observer = this.f67419a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$h */
    public class h implements Observer<C32518b<TData<CloudDiskFile1>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67420a;

        public h(final Observer val$observer) {
            this.f67420a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<CloudDiskFile1>> apiResponse) {
            Observer observer = this.f67420a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$i */
    public class i implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67421a;

        public i(final Observer val$observer) {
            this.f67421a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67421a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$j */
    public class j implements Observer<C32518b<TDataList<TopicReply>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67422a;

        public j(final Observer val$observer) {
            this.f67422a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<TopicReply>> apiResponse) {
            Observer observer = this.f67422a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$k */
    public class k implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67423a;

        /* renamed from: b */
        public final /* synthetic */ String f67424b;

        /* renamed from: c */
        public final /* synthetic */ int f67425c;

        public k(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67423a = val$observer;
            this.f67424b = val$request_tag;
            this.f67425c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67423a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67424b, this.f67425c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67423a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67424b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67423a) != null) {
                xVar.mo67987a(this.f67424b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$l */
    public class l implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67426a;

        public l(final Observer val$observer) {
            this.f67426a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67426a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$m */
    public class m implements Observer<C32518b<RecommendResponse4Note>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67427a;

        public m(final Observer val$observer) {
            this.f67427a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<RecommendResponse4Note> apiResponse) {
            Observer observer = this.f67427a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$n */
    public class n implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67428a;

        public n(final Observer val$observer) {
            this.f67428a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            Observer observer = this.f67428a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$o */
    public class o implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67429a;

        public o(final Observer val$observer) {
            this.f67429a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67429a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$p */
    public class p implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67430a;

        public p(final Observer val$observer) {
            this.f67430a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67430a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$q */
    public class q implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67431a;

        public q(final Observer val$observer) {
            this.f67431a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67431a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$r */
    public class r implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67432a;

        public r(final Observer val$observer) {
            this.f67432a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            Observer observer = this.f67432a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$s */
    public class s implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67433a;

        /* renamed from: b */
        public final /* synthetic */ String f67434b;

        /* renamed from: c */
        public final /* synthetic */ int f67435c;

        public s(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67433a = val$observer;
            this.f67434b = val$request_tag;
            this.f67435c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67433a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67434b, this.f67435c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67433a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67434b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67433a) != null) {
                xVar.mo67987a(this.f67434b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$t */
    public class t implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67436a;

        /* renamed from: b */
        public final /* synthetic */ String f67437b;

        /* renamed from: c */
        public final /* synthetic */ int f67438c;

        public t(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67436a = val$observer;
            this.f67437b = val$request_tag;
            this.f67438c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67436a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67437b, this.f67438c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67436a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67437b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67436a) != null) {
                xVar.mo67987a(this.f67437b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$u */
    public class u implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67439a;

        /* renamed from: b */
        public final /* synthetic */ String f67440b;

        /* renamed from: c */
        public final /* synthetic */ int f67441c;

        public u(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67439a = val$observer;
            this.f67440b = val$request_tag;
            this.f67441c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67439a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67440b, this.f67441c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67439a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67440b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67439a) != null) {
                xVar.mo67987a(this.f67440b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$v */
    public class v implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67442a;

        /* renamed from: b */
        public final /* synthetic */ String f67443b;

        /* renamed from: c */
        public final /* synthetic */ int f67444c;

        public v(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67442a = val$observer;
            this.f67443b = val$request_tag;
            this.f67444c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67442a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67443b, this.f67444c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67442a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67443b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67442a) != null) {
                xVar.mo67987a(this.f67443b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$w */
    public class w implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ x f67445a;

        /* renamed from: b */
        public final /* synthetic */ String f67446b;

        /* renamed from: c */
        public final /* synthetic */ int f67447c;

        public w(final x val$observer, final String val$request_tag, final int val$page) {
            this.f67445a = val$observer;
            this.f67446b = val$request_tag;
            this.f67447c = val$page;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> apiResponse) {
            x xVar;
            if (apiResponse.m132376g()) {
                x xVar2 = this.f67445a;
                if (xVar2 != null) {
                    xVar2.mo67989c(apiResponse.f125855c, this.f67446b, this.f67447c);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                x xVar3 = this.f67445a;
                if (xVar3 != null) {
                    xVar3.mo67988b(apiResponse.f125856d, this.f67446b);
                    return;
                }
                return;
            }
            if (apiResponse.m132375f() && (xVar = this.f67445a) != null) {
                xVar.mo67987a(this.f67446b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.k$x */
    public interface x<T> {
        /* renamed from: a */
        void mo67987a(String request_tag);

        /* renamed from: b */
        void mo67988b(Throwable t11, String request_tag);

        /* renamed from: c */
        void mo67989c(@Nullable T t11, String request_tag, int page);
    }

    /* renamed from: B */
    public static LiveData<C32518b<String>> m73095B(String source, String resourceId, long time) {
        return ((InterfaceC33095a) C32535s.m132434f("https://rec2.chaoxing.com/").m160426g(InterfaceC33095a.class)).m134465v(source, resourceId, C26104j.m106656b("qUWxvb^8}" + time + resourceId), time);
    }

    /* renamed from: D */
    public static LiveData<C32518b<TData<ReplyPosition>>> m73097D(String puid, String sid1, String replyId, String replyUuid) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134454m0(puid, sid1, replyId, replyUuid);
    }

    /* renamed from: F */
    public static void m73099F(LifecycleOwner owner, int choice, String puid, String replyUuid, String relationId, Observer<C32518b<TData<String>>> observer) {
        if (owner == null) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134456n0(choice, puid, replyUuid, relationId).observe(owner, new l(observer));
    }

    /* renamed from: H */
    public static void m73101H(String cid, String rid, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC33095a) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC33095a.class)).m134416N(cid, rid, AccountManager.m97946E().m97969F().getPuid(), C26104j.m106658d(cid + rid + AccountManager.m97946E().m97969F().getPuid() + "qK`b3XjC").toUpperCase()).observeForever(new n(observer));
    }

    /* renamed from: I */
    public static void m73102I(String cid, String rids, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC33095a) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC33095a.class)).m134452l0(cid, rids, AccountManager.m97946E().m97969F().getPuid(), C26104j.m106658d(cid + rids + AccountManager.m97946E().m97969F().getPuid() + "qK`b3XjC").toUpperCase()).observeForever(new o(observer));
    }

    /* renamed from: a */
    public static void m73104a(LifecycleOwner owner, String url, RequestBody body, Observer<C32518b<TData<String>>> observer) {
        if (owner == null) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134408F(url, body).observe(owner, new p(observer));
    }

    /* renamed from: d */
    public static void m73107d(LifecycleOwner owner, String cooperatorPuid, String cidJson, Observer<C32518b<TData<HashMap<String, Integer>>>> observer) {
        if (owner == null) {
            return;
        }
        C32824e.m133569f().m133571b(cooperatorPuid, cidJson).observe(owner, observer);
    }

    /* renamed from: e */
    public static void m73108e(LifecycleOwner owner, String url, HashMap<String, String> map, Observer<C32518b<String>> observer) {
        if (owner == null) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134450k0(url, map).observe(owner, new r(observer));
    }

    /* renamed from: g */
    public static String m73110g(String coopResource, List<NoteImage> list, String cid) {
        C6335d.m22919d().mo22909i("converImgCoopResource", "--coopResource=" + coopResource);
        if (TextUtils.isEmpty(coopResource) || list == null || list.isEmpty()) {
            return coopResource;
        }
        byte[] bArrM91316a = C22762d.m91316a(coopResource);
        if (bArrM91316a == null) {
            C6335d.m22919d().m23008u().mo22909i("converImgCoopResource", "--cid=" + cid + "--cooByte=" + ((Object) null));
            return coopResource;
        }
        C6335d.m22919d().mo22909i("converImgCoopResource", "--cooByte=" + bArrM91316a);
        for (NoteImage noteImage : list) {
            String localPath = noteImage.getLocalPath();
            String imgUrl = noteImage.getImgUrl();
            C6335d.m22919d().mo22909i("converImgCoopResource", "--path=" + localPath + "---url=" + imgUrl);
            if (!TextUtils.isEmpty(localPath) && !TextUtils.isEmpty(imgUrl)) {
                if (localPath.startsWith("/")) {
                    localPath = "file://" + localPath;
                }
                byte[] bytes = localPath.getBytes();
                byte[] bytes2 = imgUrl.getBytes();
                byte length = (byte) localPath.length();
                byte length2 = (byte) imgUrl.length();
                byte[] bArr = {(byte) localPath.length(), 1};
                if (length >= 0) {
                    bArr = new byte[]{length};
                }
                byte[] bArr2 = {(byte) imgUrl.length(), 1};
                if (length2 >= 0) {
                    bArr2 = new byte[]{length2};
                }
                try {
                    bArrM91316a = C18583a.m73041d(bArrM91316a, C18583a.m73040c(bArr, bytes), C18583a.m73040c(bArr2, bytes2), 0);
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22909i("converImgCoopResource", "--cid=" + cid + "--e=" + e11 + "--coopResource=" + coopResource);
                    return coopResource;
                }
            }
        }
        String strM91317b = C22762d.m91317b(bArrM91316a);
        C6335d.m22919d().mo22909i("converImgCoopResource", "--coopResource22222=" + strM91317b);
        if (TextUtils.isEmpty(strM91317b)) {
            C6335d.m22919d().m23008u().mo22909i("converImgCoopResource", "--cid=" + cid + "--coopResource222=" + ((Object) null));
        }
        return strM91317b;
    }

    /* renamed from: j */
    public static LiveData<C32518b<TData<String>>> m73113j(String cid, String method, String puid) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134436d0(cid, method, puid);
    }

    /* renamed from: l */
    public static LiveData<C32518b<TDataPageOffListNew<CooperateNoteReply>>> m73115l(String sid1, String sid2, String offsetValue, int page, int pageSize, int order, int userShard, String productName, int maxWidth, int fromReplyMe) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134426X(sid1, sid2, AccountManager.m97946E().m97969F().getPuid(), offsetValue, page, pageSize, order, C26104j.m106656b(sid1 + "A*1~Gq0L):_&8^e!@s"), userShard, productName, maxWidth, fromReplyMe);
    }

    /* renamed from: m */
    public static LiveData<C32518b<String>> m73116m(String cid, int needCoopResource, int checkCooperate) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134463t(AccountManager.m97946E().m97969F().getPuid(), cid, needCoopResource, checkCooperate);
    }

    /* renamed from: o */
    public static LiveData<C32518b<TData<CooperateResource>>> m73118o(String cid) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134412J(cid);
    }

    /* renamed from: p */
    public static LiveData<C32518b<TData<CooperateResource>>> m73119p(String cid, String puid) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134447j(cid, puid);
    }

    /* renamed from: y */
    public static LiveData<C32518b<TData<NoteInfo>>> m73128y(String cid, int enterMarkType, int anonymous, int version, int maxW, int needCoopResource, int checkCooperate) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134432b0(AccountManager.m97946E().m97969F().getPuid(), cid, enterMarkType, anonymous, version, maxW, needCoopResource, checkCooperate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public static void m73094A(Context context, String resourceId, String resourceType, String source, Observer<C32518b<RecommendResponse4Note>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC33095a.class)).m134453m(resourceId, resourceType, source, AccountManager.m97946E().m97969F().getPuid(), C26104j.m106658d("resourceId=" + resourceId + "&resourceType=" + resourceType + "&source=" + source + "&uid=" + AccountManager.m97946E().m97969F().getPuid() + C22350b.f82408b)).observe((LifecycleOwner) context, new m(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public static void m73096C(Context context, String courseId, String parentFolderId, String title, String content, int isPublic, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC33095a.class)).m134424V(courseId, parentFolderId, title, content, isPublic).observe((LifecycleOwner) context, new c(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public static void m73098E(Context context, String id2, Observer<C32518b<TData<LessonPlan>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132432d("https://mobilelearn.chaoxing.com/", true).m160426g(InterfaceC33095a.class)).m134445i(id2).observe((LifecycleOwner) context, new e(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    public static void m73100G(Context context, int top2, String replyUuid, String relationId, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134442g0(top2, AccountManager.m97946E().m97969F().getPuid(), replyUuid, relationId).observe((LifecycleOwner) context, new i(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J */
    public static void m73103J(Context context, String id2, String teachPlanVersion, int updateOrCover, String title, String content, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132432d("https://mobilelearn.chaoxing.com/", true).m160426g(InterfaceC33095a.class)).m134427Y(id2, title, content, teachPlanVersion, updateOrCover).observe((LifecycleOwner) context, new d(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m73105b(Context context, String puid, String resourceCid, String cooperatorPuid, String cidJson, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        C32824e.m133569f().m133570a(resourceCid, cooperatorPuid, puid, cidJson).observe((LifecycleOwner) context, observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m73106c(Context context, String url, HashMap<String, String> map, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134438e0(url, map).observe((LifecycleOwner) context, new q(observer));
    }

    /* renamed from: f */
    public static String m73109f(String coopResource, List<Attachment> list, String cid) {
        C6335d.m22919d().mo22909i("converAttCoopResource", "--coopResource=" + coopResource);
        if (!TextUtils.isEmpty(coopResource) && list != null && !list.isEmpty()) {
            byte[] bArrM91316a = C22762d.m91316a(coopResource);
            if (bArrM91316a == null) {
                C6335d.m22919d().m23008u().mo22909i("converAttCoopResource", "--cid=" + cid + "--cooByte=" + ((Object) null));
                return coopResource;
            }
            C6335d.m22919d().mo22909i("converAttCoopResource", "--cooByte=" + bArrM91316a);
            for (Attachment attachment : list) {
                if (attachment.getAtt_video() != null || attachment.getAtt_voice() != null) {
                    String name = attachment.getName();
                    Attachment attachment2 = (Attachment) C22765e0.m91329a(attachment);
                    attachment2.setName("");
                    String strM107913D = C41243d.m166798a().m107913D(attachment2);
                    C6335d.m22919d().mo22909i("converAttCoopResource", "--name==" + name + "--replace_name==" + strM107913D);
                    if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(strM107913D)) {
                        try {
                            strM107913D = URLEncoder.encode(strM107913D, "UTF-8");
                        } catch (UnsupportedEncodingException e11) {
                            C6335d.m22919d().m23008u().mo22909i("converAttCoopResource", "--cid=" + cid + "--e1=" + e11);
                            e11.printStackTrace();
                        }
                        String strM91317b = C22762d.m91317b(strM107913D.getBytes());
                        C6335d.m22919d().mo22909i("converAttCoopResource", "--name111==" + name + "--replace_name==" + strM91317b);
                        try {
                            bArrM91316a = C18583a.m73041d(bArrM91316a, C18583a.m73040c(new byte[]{(byte) ((name.length() % 128) + 128), (byte) (name.length() / 128)}, name.getBytes()), C18583a.m73040c(new byte[]{(byte) ((strM91317b.length() % 128) + 128), (byte) (strM91317b.length() / 128)}, strM91317b.getBytes()), 0);
                        } catch (UnsupportedEncodingException e12) {
                            C6335d.m22919d().m23008u().mo22909i("converAttCoopResource", "--cid=" + cid + "--e2=" + e12);
                        }
                    }
                }
            }
            coopResource = C22762d.m91317b(bArrM91316a);
            C6335d.m22919d().mo22909i("converAttCoopResource", "--coopResource22222=" + coopResource);
            if (TextUtils.isEmpty(coopResource)) {
                C6335d.m22919d().m23008u().mo22909i("converAttCoopResource", "--cid=" + cid + "--coopResource222=" + ((Object) null));
            }
        }
        return coopResource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static void m73111h(Context context, String puid, String resourceCid, String cooperatorPuid, String cidJson, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        C32824e.m133569f().m133572c(resourceCid, cooperatorPuid, puid, cidJson).observe((LifecycleOwner) context, observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static void m73112i(Context context, String cid, String type, String sync, Observer<C32518b<TData<CloudDiskFile1>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(InterfaceC33095a.f127311c).m160426g(InterfaceC33095a.class)).m134411I(AccountManager.m97946E().m97969F().getPuid(), cid, type, sync).observe((LifecycleOwner) context, new h(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static void m73114k(Context context, String id2, String lastValue, int page, int pageSize, int order, int maxW, int from, Observer<C32518b<TDataList<TopicReply>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134428Z(id2, AccountManager.m97946E().m97969F().getPuid(), maxW, lastValue, page, pageSize, order, from).observe((LifecycleOwner) context, new j(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static void m73117n(Context context, String noteCid, int needCoopResource, Observer<C32518b<TMsg<NoteInfo>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134415M(AccountManager.m97946E().m97969F().getPuid(), noteCid, needCoopResource).observe((LifecycleOwner) context, new g(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static void m73120q(Context context, String puid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id, String request_tag, int page, x<TDataDynamicList<DynamicDataInfo>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134403A(puid, pageSize, kw2, maxW, index_updateTime, index_Id).observe((LifecycleOwner) context, new s(observer, request_tag, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public static void m73121r(Context context, String puid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id, String request_tag, int page, int queryPrivate, int unitPrivate, x<TDataDynamicList<DynamicDataInfo>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134451l(puid, pageSize, kw2, maxW, index_updateTime, index_Id, queryPrivate, unitPrivate).observe((LifecycleOwner) context, new t(observer, request_tag, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public static void m73122s(Context context, String puid, String friendsGroupId, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id, String request_tag, int page, x<TDataDynamicList<DynamicDataInfo>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134425W(puid, friendsGroupId, pageSize, kw2, maxW, index_updateTime, index_Id).observe((LifecycleOwner) context, new v(observer, request_tag, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public static void m73123t(Context context, String puid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id, String request_tag, int page, x<TDataDynamicList<DynamicDataInfo>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134440f0(puid, pageSize, kw2, maxW, index_updateTime, index_Id).observe((LifecycleOwner) context, new k(observer, request_tag, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public static void m73124u(Context context, String puid, String fid, int pageSize, String kw2, int maxW, String index_updateTime, String index_Id, String request_tag, int page, x<TDataDynamicList<DynamicDataInfo>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134446i0(puid, fid, pageSize, kw2, maxW, index_updateTime, index_Id).observe((LifecycleOwner) context, new u(observer, request_tag, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public static void m73125v(Context context, String puid, String cpuid, int pageSize, int page, String kw2, int maxW, String type, String index_updateTime, String index_Id, String request_tag, x<TDataDynamicList<DynamicDataInfo>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(InterfaceC33095a.f127309a).m160426g(InterfaceC33095a.class)).m134419Q(puid, cpuid, pageSize, page, kw2, maxW, type, index_updateTime, index_Id).observe((LifecycleOwner) context, new w(observer, request_tag, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static void m73126w(Context context, String puid, String cpuid, int pageSize, int page, String kw2, int maxW, String type, String index_updateTime, String index_Id, String request_tag, x<TDynamicRecommendData<DynamicRecommend>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(InterfaceC33095a.f127309a).m160426g(InterfaceC33095a.class)).m134407E(puid, cpuid, pageSize, page, kw2, maxW, type, index_updateTime, index_Id).observe((LifecycleOwner) context, new a(observer, request_tag, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static void m73127x(Context context, int maxW, String noteCid, int category, Observer<C32518b<TData<NoteInfo>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134437e(AccountManager.m97946E().m97969F().getPuid(), maxW, noteCid, category).observe((LifecycleOwner) context, new f(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public static void m73129z(Context context, String type, String duration, String number, String tags, String tagnumber, int client, int maxW, String request_tag, int page, x<TDataDynamicList<DynamicDataInfo>> observer) {
        int unitPrivate;
        if (C26119y.m106919e0(context)) {
            return;
        }
        InterfaceC33095a interfaceC33095a = (InterfaceC33095a) C32535s.m132434f(InterfaceC33095a.f127309a).m160426g(InterfaceC33095a.class);
        if (AccountManager.m97946E().m97969F().getUnitConfigInfo() == null) {
            unitPrivate = 0;
        } else {
            unitPrivate = AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate();
        }
        interfaceC33095a.m134406D(type, duration, number, tags, tagnumber, client, maxW, unitPrivate).observe((LifecycleOwner) context, new b(observer, request_tag, page));
    }
}
