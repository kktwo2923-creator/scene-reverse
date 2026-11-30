package a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class il extends BaseAdapter {
    public final Context c;
    public final ArrayList d;

    public il(ActivitySwap activitySwap, ArrayList arrayList) {
        this.c = activitySwap;
        this.d = arrayList;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final HashMap getItem(int i) {
        return (HashMap) this.d.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        hl hlVar;
        if (view == null) {
            hlVar = new hl();
            view2 = View.inflate(this.c, R.layout.list_item_swap, null);
            hlVar.f215a = (TextView) view2.findViewById(R.id.itemPath);
            hlVar.b = (TextView) view2.findViewById(R.id.itemType);
            hlVar.c = (TextView) view2.findViewById(R.id.itemSize);
            hlVar.d = (TextView) view2.findViewById(R.id.itemUsed);
            hlVar.e = (TextView) view2.findViewById(R.id.itemPriority);
            view2.setTag(hlVar);
        } else {
            view2 = view;
            hlVar = (hl) view.getTag();
        }
        hlVar.f215a.setText((CharSequence) getItem(i).get("path"));
        hlVar.b.setText((CharSequence) getItem(i).get("type"));
        hlVar.c.setText((CharSequence) getItem(i).get("size"));
        hlVar.d.setText((CharSequence) getItem(i).get("used"));
        hlVar.e.setText((CharSequence) getItem(i).get("priority"));
        return view2;
    }
}
