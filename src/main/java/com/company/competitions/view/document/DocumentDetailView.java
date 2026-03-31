package com.company.competitions.view.document;

import com.company.competitions.entity.Document;
import com.company.competitions.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.core.DataManager;
import io.jmix.core.FileRef;
import io.jmix.core.FileStorage;
import io.jmix.core.FileStorageLocator;
import io.jmix.flowui.component.upload.FileStorageUploadField;
import io.jmix.flowui.component.upload.FileUploadField;
import io.jmix.flowui.kit.component.upload.event.FileUploadSucceededEvent;
import io.jmix.flowui.view.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Route(value = "documents/:id", layout = MainView.class)
@ViewController(id = "comp_Document.detail")
@ViewDescriptor(path = "document-detail-view.xml")
@EditedEntityContainer("documentDc")
public class DocumentDetailView extends StandardDetailView<Document> {
    @Autowired
    private FileStorageLocator fileStorageLocator;
    @Autowired
    private DataManager dataManager;

    @Subscribe("fileField")
    public void onFileFieldFileUploadSucceeded(final FileUploadSucceededEvent<FileStorageUploadField> event) {

        FileStorage fileStorage = fileStorageLocator.getDefault();
        FileRef fileRef =  event.getSource().getValue();


        InputStream inputStream = fileStorage.openStream(fileRef);
        try {

          Path saveDir = Paths.get("C:/myfiles");;
            Files.copy(inputStream, saveDir.resolve(fileRef.getFileName()),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Error saving image", e);
        }
    }









}