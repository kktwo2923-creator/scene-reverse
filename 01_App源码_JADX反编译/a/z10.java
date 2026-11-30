package a;

import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class z10 extends om1 implements as0 {
    public /* synthetic */ Object g;
    public final /* synthetic */ SocketChannel h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z10(SocketChannel socketChannel, kz kzVar) {
        super(2, kzVar);
        this.h = socketChannel;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        z10 z10Var = new z10(this.h, kzVar);
        z10Var.g = obj;
        return z10Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        SocketChannel socketChannel = this.h;
        try {
            f30 f30Var = f30.f142a;
            byte[] bytes = "@signal:exit".getBytes(gv.f197a);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            ByteBuffer put = ByteBuffer.allocate(bytes.length + 4).put(xk1.z0(bytes.length)).put(bytes);
            put.flip();
            socketChannel.write(put);
            Charset defaultCharset = Charset.defaultCharset();
            xk1.z(defaultCharset, "defaultCharset()");
            byte[] bytes2 = ";".getBytes(defaultCharset);
            xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
            new Integer(socketChannel.write(ByteBuffer.wrap(bytes2)));
        } catch (Throwable th) {
            xk1.R(th);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        z10 z10Var = (z10) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        z10Var.e(ur1Var);
        return ur1Var;
    }
}
