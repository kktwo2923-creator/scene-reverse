package a;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class kn {

    /* renamed from: a, reason: collision with root package name */
    public Object f322a;
    public final Object b;

    public kn(kl1 kl1Var, iu iuVar) {
        this.f322a = kl1Var;
        this.b = iuVar;
    }

    public kn(nn nnVar) {
        this.b = nnVar;
    }

    public final void a() {
        Object obj = this.f322a;
        if (((BroadcastReceiver) obj) != null) {
            try {
                ((nn) this.b).m.unregisterReceiver((BroadcastReceiver) obj);
            } catch (IllegalArgumentException unused) {
            }
            this.f322a = null;
        }
    }

    public final void b() {
        kl1 kl1Var = (kl1) this.f322a;
        iu iuVar = (iu) this.b;
        HashSet hashSet = kl1Var.e;
        if (hashSet.remove(iuVar) && hashSet.isEmpty()) {
            kl1Var.b();
        }
    }

    public abstract IntentFilter c();

    public abstract int d();

    public final boolean e() {
        int c = wk1.c(((kl1) this.f322a).c.H);
        int i = ((kl1) this.f322a).f319a;
        return c == i || !(c == 2 || i == 2);
    }

    public abstract void f();

    public final void g() {
        a();
        IntentFilter c = c();
        if (c == null || c.countActions() == 0) {
            return;
        }
        if (((BroadcastReceiver) this.f322a) == null) {
            this.f322a = new jn(0, this);
        }
        ((nn) this.b).m.registerReceiver((BroadcastReceiver) this.f322a, c);
    }
}
