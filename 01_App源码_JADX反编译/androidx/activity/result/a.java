package androidx.activity.result;

import a.dy0;
import a.ey0;
import a.fy0;
import a.go0;
import a.jy0;
import a.ly0;
import a.mf;
import a.nf;
import a.pf;
import a.tf;
import a.uf;
import a.vf;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public Random f786a = new Random();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public ArrayList e = new ArrayList();
    public final transient HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public final Bundle h = new Bundle();

    public final boolean a(int i, int i2, Intent intent) {
        nf nfVar;
        String str = (String) this.b.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        uf ufVar = (uf) this.f.get(str);
        if (ufVar == null || (nfVar = ufVar.f615a) == null || !this.e.contains(str)) {
            this.g.remove(str);
            this.h.putParcelable(str, new mf(intent, i2));
            return true;
        }
        ((go0) nfVar).b(ufVar.b.c(intent, i2));
        this.e.remove(str);
        return true;
    }

    public abstract void b(int i, pf pfVar, Object obj);

    public final tf c(String str, pf pfVar, go0 go0Var) {
        e(str);
        this.f.put(str, new uf(pfVar, go0Var));
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            hashMap.remove(str);
            go0Var.b(obj);
        }
        Bundle bundle = this.h;
        mf mfVar = (mf) bundle.getParcelable(str);
        if (mfVar != null) {
            bundle.remove(str);
            go0Var.b(pfVar.c(mfVar.d, mfVar.c));
        }
        return new tf(this, str, pfVar, 1);
    }

    public final tf d(final String str, ly0 ly0Var, final pf pfVar, final nf nfVar) {
        fy0 lifecycle = ly0Var.getLifecycle();
        androidx.lifecycle.a aVar = (androidx.lifecycle.a) lifecycle;
        if (aVar.d.compareTo(ey0.f) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + ly0Var + " is attempting to register while current state is " + aVar.d + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap hashMap = this.d;
        vf vfVar = (vf) hashMap.get(str);
        if (vfVar == null) {
            vfVar = new vf(lifecycle);
        }
        jy0 jy0Var = new jy0() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // a.jy0
            public final void c(ly0 ly0Var2, dy0 dy0Var) {
                boolean equals = dy0.ON_START.equals(dy0Var);
                String str2 = str;
                a aVar2 = a.this;
                if (!equals) {
                    if (dy0.ON_STOP.equals(dy0Var)) {
                        aVar2.f.remove(str2);
                        return;
                    } else {
                        if (dy0.ON_DESTROY.equals(dy0Var)) {
                            aVar2.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap hashMap2 = aVar2.f;
                pf pfVar2 = pfVar;
                nf nfVar2 = nfVar;
                hashMap2.put(str2, new uf(pfVar2, nfVar2));
                HashMap hashMap3 = aVar2.g;
                if (hashMap3.containsKey(str2)) {
                    Object obj = hashMap3.get(str2);
                    hashMap3.remove(str2);
                    ((go0) nfVar2).b(obj);
                }
                Bundle bundle = aVar2.h;
                mf mfVar = (mf) bundle.getParcelable(str2);
                if (mfVar != null) {
                    bundle.remove(str2);
                    ((go0) nfVar2).b(pfVar2.c(mfVar.d, mfVar.c));
                }
            }
        };
        vfVar.f644a.a(jy0Var);
        vfVar.b.add(jy0Var);
        hashMap.put(str, vfVar);
        return new tf(this, str, pfVar, 0);
    }

    public final void e(String str) {
        HashMap hashMap = this.c;
        if (((Integer) hashMap.get(str)) != null) {
            return;
        }
        int nextInt = this.f786a.nextInt(2147418112);
        while (true) {
            int i = nextInt + 65536;
            HashMap hashMap2 = this.b;
            if (!hashMap2.containsKey(Integer.valueOf(i))) {
                hashMap2.put(Integer.valueOf(i), str);
                hashMap.put(str, Integer.valueOf(i));
                return;
            }
            nextInt = this.f786a.nextInt(2147418112);
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.e.contains(str) && (num = (Integer) this.c.remove(str)) != null) {
            this.b.remove(num);
        }
        this.f.remove(str);
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + hashMap.get(str));
            hashMap.remove(str);
        }
        Bundle bundle = this.h;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap hashMap2 = this.d;
        vf vfVar = (vf) hashMap2.get(str);
        if (vfVar != null) {
            ArrayList arrayList = vfVar.b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                vfVar.f644a.b((jy0) it.next());
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }
}
