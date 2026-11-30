package a;

import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

/* loaded from: classes.dex */
public final class v20 extends om1 implements as0 {
    public final /* synthetic */ SocketChannel g;
    public final /* synthetic */ ByteBuffer h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(SocketChannel socketChannel, ByteBuffer byteBuffer, kz kzVar) {
        super(2, kzVar);
        this.g = socketChannel;
        this.h = byteBuffer;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new v20(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Object obj2 = f30.i;
        SocketChannel socketChannel = this.g;
        ByteBuffer byteBuffer = this.h;
        synchronized (obj2) {
            try {
                socketChannel.write(byteBuffer);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        v20 v20Var = (v20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        v20Var.e(ur1Var);
        return ur1Var;
    }
}
