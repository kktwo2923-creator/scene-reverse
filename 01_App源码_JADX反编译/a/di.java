package a;

import android.widget.Filter;
import com.omarea.model.AppInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class di extends Filter {

    /* renamed from: a, reason: collision with root package name */
    public ii f108a;
    public CharSequence b;

    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        ArrayList arrayList;
        List list;
        Collection collection;
        ArrayList arrayList2;
        Filter.FilterResults filterResults = new Filter.FilterResults();
        String obj = charSequence == null ? "" : charSequence.toString();
        if (obj.length() == 0) {
            synchronized (this.f108a.k) {
                arrayList2 = new ArrayList(this.f108a.g);
            }
            filterResults.values = arrayList2;
            filterResults.count = arrayList2.size();
        } else {
            Locale locale = Locale.getDefault();
            xk1.z(locale, "getDefault()");
            String lowerCase = obj.toLowerCase(locale);
            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            synchronized (this.f108a.k) {
                arrayList = new ArrayList(this.f108a.g);
            }
            int size = arrayList.size();
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < size; i++) {
                Object obj2 = arrayList.get(i);
                xk1.z(obj2, "values[i]");
                AppInfo appInfo = (AppInfo) obj2;
                String appName = appInfo.getAppName();
                Locale locale2 = Locale.getDefault();
                xk1.z(locale2, "getDefault()");
                String lowerCase2 = appName.toLowerCase(locale2);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (am1.d2(lowerCase2, lowerCase)) {
                    arrayList3.add(appInfo);
                } else {
                    Pattern compile = Pattern.compile(" ");
                    xk1.z(compile, "compile(pattern)");
                    am1.u2(0);
                    Matcher matcher = compile.matcher(lowerCase2);
                    if (matcher.find()) {
                        ArrayList arrayList4 = new ArrayList(10);
                        int i2 = 0;
                        do {
                            arrayList4.add(lowerCase2.subSequence(i2, matcher.start()).toString());
                            i2 = matcher.end();
                        } while (matcher.find());
                        arrayList4.add(lowerCase2.subSequence(i2, lowerCase2.length()).toString());
                        list = arrayList4;
                    } else {
                        list = xk1.D0(lowerCase2.toString());
                    }
                    if (!list.isEmpty()) {
                        ListIterator listIterator = list.listIterator(list.size());
                        while (listIterator.hasPrevious()) {
                            if (((String) listIterator.previous()).length() != 0) {
                                collection = ww.M2(list, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                    }
                    collection = ud0.c;
                    String[] strArr = (String[]) collection.toArray(new String[0]);
                    int length = strArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        }
                        if (am1.d2(strArr[i3], lowerCase)) {
                            arrayList3.add(appInfo);
                            break;
                        }
                        i3++;
                    }
                }
            }
            filterResults.values = arrayList3;
            filterResults.count = arrayList3.size();
        }
        this.b = charSequence;
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        xk1.x(filterResults);
        Object obj = filterResults.values;
        xk1.y(obj, "null cannot be cast to non-null type java.util.ArrayList<com.omarea.model.AppInfo>{ kotlin.collections.TypeAliasesKt.ArrayList<com.omarea.model.AppInfo> }");
        ii iiVar = this.f108a;
        iiVar.getClass();
        iiVar.j = (ArrayList) obj;
        iiVar.f();
    }
}
