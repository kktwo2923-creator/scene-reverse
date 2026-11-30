package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.MenuItem;
import com.omarea.krscript.model.ShellHandlerBase;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class or {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f443a = 1;
    public Object b;
    public Object c;
    public Object d;

    public or() {
    }

    public or(Context context) {
        this.b = context;
    }

    public or(Context context, String str) {
        this.b = context;
        this.c = str;
    }

    public static boolean l(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static boolean q(Map map, Collection collection) {
        int size = map.size();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public abstract void c();

    public abstract Object d(int i, int i2);

    public abstract nq e();

    public abstract int f();

    public abstract int g(Object obj);

    public abstract int h(Object obj);

    public abstract void i(Object obj, Object obj2);

    public abstract void j(int i);

    public abstract Object k(int i, Object obj);

    public final MenuItem m(MenuItem menuItem) {
        if (!(menuItem instanceof nm1)) {
            return menuItem;
        }
        nm1 nm1Var = (nm1) menuItem;
        if (((sk1) this.c) == null) {
            this.c = new sk1();
        }
        MenuItem menuItem2 = (MenuItem) ((sk1) this.c).getOrDefault(nm1Var, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c31 c31Var = new c31((Context) this.b, nm1Var);
        ((sk1) this.c).put(nm1Var, c31Var);
        return c31Var;
    }

    public final String n() {
        if (((String) this.d) == null) {
            SharedPreferences sharedPreferences = ((Context) this.b).getSharedPreferences("TripleCacheValues", 0);
            if (sharedPreferences.contains((String) this.c)) {
                this.d = sharedPreferences.getString((String) this.c, "");
                c00 c00Var = za0.b;
                hr1 hr1Var = new hr1(this, sharedPreferences, null);
                int i = 2 & 1;
                c00 c00Var2 = sd0.c;
                if (i != 0) {
                    c00Var = c00Var2;
                }
                int i2 = (2 & 2) != 0 ? 1 : 0;
                c00 O = q30.O(c00Var2, c00Var, true);
                j40 j40Var = za0.f763a;
                if (O != j40Var && O.g(mz.c) == null) {
                    O = O.c(j40Var);
                }
                f zx0Var = i2 == 2 ? new zx0(O, hr1Var) : new sl1(O, true);
                zx0Var.S(i2, zx0Var, hr1Var);
            } else {
                String o = o();
                this.d = o;
                if (o != null && o.length() > 0 && !xk1.g((String) this.d, "error")) {
                    sharedPreferences.edit().putString((String) this.c, (String) this.d).apply();
                }
            }
        }
        return (String) this.d;
    }

    public abstract String o();

    public final void p() {
        this.d = null;
        ((Context) this.b).getSharedPreferences("TripleCacheValues", 0).edit().remove((String) this.c).apply();
        n();
    }

    public final Object[] r(int i, Object[] objArr) {
        int f = f();
        if (objArr.length < f) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), f);
        }
        for (int i2 = 0; i2 < f; i2++) {
            objArr[i2] = d(i2, i);
        }
        if (objArr.length > f) {
            objArr[f] = null;
        }
        return objArr;
    }

    public final String toString() {
        switch (this.f443a) {
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                String n = n();
                return n == null ? "" : n;
            default:
                return super.toString();
        }
    }
}
