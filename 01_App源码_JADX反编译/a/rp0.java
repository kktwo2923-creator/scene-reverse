package a;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class rp0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f515a = new ArrayList();
    public final HashMap b = new HashMap();
    public ro0 c;

    public final void a(tm0 tm0Var) {
        if (this.f515a.contains(tm0Var)) {
            throw new IllegalStateException("Fragment already added: " + tm0Var);
        }
        synchronized (this.f515a) {
            this.f515a.add(tm0Var);
        }
        tm0Var.n = true;
    }

    public final tm0 b(String str) {
        androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.b.get(str);
        if (aVar != null) {
            return aVar.c;
        }
        return null;
    }

    public final tm0 c(String str) {
        for (androidx.fragment.app.a aVar : this.b.values()) {
            if (aVar != null) {
                tm0 tm0Var = aVar.c;
                if (!str.equals(tm0Var.h)) {
                    tm0Var = tm0Var.w.c.c(str);
                }
                if (tm0Var != null) {
                    return tm0Var;
                }
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (androidx.fragment.app.a aVar : this.b.values()) {
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (androidx.fragment.app.a aVar : this.b.values()) {
            if (aVar != null) {
                arrayList.add(aVar.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.f515a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f515a) {
            arrayList = new ArrayList(this.f515a);
        }
        return arrayList;
    }

    public final void g(androidx.fragment.app.a aVar) {
        tm0 tm0Var = aVar.c;
        String str = tm0Var.h;
        HashMap hashMap = this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(tm0Var.h, aVar);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + tm0Var);
        }
    }

    public final void h(androidx.fragment.app.a aVar) {
        tm0 tm0Var = aVar.c;
        if (tm0Var.D) {
            this.c.c(tm0Var);
        }
        if (((androidx.fragment.app.a) this.b.put(tm0Var.h, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + tm0Var);
        }
    }
}
