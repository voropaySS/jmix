package com.company.competitions.view.document;

import com.company.competitions.entity.Document;
import com.company.competitions.view.main.MainView;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;
import io.jmix.core.FileRef;
import io.jmix.core.FileStorageLocator;
import io.jmix.flowui.UiComponents;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.download.Downloader;
import io.jmix.flowui.view.*;
import io.micrometer.core.instrument.util.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;


@Route(value = "documents", layout = MainView.class)
@ViewController(id = "comp_Document.list")
@ViewDescriptor(path = "document-list-view.xml")
@LookupComponent("documentsDataGrid")
@DialogMode(width = "64em")
public class DocumentListView extends StandardListView<Document> {
    @ViewComponent
    private DataGrid<Document> documentsDataGrid;
    @Autowired
    private UiComponents uiComponents;
    @Autowired
    private Downloader downloader;
    @Autowired
    private FileStorageLocator fileStorageLocator;

    @Subscribe
    public void onInit(final InitEvent event) {


        documentsDataGrid.addComponentColumn(attachment -> {
            Button button = uiComponents.create(Button.class);
            button.setText("Download");
            button.addThemeName("tertiary-inline");
            button.addClickListener(clickEvent -> {
                downloader.download(attachment.getFile());
            });
            return button;
        });
    }
}