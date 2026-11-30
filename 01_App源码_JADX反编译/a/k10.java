package a;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class k10 extends Filter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f299a = 1;
    public final Object b;

    public k10(ai aiVar) {
        xk1.A(aiVar, "adapter");
        this.b = aiVar;
    }

    public k10(ck ckVar) {
        xk1.A(ckVar, "adapter");
        this.b = ckVar;
    }

    public k10(dk dkVar) {
        xk1.A(dkVar, "adapter");
        this.b = dkVar;
    }

    public k10(hk hkVar) {
        this.b = hkVar;
    }

    public k10(j10 j10Var) {
        this.b = j10Var;
    }

    private Filter.FilterResults a(CharSequence charSequence) {
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (charSequence == null || (str = charSequence.toString()) == null) {
            str = "";
        }
        if (str.length() == 0) {
            synchronized (((ai) this.b).i) {
                arrayList2 = new ArrayList(((ai) this.b).d);
            }
            filterResults.values = arrayList2;
            filterResults.count = arrayList2.size();
        } else {
            Locale locale = Locale.ROOT;
            String l = dl1.l(locale, "ROOT", str, locale, "this as java.lang.String).toLowerCase(locale)");
            synchronized (((ai) this.b).i) {
                arrayList = new ArrayList(((ai) this.b).d);
            }
            ArrayList a2 = ((ai) this.b).a();
            int size = arrayList.size();
            ArrayList arrayList3 = new ArrayList();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                xk1.z(obj, "values[i]");
                wh whVar = (wh) obj;
                if (a2.contains(whVar)) {
                    arrayList3.add(whVar);
                } else {
                    String appName = whVar.getAppName();
                    Locale locale2 = Locale.ROOT;
                    String l2 = dl1.l(locale2, "ROOT", appName, locale2, "this as java.lang.String).toLowerCase(locale)");
                    String lowerCase = whVar.getPackageName().toLowerCase(locale2);
                    xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (b(l2, l)) {
                        arrayList3.add(whVar);
                    } else if (b(lowerCase, l)) {
                        arrayList3.add(whVar);
                    }
                }
            }
            filterResults.values = arrayList3;
            filterResults.count = arrayList3.size();
        }
        return filterResults;
    }

    public static boolean b(String str, String str2) {
        List list;
        Collection collection;
        if (am1.d2(str, str2)) {
            return true;
        }
        Pattern compile = Pattern.compile(" ");
        xk1.z(compile, "compile(pattern)");
        am1.u2(0);
        Matcher matcher = compile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i = 0;
            do {
                arrayList.add(str.subSequence(i, matcher.start()).toString());
                i = matcher.end();
            } while (matcher.find());
            arrayList.add(str.subSequence(i, str.length()).toString());
            list = arrayList;
        } else {
            list = xk1.D0(str.toString());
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
        for (String str3 : (String[]) collection.toArray(new String[0])) {
            if (am1.d2(str3, str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        switch (this.f299a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((em1) ((j10) this.b)).c((Cursor) obj);
            default:
                return super.convertResultToString(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b8  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String charSequence2;
        Cursor cursor;
        String str;
        ArrayList arrayList;
        String str2;
        List list;
        Collection collection;
        int length;
        int i;
        String obj;
        ArrayList arrayList2;
        String str3;
        ArrayList arrayList3;
        String lowerCase;
        List list2;
        Collection collection2;
        int length2;
        int i2;
        ArrayList arrayList4;
        int i3 = 10;
        switch (this.f299a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                em1 em1Var = (em1) ((j10) this.b);
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    em1Var.getClass();
                    charSequence2 = charSequence.toString();
                }
                SearchView searchView = em1Var.m;
                if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
                    try {
                        cursor = em1Var.g(em1Var.n, charSequence2);
                    } catch (RuntimeException e) {
                        Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
                    }
                    if (cursor != null) {
                        cursor.getCount();
                        Filter.FilterResults filterResults = new Filter.FilterResults();
                        if (cursor == null) {
                            filterResults.count = cursor.getCount();
                            filterResults.values = cursor;
                        } else {
                            filterResults.count = 0;
                            filterResults.values = null;
                        }
                        return filterResults;
                    }
                }
                cursor = null;
                Filter.FilterResults filterResults2 = new Filter.FilterResults();
                if (cursor == null) {
                }
                return filterResults2;
            case 1:
                return a(charSequence);
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                Filter.FilterResults filterResults3 = new Filter.FilterResults();
                if (charSequence == null || (str = charSequence.toString()) == null) {
                    str = "";
                }
                if (str.length() == 0) {
                    synchronized (((dk) this.b).i) {
                        arrayList2 = new ArrayList(((dk) this.b).d);
                    }
                    filterResults3.values = arrayList2;
                    filterResults3.count = arrayList2.size();
                } else {
                    Locale locale = Locale.ENGLISH;
                    String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
                    synchronized (((dk) this.b).i) {
                        arrayList = new ArrayList(((dk) this.b).d);
                    }
                    ArrayList a2 = ((dk) this.b).a();
                    int size = arrayList.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int i4 = 0; i4 < size; i4++) {
                        Object obj2 = arrayList.get(i4);
                        xk1.z(obj2, "values[i]");
                        mj1 mj1Var = (mj1) obj2;
                        if (a2.contains(mj1Var)) {
                            arrayList5.add(mj1Var);
                        } else {
                            CharSequence charSequence3 = mj1Var.f378a;
                            if (charSequence3 == null || (obj = charSequence3.toString()) == null) {
                                str2 = "";
                            } else {
                                Locale locale2 = Locale.ENGLISH;
                                str2 = dl1.l(locale2, "ENGLISH", obj, locale2, "this as java.lang.String).toLowerCase(locale)");
                            }
                            if (am1.d2(str2, l)) {
                                arrayList5.add(mj1Var);
                            } else {
                                Pattern compile = Pattern.compile(" ");
                                xk1.z(compile, "compile(pattern)");
                                am1.u2(0);
                                Matcher matcher = compile.matcher(str2);
                                if (matcher.find()) {
                                    ArrayList arrayList6 = new ArrayList(10);
                                    int i5 = 0;
                                    do {
                                        arrayList6.add(str2.subSequence(i5, matcher.start()).toString());
                                        i5 = matcher.end();
                                    } while (matcher.find());
                                    arrayList6.add(str2.subSequence(i5, str2.length()).toString());
                                    list = arrayList6;
                                } else {
                                    list = xk1.D0(str2.toString());
                                }
                                if (!list.isEmpty()) {
                                    ListIterator listIterator = list.listIterator(list.size());
                                    while (listIterator.hasPrevious()) {
                                        if (((String) listIterator.previous()).length() != 0) {
                                            collection = ww.M2(list, listIterator.nextIndex() + 1);
                                            String[] strArr = (String[]) collection.toArray(new String[0]);
                                            length = strArr.length;
                                            i = 0;
                                            while (true) {
                                                if (i >= length) {
                                                    break;
                                                }
                                                if (am1.d2(strArr[i], l)) {
                                                    arrayList5.add(mj1Var);
                                                } else {
                                                    i++;
                                                }
                                            }
                                        }
                                    }
                                }
                                collection = ud0.c;
                                String[] strArr2 = (String[]) collection.toArray(new String[0]);
                                length = strArr2.length;
                                i = 0;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                        }
                    }
                    filterResults3.values = arrayList5;
                    filterResults3.count = arrayList5.size();
                }
                return filterResults3;
            case 3:
                Filter.FilterResults filterResults4 = new Filter.FilterResults();
                if (charSequence == null || (str3 = charSequence.toString()) == null) {
                    str3 = "";
                }
                if (str3.length() == 0) {
                    synchronized (((ck) this.b).h) {
                        arrayList4 = new ArrayList(((ck) this.b).d);
                    }
                    filterResults4.values = arrayList4;
                    filterResults4.count = arrayList4.size();
                } else {
                    String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                    xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    synchronized (((ck) this.b).h) {
                        arrayList3 = new ArrayList(((ck) this.b).d);
                    }
                    ArrayList arrayList7 = ((ck) this.b).i;
                    int size2 = arrayList3.size();
                    ArrayList arrayList8 = new ArrayList();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj3 = arrayList3.get(i6);
                        xk1.z(obj3, "values[i]");
                        mj1 mj1Var2 = (mj1) obj3;
                        CharSequence charSequence4 = mj1Var2.f378a;
                        if (charSequence4 == null) {
                            lowerCase = "";
                        } else {
                            lowerCase = charSequence4.toString().toLowerCase(Locale.ROOT);
                            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        }
                        if (arrayList7.contains(mj1Var2)) {
                            arrayList8.add(mj1Var2);
                        } else if (am1.d2(lowerCase, lowerCase2)) {
                            arrayList8.add(mj1Var2);
                        } else {
                            Pattern compile2 = Pattern.compile(" ");
                            xk1.z(compile2, "compile(pattern)");
                            am1.u2(0);
                            Matcher matcher2 = compile2.matcher(lowerCase);
                            if (matcher2.find()) {
                                ArrayList arrayList9 = new ArrayList(i3);
                                int i7 = 0;
                                do {
                                    arrayList9.add(lowerCase.subSequence(i7, matcher2.start()).toString());
                                    i7 = matcher2.end();
                                } while (matcher2.find());
                                arrayList9.add(lowerCase.subSequence(i7, lowerCase.length()).toString());
                                list2 = arrayList9;
                            } else {
                                list2 = xk1.D0(lowerCase.toString());
                            }
                            if (!list2.isEmpty()) {
                                ListIterator listIterator2 = list2.listIterator(list2.size());
                                while (listIterator2.hasPrevious()) {
                                    if (((String) listIterator2.previous()).length() != 0) {
                                        collection2 = ww.M2(list2, listIterator2.nextIndex() + 1);
                                        String[] strArr3 = (String[]) collection2.toArray(new String[0]);
                                        length2 = strArr3.length;
                                        i2 = 0;
                                        while (true) {
                                            if (i2 >= length2) {
                                                break;
                                            }
                                            if (am1.d2(strArr3[i2], lowerCase2)) {
                                                arrayList8.add(mj1Var2);
                                            } else {
                                                i2++;
                                            }
                                        }
                                    }
                                }
                            }
                            collection2 = ud0.c;
                            String[] strArr32 = (String[]) collection2.toArray(new String[0]);
                            length2 = strArr32.length;
                            i2 = 0;
                            while (true) {
                                if (i2 >= length2) {
                                    break;
                                }
                                i2++;
                            }
                        }
                        i6++;
                        i3 = 10;
                    }
                    filterResults4.values = arrayList8;
                    filterResults4.count = arrayList8.size();
                }
                return filterResults4;
            default:
                ArrayList arrayList10 = ((hk) this.b).g;
                ArrayList arrayList11 = new ArrayList();
                for (Object obj4 : arrayList10) {
                    c41 c41Var = (c41) obj4;
                    if (charSequence != null && charSequence.length() != 0) {
                        String id = c41Var.getId();
                        Locale locale3 = Locale.ENGLISH;
                        if (!am1.d2(dl1.l(locale3, "ENGLISH", id, locale3, "this as java.lang.String).toLowerCase(locale)"), charSequence)) {
                            String name = c41Var.getName();
                            if (name != null) {
                                String lowerCase3 = name.toLowerCase(locale3);
                                xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                                if (am1.d2(lowerCase3, charSequence)) {
                                }
                            }
                            String description = c41Var.getDescription();
                            if (description != null) {
                                String lowerCase4 = description.toLowerCase(locale3);
                                xk1.z(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                                if (am1.d2(lowerCase4, charSequence)) {
                                }
                            }
                            String author = c41Var.getAuthor();
                            if (author != null) {
                                String lowerCase5 = author.toLowerCase(locale3);
                                xk1.z(lowerCase5, "this as java.lang.String).toLowerCase(locale)");
                                if (am1.d2(lowerCase5, charSequence)) {
                                }
                            }
                        }
                    }
                    arrayList11.add(obj4);
                }
                Filter.FilterResults filterResults5 = new Filter.FilterResults();
                filterResults5.values = arrayList11;
                filterResults5.count = arrayList11.size();
                return filterResults5;
        }
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        switch (this.f299a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                j10 j10Var = (j10) this.b;
                Cursor cursor = ((i10) j10Var).e;
                Object obj = filterResults.values;
                if (obj != null && obj != cursor) {
                    ((em1) j10Var).b((Cursor) obj);
                    break;
                }
                break;
            case 1:
                ai aiVar = (ai) this.b;
                xk1.x(filterResults);
                Object obj2 = filterResults.values;
                xk1.y(obj2, "null cannot be cast to non-null type java.util.ArrayList<com.omarea.common.ui.AdapterAppChooser.AppInfo>");
                aiVar.getClass();
                aiVar.h = (ArrayList) obj2;
                if (filterResults.count <= 0) {
                    ((ai) this.b).notifyDataSetInvalidated();
                    break;
                } else {
                    ((ai) this.b).notifyDataSetChanged();
                    break;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                dk dkVar = (dk) this.b;
                xk1.x(filterResults);
                Object obj3 = filterResults.values;
                xk1.y(obj3, "null cannot be cast to non-null type java.util.ArrayList<com.omarea.common.model.SelectItem>{ kotlin.collections.TypeAliasesKt.ArrayList<com.omarea.common.model.SelectItem> }");
                dkVar.getClass();
                dkVar.h = (ArrayList) obj3;
                if (filterResults.count <= 0) {
                    ((dk) this.b).notifyDataSetInvalidated();
                    break;
                } else {
                    ((dk) this.b).notifyDataSetChanged();
                    break;
                }
            case 3:
                ck ckVar = (ck) this.b;
                xk1.x(filterResults);
                Object obj4 = filterResults.values;
                xk1.y(obj4, "null cannot be cast to non-null type java.util.ArrayList<com.omarea.common.model.SelectItem>{ kotlin.collections.TypeAliasesKt.ArrayList<com.omarea.common.model.SelectItem> }");
                ckVar.getClass();
                ckVar.g = (ArrayList) obj4;
                if (filterResults.count <= 0) {
                    ((ck) this.b).notifyDataSetInvalidated();
                    break;
                } else {
                    ((ck) this.b).notifyDataSetChanged();
                    break;
                }
            default:
                hk hkVar = (hk) this.b;
                Object obj5 = filterResults != null ? filterResults.values : null;
                if (obj5 == null) {
                    obj5 = new ArrayList();
                }
                hkVar.i = (ArrayList) obj5;
                ((hk) this.b).f();
                break;
        }
    }
}
