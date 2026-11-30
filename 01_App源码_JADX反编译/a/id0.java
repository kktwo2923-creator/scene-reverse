package a;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class id0 {
    public static final ThreadLocal d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f243a;
    public final hm1 b;
    public volatile int c = 0;

    public id0(hm1 hm1Var, int i) {
        this.b = hm1Var;
        this.f243a = i;
    }

    public final int a(int i) {
        s31 c = c();
        int a2 = c.a(16);
        if (a2 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = c.b;
        int i2 = a2 + c.f416a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final int b() {
        s31 c = c();
        int a2 = c.a(16);
        if (a2 == 0) {
            return 0;
        }
        int i = a2 + c.f416a;
        return c.b.getInt(c.b.getInt(i) + i);
    }

    public final s31 c() {
        ThreadLocal threadLocal = d;
        s31 s31Var = (s31) threadLocal.get();
        if (s31Var == null) {
            s31Var = new s31();
            threadLocal.set(s31Var);
        }
        t31 t31Var = (t31) this.b.c;
        int a2 = t31Var.a(6);
        if (a2 != 0) {
            int i = a2 + t31Var.f416a;
            int i2 = (this.f243a * 4) + t31Var.b.getInt(i) + i + 4;
            int i3 = t31Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = t31Var.b;
            s31Var.b = byteBuffer;
            if (byteBuffer != null) {
                s31Var.f416a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                s31Var.c = i4;
                s31Var.d = s31Var.b.getShort(i4);
            } else {
                s31Var.f416a = 0;
                s31Var.c = 0;
                s31Var.d = 0;
            }
        }
        return s31Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        s31 c = c();
        int a2 = c.a(4);
        sb.append(Integer.toHexString(a2 != 0 ? c.b.getInt(a2 + c.f416a) : 0));
        sb.append(", codepoints:");
        int b = b();
        for (int i = 0; i < b; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
