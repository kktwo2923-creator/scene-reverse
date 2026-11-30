package a;

import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gr implements mo0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f194a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public final oo0 p;
    public boolean q;
    public int r;

    public gr(oo0 oo0Var) {
        oo0Var.z();
        wm0 wm0Var = oo0Var.q;
        if (wm0Var != null) {
            wm0Var.W.getClassLoader();
        }
        this.f194a = new ArrayList();
        this.o = false;
        this.r = -1;
        this.p = oo0Var;
    }

    @Override // a.mo0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        oo0 oo0Var = this.p;
        if (oo0Var.d == null) {
            oo0Var.d = new ArrayList();
        }
        oo0Var.d.add(this);
        return true;
    }

    public final void b(sp0 sp0Var) {
        this.f194a.add(sp0Var);
        sp0Var.c = this.b;
        sp0Var.d = this.c;
        sp0Var.e = this.d;
        sp0Var.f = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f194a.size();
            for (int i2 = 0; i2 < size; i2++) {
                sp0 sp0Var = (sp0) this.f194a.get(i2);
                tm0 tm0Var = sp0Var.b;
                if (tm0Var != null) {
                    tm0Var.t += i;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Bump nesting of " + sp0Var.b + " to " + sp0Var.b.t);
                    }
                }
            }
        }
    }

    public final int d(boolean z) {
        if (this.q) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new o01());
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.q = true;
        boolean z2 = this.g;
        oo0 oo0Var = this.p;
        if (z2) {
            this.r = oo0Var.i.getAndIncrement();
        } else {
            this.r = -1;
        }
        oo0Var.s(this, z);
        return this.r;
    }

    public final void e(int i, tm0 tm0Var, String str, int i2) {
        Class<?> cls = tm0Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = tm0Var.A;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + tm0Var + ": was " + tm0Var.A + " now " + str);
            }
            tm0Var.A = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + tm0Var + " with tag " + str + " to container view with no id");
            }
            int i3 = tm0Var.y;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + tm0Var + ": was " + tm0Var.y + " now " + i);
            }
            tm0Var.y = i;
            tm0Var.z = i;
        }
        b(new sp0(i2, tm0Var));
        tm0Var.u = this.p;
    }

    public final void f(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.q);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        if (this.f194a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f194a.size();
        for (int i = 0; i < size; i++) {
            sp0 sp0Var = (sp0) this.f194a.get(i);
            switch (sp0Var.f555a) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + sp0Var.f555a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(sp0Var.b);
            if (z) {
                if (sp0Var.c != 0 || sp0Var.d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(sp0Var.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(sp0Var.d));
                }
                if (sp0Var.e != 0 || sp0Var.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(sp0Var.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(sp0Var.f));
                }
            }
        }
    }

    public final void g() {
        int size = this.f194a.size();
        for (int i = 0; i < size; i++) {
            sp0 sp0Var = (sp0) this.f194a.get(i);
            tm0 tm0Var = sp0Var.b;
            if (tm0Var != null) {
                if (tm0Var.K != null) {
                    tm0Var.c().c = false;
                }
                int i2 = this.f;
                if (tm0Var.K != null || i2 != 0) {
                    tm0Var.c();
                    tm0Var.K.h = i2;
                }
                ArrayList arrayList = this.m;
                ArrayList arrayList2 = this.n;
                tm0Var.c();
                rm0 rm0Var = tm0Var.K;
                rm0Var.i = arrayList;
                rm0Var.j = arrayList2;
            }
            int i3 = sp0Var.f555a;
            oo0 oo0Var = this.p;
            switch (i3) {
                case 1:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.P(tm0Var, false);
                    oo0Var.a(tm0Var);
                    break;
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + sp0Var.f555a);
                case 3:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.K(tm0Var);
                    break;
                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.B(tm0Var);
                    break;
                case 5:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.P(tm0Var, false);
                    oo0.T(tm0Var);
                    break;
                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.g(tm0Var);
                    break;
                case 7:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.P(tm0Var, false);
                    oo0Var.c(tm0Var);
                    break;
                case 8:
                    oo0Var.R(tm0Var);
                    break;
                case 9:
                    oo0Var.R(null);
                    break;
                case 10:
                    oo0Var.Q(tm0Var, sp0Var.h);
                    break;
            }
        }
    }

    public final void h() {
        for (int size = this.f194a.size() - 1; size >= 0; size--) {
            sp0 sp0Var = (sp0) this.f194a.get(size);
            tm0 tm0Var = sp0Var.b;
            if (tm0Var != null) {
                if (tm0Var.K != null) {
                    tm0Var.c().c = true;
                }
                int i = this.f;
                int i2 = i != 4097 ? i != 4099 ? i != 8194 ? 0 : 4097 : 4099 : 8194;
                if (tm0Var.K != null || i2 != 0) {
                    tm0Var.c();
                    tm0Var.K.h = i2;
                }
                ArrayList arrayList = this.n;
                ArrayList arrayList2 = this.m;
                tm0Var.c();
                rm0 rm0Var = tm0Var.K;
                rm0Var.i = arrayList;
                rm0Var.j = arrayList2;
            }
            int i3 = sp0Var.f555a;
            oo0 oo0Var = this.p;
            switch (i3) {
                case 1:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.P(tm0Var, true);
                    oo0Var.K(tm0Var);
                    break;
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + sp0Var.f555a);
                case 3:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.a(tm0Var);
                    break;
                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.getClass();
                    oo0.T(tm0Var);
                    break;
                case 5:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.P(tm0Var, true);
                    oo0Var.B(tm0Var);
                    break;
                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.c(tm0Var);
                    break;
                case 7:
                    tm0Var.P(sp0Var.c, sp0Var.d, sp0Var.e, sp0Var.f);
                    oo0Var.P(tm0Var, true);
                    oo0Var.g(tm0Var);
                    break;
                case 8:
                    oo0Var.R(null);
                    break;
                case 9:
                    oo0Var.R(tm0Var);
                    break;
                case 10:
                    oo0Var.Q(tm0Var, sp0Var.g);
                    break;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.r >= 0) {
            sb.append(" #");
            sb.append(this.r);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
