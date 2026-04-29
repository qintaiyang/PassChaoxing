package com.chaoxing.mobile.resource.flower;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.C8251b;
import com.chaoxing.mobile.activity.PromotionData;
import com.chaoxing.mobile.attention.p216ui.SelfActionFragment;
import com.chaoxing.mobile.login.model.AboutOtherConfig;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.personalInfo.C16823a;
import com.chaoxing.mobile.main.Model.PersonalPrivacy;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.note.p238ui.FlowerDynamicListFragment;
import com.chaoxing.mobile.resource.ResourceActivity;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.mobile.resource.p246ui.MyAndOthersSubjectListFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.p267ui.MyFollowToFollowMeActivity;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserFlowerDetailDialog extends Dialog implements LifecycleOwner {

    /* renamed from: A */
    public static final String f77516A = "note_topic";

    /* renamed from: B */
    public static final String f77517B = "note";

    /* renamed from: C */
    public static final String f77518C = "topic";

    /* renamed from: D */
    public static final int f77519D = 1;

    /* renamed from: E */
    public static final int f77520E = 0;

    /* renamed from: F */
    public static final int f77521F = -1;

    /* renamed from: v */
    public static final String f77522v = "https://learn.chaoxing.com/html/intro/flower/summer3.html";

    /* renamed from: w */
    public static final String f77523w = "visit";

    /* renamed from: x */
    public static final String f77524x = "subscript";

    /* renamed from: y */
    public static final String f77525y = "readTime";

    /* renamed from: z */
    public static final String f77526z = "friend";

    /* renamed from: a */
    public Context f77527a;

    /* renamed from: b */
    public ListView f77528b;

    /* renamed from: c */
    public C21114h f77529c;

    /* renamed from: d */
    public View f77530d;

    /* renamed from: e */
    public TextView f77531e;

    /* renamed from: f */
    public StatisUserDataView f77532f;

    /* renamed from: g */
    public Account f77533g;

    /* renamed from: h */
    public List<HashMap<String, Object>> f77534h;

    /* renamed from: i */
    public int f77535i;

    /* renamed from: j */
    public C24207u f77536j;

    /* renamed from: k */
    public boolean f77537k;

    /* renamed from: l */
    public String f77538l;

    /* renamed from: m */
    public C21121d f77539m;

    /* renamed from: n */
    public boolean f77540n;

    /* renamed from: o */
    public int f77541o;

    /* renamed from: p */
    public UserFlowerData f77542p;

    /* renamed from: q */
    public LifecycleRegistry f77543q;

    /* renamed from: r */
    public int f77544r;

    /* renamed from: s */
    public int f77545s;

    /* renamed from: t */
    public boolean f77546t;

    /* renamed from: u */
    public AboutOtherConfig f77547u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$a */
    public class ViewOnClickListenerC21107a implements View.OnClickListener {
        public ViewOnClickListenerC21107a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UserFlowerDetailDialog.this.m83346U();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$b */
    public class ViewOnClickListenerC21108b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Account f77549a;

        public ViewOnClickListenerC21108b(final Account val$account) {
            this.f77549a = val$account;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (UserFlowerDetailDialog.this.m83384s()) {
                UserFlowerDetailDialog.this.m83364A(this.f77549a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$c */
    public class C21109c implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ Account f77551a;

        public C21109c(final Account val$account) {
            this.f77551a = val$account;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            UserFlowerDetailDialog.this.m83391z((String) ((HashMap) parent.getAdapter().getItem(position)).get("tag"), this.f77551a);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$d */
    public class C21110d implements Observer<C32518b<TMsgList<PersonalPrivacy>>> {

        /* renamed from: a */
        public final /* synthetic */ Account f77553a;

        public C21110d(final Account val$user) {
            this.f77553a = val$user;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsgList<PersonalPrivacy>> response) {
            if (response.m132375f()) {
                ((TextView) UserFlowerDetailDialog.this.f77530d.findViewById(C8207R.id.tvLoading)).setText("正在加载，请稍候噢");
                UserFlowerDetailDialog.this.f77530d.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                UserFlowerDetailDialog.this.f77530d.setVisibility(8);
                TMsgList<PersonalPrivacy> tMsgList = response.f125855c;
                if (tMsgList != null) {
                    TMsgList<PersonalPrivacy> tMsgList2 = tMsgList;
                    if (tMsgList2.getResult() == 1) {
                        UserFlowerDetailDialog.this.m83379R(tMsgList2.getMsg(), this.f77553a);
                    } else {
                        String errorMsg = tMsgList2.getErrorMsg();
                        if (C26117w.m106865q(errorMsg)) {
                            errorMsg = "访问失败了，稍候再试吧";
                        }
                        C6518a.m23606k(UserFlowerDetailDialog.this.f77527a, errorMsg).m23623s();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$e */
    public class C21111e implements Observer<C32518b<String>> {
        public C21111e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132375f()) {
                UserFlowerDetailDialog.this.f77540n = true;
                UserFlowerDetailDialog.this.f77530d.setVisibility(0);
            } else if (response.m132376g()) {
                UserFlowerDetailDialog.this.f77530d.setVisibility(8);
                UserFlowerDetailDialog.this.f77540n = false;
                UserFlowerDetailDialog.this.m83378Q(response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$f */
    public class C21112f implements C16823a.b {

        /* renamed from: a */
        public final /* synthetic */ Account f77556a;

        public C21112f(final Account val$account) {
            this.f77556a = val$account;
        }

        @Override // com.chaoxing.mobile.login.personalInfo.C16823a.b
        /* renamed from: a */
        public void mo37986a(ResponseResult<AttentionState> responseResult) {
            if (responseResult.getResult() == 1) {
                AttentionState data = responseResult.getData();
                UserFlowerDetailDialog.this.f77544r = data.isFollower() ? 1 : 0;
                UserFlowerDetailDialog.this.f77545s = data.isFollowed() ? 1 : 0;
                UserFlowerDetailDialog userFlowerDetailDialog = UserFlowerDetailDialog.this;
                userFlowerDetailDialog.m83391z(userFlowerDetailDialog.f77538l, this.f77556a);
                UserFlowerDetailDialog.this.f77538l = "";
            } else if (!C26117w.m106865q(UserFlowerDetailDialog.this.f77538l)) {
                UserFlowerDetailDialog.this.f77538l = "";
            }
            UserFlowerDetailDialog.this.f77546t = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$g */
    public class C21113g implements C21120c.b {
        @Override // com.chaoxing.mobile.resource.flower.C21120c.b
        /* renamed from: b */
        public void mo83395b(List<UserFlower> userFlowers) {
            UserFlowerData count = userFlowers.get(0).getCount();
            UserFlowerDetailDialog userFlowerDetailDialog = UserFlowerDetailDialog.this;
            userFlowerDetailDialog.m83371H("", count, userFlowerDetailDialog.f77533g);
            UserFlowerDetailDialog.this.m83368E(count.getMyStarCount(), count.getMySpecialsSubCount(), count.getMySpecialCount(), UserFlowerDetailDialog.this.f77533g);
        }

        public C21113g() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.b
        /* renamed from: a */
        public void mo83394a(String errorMsg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$h */
    public class C21114h extends BaseAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog$h$a */
        public class a {

            /* renamed from: a */
            public ImageView f77560a;

            /* renamed from: b */
            public TextView f77561b;

            public a() {
            }
        }

        public C21114h() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ C21114h(UserFlowerDetailDialog userFlowerDetailDialog, ViewOnClickListenerC21107a viewOnClickListenerC21107a) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return UserFlowerDetailDialog.this.f77534h.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return UserFlowerDetailDialog.this.f77534h.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate;
            a aVar;
            if (convertView == null) {
                aVar = new a();
                viewInflate = LayoutInflater.from(UserFlowerDetailDialog.this.f77527a).inflate(C8207R.layout.item_detail_flower, (ViewGroup) null);
                aVar.f77561b = (TextView) viewInflate.findViewById(C8207R.id.itemCount);
                aVar.f77560a = (ImageView) viewInflate.findViewById(C8207R.id.itemPic);
                viewInflate.setTag(aVar);
            } else {
                viewInflate = convertView;
                aVar = (a) convertView.getTag();
            }
            HashMap map = (HashMap) UserFlowerDetailDialog.this.f77534h.get(position);
            if (map != null) {
                aVar.f77560a.setImageResource(((Integer) map.get("drawable")).intValue());
                aVar.f77560a.setRotation(((Float) map.get("rotateDegree")).floatValue());
                aVar.f77561b.setText((String) map.get("value"));
            }
            return viewInflate;
        }
    }

    public UserFlowerDetailDialog(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f77535i = -1;
        this.f77537k = false;
        this.f77538l = "";
        this.f77540n = false;
        this.f77543q = new LifecycleRegistry(this);
        this.f77544r = -1;
        this.f77545s = -1;
        this.f77527a = context;
        m83344K();
    }

    /* renamed from: B */
    public final void m83365B(Account account, boolean isCurrentUser) {
        String string = isCurrentUser ? this.f77527a.getString(C8207R.string.something_xuexitong_myAction) : account.getSex() == 0 ? this.f77527a.getString(C8207R.string.something_xuexitong_herAction) : account.getSex() == 1 ? this.f77527a.getString(C8207R.string.something_xuexitong_hisAction) : this.f77527a.getString(C8207R.string.something_xuexitong_taAction);
        Intent intent = new Intent(this.f77527a, (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, SelfActionFragment.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTitle", true);
        bundle.putString("uid", account.getUid());
        bundle.putString("puid", account.getPuid());
        bundle.putString("title", string);
        intent.putExtra("extras", bundle);
        getContext().startActivity(intent);
    }

    /* renamed from: G */
    public void m83370G(String title, UserFlowerData statisData) {
        m83371H(title, statisData, null);
    }

    /* renamed from: t */
    public final boolean m83385t(String tag, boolean isCurrentUser, int sex) {
        String string = sex == 0 ? this.f77527a.getResources().getString(C8207R.string.her) : sex == 1 ? this.f77527a.getResources().getString(C8207R.string.him) : this.f77527a.getResources().getString(C8207R.string.f26862ta);
        if (tag.equals("visit")) {
            if (this.f77542p.getPv() <= 0) {
                if (isCurrentUser) {
                    C6518a.m23605j(this.f77527a, C8207R.string.tip_null_used_my).m23623s();
                    return true;
                }
                Context context = this.f77527a;
                C6518a.m23606k(context, String.format(context.getString(C8207R.string.tip_null_used_ta), string)).m23623s();
                return true;
            }
        } else if (tag.equals(f77516A)) {
            if (this.f77542p.getNote_topic_count() <= 0) {
                if (isCurrentUser) {
                    C6518a.m23605j(this.f77527a, C8207R.string.tip_null_note_my).m23623s();
                    return true;
                }
                Context context2 = this.f77527a;
                C6518a.m23606k(context2, String.format(context2.getString(C8207R.string.tip_null_note_ta), string)).m23623s();
                return true;
            }
        } else if (tag.equals("friend")) {
            if (this.f77542p.getFolowCount() <= 0) {
                if (isCurrentUser) {
                    C6518a.m23605j(this.f77527a, C8207R.string.tip_null_attent_my).m23623s();
                    return true;
                }
                Context context3 = this.f77527a;
                C6518a.m23606k(context3, String.format(context3.getString(C8207R.string.tip_null_attent_ta), string)).m23623s();
                return true;
            }
        } else if (tag.equals("subscript")) {
            if (this.f77542p.getSubCount() <= 0) {
                if (isCurrentUser) {
                    C6518a.m23605j(this.f77527a, C8207R.string.tip_null_sub_my).m23623s();
                    return true;
                }
                Context context4 = this.f77527a;
                C6518a.m23606k(context4, String.format(context4.getString(C8207R.string.tip_null_sub_ta), string)).m23623s();
                return true;
            }
        } else if (tag.equals(f77525y) && this.f77542p.getReadDuration() <= 0 && isCurrentUser) {
            C6518a.m23605j(this.f77527a, C8207R.string.tip_null_read_my).m23623s();
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public final void m83389x(RatioData[] ratios) {
        int i11 = 0;
        for (int i12 = 0; i12 < 5; i12++) {
            if (ratios[i12].getStage() <= 9) {
                while (i11 < 5) {
                    if (ratios[i11].getStage() > 9) {
                        ratios[i11].setStage(9);
                        RatioData ratioData = ratios[i11];
                        ratioData.setRatio(ratioData.getRatio_9());
                    }
                    i11++;
                }
                return;
            }
        }
        while (i11 < 5) {
            ratios[i11].setStage(9);
            RatioData ratioData2 = ratios[i11];
            ratioData2.setRatio(ratioData2.getRatio_9());
            i11++;
        }
    }

    /* renamed from: y */
    public final int m83390y(int stage) {
        return (stage > 6 || stage <= 0) ? stage == 7 ? C8207R.drawable.dialog_user_flower_second : stage == 8 ? C8207R.drawable.dialog_user_flower_third : stage == 9 ? C8207R.drawable.dialog_user_flower_forth : C8207R.drawable.dialog_user_flower_first : C8207R.drawable.dialog_user_flower_first;
    }

    /* renamed from: K */
    private void m83344K() {
        super.setContentView(C8207R.layout.dialog_flower_detail_view);
        this.f77543q.markState(Lifecycle.State.CREATED);
        this.f77534h = new ArrayList();
        this.f77528b = (ListView) findViewById(C8207R.id.lvDetail);
        this.f77530d = findViewById(C8207R.id.viewLoading);
        this.f77531e = (TextView) findViewById(C8207R.id.tvUserName);
        C21114h c21114h = new C21114h(this, null);
        this.f77529c = c21114h;
        this.f77528b.setAdapter((ListAdapter) c21114h);
        this.f77536j = C24207u.m98746M(this.f77527a);
        this.f77539m = C21121d.m83436d();
        StatisUserDataView statisUserDataView = (StatisUserDataView) findViewById(C8207R.id.statisView);
        this.f77532f = statisUserDataView;
        statisUserDataView.setCanCLick(false);
        m83386u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m83346U() {
        Intent intent = new Intent(this.f77527a, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(f77522v);
        webViewerParams.setTitle("说明");
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        getContext().startActivity(intent);
    }

    /* renamed from: A */
    public final void m83364A(Account account) {
        Intent intent = new Intent(this.f77527a, (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, MyAndOthersSubjectListFragment.class);
        Bundle bundle = new Bundle();
        bundle.putString("hisUid", account.getUid());
        bundle.putString("userPuid", account.getPuid());
        String str = "";
        if (!m83374L(account)) {
            if (account.getSex() == 0) {
                str = "她";
            } else if (account.getSex() == 1) {
                str = "他";
            }
            bundle.putInt("subjectCount", this.f77541o);
        }
        bundle.putString("titleNamed", str);
        intent.putExtra("extras", bundle);
        getContext().startActivity(intent);
    }

    /* renamed from: C */
    public final void m83366C(Account account, boolean isCurrentUser) {
        if (isCurrentUser) {
            Intent intent = new Intent(this.f77527a, (Class<?>) ResourceActivity.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("isShowBackBtn", true);
            intent.putExtra("args", bundle);
            getContext().startActivity(intent);
            return;
        }
        Intent intent2 = new Intent(this.f77527a, (Class<?>) FragmentContainerActivity.class);
        intent2.putExtra(FragmentContainerActivity.f26332b, HisSubscripeDataFragment.class);
        Bundle bundle2 = new Bundle();
        bundle2.putString("uid", account.getUid());
        bundle2.putString("puid", account.getPuid());
        bundle2.putString("name", account.getName());
        bundle2.putString("commonTitle", this.f77527a.getString(C8207R.string.common_show_title));
        intent2.putExtra("extras", bundle2);
        getContext().startActivity(intent2);
    }

    /* renamed from: D */
    public final int m83367D(int data) {
        if (data < 0) {
            return 0;
        }
        return data;
    }

    /* renamed from: E */
    public final void m83368E(float starCount, long mySubjectSubscriCount, int mySubjectCount, final Account account) {
        this.f77541o = mySubjectCount;
        ((TextView) findViewById(C8207R.id.ivInfo)).setOnClickListener(new ViewOnClickListenerC21107a());
        View viewFindViewById = findViewById(C8207R.id.llCount);
        viewFindViewById.setVisibility(8);
        if (mySubjectCount > 0 || mySubjectSubscriCount > 0) {
            viewFindViewById.setVisibility(0);
            RatingBar ratingBar = (RatingBar) findViewById(C8207R.id.rbStarView);
            m83381T(ratingBar);
            TextView textView = (TextView) findViewById(C8207R.id.tvSubjectCount);
            TextView textView2 = (TextView) findViewById(C8207R.id.tvSubjectSubscriCount);
            ratingBar.setVisibility(8);
            if (starCount > 0.0f) {
                ratingBar.setVisibility(0);
                ratingBar.setStepSize(0.1f);
                int i11 = (int) starCount;
                if (i11 < starCount) {
                    i11++;
                }
                ratingBar.setNumStars(i11);
                ratingBar.setRating(starCount);
            }
            textView.setText(String.format(this.f77527a.getString(C8207R.string.persioninfo_userflower_SubjectCreated), Integer.valueOf(mySubjectCount)));
            textView2.setText(this.f77527a.getString(C8207R.string.persioninfo_userflower_Subscribersed) + mySubjectSubscriCount);
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC21108b(account));
        }
    }

    /* renamed from: F */
    public final void m83369F(final Account account) {
        this.f77528b.setOnItemClickListener(new C21109c(account));
    }

    /* renamed from: H */
    public void m83371H(String title, UserFlowerData flowerdata, Account user) {
        String str;
        if (flowerdata == null) {
            return;
        }
        this.f77542p = flowerdata;
        this.f77534h.clear();
        if (!C26117w.m106865q(user.getName())) {
            this.f77531e.setText(user.getName());
        }
        RatioData[] ratioDataArrM83443h = this.f77539m.m83443h(getContext(), flowerdata);
        m83389x(ratioDataArrM83443h);
        HashMap<String, Object> map = new HashMap<>();
        map.put("drawable", Integer.valueOf(m83390y(ratioDataArrM83443h[0].getStage())));
        map.put("tag", "visit");
        map.put("value", this.f77527a.getString(C8207R.string.persioninfo_userflower_use) + " " + m83367D(flowerdata.getPv()));
        map.put("rotateDegree", Float.valueOf(0.0f));
        this.f77534h.add(map);
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("drawable", Integer.valueOf(m83390y(ratioDataArrM83443h[1].getStage())));
        map2.put("tag", f77516A);
        map2.put("value", this.f77527a.getString(C8207R.string.persioninfo_userflower_Notes) + " " + m83367D(flowerdata.getNote_topic_count()));
        map2.put("rotateDegree", Float.valueOf(72.0f));
        this.f77534h.add(map2);
        HashMap<String, Object> map3 = new HashMap<>();
        map3.put("drawable", Integer.valueOf(m83390y(ratioDataArrM83443h[2].getStage())));
        map3.put("tag", "friend");
        map3.put("value", this.f77527a.getString(C8207R.string.persioninfo_userflower_Friends) + " " + m83367D(flowerdata.getFolowCount()));
        map3.put("rotateDegree", Float.valueOf(144.0f));
        this.f77534h.add(map3);
        HashMap<String, Object> map4 = new HashMap<>();
        map4.put("drawable", Integer.valueOf(m83390y(ratioDataArrM83443h[3].getStage())));
        map4.put("tag", "subscript");
        map4.put("value", this.f77527a.getString(C8207R.string.persioninfo_userflower_Subscribers) + " " + m83367D(flowerdata.getSubCount()));
        map4.put("rotateDegree", Float.valueOf(216.0f));
        this.f77534h.add(map4);
        HashMap<String, Object> map5 = new HashMap<>();
        map5.put("drawable", Integer.valueOf(m83390y(ratioDataArrM83443h[4].getStage())));
        map5.put("tag", f77525y);
        int readDuration = flowerdata.getReadDuration() / 60;
        int readDuration2 = flowerdata.getReadDuration() % 60;
        if (flowerdata.getReadDuration() <= 0) {
            str = "0";
        } else if (readDuration < 1) {
            str = readDuration2 + " " + this.f77527a.getString(C8207R.string.persioninfo_userflower_min);
        } else {
            str = readDuration + " " + this.f77527a.getString(C8207R.string.persioninfo_userflower_hour) + " ";
            if (readDuration2 > 0) {
                str = str + readDuration2 + " " + this.f77527a.getString(C8207R.string.persioninfo_userflower_min);
            }
        }
        map5.put("value", this.f77527a.getString(C8207R.string.persioninfo_userflower_Reading) + " " + str);
        map5.put("rotateDegree", Float.valueOf(288.0f));
        this.f77534h.add(map5);
        this.f77529c.notifyDataSetChanged();
        this.f77532f.setFlowerViewData(flowerdata);
        if (C26117w.m106865q(user.getUid()) && C26117w.m106865q(user.getPuid())) {
            return;
        }
        m83369F(user);
    }

    /* renamed from: M */
    public final void m83375M(final Account account) {
        if (this.f77546t) {
            return;
        }
        this.f77546t = true;
        new C16823a().m65151a(this, account, new C21112f(account));
    }

    /* renamed from: O */
    public final void m83376O(final Account user) {
        ((InterfaceC21118a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC21118a.class)).m83424e(user.getUid(), user.getPuid(), "32").observe(this, new C21110d(user));
    }

    /* renamed from: P */
    public final void m83377P(String uid, String puid) {
        ((InterfaceC21118a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC21118a.class)).m83420a(uid, puid).observe(this, new C21111e());
    }

    /* renamed from: S */
    public final void m83380S() {
        Intent intent = new Intent(this.f77527a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", C21883s.m87290v4());
        intent.putExtra("useClientTool", 1);
        intent.putExtra("title", " ");
        getContext().startActivity(intent);
    }

    /* renamed from: T */
    public final void m83381T(RatingBar starView) {
        int height = NBSBitmapFactoryInstrumentation.decodeResource(this.f77527a.getResources(), C25727R.drawable.star_solid).getHeight();
        if (height != 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) starView.getLayoutParams();
            layoutParams.height = height;
            starView.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: V */
    public final void m83382V(Account account) {
        Bundle bundle = new Bundle();
        if (!C26117w.m106865q(account.getUid())) {
            bundle.putString("fuid", account.getUid());
        }
        String puid = account.getPuid();
        if (TextUtils.isEmpty(puid)) {
            return;
        }
        bundle.putString("puid", puid);
        bundle.putInt("gender", account.getSex());
        bundle.putString("aboutUserName", this.f77536j.m98813Z(puid, account.getName()));
        bundle.putString("tag", f77516A);
        C8107h.m31047b(this.f77527a, FlowerDynamicListFragment.class, bundle, true);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f77543q;
    }

    /* renamed from: s */
    public final boolean m83384s() {
        AboutOtherConfig aboutOtherConfig;
        return m83374L(this.f77533g) || (aboutOtherConfig = this.f77547u) == null || aboutOtherConfig.getShowSpecialList() != 0;
    }

    @Override // android.app.Dialog
    public void show() {
        List<HashMap<String, Object>> list = this.f77534h;
        if (list != null && !list.isEmpty()) {
            super.show();
        }
        this.f77543q.markState(Lifecycle.State.RESUMED);
    }

    /* renamed from: v */
    public final String m83387v(Exception e11, String errorMsg) {
        return e11 != null ? C26119y.m106895L(this.f77527a, e11) : errorMsg;
    }

    /* renamed from: w */
    public final int m83388w() {
        int i11 = this.f77544r;
        if (i11 == 1 && this.f77545s == 1) {
            return 1;
        }
        return (i11 == -1 && this.f77545s == -1) ? -1 : 0;
    }

    /* renamed from: N */
    private void m83345N() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        Account account = this.f77533g;
        if (account != null && !C33960f.m137127c(account.getPuid())) {
            C21120c.m83426a().m83430e(this.f77527a, accountM97969F.getPuid(), this.f77533g.getPuid(), new C21113g());
        }
    }

    /* renamed from: I */
    public void m83372I(String title, UserFlowerData statisData, Account user) {
        if (!m83374L(user)) {
            m83375M(user);
        }
        this.f77533g = user;
        m83345N();
        m83371H(title, statisData, user);
        m83368E(statisData.getMyStarCount(), statisData.getMySpecialsSubCount(), statisData.getMySpecialCount(), user);
    }

    /* renamed from: J */
    public void m83373J(String title, UserFlowerData statisData, Account user, int friendStatus) {
        if (!m83374L(user)) {
            m83375M(user);
        }
        this.f77533g = user;
        m83345N();
        m83371H(title, statisData, user);
        m83368E(statisData.getMyStarCount(), statisData.getMySpecialsSubCount(), statisData.getMySpecialCount(), user);
    }

    /* renamed from: L */
    public final boolean m83374L(Account account) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (account != null) {
            if (Objects.equals(account.getUid(), accountM97969F.getUid()) || Objects.equals(account.getPuid(), accountM97969F.getPuid())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: Q */
    public final void m83378Q(String jsonStr) {
        if (C26117w.m106865q(jsonStr)) {
            Context context = this.f77527a;
            C6518a.m23606k(context, context.getString(C25727R.string.exception_data_get_error)).m23623s();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if (jSONObject.optInt("result") == 1) {
                if (jSONObject.optJSONObject("data").optInt("isExists") == 1) {
                    Account account = this.f77533g;
                    m83366C(account, m83374L(account));
                    return;
                } else {
                    C6518a.m23606k(this.f77527a, "此人没有可分享的文件噢").m23623s();
                    return;
                }
            }
            String strOptString = jSONObject.optString("errorMsg");
            if (C26117w.m106865q(strOptString)) {
                strOptString = this.f77527a.getString(C25727R.string.exception_data_get_error);
            }
            C6518a.m23606k(this.f77527a, strOptString).m23623s();
        } catch (Exception e11) {
            Context context2 = this.f77527a;
            C6518a.m23606k(context2, m83387v(e11, context2.getString(C25727R.string.exception_data_get_error))).m23623s();
        }
    }

    /* renamed from: R */
    public final void m83379R(List<PersonalPrivacy> privacyList, Account user) {
        for (PersonalPrivacy personalPrivacy : privacyList) {
            if (personalPrivacy.getCode() == 32) {
                if (personalPrivacy.getStatus() == 1) {
                    m83365B(user, m83374L(user));
                } else {
                    C6518a.m23606k(this.f77527a, "对方暂未开放哦").m23623s();
                }
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.f77543q.markState(Lifecycle.State.DESTROYED);
        this.f77546t = false;
        this.f77538l = "";
    }

    /* renamed from: r */
    public final boolean m83383r(String tag, boolean isCurrentUser) {
        AboutOtherConfig aboutOtherConfig;
        if (C33960f.m137127c(tag)) {
            return false;
        }
        if (tag.equals("friend")) {
            if (!isCurrentUser && (aboutOtherConfig = this.f77547u) != null && aboutOtherConfig.getShowFollowers() == 0) {
                return false;
            }
            return true;
        }
        if (tag.equals("subscript")) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public final void m83386u() {
        PromotionData promotionDataM31637a = C8251b.m31637a(getContext());
        if (promotionDataM31637a != null) {
            this.f77547u = promotionDataM31637a.getAboutOthersConfig();
        }
    }

    /* renamed from: z */
    public final void m83391z(String tag, Account user) {
        boolean zM83374L = m83374L(user);
        this.f77535i = m83388w();
        if (m83383r(tag, zM83374L) && !m83385t(tag, zM83374L, user.getSex())) {
            if (tag.equals("visit")) {
                if (zM83374L) {
                    m83365B(user, zM83374L);
                    return;
                }
                return;
            }
            if (tag.equals("subscript")) {
                if (!zM83374L) {
                    if (this.f77535i == -1) {
                        this.f77538l = tag;
                        m83375M(user);
                    }
                    if (this.f77535i == 0) {
                        C6518a.m23606k(this.f77527a, "相互关注才可以看哦").m23623s();
                        return;
                    } else {
                        if (!this.f77540n) {
                            m83377P(user.getUid(), user.getPuid());
                            return;
                        }
                        return;
                    }
                }
                m83366C(user, zM83374L);
                return;
            }
            if (tag.equals(f77516A)) {
                m83382V(user);
                return;
            }
            if (tag.equals("friend")) {
                Intent intent = new Intent(this.f77527a, (Class<?>) MyFollowToFollowMeActivity.class);
                intent.putExtra("isCurrentUser", zM83374L);
                intent.putExtra("user", user);
                getContext().startActivity(intent);
                return;
            }
            if (tag.equals(f77525y) && zM83374L) {
                m83380S();
            }
        }
    }

    public UserFlowerDetailDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f77535i = -1;
        this.f77537k = false;
        this.f77538l = "";
        this.f77540n = false;
        this.f77543q = new LifecycleRegistry(this);
        this.f77544r = -1;
        this.f77545s = -1;
        this.f77527a = context;
        m83344K();
    }
}
