package a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class wx1 extends BaseAdapter {
    public final Context c;
    public final pp d;
    public final String e = "";
    public final ArrayList f;

    public wx1(ActivityAppXposedConfig activityAppXposedConfig, ArrayList arrayList) {
        this.c = activityAppXposedConfig;
        this.d = new pp(activityAppXposedConfig, 300, 4, 0);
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
    }

    public final void a(View view, int i) {
        ArrayList arrayList = this.f;
        xk1.x(arrayList);
        Object obj = arrayList.get(i);
        xk1.z(obj, "list!![position]");
        AppInfo appInfo = (AppInfo) obj;
        TextView textView = (TextView) view.findViewById(R.id.ItemTitle);
        TextView textView2 = (TextView) view.findViewById(R.id.ItemDesc);
        ImageView imageView = (ImageView) view.findViewById(R.id.ItemIcon);
        if (textView != null) {
            String appName = appInfo.getAppName();
            SpannableString spannableString = new SpannableString(appName);
            String str = this.e;
            if (str.length() != 0) {
                Locale locale = Locale.getDefault();
                xk1.z(locale, "getDefault()");
                String lowerCase = appName.toLowerCase(locale);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                Locale locale2 = Locale.getDefault();
                xk1.z(locale2, "getDefault()");
                String lowerCase2 = str.toLowerCase(locale2);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                int j2 = am1.j2(lowerCase, lowerCase2, 0, false, 6);
                if (j2 >= 0) {
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, str.length() + j2, 33);
                }
            }
            textView.setText(spannableString);
        }
        Drawable a2 = this.d.a2(appInfo);
        xk1.x(imageView);
        if (a2 != null) {
            imageView.setImageDrawable(a2);
        }
        CharSequence charSequence = appInfo.desc;
        if (charSequence == null || charSequence.length() == 0) {
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
        } else {
            if (textView2 != null) {
                textView2.setText(appInfo.desc);
            }
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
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
            view = View.inflate(this.c, R.layout.list_item_xposed_app, null);
        }
        xk1.x(view);
        a(view, i);
        return view;
    }
}
