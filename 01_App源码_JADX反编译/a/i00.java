package a;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class i00 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f231a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [a.zx] */
    static {
        Iterator n = dl1.n();
        xk1.A(n, "<this>");
        yt1 yt1Var = new yt1(4, n);
        if (!(yt1Var instanceof zx)) {
            yt1Var = new zx(yt1Var);
        }
        f231a = uj1.Y1(yt1Var);
    }
}
