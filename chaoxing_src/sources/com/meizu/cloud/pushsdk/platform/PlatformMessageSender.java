package com.meizu.cloud.pushsdk.platform;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.C28904a;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p331a.C28869a;
import com.meizu.p355m.C28975d;
import com.meizu.p364q0.C29012d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PlatformMessageSender {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.cloud.pushsdk.platform.PlatformMessageSender$a */
    public class C28898a implements InterfaceC28903f {

        /* renamed from: a */
        final /* synthetic */ PushSwitchStatus f108750a;

        public C28898a(PushSwitchStatus pushSwitchStatus) {
            this.f108750a = pushSwitchStatus;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: a */
        public String mo115517a() {
            return C28904a.m115522a(this.f108750a);
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: b */
        public String mo115518b() {
            return PushConstants.EXTRA_APP_PUSH_SWITCH_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: c */
        public String mo115519c() {
            return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PUSH_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: d */
        public BasicPushStatus mo115520d() {
            return this.f108750a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.cloud.pushsdk.platform.PlatformMessageSender$b */
    public class C28899b implements InterfaceC28903f {

        /* renamed from: a */
        final /* synthetic */ RegisterStatus f108751a;

        public C28899b(RegisterStatus registerStatus) {
            this.f108751a = registerStatus;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: a */
        public String mo115517a() {
            return C28904a.m115523a(this.f108751a);
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: b */
        public String mo115518b() {
            return PushConstants.EXTRA_APP_PUSH_REGISTER_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: c */
        public String mo115519c() {
            return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_REGISTER_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: d */
        public BasicPushStatus mo115520d() {
            return this.f108751a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.cloud.pushsdk.platform.PlatformMessageSender$c */
    public class C28900c implements InterfaceC28903f {

        /* renamed from: a */
        final /* synthetic */ UnRegisterStatus f108752a;

        public C28900c(UnRegisterStatus unRegisterStatus) {
            this.f108752a = unRegisterStatus;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: a */
        public String mo115517a() {
            return C28904a.m115526a(this.f108752a);
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: b */
        public String mo115518b() {
            return PushConstants.EXTRA_APP_PUSH_UNREGISTER_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: c */
        public String mo115519c() {
            return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_UNREGISTER_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: d */
        public BasicPushStatus mo115520d() {
            return this.f108752a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.cloud.pushsdk.platform.PlatformMessageSender$d */
    public class C28901d implements InterfaceC28903f {

        /* renamed from: a */
        final /* synthetic */ SubTagsStatus f108753a;

        public C28901d(SubTagsStatus subTagsStatus) {
            this.f108753a = subTagsStatus;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: a */
        public String mo115517a() {
            return C28904a.m115525a(this.f108753a);
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: b */
        public String mo115518b() {
            return PushConstants.EXTRA_APP_PUSH_SUBTAGS_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: c */
        public String mo115519c() {
            return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_SUBTAGS_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: d */
        public BasicPushStatus mo115520d() {
            return this.f108753a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.cloud.pushsdk.platform.PlatformMessageSender$e */
    public class C28902e implements InterfaceC28903f {

        /* renamed from: a */
        final /* synthetic */ SubAliasStatus f108754a;

        public C28902e(SubAliasStatus subAliasStatus) {
            this.f108754a = subAliasStatus;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: a */
        public String mo115517a() {
            return C28904a.m115524a(this.f108754a);
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: b */
        public String mo115518b() {
            return PushConstants.EXTRA_APP_PUSH_SUBALIAS_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: c */
        public String mo115519c() {
            return PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_SUBALIAS_STATUS;
        }

        @Override // com.meizu.cloud.pushsdk.platform.PlatformMessageSender.InterfaceC28903f
        /* renamed from: d */
        public BasicPushStatus mo115520d() {
            return this.f108754a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.cloud.pushsdk.platform.PlatformMessageSender$f */
    public interface InterfaceC28903f {
        /* renamed from: a */
        String mo115517a();

        /* renamed from: b */
        String mo115518b();

        /* renamed from: c */
        String mo115519c();

        /* renamed from: d */
        BasicPushStatus mo115520d();
    }

    /* renamed from: a */
    private static void m115511a(Context context, String str, InterfaceC28903f interfaceC28903f) {
        Intent intent = new Intent();
        intent.addCategory(str);
        intent.setPackage(str);
        intent.putExtra("method", interfaceC28903f.mo115519c());
        if (MinSdkChecker.isSupportTransmitMessageValue(context, str)) {
            intent.putExtra(PushConstants.MZ_MESSAGE_VALUE, interfaceC28903f.mo115517a());
        } else {
            intent.putExtra(interfaceC28903f.mo115518b(), interfaceC28903f.mo115520d());
        }
        MzSystemUtils.sendMessageFromBroadcast(context, intent, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, str);
        C28869a.m115398a(context);
    }

    /* renamed from: a */
    public static void m115512a(Context context, String str, PushSwitchStatus pushSwitchStatus) {
        m115511a(context, str, new C28898a(pushSwitchStatus));
    }

    public static void showQuickNotification(Context context, String str, String str2) {
        C28975d c28975dM116146a = C29012d.m116146a(str2);
        Intent intent = new Intent();
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID, c28975dM116146a.m115947d());
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_TASK_ID, c28975dM116146a.m115948e());
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_TASK_TIMES_TAMP, c28975dM116146a.m115946c());
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SERVICE_DEFAULT_PACKAGE_NAME, context.getPackageName());
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, str);
        intent.putExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY, c28975dM116146a.m115945b());
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW_V3);
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.setClassName(context.getPackageName(), "com.meizu.cloud.pushsdk.NotificationService");
        intent.putExtra("command_type", "reflect_receiver");
        try {
            DebugLogger.m115483e("PlatformMessageSender", "start notification service to show notification");
            context.startService(intent);
        } catch (Exception e11) {
            DebugLogger.m115483e("PlatformMessageSender", "showNotification error " + e11.getMessage());
        }
    }

    /* renamed from: a */
    public static void m115513a(Context context, String str, RegisterStatus registerStatus) {
        m115511a(context, str, new C28899b(registerStatus));
    }

    public static void launchStartActivity(Context context, String str, String str2, String str3) {
        C28975d c28975dM116146a = C29012d.m116146a(str3);
        MessageV3 messageV3 = MessageV3.parse(str, str, c28975dM116146a.m115946c(), c28975dM116146a.m115945b(), c28975dM116146a.m115948e(), c28975dM116146a.m115947d(), str2);
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PRIVATE);
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
            intent.setClassName(str, "com.meizu.cloud.pushsdk.NotificationService");
        }
        intent.putExtra("command_type", "reflect_receiver");
        DebugLogger.m115485i("PlatformMessageSender", "start notification service " + messageV3);
        try {
            context.startService(intent);
        } catch (Exception e11) {
            DebugLogger.m115483e("PlatformMessageSender", "launchStartActivity error " + e11.getMessage());
        }
    }

    /* renamed from: a */
    public static void m115514a(Context context, String str, SubAliasStatus subAliasStatus) {
        m115511a(context, str, new C28902e(subAliasStatus));
    }

    /* renamed from: a */
    public static void m115515a(Context context, String str, SubTagsStatus subTagsStatus) {
        m115511a(context, str, new C28901d(subTagsStatus));
    }

    /* renamed from: a */
    public static void m115516a(Context context, String str, UnRegisterStatus unRegisterStatus) {
        m115511a(context, str, new C28900c(unRegisterStatus));
    }
}
