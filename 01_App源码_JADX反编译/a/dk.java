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

/* loaded from: classes.dex */
public final class dk extends BaseAdapter implements Filterable {
    public static final /* synthetic */ int l = 0;
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public y80 f;
    public k10 g;
    public ArrayList h;
    public final Object i = new Object();
    public wr0 j = ak.e;
    public wr0 k;

    public dk(Context context, ArrayList arrayList, boolean z) {
        this.c = context;
        this.d = arrayList;
        this.e = z;
        this.h = arrayList;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.d) {
            if (((mj1) obj).d) {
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
        Object obj = this.h.get(i);
        xk1.z(obj, "filterItems[position]");
        mj1 mj1Var = (mj1) obj;
        pn pnVar = new pn();
        pnVar.f = this;
        pnVar.f467a = (TextView) view.findViewById(R.id.ItemTitle);
        pnVar.b = (TextView) view.findViewById(R.id.ItemDesc);
        pnVar.c = (ImageView) view.findViewById(R.id.ItemIcon);
        pnVar.d = (CompoundButton) view.findViewById(R.id.ItemCheckBox);
        pnVar.e = view.findViewById(R.id.ItemDelete);
        view.setOnClickListener(new vh(this, mj1Var, pnVar, 1));
        TextView textView = (TextView) pnVar.f467a;
        if (textView != null) {
            textView.setText(mj1Var.f378a);
        }
        TextView textView2 = (TextView) pnVar.b;
        if (textView2 != null) {
            CharSequence charSequence = mj1Var.b;
            if (charSequence == null || charSequence.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(mj1Var.b);
            }
        }
        CompoundButton compoundButton = (CompoundButton) pnVar.d;
        if (compoundButton != null) {
            compoundButton.setChecked(mj1Var.d);
        }
        View view2 = (View) pnVar.e;
        if (view2 != null) {
            view2.setOnClickListener(new zj(this, 0, mj1Var));
            view2.setVisibility(this.k != null ? 0 : 8);
        }
        return view;
    }
}
