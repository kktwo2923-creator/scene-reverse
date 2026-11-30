package a;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Xml;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
public final class fe1 {
    public static final ym1 d = new ym1(ee1.e);

    /* renamed from: a, reason: collision with root package name */
    public final ym1 f152a = new ym1(ee1.f);
    public HashMap b = new HashMap();
    public HashMap c = new HashMap();

    public fe1() {
        d();
    }

    public static boolean a(Resources resources, String str) {
        p20 p20Var;
        int length;
        int i;
        StringWriter stringWriter;
        String str2;
        Object obj;
        String str3 = "resources";
        xk1.A(resources, "res");
        xk1.A(str, "exportPath");
        Field[] declaredFields = ab1.class.getDeclaredFields();
        Field[] declaredFields2 = ya1.class.getDeclaredFields();
        XmlSerializer newSerializer = Xml.newSerializer();
        xk1.z(newSerializer, "newSerializer()");
        StringWriter stringWriter2 = new StringWriter();
        try {
            newSerializer.setOutput(stringWriter2);
            newSerializer.startDocument("UTF-8", Boolean.TRUE);
            newSerializer.startTag("", "resources");
            newSerializer.text("\n");
            p20Var = new p20(3, new sd1("[A-Z_]+"));
            xk1.z(declaredFields, "stringsFiles");
            length = declaredFields.length;
            i = 0;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        while (true) {
            stringWriter = stringWriter2;
            str2 = str3;
            obj = null;
            if (i >= length) {
                break;
            }
            Field field = declaredFields[i];
            try {
                int i2 = field.getInt(null);
                String name = field.getName();
                xk1.z(name, "resourceName");
                if (!((Boolean) p20Var.i(name)).booleanValue()) {
                    String string = resources.getString(i2);
                    xk1.z(string, "res.getString(resourceId)");
                    newSerializer.startTag("", "string");
                    newSerializer.attribute("", "name", name);
                    newSerializer.text(string);
                    newSerializer.endTag("", "string");
                    newSerializer.text("\n");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            i++;
            stringWriter2 = stringWriter;
            str3 = str2;
            e.printStackTrace();
            return false;
        }
        xk1.z(declaredFields2, "arrayFiles");
        int length2 = declaredFields2.length;
        int i3 = 0;
        while (i3 < length2) {
            Field field2 = declaredFields2[i3];
            try {
                int i4 = field2.getInt(obj);
                String name2 = field2.getName();
                xk1.z(name2, "resourceName");
                if (!((Boolean) p20Var.i(name2)).booleanValue() && !am1.z2(name2, "config_")) {
                    String[] stringArray = resources.getStringArray(i4);
                    xk1.z(stringArray, "res.getStringArray(resourceId)");
                    if (stringArray.length != 0 && sq.d2(stringArray) != null) {
                        newSerializer.startTag("", "string-array");
                        newSerializer.attribute("", "name", name2);
                        newSerializer.text("\n");
                        int i5 = 0;
                        for (int length3 = stringArray.length; i5 < length3; length3 = length3) {
                            String str4 = stringArray[i5];
                            newSerializer.text("  ");
                            newSerializer.startTag("", "item");
                            newSerializer.text(str4);
                            newSerializer.endTag("", "item");
                            newSerializer.text("\n");
                            i5++;
                        }
                        newSerializer.endTag("", "string-array");
                        newSerializer.text("\n");
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            i3++;
            obj = null;
        }
        newSerializer.endTag("", str2);
        newSerializer.endDocument();
        String stringWriter3 = stringWriter.toString();
        xk1.z(stringWriter3, "writer.toString()");
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        try {
            byte[] bytes = stringWriter3.getBytes(gv.f197a);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            xk1.D(fileOutputStream, null);
            return true;
        } finally {
        }
    }

    public static Resources c(Context context, Locale locale) {
        xk1.A(context, "context");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        Resources resources = context.createConfigurationContext(configuration).getResources();
        xk1.z(resources, "context.createConfigurat…Context(config).resources");
        return resources;
    }

    public static String e(XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        String str = "";
        for (int i = 0; i < attributeCount; i++) {
            if (xk1.g(xmlPullParser.getAttributeName(i), "name")) {
                str = xmlPullParser.getAttributeValue(i);
                xk1.z(str, "parser.getAttributeValue(i)");
            }
        }
        return str;
    }

    public final boolean b() {
        return (this.c.isEmpty() ^ true) || (this.b.isEmpty() ^ true);
    }

    public final void d() {
        File file = new File((String) this.f152a.a());
        if (file.exists()) {
            XmlPullParser newPullParser = Xml.newPullParser();
            newPullParser.setInput(new FileInputStream(file), "utf-8");
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                int i = 2;
                if (eventType == 2) {
                    if (xk1.g(newPullParser.getName(), "string")) {
                        String e = e(newPullParser);
                        String nextText = newPullParser.nextText();
                        xk1.z(nextText, "parser.nextText()");
                        hashMap.put(e, am1.t2(am1.t2(am1.t2(nextText, "\\n", "\n"), "\\'", "'"), "\\\\", "\\"));
                    } else if (xk1.g(newPullParser.getName(), "string-array")) {
                        String e2 = e(newPullParser);
                        int next = newPullParser.next();
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            if (next != i) {
                                if (next == 3 && !xk1.g(newPullParser.getName(), "item")) {
                                    break;
                                }
                            } else if (xk1.g(newPullParser.getName(), "item")) {
                                String nextText2 = newPullParser.nextText();
                                xk1.z(nextText2, "parser.nextText()");
                                arrayList.add(am1.t2(am1.t2(am1.t2(nextText2, "\\n", "\n"), "\\'", "'"), "\\\\", "\\"));
                            }
                            next = newPullParser.next();
                            i = 2;
                        }
                        hashMap2.put(e2, (String[]) arrayList.toArray(new String[0]));
                    }
                }
            }
            this.b = hashMap;
            this.c = hashMap2;
        }
    }
}
