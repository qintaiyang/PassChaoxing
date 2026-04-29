package com.meizu.p357n;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.p338d0.C28916b;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p347i.AbstractC28947a;
import com.meizu.p355m.C28974c;
import com.meizu.p364q0.C29012d;
import com.meizu.p373z.InterfaceC29057c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.n.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28988e extends AbstractC28947a<C28974c> {
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 32768;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115781d(C28974c c28974c) {
        int iM115941c = c28974c.m115941c();
        if (iM115941c == -2) {
            DebugLogger.m115483e("AbstractMessageHandler", "notification STATE_NOTIFICATION_SHOW_ACCESS_DENY");
            C29012d.m116160b(m115777c(), c28974c.m115936a().getUploadDataPackageName(), c28974c.m115936a().getDeviceId(), c28974c.m115936a().getTaskId(), c28974c.m115936a().getSeqId(), c28974c.m115936a().getPushTimestamp(), c28974c.m115936a().getDelayedReportMillis());
            return;
        }
        if (iM115941c == -1) {
            DebugLogger.m115483e("AbstractMessageHandler", "notification STATE_NOTIFICATION_SHOW_INBOX");
            C29012d.m116166e(m115777c(), c28974c.m115936a().getUploadDataPackageName(), c28974c.m115936a().getDeviceId(), c28974c.m115936a().getTaskId(), c28974c.m115936a().getSeqId(), c28974c.m115936a().getPushTimestamp(), c28974c.m115936a().getDelayedReportMillis());
        } else if (iM115941c == 0) {
            DebugLogger.m115483e("AbstractMessageHandler", "notification STATE_NOTIFICATION_SHOW_NORMAL");
            C29012d.m116162c(m115777c(), c28974c.m115936a().getUploadDataPackageName(), c28974c.m115936a().getDeviceId(), c28974c.m115936a().getTaskId(), c28974c.m115936a().getSeqId(), c28974c.m115936a().getPushTimestamp(), c28974c.m115936a().getDelayedReportMillis());
        } else {
            if (iM115941c != 1) {
                return;
            }
            DebugLogger.m115483e("AbstractMessageHandler", "notification STATE_NOTIFICATION_SHOW_FLOAT");
            C29012d.m116153a(m115777c(), c28974c.m115936a().getUploadDataPackageName(), c28974c.m115936a().getDeviceId(), c28974c.m115936a().getTaskId(), c28974c.m115936a().getSeqId(), c28974c.m115936a().getPushTimestamp(), c28974c.m115936a().getDelayedReportMillis());
        }
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    public boolean mo115750b(Intent intent) {
        DebugLogger.m115485i("AbstractMessageHandler", "start NotificationStateMessageHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && "notification_state".equals(m115784e(intent));
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C28974c mo115786f(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_SHOW_PACKAGE_NAME);
        String stringExtra2 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_TASK_ID);
        String stringExtra3 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_SEQ_ID);
        String stringExtra4 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_DEVICE_ID);
        String stringExtra5 = intent.getStringExtra(PushConstants.NOTIFICATION_EXTRA_PUSH_TIMESTAMP);
        String stringExtra6 = intent.getStringExtra(PushConstants.MZ_PUSH_NOTIFICATION_STATE_MESSAGE);
        boolean booleanExtra = intent.getBooleanExtra(PushConstants.MZ_PUSH_WHITE_LIST, false);
        long longExtra = intent.getLongExtra(PushConstants.MZ_PUSH_DELAYED_REPORT_MILLIS, 0L);
        DebugLogger.m115485i("AbstractMessageHandler", "current taskId " + stringExtra2 + " seqId " + stringExtra3 + " deviceId " + stringExtra4 + " packageName " + stringExtra);
        C28974c c28974c = new C28974c(MessageV3.parse(m115777c().getPackageName(), stringExtra, stringExtra5, stringExtra4, stringExtra2, stringExtra3, stringExtra6, booleanExtra, longExtra));
        String stringExtra7 = intent.getStringExtra("flyme:notification_pkg");
        int intExtra = intent.getIntExtra("flyme:notification_id", 0);
        int intExtra2 = intent.getIntExtra("flyme:notification_state", 0);
        c28974c.m115937a(intExtra);
        c28974c.m115938a(stringExtra7);
        c28974c.m115940b(intExtra2);
        return c28974c;
    }

    public C28988e(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115768a(C28974c c28974c, InterfaceC29057c interfaceC29057c) {
        DebugLogger.m115483e("AbstractMessageHandler", "store notification id " + c28974c.m115939b());
        C28916b.m115585c(m115777c(), c28974c.m115936a().getUploadDataPackageName(), c28974c.m115939b());
    }
}
