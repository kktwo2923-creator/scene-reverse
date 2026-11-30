package a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Layout;
import android.util.Log;
import android.util.Xml;
import com.omarea.krscript.model.ActionNode;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.krscript.model.GroupNode;
import com.omarea.krscript.model.NodeInfoBase;
import com.omarea.krscript.model.PageMenuOption;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.PickerNode;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.SwitchNode;
import com.omarea.krscript.model.TextNode;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
public final class q61 {

    /* renamed from: a, reason: collision with root package name */
    public Context f480a;
    public String b;
    public ge1 c;
    public String d;
    public InputStream e;
    public String f;
    public ArrayList g;
    public ActionParamInfo h;
    public NodeInfoBase i;

    public q61(Activity activity, String str, String str2) {
        xk1.A(activity, "context");
        xk1.A(str, "pageConfig");
        this.d = "";
        this.f = "";
        this.f480a = activity;
        this.b = str;
        this.f = str2 == null ? "" : str2;
        this.c = new ge1(activity);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void f(PageNode pageNode, XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (attributeName != null) {
                switch (attributeName.hashCode()) {
                    case -1655966961:
                        if (!attributeName.equals("activity")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setActivity(attributeValue);
                        break;
                    case -1354792126:
                        if (attributeName.equals("config")) {
                            xk1.z(attributeValue, "attrValue");
                            pageNode.setPageConfigPath(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case -1317542303:
                        if (!attributeName.equals("load-error")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setLoadFail(attributeValue);
                        break;
                    case -1183762788:
                        if (!attributeName.equals("intent")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setActivity(attributeValue);
                        break;
                    case -1141277068:
                        if (!attributeName.equals("before-load")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setBeforeRead(attributeValue);
                        break;
                    case -1141107932:
                        if (!attributeName.equals("before-read")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setBeforeRead(attributeValue);
                        break;
                    case -907685685:
                        if (!attributeName.equals("script")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageHandlerSh(attributeValue);
                        break;
                    case -804498240:
                        if (attributeName.equals("config-sh")) {
                            xk1.z(attributeValue, "attrValue");
                            pageNode.setPageConfigSh(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case 97:
                        if (!attributeName.equals("a")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setActivity(attributeValue);
                        break;
                    case 113762:
                        if (!attributeName.equals("set")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageHandlerSh(attributeValue);
                        break;
                    case 3211051:
                        if (!attributeName.equals("href")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setLink(attributeValue);
                        break;
                    case 3213227:
                        if (attributeName.equals("html")) {
                            xk1.z(attributeValue, "attrValue");
                            pageNode.setOnlineHtmlPage(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case 3321850:
                        if (!attributeName.equals("link")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setLink(attributeValue);
                        break;
                    case 336592931:
                        if (!attributeName.equals("load-ok")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setLoadSuccess(attributeValue);
                        break;
                    case 469017116:
                        if (!attributeName.equals("load-success")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setLoadSuccess(attributeValue);
                        break;
                    case 692803402:
                        if (!attributeName.equals("handler")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageHandlerSh(attributeValue);
                        break;
                    case 1342985125:
                        if (!attributeName.equals("load-fail")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setLoadFail(attributeValue);
                        break;
                    case 1374438372:
                        if (!attributeName.equals("options-sh")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageMenuOptionsSh(attributeValue);
                        break;
                    case 1496001079:
                        if (!attributeName.equals("after-load")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setAfterRead(attributeValue);
                        break;
                    case 1496170215:
                        if (!attributeName.equals("after-read")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setAfterRead(attributeValue);
                        break;
                    case 1845386925:
                        if (!attributeName.equals("option-sh")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageMenuOptionsSh(attributeValue);
                        break;
                    case 1845386938:
                        if (!attributeName.equals("option-su")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageMenuOptionsSh(attributeValue);
                        break;
                    case 1988338616:
                        if (!attributeName.equals("handler-sh")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageHandlerSh(attributeValue);
                        break;
                    case 1995135739:
                        if (!attributeName.equals("getstate")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        pageNode.setPageHandlerSh(attributeValue);
                        break;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void g(PickerNode pickerNode, XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (attributeName != null) {
                switch (attributeName.hashCode()) {
                    case 653829648:
                        if (!attributeName.equals("multiple")) {
                            break;
                        } else {
                            pickerNode.setMultiple(xk1.g(attributeValue, "multiple") || xk1.g(attributeValue, "true") || xk1.g(attributeValue, "1"));
                            continue;
                        }
                    case 1374438372:
                        if (!attributeName.equals("options-sh")) {
                            break;
                        }
                        break;
                    case 1374438385:
                        if (!attributeName.equals("options-su")) {
                            break;
                        }
                        break;
                    case 1732829925:
                        if (!attributeName.equals("separator")) {
                            break;
                        } else {
                            xk1.z(attributeValue, "attrValue");
                            pickerNode.setSeparator(attributeValue);
                            continue;
                        }
                    case 1845386925:
                        if (!attributeName.equals("option-sh")) {
                            break;
                        }
                        break;
                }
                if (pickerNode.getOptions() == null) {
                    pickerNode.setOptions(new ArrayList<>());
                }
                xk1.z(attributeValue, "attrValue");
                pickerNode.setOptionsSh(attributeValue);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ClickableNode a(ClickableNode clickableNode, XmlPullParser xmlPullParser) {
        ClickableNode clickableNode2 = (ClickableNode) e(clickableNode, xmlPullParser);
        if (clickableNode2 == null) {
            return null;
        }
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            if (attributeName != null) {
                boolean z = true;
                switch (attributeName.hashCode()) {
                    case -1943249334:
                        if (attributeName.equals("allow-shortcut")) {
                            if (!xk1.g(attributeValue, "allow") && !xk1.g(attributeValue, "allow-shortcut") && !xk1.g(attributeValue, "true") && !xk1.g(attributeValue, "1")) {
                                z = false;
                            }
                            clickableNode2.setAllowShortcut(Boolean.valueOf(z));
                            break;
                        } else {
                            break;
                        }
                    case -1606708473:
                        if (!attributeName.equals("logo-path")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setLogoPath(am1.D2(attributeValue).toString());
                        break;
                    case -1436734215:
                        if (!attributeName.equals("icon-path")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setIconPath(am1.D2(attributeValue).toString());
                        break;
                    case -1097452790:
                        if (!attributeName.equals("locked")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1") && !xk1.g(attributeValue, "true") && !xk1.g(attributeValue, "locked")) {
                            z = false;
                        }
                        clickableNode2.setLocked(z);
                        break;
                    case -196357777:
                        if (!attributeName.equals("lock-state")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1")) {
                            z = false;
                            break;
                        }
                        clickableNode2.setLocked(z);
                        break;
                    case 3226745:
                        if (!attributeName.equals("icon")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setIconPath(am1.D2(attributeValue).toString());
                        break;
                    case 3327275:
                        if (!attributeName.equals("lock")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1")) {
                        }
                        clickableNode2.setLocked(z);
                        break;
                    case 3327403:
                        if (!attributeName.equals("logo")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setLogoPath(am1.D2(attributeValue).toString());
                        break;
                    case 485454334:
                        if (!attributeName.equals("target-sdk")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setTargetSdkVersion(Integer.parseInt(am1.D2(attributeValue).toString()));
                        break;
                    case 718129796:
                        if (!attributeName.equals("sdk-target")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setTargetSdkVersion(Integer.parseInt(am1.D2(attributeValue).toString()));
                        break;
                    case 842957905:
                        if (!attributeName.equals("max-sdk")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setMaxSdkVersion(Integer.parseInt(am1.D2(attributeValue).toString()));
                        break;
                    case 1062755903:
                        if (!attributeName.equals("min-sdk")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setMinSdkVersion(Integer.parseInt(am1.D2(attributeValue).toString()));
                        break;
                    case 1946888529:
                        if (!attributeName.equals("sdk-max")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setMaxSdkVersion(Integer.parseInt(am1.D2(attributeValue).toString()));
                        break;
                    case 1946888767:
                        if (!attributeName.equals("sdk-min")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        clickableNode2.setMinSdkVersion(Integer.parseInt(am1.D2(attributeValue).toString()));
                        break;
                }
            }
        }
        if (clickableNode2.getKey().length() <= 0 || !am1.z2(clickableNode2.getKey(), "@") || clickableNode2.getAllowShortcut() != null) {
            return clickableNode2;
        }
        clickableNode2.setAllowShortcut(Boolean.FALSE);
        return clickableNode2;
    }

    public final void b(NodeInfoBase nodeInfoBase, XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (attributeName != null) {
                int hashCode = attributeName.hashCode();
                if (hashCode == 3669) {
                    if (!attributeName.equals("sh")) {
                    }
                    xk1.z(attributeValue, "attrValue");
                    nodeInfoBase.setDescSh(attributeValue);
                    nodeInfoBase.setDesc(c(this.f480a, nodeInfoBase.getDescSh()));
                } else if (hashCode == 3682) {
                    if (!attributeName.equals("su")) {
                    }
                    xk1.z(attributeValue, "attrValue");
                    nodeInfoBase.setDescSh(attributeValue);
                    nodeInfoBase.setDesc(c(this.f480a, nodeInfoBase.getDescSh()));
                } else if (hashCode == 1556800273) {
                    if (!attributeName.equals("desc-sh")) {
                    }
                    xk1.z(attributeValue, "attrValue");
                    nodeInfoBase.setDescSh(attributeValue);
                    nodeInfoBase.setDesc(c(this.f480a, nodeInfoBase.getDescSh()));
                }
            }
        }
        if (nodeInfoBase.getDesc().length() == 0) {
            String nextText = xmlPullParser.nextText();
            xk1.z(nextText, "parser.nextText()");
            nodeInfoBase.setDesc(nextText);
        }
    }

    public final String c(Context context, String str) {
        if (this.i == null) {
            this.i = new NodeInfoBase(this.d);
        }
        String N = q30.N(context, str, this.i);
        xk1.z(N, "executeResultRoot(contex…criptIn, virtualRootNode)");
        return N;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final GroupNode d(XmlPullParser xmlPullParser) {
        GroupNode groupNode = new GroupNode(this.d);
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (attributeName != null) {
                switch (attributeName.hashCode()) {
                    case -1854767153:
                        if (!attributeName.equals("support")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        groupNode.setSupported(xk1.g(c(this.f480a, attributeValue), "1"));
                        break;
                    case 3355:
                        if (!attributeName.equals("id")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        groupNode.setKey(am1.D2(attributeValue).toString());
                        break;
                    case 106079:
                        if (!attributeName.equals("key")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        groupNode.setKey(am1.D2(attributeValue).toString());
                        break;
                    case 96955127:
                        if (attributeName.equals("exist")) {
                            xk1.z(attributeValue, "attrValue");
                            boolean z = true;
                            if (!new File(attributeValue).exists()) {
                                f30 f30Var = f30.f142a;
                                String M = f30.M("path-basic-info", attributeValue, 10000L);
                                if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                                    z = false;
                                }
                            }
                            groupNode.setSupported(z);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 100346066:
                        if (!attributeName.equals("index")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        groupNode.setKey(am1.D2(attributeValue).toString());
                        break;
                    case 110371416:
                        if (attributeName.equals("title")) {
                            xk1.z(attributeValue, "attrValue");
                            groupNode.setTitle(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case 466743410:
                        if (!attributeName.equals("visible")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        groupNode.setSupported(xk1.g(c(this.f480a, attributeValue), "1"));
                        break;
                    case 1943837072:
                        if (!attributeName.equals("visible-sh")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        groupNode.setSupported(xk1.g(c(this.f480a, attributeValue), "1"));
                        break;
                }
            }
        }
        return groupNode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x011c, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x010c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NodeInfoBase e(NodeInfoBase nodeInfoBase, XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            if (attributeName != null) {
                int hashCode = attributeName.hashCode();
                Context context = this.f480a;
                switch (hashCode) {
                    case -1857640538:
                        if (attributeName.equals("summary")) {
                            xk1.z(attributeValue, "attrValue");
                            nodeInfoBase.setSummary(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case -1854767153:
                        if (!attributeName.equals("support")) {
                            continue;
                        }
                        xk1.z(attributeValue, "attrValue");
                        if (xk1.g(c(context, attributeValue), "1")) {
                            break;
                        } else {
                            break;
                        }
                    case -315611684:
                        if (attributeName.equals("summary-sh")) {
                            xk1.z(attributeValue, "attrValue");
                            nodeInfoBase.setSummarySh(attributeValue);
                            nodeInfoBase.setSummary(c(context, nodeInfoBase.getSummarySh()));
                            break;
                        } else {
                            break;
                        }
                    case 3355:
                        if (!attributeName.equals("id")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        nodeInfoBase.setKey(am1.D2(attributeValue).toString());
                        break;
                    case 106079:
                        if (!attributeName.equals("key")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        nodeInfoBase.setKey(am1.D2(attributeValue).toString());
                        break;
                    case 3079825:
                        if (attributeName.equals("desc")) {
                            xk1.z(attributeValue, "attrValue");
                            nodeInfoBase.setDesc(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case 96955127:
                        if (attributeName.equals("exist")) {
                            xk1.z(attributeValue, "attrValue");
                            if (!new File(attributeValue).exists()) {
                                f30 f30Var = f30.f142a;
                                String M = f30.M("path-basic-info", attributeValue, 10000L);
                                if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 100346066:
                        if (!attributeName.equals("index")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        nodeInfoBase.setKey(am1.D2(attributeValue).toString());
                        break;
                    case 110371416:
                        if (attributeName.equals("title")) {
                            xk1.z(attributeValue, "attrValue");
                            nodeInfoBase.setTitle(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case 466743410:
                        if (!attributeName.equals("visible")) {
                            continue;
                        }
                        xk1.z(attributeValue, "attrValue");
                        if (xk1.g(c(context, attributeValue), "1")) {
                        }
                        break;
                    case 1556800273:
                        if (attributeName.equals("desc-sh")) {
                            xk1.z(attributeValue, "attrValue");
                            nodeInfoBase.setDescSh(attributeValue);
                            nodeInfoBase.setDesc(c(context, nodeInfoBase.getDescSh()));
                            break;
                        } else {
                            break;
                        }
                    case 1943837072:
                        if (!attributeName.equals("visible-sh")) {
                            continue;
                        }
                        xk1.z(attributeValue, "attrValue");
                        if (xk1.g(c(context, attributeValue), "1")) {
                        }
                        break;
                }
                return null;
            }
        }
        return nodeInfoBase;
    }

    public final ArrayList h() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            xk1.x(inputStream);
            return i(inputStream);
        }
        try {
            hm1 hm1Var = new hm1(9, this.f480a, this.f);
            InputStream t = hm1Var.t(this.b);
            if (t == null) {
                return new ArrayList();
            }
            this.d = (String) hm1Var.f;
            return i(t);
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new p61(this, e, 0));
            Log.e("KrConfig Fail！", e.getMessage());
            return null;
        }
    }

    public final ArrayList i(InputStream inputStream) {
        int i;
        String str;
        int i2;
        String str2;
        String str3;
        String str4;
        TextNode textNode;
        ge1 ge1Var = this.c;
        if (ge1Var == null) {
            xk1.C1("resourceStringResolver");
            throw null;
        }
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "utf-8");
        int eventType = newPullParser.getEventType();
        StringWriter stringWriter = new StringWriter();
        XmlSerializer newSerializer = Xml.newSerializer();
        xk1.z(newSerializer, "newSerializer()");
        newSerializer.setOutput(stringWriter);
        newSerializer.startDocument("UTF-8", Boolean.TRUE);
        while (true) {
            str = "";
            i2 = 2;
            str2 = "text";
            if (eventType == 1) {
                break;
            }
            if (eventType == 2) {
                newSerializer.startTag("", newPullParser.getName());
                int attributeCount = newPullParser.getAttributeCount();
                for (int i3 = 0; i3 < attributeCount; i3++) {
                    String attributeName = newPullParser.getAttributeName(i3);
                    String attributeValue = newPullParser.getAttributeValue(i3);
                    String attributeNamespace = newPullParser.getAttributeNamespace(i3);
                    xk1.z(attributeValue, "attrValue");
                    newSerializer.attribute(attributeNamespace, attributeName, ge1Var.a(attributeValue, false));
                }
            } else if (eventType == 3) {
                newSerializer.endTag("", newPullParser.getName());
            } else if (eventType == 4) {
                String text = newPullParser.getText();
                xk1.z(text, "text");
                newSerializer.text(ge1Var.a(text, false));
            }
            eventType = newPullParser.next();
        }
        newSerializer.endDocument();
        String stringWriter2 = stringWriter.toString();
        xk1.z(stringWriter2, "writer.toString()");
        byte[] bytes = stringWriter2.getBytes(gv.f197a);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            XmlPullParser newPullParser2 = Xml.newPullParser();
            newPullParser2.setInput(byteArrayInputStream, "utf-8");
            int eventType2 = newPullParser2.getEventType();
            ArrayList arrayList = new ArrayList();
            boolean z = true;
            GroupNode groupNode = null;
            PageNode pageNode = null;
            PickerNode pickerNode = null;
            ActionNode actionNode = null;
            SwitchNode switchNode = null;
            TextNode textNode2 = null;
            for (i = 1; eventType2 != i; i = 1) {
                boolean z2 = z;
                String str5 = str2;
                if (eventType2 != i2) {
                    if (eventType2 != 3) {
                        textNode = textNode2;
                        str3 = str5;
                    } else {
                        if (xk1.g("group", newPullParser2.getName())) {
                            if (groupNode != null && groupNode.getSupported()) {
                                arrayList.add(groupNode);
                            }
                            textNode = textNode2;
                            z = z2;
                            str3 = str5;
                            groupNode = null;
                        } else if (groupNode == null) {
                            textNode = textNode2;
                            str3 = str5;
                            if (xk1.g("page", newPullParser2.getName())) {
                                if (pageNode != null) {
                                    arrayList.add(pageNode);
                                }
                                str4 = str;
                                z = z2;
                                pageNode = null;
                            } else if (xk1.g("action", newPullParser2.getName())) {
                                if (actionNode != null) {
                                    if (actionNode.getSetState() == null) {
                                        actionNode.setSetState(str);
                                    }
                                    actionNode.setParams(this.g);
                                    this.g = null;
                                }
                                if (actionNode != null) {
                                    arrayList.add(actionNode);
                                }
                                str4 = str;
                                z = z2;
                                actionNode = null;
                            } else if (xk1.g("switch", newPullParser2.getName())) {
                                n(switchNode);
                                if (switchNode != null) {
                                    arrayList.add(switchNode);
                                }
                                str4 = str;
                                z = z2;
                                switchNode = null;
                            } else if (xk1.g("picker", newPullParser2.getName())) {
                                m(pickerNode);
                                if (pickerNode != null) {
                                    arrayList.add(pickerNode);
                                }
                                str4 = str;
                                z = z2;
                                pickerNode = null;
                            } else if (xk1.g(str3, newPullParser2.getName())) {
                                if (textNode != null) {
                                    arrayList.add(textNode);
                                }
                                str4 = str;
                                z = z2;
                                textNode = null;
                            }
                        } else if (xk1.g("page", newPullParser2.getName())) {
                            if (pageNode != null) {
                                groupNode.getChildren().add(pageNode);
                            }
                            textNode = textNode2;
                            z = z2;
                            str3 = str5;
                            pageNode = null;
                        } else if (xk1.g("action", newPullParser2.getName())) {
                            if (actionNode != null) {
                                if (actionNode.getSetState() == null) {
                                    actionNode.setSetState(str);
                                }
                                actionNode.setParams(this.g);
                                this.g = null;
                            }
                            if (actionNode != null) {
                                groupNode.getChildren().add(actionNode);
                            }
                            textNode = textNode2;
                            z = z2;
                            str3 = str5;
                            actionNode = null;
                        } else if (xk1.g("switch", newPullParser2.getName())) {
                            n(switchNode);
                            if (switchNode != null) {
                                groupNode.getChildren().add(switchNode);
                            }
                            textNode = textNode2;
                            z = z2;
                            str3 = str5;
                            switchNode = null;
                        } else if (xk1.g("picker", newPullParser2.getName())) {
                            m(pickerNode);
                            if (pickerNode != null) {
                                groupNode.getChildren().add(pickerNode);
                            }
                            textNode = textNode2;
                            z = z2;
                            str3 = str5;
                            pickerNode = null;
                        } else {
                            str3 = str5;
                            textNode = textNode2;
                            if (xk1.g(str3, newPullParser2.getName())) {
                                if (textNode != null) {
                                    groupNode.getChildren().add(textNode);
                                }
                                str4 = str;
                                z = z2;
                                textNode = null;
                            }
                        }
                        str4 = str;
                    }
                    str4 = str;
                    z = z2;
                } else {
                    TextNode textNode3 = textNode2;
                    str3 = str5;
                    str4 = str;
                    if (xk1.g("group", newPullParser2.getName())) {
                        if (groupNode != null && groupNode.getSupported()) {
                            arrayList.add(groupNode);
                        }
                        groupNode = d(newPullParser2);
                    } else if (groupNode == null || groupNode.getSupported()) {
                        if (xk1.g("page", newPullParser2.getName())) {
                            if (!z2 && (pageNode = (PageNode) a(new PageNode(this.d), newPullParser2)) != null) {
                                f(pageNode, newPullParser2);
                            }
                        } else if (xk1.g("action", newPullParser2.getName())) {
                            actionNode = (ActionNode) k(new ActionNode(this.d), newPullParser2);
                        } else if (xk1.g("switch", newPullParser2.getName())) {
                            switchNode = (SwitchNode) k(new SwitchNode(this.d), newPullParser2);
                        } else if (xk1.g("picker", newPullParser2.getName())) {
                            pickerNode = (PickerNode) k(new PickerNode(this.d), newPullParser2);
                            if (pickerNode != null) {
                                g(pickerNode, newPullParser2);
                            }
                        } else if (xk1.g(str3, newPullParser2.getName())) {
                            textNode3 = (TextNode) e(new TextNode(this.d), newPullParser2);
                        } else if (pageNode != null) {
                            p(pageNode, newPullParser2);
                        } else if (actionNode != null) {
                            o(actionNode, newPullParser2);
                        } else if (switchNode != null) {
                            r(switchNode, newPullParser2);
                        } else if (pickerNode != null) {
                            q(pickerNode, newPullParser2);
                        } else if (textNode3 != null) {
                            s(textNode3, newPullParser2);
                        } else if (xk1.g("resource", newPullParser2.getName())) {
                            j(newPullParser2);
                        }
                    }
                    textNode = textNode3;
                    z = false;
                }
                str2 = str3;
                str = str4;
                i2 = 2;
                eventType2 = newPullParser2.next();
                textNode2 = textNode;
            }
            return arrayList;
        } catch (Exception e) {
            new Handler(Looper.getMainLooper()).post(new p61(this, e, 1));
            Log.e("KrConfig Fail！", e.getMessage());
            return null;
        }
    }

    public final void j(XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            boolean g = xk1.g(attributeName, "file");
            Context context = this.f480a;
            if (g) {
                xk1.z(attributeValue, "attrValue");
                new ye0(context).a(am1.D2(attributeValue).toString());
            } else if (xk1.g(attributeName, "dir")) {
                xk1.z(attributeValue, "attrValue");
                new ye0(context).c(am1.D2(attributeValue).toString());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00f8, code lost:
    
        if (r6.equals("warn") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x011b, code lost:
    
        if (r5.equals("true") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0140, code lost:
    
        r1.setReloadPage(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0125, code lost:
    
        if (r5.equals("page") != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x012c, code lost:
    
        if (r5.equals("1") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0134, code lost:
    
        if (r5.equals("reload-page") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x013c, code lost:
    
        if (r5.equals("reload") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0149, code lost:
    
        if (r6.equals("bg-task") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0050, code lost:
    
        if (r6.equals("background-task") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x007f, code lost:
    
        if (r6.equals("warning") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fc, code lost:
    
        a.xk1.z(r5, "attrValue");
        r1.setWarning(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00ab, code lost:
    
        if (r6.equals("interruptible") == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00b5, code lost:
    
        a.xk1.z(r5, "attrValue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00bc, code lost:
    
        if (r5.length() != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00c3, code lost:
    
        if (a.xk1.g(r5, "interruptable") != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00c9, code lost:
    
        if (a.xk1.g(r5, "interruptable") != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00cf, code lost:
    
        if (a.xk1.g(r5, "true") != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00d5, code lost:
    
        if (a.xk1.g(r5, "1") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00d8, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00db, code lost:
    
        r1.setInterruptable(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00da, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00b2, code lost:
    
        if (r6.equals("interruptable") == false) goto L10;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RunnableNode k(RunnableNode runnableNode, XmlPullParser xmlPullParser) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        Collection collection;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        RunnableNode runnableNode2 = (RunnableNode) a(runnableNode, xmlPullParser);
        if (runnableNode2 != null) {
            int i3 = 0;
            for (int attributeCount = xmlPullParser.getAttributeCount(); i3 < attributeCount; attributeCount = i) {
                String attributeValue = xmlPullParser2.getAttributeValue(i3);
                String attributeName = xmlPullParser2.getAttributeName(i3);
                if (attributeName != null) {
                    i = attributeCount;
                    i2 = i3;
                    switch (attributeName.hashCode()) {
                        case -1486450598:
                            z = true;
                            z2 = false;
                            if (!attributeName.equals("auto-close")) {
                                break;
                            }
                            runnableNode2.setAutoOff((!xk1.g(attributeValue, "auto-close") || xk1.g(attributeValue, "auto-off") || xk1.g(attributeValue, "true") || xk1.g(attributeValue, "1")) ? z : z2);
                            break;
                        case -1433566666:
                            if (!attributeName.equals("async-task")) {
                                break;
                            }
                            if (attributeValue != null) {
                                switch (attributeValue.hashCode()) {
                                    case -1433566666:
                                        if (!attributeValue.equals("async-task")) {
                                            break;
                                        }
                                        runnableNode2.setShell(RunnableNode.Companion.getShellModeBgTask());
                                        break;
                                    case -1332194002:
                                        if (!attributeValue.equals("background")) {
                                            break;
                                        }
                                        runnableNode2.setShell(RunnableNode.Companion.getShellModeBgTask());
                                        break;
                                    case -225038835:
                                        if (!attributeValue.equals("bg-task")) {
                                            break;
                                        }
                                        runnableNode2.setShell(RunnableNode.Companion.getShellModeBgTask());
                                        break;
                                    case 49:
                                        if (!attributeValue.equals("1")) {
                                            break;
                                        }
                                        runnableNode2.setShell(RunnableNode.Companion.getShellModeBgTask());
                                        break;
                                    case 3569038:
                                        if (!attributeValue.equals("true")) {
                                            break;
                                        }
                                        runnableNode2.setShell(RunnableNode.Companion.getShellModeBgTask());
                                        break;
                                    case 93127292:
                                        if (!attributeValue.equals("async")) {
                                            break;
                                        }
                                        runnableNode2.setShell(RunnableNode.Companion.getShellModeBgTask());
                                        break;
                                    case 1266945732:
                                        if (!attributeValue.equals("background-task")) {
                                            break;
                                        }
                                        runnableNode2.setShell(RunnableNode.Companion.getShellModeBgTask());
                                        break;
                                }
                            } else {
                                break;
                            }
                            break;
                        case -934641255:
                            if (attributeName.equals("reload")) {
                                if (xk1.g(attributeValue, "reload-page") || xk1.g(attributeValue, "reload") || xk1.g(attributeValue, "page") || xk1.g(attributeValue, "true")) {
                                    z3 = true;
                                } else if (xk1.g(attributeValue, "1")) {
                                    z3 = true;
                                } else {
                                    xk1.z(attributeValue, "attrValue");
                                    if (attributeValue.length() > 0) {
                                        List w2 = am1.w2(attributeValue, new String[]{","}, 0, 6);
                                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                                        Iterator it = w2.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(am1.D2((String) it.next()).toString());
                                        }
                                        if (!arrayList.isEmpty()) {
                                            ListIterator listIterator = arrayList.listIterator(arrayList.size());
                                            while (listIterator.hasPrevious()) {
                                                if (((String) listIterator.previous()).length() != 0) {
                                                    collection = ww.M2(arrayList, listIterator.nextIndex() + 1);
                                                    runnableNode2.setUpdateBlocks((String[]) collection.toArray(new String[0]));
                                                    break;
                                                }
                                            }
                                        }
                                        collection = ud0.c;
                                        runnableNode2.setUpdateBlocks((String[]) collection.toArray(new String[0]));
                                    }
                                }
                                runnableNode2.setReloadPage(z3);
                                break;
                            }
                            break;
                        case -225038835:
                            break;
                        case -18736573:
                            if (attributeName.equals("reload-page") && attributeValue != null) {
                                switch (attributeValue.hashCode()) {
                                    case -934641255:
                                        break;
                                    case -18736573:
                                        break;
                                    case 49:
                                        break;
                                    case 3433103:
                                        break;
                                    case 3569038:
                                        break;
                                }
                            }
                            break;
                        case 3641990:
                            break;
                        case 109403696:
                            if (attributeName.equals("shell")) {
                                xk1.z(attributeValue, "attrValue");
                                runnableNode2.setShell(attributeValue);
                                break;
                            }
                            break;
                        case 911530557:
                            break;
                        case 911768885:
                            break;
                        case 951117504:
                            if (attributeName.equals("confirm")) {
                                runnableNode2.setConfirm(xk1.g(attributeValue, "confirm") || xk1.g(attributeValue, "true") || xk1.g(attributeValue, "1"));
                                break;
                            }
                            break;
                        case 1124446108:
                            break;
                        case 1247749745:
                            if (attributeName.equals("auto-finish")) {
                                runnableNode2.setAutoFinish(xk1.g(attributeValue, "auto-finish") || xk1.g(attributeValue, "true") || xk1.g(attributeValue, "1"));
                                break;
                            }
                            break;
                        case 1266945732:
                            break;
                        case 1437569105:
                            if (attributeName.equals("auto-off")) {
                                z = true;
                                z2 = false;
                                if (xk1.g(attributeValue, "auto-close")) {
                                    break;
                                }
                                runnableNode2.setAutoOff((!xk1.g(attributeValue, "auto-close") || xk1.g(attributeValue, "auto-off") || xk1.g(attributeValue, "true") || xk1.g(attributeValue, "1")) ? z : z2);
                                break;
                            }
                            break;
                    }
                    i3 = i2 + 1;
                    xmlPullParser2 = xmlPullParser;
                } else {
                    i = attributeCount;
                    i2 = i3;
                }
                i3 = i2 + 1;
                xmlPullParser2 = xmlPullParser;
            }
        }
        return runnableNode2;
    }

    public final void l(NodeInfoBase nodeInfoBase, XmlPullParser xmlPullParser) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (attributeName != null) {
                int hashCode = attributeName.hashCode();
                if (hashCode == -315611684) {
                    if (!attributeName.equals("summary-sh")) {
                    }
                    xk1.z(attributeValue, "attrValue");
                    nodeInfoBase.setSummarySh(attributeValue);
                    nodeInfoBase.setSummary(c(this.f480a, nodeInfoBase.getSummarySh()));
                } else if (hashCode == 3669) {
                    if (!attributeName.equals("sh")) {
                    }
                    xk1.z(attributeValue, "attrValue");
                    nodeInfoBase.setSummarySh(attributeValue);
                    nodeInfoBase.setSummary(c(this.f480a, nodeInfoBase.getSummarySh()));
                } else if (hashCode == 3682) {
                    if (!attributeName.equals("su")) {
                    }
                    xk1.z(attributeValue, "attrValue");
                    nodeInfoBase.setSummarySh(attributeValue);
                    nodeInfoBase.setSummary(c(this.f480a, nodeInfoBase.getSummarySh()));
                }
            }
        }
        if (nodeInfoBase.getSummary().length() == 0) {
            String nextText = xmlPullParser.nextText();
            xk1.z(nextText, "parser.nextText()");
            nodeInfoBase.setSummary(nextText);
        }
    }

    public final void m(PickerNode pickerNode) {
        if (pickerNode != null) {
            if (pickerNode.getGetState() == null) {
                pickerNode.setGetState("");
            } else {
                pickerNode.setValue(c(this.f480a, pickerNode.getGetState()));
            }
            if (pickerNode.getSetState() == null) {
                pickerNode.setSetState("");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
    
        if (a.xk1.g(r0, "true") != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(SwitchNode switchNode) {
        boolean z;
        if (switchNode == null) {
            return;
        }
        String c = c(this.f480a, switchNode.getGetState());
        if (!xk1.g(c, "error")) {
            if (!xk1.g(c, "1")) {
                String lowerCase = c.toLowerCase(Locale.ROOT);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            z = true;
            switchNode.setChecked(z);
            if (switchNode.getSetState() != null) {
                switchNode.setSetState("");
                return;
            }
            return;
        }
        z = false;
        switchNode.setChecked(z);
        if (switchNode.getSetState() != null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x03de, code lost:
    
        if (r10.equals("value-su") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03ee, code lost:
    
        r1.setValueShell(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x03ea, code lost:
    
        if (r10.equals("value-sh") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x03fb, code lost:
    
        if (r10.equals("support") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d1, code lost:
    
        if (r10.equals("visible-sh") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d4, code lost:
    
        r17 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x03ff, code lost:
    
        a.xk1.z(r11, "attrValue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x040a, code lost:
    
        if (a.xk1.g(c(r13, r11), "1") != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x040c, code lost:
    
        r1.setSupported(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00de, code lost:
    
        if (r10.equals("option-sh") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012a, code lost:
    
        if (r1.getOptions() != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012c, code lost:
    
        r1.setOptions(new java.util.ArrayList<>());
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0134, code lost:
    
        a.xk1.z(r11, "script");
        r1.setOptionsSh(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x011a, code lost:
    
        if (r10.equals("options-su") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0123, code lost:
    
        if (r10.equals("options-sh") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0177, code lost:
    
        if (r10.equals("visible") == false) goto L34;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x00c3. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0393  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(ActionNode actionNode, XmlPullParser xmlPullParser) {
        String str;
        int i;
        boolean z;
        String str2 = "title";
        if (xk1.g("title", xmlPullParser.getName())) {
            String nextText = xmlPullParser.nextText();
            xk1.z(nextText, "parser.nextText()");
            actionNode.setTitle(nextText);
            return;
        }
        if (xk1.g("desc", xmlPullParser.getName())) {
            b(actionNode, xmlPullParser);
            return;
        }
        if (xk1.g("summary", xmlPullParser.getName())) {
            l(actionNode, xmlPullParser);
            return;
        }
        if (xk1.g("script", xmlPullParser.getName()) || xk1.g("set", xmlPullParser.getName()) || xk1.g("setstate", xmlPullParser.getName())) {
            String nextText2 = xmlPullParser.nextText();
            xk1.z(nextText2, "parser.nextText()");
            actionNode.setSetState(am1.D2(nextText2).toString());
            return;
        }
        if (xk1.g("lock", xmlPullParser.getName()) || xk1.g("lock-state", xmlPullParser.getName())) {
            String nextText3 = xmlPullParser.nextText();
            xk1.z(nextText3, "parser.nextText()");
            actionNode.setLockShell(nextText3);
            return;
        }
        if (!xk1.g("param", xmlPullParser.getName())) {
            if (this.h == null || !xk1.g("option", xmlPullParser.getName())) {
                if (xk1.g("resource", xmlPullParser.getName())) {
                    j(xmlPullParser);
                    return;
                }
                return;
            }
            ActionParamInfo actionParamInfo = this.h;
            xk1.x(actionParamInfo);
            if (actionParamInfo.getOptions() == null) {
                actionParamInfo.setOptions(new ArrayList<>());
            }
            mj1 mj1Var = new mj1();
            int attributeCount = xmlPullParser.getAttributeCount();
            for (int i2 = 0; i2 < attributeCount; i2++) {
                String attributeName = xmlPullParser.getAttributeName(i2);
                String attributeValue = xmlPullParser.getAttributeValue(i2);
                if (xk1.g(attributeName, "val") || xk1.g(attributeName, "value")) {
                    mj1Var.c = attributeValue;
                }
            }
            String nextText4 = xmlPullParser.nextText();
            mj1Var.f378a = nextText4;
            if (mj1Var.c == null) {
                xk1.x(nextText4);
                mj1Var.c = nextText4.toString();
            }
            ArrayList<mj1> options = actionParamInfo.getOptions();
            xk1.x(options);
            options.add(mj1Var);
            return;
        }
        if (this.g == null) {
            this.g = new ArrayList();
        }
        ActionParamInfo actionParamInfo2 = new ActionParamInfo();
        this.h = actionParamInfo2;
        int attributeCount2 = xmlPullParser.getAttributeCount();
        int i3 = 0;
        while (i3 < attributeCount2) {
            String attributeName2 = xmlPullParser.getAttributeName(i3);
            String attributeValue2 = xmlPullParser.getAttributeValue(i3);
            if (attributeName2 != null) {
                int hashCode = attributeName2.hashCode();
                Context context = this.f480a;
                i = attributeCount2;
                switch (hashCode) {
                    case -1854767153:
                        str = str2;
                        break;
                    case -1410210767:
                        str = str2;
                        break;
                    case -1410210754:
                        str = str2;
                        break;
                    case -1081186466:
                        str = str2;
                        if (attributeName2.equals("max-sh")) {
                            xk1.z(attributeValue2, "attrValue");
                            actionParamInfo2.setMax(Integer.parseInt(c(context, attributeValue2)));
                            break;
                        }
                        break;
                    case -1074096208:
                        str = str2;
                        if (attributeName2.equals("min-sh")) {
                            xk1.z(attributeValue2, "attrValue");
                            try {
                                actionParamInfo2.setMin(Integer.parseInt(c(context, attributeValue2)));
                                break;
                            } catch (Exception unused) {
                                break;
                            }
                        }
                        break;
                    case -891422895:
                        str = str2;
                        if (attributeName2.equals("suffix")) {
                            xk1.z(attributeValue2, "attrValue");
                            String lowerCase = attributeValue2.toLowerCase(Locale.ROOT);
                            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            int length = lowerCase.length() - 1;
                            boolean z2 = false;
                            int i4 = 0;
                            while (i4 <= length) {
                                boolean z3 = xk1.H(lowerCase.charAt(!z2 ? i4 : length), 32) <= 0;
                                if (z2) {
                                    if (!z3) {
                                        String obj = lowerCase.subSequence(i4, length + 1).toString();
                                        if (actionParamInfo2.getMime().length() == 0) {
                                            actionParamInfo2.setMime(nv1.W(obj));
                                        }
                                        actionParamInfo2.setSuffix(obj);
                                        break;
                                    } else {
                                        length--;
                                    }
                                } else if (z3) {
                                    i4++;
                                } else {
                                    z2 = true;
                                }
                            }
                            String obj2 = lowerCase.subSequence(i4, length + 1).toString();
                            if (actionParamInfo2.getMime().length() == 0) {
                            }
                            actionParamInfo2.setSuffix(obj2);
                        }
                        break;
                    case -866730430:
                        if (attributeName2.equals("readonly")) {
                            xk1.z(attributeValue2, "attrValue");
                            String lowerCase2 = attributeValue2.toLowerCase(Locale.ROOT);
                            xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            int length2 = lowerCase2.length() - 1;
                            boolean z4 = false;
                            int i5 = 0;
                            while (true) {
                                if (i5 <= length2) {
                                    str = str2;
                                    boolean z5 = xk1.H(lowerCase2.charAt(!z4 ? i5 : length2), 32) <= 0;
                                    if (z4) {
                                        if (z5) {
                                            length2--;
                                        }
                                    } else if (z5) {
                                        i5++;
                                    } else {
                                        str2 = str;
                                        z4 = true;
                                    }
                                    str2 = str;
                                } else {
                                    str = str2;
                                }
                            }
                            String obj3 = lowerCase2.subSequence(i5, length2 + 1).toString();
                            actionParamInfo2.setReadonly(xk1.g(obj3, "readonly") || xk1.g(obj3, "true") || xk1.g(obj3, "1"));
                            break;
                        }
                        str = str2;
                        break;
                    case -393139297:
                        if (attributeName2.equals("required")) {
                            actionParamInfo2.setRequired(xk1.g(attributeValue2, "true") || xk1.g(attributeValue2, "1") || xk1.g(attributeValue2, "required"));
                        }
                        str = str2;
                        break;
                    case 107876:
                        if (attributeName2.equals("max")) {
                            actionParamInfo2.setMax(Integer.parseInt(attributeValue2));
                        }
                        str = str2;
                        break;
                    case 108114:
                        if (attributeName2.equals("min")) {
                            actionParamInfo2.setMin(Integer.parseInt(attributeValue2));
                        }
                        str = str2;
                        break;
                    case 3079825:
                        if (attributeName2.equals("desc")) {
                            actionParamInfo2.setDesc(attributeValue2);
                        }
                        str = str2;
                        break;
                    case 3351604:
                        if (attributeName2.equals("mime")) {
                            xk1.z(attributeValue2, "attrValue");
                            String lowerCase3 = attributeValue2.toLowerCase(Locale.ROOT);
                            xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            actionParamInfo2.setMime(lowerCase3);
                        }
                        str = str2;
                        break;
                    case 3373707:
                        if (attributeName2.equals("name")) {
                            actionParamInfo2.setName(attributeValue2);
                        }
                        str = str2;
                        break;
                    case 3575610:
                        if (attributeName2.equals("type")) {
                            xk1.z(attributeValue2, "attrValue");
                            String lowerCase4 = attributeValue2.toLowerCase(Locale.ROOT);
                            xk1.z(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            int length3 = lowerCase4.length() - 1;
                            boolean z6 = false;
                            int i6 = 0;
                            while (i6 <= length3) {
                                boolean z7 = xk1.H(lowerCase4.charAt(!z6 ? i6 : length3), 32) <= 0;
                                if (z6) {
                                    if (z7) {
                                        length3--;
                                    } else {
                                        actionParamInfo2.setType(lowerCase4.subSequence(i6, length3 + 1).toString());
                                    }
                                } else if (z7) {
                                    i6++;
                                } else {
                                    z6 = true;
                                }
                            }
                            actionParamInfo2.setType(lowerCase4.subSequence(i6, length3 + 1).toString());
                        }
                        str = str2;
                        break;
                    case 96955127:
                        if (attributeName2.equals("exist")) {
                            xk1.z(attributeValue2, "attrValue");
                            if (!new File(attributeValue2).exists()) {
                                f30 f30Var = f30.f142a;
                                String M = f30.M("path-basic-info", attributeValue2, 10000L);
                                if (!am1.z2(M, "dir") && !am1.z2(M, "file")) {
                                    z = false;
                                    actionParamInfo2.setSupported(z);
                                }
                            }
                            z = true;
                            actionParamInfo2.setSupported(z);
                        }
                        str = str2;
                        break;
                    case 102727412:
                        if (attributeName2.equals("label")) {
                            actionParamInfo2.setLabel(attributeValue2);
                        }
                        str = str2;
                        break;
                    case 110371416:
                        if (attributeName2.equals(str2)) {
                            actionParamInfo2.setTitle(attributeValue2);
                        }
                        str = str2;
                        break;
                    case 111972721:
                        if (attributeName2.equals("value")) {
                            actionParamInfo2.setValue(attributeValue2);
                        }
                        str = str2;
                        break;
                    case 124732746:
                        if (attributeName2.equals("maxlength")) {
                            actionParamInfo2.setMaxLength(Integer.parseInt(attributeValue2));
                        }
                        str = str2;
                        break;
                    case 466743410:
                        break;
                    case 598246771:
                        if (attributeName2.equals("placeholder")) {
                            xk1.z(attributeValue2, "attrValue");
                            actionParamInfo2.setPlaceholder(attributeValue2);
                        }
                        str = str2;
                        break;
                    case 653829648:
                        if (attributeName2.equals("multiple")) {
                            actionParamInfo2.setMultiple(xk1.g(attributeValue2, "multiple") || xk1.g(attributeValue2, "true") || xk1.g(attributeValue2, "1"));
                        }
                        str = str2;
                        break;
                    case 1374438372:
                        break;
                    case 1374438385:
                        break;
                    case 1602416228:
                        if (attributeName2.equals("editable")) {
                            actionParamInfo2.setEditable(xk1.g(attributeValue2, "editable") || xk1.g(attributeValue2, "true") || xk1.g(attributeValue2, "1"));
                        }
                        str = str2;
                        break;
                    case 1732829925:
                        if (attributeName2.equals("separator")) {
                            xk1.z(attributeValue2, "attrValue");
                            actionParamInfo2.setSeparator(attributeValue2);
                        }
                        str = str2;
                        break;
                    case 1845386925:
                        break;
                    case 1943837072:
                        break;
                    default:
                        str = str2;
                        break;
                }
                i3++;
                attributeCount2 = i;
                str2 = str;
            } else {
                str = str2;
                i = attributeCount2;
            }
            i3++;
            attributeCount2 = i;
            str2 = str;
        }
        if (!actionParamInfo2.getSupported() || actionParamInfo2.getName() == null) {
            return;
        }
        String name = actionParamInfo2.getName();
        xk1.x(name);
        if (name.length() > 0) {
            ArrayList arrayList = this.g;
            xk1.x(arrayList);
            arrayList.add(actionParamInfo2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(PageNode pageNode, XmlPullParser xmlPullParser) {
        PageMenuOption pageMenuOption;
        String name = xmlPullParser.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1857640538:
                    if (name.equals("summary")) {
                        l(pageNode, xmlPullParser);
                        break;
                    }
                    break;
                case -1573254463:
                    if (!name.equals("menu-item")) {
                    }
                    pageMenuOption = (PageMenuOption) k(new PageMenuOption(this.d), xmlPullParser);
                    if (pageMenuOption == null) {
                        int attributeCount = xmlPullParser.getAttributeCount();
                        for (int i = 0; i < attributeCount; i++) {
                            String attributeValue = xmlPullParser.getAttributeValue(i);
                            String attributeName = xmlPullParser.getAttributeName(i);
                            if (attributeName != null) {
                                switch (attributeName.hashCode()) {
                                    case -891422895:
                                        if (!attributeName.equals("suffix")) {
                                            break;
                                        } else {
                                            xk1.z(attributeValue, "attrValue");
                                            Locale locale = Locale.ENGLISH;
                                            String l = dl1.l(locale, "ENGLISH", attributeValue, locale, "this as java.lang.String).toLowerCase(locale)");
                                            int length = l.length() - 1;
                                            int i2 = 0;
                                            boolean z = false;
                                            while (i2 <= length) {
                                                boolean z2 = xk1.H(l.charAt(!z ? i2 : length), 32) <= 0;
                                                if (z) {
                                                    if (!z2) {
                                                        String obj = l.subSequence(i2, length + 1).toString();
                                                        if (pageMenuOption.getMime().length() == 0) {
                                                            pageMenuOption.setMime(nv1.W(obj));
                                                        }
                                                        pageMenuOption.setSuffix(obj);
                                                        break;
                                                    } else {
                                                        length--;
                                                    }
                                                } else if (z2) {
                                                    i2++;
                                                } else {
                                                    z = true;
                                                }
                                            }
                                            String obj2 = l.subSequence(i2, length + 1).toString();
                                            if (pageMenuOption.getMime().length() == 0) {
                                            }
                                            pageMenuOption.setSuffix(obj2);
                                        }
                                    case 3351604:
                                        if (attributeName.equals("mime")) {
                                            xk1.z(attributeValue, "attrValue");
                                            Locale locale2 = Locale.ENGLISH;
                                            pageMenuOption.setMime(dl1.l(locale2, "ENGLISH", attributeValue, locale2, "this as java.lang.String).toLowerCase(locale)"));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 3575610:
                                        if (attributeName.equals("type")) {
                                            xk1.z(attributeValue, "attrValue");
                                            pageMenuOption.setType(attributeValue);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 109780401:
                                        if (attributeName.equals("style")) {
                                            pageMenuOption.setFab(xk1.g(attributeValue, "fab"));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                        }
                        String nextText = xmlPullParser.nextText();
                        xk1.z(nextText, "parser.nextText()");
                        pageMenuOption.setTitle(nextText);
                        if (pageMenuOption.getKey().length() == 0) {
                            pageMenuOption.setKey(pageMenuOption.getTitle());
                        }
                        if (pageNode.getPageMenuOptions() == null) {
                            pageNode.setPageMenuOptions(new ArrayList<>());
                        }
                        ArrayList<PageMenuOption> pageMenuOptions = pageNode.getPageMenuOptions();
                        if (pageMenuOptions != null) {
                            pageMenuOptions.add(pageMenuOption);
                            break;
                        }
                    }
                    break;
                case -1354792126:
                    if (name.equals("config")) {
                        String nextText2 = xmlPullParser.nextText();
                        xk1.z(nextText2, "parser.nextText()");
                        pageNode.setPageConfigPath(nextText2);
                        break;
                    }
                    break;
                case -1010136971:
                    if (!name.equals("option")) {
                    }
                    pageMenuOption = (PageMenuOption) k(new PageMenuOption(this.d), xmlPullParser);
                    if (pageMenuOption == null) {
                    }
                    break;
                case -907685685:
                    if (!name.equals("script")) {
                    }
                    String nextText3 = xmlPullParser.nextText();
                    xk1.z(nextText3, "parser.nextText()");
                    pageNode.setPageHandlerSh(nextText3);
                    break;
                case -341064690:
                    if (name.equals("resource")) {
                        j(xmlPullParser);
                        break;
                    }
                    break;
                case -196357777:
                    if (!name.equals("lock-state")) {
                    }
                    String nextText4 = xmlPullParser.nextText();
                    xk1.z(nextText4, "parser.nextText()");
                    pageNode.setLockShell(nextText4);
                    break;
                case 113762:
                    if (!name.equals("set")) {
                    }
                    String nextText32 = xmlPullParser.nextText();
                    xk1.z(nextText32, "parser.nextText()");
                    pageNode.setPageHandlerSh(nextText32);
                    break;
                case 3079825:
                    if (name.equals("desc")) {
                        b(pageNode, xmlPullParser);
                        break;
                    }
                    break;
                case 3213227:
                    if (name.equals("html")) {
                        String nextText5 = xmlPullParser.nextText();
                        xk1.z(nextText5, "parser.nextText()");
                        pageNode.setOnlineHtmlPage(nextText5);
                        break;
                    }
                    break;
                case 3327275:
                    if (!name.equals("lock")) {
                    }
                    String nextText42 = xmlPullParser.nextText();
                    xk1.z(nextText42, "parser.nextText()");
                    pageNode.setLockShell(nextText42);
                    break;
                case 3347807:
                    if (!name.equals("menu")) {
                    }
                    pageMenuOption = (PageMenuOption) k(new PageMenuOption(this.d), xmlPullParser);
                    if (pageMenuOption == null) {
                    }
                    break;
                case 110371416:
                    if (name.equals("title")) {
                        String nextText6 = xmlPullParser.nextText();
                        xk1.z(nextText6, "parser.nextText()");
                        pageNode.setTitle(nextText6);
                        break;
                    }
                    break;
                case 692803402:
                    if (!name.equals("handler")) {
                    }
                    String nextText322 = xmlPullParser.nextText();
                    xk1.z(nextText322, "parser.nextText()");
                    pageNode.setPageHandlerSh(nextText322);
                    break;
                case 1736728947:
                    if (!name.equals("page-option")) {
                    }
                    pageMenuOption = (PageMenuOption) k(new PageMenuOption(this.d), xmlPullParser);
                    if (pageMenuOption == null) {
                    }
                    break;
                case 1988338616:
                    if (!name.equals("handler-sh")) {
                    }
                    String nextText3222 = xmlPullParser.nextText();
                    xk1.z(nextText3222, "parser.nextText()");
                    pageNode.setPageHandlerSh(nextText3222);
                    break;
                case 1995135739:
                    if (!name.equals("getstate")) {
                    }
                    String nextText32222 = xmlPullParser.nextText();
                    xk1.z(nextText32222, "parser.nextText()");
                    pageNode.setPageHandlerSh(nextText32222);
                    break;
            }
        }
    }

    public final void q(PickerNode pickerNode, XmlPullParser xmlPullParser) {
        if (xk1.g("title", xmlPullParser.getName())) {
            String nextText = xmlPullParser.nextText();
            xk1.z(nextText, "parser.nextText()");
            pickerNode.setTitle(nextText);
            return;
        }
        if (xk1.g("desc", xmlPullParser.getName())) {
            b(pickerNode, xmlPullParser);
            return;
        }
        if (xk1.g("summary", xmlPullParser.getName())) {
            l(pickerNode, xmlPullParser);
            return;
        }
        if (!xk1.g("option", xmlPullParser.getName())) {
            if (xk1.g("getstate", xmlPullParser.getName()) || xk1.g("get", xmlPullParser.getName())) {
                pickerNode.setGetState(xmlPullParser.nextText());
                return;
            }
            if (xk1.g("setstate", xmlPullParser.getName()) || xk1.g("set", xmlPullParser.getName())) {
                pickerNode.setSetState(xmlPullParser.nextText());
                return;
            }
            if (xk1.g("resource", xmlPullParser.getName())) {
                j(xmlPullParser);
                return;
            } else {
                if (xk1.g("lock", xmlPullParser.getName()) || xk1.g("lock-state", xmlPullParser.getName())) {
                    String nextText2 = xmlPullParser.nextText();
                    xk1.z(nextText2, "parser.nextText()");
                    pickerNode.setLockShell(nextText2);
                    return;
                }
                return;
            }
        }
        if (pickerNode.getOptions() == null) {
            pickerNode.setOptions(new ArrayList<>());
        }
        mj1 mj1Var = new mj1();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (xk1.g(attributeName, "val") || xk1.g(attributeName, "value")) {
                mj1Var.c = attributeValue;
            }
        }
        String nextText3 = xmlPullParser.nextText();
        mj1Var.f378a = nextText3;
        if (mj1Var.c == null) {
            xk1.x(nextText3);
            mj1Var.c = nextText3.toString();
        }
        ArrayList<mj1> options = pickerNode.getOptions();
        xk1.x(options);
        options.add(mj1Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void r(SwitchNode switchNode, XmlPullParser xmlPullParser) {
        String name = xmlPullParser.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1857640538:
                    if (name.equals("summary")) {
                        l(switchNode, xmlPullParser);
                        break;
                    }
                    break;
                case -341064690:
                    if (name.equals("resource")) {
                        j(xmlPullParser);
                        break;
                    }
                    break;
                case -196357777:
                    if (!name.equals("lock-state")) {
                    }
                    String nextText = xmlPullParser.nextText();
                    xk1.z(nextText, "parser.nextText()");
                    switchNode.setLockShell(nextText);
                    break;
                case 102230:
                    if (!name.equals("get")) {
                    }
                    String nextText2 = xmlPullParser.nextText();
                    xk1.z(nextText2, "parser.nextText()");
                    switchNode.setGetState(nextText2);
                    break;
                case 113762:
                    if (!name.equals("set")) {
                    }
                    switchNode.setSetState(xmlPullParser.nextText());
                    break;
                case 3079825:
                    if (name.equals("desc")) {
                        b(switchNode, xmlPullParser);
                        break;
                    }
                    break;
                case 3327275:
                    if (!name.equals("lock")) {
                    }
                    String nextText3 = xmlPullParser.nextText();
                    xk1.z(nextText3, "parser.nextText()");
                    switchNode.setLockShell(nextText3);
                    break;
                case 110371416:
                    if (name.equals("title")) {
                        String nextText4 = xmlPullParser.nextText();
                        xk1.z(nextText4, "parser.nextText()");
                        switchNode.setTitle(nextText4);
                        break;
                    }
                    break;
                case 1434023279:
                    if (!name.equals("setstate")) {
                    }
                    switchNode.setSetState(xmlPullParser.nextText());
                    break;
                case 1995135739:
                    if (!name.equals("getstate")) {
                    }
                    String nextText22 = xmlPullParser.nextText();
                    xk1.z(nextText22, "parser.nextText()");
                    switchNode.setGetState(nextText22);
                    break;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void s(TextNode textNode, XmlPullParser xmlPullParser) {
        boolean z;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        if (xk1.g("title", xmlPullParser.getName())) {
            String nextText = xmlPullParser.nextText();
            xk1.z(nextText, "parser.nextText()");
            textNode.setTitle(nextText);
        } else if (xk1.g("desc", xmlPullParser.getName())) {
            b(textNode, xmlPullParser);
        } else if (xk1.g("summary", xmlPullParser.getName())) {
            l(textNode, xmlPullParser);
        } else if (xk1.g("slice", xmlPullParser.getName())) {
            TextNode.TextRow textRow = new TextNode.TextRow();
            int attributeCount = xmlPullParser.getAttributeCount();
            for (int i = 0; i < attributeCount; i++) {
                String attributeName = xmlPullParser.getAttributeName(i);
                xk1.z(attributeName, "parser.getAttributeName(i)");
                String lowerCase = attributeName.toLowerCase(Locale.ROOT);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                String attributeValue = xmlPullParser.getAttributeValue(i);
                try {
                    z = true;
                } catch (Exception unused) {
                }
                switch (lowerCase.hashCode()) {
                    case -1655966961:
                        if (!lowerCase.equals("activity")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        textRow.setActivity$krscript_release_mini(attributeValue);
                        break;
                    case -1332194002:
                        if (!lowerCase.equals("background")) {
                            break;
                        }
                        textRow.setBgColor$krscript_release_mini(Color.parseColor(attributeValue));
                        break;
                    case -1183762788:
                        if (!lowerCase.equals("intent")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        textRow.setActivity$krscript_release_mini(attributeValue);
                        break;
                    case -1178781136:
                        if (!lowerCase.equals("italic")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1") && !xk1.g(attributeValue, "true") && !xk1.g(attributeValue, "italic")) {
                            z = false;
                        }
                        textRow.setItalic$krscript_release_mini(z);
                        break;
                    case -1026963764:
                        if (!lowerCase.equals("underline")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1") && !xk1.g(attributeValue, "true") && !xk1.g(attributeValue, "underline")) {
                            z = false;
                        }
                        textRow.setUnderline$krscript_release_mini(z);
                        break;
                    case -907685685:
                        if (!lowerCase.equals("script")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        textRow.setOnClickScript$krscript_release_mini(attributeValue);
                        break;
                    case -175307202:
                        if (!lowerCase.equals("bgcolor")) {
                            break;
                        }
                        textRow.setBgColor$krscript_release_mini(Color.parseColor(attributeValue));
                        break;
                    case 97:
                        if (!lowerCase.equals("a")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        textRow.setActivity$krscript_release_mini(attributeValue);
                        break;
                    case 98:
                        if (!lowerCase.equals("b")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1") && !xk1.g(attributeValue, "true") && !xk1.g(attributeValue, "bold")) {
                            z = false;
                        }
                        textRow.setBold$krscript_release_mini(z);
                        break;
                    case 105:
                        if (!lowerCase.equals("i")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1")) {
                            z = false;
                            break;
                        }
                        textRow.setItalic$krscript_release_mini(z);
                        break;
                    case 117:
                        if (!lowerCase.equals("u")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1")) {
                            z = false;
                            break;
                        }
                        textRow.setUnderline$krscript_release_mini(z);
                        break;
                    case 3141:
                        if (!lowerCase.equals("bg")) {
                            break;
                        }
                        textRow.setBgColor$krscript_release_mini(Color.parseColor(attributeValue));
                        break;
                    case 3669:
                        if (lowerCase.equals("sh")) {
                            xk1.z(attributeValue, "attrValue");
                            textRow.setDynamicTextSh$krscript_release_mini(attributeValue);
                            break;
                        } else {
                            break;
                        }
                    case 113291:
                        if (!lowerCase.equals("run")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        textRow.setOnClickScript$krscript_release_mini(attributeValue);
                        break;
                    case 3029637:
                        if (!lowerCase.equals("bold")) {
                            break;
                        }
                        if (!xk1.g(attributeValue, "1")) {
                            z = false;
                            break;
                        }
                        textRow.setBold$krscript_release_mini(z);
                        break;
                    case 3211051:
                        if (!lowerCase.equals("href")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        textRow.setLink$krscript_release_mini(attributeValue);
                        break;
                    case 3321850:
                        if (!lowerCase.equals("link")) {
                            break;
                        }
                        xk1.z(attributeValue, "attrValue");
                        textRow.setLink$krscript_release_mini(attributeValue);
                        break;
                    case 3530753:
                        if (lowerCase.equals("size")) {
                            xk1.z(attributeValue, "attrValue");
                            textRow.setSize$krscript_release_mini(Integer.parseInt(attributeValue));
                            break;
                        } else {
                            break;
                        }
                    case 92903173:
                        if (lowerCase.equals("align") && attributeValue != null) {
                            switch (attributeValue.hashCode()) {
                                case -1364013995:
                                    if (attributeValue.equals("center")) {
                                        textRow.setAlign$krscript_release_mini(Layout.Alignment.ALIGN_CENTER);
                                        break;
                                    } else {
                                        continue;
                                    }
                                case -1039745817:
                                    if (attributeValue.equals("normal")) {
                                        textRow.setAlign$krscript_release_mini(Layout.Alignment.ALIGN_NORMAL);
                                        break;
                                    } else {
                                        continue;
                                    }
                                case 3317767:
                                    if (attributeValue.equals("left") && Build.VERSION.SDK_INT >= 28) {
                                        try {
                                            alignment = Layout.Alignment.valueOf("ALIGN_LEFT");
                                        } catch (IllegalArgumentException unused2) {
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                        }
                                        textRow.setAlign$krscript_release_mini(alignment);
                                        break;
                                    }
                                    break;
                                case 108511772:
                                    if (attributeValue.equals("right") && Build.VERSION.SDK_INT >= 28) {
                                        try {
                                            alignment2 = Layout.Alignment.valueOf("ALIGN_RIGHT");
                                        } catch (IllegalArgumentException unused3) {
                                            alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                                        }
                                        textRow.setAlign$krscript_release_mini(alignment2);
                                        break;
                                    }
                                    break;
                                default:
                                    continue;
                            }
                            break;
                        }
                        break;
                    case 94001407:
                        if (lowerCase.equals("break")) {
                            if (!xk1.g(attributeValue, "1") && !xk1.g(attributeValue, "true") && !xk1.g(attributeValue, "break")) {
                                z = false;
                            }
                            textRow.setBreakRow$krscript_release_mini(z);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 94842723:
                        if (!lowerCase.equals("color")) {
                            break;
                        }
                        textRow.setColor$krscript_release_mini(Color.parseColor(attributeValue));
                        break;
                    case 1984457027:
                        if (!lowerCase.equals("foreground")) {
                            break;
                        }
                        textRow.setColor$krscript_release_mini(Color.parseColor(attributeValue));
                        break;
                }
            }
            textRow.setText$krscript_release_mini(xmlPullParser.nextText());
            textNode.getRows().add(textRow);
        } else if (xk1.g("resource", xmlPullParser.getName())) {
            j(xmlPullParser);
        }
    }
}
