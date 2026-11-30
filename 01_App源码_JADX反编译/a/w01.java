package a;

import android.database.sqlite.SQLiteDatabase;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class w01 extends om1 implements as0 {
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ sn h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w01(ArrayList arrayList, sn snVar, kz kzVar) {
        super(2, kzVar);
        this.g = arrayList;
        this.h = snVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w01(this.g, this.h, kzVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            String propUrl = ((b41) it.next()).getPropUrl();
            sn snVar = this.h;
            snVar.getClass();
            c41 c41Var = null;
            try {
                URLConnection openConnection = new URL(propUrl).openConnection();
                openConnection.setConnectTimeout(1000);
                openConnection.setConnectTimeout(5000);
                openConnection.connect();
                InputStream inputStream = openConnection.getInputStream();
                xk1.z(inputStream, "connection.getInputStream()");
                List<String> w2 = am1.w2(new String(xk1.Y0(inputStream), gv.f197a), new String[]{"\n"}, 0, 6);
                c41 c41Var2 = new c41();
                for (String str : w2) {
                    int j2 = am1.j2(str, "=", 0, false, 6);
                    if (j2 > 0) {
                        String substring = str.substring(0, j2);
                        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String substring2 = str.substring(j2 + 1);
                        xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                        String obj2 = am1.D2(substring2).toString();
                        switch (substring.hashCode()) {
                            case -1854767153:
                                if (substring.equals("support")) {
                                    c41Var2.setSupport(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case -1724546052:
                                if (substring.equals("description")) {
                                    c41Var2.setDescription(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case -1406328437:
                                if (substring.equals("author")) {
                                    c41Var2.setAuthor(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case -1326167441:
                                if (substring.equals("donate")) {
                                    c41Var2.setDonate(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case -1321546630:
                                if (substring.equals("template")) {
                                    c41Var2.setTemplate(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case 3355:
                                if (substring.equals("id")) {
                                    c41Var2.setId(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case 3373707:
                                if (substring.equals("name")) {
                                    c41Var2.setName(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case 351608024:
                                if (substring.equals("version")) {
                                    c41Var2.setVersionName(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case 688591589:
                                if (substring.equals("versionCode")) {
                                    c41Var2.setVersionCode(obj2);
                                    break;
                                } else {
                                    break;
                                }
                            case 688906115:
                                if (substring.equals("versionName")) {
                                    c41Var2.setVersionName(obj2);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                if (c41Var2.getId().length() > 0) {
                    c41Var = c41Var2;
                }
            } catch (Exception unused) {
            }
            if (c41Var != null) {
                g3 g3Var = (g3) snVar.e;
                g3Var.getClass();
                SQLiteDatabase writableDatabase = g3Var.getWritableDatabase();
                try {
                    writableDatabase.delete("modules", " id = ?", new String[]{c41Var.getId()});
                    writableDatabase.execSQL("insert into modules(id, last_update, prop_url, zip_url, notes_url, name, version_name, version_code, author, description, support, donate, template) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{c41Var.getId(), Long.valueOf(c41Var.getLastUpdate()), c41Var.getPropUrl(), c41Var.getZipUrl(), c41Var.getNotesUrl(), c41Var.getName(), c41Var.getVersionName(), c41Var.getVersionCode(), c41Var.getAuthor(), c41Var.getDescription(), c41Var.getSupport(), c41Var.getDonate(), c41Var.getTemplate()});
                } catch (Exception unused2) {
                }
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        w01 w01Var = (w01) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        w01Var.e(ur1Var);
        return ur1Var;
    }
}
