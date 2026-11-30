package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ii extends wb1 implements bw0, Filterable {
    public final Context f;
    public final ArrayList g;
    public final pp h;
    public di i;
    public ArrayList j;
    public final Object k;
    public boolean l;
    public ei m;
    public ei n;

    public ii(Context context, ArrayList arrayList) {
        xk1.A(arrayList, "apps");
        this.f = context;
        this.g = arrayList;
        int i = 0;
        this.h = new pp(context, i, 6, i);
        this.j = arrayList;
        this.k = new Object();
    }

    @Override // a.bw0
    public final void a(int i) {
        this.g.remove(i);
        this.c.f(i, 1);
    }

    @Override // a.bw0
    public final void b(int i, int i2) {
        try {
            if (i < c() && i2 < c()) {
                Object remove = this.j.remove(i);
                xk1.z(remove, "filterApps.removeAt(fromPosition)");
                this.j.add(i2, (AppInfo) remove);
                this.c.c(i, i2);
            }
        } catch (Exception unused) {
        }
    }

    @Override // a.wb1
    public final int c() {
        return this.l ? this.g.size() : this.j.size() + 1;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.i == null) {
            di diVar = new di();
            diVar.f108a = this;
            diVar.b = "";
            this.i = diVar;
        }
        di diVar2 = this.i;
        xk1.x(diVar2);
        return diVar2;
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        fi fiVar = (fi) vc1Var;
        AppInfo p = p(i);
        String packageName = p.getPackageName();
        fiVar.u = packageName;
        TextView textView = fiVar.v;
        xk1.x(textView);
        textView.setText(p.getAppName());
        ImageView imageView = fiVar.w;
        if (imageView != null) {
            Boolean bool = p.enabled;
            xk1.z(bool, "item.enabled");
            imageView.setAlpha((!bool.booleanValue() || p.suspended.booleanValue()) ? 0.3f : 1.0f);
        }
        int i2 = 0;
        if (xk1.g(p.getPackageName(), "plus")) {
            ImageView imageView2 = fiVar.w;
            xk1.x(imageView2);
            Context context = this.f;
            Object obj = gz.f201a;
            imageView2.setImageDrawable(ez.b(context, R.drawable.icon_add_app));
        } else {
            c00 c00Var = za0.b;
            hi hiVar = new hi(this, p, fiVar, fiVar, packageName, null);
            if ((2 & 1) != 0) {
                c00Var = sd0.c;
            }
            int i3 = (2 & 2) != 0 ? 1 : 0;
            c00 O = q30.O(sd0.c, c00Var, true);
            j40 j40Var = za0.f763a;
            if (O != j40Var && O.g(mz.c) == null) {
                O = O.c(j40Var);
            }
            f zx0Var = i3 == 2 ? new zx0(O, hiVar) : new sl1(O, true);
            zx0Var.S(i3, zx0Var, hiVar);
        }
        fiVar.f642a.setOnClickListener(new bi(i, i2, this));
        fiVar.f642a.setOnLongClickListener(new ci(this, i, i2));
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_freeze_app, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "convertView");
        fi fiVar = new fi(inflate);
        fiVar.v = (TextView) inflate.findViewById(R.id.ItemTitle);
        fiVar.w = (ImageView) inflate.findViewById(R.id.ItemIcon);
        return fiVar;
    }

    public final AppInfo p(int i) {
        if (this.l) {
            Object obj = this.g.get(i);
            xk1.z(obj, "apps.get(position)");
            return (AppInfo) obj;
        }
        if (i < this.j.size()) {
            Object obj2 = this.j.get(i);
            xk1.z(obj2, "filterApps[position]");
            return (AppInfo) obj2;
        }
        AppInfo item = AppInfo.getItem();
        item.setPackageName("plus");
        String string = this.f.getString(R.string.freezer_add);
        xk1.z(string, "context.getString(R.string.freezer_add)");
        item.setAppName(string);
        return item;
    }

    public final void q(boolean z) {
        di diVar;
        if (this.l != z) {
            this.l = z;
            if (!z && (diVar = this.i) != null) {
                diVar.filter(diVar.b);
            }
            f();
        }
    }
}
