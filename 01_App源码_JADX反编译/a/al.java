package a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public final class al extends wb1 {
    public boolean A;
    public yc1 C;
    public ArrayList g;
    public ArrayList i;
    public final wr0 j;
    public wr0 k;
    public as0 l;
    public wr0 m;
    public ff1 n;
    public final ta1 o;
    public final String p;
    public final boolean q;
    public wr0 r;
    public wr0 s;
    public boolean t;
    public final String u;
    public final boolean v;
    public RecyclerView w;
    public int f = 1;
    public String h = "";
    public final HashMap x = new HashMap();
    public final ym1 y = new ym1(xk.d);
    public final t01 z = new t01(10);
    public final ArrayList B = new ArrayList();
    public final mz D = new mz();

    public al(ff1 ff1Var, wr0 wr0Var, ta1 ta1Var, String str, boolean z) {
        String str2;
        this.q = true;
        this.u = "/";
        this.v = true;
        this.v = z;
        this.q = true;
        if (am1.e2(ff1Var.c, "/", false)) {
            String str3 = ff1Var.c;
            str2 = str3.substring(0, str3.length() - 1);
            xk1.z(str2, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            str2 = ff1Var.c;
        }
        xk1.A(str2, "<set-?>");
        ff1Var.c = str2;
        this.u = str2;
        this.j = wr0Var;
        this.o = ta1Var;
        if (str != null) {
            if (am1.z2(str, ".")) {
                this.p = str;
            } else {
                this.p = ".".concat(str);
            }
        }
        u(ff1Var);
    }

    public static String z(long j) {
        if (j >= 1024) {
            return j < 1048576 ? dl1.m(new Object[]{dl1.m(new Object[]{Double.valueOf(j / 1024.0d)}, 1, "%.2f", "format(format, *args)")}, 1, "%sKB", "format(format, *args)") : j < 1073741824 ? dl1.m(new Object[]{dl1.m(new Object[]{Double.valueOf(j / 1048576.0d)}, 1, "%.2f", "format(format, *args)")}, 1, "%sMB", "format(format, *args)") : dl1.m(new Object[]{dl1.m(new Object[]{Double.valueOf(j / 1.073741824E9d)}, 1, "%.2f", "format(format, *args)")}, 1, "%sGB", "format(format, *args)");
        }
        return j + "B";
    }

    public final void A(ArrayList arrayList) {
        int i = this.f;
        uw.q2(arrayList, i != 1 ? i != 3 ? i != 4 ? new vz(15) : new uj(new vz(13), 2) : new vz(14) : new uj(new vz(12), 1));
    }

    @Override // a.wb1
    public final int c() {
        if (this.t) {
            ArrayList arrayList = this.i;
            return (arrayList != null ? arrayList.size() : 0) + 1;
        }
        ArrayList arrayList2 = this.i;
        if (arrayList2 != null) {
            return arrayList2.size();
        }
        return 0;
    }

    @Override // a.wb1
    public final int e(int i) {
        if (this.t && i == 0) {
            return 0;
        }
        return s(i).f154a ? 1 : 2;
    }

    @Override // a.wb1
    public final void h(RecyclerView recyclerView) {
        xk1.A(recyclerView, "recyclerView");
        this.w = recyclerView;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        wk wkVar = (wk) vc1Var;
        boolean z = this.t;
        TextView textView = wkVar.v;
        CompoundButton compoundButton = wkVar.x;
        TextView textView2 = wkVar.w;
        ImageView imageView = wkVar.u;
        if (z && i == 0) {
            textView.setText("...");
            textView2.setText("");
            imageView.setImageResource(R.drawable.folder);
            compoundButton.setVisibility(8);
            return;
        }
        ff1 s = s(i);
        textView.setText(s.b);
        compoundButton.setVisibility(this.A ? 0 : 8);
        compoundButton.setChecked(this.B.contains(s.c));
        int e = e(i);
        ym1 ym1Var = this.y;
        if (e == 1) {
            textView2.setText(q(s) + wkVar.f642a.getContext().getString(R.string.fs_child_count, Integer.valueOf(s.g)));
            ((zf0) ym1Var.a()).a2(s, imageView);
            return;
        }
        if (e != 2) {
            return;
        }
        textView2.setText(q(s) + z(s.d));
        imageView.setImageResource(R.drawable.file);
        ((zf0) ym1Var.a()).a2(s, imageView);
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(recyclerView.getContext()).inflate((i == 0 || i == 1) ? R.layout.list_item_dir : R.layout.list_item_file, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "view");
        return new wk(this, inflate);
    }

    @Override // a.wb1
    public final void l(RecyclerView recyclerView) {
        xk1.A(recyclerView, "recyclerView");
        if (this.w == recyclerView) {
            this.w = null;
        }
    }

    public final void p() {
        ArrayList arrayList = this.g;
        if (arrayList != null && this.h.length() != 0) {
            String str = this.h;
            Locale locale = Locale.getDefault();
            xk1.z(locale, "getDefault()");
            String lowerCase = str.toLowerCase(locale);
            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                String str2 = ((ff1) obj).b;
                Locale locale2 = Locale.getDefault();
                xk1.z(locale2, "getDefault()");
                String lowerCase2 = str2.toLowerCase(locale2);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (am1.d2(lowerCase2, lowerCase)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(arrayList2);
        }
        this.i = arrayList;
    }

    public final String q(ff1 ff1Var) {
        String str = ff1Var.f;
        if (str != null && str.length() != 0) {
            return dl1.k(new StringBuilder("-> "), ff1Var.f, "   ");
        }
        int i = this.f;
        if (i == 2) {
            return wk1.e(z(ff1Var.d), "   ");
        }
        if (i != 3) {
            return "";
        }
        long j = ff1Var.h;
        this.D.getClass();
        return mz.i(j).concat("   ");
    }

    public final String r() {
        ff1 ff1Var = this.n;
        if (ff1Var != null) {
            return ff1Var.c;
        }
        return null;
    }

    public final ff1 s(int i) {
        if (!this.t) {
            ArrayList arrayList = this.i;
            xk1.x(arrayList);
            Object obj = arrayList.get(i);
            xk1.z(obj, "{\n            filteredFiles!![position]\n        }");
            return (ff1) obj;
        }
        if (i == 0) {
            ff1 ff1Var = this.n;
            xk1.x(ff1Var);
            return nv1.s(ff1Var.a());
        }
        ArrayList arrayList2 = this.i;
        xk1.x(arrayList2);
        Object obj2 = arrayList2.get(i - 1);
        xk1.z(obj2, "{\n                filter…sition - 1]\n            }");
        return (ff1) obj2;
    }

    public final boolean t() {
        if (!this.t) {
            return false;
        }
        ff1 ff1Var = this.n;
        xk1.x(ff1Var);
        u(nv1.s(ff1Var.a()));
        this.x.remove(ff1Var.c);
        return true;
    }

    public final void u(ff1 ff1Var) {
        ff1 ff1Var2;
        RecyclerView recyclerView = this.w;
        if (recyclerView != null && (ff1Var2 = this.n) != null) {
            androidx.recyclerview.widget.a layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                View childAt = recyclerView.getChildAt(0);
                int top = childAt != null ? childAt.getTop() : 0;
                int W0 = linearLayoutManager.W0();
                if (W0 >= 0) {
                    this.x.put(ff1Var2.c, new y61(Integer.valueOf(W0), Integer.valueOf(top)));
                }
            }
        }
        this.h = "";
        this.B.clear();
        this.i = new ArrayList();
        this.t = false;
        f();
        if (ff1Var.g > 2000) {
            fq fqVar = Scene.e;
            String string = nv1.u().getString(R.string.fs_too_many_files);
            xk1.z(string, "Scene.context.getString(…string.fs_too_many_files)");
            nv1.Y(string, 0);
        }
        if (this.f == 2) {
            if (this.z.a(ff1Var.c) == null) {
                ta1 ta1Var = this.o;
                xk1.x(ta1Var);
                fq fqVar2 = Scene.e;
                String string2 = nv1.u().getString(R.string.loading);
                xk1.z(string2, "Scene.context.getString(R.string.loading)");
                ta1Var.b(string2);
            }
        }
        q30.K0(q30.b(za0.b), null, new zk(ff1Var, this, null), 3);
    }

    public final void v(ff1 ff1Var) {
        xk1.A(ff1Var, "file");
        this.z.c(-1);
        this.x.clear();
        u(nv1.s(ff1Var.c));
    }

    public final void w() {
        this.z.c(-1);
        ff1 ff1Var = this.n;
        if (ff1Var != null) {
            xk1.x(ff1Var);
            u(ff1Var);
        }
    }

    public final void x(int i, boolean z) {
        if (this.A) {
            if (this.t && i == 0) {
                return;
            }
            ff1 s = s(i);
            ArrayList arrayList = this.B;
            if (!z) {
                arrayList.remove(s.c);
            } else {
                if (arrayList.contains(s.c)) {
                    return;
                }
                arrayList.add(s.c);
            }
        }
    }

    public final void y(int i) {
        this.z.c(-1);
        this.f = i;
        if (i == 2) {
            ff1 ff1Var = this.n;
            xk1.x(ff1Var);
            u(ff1Var);
        } else {
            ArrayList arrayList = this.g;
            if (arrayList != null) {
                xk1.x(arrayList);
                A(arrayList);
                f();
            }
        }
    }
}
