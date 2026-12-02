/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javafx.application.Platform
 *  javafx.concurrent.Task
 *  javafx.concurrent.WorkerStateEvent
 *  javafx.event.EventHandler
 *  javafx.fxml.FXML
 *  javafx.scene.Scene
 *  javafx.scene.control.Alert
 *  javafx.scene.control.Alert$AlertType
 *  javafx.scene.control.CheckBox
 *  javafx.scene.control.ComboBox
 *  javafx.scene.control.Label
 *  javafx.scene.control.TextField
 *  javafx.scene.control.TextInputDialog
 *  javafx.scene.image.Image
 *  javafx.scene.image.ImageView
 *  javafx.scene.media.Media
 *  javafx.scene.media.MediaPlayer
 *  javafx.stage.Window
 */
package net.hbr;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.api.client.http.HttpResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Consumer;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Window;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.hbr.GoogleSpreadSheet;
import net.hbr.MainClassKt;
import net.hbr.MainPanel;
import net.hbr.MainPanelController;
import net.hbr.Mercari;
import net.hbr.MercariSearchIndexItemResponse;
import net.hbr.MercariSearchIndexResponse;
import net.hbr.SearchCondition;
import net.hbr.mercariproto.Items;
import net.hbr.mercariproto.Search;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFCreationHelper;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFHyperlink;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010=\u001a\u00020>H\u0007J\b\u0010?\u001a\u00020>H\u0002J\u0006\u0010@\u001a\u00020AJ\b\u0010B\u001a\u00020>H\u0007J\b\u0010C\u001a\u00020>H\u0007J\u0010\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0001H\u0002J\b\u0010G\u001a\u00020>H\u0007J\b\u0010H\u001a\u00020>H\u0002J\f\u0010I\u001a\b\u0012\u0004\u0012\u00020&0%J\b\u0010J\u001a\u00020>H\u0007J\u000e\u0010K\u001a\u00020>2\u0006\u0010L\u001a\u00020&J\b\u0010M\u001a\u00020>H\u0007J\b\u0010N\u001a\u00020>H\u0007R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\bR$\u0010.\u001a\b\u0012\u0004\u0012\u00020&0/8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\f\"\u0004\b6\u0010\u000eR\u001a\u00107\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001c08X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010:\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0006\"\u0004\b<\u0010\b\u00a8\u0006O"}, d2={"Lnet/hbr/MainPanelController;", "", "()V", "lowerPrice", "Ljavafx/scene/control/TextField;", "getLowerPrice", "()Ljavafx/scene/control/TextField;", "setLowerPrice", "(Ljavafx/scene/control/TextField;)V", "onlyFreeShippingCheck", "Ljavafx/scene/control/CheckBox;", "getOnlyFreeShippingCheck", "()Ljavafx/scene/control/CheckBox;", "setOnlyFreeShippingCheck", "(Ljavafx/scene/control/CheckBox;)V", "onlyNewCheck", "getOnlyNewCheck", "setOnlyNewCheck", "prImageBox1", "Ljavafx/scene/image/ImageView;", "getPrImageBox1", "()Ljavafx/scene/image/ImageView;", "setPrImageBox1", "(Ljavafx/scene/image/ImageView;)V", "prImageBox2", "getPrImageBox2", "setPrImageBox2", "prImageLinkURL1", "", "prImageLinkURL2", "runUntilLabel", "Ljavafx/scene/control/Label;", "getRunUntilLabel", "()Ljavafx/scene/control/Label;", "setRunUntilLabel", "(Ljavafx/scene/control/Label;)V", "searchConditions", "", "Lnet/hbr/SearchCondition;", "getSearchConditions", "()Ljava/util/List;", "setSearchConditions", "(Ljava/util/List;)V", "searchKeywordField", "getSearchKeywordField", "setSearchKeywordField", "selectSavedConditions", "Ljavafx/scene/control/ComboBox;", "getSelectSavedConditions", "()Ljavafx/scene/control/ComboBox;", "setSelectSavedConditions", "(Ljavafx/scene/control/ComboBox;)V", "soldOutCheck", "getSoldOutCheck", "setSoldOutCheck", "statusConvertTable", "", "", "upperPrice", "getUpperPrice", "setUpperPrice", "_old_startResearchButtonClick", "", "applySeachConditionsFromxlsx", "checkOrCreateSearchConditionFile", "Lorg/apache/poi/ss/usermodel/Workbook;", "clickPRBannerImage1", "clickPRBannerImage2", "getResultObjectFromProtoBuf", "Lnet/hbr/mercariproto/Items$SearchEntitiesResponse;", "response", "initialize", "playBellSound", "readConditionsFromXlsx", "saveConditionClick", "saveConditionToXlsx", "condition", "selectSavedConditionsChanged", "startResearchButtonClick", "mercariResearchExcel"})
public final class MainPanelController {
    @NotNull
    private List<SearchCondition> searchConditions = this.readConditionsFromXlsx();
    @FXML
    @NotNull
    public TextField searchKeywordField;
    @FXML
    @NotNull
    public CheckBox soldOutCheck;
    @FXML
    @NotNull
    public CheckBox onlyNewCheck;
    @FXML
    @NotNull
    public CheckBox onlyFreeShippingCheck;
    @FXML
    @NotNull
    public TextField lowerPrice;
    @FXML
    @NotNull
    public TextField upperPrice;
    @FXML
    @NotNull
    public ImageView prImageBox1;
    @FXML
    @NotNull
    public ImageView prImageBox2;
    @FXML
    @NotNull
    public ComboBox<SearchCondition> selectSavedConditions;
    @FXML
    @NotNull
    public Label runUntilLabel;
    private String prImageLinkURL1 = "";
    private String prImageLinkURL2 = "";
    private Map<Integer, String> statusConvertTable = MapsKt.mapOf(TuplesKt.to(1, "on_sale"), TuplesKt.to(2, "trading"), TuplesKt.to(3, "sold_out"), TuplesKt.to(4, "stop"), TuplesKt.to(5, "cancel"), TuplesKt.to(6, "admin_cancel"));

    @NotNull
    public final List<SearchCondition> getSearchConditions() {
        return this.searchConditions;
    }

    public final void setSearchConditions(@NotNull List<SearchCondition> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.searchConditions = list;
    }

    @NotNull
    public final TextField getSearchKeywordField() {
        TextField textField = this.searchKeywordField;
        if (textField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchKeywordField");
        }
        return textField;
    }

    public final void setSearchKeywordField(@NotNull TextField textField) {
        Intrinsics.checkParameterIsNotNull(textField, "<set-?>");
        this.searchKeywordField = textField;
    }

