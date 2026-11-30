package a;

import android.content.Context;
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
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ck extends BaseAdapter implements Filterable {
    public static final /* synthetic */ int k = 0;
    public final Context c;
    public final List d;
    public final boolean e;
    public k10 f;
    public ArrayList g;
    public final Object h;
    public final ArrayList i;
    public wr0 j;

    public ck(Context context, List list, List list2, boolean z) {
        xk1.A(list, "items");
        xk1.A(list2, "selectedItems");
        this.c = context;
        this.d = list;
        this.e = z;
        this.g = new ArrayList(list);
        this.h = new Object();
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((mj1) it.next());
        }
        this.i = arrayList;
        this.j = ak.f;
    }

    public final boolean[] a() {
        List list = this.d;
        ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(this.i.contains((mj1) it.next())));
        }
        return ww.N2(arrayList);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.g.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f == null) {
            this.f = new k10(this);
        }
        k10 k10Var = this.f;
        xk1.x(k10Var);
        return k10Var;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Object obj = this.g.get(i);
        xk1.z(obj, "filterItems[position]");
        return (mj1) obj;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        xk1.A(viewGroup, "parent");
        if (view == null) {
            view = View.inflate(this.c, this.e ? R.layout.item_multiple_chooser_item : R.layout.item_single_chooser_item, null);
        }
        xk1.x(view);
        Object obj = this.g.get(i);
        xk1.z(obj, "filterItems[position]");
        mj1 mj1Var = (mj1) obj;
        bk bkVar = new bk(this);
        bkVar.f49a = (TextView) view.findViewById(R.id.ItemTitle);
        bkVar.b = (TextView) view.findViewById(R.id.ItemDesc);
        bkVar.c = (ImageView) view.findViewById(R.id.ItemIcon);
        bkVar.d = (CompoundButton) view.findViewById(R.id.ItemCheckBox);
        view.setOnClickListener(new vh(this, mj1Var, bkVar, 2));
        TextView textView = (TextView) bkVar.f49a;
        if (textView != null) {
            textView.setText(mj1Var.f378a);
        }
        TextView textView2 = (TextView) bkVar.b;
        if (textView2 != null) {
            CharSequence charSequence = mj1Var.b;
            if (charSequence == null || charSequence.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(mj1Var.b);
            }
        }
        CompoundButton compoundButton = (CompoundButton) bkVar.d;
        if (compoundButton != null) {
            compoundButton.setChecked(this.i.contains(mj1Var));
        }
        return view;
    }
}
