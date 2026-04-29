package com.osfans.trime.core;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class RimeEvent {
    protected String value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DeployEvent extends RimeEvent {
        @Override // com.osfans.trime.core.RimeEvent
        public MessageType get() {
            return MessageType.Deploy;
        }

        public DeployEvent(String str) {
            this.value = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MessageType {
        Schema,
        Option,
        Deploy,
        Unknown
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OptionEvent extends RimeEvent {
        @Override // com.osfans.trime.core.RimeEvent
        public MessageType get() {
            return MessageType.Option;
        }

        public OptionEvent(String str) {
            this.value = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SchemaEvent extends RimeEvent {
        @Override // com.osfans.trime.core.RimeEvent
        public MessageType get() {
            return MessageType.Schema;
        }

        public SchemaEvent(String str) {
            this.value = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class UnknownEvent extends RimeEvent {
        @Override // com.osfans.trime.core.RimeEvent
        public MessageType get() {
            return MessageType.Unknown;
        }

        public UnknownEvent(String str) {
            this.value = str;
        }
    }

    public abstract MessageType get();

    public static RimeEvent create(String str, String str2) {
        str.getClass();
        switch (str) {
            case "deploy":
                return new DeployEvent(str2);
            case "option":
                return new OptionEvent(str2);
            case "schema":
                return new SchemaEvent(str2);
            default:
                return new UnknownEvent(str2);
        }
    }
}
