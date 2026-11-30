package a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppConfig2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public final class cl extends BaseAdapter {
    public final Context c;
    public final String d;
    public final pp e;
    public final ArrayList f;
    public final HashMap g;

    public cl(ActivityAppConfig2 activityAppConfig2, ArrayList arrayList, String str) {
        this.c = activityAppConfig2;
        this.d = str;
        this.e = new pp(activityAppConfig2, 300, 4, 0);
        Locale locale = Locale.getDefault();
        xk1.z(locale, "getDefault()");
        String lowerCase = "".toLowerCase(locale);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (lowerCase.length() != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                AppInfo appInfo = (AppInfo) obj;
                String packageName = appInfo.getPackageName();
                Locale locale2 = Locale.getDefault();
                xk1.z(locale2, "getDefault()");
                String lowerCase2 = packageName.toLowerCase(locale2);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (!am1.d2(lowerCase2, lowerCase)) {
                    String appName = appInfo.getAppName();
                    Locale locale3 = Locale.getDefault();
                    xk1.z(locale3, "getDefault()");
                    String lowerCase3 = appName.toLowerCase(locale3);
                    xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                    if (!am1.d2(lowerCase3, lowerCase)) {
                        String obj2 = appInfo.path.toString();
                        Locale locale4 = Locale.getDefault();
                        xk1.z(locale4, "getDefault()");
                        String lowerCase4 = obj2.toLowerCase(locale4);
                        xk1.z(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                        if (am1.d2(lowerCase4, lowerCase)) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            arrayList = new ArrayList(arrayList2);
        }
        this.f = arrayList;
        HashMap hashMap = new HashMap();
        String str2 = a41.i;
        Context context = this.c;
        hashMap.put(str2, Integer.valueOf(context.getResources().getColor(R.color.color_powersave, context.getTheme())));
        String str3 = a41.l;
        Context context2 = this.c;
        hashMap.put(str3, Integer.valueOf(context2.getResources().getColor(R.color.color_balance, context2.getTheme())));
        String str4 = a41.j;
        Context context3 = this.c;
        hashMap.put(str4, Integer.valueOf(context3.getResources().getColor(R.color.color_performance, context3.getTheme())));
        String str5 = a41.k;
        Context context4 = this.c;
        hashMap.put(str5, Integer.valueOf(context4.getResources().getColor(R.color.color_fast, context4.getTheme())));
        hashMap.put(a41.o, -7829368);
        this.g = hashMap;
    }

    public final void a(View view, int i) {
        int i2;
        ArrayList arrayList = this.f;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        AppInfo appInfo = (AppInfo) obj;
        TextView textView = (TextView) view.findViewById(R.id.ItemTitle);
        TextView textView2 = (TextView) view.findViewById(R.id.ItemSummary);
        TextView textView3 = (TextView) view.findViewById(R.id.ItemDesc);
        ImageView imageView = (ImageView) view.findViewById(R.id.ItemIcon);
        if (textView != null) {
            textView.setText(appInfo.getAppName());
        }
        xk1.x(imageView);
        imageView.setTag(Integer.valueOf(i));
        q30.K0(q30.b(za0.b), null, new bl(this, appInfo, imageView, i, null), 3);
        CharSequence charSequence = appInfo.stateTags;
        if (charSequence != null) {
            if (textView2 != null) {
                String obj2 = charSequence.toString();
                HashMap hashMap = this.g;
                if (hashMap.containsKey(obj2)) {
                    Object obj3 = hashMap.get(obj2);
                    xk1.x(obj3);
                    i2 = ((Number) obj3).intValue();
                } else {
                    if (obj2.length() == 0) {
                        String str = this.d;
                        if (hashMap.containsKey(str)) {
                            Object obj4 = hashMap.get(str);
                            xk1.x(obj4);
                            i2 = ((Number) obj4).intValue();
                        }
                    }
                    i2 = -7829368;
                }
                textView2.setTextColor(i2);
                textView2.setVisibility(0);
                ql qlVar = a41.c;
                textView2.setText(ga1.o(obj2));
            }
        } else if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (textView3 != null) {
            textView3.setText(appInfo.desc);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        ArrayList arrayList = this.f;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        return (AppInfo) obj;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        xk1.A(viewGroup, "parent");
        if (view == null) {
            view = View.inflate(this.c, R.layout.list_item_scene_app, null);
        }
        xk1.x(view);
        a(view, i);
        return view;
    }
}
