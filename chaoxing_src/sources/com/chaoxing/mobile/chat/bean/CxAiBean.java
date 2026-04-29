package com.chaoxing.mobile.chat.bean;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CxAiBean implements Serializable {
    private List<Choices> choices;
    private String created;

    /* renamed from: id */
    private String f28155id;
    private String object;
    private String usage;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Choices implements Serializable {
        private String finish_reason;
        private String index;
        private Message message;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Message implements Serializable {
            private String content;
            private String role;

            public String getContent() {
                return this.content;
            }

            public String getRole() {
                return this.role;
            }
        }

        public String getFinish_reason() {
            return this.finish_reason;
        }

        public String getIndex() {
            return this.index;
        }

        public Message getMessage() {
            return this.message;
        }

        public void setFinish_reason(String finish_reason) {
            this.finish_reason = finish_reason;
        }

        public void setIndex(String index) {
            this.index = index;
        }

        public void setMessage(Message message) {
            this.message = message;
        }
    }

    public List<Choices> getChoices() {
        return this.choices;
    }

    public String getCreated() {
        return this.created;
    }

    public String getId() {
        return this.f28155id;
    }

    public String getObject() {
        return this.object;
    }

    public String getUsage() {
        return this.usage;
    }

    public void setChoices(List<Choices> choices) {
        this.choices = choices;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public void setId(String id2) {
        this.f28155id = id2;
    }

    public void setObject(String object) {
        this.object = object;
    }

    public void setUsage(String usage) {
        this.usage = usage;
    }
}
