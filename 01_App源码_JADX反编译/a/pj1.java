package a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class pj1 extends BaseAdapter {
    public final /* synthetic */ qj1 c;

    public pj1(qj1 qj1Var) {
        this.c = qj1Var;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.c.h.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return (mj1) this.c.h.get(i);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        String str;
        qj1 qj1Var = this.c;
        if (view == null) {
            view = LayoutInflater.from(qj1Var.g).inflate(R.layout.view_select_option, viewGroup, false);
        }
        mj1 mj1Var = (mj1) qj1Var.h.get(i);
        boolean z = true;
        if (!qj1Var.c ? i != qj1Var.i : (str = mj1Var.c) == null || !ww.v2(qj1Var.j, str)) {
            z = false;
        }
        TextView textView = (TextView) view.findViewById(R.id.select_option_label);
        ImageView imageView = (ImageView) view.findViewById(R.id.select_option_check);
        textView.setText(mj1Var.f378a);
        imageView.setVisibility(z ? 0 : 4);
        return view;
    }
}
