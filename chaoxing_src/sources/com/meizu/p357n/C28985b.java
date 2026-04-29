package com.meizu.p357n;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.MPushMessage;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p345h.C28945d;
import com.meizu.p347i.AbstractC28947a;
import com.meizu.p355m.C28975d;
import com.meizu.p364q0.C29010b;
import com.meizu.p364q0.C29012d;
import com.meizu.p373z.InterfaceC29057c;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.n.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28985b extends AbstractC28947a<MessageV3> {

    /* renamed from: d */
    private Context f109069d;

    /* renamed from: b */
    private Intent m116017b(Context context, MessageV3 messageV3) {
        Intent intent;
        String uriPackageName = messageV3.getUriPackageName();
        if (TextUtils.isEmpty(uriPackageName)) {
            uriPackageName = messageV3.getUploadDataPackageName();
        }
        DebugLogger.m115485i("AbstractMessageHandler", "openClassName is " + uriPackageName);
        if (messageV3.getClickType() == 0) {
            intent = context.getPackageManager().getLaunchIntentForPackage(uriPackageName);
            if (intent != null && messageV3.getParamsMap() != null) {
                for (Map.Entry<String, String> entry : messageV3.getParamsMap().entrySet()) {
                    DebugLogger.m115485i("AbstractMessageHandler", " launcher activity key " + entry.getKey() + " value " + entry.getValue());
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        intent.putExtra(entry.getKey(), entry.getValue());
                    }
                }
            }
        } else if (1 == messageV3.getClickType()) {
            intent = new Intent();
            if (messageV3.getParamsMap() != null) {
                for (Map.Entry<String, String> entry2 : messageV3.getParamsMap().entrySet()) {
                    DebugLogger.m115485i("AbstractMessageHandler", " key " + entry2.getKey() + " value " + entry2.getValue());
                    if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                        intent.putExtra(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            intent.setClassName(uriPackageName, messageV3.getActivity());
            DebugLogger.m115485i("AbstractMessageHandler", intent.toUri(1));
        } else if (2 == messageV3.getClickType()) {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(messageV3.getWebUrl()));
            String uriPackageName2 = messageV3.getUriPackageName();
            if (!TextUtils.isEmpty(uriPackageName2)) {
                intent2.setPackage(uriPackageName2);
                DebugLogger.m115485i("AbstractMessageHandler", "set uri package " + uriPackageName2);
            }
            intent = intent2;
        } else {
            if (3 == messageV3.getClickType()) {
                DebugLogger.m115485i("AbstractMessageHandler", "CLICK_TYPE_SELF_DEFINE_ACTION");
            }
            intent = null;
        }
        if (intent != null) {
            intent.putExtra(PushConstants.MZ_PUSH_PLATFORM_EXTRA, C28975d.m115944a().m115958d(messageV3.getTaskId()).m115955a().m115949f());
        }
        return intent;
    }

    /* renamed from: d, reason: avoid collision after fix types in other method */
    private void d2(MessageV3 messageV3) {
        C29010b.m116109a(m115777c(), messageV3.getPackageName(), 0);
        Intent intentM116017b = m116017b(m115777c(), messageV3);
        if (intentM116017b != null) {
            intentM116017b.addFlags(268435456);
            try {
                m115777c().startActivity(intentM116017b);
            } catch (Exception e11) {
                DebugLogger.m115483e("AbstractMessageHandler", "Click message StartActivity error " + e11.getMessage());
            }
        }
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 64;
    }

    /* renamed from: m */
    private MessageV3 m116019m(Intent intent) {
        MPushMessage mPushMessage;
        String strM115787g;
        String strM115780d;
        String taskId;
        try {
            try {
                MessageV3 messageV3 = (MessageV3) intent.getParcelableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
                if (messageV3 != null) {
                    return messageV3;
                }
            } catch (Exception unused) {
                DebugLogger.m115483e("AbstractMessageHandler", "cannot get messageV3");
            }
            return MessageV3.parse(strM115787g, strM115780d, taskId, mPushMessage);
        } finally {
            DebugLogger.m115483e("AbstractMessageHandler", "parse MessageV2 to MessageV3");
            mPushMessage = (MPushMessage) intent.getSerializableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            MessageV3.parse(m115787g(intent), m115780d(intent), mPushMessage.getTaskId(), mPushMessage);
        }
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115768a(MessageV3 messageV3, InterfaceC29057c interfaceC29057c) {
        if (messageV3 == null) {
            return;
        }
        d2(messageV3);
        if (!TextUtils.isEmpty(messageV3.getTitle()) && !TextUtils.isEmpty(messageV3.getContent()) && m115772b() != null) {
            m115772b().mo115410a(m115777c(), MzPushMessage.fromMessageV3(messageV3));
        }
        m115766a(messageV3);
        m115765a(this.f109069d, messageV3);
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    public boolean mo115750b(Intent intent) {
        DebugLogger.m115485i("AbstractMessageHandler", "start NotificationClickMessageHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PRIVATE.equals(m115784e(intent));
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageV3 mo115786f(Intent intent) {
        DebugLogger.m115483e("AbstractMessageHandler", "parse message V3");
        String stringExtra = intent.getStringExtra(PushConstants.MZ_MESSAGE_VALUE);
        return !TextUtils.isEmpty(stringExtra) ? m116018c(stringExtra) : m116019m(intent);
    }

    public C28985b(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
        this.f109069d = context;
    }

    /* renamed from: c */
    private MessageV3 m116018c(String str) {
        return C28945d.m115751a(str);
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo115771a(MessageV3 messageV3, String str) {
        return messageV3 != null && m115770a(messageV3, str);
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo115781d(MessageV3 messageV3) {
        String deviceId;
        Context contextM115777c = m115777c();
        String uploadDataPackageName = messageV3.getUploadDataPackageName();
        if (TextUtils.isEmpty(messageV3.getDeviceId())) {
            deviceId = m115780d((Intent) null);
        } else {
            deviceId = messageV3.getDeviceId();
        }
        C29012d.m116161c(contextM115777c, uploadDataPackageName, deviceId, messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
    }
}
