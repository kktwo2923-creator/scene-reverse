package a;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes.dex */
public final class n81 extends l {
    @Override // a.l
    public final Random b() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        xk1.z(current, "current()");
        return current;
    }
}
