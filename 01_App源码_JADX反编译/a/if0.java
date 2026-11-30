package a;

import java.util.Random;

/* loaded from: classes.dex */
public final class if0 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        return new Random();
    }
}
