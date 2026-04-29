package com.chaoxing.mobile.main;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12267f;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16737x1;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.voicelive.C16729l;
import com.chaoxing.mobile.live.voicelive.VoiceParams;
import com.chaoxing.mobile.main.Model.LastLive;
import com.chaoxing.mobile.main.p235ui.C17121i;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LastLiveHelper implements LifecycleOwner {

    /* renamed from: a */
    public Activity f60033a;

    /* renamed from: b */
    public LifecycleRegistry f60034b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.LastLiveHelper$a */
    public class C16875a implements Observer<C32518b<String>> {

        /* renamed from: c */
        public static final /* synthetic */ boolean f60035c = false;

        /* renamed from: a */
        public final /* synthetic */ boolean f60036a;

        public C16875a(final boolean val$showDialog) {
            this.f60036a = val$showDialog;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            try {
                JSONObject jSONObject = new JSONObject(stringApiResponse.f125855c);
                if (jSONObject.optInt("result") != 1) {
                    C12267f.m47335l().m47360t(LastLiveHelper.this.f60033a);
                    return;
                }
                VoiceParams voiceParams = (VoiceParams) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), VoiceParams.class);
                if (voiceParams == null || voiceParams.getHasUnfinishedClassroomLive() != 1 || voiceParams.getFunConfigs() == null) {
                    return;
                }
                if (this.f60036a) {
                    LastLiveHelper.this.m65380j(voiceParams);
                } else {
                    LastLiveHelper lastLiveHelper = LastLiveHelper.this;
                    lastLiveHelper.m65376f(lastLiveHelper.f60033a, voiceParams);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.LastLiveHelper$b */
    public class DialogInterfaceOnClickListenerC16876b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC16876b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            LastLiveHelper.this.m65375e(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.LastLiveHelper$c */
    public class DialogInterfaceOnClickListenerC16877c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ VoiceParams f60039a;

        public DialogInterfaceOnClickListenerC16877c(final VoiceParams val$iClassLive) {
            this.f60039a = val$iClassLive;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C12267f.m47335l().m47360t(LastLiveHelper.this.f60033a);
            if (this.f60039a.getFunConfigs() != null) {
                C12267f.m47335l().m47338A(LastLiveHelper.this.f60033a, this.f60039a.getFunConfigs().getIclassuid());
                C12267f.m47335l().m47341D("");
                LastLiveHelper.this.m65378h(this.f60039a.getFunConfigs().getSynClassroomId());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.LastLiveHelper$d */
    public class C16878d implements Observer<LastLive> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.LastLiveHelper$d$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ LiveParams f60042a;

            public a(final LiveParams val$liveParams) {
                this.f60042a = val$liveParams;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                new C16737x1(LastLiveHelper.this.f60033a, this.f60042a).m64917e(0, null);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.LastLiveHelper$d$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ LastLive f60044a;

            /* renamed from: b */
            public final /* synthetic */ LiveParams f60045b;

            public b(final LastLive val$data, final LiveParams val$liveParams) {
                this.f60044a = val$data;
                this.f60045b = val$liveParams;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                String liveTitle;
                dialog.dismiss();
                Activity activity = LastLiveHelper.this.f60033a;
                String liveParamsStr = this.f60044a.getLiveParamsStr();
                if (TextUtils.isEmpty(this.f60045b.getLiveTitle())) {
                    liveTitle = this.f60045b.getViewerName();
                } else {
                    liveTitle = this.f60045b.getLiveTitle();
                }
                C16651j3.m64722p(activity, liveParamsStr, liveTitle);
            }
        }

        public C16878d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LastLive data) {
            LiveParams liveParams;
            if (data == null || data.getResult() != 1 || (liveParams = data.getLiveParams()) == null || C26117w.m106865q(liveParams.getStreamName()) || liveParams.getIsYunShi() == 1) {
                return;
            }
            CustomerDialog customerDialogM24864I = new CustomerDialog(LastLiveHelper.this.f60033a).m24858C("你有未完成的直播，需要继续嘛？").m24869N(C7649b.f24733I, new b(data, liveParams)).m24864I(EditorForHtmlFragment.f41743O1, new a(liveParams));
            customerDialogM24864I.setCancelable(false);
            customerDialogM24864I.show();
        }
    }

    /* renamed from: f */
    public void m65376f(Context context, VoiceParams params) throws InterruptedException {
        if (params != null) {
            if (params.getFunConfigs() != null && params.getFunConfigs().getFunTag() == 1) {
                C12267f.m47335l().m47341D(params.getFunConfigs().getIclassuid());
                C12267f.m47335l().m47340C(context, C12267f.m47336o(params.getFunConfig()));
            }
            C16729l.m64894i(context).m64903r(params);
        }
    }

    /* renamed from: g */
    public void m65377g() {
        this.f60034b.markState(Lifecycle.State.DESTROYED);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f60034b;
    }

    /* renamed from: j */
    public final void m65380j(VoiceParams iClassLive) {
        CustomerDialog customerDialog = new CustomerDialog(this.f60033a);
        customerDialog.m24858C("你有未结束的同步课堂，是否继续？");
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC16876b());
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC16877c(iClassLive));
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    public LastLiveHelper(Activity activity) {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f60034b = lifecycleRegistry;
        this.f60033a = activity;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
    }

    /* renamed from: d */
    public final void m65374d() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        C17121i.m66350d().m66351a().observe(this, new C16878d());
    }

    /* renamed from: e */
    public final void m65375e(boolean showDialog) {
        C17121i.m66350d().m66352b().observe(this, new C16875a(showDialog));
    }

    /* renamed from: h */
    public void m65378h(String synClassroomId) {
        C17121i.m66350d().m66354e(this, synClassroomId);
    }

    /* renamed from: i */
    public void m65379i() {
        if (C12267f.m47335l().m47366z(this.f60033a)) {
            m65375e(true);
        }
    }
}
