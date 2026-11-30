package a;

import android.content.Context;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ai extends BaseAdapter implements Filterable {
    public static final /* synthetic */ int l = 0;
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public n50 f;
    public k10 g;
    public ArrayList h;
    public final Object i = new Object();
    public final hz j = q30.b(new gm1(null).c(za0.b));
    public final LruCache k = new LruCache(100);

    public ai(Context context, ArrayList arrayList, boolean z) {
        this.c = context;
        this.d = arrayList;
        this.e = z;
        this.h = arrayList;
        ArrayList arrayList2 = this.h;
        if (arrayList2.size() > 1) {
            uw.q2(arrayList2, new vz(6));
        }
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.d) {
            if (((wh) obj).getSelected()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.h.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.g == null) {
            this.g = new k10(this);
        }
        k10 k10Var = this.g;
        xk1.x(k10Var);
        return k10Var;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Object obj = this.h.get(i);
        xk1.z(obj, "filterApps[position]");
        return (wh) obj;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        xk1.z(this.h.get(i), "filterApps[position]");
        return ((wh) r3).getPackageName().hashCode();
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        xh xhVar;
        xk1.A(viewGroup, "parent");
        int i2 = 0;
        if (view == null) {
            view = LayoutInflater.from(this.c).inflate(this.e ? R.layout.app_multiple_chooser_item : R.layout.app_single_chooser_item, viewGroup, false);
        }
        xk1.x(view);
        Object obj = this.h.get(i);
        xk1.z(obj, "filterApps[position]");
        wh whVar = (wh) obj;
        if (view.getTag() != null) {
            Object tag = view.getTag();
            xk1.y(tag, "null cannot be cast to non-null type com.omarea.common.ui.AdapterAppChooser.ViewHolder");
            xhVar = (xh) tag;
        } else {
            xhVar = new xh();
            xhVar.f712a = (TextView) view.findViewById(R.id.ItemTitle);
            xhVar.b = (TextView) view.findViewById(R.id.ItemDesc);
            xhVar.c = (ImageView) view.findViewById(R.id.ItemIcon);
            xhVar.d = (CompoundButton) view.findViewById(R.id.ItemCheckBox);
            view.setTag(xhVar);
        }
        String packageName = whVar.getPackageName();
        view.setOnClickListener(new vh(this, whVar, xhVar, i2));
        TextView textView = xhVar.f712a;
        if (textView != null) {
            textView.setText(whVar.getAppName());
        }
        TextView textView2 = xhVar.b;
        if (textView2 != null) {
            textView2.setText(whVar.getPackageName());
        }
        CompoundButton compoundButton = xhVar.d;
        if (compoundButton != null) {
            compoundButton.setChecked(whVar.getSelected());
        }
        ImageView imageView = xhVar.c;
        xk1.x(imageView);
        imageView.setTag(packageName);
        q30.K0(this.j, null, new zh(this, whVar, imageView, packageName, null), 3);
        return view;
    }
}
