package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import android.os.Handler;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.rtm.ErrorInfo;
import io.agora.rtm.ResultCallback;
import io.agora.rtm.RtmChannelMember;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_ONLINELESSON_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23097e extends AbstractC22898a {

    /* renamed from: k */
    public LessonOnlineManager f85226k;

    /* renamed from: l */
    public Handler f85227l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.e$a */
    public class a implements ResultCallback<List<RtmChannelMember>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.e$a$a, reason: collision with other inner class name */
        public class RunnableC42163a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONObject val$jobject;

            public RunnableC42163a(final JSONObject val$jobject) {
                this.val$jobject = val$jobject;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23097e.this.m91916q(this.val$jobject.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<RtmChannelMember> rtmChannelMembers) {
            if (rtmChannelMembers == null || rtmChannelMembers.isEmpty()) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (RtmChannelMember rtmChannelMember : rtmChannelMembers) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("peerId", rtmChannelMember.getUserId());
                    jSONObject2.put("isOnline", true);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                jSONArray.put(jSONObject2);
            }
            try {
                jSONObject.put("OnlineStatus", jSONArray.toString());
                C23097e.this.f85227l.post(new RunnableC42163a(jSONObject));
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        this.f85226k.m42100h7(new a());
    }

    public C23097e(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85226k = LessonOnlineManager.m41732W3(activity);
        this.f85227l = new Handler();
    }
}
