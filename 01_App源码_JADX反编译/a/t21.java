package a;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class t21 {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f572a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public t21(Runnable runnable) {
        this.f572a = runnable;
    }

    public final void a() {
        this.b.remove((Object) null);
        s21 s21Var = (s21) this.c.remove(null);
        if (s21Var != null) {
            s21Var.f534a.b(s21Var.b);
            s21Var.b = null;
        }
        this.f572a.run();
    }
}
