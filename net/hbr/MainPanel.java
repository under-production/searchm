/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javafx.application.Application
 *  javafx.fxml.FXMLLoader
 *  javafx.scene.Parent
 *  javafx.scene.Scene
 *  javafx.scene.control.Alert
 *  javafx.scene.control.Alert$AlertType
 *  javafx.stage.Stage
 */
package net.hbr;

import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.hbr.MainClassKt;
import net.hbr.MainPanel;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016\u00a8\u0006\u0007"}, d2={"Lnet/hbr/MainPanel;", "Ljavafx/application/Application;", "()V", "start", "", "primaryStage", "Ljavafx/stage/Stage;", "mercariResearchExcel"})
public final class MainPanel
extends Application {
    public void start(@Nullable Stage primaryStage) {
        if (System.currentTimeMillis() / (long)1000 > MainClassKt.getRunUntil()) {
            MainClassKt.getLogger().warn("this program cannot run after {}. exit.", (Object)MainClassKt.getRunUntil());
            Alert alert = new Alert(Alert.AlertType.ERROR);
            boolean bl = false;
            boolean bl2 = false;
            Alert $this$apply = alert;
            boolean bl3 = false;
            $this$apply.setHeaderText("\u8d77\u52d5\u3067\u304d\u307e\u305b\u3093\u3002");
            $this$apply.setContentText("\u3053\u306e\u30d0\u30fc\u30b8\u30e7\u30f3\u306f\u6709\u52b9\u671f\u9650\u5207\u308c\u3067\u3059\u3002");
            alert.showAndWait();
            return;
        }
        Stage stage = primaryStage;
        if (stage == null) {
            Intrinsics.throwNpe();
        }
        Stage stage2 = stage;
        boolean bl = false;
        boolean bl4 = false;
        Stage $this$apply = stage2;
        boolean bl5 = false;
        StringBuilder stringBuilder = new StringBuilder().append("\u30e1\u30eb\u30ab\u30ea\u5546\u54c1\u51fa\u529b ");
        Package package_ = start.2.1.INSTANCE.getClass().getPackage();
        Intrinsics.checkExpressionValueIsNotNull(package_, "::main.javaClass.`package`");
        $this$apply.setTitle(stringBuilder.append(package_.getImplementationVersion()).toString());
        $this$apply.setScene(new Scene((Parent)FXMLLoader.load((URL)start.2.2.INSTANCE.getClass().getResource("/mainPanelDesigned.fxml"))));
        $this$apply.setResizable(false);
        $this$apply.setAlwaysOnTop(true);
        $this$apply.show();
    }
}

