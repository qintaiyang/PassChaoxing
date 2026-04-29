package com.chaoxing.booktransfer;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.document.Book;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketAddress;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.booktransfer.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6700d extends AbstractRunnableC6699c {
    private static final String TAG = "FileSendByBluetooth";

    /* renamed from: sa */
    private SocketAddress f20906sa;
    private Socket socket;

    @Override // com.chaoxing.booktransfer.AbstractRunnableC6699c
    public void createConn() throws IOException {
        Socket socket = new Socket();
        this.socket = socket;
        try {
            socket.connect(this.f20906sa);
            this.dos = new DataOutputStream(this.socket.getOutputStream());
            this.dis = new DataInputStream(this.socket.getInputStream());
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public C6700d(SocketAddress sa2, Book book, Context context) throws IOException {
        super(book, context);
        this.f20906sa = sa2;
        createConn();
    }

    @Override // com.chaoxing.booktransfer.AbstractRunnableC6699c
    public void closeSocket() throws IOException {
        closeConn();
        if (this.socket != null) {
            try {
                C6335d.m22919d().mo22905d(TAG, "closeSocket().....");
                this.socket.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }
}