    @NotNull
    public final CheckBox getSoldOutCheck() {
        CheckBox checkBox = this.soldOutCheck;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soldOutCheck");
        }
        return checkBox;
    }

    public final void setSoldOutCheck(@NotNull CheckBox checkBox) {
        Intrinsics.checkParameterIsNotNull(checkBox, "<set-?>");
        this.soldOutCheck = checkBox;
    }

    @NotNull
    public final CheckBox getOnlyNewCheck() {
        CheckBox checkBox = this.onlyNewCheck;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlyNewCheck");
        }
        return checkBox;
    }

    public final void setOnlyNewCheck(@NotNull CheckBox checkBox) {
        Intrinsics.checkParameterIsNotNull(checkBox, "<set-?>");
        this.onlyNewCheck = checkBox;
    }

    @NotNull
    public final CheckBox getOnlyFreeShippingCheck() {
        CheckBox checkBox = this.onlyFreeShippingCheck;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlyFreeShippingCheck");
        }
        return checkBox;
    }

    public final void setOnlyFreeShippingCheck(@NotNull CheckBox checkBox) {
        Intrinsics.checkParameterIsNotNull(checkBox, "<set-?>");
        this.onlyFreeShippingCheck = checkBox;
    }

    @NotNull
    public final TextField getLowerPrice() {
        TextField textField = this.lowerPrice;
        if (textField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lowerPrice");
        }
        return textField;
    }

    public final void setLowerPrice(@NotNull TextField textField) {
        Intrinsics.checkParameterIsNotNull(textField, "<set-?>");
        this.lowerPrice = textField;
    }

    @NotNull
    public final TextField getUpperPrice() {
        TextField textField = this.upperPrice;
        if (textField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upperPrice");
        }
        return textField;
    }

    public final void setUpperPrice(@NotNull TextField textField) {
        Intrinsics.checkParameterIsNotNull(textField, "<set-?>");
        this.upperPrice = textField;
    }

    @NotNull
    public final ImageView getPrImageBox1() {
        ImageView imageView = this.prImageBox1;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prImageBox1");
        }
        return imageView;
    }

    public final void setPrImageBox1(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.prImageBox1 = imageView;
    }

    @NotNull
    public final ImageView getPrImageBox2() {
        ImageView imageView = this.prImageBox2;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prImageBox2");
        }
        return imageView;
    }

    public final void setPrImageBox2(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.prImageBox2 = imageView;
    }

    @NotNull
    public final ComboBox<SearchCondition> getSelectSavedConditions() {
        ComboBox<SearchCondition> comboBox = this.selectSavedConditions;
        if (comboBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSavedConditions");
        }
        return comboBox;
    }

    public final void setSelectSavedConditions(@NotNull ComboBox<SearchCondition> comboBox) {
        Intrinsics.checkParameterIsNotNull(comboBox, "<set-?>");
        this.selectSavedConditions = comboBox;
    }

    @NotNull
    public final Label getRunUntilLabel() {
        Label label = this.runUntilLabel;
        if (label == null) {
            Intrinsics.throwUninitializedPropertyAccessException("runUntilLabel");
        }
        return label;
    }

    public final void setRunUntilLabel(@NotNull Label label) {
        Intrinsics.checkParameterIsNotNull(label, "<set-?>");
        this.runUntilLabel = label;
    }

    /*
     * WARNING - void declaration
     */
    @FXML
    public final void initialize() {
        Object object;
        Object object2;
        ImageView imageView;
        Object object3;
        ImageView imageView2;
        MainClassKt.getLogger().debug("fxml controller initialized");
        List<List<Object>> prData = GoogleSpreadSheet.INSTANCE.getRowDataFromSheet();
        MainClassKt.getLogger().info("PR data from sheets : {}", (Object)prData);
        ImageView imageView3 = this.prImageBox1;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prImageBox1");
        }
        Object object4 = imageView3;
        try {
            imageView2 = object4;
            object3 = new Image(prData.get(0).get(0).toString());
        }
        catch (Exception exception) {
            void e;
            imageView2 = object4;
            MainClassKt.getLogger().error("image load from sheet exception : ", (Throwable)e);
            object3 = null;
        }
        imageView2.setImage(object3);
        ImageView imageView4 = this.prImageBox2;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prImageBox2");
        }
        object4 = imageView4;
        try {
            imageView = object4;
            object3 = new Image(prData.get(2).get(0).toString());
        }
        catch (Exception e) {
            imageView = object4;
            MainClassKt.getLogger().error("image load from sheet exception : ", e);
            object3 = null;
        }
        imageView.setImage(object3);
        object4 = this;
        try {
            object2 = object4;
            object3 = prData.get(1).get(0).toString();
        }
        catch (Exception e) {
            object2 = object4;
            MainClassKt.getLogger().error("PR url 1 from sheet exception : ", e);
            object3 = "";
        }
        object2.prImageLinkURL1 = object3;
        object4 = this;
        try {
            object = object4;
            object3 = prData.get(3).get(0).toString();
        }
        catch (Exception e) {
            object = object4;
            MainClassKt.getLogger().error("PR url 2 from sheet exception : ", e);
            object3 = "";
        }
        object.prImageLinkURL2 = object3;
        Date date = new Date(MainClassKt.getRunUntil() * 1000L);
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Label label = this.runUntilLabel;
        if (label == null) {
            Intrinsics.throwUninitializedPropertyAccessException("runUntilLabel");
        }
        StringBuilder stringBuilder = new StringBuilder().append("\u30c4\u30fc\u30eb\u4f7f\u7528\u671f\u9650\uff1a").append(fmt.format(date)).append(" (Ver: ");
        Package package_ = initialize.1.INSTANCE.getClass().getPackage();
        Intrinsics.checkExpressionValueIsNotNull(package_, "::main.javaClass.`package`");
        label.setText(stringBuilder.append(package_.getImplementationVersion()).append(')').toString());
        this.applySeachConditionsFromxlsx();
    }

    private final void applySeachConditionsFromxlsx() {
        this.searchConditions = this.readConditionsFromXlsx();
        ComboBox<SearchCondition> comboBox = this.selectSavedConditions;
        if (comboBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSavedConditions");
        }
        comboBox.getItems().clear();
        ComboBox<SearchCondition> comboBox2 = this.selectSavedConditions;
        if (comboBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSavedConditions");
        }
        comboBox2.getItems().add((Object)new SearchCondition(null, null, false, false, null, null, false, 127, null));
        ComboBox<SearchCondition> comboBox3 = this.selectSavedConditions;
        if (comboBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSavedConditions");
        }
        comboBox3.getItems().addAll((Collection)this.searchConditions);
    }

    /*
     * WARNING - void declaration
     */
    @FXML
    public final void _old_startResearchButtonClick() {
        void al;
        TextField textField = this.searchKeywordField;
        if (textField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchKeywordField");
        }
        Scene scene = textField.getScene();
        Intrinsics.checkExpressionValueIsNotNull(scene, "searchKeywordField.scene");
        Window ownerWindow = scene.getWindow();
        Logger logger2 = MainClassKt.getLogger();
        StringBuilder stringBuilder = new StringBuilder().append("check box state : ");
        CheckBox checkBox = this.soldOutCheck;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soldOutCheck");
        }
        StringBuilder stringBuilder2 = stringBuilder.append(checkBox.isSelected()).append(", text field : ");
        TextField textField2 = this.searchKeywordField;
        if (textField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchKeywordField");
        }
        logger2.debug(stringBuilder2.append(textField2.getText()).toString());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        Ref.ObjectRef objectRef2 = objectRef;
        boolean bl = false;
        boolean bl2 = false;
        Alert $this$apply = alert;
        boolean bl3 = false;
        $this$apply.setHeaderText("\u691c\u7d22\u3092\u958b\u59cb\u3057\u307e\u3057\u305f\u3002");
        Alert alert2 = alert;
        objectRef2.element = alert2;
        ((Alert)al.element).initOwner(ownerWindow);
        ((Alert)al.element).show();
        ExecutorService exec = Executors.newSingleThreadExecutor();
        Task<Void> task2 = new Task<Void>(this, (Ref.ObjectRef)al){
            final /* synthetic */ MainPanelController this$0;
            final /* synthetic */ Ref.ObjectRef $al;

            /*
             * WARNING - void declaration
             */
            @Nullable
            protected Void call() {
                Mercari client = Mercari.INSTANCE;
                HashMap<K, V> baseParams = MapsKt.hashMapOf(TuplesKt.to("status", this.this$0.getSoldOutCheck().isSelected() ? "sold_out,trading" : "on_sale"), TuplesKt.to("limit", "100"), TuplesKt.to("keyword", this.this$0.getSearchKeywordField().getText()), TuplesKt.to("price_min", this.this$0.getLowerPrice().getText()), TuplesKt.to("price_max", this.this$0.getUpperPrice().getText()), TuplesKt.to("item_condition_id", this.this$0.getOnlyNewCheck().isSelected() ? "1" : ""), TuplesKt.to("shipping_payer_id", this.this$0.getOnlyFreeShippingCheck().isSelected() ? "2" : ""), TuplesKt.to("sort", "updated_time"), TuplesKt.to("order", "desc"));
                String r = Mercari.invoke$default(client, "search_index/search", false, baseParams, 2, null);
                MercariSearchIndexResponse obj = new ObjectMapper().readValue(r, MercariSearchIndexResponse.class);
                MainClassKt.getLogger().debug("1 page items : {}", (Object)obj.getData().length);
                ((Map)baseParams).put("page", "1");
                r = Mercari.invoke$default(client, "search_index/search", false, baseParams, 2, null);
                MercariSearchIndexResponse obj2 = new ObjectMapper().readValue(r, MercariSearchIndexResponse.class);
                MainClassKt.getLogger().debug("2 page items : {}", (Object)obj2.getData().length);
                ((Map)baseParams).put("page", "2");
                r = Mercari.invoke$default(client, "search_index/search", false, baseParams, 2, null);
                MercariSearchIndexResponse obj3 = new ObjectMapper().readValue(r, MercariSearchIndexResponse.class);
                MainClassKt.getLogger().debug("3 page items : {}", (Object)obj3.getData().length);
                ((Map)baseParams).put("page", "3");
                r = Mercari.invoke$default(client, "search_index/search", false, baseParams, 2, null);
                MercariSearchIndexResponse obj4 = new ObjectMapper().readValue(r, MercariSearchIndexResponse.class);
                MainClassKt.getLogger().debug("4 page items : {}", (Object)obj4.getData().length);
                ((Map)baseParams).put("page", "4");
                r = Mercari.invoke$default(client, "search_index/search", false, baseParams, 2, null);
                MercariSearchIndexResponse obj5 = new ObjectMapper().readValue(r, MercariSearchIndexResponse.class);
                MainClassKt.getLogger().debug("5 page items : {}", (Object)obj5.getData().length);
                ((Map)baseParams).put("page", "5");
                r = Mercari.invoke$default(client, "search_index/search", false, baseParams, 2, null);
                MercariSearchIndexResponse obj6 = new ObjectMapper().readValue(r, MercariSearchIndexResponse.class);
                MainClassKt.getLogger().debug("6 page items : {}", (Object)obj6.getData().length);
                boolean bl = false;
                List itemList = new ArrayList<E>();
                CollectionsKt.addAll((Collection)itemList, obj.getData());
                CollectionsKt.addAll((Collection)itemList, obj2.getData());
                CollectionsKt.addAll((Collection)itemList, obj3.getData());
                CollectionsKt.addAll((Collection)itemList, obj4.getData());
                CollectionsKt.addAll((Collection)itemList, obj5.getData());
                CollectionsKt.addAll((Collection)itemList, obj6.getData());
                String nowDate = new SimpleDateFormat("yyyyMMdd-HHmm").format(new Date());
                String fname = "\u30e1\u30eb\u30ab\u30ea\u30ea\u30b5\u30fc\u30c1\u7d50\u679c-" + nowDate + ".xlsx";
                File f = new File(fname);
                XSSFWorkbook wb = new XSSFWorkbook();
                XSSFSheet sheet = wb.createSheet();
                XSSFDrawing draw = sheet.createDrawingPatriarch();
                XSSFCreationHelper ch = wb.getCreationHelper();
                XSSFRow row = sheet.createRow(0);
                sheet.setColumnWidth(0, 4800);
                sheet.setColumnWidth(1, 4800);
                sheet.setColumnWidth(2, 12000);
                sheet.setColumnWidth(3, 3600);
                sheet.setColumnWidth(4, 3600);
                sheet.setColumnWidth(5, 3600);
                sheet.setColumnWidth(6, 6000);
                sheet.setColumnWidth(7, 6000);
                XSSFRow xSSFRow = row;
                boolean bl2 = false;
                boolean bl3 = false;
                XSSFRow $this$apply = xSSFRow;
                boolean bl4 = false;
                $this$apply.createCell(0).setCellValue("image");
                $this$apply.createCell(1).setCellValue("id");
                $this$apply.createCell(2).setCellValue("\u5546\u54c1\u540d");
                $this$apply.createCell(3).setCellValue("\u51fa\u54c1\u8005ID");
                $this$apply.createCell(4).setCellValue("status");
                $this$apply.createCell(5).setCellValue("\u4fa1\u683c");
                $this$apply.createCell(6).setCellValue("\u51fa\u54c1\u65e5");
                $this$apply.createCell(7).setCellValue("\u66f4\u65b0\u65e5(\u8ca9\u58f2\u65e5)");
                boolean bl5 = false;
                for (MercariSearchIndexItemResponse it : (Iterable)itemList) {
                    XSSFHyperlink link2;
                    XSSFFont font;
                    XSSFHyperlink link;
                    void index;
                    Platform.runLater((Runnable)new Runnable(this, (int)index){
                        final /* synthetic */ _old_startResearchButtonClick.task.1 this$0;
                        final /* synthetic */ int $index;

                        public final void run() {
                            ((Alert)this.this$0.$al.element).setContentText("" + '(' + this.$index + " \u5546\u54c1)");
                        }
                        {
                            this.this$0 = var1_1;
                            this.$index = n;
                        }
                    });
                    Date d = new Date(it.getCreated() * (long)1000);
                    SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
                    XSSFRow xSSFRow2 = row = sheet.createRow((int)(index + true));
                    Intrinsics.checkExpressionValueIsNotNull(xSSFRow2, "row");
                    xSSFRow2.setHeightInPoints(120.0f);
                    row.createCell(1).setCellValue(it.getId());
                    row.createCell(2).setCellValue(it.getName());
                    row.createCell(3).setCellValue(String.valueOf(it.getSeller().get("id")));
                    row.createCell(4).setCellValue(it.getStatus());
                    row.createCell(5).setCellValue(it.getPrice());
                    row.createCell(6).setCellValue(df.format(d));
                    row.createCell(7).setCellValue(df.format(new Date(it.getUpdated() * (long)1000)));
                    XSSFHyperlink xSSFHyperlink = link = ch.createHyperlink(1);
                    Intrinsics.checkExpressionValueIsNotNull(xSSFHyperlink, "link");
                    xSSFHyperlink.setAddress("https://item.mercari.com/jp/" + it.getId() + '/');
                    XSSFCellStyle style = wb.createCellStyle();
                    XSSFFont xSSFFont = font = wb.createFont();
                    Intrinsics.checkExpressionValueIsNotNull(xSSFFont, "font");
                    xSSFFont.setUnderline((byte)1);
                    font.setColor(IndexedColors.BLUE.index);
                    Object object = style;
                    boolean bl6 = false;
                    boolean bl7 = false;
                    Object $this$apply2 = object;
                    boolean bl8 = false;
                    ((XSSFCellStyle)$this$apply2).setFont(font);
                    ((XSSFCellStyle)$this$apply2).setAlignment((short)2);
                    ((XSSFCellStyle)$this$apply2).setVerticalAlignment((short)1);
                    object = row.getCell(1);
                    bl6 = false;
                    bl7 = false;
                    $this$apply2 = object;
                    boolean bl9 = false;
                    ((XSSFCell)$this$apply2).setCellStyle(style);
                    ((XSSFCell)$this$apply2).setHyperlink(link);
                    XSSFHyperlink xSSFHyperlink2 = link2 = ch.createHyperlink(1);
                    Intrinsics.checkExpressionValueIsNotNull(xSSFHyperlink2, "link2");
                    xSSFHyperlink2.setAddress("https://www.mercari.com/jp/u/" + it.getSeller().get("id") + '/');
                    XSSFCell xSSFCell = row.getCell(3);
                    bl7 = false;
                    boolean $this$apply22 = false;
                    XSSFCell $this$apply3 = xSSFCell;
                    boolean bl10 = false;
                    $this$apply3.setCellStyle(style);
                    $this$apply3.setHyperlink(link2);
                    URL url = new URL("https://static.mercdn.net/thumb/photos/" + it.getId() + "_1.jpg");
                    byte[] bimg = IOUtils.toByteArray(url.openStream());
                    int picid = wb.addPicture(bimg, 5);
                    XSSFClientAnchor anc = wb.getCreationHelper().createClientAnchor();
                    anc.setCol1(0);
                    anc.setCol2(1);
                    anc.setRow1((int)(index + true));
                    anc.setRow2((int)(index + 2));
                    anc.setDx1(95250);
                    anc.setDy1(95250);
                    anc.setDx2(-95250);
                    anc.setDy2(-95250);
                    XSSFClientAnchor xSSFClientAnchor = anc;
                    Intrinsics.checkExpressionValueIsNotNull(xSSFClientAnchor, "anc");
                    xSSFClientAnchor.setAnchorType(0);
                    draw.createPicture(anc, picid);
                    ++index;
                }
                FileOutputStream o = new FileOutputStream(f);
                wb.write(o);
                o.close();
                return null;
            }
            {
                this.this$0 = $outer;
                this.$al = $captured_local_variable$1;
            }
        };
        Future<?> future = exec.submit((Runnable)task2);
        task2.setOnSucceeded((EventHandler)new EventHandler<WorkerStateEvent>(this, ownerWindow, (Ref.ObjectRef)al){
            final /* synthetic */ MainPanelController this$0;
            final /* synthetic */ Window $ownerWindow;
            final /* synthetic */ Ref.ObjectRef $al;

            public final void handle(WorkerStateEvent it) {
                MainPanelController.access$playBellSound(this.this$0);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                boolean bl = false;
                boolean bl2 = false;
                Alert $this$apply = alert;
                boolean bl3 = false;
                $this$apply.setHeaderText("\u30c7\u30fc\u30bf\u53d6\u5f97\u5b8c\u4e86\uff01");
                $this$apply.setContentText("\u4fdd\u5b58\u3055\u308c\u305f\u30d5\u30a1\u30a4\u30eb\u3092\u78ba\u8a8d\u3057\u3066\u304f\u3060\u3055\u3044\u3002");
                $this$apply.initOwner(this.$ownerWindow);
                alert.show();
                ((Alert)this.$al.element).close();
            }
            {
                this.this$0 = mainPanelController;
                this.$ownerWindow = window;
                this.$al = objectRef;
            }
        });
        task2.setOnFailed((EventHandler)new EventHandler<WorkerStateEvent>(task2){
            final /* synthetic */ _old_startResearchButtonClick.task.1 $task;

            public final void handle(WorkerStateEvent it) {
                MainClassKt.getLogger().error("{}", this.$task.getException());
            }
            {
                this.$task = var1_1;
            }
        });
        MainClassKt.getLogger().info("research finished");
    }

    /*
     * WARNING - void declaration
     */
    @FXML
    public final void startResearchButtonClick() {
        void al;
        TextField textField = this.searchKeywordField;
        if (textField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchKeywordField");
        }
        Scene scene = textField.getScene();
        Intrinsics.checkExpressionValueIsNotNull(scene, "searchKeywordField.scene");
        Window ownerWindow = scene.getWindow();
        Logger logger2 = MainClassKt.getLogger();
        StringBuilder stringBuilder = new StringBuilder().append("check box state : ");
        CheckBox checkBox = this.soldOutCheck;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soldOutCheck");
        }
        StringBuilder stringBuilder2 = stringBuilder.append(checkBox.isSelected()).append(", text field : ");
        TextField textField2 = this.searchKeywordField;
        if (textField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchKeywordField");
        }
        logger2.debug(stringBuilder2.append(textField2.getText()).toString());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        Ref.ObjectRef objectRef2 = objectRef;
        boolean bl = false;
        boolean bl2 = false;
        Alert $this$apply = alert;
        boolean bl3 = false;
        $this$apply.setHeaderText("\u691c\u7d22\u3092\u958b\u59cb\u3057\u307e\u3057\u305f\u3002");
        Alert alert2 = alert;
        objectRef2.element = alert2;
        ((Alert)al.element).initOwner(ownerWindow);
        ((Alert)al.element).show();
        ExecutorService exec = Executors.newSingleThreadExecutor();
        Task<Void> task2 = new Task<Void>(this, (Ref.ObjectRef)al){
            final /* synthetic */ MainPanelController this$0;
            final /* synthetic */ Ref.ObjectRef $al;

            /*
             * WARNING - void declaration
             */
            @Nullable
            protected Void call() {
                List list;
                Object r;
                int n;
                Search.SearchCondition.Builder builder;
                Mercari client = Mercari.INSTANCE;
                Search.SearchCondition.Builder conditionBuilder = Search.SearchCondition.newBuilder().setKeyword(this.this$0.getSearchKeywordField().getText()).setSortField(1).addStatus(1);
                CharSequence charSequence = this.this$0.getLowerPrice().getText();
                boolean bl = false;
                boolean bl2 = false;
                if (!(charSequence == null || charSequence.length() == 0)) {
                    String string = this.this$0.getLowerPrice().getText();
                    Intrinsics.checkExpressionValueIsNotNull(string, "lowerPrice.text");
                    charSequence = string;
                    builder = conditionBuilder;
                    bl = false;
                    n = Integer.parseInt((String)charSequence);
                    builder.setPriceMin(n);
                }
                charSequence = this.this$0.getUpperPrice().getText();
                bl = false;
                bl2 = false;
                if (!(charSequence == null || charSequence.length() == 0)) {
                    String string = this.this$0.getUpperPrice().getText();
                    Intrinsics.checkExpressionValueIsNotNull(string, "upperPrice.text");
                    charSequence = string;
                    builder = conditionBuilder;
                    bl = false;
                    n = Integer.parseInt((String)charSequence);
                    builder.setPriceMax(n);
                }
                if (this.this$0.getSoldOutCheck().isSelected()) {
                    conditionBuilder.clearStatus().addStatus(2).addStatus(3);
                }
                if (this.this$0.getOnlyNewCheck().isSelected()) {
                    conditionBuilder.addItemCondition(1);
                }
                if (this.this$0.getOnlyFreeShippingCheck().isSelected()) {
                    conditionBuilder.addShippingPayer(2);
                }
                Search.SearchRequest.Builder baseRequestBuilder = Search.SearchRequest.newBuilder().setPageSize(120).setSearchSessionId("af3b488f-40bb-4123-abc4-06f3db56930e").setSearchCondition(conditionBuilder.build());
                byte[] byArray = baseRequestBuilder.build().toByteArray();
                Intrinsics.checkExpressionValueIsNotNull(byArray, "baseRequestBuilder.build().toByteArray()");
                Object object = r = client.invokeProtobuf("v2/entities:search", byArray);
                if (object == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.google.api.client.http.HttpResponse");
                }
                Items.SearchEntitiesResponse obj = MainPanelController.access$getResultObjectFromProtoBuf(this.this$0, (HttpResponse)object);
                MainClassKt.getLogger().debug("1 page items : {}", (Object)obj.getItemsCount());
                boolean bl3 = false;
                List itemList = list = (List)new ArrayList<E>();
                List<Items.ItemContext> list2 = obj.getItemsList();
                Intrinsics.checkExpressionValueIsNotNull(list2, "obj.itemsList");
                itemList.addAll((Collection)list2);
                Iterable $this$forEach$iv = CollectionsKt.listOf(1, 2);
                boolean $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    int it = ((Number)element$iv).intValue();
                    boolean bl4 = false;
                    baseRequestBuilder.setPageToken("v1:" + String.valueOf(it));
                    byte[] byArray2 = baseRequestBuilder.build().toByteArray();
                    Intrinsics.checkExpressionValueIsNotNull(byArray2, "baseRequestBuilder.build().toByteArray()");
                    Object object2 = r = client.invokeProtobuf("v2/entities:search", byArray2);
                    if (object2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.google.api.client.http.HttpResponse");
                    }
                    Items.SearchEntitiesResponse obj_ = MainPanelController.access$getResultObjectFromProtoBuf(this.this$0, (HttpResponse)object2);
                    MainClassKt.getLogger().debug("{} page items : {}", (Object)it, (Object)obj.getItemsCount());
                    List<Items.ItemContext> list3 = obj_.getItemsList();
                    Intrinsics.checkExpressionValueIsNotNull(list3, "obj_.itemsList");
                    itemList.addAll((Collection)list3);
                }
                String nowDate = new SimpleDateFormat("yyyyMMdd-HHmm").format(new Date());
                String fname = "\u30e1\u30eb\u30ab\u30ea\u30ea\u30b5\u30fc\u30c1\u7d50\u679c-" + nowDate + ".xlsx";
                File f = new File(fname);
                XSSFWorkbook wb = new XSSFWorkbook();
                XSSFSheet sheet = wb.createSheet();
                XSSFDrawing draw = sheet.createDrawingPatriarch();
                XSSFCreationHelper ch = wb.getCreationHelper();
                XSSFRow row = sheet.createRow(0);
                sheet.setColumnWidth(0, 5160);
                sheet.setColumnWidth(1, 4800);
                sheet.setColumnWidth(2, 12000);
                sheet.setColumnWidth(3, 3600);
                sheet.setColumnWidth(4, 3600);
                sheet.setColumnWidth(5, 3600);
                sheet.setColumnWidth(6, 6000);
                sheet.setColumnWidth(7, 6000);
                XSSFRow xSSFRow = row;
                boolean bl5 = false;
                boolean bl6 = false;
                XSSFRow $this$apply = xSSFRow;
                boolean bl7 = false;
                $this$apply.createCell(0).setCellValue("image");
                $this$apply.createCell(1).setCellValue("id");
                $this$apply.createCell(2).setCellValue("\u5546\u54c1\u540d");
                $this$apply.createCell(3).setCellValue("\u51fa\u54c1\u8005ID");
                $this$apply.createCell(4).setCellValue("status");
                $this$apply.createCell(5).setCellValue("\u4fa1\u683c");
                $this$apply.createCell(6).setCellValue("\u51fa\u54c1\u65e5");
                $this$apply.createCell(7).setCellValue("\u66f4\u65b0\u65e5(\u8ca9\u58f2\u65e5)");
                boolean bl8 = false;
                for (Items.ItemContext it : (Iterable)itemList) {
                    XSSFHyperlink link2;
                    XSSFFont font;
                    XSSFHyperlink link;
                    void index;
                    Platform.runLater((Runnable)new Runnable(this, (int)index){
                        final /* synthetic */ startResearchButtonClick.task.1 this$0;
                        final /* synthetic */ int $index;

                        public final void run() {
                            ((Alert)this.this$0.$al.element).setContentText("" + '(' + this.$index + " \u5546\u54c1)");
                        }
                        {
                            this.this$0 = var1_1;
                            this.$index = n;
                        }
                    });
                    Date d = new Date(it.getCreated() * (long)1000);
                    SimpleDateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
                    XSSFRow xSSFRow2 = row = sheet.createRow((int)(index + true));
                    Intrinsics.checkExpressionValueIsNotNull(xSSFRow2, "row");
                    xSSFRow2.setHeightInPoints(120.0f);
                    row.createCell(1).setCellValue(it.getId());
                    row.createCell(2).setCellValue(it.getName());
                    row.createCell(3).setCellValue(it.getSellerId());
                    row.createCell(4).setCellValue((String)MainPanelController.access$getStatusConvertTable$p(this.this$0).get(it.getStatus()));
                    row.createCell(5).setCellValue(it.getPrice());
                    row.createCell(6).setCellValue(df.format(d));
                    row.createCell(7).setCellValue(df.format(new Date(it.getUpdated() * (long)1000)));
                    XSSFHyperlink xSSFHyperlink = link = ch.createHyperlink(1);
                    Intrinsics.checkExpressionValueIsNotNull(xSSFHyperlink, "link");
                    xSSFHyperlink.setAddress("https://item.mercari.com/jp/" + it.getId() + '/');
                    XSSFCellStyle style = wb.createCellStyle();
                    XSSFFont xSSFFont = font = wb.createFont();
                    Intrinsics.checkExpressionValueIsNotNull(xSSFFont, "font");
                    xSSFFont.setUnderline((byte)1);
                    font.setColor(IndexedColors.BLUE.index);
                    Object object3 = style;
                    boolean bl9 = false;
                    boolean bl10 = false;
                    Object $this$apply2 = object3;
                    boolean bl11 = false;
                    ((XSSFCellStyle)$this$apply2).setFont(font);
                    ((XSSFCellStyle)$this$apply2).setAlignment((short)2);
                    ((XSSFCellStyle)$this$apply2).setVerticalAlignment((short)1);
                    object3 = row.getCell(1);
                    bl9 = false;
                    bl10 = false;
                    $this$apply2 = object3;
                    boolean bl12 = false;
                    ((XSSFCell)$this$apply2).setCellStyle(style);
                    ((XSSFCell)$this$apply2).setHyperlink(link);
                    XSSFHyperlink xSSFHyperlink2 = link2 = ch.createHyperlink(1);
                    Intrinsics.checkExpressionValueIsNotNull(xSSFHyperlink2, "link2");
                    xSSFHyperlink2.setAddress("https://www.mercari.com/jp/u/" + it.getSellerId() + '/');
                    XSSFCell xSSFCell = row.getCell(3);
                    bl10 = false;
                    boolean $this$apply22 = false;
                    XSSFCell $this$apply3 = xSSFCell;
                    boolean bl13 = false;
                    $this$apply3.setCellStyle(style);
                    $this$apply3.setHyperlink(link2);
                    URL url = new URL(it.getThumbnails(0));
                    URLConnection uRLConnection = url.openConnection();
                    if (uRLConnection == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.net.HttpURLConnection");
                    }
                    HttpURLConnection httpcon = (HttpURLConnection)uRLConnection;
                    httpcon.addRequestProperty("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_13_6) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/69.0.3497.100 Safari/537.36");
                    byte[] bimg = IOUtils.toByteArray(httpcon.getInputStream());
                    int picid = wb.addPicture(bimg, 5);
                    XSSFClientAnchor anc = wb.getCreationHelper().createClientAnchor();
                    anc.setCol1(0);
                    anc.setCol2(1);
                    anc.setRow1((int)(index + true));
                    anc.setRow2((int)(index + 2));
                    anc.setDx1(95250);
                    anc.setDy1(95250);
                    anc.setDx2(-95250);
                    anc.setDy2(-95250);
                    XSSFClientAnchor xSSFClientAnchor = anc;
                    Intrinsics.checkExpressionValueIsNotNull(xSSFClientAnchor, "anc");
                    xSSFClientAnchor.setAnchorType(0);
                    draw.createPicture(anc, picid);
                    ++index;
                }
                FileOutputStream o = new FileOutputStream(f);
                wb.write(o);
                o.close();
                return null;
            }
            {
                this.this$0 = $outer;
                this.$al = $captured_local_variable$1;
            }
        };
        Future<?> future = exec.submit((Runnable)task2);
        task2.setOnSucceeded((EventHandler)new EventHandler<WorkerStateEvent>(this, ownerWindow, (Ref.ObjectRef)al){
            final /* synthetic */ MainPanelController this$0;
            final /* synthetic */ Window $ownerWindow;
            final /* synthetic */ Ref.ObjectRef $al;

            public final void handle(WorkerStateEvent it) {
                MainPanelController.access$playBellSound(this.this$0);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                boolean bl = false;
                boolean bl2 = false;
                Alert $this$apply = alert;
                boolean bl3 = false;
                $this$apply.setHeaderText("\u30c7\u30fc\u30bf\u53d6\u5f97\u5b8c\u4e86\uff01");
                $this$apply.setContentText("\u4fdd\u5b58\u3055\u308c\u305f\u30d5\u30a1\u30a4\u30eb\u3092\u78ba\u8a8d\u3057\u3066\u304f\u3060\u3055\u3044\u3002");
                $this$apply.initOwner(this.$ownerWindow);
                alert.show();
                ((Alert)this.$al.element).close();
            }
            {
                this.this$0 = mainPanelController;
                this.$ownerWindow = window;
                this.$al = objectRef;
            }
        });
        task2.setOnFailed((EventHandler)new EventHandler<WorkerStateEvent>(task2){
            final /* synthetic */ startResearchButtonClick.task.1 $task;

            public final void handle(WorkerStateEvent it) {
                MainClassKt.getLogger().error("{}", this.$task.getException());
            }
            {
                this.$task = var1_1;
            }
        });
        MainClassKt.getLogger().info("research finished");
    }

    private final void playBellSound() {
        String string = this.getClass().getResource("/bell.m4a").toURI().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "this.javaClass.getResour\u2026.m4a\").toURI().toString()");
        String wav = string;
        Media sound = new Media(wav);
        MediaPlayer player = new MediaPlayer(sound);
        player.setVolume(0.3);
        player.play();
    }

    @FXML
    public final void clickPRBannerImage1() {
        MainClassKt.getLogger().info("PR url 1 : {}", (Object)this.prImageLinkURL1);
        CharSequence charSequence = this.prImageLinkURL1;
        boolean bl = false;
        if (!StringsKt.isBlank(charSequence)) {
            new MainPanel().getHostServices().showDocument(this.prImageLinkURL1);
        }
    }

    @FXML
    public final void clickPRBannerImage2() {
        MainClassKt.getLogger().info("PR url 2 : {}", (Object)this.prImageLinkURL2);
        CharSequence charSequence = this.prImageLinkURL2;
        boolean bl = false;
        if (!StringsKt.isBlank(charSequence)) {
            new MainPanel().getHostServices().showDocument(this.prImageLinkURL2);
        }
    }

    @FXML
    public final void saveConditionClick() {
        Ref.ObjectRef buftitle = new Ref.ObjectRef();
        TextInputDialog textInputDialog = new TextInputDialog();
        boolean bl = false;
        boolean bl2 = false;
        TextInputDialog $this$apply = textInputDialog;
        boolean bl3 = false;
        $this$apply.setHeaderText("\u691c\u7d22\u6761\u4ef6\u540d\u3092\u5165\u529b");
        $this$apply.setContentText("(\u5165\u529b\u306f\u5fc5\u9808\u3067\u3059)");
        TextInputDialog t = textInputDialog;
        Optional optional = t.showAndWait();
        Intrinsics.checkExpressionValueIsNotNull(optional, "t.showAndWait()");
        buftitle.element = optional;
        ((Optional)buftitle.element).ifPresent((Consumer)new Consumer<String>(this, buftitle){
            final /* synthetic */ MainPanelController this$0;
            final /* synthetic */ Ref.ObjectRef $buftitle;

            public final void accept(@NotNull String it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                MainClassKt.getLogger().debug("input text : {}", (Object)it);
                if (StringsKt.isBlank(it)) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    boolean bl = false;
                    boolean bl2 = false;
                    Alert $this$apply = alert;
                    boolean bl3 = false;
                    $this$apply.setHeaderText("\u4fdd\u5b58\u3055\u308c\u307e\u305b\u3093\u3067\u3057\u305f\u3002");
                    $this$apply.setContentText("\u6761\u4ef6\u540d\u306f\u5fc5\u9808\u3067\u3059");
                    alert.show();
                    return;
                }
                T t = ((Optional)this.$buftitle.element).get();
                Intrinsics.checkExpressionValueIsNotNull(t, "buftitle.get()");
                String string = (String)t;
                String string2 = this.this$0.getSearchKeywordField().getText();
                Intrinsics.checkExpressionValueIsNotNull(string2, "searchKeywordField.text");
                boolean bl = this.this$0.getOnlyNewCheck().isSelected();
                boolean bl4 = this.this$0.getOnlyFreeShippingCheck().isSelected();
                String string3 = this.this$0.getLowerPrice().getText();
                Intrinsics.checkExpressionValueIsNotNull(string3, "lowerPrice.text");
                String string4 = this.this$0.getUpperPrice().getText();
                Intrinsics.checkExpressionValueIsNotNull(string4, "upperPrice.text");
                SearchCondition c = new SearchCondition(string, string2, bl, bl4, string3, string4, this.this$0.getSoldOutCheck().isSelected());
                this.this$0.saveConditionToXlsx(c);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                boolean bl5 = false;
                boolean bl6 = false;
                Alert $this$apply = alert;
                boolean bl7 = false;
                $this$apply.setContentText("\u4fdd\u5b58\u3057\u307e\u3057\u305f\u3002");
                alert.show();
                MainPanelController.access$applySeachConditionsFromxlsx(this.this$0);
            }
            {
                this.this$0 = mainPanelController;
                this.$buftitle = objectRef;
            }
        });
    }

    @FXML
    public final void selectSavedConditionsChanged() {
        ComboBox<SearchCondition> comboBox = this.selectSavedConditions;
        if (comboBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSavedConditions");
        }
        SearchCondition c = (SearchCondition)comboBox.getValue();
        MainClassKt.getLogger().debug("selected, {}", (Object)c);
        TextField textField = this.searchKeywordField;
        if (textField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchKeywordField");
        }
        textField.setText(c.getKeyword());
        CheckBox checkBox = this.soldOutCheck;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soldOutCheck");
        }
        checkBox.setSelected(c.getOnlySold());
        CheckBox checkBox2 = this.onlyNewCheck;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlyNewCheck");
        }
        checkBox2.setSelected(c.getOnlyNew());
        CheckBox checkBox3 = this.onlyFreeShippingCheck;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlyFreeShippingCheck");
        }
        checkBox3.setSelected(c.getOnlyFreeShipping());
        TextField textField2 = this.lowerPrice;
        if (textField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lowerPrice");
        }
        textField2.setText(c.getMinPrice());
        TextField textField3 = this.upperPrice;
        if (textField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upperPrice");
        }
        textField3.setText(c.getMaxPrice());
    }

    @NotNull
    public final List<SearchCondition> readConditionsFromXlsx() {
        File f = new File(MainClassKt.getSEARCH_CONDITION_FILENAME());
        if (!f.exists()) {
            boolean bl = false;
            return CollectionsKt.emptyList();
        }
        FileInputStream fs = new FileInputStream(MainClassKt.getSEARCH_CONDITION_FILENAME());
        Workbook wb = WorkbookFactory.create(fs);
        fs.close();
        Sheet s = wb.getSheetAt(0);
        Iterator<Row> rows = s.rowIterator();
        rows.next();
        boolean bl = false;
        List conditions = new ArrayList();
        while (rows.hasNext()) {
            Object object;
            Object object2;
            SearchCondition cbuf = new SearchCondition(null, null, false, false, null, null, false, 127, null);
            Row r = rows.next();
            Cell cell = r.getCell(0);
            CharSequence charSequence = cell != null ? cell.getStringCellValue() : null;
            boolean bl2 = false;
            boolean bl3 = false;
            if (charSequence == null || StringsKt.isBlank(charSequence)) break;
            Object object3 = r.getCell(0);
            if (object3 == null || (object3 = object3.getStringCellValue()) == null) {
                object3 = "";
            }
            if ((object2 = r.getCell(1)) == null || (object2 = object2.getStringCellValue()) == null) {
                object2 = "";
            }
            Cell cell2 = r.getCell(2);
            boolean bl4 = cell2 != null ? cell2.getBooleanCellValue() : false;
            Cell cell3 = r.getCell(3);
            boolean bl5 = cell3 != null ? cell3.getBooleanCellValue() : false;
            Object object4 = r.getCell(4);
            if (object4 == null || (object4 = object4.getStringCellValue()) == null) {
                object4 = "";
            }
            if ((object = r.getCell(5)) == null || (object = object.getStringCellValue()) == null) {
                object = "";
            }
            Cell cell4 = r.getCell(6);
            conditions.add(new SearchCondition((String)object3, (String)object2, bl4, bl5, (String)object4, (String)object, cell4 != null ? cell4.getBooleanCellValue() : false));
        }
        Collection collection = conditions;
        String string = "loaded [{}] conditions : {}";
        Logger logger2 = MainClassKt.getLogger();
        boolean bl6 = false;
        int n = collection.size();
        logger2.debug(string, (Object)n, (Object)conditions);
        return conditions;
    }

    public final void saveConditionToXlsx(@NotNull SearchCondition condition) {
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        Workbook wb = this.checkOrCreateSearchConditionFile();
        Sheet s = wb.getSheetAt(0);
        Logger logger2 = MainClassKt.getLogger();
        Sheet sheet = s;
        Intrinsics.checkExpressionValueIsNotNull(sheet, "s");
        logger2.debug("sheet name : {}", (Object)sheet.getSheetName());
        MainClassKt.getLogger().debug("worksheet last row num : {}", (Object)s.getLastRowNum());
        Row r = s.createRow(s.getLastRowNum() + 1);
        r.createCell(0).setCellValue(condition.getTitle());
        r.createCell(1).setCellValue(condition.getKeyword());
        r.createCell(2).setCellValue(condition.getOnlyNew());
        r.createCell(3).setCellValue(condition.getOnlyFreeShipping());
        r.createCell(4).setCellValue(condition.getMinPrice());
        r.createCell(5).setCellValue(condition.getMaxPrice());
        r.createCell(6).setCellValue(condition.getOnlySold());
        FileOutputStream o = new FileOutputStream(MainClassKt.getSEARCH_CONDITION_FILENAME());
        wb.write(o);
        o.close();
    }

    @NotNull
    public final Workbook checkOrCreateSearchConditionFile() {
        XSSFRow r;
        File f = new File(MainClassKt.getSEARCH_CONDITION_FILENAME());
        if (f.exists()) {
            FileInputStream fs = new FileInputStream(f);
            Workbook wb = WorkbookFactory.create(fs);
            fs.close();
            Workbook workbook = wb;
            Intrinsics.checkExpressionValueIsNotNull(workbook, "wb");
            return workbook;
        }
        XSSFWorkbook wb = new XSSFWorkbook();
        XSSFSheet s = wb.createSheet();
        XSSFRow xSSFRow = r = s.createRow(0);
        boolean bl = false;
        boolean bl2 = false;
        XSSFRow $this$apply = xSSFRow;
        boolean bl3 = false;
        $this$apply.createCell(0).setCellValue("\u691c\u7d22\u540d");
        $this$apply.createCell(1).setCellValue("\u691c\u7d22\u30ad\u30fc\u30ef\u30fc\u30c9");
        $this$apply.createCell(2).setCellValue("\u65b0\u54c1\u306e\u307f");
        $this$apply.createCell(3).setCellValue("\u9001\u6599\u7121\u6599\u306e\u307f");
        $this$apply.createCell(4).setCellValue("\u4e0b\u9650\u4fa1\u683c");
        $this$apply.createCell(5).setCellValue("\u4e0a\u9650\u4fa1\u683c");
        $this$apply.createCell(6).setCellValue("\u58f2\u5207\u308c\u306e\u307f");
        return wb;
    }

    private final Items.SearchEntitiesResponse getResultObjectFromProtoBuf(Object response) {
        Object object = response;
        if (object == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.google.api.client.http.HttpResponse");
        }
        Items.SearchEntitiesResponse searchEntitiesResponse = Items.SearchEntitiesResponse.parseFrom(((HttpResponse)object).getContent());
        Intrinsics.checkExpressionValueIsNotNull(searchEntitiesResponse, "Items.SearchEntitiesResp\u2026as HttpResponse).content)");
        return searchEntitiesResponse;
    }

    public static final /* synthetic */ void access$playBellSound(MainPanelController $this) {
        $this.playBellSound();
    }

    public static final /* synthetic */ Items.SearchEntitiesResponse access$getResultObjectFromProtoBuf(MainPanelController $this, Object response) {
        return $this.getResultObjectFromProtoBuf(response);
    }

    public static final /* synthetic */ Map access$getStatusConvertTable$p(MainPanelController $this) {
        return $this.statusConvertTable;
    }

    public static final /* synthetic */ void access$setStatusConvertTable$p(MainPanelController $this, Map map2) {
        $this.statusConvertTable = map2;
    }

    public static final /* synthetic */ void access$applySeachConditionsFromxlsx(MainPanelController $this) {
        $this.applySeachConditionsFromxlsx();
    }
}

