package a;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class cg1 {
    public boolean b;
    public Bundle c;
    public boolean d;
    public nm e;

    /* renamed from: a, reason: collision with root package name */
    public final sf1 f76a = new sf1();
    public boolean f = true;

    public final Bundle a(String str) {
        if (!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle2;
    }

    public final bg1 b() {
        String str;
        bg1 bg1Var;
        Iterator it = this.f76a.iterator();
        do {
            qf1 qf1Var = (qf1) it;
            if (!qf1Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) qf1Var.next();
            xk1.z(entry, "components");
            str = (String) entry.getKey();
            bg1Var = (bg1) entry.getValue();
        } while (!xk1.g(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return bg1Var;
    }

    public final void c(String str, bg1 bg1Var) {
        Object obj;
        xk1.A(str, "key");
        xk1.A(bg1Var, "provider");
        sf1 sf1Var = this.f76a;
        of1 a2 = sf1Var.a(str);
        if (a2 != null) {
            obj = a2.d;
        } else {
            of1 of1Var = new of1(str, bg1Var);
            sf1Var.f++;
            of1 of1Var2 = sf1Var.d;
            if (of1Var2 == null) {
                sf1Var.c = of1Var;
                sf1Var.d = of1Var;
            } else {
                of1Var2.e = of1Var;
                of1Var.f = of1Var2;
                sf1Var.d = of1Var;
            }
            obj = null;
        }
        if (((bg1) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void d() {
        if (!this.f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        nm nmVar = this.e;
        if (nmVar == null) {
            nmVar = new nm(this);
        }
        this.e = nmVar;
        try {
            ay0.class.getDeclaredConstructor(new Class[0]);
            nm nmVar2 = this.e;
            if (nmVar2 != null) {
                ((Set) nmVar2.b).add(ay0.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + ay0.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
