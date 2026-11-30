package a;

import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q20 extends Thread {
    public final /* synthetic */ Object c;
    public final /* synthetic */ j30 d;

    public q20(SocketChannel socketChannel, j30 j30Var) {
        this.c = socketChannel;
        this.d = j30Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0097, code lost:
    
        android.util.Log.e("@Scene", "Scene-daemon响应异常，响应尺寸异常：" + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
    
        if ((r1 instanceof java.nio.channels.SocketChannel) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b1, code lost:
    
        r0.d((java.nio.channels.SocketChannel) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070 A[Catch: all -> 0x003d, Exception -> 0x0040, TRY_ENTER, TryCatch #0 {Exception -> 0x0040, blocks: (B:6:0x002b, B:9:0x0034, B:12:0x0059, B:14:0x0070, B:15:0x0073, B:48:0x007b, B:50:0x0082, B:58:0x0097, B:21:0x00bb, B:27:0x00d8, B:34:0x00ee, B:36:0x00f6, B:38:0x00fe, B:40:0x0104, B:41:0x010f, B:42:0x010a, B:45:0x0115, B:74:0x0043), top: B:5:0x002b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0065 A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        j30 j30Var = this.d;
        setName("ResponseHandler");
        Object obj = this.c;
        p20 p20Var = obj instanceof vr1 ? new p20(0, (vr1) obj) : new p20(1, (SocketChannel) obj);
        ByteBuffer allocate = ByteBuffer.allocate(65536);
        byte[] bArr = new byte[4];
        int i = -1;
        loop0: while (true) {
            try {
                try {
                    if (allocate.remaining() != 0) {
                        if (i > 0 && i + 4 > allocate.capacity()) {
                        }
                        if (((Number) p20Var.i(allocate)).intValue() < 1) {
                            allocate.flip();
                            while (true) {
                                int remaining = allocate.remaining();
                                if (i == -1 && remaining >= 4) {
                                    allocate.get(bArr);
                                    i = 0;
                                    for (int i2 = 0; i2 < 4; i2++) {
                                        i += (bArr[i2] & 255) << ((3 - i2) * 8);
                                    }
                                    if (1 > i || i >= 8192000) {
                                        break loop0;
                                    }
                                } else if (1 <= i && i <= remaining) {
                                    byte[] bArr2 = new byte[i];
                                    allocate.get(bArr2, 0, i);
                                    ArrayList h = xk1.h(new String(bArr2, gv.f197a));
                                    f30.l = 0;
                                    if (!h.isEmpty()) {
                                        c00 c00Var = f30.u;
                                        i20 i20Var = new i20(h, j30Var, null);
                                        int i3 = 2 & 1;
                                        c00 c00Var2 = sd0.c;
                                        if (i3 != 0) {
                                            c00Var = c00Var2;
                                        }
                                        int i4 = (2 & 2) != 0 ? 1 : 0;
                                        c00 O = q30.O(c00Var2, c00Var, true);
                                        j40 j40Var = za0.f763a;
                                        if (O != j40Var && O.g(mz.c) == null) {
                                            O = O.c(j40Var);
                                        }
                                        f zx0Var = i4 == 2 ? new zx0(O, i20Var) : new sl1(O, true);
                                        zx0Var.S(i4, zx0Var, i20Var);
                                    }
                                    i = -1;
                                }
                            }
                            allocate.compact();
                        } else if (!(obj instanceof SocketChannel)) {
                            return;
                        }
                    }
                    ByteBuffer allocate2 = ByteBuffer.allocate(Math.max(allocate.capacity() * 2, i + 4));
                    allocate.flip();
                    allocate2.put(allocate);
                    allocate = allocate2;
                    if (((Number) p20Var.i(allocate)).intValue() < 1) {
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!(obj instanceof SocketChannel)) {
                        return;
                    }
                }
            } catch (Throwable th) {
                if (obj instanceof SocketChannel) {
                    j30Var.d((SocketChannel) obj);
                }
                throw th;
            }
        }
        j30Var.d((SocketChannel) obj);
    }
}
