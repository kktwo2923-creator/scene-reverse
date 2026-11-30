package a;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class nn1 {

    /* renamed from: a, reason: collision with root package name */
    public int f416a;
    public ByteBuffer b;
    public int c;
    public int d;

    public nn1() {
        if (fc0.d == null) {
            fc0.d = new fc0(12);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
