/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTArea3DChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTAreaChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTBar3DChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTBarChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTBubbleChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTCatAx
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTDTable
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTDateAx
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTDoughnutChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTLine3DChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTLineChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTOfPieChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTPie3DChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTRadarChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTSerAx
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTStockChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTSurface3DChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTSurfaceChart
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1Area3DChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1AreaChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1Bar3DChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1BarChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1BubbleChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1CatAxList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1DateAxList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1DoughnutChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1Line3DChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1LineChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1OfPieChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1Pie3DChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1PieChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1RadarChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1ScatterChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1SerAxList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1StockChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1Surface3DChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1SurfaceChartList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl$1ValAxList
 */
package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTArea3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAreaChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBar3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBarChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBubbleChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTCatAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDTable;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDateAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDoughnutChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLayout;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLine3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLineChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTOfPieChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPie3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPieChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPlotArea;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTRadarChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStockChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurface3DChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurfaceChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTValAx;
import org.openxmlformats.schemas.drawingml.x2006.chart.impl.CTPlotAreaImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTPlotAreaImpl
extends XmlComplexContentImpl
implements CTPlotArea {
    private static final QName LAYOUT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "layout");
    private static final QName AREACHART$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "areaChart");
    private static final QName AREA3DCHART$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "area3DChart");
    private static final QName LINECHART$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "lineChart");
    private static final QName LINE3DCHART$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "line3DChart");
    private static final QName STOCKCHART$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "stockChart");
    private static final QName RADARCHART$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "radarChart");
    private static final QName SCATTERCHART$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "scatterChart");
    private static final QName PIECHART$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pieChart");
    private static final QName PIE3DCHART$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pie3DChart");
    private static final QName DOUGHNUTCHART$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "doughnutChart");
    private static final QName BARCHART$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "barChart");
    private static final QName BAR3DCHART$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "bar3DChart");
    private static final QName OFPIECHART$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ofPieChart");
    private static final QName SURFACECHART$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "surfaceChart");
    private static final QName SURFACE3DCHART$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "surface3DChart");
    private static final QName BUBBLECHART$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "bubbleChart");
    private static final QName VALAX$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "valAx");
    private static final QName CATAX$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "catAx");
    private static final QName DATEAX$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dateAx");
    private static final QName SERAX$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "serAx");
    private static final QName DTABLE$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "dTable");
    private static final QName SPPR$44 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
    private static final QName EXTLST$46 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");

    public CTPlotAreaImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLayout getLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLayout cTLayout = null;
            cTLayout = (CTLayout)((Object)this.get_store().find_element_user(LAYOUT$0, 0));
            if (cTLayout == null) {
                return null;
            }
            return cTLayout;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LAYOUT$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLayout(CTLayout cTLayout) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLayout cTLayout2 = null;
            cTLayout2 = (CTLayout)((Object)this.get_store().find_element_user(LAYOUT$0, 0));
            if (cTLayout2 == null) {
                cTLayout2 = (CTLayout)((Object)this.get_store().add_element_user(LAYOUT$0));
            }
            cTLayout2.set(cTLayout);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLayout addNewLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLayout cTLayout = null;
            cTLayout = (CTLayout)((Object)this.get_store().add_element_user(LAYOUT$0));
            return cTLayout;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LAYOUT$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTAreaChart> getAreaChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AreaChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAreaChart[] getAreaChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(AREACHART$2, arrayList);
            CTAreaChart[] cTAreaChartArray = new CTAreaChart[arrayList.size()];
            arrayList.toArray(cTAreaChartArray);
            return cTAreaChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAreaChart getAreaChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAreaChart cTAreaChart = null;
            cTAreaChart = (CTAreaChart)this.get_store().find_element_user(AREACHART$2, n);
            if (cTAreaChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTAreaChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAreaChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(AREACHART$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAreaChartArray(CTAreaChart[] cTAreaChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTAreaChartArray, AREACHART$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAreaChartArray(int n, CTAreaChart cTAreaChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAreaChart cTAreaChart2 = null;
            cTAreaChart2 = (CTAreaChart)this.get_store().find_element_user(AREACHART$2, n);
            if (cTAreaChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTAreaChart2.set((XmlObject)cTAreaChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAreaChart insertNewAreaChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAreaChart cTAreaChart = null;
            cTAreaChart = (CTAreaChart)this.get_store().insert_element_user(AREACHART$2, n);
            return cTAreaChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAreaChart addNewAreaChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAreaChart cTAreaChart = null;
            cTAreaChart = (CTAreaChart)this.get_store().add_element_user(AREACHART$2);
            return cTAreaChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAreaChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(AREACHART$2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTArea3DChart> getArea3DChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new Area3DChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTArea3DChart[] getArea3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(AREA3DCHART$4, arrayList);
            CTArea3DChart[] cTArea3DChartArray = new CTArea3DChart[arrayList.size()];
            arrayList.toArray(cTArea3DChartArray);
            return cTArea3DChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTArea3DChart getArea3DChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTArea3DChart cTArea3DChart = null;
            cTArea3DChart = (CTArea3DChart)this.get_store().find_element_user(AREA3DCHART$4, n);
            if (cTArea3DChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTArea3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfArea3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(AREA3DCHART$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setArea3DChartArray(CTArea3DChart[] cTArea3DChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTArea3DChartArray, AREA3DCHART$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setArea3DChartArray(int n, CTArea3DChart cTArea3DChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTArea3DChart cTArea3DChart2 = null;
            cTArea3DChart2 = (CTArea3DChart)this.get_store().find_element_user(AREA3DCHART$4, n);
            if (cTArea3DChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTArea3DChart2.set((XmlObject)cTArea3DChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTArea3DChart insertNewArea3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTArea3DChart cTArea3DChart = null;
            cTArea3DChart = (CTArea3DChart)this.get_store().insert_element_user(AREA3DCHART$4, n);
            return cTArea3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTArea3DChart addNewArea3DChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTArea3DChart cTArea3DChart = null;
            cTArea3DChart = (CTArea3DChart)this.get_store().add_element_user(AREA3DCHART$4);
            return cTArea3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeArea3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(AREA3DCHART$4, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTLineChart> getLineChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new LineChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLineChart[] getLineChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(LINECHART$6, arrayList);
            CTLineChart[] cTLineChartArray = new CTLineChart[arrayList.size()];
            arrayList.toArray(cTLineChartArray);
            return cTLineChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLineChart getLineChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLineChart cTLineChart = null;
            cTLineChart = (CTLineChart)this.get_store().find_element_user(LINECHART$6, n);
            if (cTLineChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTLineChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfLineChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LINECHART$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLineChartArray(CTLineChart[] cTLineChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTLineChartArray, LINECHART$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLineChartArray(int n, CTLineChart cTLineChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLineChart cTLineChart2 = null;
            cTLineChart2 = (CTLineChart)this.get_store().find_element_user(LINECHART$6, n);
            if (cTLineChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTLineChart2.set((XmlObject)cTLineChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLineChart insertNewLineChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLineChart cTLineChart = null;
            cTLineChart = (CTLineChart)this.get_store().insert_element_user(LINECHART$6, n);
            return cTLineChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLineChart addNewLineChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLineChart cTLineChart = null;
            cTLineChart = (CTLineChart)this.get_store().add_element_user(LINECHART$6);
            return cTLineChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeLineChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LINECHART$6, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTLine3DChart> getLine3DChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new Line3DChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLine3DChart[] getLine3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(LINE3DCHART$8, arrayList);
            CTLine3DChart[] cTLine3DChartArray = new CTLine3DChart[arrayList.size()];
            arrayList.toArray(cTLine3DChartArray);
            return cTLine3DChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLine3DChart getLine3DChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLine3DChart cTLine3DChart = null;
            cTLine3DChart = (CTLine3DChart)this.get_store().find_element_user(LINE3DCHART$8, n);
            if (cTLine3DChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTLine3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfLine3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LINE3DCHART$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLine3DChartArray(CTLine3DChart[] cTLine3DChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTLine3DChartArray, LINE3DCHART$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLine3DChartArray(int n, CTLine3DChart cTLine3DChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLine3DChart cTLine3DChart2 = null;
            cTLine3DChart2 = (CTLine3DChart)this.get_store().find_element_user(LINE3DCHART$8, n);
            if (cTLine3DChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTLine3DChart2.set((XmlObject)cTLine3DChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLine3DChart insertNewLine3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLine3DChart cTLine3DChart = null;
            cTLine3DChart = (CTLine3DChart)this.get_store().insert_element_user(LINE3DCHART$8, n);
            return cTLine3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTLine3DChart addNewLine3DChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLine3DChart cTLine3DChart = null;
            cTLine3DChart = (CTLine3DChart)this.get_store().add_element_user(LINE3DCHART$8);
            return cTLine3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeLine3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LINE3DCHART$8, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTStockChart> getStockChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new StockChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTStockChart[] getStockChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(STOCKCHART$10, arrayList);
            CTStockChart[] cTStockChartArray = new CTStockChart[arrayList.size()];
            arrayList.toArray(cTStockChartArray);
            return cTStockChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTStockChart getStockChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStockChart cTStockChart = null;
            cTStockChart = (CTStockChart)this.get_store().find_element_user(STOCKCHART$10, n);
            if (cTStockChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTStockChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfStockChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(STOCKCHART$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setStockChartArray(CTStockChart[] cTStockChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTStockChartArray, STOCKCHART$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setStockChartArray(int n, CTStockChart cTStockChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStockChart cTStockChart2 = null;
            cTStockChart2 = (CTStockChart)this.get_store().find_element_user(STOCKCHART$10, n);
            if (cTStockChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTStockChart2.set((XmlObject)cTStockChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTStockChart insertNewStockChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStockChart cTStockChart = null;
            cTStockChart = (CTStockChart)this.get_store().insert_element_user(STOCKCHART$10, n);
            return cTStockChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTStockChart addNewStockChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStockChart cTStockChart = null;
            cTStockChart = (CTStockChart)this.get_store().add_element_user(STOCKCHART$10);
            return cTStockChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeStockChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(STOCKCHART$10, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTRadarChart> getRadarChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new RadarChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRadarChart[] getRadarChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(RADARCHART$12, arrayList);
            CTRadarChart[] cTRadarChartArray = new CTRadarChart[arrayList.size()];
            arrayList.toArray(cTRadarChartArray);
            return cTRadarChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRadarChart getRadarChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRadarChart cTRadarChart = null;
            cTRadarChart = (CTRadarChart)this.get_store().find_element_user(RADARCHART$12, n);
            if (cTRadarChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTRadarChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfRadarChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RADARCHART$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRadarChartArray(CTRadarChart[] cTRadarChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTRadarChartArray, RADARCHART$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRadarChartArray(int n, CTRadarChart cTRadarChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRadarChart cTRadarChart2 = null;
            cTRadarChart2 = (CTRadarChart)this.get_store().find_element_user(RADARCHART$12, n);
            if (cTRadarChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTRadarChart2.set((XmlObject)cTRadarChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRadarChart insertNewRadarChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRadarChart cTRadarChart = null;
            cTRadarChart = (CTRadarChart)this.get_store().insert_element_user(RADARCHART$12, n);
            return cTRadarChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTRadarChart addNewRadarChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRadarChart cTRadarChart = null;
            cTRadarChart = (CTRadarChart)this.get_store().add_element_user(RADARCHART$12);
            return cTRadarChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeRadarChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RADARCHART$12, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTScatterChart> getScatterChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ScatterChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTScatterChart[] getScatterChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SCATTERCHART$14, arrayList);
            CTScatterChart[] cTScatterChartArray = new CTScatterChart[arrayList.size()];
            arrayList.toArray(cTScatterChartArray);
            return cTScatterChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTScatterChart getScatterChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTScatterChart cTScatterChart = null;
            cTScatterChart = (CTScatterChart)((Object)this.get_store().find_element_user(SCATTERCHART$14, n));
            if (cTScatterChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTScatterChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfScatterChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SCATTERCHART$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setScatterChartArray(CTScatterChart[] cTScatterChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTScatterChartArray, SCATTERCHART$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setScatterChartArray(int n, CTScatterChart cTScatterChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTScatterChart cTScatterChart2 = null;
            cTScatterChart2 = (CTScatterChart)((Object)this.get_store().find_element_user(SCATTERCHART$14, n));
            if (cTScatterChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTScatterChart2.set(cTScatterChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTScatterChart insertNewScatterChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTScatterChart cTScatterChart = null;
            cTScatterChart = (CTScatterChart)((Object)this.get_store().insert_element_user(SCATTERCHART$14, n));
            return cTScatterChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTScatterChart addNewScatterChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTScatterChart cTScatterChart = null;
            cTScatterChart = (CTScatterChart)((Object)this.get_store().add_element_user(SCATTERCHART$14));
            return cTScatterChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeScatterChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SCATTERCHART$14, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPieChart> getPieChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new PieChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPieChart[] getPieChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(PIECHART$16, arrayList);
            CTPieChart[] cTPieChartArray = new CTPieChart[arrayList.size()];
            arrayList.toArray(cTPieChartArray);
            return cTPieChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPieChart getPieChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPieChart cTPieChart = null;
            cTPieChart = (CTPieChart)((Object)this.get_store().find_element_user(PIECHART$16, n));
            if (cTPieChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPieChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfPieChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PIECHART$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPieChartArray(CTPieChart[] cTPieChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPieChartArray, PIECHART$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPieChartArray(int n, CTPieChart cTPieChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPieChart cTPieChart2 = null;
            cTPieChart2 = (CTPieChart)((Object)this.get_store().find_element_user(PIECHART$16, n));
            if (cTPieChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPieChart2.set(cTPieChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPieChart insertNewPieChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPieChart cTPieChart = null;
            cTPieChart = (CTPieChart)((Object)this.get_store().insert_element_user(PIECHART$16, n));
            return cTPieChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPieChart addNewPieChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPieChart cTPieChart = null;
            cTPieChart = (CTPieChart)((Object)this.get_store().add_element_user(PIECHART$16));
            return cTPieChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removePieChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PIECHART$16, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPie3DChart> getPie3DChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new Pie3DChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPie3DChart[] getPie3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(PIE3DCHART$18, arrayList);
            CTPie3DChart[] cTPie3DChartArray = new CTPie3DChart[arrayList.size()];
            arrayList.toArray(cTPie3DChartArray);
            return cTPie3DChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPie3DChart getPie3DChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPie3DChart cTPie3DChart = null;
            cTPie3DChart = (CTPie3DChart)this.get_store().find_element_user(PIE3DCHART$18, n);
            if (cTPie3DChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPie3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfPie3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PIE3DCHART$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPie3DChartArray(CTPie3DChart[] cTPie3DChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTPie3DChartArray, PIE3DCHART$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPie3DChartArray(int n, CTPie3DChart cTPie3DChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPie3DChart cTPie3DChart2 = null;
            cTPie3DChart2 = (CTPie3DChart)this.get_store().find_element_user(PIE3DCHART$18, n);
            if (cTPie3DChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPie3DChart2.set((XmlObject)cTPie3DChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPie3DChart insertNewPie3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPie3DChart cTPie3DChart = null;
            cTPie3DChart = (CTPie3DChart)this.get_store().insert_element_user(PIE3DCHART$18, n);
            return cTPie3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPie3DChart addNewPie3DChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPie3DChart cTPie3DChart = null;
            cTPie3DChart = (CTPie3DChart)this.get_store().add_element_user(PIE3DCHART$18);
            return cTPie3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removePie3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PIE3DCHART$18, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTDoughnutChart> getDoughnutChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DoughnutChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDoughnutChart[] getDoughnutChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DOUGHNUTCHART$20, arrayList);
            CTDoughnutChart[] cTDoughnutChartArray = new CTDoughnutChart[arrayList.size()];
            arrayList.toArray(cTDoughnutChartArray);
            return cTDoughnutChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDoughnutChart getDoughnutChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDoughnutChart cTDoughnutChart = null;
            cTDoughnutChart = (CTDoughnutChart)this.get_store().find_element_user(DOUGHNUTCHART$20, n);
            if (cTDoughnutChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTDoughnutChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDoughnutChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DOUGHNUTCHART$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDoughnutChartArray(CTDoughnutChart[] cTDoughnutChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTDoughnutChartArray, DOUGHNUTCHART$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDoughnutChartArray(int n, CTDoughnutChart cTDoughnutChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDoughnutChart cTDoughnutChart2 = null;
            cTDoughnutChart2 = (CTDoughnutChart)this.get_store().find_element_user(DOUGHNUTCHART$20, n);
            if (cTDoughnutChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTDoughnutChart2.set((XmlObject)cTDoughnutChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDoughnutChart insertNewDoughnutChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDoughnutChart cTDoughnutChart = null;
            cTDoughnutChart = (CTDoughnutChart)this.get_store().insert_element_user(DOUGHNUTCHART$20, n);
            return cTDoughnutChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDoughnutChart addNewDoughnutChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDoughnutChart cTDoughnutChart = null;
            cTDoughnutChart = (CTDoughnutChart)this.get_store().add_element_user(DOUGHNUTCHART$20);
            return cTDoughnutChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDoughnutChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DOUGHNUTCHART$20, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBarChart> getBarChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new BarChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBarChart[] getBarChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BARCHART$22, arrayList);
            CTBarChart[] cTBarChartArray = new CTBarChart[arrayList.size()];
            arrayList.toArray(cTBarChartArray);
            return cTBarChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBarChart getBarChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBarChart cTBarChart = null;
            cTBarChart = (CTBarChart)this.get_store().find_element_user(BARCHART$22, n);
            if (cTBarChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBarChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBarChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BARCHART$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBarChartArray(CTBarChart[] cTBarChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTBarChartArray, BARCHART$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBarChartArray(int n, CTBarChart cTBarChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBarChart cTBarChart2 = null;
            cTBarChart2 = (CTBarChart)this.get_store().find_element_user(BARCHART$22, n);
            if (cTBarChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBarChart2.set((XmlObject)cTBarChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBarChart insertNewBarChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBarChart cTBarChart = null;
            cTBarChart = (CTBarChart)this.get_store().insert_element_user(BARCHART$22, n);
            return cTBarChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBarChart addNewBarChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBarChart cTBarChart = null;
            cTBarChart = (CTBarChart)this.get_store().add_element_user(BARCHART$22);
            return cTBarChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBarChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BARCHART$22, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBar3DChart> getBar3DChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new Bar3DChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBar3DChart[] getBar3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BAR3DCHART$24, arrayList);
            CTBar3DChart[] cTBar3DChartArray = new CTBar3DChart[arrayList.size()];
            arrayList.toArray(cTBar3DChartArray);
            return cTBar3DChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBar3DChart getBar3DChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBar3DChart cTBar3DChart = null;
            cTBar3DChart = (CTBar3DChart)this.get_store().find_element_user(BAR3DCHART$24, n);
            if (cTBar3DChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBar3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBar3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BAR3DCHART$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBar3DChartArray(CTBar3DChart[] cTBar3DChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTBar3DChartArray, BAR3DCHART$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBar3DChartArray(int n, CTBar3DChart cTBar3DChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBar3DChart cTBar3DChart2 = null;
            cTBar3DChart2 = (CTBar3DChart)this.get_store().find_element_user(BAR3DCHART$24, n);
            if (cTBar3DChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBar3DChart2.set((XmlObject)cTBar3DChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBar3DChart insertNewBar3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBar3DChart cTBar3DChart = null;
            cTBar3DChart = (CTBar3DChart)this.get_store().insert_element_user(BAR3DCHART$24, n);
            return cTBar3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBar3DChart addNewBar3DChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBar3DChart cTBar3DChart = null;
            cTBar3DChart = (CTBar3DChart)this.get_store().add_element_user(BAR3DCHART$24);
            return cTBar3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBar3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BAR3DCHART$24, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTOfPieChart> getOfPieChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new OfPieChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOfPieChart[] getOfPieChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(OFPIECHART$26, arrayList);
            CTOfPieChart[] cTOfPieChartArray = new CTOfPieChart[arrayList.size()];
            arrayList.toArray(cTOfPieChartArray);
            return cTOfPieChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOfPieChart getOfPieChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfPieChart cTOfPieChart = null;
            cTOfPieChart = (CTOfPieChart)this.get_store().find_element_user(OFPIECHART$26, n);
            if (cTOfPieChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTOfPieChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfOfPieChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(OFPIECHART$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setOfPieChartArray(CTOfPieChart[] cTOfPieChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTOfPieChartArray, OFPIECHART$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setOfPieChartArray(int n, CTOfPieChart cTOfPieChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfPieChart cTOfPieChart2 = null;
            cTOfPieChart2 = (CTOfPieChart)this.get_store().find_element_user(OFPIECHART$26, n);
            if (cTOfPieChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTOfPieChart2.set((XmlObject)cTOfPieChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOfPieChart insertNewOfPieChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfPieChart cTOfPieChart = null;
            cTOfPieChart = (CTOfPieChart)this.get_store().insert_element_user(OFPIECHART$26, n);
            return cTOfPieChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOfPieChart addNewOfPieChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfPieChart cTOfPieChart = null;
            cTOfPieChart = (CTOfPieChart)this.get_store().add_element_user(OFPIECHART$26);
            return cTOfPieChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeOfPieChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(OFPIECHART$26, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSurfaceChart> getSurfaceChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SurfaceChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurfaceChart[] getSurfaceChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SURFACECHART$28, arrayList);
            CTSurfaceChart[] cTSurfaceChartArray = new CTSurfaceChart[arrayList.size()];
            arrayList.toArray(cTSurfaceChartArray);
            return cTSurfaceChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurfaceChart getSurfaceChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurfaceChart cTSurfaceChart = null;
            cTSurfaceChart = (CTSurfaceChart)this.get_store().find_element_user(SURFACECHART$28, n);
            if (cTSurfaceChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSurfaceChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSurfaceChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SURFACECHART$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSurfaceChartArray(CTSurfaceChart[] cTSurfaceChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTSurfaceChartArray, SURFACECHART$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSurfaceChartArray(int n, CTSurfaceChart cTSurfaceChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurfaceChart cTSurfaceChart2 = null;
            cTSurfaceChart2 = (CTSurfaceChart)this.get_store().find_element_user(SURFACECHART$28, n);
            if (cTSurfaceChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSurfaceChart2.set((XmlObject)cTSurfaceChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurfaceChart insertNewSurfaceChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurfaceChart cTSurfaceChart = null;
            cTSurfaceChart = (CTSurfaceChart)this.get_store().insert_element_user(SURFACECHART$28, n);
            return cTSurfaceChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurfaceChart addNewSurfaceChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurfaceChart cTSurfaceChart = null;
            cTSurfaceChart = (CTSurfaceChart)this.get_store().add_element_user(SURFACECHART$28);
            return cTSurfaceChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSurfaceChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SURFACECHART$28, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSurface3DChart> getSurface3DChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new Surface3DChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurface3DChart[] getSurface3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SURFACE3DCHART$30, arrayList);
            CTSurface3DChart[] cTSurface3DChartArray = new CTSurface3DChart[arrayList.size()];
            arrayList.toArray(cTSurface3DChartArray);
            return cTSurface3DChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurface3DChart getSurface3DChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurface3DChart cTSurface3DChart = null;
            cTSurface3DChart = (CTSurface3DChart)this.get_store().find_element_user(SURFACE3DCHART$30, n);
            if (cTSurface3DChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSurface3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSurface3DChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SURFACE3DCHART$30);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSurface3DChartArray(CTSurface3DChart[] cTSurface3DChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTSurface3DChartArray, SURFACE3DCHART$30);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSurface3DChartArray(int n, CTSurface3DChart cTSurface3DChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurface3DChart cTSurface3DChart2 = null;
            cTSurface3DChart2 = (CTSurface3DChart)this.get_store().find_element_user(SURFACE3DCHART$30, n);
            if (cTSurface3DChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSurface3DChart2.set((XmlObject)cTSurface3DChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurface3DChart insertNewSurface3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurface3DChart cTSurface3DChart = null;
            cTSurface3DChart = (CTSurface3DChart)this.get_store().insert_element_user(SURFACE3DCHART$30, n);
            return cTSurface3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSurface3DChart addNewSurface3DChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSurface3DChart cTSurface3DChart = null;
            cTSurface3DChart = (CTSurface3DChart)this.get_store().add_element_user(SURFACE3DCHART$30);
            return cTSurface3DChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSurface3DChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SURFACE3DCHART$30, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBubbleChart> getBubbleChartList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new BubbleChartList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBubbleChart[] getBubbleChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BUBBLECHART$32, arrayList);
            CTBubbleChart[] cTBubbleChartArray = new CTBubbleChart[arrayList.size()];
            arrayList.toArray(cTBubbleChartArray);
            return cTBubbleChartArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBubbleChart getBubbleChartArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBubbleChart cTBubbleChart = null;
            cTBubbleChart = (CTBubbleChart)this.get_store().find_element_user(BUBBLECHART$32, n);
            if (cTBubbleChart == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBubbleChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBubbleChartArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUBBLECHART$32);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBubbleChartArray(CTBubbleChart[] cTBubbleChartArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTBubbleChartArray, BUBBLECHART$32);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBubbleChartArray(int n, CTBubbleChart cTBubbleChart) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBubbleChart cTBubbleChart2 = null;
            cTBubbleChart2 = (CTBubbleChart)this.get_store().find_element_user(BUBBLECHART$32, n);
            if (cTBubbleChart2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBubbleChart2.set((XmlObject)cTBubbleChart);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBubbleChart insertNewBubbleChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBubbleChart cTBubbleChart = null;
            cTBubbleChart = (CTBubbleChart)this.get_store().insert_element_user(BUBBLECHART$32, n);
            return cTBubbleChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBubbleChart addNewBubbleChart() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBubbleChart cTBubbleChart = null;
            cTBubbleChart = (CTBubbleChart)this.get_store().add_element_user(BUBBLECHART$32);
            return cTBubbleChart;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBubbleChart(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUBBLECHART$32, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTValAx> getValAxList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ValAxList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTValAx[] getValAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(VALAX$34, arrayList);
            CTValAx[] cTValAxArray = new CTValAx[arrayList.size()];
            arrayList.toArray(cTValAxArray);
            return cTValAxArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTValAx getValAxArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTValAx cTValAx = null;
            cTValAx = (CTValAx)((Object)this.get_store().find_element_user(VALAX$34, n));
            if (cTValAx == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTValAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfValAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(VALAX$34);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setValAxArray(CTValAx[] cTValAxArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTValAxArray, VALAX$34);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setValAxArray(int n, CTValAx cTValAx) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTValAx cTValAx2 = null;
            cTValAx2 = (CTValAx)((Object)this.get_store().find_element_user(VALAX$34, n));
            if (cTValAx2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTValAx2.set(cTValAx);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTValAx insertNewValAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTValAx cTValAx = null;
            cTValAx = (CTValAx)((Object)this.get_store().insert_element_user(VALAX$34, n));
            return cTValAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTValAx addNewValAx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTValAx cTValAx = null;
            cTValAx = (CTValAx)((Object)this.get_store().add_element_user(VALAX$34));
            return cTValAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeValAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(VALAX$34, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTCatAx> getCatAxList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CatAxList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTCatAx[] getCatAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CATAX$36, arrayList);
            CTCatAx[] cTCatAxArray = new CTCatAx[arrayList.size()];
            arrayList.toArray(cTCatAxArray);
            return cTCatAxArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTCatAx getCatAxArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCatAx cTCatAx = null;
            cTCatAx = (CTCatAx)this.get_store().find_element_user(CATAX$36, n);
            if (cTCatAx == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTCatAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCatAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CATAX$36);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCatAxArray(CTCatAx[] cTCatAxArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTCatAxArray, CATAX$36);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCatAxArray(int n, CTCatAx cTCatAx) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCatAx cTCatAx2 = null;
            cTCatAx2 = (CTCatAx)this.get_store().find_element_user(CATAX$36, n);
            if (cTCatAx2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTCatAx2.set((XmlObject)cTCatAx);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTCatAx insertNewCatAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCatAx cTCatAx = null;
            cTCatAx = (CTCatAx)this.get_store().insert_element_user(CATAX$36, n);
            return cTCatAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTCatAx addNewCatAx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCatAx cTCatAx = null;
            cTCatAx = (CTCatAx)this.get_store().add_element_user(CATAX$36);
            return cTCatAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeCatAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CATAX$36, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTDateAx> getDateAxList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DateAxList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDateAx[] getDateAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DATEAX$38, arrayList);
            CTDateAx[] cTDateAxArray = new CTDateAx[arrayList.size()];
            arrayList.toArray(cTDateAxArray);
            return cTDateAxArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDateAx getDateAxArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDateAx cTDateAx = null;
            cTDateAx = (CTDateAx)this.get_store().find_element_user(DATEAX$38, n);
            if (cTDateAx == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTDateAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDateAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DATEAX$38);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDateAxArray(CTDateAx[] cTDateAxArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTDateAxArray, DATEAX$38);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDateAxArray(int n, CTDateAx cTDateAx) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDateAx cTDateAx2 = null;
            cTDateAx2 = (CTDateAx)this.get_store().find_element_user(DATEAX$38, n);
            if (cTDateAx2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTDateAx2.set((XmlObject)cTDateAx);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDateAx insertNewDateAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDateAx cTDateAx = null;
            cTDateAx = (CTDateAx)this.get_store().insert_element_user(DATEAX$38, n);
            return cTDateAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDateAx addNewDateAx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDateAx cTDateAx = null;
            cTDateAx = (CTDateAx)this.get_store().add_element_user(DATEAX$38);
            return cTDateAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDateAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DATEAX$38, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTSerAx> getSerAxList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SerAxList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSerAx[] getSerAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SERAX$40, arrayList);
            CTSerAx[] cTSerAxArray = new CTSerAx[arrayList.size()];
            arrayList.toArray(cTSerAxArray);
            return cTSerAxArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSerAx getSerAxArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSerAx cTSerAx = null;
            cTSerAx = (CTSerAx)this.get_store().find_element_user(SERAX$40, n);
            if (cTSerAx == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTSerAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSerAxArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SERAX$40);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSerAxArray(CTSerAx[] cTSerAxArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTSerAxArray, SERAX$40);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSerAxArray(int n, CTSerAx cTSerAx) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSerAx cTSerAx2 = null;
            cTSerAx2 = (CTSerAx)this.get_store().find_element_user(SERAX$40, n);
            if (cTSerAx2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTSerAx2.set((XmlObject)cTSerAx);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSerAx insertNewSerAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSerAx cTSerAx = null;
            cTSerAx = (CTSerAx)this.get_store().insert_element_user(SERAX$40, n);
            return cTSerAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTSerAx addNewSerAx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSerAx cTSerAx = null;
            cTSerAx = (CTSerAx)this.get_store().add_element_user(SERAX$40);
            return cTSerAx;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSerAx(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SERAX$40, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDTable getDTable() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDTable cTDTable = null;
            cTDTable = (CTDTable)this.get_store().find_element_user(DTABLE$42, 0);
            if (cTDTable == null) {
                return null;
            }
            return cTDTable;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetDTable() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DTABLE$42) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDTable(CTDTable cTDTable) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDTable cTDTable2 = null;
            cTDTable2 = (CTDTable)this.get_store().find_element_user(DTABLE$42, 0);
            if (cTDTable2 == null) {
                cTDTable2 = (CTDTable)this.get_store().add_element_user(DTABLE$42);
            }
            cTDTable2.set((XmlObject)cTDTable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDTable addNewDTable() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDTable cTDTable = null;
            cTDTable = (CTDTable)this.get_store().add_element_user(DTABLE$42);
            return cTDTable;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetDTable() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DTABLE$42, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTShapeProperties getSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShapeProperties cTShapeProperties = null;
            cTShapeProperties = (CTShapeProperties)((Object)this.get_store().find_element_user(SPPR$44, 0));
            if (cTShapeProperties == null) {
                return null;
            }
            return cTShapeProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SPPR$44) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSpPr(CTShapeProperties cTShapeProperties) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShapeProperties cTShapeProperties2 = null;
            cTShapeProperties2 = (CTShapeProperties)((Object)this.get_store().find_element_user(SPPR$44, 0));
            if (cTShapeProperties2 == null) {
                cTShapeProperties2 = (CTShapeProperties)((Object)this.get_store().add_element_user(SPPR$44));
            }
            cTShapeProperties2.set(cTShapeProperties);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTShapeProperties addNewSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShapeProperties cTShapeProperties = null;
            cTShapeProperties = (CTShapeProperties)((Object)this.get_store().add_element_user(SPPR$44));
            return cTShapeProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SPPR$44, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTExtensionList getExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTExtensionList cTExtensionList = null;
            cTExtensionList = (CTExtensionList)this.get_store().find_element_user(EXTLST$46, 0);
            if (cTExtensionList == null) {
                return null;
            }
            return cTExtensionList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EXTLST$46) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setExtLst(CTExtensionList cTExtensionList) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTExtensionList cTExtensionList2 = null;
            cTExtensionList2 = (CTExtensionList)this.get_store().find_element_user(EXTLST$46, 0);
            if (cTExtensionList2 == null) {
                cTExtensionList2 = (CTExtensionList)this.get_store().add_element_user(EXTLST$46);
            }
            cTExtensionList2.set((XmlObject)cTExtensionList);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTExtensionList addNewExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTExtensionList cTExtensionList = null;
            cTExtensionList = (CTExtensionList)this.get_store().add_element_user(EXTLST$46);
            return cTExtensionList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EXTLST$46, 0);
        }
    }
}

