/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.schema;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SchemaDependencies {
    private Map _dependencies = new HashMap();
    private Map _contributions = new HashMap();

    void registerDependency(String source, String target) {
        HashSet<String> depSet = (HashSet<String>)this._dependencies.get(target);
        if (depSet == null) {
            depSet = new HashSet<String>();
            this._dependencies.put(target, depSet);
        }
        depSet.add(source);
    }

    Set computeTransitiveClosure(List modifiedNamespaces) {
        ArrayList<String> nsList = new ArrayList<String>(modifiedNamespaces);
        HashSet<String> result = new HashSet<String>(modifiedNamespaces);
        for (int i = 0; i < nsList.size(); ++i) {
            Set deps = (Set)this._dependencies.get(nsList.get(i));
            if (deps == null) continue;
            Iterator it = deps.iterator();
            while (it.hasNext()) {
                String ns = (String)it.next();
                if (result.contains(ns)) continue;
                nsList.add(ns);
                result.add(ns);
            }
        }
        return result;
    }

    SchemaDependencies() {
    }

    SchemaDependencies(SchemaDependencies base, Set updatedNs) {
        Iterator it2;
        Iterator it = base._dependencies.keySet().iterator();
        while (it.hasNext()) {
            String target = (String)it.next();
            if (updatedNs.contains(target)) continue;
            HashSet<String> depSet = new HashSet<String>();
            this._dependencies.put(target, depSet);
            Set baseDepSet = (Set)base._dependencies.get(target);
            it2 = baseDepSet.iterator();
            while (it2.hasNext()) {
                String source = (String)it2.next();
                if (updatedNs.contains(source)) continue;
                depSet.add(source);
            }
        }
        it = base._contributions.keySet().iterator();
        while (it.hasNext()) {
            String ns = (String)it.next();
            if (updatedNs.contains(ns)) continue;
            ArrayList fileList = new ArrayList();
            this._contributions.put(ns, fileList);
            List baseFileList = (List)base._contributions.get(ns);
            it2 = baseFileList.iterator();
            while (it2.hasNext()) {
                fileList.add(it2.next());
            }
        }
    }

    void registerContribution(String ns, String fileURL) {
        ArrayList<String> fileList = (ArrayList<String>)this._contributions.get(ns);
        if (fileList == null) {
            fileList = new ArrayList<String>();
            this._contributions.put(ns, fileList);
        }
        fileList.add(fileURL);
    }

    boolean isFileRepresented(String fileURL) {
        Iterator it = this._contributions.values().iterator();
        while (it.hasNext()) {
            List fileList = (List)it.next();
            if (!fileList.contains(fileURL)) continue;
            return true;
        }
        return false;
    }

    List getFilesTouched(Set updatedNs) {
        ArrayList result = new ArrayList();
        Iterator it = updatedNs.iterator();
        while (it.hasNext()) {
            result.addAll((List)this._contributions.get(it.next()));
        }
        return result;
    }

    List getNamespacesTouched(Set modifiedFiles) {
        ArrayList<String> result = new ArrayList<String>();
        Iterator it = this._contributions.keySet().iterator();
        while (it.hasNext()) {
            String ns = (String)it.next();
            List files = (List)this._contributions.get(ns);
            for (int i = 0; i < files.size(); ++i) {
                if (!modifiedFiles.contains(files.get(i))) continue;
                result.add(ns);
            }
        }
        return result;
    }
}

