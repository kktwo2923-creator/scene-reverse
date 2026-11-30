package a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class qi extends BaseAdapter {
    public static final /* synthetic */ int j = 0;
    public final String c;
    public final boolean d;
    public final ArrayList e;
    public final pp f;
    public final mz g;
    public final HashMap h;
    public oi i;

    public qi(Context context, ArrayList arrayList, String str, boolean z) {
        xk1.A(context, "context");
        xk1.A(arrayList, "apps");
        xk1.A(str, "keywords");
        this.c = str;
        this.d = z;
        this.f = new pp(context, 256, 4, 0);
        this.g = new mz();
        this.h = new HashMap();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (lowerCase.length() != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                AppInfo appInfo = (AppInfo) obj;
                String packageName = appInfo.getPackageName();
                Locale locale = Locale.ROOT;
                String lowerCase2 = packageName.toLowerCase(locale);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!am1.d2(lowerCase2, lowerCase)) {
                    String lowerCase3 = appInfo.getAppName().toLowerCase(locale);
                    xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (!am1.d2(lowerCase3, lowerCase)) {
                        String lowerCase4 = appInfo.path.toString().toLowerCase(locale);
                        xk1.z(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (am1.d2(lowerCase4, lowerCase)) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            arrayList = new ArrayList(arrayList2);
        }
        uw.q2(arrayList, new bl0(2));
        this.e = arrayList;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.h.put(Integer.valueOf(i), Boolean.valueOf(((AppInfo) this.e.get(i)).stateTags != null && ((AppInfo) this.e.get(i)).getSelected()));
        }
    }

    public final boolean a() {
        Iterator it = this.h.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                i++;
            }
        }
        ArrayList arrayList = this.e;
        xk1.x(arrayList);
        return i == arrayList.size();
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AppInfo getItem(int i) {
        ArrayList arrayList = this.e;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        return (AppInfo) obj;
    }

    public final ArrayList c() {
        HashMap hashMap = this.h;
        Set keySet = hashMap.keySet();
        xk1.z(keySet, "states.keys");
        ArrayList<Integer> arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (xk1.g(hashMap.get((Integer) obj), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : arrayList) {
            xk1.z(num, "it");
            arrayList2.add(getItem(num.intValue()));
        }
        return arrayList2.isEmpty() ? new ArrayList() : arrayList2;
    }

    public final boolean d() {
        HashMap hashMap = this.h;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public final void e(boolean z) {
        HashMap hashMap = this.h;
        for (Map.Entry entry : hashMap.entrySet()) {
            hashMap.put(entry.getKey(), Boolean.valueOf(z));
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        CheckBox checkBox;
        xk1.A(viewGroup, "parent");
        Context context = viewGroup.getContext();
        if (view == null) {
            this.i = new oi();
            view = View.inflate(context, R.layout.list_item_app, null);
            oi oiVar = this.i;
            if (oiVar != null) {
                xk1.x(view);
                oiVar.f437a = (TextView) view.findViewById(R.id.ItemTitle);
                oiVar.e = (TextView) view.findViewById(R.id.ItemEnabledStateText);
                oiVar.d = (TextView) view.findViewById(R.id.ItemText);
                oiVar.c = (ImageView) view.findViewById(R.id.ItemIcon);
                oiVar.b = (CheckBox) view.findViewById(R.id.select_state);
                ImageView imageView = oiVar.c;
                xk1.x(imageView);
                imageView.setTag(getItem(i).getPackageName());
            }
            view.setTag(this.i);
        } else {
            Object tag = view.getTag();
            xk1.y(tag, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppList.ViewHolder");
            this.i = (oi) tag;
        }
        oi oiVar2 = this.i;
        if (oiVar2 != null) {
            AppInfo item = getItem(i);
            TextView textView = oiVar2.f437a;
            String str = this.c;
            mz mzVar = this.g;
            if (textView != null) {
                String appName = item.getAppName();
                mzVar.getClass();
                textView.setText(mz.F(appName, str));
            }
            TextView textView2 = oiVar2.d;
            if (textView2 != null) {
                String packageName = item.getPackageName();
                mzVar.getClass();
                textView2.setText(mz.F(packageName, str));
            }
            ImageView imageView2 = oiVar2.c;
            xk1.x(imageView2);
            imageView2.setTag(Integer.valueOf(i));
            q30.K0(q30.b(za0.b), null, new pi(this, item, imageView2, i, null), 3);
            TextView textView3 = oiVar2.e;
            if (textView3 != null) {
                CharSequence charSequence = item.stateTags;
                if (charSequence == null || charSequence.length() == 0) {
                    textView3.setText("");
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(item.stateTags);
                    textView3.setVisibility(0);
                }
            }
            CheckBox checkBox2 = oiVar2.b;
            if (checkBox2 != null) {
                checkBox2.setOnCheckedChangeListener(new ni(i, 0, this));
            }
            CheckBox checkBox3 = oiVar2.b;
            if (checkBox3 != null) {
                checkBox3.setChecked(xk1.g(this.h.get(Integer.valueOf(i)), Boolean.TRUE));
            }
            if (this.d && (checkBox = oiVar2.b) != null) {
                checkBox.setVisibility(8);
            }
        }
        return view;
    }
}
