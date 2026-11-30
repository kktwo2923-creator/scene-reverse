package a;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class mi extends wb1 implements bw0 {
    public final Context f;
    public final ArrayList g;
    public final pp h;
    public final ArrayList i;
    public final Drawable j;
    public boolean k;
    public String l;
    public final q01 m;
    public ha n;

    public mi(Context context, ArrayList arrayList) {
        xk1.A(context, "context");
        this.f = context;
        this.g = arrayList;
        this.h = new pp(context, 0, 6, 0);
        this.i = arrayList;
        Object obj = gz.f201a;
        this.j = ez.b(context, R.drawable.process_android);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.05f);
        new ColorMatrixColorFilter(colorMatrix);
        this.l = "android";
        this.m = new q01(context, false, 6);
    }

    @Override // a.bw0
    public final void a(int i) {
        this.g.remove(i);
        this.c.f(i, 1);
    }

    @Override // a.bw0
    public final void b(int i, int i2) {
        ArrayList arrayList = this.g;
        Object remove = arrayList.remove(i);
        xk1.z(remove, "apps.removeAt(fromPosition)");
        arrayList.add(i2, (AppInfo) remove);
        this.c.c(i, i2);
    }

    @Override // a.wb1
    public final int c() {
        return this.g.size();
    }

    @Override // a.wb1
    public final void i(vc1 vc1Var, int i) {
        ji jiVar = (ji) vc1Var;
        AppInfo p = p(i);
        String packageName = p.getPackageName();
        jiVar.u = packageName;
        ImageView imageView = jiVar.v;
        if (imageView != null) {
            if (xk1.g(p.getPackageName(), this.l) || this.k) {
                imageView.setAlpha(1.0f);
            } else {
                imageView.setAlpha(0.2f);
            }
        }
        int i2 = 1;
        if (xk1.g(p.getPackageName(), "plus")) {
            ImageView imageView2 = jiVar.v;
            xk1.x(imageView2);
            Context context = this.f;
            Object obj = gz.f201a;
            imageView2.setImageDrawable(ez.b(context, R.drawable.icon_add_app));
        } else {
            ImageView imageView3 = jiVar.v;
            xk1.x(imageView3);
            c00 c00Var = za0.b;
            li liVar = new li(this, p, packageName, jiVar, imageView3, null);
            if ((2 & 1) != 0) {
                c00Var = sd0.c;
            }
            int i3 = (2 & 2) != 0 ? 1 : 0;
            c00 O = q30.O(sd0.c, c00Var, true);
            j40 j40Var = za0.f763a;
            if (O != j40Var && O.g(mz.c) == null) {
                O = O.c(j40Var);
            }
            f zx0Var = i3 == 2 ? new zx0(O, liVar) : new sl1(O, true);
            zx0Var.S(i3, zx0Var, liVar);
        }
        jiVar.f642a.setOnClickListener(new bi(i, i2, this));
        jiVar.f642a.setOnLongClickListener(new ci(this, i, 1));
    }

    @Override // a.wb1
    public final vc1 k(RecyclerView recyclerView, int i) {
        xk1.A(recyclerView, "parent");
        View inflate = LayoutInflater.from(this.f).inflate(R.layout.list_item_app_icon_only, (ViewGroup) recyclerView, false);
        xk1.z(inflate, "convertView");
        ji jiVar = new ji(inflate);
        jiVar.v = (ImageView) inflate.findViewById(R.id.ItemIcon);
        return jiVar;
    }

    public final AppInfo p(int i) {
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            Object obj = arrayList.get(i);
            xk1.z(obj, "filterApps[position]");
            return (AppInfo) obj;
        }
        AppInfo item = AppInfo.getItem();
        item.setPackageName("plus");
        String string = this.f.getString(R.string.freezer_add);
        xk1.z(string, "context.getString(R.string.freezer_add)");
        item.setAppName(string);
        return item;
    }
}
