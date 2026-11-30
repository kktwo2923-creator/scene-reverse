package a;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class l81 {
    public void a(Throwable th, Throwable th2) {
        xk1.A(th, "cause");
        xk1.A(th2, "exception");
        Method method = k81.f306a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public rb1 b() {
        return new jf0();
    }
}
