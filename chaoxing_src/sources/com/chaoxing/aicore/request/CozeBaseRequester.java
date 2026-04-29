package com.chaoxing.aicore.request;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class CozeBaseRequester extends AbstractC5930t {

    /* renamed from: b */
    public static final String f17191b = "event:conversation.chat.created";

    /* renamed from: c */
    public static final String f17192c = "event:conversation.chat.in_progress";

    /* renamed from: d */
    public static final String f17193d = "event:conversation.message.delta";

    /* renamed from: e */
    public static final String f17194e = "event:conversation.message.completed";

    /* renamed from: f */
    public static final String f17195f = "event:conversation.chat.completed";

    /* renamed from: g */
    public static final String f17196g = "event:conversation.chat.failed";

    /* renamed from: h */
    public static final String f17197h = "event:conversation.chat.requires_action";

    /* renamed from: i */
    public static final String f17198i = "event:done";

    /* renamed from: j */
    public static final String f17199j = "event:error";

    /* renamed from: k */
    public static final String f17200k = "created";

    /* renamed from: l */
    public static final String f17201l = "in_progress";

    /* renamed from: m */
    public static final String f17202m = "completed";

    /* renamed from: n */
    public static final String f17203n = "failed";

    /* renamed from: o */
    public static final String f17204o = "requires_action";

    /* renamed from: p */
    public static final String f17205p = "canceled";

    /* renamed from: q */
    public static final String f17206q = "answer";

    /* renamed from: r */
    public static final String f17207r = "follow_up";

    /* renamed from: s */
    public static final String f17208s = "text";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        non,
        chat_create,
        chat_progress,
        msg_delta,
        msg_complete,
        chat_finish,
        chat_error
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.CozeBaseRequester$a */
    public static class C5875a {

        /* renamed from: a */
        public String f17209a;

        /* renamed from: b */
        public String f17210b;

        /* renamed from: c */
        public String f17211c;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.CozeBaseRequester$b */
    public static class C5876b {

        /* renamed from: a */
        public Status f17212a = Status.non;

        /* renamed from: b */
        public Status f17213b;

        /* renamed from: a */
        public Status m19741a() {
            return this.f17213b;
        }

        /* renamed from: b */
        public Status m19742b() {
            return this.f17212a;
        }

        /* renamed from: c */
        public void m19743c(Status status) {
            this.f17213b = this.f17212a;
            this.f17212a = status;
        }
    }

    /* renamed from: n */
    public static boolean m19733n(String status) {
        return TextUtils.equals(status, f17205p);
    }

    /* renamed from: o */
    public static boolean m19734o(String status) {
        return TextUtils.equals(status, "completed");
    }

    /* renamed from: q */
    public static boolean m19736q(String status) {
        return TextUtils.equals(status, f17200k);
    }

    /* renamed from: s */
    public static boolean m19738s(String status) {
        return TextUtils.equals(status, "failed");
    }

    /* renamed from: t */
    public static boolean m19739t(String status) {
        return TextUtils.equals(status, f17201l);
    }

    /* renamed from: u */
    public static boolean m19740u(String status) {
        return TextUtils.equals(status, f17204o);
    }

    public CozeBaseRequester(RequesterType requestType) {
        super(requestType);
    }

    /* renamed from: f */
    public static Status m19725f(String data) {
        data.getClass();
        switch (data) {
            case "event:conversation.chat.in_progress":
                return Status.chat_progress;
            case "event:conversation.chat.requires_action":
            case "event:conversation.chat.completed":
            case "event:conversation.chat.failed":
            case "event:done":
                return Status.chat_finish;
            case "event:error":
                return Status.chat_error;
            case "event:conversation.chat.created":
                return Status.chat_create;
            case "event:conversation.message.completed":
                return Status.msg_complete;
            case "event:conversation.message.delta":
                return Status.msg_delta;
            default:
                return null;
        }
    }

    /* renamed from: g */
    public static boolean m19726g(String data) {
        return TextUtils.equals(data.trim(), f17195f);
    }

    /* renamed from: h */
    public static boolean m19727h(String data) {
        return TextUtils.equals(data.trim(), f17191b);
    }

    /* renamed from: i */
    public static boolean m19728i(String data) {
        return TextUtils.equals(data.trim(), f17198i);
    }

    /* renamed from: j */
    public static boolean m19729j(String status) {
        if (!m19734o(status) && !m19738s(status) && !m19740u(status) && !m19733n(status)) {
            return false;
        }
        return true;
    }

    /* renamed from: k */
    public static boolean m19730k(String data) {
        return TextUtils.equals(data.trim(), f17196g);
    }

    /* renamed from: l */
    public static boolean m19731l(String data) {
        return TextUtils.equals(data.trim(), f17192c);
    }

    /* renamed from: m */
    public static boolean m19732m(String data) {
        return TextUtils.equals(data.trim(), f17197h);
    }

    /* renamed from: p */
    public static boolean m19735p(String data) {
        return TextUtils.equals(data.trim(), f17194e);
    }

    /* renamed from: r */
    public static boolean m19737r(String data) {
        return TextUtils.equals(data.trim(), f17193d);
    }
}
