/*
 * Decompiled with CFR 0.152.
 */
package javax.xml.transform.dom;

import javax.xml.transform.Result;
import org.w3c.dom.Node;

public class DOMResult
implements Result {
    public static final String FEATURE = "http://javax.xml.transform.dom.DOMResult/feature";
    private Node node;
    private String systemId;

    public DOMResult() {
    }

    public DOMResult(Node node) {
        this.setNode(node);
    }

    public DOMResult(Node node, String string) {
        this.setNode(node);
        this.setSystemId(string);
    }

    public void setNode(Node node) {
        this.node = node;
    }

    public Node getNode() {
        return this.node;
    }

    public void setSystemId(String string) {
        this.systemId = string;
    }

    public String getSystemId() {
        return this.systemId;
    }
}

