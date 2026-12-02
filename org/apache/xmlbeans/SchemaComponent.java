/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaTypeSystem;

public interface SchemaComponent {
    public static final int TYPE = 0;
    public static final int ELEMENT = 1;
    public static final int ATTRIBUTE = 3;
    public static final int ATTRIBUTE_GROUP = 4;
    public static final int IDENTITY_CONSTRAINT = 5;
    public static final int MODEL_GROUP = 6;
    public static final int NOTATION = 7;
    public static final int ANNOTATION = 8;

    public int getComponentType();

    public SchemaTypeSystem getTypeSystem();

    public QName getName();

    public String getSourceName();

    public Ref getComponentRef();

    static class 1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$SchemaComponent;
    }

    public static abstract class Ref {
        private SchemaComponent _schemaComponent;
        private SchemaTypeSystem _schemaTypeSystem;
        public String _handle;
        static final /* synthetic */ boolean $assertionsDisabled;

        protected Ref(SchemaComponent schemaComponent) {
            this._schemaComponent = schemaComponent;
        }

        protected Ref(SchemaTypeSystem schemaTypeSystem, String handle) {
            if (!$assertionsDisabled && handle == null) {
                throw new AssertionError();
            }
            this._schemaTypeSystem = schemaTypeSystem;
            this._handle = handle;
        }

        public abstract int getComponentType();

        public final SchemaTypeSystem getTypeSystem() {
            return this._schemaTypeSystem;
        }

        public final synchronized SchemaComponent getComponent() {
            if (this._schemaComponent == null && this._handle != null) {
                this._schemaComponent = this._schemaTypeSystem.resolveHandle(this._handle);
                this._schemaTypeSystem = null;
            }
            return this._schemaComponent;
        }

        static {
            $assertionsDisabled = !(1.class$org$apache$xmlbeans$SchemaComponent == null ? (1.class$org$apache$xmlbeans$SchemaComponent = 1.class$("org.apache.xmlbeans.SchemaComponent")) : 1.class$org$apache$xmlbeans$SchemaComponent).desiredAssertionStatus();
        }
    }
}

