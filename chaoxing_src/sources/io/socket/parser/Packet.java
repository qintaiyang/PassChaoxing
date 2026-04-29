package io.socket.parser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Packet<T> {
    public int attachments;
    public T data;

    /* renamed from: id */
    public int f132275id;
    public String nsp;
    public int type;

    public Packet() {
        this.type = -1;
        this.f132275id = -1;
    }

    public Packet(int i11) {
        this.f132275id = -1;
        this.type = i11;
    }

    public Packet(int i11, T t11) {
        this.f132275id = -1;
        this.type = i11;
        this.data = t11;
    }
}
